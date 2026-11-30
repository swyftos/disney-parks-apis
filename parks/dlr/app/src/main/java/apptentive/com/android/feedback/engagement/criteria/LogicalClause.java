package apptentive.com.android.feedback.engagement.criteria;

import apptentive.com.android.feedback.utils.IndentPrinter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H$J\b\u0010\u0012\u001a\u00020\fH\u0014R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¤\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/LogicalClause;", "Lapptentive/com/android/feedback/engagement/criteria/Clause;", "children", "", "(Ljava/util/List;)V", "getChildren", "()Ljava/util/List;", "operator", "", "getOperator", "()Ljava/lang/String;", "evaluate", "", "state", "Lapptentive/com/android/feedback/engagement/criteria/TargetingState;", "printer", "Lapptentive/com/android/feedback/utils/IndentPrinter;", "evaluateLogicalClause", "shouldPrint", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class LogicalClause implements Clause {

    @NotNull
    private final List<Clause> children;

    /* JADX WARN: Multi-variable type inference failed */
    public LogicalClause(@NotNull List<? extends Clause> list) {
        Intrinsics.checkNotNullParameter(list, "children");
        this.children = list;
    }

    @Override // apptentive.com.android.feedback.engagement.criteria.Clause
    public boolean evaluate(@NotNull TargetingState state, @Nullable IndentPrinter printer) {
        Intrinsics.checkNotNullParameter(state, "state");
        try {
            if (shouldPrint()) {
                if (printer != null) {
                    printer.print("- " + getOperator() + ':');
                }
                if (printer != null) {
                    printer.startBlock();
                }
            }
            return evaluateLogicalClause(state, printer);
        } finally {
            if (shouldPrint() && printer != null) {
                printer.endBlock();
            }
        }
    }

    protected abstract boolean evaluateLogicalClause(@NotNull TargetingState state, @Nullable IndentPrinter printer);

    @NotNull
    protected final List<Clause> getChildren() {
        return this.children;
    }

    @NotNull
    protected abstract String getOperator();

    protected boolean shouldPrint() {
        return true;
    }
}
