package androidx.compose.foundation.layout;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\u000b*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\u0011*\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\u00020\u0011*\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006\""}, d2 = {"Landroidx/compose/foundation/layout/t1;", "Landroidx/compose/foundation/layout/y1;", "Landroidx/compose/foundation/layout/w1;", "height", "", "enforceIncoming", "<init>", "(Landroidx/compose/foundation/layout/w1;Z)V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "N2", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)J", "Lx2/o;", "Lx2/n;", "", "width", "minIntrinsicHeight", "(Lx2/o;Lx2/n;I)I", "maxIntrinsicHeight", "a", "Landroidx/compose/foundation/layout/w1;", "getHeight", "()Landroidx/compose/foundation/layout/w1;", "R2", "(Landroidx/compose/foundation/layout/w1;)V", "b", "Z", "O2", "()Z", "Q2", "(Z)V", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class t1 extends y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private w1 height;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean enforceIncoming;

    public t1(@NotNull w1 w1Var, boolean z5) {
        this.height = w1Var;
        this.enforceIncoming = z5;
    }

    @Override // androidx.compose.foundation.layout.y1
    public long N2(@NotNull androidx.compose.ui.layout.m mVar, @NotNull x2.c0 c0Var, long j6) {
        int iM0 = this.height == w1.Min ? c0Var.m0(x3.b.l(j6)) : c0Var.X(x3.b.l(j6));
        if (iM0 < 0) {
            iM0 = 0;
        }
        return x3.b.INSTANCE.d(iM0);
    }

    @Override // androidx.compose.foundation.layout.y1
    /* JADX INFO: renamed from: O2, reason: from getter */
    public boolean getEnforceIncoming() {
        return this.enforceIncoming;
    }

    public void Q2(boolean z5) {
        this.enforceIncoming = z5;
    }

    public final void R2(@NotNull w1 w1Var) {
        this.height = w1Var;
    }

    @Override // androidx.compose.foundation.layout.y1, z2.e0
    public int maxIntrinsicHeight(@NotNull x2.o oVar, @NotNull x2.n nVar, int i6) {
        return this.height == w1.Min ? nVar.m0(i6) : nVar.X(i6);
    }

    @Override // androidx.compose.foundation.layout.y1, z2.e0
    public int minIntrinsicHeight(@NotNull x2.o oVar, @NotNull x2.n nVar, int i6) {
        return this.height == w1.Min ? nVar.m0(i6) : nVar.X(i6);
    }
}
