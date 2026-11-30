package p005g1;

import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import j1.v0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import u2.c0;
import u2.e0;
import u2.x;
import u3.b;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\f\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lg1/y1;", "Lu2/x;", "<init>", "()V", "Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;", "measure", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class y1 implements x {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(v vVar, v.a aVar) {
        v.a.J(aVar, vVar, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    @Override // u2.x
    /* JADX INFO: renamed from: measure-3p2s80s */
    public e0 mo7measure3p2s80s(m mVar, c0 c0Var, long j6) {
        float fC1;
        float fZ0 = mVar.z0(b.k(j6));
        if (h.g(fZ0, lg.f13962n) >= 0) {
            fC1 = v0.f18219a.b();
        } else {
            fC1 = h.g(fZ0, lg.f13963o) >= 0 ? lg.f13964p : lg.c1();
        }
        int iO1 = mVar.o1(fC1);
        final v vVarN0 = c0Var.n0(b.INSTANCE.c(iO1, iO1));
        return m.q1(mVar, vVarN0.getWidth(), vVarN0.getHeight(), null, new Function1() { // from class: g1.x1
            public final Object invoke(Object obj) {
                return y1.g(vVarN0, (v.a) obj);
            }
        }, 4, null);
    }
}
