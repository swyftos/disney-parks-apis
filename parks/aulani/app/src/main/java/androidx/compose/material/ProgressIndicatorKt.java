package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.KeyframesSpec;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ProgressSemanticsKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ProgressIndicator.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0000\u001aA\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a7\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a5\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a-\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a;\u0010\u0014\u001a\u00020\u0003*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a+\u0010\u001b\u001a\u00020\u0003*\u00020\u00152\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001aK\u0010\u001e\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u001f2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0004\b \u0010!\u001aA\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u001f2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\"\u0010#\u001a5\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u001fH\u0007¢\u0006\u0004\b$\u0010%\u001a-\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u001fH\u0007¢\u0006\u0004\b&\u0010'\u001a3\u0010(\u001a\u00020\u0003*\u00020\u00152\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010+\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.\u001a#\u0010/\u001a\u00020\u0003*\u00020\u00152\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010+\u001a\u00020,H\u0002¢\u0006\u0004\b0\u00101\u001a3\u00102\u001a\u00020\u0003*\u00020\u00152\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010+\u001a\u00020,H\u0002¢\u0006\u0004\b3\u0010.\u001a;\u00104\u001a\u00020\u0003*\u00020\u00152\u0006\u0010)\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010+\u001a\u00020,H\u0002¢\u0006\u0004\b5\u00106\"\u0010\u00107\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0004\n\u0002\u00108\"\u0010\u00109\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0004\n\u0002\u00108\"\u0010\u0010:\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0004\n\u0002\u00108\"\u000e\u0010;\u001a\u00020<X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010=\u001a\u00020<X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010>\u001a\u00020<X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010?\u001a\u00020<X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010@\u001a\u00020<X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010A\u001a\u00020<X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010B\u001a\u00020<X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010C\u001a\u00020<X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010D\u001a\u00020<X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010E\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010G\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010H\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010I\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010J\u001a\u00020<X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010K\u001a\u00020<X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010L\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010M\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010N\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010O\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010P\u001a\u00020<X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010Q\u001a\u00020<X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010R\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006S²\u0006\n\u0010T\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010U\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010V\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010W\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010X\u001a\u00020<X\u008a\u0084\u0002²\u0006\n\u0010Y\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010Z\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010)\u001a\u00020\u0005X\u008a\u0084\u0002"}, d2 = {"increaseSemanticsBounds", "Landroidx/compose/ui/Modifier;", "LinearProgressIndicator", "", "progress", "", "modifier", "color", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "strokeCap", "Landroidx/compose/ui/graphics/StrokeCap;", "LinearProgressIndicator-_5eSR-E", "(FLandroidx/compose/ui/Modifier;JJILandroidx/compose/runtime/Composer;II)V", "LinearProgressIndicator-2cYBFYY", "(Landroidx/compose/ui/Modifier;JJILandroidx/compose/runtime/Composer;II)V", "LinearProgressIndicator-eaDK9VM", "(FLandroidx/compose/ui/Modifier;JJLandroidx/compose/runtime/Composer;II)V", "LinearProgressIndicator-RIQooxk", "(Landroidx/compose/ui/Modifier;JJLandroidx/compose/runtime/Composer;II)V", "drawLinearIndicator", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "startFraction", "endFraction", "strokeWidth", "drawLinearIndicator-qYKTg0g", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFJFI)V", "drawLinearIndicatorBackground", "drawLinearIndicatorBackground-AZGd3zU", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFI)V", "CircularProgressIndicator", "Landroidx/compose/ui/unit/Dp;", "CircularProgressIndicator-DUhRLBM", "(FLandroidx/compose/ui/Modifier;JFJILandroidx/compose/runtime/Composer;II)V", "CircularProgressIndicator-LxG7B9w", "(Landroidx/compose/ui/Modifier;JFJILandroidx/compose/runtime/Composer;II)V", "CircularProgressIndicator-MBs18nI", "(FLandroidx/compose/ui/Modifier;JFLandroidx/compose/runtime/Composer;II)V", "CircularProgressIndicator-aM-cp0Q", "(Landroidx/compose/ui/Modifier;JFLandroidx/compose/runtime/Composer;II)V", "drawCircularIndicator", "startAngle", "sweep", "stroke", "Landroidx/compose/ui/graphics/drawscope/Stroke;", "drawCircularIndicator-42QJj7c", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFJLandroidx/compose/ui/graphics/drawscope/Stroke;)V", "drawCircularIndicatorBackground", "drawCircularIndicatorBackground-bw27NRU", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JLandroidx/compose/ui/graphics/drawscope/Stroke;)V", "drawDeterminateCircularIndicator", "drawDeterminateCircularIndicator-42QJj7c", "drawIndeterminateCircularIndicator", "drawIndeterminateCircularIndicator-hrjfTZI", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFFJLandroidx/compose/ui/graphics/drawscope/Stroke;)V", "LinearIndicatorHeight", "F", "LinearIndicatorWidth", "CircularIndicatorDiameter", "LinearAnimationDuration", "", "FirstLineHeadDuration", "FirstLineTailDuration", "SecondLineHeadDuration", "SecondLineTailDuration", "FirstLineHeadDelay", "FirstLineTailDelay", "SecondLineHeadDelay", "SecondLineTailDelay", "FirstLineHeadEasing", "Landroidx/compose/animation/core/CubicBezierEasing;", "FirstLineTailEasing", "SecondLineHeadEasing", "SecondLineTailEasing", "RotationsPerCycle", "RotationDuration", "StartAngleOffset", "BaseRotationAngle", "JumpRotationAngle", "RotationAngleOffset", "HeadAndTailAnimationDuration", "HeadAndTailDelayDuration", "CircularEasing", "material", "firstLineHead", "firstLineTail", "secondLineHead", "secondLineTail", "currentRotation", "baseRotation", "endAngle"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ProgressIndicatorKt {
    private static final float BaseRotationAngle = 286.0f;
    private static final CubicBezierEasing CircularEasing = null;
    private static final float CircularIndicatorDiameter = 0.0f;
    private static final int FirstLineHeadDelay = 0;
    private static final int FirstLineHeadDuration = 750;
    private static final CubicBezierEasing FirstLineHeadEasing = null;
    private static final int FirstLineTailDelay = 333;
    private static final int FirstLineTailDuration = 850;
    private static final CubicBezierEasing FirstLineTailEasing = null;
    private static final int HeadAndTailAnimationDuration = 666;
    private static final int HeadAndTailDelayDuration = 666;
    private static final float JumpRotationAngle = 290.0f;
    private static final int LinearAnimationDuration = 1800;
    private static final float LinearIndicatorHeight = 0.0f;
    private static final float LinearIndicatorWidth = 0.0f;
    private static final float RotationAngleOffset = 216.0f;
    private static final int RotationDuration = 1332;
    private static final int RotationsPerCycle = 5;
    private static final int SecondLineHeadDelay = 1000;
    private static final int SecondLineHeadDuration = 567;
    private static final CubicBezierEasing SecondLineHeadEasing = null;
    private static final int SecondLineTailDelay = 1267;
    private static final int SecondLineTailDuration = 533;
    private static final CubicBezierEasing SecondLineTailEasing = null;
    private static final float StartAngleOffset = -90.0f;

    public static /* synthetic */ Unit $r8$lambda$3UJ5ZvC_kyjYlJDDKujuOypug7Y(KeyframesSpec.KeyframesSpecConfig r0) {
        return LinearProgressIndicator_2cYBFYY$lambda$11$lambda$10(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$5f9ydOJh7kDR1jd1v6Yj0WocDx4(long r0, int r2, float r3, long r4, DrawScope r6) {
        return LinearProgressIndicator__5eSR_E$lambda$5$lambda$4(r0, r2, r3, r4, r6);
    }

    /* JADX INFO: renamed from: $r8$lambda$686mKf-ioWFFAL8TIZoVrrcLy38, reason: not valid java name */
    public static /* synthetic */ Unit m2438$r8$lambda$686mKfioWFFAL8TIZoVrrcLy38(SemanticsPropertyReceiver r0) {
        return increaseSemanticsBounds$lambda$2(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$AuGWsd7u31WGIQM0vKHGYFZuRv0(Modifier r0, long r1, float r3, int r4, int r5, Composer r6, int r7) {
        return CircularProgressIndicator_aM_cp0Q$lambda$42(r0, r1, r3, r4, r5, r6, r7);
    }

    /* JADX INFO: renamed from: $r8$lambda$E-CXm2wim7EXUrZrYTMJpeiZKKw, reason: not valid java name */
    public static /* synthetic */ MeasureResult m2439$r8$lambda$ECXm2wim7EXUrZrYTMJpeiZKKw(float r0, MeasureScope r1, Measurable r2, Constraints r3) {
        return increaseSemanticsBounds$lambda$1(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit $r8$lambda$GVgW4CVXL4Q9BfZoRaSIu9NUJXM(Modifier r0, long r1, float r3, long r4, int r6, int r7, int r8, Composer r9, int r10) {
        return CircularProgressIndicator_LxG7B9w$lambda$40(r0, r1, r3, r4, r6, r7, r8, r9, r10);
    }

    /* JADX INFO: renamed from: $r8$lambda$MfNaiq2X-Q8paa4Qy8Yu9nShc9s, reason: not valid java name */
    public static /* synthetic */ Unit m2440$r8$lambda$MfNaiq2XQ8paa4Qy8Yu9nShc9s(float r0, Modifier r1, long r2, long r4, int r6, int r7, Composer r8, int r9) {
        return LinearProgressIndicator_eaDK9VM$lambda$22(r0, r1, r2, r4, r6, r7, r8, r9);
    }

    /* JADX INFO: renamed from: $r8$lambda$OaSSiQ-QmSGUIC9MMyQvTDcZ90o, reason: not valid java name */
    public static /* synthetic */ Unit m2441$r8$lambda$OaSSiQQmSGUIC9MMyQvTDcZ90o(KeyframesSpec.KeyframesSpecConfig r0) {
        return CircularProgressIndicator_LxG7B9w$lambda$36$lambda$35(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$PqIJwNCN3QJxiIc2CrYwqWREexM(KeyframesSpec.KeyframesSpecConfig r0) {
        return LinearProgressIndicator_2cYBFYY$lambda$14$lambda$13(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$QBriDf1IKFoEn6yvzUzLBegFa2c(KeyframesSpec.KeyframesSpecConfig r0) {
        return CircularProgressIndicator_LxG7B9w$lambda$33$lambda$32(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$SGcd5W81vcGWrWBv5veRtV_Sj0o(float r0, Modifier r1, long r2, float r4, long r5, int r7, int r8, int r9, Composer r10, int r11) {
        return CircularProgressIndicator_DUhRLBM$lambda$28(r0, r1, r2, r4, r5, r7, r8, r9, r10, r11);
    }

    public static /* synthetic */ Unit $r8$lambda$VxiVuUZ8RJTT_QNnbzFjIQKKMVI(Modifier r0, long r1, long r3, int r5, int r6, int r7, Composer r8, int r9) {
        return LinearProgressIndicator_2cYBFYY$lambda$21(r0, r1, r3, r5, r6, r7, r8, r9);
    }

    public static /* synthetic */ Unit $r8$lambda$_8ew3egv5M_GxR8kbqPp4YsgD70(float r0, long r1, Stroke r3, long r4, DrawScope r6) {
        return CircularProgressIndicator_DUhRLBM$lambda$27$lambda$26(r0, r1, r3, r4, r6);
    }

    public static /* synthetic */ Unit $r8$lambda$aCCb5m6bco0dbheTgBZAgtNtlqk(Modifier r0, long r1, long r3, int r5, int r6, Composer r7, int r8) {
        return LinearProgressIndicator_RIQooxk$lambda$23(r0, r1, r3, r5, r6, r7, r8);
    }

    public static /* synthetic */ Unit $r8$lambda$b7rI9rr4M_igEzrjDq7HN3yev60(KeyframesSpec.KeyframesSpecConfig r0) {
        return LinearProgressIndicator_2cYBFYY$lambda$8$lambda$7(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$cb9xHjpjPYsd_H7GpNR9goujdzc(KeyframesSpec.KeyframesSpecConfig r0) {
        return LinearProgressIndicator_2cYBFYY$lambda$17$lambda$16(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$gACqHUQiuvLDX6xHkKJKjdi3wO8(Placeable r0, int r1, Placeable.PlacementScope r2) {
        return increaseSemanticsBounds$lambda$1$lambda$0(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$mHF8imQGF7dyGDsRluxHFk9gyIM(float r0, Modifier r1, long r2, long r4, int r6, int r7, int r8, Composer r9, int r10) {
        return LinearProgressIndicator__5eSR_E$lambda$6(r0, r1, r2, r4, r6, r7, r8, r9, r10);
    }

    public static /* synthetic */ Unit $r8$lambda$pGkkeKEoHyEKiYXjkET4VIjsdeg(long r0, Stroke r2, float r3, long r4, State r6, State r7, State r8, State r9, DrawScope r10) {
        return CircularProgressIndicator_LxG7B9w$lambda$39$lambda$38(r0, r2, r3, r4, r6, r7, r8, r9, r10);
    }

    public static /* synthetic */ Unit $r8$lambda$vWnZowuXGAO90ekoLb_u_aFVYas(long r0, int r2, long r3, State r5, State r6, State r7, State r8, DrawScope r9) {
        return LinearProgressIndicator_2cYBFYY$lambda$20$lambda$19(r0, r2, r3, r5, r6, r7, r8, r9);
    }

    /* JADX INFO: renamed from: $r8$lambda$zwbVU26deOWKY-7PVnUTJao2bNY, reason: not valid java name */
    public static /* synthetic */ Unit m2442$r8$lambda$zwbVU26deOWKY7PVnUTJao2bNY(float r0, Modifier r1, long r2, float r4, int r5, int r6, Composer r7, int r8) {
        return CircularProgressIndicator_MBs18nI$lambda$41(r0, r1, r2, r4, r5, r6, r7, r8);
    }

    private static final Unit CircularProgressIndicator_DUhRLBM$lambda$28(float r12, Modifier r13, long r14, float r16, long r17, int r19, int r20, int r21, Composer r22, int r23) {
        m2443CircularProgressIndicatorDUhRLBM(r12, r13, r14, r16, r17, r19, r22, RecomposeScopeImplKt.updateChangedFlags(r20 | 1), r21);
        return Unit.INSTANCE;
    }

    private static final Unit CircularProgressIndicator_LxG7B9w$lambda$40(Modifier r11, long r12, float r14, long r15, int r17, int r18, int r19, Composer r20, int r21) {
        m2444CircularProgressIndicatorLxG7B9w(r11, r12, r14, r15, r17, r20, RecomposeScopeImplKt.updateChangedFlags(r18 | 1), r19);
        return Unit.INSTANCE;
    }

    private static final Unit CircularProgressIndicator_MBs18nI$lambda$41(float r8, Modifier r9, long r10, float r12, int r13, int r14, Composer r15, int r16) {
        m2445CircularProgressIndicatorMBs18nI(r8, r9, r10, r12, r15, RecomposeScopeImplKt.updateChangedFlags(r13 | 1), r14);
        return Unit.INSTANCE;
    }

    private static final Unit CircularProgressIndicator_aM_cp0Q$lambda$42(Modifier r7, long r8, float r10, int r11, int r12, Composer r13, int r14) {
        m2446CircularProgressIndicatoraMcp0Q(r7, r8, r10, r13, RecomposeScopeImplKt.updateChangedFlags(r11 | 1), r12);
        return Unit.INSTANCE;
    }

    private static final Unit LinearProgressIndicator_2cYBFYY$lambda$21(Modifier r10, long r11, long r13, int r15, int r16, int r17, Composer r18, int r19) {
        m2447LinearProgressIndicator2cYBFYY(r10, r11, r13, r15, r18, RecomposeScopeImplKt.updateChangedFlags(r16 | 1), r17);
        return Unit.INSTANCE;
    }

    private static final Unit LinearProgressIndicator_RIQooxk$lambda$23(Modifier r8, long r9, long r11, int r13, int r14, Composer r15, int r16) {
        m2448LinearProgressIndicatorRIQooxk(r8, r9, r11, r15, RecomposeScopeImplKt.updateChangedFlags(r13 | 1), r14);
        return Unit.INSTANCE;
    }

    private static final Unit LinearProgressIndicator__5eSR_E$lambda$6(float r11, Modifier r12, long r13, long r15, int r17, int r18, int r19, Composer r20, int r21) {
        m2449LinearProgressIndicator_5eSRE(r11, r12, r13, r15, r17, r20, RecomposeScopeImplKt.updateChangedFlags(r18 | 1), r19);
        return Unit.INSTANCE;
    }

    private static final Unit LinearProgressIndicator_eaDK9VM$lambda$22(float r10, Modifier r11, long r12, long r14, int r16, int r17, Composer r18, int r19) {
        m2450LinearProgressIndicatoreaDK9VM(r10, r11, r12, r14, r18, RecomposeScopeImplKt.updateChangedFlags(r16 | 1), r17);
        return Unit.INSTANCE;
    }

    private static final MeasureResult increaseSemanticsBounds$lambda$1(float r8, MeasureScope r9, Measurable r10, Constraints r11) {
        final int r12 = r9.roundToPx-0680j_4(r8);
        long r0 = r11.unbox-impl();
        int r13 = r12 * 2;
        final Placeable r14 = r10.measure-BRTryo0(ConstraintsKt.offset-NN6Ew-U(r0, 0, r13));
        int r3 = r14.getHeight() - r13;
        return MeasureScope.layout$default(r9, r14.getWidth(), r3, null, new ProgressIndicatorKt$$ExternalSyntheticLambda11(r14, r12), 4, null);
    }

    private static final Unit increaseSemanticsBounds$lambda$1$lambda$0(Placeable r7, int r8, Placeable.PlacementScope r9) {
        Placeable.PlacementScope.place$default(r9, r7, 0, -r8, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    private static final Unit increaseSemanticsBounds$lambda$2(SemanticsPropertyReceiver r0) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LinearProgressIndicator-_5eSR-E, reason: not valid java name */
    public static final void m2449LinearProgressIndicator_5eSRE(final float r25, Modifier r26, long r27, long r29, int r31, Composer r32, final int r33, final int r34) {
        Composer r2 = r32.startRestartGroup(-531984864);
        ComposerKt.sourceInformation(r2, "C(LinearProgressIndicator)N(progress,modifier,color:c#ui.graphics.Color,backgroundColor:c#ui.graphics.Color,strokeCap:c#ui.graphics.StrokeCap)115@5390L204,110@5177L417:ProgressIndicator.kt#jmzs0o");
        if ((r34 & 1) == 0) goto L6;
        int r3 = r33 | 6;
    L13:
        int r4 = r34 & 2;
        if (r4 == 0) goto L17;
        r3 = r3 | 48;
    L23:
        Modifier r5 = r26;
    L25:
        if ((r33 & 384) != 0) goto L33;
        long r9 = r27;
        if ((r34 & 4) == 0) goto L29;
    L31:
        int r6 = 128;
    L32:
        r3 = r3 | r6;
    L35:
        if ((r33 & 3072) != 0) goto L43;
        long r12 = r29;
        if ((r34 & 8) == 0) goto L39;
    L41:
        int r7 = 1024;
    L42:
        r3 = r3 | r7;
    L45:
        if ((r33 & 24576) == 0) goto L47;
        int r8 = r31;
    L55:
        boolean r16 = true;
        if ((r3 & 9363) == 9362) goto L58;
        boolean r10 = true;
    L60:
        if (r2.shouldExecute(r10, r3 & 1) == false) goto L141;
        r2.startDefaults();
        ComposerKt.sourceInformation(r2, "105@4977L6");
        if ((r33 & 1) != 0) goto L64;
    L76:
        if (r4 == 0) goto L78;
        Modifier r11 = (Modifier) Modifier.Companion;
    L80:
        if ((r34 & 4) == 0) goto L82;
        r9 = MaterialTheme.INSTANCE.getColors(r2, 6).m2277getPrimary0d7_KjU();
        r3 = r3 & (-897);
    L82:
        long r17 = r9;
        if ((r34 & 8) == 0) goto L85;
        long r13 = Color.copy-wmQWz5c$default(r17, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
        r3 = r3 & (-7169);
    L87:
        if ((r34 & 16) == 0) goto L89;
        r3 = r3 & (-57345);
        r8 = StrokeCap.Companion.getButt-KaPHkGw();
    L89:
        r12 = r13;
        r9 = r17;
    L90:
        r2.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L93;
        ComposerKt.traceEventStart(-531984864, r3, -1, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:108)");
    L93:
        float r0 = 0.0f;
        if (r25 >= 0.0f) goto L96;
        float r14 = 0.0f;
    L98:
        if (r14 <= 1.0f) goto L100;
        r14 = 1.0f;
    L100:
        Modifier r15 = increaseSemanticsBounds(r11);
        Float r18 = Float.valueOf(r14);
        if (Float.isNaN(r18.floatValue()) == false) goto L104;
        r18 = null;
    L104:
        if (r18 == null) goto L106;
        r0 = r18.floatValue();
    L106:
        Modifier r1 = SizeKt.m1085sizeVpY3zN4(ProgressSemanticsKt.progressSemantics$default(r15, r0, null, 0, 6, null), LinearIndicatorWidth, LinearIndicatorHeight);
        ComposerKt.sourceInformationMarkerStart(r2, -136327412, "CC(remember):ProgressIndicator.kt#9igjgp");
        if (((r3 & 7168) ^ 3072) <= 2048) goto L111;
        if (r2.changed(r12) == false) goto L111;
    L112:
        boolean r19 = true;
    L115:
        if (((57344 & r3) ^ 24576) <= 16384) goto L119;
        if (r2.changed(r8) == false) goto L119;
    L120:
        boolean r110 = true;
    L122:
        boolean r20 = (r19 | r110) | r2.changed(r14);
        if (((r3 & 896) ^ 384) <= 256) goto L127;
        if (r2.changed(r9) == false) goto L127;
    L130:
        boolean r21 = r20 | r16;
        Object r22 = r2.rememberedValue();
        if (r21 == false) goto L133;
    L136:
        final float r23 = r14;
        final int r24 = r8;
        final long r28 = r9;
        final long r111 = r12;
        r22 = new ProgressIndicatorKt$$ExternalSyntheticLambda10(r111, r24, r23, r28);
        r2.updateRememberedValue(r22);
    L137:
        ComposerKt.sourceInformationMarkerEnd(r2);
        CanvasKt.Canvas(r1, (Function1) r22, r2, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L140;
        ComposerKt.traceEventEnd();
    L140:
        final long r30 = r111;
        final int r35 = r24;
    L142:
        ScopeUpdateScope r112 = r2.endRestartGroup();
        if (r112 == null) goto L146;
        final Modifier r36 = r11;
        final long r37 = r28;
        r112.updateScope(new ProgressIndicatorKt$$ExternalSyntheticLambda12(r25, r36, r37, r30, r35, r33, r34));
        return;
    L146:
        return;
    L133:
        if (r22 == Composer.Companion.getEmpty()) goto L136;
        r24 = r8;
        r28 = r9;
        r111 = r12;
    L127:
        if ((r3 & 384) == 256) goto L130;
        r16 = false;
    L119:
        if ((r3 & 24576) == 16384) goto L120;
        r110 = false;
    L111:
        if ((r3 & 3072) == 2048) goto L112;
        r19 = false;
        goto L115
    L96:
        r14 = r25;
        goto L98
    L85:
        r13 = r12;
        goto L87
    L78:
        r11 = r5;
        goto L80
    L64:
        if (r2.getDefaultsInvalid() == true) goto L76;
        r2.skipToGroupEnd();
        if ((r34 & 4) == 0) goto L70;
        r3 = r3 & (-897);
    L70:
        if ((r34 & 8) == 0) goto L73;
        r3 = r3 & (-7169);
    L73:
        if ((r34 & 16) == 0) goto L75;
        r3 = r3 & (-57345);
    L75:
        r11 = r5;
        goto L90
    L141:
        r2.skipToGroupEnd();
        r11 = r5;
        r35 = r8;
        r28 = r9;
        r30 = r12;
        goto L142
    L58:
        r10 = false;
        goto L60
    L47:
        if ((r34 & 16) != 0) goto L51;
        r8 = r31;
        if (r2.changed(r8) == false) goto L52;
        int r113 = 16384;
    L53:
        r3 = r3 | r113;
    L52:
        r113 = 8192;
        goto L53
    L51:
        r8 = r31;
        goto L52
    L39:
        if (r2.changed(r12) == false) goto L41;
        r7 = 2048;
        goto L42
    L43:
        r12 = r29;
        goto L45
    L29:
        if (r2.changed(r9) == false) goto L31;
        r6 = 256;
        goto L32
    L33:
        r9 = r27;
        goto L35
    L17:
        if ((r33 & 48) != 0) goto L23;
        r5 = r26;
        if (r2.changed(r5) == false) goto L21;
        int r38 = 32;
    L22:
        r3 = r3 | r38;
        goto L25
    L21:
        r38 = 16;
        goto L22
    L6:
        if ((r33 & 6) == 0) goto L8;
        r3 = r33;
        goto L13
    L8:
        if (r2.changed(r25) == false) goto L10;
        int r39 = 4;
    L11:
        r3 = r39 | r33;
        goto L13
    L10:
        r39 = 2;
        goto L11
    }

    private static final Unit LinearProgressIndicator__5eSR_E$lambda$5$lambda$4(long r4, int r6, float r7, long r8, DrawScope r10) {
        float r0 = Float.intBitsToFloat((int) (r10.getSize-NH-jbRc() & 4294967295L));
        m2456drawLinearIndicatorBackgroundAZGd3zU(r10, r4, r0, r6);
        m2455drawLinearIndicatorqYKTg0g(r10, 0.0f, r7, r8, r0, r6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: LinearProgressIndicator-2cYBFYY, reason: not valid java name */
    public static final void m2447LinearProgressIndicator2cYBFYY(Modifier r34, long r35, long r37, int r39, Composer r40, final int r41, final int r42) {
        Composer r13 = r40.startRestartGroup(1501635280);
        ComposerKt.sourceInformation(r13, "C(LinearProgressIndicator)N(modifier,color:c#ui.graphics.Color,backgroundColor:c#ui.graphics.Color,strokeCap:c#ui.graphics.StrokeCap)145@6690L28,155@7116L236,150@6980L397,168@7566L236,163@7430L397,181@8017L240,176@7881L401,194@8472L240,189@8336L401,206@8908L434,201@8742L600:ProgressIndicator.kt#jmzs0o");
        int r1 = r42 & 1;
        if (r1 == 0) goto L6;
        int r3 = r41 | 6;
        Modifier r2 = r34;
    L14:
        if ((r41 & 48) != 0) goto L22;
        long r8 = r35;
        if ((r42 & 2) == 0) goto L18;
    L20:
        int r4 = 16;
    L21:
        r3 = r3 | r4;
    L24:
        if ((r41 & 384) != 0) goto L32;
        long r10 = r37;
        if ((r42 & 4) == 0) goto L28;
    L30:
        int r5 = 128;
    L31:
        r3 = r3 | r5;
    L34:
        if ((r41 & 3072) == 0) goto L36;
        int r6 = r39;
    L45:
        if ((r3 & 1171) == 1170) goto L47;
        boolean r14 = true;
    L49:
        if (r13.shouldExecute(r14, r3 & 1) == false) goto L129;
        r13.startDefaults();
        ComposerKt.sourceInformation(r13, "141@6521L6");
        if ((r41 & 1) != 0) goto L53;
    L65:
        if (r1 == 0) goto L67;
        Modifier r7 = (Modifier) Modifier.Companion;
    L69:
        if ((r42 & 2) == 0) goto L71;
        r8 = MaterialTheme.INSTANCE.getColors(r13, 6).m2277getPrimary0d7_KjU();
        r3 = r3 & (-113);
    L71:
        long r16 = r8;
        if ((r42 & 4) == 0) goto L74;
        long r9 = Color.copy-wmQWz5c$default(r16, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
        r3 = r3 & (-897);
    L76:
        if ((r42 & 8) == 0) goto L78;
        r3 = r3 & (-7169);
        r6 = StrokeCap.Companion.getButt-KaPHkGw();
    L78:
        long r32 = r9;
        int r11 = r3;
        long r12 = r16;
        long r17 = r32;
    L79:
        r13.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L82;
        ComposerKt.traceEventStart(1501635280, r11, -1, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:144)");
    L82:
        InfiniteTransition r0 = InfiniteTransitionKt.rememberInfiniteTransition(null, r13, 0, 1);
        ComposerKt.sourceInformationMarkerStart(r13, -37484612, "CC(remember):ProgressIndicator.kt#9igjgp");
        Object r15 = r13.rememberedValue();
        if (r15 != Composer.Companion.getEmpty()) goto L85;
        r15 = new ProgressIndicatorKt$$ExternalSyntheticLambda3();
        r13.updateRememberedValue(r15);
    L85:
        ComposerKt.sourceInformationMarkerEnd(r13);
        int r18 = r11;
        long r19 = r17;
        final State<Float> r22 = InfiniteTransitionKt.animateFloat(r0, 0.0f, 1.0f, AnimationSpecKt.m241infiniteRepeatable9IiC70o$default(AnimationSpecKt.keyframes((Function1) r15), null, 0, 6, null), null, r13, (InfiniteRepeatableSpec.$stable << 9) | (InfiniteTransition.$stable | 432), 8);
        ComposerKt.sourceInformationMarkerStart(r13, -37470212, "CC(remember):ProgressIndicator.kt#9igjgp");
        Object r20 = r13.rememberedValue();
        if (r20 != Composer.Companion.getEmpty()) goto L88;
        r20 = new ProgressIndicatorKt$$ExternalSyntheticLambda4();
        r13.updateRememberedValue(r20);
    L88:
        ComposerKt.sourceInformationMarkerEnd(r13);
        Modifier r36 = r7;
        final State<Float> r23 = InfiniteTransitionKt.animateFloat(r0, 0.0f, 1.0f, AnimationSpecKt.m241infiniteRepeatable9IiC70o$default(AnimationSpecKt.keyframes((Function1) r20), null, 0, 6, null), null, r13, (InfiniteTransition.$stable | 432) | (InfiniteRepeatableSpec.$stable << 9), 8);
        ComposerKt.sourceInformationMarkerStart(r13, -37455776, "CC(remember):ProgressIndicator.kt#9igjgp");
        Object r21 = r13.rememberedValue();
        if (r21 != Composer.Companion.getEmpty()) goto L91;
        r21 = new ProgressIndicatorKt$$ExternalSyntheticLambda5();
        r13.updateRememberedValue(r21);
    L91:
        ComposerKt.sourceInformationMarkerEnd(r13);
        long r24 = r12;
        final State<Float> r25 = InfiniteTransitionKt.animateFloat(r0, 0.0f, 1.0f, AnimationSpecKt.m241infiniteRepeatable9IiC70o$default(AnimationSpecKt.keyframes((Function1) r21), null, 0, 6, null), null, r13, (InfiniteTransition.$stable | 432) | (InfiniteRepeatableSpec.$stable << 9), 8);
        ComposerKt.sourceInformationMarkerStart(r13, -37441216, "CC(remember):ProgressIndicator.kt#9igjgp");
        Object r26 = r13.rememberedValue();
        if (r26 != Composer.Companion.getEmpty()) goto L94;
        r26 = new ProgressIndicatorKt$$ExternalSyntheticLambda6();
        r13.updateRememberedValue(r26);
    L94:
        ComposerKt.sourceInformationMarkerEnd(r13);
        final State<Float> r27 = InfiniteTransitionKt.animateFloat(r0, 0.0f, 1.0f, AnimationSpecKt.m241infiniteRepeatable9IiC70o$default(AnimationSpecKt.keyframes((Function1) r26), null, 0, 6, null), null, r13, (InfiniteTransition.$stable | 432) | (InfiniteRepeatableSpec.$stable << 9), 8);
        Modifier r28 = SizeKt.m1085sizeVpY3zN4(ProgressSemanticsKt.progressSemantics(increaseSemanticsBounds(r36)), LinearIndicatorWidth, LinearIndicatorHeight);
        ComposerKt.sourceInformationMarkerStart(r13, -37427070, "CC(remember):ProgressIndicator.kt#9igjgp");
        if (((r18 & 896) ^ 384) <= 256) goto L99;
        if (r13.changed(r19) == false) goto L99;
    L100:
        boolean r29 = true;
    L103:
        if (((r18 & 7168) ^ 3072) <= 2048) goto L107;
        if (r13.changed(r6) == false) goto L107;
    L108:
        boolean r110 = true;
    L110:
        boolean r30 = ((r29 | r110) | r13.changed(r22)) | r13.changed(r23);
        if (((r18 & 112) ^ 48) <= 32) goto L115;
        if (r13.changed(r24) == false) goto L115;
    L116:
        boolean r111 = true;
    L118:
        boolean r31 = ((r30 | r111) | r13.changed(r25)) | r13.changed(r27);
        Object r33 = r13.rememberedValue();
        if (r31 == false) goto L121;
    L124:
        final int r112 = r6;
        final long r113 = r19;
        final long r210 = r24;
        r33 = new ProgressIndicatorKt$$ExternalSyntheticLambda7(r113, r112, r210, r22, r23, r25, r27);
        r13.updateRememberedValue(r33);
    L125:
        ComposerKt.sourceInformationMarkerEnd(r13);
        CanvasKt.Canvas(r28, (Function1) r33, r13, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L128;
        ComposerKt.traceEventEnd();
    L128:
        final Modifier r38 = r36;
        final long r43 = r113;
        final int r44 = r112;
        final long r45 = r210;
    L130:
        ScopeUpdateScope r46 = r13.endRestartGroup();
        if (r46 == null) goto L134;
        r46.updateScope(new ProgressIndicatorKt$$ExternalSyntheticLambda8(r38, r45, r43, r44, r41, r42));
        return;
    L134:
        return;
    L121:
        if (r33 == Composer.Companion.getEmpty()) goto L124;
        r112 = r6;
        r113 = r19;
        r210 = r24;
    L115:
        if ((r18 & 48) == 32) goto L116;
        r111 = false;
    L107:
        if ((r18 & 3072) == 2048) goto L108;
        r110 = false;
    L99:
        if ((r18 & 384) == 256) goto L100;
        r29 = false;
        goto L103
    L74:
        r9 = r10;
        goto L76
    L67:
        r7 = r2;
        goto L69
    L53:
        if (r13.getDefaultsInvalid() == true) goto L65;
        r13.skipToGroupEnd();
        if ((r42 & 2) == 0) goto L59;
        r3 = r3 & (-113);
    L59:
        if ((r42 & 4) == 0) goto L62;
        r3 = r3 & (-897);
    L62:
        if ((r42 & 8) == 0) goto L64;
        r3 = r3 & (-7169);
    L64:
        r7 = r2;
        r17 = r10;
        long r310 = r8;
        r11 = r3;
        r12 = r310;
        goto L79
    L129:
        r13.skipToGroupEnd();
        r38 = r2;
        r44 = r6;
        r45 = r8;
        r43 = r10;
        goto L130
    L47:
        r14 = false;
        goto L49
    L36:
        if ((r42 & 8) != 0) goto L40;
        r6 = r39;
        if (r13.changed(r6) == false) goto L41;
        int r114 = 2048;
    L42:
        r3 = r3 | r114;
    L41:
        r114 = 1024;
        goto L42
    L40:
        r6 = r39;
        goto L41
    L28:
        if (r13.changed(r10) == false) goto L30;
        r5 = 256;
        goto L31
    L32:
        r10 = r37;
        goto L34
    L18:
        if (r13.changed(r8) == false) goto L20;
        r4 = 32;
        goto L21
    L22:
        r8 = r35;
        goto L24
    L6:
        if ((r41 & 6) != 0) goto L12;
        r2 = r34;
        if (r13.changed(r2) == false) goto L10;
        int r47 = 4;
    L11:
        r3 = r47 | r41;
        goto L14
    L10:
        r47 = 2;
        goto L11
    L12:
        r2 = r34;
        r3 = r41;
        goto L14
    }

    private static final Unit LinearProgressIndicator_2cYBFYY$lambda$8$lambda$7(KeyframesSpec.KeyframesSpecConfig r2) {
        r2.setDurationMillis(LinearAnimationDuration);
        r2.using(r2.at(Float.valueOf(0.0f), 0), FirstLineHeadEasing);
        r2.at(Float.valueOf(1.0f), FirstLineHeadDuration);
        return Unit.INSTANCE;
    }

    private static final Unit LinearProgressIndicator_2cYBFYY$lambda$11$lambda$10(KeyframesSpec.KeyframesSpecConfig r2) {
        r2.setDurationMillis(LinearAnimationDuration);
        r2.using(r2.at(Float.valueOf(0.0f), FirstLineTailDelay), FirstLineTailEasing);
        r2.at(Float.valueOf(1.0f), 1183);
        return Unit.INSTANCE;
    }

    private static final Unit LinearProgressIndicator_2cYBFYY$lambda$14$lambda$13(KeyframesSpec.KeyframesSpecConfig r2) {
        r2.setDurationMillis(LinearAnimationDuration);
        r2.using(r2.at(Float.valueOf(0.0f), 1000), SecondLineHeadEasing);
        r2.at(Float.valueOf(1.0f), 1567);
        return Unit.INSTANCE;
    }

    private static final Unit LinearProgressIndicator_2cYBFYY$lambda$17$lambda$16(KeyframesSpec.KeyframesSpecConfig r3) {
        r3.setDurationMillis(LinearAnimationDuration);
        r3.using(r3.at(Float.valueOf(0.0f), SecondLineTailDelay), SecondLineTailEasing);
        r3.at(Float.valueOf(1.0f), LinearAnimationDuration);
        return Unit.INSTANCE;
    }

    private static final Unit LinearProgressIndicator_2cYBFYY$lambda$20$lambda$19(long r4, int r6, long r7, State r9, State r10, State r11, State r12, DrawScope r13) {
        float r0 = Float.intBitsToFloat((int) (r13.getSize-NH-jbRc() & 4294967295L));
        m2456drawLinearIndicatorBackgroundAZGd3zU(r13, r4, r0, r6);
        if ((LinearProgressIndicator_2cYBFYY$lambda$9(r9) - LinearProgressIndicator_2cYBFYY$lambda$12(r10)) <= 0.0f) goto L5;
        float r5 = LinearProgressIndicator_2cYBFYY$lambda$9(r9);
        float r8 = LinearProgressIndicator_2cYBFYY$lambda$12(r10);
        int r14 = r6;
        float r15 = r0;
        DrawScope r16 = r13;
        m2455drawLinearIndicatorqYKTg0g(r16, r5, r8, r7, r15, r14);
    L7:
        if ((LinearProgressIndicator_2cYBFYY$lambda$15(r11) - LinearProgressIndicator_2cYBFYY$lambda$18(r12)) <= 0.0f) goto L10;
        m2455drawLinearIndicatorqYKTg0g(r16, LinearProgressIndicator_2cYBFYY$lambda$15(r11), LinearProgressIndicator_2cYBFYY$lambda$18(r12), r7, r15, r14);
    L10:
        return Unit.INSTANCE;
    L5:
        r14 = r6;
        r16 = r13;
        r15 = r0;
        goto L7
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* JADX INFO: renamed from: LinearProgressIndicator-eaDK9VM, reason: not valid java name */
    public static final /* synthetic */ void m2450LinearProgressIndicatoreaDK9VM(final float r24, Modifier r25, long r26, long r28, Composer r30, final int r31, final int r32) {
        Composer r15 = r30.startRestartGroup(-850309746);
        ComposerKt.sourceInformation(r15, "C(LinearProgressIndicator)N(progress,modifier,color:c#ui.graphics.Color,backgroundColor:c#ui.graphics.Color)225@9657L95:ProgressIndicator.kt#jmzs0o");
        if ((r32 & 1) == 0) goto L5;
        int r1 = r31 | 6;
        float r8 = r24;
    L13:
        int r2 = r32 & 2;
        if (r2 == 0) goto L17;
        r1 = r1 | 48;
    L23:
        Modifier r3 = r25;
    L25:
        if ((r31 & 384) == 0) goto L27;
        long r4 = r26;
    L36:
        if ((r31 & 3072) != 0) goto L44;
        long r9 = r28;
        if ((r32 & 8) == 0) goto L40;
    L42:
        int r6 = 1024;
    L43:
        r1 = r1 | r6;
    L46:
        if ((r1 & 1171) == 1170) goto L48;
        boolean r7 = true;
    L50:
        if (r15.shouldExecute(r7, r1 & 1) == false) goto L81;
        r15.startDefaults();
        ComposerKt.sourceInformation(r15, "223@9560L6");
        if ((r31 & 1) != 0) goto L54;
    L63:
        if (r2 == 0) goto L65;
        Modifier r5 = (Modifier) Modifier.Companion;
    L67:
        if ((r32 & 4) == 0) goto L69;
        r1 = r1 & (-897);
        long r16 = MaterialTheme.INSTANCE.getColors(r15, 6).m2277getPrimary0d7_KjU();
    L71:
        if ((r32 & 8) == 0) goto L73;
        r1 = r1 & (-7169);
        Modifier r10 = r5;
        long r12 = Color.copy-wmQWz5c$default(r16, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
        long r11 = r16;
    L74:
        r15.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L77;
        ComposerKt.traceEventStart(-850309746, r1, -1, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:225)");
    L77:
        m2449LinearProgressIndicator_5eSRE(r8, r10, r11, r12, StrokeCap.Companion.getButt-KaPHkGw(), r15, r1 & 8190, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L80;
        ComposerKt.traceEventEnd();
    L80:
        final Modifier r13 = r10;
        final long r14 = r11;
        final long r17 = r12;
    L82:
        ScopeUpdateScope r18 = r15.endRestartGroup();
        if (r18 == null) goto L86;
        r18.updateScope(new ProgressIndicatorKt$$ExternalSyntheticLambda0(r24, r13, r14, r17, r31, r32));
        return;
    L86:
        return;
    L73:
        r12 = r9;
        r11 = r16;
        r10 = r5;
        goto L74
    L69:
        r16 = r4;
        goto L71
    L65:
        r5 = r3;
        goto L67
    L54:
        if (r15.getDefaultsInvalid() == true) goto L63;
        r15.skipToGroupEnd();
        if ((r32 & 4) == 0) goto L60;
        r1 = r1 & (-897);
    L60:
        if ((r32 & 8) == 0) goto L62;
        r1 = r1 & (-7169);
    L62:
        r12 = r9;
        r10 = r3;
        r11 = r4;
        goto L74
    L81:
        r15.skipToGroupEnd();
        r13 = r3;
        r14 = r4;
        r17 = r9;
        goto L82
    L48:
        r7 = false;
        goto L50
    L40:
        if (r15.changed(r9) == false) goto L42;
        r6 = 2048;
        goto L43
    L44:
        r9 = r28;
        goto L46
    L27:
        if ((r32 & 4) != 0) goto L31;
        r4 = r26;
        if (r15.changed(r4) == false) goto L32;
        int r19 = 256;
    L33:
        r1 = r1 | r19;
    L32:
        r19 = 128;
        goto L33
    L31:
        r4 = r26;
        goto L32
    L17:
        if ((r31 & 48) != 0) goto L23;
        r3 = r25;
        if (r15.changed(r3) == false) goto L21;
        int r20 = 32;
    L22:
        r1 = r1 | r20;
        goto L25
    L21:
        r20 = 16;
        goto L22
    L5:
        r8 = r24;
        if ((r31 & 6) == 0) goto L8;
        r1 = r31;
        goto L13
    L8:
        if (r15.changed(r8) == false) goto L10;
        int r21 = 4;
    L11:
        r1 = r21 | r31;
        goto L13
    L10:
        r21 = 2;
        goto L11
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* JADX INFO: renamed from: LinearProgressIndicator-RIQooxk, reason: not valid java name */
    public static final /* synthetic */ void m2448LinearProgressIndicatorRIQooxk(Modifier r22, long r23, long r25, Composer r27, final int r28, final int r29) {
        Composer r13 = r27.startRestartGroup(-819397058);
        ComposerKt.sourceInformation(r13, "C(LinearProgressIndicator)N(modifier,color:c#ui.graphics.Color,backgroundColor:c#ui.graphics.Color)233@10044L85:ProgressIndicator.kt#jmzs0o");
        int r1 = r29 & 1;
        if (r1 == 0) goto L6;
        int r3 = r28 | 6;
        Modifier r2 = r22;
    L14:
        if ((r28 & 48) == 0) goto L16;
        long r4 = r23;
    L25:
        if ((r28 & 384) == 0) goto L27;
        long r7 = r25;
    L36:
        if ((r3 & 147) == 146) goto L38;
        boolean r9 = true;
    L40:
        if (r13.shouldExecute(r9, r3 & 1) == false) goto L70;
        r13.startDefaults();
        ComposerKt.sourceInformation(r13, "231@9947L6");
        if ((r28 & 1) != 0) goto L44;
    L53:
        if (r1 == 0) goto L55;
        Modifier r5 = (Modifier) Modifier.Companion;
    L57:
        if ((r29 & 2) == 0) goto L59;
        r4 = MaterialTheme.INSTANCE.getColors(r13, 6).m2277getPrimary0d7_KjU();
        r3 = r3 & (-113);
    L59:
        long r14 = r4;
        if ((r29 & 4) == 0) goto L62;
        r3 = r3 & (-897);
        Modifier r8 = r5;
        long r10 = Color.copy-wmQWz5c$default(r14, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
        long r11 = r14;
    L63:
        r13.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L66;
        ComposerKt.traceEventStart(-819397058, r3, -1, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:233)");
    L66:
        m2447LinearProgressIndicator2cYBFYY(r8, r11, r10, StrokeCap.Companion.getButt-KaPHkGw(), r13, r3 & 1022, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L69;
        ComposerKt.traceEventEnd();
    L69:
        final Modifier r6 = r8;
        final long r12 = r11;
        final long r15 = r10;
    L71:
        ScopeUpdateScope r16 = r13.endRestartGroup();
        if (r16 == null) goto L75;
        r16.updateScope(new ProgressIndicatorKt$$ExternalSyntheticLambda2(r6, r12, r15, r28, r29));
        return;
    L75:
        return;
    L62:
        r10 = r7;
        r11 = r14;
        r8 = r5;
        goto L63
    L55:
        r5 = r2;
        goto L57
    L44:
        if (r13.getDefaultsInvalid() == true) goto L53;
        r13.skipToGroupEnd();
        if ((r29 & 2) == 0) goto L50;
        r3 = r3 & (-113);
    L50:
        if ((r29 & 4) == 0) goto L52;
        r3 = r3 & (-897);
    L52:
        r10 = r7;
        r8 = r2;
        r11 = r4;
        goto L63
    L70:
        r13.skipToGroupEnd();
        r6 = r2;
        r12 = r4;
        r15 = r7;
        goto L71
    L38:
        r9 = false;
        goto L40
    L27:
        if ((r29 & 4) != 0) goto L31;
        r7 = r25;
        if (r13.changed(r7) == false) goto L32;
        int r17 = 256;
    L33:
        r3 = r3 | r17;
    L32:
        r17 = 128;
        goto L33
    L31:
        r7 = r25;
        goto L32
    L16:
        if ((r29 & 2) != 0) goto L20;
        r4 = r23;
        if (r13.changed(r4) == false) goto L21;
        int r18 = 32;
    L22:
        r3 = r3 | r18;
    L21:
        r18 = 16;
        goto L22
    L20:
        r4 = r23;
        goto L21
    L6:
        if ((r28 & 6) != 0) goto L12;
        r2 = r22;
        if (r13.changed(r2) == false) goto L10;
        int r19 = 4;
    L11:
        r3 = r19 | r28;
        goto L14
    L10:
        r19 = 2;
        goto L11
    L12:
        r2 = r22;
        r3 = r28;
        goto L14
    }

    /* JADX INFO: renamed from: drawLinearIndicator-qYKTg0g, reason: not valid java name */
    private static final void m2455drawLinearIndicatorqYKTg0g(DrawScope r40, float r41, float r42, long r43, float r45, int r46) {
        float r0 = Float.intBitsToFloat((int) (r40.getSize-NH-jbRc() >> 32));
        float r1 = Float.intBitsToFloat((int) (r40.getSize-NH-jbRc() & 4294967295L));
        float r3 = 2;
        float r4 = r1 / r3;
        if (r40.getLayoutDirection() != LayoutDirection.Ltr) goto L5;
        boolean r7 = true;
    L7:
        if (r7 == false) goto L9;
        float r9 = r41;
    L10:
        float r10 = r9 * r0;
        if (r7 == false) goto L13;
        float r8 = r42;
    L14:
        float r11 = r8 * r0;
        if (StrokeCap.equals-impl0(r46, StrokeCap.Companion.getButt-KaPHkGw()) == false) goto L17;
    L23:
        DrawScope.drawLine-NGM6Ib0$default(r40, r43, Offset.constructor-impl((Float.floatToRawIntBits(r10) << 32) | (((long) Float.floatToRawIntBits(r4)) & 4294967295L)), Offset.constructor-impl((Float.floatToRawIntBits(r11) << 32) | (((long) Float.floatToRawIntBits(r4)) & 4294967295L)), r45, 0, null, 0.0f, null, 0, 496, null);
        return;
    L17:
        if (r1 > r0) goto L23;
        float r2 = r45 / r3;
        ClosedFloatingPointRange r5 = RangesKt.rangeTo(r2, r0 - r2);
        float r6 = ((Number) RangesKt.coerceIn(Float.valueOf(r10), r5)).floatValue();
        float r12 = ((Number) RangesKt.coerceIn(Float.valueOf(r11), r5)).floatValue();
        if (Math.abs(r42 - r41) <= 0.0f) goto L25;
        DrawScope.drawLine-NGM6Ib0$default(r40, r43, Offset.constructor-impl((Float.floatToRawIntBits(r6) << 32) | (((long) Float.floatToRawIntBits(r4)) & 4294967295L)), Offset.constructor-impl((Float.floatToRawIntBits(r12) << 32) | (((long) Float.floatToRawIntBits(r4)) & 4294967295L)), r45, r46, null, 0.0f, null, 0, 480, null);
        return;
    L25:
        return;
    L13:
        r8 = 1.0f - r41;
        goto L14
    L9:
        r9 = 1.0f - r42;
        goto L10
    L5:
        r7 = false;
        goto L7
    }

    /* JADX INFO: renamed from: drawLinearIndicatorBackground-AZGd3zU, reason: not valid java name */
    private static final void m2456drawLinearIndicatorBackgroundAZGd3zU(DrawScope r7, long r8, float r10, int r11) {
        m2455drawLinearIndicatorqYKTg0g(r7, 0.0f, 1.0f, r8, r10, r11);
    }

    /* JADX INFO: renamed from: CircularProgressIndicator-DUhRLBM, reason: not valid java name */
    public static final void m2443CircularProgressIndicatorDUhRLBM(final float r26, Modifier r27, long r28, float r30, long r31, int r33, Composer r34, final int r35, final int r36) {
        Composer r2 = r34.startRestartGroup(1746618448);
        ComposerKt.sourceInformation(r2, "C(CircularProgressIndicator)N(progress,modifier,color:c#ui.graphics.Color,strokeWidth:c#ui.unit.Dp,backgroundColor:c#ui.graphics.Color,strokeCap:c#ui.graphics.StrokeCap)315@13540L7,320@13765L251,316@13609L407:ProgressIndicator.kt#jmzs0o");
        if ((r36 & 1) == 0) goto L6;
        int r3 = r35 | 6;
    L13:
        int r4 = r36 & 2;
        if (r4 == 0) goto L17;
        r3 = r3 | 48;
    L23:
        Modifier r5 = r27;
    L25:
        if ((r35 & 384) != 0) goto L33;
        long r10 = r28;
        if ((r36 & 4) == 0) goto L29;
    L31:
        int r6 = 128;
    L32:
        r3 = r3 | r6;
    L34:
        int r7 = r36 & 8;
        if (r7 == 0) goto L38;
        r3 = r3 | 3072;
    L44:
        float r8 = r30;
    L45:
        int r12 = r36 & 16;
        if (r12 == 0) goto L49;
        r3 = r3 | 24576;
    L55:
        long r14 = r31;
    L57:
        if ((r35 & 196608) != 0) goto L65;
        int r9 = r33;
        if ((r36 & 32) == 0) goto L61;
    L63:
        int r16 = 65536;
    L64:
        r3 = r3 | r16;
    L66:
        boolean r17 = true;
        if ((r3 & 74899) == 74898) goto L69;
        boolean r0 = true;
    L71:
        if (r2.shouldExecute(r0, r3 & 1) == false) goto L132;
        r2.startDefaults();
        ComposerKt.sourceInformation(r2, "309@13277L6");
        if ((r35 & 1) != 0) goto L75;
    L84:
        if (r4 == 0) goto L87;
        r5 = (Modifier) Modifier.Companion;
    L87:
        if ((r36 & 4) == 0) goto L89;
        r10 = MaterialTheme.INSTANCE.getColors(r2, 6).m2277getPrimary0d7_KjU();
        r3 = r3 & (-897);
    L89:
        if (r7 == 0) goto L91;
        r8 = ProgressIndicatorDefaults.INSTANCE.m2437getStrokeWidthD9Ej5fM();
    L91:
        if (r12 == 0) goto L94;
        r14 = Color.Companion.getTransparent-0d7_KjU();
    L94:
        if ((r36 & 32) != 0) goto L95;
    L83:
        int r21 = r9;
    L96:
        r2.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L99;
        ComposerKt.traceEventStart(1746618448, r3, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:313)");
    L99:
        float r1 = 0.0f;
        if (r26 >= 0.0f) goto L102;
        float r11 = 0.0f;
    L104:
        if (r11 <= 1.0f) goto L106;
        r11 = 1.0f;
    L106:
        CompositionLocal r13 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r15 = r2.consume(r13);
        ComposerKt.sourceInformationMarkerEnd(r2);
        final Stroke r18 = new Stroke(((Density) r15).toPx-0680j_4(r8), 0.0f, r21, 0, null, 26, null);
        Float r19 = Float.valueOf(r11);
        if (Float.isNaN(r19.floatValue()) == false) goto L110;
        r19 = null;
    L110:
        if (r19 == null) goto L112;
        r1 = r19.floatValue();
    L112:
        Modifier r20 = SizeKt.m1083size3ABfNKs(ProgressSemanticsKt.progressSemantics$default(r5, r1, null, 0, 6, null), CircularIndicatorDiameter);
        ComposerKt.sourceInformationMarkerStart(r2, -831863029, "CC(remember):ProgressIndicator.kt#9igjgp");
        boolean r22 = r2.changed(r11);
        if ((57344 & r3) != 16384) goto L115;
        boolean r110 = true;
    L116:
        boolean r23 = (r22 | r110) | r2.changedInstance(r18);
        if (((r3 & 896) ^ 384) <= 256) goto L121;
        if (r2.changed(r10) == false) goto L121;
    L124:
        boolean r24 = r23 | r17;
        Object r25 = r2.rememberedValue();
        if (r24 == false) goto L127;
    L128:
        final float r29 = r11;
        final long r32 = r10;
        final long r210 = r14;
        r25 = new ProgressIndicatorKt$$ExternalSyntheticLambda19(r29, r210, r18, r32);
        r2.updateRememberedValue(r25);
    L129:
        ComposerKt.sourceInformationMarkerEnd(r2);
        CanvasKt.Canvas(r20, (Function1) r25, r2, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L133;
        ComposerKt.traceEventEnd();
    L133:
        final long r37 = r10;
        final long r38 = r14;
        ScopeUpdateScope r111 = r2.endRestartGroup();
        if (r111 == null) goto L137;
        final Modifier r39 = r5;
        final float r40 = r8;
        final int r41 = r21;
        r111.updateScope(new ProgressIndicatorKt$$ExternalSyntheticLambda20(r26, r39, r37, r40, r38, r41, r35, r36));
        return;
    L137:
        return;
    L127:
        if (r25 != Composer.Companion.getEmpty()) goto L129;
    L121:
        if ((r3 & 384) == 256) goto L124;
        r17 = false;
        goto L124
    L115:
        r110 = false;
        goto L116
    L102:
        r11 = r26;
        goto L104
    L95:
        r3 = r3 & (-458753);
        r21 = StrokeCap.Companion.getButt-KaPHkGw();
        goto L96
    L75:
        if (r2.getDefaultsInvalid() == true) goto L84;
        r2.skipToGroupEnd();
        if ((r36 & 4) == 0) goto L81;
        r3 = r3 & (-897);
    L81:
        if ((r36 & 32) == 0) goto L83;
        r3 = r3 & (-458753);
        goto L83
    L132:
        r2.skipToGroupEnd();
        r21 = r9;
        goto L133
    L69:
        r0 = false;
        goto L71
    L61:
        if (r2.changed(r9) == false) goto L63;
        r16 = 131072;
        goto L64
    L65:
        r9 = r33;
        goto L66
    L49:
        if ((r35 & 24576) != 0) goto L55;
        r14 = r31;
        if (r2.changed(r14) == false) goto L53;
        int r112 = 16384;
    L54:
        r3 = r3 | r112;
        goto L57
    L53:
        r112 = 8192;
        goto L54
    L38:
        if ((r35 & 3072) != 0) goto L44;
        r8 = r30;
        if (r2.changed(r8) == false) goto L42;
        int r113 = 2048;
    L43:
        r3 = r3 | r113;
        goto L45
    L42:
        r113 = 1024;
        goto L43
    L29:
        if (r2.changed(r10) == false) goto L31;
        r6 = 256;
        goto L32
    L33:
        r10 = r28;
        goto L34
    L17:
        if ((r35 & 48) != 0) goto L23;
        r5 = r27;
        if (r2.changed(r5) == false) goto L21;
        int r42 = 32;
    L22:
        r3 = r3 | r42;
        goto L25
    L21:
        r42 = 16;
        goto L22
    L6:
        if ((r35 & 6) == 0) goto L8;
        r3 = r35;
        goto L13
    L8:
        if (r2.changed(r26) == false) goto L10;
        int r43 = 4;
    L11:
        r3 = r43 | r35;
        goto L13
    L10:
        r43 = 2;
        goto L11
    }

    private static final Unit CircularProgressIndicator_DUhRLBM$lambda$27$lambda$26(float r3, long r4, Stroke r6, long r7, DrawScope r9) {
        m2452drawCircularIndicatorBackgroundbw27NRU(r9, r4, r6);
        m2453drawDeterminateCircularIndicator42QJj7c(r9, 270.0f, r3 * 360.0f, r7, r6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CircularProgressIndicator-LxG7B9w, reason: not valid java name */
    public static final void m2444CircularProgressIndicatorLxG7B9w(Modifier r31, long r32, float r34, long r35, int r37, Composer r38, final int r39, final int r40) {
        Composer r15 = r38.startRestartGroup(-1119119072);
        ComposerKt.sourceInformation(r15, "C(CircularProgressIndicator)N(modifier,color:c#ui.graphics.Color,strokeWidth:c#ui.unit.Dp,backgroundColor:c#ui.graphics.Color,strokeCap:c#ui.graphics.StrokeCap)354@15229L7,356@15316L28,359@15482L352,373@15957L209,387@16443L247,382@16292L423,401@16909L256,396@16758L432,408@17264L538,408@17195L607:ProgressIndicator.kt#jmzs0o");
        int r1 = r40 & 1;
        if (r1 == 0) goto L6;
        int r4 = r39 | 6;
        Modifier r3 = r31;
    L14:
        if ((r39 & 48) != 0) goto L22;
        long r9 = r32;
        if ((r40 & 2) == 0) goto L18;
    L20:
        int r5 = 16;
    L21:
        r4 = r4 | r5;
    L23:
        int r6 = r40 & 4;
        if (r6 == 0) goto L27;
        r4 = r4 | 384;
    L33:
        float r11 = r34;
    L34:
        int r12 = r40 & 8;
        if (r12 == 0) goto L38;
        r4 = r4 | 3072;
    L46:
        if ((r39 & 24576) == 0) goto L48;
        int r7 = r37;
    L57:
        if ((r4 & 9363) == 9362) goto L59;
        boolean r2 = true;
    L61:
        if (r15.shouldExecute(r2, r4 & 1) == false) goto L127;
        r15.startDefaults();
        ComposerKt.sourceInformation(r15, "349@15020L6");
        if ((r39 & 1) != 0) goto L65;
    L76:
        if (r1 == 0) goto L78;
        Modifier r8 = (Modifier) Modifier.Companion;
    L80:
        if ((r40 & 2) == 0) goto L82;
        r4 = r4 & (-113);
        r9 = MaterialTheme.INSTANCE.getColors(r15, 6).m2277getPrimary0d7_KjU();
    L82:
        if (r6 == 0) goto L84;
        r11 = ProgressIndicatorDefaults.INSTANCE.m2437getStrokeWidthD9Ej5fM();
    L84:
        if (r12 == 0) goto L86;
        long r10 = Color.Companion.getTransparent-0d7_KjU();
    L88:
        if ((r40 & 16) == 0) goto L90;
        final long r20 = r10;
        int r25 = StrokeCap.Companion.getSquare-KaPHkGw();
        long r13 = r9;
        int r14 = r4 & (-57345);
    L75:
        final float r16 = r11;
        r15.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L94;
        ComposerKt.traceEventStart(-1119119072, r14, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:353)");
    L94:
        CompositionLocal r0 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r15, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r17 = r15.consume(r0);
        ComposerKt.sourceInformationMarkerEnd(r15);
        final Stroke r22 = new Stroke(((Density) r17).toPx-0680j_4(r16), 0.0f, r25, 0, null, 26, null);
        int r18 = r25;
        InfiniteTransition r19 = InfiniteTransitionKt.rememberInfiniteTransition(null, r15, 0, 1);
        Modifier r30 = r8;
        final State r110 = InfiniteTransitionKt.animateValue(r19, 0, 5, VectorConvertersKt.getVectorConverter(IntCompanionObject.INSTANCE), AnimationSpecKt.m241infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(6660, 0, EasingKt.getLinearEasing(), 2, null), null, 0, 6, null), null, r15, (InfiniteTransition.$stable | 432) | (InfiniteRepeatableSpec.$stable << 12), 16);
        final State<Float> r21 = InfiniteTransitionKt.animateFloat(r19, 0.0f, BaseRotationAngle, AnimationSpecKt.m241infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(RotationDuration, 0, EasingKt.getLinearEasing(), 2, null), null, 0, 6, null), null, r15, (InfiniteTransition.$stable | 432) | (InfiniteRepeatableSpec.$stable << 9), 8);
        ComposerKt.sourceInformationMarkerStart(r15, -1731554857, "CC(remember):ProgressIndicator.kt#9igjgp");
        Object r111 = r15.rememberedValue();
        if (r111 != Composer.Companion.getEmpty()) goto L97;
        r111 = new ProgressIndicatorKt$$ExternalSyntheticLambda13();
        r15.updateRememberedValue(r111);
    L97:
        ComposerKt.sourceInformationMarkerEnd(r15);
        final State<Float> r23 = InfiniteTransitionKt.animateFloat(r19, 0.0f, JumpRotationAngle, AnimationSpecKt.m241infiniteRepeatable9IiC70o$default(AnimationSpecKt.keyframes((Function1) r111), null, 0, 6, null), null, r15, (InfiniteTransition.$stable | 432) | (InfiniteRepeatableSpec.$stable << 9), 8);
        ComposerKt.sourceInformationMarkerStart(r15, -1731539936, "CC(remember):ProgressIndicator.kt#9igjgp");
        Object r112 = r15.rememberedValue();
        if (r112 != Composer.Companion.getEmpty()) goto L100;
        r112 = new ProgressIndicatorKt$$ExternalSyntheticLambda14();
        r15.updateRememberedValue(r112);
    L100:
        ComposerKt.sourceInformationMarkerEnd(r15);
        final State<Float> r113 = InfiniteTransitionKt.animateFloat(r19, 0.0f, JumpRotationAngle, AnimationSpecKt.m241infiniteRepeatable9IiC70o$default(AnimationSpecKt.keyframes((Function1) r112), null, 0, 6, null), null, r15, (InfiniteTransition.$stable | 432) | (InfiniteRepeatableSpec.$stable << 9), 8);
        Modifier r114 = SizeKt.m1083size3ABfNKs(ProgressSemanticsKt.progressSemantics(r30), CircularIndicatorDiameter);
        ComposerKt.sourceInformationMarkerStart(r15, -1731528294, "CC(remember):ProgressIndicator.kt#9igjgp");
        if ((r14 & 7168) != 2048) goto L103;
        boolean r115 = true;
    L104:
        boolean r24 = ((((r15.changedInstance(r22) | r115) | r15.changed(r110)) | r15.changed(r23)) | r15.changed(r113)) | r15.changed(r21);
        if ((r14 & 896) != 256) goto L107;
        boolean r116 = true;
    L108:
        boolean r26 = r24 | r116;
        if (((r14 & 112) ^ 48) <= 32) goto L113;
        if (r15.changed(r13) == false) goto L113;
    L114:
        boolean r117 = true;
    L116:
        boolean r27 = r26 | r117;
        Object r28 = r15.rememberedValue();
        if (r27 == false) goto L119;
    L122:
        final long r29 = r13;
        r28 = new ProgressIndicatorKt$$ExternalSyntheticLambda15(r20, r22, r16, r29, r110, r23, r113, r21);
        r15.updateRememberedValue(r28);
    L123:
        ComposerKt.sourceInformationMarkerEnd(r15);
        CanvasKt.Canvas(r114, (Function1) r28, r15, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L126;
        ComposerKt.traceEventEnd();
    L126:
        final int r33 = r18;
        final long r36 = r20;
        final float r41 = r16;
        final long r42 = r29;
        final Modifier r43 = r30;
    L128:
        ScopeUpdateScope r118 = r15.endRestartGroup();
        if (r118 == null) goto L132;
        r118.updateScope(new ProgressIndicatorKt$$ExternalSyntheticLambda16(r43, r42, r41, r36, r33, r39, r40));
        return;
    L132:
        return;
    L119:
        if (r28 == Composer.Companion.getEmpty()) goto L122;
        r29 = r13;
    L113:
        if ((r14 & 48) == 32) goto L114;
        r117 = false;
        goto L116
    L107:
        r116 = false;
        goto L108
    L103:
        r115 = false;
        goto L104
    L90:
        r20 = r10;
    L74:
        r14 = r4;
        r25 = r7;
        r13 = r9;
        goto L75
    L86:
        r10 = r35;
        goto L88
    L78:
        r8 = r3;
        goto L80
    L65:
        if (r15.getDefaultsInvalid() == true) goto L76;
        r15.skipToGroupEnd();
        if ((r40 & 2) == 0) goto L71;
        r4 = r4 & (-113);
    L71:
        if ((r40 & 16) == 0) goto L73;
        r4 = r4 & (-57345);
    L73:
        r20 = r35;
        r8 = r3;
        goto L74
    L127:
        r15.skipToGroupEnd();
        r43 = r3;
        r33 = r7;
        r42 = r9;
        r41 = r11;
        r36 = r35;
        goto L128
    L59:
        r2 = false;
        goto L61
    L48:
        if ((r40 & 16) != 0) goto L52;
        r7 = r37;
        if (r15.changed(r7) == false) goto L53;
        int r119 = 16384;
    L54:
        r4 = r4 | r119;
    L53:
        r119 = 8192;
        goto L54
    L52:
        r7 = r37;
        goto L53
    L38:
        if ((r39 & 3072) != 0) goto L46;
        if (r15.changed(r35) == false) goto L42;
        int r120 = 2048;
    L43:
        r4 = r4 | r120;
        goto L46
    L42:
        r120 = 1024;
        goto L43
    L27:
        if ((r39 & 384) != 0) goto L33;
        r11 = r34;
        if (r15.changed(r11) == false) goto L31;
        int r121 = 256;
    L32:
        r4 = r4 | r121;
        goto L34
    L31:
        r121 = 128;
        goto L32
    L18:
        if (r15.changed(r9) == false) goto L20;
        r5 = 32;
        goto L21
    L22:
        r9 = r32;
        goto L23
    L6:
        if ((r39 & 6) != 0) goto L12;
        r3 = r31;
        if (r15.changed(r3) == false) goto L10;
        int r44 = 4;
    L11:
        r4 = r44 | r39;
        goto L14
    L10:
        r44 = 2;
        goto L11
    L12:
        r3 = r31;
        r4 = r39;
        goto L14
    }

    private static final Unit CircularProgressIndicator_LxG7B9w$lambda$33$lambda$32(KeyframesSpec.KeyframesSpecConfig r2) {
        r2.setDurationMillis(RotationDuration);
        r2.using(r2.at(Float.valueOf(0.0f), 0), CircularEasing);
        r2.at(Float.valueOf(JumpRotationAngle), 666);
        return Unit.INSTANCE;
    }

    private static final Unit CircularProgressIndicator_LxG7B9w$lambda$36$lambda$35(KeyframesSpec.KeyframesSpecConfig r2) {
        r2.setDurationMillis(RotationDuration);
        r2.using(r2.at(Float.valueOf(0.0f), 666), CircularEasing);
        r2.at(Float.valueOf(JumpRotationAngle), r2.getDurationMillis());
        return Unit.INSTANCE;
    }

    private static final Unit CircularProgressIndicator_LxG7B9w$lambda$39$lambda$38(long r2, Stroke r4, float r5, long r6, State r8, State r9, State r10, State r11, DrawScope r12) {
        m2452drawCircularIndicatorBackgroundbw27NRU(r12, r2, r4);
        float r3 = (CircularProgressIndicator_LxG7B9w$lambda$30(r8) * RotationAngleOffset) % 360.0f;
        m2454drawIndeterminateCircularIndicatorhrjfTZI(r12, CircularProgressIndicator_LxG7B9w$lambda$37(r10) + ((r3 + StartAngleOffset) + CircularProgressIndicator_LxG7B9w$lambda$31(r11)), r5, Math.abs(CircularProgressIndicator_LxG7B9w$lambda$34(r9) - CircularProgressIndicator_LxG7B9w$lambda$37(r10)), r6, r4);
        return Unit.INSTANCE;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* JADX INFO: renamed from: CircularProgressIndicator-MBs18nI, reason: not valid java name */
    public static final /* synthetic */ void m2445CircularProgressIndicatorMBs18nI(final float r18, Modifier r19, long r20, float r22, Composer r23, final int r24, final int r25) {
        Composer r15 = r23.startRestartGroup(-409649739);
        ComposerKt.sourceInformation(r15, "C(CircularProgressIndicator)N(progress,modifier,color:c#ui.graphics.Color,strokeWidth:c#ui.unit.Dp)430@18107L185:ProgressIndicator.kt#jmzs0o");
        if ((r25 & 1) == 0) goto L6;
        int r2 = r24 | 6;
        float r1 = r18;
    L13:
        int r3 = r25 & 2;
        if (r3 == 0) goto L17;
        r2 = r2 | 48;
    L23:
        Modifier r4 = r19;
    L25:
        if ((r24 & 384) != 0) goto L33;
        long r7 = r20;
        if ((r25 & 4) == 0) goto L29;
    L31:
        int r5 = 128;
    L32:
        r2 = r2 | r5;
    L34:
        int r6 = r25 & 8;
        if (r6 == 0) goto L38;
        r2 = r2 | 3072;
    L44:
        float r9 = r22;
    L46:
        if ((r2 & 1171) == 1170) goto L48;
        boolean r10 = true;
    L50:
        if (r15.shouldExecute(r10, r2 & 1) == false) goto L77;
        r15.startDefaults();
        ComposerKt.sourceInformation(r15, "427@18022L6");
        if ((r24 & 1) != 0) goto L54;
    L60:
        if (r3 == 0) goto L62;
        Modifier r8 = (Modifier) Modifier.Companion;
    L64:
        if ((r25 & 4) == 0) goto L66;
        r7 = MaterialTheme.INSTANCE.getColors(r15, 6).m2277getPrimary0d7_KjU();
        r2 = r2 & (-897);
    L66:
        if (r6 == 0) goto L68;
        float r11 = ProgressIndicatorDefaults.INSTANCE.m2437getStrokeWidthD9Ej5fM();
    L69:
        long r12 = r7;
        Modifier r13 = r8;
    L70:
        r15.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L73;
        ComposerKt.traceEventStart(-409649739, r2, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:430)");
    L73:
        float r14 = r1;
        m2443CircularProgressIndicatorDUhRLBM(r14, r13, r12, r11, Color.Companion.getTransparent-0d7_KjU(), StrokeCap.Companion.getButt-KaPHkGw(), r15, ((((r2 & 14) | 24576) | (r2 & 112)) | (r2 & 896)) | (r2 & 7168), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L76;
        ComposerKt.traceEventEnd();
    L76:
        final Modifier r16 = r13;
        final long r17 = r12;
        final float r21 = r11;
    L78:
        ScopeUpdateScope r26 = r15.endRestartGroup();
        if (r26 == null) goto L82;
        r26.updateScope(new ProgressIndicatorKt$$ExternalSyntheticLambda9(r18, r16, r17, r21, r24, r25));
        return;
    L82:
        return;
    L68:
        r11 = r9;
        goto L69
    L62:
        r8 = r4;
        goto L64
    L54:
        if (r15.getDefaultsInvalid() == true) goto L60;
        r15.skipToGroupEnd();
        if ((r25 & 4) == 0) goto L59;
        r2 = r2 & (-897);
    L59:
        r11 = r9;
        r12 = r7;
        r13 = r4;
        goto L70
    L77:
        r15.skipToGroupEnd();
        r16 = r4;
        r17 = r7;
        r21 = r9;
        goto L78
    L48:
        r10 = false;
        goto L50
    L38:
        if ((r24 & 3072) != 0) goto L44;
        r9 = r22;
        if (r15.changed(r9) == false) goto L42;
        int r110 = 2048;
    L43:
        r2 = r2 | r110;
        goto L46
    L42:
        r110 = 1024;
        goto L43
    L29:
        if (r15.changed(r7) == false) goto L31;
        r5 = 256;
        goto L32
    L33:
        r7 = r20;
        goto L34
    L17:
        if ((r24 & 48) != 0) goto L23;
        r4 = r19;
        if (r15.changed(r4) == false) goto L21;
        int r27 = 32;
    L22:
        r2 = r2 | r27;
        goto L25
    L21:
        r27 = 16;
        goto L22
    L6:
        if ((r24 & 6) != 0) goto L12;
        r1 = r18;
        if (r15.changed(r1) == false) goto L10;
        int r28 = 4;
    L11:
        r2 = r28 | r24;
        goto L13
    L10:
        r28 = 2;
        goto L11
    L12:
        r1 = r18;
        r2 = r24;
        goto L13
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* JADX INFO: renamed from: CircularProgressIndicator-aM-cp0Q, reason: not valid java name */
    public static final /* synthetic */ void m2446CircularProgressIndicatoraMcp0Q(Modifier r16, long r17, float r19, Composer r20, final int r21, final int r22) {
        Composer r13 = r20.startRestartGroup(-392089979);
        ComposerKt.sourceInformation(r13, "C(CircularProgressIndicator)N(modifier,color:c#ui.graphics.Color,strokeWidth:c#ui.unit.Dp)446@18574L169:ProgressIndicator.kt#jmzs0o");
        int r1 = r22 & 1;
        if (r1 == 0) goto L6;
        int r3 = r21 | 6;
        Modifier r2 = r16;
    L14:
        if ((r21 & 48) != 0) goto L22;
        long r6 = r17;
        if ((r22 & 2) == 0) goto L18;
    L20:
        int r4 = 16;
    L21:
        r3 = r3 | r4;
    L23:
        int r5 = r22 & 4;
        if (r5 == 0) goto L27;
        r3 = r3 | 384;
    L33:
        float r8 = r19;
    L35:
        if ((r3 & 147) == 146) goto L37;
        boolean r9 = true;
    L39:
        if (r13.shouldExecute(r9, r3 & 1) == false) goto L66;
        r13.startDefaults();
        ComposerKt.sourceInformation(r13, "443@18489L6");
        if ((r21 & 1) != 0) goto L43;
    L49:
        if (r1 == 0) goto L51;
        Modifier r7 = (Modifier) Modifier.Companion;
    L53:
        if ((r22 & 2) == 0) goto L55;
        r6 = MaterialTheme.INSTANCE.getColors(r13, 6).m2277getPrimary0d7_KjU();
        r3 = r3 & (-113);
    L55:
        if (r5 == 0) goto L57;
        float r10 = ProgressIndicatorDefaults.INSTANCE.m2437getStrokeWidthD9Ej5fM();
    L58:
        long r11 = r6;
        Modifier r12 = r7;
    L59:
        r13.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L62;
        ComposerKt.traceEventStart(-392089979, r3, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:446)");
    L62:
        m2444CircularProgressIndicatorLxG7B9w(r12, r11, r10, Color.Companion.getTransparent-0d7_KjU(), StrokeCap.Companion.getSquare-KaPHkGw(), r13, (((r3 & 14) | 3072) | (r3 & 112)) | (r3 & 896), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L65;
        ComposerKt.traceEventEnd();
    L65:
        final Modifier r14 = r12;
        final long r15 = r11;
        final float r18 = r10;
    L67:
        ScopeUpdateScope r23 = r13.endRestartGroup();
        if (r23 == null) goto L71;
        r23.updateScope(new ProgressIndicatorKt$$ExternalSyntheticLambda1(r14, r15, r18, r21, r22));
        return;
    L71:
        return;
    L57:
        r10 = r8;
        goto L58
    L51:
        r7 = r2;
        goto L53
    L43:
        if (r13.getDefaultsInvalid() == true) goto L49;
        r13.skipToGroupEnd();
        if ((r22 & 2) == 0) goto L48;
        r3 = r3 & (-113);
    L48:
        r10 = r8;
        r11 = r6;
        r12 = r2;
        goto L59
    L66:
        r13.skipToGroupEnd();
        r14 = r2;
        r15 = r6;
        r18 = r8;
        goto L67
    L37:
        r9 = false;
        goto L39
    L27:
        if ((r21 & 384) != 0) goto L33;
        r8 = r19;
        if (r13.changed(r8) == false) goto L31;
        int r24 = 256;
    L32:
        r3 = r3 | r24;
        goto L35
    L31:
        r24 = 128;
        goto L32
    L18:
        if (r13.changed(r6) == false) goto L20;
        r4 = 32;
        goto L21
    L22:
        r6 = r17;
        goto L23
    L6:
        if ((r21 & 6) != 0) goto L12;
        r2 = r16;
        if (r13.changed(r2) == false) goto L10;
        int r25 = 4;
    L11:
        r3 = r25 | r21;
        goto L14
    L10:
        r25 = 2;
        goto L11
    L12:
        r2 = r16;
        r3 = r21;
        goto L14
    }

    /* JADX INFO: renamed from: drawCircularIndicator-42QJj7c, reason: not valid java name */
    private static final void m2451drawCircularIndicator42QJj7c(DrawScope r25, float r26, float r27, long r28, Stroke r30) {
        float r1 = 2;
        float r0 = r30.getWidth() / r1;
        float r2 = Float.intBitsToFloat((int) (r25.getSize-NH-jbRc() >> 32)) - (r1 * r0);
        long r5 = Float.floatToRawIntBits(r0);
        DrawScope.drawArc-yD3GUKo$default(r25, r28, r26, r27, false, Offset.constructor-impl((((long) Float.floatToRawIntBits(r0)) & 4294967295L) | (r5 << 32)), Size.constructor-impl((Float.floatToRawIntBits(r2) << 32) | (((long) Float.floatToRawIntBits(r2)) & 4294967295L)), 0.0f, (DrawStyle) r30, null, 0, 832, null);
    }

    /* JADX INFO: renamed from: drawCircularIndicatorBackground-bw27NRU, reason: not valid java name */
    private static final void m2452drawCircularIndicatorBackgroundbw27NRU(DrawScope r6, long r7, Stroke r9) {
        m2451drawCircularIndicator42QJj7c(r6, 0.0f, 360.0f, r7, r9);
    }

    /* JADX INFO: renamed from: drawDeterminateCircularIndicator-42QJj7c, reason: not valid java name */
    private static final void m2453drawDeterminateCircularIndicator42QJj7c(DrawScope r0, float r1, float r2, long r3, Stroke r5) {
        m2451drawCircularIndicator42QJj7c(r0, r1, r2, r3, r5);
    }

    /* JADX INFO: renamed from: drawIndeterminateCircularIndicator-hrjfTZI, reason: not valid java name */
    private static final void m2454drawIndeterminateCircularIndicatorhrjfTZI(DrawScope r6, float r7, float r8, float r9, long r10, Stroke r12) {
        if (StrokeCap.equals-impl0(r12.getCap-KaPHkGw(), StrokeCap.Companion.getButt-KaPHkGw()) == false) goto L5;
        float r11 = 0.0f;
    L6:
        m2451drawCircularIndicator42QJj7c(r6, r7 + r11, Math.max(r9, 0.1f), r10, r12);
        return;
    L5:
        r11 = ((r8 / Dp.constructor-impl(CircularIndicatorDiameter / 2)) * 57.29578f) / 2.0f;
        goto L6
    }

    static {
        LinearIndicatorHeight = ProgressIndicatorDefaults.INSTANCE.m2437getStrokeWidthD9Ej5fM();
        LinearIndicatorWidth = Dp.constructor-impl(240);
        CircularIndicatorDiameter = Dp.constructor-impl(40);
        FirstLineHeadEasing = new CubicBezierEasing(0.2f, 0.0f, 0.8f, 1.0f);
        FirstLineTailEasing = new CubicBezierEasing(0.4f, 0.0f, 1.0f, 1.0f);
        SecondLineHeadEasing = new CubicBezierEasing(0.0f, 0.0f, 0.65f, 1.0f);
        SecondLineTailEasing = new CubicBezierEasing(0.1f, 0.0f, 0.45f, 1.0f);
        CircularEasing = new CubicBezierEasing(0.4f, 0.0f, 0.2f, 1.0f);
    }

    public static final Modifier increaseSemanticsBounds(Modifier r4) {
        final float r0 = Dp.constructor-impl(10);
        return PaddingKt.m1026paddingVpY3zN4$default(SemanticsModifierKt.semantics(LayoutModifierKt.layout(r4, new ProgressIndicatorKt$$ExternalSyntheticLambda17(r0)), true, new ProgressIndicatorKt$$ExternalSyntheticLambda18()), 0.0f, r0, 1, null);
    }

    private static final float LinearProgressIndicator_2cYBFYY$lambda$9(State<Float> r0) {
        return ((Number) r0.getValue()).floatValue();
    }

    private static final float LinearProgressIndicator_2cYBFYY$lambda$12(State<Float> r0) {
        return ((Number) r0.getValue()).floatValue();
    }

    private static final float LinearProgressIndicator_2cYBFYY$lambda$15(State<Float> r0) {
        return ((Number) r0.getValue()).floatValue();
    }

    private static final float LinearProgressIndicator_2cYBFYY$lambda$18(State<Float> r0) {
        return ((Number) r0.getValue()).floatValue();
    }

    private static final int CircularProgressIndicator_LxG7B9w$lambda$30(State<Integer> r0) {
        return ((Number) r0.getValue()).intValue();
    }

    private static final float CircularProgressIndicator_LxG7B9w$lambda$31(State<Float> r0) {
        return ((Number) r0.getValue()).floatValue();
    }

    private static final float CircularProgressIndicator_LxG7B9w$lambda$34(State<Float> r0) {
        return ((Number) r0.getValue()).floatValue();
    }

    private static final float CircularProgressIndicator_LxG7B9w$lambda$37(State<Float> r0) {
        return ((Number) r0.getValue()).floatValue();
    }
}
