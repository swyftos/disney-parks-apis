package apptentive.com.android.feedback.engagement.criteria;

import apptentive.com.android.feedback.utils.IndentPrinter;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogicalClause.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u000bH\u0014R\u0014\u0010\u0006\u001a\u00020\u00078TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/LogicalAndClause;", "Lapptentive/com/android/feedback/engagement/criteria/LogicalClause;", "children", "", "Lapptentive/com/android/feedback/engagement/criteria/Clause;", "(Ljava/util/List;)V", "operator", "", "getOperator", "()Ljava/lang/String;", "evaluateLogicalClause", "", "state", "Lapptentive/com/android/feedback/engagement/criteria/TargetingState;", "printer", "Lapptentive/com/android/feedback/utils/IndentPrinter;", "shouldPrint", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class LogicalAndClause extends LogicalClause {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogicalAndClause(List<? extends Clause> list) {
        super(list);
        Intrinsics.checkNotNullParameter(list, "children");
    }

    @Override // apptentive.com.android.feedback.engagement.criteria.LogicalClause
    protected String getOperator() {
        return "and";
    }

    @Override // apptentive.com.android.feedback.engagement.criteria.LogicalClause
    protected boolean evaluateLogicalClause(TargetingState state, IndentPrinter printer) {
        Intrinsics.checkNotNullParameter(state, "state");
        List<Clause> children = getChildren();
        if ((children instanceof Collection) && children.isEmpty()) {
            return true;
        }
        Iterator<T> it = children.iterator();
        while (it.hasNext()) {
            if (!((Clause) it.next()).evaluate(state, printer)) {
                return false;
            }
        }
        return true;
    }

    @Override // apptentive.com.android.feedback.engagement.criteria.LogicalClause
    protected boolean shouldPrint() {
        return getChildren().size() > 1;
    }
}
