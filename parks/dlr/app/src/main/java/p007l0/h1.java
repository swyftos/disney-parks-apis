package p007l0;

import a0.c2;
import a0.k;
import e0.o;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.j1;
import p001d0.q1;
import p005k0.v0;
import p008n1.m;
import p008n1.w;
import x1.z;
import x2.e0;
import x3.d;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000c\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\b\u0005*\u0001*\u001a1\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0014\u0010\n\u001a\u00020\t*\u00020\u0006H\u0080@¢\u0006\u0004\b\n\u0010\u000b\u001a\u0014\u0010\f\u001a\u00020\t*\u00020\u0006H\u0080@¢\u0006\u0004\b\f\u0010\u000b\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0012\u001a\u00020\u000e*\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001aQ\u0010\u001d\u001a\u00020\t*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00022\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u00172\u001d\u0010\u001c\u001a\u0019\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\u0019¢\u0006\u0002\b\u001bH\u0082@¢\u0006\u0004\b\u001d\u0010\u001e\"\u001a\u0010$\u001a\u00020\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u001a\u0010)\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"", "initialPage", "", "initialPageOffsetFraction", "Lkotlin/Function0;", "pageCount", "Ll0/d1;", "n", "(IFLkotlin/jvm/functions/Function0;Ln1/m;II)Ll0/d1;", "", "h", "(Ll0/d1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "Ll0/d0;", "", "j", "(Ll0/d0;I)J", "Ll0/q0;", "k", "(Ll0/q0;I)J", "Lk0/v0;", "targetPage", "targetPageOffsetToSnappedPosition", "La0/k;", "animationSpec", "Lkotlin/Function2;", "Ld0/q1;", "Lkotlin/ExtensionFunctionType;", "updateTargetPage", "f", "(Lk0/v0;IFLa0/k;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lx3/h;", "a", "F", "l", "()F", "DefaultPositionThreshold", "b", "Ll0/q0;", "m", "()Ll0/q0;", "EmptyLayoutInfo", "l0/h1$b", "c", "Ll0/h1$b;", "UnitDensity", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagerState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,999:1\n902#1,4:1011\n902#1,4:1019\n902#1,4:1023\n902#1,4:1027\n1282#2,6:1000\n1#3:1006\n54#4:1007\n59#4:1009\n54#4:1015\n59#4:1017\n85#5:1008\n90#5:1010\n85#5:1016\n90#5:1018\n113#6:1031\n*S KotlinDebug\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n*L\n933#1:1011,4\n979#1:1019,4\n990#1:1023,4\n995#1:1027,4\n91#1:1000,6\n913#1:1007\n913#1:1009\n943#1:1015\n943#1:1017\n913#1:1008\n913#1:1010\n943#1:1016\n943#1:1018\n859#1:1031\n*E\n"})
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f17769a = h.h(56);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final q0 f17770b = new q0(CollectionsKt.emptyList(), 0, 0, 0, j1.Horizontal, 0, 0, false, 0, null, null, 0.0f, 0, false, o.b.f11137a, new a(), false, null, null, q0.a(EmptyCoroutineContext.INSTANCE), 393216, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final b f17771c = new b();

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR,\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"l0/h1$a", "Lx2/e0;", "", "s", "()V", "", "a", "I", "getWidth", "()I", "width", "b", "getHeight", "height", "", "Lx2/a;", "c", "Ljava/util/Map;", "q", "()Ljava/util/Map;", "getAlignmentLines$annotations", "alignmentLines", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int width;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int height;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final Map<x2.a, Integer> alignmentLines = MapsKt.emptyMap();

        a() {
        }

        @Override // x2.e0
        /* JADX INFO: renamed from: getHeight, reason: from getter */
        public int getF5441b() {
            return this.height;
        }

        @Override // x2.e0
        /* JADX INFO: renamed from: getWidth, reason: from getter */
        public int getF5440a() {
            return this.width;
        }

        @Override // x2.e0
        public Map<x2.a, Integer> q() {
            return this.alignmentLines;
        }

        @Override // x2.e0
        public void s() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"l0/h1$b", "Lx3/d;", "", "a", "F", "getDensity", "()F", "density", "b", "Q1", "fontScale", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final float density = 1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final float fontScale = 1.0f;

        b() {
        }

        @Override // x3.l
        /* JADX INFO: renamed from: Q1, reason: from getter */
        public float getFontScale() {
            return this.fontScale;
        }

        @Override // x3.d
        public float getDensity() {
            return this.density;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object f(final v0 v0Var, int i6, float f6, k<Float> kVar, Function2<? super q1, ? super Integer, Unit> function2, Continuation<? super Unit> continuation) {
        function2.invoke(v0Var, Boxing.boxInt(i6));
        boolean z5 = i6 > v0Var.a();
        int iB = (v0Var.b() - v0Var.a()) + 1;
        if (((z5 && i6 > v0Var.b()) || (!z5 && i6 < v0Var.a())) && Math.abs(i6 - v0Var.a()) >= 3) {
            v0Var.c(z5 ? RangesKt.coerceAtLeast(i6 - iB, v0Var.a()) : RangesKt.coerceAtMost(iB + i6, v0Var.a()), 0);
        }
        float fD = v0.d(v0Var, i6, 0, 2, null) + f6;
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        Object objM = c2.m(0.0f, fD, 0.0f, kVar, new Function2() { // from class: l0.g1
            public final Object invoke(Object obj, Object obj2) {
                return h1.g(floatRef, v0Var, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
            }
        }, continuation, 4, null);
        return objM == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Ref.FloatRef floatRef, v0 v0Var, float f6, float f7) {
        floatRef.element += v0Var.e(f6 - floatRef.element);
        return Unit.INSTANCE;
    }

    @Nullable
    public static final Object h(@NotNull d1 d1Var, @NotNull Continuation<? super Unit> continuation) {
        Object objJ;
        return (d1Var.s() + 1 >= d1Var.E() || (objJ = d1.j(d1Var, d1Var.s() + 1, 0.0f, null, continuation, 6, null)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objJ;
    }

    @Nullable
    public static final Object i(@NotNull d1 d1Var, @NotNull Continuation<? super Unit> continuation) {
        Object objJ;
        return (d1Var.s() + (-1) < 0 || (objJ = d1.j(d1Var, d1Var.s() + (-1), 0.0f, null, continuation, 6, null)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objJ;
    }

    public static final long j(@NotNull d0 d0Var, int i6) {
        long pageSpacing = (((((long) i6) * ((long) (d0Var.getPageSpacing() + d0Var.getPageSize()))) + ((long) d0Var.f())) + ((long) d0Var.getAfterContentPadding())) - ((long) d0Var.getPageSpacing());
        int iA = (int) (d0Var.getOrientation() == j1.Horizontal ? d0Var.a() >> 32 : d0Var.a() & 4294967295L);
        return RangesKt.coerceAtLeast(pageSpacing - ((long) (iA - RangesKt.coerceIn(d0Var.getSnapPosition().a(iA, d0Var.getPageSize(), d0Var.f(), d0Var.getAfterContentPadding(), i6 - 1, i6), 0, iA))), 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long k(q0 q0Var, int i6) {
        int iA = (int) (q0Var.getOrientation() == j1.Horizontal ? q0Var.a() >> 32 : q0Var.a() & 4294967295L);
        return RangesKt.coerceIn(q0Var.getSnapPosition().a(iA, q0Var.getPageSize(), q0Var.f(), q0Var.getAfterContentPadding(), 0, i6), 0, iA);
    }

    public static final float l() {
        return f17769a;
    }

    @NotNull
    public static final q0 m() {
        return f17770b;
    }

    @NotNull
    public static final d1 n(final int i6, final float f6, @NotNull final Function0<Integer> function0, @Nullable m mVar, int i7, int i8) {
        if ((i8 & 1) != 0) {
            i6 = 0;
        }
        if ((i8 & 2) != 0) {
            f6 = 0.0f;
        }
        if (w.P()) {
            w.Y(-1210768637, i7, -1, "androidx.compose.foundation.pager.rememberPagerState (PagerState.kt:89)");
        }
        Object[] objArr = new Object[0];
        z<e, ?> zVarA = e.INSTANCE.a();
        boolean z5 = true;
        boolean z6 = ((((i7 & 14) ^ 6) > 4 && mVar.w(i6)) || (i7 & 6) == 4) | ((((i7 & 112) ^ 48) > 32 && mVar.u(f6)) || (i7 & 48) == 32);
        if ((((i7 & 896) ^ 384) <= 256 || !mVar.changed(function0)) && (i7 & 384) != 256) {
            z5 = false;
        }
        boolean z7 = z6 | z5;
        Object objN = mVar.N();
        if (z7 || objN == m.INSTANCE.a()) {
            objN = new Function0() { // from class: l0.f1
                public final Object invoke() {
                    return h1.o(i6, f6, function0);
                }
            };
            mVar.G(objN);
        }
        e eVar = (e) x1.h.i(objArr, zVarA, (Function0) objN, mVar, 0);
        eVar.x0().setValue(function0);
        if (w.P()) {
            w.X();
        }
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e o(int i6, float f6, Function0 function0) {
        return new e(i6, f6, function0);
    }
}
