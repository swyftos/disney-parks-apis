package h0;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import p006j0.m1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u0002*\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\u00020\u0006*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\u0006*\u00020\u00112\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u00020\u0006*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010!R\u0016\u0010$\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010#R\u0016\u0010%\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001dR\u0016\u0010'\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010&¨\u0006("}, d2 = {"Lh0/a;", "Lh0/p0;", "", "initialNestedPrefetchItemCount", "<init>", "(I)V", "", "g", "()V", "Lh0/c0;", "", "scrollingForward", "c", "(Lh0/c0;Z)I", "currentPrefetchingIndex", "f", "(Lh0/c0;IZ)V", "Lh0/o0;", "", "delta", "layoutInfo", "d", "(Lh0/o0;FLh0/c0;)V", "e", "(Lh0/o0;Lh0/c0;)V", "Lj0/m1;", "firstVisibleItemIndex", "a", "(Lj0/m1;I)V", "I", "b", "indexToPrefetch", "Landroidx/compose/foundation/lazy/layout/j$b;", "Landroidx/compose/foundation/lazy/layout/j$b;", "currentPrefetchHandle", "Z", "wasScrollingForward", "previousPassItemCount", "F", "previousPassDelta", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class a implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int initialNestedPrefetchItemCount;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private androidx.compose.foundation.lazy.layout.j.b currentPrefetchHandle;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean wasScrollingForward;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float previousPassDelta;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int indexToPrefetch = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int previousPassItemCount = -1;

    public a(int i6) {
        this.initialNestedPrefetchItemCount = i6;
    }

    private final int c(c0 c0Var, boolean z6) {
        return z6 ? ((s) CollectionsKt.last(c0Var.h())).getIndex() + 1 : ((s) CollectionsKt.first(c0Var.h())).getIndex() - 1;
    }

    private final void f(c0 c0Var, int i6, boolean z6) {
        if (i6 == -1 || c0Var.h().isEmpty() || i6 == c(c0Var, z6)) {
            return;
        }
        g();
    }

    private final void g() {
        this.indexToPrefetch = -1;
        androidx.compose.foundation.lazy.layout.j.b bVar = this.currentPrefetchHandle;
        if (bVar != null) {
            bVar.cancel();
        }
        this.currentPrefetchHandle = null;
    }

    @Override // h0.p0
    public void a(m1 m1Var, int i6) {
        int nestedPrefetchItemCount = m1Var.getNestedPrefetchItemCount() == -1 ? this.initialNestedPrefetchItemCount : m1Var.getNestedPrefetchItemCount();
        for (int i7 = 0; i7 < nestedPrefetchItemCount; i7++) {
            m1Var.a(i6 + i7);
        }
    }

    @Override // h0.p0
    public void d(o0 o0Var, float f6, c0 c0Var) {
        androidx.compose.foundation.lazy.layout.j.b bVar;
        androidx.compose.foundation.lazy.layout.j.b bVar2;
        if (!c0Var.h().isEmpty()) {
            boolean z6 = f6 < 0.0f;
            int iC = c(c0Var, z6);
            if (iC >= 0 && iC < c0Var.c()) {
                if (iC != this.indexToPrefetch) {
                    if (this.wasScrollingForward != z6) {
                        g();
                    }
                    this.wasScrollingForward = z6;
                    this.indexToPrefetch = iC;
                    this.currentPrefetchHandle = o0.b(o0Var, iC, null, 2, null);
                }
                if (z6) {
                    s sVar = (s) CollectionsKt.last(c0Var.h());
                    if (((sVar.getOffset() + sVar.getSize()) + c0Var.g()) - c0Var.e() < (-f6) && (bVar2 = this.currentPrefetchHandle) != null) {
                        bVar2.d();
                    }
                } else if (c0Var.d() - ((s) CollectionsKt.first(c0Var.h())).getOffset() < f6 && (bVar = this.currentPrefetchHandle) != null) {
                    bVar.d();
                }
            }
        }
        this.previousPassDelta = f6;
    }

    @Override // h0.p0
    public void e(o0 o0Var, c0 c0Var) {
        f(c0Var, this.indexToPrefetch, this.wasScrollingForward);
        int iC = c0Var.c();
        int i6 = this.previousPassItemCount;
        if (i6 != -1 && this.previousPassDelta != 0.0f && i6 != iC && !c0Var.h().isEmpty()) {
            int iC2 = c(c0Var, this.previousPassDelta < 0.0f);
            if (iC2 >= 0 && iC2 < iC) {
                this.indexToPrefetch = iC2;
                this.currentPrefetchHandle = o0.b(o0Var, iC2, null, 2, null);
            }
        }
        this.previousPassItemCount = iC;
    }
}
