package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\"\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\n\u001a\u00020\b*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\f*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0014\u001a\u00020\u0012*\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0017\u001a\u00020\u0012*\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J#\u0010\u0018\u001a\u00020\u0012*\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0015J#\u0010\u0019\u001a\u00020\u0012*\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001d\u001a\u00020\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/layout/y1;", "Lz2/e0;", "Landroidx/compose/ui/e$c;", "<init>", "()V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "N2", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)J", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "Lx2/o;", "Lx2/n;", "", "height", "minIntrinsicWidth", "(Lx2/o;Lx2/n;I)I", "width", "minIntrinsicHeight", "maxIntrinsicWidth", "maxIntrinsicHeight", "", "O2", "()Z", "enforceIncoming", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
abstract class y1 extends androidx.compose.ui.e.c implements z2.e0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P2(androidx.compose.ui.layout.v vVar, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.W(aVar, vVar, x3.n.INSTANCE.b(), 0.0f, 2, null);
        return Unit.INSTANCE;
    }

    public abstract long N2(@NotNull androidx.compose.ui.layout.m mVar, @NotNull x2.c0 c0Var, long j6);

    /* JADX INFO: renamed from: O2 */
    public abstract boolean getEnforceIncoming();

    public int maxIntrinsicHeight(@NotNull x2.o oVar, @NotNull x2.n nVar, int i6) {
        return nVar.X(i6);
    }

    @Override // z2.e0
    public int maxIntrinsicWidth(@NotNull x2.o oVar, @NotNull x2.n nVar, int i6) {
        return nVar.t0(i6);
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final x2.e0 mo0measure3p2s80s(@NotNull androidx.compose.ui.layout.m mVar, @NotNull x2.c0 c0Var, long j6) {
        long jN2 = N2(mVar, c0Var, j6);
        if (getEnforceIncoming()) {
            jN2 = x3.c.e(j6, jN2);
        }
        final androidx.compose.ui.layout.v vVarU0 = c0Var.u0(jN2);
        return androidx.compose.ui.layout.m.s1(mVar, vVarU0.getWidth(), vVarU0.getHeight(), null, new Function1() { // from class: androidx.compose.foundation.layout.x1
            public final Object invoke(Object obj) {
                return y1.P2(vVarU0, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    public int minIntrinsicHeight(@NotNull x2.o oVar, @NotNull x2.n nVar, int i6) {
        return nVar.m0(i6);
    }

    @Override // z2.e0
    public int minIntrinsicWidth(@NotNull x2.o oVar, @NotNull x2.n nVar, int i6) {
        return nVar.s0(i6);
    }
}
