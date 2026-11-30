package z2;

import androidx.compose.ui.platform.j3;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\ba\u0018\u0000 ,2\u00020\u0001:\u0001\u0011R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u00020\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0013\u001a\u00020\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0019\u001a\u00020\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001f\u001a\u00020\u001a8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010%\u001a\u00020 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010+\u001a\u00020&8&@&X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006-À\u0006\u0001"}, d2 = {"Lz2/g;", "", "Lx2/d0;", "getMeasurePolicy", "()Lx2/d0;", "k", "(Lx2/d0;)V", "measurePolicy", "Lx3/t;", "getLayoutDirection", "()Lx3/t;", "c", "(Lx3/t;)V", "layoutDirection", "Lx3/d;", "getDensity", "()Lx3/d;", "a", "(Lx3/d;)V", "density", "Landroidx/compose/ui/e;", "getModifier", "()Landroidx/compose/ui/e;", "i", "(Landroidx/compose/ui/e;)V", "modifier", "Landroidx/compose/ui/platform/j3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/j3;", "n", "(Landroidx/compose/ui/platform/j3;)V", "viewConfiguration", "Ln1/i0;", "getCompositionLocalMap", "()Ln1/i0;", "e", "(Ln1/i0;)V", "compositionLocalMap", "", "getCompositeKeyHash", "()I", "f", "(I)V", "compositeKeyHash", "k0", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
public interface g {

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f23343a;

    /* JADX INFO: renamed from: z2.g$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR.\u0010\u0016\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R.\u0010\u0019\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u000b\u0010\u0015R.\u0010\u001c\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015R.\u0010\u001e\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R.\u0010!\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b \u0010\u0013\u001a\u0004\b\u0012\u0010\u0015R.\u0010#\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b\f\u0010\u0013\u001a\u0004\b \u0010\u0015R.\u0010&\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b%\u0010\u0013\u001a\u0004\b\u0006\u0010\u0015¨\u0006'"}, d2 = {"Lz2/g$a;", "", "<init>", "()V", "Lkotlin/Function0;", "Lz2/g;", "b", "Lkotlin/jvm/functions/Function0;", "a", "()Lkotlin/jvm/functions/Function0;", "Constructor", "c", "i", "VirtualConstructor", "Lkotlin/Function2;", "Landroidx/compose/ui/e;", "", "Lkotlin/ExtensionFunctionType;", "d", "Lkotlin/jvm/functions/Function2;", "f", "()Lkotlin/jvm/functions/Function2;", "SetModifier", "Lx3/d;", "e", "SetDensity", "Ln1/i0;", "g", "SetResolvedCompositionLocals", "Lx2/d0;", "SetMeasurePolicy", "Lx3/t;", "h", "SetLayoutDirection", "Landroidx/compose/ui/platform/j3;", "SetViewConfiguration", "", "j", "SetCompositeKeyHash", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f23343a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final Function0<g> Constructor = j0.INSTANCE.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final Function0<g> VirtualConstructor = h.f23360l;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final Function2<g, androidx.compose.ui.e, Unit> SetModifier = e.f23357l;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final Function2<g, x3.d, Unit> SetDensity = b.f23354l;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final Function2<g, p008n1.i0, Unit> SetResolvedCompositionLocals = f.f23358l;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final Function2<g, x2.d0, Unit> SetMeasurePolicy = d.f23356l;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final Function2<g, x3.t, Unit> SetLayoutDirection = c.f23355l;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final Function2<g, j3, Unit> SetViewConfiguration = C0294g.f23359l;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final Function2<g, Integer, Unit> SetCompositeKeyHash = C0293a.f23353l;

        /* JADX INFO: renamed from: z2.g$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz2/g;", "", "it", "", "a", "(Lz2/g;I)V"}, k = 3, mv = {2, 0, 0})
        static final class C0293a extends Lambda implements Function2<g, Integer, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final C0293a f23353l = new C0293a();

            C0293a() {
                super(2);
            }

            public final void a(g gVar, int i6) {
                gVar.f(i6);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((g) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: z2.g$a$b */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz2/g;", "Lx3/d;", "it", "", "a", "(Lz2/g;Lx3/d;)V"}, k = 3, mv = {2, 0, 0})
        static final class b extends Lambda implements Function2<g, x3.d, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final b f23354l = new b();

            b() {
                super(2);
            }

            public final void a(g gVar, x3.d dVar) {
                gVar.a(dVar);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((g) obj, (x3.d) obj2);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: z2.g$a$c */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz2/g;", "Lx3/t;", "it", "", "a", "(Lz2/g;Lx3/t;)V"}, k = 3, mv = {2, 0, 0})
        static final class c extends Lambda implements Function2<g, x3.t, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final c f23355l = new c();

            c() {
                super(2);
            }

            public final void a(g gVar, x3.t tVar) {
                gVar.c(tVar);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((g) obj, (x3.t) obj2);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: z2.g$a$d */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz2/g;", "Lx2/d0;", "it", "", "a", "(Lz2/g;Lx2/d0;)V"}, k = 3, mv = {2, 0, 0})
        static final class d extends Lambda implements Function2<g, x2.d0, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final d f23356l = new d();

            d() {
                super(2);
            }

            public final void a(g gVar, x2.d0 d0Var) {
                gVar.k(d0Var);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((g) obj, (x2.d0) obj2);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: z2.g$a$e */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz2/g;", "Landroidx/compose/ui/e;", "it", "", "a", "(Lz2/g;Landroidx/compose/ui/e;)V"}, k = 3, mv = {2, 0, 0})
        static final class e extends Lambda implements Function2<g, androidx.compose.ui.e, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final e f23357l = new e();

            e() {
                super(2);
            }

            public final void a(g gVar, androidx.compose.ui.e eVar) {
                gVar.i(eVar);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((g) obj, (androidx.compose.ui.e) obj2);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: z2.g$a$f */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz2/g;", "Ln1/i0;", "it", "", "a", "(Lz2/g;Ln1/i0;)V"}, k = 3, mv = {2, 0, 0})
        static final class f extends Lambda implements Function2<g, p008n1.i0, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final f f23358l = new f();

            f() {
                super(2);
            }

            public final void a(g gVar, p008n1.i0 i0Var) {
                gVar.e(i0Var);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((g) obj, (p008n1.i0) obj2);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: z2.g$a$g, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz2/g;", "Landroidx/compose/ui/platform/j3;", "it", "", "a", "(Lz2/g;Landroidx/compose/ui/platform/j3;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0294g extends Lambda implements Function2<g, j3, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final C0294g f23359l = new C0294g();

            C0294g() {
                super(2);
            }

            public final void a(g gVar, j3 j3Var) {
                gVar.n(j3Var);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((g) obj, (j3) obj2);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: z2.g$a$h */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lz2/j0;", "f", "()Lz2/j0;"}, k = 3, mv = {2, 0, 0})
        static final class h extends Lambda implements Function0<j0> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final h f23360l = new h();

            h() {
                super(0);
            }

            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public final j0 invoke() {
                return new j0(true, 0, 2, null);
            }
        }

        private Companion() {
        }

        @NotNull
        public final Function0<g> a() {
            return Constructor;
        }

        @NotNull
        public final Function2<g, Integer, Unit> b() {
            return SetCompositeKeyHash;
        }

        @NotNull
        public final Function2<g, x3.d, Unit> c() {
            return SetDensity;
        }

        @NotNull
        public final Function2<g, x3.t, Unit> d() {
            return SetLayoutDirection;
        }

        @NotNull
        public final Function2<g, x2.d0, Unit> e() {
            return SetMeasurePolicy;
        }

        @NotNull
        public final Function2<g, androidx.compose.ui.e, Unit> f() {
            return SetModifier;
        }

        @NotNull
        public final Function2<g, p008n1.i0, Unit> g() {
            return SetResolvedCompositionLocals;
        }

        @NotNull
        public final Function2<g, j3, Unit> h() {
            return SetViewConfiguration;
        }

        @NotNull
        public final Function0<g> i() {
            return VirtualConstructor;
        }
    }

    void a(@NotNull x3.d dVar);

    void c(@NotNull x3.t tVar);

    void e(@NotNull p008n1.i0 i0Var);

    void f(int i6);

    void i(@NotNull androidx.compose.ui.e eVar);

    void k(@NotNull x2.d0 d0Var);

    void n(@NotNull j3 j3Var);
}
