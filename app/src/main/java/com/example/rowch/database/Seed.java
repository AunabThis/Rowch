package com.example.rowch.database;

import java.util.ArrayList;
import java.util.List;

/** Offline content. Demo content: have a clinician review it before real use. */
public class Seed {

    public static void populate(AppDatabase db) {
        if (db.articleDao().count() == 0) db.articleDao().insertAll(articles());
        if (db.phraseDao().count() == 0) db.phraseDao().insertAll(phrases());
    }

    private static List<Article> articles() {
        List<Article> l = new ArrayList<>();

        l.add(Article.of("🩺", "PREGNANCY", "Antenatal Checkups",
                "Regular visits keep mother and baby safe.",
                "Health guidelines recommend at least 8 antenatal contacts during pregnancy.\n\n"
                        + "At each visit a health worker can:\n"
                        + "• Check blood pressure and weight\n"
                        + "• Test urine and blood\n"
                        + "• Check the baby's growth and heartbeat\n"
                        + "• Give iron and folic acid and advise on vaccines\n\n"
                        + "Go to every visit, even if you feel well. Many problems have no early symptoms.",
                "antenatal checkup visit clinic appointment pregnancy care doctor test blood pressure"));

        l.add(Article.of("🥗", "NUTRITION", "Eating Well in Pregnancy",
                "Simple foods that give you and your baby strength.",
                "• Eat a variety: lentils, beans, eggs, vegetables, fruit, milk and yogurt\n"
                        + "• Iron-rich foods help prevent anaemia: green leafy vegetables, lentils, meat and liver\n"
                        + "• Take iron and folic acid tablets exactly as your health worker advises\n"
                        + "• Drink plenty of clean, safe water\n"
                        + "• Eat small meals more often if you feel sick\n"
                        + "• Avoid raw or undercooked meat and unpasteurised milk\n\n"
                        + "Ask a health worker before taking any medicine or herbal remedy.",
                "food eat eating nutrition diet iron folic anaemia vitamin vegetables fruit milk hungry meal"));

        l.add(Article.of("🚨", "SAFETY", "Danger Signs in Pregnancy",
                "Know when to get help immediately.",
                "Go to a hospital or call for help immediately if you have:\n"
                        + "• Heavy vaginal bleeding\n"
                        + "• Fits (convulsions) or fainting\n"
                        + "• Severe headache with blurred vision\n"
                        + "• Baby moving much less or not at all\n"
                        + "• Severe stomach pain\n"
                        + "• Difficulty breathing\n"
                        + "• Fluid leaking from the vagina before labour\n\n"
                        + "See a health worker the same day for:\n"
                        + "• Fever\n"
                        + "• Swelling of face or hands\n"
                        + "• Repeated vomiting\n"
                        + "• Burning when passing urine\n\n"
                        + "Do not wait for the signs to go away.",
                "danger sign warning emergency bleeding fits convulsion headache pain fever swelling movement breathing"));

        l.add(Article.of("🏥", "DELIVERY", "Preparing for a Safe Birth",
                "Plan early so you are never caught unprepared.",
                "• Plan to give birth with a skilled birth attendant at a health facility\n"
                        + "• Know the nearest facility and how to reach it at night\n"
                        + "• Arrange transport and keep some money aside\n"
                        + "• Decide who will look after your family while you are away\n"
                        + "• Pack a bag: ID, health records, clean clothes, baby clothes and a blanket\n"
                        + "• Know the labour signs: regular painful contractions, fluid leaking, or bleeding\n\n"
                        + "If any danger sign appears, leave for the facility immediately.",
                "delivery birth labour labor hospital plan transport bag contractions facility midwife"));

        l.add(Article.of("🤱", "AFTER BIRTH", "Care After Birth",
                "The first six weeks matter for the mother too.",
                "Mothers should have checkups in the first 24 hours, around day 3, between days 7 and 14, and at 6 weeks.\n\n"
                        + "• Rest, eat well and drink plenty of water\n"
                        + "• Keep the stitches or wound clean and dry\n\n"
                        + "Get help immediately for:\n"
                        + "• Heavy bleeding (soaking a pad in about an hour) or large clots\n"
                        + "• Fever or foul-smelling discharge\n"
                        + "• Severe headache or blurred vision\n"
                        + "• Swollen, painful leg or trouble breathing\n"
                        + "• Feeling very sad or hopeless for more than two weeks",
                "postpartum after birth recovery bleeding stitches rest mother sad depression six weeks"));

        l.add(Article.of("🍼", "NEWBORN", "Breastfeeding Basics",
                "The best start for your baby.",
                "• Start breastfeeding within the first hour after birth\n"
                        + "• The first thick milk (colostrum) protects your baby\n"
                        + "• Give only breast milk for the first 6 months, no water or other food\n"
                        + "• Feed whenever the baby wants, day and night\n"
                        + "• From 6 months add soft, nutritious foods and keep breastfeeding\n\n"
                        + "If feeding hurts or the baby is not feeding well, ask a health worker or lactation counsellor for help.",
                "breastfeeding breast milk feeding baby colostrum latch newborn formula nursing"));

        l.add(Article.of("👶", "NEWBORN", "Newborn Care",
                "Keep your baby warm, clean and fed.",
                "• Keep the baby warm with skin-to-skin contact and cover the head\n"
                        + "• Keep the cord stump clean and dry\n"
                        + "• Delay the first bath for at least 24 hours\n"
                        + "• Wash your hands before touching the baby\n\n"
                        + "Take the baby to a health facility immediately if:\n"
                        + "• Not feeding well or very sleepy\n"
                        + "• Fast or difficult breathing\n"
                        + "• Fever, or the body feels cold\n"
                        + "• Fits, or yellow skin in the first 24 hours\n"
                        + "• Redness or pus around the cord",
                "newborn baby infant cord bath warm skin yellow jaundice fever cold crying care"));

        return l;
    }

    private static List<Phrase> phrases() {
        List<Phrase> l = new ArrayList<>();
        l.add(Phrase.of("EMERGENCY", "I need help", "مجھے مدد چاہیے"));
        l.add(Phrase.of("EMERGENCY", "Please take me to the hospital", "مجھے ہسپتال لے چلیں"));
        l.add(Phrase.of("EMERGENCY", "I am bleeding", "مجھے خون آ رہا ہے"));
        l.add(Phrase.of("EMERGENCY", "I have severe pain", "مجھے شدید درد ہے"));
        l.add(Phrase.of("EMERGENCY", "My baby is moving less than usual", "بچہ معمول سے کم حرکت کر رہا ہے"));
        l.add(Phrase.of("SYMPTOMS", "I have a severe headache", "مجھے شدید سر درد ہے"));
        l.add(Phrase.of("SYMPTOMS", "I feel dizzy", "مجھے چکر آ رہے ہیں"));
        l.add(Phrase.of("SYMPTOMS", "I have a fever", "مجھے بخار ہے"));
        l.add(Phrase.of("CHECKUP", "I am pregnant", "میں حاملہ ہوں"));
        l.add(Phrase.of("CHECKUP", "I need a doctor", "مجھے ڈاکٹر کی ضرورت ہے"));
        l.add(Phrase.of("CHECKUP", "Where is the nearest clinic?", "قریب ترین کلینک کہاں ہے؟"));
        l.add(Phrase.of("CHECKUP", "When is my next checkup?", "میرا اگلا معائنہ کب ہے؟"));
        return l;
    }
}
