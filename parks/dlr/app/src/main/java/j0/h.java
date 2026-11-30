package j0;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u001c8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0013R\u0014\u0010(\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0013R\u0014\u0010,\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u0013R\u0014\u0010.\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u0013R\u0014\u00100\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u0013R\u0014\u00102\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0013R\u0016\u00106\u001a\u0004\u0018\u0001038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u00108\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\u0013R\u0015\u0010\u0005\u001a\u00020\u0004*\u0002098F¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lj0/h;", "Landroidx/compose/foundation/lazy/layout/b;", "<init>", "()V", "", "lineIndex", "Lkotlin/Function2;", "", "onItemPrefetched", "", "Landroidx/compose/foundation/lazy/layout/j$b;", "e", "(ILkotlin/jvm/functions/Function2;)Ljava/util/List;", "indexInVisibleLines", "f", "(I)I", "j", "l", "h", "()I", "Lj0/l0;", "a", "Lj0/l0;", "b", "()Lj0/l0;", "s", "(Lj0/l0;)V", "layoutInfo", "Lj0/z0;", "Lj0/z0;", "q", "()Lj0/z0;", "t", "(Lj0/z0;)V", "prefetchScope", "c", "totalItemsCount", "", "d", "()Z", "hasVisibleItems", "n", "mainAxisExtraSpaceStart", "o", "mainAxisExtraSpaceEnd", "i", "firstVisibleLineIndex", "m", "lastVisibleLineIndex", "g", "mainAxisViewportSize", "Lx3/d;", "getDensity", "()Lx3/d;", "density", "k", "visibleLineCount", "Lj0/v;", "p", "(Lj0/v;)I", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridCacheWindowStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/grid/LazyGridCacheWindowScope\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,164:1\n231#2,2:165\n35#2,5:167\n233#2:172\n35#2,5:173\n1#3:178\n*S KotlinDebug\n*F\n+ 1 LazyGridCacheWindowStrategy.kt\nandroidx/compose/foundation/lazy/grid/LazyGridCacheWindowScope\n*L\n131#1:165,2\n131#1:167,5\n131#1:172\n132#1:173,5\n*E\n"})
final class h implements androidx.compose.foundation.lazy.layout.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public l0 layoutInfo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public z0 prefetchScope;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(Function2 function2, int i6, x0 x0Var) {
        int iB = x0Var.b();
        int iMaxOf = Integer.MIN_VALUE;
        for (int i7 = 0; i7 < iB; i7++) {
            iMaxOf = ComparisonsKt.maxOf(x0Var.a(i7), new int[0]);
        }
        if (iMaxOf != Integer.MIN_VALUE) {
            function2.invoke(Integer.valueOf(i6), Integer.valueOf(iMaxOf));
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final l0 b() {
        l0 l0Var = this.layoutInfo;
        if (l0Var != null) {
            return l0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layoutInfo");
        return null;
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int c() {
        return b().getTotalItemsCount();
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public boolean d() {
        return !b().h().isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    @NotNull
    public List<androidx.compose.foundation.lazy.layout.j.b> e(final int lineIndex, @NotNull final Function2<? super Integer, ? super Integer, Unit> onItemPrefetched) {
        return q().a(lineIndex, new Function1() { // from class: j0.g
            public final Object invoke(Object obj) {
                return h.r(onItemPrefetched, lineIndex, (x0) obj);
            }
        });
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int f(int indexInVisibleLines) {
        int i6 = indexInVisibleLines + i();
        List<v> listH = b().h();
        ArrayList arrayList = new ArrayList(listH.size());
        int size = listH.size();
        for (int i7 = 0; i7 < size; i7++) {
            v vVar = listH.get(i7);
            if (p(vVar) == i6) {
                arrayList.add(vVar);
            }
        }
        int size2 = arrayList.size();
        int iMax = 0;
        for (int i8 = 0; i8 < size2; i8++) {
            iMax = Math.max(e0.e.c((v) arrayList.get(i8), b().getOrientation()), iMax);
        }
        return iMax;
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int g() {
        return m0.a(b());
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    @Nullable
    public x3.d getDensity() {
        l0 l0VarB = b();
        s0 s0Var = l0VarB instanceof s0 ? (s0) l0VarB : null;
        if (s0Var != null) {
            return s0Var.getDensity();
        }
        return null;
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int h() {
        l0 l0VarB = b();
        s0 s0Var = l0VarB instanceof s0 ? (s0) l0VarB : null;
        if (s0Var == null || c() == 0) {
            return -1;
        }
        return ((Number) s0Var.t().invoke(Integer.valueOf(c() - 1))).intValue();
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int i() {
        return p((v) CollectionsKt.first(b().h()));
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int j(int indexInVisibleLines) {
        return i() + indexInVisibleLines;
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int k() {
        return (m() - i()) + 1;
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int l(int lineIndex) {
        l0 l0VarB = b();
        s0 s0Var = l0VarB instanceof s0 ? (s0) l0VarB : null;
        if (s0Var == null) {
            return -1;
        }
        List list = (List) s0Var.u().invoke(Integer.valueOf(lineIndex));
        if (list.isEmpty()) {
            return -1;
        }
        return (((Number) ((Pair) CollectionsKt.first(list)).getFirst()).intValue() + list.size()) - 1;
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int m() {
        return p((v) CollectionsKt.last(b().h()));
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int n() {
        return Math.abs(RangesKt.coerceAtMost(e0.e.b((v) CollectionsKt.first(b().h()), b().getOrientation()) + b().f(), 0));
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int o() {
        v vVar = (v) CollectionsKt.last(b().h());
        return Math.abs(((e0.e.b(vVar, b().getOrientation()) + e0.e.c(vVar, b().getOrientation())) + b().getMainAxisItemSpacing()) - b().getViewportEndOffset());
    }

    public final int p(@NotNull v vVar) {
        return w.a(vVar, b().getOrientation());
    }

    @NotNull
    public final z0 q() {
        z0 z0Var = this.prefetchScope;
        if (z0Var != null) {
            return z0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("prefetchScope");
        return null;
    }

    public final void s(@NotNull l0 l0Var) {
        this.layoutInfo = l0Var;
    }

    public final void t(@NotNull z0 z0Var) {
        this.prefetchScope = z0Var;
    }
}
