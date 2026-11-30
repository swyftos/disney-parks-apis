package apptentive.com.android.feedback.engagement.criteria;

import apptentive.com.android.feedback.utils.IndentPrinter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/ConditionalClause;", "Lapptentive/com/android/feedback/engagement/criteria/Clause;", "field", "Lapptentive/com/android/feedback/engagement/criteria/Field;", "tests", "", "Lapptentive/com/android/feedback/engagement/criteria/ConditionalTest;", "(Lapptentive/com/android/feedback/engagement/criteria/Field;Ljava/util/List;)V", "evaluate", "", "state", "Lapptentive/com/android/feedback/engagement/criteria/TargetingState;", "printer", "Lapptentive/com/android/feedback/utils/IndentPrinter;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ConditionalClause implements Clause {

    @NotNull
    private final Field field;

    @NotNull
    private final List<ConditionalTest> tests;

    public ConditionalClause(@NotNull Field field, @NotNull List<ConditionalTest> list) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(list, "tests");
        this.field = field;
        this.tests = list;
    }

    @Override // apptentive.com.android.feedback.engagement.criteria.Clause
    public boolean evaluate(@NotNull TargetingState state, @Nullable IndentPrinter printer) {
        Intrinsics.checkNotNullParameter(state, "state");
        Object value = state.getValue(this.field);
        for (ConditionalTest conditionalTest : this.tests) {
            boolean zApply = conditionalTest.getOperator().apply(value, conditionalTest.getParameter());
            if (printer != null) {
                printer.print("- " + conditionalTest.getOperator().description(this.field.getDescription(), value, conditionalTest.getParameter()) + " => " + zApply);
            }
            if (!zApply) {
                return false;
            }
        }
        return true;
    }
}
