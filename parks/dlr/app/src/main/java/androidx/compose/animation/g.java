package androidx.compose.animation;

import a0.h0;
import a0.i2;
import a0.p;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.v4;
import p010z.ChangeSize;
import p010z.Slide;
import p010z.q;
import x2.c0;
import x2.e0;
import x3.n;
import x3.r;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001aJ#\u0010'\u001a\u00020$*\u00020\u001f2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u001d\u0010(\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b(\u0010\u001aR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R:\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R:\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00100\u001a\u0004\b6\u00102\"\u0004\b7\u00104R:\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00100\u001a\u0004\b9\u00102\"\u0004\b:\u00104R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\b\u0012\u0010I\"\u0004\bJ\u0010KR\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010W\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR$\u0010\\\u001a\u00020\"2\u0006\u0010X\u001a\u00020\"8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bY\u0010V\"\u0004\bZ\u0010[R$\u0010d\u001a\u0004\u0018\u00010]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR4\u0010m\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060g0e¢\u0006\u0002\bh8\u0006¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR4\u0010p\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0g0e¢\u0006\u0002\bh8\u0006¢\u0006\f\n\u0004\bn\u0010j\u001a\u0004\bo\u0010lR\u0013\u0010r\u001a\u0004\u0018\u00010]8F¢\u0006\u0006\u001a\u0004\bq\u0010a¨\u0006s"}, d2 = {"Landroidx/compose/animation/g;", "Lz/q;", "La0/i2;", "Lz/k;", "transition", "La0/i2$a;", "Lx3/r;", "La0/p;", "sizeAnimation", "Lx3/n;", "offsetAnimation", "slideAnimation", "Landroidx/compose/animation/h;", "enter", "Landroidx/compose/animation/j;", "exit", "Lkotlin/Function0;", "", "isEnabled", "Lz/p;", "graphicsLayerBlock", "<init>", "(La0/i2;La0/i2$a;La0/i2$a;La0/i2$a;Landroidx/compose/animation/h;Landroidx/compose/animation/j;Lkotlin/jvm/functions/Function0;Lz/p;)V", "targetState", "fullSize", "Y2", "(Lz/k;J)J", "", "v2", "()V", "a3", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "Z2", "b", "La0/i2;", "getTransition", "()La0/i2;", "X2", "(La0/i2;)V", "c", "La0/i2$a;", "getSizeAnimation", "()La0/i2$a;", "V2", "(La0/i2$a;)V", "d", "getOffsetAnimation", "U2", "e", "getSlideAnimation", "W2", "f", "Landroidx/compose/animation/h;", "N2", "()Landroidx/compose/animation/h;", "Q2", "(Landroidx/compose/animation/h;)V", "g", "Landroidx/compose/animation/j;", "O2", "()Landroidx/compose/animation/j;", "R2", "(Landroidx/compose/animation/j;)V", "h", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "P2", "(Lkotlin/jvm/functions/Function0;)V", "i", "Lz/p;", "getGraphicsLayerBlock", "()Lz/p;", "S2", "(Lz/p;)V", "j", "Z", "lookaheadConstraintsAvailable", "k", "J", "lookaheadSize", "value", "l", "T2", "(J)V", "lookaheadConstraints", "Lb2/e;", "m", "Lb2/e;", "getCurrentAlignment", "()Lb2/e;", "setCurrentAlignment", "(Lb2/e;)V", "currentAlignment", "Lkotlin/Function1;", "La0/i2$b;", "La0/h0;", "Lkotlin/ExtensionFunctionType;", "n", "Lkotlin/jvm/functions/Function1;", "getSizeTransitionSpec", "()Lkotlin/jvm/functions/Function1;", "sizeTransitionSpec", "o", "getSlideSpec", "slideSpec", "M2", "alignment", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionModifierNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1274:1\n30#2:1275\n30#2:1281\n80#3:1276\n85#3:1278\n90#3:1280\n80#3:1282\n85#3:1284\n90#3:1286\n54#4:1277\n59#4:1279\n54#4:1283\n59#4:1285\n1#5:1287\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionModifierNode\n*L\n1161#1:1275\n1172#1:1281\n1161#1:1276\n1164#1:1278\n1164#1:1280\n1172#1:1282\n1189#1:1284\n1189#1:1286\n1164#1:1277\n1164#1:1279\n1189#1:1283\n1189#1:1285\n*E\n"})
final class g extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private i2<p010z.k> transition;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private i2<p010z.k>.a<r, p> sizeAnimation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private i2<p010z.k>.a<n, p> offsetAnimation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private i2<p010z.k>.a<n, p> slideAnimation;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private androidx.compose.animation.h enter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private androidx.compose.animation.j exit;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function0<Boolean> isEnabled;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private p010z.p graphicsLayerBlock;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean lookaheadConstraintsAvailable;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private b2.e currentAlignment;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private long lookaheadSize = androidx.compose.animation.e.c();

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private long lookaheadConstraints = x3.c.b(0, 0, 0, 0, 15, null);

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<i2.b<p010z.k>, h0<r>> sizeTransitionSpec = new i();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<i2.b<p010z.k>, h0<n>> slideSpec = new j();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2884a;

        static {
            int[] iArr = new int[p010z.k.values().length];
            try {
                iArr[p010z.k.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p010z.k.PreEnter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p010z.k.PostExit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2884a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function1<v.a, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ v f2885l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(v vVar) {
            super(1);
            this.f2885l = vVar;
        }

        public final void a(v.a aVar) {
            v.a.K(aVar, this.f2885l, 0, 0, 0.0f, 4, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((v.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function1<v.a, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ v f2886l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ long f2887p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ long f2888q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function1<x0, Unit> f2889r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(v vVar, long j6, long j7, Function1<? super x0, Unit> function1) {
            super(1);
            this.f2886l = vVar;
            this.f2887p = j6;
            this.f2888q = j7;
            this.f2889r = function1;
        }

        public final void a(v.a aVar) {
            aVar.g0(this.f2886l, n.i(this.f2888q) + n.i(this.f2887p), n.j(this.f2888q) + n.j(this.f2887p), 0.0f, this.f2889r);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((v.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends Lambda implements Function1<v.a, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ v f2890l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(v vVar) {
            super(1);
            this.f2890l = vVar;
        }

        public final void a(v.a aVar) {
            v.a.K(aVar, this.f2890l, 0, 0, 0.0f, 4, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((v.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz/k;", "it", "Lx3/r;", "a", "(Lz/k;)J"}, k = 3, mv = {2, 0, 0})
    static final class e extends Lambda implements Function1<p010z.k, r> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ long f2892p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(long j6) {
            super(1);
            this.f2892p = j6;
        }

        public final long a(p010z.k kVar) {
            return g.this.Y2(kVar, this.f2892p);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return r.b(a((p010z.k) obj));
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"La0/i2$b;", "Lz/k;", "La0/h0;", "Lx3/n;", "a", "(La0/i2$b;)La0/h0;"}, k = 3, mv = {2, 0, 0})
    static final class f extends Lambda implements Function1<i2.b<p010z.k>, h0<n>> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final f f2893l = new f();

        f() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h0<n> invoke(i2.b<p010z.k> bVar) {
            return androidx.compose.animation.f.f2827c;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.g$g, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz/k;", "it", "Lx3/n;", "a", "(Lz/k;)J"}, k = 3, mv = {2, 0, 0})
    static final class C0027g extends Lambda implements Function1<p010z.k, n> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ long f2895p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0027g(long j6) {
            super(1);
            this.f2895p = j6;
        }

        public final long a(p010z.k kVar) {
            return g.this.a3(kVar, this.f2895p);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return n.c(a((p010z.k) obj));
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz/k;", "it", "Lx3/n;", "a", "(Lz/k;)J"}, k = 3, mv = {2, 0, 0})
    static final class h extends Lambda implements Function1<p010z.k, n> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ long f2897p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(long j6) {
            super(1);
            this.f2897p = j6;
        }

        public final long a(p010z.k kVar) {
            return g.this.Z2(kVar, this.f2897p);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return n.c(a((p010z.k) obj));
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"La0/i2$b;", "Lz/k;", "La0/h0;", "Lx3/r;", "a", "(La0/i2$b;)La0/h0;"}, k = 3, mv = {2, 0, 0})
    static final class i extends Lambda implements Function1<i2.b<p010z.k>, h0<r>> {
        i() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h0<r> invoke(i2.b<p010z.k> bVar) {
            p010z.k kVar = p010z.k.PreEnter;
            p010z.k kVar2 = p010z.k.Visible;
            h0<r> h0VarB = null;
            if (bVar.b(kVar, kVar2)) {
                ChangeSize changeSize = g.this.getEnter().getData().getChangeSize();
                if (changeSize != null) {
                    h0VarB = changeSize.b();
                }
            } else if (bVar.b(kVar2, p010z.k.PostExit)) {
                ChangeSize changeSize2 = g.this.getExit().getData().getChangeSize();
                if (changeSize2 != null) {
                    h0VarB = changeSize2.b();
                }
            } else {
                h0VarB = androidx.compose.animation.f.f2828d;
            }
            return h0VarB == null ? androidx.compose.animation.f.f2828d : h0VarB;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"La0/i2$b;", "Lz/k;", "La0/h0;", "Lx3/n;", "a", "(La0/i2$b;)La0/h0;"}, k = 3, mv = {2, 0, 0})
    static final class j extends Lambda implements Function1<i2.b<p010z.k>, h0<n>> {
        j() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h0<n> invoke(i2.b<p010z.k> bVar) {
            h0<n> h0VarA;
            h0<n> h0VarA2;
            p010z.k kVar = p010z.k.PreEnter;
            p010z.k kVar2 = p010z.k.Visible;
            if (bVar.b(kVar, kVar2)) {
                Slide slide = g.this.getEnter().getData().getSlide();
                return (slide == null || (h0VarA2 = slide.a()) == null) ? androidx.compose.animation.f.f2827c : h0VarA2;
            }
            if (!bVar.b(kVar2, p010z.k.PostExit)) {
                return androidx.compose.animation.f.f2827c;
            }
            Slide slide2 = g.this.getExit().getData().getSlide();
            return (slide2 == null || (h0VarA = slide2.a()) == null) ? androidx.compose.animation.f.f2827c : h0VarA;
        }
    }

    public g(@NotNull i2<p010z.k> i2Var, @Nullable i2<p010z.k>.a<r, p> aVar, @Nullable i2<p010z.k>.a<n, p> aVar2, @Nullable i2<p010z.k>.a<n, p> aVar3, @NotNull androidx.compose.animation.h hVar, @NotNull androidx.compose.animation.j jVar, @NotNull Function0<Boolean> function0, @NotNull p010z.p pVar) {
        this.transition = i2Var;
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

    @Nullable
    public final b2.e M2() {
        b2.e alignment;
        b2.e alignment2;
        if (this.transition.u().b(p010z.k.PreEnter, p010z.k.Visible)) {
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

    @NotNull
    /* JADX INFO: renamed from: N2, reason: from getter */
    public final androidx.compose.animation.h getEnter() {
        return this.enter;
    }

    @NotNull
    /* JADX INFO: renamed from: O2, reason: from getter */
    public final androidx.compose.animation.j getExit() {
        return this.exit;
    }

    public final void P2(@NotNull Function0<Boolean> function0) {
        this.isEnabled = function0;
    }

    public final void Q2(@NotNull androidx.compose.animation.h hVar) {
        this.enter = hVar;
    }

    public final void R2(@NotNull androidx.compose.animation.j jVar) {
        this.exit = jVar;
    }

    public final void S2(@NotNull p010z.p pVar) {
        this.graphicsLayerBlock = pVar;
    }

    public final void U2(@Nullable i2<p010z.k>.a<n, p> aVar) {
        this.offsetAnimation = aVar;
    }

    public final void V2(@Nullable i2<p010z.k>.a<r, p> aVar) {
        this.sizeAnimation = aVar;
    }

    public final void W2(@Nullable i2<p010z.k>.a<n, p> aVar) {
        this.slideAnimation = aVar;
    }

    public final void X2(@NotNull i2<p010z.k> i2Var) {
        this.transition = i2Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final long Y2(@NotNull p010z.k targetState, long fullSize) throws NoWhenBranchMatchedException {
        Function1<r, r> function1D;
        Function1<r, r> function1D2;
        int i6 = a.f2884a[targetState.ordinal()];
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
    public final long Z2(@NotNull p010z.k targetState, long fullSize) throws NoWhenBranchMatchedException {
        Function1<r, n> function1B;
        Function1<r, n> function1B2;
        Slide slide = this.enter.getData().getSlide();
        long jB = (slide == null || (function1B2 = slide.b()) == null) ? n.INSTANCE.b() : ((n) function1B2.invoke(r.b(fullSize))).getPackedValue();
        Slide slide2 = this.exit.getData().getSlide();
        long jB2 = (slide2 == null || (function1B = slide2.b()) == null) ? n.INSTANCE.b() : ((n) function1B.invoke(r.b(fullSize))).getPackedValue();
        int i6 = a.f2884a[targetState.ordinal()];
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
    public final long a3(@NotNull p010z.k targetState, long fullSize) throws NoWhenBranchMatchedException {
        int i6;
        if (this.currentAlignment != null && M2() != null && !Intrinsics.areEqual(this.currentAlignment, M2()) && (i6 = a.f2884a[targetState.ordinal()]) != 1 && i6 != 2) {
            if (i6 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            ChangeSize changeSize = this.exit.getData().getChangeSize();
            if (changeSize == null) {
                return n.INSTANCE.b();
            }
            long packedValue = ((r) changeSize.d().invoke(r.b(fullSize))).getPackedValue();
            b2.e eVarM2 = M2();
            Intrinsics.checkNotNull(eVarM2);
            t tVar = t.Ltr;
            long jA = eVarM2.a(fullSize, packedValue, tVar);
            b2.e eVar = this.currentAlignment;
            Intrinsics.checkNotNull(eVar);
            return n.l(jA, eVar.a(fullSize, packedValue, tVar));
        }
        return n.INSTANCE.b();
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public e0 mo0measure3p2s80s(@NotNull androidx.compose.ui.layout.m mVar, @NotNull c0 c0Var, long j6) {
        v4<n> v4VarA;
        v4<n> v4VarA2;
        if (this.transition.p() == this.transition.w()) {
            this.currentAlignment = null;
        } else if (this.currentAlignment == null) {
            b2.e eVarM2 = M2();
            if (eVarM2 == null) {
                eVarM2 = b2.e.INSTANCE.o();
            }
            this.currentAlignment = eVarM2;
        }
        if (mVar.m1()) {
            v vVarU0 = c0Var.u0(j6);
            long jC = r.c((((long) vVarU0.getWidth()) << 32) | (((long) vVarU0.getHeight()) & 4294967295L));
            this.lookaheadSize = jC;
            T2(j6);
            return androidx.compose.ui.layout.m.s1(mVar, (int) (jC >> 32), (int) (jC & 4294967295L), null, new b(vVarU0), 4, null);
        }
        if (!((Boolean) this.isEnabled.invoke()).booleanValue()) {
            v vVarU1 = c0Var.u0(j6);
            return androidx.compose.ui.layout.m.s1(mVar, vVarU1.getWidth(), vVarU1.getHeight(), null, new d(vVarU1), 4, null);
        }
        Function1<x0, Unit> function1Init = this.graphicsLayerBlock.init();
        v vVarU2 = c0Var.u0(j6);
        long jC2 = r.c((((long) vVarU2.getWidth()) << 32) | (((long) vVarU2.getHeight()) & 4294967295L));
        long j7 = androidx.compose.animation.e.d(this.lookaheadSize) ? this.lookaheadSize : jC2;
        i2<p010z.k>.a<r, p> aVar = this.sizeAnimation;
        v4<r> v4VarA3 = aVar != null ? aVar.a(this.sizeTransitionSpec, new e(j7)) : null;
        if (v4VarA3 != null) {
            jC2 = v4VarA3.getValue().getPackedValue();
        }
        long jD = x3.c.d(j6, jC2);
        i2<p010z.k>.a<n, p> aVar2 = this.offsetAnimation;
        long jB = (aVar2 == null || (v4VarA2 = aVar2.a(f.f2893l, new C0027g(j7))) == null) ? n.INSTANCE.b() : v4VarA2.getValue().getPackedValue();
        i2<p010z.k>.a<n, p> aVar3 = this.slideAnimation;
        long jB2 = (aVar3 == null || (v4VarA = aVar3.a(this.slideSpec, new h(j7))) == null) ? n.INSTANCE.b() : v4VarA.getValue().getPackedValue();
        b2.e eVar = this.currentAlignment;
        return androidx.compose.ui.layout.m.s1(mVar, (int) (jD >> 32), (int) (jD & 4294967295L), null, new c(vVarU2, n.m(eVar != null ? eVar.a(j7, jD, t.Ltr) : n.INSTANCE.b(), jB2), jB, function1Init), 4, null);
    }

    @Override // androidx.compose.ui.e.c
    public void v2() {
        super.v2();
        this.lookaheadConstraintsAvailable = false;
        this.lookaheadSize = androidx.compose.animation.e.c();
    }
}
