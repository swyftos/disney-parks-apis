package w2;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.h3;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\ba\u0018\u0000 ,2\u00020\u0001:\u0001-R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u00020\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0013\u001a\u00020\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0019\u001a\u00020\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001f\u001a\u00020\u001a8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010%\u001a\u00020 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010+\u001a\u00020&8&@&X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006.À\u0006\u0001"}, d2 = {"Lw2/g;", "", "Lu2/d0;", "getMeasurePolicy", "()Lu2/d0;", "k", "(Lu2/d0;)V", "measurePolicy", "Lu3/t;", "getLayoutDirection", "()Lu3/t;", "c", "(Lu3/t;)V", "layoutDirection", "Lu3/d;", "getDensity", "()Lu3/d;", "d", "(Lu3/d;)V", "density", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "h", "(Landroidx/compose/ui/Modifier;)V", "modifier", "Landroidx/compose/ui/platform/h3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/h3;", "m", "(Landroidx/compose/ui/platform/h3;)V", "viewConfiguration", "Lk1/c0;", "getCompositionLocalMap", "()Lk1/c0;", "q", "(Lk1/c0;)V", "compositionLocalMap", "", "getCompositeKeyHash", "()I", "e", "(I)V", "compositeKeyHash", "y0", "a", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
public interface g {

    /* JADX INFO: renamed from: y0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f22484a;

    /* JADX INFO: renamed from: w2.g$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR.\u0010\u0016\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R.\u0010\u0019\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u000b\u0010\u0015R.\u0010\u001c\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015R.\u0010\u001e\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R.\u0010!\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b \u0010\u0013\u001a\u0004\b\u0012\u0010\u0015R.\u0010#\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b\f\u0010\u0013\u001a\u0004\b \u0010\u0015R.\u0010&\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b%\u0010\u0013\u001a\u0004\b\u0006\u0010\u0015¨\u0006'"}, d2 = {"Lw2/g$a;", "", "<init>", "()V", "Lkotlin/Function0;", "Lw2/g;", "b", "Lkotlin/jvm/functions/Function0;", "a", "()Lkotlin/jvm/functions/Function0;", "Constructor", "c", "i", "VirtualConstructor", "Lkotlin/Function2;", "Landroidx/compose/ui/Modifier;", "", "Lkotlin/ExtensionFunctionType;", "d", "Lkotlin/jvm/functions/Function2;", "f", "()Lkotlin/jvm/functions/Function2;", "SetModifier", "Lu3/d;", "e", "SetDensity", "Lk1/c0;", "g", "SetResolvedCompositionLocals", "Lu2/d0;", "SetMeasurePolicy", "Lu3/t;", "h", "SetLayoutDirection", "Landroidx/compose/ui/platform/h3;", "SetViewConfiguration", "", "j", "SetCompositeKeyHash", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f22484a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final Function0<g> Constructor = j0.INSTANCE.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private static final Function0<g> VirtualConstructor = h.f22501a;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private static final Function2<g, Modifier, Unit> SetModifier = e.f22498a;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private static final Function2<g, u3.d, Unit> SetDensity = b.f22495a;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private static final Function2<g, p008k1.c0, Unit> SetResolvedCompositionLocals = f.f22499a;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private static final Function2<g, u2.d0, Unit> SetMeasurePolicy = d.f22497a;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private static final Function2<g, u3.t, Unit> SetLayoutDirection = c.f22496a;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private static final Function2<g, h3, Unit> SetViewConfiguration = C0293g.f22500a;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private static final Function2<g, Integer, Unit> SetCompositeKeyHash = C0292a.f22494a;

        /* JADX INFO: renamed from: w2.g$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lw2/g;", "", "it", "", "a", "(Lw2/g;I)V"}, k = 3, mv = {2, 0, 0})
        static final class C0292a extends Lambda implements Function2<g, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0292a f22494a = new C0292a();

            C0292a() {
                super(2);
            }

            public final void a(g gVar, int i6) {
                gVar.e(i6);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((g) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: w2.g$a$b */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lw2/g;", "Lu3/d;", "it", "", "a", "(Lw2/g;Lu3/d;)V"}, k = 3, mv = {2, 0, 0})
        static final class b extends Lambda implements Function2<g, u3.d, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f22495a = new b();

            b() {
                super(2);
            }

            public final void a(g gVar, u3.d dVar) {
                gVar.d(dVar);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((g) obj, (u3.d) obj2);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: w2.g$a$c */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lw2/g;", "Lu3/t;", "it", "", "a", "(Lw2/g;Lu3/t;)V"}, k = 3, mv = {2, 0, 0})
        static final class c extends Lambda implements Function2<g, u3.t, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f22496a = new c();

            c() {
                super(2);
            }

            public final void a(g gVar, u3.t tVar) {
                gVar.c(tVar);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((g) obj, (u3.t) obj2);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: w2.g$a$d */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lw2/g;", "Lu2/d0;", "it", "", "a", "(Lw2/g;Lu2/d0;)V"}, k = 3, mv = {2, 0, 0})
        static final class d extends Lambda implements Function2<g, u2.d0, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final d f22497a = new d();

            d() {
                super(2);
            }

            public final void a(g gVar, u2.d0 d0Var) {
                gVar.k(d0Var);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((g) obj, (u2.d0) obj2);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: w2.g$a$e */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lw2/g;", "Landroidx/compose/ui/Modifier;", "it", "", "a", "(Lw2/g;Landroidx/compose/ui/Modifier;)V"}, k = 3, mv = {2, 0, 0})
        static final class e extends Lambda implements Function2<g, Modifier, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final e f22498a = new e();

            e() {
                super(2);
            }

            public final void a(g gVar, Modifier modifier) {
                gVar.h(modifier);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((g) obj, (Modifier) obj2);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: w2.g$a$f */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lw2/g;", "Lk1/c0;", "it", "", "a", "(Lw2/g;Lk1/c0;)V"}, k = 3, mv = {2, 0, 0})
        static final class f extends Lambda implements Function2<g, p008k1.c0, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final f f22499a = new f();

            f() {
                super(2);
            }

            public final void a(g gVar, p008k1.c0 c0Var) {
                gVar.q(c0Var);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((g) obj, (p008k1.c0) obj2);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: w2.g$a$g, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lw2/g;", "Landroidx/compose/ui/platform/h3;", "it", "", "a", "(Lw2/g;Landroidx/compose/ui/platform/h3;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0293g extends Lambda implements Function2<g, h3, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0293g f22500a = new C0293g();

            C0293g() {
                super(2);
            }

            public final void a(g gVar, h3 h3Var) {
                gVar.m(h3Var);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((g) obj, (h3) obj2);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: w2.g$a$h */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw2/j0;", "a", "()Lw2/j0;"}, k = 3, mv = {2, 0, 0})
        static final class h extends Lambda implements Function0<j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final h f22501a = new h();

            h() {
                super(0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final j0 invoke() {
                return new j0(true, 0, 2, null);
            }
        }

        private Companion() {
        }

        public final Function0<g> a() {
            return Constructor;
        }

        public final Function2<g, Integer, Unit> b() {
            return SetCompositeKeyHash;
        }

        public final Function2<g, u3.d, Unit> c() {
            return SetDensity;
        }

        public final Function2<g, u3.t, Unit> d() {
            return SetLayoutDirection;
        }

        public final Function2<g, u2.d0, Unit> e() {
            return SetMeasurePolicy;
        }

        public final Function2<g, Modifier, Unit> f() {
            return SetModifier;
        }

        public final Function2<g, p008k1.c0, Unit> g() {
            return SetResolvedCompositionLocals;
        }

        public final Function2<g, h3, Unit> h() {
            return SetViewConfiguration;
        }

        public final Function0<g> i() {
            return VirtualConstructor;
        }
    }

    void c(u3.t tVar);

    void d(u3.d dVar);

    void e(int i6);

    void h(Modifier modifier);

    void k(u2.d0 d0Var);

    void m(h3 h3Var);

    void q(p008k1.c0 c0Var);
}
