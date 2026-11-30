package i0;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005k0.m1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u0002*\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\u00020\u0006*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\u0006*\u00020\u00112\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u00020\u0006*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010!R\u0016\u0010$\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010#R\u0016\u0010%\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR\u0016\u0010'\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010&¨\u0006("}, d2 = {"Li0/a;", "Li0/p0;", "", "initialNestedPrefetchItemCount", "<init>", "(I)V", "", "g", "()V", "Li0/c0;", "", "scrollingForward", "d", "(Li0/c0;Z)I", "currentPrefetchingIndex", "e", "(Li0/c0;IZ)V", "Li0/o0;", "", "delta", "layoutInfo", "f", "(Li0/o0;FLi0/c0;)V", "c", "(Li0/o0;Li0/c0;)V", "Lk0/m1;", "firstVisibleItemIndex", "a", "(Lk0/m1;I)V", "I", "b", "indexToPrefetch", "Landroidx/compose/foundation/lazy/layout/j$b;", "Landroidx/compose/foundation/lazy/layout/j$b;", "currentPrefetchHandle", "Z", "wasScrollingForward", "previousPassItemCount", "F", "previousPassDelta", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class a implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int initialNestedPrefetchItemCount;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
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

    private final int d(c0 c0Var, boolean z5) {
        return z5 ? ((s) CollectionsKt.last(c0Var.h())).getIndex() + 1 : ((s) CollectionsKt.first(c0Var.h())).getIndex() - 1;
    }

    private final void e(c0 c0Var, int i6, boolean z5) {
        if (i6 == -1 || c0Var.h().isEmpty() || i6 == d(c0Var, z5)) {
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

    @Override // i0.p0
    public void a(@NotNull m1 m1Var, int i6) {
        int nestedPrefetchItemCount = m1Var.getNestedPrefetchItemCount() == -1 ? this.initialNestedPrefetchItemCount : m1Var.getNestedPrefetchItemCount();
        for (int i7 = 0; i7 < nestedPrefetchItemCount; i7++) {
            m1Var.a(i6 + i7);
        }
    }

    @Override // i0.p0
    public void c(@NotNull o0 o0Var, @NotNull c0 c0Var) {
        e(c0Var, this.indexToPrefetch, this.wasScrollingForward);
        int iC = c0Var.c();
        int i6 = this.previousPassItemCount;
        if (i6 != -1 && this.previousPassDelta != 0.0f && i6 != iC && !c0Var.h().isEmpty()) {
            int iD = d(c0Var, this.previousPassDelta < 0.0f);
            if (iD >= 0 && iD < iC) {
                this.indexToPrefetch = iD;
                this.currentPrefetchHandle = o0.b(o0Var, iD, null, 2, null);
            }
        }
        this.previousPassItemCount = iC;
    }

    @Override // i0.p0
    public void f(@NotNull o0 o0Var, float f6, @NotNull c0 c0Var) {
        androidx.compose.foundation.lazy.layout.j.b bVar;
        androidx.compose.foundation.lazy.layout.j.b bVar2;
        if (!c0Var.h().isEmpty()) {
            boolean z5 = f6 < 0.0f;
            int iD = d(c0Var, z5);
            if (iD >= 0 && iD < c0Var.c()) {
                if (iD != this.indexToPrefetch) {
                    if (this.wasScrollingForward != z5) {
                        g();
                    }
                    this.wasScrollingForward = z5;
                    this.indexToPrefetch = iD;
                    this.currentPrefetchHandle = o0.b(o0Var, iD, null, 2, null);
                }
                if (z5) {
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
}
