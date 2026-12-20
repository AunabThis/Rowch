package com.example.rowch.ai;

import com.example.rowch.models.Sign;

/** Deterministic safety rules. They run first, online and offline, and beat any AI answer. */
public class SafetyRules {

    public static final int NONE = 0, URGENT = 1, EMERGENCY = 2;

    public static final Sign[] SIGNS = {
            new Sign("Heavy vaginal bleeding", true),
            new Sign("Fits (convulsions) or fainting", true),
            new Sign("Severe headache with blurred vision", true),
            new Sign("Baby is moving much less or not at all", true),
            new Sign("Severe stomach pain", true),
            new Sign("Difficulty breathing", true),
            new Sign("Fluid leaking from the vagina before labour", true),
            new Sign("Fever or chills", false),
            new Sign("Swelling of face or hands", false),
            new Sign("Repeated vomiting, cannot keep food down", false),
            new Sign("Burning or pain when passing urine", false),
            new Sign("Feeling very weak or dizzy", false)
    };

    public static int evaluate(boolean[] checked) {
        int level = NONE;
        for (int i = 0; i < SIGNS.length && i < checked.length; i++) {
            if (!checked[i]) continue;
            if (SIGNS[i].emergency) return EMERGENCY;
            level = URGENT;
        }
        return level;
    }

    private static final String[] DANGER_WORDS = {
            "bleeding", "blood", "fits", "convulsion", "seizure", "unconscious", "faint",
            "not moving", "no movement", "stopped moving", "less movement", "cannot breathe",
            "can't breathe", "difficulty breathing", "severe headache", "blurred", "water broke",
            "خون", "جھٹکے", "بے ہوش"
    };

    public static boolean textHasDanger(String message) {
        String m = message.toLowerCase();
        for (String w : DANGER_WORDS) if (m.contains(w)) return true;
        return false;
    }
}
