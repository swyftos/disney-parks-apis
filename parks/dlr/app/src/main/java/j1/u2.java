package j1;

import kotlin.Metadata;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class u2 implements Function3<a0.i2.b<n1>, p008n1.m, Integer, a0.h0<Float>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a0.h0<Float> f16778a;

    public u2(a0.h0<Float> h0Var) {
        this.f16778a = h0Var;
    }

    public final a0.h0<Float> a(a0.i2.b<n1> bVar, p008n1.m mVar, int i6) {
        mVar.s(-709912974);
        if (p008n1.w.P()) {
            p008n1.w.Y(-709912974, i6, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:390)");
        }
        a0.h0<Float> h0Var = this.f16778a;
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
