package j0;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\r\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\u00020\n*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u00020\n*\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\n*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001eR\u0016\u0010 \u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010#R\u0016\u0010&\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010%R\u0016\u0010'\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001eR\u0016\u0010)\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010(¨\u0006*"}, d2 = {"Lj0/a;", "Lj0/a1;", "", "initialNestedPrefetchItemCount", "<init>", "(I)V", "Lj0/l0;", "currentPrefetchingLineIndex", "", "scrollingForward", "", "g", "(Lj0/l0;IZ)V", "f", "(Lj0/l0;Z)I", "c", "h", "()V", "Lj0/z0;", "", "delta", "layoutInfo", "d", "(Lj0/z0;FLj0/l0;)V", "e", "(Lj0/z0;Lj0/l0;)V", "Lk0/m1;", "firstVisibleItemIndex", "a", "(Lk0/m1;I)V", "I", "b", "lineToPrefetch", "Lp1/c;", "Landroidx/compose/foundation/lazy/layout/j$b;", "Lp1/c;", "currentLinePrefetchHandles", "Z", "wasScrollingForward", "previousPassItemCount", "F", "previousPassDelta", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridPrefetchStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridPrefetchStrategy.kt\nandroidx/compose/foundation/lazy/grid/DefaultLazyGridPrefetchStrategy\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,341:1\n1107#2:342\n1085#2,2:343\n424#3,8:345\n136#3:353\n424#3,8:354\n424#3,8:362\n136#3:370\n424#3,8:371\n*S KotlinDebug\n*F\n+ 1 LazyGridPrefetchStrategy.kt\nandroidx/compose/foundation/lazy/grid/DefaultLazyGridPrefetchStrategy\n*L\n164#1:342\n164#1:343,2\n192#1:345,8\n197#1:353\n208#1:354,8\n217#1:362,8\n246#1:370\n303#1:371,8\n*E\n"})
final class a implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int initialNestedPrefetchItemCount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean wasScrollingForward;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float previousPassDelta;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int lineToPrefetch = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p1.c<androidx.compose.foundation.lazy.layout.j.b> currentLinePrefetchHandles = new p1.c<>(new androidx.compose.foundation.lazy.layout.j.b[16], 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int previousPassItemCount = -1;

    public a(int i6) {
        this.initialNestedPrefetchItemCount = i6;
    }

    private final int c(l0 l0Var, boolean z5) {
        return z5 ? ((v) CollectionsKt.last(l0Var.h())).getIndex() + 1 : ((v) CollectionsKt.first(l0Var.h())).getIndex() - 1;
    }

    private final int f(l0 l0Var, boolean z5) {
        if (z5) {
            v vVar = (v) CollectionsKt.last(l0Var.h());
            return (l0Var.getOrientation() == p001d0.j1.Vertical ? vVar.k() : vVar.g()) + 1;
        }
        v vVar2 = (v) CollectionsKt.first(l0Var.h());
        return (l0Var.getOrientation() == p001d0.j1.Vertical ? vVar2.k() : vVar2.g()) - 1;
    }

    private final void g(l0 l0Var, int i6, boolean z5) {
        if (i6 == -1 || l0Var.h().isEmpty() || i6 == f(l0Var, z5)) {
            return;
        }
        h();
    }

    private final void h() {
        this.lineToPrefetch = -1;
        p1.c<androidx.compose.foundation.lazy.layout.j.b> cVar = this.currentLinePrefetchHandles;
        androidx.compose.foundation.lazy.layout.j.b[] bVarArr = cVar.content;
        int size = cVar.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            bVarArr[i6].cancel();
        }
        this.currentLinePrefetchHandles.j();
    }

    @Override // j0.a1
    public void a(@NotNull p005k0.m1 m1Var, int i6) {
        int nestedPrefetchItemCount = m1Var.getNestedPrefetchItemCount() == -1 ? this.initialNestedPrefetchItemCount : m1Var.getNestedPrefetchItemCount();
        for (int i7 = 0; i7 < nestedPrefetchItemCount; i7++) {
            m1Var.a(i6 + i7);
        }
    }

    @Override // j0.a1
    public void d(@NotNull z0 z0Var, float f6, @NotNull l0 l0Var) {
        if (!l0Var.h().isEmpty()) {
            int i6 = 0;
            boolean z5 = f6 < 0.0f;
            int iF = f(l0Var, z5);
            int iC = c(l0Var, z5);
            if (iC >= 0 && iC < l0Var.c()) {
                if (iF != this.lineToPrefetch && iF >= 0) {
                    if (this.wasScrollingForward != z5) {
                        p1.c<androidx.compose.foundation.lazy.layout.j.b> cVar = this.currentLinePrefetchHandles;
                        androidx.compose.foundation.lazy.layout.j.b[] bVarArr = cVar.content;
                        int size = cVar.getSize();
                        for (int i7 = 0; i7 < size; i7++) {
                            bVarArr[i7].cancel();
                        }
                    }
                    this.wasScrollingForward = z5;
                    this.lineToPrefetch = iF;
                    this.currentLinePrefetchHandles.j();
                    p1.c<androidx.compose.foundation.lazy.layout.j.b> cVar2 = this.currentLinePrefetchHandles;
                    cVar2.f(cVar2.getSize(), z0Var.b(iF));
                }
                if (z5) {
                    v vVar = (v) CollectionsKt.last(l0Var.h());
                    if (((e0.e.b(vVar, l0Var.getOrientation()) + e0.e.c(vVar, l0Var.getOrientation())) + l0Var.g()) - l0Var.e() < (-f6)) {
                        p1.c<androidx.compose.foundation.lazy.layout.j.b> cVar3 = this.currentLinePrefetchHandles;
                        androidx.compose.foundation.lazy.layout.j.b[] bVarArr2 = cVar3.content;
                        int size2 = cVar3.getSize();
                        while (i6 < size2) {
                            bVarArr2[i6].d();
                            i6++;
                        }
                    }
                } else if (l0Var.d() - e0.e.b((v) CollectionsKt.first(l0Var.h()), l0Var.getOrientation()) < f6) {
                    p1.c<androidx.compose.foundation.lazy.layout.j.b> cVar4 = this.currentLinePrefetchHandles;
                    androidx.compose.foundation.lazy.layout.j.b[] bVarArr3 = cVar4.content;
                    int size3 = cVar4.getSize();
                    while (i6 < size3) {
                        bVarArr3[i6].d();
                        i6++;
                    }
                }
            }
        }
        this.previousPassDelta = f6;
    }

    @Override // j0.a1
    public void e(@NotNull z0 z0Var, @NotNull l0 l0Var) {
        g(l0Var, this.lineToPrefetch, this.wasScrollingForward);
        int iC = l0Var.c();
        int i6 = this.previousPassItemCount;
        if (i6 != -1 && this.previousPassDelta != 0.0f && i6 != iC && !l0Var.h().isEmpty()) {
            int iF = f(l0Var, this.previousPassDelta < 0.0f);
            int iC2 = c(l0Var, this.previousPassDelta < 0.0f);
            if (iC2 >= 0 && iC2 < l0Var.c() && iF != this.lineToPrefetch && iF >= 0) {
                this.lineToPrefetch = iF;
                this.currentLinePrefetchHandles.j();
                p1.c<androidx.compose.foundation.lazy.layout.j.b> cVar = this.currentLinePrefetchHandles;
                cVar.f(cVar.getSize(), z0Var.b(iF));
            }
        }
        this.previousPassItemCount = iC;
    }
}
