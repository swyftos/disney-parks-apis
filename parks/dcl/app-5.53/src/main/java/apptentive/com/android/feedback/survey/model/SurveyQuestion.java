package apptentive.com.android.feedback.survey.model;

import apptentive.com.android.feedback.survey.model.SurveyQuestionAnswer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyQuestion.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0006\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003BA\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00028\u0000¢\u0006\u0002\u0010\rJ\u0013\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0003H\u0096\u0002J\b\u0010\"\u001a\u00020#H\u0016J\u0015\u0010$\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u0000H$¢\u0006\u0002\u0010%J\u0015\u0010&\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u0000H$¢\u0006\u0002\u0010%J\b\u0010'\u001a\u00020\u0005H\u0016J\u0015\u0010(\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010%R\u001c\u0010\f\u001a\u00028\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001b¨\u0006)"}, d2 = {"Lapptentive/com/android/feedback/survey/model/SurveyQuestion;", "Answer", "Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;", "", "id", "", "title", "isRequired", "", "requiredText", "instructionsText", "validationError", "answer", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;)V", "getAnswer", "()Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;", "setAnswer", "(Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;)V", "Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;", "canSubmitOptionalQuestion", "getCanSubmitOptionalQuestion", "()Z", "hasAnswer", "getHasAnswer", "hasValidAnswer", "getHasValidAnswer", "getId", "()Ljava/lang/String;", "getInstructionsText", "getRequiredText", "getTitle", "getValidationError", "equals", "other", "hashCode", "", "isAnswered", "(Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;)Z", "isValidAnswer", "toString", "validateOptionalQuestion", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class SurveyQuestion<Answer extends SurveyQuestionAnswer> {
    private Answer answer;
    private final String id;
    private final String instructionsText;
    private final boolean isRequired;
    private final String requiredText;
    private final String title;
    private final String validationError;

    protected abstract boolean isAnswered(Answer answer);

    protected abstract boolean isValidAnswer(Answer answer);

    protected boolean validateOptionalQuestion(Answer answer) {
        Intrinsics.checkNotNullParameter(answer, "answer");
        return true;
    }

    public SurveyQuestion(String str, String str2, boolean z, String str3, String str4, String str5, Answer answer) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str5, "validationError");
        Intrinsics.checkNotNullParameter(answer, "answer");
        this.id = str;
        this.title = str2;
        this.isRequired = z;
        this.requiredText = str3;
        this.instructionsText = str4;
        this.validationError = str5;
        this.answer = answer;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: isRequired, reason: from getter */
    public final boolean getIsRequired() {
        return this.isRequired;
    }

    public final String getRequiredText() {
        return this.requiredText;
    }

    public final String getInstructionsText() {
        return this.instructionsText;
    }

    public final String getValidationError() {
        return this.validationError;
    }

    public final Answer getAnswer() {
        return this.answer;
    }

    public final void setAnswer(Answer answer) {
        Intrinsics.checkNotNullParameter(answer, "<set-?>");
        this.answer = answer;
    }

    public final boolean getHasValidAnswer() {
        return isValidAnswer(this.answer);
    }

    public final boolean getCanSubmitOptionalQuestion() {
        return validateOptionalQuestion(this.answer);
    }

    public final boolean getHasAnswer() {
        return isAnswered(this.answer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyQuestion)) {
            return false;
        }
        SurveyQuestion surveyQuestion = (SurveyQuestion) other;
        return Intrinsics.areEqual(this.id, surveyQuestion.id) && Intrinsics.areEqual(this.title, surveyQuestion.title) && this.isRequired == surveyQuestion.isRequired && Intrinsics.areEqual(this.requiredText, surveyQuestion.requiredText) && Intrinsics.areEqual(this.instructionsText, surveyQuestion.instructionsText) && Intrinsics.areEqual(this.validationError, surveyQuestion.validationError) && Intrinsics.areEqual(this.answer, surveyQuestion.answer);
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + Boolean.hashCode(this.isRequired)) * 31;
        String str = this.requiredText;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.instructionsText;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.validationError.hashCode()) * 31) + this.answer.hashCode();
    }

    public String toString() {
        return "SurveyQuestion(id='" + this.id + "', title='" + this.title + "', isRequired=" + this.isRequired + ", requiredText=" + this.requiredText + ", instructionsText=" + this.instructionsText + ", validationError='" + this.validationError + "', answer=" + this.answer + ')';
    }
}
