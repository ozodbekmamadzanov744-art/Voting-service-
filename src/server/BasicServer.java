package server;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.TemplateExceptionHandler;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.InetSocketAddress;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public abstract class BasicServer {
    private final HttpServer server;
    private final String staticDir = "web";
    private final Map<String, RouteHandler> routes = new HashMap<>();
    private final Configuration freemarker;

    protected BasicServer(String host, int port) throws IOException {
        server = createServer(host, port);
        freemarker = initFreeMarker();
        registerCommonHandlers();
    }

    private static HttpServer createServer(String host, int port) throws IOException {
        System.out.printf("Starting server on http://%s:%s/%n", host, port);
        InetSocketAddress address = new InetSocketAddress(host, port);
        return HttpServer.create(address, 50);
    }

    private static Configuration initFreeMarker() {
        try {
            Configuration cfg = new Configuration(Configuration.VERSION_2_3_29);
            cfg.setDirectoryForTemplateLoading(new File("web/templates"));
            cfg.setDefaultEncoding("UTF-8");
            cfg.setTemplateExceptionHandler(TemplateExceptionHandler.RETHROW_HANDLER);
            cfg.setLogTemplateExceptions(false);
            cfg.setWrapUncheckedExceptions(true);
            cfg.setFallbackOnNullLoopVariable(false);
            return cfg;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void registerCommonHandlers() {
        server.createContext("/", this::handleIncomingRequests);

        registerFileHandler(".css", ContentType.TEXT_CSS);
        registerFileHandler(".jpeg", ContentType.IMAGE_JPEG);
        registerFileHandler(".jpg", ContentType.IMAGE_JPEG);
        registerFileHandler(".png", ContentType.IMAGE_PNG);
    }

    protected final void registerGet(String route, RouteHandler handler) {
        registerGenericHandler("GET", route, handler);
    }

    protected final void registerPost(String route, RouteHandler handler) {
        registerGenericHandler("POST", route, handler);
    }

    protected final void registerGenericHandler(String method, String route, RouteHandler handler) {
        routes.put(makeKey(method, route), handler);
    }

    protected final void registerFileHandler(String fileExt, ContentType type) {
        registerGet(fileExt, exchange -> sendFile(exchange, makeFilePath(exchange), type));
    }

    private static String makeKey(String method, String route) {
        route = ensureStartsWithSlash(route);
        return method.toUpperCase() + " " + route;
    }

    private static String makeKey(HttpExchange exchange) {
        String method = exchange.getRequestMethod();
        String path = exchange.getRequestURI().getPath();

        if (path.endsWith("/") && path.length() > 1) {
            path = path.substring(0, path.length() - 1);
        }

        int index = path.lastIndexOf(".");
        String extOrPath = index != -1 ? path.substring(index).toLowerCase() : path;

        return makeKey(method, extOrPath);
    }

    private static String ensureStartsWithSlash(String route) {
        if (route.startsWith(".")) {
            return route;
        }

        return route.startsWith("/") ? route : "/" + route;
    }

    private Path makeFilePath(HttpExchange exchange) {
        return Path.of(staticDir, exchange.getRequestURI().getPath());
    }

    protected void sendText(HttpExchange exchange, String text) {
        try {
            byte[] data = text.getBytes(StandardCharsets.UTF_8);
            sendByteData(exchange, ResponseCodes.OK, ContentType.TEXT_PLAIN, data);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    protected void sendHtml(HttpExchange exchange, String html) {
        try {
            byte[] data = html.getBytes(StandardCharsets.UTF_8);
            sendByteData(exchange, ResponseCodes.OK, ContentType.TEXT_HTML, data);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    protected void renderTemplate(HttpExchange exchange, String templateFile, Object dataModel) {
        try {
            Template template = freemarker.getTemplate(templateFile);
            ByteArrayOutputStream stream = new ByteArrayOutputStream();

            try (OutputStreamWriter writer = new OutputStreamWriter(stream)) {
                template.process(dataModel, writer);
                writer.flush();

                byte[] data = stream.toByteArray();
                sendByteData(exchange, ResponseCodes.OK, ContentType.TEXT_HTML, data);
            }
        } catch (IOException | TemplateException e) {
            e.printStackTrace();
            respond404(exchange);
        }
    }

    protected final void sendFile(HttpExchange exchange, Path pathToFile, ContentType contentType) {
        try {
            if (Files.notExists(pathToFile)) {
                respond404(exchange);
                return;
            }

            byte[] data = Files.readAllBytes(pathToFile);
            sendByteData(exchange, ResponseCodes.OK, contentType, data);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    protected final void sendByteData(HttpExchange exchange,
                                      ResponseCodes responseCode,
                                      ContentType contentType,
                                      byte[] data) throws IOException {

        try (OutputStream output = exchange.getResponseBody()) {
            exchange.getResponseHeaders().set("Content-Type", String.valueOf(contentType));
            exchange.sendResponseHeaders(responseCode.getCode(), 0);
            output.write(data);
            output.flush();
        }
    }

    protected String getBody(HttpExchange exchange) {
        InputStream input = exchange.getRequestBody();
        Charset utf8 = StandardCharsets.UTF_8;
        InputStreamReader isr = new InputStreamReader(input, utf8);

        try (BufferedReader reader = new BufferedReader(isr)) {
            return reader.lines().collect(Collectors.joining(""));
        } catch (IOException e) {
            e.printStackTrace();
        }

        return "";
    }

    protected String getQueryParams(HttpExchange exchange) {
        String query = exchange.getRequestURI().getRawQuery();
        return query == null ? "" : query;
    }

    protected Map<String, String> getCookies(HttpExchange exchange) {
        String header = exchange.getRequestHeaders().getFirst("Cookie");
        return Utils.parseUrlEncoded(header, ";\\s*");
    }

    protected void setCookie(HttpExchange exchange, String name, String value) {
        String cookie = name + "=" + value + "; Path=/; Max-Age=" + (60 * 60 * 24 * 30);
        exchange.getResponseHeaders().add("Set-Cookie", cookie);
    }

    protected void redirect303(HttpExchange exchange, String path) {
        try {
            exchange.getResponseHeaders().add("Location", path);
            exchange.sendResponseHeaders(ResponseCodes.REDIRECT.getCode(), 0);
            exchange.getResponseBody().close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    protected void respond404(HttpExchange exchange) {
        try {
            byte[] data = "404 Not Found".getBytes(StandardCharsets.UTF_8);
            sendByteData(exchange, ResponseCodes.NOT_FOUND, ContentType.TEXT_PLAIN, data);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void handleIncomingRequests(HttpExchange exchange) {
        RouteHandler route = routes.getOrDefault(makeKey(exchange), this::respond404);
        route.handle(exchange);
    }

    public final void start() {
        server.start();
    }
}