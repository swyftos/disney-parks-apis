package kotlin;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import kotlin.jvm.functions.Function3;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h0 f9217a = new h0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Function3<z3, Composer, Integer, Unit> f9218b = v.c(1890101041, false, a.f9219a);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<z3, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9219a = new a();

        a() {
        }

        public final void a(z3 z3Var, Composer composer, int i6) {
            int i7;
            if ((i6 & 6) == 0) {
                i7 = i6 | ((i6 & 8) == 0 ? composer.changed(z3Var) : composer.R(z3Var) ? 4 : 2);
            } else {
                i7 = i6;
            }
            if (!composer.g((i7 & 19) != 18, i7 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(1890101041, i7, -1, "androidx.compose.material.ComposableSingletons$SnackbarHostKt.lambda$1890101041.<anonymous> (SnackbarHost.kt:154)");
            }
            r4.k(z3Var, null, false, null, 0L, 0L, 0L, 0.0f, composer, i7 & 14, 254);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((z3) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public final Function3<z3, Composer, Integer, Unit> a() {
        return f9218b;
    }
}
