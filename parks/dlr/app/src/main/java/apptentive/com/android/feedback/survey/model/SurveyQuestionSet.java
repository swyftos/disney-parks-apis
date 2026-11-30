package apptentive.com.android.feedback.survey.model;

import apptentive.com.android.feedback.model.InvocationData;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u001e\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bj\u0002`\t0\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J!\u0010\u0018\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bj\u0002`\t0\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\fHÆ\u0003JY\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052 \b\u0002\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bj\u0002`\t0\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R)\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bj\u0002`\t0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lapptentive/com/android/feedback/survey/model/SurveyQuestionSet;", "", "id", "", "invokes", "", "Lapptentive/com/android/feedback/model/InvocationData;", "questions", "", "Lapptentive/com/android/feedback/survey/interaction/SurveyQuestionConfiguration;", "buttonText", "shouldContinue", "", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V", "getButtonText", "()Ljava/lang/String;", "getId", "getInvokes", "()Ljava/util/List;", "getQuestions", "getShouldContinue", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SurveyQuestionSet {

    @NotNull
    private final String buttonText;

    @NotNull
    private final String id;

    @NotNull
    private final List<InvocationData> invokes;

    @NotNull
    private final List<Map<String, Object>> questions;
    private final boolean shouldContinue;

    /* JADX WARN: Multi-variable type inference failed */
    public SurveyQuestionSet(@NotNull String str, @NotNull List<InvocationData> list, @NotNull List<? extends Map<String, ? extends Object>> list2, @NotNull String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(list, "invokes");
        Intrinsics.checkNotNullParameter(list2, "questions");
        Intrinsics.checkNotNullParameter(str2, "buttonText");
        this.id = str;
        this.invokes = list;
        this.questions = list2;
        this.buttonText = str2;
        this.shouldContinue = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SurveyQuestionSet copy$default(SurveyQuestionSet surveyQuestionSet, String str, List list, List list2, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = surveyQuestionSet.id;
        }
        if ((i & 2) != 0) {
            list = surveyQuestionSet.invokes;
        }
        if ((i & 4) != 0) {
            list2 = surveyQuestionSet.questions;
        }
        if ((i & 8) != 0) {
            str2 = surveyQuestionSet.buttonText;
        }
        if ((i & 16) != 0) {
            z = surveyQuestionSet.shouldContinue;
        }
        boolean z2 = z;
        List list3 = list2;
        return surveyQuestionSet.copy(str, list, list3, str2, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<InvocationData> component2() {
        return this.invokes;
    }

    @NotNull
    public final List<Map<String, Object>> component3() {
        return this.questions;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShouldContinue() {
        return this.shouldContinue;
    }

    @NotNull
    public final SurveyQuestionSet copy(@NotNull String id2, @NotNull List<InvocationData> invokes, @NotNull List<? extends Map<String, ? extends Object>> questions, @NotNull String buttonText, boolean shouldContinue) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(invokes, "invokes");
        Intrinsics.checkNotNullParameter(questions, "questions");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        return new SurveyQuestionSet(id2, invokes, questions, buttonText, shouldContinue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyQuestionSet)) {
            return false;
        }
        SurveyQuestionSet surveyQuestionSet = (SurveyQuestionSet) other;
        return Intrinsics.areEqual(this.id, surveyQuestionSet.id) && Intrinsics.areEqual(this.invokes, surveyQuestionSet.invokes) && Intrinsics.areEqual(this.questions, surveyQuestionSet.questions) && Intrinsics.areEqual(this.buttonText, surveyQuestionSet.buttonText) && this.shouldContinue == surveyQuestionSet.shouldContinue;
    }

    @NotNull
    public final String getButtonText() {
        return this.buttonText;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<InvocationData> getInvokes() {
        return this.invokes;
    }

    @NotNull
    public final List<Map<String, Object>> getQuestions() {
        return this.questions;
    }

    public final boolean getShouldContinue() {
        return this.shouldContinue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.invokes.hashCode()) * 31) + this.questions.hashCode()) * 31) + this.buttonText.hashCode()) * 31;
        boolean z = this.shouldContinue;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return iHashCode + r2;
    }

    @NotNull
    public String toString() {
        return "SurveyQuestionSet(id=" + this.id + ", invokes=" + this.invokes + ", questions=" + this.questions + ", buttonText=" + this.buttonText + ", shouldContinue=" + this.shouldContinue + ')';
    }
}
