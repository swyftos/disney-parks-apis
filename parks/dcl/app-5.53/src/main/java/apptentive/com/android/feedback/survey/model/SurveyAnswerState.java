package apptentive.com.android.feedback.survey.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyAnswerState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lapptentive/com/android/feedback/survey/model/SurveyAnswerState;", "", "()V", "Answered", "Empty", "Skipped", "Lapptentive/com/android/feedback/survey/model/SurveyAnswerState$Answered;", "Lapptentive/com/android/feedback/survey/model/SurveyAnswerState$Empty;", "Lapptentive/com/android/feedback/survey/model/SurveyAnswerState$Skipped;", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class SurveyAnswerState {
    public /* synthetic */ SurveyAnswerState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: SurveyAnswerState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/survey/model/SurveyAnswerState$Skipped;", "Lapptentive/com/android/feedback/survey/model/SurveyAnswerState;", "()V", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Skipped extends SurveyAnswerState {
        public static final Skipped INSTANCE = new Skipped();

        private Skipped() {
            super(null);
        }
    }

    private SurveyAnswerState() {
    }

    /* JADX INFO: compiled from: SurveyAnswerState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lapptentive/com/android/feedback/survey/model/SurveyAnswerState$Empty;", "Lapptentive/com/android/feedback/survey/model/SurveyAnswerState;", "()V", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Empty extends SurveyAnswerState {
        public static final Empty INSTANCE = new Empty();

        private Empty() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SurveyAnswerState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/survey/model/SurveyAnswerState$Answered;", "Lapptentive/com/android/feedback/survey/model/SurveyAnswerState;", "answer", "Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;", "(Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;)V", "getAnswer", "()Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Answered extends SurveyAnswerState {
        private final SurveyQuestionAnswer answer;

        public static /* synthetic */ Answered copy$default(Answered answered, SurveyQuestionAnswer surveyQuestionAnswer, int i, Object obj) {
            if ((i & 1) != 0) {
                surveyQuestionAnswer = answered.answer;
            }
            return answered.copy(surveyQuestionAnswer);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SurveyQuestionAnswer getAnswer() {
            return this.answer;
        }

        public final Answered copy(SurveyQuestionAnswer answer) {
            Intrinsics.checkNotNullParameter(answer, "answer");
            return new Answered(answer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Answered) && Intrinsics.areEqual(this.answer, ((Answered) other).answer);
        }

        public int hashCode() {
            return this.answer.hashCode();
        }

        public String toString() {
            return "Answered(answer=" + this.answer + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Answered(SurveyQuestionAnswer surveyQuestionAnswer) {
            super(null);
            Intrinsics.checkNotNullParameter(surveyQuestionAnswer, "answer");
            this.answer = surveyQuestionAnswer;
        }

        public final SurveyQuestionAnswer getAnswer() {
            return this.answer;
        }
    }
}
