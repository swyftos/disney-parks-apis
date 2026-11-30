package fh0;

import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.coroutines.InMobileRootLogCallback;
import gh0.f0;
import gh0.h0;
import gh0.m0;
import gh0.u0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l0;
import oo0.g2;
import p001lh0.C0087c;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class a {
    public static final a a = new a();
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> b = s1.v.c(331152197, false, t.a);
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> c = s1.v.c(1752436318, false, q.a);
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> d = s1.v.c(242326187, false, r.a);
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> e = s1.v.c(-899602067, false, k.a);
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> f = s1.v.c(1604122825, false, n.a);
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> g = s1.v.c(-852522976, false, j.a);
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> h = s1.v.c(278263649, false, s.a);
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> i = s1.v.c(1409050274, false, m.a);
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> j = s1.v.c(-1755130397, false, e.a);
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> k = s1.v.c(-624343772, false, h.a);
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> l = s1.v.c(506442853, false, u.a);
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> m = s1.v.c(572024191, false, v.a);
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> n = s1.v.c(1702810816, false, p.a);
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> o = s1.v.c(-1690655072, false, c.a);
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> p = s1.v.c(-1981090537, false, g.a);
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> q = s1.v.c(-1079294572, false, C0065a.a);
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> r = s1.v.c(-1794801381, false, f.a);
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> s = s1.v.c(1659920708, false, o.a);
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> t = s1.v.c(-169095906, false, d.a);
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> u = s1.v.c(1027552049, false, l.a);
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> v = s1.v.c(-700682889, false, i.a);
    private static Function3<MarkdownComponentModel, Composer, Integer, Unit> w = s1.v.c(-1347673484, false, b.a);

    /* JADX INFO: renamed from: fh0.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class C0065a implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final C0065a a = new C0065a();

        C0065a() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= composer.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1079294572, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-1079294572.<anonymous> (MarkdownComponents.kt:200)");
            }
            f0.x(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getOrdered(), f0.B(markdownComponentModel), null, null, composer, 0, 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class b implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final b a = new b();

        b() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= composer.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1347673484, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-1347673484.<anonymous> (MarkdownComponents.kt:225)");
            }
            gh0.f.b(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getText(), null, composer, 0, 8);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class c implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final c a = new c();

        c() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= composer.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1690655072, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-1690655072.<anonymous> (MarkdownComponents.kt:194)");
            }
            gh0.d.c(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getQuote(), composer, 0, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    @SourceDebugExtension({"SMAP\nMarkdownComponents.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownComponents.kt\ncom/mikepenz/markdown/compose/components/ComposableSingletons$MarkdownComponentsKt$lambda$-169095906$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,230:1\n75#2:231\n*S KotlinDebug\n*F\n+ 1 MarkdownComponents.kt\ncom/mikepenz/markdown/compose/components/ComposableSingletons$MarkdownComponentsKt$lambda$-169095906$1\n*L\n215#1:231\n*E\n"})
    static final class d implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final d a = new d();

        d() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= composer.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-169095906, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-169095906.<anonymous> (MarkdownComponents.kt:211)");
            }
            oo0.a aVarA = oo0.d.a(markdownComponentModel.getNode(), no0.c.o);
            String strC = aVarA != null ? C0087c.c(aVarA, markdownComponentModel.getContent()) : null;
            if (strC != null) {
                oo0.a aVarA2 = oo0.d.a(markdownComponentModel.getNode(), no0.c.p);
                ((l0) composer.p(g2.Q())).a(strC, aVarA2 != null ? C0087c.c(aVarA2, markdownComponentModel.getContent()) : null);
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class e implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final e a = new e();

        e() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= composer.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1755130397, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-1755130397.<anonymous> (MarkdownComponents.kt:179)");
            }
            gh0.q.c(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getH4(), null, composer, 0, 8);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class f implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final f a = new f();

        f() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= composer.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1794801381, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-1794801381.<anonymous> (MarkdownComponents.kt:203)");
            }
            f0.l(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getBullet(), f0.B(markdownComponentModel), null, null, composer, 0, 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class g implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final g a = new g();

        g() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= composer.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1981090537, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-1981090537.<anonymous> (MarkdownComponents.kt:197)");
            }
            h0.b(markdownComponentModel.getContent(), markdownComponentModel.getNode(), null, markdownComponentModel.getTypography().getParagraph(), null, composer, 0, 20);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class h implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final h a = new h();

        h() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= composer.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-624343772, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-624343772.<anonymous> (MarkdownComponents.kt:182)");
            }
            gh0.q.c(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getH5(), null, composer, 0, 8);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class i implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final i a = new i();

        i() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= composer.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-700682889, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-700682889.<anonymous> (MarkdownComponents.kt:222)");
            }
            m0.e(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getTable(), null, null, null, composer, 0, 56);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class j implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final j a = new j();

        j() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= composer.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-852522976, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-852522976.<anonymous> (MarkdownComponents.kt:170)");
            }
            gh0.q.c(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getH1(), null, composer, 0, 8);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class k implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final k a = new k();

        k() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= composer.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-899602067, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$-899602067.<anonymous> (MarkdownComponents.kt:164)");
            }
            gh0.l.m(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getCode(), null, composer, 0, 8);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class l implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final l a = new l();

        l() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 17) == 16 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1027552049, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$1027552049.<anonymous> (MarkdownComponents.kt:219)");
            }
            gh0.n.b(g3.h(Modifier.a, 0.0f, 1, (Object) null), 0L, 0.0f, composer, 6, 6);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class m implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final m a = new m();

        m() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= composer.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1409050274, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$1409050274.<anonymous> (MarkdownComponents.kt:176)");
            }
            gh0.q.c(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getH3(), null, composer, 0, 8);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class n implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final n a = new n();

        n() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= composer.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1604122825, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$1604122825.<anonymous> (MarkdownComponents.kt:167)");
            }
            gh0.l.k(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getCode(), null, composer, 0, 8);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class o implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final o a = new o();

        o() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= composer.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1659920708, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$1659920708.<anonymous> (MarkdownComponents.kt:206)");
            }
            gh0.t.c(markdownComponentModel.getContent(), markdownComponentModel.getNode(), composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class p implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final p a = new p();

        p() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= composer.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1702810816, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$1702810816.<anonymous> (MarkdownComponents.kt:191)");
            }
            gh0.q.c(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getH2(), no0.e.w, composer, 0, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class q implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final q a = new q();

        q() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= composer.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1752436318, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$1752436318.<anonymous> (MarkdownComponents.kt:160)");
            }
            u0.j(fh0.f.b(markdownComponentModel), null, markdownComponentModel.getTypography().getText(), composer, 0, 2);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class r implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final r a = new r();

        r() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 17) == 16 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(242326187, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$242326187.<anonymous> (MarkdownComponents.kt:162)");
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class s implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final s a = new s();

        s() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= composer.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(278263649, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$278263649.<anonymous> (MarkdownComponents.kt:173)");
            }
            gh0.q.c(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getH2(), null, composer, 0, 8);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class t implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final t a = new t();

        t() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 17) == 16 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(331152197, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$331152197.<anonymous> (MarkdownComponents.kt:66)");
            }
            fh0.b.a.o();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class u implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final u a = new u();

        u() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= composer.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(506442853, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$506442853.<anonymous> (MarkdownComponents.kt:185)");
            }
            gh0.q.c(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getH6(), null, composer, 0, 8);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    static final class v implements Function3<MarkdownComponentModel, Composer, Integer, Unit> {
        public static final v a = new v();

        v() {
        }

        public final void a(MarkdownComponentModel markdownComponentModel, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(markdownComponentModel, "it");
            if ((i & 6) == 0) {
                i |= composer.changed(markdownComponentModel) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.c()) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(572024191, i, -1, "com.mikepenz.markdown.compose.components.ComposableSingletons$MarkdownComponentsKt.lambda$572024191.<anonymous> (MarkdownComponents.kt:188)");
            }
            gh0.q.c(markdownComponentModel.getContent(), markdownComponentModel.getNode(), markdownComponentModel.getTypography().getH1(), no0.e.w, composer, 0, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((MarkdownComponentModel) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> a() {
        return q;
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> b() {
        return w;
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> c() {
        return o;
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> d() {
        return t;
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> e() {
        return j;
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> f() {
        return r;
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> g() {
        return p;
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> h() {
        return k;
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> i() {
        return v;
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> j() {
        return g;
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> k() {
        return e;
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> l() {
        return u;
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> m() {
        return i;
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> n() {
        return f;
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> o() {
        return s;
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> p() {
        return n;
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> q() {
        return c;
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> r() {
        return d;
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> s() {
        return h;
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> t() {
        return b;
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> u() {
        return l;
    }

    public final Function3<MarkdownComponentModel, Composer, Integer, Unit> v() {
        return m;
    }
}
