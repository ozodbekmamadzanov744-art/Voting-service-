package server;

import com.sun.net.httpserver.HttpExchange;
import data.VoteService;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class VoteServer extends BasicServer {

    public VoteServer(String host, int port) throws IOException {
        super(host, port);

        registerGet("/", this::indexGet);

        registerGet("/vote", this::voteGet);
        registerPost("/vote", this::votePost);

        registerGet("/thankyou", this::thankYouGet);
        registerGet("/votes", this::votesGet);
    }

    private void indexGet(HttpExchange exchange) {
        Map<String, Object> model = new HashMap<>();
        model.put("candidates", VoteService.getCandidates());
        renderTemplate(exchange, "index.ftlh", model);
    }

    private void voteGet(com.sun.net.httpserver.HttpExchange exchange) {
        sendText(exchange, "OK");
    }

    private void votePost(com.sun.net.httpserver.HttpExchange exchange) {
        sendText(exchange, "OK");
    }

    private void thankYouGet(com.sun.net.httpserver.HttpExchange exchange) {
        sendText(exchange, "OK");
    }

    private void votesGet(com.sun.net.httpserver.HttpExchange exchange) {
        sendText(exchange, "OK");
    }
}