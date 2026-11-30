package apptentive.com.android.feedback.survey.model;

import apptentive.com.android.feedback.notifications.NotificationUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB[\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0002H\u0014J\u0010\u0010\u001b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0002H\u0014J\b\u0010\u001c\u001a\u00020\u0004H\u0016R\u0011\u0010\u000f\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, d2 = {"Lapptentive/com/android/feedback/survey/model/SingleLineQuestion;", "Lapptentive/com/android/feedback/survey/model/SurveyQuestion;", "Lapptentive/com/android/feedback/survey/model/SingleLineQuestion$Answer;", "id", "", NotificationUtils.TITLE_DEFAULT, "validationError", "required", "", "requiredText", "instructionsText", "freeFormHint", "multiline", "answer", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLapptentive/com/android/feedback/survey/model/SingleLineQuestion$Answer;)V", "answerString", "getAnswerString", "()Ljava/lang/String;", "getFreeFormHint", "getMultiline", "()Z", "equals", "other", "", "hashCode", "", "isAnswered", "isValidAnswer", "toString", "Answer", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SingleLineQuestion extends SurveyQuestion<Answer> {

    /* JADX INFO: renamed from: freeFormHint, reason: from kotlin metadata and from toString */
    @Nullable
    private final String freeformHint;
    private final boolean multiline;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/feedback/survey/model/SingleLineQuestion$Answer;", "Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;", "value", "", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Answer implements SurveyQuestionAnswer {

        @NotNull
        private final String value;

        /* JADX WARN: Illegal instructions before constructor call */
        public Answer() {
            String str = null;
            this(str, 1, str);
        }

        public static /* synthetic */ Answer copy$default(Answer answer, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = answer.value;
            }
            return answer.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final Answer copy(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new Answer(value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Answer) && Intrinsics.areEqual(this.value, ((Answer) other).value);
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Answer(value=" + this.value + ')';
        }

        public Answer(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this.value = str;
        }

        public /* synthetic */ Answer(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str);
        }
    }

    public /* synthetic */ SingleLineQuestion(String str, String str2, String str3, boolean z, String str4, String str5, String str6, boolean z2, Answer answer, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, z, str4, str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? false : z2, (i & 256) != 0 ? null : answer);
    }

    @Override // apptentive.com.android.feedback.survey.model.SurveyQuestion
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SingleLineQuestion) || !super.equals(other)) {
            return false;
        }
        SingleLineQuestion singleLineQuestion = (SingleLineQuestion) other;
        return Intrinsics.areEqual(this.freeformHint, singleLineQuestion.freeformHint) && this.multiline == singleLineQuestion.multiline;
    }

    @NotNull
    public final String getAnswerString() {
        return getAnswer().getValue();
    }

    @Nullable
    /* JADX INFO: renamed from: getFreeFormHint, reason: from getter */
    public final String getFreeformHint() {
        return this.freeformHint;
    }

    public final boolean getMultiline() {
        return this.multiline;
    }

    @Override // apptentive.com.android.feedback.survey.model.SurveyQuestion
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.freeformHint;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.multiline);
    }

    @Override // apptentive.com.android.feedback.survey.model.SurveyQuestion
    @NotNull
    public String toString() {
        return "SingleLineQuestion(id='" + getId() + "', title='" + getTitle() + "', isRequired=" + getIsRequired() + ", requiredText=" + getRequiredText() + ", instructionsText=" + getInstructionsText() + ", validationError='" + getValidationError() + "', freeformHint=" + this.freeformHint + ", multiline=" + this.multiline + ", answer=" + getAnswerString() + ')';
    }

    public SingleLineQuestion(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @Nullable String str4, @Nullable String str5, @Nullable String str6, boolean z2, @Nullable Answer answer) {
        Answer answer2;
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, NotificationUtils.TITLE_DEFAULT);
        Intrinsics.checkNotNullParameter(str3, "validationError");
        if (answer == null) {
            String str7 = null;
            answer2 = new Answer(str7, 1, str7);
        } else {
            answer2 = answer;
        }
        super(str, str2, z, str4, str5, str3, answer2);
        this.freeformHint = str6;
        this.multiline = z2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // apptentive.com.android.feedback.survey.model.SurveyQuestion
    public boolean isAnswered(@NotNull Answer answer) {
        Intrinsics.checkNotNullParameter(answer, "answer");
        return !StringsKt.isBlank(answer.getValue());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // apptentive.com.android.feedback.survey.model.SurveyQuestion
    public boolean isValidAnswer(@NotNull Answer answer) {
        Intrinsics.checkNotNullParameter(answer, "answer");
        return !StringsKt.isBlank(answer.getValue());
    }
}
