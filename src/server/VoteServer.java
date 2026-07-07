package server;

import com.sun.net.httpserver.HttpExchange;
import data.VoteService;
import model.Candidate;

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

    private void voteGet(HttpExchange exchange) {
        Map<String, String> params = Utils.parseUrlEncoded(getQueryParams(exchange), "&");
        handleVote(exchange, params);
    }

    private void votePost(HttpExchange exchange) {
        Map<String, String> params = Utils.parseUrlEncoded(getBody(exchange), "&");
        handleVote(exchange, params);
    }

    private void handleVote(HttpExchange exchange, Map<String, String> params) {
        int id = Utils.parseIntOrDefault(params.get("candidateId"), -1);
        Candidate candidate = VoteService.findCandidateById(id);

        if (candidate == null) {
            redirect303(exchange, "/notfound");
            return;
        }

        candidate.addVote();
        setCookie(exchange, "votedCandidateId", String.valueOf(candidate.getId()));
        redirect303(exchange, "/thankyou");
    }

    private void thankYouGet(HttpExchange exchange) {
        Map<String, String> cookies = getCookies(exchange);
        String votedCandidateIdStr = cookies.get("votedCandidateId");
        int id = Utils.parseIntOrDefault(votedCandidateIdStr, -1);
        Candidate candidate = VoteService.findCandidateById(id);
        Map<String, Object> model = new HashMap<>();
        if (candidate != null) {
            int totalVotes = 0;
            for (Candidate c : VoteService.getCandidates()) {
                totalVotes += c.getVotes();
            }
            double percentage = 0.0;
            if (totalVotes > 0) {
                percentage = (candidate.getVotes() * 100.0) / totalVotes;
            }
            model.put("candidate", candidate);
            model.put("percentage", percentage);
        }
        renderTemplate(exchange, "thankyou.ftlh", model);
    }

    private void votesGet(com.sun.net.httpserver.HttpExchange exchange) {
        sendText(exchange, "OK");
    }
}