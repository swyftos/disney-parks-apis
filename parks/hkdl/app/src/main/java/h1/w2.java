package h1;

import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class w2 implements Function3<z.h2.b<n1>, Composer, Integer, z.h0<Float>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ z.h0<Float> f16429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ z.h0<Float> f16430b;

    public w2(z.h0<Float> h0Var, z.h0<Float> h0Var2) {
        this.f16429a = h0Var;
        this.f16430b = h0Var2;
    }

    public final z.h0<Float> a(z.h2.b<n1> bVar, Composer composer, int i6) {
        z.h0<Float> h0Var;
        composer.v(-984009111);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-984009111, i6, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:404)");
        }
        n1 n1Var = n1.Focused;
        n1 n1Var2 = n1.UnfocusedEmpty;
        if (bVar.b(n1Var, n1Var2)) {
            h0Var = this.f16429a;
        } else {
            h0Var = (bVar.b(n1Var2, n1Var) || bVar.b(n1.UnfocusedNotEmpty, n1Var2)) ? this.f16430b : this.f16429a;
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return h0Var;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return a((z.h2.b) obj, (Composer) obj2, ((Number) obj3).intValue());
    }
}
