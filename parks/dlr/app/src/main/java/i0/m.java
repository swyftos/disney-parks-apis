package i0;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u001c8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0013R\u0014\u0010(\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0013R\u0014\u0010,\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u0013R\u0014\u0010.\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u0013R\u0014\u00100\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u0013R\u0014\u00102\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0013R\u0016\u00106\u001a\u0004\u0018\u0001038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u00108\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\u0013¨\u00069"}, d2 = {"Li0/m;", "Landroidx/compose/foundation/lazy/layout/b;", "<init>", "()V", "", "lineIndex", "Lkotlin/Function2;", "", "onItemPrefetched", "", "Landroidx/compose/foundation/lazy/layout/j$b;", "e", "(ILkotlin/jvm/functions/Function2;)Ljava/util/List;", "indexInVisibleLines", "f", "(I)I", "j", "l", "h", "()I", "Li0/c0;", "a", "Li0/c0;", "b", "()Li0/c0;", "r", "(Li0/c0;)V", "layoutInfo", "Li0/o0;", "Li0/o0;", "p", "()Li0/o0;", "s", "(Li0/o0;)V", "prefetchScope", "c", "totalItemsCount", "", "d", "()Z", "hasVisibleItems", "n", "mainAxisExtraSpaceStart", "o", "mainAxisExtraSpaceEnd", "i", "firstVisibleLineIndex", "m", "lastVisibleLineIndex", "g", "mainAxisViewportSize", "Lx3/d;", "getDensity", "()Lx3/d;", "density", "k", "visibleLineCount", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class m implements androidx.compose.foundation.lazy.layout.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public c0 layoutInfo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public o0 prefetchScope;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Function2 function2, m0 m0Var) {
        function2.invoke(Integer.valueOf(m0Var.getIndex()), Integer.valueOf(m0Var.getMainAxisSize()));
        return Unit.INSTANCE;
    }

    @NotNull
    public final c0 b() {
        c0 c0Var = this.layoutInfo;
        if (c0Var != null) {
            return c0Var;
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
    public List<androidx.compose.foundation.lazy.layout.j.b> e(int lineIndex, @NotNull final Function2<? super Integer, ? super Integer, Unit> onItemPrefetched) {
        return CollectionsKt.listOf(p().a(lineIndex, new Function1() { // from class: i0.l
            public final Object invoke(Object obj) {
                return m.q(onItemPrefetched, (m0) obj);
            }
        }));
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int f(int indexInVisibleLines) {
        return b().h().get(indexInVisibleLines).getSize();
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int g() {
        return e0.f.d(b());
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    @Nullable
    public x3.d getDensity() {
        c0 c0VarB = b();
        j0 j0Var = c0VarB instanceof j0 ? (j0) c0VarB : null;
        if (j0Var != null) {
            return j0Var.getDensity();
        }
        return null;
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int h() {
        if (c() == 0) {
            return -1;
        }
        return c() - 1;
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int i() {
        return ((s) CollectionsKt.first(b().h())).getIndex();
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int j(int indexInVisibleLines) {
        return b().h().get(indexInVisibleLines).getIndex();
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int k() {
        return b().h().size();
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int l(int lineIndex) {
        return lineIndex;
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int m() {
        return ((s) CollectionsKt.last(b().h())).getIndex();
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int n() {
        return Math.abs(RangesKt.coerceAtMost(((s) CollectionsKt.first(b().h())).getOffset() + b().f(), 0));
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int o() {
        s sVar = (s) CollectionsKt.last(b().h());
        return Math.abs(((sVar.getOffset() + sVar.getSize()) + b().getMainAxisItemSpacing()) - b().getViewportEndOffset());
    }

    @NotNull
    public final o0 p() {
        o0 o0Var = this.prefetchScope;
        if (o0Var != null) {
            return o0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("prefetchScope");
        return null;
    }

    public final void r(@NotNull c0 c0Var) {
        this.layoutInfo = c0Var;
    }

    public final void s(@NotNull o0 o0Var) {
        this.prefetchScope = o0Var;
    }
}
