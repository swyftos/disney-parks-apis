package p004i1;

import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import m1.x0;
import org.jetbrains.annotations.NotNull;
import x2.c0;
import x2.e0;
import x2.x;
import x3.b;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\f\u001a\u00020\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Li1/c2;", "Lx2/x;", "<init>", "()V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c2 implements x {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(v vVar, v.a aVar) {
        v.a.K(aVar, vVar, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    @Override // x2.x
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public e0 mo11measure3p2s80s(@NotNull m mVar, @NotNull c0 c0Var, long j6) {
        float fC1;
        float fV0 = mVar.v0(b.k(j6));
        if (h.g(fV0, th.f15212n) >= 0) {
            fC1 = x0.f18967a.b();
        } else {
            fC1 = h.g(fV0, th.f15213o) >= 0 ? th.f15214p : th.c1();
        }
        int iR1 = mVar.r1(fC1);
        final v vVarU0 = c0Var.u0(b.INSTANCE.c(iR1, iR1));
        return m.s1(mVar, vVarU0.getWidth(), vVarU0.getHeight(), null, new Function1() { // from class: i1.b2
            public final Object invoke(Object obj) {
                return c2.c(vVarU0, (v.a) obj);
            }
        }, 4, null);
    }
}
