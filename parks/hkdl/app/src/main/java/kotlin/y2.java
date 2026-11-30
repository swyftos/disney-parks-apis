package kotlin;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;
import u2.c0;
import u3.k;
import w2.e0;
import w2.h;
import w2.i;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000e\u001a\u00020\u000b*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lb1/y2;", "Landroidx/compose/ui/Modifier$c;", "Lw2/h;", "Lw2/e0;", "<init>", "()V", "Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;", "measure", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class y2 extends Modifier.c implements h, e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f9880a = Modifier.c.$stable;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(int i6, v vVar, int i7, v.a aVar) {
        v.a.J(aVar, vVar, MathKt.roundToInt((i6 - vVar.getWidth()) / 2.0f), MathKt.roundToInt((i7 - vVar.getHeight()) / 2.0f), 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    @Override // w2.e0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public u2.e0 mo3measure3p2s80s(m mVar, c0 c0Var, long j6) {
        boolean z6 = getIsAttached() && ((Boolean) i.a(this, o2.d())).booleanValue();
        long j7 = o2.f9490c;
        final v vVarN0 = c0Var.n0(j6);
        final int iMax = z6 ? Math.max(vVarN0.getWidth(), mVar.o1(k.h(j7))) : vVarN0.getWidth();
        final int iMax2 = z6 ? Math.max(vVarN0.getHeight(), mVar.o1(k.g(j7))) : vVarN0.getHeight();
        return m.q1(mVar, iMax, iMax2, null, new Function1() { // from class: b1.x2
            public final Object invoke(Object obj) {
                return y2.N2(iMax, vVarN0, iMax2, (v.a) obj);
            }
        }, 4, null);
    }
}
