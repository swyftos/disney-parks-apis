package kotlin;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import p008n1.m;
import p008n1.w;
import v1.v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final p0 f9428a = new p0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static Function2<m, Integer, Unit> f9429b = v.c(866784315, false, g.f9443a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static Function2<m, Integer, Unit> f9430c = v.c(1714259275, false, e.f9441a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static Function3<g7, m, Integer, Unit> f9431d = v.c(-1836397928, false, d.f9440a);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static Function2<m, Integer, Unit> f9432e = v.c(-1406416085, false, b.f9438a);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static Function2<m, Integer, Unit> f9433f = v.c(566090785, false, f.f9442a);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private static Function2<m, Integer, Unit> f9434g = v.c(-1624772335, false, c.f9439a);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static Function3<g7, m, Integer, Unit> f9435h = v.c(939725476, false, h.f9444a);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private static Function2<m, Integer, Unit> f9436i = v.c(-1341284559, false, a.f9437a);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9437a = new a();

        a() {
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1341284559, i6, -1, "androidx.compose.material.ComposableSingletons$ScaffoldKt.lambda$-1341284559.<anonymous> (Scaffold.kt:308)");
            }
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f9438a = new b();

        b() {
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1406416085, i6, -1, "androidx.compose.material.ComposableSingletons$ScaffoldKt.lambda$-1406416085.<anonymous> (Scaffold.kt:183)");
            }
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f9439a = new c();

        c() {
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1624772335, i6, -1, "androidx.compose.material.ComposableSingletons$ScaffoldKt.lambda$-1624772335.<anonymous> (Scaffold.kt:306)");
            }
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function3<g7, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f9440a = new d();

        d() {
        }

        public final void a(g7 g7Var, m mVar, int i6) {
            if ((i6 & 6) == 0) {
                i6 |= mVar.changed(g7Var) ? 4 : 2;
            }
            if (!mVar.e((i6 & 19) != 18, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1836397928, i6, -1, "androidx.compose.material.ComposableSingletons$ScaffoldKt.lambda$-1836397928.<anonymous> (Scaffold.kt:182)");
            }
            f7.f(g7Var, null, null, mVar, i6 & 14, 6);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((g7) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f9441a = new e();

        e() {
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(1714259275, i6, -1, "androidx.compose.material.ComposableSingletons$ScaffoldKt.lambda$1714259275.<anonymous> (Scaffold.kt:181)");
            }
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f9442a = new f();

        f() {
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(566090785, i6, -1, "androidx.compose.material.ComposableSingletons$ScaffoldKt.lambda$566090785.<anonymous> (Scaffold.kt:305)");
            }
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class g implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f9443a = new g();

        g() {
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(866784315, i6, -1, "androidx.compose.material.ComposableSingletons$ScaffoldKt.lambda$866784315.<anonymous> (Scaffold.kt:180)");
            }
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class h implements Function3<g7, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f9444a = new h();

        h() {
        }

        public final void a(g7 g7Var, m mVar, int i6) {
            if ((i6 & 6) == 0) {
                i6 |= mVar.changed(g7Var) ? 4 : 2;
            }
            if (!mVar.e((i6 & 19) != 18, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(939725476, i6, -1, "androidx.compose.material.ComposableSingletons$ScaffoldKt.lambda$939725476.<anonymous> (Scaffold.kt:307)");
            }
            f7.f(g7Var, null, null, mVar, i6 & 14, 6);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((g7) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Function2<m, Integer, Unit> a() {
        return f9436i;
    }

    @NotNull
    public final Function2<m, Integer, Unit> b() {
        return f9432e;
    }

    @NotNull
    public final Function2<m, Integer, Unit> c() {
        return f9434g;
    }

    @NotNull
    public final Function3<g7, m, Integer, Unit> d() {
        return f9431d;
    }

    @NotNull
    public final Function2<m, Integer, Unit> e() {
        return f9430c;
    }

    @NotNull
    public final Function2<m, Integer, Unit> f() {
        return f9433f;
    }

    @NotNull
    public final Function2<m, Integer, Unit> g() {
        return f9429b;
    }

    @NotNull
    public final Function3<g7, m, Integer, Unit> h() {
        return f9435h;
    }
}
