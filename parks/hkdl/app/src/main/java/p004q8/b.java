package p004q8;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.view.f0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class b {
    public static final b a = new b();
    private static Function4<y.b, f0, Composer, Integer, Unit> b = v.c(127448943, false, a.a);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function4<y.b, f0, Composer, Integer, Unit> {
        public static final a a = new a();

        a() {
        }

        public final void a(y.b bVar, f0 f0Var, Composer composer, int i) {
            if (d.P()) {
                d.Y(127448943, i, -1, "androidx.navigation.compose.ComposableSingletons$ComposeNavigatorKt.lambda$127448943.<anonymous> (ComposeNavigator.kt:61)");
            }
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            a((y.b) obj, (f0) obj2, (Composer) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    public final Function4<y.b, f0, Composer, Integer, Unit> a() {
        return b;
    }
}
