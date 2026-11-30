package kotlin;

import androidx.compose.foundation.layout.f3;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import p008n1.m;
import p008n1.w;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final o0 f9539a = new o0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static Function3<f3, m, Integer, Unit> f9540b = v.c(269254275, false, b.f9543a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static Function3<f3, m, Integer, Unit> f9541c = v.c(1260131259, false, a.f9542a);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<f3, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9542a = new a();

        a() {
        }

        public final void a(f3 f3Var, m mVar, int i6) {
            if (!mVar.e((i6 & 17) != 16, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(1260131259, i6, -1, "androidx.compose.material.ComposableSingletons$AppBarKt.lambda$1260131259.<anonymous> (AppBar.kt:164)");
            }
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((f3) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<f3, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f9543a = new b();

        b() {
        }

        public final void a(f3 f3Var, m mVar, int i6) {
            if (!mVar.e((i6 & 17) != 16, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(269254275, i6, -1, "androidx.compose.material.ComposableSingletons$AppBarKt.lambda$269254275.<anonymous> (AppBar.kt:88)");
            }
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((f3) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Function3<f3, m, Integer, Unit> a() {
        return f9541c;
    }

    @NotNull
    public final Function3<f3, m, Integer, Unit> b() {
        return f9540b;
    }
}
