package apptentive.com.android.feedback.survey.model;

import apptentive.com.android.feedback.notifications.NotificationUtils;
import apptentive.com.android.feedback.utils.StreamSearcher;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0011J\u0013\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0096\u0002J\b\u0010\u001e\u001a\u00020\fH\u0016J\u0010\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0002H\u0014J\u0010\u0010 \u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0002H\u0014R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\""}, d2 = {"Lapptentive/com/android/feedback/survey/model/RangeQuestion;", "Lapptentive/com/android/feedback/survey/model/SurveyQuestion;", "Lapptentive/com/android/feedback/survey/model/RangeQuestion$Answer;", "id", "", NotificationUtils.TITLE_DEFAULT, "validationError", "required", "", "requiredText", "instructionsText", "min", "", "max", "minLabel", "maxLabel", "answer", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Lapptentive/com/android/feedback/survey/model/RangeQuestion$Answer;)V", "getMax", "()I", "getMaxLabel", "()Ljava/lang/String;", "getMin", "getMinLabel", "selectedValue", "getSelectedValue", "()Ljava/lang/Integer;", "equals", "other", "", "hashCode", "isAnswered", "isValidAnswer", "Answer", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RangeQuestion extends SurveyQuestion<Answer> {
    private final int max;

    @Nullable
    private final String maxLabel;
    private final int min;

    @Nullable
    private final String minLabel;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Lapptentive/com/android/feedback/survey/model/RangeQuestion$Answer;", "Lapptentive/com/android/feedback/survey/model/SurveyQuestionAnswer;", "selectedIndex", "", "(Ljava/lang/Integer;)V", "getSelectedIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lapptentive/com/android/feedback/survey/model/RangeQuestion$Answer;", "equals", "", "other", "", "hashCode", "toString", "", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Answer implements SurveyQuestionAnswer {

        @Nullable
        private final Integer selectedIndex;

        /* JADX WARN: Illegal instructions before constructor call */
        public Answer() {
            Integer num = null;
            this(num, 1, num);
        }

        public static /* synthetic */ Answer copy$default(Answer answer, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                num = answer.selectedIndex;
            }
            return answer.copy(num);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getSelectedIndex() {
            return this.selectedIndex;
        }

        @NotNull
        public final Answer copy(@Nullable Integer selectedIndex) {
            return new Answer(selectedIndex);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Answer) && Intrinsics.areEqual(this.selectedIndex, ((Answer) other).selectedIndex);
        }

        @Nullable
        public final Integer getSelectedIndex() {
            return this.selectedIndex;
        }

        public int hashCode() {
            Integer num = this.selectedIndex;
            if (num == null) {
                return 0;
            }
            return num.hashCode();
        }

        @NotNull
        public String toString() {
            return "Answer(selectedIndex=" + this.selectedIndex + ')';
        }

        public Answer(@Nullable Integer num) {
            this.selectedIndex = num;
        }

        public /* synthetic */ Answer(Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num);
        }
    }

    public /* synthetic */ RangeQuestion(String str, String str2, String str3, boolean z, String str4, String str5, int i, int i2, String str6, String str7, Answer answer, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, z, str4, str5, i, i2, (i3 & 256) != 0 ? null : str6, (i3 & 512) != 0 ? null : str7, (i3 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? null : answer);
    }

    @Override // apptentive.com.android.feedback.survey.model.SurveyQuestion
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RangeQuestion) || !super.equals(other)) {
            return false;
        }
        RangeQuestion rangeQuestion = (RangeQuestion) other;
        return this.min == rangeQuestion.min && this.max == rangeQuestion.max && Intrinsics.areEqual(this.minLabel, rangeQuestion.minLabel) && Intrinsics.areEqual(this.maxLabel, rangeQuestion.maxLabel);
    }

    public final int getMax() {
        return this.max;
    }

    @Nullable
    public final String getMaxLabel() {
        return this.maxLabel;
    }

    public final int getMin() {
        return this.min;
    }

    @Nullable
    public final String getMinLabel() {
        return this.minLabel;
    }

    @Nullable
    public final Integer getSelectedValue() {
        return getAnswer().getSelectedIndex();
    }

    @Override // apptentive.com.android.feedback.survey.model.SurveyQuestion
    public int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + this.min) * 31) + this.max) * 31;
        String str = this.minLabel;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.maxLabel;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public RangeQuestion(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @Nullable String str4, @Nullable String str5, int i, int i2, @Nullable String str6, @Nullable String str7, @Nullable Answer answer) {
        Answer answer2;
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, NotificationUtils.TITLE_DEFAULT);
        Intrinsics.checkNotNullParameter(str3, "validationError");
        if (answer == null) {
            Integer num = null;
            answer2 = new Answer(num, 1, num);
        } else {
            answer2 = answer;
        }
        super(str, str2, z, str4, str5, str3, answer2);
        this.min = i;
        this.max = i2;
        this.minLabel = str6;
        this.maxLabel = str7;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // apptentive.com.android.feedback.survey.model.SurveyQuestion
    public boolean isAnswered(@NotNull Answer answer) {
        Intrinsics.checkNotNullParameter(answer, "answer");
        return answer.getSelectedIndex() != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // apptentive.com.android.feedback.survey.model.SurveyQuestion
    public boolean isValidAnswer(@NotNull Answer answer) {
        Intrinsics.checkNotNullParameter(answer, "answer");
        IntRange intRange = new IntRange(this.min, this.max);
        Integer selectedIndex = answer.getSelectedIndex();
        return selectedIndex != null && intRange.contains(selectedIndex.intValue());
    }
}
