package server;

import java.io.IOException;

public class VoteServer extends BasicServer {

    public VoteServer(String host, int port) throws IOException {
        super(host, port);

        registerGet("/", this::indexGet);

        registerGet("/vote", this::voteGet);
        registerPost("/vote", this::votePost);

        registerGet("/thankyou", this::thankYouGet);
        registerGet("/votes", this::votesGet);
    }

    private void indexGet(com.sun.net.httpserver.HttpExchange exchange) {
        sendText(exchange, "OK");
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