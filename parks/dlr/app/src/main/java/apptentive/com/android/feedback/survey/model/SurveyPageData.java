package apptentive.com.android.feedback.survey.model;

import apptentive.com.android.feedback.model.InvocationData;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001:\u0001+B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0002\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\bHÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0\bHÆ\u0003Jx\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\bHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u000bHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006,"}, d2 = {"Lapptentive/com/android/feedback/survey/model/SurveyPageData;", "", "id", "", "introductionText", "disclaimerText", "successText", "questions", "", "Lapptentive/com/android/feedback/survey/model/SurveyQuestion;", "pageIndicatorValue", "", "advanceActionLabel", "invocations", "Lapptentive/com/android/feedback/model/InvocationData;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)V", "getAdvanceActionLabel", "()Ljava/lang/String;", "getDisclaimerText", "getId", "getIntroductionText", "getInvocations", "()Ljava/util/List;", "getPageIndicatorValue", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getQuestions", "getSuccessText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)Lapptentive/com/android/feedback/survey/model/SurveyPageData;", "equals", "", "other", "hashCode", "toString", "PageIndicatorStatus", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SurveyPageData {

    @Nullable
    private final String advanceActionLabel;

    @Nullable
    private final String disclaimerText;

    @NotNull
    private final String id;

    @Nullable
    private final String introductionText;

    @NotNull
    private final List<InvocationData> invocations;

    @Nullable
    private final Integer pageIndicatorValue;

    @NotNull
    private final List<SurveyQuestion<?>> questions;

    @Nullable
    private final String successText;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lapptentive/com/android/feedback/survey/model/SurveyPageData$PageIndicatorStatus;", "", "(Ljava/lang/String;I)V", "toInt", "", "()Ljava/lang/Integer;", "HIDE", "SHOW_NO_PROGRESS", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum PageIndicatorStatus {
        HIDE,
        SHOW_NO_PROGRESS;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[PageIndicatorStatus.values().length];
                try {
                    iArr[PageIndicatorStatus.HIDE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PageIndicatorStatus.SHOW_NO_PROGRESS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Nullable
        public final Integer toInt() throws NoWhenBranchMatchedException {
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return null;
            }
            if (i == 2) {
                return -1;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SurveyPageData(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull List<? extends SurveyQuestion<?>> list, @Nullable Integer num, @Nullable String str5, @NotNull List<InvocationData> list2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(list, "questions");
        Intrinsics.checkNotNullParameter(list2, "invocations");
        this.id = str;
        this.introductionText = str2;
        this.disclaimerText = str3;
        this.successText = str4;
        this.questions = list;
        this.pageIndicatorValue = num;
        this.advanceActionLabel = str5;
        this.invocations = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SurveyPageData copy$default(SurveyPageData surveyPageData, String str, String str2, String str3, String str4, List list, Integer num, String str5, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = surveyPageData.id;
        }
        if ((i & 2) != 0) {
            str2 = surveyPageData.introductionText;
        }
        if ((i & 4) != 0) {
            str3 = surveyPageData.disclaimerText;
        }
        if ((i & 8) != 0) {
            str4 = surveyPageData.successText;
        }
        if ((i & 16) != 0) {
            list = surveyPageData.questions;
        }
        if ((i & 32) != 0) {
            num = surveyPageData.pageIndicatorValue;
        }
        if ((i & 64) != 0) {
            str5 = surveyPageData.advanceActionLabel;
        }
        if ((i & 128) != 0) {
            list2 = surveyPageData.invocations;
        }
        String str6 = str5;
        List list3 = list2;
        List list4 = list;
        Integer num2 = num;
        return surveyPageData.copy(str, str2, str3, str4, list4, num2, str6, list3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIntroductionText() {
        return this.introductionText;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisclaimerText() {
        return this.disclaimerText;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSuccessText() {
        return this.successText;
    }

    @NotNull
    public final List<SurveyQuestion<?>> component5() {
        return this.questions;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getPageIndicatorValue() {
        return this.pageIndicatorValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAdvanceActionLabel() {
        return this.advanceActionLabel;
    }

    @NotNull
    public final List<InvocationData> component8() {
        return this.invocations;
    }

    @NotNull
    public final SurveyPageData copy(@NotNull String id2, @Nullable String introductionText, @Nullable String disclaimerText, @Nullable String successText, @NotNull List<? extends SurveyQuestion<?>> questions, @Nullable Integer pageIndicatorValue, @Nullable String advanceActionLabel, @NotNull List<InvocationData> invocations) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(questions, "questions");
        Intrinsics.checkNotNullParameter(invocations, "invocations");
        return new SurveyPageData(id2, introductionText, disclaimerText, successText, questions, pageIndicatorValue, advanceActionLabel, invocations);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyPageData)) {
            return false;
        }
        SurveyPageData surveyPageData = (SurveyPageData) other;
        return Intrinsics.areEqual(this.id, surveyPageData.id) && Intrinsics.areEqual(this.introductionText, surveyPageData.introductionText) && Intrinsics.areEqual(this.disclaimerText, surveyPageData.disclaimerText) && Intrinsics.areEqual(this.successText, surveyPageData.successText) && Intrinsics.areEqual(this.questions, surveyPageData.questions) && Intrinsics.areEqual(this.pageIndicatorValue, surveyPageData.pageIndicatorValue) && Intrinsics.areEqual(this.advanceActionLabel, surveyPageData.advanceActionLabel) && Intrinsics.areEqual(this.invocations, surveyPageData.invocations);
    }

    @Nullable
    public final String getAdvanceActionLabel() {
        return this.advanceActionLabel;
    }

    @Nullable
    public final String getDisclaimerText() {
        return this.disclaimerText;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getIntroductionText() {
        return this.introductionText;
    }

    @NotNull
    public final List<InvocationData> getInvocations() {
        return this.invocations;
    }

    @Nullable
    public final Integer getPageIndicatorValue() {
        return this.pageIndicatorValue;
    }

    @NotNull
    public final List<SurveyQuestion<?>> getQuestions() {
        return this.questions;
    }

    @Nullable
    public final String getSuccessText() {
        return this.successText;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.introductionText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.disclaimerText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.successText;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.questions.hashCode()) * 31;
        Integer num = this.pageIndicatorValue;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.advanceActionLabel;
        return ((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.invocations.hashCode();
    }

    @NotNull
    public String toString() {
        return "SurveyPageData(id=" + this.id + ", introductionText=" + this.introductionText + ", disclaimerText=" + this.disclaimerText + ", successText=" + this.successText + ", questions=" + this.questions + ", pageIndicatorValue=" + this.pageIndicatorValue + ", advanceActionLabel=" + this.advanceActionLabel + ", invocations=" + this.invocations + ')';
    }
}
