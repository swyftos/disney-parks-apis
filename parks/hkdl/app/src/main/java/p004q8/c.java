package p004q8;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.view.f0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class c {
    public static final c a = new c();
    private static Function3<f0, Composer, Integer, Unit> b = v.c(-1092249270, false, a.a);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<f0, Composer, Integer, Unit> {
        public static final a a = new a();

        a() {
        }

        public final void a(f0 f0Var, Composer composer, int i) {
            if (d.P()) {
                d.Y(-1092249270, i, -1, "androidx.navigation.compose.ComposableSingletons$DialogNavigatorKt.lambda$-1092249270.<anonymous> (DialogNavigator.kt:58)");
            }
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((f0) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public final Function3<f0, Composer, Integer, Unit> a() {
        return b;
    }
}
