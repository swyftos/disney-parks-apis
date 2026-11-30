package androidx.compose.material;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Switch.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\u001aU\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\r\u001a?\u0010\u000e\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\t\u001a\u00020\u0013H\u0003¢\u0006\u0002\u0010\u0014\u001a+\u0010\u0015\u001a\u00020\u0001*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\"\u0016\u0010\u001d\u001a\u00020\u001eX\u0080\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 \"\u0016\u0010\"\u001a\u00020\u001eX\u0080\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b#\u0010 \"\u0016\u0010$\u001a\u00020\u001eX\u0080\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b%\u0010 \"\u0010\u0010&\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010!\"\u0010\u0010'\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010!\"\u0010\u0010(\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010!\"\u0010\u0010)\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010!\"\u0010\u0010*\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010!\"\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00120,X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010-\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010!\"\u0010\u0010.\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010!\"\u000e\u0010/\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u00100\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010!¨\u00061²\u0006\n\u00102\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\u0018\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005X\u008a\u0084\u0002²\u0006\n\u00104\u001a\u00020\u0003X\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u00105\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u00106\u001a\u00020\u0018X\u008a\u0084\u0002"}, d2 = {"Switch", "", "checked", "", "onCheckedChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "colors", "Landroidx/compose/material/SwitchColors;", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/material/SwitchColors;Landroidx/compose/runtime/Composer;II)V", "SwitchImpl", "Landroidx/compose/foundation/layout/BoxScope;", "thumbValue", "Lkotlin/Function0;", "", "Landroidx/compose/foundation/interaction/InteractionSource;", "(Landroidx/compose/foundation/layout/BoxScope;ZZLandroidx/compose/material/SwitchColors;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)V", "drawTrack", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "trackColor", "Landroidx/compose/ui/graphics/Color;", "trackWidth", "strokeWidth", "drawTrack-RPmYEkk", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFF)V", "TrackWidth", "Landroidx/compose/ui/unit/Dp;", "getTrackWidth", "()F", "F", "TrackStrokeWidth", "getTrackStrokeWidth", "ThumbDiameter", "getThumbDiameter", "ThumbRippleRadius", "DefaultSwitchPadding", "SwitchWidth", "SwitchHeight", "ThumbPathLength", "AnimationSpec", "Landroidx/compose/animation/core/TweenSpec;", "ThumbDefaultElevation", "ThumbPressedElevation", "SwitchPositionalThreshold", "SwitchVelocityThreshold", "material", "forceAnimationCheck", "currentOnCheckedChange", "currentChecked", "thumbColor", "resolvedThumbColor"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SwitchKt {
    private static final TweenSpec<Float> AnimationSpec = null;
    private static final float DefaultSwitchPadding = 0.0f;
    private static final float SwitchHeight = 0.0f;
    private static final float SwitchPositionalThreshold = 0.7f;
    private static final float SwitchVelocityThreshold = 0.0f;
    private static final float SwitchWidth = 0.0f;
    private static final float ThumbDefaultElevation = 0.0f;
    private static final float ThumbDiameter = 0.0f;
    private static final float ThumbPathLength = 0.0f;
    private static final float ThumbPressedElevation = 0.0f;
    private static final float ThumbRippleRadius = 0.0f;
    private static final float TrackStrokeWidth = 0.0f;
    private static final float TrackWidth = 0.0f;

    public static /* synthetic */ Unit $r8$lambda$303BD3DeUuWowU5wAl37kqQFKRA(boolean r0, Function1 r1, Modifier r2, boolean r3, MutableInteractionSource r4, SwitchColors r5, int r6, int r7, Composer r8, int r9) {
        return Switch$lambda$17(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    public static /* synthetic */ float $r8$lambda$Tk06rFy983ZDxoG9hrTGMzmNMP0(float r0) {
        return Switch$lambda$9$lambda$7(r0);
    }

    public static /* synthetic */ float $r8$lambda$WYXSHOPSvu8cVkJK2p9Nk9nTg_s(float r0) {
        return Switch$lambda$9$lambda$8(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$Yz6bdlk8StpSOACwY5ivhG0j8wg(BoxScope r0, boolean r1, boolean r2, SwitchColors r3, Function0 r4, InteractionSource r5, int r6, Composer r7, int r8) {
        return SwitchImpl$lambda$27(r0, r1, r2, r3, r4, r5, r6, r7, r8);
    }

    public static /* synthetic */ Unit $r8$lambda$c1fGjPFScc_MS4yUtSqrYeME3bw(float r0, float r1, DraggableAnchorsConfig r2) {
        return Switch$lambda$9$lambda$6(r0, r1, r2);
    }

    public static /* synthetic */ float $r8$lambda$o_kX3Bx9zqj5t2bZ2DViMJ7ytmY(AnchoredDraggableState r0) {
        return Switch$lambda$16$lambda$15$lambda$14(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$w26KHa9Tb5vJD6cLdaS85s9O_gM(State r0, DrawScope r1) {
        return SwitchImpl$lambda$22$lambda$21(r0, r1);
    }

    public static /* synthetic */ IntOffset $r8$lambda$wq7pVC3YwD8aONk7_kCWVa2vrbQ(Function0 r0, Density r1) {
        return SwitchImpl$lambda$26$lambda$25(r0, r1);
    }

    private static final Unit Switch$lambda$17(boolean r10, Function1 r11, Modifier r12, boolean r13, MutableInteractionSource r14, SwitchColors r15, int r16, int r17, Composer r18, int r19) {
        Switch(r10, r11, r12, r13, r14, r15, r18, RecomposeScopeImplKt.updateChangedFlags(r16 | 1), r17);
        return Unit.INSTANCE;
    }

    private static final float Switch$lambda$9$lambda$7(float r1) {
        return r1 * SwitchPositionalThreshold;
    }

    private static final float Switch$lambda$9$lambda$8(float r0) {
        return r0;
    }

    private static final Unit SwitchImpl$lambda$27(BoxScope r8, boolean r9, boolean r10, SwitchColors r11, Function0 r12, InteractionSource r13, int r14, Composer r15, int r16) {
        SwitchImpl(r8, r9, r10, r11, r12, r13, r15, RecomposeScopeImplKt.updateChangedFlags(r14 | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Function1 access$Switch$lambda$10(State r0) {
        return Switch$lambda$10(r0);
    }

    public static final /* synthetic */ boolean access$Switch$lambda$11(State r0) {
        return Switch$lambda$11(r0);
    }

    public static final /* synthetic */ boolean access$Switch$lambda$3(MutableState r0) {
        return Switch$lambda$3(r0);
    }

    public static final /* synthetic */ void access$Switch$lambda$4(MutableState r0, boolean r1) {
        Switch$lambda$4(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [boolean, int] */
    public static final void Switch(final boolean r46, final Function1<? super Boolean, Unit> r47, Modifier r48, boolean r49, MutableInteractionSource r50, SwitchColors r51, Composer r52, final int r53, final int r54) {
        Composer r14 = r52.startRestartGroup(25866825);
        ComposerKt.sourceInformation(r14, "C(Switch)N(checked,onCheckedChange,modifier,enabled,interactionSource,colors)103@4720L7,108@5102L34,109@5191L7,111@5276L524,124@5835L37,125@5899L29,126@5972L315,126@5933L354,135@6337L133,135@6292L178,140@6508L7,155@6950L1052:Switch.kt#jmzs0o");
        if ((r54 & 1) == 0) goto L6;
        int r3 = r53 | 6;
    L14:
        if ((r54 & 2) == 0) goto L17;
        r3 = r3 | 48;
    L23:
        int r6 = r54 & 4;
        if (r6 == 0) goto L27;
        r3 = r3 | 384;
    L33:
        Modifier r8 = r48;
    L34:
        int r9 = r54 & 8;
        if (r9 == 0) goto L38;
        r3 = r3 | 3072;
    L44:
        boolean r10 = r49;
    L45:
        int r11 = r54 & 16;
        if (r11 == 0) goto L49;
        r3 = r3 | 24576;
    L55:
        MutableInteractionSource r12 = r50;
    L57:
        if ((196608 & r53) == 0) goto L59;
        SwitchColors r13 = r51;
    L67:
        int r31 = r3;
        if ((74899 & r3) == 74898) goto L70;
        boolean r4 = true;
    L72:
        if (r14.shouldExecute(r4, r31 & 1) == false) goto L168;
        r14.startDefaults();
        ComposerKt.sourceInformation(r14, "98@4526L8");
        SnapshotMutationPolicy r15 = null;
        if ((r53 & 1) != 0) goto L76;
    L83:
        if (r6 == 0) goto L85;
        Modifier r5 = (Modifier) Modifier.Companion;
    L86:
        if (r9 == 0) goto L88;
        boolean r7 = true;
    L89:
        if (r11 == 0) goto L91;
        r12 = null;
    L93:
        if ((r54 & 32) == 0) goto L95;
        r15 = null;
        boolean r36 = false;
        SwitchColors r16 = SwitchDefaults.INSTANCE.m2538colorsSQMK_m0(0, 0, 0.0f, 0, 0, 0.0f, 0, 0, 0, 0, r14, 0, 6, 1023);
        r14 = r14;
        int r17 = r31 & (-458753);
        r10 = r7;
        r13 = r16;
        r8 = r5;
    L96:
        r14.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L100;
        ComposerKt.traceEventStart(25866825, r17, -1, "androidx.compose.material.Switch (Switch.kt:99)");
    L100:
        if (r12 != null) goto L105;
        r14.startReplaceGroup(1799821714);
        ComposerKt.sourceInformation(r14, "101@4621L39");
        ComposerKt.sourceInformationMarkerStart(r14, -911772560, "CC(remember):Switch.kt#9igjgp");
        Object r0 = r14.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L104;
        r0 = InteractionSourceKt.MutableInteractionSource();
        r14.updateRememberedValue(r0);
    L104:
        ComposerKt.sourceInformationMarkerEnd(r14);
        r14.endReplaceGroup();
        MutableInteractionSource r20 = (MutableInteractionSource) r0;
    L106:
        CompositionLocal r1 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r14, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r2 = r14.consume(r1);
        ComposerKt.sourceInformationMarkerEnd(r14);
        final float r18 = ((Density) r2).toPx-0680j_4(ThumbPathLength);
        ComposerKt.sourceInformationMarkerStart(r14, -911757173, "CC(remember):Switch.kt#9igjgp");
        Object r19 = r14.rememberedValue();
        if (r19 != Composer.Companion.getEmpty()) goto L109;
        r19 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(r36), r15, 2, r15);
        r14.updateRememberedValue(r19);
    L109:
        MutableState r25 = (MutableState) r19;
        ComposerKt.sourceInformationMarkerEnd(r14);
        CompositionLocal r110 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r14, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r111 = r14.consume(r110);
        ComposerKt.sourceInformationMarkerEnd(r14);
        final float r112 = ((Density) r111).toPx-0680j_4(SwitchVelocityThreshold);
        ComposerKt.sourceInformationMarkerStart(r14, -911751115, "CC(remember):Switch.kt#9igjgp");
        boolean r113 = r14.changed(r18) | r14.changed(r112);
        Object r21 = r14.rememberedValue();
        if (r113 == false) goto L112;
    L113:
        TweenSpec<Float> r22 = AnimationSpec;
        final float r23 = 0.0f;
        r21 = new AnchoredDraggableState(Boolean.valueOf(r46), AnchoredDraggableKt.DraggableAnchors(new SwitchKt$$ExternalSyntheticLambda0(r23, r18)), new SwitchKt$$ExternalSyntheticLambda1(), new SwitchKt$$ExternalSyntheticLambda2(r112), r22, null, 32, null);
        r14.updateRememberedValue(r21);
    L114:
        AnchoredDraggableState r24 = (AnchoredDraggableState) r21;
        ComposerKt.sourceInformationMarkerEnd(r14);
        int r114 = r17 >> 3;
        State r26 = SnapshotStateKt.rememberUpdatedState(r47, r14, r114 & 14);
        int r115 = r17 & 14;
        State r27 = SnapshotStateKt.rememberUpdatedState(Boolean.valueOf(r46), r14, r115);
        ComposerKt.sourceInformationMarkerStart(r14, -911729052, "CC(remember):Switch.kt#9igjgp");
        boolean r28 = (r14.changed(r24) | r14.changed(r27)) | r14.changed(r26);
        Object r29 = r14.rememberedValue();
        if (r28 == false) goto L117;
    L120:
        SwitchKt$Switch$1$1 r210 = new SwitchKt$Switch$1$1(r24, r27, r26, r25, null);
        AnchoredDraggableState r30 = r24;
        SwitchKt$Switch$1$1 r32 = r210;
        r14.updateRememberedValue(r32);
    L121:
        ComposerKt.sourceInformationMarkerEnd(r14);
        EffectsKt.LaunchedEffect(r30, (Function2) r32, r14, r36 ? 1 : 0);
        Boolean r33 = Boolean.valueOf(r46);
        Boolean r34 = Boolean.valueOf(Switch$lambda$3(r25));
        ComposerKt.sourceInformationMarkerStart(r14, -911717554, "CC(remember):Switch.kt#9igjgp");
        if (r115 != 4) goto L124;
        boolean r35 = true;
    L125:
        boolean r37 = r35 | r14.changed(r30);
        SwitchKt$Switch$2$1 r38 = r14.rememberedValue();
        if (r37 == false) goto L128;
    L131:
        boolean r39 = false;
        r38 = new SwitchKt$Switch$2$1(r46, r30, null);
        r14.updateRememberedValue(r38);
    L132:
        ComposerKt.sourceInformationMarkerEnd(r14);
        EffectsKt.LaunchedEffect(r33, r34, (Function2) r38, r14, r115);
        CompositionLocal r40 = CompositionLocalsKt.getLocalLayoutDirection();
        ComposerKt.sourceInformationMarkerStart(r14, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r41 = r14.consume(r40);
        ComposerKt.sourceInformationMarkerEnd(r14);
        if (r41 != LayoutDirection.Rtl) goto L135;
        boolean r116 = true;
    L136:
        if (r47 == null) goto L138;
        boolean r42 = r10;
        MutableInteractionSource r43 = r20;
        ?? r117 = 0;
        int r118 = 2;
        Modifier r44 = ToggleableKt.m1415toggleableO2vRcR0(Modifier.Companion, r46, r43, null, r42, Role.box-impl(Role.Companion.getSwitch-o7Vup1c()), r47);
    L139:
        if (r47 == null) goto L141;
        Modifier r45 = InteractiveComponentSizeKt.minimumInteractiveComponentSize(Modifier.Companion);
    L142:
        Modifier r55 = r8.then(r45).then(r44);
        Orientation r119 = Orientation.Horizontal;
        if (r42 == false) goto L146;
        if (r47 == null) goto L146;
        boolean r120 = 1;
    L147:
        final AnchoredDraggableState r56 = r30;
        Modifier r57 = SizeKt.m1077requiredSizeVpY3zN4(PaddingKt.m1024padding3ABfNKs(SizeKt.wrapContentSize$default(AnchoredDraggableKt.anchoredDraggable(r55, r30, r119, r120, r116, r43, false), Alignment.Companion.getCenter(), r117, r118, r39), DefaultSwitchPadding), SwitchWidth, SwitchHeight);
        ComposerKt.sourceInformationMarkerStart(r14, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r58 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), r117);
        ComposerKt.sourceInformationMarkerStart(r14, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r59 = ComposablesKt.getCurrentCompositeKeyHash(r14, r117);
        CompositionLocalMap r60 = r14.getCurrentCompositionLocalMap();
        Modifier r61 = ComposedModifierKt.materializeModifier(r14, r57);
        Function0 r62 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r14, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r14.getApplier() instanceof Applier) == true) goto L150;
        ComposablesKt.invalidApplier();
    L150:
        r14.startReusableNode();
        if (r14.getInserting() == false) goto L153;
        r14.createNode(r62);
    L154:
        Composer r63 = Updater.constructor-impl(r14);
        Updater.set-impl(r63, r58, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r63, r60, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r64 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r63.getInserting() == false) goto L157;
    L158:
        r63.updateRememberedValue(Integer.valueOf(r59));
        r63.apply(Integer.valueOf(r59), r64);
    L159:
        Updater.set-impl(r63, r61, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r14, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r65 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r14, 351089009, "C181@7892L42,177@7737L259:Switch.kt#jmzs0o");
        boolean r66 = ((Boolean) r56.getTargetValue()).booleanValue();
        ComposerKt.sourceInformationMarkerStart(r14, -1928332455, "CC(remember):Switch.kt#9igjgp");
        boolean r67 = r14.changed(r56);
        Object r68 = r14.rememberedValue();
        if (r67 == false) goto L162;
    L163:
        r68 = new SwitchKt$$ExternalSyntheticLambda3(r56);
        r14.updateRememberedValue(r68);
    L164:
        ComposerKt.sourceInformationMarkerEnd(r14);
        r10 = r42;
        Modifier r69 = r8;
        SwitchImpl(r65, r66, r10, r13, (Function0) r68, r43, r14, ((r114 & 896) | 6) | ((r17 >> 6) & 7168));
        Composer r211 = r14;
        ComposerKt.sourceInformationMarkerEnd(r211);
        ComposerKt.sourceInformationMarkerEnd(r211);
        r211.endNode();
        ComposerKt.sourceInformationMarkerEnd(r211);
        ComposerKt.sourceInformationMarkerEnd(r211);
        ComposerKt.sourceInformationMarkerEnd(r211);
        if (ComposerKt.isTraceInProgress() == false) goto L167;
        ComposerKt.traceEventEnd();
    L167:
        final Modifier r70 = r69;
        final SwitchColors r71 = r13;
        final MutableInteractionSource r72 = r12;
    L169:
        final boolean r73 = r10;
        ScopeUpdateScope r74 = r211.endRestartGroup();
        if (r74 == null) goto L173;
        r74.updateScope(new SwitchKt$$ExternalSyntheticLambda4(r46, r47, r70, r73, r72, r71, r53, r54));
        return;
    L173:
        return;
    L162:
        if (r68 != Composer.Companion.getEmpty()) goto L164;
    L157:
        if (Intrinsics.areEqual(r63.rememberedValue(), Integer.valueOf(r59)) == true) goto L159;
    L153:
        r14.useNode();
    L146:
        r120 = r117;
        goto L147
    L141:
        r45 = Modifier.Companion;
        goto L142
    L138:
        r42 = r10;
        r43 = r20;
        r117 = 0;
        r118 = 2;
        r44 = Modifier.Companion;
        goto L139
    L135:
        r116 = false;
        goto L136
    L128:
        if (r38 == Composer.Companion.getEmpty()) goto L131;
        r39 = false;
        goto L132
    L124:
        r35 = false;
        goto L125
    L117:
        if (r29 == Composer.Companion.getEmpty()) goto L120;
        r32 = r29;
        r30 = r24;
        goto L121
    L112:
        if (r21 != Composer.Companion.getEmpty()) goto L114;
    L105:
        r14.startReplaceGroup(-911773211);
        r14.endReplaceGroup();
        r20 = r12;
        goto L106
    L95:
        r15 = null;
        r36 = false;
        r8 = r5;
        r10 = r7;
        r13 = r13;
        r17 = r31;
        goto L96
    L91:
        r12 = r12;
        goto L93
    L88:
        r7 = r10;
        goto L89
    L85:
        r5 = r8;
        goto L86
    L76:
        if (r14.getDefaultsInvalid() == true) goto L83;
        r14.skipToGroupEnd();
        if ((r54 & 32) == 0) goto L81;
        r17 = r31 & (-458753);
    L82:
        r36 = false;
        goto L96
    L81:
        r17 = r31;
        goto L82
    L168:
        r211 = r14;
        r211.skipToGroupEnd();
        r70 = r8;
        r72 = r12;
        r71 = r13;
        goto L169
    L70:
        r4 = false;
        goto L72
    L59:
        if ((r54 & 32) != 0) goto L63;
        r13 = r51;
        if (r14.changed(r13) == false) goto L64;
        int r121 = 131072;
    L65:
        r3 = r3 | r121;
    L64:
        r121 = 65536;
        goto L65
    L63:
        r13 = r51;
        goto L64
    L49:
        if ((r53 & 24576) != 0) goto L55;
        r12 = r50;
        if (r14.changed(r12) == false) goto L53;
        int r122 = 16384;
    L54:
        r3 = r3 | r122;
        goto L57
    L53:
        r122 = 8192;
        goto L54
    L38:
        if ((r53 & 3072) != 0) goto L44;
        r10 = r49;
        if (r14.changed(r10) == false) goto L42;
        int r123 = 2048;
    L43:
        r3 = r3 | r123;
        goto L45
    L42:
        r123 = 1024;
        goto L43
    L27:
        if ((r53 & 384) != 0) goto L33;
        r8 = r48;
        if (r14.changed(r8) == false) goto L31;
        int r75 = 256;
    L32:
        r3 = r3 | r75;
        goto L34
    L31:
        r75 = 128;
        goto L32
    L17:
        if ((r53 & 48) != 0) goto L23;
        if (r14.changedInstance(r47) == false) goto L21;
        int r76 = 32;
    L22:
        r3 = r3 | r76;
        goto L23
    L21:
        r76 = 16;
        goto L22
    L6:
        if ((r53 & 6) == 0) goto L8;
        r3 = r53;
        goto L14
    L8:
        if (r14.changed(r46) == false) goto L10;
        int r77 = 4;
    L11:
        r3 = r77 | r53;
        goto L14
    L10:
        r77 = 2;
        goto L11
    }

    private static final boolean Switch$lambda$3(MutableState<Boolean> r0) {
        return ((Boolean) ((State) r0).getValue()).booleanValue();
    }

    private static final void Switch$lambda$4(MutableState<Boolean> r0, boolean r1) {
        r0.setValue(Boolean.valueOf(r1));
    }

    private static final Unit Switch$lambda$9$lambda$6(float r1, float r2, DraggableAnchorsConfig r3) {
        r3.at(false, r1);
        r3.at(true, r2);
        return Unit.INSTANCE;
    }

    private static final float Switch$lambda$16$lambda$15$lambda$14(AnchoredDraggableState r0) {
        return r0.requireOffset();
    }

    private static final void SwitchImpl(final BoxScope r26, final boolean r27, final boolean r28, final SwitchColors r29, final Function0<Float> r30, final InteractionSource r31, Composer r32, final int r33) {
        Composer r12 = r32.startRestartGroup(70908914);
        ComposerKt.sourceInformation(r12, "C(SwitchImpl)N(checked,enabled,colors,thumbValue,interactionSource)220@9074L46,222@9160L614,222@9126L648,242@10001L28,243@10089L81,243@10034L136,246@10200L28,247@10278L7,248@10337L7,251@10460L6,250@10395L252,259@10726L43,257@10652L455:Switch.kt#jmzs0o");
        if ((r33 & 6) == 0) goto L5;
        int r8 = r33;
    L11:
        if ((r33 & 48) != 0) goto L18;
        if (r12.changed(r27) == false) goto L15;
        int r9 = 32;
    L16:
        r8 = r8 | r9;
        goto L18
    L15:
        r9 = 16;
    L18:
        if ((r33 & 384) != 0) goto L25;
        if (r12.changed(r28) == false) goto L22;
        int r10 = 256;
    L23:
        r8 = r8 | r10;
        goto L25
    L22:
        r10 = 128;
    L25:
        if ((r33 & 3072) != 0) goto L32;
        if (r12.changed(r29) == false) goto L29;
        int r11 = 2048;
    L30:
        r8 = r8 | r11;
        goto L32
    L29:
        r11 = 1024;
    L32:
        if ((r33 & 24576) != 0) goto L39;
        if (r12.changedInstance(r30) == false) goto L36;
        int r13 = 16384;
    L37:
        r8 = r8 | r13;
        goto L39
    L36:
        r13 = 8192;
    L39:
        if ((196608 & r33) == 0) goto L41;
    L45:
        int r15 = r8;
        if ((74899 & r15) == 74898) goto L48;
        boolean r14 = true;
    L50:
        if (r12.shouldExecute(r14, r15 & 1) == true) goto L52;
        r12.skipToGroupEnd();
    L93:
        ScopeUpdateScope r16 = r12.endRestartGroup();
        if (r16 == null) goto L97;
        r16.updateScope(new SwitchKt$$ExternalSyntheticLambda7(r26, r27, r28, r29, r30, r31, r33));
        return;
    L97:
        return;
    L52:
        if (ComposerKt.isTraceInProgress() == false) goto L54;
        ComposerKt.traceEventStart(70908914, r15, -1, "androidx.compose.material.SwitchImpl (Switch.kt:219)");
    L54:
        ComposerKt.sourceInformationMarkerStart(r12, -576003520, "CC(remember):Switch.kt#9igjgp");
        Object r0 = r12.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L57;
        r0 = SnapshotStateKt.mutableStateListOf();
        r12.updateRememberedValue(r0);
    L57:
        Collection r1 = (SnapshotStateList) r0;
        ComposerKt.sourceInformationMarkerEnd(r12);
        ComposerKt.sourceInformationMarkerStart(r12, -576000200, "CC(remember):Switch.kt#9igjgp");
        if ((458752 & r15) != 131072) goto L60;
        boolean r17 = true;
    L61:
        SwitchKt$SwitchImpl$1$1 r18 = r12.rememberedValue();
        if (r17 == false) goto L64;
    L65:
        r18 = new SwitchKt$SwitchImpl$1$1(r31, r1, null);
        r12.updateRememberedValue(r18);
    L66:
        ComposerKt.sourceInformationMarkerEnd(r12);
        EffectsKt.LaunchedEffect(r31, (Function2) r18, r12, (r15 >> 15) & 14);
        if (r1.isEmpty() == true) goto L69;
        float r2 = ThumbPressedElevation;
    L70:
        float r19 = r2;
        int r3 = (((r15 >> 6) & 14) | (r15 & 112)) | ((r15 >> 3) & 896);
        final State<Color> r20 = r29.trackColor(r28, r27, r12, r3);
        Modifier r110 = SizeKt.fillMaxSize$default(r26.align((Modifier) Modifier.Companion, Alignment.Companion.getCenter()), 0.0f, 1, null);
        ComposerKt.sourceInformationMarkerStart(r12, -575971005, "CC(remember):Switch.kt#9igjgp");
        boolean r111 = r12.changed(r20);
        Object r112 = r12.rememberedValue();
        if (r111 == false) goto L73;
    L74:
        r112 = new SwitchKt$$ExternalSyntheticLambda5(r20);
        r12.updateRememberedValue(r112);
    L75:
        ComposerKt.sourceInformationMarkerEnd(r12);
        CanvasKt.Canvas(r110, (Function1) r112, r12, 0);
        State<Color> r4 = r29.thumbColor(r28, r27, r12, r3);
        CompositionLocal r113 = ElevationOverlayKt.getLocalElevationOverlay();
        ComposerKt.sourceInformationMarkerStart(r12, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r114 = r12.consume(r113);
        ComposerKt.sourceInformationMarkerEnd(r12);
        ElevationOverlay r115 = (ElevationOverlay) r114;
        CompositionLocal r21 = ElevationOverlayKt.getLocalAbsoluteElevation();
        ComposerKt.sourceInformationMarkerStart(r12, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r22 = r12.consume(r21);
        ComposerKt.sourceInformationMarkerEnd(r12);
        float r23 = Dp.constructor-impl(((Dp) r22).unbox-impl() + r19);
        if (Color.equals-impl0(SwitchImpl$lambda$23(r4), MaterialTheme.INSTANCE.getColors(r12, 6).m2281getSurface0d7_KjU()) == false) goto L79;
        if (r115 == null) goto L79;
        r12.startReplaceGroup(-674820165);
        ComposerKt.sourceInformation(r12, "252@10539L36");
        boolean r116 = true;
        long r24 = r115.mo2308apply7g2Lkgo(SwitchImpl$lambda$23(r4), r23, r12, 0);
        r12.endReplaceGroup();
    L80:
        State<Color> r25 = SingleValueAnimationKt.m204animateColorAsStateeuL9pac(r24, null, null, null, r12, 0, 14);
        r12 = r12;
        Modifier r34 = r26.align((Modifier) Modifier.Companion, Alignment.Companion.getCenterStart());
        ComposerKt.sourceInformationMarkerStart(r12, -575950659, "CC(remember):Switch.kt#9igjgp");
        if ((57344 & r15) != 16384) goto L83;
        boolean r117 = r116;
    L84:
        Object r5 = r12.rememberedValue();
        if (r117 == false) goto L87;
    L88:
        r5 = new SwitchKt$$ExternalSyntheticLambda6(r30);
        r12.updateRememberedValue(r5);
    L89:
        ComposerKt.sourceInformationMarkerEnd(r12);
        SpacerKt.Spacer(BackgroundKt.m348backgroundbw27NRU(ShadowKt.shadow-s4CzXII$default(SizeKt.m1075requiredSize3ABfNKs(IndicationKt.indication(OffsetKt.offset(r34, (Function1) r5), r31, RippleKt.m2463rippleH2RKhps$default(false, ThumbRippleRadius, 0, 4, null)), ThumbDiameter), r19, RoundedCornerShapeKt.getCircleShape(), false, 0, 0, 24, null), SwitchImpl$lambda$24(r25), RoundedCornerShapeKt.getCircleShape()), r12, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L93;
        ComposerKt.traceEventEnd();
        goto L93
    L87:
        if (r5 != Composer.Companion.getEmpty()) goto L89;
    L83:
        r117 = false;
    L79:
        r116 = true;
        r12.startReplaceGroup(-674731226);
        r12.endReplaceGroup();
        r24 = SwitchImpl$lambda$23(r4);
        goto L80
    L73:
        if (r112 != Composer.Companion.getEmpty()) goto L75;
    L69:
        r2 = ThumbDefaultElevation;
        goto L70
    L64:
        if (r18 != Composer.Companion.getEmpty()) goto L66;
    L60:
        r17 = false;
        goto L61
    L48:
        r14 = false;
        goto L50
    L41:
        if (r12.changed(r31) == false) goto L43;
        int r35 = 131072;
    L44:
        r8 = r8 | r35;
        goto L45
    L43:
        r35 = 65536;
        goto L44
    L5:
        if (r12.changed(r26) == false) goto L7;
        int r36 = 4;
    L8:
        r8 = r36 | r33;
        goto L11
    L7:
        r36 = 2;
        goto L8
    }

    private static final Unit SwitchImpl$lambda$22$lambda$21(State r3, DrawScope r4) {
        m2539drawTrackRPmYEkk(r4, SwitchImpl$lambda$20(r3), r4.toPx-0680j_4(TrackWidth), r4.toPx-0680j_4(TrackStrokeWidth));
        return Unit.INSTANCE;
    }

    private static final IntOffset SwitchImpl$lambda$26$lambda$25(Function0 r4, Density r5) {
        return IntOffset.box-impl(IntOffset.constructor-impl((((long) MathKt.roundToInt(((Number) r4.invoke()).floatValue())) << 32) | (((long) 0) & 4294967295L)));
    }

    /* JADX INFO: renamed from: drawTrack-RPmYEkk, reason: not valid java name */
    private static final void m2539drawTrackRPmYEkk(DrawScope r23, long r24, float r26, float r27) {
        float r0 = r27 / 2;
        float r1 = Float.intBitsToFloat((int) (r23.getCenter-F1C5BW0() & 4294967295L));
        long r5 = Float.floatToRawIntBits(r0);
        long r11 = Offset.constructor-impl((((long) Float.floatToRawIntBits(r1)) & 4294967295L) | (r5 << 32));
        float r2 = Float.intBitsToFloat((int) (r23.getCenter-F1C5BW0() & 4294967295L));
        long r6 = Float.floatToRawIntBits(r26 - r0);
        DrawScope.drawLine-NGM6Ib0$default(r23, r24, r11, Offset.constructor-impl((((long) Float.floatToRawIntBits(r2)) & 4294967295L) | (r6 << 32)), r27, StrokeCap.Companion.getRound-KaPHkGw(), null, 0.0f, null, 0, 480, null);
    }

    public static final float getTrackWidth() {
        return TrackWidth;
    }

    public static final float getTrackStrokeWidth() {
        return TrackStrokeWidth;
    }

    public static final float getThumbDiameter() {
        return ThumbDiameter;
    }

    private static final Function1<Boolean, Unit> Switch$lambda$10(State<? extends Function1<? super Boolean, Unit>> r0) {
        return (Function1) r0.getValue();
    }

    private static final boolean Switch$lambda$11(State<Boolean> r0) {
        return ((Boolean) r0.getValue()).booleanValue();
    }

    private static final long SwitchImpl$lambda$20(State<Color> r2) {
        return ((Color) r2.getValue()).unbox-impl();
    }

    private static final long SwitchImpl$lambda$23(State<Color> r2) {
        return ((Color) r2.getValue()).unbox-impl();
    }

    private static final long SwitchImpl$lambda$24(State<Color> r2) {
        return ((Color) r2.getValue()).unbox-impl();
    }

    static {
        float r0 = Dp.constructor-impl(34);
        TrackWidth = r0;
        TrackStrokeWidth = Dp.constructor-impl(14);
        float r1 = Dp.constructor-impl(20);
        ThumbDiameter = r1;
        ThumbRippleRadius = Dp.constructor-impl(24);
        DefaultSwitchPadding = Dp.constructor-impl(2);
        SwitchWidth = r0;
        SwitchHeight = r1;
        ThumbPathLength = Dp.constructor-impl(r0 - r1);
        AnimationSpec = new TweenSpec(100, 0, null, 6, null);
        ThumbDefaultElevation = Dp.constructor-impl(1);
        ThumbPressedElevation = Dp.constructor-impl(6);
        SwitchVelocityThreshold = Dp.constructor-impl(125);
    }
}
