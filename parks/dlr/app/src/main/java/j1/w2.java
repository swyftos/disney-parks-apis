package j1;

import kotlin.Metadata;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class w2 implements Function3<a0.i2.b<n1>, p008n1.m, Integer, a0.h0<Float>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a0.h0<Float> f16790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ a0.h0<Float> f16791b;

    public w2(a0.h0<Float> h0Var, a0.h0<Float> h0Var2) {
        this.f16790a = h0Var;
        this.f16791b = h0Var2;
    }

    public final a0.h0<Float> a(a0.i2.b<n1> bVar, p008n1.m mVar, int i6) {
        a0.h0<Float> h0Var;
        mVar.s(-984009111);
        if (p008n1.w.P()) {
            p008n1.w.Y(-984009111, i6, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:404)");
        }
        n1 n1Var = n1.Focused;
        n1 n1Var2 = n1.UnfocusedEmpty;
        if (bVar.b(n1Var, n1Var2)) {
            h0Var = this.f16790a;
        } else {
            h0Var = (bVar.b(n1Var2, n1Var) || bVar.b(n1.UnfocusedNotEmpty, n1Var2)) ? this.f16791b : this.f16790a;
        }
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
