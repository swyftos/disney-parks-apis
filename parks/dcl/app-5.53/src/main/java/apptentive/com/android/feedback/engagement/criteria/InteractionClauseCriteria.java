package apptentive.com.android.feedback.engagement.criteria;

import apptentive.com.android.feedback.utils.IndentBufferedPrinter;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InteractionCriteria.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lapptentive/com/android/feedback/engagement/criteria/InteractionClauseCriteria;", "Lapptentive/com/android/feedback/engagement/criteria/InteractionCriteria;", "rootClause", "Lapptentive/com/android/feedback/engagement/criteria/Clause;", "(Lapptentive/com/android/feedback/engagement/criteria/Clause;)V", "component1", "copy", "equals", "", "other", "", "hashCode", "", "isMet", "state", "Lapptentive/com/android/feedback/engagement/criteria/TargetingState;", "verbose", "toString", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class InteractionClauseCriteria implements InteractionCriteria {
    private final Clause rootClause;

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final Clause getRootClause() {
        return this.rootClause;
    }

    public static /* synthetic */ InteractionClauseCriteria copy$default(InteractionClauseCriteria interactionClauseCriteria, Clause clause, int i, Object obj) {
        if ((i & 1) != 0) {
            clause = interactionClauseCriteria.rootClause;
        }
        return interactionClauseCriteria.copy(clause);
    }

    public final InteractionClauseCriteria copy(Clause rootClause) {
        Intrinsics.checkNotNullParameter(rootClause, "rootClause");
        return new InteractionClauseCriteria(rootClause);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof InteractionClauseCriteria) && Intrinsics.areEqual(this.rootClause, ((InteractionClauseCriteria) other).rootClause);
    }

    public int hashCode() {
        return this.rootClause.hashCode();
    }

    public String toString() {
        return "InteractionClauseCriteria(rootClause=" + this.rootClause + ')';
    }

    public InteractionClauseCriteria(Clause clause) {
        Intrinsics.checkNotNullParameter(clause, "rootClause");
        this.rootClause = clause;
    }

    @Override // apptentive.com.android.feedback.engagement.criteria.InteractionCriteria
    public boolean isMet(TargetingState state, boolean verbose) {
        Intrinsics.checkNotNullParameter(state, "state");
        IndentBufferedPrinter indentBufferedPrinter = verbose ? new IndentBufferedPrinter() : null;
        boolean zEvaluate = this.rootClause.evaluate(state, indentBufferedPrinter);
        LogTags logTags = LogTags.INSTANCE;
        Log.i(logTags.getINTERACTIONS(), "Criteria evaluated => " + zEvaluate);
        if (verbose) {
            Log.d(logTags.getINTERACTIONS(), "Criteria evaluation details:\n" + indentBufferedPrinter);
        }
        return zEvaluate;
    }
}
