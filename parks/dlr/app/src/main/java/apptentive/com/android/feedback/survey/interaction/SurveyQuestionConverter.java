package apptentive.com.android.feedback.survey.interaction;

import apptentive.com.android.feedback.survey.model.SurveyQuestion;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005j\u0002`\u00072\u0006\u0010\b\u001a\u00020\u0006H&¨\u0006\t"}, d2 = {"Lapptentive/com/android/feedback/survey/interaction/SurveyQuestionConverter;", "", "convert", "Lapptentive/com/android/feedback/survey/model/SurveyQuestion;", "config", "", "", "Lapptentive/com/android/feedback/survey/interaction/SurveyQuestionConfiguration;", "requiredTextMessage", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface SurveyQuestionConverter {
    @NotNull
    SurveyQuestion<?> convert(@NotNull Map<String, ? extends Object> config, @NotNull String requiredTextMessage);
}
