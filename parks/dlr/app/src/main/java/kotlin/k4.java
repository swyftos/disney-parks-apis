package kotlin;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import x2.c0;
import x3.k;
import z2.e0;
import z2.h;
import z2.i;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000e\u001a\u00020\u000b*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lc1/k4;", "Landroidx/compose/ui/e$c;", "Lz2/h;", "Lz2/e0;", "<init>", "()V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class k4 extends e.c implements h, e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f9283a = e.c.$stable;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(int i6, v vVar, int i7, v.a aVar) {
        v.a.K(aVar, vVar, MathKt.roundToInt((i6 - vVar.getWidth()) / 2.0f), MathKt.roundToInt((i7 - vVar.getHeight()) / 2.0f), 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public x2.e0 mo0measure3p2s80s(@NotNull m mVar, @NotNull c0 c0Var, long j6) {
        boolean z5 = getIsAttached() && ((Boolean) i.a(this, w3.d())).booleanValue();
        long j7 = w3.f10050c;
        final v vVarU0 = c0Var.u0(j6);
        final int iMax = z5 ? Math.max(vVarU0.getWidth(), mVar.r1(k.j(j7))) : vVarU0.getWidth();
        final int iMax2 = z5 ? Math.max(vVarU0.getHeight(), mVar.r1(k.i(j7))) : vVarU0.getHeight();
        return m.s1(mVar, iMax, iMax2, null, new Function1() { // from class: c1.j4
            public final Object invoke(Object obj) {
                return k4.N2(iMax, vVarU0, iMax2, (v.a) obj);
            }
        }, 4, null);
    }
}
