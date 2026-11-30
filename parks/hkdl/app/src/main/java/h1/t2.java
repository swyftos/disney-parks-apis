package h1;

import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class t2 implements Function3<z.h2.b<n1>, Composer, Integer, z.h0<androidx.compose.ui.graphics.i0>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ z.h0<androidx.compose.ui.graphics.i0> f16414a;

    public t2(z.h0<androidx.compose.ui.graphics.i0> h0Var) {
        this.f16414a = h0Var;
    }

    public final z.h0<androidx.compose.ui.graphics.i0> a(z.h2.b<n1> bVar, Composer composer, int i6) {
        composer.v(1190923886);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1190923886, i6, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:450)");
        }
        z.h0<androidx.compose.ui.graphics.i0> h0Var = this.f16414a;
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
