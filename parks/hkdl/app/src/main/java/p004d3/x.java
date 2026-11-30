package p004d3;

import kotlin.Metadata;
import u3.p;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, d2 = {"Ld3/x;", "", "Ld3/v;", "semanticsNode", "Lu3/p;", "adjustedBounds", "<init>", "(Ld3/v;Lu3/p;)V", "a", "Ld3/v;", "b", "()Ld3/v;", "Lu3/p;", "()Lu3/p;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final v semanticsNode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p adjustedBounds;

    public x(v vVar, p pVar) {
        this.semanticsNode = vVar;
        this.adjustedBounds = pVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final p getAdjustedBounds() {
        return this.adjustedBounds;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final v getSemanticsNode() {
        return this.semanticsNode;
    }
}
