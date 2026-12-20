package com.example.rowch.ai;

import com.example.rowch.database.Article;

/**
 * Builds chat replies.
 * The online reply currently uses the same verified library.
 * Later, replace online() with a call to your FastAPI + RAG backend.
 */
public class ResponseBuilder {

    public static String emergency() {
        return "🚨 What you described may be a danger sign.\n\n"
                + "Please go to the nearest hospital or call emergency services now. "
                + "Do not wait for the problem to pass, and do not wait for internet.";
    }

    public static String offline(Article a) {
        if (a == null) {
            return "📴 Offline mode\n\nI could not find that in the saved library. "
                    + "Try asking about nutrition, danger signs, delivery, breastfeeding or newborn care, "
                    + "or speak to a health worker.";
        }

        return "📴 Offline mode · from the saved health library\n\n"
                + a.emoji + " " + a.title + "\n" + a.summary
                + "\n\nOpen the Library tab for the full article.";
    }

    public static String online(Article a) {
        if (a == null) {
            return "✨ AGHOSH AI\n\nI could not find a trusted source for that question. "
                    + "Please speak to a doctor or health worker.";
        }

        StringBuilder sb = new StringBuilder(
                "✨ AGHOSH AI · " + a.title + "\n\n" + a.summary + "\n"
        );

        int shown = 0;

        for (String line : a.body.split("\n")) {
            if (line.startsWith("•") && shown < 4) {
                sb.append("\n").append(line);
                shown++;
            }
        }

        sb.append("\n\nAlways confirm with a health worker. "
                + "If you notice a danger sign, go to a hospital.");

        return sb.toString();
    }
}
