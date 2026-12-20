package com.example.rowch.ai;

import com.example.rowch.database.Article;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Simple offline keyword retrieval over the saved library (a light local RAG). */
public class LocalRetriever {

    private static final Set<String> STOP = new HashSet<>(Arrays.asList(
            "the", "and", "for", "are", "how", "can", "what", "should", "with", "about",
            "you", "tell", "does", "have", "any", "when", "why", "who", "give", "need"));

    public static Article best(List<Article> all, String query) {
        String[] words = query.toLowerCase().split("[^a-z0-9]+");
        Article best = null;
        int bestScore = 0;
        for (Article a : all) {
            String keys = a.keywords.toLowerCase();
            String hay = (a.title + " " + a.summary).toLowerCase();
            int score = 0;
            for (String w : words) {
                if (w.length() < 3 || STOP.contains(w)) continue;
                if (keys.contains(w)) score += 3;
                else if (hay.contains(w)) score += 1;
            }
            if (score > bestScore) {
                bestScore = score;
                best = a;
            }
        }
        return best;
    }
}
