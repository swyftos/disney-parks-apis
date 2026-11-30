package p004d3;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import w2.c2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B0\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00020\b*\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0005\u0010\u0012\"\u0004\b\u0016\u0010\u0014R3\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0012R\u0014\u0010 \u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0012¨\u0006!"}, d2 = {"Ld3/d;", "Landroidx/compose/ui/Modifier$c;", "Lw2/c2;", "", "mergeDescendants", "isClearingSemantics", "Lkotlin/Function1;", "Ld3/f0;", "", "Lkotlin/ExtensionFunctionType;", "properties", "<init>", "(ZZLkotlin/jvm/functions/Function1;)V", "D0", "(Ld3/f0;)V", "a", "Z", "getMergeDescendants", "()Z", "M2", "(Z)V", "b", "setClearingSemantics", "c", "Lkotlin/jvm/functions/Function1;", "getProperties", "()Lkotlin/jvm/functions/Function1;", "N2", "(Lkotlin/jvm/functions/Function1;)V", "d1", "shouldClearDescendantSemantics", "L0", "shouldMergeDescendantSemantics", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d extends Modifier.c implements c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private boolean mergeDescendants;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean isClearingSemantics;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Function1<? super f0, Unit> properties;

    public d(boolean z6, boolean z7, Function1<? super f0, Unit> function1) {
        this.mergeDescendants = z6;
        this.isClearingSemantics = z7;
        this.properties = function1;
    }

    @Override // w2.c2
    public void D0(f0 f0Var) {
        this.properties.invoke(f0Var);
    }

    @Override // w2.c2
    /* JADX INFO: renamed from: L0, reason: from getter */
    public boolean getMergeDescendants() {
        return this.mergeDescendants;
    }

    public final void M2(boolean z6) {
        this.mergeDescendants = z6;
    }

    public final void N2(Function1<? super f0, Unit> function1) {
        this.properties = function1;
    }

    @Override // w2.c2
    /* JADX INFO: renamed from: d1, reason: from getter */
    public boolean getIsClearingSemantics() {
        return this.isClearingSemantics;
    }
}
