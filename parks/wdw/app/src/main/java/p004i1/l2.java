package p004i1;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p008n1.m;
import p008n1.w;
import v1.v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final l2 f13578a = new l2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static Function2<m, Integer, Unit> f13579b = v.c(-39202156, false, b.f13584a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static Function2<m, Integer, Unit> f13580c = v.c(1582488484, false, c.f13585a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static Function2<m, Integer, Unit> f13581d = v.c(414328099, false, d.f13586a);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static Function2<m, Integer, Unit> f13582e = v.c(-1514016380, false, a.f13583a);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f13583a = new a();

        a() {
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1514016380, i6, -1, "androidx.compose.material3.ComposableSingletons$ScaffoldKt.lambda$-1514016380.<anonymous> (Scaffold.kt:87)");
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
        public static final b f13584a = new b();

        b() {
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-39202156, i6, -1, "androidx.compose.material3.ComposableSingletons$ScaffoldKt.lambda$-39202156.<anonymous> (Scaffold.kt:84)");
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
        public static final c f13585a = new c();

        c() {
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(1582488484, i6, -1, "androidx.compose.material3.ComposableSingletons$ScaffoldKt.lambda$1582488484.<anonymous> (Scaffold.kt:85)");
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
    static final class d implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f13586a = new d();

        d() {
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(414328099, i6, -1, "androidx.compose.material3.ComposableSingletons$ScaffoldKt.lambda$414328099.<anonymous> (Scaffold.kt:86)");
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

    @NotNull
    public final Function2<m, Integer, Unit> a() {
        return f13582e;
    }

    @NotNull
    public final Function2<m, Integer, Unit> b() {
        return f13579b;
    }

    @NotNull
    public final Function2<m, Integer, Unit> c() {
        return f13580c;
    }

    @NotNull
    public final Function2<m, Integer, Unit> d() {
        return f13581d;
    }
}
