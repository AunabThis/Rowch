package com.example.rowch.fragments;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.speech.tts.TextToSpeech;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.ImageButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.rowch.R;
import com.example.rowch.ai.LocalRetriever;
import com.example.rowch.ai.NetUtil;
import com.example.rowch.ai.ResponseBuilder;
import com.example.rowch.ai.SafetyRules;
import com.example.rowch.database.AppDatabase;
import com.example.rowch.database.Article;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AssistantFragment extends Fragment {

    private EditText et;

    private ImageButton btnMic;
    private ImageButton btnVoiceMain;
    private ImageButton btnSpeaker;

    private TextView tvVoiceStatus;
    private TextView tvVoiceHint;
    private TextView tvMode;

    private TextView chip1, chip2, chip3, chip4, chip5;

    private RadioGroup rgLanguage;

    private List<Article> articles;

    private String selectedLanguage = "ur-PK";
    private String lastResponse = "";

    private TextToSpeech textToSpeech;

    private boolean ttsReady = false;
    private boolean autoSendVoice = false;


    // ================= VOICE RECOGNITION RESULT =================

    private final ActivityResultLauncher<Intent> voiceLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {

                        if (getView() == null || et == null) {
                            return;
                        }

                        updateLanguageUI();

                        if (result.getResultCode() == Activity.RESULT_OK
                                && result.getData() != null) {

                            ArrayList<String> matches =
                                    result.getData()
                                            .getStringArrayListExtra(
                                                    RecognizerIntent.EXTRA_RESULTS);

                            if (matches != null && !matches.isEmpty()) {

                                String spokenText = matches.get(0);

                                et.setText(spokenText);

                                et.setSelection(
                                        et.getText().length());

                                if (autoSendVoice) {

                                    send();

                                } else {

                                    tvVoiceStatus.setText(
                                            isUrdu()
                                                    ? "سوال تیار ہے"
                                                    : "Question ready");

                                    tvVoiceHint.setText(
                                            isUrdu()
                                                    ? "سوال چیک کریں اور بھیجیں"
                                                    : "Review your question and press send");
                                }
                            }
                        }
                    });


    // ================= CREATE VIEW =================

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        return inflater.inflate(
                R.layout.fragment_assistant,
                container,
                false);
    }


    @Override
    public void onViewCreated(
            @NonNull View v,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(v, savedInstanceState);

        // Existing database

        articles = AppDatabase.get(requireContext())
                .articleDao()
                .getAll();

        initializeViews(v);

        setupTextToSpeech();

        setupLanguageSelection();

        setupVoiceButtons();

        setupQuickQuestions();

        setupSendButton(v);

        updateLanguageUI();

        updateOnlineStatus();
    }


    // ================= INITIALIZE XML VIEWS =================

    private void initializeViews(View v) {

        et = v.findViewById(R.id.etMessage);

        btnMic = v.findViewById(R.id.btnMic);

        btnVoiceMain = v.findViewById(R.id.btnVoiceMain);

        btnSpeaker = v.findViewById(R.id.btnSpeaker);

        tvVoiceStatus = v.findViewById(R.id.tvVoiceStatus);

        tvVoiceHint = v.findViewById(R.id.tvVoiceHint);

        tvMode = v.findViewById(R.id.tvMode);

        rgLanguage = v.findViewById(R.id.rgLanguage);

        chip1 = v.findViewById(R.id.chip1);

        chip2 = v.findViewById(R.id.chip2);

        chip3 = v.findViewById(R.id.chip3);

        chip4 = v.findViewById(R.id.chip4);

        chip5 = v.findViewById(R.id.chip5);

        tvVoiceHint.setTextSize(14);

        tvVoiceHint.setGravity(
                android.view.Gravity.CENTER);
    }


    // ================= LANGUAGE SELECTION =================

    private boolean isUrdu() {

        return selectedLanguage.equals("ur-PK");
    }


    private void setupLanguageSelection() {

        rgLanguage.check(
                isUrdu()
                        ? R.id.rbUrdu
                        : R.id.rbEnglish);

        rgLanguage.setOnCheckedChangeListener(
                (group, checkedId) -> {

                    if (checkedId == R.id.rbUrdu) {

                        selectedLanguage = "ur-PK";

                    } else if (checkedId == R.id.rbEnglish) {

                        selectedLanguage = "en-US";
                    }

                    if (textToSpeech != null) {

                        textToSpeech.stop();
                    }

                    lastResponse = "";

                    updateLanguageUI();
                });
    }


    // ================= UPDATE LANGUAGE UI =================

    private void updateLanguageUI() {

        if (et == null || tvVoiceStatus == null) {
            return;
        }

        if (isUrdu()) {

            et.setHint("اپنا سوال لکھیں...");

            tvVoiceStatus.setText(
                    "بولنے کے لیے دبائیں");

            tvVoiceHint.setText(
                    "مائیک پر کلک کریں اور اپنا سوال پوچھیں");

            chip1.setText("🥗 کیا کھانا چاہیے؟");

            chip2.setText("🚨 خطرے کی علامات");

            chip3.setText("🍼 بچے کو دودھ پلانا");

            chip4.setText("🤰 حمل کی دیکھ بھال");

            chip5.setText("💊 ادویات");

        } else {

            et.setHint("Ask a health question...");

            tvVoiceStatus.setText("Tap to speak");

            tvVoiceHint.setText(
                    "Tap the microphone to ask a question");

            chip1.setText("🥗 What should I eat?");

            chip2.setText("🚨 Danger signs");

            chip3.setText("🍼 Breastfeeding");

            chip4.setText("🤰 Pregnancy care");

            chip5.setText("💊 Medicines");
        }
    }


    // ================= VOICE BUTTONS =================

    private void setupVoiceButtons() {

        // Main microphone:
        // Speak and automatically process question

        btnVoiceMain.setOnClickListener(v -> {

            autoSendVoice = true;

            startVoiceInput();
        });


        // Small microphone:
        // Convert speech into editable text

        btnMic.setOnClickListener(v -> {

            autoSendVoice = false;

            startVoiceInput();
        });


        // Speaker:
        // Repeat previous response

        btnSpeaker.setOnClickListener(v -> {

            if (lastResponse.isEmpty()) {

                Toast.makeText(
                        requireContext(),
                        isUrdu()
                                ? "پہلے اپنا سوال پوچھیں"
                                : "Please ask a question first",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            speakResponse(lastResponse);
        });
    }


    // ================= SPEECH TO TEXT =================

    private void startVoiceInput() {

        if (textToSpeech != null) {

            textToSpeech.stop();
        }

        Intent intent = new Intent(
                RecognizerIntent.ACTION_RECOGNIZE_SPEECH);

        intent.putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);

        intent.putExtra(
                RecognizerIntent.EXTRA_LANGUAGE,
                selectedLanguage);

        intent.putExtra(
                RecognizerIntent.EXTRA_MAX_RESULTS,
                1);

        intent.putExtra(
                RecognizerIntent.EXTRA_PROMPT,
                isUrdu()
                        ? "اپنا سوال بولیں"
                        : "Speak your question");

        try {

            tvVoiceStatus.setText(
                    isUrdu()
                            ? "سن رہا ہے..."
                            : "Listening...");

            tvVoiceHint.setText(
                    isUrdu()
                            ? "اب اپنا سوال بولیں"
                            : "Speak your question now");

            voiceLauncher.launch(intent);

        } catch (Exception e) {

            updateLanguageUI();

            Toast.makeText(
                    requireContext(),
                    isUrdu()
                            ? "وائس سروس دستیاب نہیں ہے"
                            : "Speech recognition is unavailable",
                    Toast.LENGTH_LONG
            ).show();
        }
    }


    // ================= TEXT TO SPEECH =================

    private void setupTextToSpeech() {

        ttsReady = false;

        textToSpeech = new TextToSpeech(
                requireContext().getApplicationContext(),
                status -> {

                    ttsReady =
                            status == TextToSpeech.SUCCESS;
                });
    }


    private void speakResponse(String response) {

        if (response == null || response.trim().isEmpty()) {
            return;
        }

        if (!ttsReady || textToSpeech == null) {

            Toast.makeText(
                    requireContext(),
                    isUrdu()
                            ? "وائس انجن ابھی تیار نہیں ہے"
                            : "Voice engine is not ready",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        // Detect actual response language

        boolean containsUrdu =
                response.matches("(?s).*\\p{InArabic}.*");

        Locale locale = Locale.forLanguageTag(
                containsUrdu ? "ur-PK" : "en-US");

        int languageResult =
                textToSpeech.setLanguage(locale);

        if (languageResult == TextToSpeech.LANG_MISSING_DATA
                || languageResult == TextToSpeech.LANG_NOT_SUPPORTED) {

            Toast.makeText(
                    requireContext(),
                    isUrdu()
                            ? "اس زبان کی آواز دستیاب نہیں ہے"
                            : "Voice language is not supported",
                    Toast.LENGTH_LONG
            ).show();

            return;
        }

        textToSpeech.setSpeechRate(0.9f);

        textToSpeech.setPitch(1.0f);

        textToSpeech.speak(
                response,
                TextToSpeech.QUEUE_FLUSH,
                null,
                "ROWCH_RESPONSE");
    }


    // ================= QUICK QUESTIONS =================

    private void setupQuickQuestions() {

        chip1.setOnClickListener(v -> ask(

                isUrdu()
                        ? "حمل کے دوران مجھے کیا کھانا چاہیے؟"
                        : "What should I eat in pregnancy?"
        ));


        chip2.setOnClickListener(v -> ask(

                isUrdu()
                        ? "حمل کے دوران خطرے کی علامات کیا ہیں؟"
                        : "What are the danger signs?"
        ));


        chip3.setOnClickListener(v -> ask(

                isUrdu()
                        ? "بچے کو دودھ پلانے کا طریقہ کیا ہے؟"
                        : "How do I start breastfeeding?"
        ));


        chip4.setOnClickListener(v -> ask(

                isUrdu()
                        ? "حمل کے دوران اپنی دیکھ بھال کیسے کروں؟"
                        : "How should I take care of myself during pregnancy?"
        ));


        chip5.setOnClickListener(v -> ask(

                isUrdu()
                        ? "کیا حمل کے دوران دوائی لے سکتی ہوں؟"
                        : "Can I take medicines during pregnancy?"
        ));
    }


    // ================= SEND BUTTON =================

    private void setupSendButton(View v) {

        v.findViewById(R.id.btnSend)
                .setOnClickListener(x -> send());

        et.setOnEditorActionListener(
                (tv, action, event) -> {

                    if (action == EditorInfo.IME_ACTION_SEND) {

                        send();

                        return true;
                    }

                    return false;
                });
    }


    // ================= ONLINE / OFFLINE STATUS =================

    @Override
    public void onResume() {

        super.onResume();

        updateOnlineStatus();
    }


    private void updateOnlineStatus() {

        if (!isAdded() || tvMode == null) {
            return;
        }

        boolean online =
                NetUtil.isOnline(requireContext());

        tvMode.setText(
                online
                        ? "🟢 Online"
                        : "📴 Offline");
    }


    // ================= ASK QUESTION =================

    private void ask(String question) {

        et.setText(question);

        send();
    }


    // ================= PROCESS QUESTION =================

    private void send() {

        if (et == null || !isAdded()) {
            return;
        }

        String q = et.getText().toString().trim();

        if (q.isEmpty()) {

            Toast.makeText(
                    requireContext(),
                    isUrdu()
                            ? "براہ کرم اپنا سوال لکھیں یا بولیں"
                            : "Please type or speak your question",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        if (textToSpeech != null) {

            textToSpeech.stop();
        }

        et.setText("");

        updateOnlineStatus();

        tvVoiceStatus.setText(
                isUrdu()
                        ? "جواب تلاش کیا جا رہا ہے..."
                        : "Finding an answer...");

        tvVoiceHint.setText(q);


        // 1. Safety rules always come first

        if (SafetyRules.textHasDanger(q)
                || hasUrduDangerSigns(q)) {

            String emergencyResponse;

            if (isUrdu()) {

                emergencyResponse =
                        "خطرے کی علامات۔ "
                                + "اگر آپ کو خون آ رہا ہے، شدید درد، "
                                + "سانس لینے میں دشواری، دورے، بے ہوشی "
                                + "یا بچے کی حرکت میں کمی کی شکایت ہے "
                                + "تو فوری طبی امداد حاصل کریں۔ "
                                + "قریبی ہسپتال یا ایمرجنسی سروس سے رابطہ کریں۔";

            } else {

                emergencyResponse =
                        ResponseBuilder.emergency();
            }

            showResponse(emergencyResponse, true);

            return;
        }


        // 2. Existing local health library

        Article best = null;

        if (articles != null && !articles.isEmpty()) {

            best = LocalRetriever.best(articles, q);
        }


        // 3. No suitable article

        if (best == null) {

            String response = isUrdu()

                    ? "معذرت، محفوظ ہیلتھ لائبریری میں "
                    + "اس سوال کا مناسب جواب موجود نہیں ہے۔ "
                    + "براہ کرم کسی ماہر صحت سے مشورہ کریں۔"

                    : "Sorry, I could not find a suitable "
                    + "answer in the saved health library. "
                    + "Please consult a healthcare professional.";

            showResponse(response, false);

            return;
        }


        // 4. Existing online response

        String response;

        if (NetUtil.isOnline(requireContext())) {

            response = ResponseBuilder.online(best);

        } else {

            // 5. Existing offline response

            response = ResponseBuilder.offline(best);
        }


        // Display and speak response

        showResponse(response, false);
    }


    // ================= DISPLAY AND SPEAK RESPONSE =================

    private void showResponse(
            String response,
            boolean emergency) {

        if (response == null || response.trim().isEmpty()) {

            response = isUrdu()

                    ? "معذرت، جواب دستیاب نہیں ہے۔ "
                    + "براہ کرم ماہر صحت سے مشورہ کریں۔"

                    : "Sorry, no answer is available. "
                    + "Please consult a healthcare professional.";
        }

        lastResponse = response;

        if (emergency) {

            tvVoiceStatus.setText(
                    isUrdu()
                            ? "🚨 فوری طبی امداد"
                            : "🚨 Urgent medical care");

            tvVoiceStatus.setTextColor(
                    android.graphics.Color.parseColor("#C62828"));

        } else {

            tvVoiceStatus.setText(
                    isUrdu()
                            ? "جواب تیار ہے"
                            : "Response ready");

            tvVoiceStatus.setTextColor(
                    androidx.core.content.ContextCompat.getColor(
                            requireContext(),
                            R.color.teal_dark));
        }

        // Display answer without RecyclerView

        tvVoiceHint.setText(response);

        tvVoiceHint.setTextSize(14);

        // Automatically speak answer

        speakResponse(response);
    }


    // ================= URDU SAFETY RULES =================

    private boolean hasUrduDangerSigns(String text) {

        return text.contains("خون")
                || text.contains("شدید درد")
                || text.contains("بے ہوشی")
                || text.contains("بے ہوش")
                || text.contains("سانس لینے میں دشواری")
                || text.contains("سانس نہیں")
                || text.contains("دورے")
                || text.contains("بچے کی حرکت کم")
                || text.contains("بچے کی حرکت نہیں")
                || text.contains("شدید سر درد")
                || text.contains("دھندلا نظر")
                || text.contains("تیز بخار")
                || text.contains("خطرے کی علامات");
    }


    // ================= STOP SPEECH =================

    @Override
    public void onStop() {

        if (textToSpeech != null) {

            textToSpeech.stop();
        }

        super.onStop();
    }


    // ================= CLEANUP =================

    @Override
    public void onDestroyView() {

        if (textToSpeech != null) {

            textToSpeech.stop();

            textToSpeech.shutdown();

            textToSpeech = null;
        }

        ttsReady = false;

        et = null;

        btnMic = null;
        btnVoiceMain = null;
        btnSpeaker = null;

        tvMode = null;
        tvVoiceStatus = null;
        tvVoiceHint = null;

        rgLanguage = null;

        chip1 = null;
        chip2 = null;
        chip3 = null;
        chip4 = null;
        chip5 = null;

        super.onDestroyView();
    }
}