package apptentive.com.android.feedback.engagement.criteria;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0005J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/ConditionalTest;", "", "operator", "Lapptentive/com/android/feedback/engagement/criteria/ConditionalOperator;", "parameter", "(Lapptentive/com/android/feedback/engagement/criteria/ConditionalOperator;Ljava/lang/Object;)V", "getOperator", "()Lapptentive/com/android/feedback/engagement/criteria/ConditionalOperator;", "getParameter", "()Ljava/lang/Object;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ConditionalTest {

    @NotNull
    private final ConditionalOperator operator;

    @Nullable
    private final Object parameter;

    public ConditionalTest(@NotNull ConditionalOperator conditionalOperator, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(conditionalOperator, "operator");
        this.operator = conditionalOperator;
        this.parameter = obj;
    }

    public static /* synthetic */ ConditionalTest copy$default(ConditionalTest conditionalTest, ConditionalOperator conditionalOperator, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            conditionalOperator = conditionalTest.operator;
        }
        if ((i & 2) != 0) {
            obj = conditionalTest.parameter;
        }
        return conditionalTest.copy(conditionalOperator, obj);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ConditionalOperator getOperator() {
        return this.operator;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getParameter() {
        return this.parameter;
    }

    @NotNull
    public final ConditionalTest copy(@NotNull ConditionalOperator operator, @Nullable Object parameter) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        return new ConditionalTest(operator, parameter);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConditionalTest)) {
            return false;
        }
        ConditionalTest conditionalTest = (ConditionalTest) other;
        return Intrinsics.areEqual(this.operator, conditionalTest.operator) && Intrinsics.areEqual(this.parameter, conditionalTest.parameter);
    }

    @NotNull
    public final ConditionalOperator getOperator() {
        return this.operator;
    }

    @Nullable
    public final Object getParameter() {
        return this.parameter;
    }

    public int hashCode() {
        int iHashCode = this.operator.hashCode() * 31;
        Object obj = this.parameter;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    @NotNull
    public String toString() {
        return "ConditionalTest(operator=" + this.operator + ", parameter=" + this.parameter + ')';
    }
}
