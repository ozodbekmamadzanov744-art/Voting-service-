package data;

import com.google.gson.Gson;
import model.Candidate;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class VoteService {
    private static final String candidatesFile = "data/candidates.json";
    private static final List<Candidate> candidates = loadCandidates();

    private VoteService() {
    }

    public static List<Candidate> getCandidates() {
        return candidates;
    }

    public static Candidate findCandidateById(int id) {
        for (Candidate candidate : candidates) {
            if (candidate.getId() == id) {
                return candidate;
            }
        }

        return null;
    }

    private static List<Candidate> loadCandidates() {
        try (FileReader reader = new FileReader(candidatesFile)) {
            Gson gson = new Gson();
            CandidateJson[] candidateJsons = gson.fromJson(reader, CandidateJson[].class);

            if (candidateJsons == null) {
                return new ArrayList<>();
            }

            List<Candidate> result = new ArrayList<>();

            for (int i = 0; i < candidateJsons.length; i++) {
                CandidateJson candidateJson = candidateJsons[i];

                result.add(new Candidate(
                        i + 1,
                        candidateJson.name,
                        candidateJson.photo,
                        0
                ));
            }

            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    private static class CandidateJson {
        private String name;
        private String photo;
    }
}