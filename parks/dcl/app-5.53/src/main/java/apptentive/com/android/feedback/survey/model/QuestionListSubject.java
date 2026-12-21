package apptentive.com.android.feedback.survey.model;

import apptentive.com.android.core.BehaviorSubject;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuestionListSubject.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00020\u0001B\u0017\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002¢\u0006\u0002\u0010\u0005J'\u0010\b\u001a\u00020\t\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u0002H\nH\u0007¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\t2\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002R\u0018\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/survey/model/QuestionListSubject;", "Lapptentive/com/android/core/BehaviorSubject;", "", "Lapptentive/com/android/feedback/survey/model/SurveyQuestion;", "questions", "(Ljava/util/List;)V", "cachedList", "", "updateAnswer", "", "T", "Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;", "questionId", "", "answer", "(Ljava/lang/String;Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;)V", "updateCachedList", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class QuestionListSubject extends BehaviorSubject<List<? extends SurveyQuestion<?>>> {
    private List<SurveyQuestion<?>> cachedList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuestionListSubject(List<? extends SurveyQuestion<?>> list) {
        super(CollectionsKt.emptyList());
        Intrinsics.checkNotNullParameter(list, "questions");
        List<SurveyQuestion<?>> mutableList = CollectionsKt.toMutableList(list);
        this.cachedList = mutableList;
        setValue(mutableList);
    }

    public final void updateCachedList(List<? extends SurveyQuestion<?>> questions) {
        Intrinsics.checkNotNullParameter(questions, "questions");
        this.cachedList = CollectionsKt.toMutableList(questions);
    }

    public final <T extends SurveyQuestionAnswer> void updateAnswer(String questionId, T answer) {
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
}
