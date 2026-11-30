package lg0;

import androidx.compose.foundation.layout.i3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mg0.f0;
import mg0.h0;
import mg0.m0;
import mg0.u0;
import n1.w;
import org.jetbrains.annotations.NotNull;
import p001qg0.l0;
import p002rg0.C0106c;
import ro0.w2;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class a {

    @NotNull
    public static final a a = new a();

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> b = v1.v.c(331152197, false, t.a);

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> c = v1.v.c(1752436318, false, q.a);

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> d = v1.v.c(242326187, false, r.a);

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> e = v1.v.c(-899602067, false, k.a);

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> f = v1.v.c(1604122825, false, n.a);

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> g = v1.v.c(-852522976, false, j.a);

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> h = v1.v.c(278263649, false, s.a);

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> i = v1.v.c(1409050274, false, m.a);

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> j = v1.v.c(-1755130397, false, e.a);

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> k = v1.v.c(-624343772, false, h.a);

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> l = v1.v.c(506442853, false, u.a);

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> m = v1.v.c(572024191, false, v.a);

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> n = v1.v.c(1702810816, false, p.a);

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> o = v1.v.c(-1690655072, false, c.a);

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> p = v1.v.c(-1981090537, false, g.a);

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> q = v1.v.c(-1079294572, false, C0088a.a);

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> r = v1.v.c(-1794801381, false, f.a);

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> s = v1.v.c(1659920708, false, o.a);

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> t = v1.v.c(-169095906, false, d.a);

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> u = v1.v.c(1027552049, false, l.a);

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> v = v1.v.c(-700682889, false, i.a);

    @NotNull
    private static Function3<MarkdownComponentModel, n1.m, Integer, Unit> w = v1.v.c(-1347673484, false, b.a);

    /* JADX INFO: renamed from: lg0.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C0088a implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final C0088a a = new C0088a();

        C0088a() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= mVar.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1079294572, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-1079294572.<anonymous> (MarkdownComponents.kt:200)");
            }
            f0.x(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getOrdered(), f0.B(markdownComponentModel), null, null, mVar, 0, 48);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final b a = new b();

        b() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= mVar.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1347673484, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-1347673484.<anonymous> (MarkdownComponents.kt:225)");
            }
            mg0.f.b(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String(), null, mVar, 0, 8);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final c a = new c();

        c() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= mVar.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1690655072, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-1690655072.<anonymous> (MarkdownComponents.kt:194)");
            }
            mg0.d.c(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getQuote(), mVar, 0, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMarkdownComponents.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownComponents.kt\ncom/mikepenz/markdown/compose/components/ComposableSingletons$MarkdownComponentsKt$lambda$-169095906$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,230:1\n75#2:231\n*S KotlinDebug\n*F\n+ 1 MarkdownComponents.kt\ncom/mikepenz/markdown/compose/components/ComposableSingletons$MarkdownComponentsKt$lambda$-169095906$1\n*L\n215#1:231\n*E\n"})
    static final class d implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final d a = new d();

        d() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= mVar.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-169095906, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-169095906.<anonymous> (MarkdownComponents.kt:211)");
            }
            ro0.a aVarA = ro0.d.a(markdownComponentModel.getNode(), qo0.c.o);
            String strC = aVarA != null ? C0106c.c(aVarA, markdownComponentModel.getContent()) : null;
            if (strC != null) {
                ro0.a aVarA2 = ro0.d.a(markdownComponentModel.getNode(), qo0.c.p);
                ((l0) mVar.l(w2.Q())).a(strC, aVarA2 != null ? C0106c.c(aVarA2, markdownComponentModel.getContent()) : null);
            }
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final e a = new e();

        e() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= mVar.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1755130397, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-1755130397.<anonymous> (MarkdownComponents.kt:179)");
            }
            mg0.q.c(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getH4(), null, mVar, 0, 8);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final f a = new f();

        f() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= mVar.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1794801381, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-1794801381.<anonymous> (MarkdownComponents.kt:203)");
            }
            f0.l(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getBullet(), f0.B(markdownComponentModel), null, null, mVar, 0, 48);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class g implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final g a = new g();

        g() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= mVar.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1981090537, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-1981090537.<anonymous> (MarkdownComponents.kt:197)");
            }
            h0.b(markdownComponentModel.getContent(), markdownComponentModel.getNode(), null, markdownComponentModel.getTypography().getParagraph(), null, mVar, 0, 20);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class h implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final h a = new h();

        h() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= mVar.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-624343772, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-624343772.<anonymous> (MarkdownComponents.kt:182)");
            }
            mg0.q.c(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getH5(), null, mVar, 0, 8);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class i implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final i a = new i();

        i() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= mVar.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-700682889, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-700682889.<anonymous> (MarkdownComponents.kt:222)");
            }
            m0.e(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getTable(), null, null, null, mVar, 0, 56);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class j implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final j a = new j();

        j() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= mVar.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-852522976, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-852522976.<anonymous> (MarkdownComponents.kt:170)");
            }
            mg0.q.c(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getH1(), null, mVar, 0, 8);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class k implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final k a = new k();

        k() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= mVar.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-899602067, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-899602067.<anonymous> (MarkdownComponents.kt:164)");
            }
            mg0.l.m(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getCode(), null, mVar, 0, 8);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class l implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final l a = new l();

        l() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 17) == 16 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(1027552049, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$1027552049.<anonymous> (MarkdownComponents.kt:219)");
            }
            mg0.n.b(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), 0L, 0.0f, mVar, 6, 6);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class m implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final m a = new m();

        m() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= mVar.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(1409050274, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$1409050274.<anonymous> (MarkdownComponents.kt:176)");
            }
            mg0.q.c(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getH3(), null, mVar, 0, 8);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class n implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final n a = new n();

        n() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= mVar.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(1604122825, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$1604122825.<anonymous> (MarkdownComponents.kt:167)");
            }
            mg0.l.k(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getCode(), null, mVar, 0, 8);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class o implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final o a = new o();

        o() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= mVar.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(1659920708, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$1659920708.<anonymous> (MarkdownComponents.kt:206)");
            }
            mg0.t.c(markdownComponentModel.getContent(), markdownComponentModel.getNode(), mVar, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class p implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final p a = new p();

        p() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= mVar.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(1702810816, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$1702810816.<anonymous> (MarkdownComponents.kt:191)");
            }
            mg0.q.c(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getH2(), qo0.e.w, mVar, 0, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class q implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final q a = new q();

        q() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= mVar.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(1752436318, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$1752436318.<anonymous> (MarkdownComponents.kt:160)");
            }
            u0.j(lg0.f.b(markdownComponentModel), null, markdownComponentModel.getTypography().getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String(), mVar, 0, 2);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class r implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final r a = new r();

        r() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 17) == 16 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(242326187, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$242326187.<anonymous> (MarkdownComponents.kt:162)");
            }
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class s implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final s a = new s();

        s() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= mVar.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(278263649, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$278263649.<anonymous> (MarkdownComponents.kt:173)");
            }
            mg0.q.c(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getH2(), null, mVar, 0, 8);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class t implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final t a = new t();

        t() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 17) == 16 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(331152197, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$331152197.<anonymous> (MarkdownComponents.kt:66)");
            }
            lg0.b.a.o();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class u implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final u a = new u();

        u() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= mVar.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(506442853, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$506442853.<anonymous> (MarkdownComponents.kt:185)");
            }
            mg0.q.c(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getH6(), null, mVar, 0, 8);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class v implements Function3<MarkdownComponentModel, n1.m, Integer, Unit> {
        public static final v a = new v();

        v() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= mVar.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && mVar.b()) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(572024191, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$572024191.<anonymous> (MarkdownComponents.kt:188)");
            }
            mg0.q.c(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getH1(), qo0.e.w, mVar, 0, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> a() {
        return q;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> b() {
        return w;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> c() {
        return o;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> d() {
        return t;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> e() {
        return j;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> f() {
        return r;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> g() {
        return p;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> h() {
        return k;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> i() {
        return v;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> j() {
        return g;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> k() {
        return e;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> l() {
        return u;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> m() {
        return i;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> n() {
        return f;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> o() {
        return s;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> p() {
        return n;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> q() {
        return c;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> r() {
        return d;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> s() {
        return h;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> t() {
        return b;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> u() {
        return l;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, n1.m, Integer, Unit> v() {
        return m;
    }
}
