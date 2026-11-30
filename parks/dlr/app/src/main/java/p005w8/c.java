package p005w8;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.f0;
import kotlin.jvm.functions.Function3;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class c {

    @NotNull
    public static final c a = new c();

    @NotNull
    private static Function3<f0, m, Integer, Unit> b = v.c(-1092249270, false, a.a);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<f0, m, Integer, Unit> {
        public static final a a = new a();

        a() {
        }

        public final void a(f0 f0Var, m mVar, int i) {
            if (w.P()) {
                w.Y(-1092249270, i, -1, "androidx.navigation.compose.ComposableSingletons$DialogNavigatorKt.lambda$-1092249270.<anonymous> (DialogNavigator.kt:58)");
            }
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((f0) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Function3<f0, m, Integer, Unit> a() {
        return b;
    }
}
