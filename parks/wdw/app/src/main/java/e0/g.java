package e0;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import p001d0.j1;
import p007l0.d0;
import p007l0.d1;
import p007l0.e0;
import p007l0.x0;
import x3.t;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001a?\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000e\u001a\u00020\u0005*\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a?\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Ll0/d1;", "pagerState", "Ll0/x0;", "pagerSnapDistance", "Lkotlin/Function3;", "", "calculateFinalSnappingBound", "Le0/n;", "a", "(Ll0/d1;Ll0/x0;Lkotlin/jvm/functions/Function3;)Le0/n;", "velocity", "", "e", "(Ll0/d1;F)Z", "d", "(Ll0/d1;)F", "Lx3/t;", "layoutDirection", "snapPositionalThreshold", "flingVelocity", "lowerBoundOffset", "upperBoundOffset", "c", "(Ll0/d1;Lx3/t;FFFF)F", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagerSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/PagerSnapLayoutInfoProviderKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,306:1\n222#1,4:313\n222#1,4:318\n222#1,4:322\n222#1,4:326\n222#1,4:330\n65#2:307\n69#2:310\n60#3:308\n70#3:311\n22#4:309\n22#4:312\n1#5:317\n*S KotlinDebug\n*F\n+ 1 PagerSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/PagerSnapLayoutInfoProviderKt\n*L\n250#1:313,4\n272#1:318,4\n282#1:322,4\n288#1:326,4\n292#1:330,4\n216#1:307\n218#1:310\n216#1:308\n218#1:311\n216#1:309\n218#1:312\n*E\n"})
public final class g {

    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J+\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u00020\t*\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"e0/g$a", "Le0/n;", "Le0/o;", "snapPosition", "", "velocity", "Lkotlin/Pair;", "e", "(Le0/o;F)Lkotlin/Pair;", "", "d", "(F)Z", "a", "(F)F", "decayOffset", "b", "(FF)F", "Ll0/d0;", "c", "()Ll0/d0;", "layoutInfo", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPagerSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/PagerSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 PagerSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/PagerSnapLayoutInfoProviderKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,306:1\n51#2,4:307\n222#3,4:311\n222#3,4:315\n222#3,4:319\n222#3,4:323\n222#3,4:327\n222#3,4:331\n222#3,4:335\n222#3,4:340\n222#3,4:344\n1#4:339\n35#5,5:348\n*S KotlinDebug\n*F\n+ 1 PagerSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/PagerSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n*L\n53#1:307,4\n61#1:311,4\n71#1:315,4\n87#1:319,4\n96#1:323,4\n102#1:327,4\n116#1:331,4\n122#1:335,4\n135#1:340,4\n142#1:344,4\n146#1:348,5\n*E\n"})
    public static final class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d1 f10856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3<Float, Float, Float, Float> f10857b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ x0 f10858c;

        /* JADX WARN: Multi-variable type inference failed */
        a(d1 d1Var, Function3<? super Float, ? super Float, ? super Float, Float> function3, x0 x0Var) {
            this.f10856a = d1Var;
            this.f10857b = function3;
            this.f10858c = x0Var;
        }

        private final Pair<Float, Float> e(o snapPosition, float velocity) {
            float f6;
            List<p007l0.n> listI = c().i();
            d1 d1Var = this.f10856a;
            int size = listI.size();
            int i6 = 0;
            float f7 = Float.NEGATIVE_INFINITY;
            float f8 = Float.POSITIVE_INFINITY;
            while (true) {
                f6 = 0.0f;
                if (i6 >= size) {
                    break;
                }
                p007l0.n nVar = listI.get(i6);
                float fA = p.a(e0.a(c()), c().f(), c().getAfterContentPadding(), c().getPageSize(), nVar.getOffset(), nVar.getIndex(), snapPosition, d1Var.E());
                if (fA <= 0.0f && fA > f7) {
                    f7 = fA;
                }
                if (fA >= 0.0f && fA < f8) {
                    f8 = fA;
                }
                i6++;
            }
            if (f7 == Float.NEGATIVE_INFINITY) {
                f7 = f8;
            }
            if (f8 == Float.POSITIVE_INFINITY) {
                f8 = f7;
            }
            if (!this.f10856a.getCanScrollForward()) {
                if (g.e(this.f10856a, velocity)) {
                    f7 = 0.0f;
                    f8 = 0.0f;
                } else {
                    f8 = 0.0f;
                }
            }
            if (this.f10856a.getCanScrollBackward()) {
                f6 = f7;
            } else if (!g.e(this.f10856a, velocity)) {
                f8 = 0.0f;
            }
            return TuplesKt.to(Float.valueOf(f6), Float.valueOf(f8));
        }

        @Override // e0.n
        public float a(float velocity) {
            Pair<Float, Float> pairE = e(this.f10856a.y().getSnapPosition(), velocity);
            float fFloatValue = ((Number) pairE.component1()).floatValue();
            float fFloatValue2 = ((Number) pairE.component2()).floatValue();
            float fFloatValue3 = ((Number) this.f10857b.invoke(Float.valueOf(velocity), Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2))).floatValue();
            if (!(fFloatValue3 == fFloatValue || fFloatValue3 == fFloatValue2 || fFloatValue3 == 0.0f)) {
                g0.e.c("Final Snapping Offset Should Be one of " + fFloatValue + ", " + fFloatValue2 + " or 0.0");
            }
            if (d(fFloatValue3)) {
                return fFloatValue3;
            }
            return 0.0f;
        }

        @Override // e0.n
        public float b(float velocity, float decayOffset) {
            int iF = this.f10856a.F() + this.f10856a.H();
            if (iF == 0) {
                return 0.0f;
            }
            int firstVisiblePage = velocity < 0.0f ? this.f10856a.getFirstVisiblePage() + 1 : this.f10856a.getFirstVisiblePage();
            int iCoerceAtLeast = RangesKt.coerceAtLeast(Math.abs((RangesKt.coerceIn(this.f10858c.a(firstVisiblePage, RangesKt.coerceIn(((int) (decayOffset / iF)) + firstVisiblePage, 0, this.f10856a.E()), velocity, this.f10856a.F(), this.f10856a.H()), 0, this.f10856a.E()) - firstVisiblePage) * iF) - iF, 0);
            return iCoerceAtLeast == 0 ? iCoerceAtLeast : iCoerceAtLeast * Math.signum(velocity);
        }

        public final d0 c() {
            return this.f10856a.y();
        }

        public final boolean d(float f6) {
            return (f6 == Float.POSITIVE_INFINITY || f6 == Float.NEGATIVE_INFINITY) ? false : true;
        }
    }

    @NotNull
    public static final n a(@NotNull d1 d1Var, @NotNull x0 x0Var, @NotNull Function3<? super Float, ? super Float, ? super Float, Float> function3) {
        return new a(d1Var, function3, x0Var);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0086 A[RETURN] */
    public static final float c(@NotNull d1 d1Var, @NotNull t tVar, float f6, float f7, float f8, float f9) {
        boolean zE = e(d1Var, f7);
        if (d1Var.y().getOrientation() != j1.Vertical && tVar != t.Ltr) {
            zE = !zE;
        }
        int pageSize = d1Var.y().getPageSize();
        float fD = pageSize == 0 ? 0.0f : d(d1Var) / pageSize;
        float f10 = fD - ((int) fD);
        int iC = f.c(d1Var.getDensity(), f7);
        d.Companion companion = d.INSTANCE;
        if (!d.e(iC, companion.a())) {
            if (!d.e(iC, companion.b())) {
                if (d.e(iC, companion.c())) {
                    return f8;
                }
                return 0.0f;
            }
            return f9;
        }
        if (Math.abs(f10) <= f6 ? Math.abs(fD) < Math.abs(d1Var.K()) ? Math.abs(f8) >= Math.abs(f9) : !zE : zE) {
            return f9;
        }
        return f8;
    }

    private static final float d(d1 d1Var) {
        return d1Var.y().getOrientation() == j1.Horizontal ? Float.intBitsToFloat((int) (d1Var.Q() >> 32)) : Float.intBitsToFloat((int) (d1Var.Q() & 4294967295L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(d1 d1Var, float f6) {
        boolean reverseLayout = d1Var.y().getReverseLayout();
        boolean z5 = (d1Var.S() ? -f6 : d(d1Var)) > 0.0f;
        return (z5 && reverseLayout) || !(z5 || reverseLayout);
    }
}
