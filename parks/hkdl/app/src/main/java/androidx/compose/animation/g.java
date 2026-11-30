package androidx.compose.animation;

import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.layout.v;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.n3;
import p010y.ChangeSize;
import p010y.Slide;
import p010y.q;
import u2.c0;
import u2.e0;
import u3.n;
import u3.r;
import u3.t;
import z.h0;
import z.h2;
import z.p;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001aJ#\u0010'\u001a\u00020$*\u00020\u001f2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u001d\u0010(\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b(\u0010\u001aR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R:\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R:\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00100\u001a\u0004\b6\u00102\"\u0004\b7\u00104R:\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00100\u001a\u0004\b9\u00102\"\u0004\b:\u00104R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\b\u0012\u0010I\"\u0004\bJ\u0010KR\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010W\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR$\u0010\\\u001a\u00020\"2\u0006\u0010X\u001a\u00020\"8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bY\u0010V\"\u0004\bZ\u0010[R$\u0010d\u001a\u0004\u0018\u00010]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR4\u0010m\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060g0e¢\u0006\u0002\bh8\u0006¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR4\u0010p\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0g0e¢\u0006\u0002\bh8\u0006¢\u0006\f\n\u0004\bn\u0010j\u001a\u0004\bo\u0010lR\u0013\u0010r\u001a\u0004\u0018\u00010]8F¢\u0006\u0006\u001a\u0004\bq\u0010a¨\u0006s"}, d2 = {"Landroidx/compose/animation/g;", "Ly/q;", "Lz/h2;", "Ly/k;", "transition", "Lz/h2$a;", "Lu3/r;", "Lz/p;", "sizeAnimation", "Lu3/n;", "offsetAnimation", "slideAnimation", "Landroidx/compose/animation/h;", "enter", "Landroidx/compose/animation/j;", "exit", "Lkotlin/Function0;", "", "isEnabled", "Ly/p;", "graphicsLayerBlock", "<init>", "(Lz/h2;Lz/h2$a;Lz/h2$a;Lz/h2$a;Landroidx/compose/animation/h;Landroidx/compose/animation/j;Lkotlin/jvm/functions/Function0;Ly/p;)V", "targetState", "fullSize", "Y2", "(Ly/k;J)J", "", "v2", "()V", "a3", "Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;", "measure", "Z2", "b", "Lz/h2;", "getTransition", "()Lz/h2;", "X2", "(Lz/h2;)V", "c", "Lz/h2$a;", "getSizeAnimation", "()Lz/h2$a;", "V2", "(Lz/h2$a;)V", "d", "getOffsetAnimation", "U2", "e", "getSlideAnimation", "W2", "f", "Landroidx/compose/animation/h;", "N2", "()Landroidx/compose/animation/h;", "Q2", "(Landroidx/compose/animation/h;)V", "g", "Landroidx/compose/animation/j;", "O2", "()Landroidx/compose/animation/j;", "R2", "(Landroidx/compose/animation/j;)V", "h", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "P2", "(Lkotlin/jvm/functions/Function0;)V", "i", "Ly/p;", "getGraphicsLayerBlock", "()Ly/p;", "S2", "(Ly/p;)V", "j", "Z", "lookaheadConstraintsAvailable", "k", "J", "lookaheadSize", "value", "l", "T2", "(J)V", "lookaheadConstraints", "Ly1/e;", "m", "Ly1/e;", "getCurrentAlignment", "()Ly1/e;", "setCurrentAlignment", "(Ly1/e;)V", "currentAlignment", "Lkotlin/Function1;", "Lz/h2$b;", "Lz/h0;", "Lkotlin/ExtensionFunctionType;", "n", "Lkotlin/jvm/functions/Function1;", "getSizeTransitionSpec", "()Lkotlin/jvm/functions/Function1;", "sizeTransitionSpec", "o", "getSlideSpec", "slideSpec", "M2", "alignment", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionModifierNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1274:1\n30#2:1275\n30#2:1281\n80#3:1276\n85#3:1278\n90#3:1280\n80#3:1282\n85#3:1284\n90#3:1286\n54#4:1277\n59#4:1279\n54#4:1283\n59#4:1285\n1#5:1287\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionModifierNode\n*L\n1161#1:1275\n1172#1:1281\n1161#1:1276\n1164#1:1278\n1164#1:1280\n1172#1:1282\n1189#1:1284\n1189#1:1286\n1164#1:1277\n1164#1:1279\n1189#1:1283\n1189#1:1285\n*E\n"})
final class g extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private h2<p010y.k> transition;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private h2<p010y.k>.a<r, p> sizeAnimation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private h2<p010y.k>.a<n, p> offsetAnimation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private h2<p010y.k>.a<n, p> slideAnimation;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private androidx.compose.animation.h enter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private androidx.compose.animation.j exit;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Function0<Boolean> isEnabled;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private p010y.p graphicsLayerBlock;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean lookaheadConstraintsAvailable;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private y1.e currentAlignment;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private long lookaheadSize = androidx.compose.animation.e.c();

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private long lookaheadConstraints = u3.c.b(0, 0, 0, 0, 15, null);

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final Function1<h2.b<p010y.k>, h0<r>> sizeTransitionSpec = new i();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Function1<h2.b<p010y.k>, h0<n>> slideSpec = new j();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2708a;

        static {
            int[] iArr = new int[p010y.k.values().length];
            try {
                iArr[p010y.k.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p010y.k.PreEnter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p010y.k.PostExit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2708a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function1<v.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v f2709a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(v vVar) {
            super(1);
            this.f2709a = vVar;
        }

        public final void a(v.a aVar) {
            v.a.J(aVar, this.f2709a, 0, 0, 0.0f, 4, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((v.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function1<v.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v f2710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f2711b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f2712c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<x0, Unit> f2713d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(v vVar, long j6, long j7, Function1<? super x0, Unit> function1) {
            super(1);
            this.f2710a = vVar;
            this.f2711b = j6;
            this.f2712c = j7;
            this.f2713d = function1;
        }

        public final void a(v.a aVar) {
            aVar.b0(this.f2710a, n.i(this.f2712c) + n.i(this.f2711b), n.j(this.f2712c) + n.j(this.f2711b), 0.0f, this.f2713d);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((v.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends Lambda implements Function1<v.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v f2714a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(v vVar) {
            super(1);
            this.f2714a = vVar;
        }

        public final void a(v.a aVar) {
            v.a.J(aVar, this.f2714a, 0, 0, 0.0f, 4, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((v.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ly/k;", "it", "Lu3/r;", "a", "(Ly/k;)J"}, k = 3, mv = {2, 0, 0})
    static final class e extends Lambda implements Function1<p010y.k, r> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f2716b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(long j6) {
            super(1);
            this.f2716b = j6;
        }

        public final long a(p010y.k kVar) {
            return g.this.Y2(kVar, this.f2716b);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return r.b(a((p010y.k) obj));
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz/h2$b;", "Ly/k;", "Lz/h0;", "Lu3/n;", "a", "(Lz/h2$b;)Lz/h0;"}, k = 3, mv = {2, 0, 0})
    static final class f extends Lambda implements Function1<h2.b<p010y.k>, h0<n>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f2717a = new f();

        f() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h0<n> invoke(h2.b<p010y.k> bVar) {
            return androidx.compose.animation.f.f2651c;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.g$g, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ly/k;", "it", "Lu3/n;", "a", "(Ly/k;)J"}, k = 3, mv = {2, 0, 0})
    static final class C0030g extends Lambda implements Function1<p010y.k, n> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f2719b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0030g(long j6) {
            super(1);
            this.f2719b = j6;
        }

        public final long a(p010y.k kVar) {
            return g.this.a3(kVar, this.f2719b);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return n.c(a((p010y.k) obj));
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ly/k;", "it", "Lu3/n;", "a", "(Ly/k;)J"}, k = 3, mv = {2, 0, 0})
    static final class h extends Lambda implements Function1<p010y.k, n> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f2721b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(long j6) {
            super(1);
            this.f2721b = j6;
        }

        public final long a(p010y.k kVar) {
            return g.this.Z2(kVar, this.f2721b);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return n.c(a((p010y.k) obj));
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz/h2$b;", "Ly/k;", "Lz/h0;", "Lu3/r;", "a", "(Lz/h2$b;)Lz/h0;"}, k = 3, mv = {2, 0, 0})
    static final class i extends Lambda implements Function1<h2.b<p010y.k>, h0<r>> {
        i() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h0<r> invoke(h2.b<p010y.k> bVar) {
            p010y.k kVar = p010y.k.PreEnter;
            p010y.k kVar2 = p010y.k.Visible;
            h0<r> h0VarB = null;
            if (bVar.b(kVar, kVar2)) {
                ChangeSize changeSize = g.this.getEnter().getData().getChangeSize();
                if (changeSize != null) {
                    h0VarB = changeSize.b();
                }
            } else if (bVar.b(kVar2, p010y.k.PostExit)) {
                ChangeSize changeSize2 = g.this.getExit().getData().getChangeSize();
                if (changeSize2 != null) {
                    h0VarB = changeSize2.b();
                }
            } else {
                h0VarB = androidx.compose.animation.f.f2652d;
            }
            return h0VarB == null ? androidx.compose.animation.f.f2652d : h0VarB;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz/h2$b;", "Ly/k;", "Lz/h0;", "Lu3/n;", "a", "(Lz/h2$b;)Lz/h0;"}, k = 3, mv = {2, 0, 0})
    static final class j extends Lambda implements Function1<h2.b<p010y.k>, h0<n>> {
        j() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h0<n> invoke(h2.b<p010y.k> bVar) {
            h0<n> h0VarA;
            h0<n> h0VarA2;
            p010y.k kVar = p010y.k.PreEnter;
            p010y.k kVar2 = p010y.k.Visible;
            if (bVar.b(kVar, kVar2)) {
                Slide slide = g.this.getEnter().getData().getSlide();
                return (slide == null || (h0VarA2 = slide.a()) == null) ? androidx.compose.animation.f.f2651c : h0VarA2;
            }
            if (!bVar.b(kVar2, p010y.k.PostExit)) {
                return androidx.compose.animation.f.f2651c;
            }
            Slide slide2 = g.this.getExit().getData().getSlide();
            return (slide2 == null || (h0VarA = slide2.a()) == null) ? androidx.compose.animation.f.f2651c : h0VarA;
        }
    }

    public g(h2<p010y.k> h2Var, h2<p010y.k>.a<r, p> aVar, h2<p010y.k>.a<n, p> aVar2, h2<p010y.k>.a<n, p> aVar3, androidx.compose.animation.h hVar, androidx.compose.animation.j jVar, Function0<Boolean> function0, p010y.p pVar) {
        this.transition = h2Var;
        this.sizeAnimation = aVar;
        this.offsetAnimation = aVar2;
        this.slideAnimation = aVar3;
        this.enter = hVar;
        this.exit = jVar;
        this.isEnabled = function0;
        this.graphicsLayerBlock = pVar;
    }

    private final void T2(long j6) {
        this.lookaheadConstraintsAvailable = true;
        this.lookaheadConstraints = j6;
    }

    public final y1.e M2() {
        y1.e alignment;
        y1.e alignment2;
        if (this.transition.u().b(p010y.k.PreEnter, p010y.k.Visible)) {
            ChangeSize changeSize = this.enter.getData().getChangeSize();
            if (changeSize != null && (alignment2 = changeSize.getAlignment()) != null) {
                return alignment2;
            }
            ChangeSize changeSize2 = this.exit.getData().getChangeSize();
            if (changeSize2 != null) {
                return changeSize2.getAlignment();
            }
            return null;
        }
        ChangeSize changeSize3 = this.exit.getData().getChangeSize();
        if (changeSize3 != null && (alignment = changeSize3.getAlignment()) != null) {
            return alignment;
        }
        ChangeSize changeSize4 = this.enter.getData().getChangeSize();
        if (changeSize4 != null) {
            return changeSize4.getAlignment();
        }
        return null;
    }

    /* JADX INFO: renamed from: N2, reason: from getter */
    public final androidx.compose.animation.h getEnter() {
        return this.enter;
    }

    /* JADX INFO: renamed from: O2, reason: from getter */
    public final androidx.compose.animation.j getExit() {
        return this.exit;
    }

    public final void P2(Function0<Boolean> function0) {
        this.isEnabled = function0;
    }

    public final void Q2(androidx.compose.animation.h hVar) {
        this.enter = hVar;
    }

    public final void R2(androidx.compose.animation.j jVar) {
        this.exit = jVar;
    }

    public final void S2(p010y.p pVar) {
        this.graphicsLayerBlock = pVar;
    }

    public final void U2(h2<p010y.k>.a<n, p> aVar) {
        this.offsetAnimation = aVar;
    }

    public final void V2(h2<p010y.k>.a<r, p> aVar) {
        this.sizeAnimation = aVar;
    }

    public final void W2(h2<p010y.k>.a<n, p> aVar) {
        this.slideAnimation = aVar;
    }

    public final void X2(h2<p010y.k> h2Var) {
        this.transition = h2Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final long Y2(p010y.k targetState, long fullSize) throws NoWhenBranchMatchedException {
        Function1<r, r> function1D;
        Function1<r, r> function1D2;
        int i6 = a.f2708a[targetState.ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                ChangeSize changeSize = this.enter.getData().getChangeSize();
                if (changeSize != null && (function1D = changeSize.d()) != null) {
                    return ((r) function1D.invoke(r.b(fullSize))).getPackedValue();
                }
            } else {
                if (i6 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                ChangeSize changeSize2 = this.exit.getData().getChangeSize();
                if (changeSize2 != null && (function1D2 = changeSize2.d()) != null) {
                    return ((r) function1D2.invoke(r.b(fullSize))).getPackedValue();
                }
            }
        }
        return fullSize;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final long Z2(p010y.k targetState, long fullSize) throws NoWhenBranchMatchedException {
        Function1<r, n> function1B;
        Function1<r, n> function1B2;
        Slide slide = this.enter.getData().getSlide();
        long jB = (slide == null || (function1B2 = slide.b()) == null) ? n.INSTANCE.b() : ((n) function1B2.invoke(r.b(fullSize))).getPackedValue();
        Slide slide2 = this.exit.getData().getSlide();
        long jB2 = (slide2 == null || (function1B = slide2.b()) == null) ? n.INSTANCE.b() : ((n) function1B.invoke(r.b(fullSize))).getPackedValue();
        int i6 = a.f2708a[targetState.ordinal()];
        if (i6 == 1) {
            return n.INSTANCE.b();
        }
        if (i6 == 2) {
            return jB;
        }
        if (i6 == 3) {
            return jB2;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final long a3(p010y.k targetState, long fullSize) throws NoWhenBranchMatchedException {
        int i6;
        if (this.currentAlignment != null && M2() != null && !Intrinsics.areEqual(this.currentAlignment, M2()) && (i6 = a.f2708a[targetState.ordinal()]) != 1 && i6 != 2) {
            if (i6 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            ChangeSize changeSize = this.exit.getData().getChangeSize();
            if (changeSize == null) {
                return n.INSTANCE.b();
            }
            long packedValue = ((r) changeSize.d().invoke(r.b(fullSize))).getPackedValue();
            y1.e eVarM2 = M2();
            Intrinsics.checkNotNull(eVarM2);
            t tVar = t.Ltr;
            long jA = eVarM2.a(fullSize, packedValue, tVar);
            y1.e eVar = this.currentAlignment;
            Intrinsics.checkNotNull(eVar);
            return n.l(jA, eVar.a(fullSize, packedValue, tVar));
        }
        return n.INSTANCE.b();
    }

    @Override // w2.e0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public e0 mo3measure3p2s80s(androidx.compose.ui.layout.m mVar, c0 c0Var, long j6) {
        n3<n> n3VarA;
        n3<n> n3VarA2;
        if (this.transition.p() == this.transition.w()) {
            this.currentAlignment = null;
        } else if (this.currentAlignment == null) {
            y1.e eVarM2 = M2();
            if (eVarM2 == null) {
                eVarM2 = y1.e.INSTANCE.o();
            }
            this.currentAlignment = eVarM2;
        }
        if (mVar.i1()) {
            v vVarN0 = c0Var.n0(j6);
            long jC = r.c((((long) vVarN0.getWidth()) << 32) | (((long) vVarN0.getHeight()) & 4294967295L));
            this.lookaheadSize = jC;
            T2(j6);
            return androidx.compose.ui.layout.m.q1(mVar, (int) (jC >> 32), (int) (jC & 4294967295L), null, new b(vVarN0), 4, null);
        }
        if (!((Boolean) this.isEnabled.invoke()).booleanValue()) {
            v vVarN1 = c0Var.n0(j6);
            return androidx.compose.ui.layout.m.q1(mVar, vVarN1.getWidth(), vVarN1.getHeight(), null, new d(vVarN1), 4, null);
        }
        Function1<x0, Unit> function1Init = this.graphicsLayerBlock.init();
        v vVarN2 = c0Var.n0(j6);
        long jC2 = r.c((((long) vVarN2.getWidth()) << 32) | (((long) vVarN2.getHeight()) & 4294967295L));
        long j7 = androidx.compose.animation.e.d(this.lookaheadSize) ? this.lookaheadSize : jC2;
        h2<p010y.k>.a<r, p> aVar = this.sizeAnimation;
        n3<r> n3VarA3 = aVar != null ? aVar.a(this.sizeTransitionSpec, new e(j7)) : null;
        if (n3VarA3 != null) {
            jC2 = n3VarA3.getValue().getPackedValue();
        }
        long jD = u3.c.d(j6, jC2);
        h2<p010y.k>.a<n, p> aVar2 = this.offsetAnimation;
        long jB = (aVar2 == null || (n3VarA2 = aVar2.a(f.f2717a, new C0030g(j7))) == null) ? n.INSTANCE.b() : n3VarA2.getValue().getPackedValue();
        h2<p010y.k>.a<n, p> aVar3 = this.slideAnimation;
        long jB2 = (aVar3 == null || (n3VarA = aVar3.a(this.slideSpec, new h(j7))) == null) ? n.INSTANCE.b() : n3VarA.getValue().getPackedValue();
        y1.e eVar = this.currentAlignment;
        return androidx.compose.ui.layout.m.q1(mVar, (int) (jD >> 32), (int) (jD & 4294967295L), null, new c(vVarN2, n.m(eVar != null ? eVar.a(j7, jD, t.Ltr) : n.INSTANCE.b(), jB2), jB, function1Init), 4, null);
    }

    @Override // androidx.compose.ui.Modifier.c
    public void v2() {
        super.v2();
        this.lookaheadConstraintsAvailable = false;
        this.lookaheadSize = androidx.compose.animation.e.c();
    }
}
