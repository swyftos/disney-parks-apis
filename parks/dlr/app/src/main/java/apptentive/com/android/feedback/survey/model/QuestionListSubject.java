package apptentive.com.android.feedback.survey.model;

import apptentive.com.android.core.i;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\b\u0000\u0018\u00002\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00020\u0001B\u0019\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\b\u001a\u00020\u00072\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002¢\u0006\u0004\b\b\u0010\u0006J)\u0010\u000e\u001a\u00020\u0007\"\b\b\u0000\u0010\n*\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lapptentive/com/android/feedback/survey/model/QuestionListSubject;", "Lapptentive/com/android/core/i;", "", "Lapptentive/com/android/feedback/survey/model/SurveyQuestion;", "questions", "<init>", "(Ljava/util/List;)V", "", "updateCachedList", "Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;", "T", "", "questionId", "answer", "updateAnswer", "(Ljava/lang/String;Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;)V", "", "cachedList", "Ljava/util/List;", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class QuestionListSubject extends i<List<? extends SurveyQuestion<?>>> {

    @NotNull
    private List<SurveyQuestion<?>> cachedList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuestionListSubject(@NotNull List<? extends SurveyQuestion<?>> list) {
        super(CollectionsKt.emptyList());
        Intrinsics.checkNotNullParameter(list, "questions");
        List<SurveyQuestion<?>> mutableList = CollectionsKt.toMutableList(list);
        this.cachedList = mutableList;
        setValue(mutableList);
    }

    public final <T extends SurveyQuestionAnswer> void updateAnswer(@NotNull String questionId, @NotNull T answer) {
        Intrinsics.checkNotNullParameter(questionId, "questionId");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Iterator<SurveyQuestion<?>> it = this.cachedList.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getId(), questionId)) {
                SurveyQuestion<?> surveyQuestion = this.cachedList.get(i);
                Intrinsics.checkNotNull(surveyQuestion, "null cannot be cast to non-null type apptentive.com.android.feedback.survey.model.SurveyQuestion<T of apptentive.com.android.feedback.survey.model.QuestionListSubject.updateAnswer>");
                surveyQuestion.setAnswer(answer);
                setValue(this.cachedList);
            }
            i++;
        }
        i = -1;
        SurveyQuestion<?> surveyQuestion2 = this.cachedList.get(i);
        Intrinsics.checkNotNull(surveyQuestion2, "null cannot be cast to non-null type apptentive.com.android.feedback.survey.model.SurveyQuestion<T of apptentive.com.android.feedback.survey.model.QuestionListSubject.updateAnswer>");
        surveyQuestion2.setAnswer(answer);
        setValue(this.cachedList);
    }

    public final void updateCachedList(@NotNull List<? extends SurveyQuestion<?>> questions) {
        Intrinsics.checkNotNullParameter(questions, "questions");
        this.cachedList = CollectionsKt.toMutableList(questions);
    }
}
