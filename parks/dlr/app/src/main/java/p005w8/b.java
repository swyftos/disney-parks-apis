package p005w8;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.f0;
import kotlin.jvm.functions.Function4;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class b {

    @NotNull
    public static final b a = new b();

    @NotNull
    private static Function4<z.b, f0, m, Integer, Unit> b = v.c(127448943, false, a.a);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function4<z.b, f0, m, Integer, Unit> {
        public static final a a = new a();

        a() {
        }

        public final void a(z.b bVar, f0 f0Var, m mVar, int i) {
            if (w.P()) {
                w.Y(127448943, i, -1, "androidx.navigation.compose.ComposableSingletons$ComposeNavigatorKt.lambda$127448943.<anonymous> (ComposeNavigator.kt:61)");
            }
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            a((z.b) obj, (f0) obj2, (m) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Function4<z.b, f0, m, Integer, Unit> a() {
        return b;
    }
}
