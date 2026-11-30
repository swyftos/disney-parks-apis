package androidx.compose.material.pullrefresh;

import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.ColorsKt;
import androidx.compose.material.ElevationOverlay;
import androidx.compose.material.ElevationOverlayKt;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Fields;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathFillType;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PullRefreshIndicator.kt */
/* JADX INFO: loaded from: aulani-dex\classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aG\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002\u001a;\u0010\u0016\u001a\u00020\u0001*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\"\u000e\u0010 \u001a\u00020!X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\"\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0004\n\u0002\u0010%\"\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010(\u001a\u00020$X\u0082\u0004¢\u0006\u0004\n\u0002\u0010%\"\u0010\u0010)\u001a\u00020$X\u0082\u0004¢\u0006\u0004\n\u0002\u0010%\"\u0010\u0010*\u001a\u00020$X\u0082\u0004¢\u0006\u0004\n\u0002\u0010%\"\u0010\u0010+\u001a\u00020$X\u0082\u0004¢\u0006\u0004\n\u0002\u0010%\"\u0010\u0010,\u001a\u00020$X\u0082\u0004¢\u0006\u0004\n\u0002\u0010%\"\u000e\u0010-\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010.\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001500X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061²\u0006\n\u00102\u001a\u00020\u0003X\u008a\u0084\u0002²\u0006\n\u00103\u001a\u00020\u0015X\u008a\u0084\u0002"}, d2 = {"PullRefreshIndicator", "", "refreshing", "", "state", "Landroidx/compose/material/pullrefresh/PullRefreshState;", "modifier", "Landroidx/compose/ui/Modifier;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "scale", "PullRefreshIndicator-jB83MbM", "(ZLandroidx/compose/material/pullrefresh/PullRefreshState;Landroidx/compose/ui/Modifier;JJZLandroidx/compose/runtime/Composer;II)V", "CircularArrowIndicator", TypedValues.Custom.S_COLOR, "CircularArrowIndicator-iJQMabo", "(Landroidx/compose/material/pullrefresh/PullRefreshState;JLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "ArrowValues", "Landroidx/compose/material/pullrefresh/ArrowValues;", "progress", "", "drawArrow", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "arrow", "Landroidx/compose/ui/graphics/Path;", "bounds", "Landroidx/compose/ui/geometry/Rect;", "alpha", "values", "drawArrow-Bx497Mc", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/geometry/Rect;JFLandroidx/compose/material/pullrefresh/ArrowValues;)V", "CrossfadeDurationMs", "", "MaxProgressArc", "IndicatorSize", "Landroidx/compose/ui/unit/Dp;", "F", "SpinnerShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "ArcRadius", "StrokeWidth", "ArrowWidth", "ArrowHeight", "Elevation", "MinAlpha", "MaxAlpha", "AlphaTween", "Landroidx/compose/animation/core/TweenSpec;", "material", "showElevation", "targetAlpha"}, k = 2, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class PullRefreshIndicatorKt {
    private static final int CrossfadeDurationMs = 100;
    private static final float MaxAlpha = 1.0f;
    private static final float MaxProgressArc = 0.8f;
    private static final float MinAlpha = 0.3f;
    private static final float IndicatorSize = Dp.m6317constructorimpl(40);
    private static final RoundedCornerShape SpinnerShape = RoundedCornerShapeKt.getCircleShape();
    private static final float ArcRadius = Dp.m6317constructorimpl((float) 7.5d);
    private static final float StrokeWidth = Dp.m6317constructorimpl((float) 2.5d);
    private static final float ArrowWidth = Dp.m6317constructorimpl(10);
    private static final float ArrowHeight = Dp.m6317constructorimpl(5);
    private static final float Elevation = Dp.m6317constructorimpl(6);
    private static final TweenSpec<Float> AlphaTween = AnimationSpecKt.tween$default(ProgressIndicatorKt.CircularAnimationAdditionalRotationDuration, 0, EasingKt.getLinearEasing(), 2, (Object) null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CircularArrowIndicator_iJQMabo$lambda$15(PullRefreshState pullRefreshState, long j, Modifier modifier, int i, Composer composer, int i2) {
        m12CircularArrowIndicatoriJQMabo(pullRefreshState, j, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PullRefreshIndicator_jB83MbM$lambda$4(boolean z, PullRefreshState pullRefreshState, Modifier modifier, long j, long j2, boolean z2, int i, int i2, Composer composer, int i3) {
        m13PullRefreshIndicatorjB83MbM(z, pullRefreshState, modifier, j, j2, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013f  */
    /* JADX WARN: Code duplicated, block: B:101:0x0141  */
    /* JADX WARN: Code duplicated, block: B:104:0x014d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0155  */
    /* JADX WARN: Code duplicated, block: B:109:0x017f  */
    /* JADX WARN: Code duplicated, block: B:110:0x018c  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:113:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:116:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:117:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:120:0x0231  */
    /* JADX WARN: Code duplicated, block: B:123:0x023d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0241  */
    /* JADX WARN: Code duplicated, block: B:127:0x0266  */
    /* JADX WARN: Code duplicated, block: B:129:0x0274  */
    /* JADX WARN: Code duplicated, block: B:132:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:134:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:137:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ea A[PHI: r3 r6 r7 r10
  0x00ea: PHI (r3v28 int) = (r3v22 int), (r3v30 int), (r3v31 int) binds: [B:93:0x0118, B:82:0x00e6, B:83:0x00e8] A[DONT_GENERATE, DONT_INLINE]
  0x00ea: PHI (r6v9 androidx.compose.ui.Modifier) = (r6v5 androidx.compose.ui.Modifier), (r6v2 androidx.compose.ui.Modifier), (r6v2 androidx.compose.ui.Modifier) binds: [B:93:0x0118, B:82:0x00e6, B:83:0x00e8] A[DONT_GENERATE, DONT_INLINE]
  0x00ea: PHI (r7v28 long) = (r7v7 long), (r7v6 long), (r7v6 long) binds: [B:93:0x0118, B:82:0x00e6, B:83:0x00e8] A[DONT_GENERATE, DONT_INLINE]
  0x00ea: PHI (r10v16 long) = (r10v4 long), (r10v2 long), (r10v2 long) binds: [B:93:0x0118, B:82:0x00e6, B:83:0x00e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:92:0x010d  */
    /* JADX WARN: Code duplicated, block: B:94:0x011a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0129  */
    /* JADX INFO: renamed from: PullRefreshIndicator-jB83MbM, reason: not valid java name */
    public static final void m13PullRefreshIndicatorjB83MbM(final boolean z, final PullRefreshState pullRefreshState, Modifier modifier, long j, long j2, boolean z2, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        long j3;
        long j4;
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        final Modifier modifier3;
        final long j5;
        final long j6;
        final boolean z5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i6;
        final long j7;
        boolean z6;
        int i7;
        boolean z7;
        boolean zChanged;
        Object objRememberedValue;
        State state;
        ElevationOverlay elevationOverlay;
        long j8;
        Color colorM3440boximpl;
        long jM3460unboximpl;
        float fM6317constructorimpl;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM2748constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        int i8;
        Composer composerStartRestartGroup = composer.startRestartGroup(308716636);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PullRefreshIndicator)N(refreshing,state,modifier,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,scale)83@3565L86,88@3936L7,92@4064L1050:PullRefreshIndicator.kt#t44y28");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(pullRefreshState) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    j3 = j;
                    int i10 = composerStartRestartGroup.changed(j3) ? Fields.CameraDistance : 1024;
                    i3 |= i10;
                } else {
                    j3 = j;
                }
                i3 |= i10;
            } else {
                j3 = j;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    j4 = j2;
                    if (composerStartRestartGroup.changed(j4)) {
                        i8 = Fields.Clip;
                    }
                    i3 |= i8;
                } else {
                    j4 = j2;
                }
                i8 = Fields.Shape;
                i3 |= i8;
            } else {
                j4 = j2;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    z3 = z2;
                    if (composerStartRestartGroup.changed(z3)) {
                        i5 = Fields.RenderEffect;
                    } else {
                        i5 = 65536;
                    }
                    i3 |= i5;
                }
                if ((74899 & i3) != 74898) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z4, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "78@3424L6,79@3466L32");
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i9 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            j3 = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getSurface-0d7_KjU();
                        }
                        if ((i2 & 16) != 0) {
                            long j9 = ColorsKt.contentColorFor-ek8zF_U(j3, composerStartRestartGroup, (i3 >> 9) & 14);
                            i3 &= -57345;
                            j4 = j9;
                        }
                        if (i4 != 0) {
                            long j10 = j4;
                            i6 = i3;
                            j7 = j10;
                            z6 = false;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(308716636, i6, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator (PullRefreshIndicator.kt:81)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 323960178, "CC(remember):PullRefreshIndicator.kt#9igjgp");
                        i7 = i6 & 14;
                        if (i7 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        zChanged = z7 | composerStartRestartGroup.changed(pullRefreshState);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return Boolean.valueOf(PullRefreshIndicatorKt.PullRefreshIndicator_jB83MbM$lambda$1$lambda$0(z, pullRefreshState));
                                }
                            });
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        state = (State) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ProvidableCompositionLocal localElevationOverlay = ElevationOverlayKt.getLocalElevationOverlay();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume = composerStartRestartGroup.consume(localElevationOverlay);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        elevationOverlay = (ElevationOverlay) objConsume;
                        if (elevationOverlay == null) {
                            composerStartRestartGroup.startReplaceGroup(1453247536);
                            composerStartRestartGroup.endReplaceGroup();
                            j8 = j3;
                            colorM3440boximpl = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(323973617);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "90@3986L53");
                            long j11 = j3;
                            long j12 = elevationOverlay.apply-7g2Lkgo(j11, Elevation, composerStartRestartGroup, ((i6 >> 9) & 14) | 48);
                            j8 = j11;
                            composerStartRestartGroup.endReplaceGroup();
                            colorM3440boximpl = Color.m3440boximpl(j12);
                        }
                        if (colorM3440boximpl != null) {
                            jM3460unboximpl = colorM3440boximpl.m3460unboximpl();
                        } else {
                            jM3460unboximpl = j8;
                        }
                        Modifier modifierPullRefreshIndicatorTransform = PullRefreshIndicatorTransformKt.pullRefreshIndicatorTransform(SizeKt.size-3ABfNKs(modifier2, IndicatorSize), pullRefreshState, z6);
                        if (PullRefreshIndicator_jB83MbM$lambda$2(state)) {
                            fM6317constructorimpl = Elevation;
                        } else {
                            fM6317constructorimpl = Dp.m6317constructorimpl(0);
                        }
                        float f = fM6317constructorimpl;
                        Shape shape = SpinnerShape;
                        Modifier modifier4 = BackgroundKt.background-bw27NRU(ShadowKt.m3047shadows4CzXII$default(modifierPullRefreshIndicatorTransform, f, shape, true, 0L, 0L, 24, null), jM3460unboximpl, shape);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
                        Updater.m2755setimpl(composerM2748constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM2748constructorimpl.getInserting() || !Intrinsics.areEqual(composerM2748constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                        BoxScope boxScope = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1424656180, "C103@4511L597,100@4379L729:PullRefreshIndicator.kt#t44y28");
                        CrossfadeKt.Crossfade(Boolean.valueOf(z), (Modifier) null, AnimationSpecKt.tween$default(100, 0, (Easing) null, 6, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(1853731063, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$1$1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(boolean z8, Composer composer2, int i11) {
                                int i12;
                                ComposerKt.sourceInformation(composer2, "CN(refreshing)104@4539L559:PullRefreshIndicator.kt#t44y28");
                                if ((i11 & 6) == 0) {
                                    i12 = i11 | (composer2.changed(z8) ? 4 : 2);
                                } else {
                                    i12 = i11;
                                }
                                if (!composer2.shouldExecute((i12 & 19) != 18, i12 & 1)) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1853731063, i12, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator.<anonymous>.<anonymous> (PullRefreshIndicator.kt:104)");
                                }
                                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, (Object) null);
                                Alignment center = Alignment.INSTANCE.getCenter();
                                long j13 = j7;
                                PullRefreshState pullRefreshState2 = pullRefreshState;
                                ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxSize$default);
                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor2);
                                } else {
                                    composer2.useNode();
                                }
                                Composer composerM2748constructorimpl2 = Updater.m2748constructorimpl(composer2);
                                Updater.m2755setimpl(composerM2748constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m2755setimpl(composerM2748constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM2748constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM2748constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM2748constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                    composerM2748constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                Updater.m2755setimpl(composerM2748constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer2, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composer2, -1916688881, "C:PullRefreshIndicator.kt#t44y28");
                                float fM6317constructorimpl2 = Dp.m6317constructorimpl(Dp.m6317constructorimpl(PullRefreshIndicatorKt.ArcRadius + PullRefreshIndicatorKt.StrokeWidth) * 2);
                                if (z8) {
                                    composer2.startReplaceGroup(-1916609863);
                                    ComposerKt.sourceInformation(composer2, "108@4741L208");
                                    androidx.compose.material.ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.INSTANCE, fM6317constructorimpl2), j13, PullRefreshIndicatorKt.StrokeWidth, 0L, 0, composer2, 390, 24);
                                    composer2.endReplaceGroup();
                                } else {
                                    composer2.startReplaceGroup(-1916362142);
                                    ComposerKt.sourceInformation(composer2, "114@4995L71");
                                    PullRefreshIndicatorKt.m12CircularArrowIndicatoriJQMabo(pullRefreshState2, j13, SizeKt.size-3ABfNKs(Modifier.INSTANCE, fM6317constructorimpl2), composer2, 384);
                                    composer2.endReplaceGroup();
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, i7 | 24960, 10);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        long j13 = j7;
                        modifier3 = modifier2;
                        j6 = j13;
                        z5 = z6;
                        j5 = j8;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                        }
                    }
                    long j14 = j4;
                    i6 = i3;
                    j7 = j14;
                    z6 = z3;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(308716636, i6, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator (PullRefreshIndicator.kt:81)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 323960178, "CC(remember):PullRefreshIndicator.kt#9igjgp");
                    i7 = i6 & 14;
                    if (i7 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zChanged = z7 | composerStartRestartGroup.changed(pullRefreshState);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return Boolean.valueOf(PullRefreshIndicatorKt.PullRefreshIndicator_jB83MbM$lambda$1$lambda$0(z, pullRefreshState));
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return Boolean.valueOf(PullRefreshIndicatorKt.PullRefreshIndicator_jB83MbM$lambda$1$lambda$0(z, pullRefreshState));
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    state = (State) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ProvidableCompositionLocal localElevationOverlay2 = ElevationOverlayKt.getLocalElevationOverlay();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localElevationOverlay2);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    elevationOverlay = (ElevationOverlay) objConsume2;
                    if (elevationOverlay == null) {
                        composerStartRestartGroup.startReplaceGroup(1453247536);
                        composerStartRestartGroup.endReplaceGroup();
                        j8 = j3;
                        colorM3440boximpl = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(323973617);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "90@3986L53");
                        long j15 = j3;
                        long j16 = elevationOverlay.apply-7g2Lkgo(j15, Elevation, composerStartRestartGroup, ((i6 >> 9) & 14) | 48);
                        j8 = j15;
                        composerStartRestartGroup.endReplaceGroup();
                        colorM3440boximpl = Color.m3440boximpl(j16);
                    }
                    if (colorM3440boximpl != null) {
                        jM3460unboximpl = colorM3440boximpl.m3460unboximpl();
                    } else {
                        jM3460unboximpl = j8;
                    }
                    Modifier modifierPullRefreshIndicatorTransform2 = PullRefreshIndicatorTransformKt.pullRefreshIndicatorTransform(SizeKt.size-3ABfNKs(modifier2, IndicatorSize), pullRefreshState, z6);
                    if (PullRefreshIndicator_jB83MbM$lambda$2(state)) {
                        fM6317constructorimpl = Elevation;
                    } else {
                        fM6317constructorimpl = Dp.m6317constructorimpl(0);
                    }
                    float f2 = fM6317constructorimpl;
                    Shape shape2 = SpinnerShape;
                    Modifier modifier5 = BackgroundKt.background-bw27NRU(ShadowKt.m3047shadows4CzXII$default(modifierPullRefreshIndicatorTransform2, f2, shape2, true, 0L, 0L, 24, null), jM3460unboximpl, shape2);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier5);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
                    Updater.m2755setimpl(composerM2748constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM2748constructorimpl.getInserting()) {
                        composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1424656180, "C103@4511L597,100@4379L729:PullRefreshIndicator.kt#t44y28");
                    CrossfadeKt.Crossfade(Boolean.valueOf(z), (Modifier) null, AnimationSpecKt.tween$default(100, 0, (Easing) null, 6, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(1853731063, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$1$1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(boolean z8, Composer composer2, int i11) {
                            int i12;
                            ComposerKt.sourceInformation(composer2, "CN(refreshing)104@4539L559:PullRefreshIndicator.kt#t44y28");
                            if ((i11 & 6) == 0) {
                                i12 = i11 | (composer2.changed(z8) ? 4 : 2);
                            } else {
                                i12 = i11;
                            }
                            if (!composer2.shouldExecute((i12 & 19) != 18, i12 & 1)) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1853731063, i12, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator.<anonymous>.<anonymous> (PullRefreshIndicator.kt:104)");
                            }
                            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, (Object) null);
                            Alignment center = Alignment.INSTANCE.getCenter();
                            long j17 = j7;
                            PullRefreshState pullRefreshState2 = pullRefreshState;
                            ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxSize$default);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor2);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM2748constructorimpl2 = Updater.m2748constructorimpl(composer2);
                            Updater.m2755setimpl(composerM2748constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m2755setimpl(composerM2748constructorimpl2, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM2748constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM2748constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM2748constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                composerM2748constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            Updater.m2755setimpl(composerM2748constructorimpl2, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer2, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                            BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, -1916688881, "C:PullRefreshIndicator.kt#t44y28");
                            float fM6317constructorimpl2 = Dp.m6317constructorimpl(Dp.m6317constructorimpl(PullRefreshIndicatorKt.ArcRadius + PullRefreshIndicatorKt.StrokeWidth) * 2);
                            if (z8) {
                                composer2.startReplaceGroup(-1916609863);
                                ComposerKt.sourceInformation(composer2, "108@4741L208");
                                androidx.compose.material.ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.INSTANCE, fM6317constructorimpl2), j17, PullRefreshIndicatorKt.StrokeWidth, 0L, 0, composer2, 390, 24);
                                composer2.endReplaceGroup();
                            } else {
                                composer2.startReplaceGroup(-1916362142);
                                ComposerKt.sourceInformation(composer2, "114@4995L71");
                                PullRefreshIndicatorKt.m12CircularArrowIndicatoriJQMabo(pullRefreshState2, j17, SizeKt.size-3ABfNKs(Modifier.INSTANCE, fM6317constructorimpl2), composer2, 384);
                                composer2.endReplaceGroup();
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, i7 | 24960, 10);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    long j17 = j7;
                    modifier3 = modifier2;
                    j6 = j17;
                    z5 = z6;
                    j5 = j8;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    j5 = j3;
                    j6 = j4;
                    z5 = z3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj, Object obj2) {
                            return PullRefreshIndicatorKt.PullRefreshIndicator_jB83MbM$lambda$4(z, pullRefreshState, modifier3, j5, j6, z5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            z3 = z2;
            if ((74899 & i3) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z4, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "78@3424L6,79@3466L32");
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        j3 = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getSurface-0d7_KjU();
                    }
                    if ((i2 & 16) != 0) {
                        long j18 = ColorsKt.contentColorFor-ek8zF_U(j3, composerStartRestartGroup, (i3 >> 9) & 14);
                        i3 &= -57345;
                        j4 = j18;
                    }
                    if (i4 != 0) {
                        long j19 = j4;
                        i6 = i3;
                        j7 = j19;
                        z6 = false;
                    } else {
                        long j110 = j4;
                        i6 = i3;
                        j7 = j110;
                        z6 = z3;
                    }
                } else {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        j3 = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getSurface-0d7_KjU();
                    }
                    if ((i2 & 16) != 0) {
                        long j111 = ColorsKt.contentColorFor-ek8zF_U(j3, composerStartRestartGroup, (i3 >> 9) & 14);
                        i3 &= -57345;
                        j4 = j111;
                    }
                    if (i4 != 0) {
                        long j112 = j4;
                        i6 = i3;
                        j7 = j112;
                        z6 = false;
                    } else {
                        long j113 = j4;
                        i6 = i3;
                        j7 = j113;
                        z6 = z3;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(308716636, i6, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator (PullRefreshIndicator.kt:81)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 323960178, "CC(remember):PullRefreshIndicator.kt#9igjgp");
                i7 = i6 & 14;
                if (i7 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zChanged = z7 | composerStartRestartGroup.changed(pullRefreshState);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return Boolean.valueOf(PullRefreshIndicatorKt.PullRefreshIndicator_jB83MbM$lambda$1$lambda$0(z, pullRefreshState));
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return Boolean.valueOf(PullRefreshIndicatorKt.PullRefreshIndicator_jB83MbM$lambda$1$lambda$0(z, pullRefreshState));
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                state = (State) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ProvidableCompositionLocal localElevationOverlay3 = ElevationOverlayKt.getLocalElevationOverlay();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localElevationOverlay3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                elevationOverlay = (ElevationOverlay) objConsume3;
                if (elevationOverlay == null) {
                    composerStartRestartGroup.startReplaceGroup(1453247536);
                    composerStartRestartGroup.endReplaceGroup();
                    j8 = j3;
                    colorM3440boximpl = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(323973617);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "90@3986L53");
                    long j114 = j3;
                    long j115 = elevationOverlay.apply-7g2Lkgo(j114, Elevation, composerStartRestartGroup, ((i6 >> 9) & 14) | 48);
                    j8 = j114;
                    composerStartRestartGroup.endReplaceGroup();
                    colorM3440boximpl = Color.m3440boximpl(j115);
                }
                if (colorM3440boximpl != null) {
                    jM3460unboximpl = colorM3440boximpl.m3460unboximpl();
                } else {
                    jM3460unboximpl = j8;
                }
                Modifier modifierPullRefreshIndicatorTransform3 = PullRefreshIndicatorTransformKt.pullRefreshIndicatorTransform(SizeKt.size-3ABfNKs(modifier2, IndicatorSize), pullRefreshState, z6);
                if (PullRefreshIndicator_jB83MbM$lambda$2(state)) {
                    fM6317constructorimpl = Elevation;
                } else {
                    fM6317constructorimpl = Dp.m6317constructorimpl(0);
                }
                float f3 = fM6317constructorimpl;
                Shape shape3 = SpinnerShape;
                Modifier modifier6 = BackgroundKt.background-bw27NRU(ShadowKt.m3047shadows4CzXII$default(modifierPullRefreshIndicatorTransform3, f3, shape3, true, 0L, 0L, 24, null), jM3460unboximpl, shape3);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier6);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
                Updater.m2755setimpl(composerM2748constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM2748constructorimpl.getInserting()) {
                    composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1424656180, "C103@4511L597,100@4379L729:PullRefreshIndicator.kt#t44y28");
                CrossfadeKt.Crossfade(Boolean.valueOf(z), (Modifier) null, AnimationSpecKt.tween$default(100, 0, (Easing) null, 6, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(1853731063, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$1$1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean z8, Composer composer2, int i11) {
                        int i12;
                        ComposerKt.sourceInformation(composer2, "CN(refreshing)104@4539L559:PullRefreshIndicator.kt#t44y28");
                        if ((i11 & 6) == 0) {
                            i12 = i11 | (composer2.changed(z8) ? 4 : 2);
                        } else {
                            i12 = i11;
                        }
                        if (!composer2.shouldExecute((i12 & 19) != 18, i12 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1853731063, i12, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator.<anonymous>.<anonymous> (PullRefreshIndicator.kt:104)");
                        }
                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, (Object) null);
                        Alignment center = Alignment.INSTANCE.getCenter();
                        long j116 = j7;
                        PullRefreshState pullRefreshState2 = pullRefreshState;
                        ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxSize$default);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor2);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM2748constructorimpl2 = Updater.m2748constructorimpl(composer2);
                        Updater.m2755setimpl(composerM2748constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m2755setimpl(composerM2748constructorimpl2, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM2748constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM2748constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            composerM2748constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM2748constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m2755setimpl(composerM2748constructorimpl2, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                        BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -1916688881, "C:PullRefreshIndicator.kt#t44y28");
                        float fM6317constructorimpl2 = Dp.m6317constructorimpl(Dp.m6317constructorimpl(PullRefreshIndicatorKt.ArcRadius + PullRefreshIndicatorKt.StrokeWidth) * 2);
                        if (z8) {
                            composer2.startReplaceGroup(-1916609863);
                            ComposerKt.sourceInformation(composer2, "108@4741L208");
                            androidx.compose.material.ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.INSTANCE, fM6317constructorimpl2), j116, PullRefreshIndicatorKt.StrokeWidth, 0L, 0, composer2, 390, 24);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(-1916362142);
                            ComposerKt.sourceInformation(composer2, "114@4995L71");
                            PullRefreshIndicatorKt.m12CircularArrowIndicatoriJQMabo(pullRefreshState2, j116, SizeKt.size-3ABfNKs(Modifier.INSTANCE, fM6317constructorimpl2), composer2, 384);
                            composer2.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, i7 | 24960, 10);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                long j116 = j7;
                modifier3 = modifier2;
                j6 = j116;
                z5 = z6;
                j5 = j8;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                j5 = j3;
                j6 = j4;
                z5 = z3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj, Object obj2) {
                        return PullRefreshIndicatorKt.PullRefreshIndicator_jB83MbM$lambda$4(z, pullRefreshState, modifier3, j5, j6, z5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                j3 = j;
                if (composerStartRestartGroup.changed(j3)) {
                }
                i3 |= i10;
            } else {
                j3 = j;
            }
            i3 |= i10;
        } else {
            j3 = j;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                j4 = j2;
                if (composerStartRestartGroup.changed(j4)) {
                    i8 = Fields.Clip;
                }
                i3 |= i8;
            } else {
                j4 = j2;
            }
            i8 = Fields.Shape;
            i3 |= i8;
        } else {
            j4 = j2;
        }
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                z3 = z2;
                if (composerStartRestartGroup.changed(z3)) {
                    i5 = Fields.RenderEffect;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            if ((74899 & i3) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z4, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "78@3424L6,79@3466L32");
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        j3 = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getSurface-0d7_KjU();
                    }
                    if ((i2 & 16) != 0) {
                        long j117 = ColorsKt.contentColorFor-ek8zF_U(j3, composerStartRestartGroup, (i3 >> 9) & 14);
                        i3 &= -57345;
                        j4 = j117;
                    }
                    if (i4 != 0) {
                        long j118 = j4;
                        i6 = i3;
                        j7 = j118;
                        z6 = false;
                    } else {
                        long j119 = j4;
                        i6 = i3;
                        j7 = j119;
                        z6 = z3;
                    }
                } else {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        j3 = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getSurface-0d7_KjU();
                    }
                    if ((i2 & 16) != 0) {
                        long j1110 = ColorsKt.contentColorFor-ek8zF_U(j3, composerStartRestartGroup, (i3 >> 9) & 14);
                        i3 &= -57345;
                        j4 = j1110;
                    }
                    if (i4 != 0) {
                        long j1111 = j4;
                        i6 = i3;
                        j7 = j1111;
                        z6 = false;
                    } else {
                        long j1112 = j4;
                        i6 = i3;
                        j7 = j1112;
                        z6 = z3;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(308716636, i6, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator (PullRefreshIndicator.kt:81)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 323960178, "CC(remember):PullRefreshIndicator.kt#9igjgp");
                i7 = i6 & 14;
                if (i7 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zChanged = z7 | composerStartRestartGroup.changed(pullRefreshState);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return Boolean.valueOf(PullRefreshIndicatorKt.PullRefreshIndicator_jB83MbM$lambda$1$lambda$0(z, pullRefreshState));
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return Boolean.valueOf(PullRefreshIndicatorKt.PullRefreshIndicator_jB83MbM$lambda$1$lambda$0(z, pullRefreshState));
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                state = (State) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ProvidableCompositionLocal localElevationOverlay4 = ElevationOverlayKt.getLocalElevationOverlay();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume4 = composerStartRestartGroup.consume(localElevationOverlay4);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                elevationOverlay = (ElevationOverlay) objConsume4;
                if (elevationOverlay == null) {
                    composerStartRestartGroup.startReplaceGroup(1453247536);
                    composerStartRestartGroup.endReplaceGroup();
                    j8 = j3;
                    colorM3440boximpl = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(323973617);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "90@3986L53");
                    long j1113 = j3;
                    long j1114 = elevationOverlay.apply-7g2Lkgo(j1113, Elevation, composerStartRestartGroup, ((i6 >> 9) & 14) | 48);
                    j8 = j1113;
                    composerStartRestartGroup.endReplaceGroup();
                    colorM3440boximpl = Color.m3440boximpl(j1114);
                }
                if (colorM3440boximpl != null) {
                    jM3460unboximpl = colorM3440boximpl.m3460unboximpl();
                } else {
                    jM3460unboximpl = j8;
                }
                Modifier modifierPullRefreshIndicatorTransform4 = PullRefreshIndicatorTransformKt.pullRefreshIndicatorTransform(SizeKt.size-3ABfNKs(modifier2, IndicatorSize), pullRefreshState, z6);
                if (PullRefreshIndicator_jB83MbM$lambda$2(state)) {
                    fM6317constructorimpl = Elevation;
                } else {
                    fM6317constructorimpl = Dp.m6317constructorimpl(0);
                }
                float f4 = fM6317constructorimpl;
                Shape shape4 = SpinnerShape;
                Modifier modifier7 = BackgroundKt.background-bw27NRU(ShadowKt.m3047shadows4CzXII$default(modifierPullRefreshIndicatorTransform4, f4, shape4, true, 0L, 0L, 24, null), jM3460unboximpl, shape4);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier7);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
                Updater.m2755setimpl(composerM2748constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM2748constructorimpl.getInserting()) {
                    composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1424656180, "C103@4511L597,100@4379L729:PullRefreshIndicator.kt#t44y28");
                CrossfadeKt.Crossfade(Boolean.valueOf(z), (Modifier) null, AnimationSpecKt.tween$default(100, 0, (Easing) null, 6, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(1853731063, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$1$1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean z8, Composer composer2, int i11) {
                        int i12;
                        ComposerKt.sourceInformation(composer2, "CN(refreshing)104@4539L559:PullRefreshIndicator.kt#t44y28");
                        if ((i11 & 6) == 0) {
                            i12 = i11 | (composer2.changed(z8) ? 4 : 2);
                        } else {
                            i12 = i11;
                        }
                        if (!composer2.shouldExecute((i12 & 19) != 18, i12 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1853731063, i12, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator.<anonymous>.<anonymous> (PullRefreshIndicator.kt:104)");
                        }
                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, (Object) null);
                        Alignment center = Alignment.INSTANCE.getCenter();
                        long j1115 = j7;
                        PullRefreshState pullRefreshState2 = pullRefreshState;
                        ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxSize$default);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor2);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM2748constructorimpl2 = Updater.m2748constructorimpl(composer2);
                        Updater.m2755setimpl(composerM2748constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m2755setimpl(composerM2748constructorimpl2, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM2748constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM2748constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            composerM2748constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composerM2748constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        Updater.m2755setimpl(composerM2748constructorimpl2, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                        BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -1916688881, "C:PullRefreshIndicator.kt#t44y28");
                        float fM6317constructorimpl2 = Dp.m6317constructorimpl(Dp.m6317constructorimpl(PullRefreshIndicatorKt.ArcRadius + PullRefreshIndicatorKt.StrokeWidth) * 2);
                        if (z8) {
                            composer2.startReplaceGroup(-1916609863);
                            ComposerKt.sourceInformation(composer2, "108@4741L208");
                            androidx.compose.material.ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.INSTANCE, fM6317constructorimpl2), j1115, PullRefreshIndicatorKt.StrokeWidth, 0L, 0, composer2, 390, 24);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(-1916362142);
                            ComposerKt.sourceInformation(composer2, "114@4995L71");
                            PullRefreshIndicatorKt.m12CircularArrowIndicatoriJQMabo(pullRefreshState2, j1115, SizeKt.size-3ABfNKs(Modifier.INSTANCE, fM6317constructorimpl2), composer2, 384);
                            composer2.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, i7 | 24960, 10);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                long j1115 = j7;
                modifier3 = modifier2;
                j6 = j1115;
                z5 = z6;
                j5 = j8;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                j5 = j3;
                j6 = j4;
                z5 = z3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj, Object obj2) {
                        return PullRefreshIndicatorKt.PullRefreshIndicator_jB83MbM$lambda$4(z, pullRefreshState, modifier3, j5, j6, z5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 196608;
        z3 = z2;
        if ((74899 & i3) != 74898) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z4, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "78@3424L6,79@3466L32");
            if ((i & 1) != 0) {
                if (i9 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    j3 = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getSurface-0d7_KjU();
                }
                if ((i2 & 16) != 0) {
                    long j1116 = ColorsKt.contentColorFor-ek8zF_U(j3, composerStartRestartGroup, (i3 >> 9) & 14);
                    i3 &= -57345;
                    j4 = j1116;
                }
                if (i4 != 0) {
                    long j1117 = j4;
                    i6 = i3;
                    j7 = j1117;
                    z6 = false;
                } else {
                    long j1118 = j4;
                    i6 = i3;
                    j7 = j1118;
                    z6 = z3;
                }
            } else {
                if (i9 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    j3 = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getSurface-0d7_KjU();
                }
                if ((i2 & 16) != 0) {
                    long j1119 = ColorsKt.contentColorFor-ek8zF_U(j3, composerStartRestartGroup, (i3 >> 9) & 14);
                    i3 &= -57345;
                    j4 = j1119;
                }
                if (i4 != 0) {
                    long j11110 = j4;
                    i6 = i3;
                    j7 = j11110;
                    z6 = false;
                } else {
                    long j11111 = j4;
                    i6 = i3;
                    j7 = j11111;
                    z6 = z3;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(308716636, i6, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator (PullRefreshIndicator.kt:81)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 323960178, "CC(remember):PullRefreshIndicator.kt#9igjgp");
            i7 = i6 & 14;
            if (i7 == 4) {
                z7 = true;
            } else {
                z7 = false;
            }
            zChanged = z7 | composerStartRestartGroup.changed(pullRefreshState);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return Boolean.valueOf(PullRefreshIndicatorKt.PullRefreshIndicator_jB83MbM$lambda$1$lambda$0(z, pullRefreshState));
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return Boolean.valueOf(PullRefreshIndicatorKt.PullRefreshIndicator_jB83MbM$lambda$1$lambda$0(z, pullRefreshState));
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            state = (State) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal localElevationOverlay5 = ElevationOverlayKt.getLocalElevationOverlay();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume5 = composerStartRestartGroup.consume(localElevationOverlay5);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            elevationOverlay = (ElevationOverlay) objConsume5;
            if (elevationOverlay == null) {
                composerStartRestartGroup.startReplaceGroup(1453247536);
                composerStartRestartGroup.endReplaceGroup();
                j8 = j3;
                colorM3440boximpl = null;
            } else {
                composerStartRestartGroup.startReplaceGroup(323973617);
                ComposerKt.sourceInformation(composerStartRestartGroup, "90@3986L53");
                long j11112 = j3;
                long j11113 = elevationOverlay.apply-7g2Lkgo(j11112, Elevation, composerStartRestartGroup, ((i6 >> 9) & 14) | 48);
                j8 = j11112;
                composerStartRestartGroup.endReplaceGroup();
                colorM3440boximpl = Color.m3440boximpl(j11113);
            }
            if (colorM3440boximpl != null) {
                jM3460unboximpl = colorM3440boximpl.m3460unboximpl();
            } else {
                jM3460unboximpl = j8;
            }
            Modifier modifierPullRefreshIndicatorTransform5 = PullRefreshIndicatorTransformKt.pullRefreshIndicatorTransform(SizeKt.size-3ABfNKs(modifier2, IndicatorSize), pullRefreshState, z6);
            if (PullRefreshIndicator_jB83MbM$lambda$2(state)) {
                fM6317constructorimpl = Elevation;
            } else {
                fM6317constructorimpl = Dp.m6317constructorimpl(0);
            }
            float f5 = fM6317constructorimpl;
            Shape shape5 = SpinnerShape;
            Modifier modifier8 = BackgroundKt.background-bw27NRU(ShadowKt.m3047shadows4CzXII$default(modifierPullRefreshIndicatorTransform5, f5, shape5, true, 0L, 0L, 24, null), jM3460unboximpl, shape5);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier8);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM2748constructorimpl = Updater.m2748constructorimpl(composerStartRestartGroup);
            Updater.m2755setimpl(composerM2748constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m2755setimpl(composerM2748constructorimpl, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM2748constructorimpl.getInserting()) {
                composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM2748constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM2748constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m2755setimpl(composerM2748constructorimpl, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
            BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1424656180, "C103@4511L597,100@4379L729:PullRefreshIndicator.kt#t44y28");
            CrossfadeKt.Crossfade(Boolean.valueOf(z), (Modifier) null, AnimationSpecKt.tween$default(100, 0, (Easing) null, 6, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(1853731063, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$PullRefreshIndicator$1$1
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke(((Boolean) obj).booleanValue(), (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z8, Composer composer2, int i11) {
                    int i12;
                    ComposerKt.sourceInformation(composer2, "CN(refreshing)104@4539L559:PullRefreshIndicator.kt#t44y28");
                    if ((i11 & 6) == 0) {
                        i12 = i11 | (composer2.changed(z8) ? 4 : 2);
                    } else {
                        i12 = i11;
                    }
                    if (!composer2.shouldExecute((i12 & 19) != 18, i12 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1853731063, i12, -1, "androidx.compose.material.pullrefresh.PullRefreshIndicator.<anonymous>.<anonymous> (PullRefreshIndicator.kt:104)");
                    }
                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, (Object) null);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    long j11114 = j7;
                    PullRefreshState pullRefreshState2 = pullRefreshState;
                    ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxSize$default);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor2);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM2748constructorimpl2 = Updater.m2748constructorimpl(composer2);
                    Updater.m2755setimpl(composerM2748constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m2755setimpl(composerM2748constructorimpl2, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM2748constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM2748constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM2748constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM2748constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m2755setimpl(composerM2748constructorimpl2, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1916688881, "C:PullRefreshIndicator.kt#t44y28");
                    float fM6317constructorimpl2 = Dp.m6317constructorimpl(Dp.m6317constructorimpl(PullRefreshIndicatorKt.ArcRadius + PullRefreshIndicatorKt.StrokeWidth) * 2);
                    if (z8) {
                        composer2.startReplaceGroup(-1916609863);
                        ComposerKt.sourceInformation(composer2, "108@4741L208");
                        androidx.compose.material.ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.INSTANCE, fM6317constructorimpl2), j11114, PullRefreshIndicatorKt.StrokeWidth, 0L, 0, composer2, 390, 24);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(-1916362142);
                        ComposerKt.sourceInformation(composer2, "114@4995L71");
                        PullRefreshIndicatorKt.m12CircularArrowIndicatoriJQMabo(pullRefreshState2, j11114, SizeKt.size-3ABfNKs(Modifier.INSTANCE, fM6317constructorimpl2), composer2, 384);
                        composer2.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, i7 | 24960, 10);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j11114 = j7;
            modifier3 = modifier2;
            j6 = j11114;
            z5 = z6;
            j5 = j8;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
            j5 = j3;
            j6 = j4;
            z5 = z3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return PullRefreshIndicatorKt.PullRefreshIndicator_jB83MbM$lambda$4(z, pullRefreshState, modifier3, j5, j6, z5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PullRefreshIndicator_jB83MbM$lambda$1$lambda$0(boolean z, PullRefreshState pullRefreshState) {
        return z || pullRefreshState.getPosition$material() > 0.5f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: CircularArrowIndicator-iJQMabo, reason: not valid java name */
    public static final void m12CircularArrowIndicatoriJQMabo(final PullRefreshState pullRefreshState, final long j, final Modifier modifier, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-486016981);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CircularArrowIndicator)N(state,color:c#ui.graphics.Color,modifier)125@5306L61,128@5400L87,130@5510L74,133@5649L2,133@5653L950,133@5623L980:PullRefreshIndicator.kt#t44y28");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(pullRefreshState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-486016981, i2, -1, "androidx.compose.material.pullrefresh.CircularArrowIndicator (PullRefreshIndicator.kt:124)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1089121320, "CC(remember):PullRefreshIndicator.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Object obj = objRememberedValue;
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Path Path = AndroidPath_androidKt.Path();
                Path.mo3341setFillTypeoQ8Xj4U(PathFillType.INSTANCE.m3744getEvenOddRgk1Os());
                composerStartRestartGroup.updateRememberedValue(Path);
                obj = Path;
            }
            final Path path = (Path) obj;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1089124354, "CC(remember):PullRefreshIndicator.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(pullRefreshState);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return Float.valueOf(PullRefreshIndicatorKt.CircularArrowIndicator_iJQMabo$lambda$8$lambda$7(pullRefreshState));
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final State stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(CircularArrowIndicator_iJQMabo$lambda$9((State) objRememberedValue2), AlphaTween, 0.0f, (String) null, (Function1) null, composerStartRestartGroup, 48, 28);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1089132237, "CC(remember):PullRefreshIndicator.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj2) {
                        return PullRefreshIndicatorKt.CircularArrowIndicator_iJQMabo$lambda$11$lambda$10((SemanticsPropertyReceiver) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifier, false, (Function1) objRememberedValue3, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1089133313, "CC(remember):PullRefreshIndicator.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(pullRefreshState) | composerStartRestartGroup.changed(stateAnimateFloatAsState) | ((i2 & 112) == 32) | composerStartRestartGroup.changedInstance(path);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                Function1 function1 = new Function1() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj2) {
                        return PullRefreshIndicatorKt.CircularArrowIndicator_iJQMabo$lambda$14$lambda$13(pullRefreshState, stateAnimateFloatAsState, j, path, (DrawScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function1);
                objRememberedValue4 = function1;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CanvasKt.Canvas(modifierSemantics$default, (Function1) objRememberedValue4, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material.pullrefresh.PullRefreshIndicatorKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj2, Object obj3) {
                    return PullRefreshIndicatorKt.CircularArrowIndicator_iJQMabo$lambda$15(pullRefreshState, j, modifier, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float CircularArrowIndicator_iJQMabo$lambda$8$lambda$7(PullRefreshState pullRefreshState) {
        if (pullRefreshState.getProgress() >= 1.0f) {
            return 1.0f;
        }
        return MinAlpha;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CircularArrowIndicator_iJQMabo$lambda$11$lambda$10(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CircularArrowIndicator_iJQMabo$lambda$14$lambda$13(PullRefreshState pullRefreshState, State state, long j, Path path, DrawScope drawScope) throws Throwable {
        DrawContext drawContext;
        long j2;
        ArrowValues ArrowValues = ArrowValues(pullRefreshState.getProgress());
        float fFloatValue = ((Number) state.getValue()).floatValue();
        float rotation = ArrowValues.getRotation();
        long jMo4028getCenterF1C5BW0 = drawScope.mo4028getCenterF1C5BW0();
        DrawContext drawContext2 = drawScope.getDrawContext();
        long jMo3950getSizeNHjbRc = drawContext2.mo3950getSizeNHjbRc();
        drawContext2.getCanvas().save();
        try {
            drawContext2.getTransform().mo3956rotateUv8p0NA(rotation, jMo4028getCenterF1C5BW0);
            float f = drawScope.mo4852toPx0680j_4(ArcRadius);
            float f2 = StrokeWidth;
            float f3 = f + (drawScope.mo4852toPx0680j_4(f2) / 2.0f);
            Rect rect = new Rect(Float.intBitsToFloat((int) (androidx.compose.ui.geometry.SizeKt.m3285getCenteruvyYCjk(drawScope.mo4029getSizeNHjbRc()) >> 32)) - f3, Float.intBitsToFloat((int) (androidx.compose.ui.geometry.SizeKt.m3285getCenteruvyYCjk(drawScope.mo4029getSizeNHjbRc()) & 4294967295L)) - f3, Float.intBitsToFloat((int) (androidx.compose.ui.geometry.SizeKt.m3285getCenteruvyYCjk(drawScope.mo4029getSizeNHjbRc()) >> 32)) + f3, Float.intBitsToFloat((int) (androidx.compose.ui.geometry.SizeKt.m3285getCenteruvyYCjk(drawScope.mo4029getSizeNHjbRc()) & 4294967295L)) + f3);
            try {
                j2 = jMo3950getSizeNHjbRc;
                try {
                    try {
                        DrawScope.m4008drawArcyD3GUKo$default(drawScope, j, ArrowValues.getStartAngle(), ArrowValues.getEndAngle() - ArrowValues.getStartAngle(), false, rect.m3241getTopLeftF1C5BW0(), rect.m3239getSizeNHjbRc(), fFloatValue, new Stroke(drawScope.mo4852toPx0680j_4(f2), 0.0f, StrokeCap.INSTANCE.m3822getSquareKaPHkGw(), 0, null, 26, null), null, 0, 768, null);
                        m15drawArrowBx497Mc(drawScope, path, rect, j, fFloatValue, ArrowValues);
                        drawContext2.getCanvas().restore();
                        drawContext2.mo3951setSizeuvyYCjk(j2);
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        drawContext = drawContext2;
                        j2 = j2;
                        drawContext.getCanvas().restore();
                        drawContext.mo3951setSizeuvyYCjk(j2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    drawContext = drawContext2;
                }
            } catch (Throwable th3) {
                th = th3;
                drawContext = drawContext2;
                j2 = jMo3950getSizeNHjbRc;
            }
        } catch (Throwable th4) {
            th = th4;
            drawContext = drawContext2;
            j2 = jMo3950getSizeNHjbRc;
        }
    }

    private static final ArrowValues ArrowValues(float f) {
        float fMax = (Math.max(Math.min(1.0f, f) - 0.4f, 0.0f) * 5) / 3;
        float fAbs = Math.abs(f) - 1.0f;
        float f2 = fAbs >= 0.0f ? fAbs : 0.0f;
        if (f2 > 2.0f) {
            f2 = 2.0f;
        }
        float fPow = (((0.4f * fMax) - 0.25f) + (f2 - (((float) Math.pow(f2, 2)) / 4))) * 0.5f;
        float f3 = 360;
        return new ArrowValues(fPow, fPow * f3, ((0.8f * fMax) + fPow) * f3, Math.min(1.0f, fMax));
    }

    /* JADX INFO: renamed from: drawArrow-Bx497Mc, reason: not valid java name */
    private static final void m15drawArrowBx497Mc(DrawScope drawScope, Path path, Rect rect, long j, float f, ArrowValues arrowValues) {
        path.reset();
        path.moveTo(0.0f, 0.0f);
        float f2 = ArrowWidth;
        path.lineTo(drawScope.mo4852toPx0680j_4(f2) * arrowValues.getScale(), 0.0f);
        path.lineTo((drawScope.mo4852toPx0680j_4(f2) * arrowValues.getScale()) / 2, drawScope.mo4852toPx0680j_4(ArrowHeight) * arrowValues.getScale());
        float fMin = ((Math.min(rect.getRight() - rect.getLeft(), rect.getBottom() - rect.getTop()) / 2.0f) + Float.intBitsToFloat((int) (rect.m3236getCenterF1C5BW0() >> 32))) - ((drawScope.mo4852toPx0680j_4(f2) * arrowValues.getScale()) / 2.0f);
        path.mo3343translatek4lQ0M(Offset.m3198constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (rect.m3236getCenterF1C5BW0() & 4294967295L)) + (drawScope.mo4852toPx0680j_4(StrokeWidth) / 2.0f))) & 4294967295L) | (Float.floatToRawIntBits(fMin) << 32)));
        path.close();
        float endAngle = arrowValues.getEndAngle();
        long jMo4028getCenterF1C5BW0 = drawScope.mo4028getCenterF1C5BW0();
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo3950getSizeNHjbRc = drawContext.mo3950getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo3956rotateUv8p0NA(endAngle, jMo4028getCenterF1C5BW0);
            DrawScope.m4019drawPathLG529CI$default(drawScope, path, j, f, null, null, 0, 56, null);
        } finally {
            drawContext.getCanvas().restore();
            drawContext.mo3951setSizeuvyYCjk(jMo3950getSizeNHjbRc);
        }
    }

    private static final boolean PullRefreshIndicator_jB83MbM$lambda$2(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final float CircularArrowIndicator_iJQMabo$lambda$9(State<Float> state) {
        return state.getValue().floatValue();
    }
}
