package apptentive.com.android.feedback.survey.model;

import apptentive.com.android.feedback.notifications.NotificationUtils;
import apptentive.com.android.feedback.survey.model.SurveyQuestionAnswer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0006\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003BA\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00028\u0000¢\u0006\u0002\u0010\rJ\u0013\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0003H\u0096\u0002J\b\u0010\"\u001a\u00020#H\u0016J\u0015\u0010$\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u0000H$¢\u0006\u0002\u0010%J\u0015\u0010&\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u0000H$¢\u0006\u0002\u0010%J\b\u0010'\u001a\u00020\u0005H\u0016J\u0015\u0010(\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010%R\u001c\u0010\f\u001a\u00028\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001b¨\u0006)"}, d2 = {"Lapptentive/com/android/feedback/survey/model/SurveyQuestion;", "Answer", "Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;", "", "id", "", NotificationUtils.TITLE_DEFAULT, "isRequired", "", "requiredText", "instructionsText", "validationError", "answer", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;)V", "getAnswer", "()Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;", "setAnswer", "(Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;)V", "Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;", "canSubmitOptionalQuestion", "getCanSubmitOptionalQuestion", "()Z", "hasAnswer", "getHasAnswer", "hasValidAnswer", "getHasValidAnswer", "getId", "()Ljava/lang/String;", "getInstructionsText", "getRequiredText", "getTitle", "getValidationError", "equals", "other", "hashCode", "", "isAnswered", "(Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;)Z", "isValidAnswer", "toString", "validateOptionalQuestion", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class SurveyQuestion<Answer extends SurveyQuestionAnswer> {

    @NotNull
    private Answer answer;

    @NotNull
    private final String id;

    @Nullable
    private final String instructionsText;
    private final boolean isRequired;

    @Nullable
    private final String requiredText;

    @NotNull
    private final String title;

    @NotNull
    private final String validationError;

    public SurveyQuestion(@NotNull String str, @NotNull String str2, boolean z, @Nullable String str3, @Nullable String str4, @NotNull String str5, @NotNull Answer answer) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, NotificationUtils.TITLE_DEFAULT);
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

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyQuestion)) {
            return false;
        }
        SurveyQuestion surveyQuestion = (SurveyQuestion) other;
        return Intrinsics.areEqual(this.id, surveyQuestion.id) && Intrinsics.areEqual(this.title, surveyQuestion.title) && this.isRequired == surveyQuestion.isRequired && Intrinsics.areEqual(this.requiredText, surveyQuestion.requiredText) && Intrinsics.areEqual(this.instructionsText, surveyQuestion.instructionsText) && Intrinsics.areEqual(this.validationError, surveyQuestion.validationError) && Intrinsics.areEqual(this.answer, surveyQuestion.answer);
    }

    @NotNull
    public final Answer getAnswer() {
        return this.answer;
    }

    public final boolean getCanSubmitOptionalQuestion() {
        return validateOptionalQuestion(this.answer);
    }

    public final boolean getHasAnswer() {
        return isAnswered(this.answer);
    }

    public final boolean getHasValidAnswer() {
        return isValidAnswer(this.answer);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getInstructionsText() {
        return this.instructionsText;
    }

    @Nullable
    public final String getRequiredText() {
        return this.requiredText;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getValidationError() {
        return this.validationError;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + Boolean.hashCode(this.isRequired)) * 31;
        String str = this.requiredText;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.instructionsText;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.validationError.hashCode()) * 31) + this.answer.hashCode();
    }

    protected abstract boolean isAnswered(@NotNull Answer answer);

    /* JADX INFO: renamed from: isRequired, reason: from getter */
    public final boolean getIsRequired() {
        return this.isRequired;
    }

    protected abstract boolean isValidAnswer(@NotNull Answer answer);

    public final void setAnswer(@NotNull Answer answer) {
        Intrinsics.checkNotNullParameter(answer, "<set-?>");
        this.answer = answer;
    }

    @NotNull
    public String toString() {
        return "SurveyQuestion(id='" + this.id + "', title='" + this.title + "', isRequired=" + this.isRequired + ", requiredText=" + this.requiredText + ", instructionsText=" + this.instructionsText + ", validationError='" + this.validationError + "', answer=" + this.answer + ')';
    }

    protected boolean validateOptionalQuestion(@NotNull Answer answer) {
        Intrinsics.checkNotNullParameter(answer, "answer");
        return true;
    }
}
