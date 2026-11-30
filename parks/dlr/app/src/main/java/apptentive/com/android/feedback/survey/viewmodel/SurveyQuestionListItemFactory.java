package apptentive.com.android.feedback.survey.viewmodel;

import apptentive.com.android.feedback.survey.model.SurveyQuestion;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b`\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItemFactory;", "", "createListItem", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem;", "question", "Lapptentive/com/android/feedback/survey/model/SurveyQuestion;", "showInvalid", "", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface SurveyQuestionListItemFactory {
    @NotNull
    SurveyQuestionListItem createListItem(@NotNull SurveyQuestion<?> question, boolean showInvalid);
}
