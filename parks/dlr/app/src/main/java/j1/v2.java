package j1;

import kotlin.Metadata;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class v2 implements Function3<a0.i2.b<n1>, p008n1.m, Integer, a0.h0<androidx.compose.ui.graphics.i0>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a0.h0<androidx.compose.ui.graphics.i0> f16780a;

    public v2(a0.h0<androidx.compose.ui.graphics.i0> h0Var) {
        this.f16780a = h0Var;
    }

    public final a0.h0<androidx.compose.ui.graphics.i0> a(a0.i2.b<n1> bVar, p008n1.m mVar, int i6) {
        mVar.s(1954111929);
        if (p008n1.w.P()) {
            p008n1.w.Y(1954111929, i6, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:438)");
        }
        a0.h0<androidx.compose.ui.graphics.i0> h0Var = this.f16780a;
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        mVar.q();
        return h0Var;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return a((a0.i2.b) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
    }
}
