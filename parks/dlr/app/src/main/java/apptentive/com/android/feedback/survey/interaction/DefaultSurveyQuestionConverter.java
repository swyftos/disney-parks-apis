package apptentive.com.android.feedback.survey.interaction;

import apptentive.com.android.feedback.survey.model.MultiChoiceQuestion;
import apptentive.com.android.feedback.survey.model.RangeQuestion;
import apptentive.com.android.feedback.survey.model.SingleLineQuestion;
import apptentive.com.android.feedback.survey.model.SurveyQuestion;
import apptentive.com.android.feedback.utils.StreamSearcher;
import fb.h;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00042\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006j\u0002`\t2\u0006\u0010\n\u001a\u00020\u0007H\u0016J\u001e\u0010\u000b\u001a\u00020\f2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0002¨\u0006\u000f"}, d2 = {"Lapptentive/com/android/feedback/survey/interaction/DefaultSurveyQuestionConverter;", "Lapptentive/com/android/feedback/survey/interaction/SurveyQuestionConverter;", "()V", "convert", "Lapptentive/com/android/feedback/survey/model/SurveyQuestion;", "config", "", "", "", "Lapptentive/com/android/feedback/survey/interaction/SurveyQuestionConfiguration;", "requiredTextMessage", "convertAnswerChoices", "Lapptentive/com/android/feedback/survey/model/MultiChoiceQuestion$AnswerChoiceConfiguration;", "configuration", "Companion", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultSurveyQuestionConverter implements SurveyQuestionConverter {
    private static final int DEFAULT_RANGE_MAX = 10;
    private static final int DEFAULT_RANGE_MIN = 0;

    private final MultiChoiceQuestion.AnswerChoiceConfiguration convertAnswerChoices(Map<String, ? extends Object> configuration) {
        return new MultiChoiceQuestion.AnswerChoiceConfiguration(MultiChoiceQuestion.ChoiceType.INSTANCE.tryParse(h.l(configuration, "type", null, 2, null)), h.c(configuration, "id"), h.c(configuration, "value"), h.l(configuration, "hint", null, 2, null));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x006e, code lost:
    
        if (r1.equals("multiselect") != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0079, code lost:
    
        if (r1.equals("multichoice") != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007b, code lost:
    
        r11 = fb.h.f(r17, "min_selections", 1);
        r2 = fb.h.f(r17, "max_selections", 1);
        r10 = kotlin.jvm.internal.Intrinsics.areEqual(r1, "multiselect");
        r0 = fb.h.a(r17, "answer_choices");
        r9 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(r0, apptentive.com.android.feedback.survey.interaction.DefaultSurveyQuestionConverter.DEFAULT_RANGE_MAX));
        r0 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a5, code lost:
    
        if (r0.hasNext() == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a7, code lost:
    
        r1 = r0.next();
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
        r9.add(convertAnswerChoices((java.util.Map) r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00c7, code lost:
    
        return new apptentive.com.android.feedback.survey.model.MultiChoiceQuestion(r3, r4, r5, r6, r2, r9, r9, r10, r11, r2, null, apptentive.com.android.feedback.utils.StreamSearcher.MAX_PATTERN_LENGTH, null);
     */
    @Override // apptentive.com.android.feedback.survey.interaction.SurveyQuestionConverter
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SurveyQuestion<?> convert(@NotNull Map<String, ? extends Object> config, @NotNull String requiredTextMessage) {
        Intrinsics.checkNotNullParameter(config, "config");
        String str = requiredTextMessage;
        Intrinsics.checkNotNullParameter(str, "requiredTextMessage");
        String strC = h.c(config, "id");
        String strC2 = h.c(config, "value");
        String strC3 = h.c(config, "type");
        String strC4 = h.c(config, "error_message");
        boolean zD = h.d(config, "required", false);
        if (!zD) {
            str = null;
        }
        String strL = h.l(config, "instructions", null, 2, null);
        switch (strC3.hashCode()) {
            case 108280125:
                String str2 = str;
                if (strC3.equals("range")) {
                    return new RangeQuestion(strC, strC2, strC4, zD, str2, strL, h.f(config, "min", 0), h.f(config, "max", DEFAULT_RANGE_MAX), h.l(config, "min_label", null, 2, null), h.l(config, "max_label", null, 2, null), null, StreamSearcher.MAX_PATTERN_LENGTH, null);
                }
                throw new IllegalArgumentException("Unsupported question type: " + strC3);
            case 186885146:
                break;
            case 642087797:
                break;
            case 914346044:
                if (strC3.equals("singleline")) {
                    return new SingleLineQuestion(strC, strC2, strC4, zD, str, strL, h.l(config, "freeform_hint", null, 2, null), h.e(config, "multiline", false, 2, null), null, 256, null);
                }
                throw new IllegalArgumentException("Unsupported question type: " + strC3);
            default:
                throw new IllegalArgumentException("Unsupported question type: " + strC3);
        }
    }
}
