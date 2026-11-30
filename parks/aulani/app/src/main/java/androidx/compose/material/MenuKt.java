package androidx.compose.material;

import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntRect;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Menu.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\u001aY\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0001¢\u0006\u0002\u0010\u0011\u001ac\u0010\u0012\u001a\u00020\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00142\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0001¢\u0006\u0002\u0010\u001b\u001a\u001d\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020-H\u0000¢\u0006\u0002\u0010/\"\u0010\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001e\"\u0016\u0010\u001f\u001a\u00020\u001dX\u0080\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b \u0010!\"\u0010\u0010\"\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001e\"\u0016\u0010#\u001a\u00020\u001dX\u0080\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b$\u0010!\"\u0010\u0010%\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001e\"\u0010\u0010&\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001e\"\u0010\u0010'\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001e\"\u000e\u0010(\u001a\u00020)X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010*\u001a\u00020)X\u0080T¢\u0006\u0002\n\u0000¨\u00060²\u0006\n\u00101\u001a\u000202X\u008a\u0084\u0002²\u0006\n\u00103\u001a\u000202X\u008a\u0084\u0002"}, d2 = {"DropdownMenuContent", "", "expandedStates", "Landroidx/compose/animation/core/MutableTransitionState;", "", "transformOriginState", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/ui/graphics/TransformOrigin;", "scrollState", "Landroidx/compose/foundation/ScrollState;", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/animation/core/MutableTransitionState;Landroidx/compose/runtime/MutableState;Landroidx/compose/foundation/ScrollState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "DropdownMenuItemContent", "onClick", "Lkotlin/Function0;", "enabled", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "Landroidx/compose/foundation/layout/RowScope;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "MenuElevation", "Landroidx/compose/ui/unit/Dp;", "F", "MenuVerticalMargin", "getMenuVerticalMargin", "()F", "DropdownMenuItemHorizontalPadding", "DropdownMenuVerticalPadding", "getDropdownMenuVerticalPadding", "DropdownMenuItemDefaultMinWidth", "DropdownMenuItemDefaultMaxWidth", "DropdownMenuItemDefaultMinHeight", "InTransitionDuration", "", "OutTransitionDuration", "calculateTransformOrigin", "parentBounds", "Landroidx/compose/ui/unit/IntRect;", "menuBounds", "(Landroidx/compose/ui/unit/IntRect;Landroidx/compose/ui/unit/IntRect;)J", "material", "scale", "", "alpha"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class MenuKt {
    private static final float DropdownMenuItemDefaultMaxWidth = 0.0f;
    private static final float DropdownMenuItemDefaultMinHeight = 0.0f;
    private static final float DropdownMenuItemDefaultMinWidth = 0.0f;
    private static final float DropdownMenuItemHorizontalPadding = 0.0f;
    private static final float DropdownMenuVerticalPadding = 0.0f;
    public static final int InTransitionDuration = 120;
    private static final float MenuElevation = 0.0f;
    private static final float MenuVerticalMargin = 0.0f;
    public static final int OutTransitionDuration = 75;

    public static /* synthetic */ Unit $r8$lambda$LoqInbvtC5oP3W3xN7hJYTFUNoQ(MutableTransitionState r0, MutableState r1, ScrollState r2, Modifier r3, Function3 r4, int r5, int r6, Composer r7, int r8) {
        return DropdownMenuContent$lambda$6(r0, r1, r2, r3, r4, r5, r6, r7, r8);
    }

    public static /* synthetic */ Unit $r8$lambda$S9tRKRCVG9P7vHkjYUfnVSdee3w(Function0 r0, Modifier r1, boolean r2, PaddingValues r3, MutableInteractionSource r4, Function3 r5, int r6, int r7, Composer r8, int r9) {
        return DropdownMenuItemContent$lambda$8(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    /* JADX INFO: renamed from: $r8$lambda$jR-NnnsVdGqqma-s598T8f9wFI8, reason: not valid java name */
    public static /* synthetic */ Unit m2391$r8$lambda$jRNnnsVdGqqmas598T8f9wFI8(MutableState r0, State r1, State r2, GraphicsLayerScope r3) {
        return DropdownMenuContent$lambda$5$lambda$4(r0, r1, r2, r3);
    }

    private static final Unit DropdownMenuContent$lambda$6(MutableTransitionState r8, MutableState r9, ScrollState r10, Modifier r11, Function3 r12, int r13, int r14, Composer r15, int r16) {
        DropdownMenuContent(r8, r9, r10, r11, r12, r15, RecomposeScopeImplKt.updateChangedFlags(r13 | 1), r14);
        return Unit.INSTANCE;
    }

    private static final Unit DropdownMenuItemContent$lambda$8(Function0 r10, Modifier r11, boolean r12, PaddingValues r13, MutableInteractionSource r14, Function3 r15, int r16, int r17, Composer r18, int r19) {
        DropdownMenuItemContent(r10, r11, r12, r13, r14, r15, r18, RecomposeScopeImplKt.updateChangedFlags(r16 | 1), r17);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ float access$getDropdownMenuItemHorizontalPadding$p() {
        return DropdownMenuItemHorizontalPadding;
    }

    public static final void DropdownMenuContent(final MutableTransitionState<Boolean> r22, final MutableState<TransformOrigin> r23, final ScrollState r24, Modifier r25, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r26, Composer r27, final int r28, final int r29) {
        Composer r13 = r27.startRestartGroup(1077393800);
        ComposerKt.sourceInformation(r13, "C(DropdownMenuContent)N(expandedStates,transformOriginState,scrollState,modifier,content)156@7382L50,159@7470L622,180@8130L549,201@8744L173,208@8960L277,199@8684L553:Menu.kt#jmzs0o");
        if ((r29 & 1) == 0) goto L6;
        int r4 = r28 | 6;
    L17:
        if ((r29 & 2) == 0) goto L20;
        r4 = r4 | 48;
    L27:
        if ((r29 & 4) == 0) goto L30;
        r4 = r4 | 384;
    L36:
        int r7 = r29 & 8;
        if (r7 == 0) goto L40;
        r4 = r4 | 3072;
    L46:
        Modifier r8 = r25;
    L48:
        if ((r29 & 16) == 0) goto L51;
        r4 = r4 | 24576;
    L58:
        if ((r4 & 9363) == 9362) goto L60;
        boolean r9 = true;
    L62:
        if (r13.shouldExecute(r9, r4 & 1) == false) goto L119;
        if (r7 == 0) goto L66;
        r8 = (Modifier) Modifier.Companion;
    L66:
        if (ComposerKt.isTraceInProgress() == false) goto L68;
        ComposerKt.traceEventStart(1077393800, r4, -1, "androidx.compose.material.DropdownMenuContent (Menu.kt:154)");
    L68:
        Transition r10 = TransitionKt.rememberTransition(r22, "DropDownMenu", r13, (MutableTransitionState.$stable | 48) | (r4 & 14), 0);
        MenuKt$DropdownMenuContent$scale$2 r0 = MenuKt$DropdownMenuContent$scale$2.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r13, -1338768149, "CC(animateFloat)P(2)1924@81822L78:Transition.kt#pdpnli");
        TwoWayConverter<Float, AnimationVector1D> r16 = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
        ComposerKt.sourceInformationMarkerStart(r13, -142660079, "CC(animateValue)P(3,2)1833@77788L32,1834@77843L31,1835@77899L23,1837@77935L89:Transition.kt#pdpnli");
        boolean r17 = ((Boolean) r10.getCurrentState()).booleanValue();
        r13.startReplaceGroup(-1833869404);
        ComposerKt.sourceInformation(r13, "CN(it):Menu.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L71;
        ComposerKt.traceEventStart(-1833869404, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:170)");
    L71:
        float r20 = 1.0f;
        if (r17 == false) goto L74;
        float r12 = 1.0f;
    L76:
        if (ComposerKt.isTraceInProgress() == false) goto L78;
        ComposerKt.traceEventEnd();
    L78:
        r13.endReplaceGroup();
        Float r14 = Float.valueOf(r12);
        boolean r18 = ((Boolean) r10.getTargetState()).booleanValue();
        r13.startReplaceGroup(-1833869404);
        ComposerKt.sourceInformation(r13, "CN(it):Menu.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L81;
        ComposerKt.traceEventStart(-1833869404, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:170)");
    L81:
        if (r18 == false) goto L83;
        float r1 = 1.0f;
    L85:
        if (ComposerKt.isTraceInProgress() == false) goto L87;
        ComposerKt.traceEventEnd();
    L87:
        r13.endReplaceGroup();
        Float r2 = Float.valueOf(r1);
        FiniteAnimationSpec r11 = (FiniteAnimationSpec) r0.invoke(r10.getSegment(), r13, 0);
        final Modifier r3 = r8;
        int r19 = r4;
        final State r15 = TransitionKt.createTransitionAnimation(r10, r14, r2, r11, r16, "FloatAnimation", r13, 0);
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        MenuKt$DropdownMenuContent$alpha$2 r21 = MenuKt$DropdownMenuContent$alpha$2.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r13, -1338768149, "CC(animateFloat)P(2)1924@81822L78:Transition.kt#pdpnli");
        TwoWayConverter<Float, AnimationVector1D> r110 = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
        ComposerKt.sourceInformationMarkerStart(r13, -142660079, "CC(animateValue)P(3,2)1833@77788L32,1834@77843L31,1835@77899L23,1837@77935L89:Transition.kt#pdpnli");
        boolean r5 = ((Boolean) r10.getCurrentState()).booleanValue();
        r13.startReplaceGroup(-1578341192);
        ComposerKt.sourceInformation(r13, "CN(it):Menu.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L90;
        int r111 = -1;
        ComposerKt.traceEventStart(-1578341192, 0, -1, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:191)");
    L91:
        if (r5 == false) goto L93;
        float r6 = 1.0f;
    L95:
        if (ComposerKt.isTraceInProgress() == false) goto L97;
        ComposerKt.traceEventEnd();
    L97:
        r13.endReplaceGroup();
        Float r30 = Float.valueOf(r6);
        boolean r31 = ((Boolean) r10.getTargetState()).booleanValue();
        r13.startReplaceGroup(-1578341192);
        ComposerKt.sourceInformation(r13, "CN(it):Menu.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L100;
        ComposerKt.traceEventStart(-1578341192, 0, r111, "androidx.compose.material.DropdownMenuContent.<anonymous> (Menu.kt:191)");
    L100:
        if (r31 == true) goto L104;
        r20 = 0.0f;
    L104:
        if (ComposerKt.isTraceInProgress() == false) goto L106;
        ComposerKt.traceEventEnd();
    L106:
        r13.endReplaceGroup();
        final State r32 = TransitionKt.createTransitionAnimation(r10, r30, Float.valueOf(r20), (FiniteAnimationSpec) r21.invoke(r10.getSegment(), r13, 0), r110, "FloatAnimation", r13, 0);
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        Modifier r33 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r13, 288377749, "CC(remember):Menu.kt#9igjgp");
        boolean r34 = r13.changed(r15) | r13.changed(r32);
        if ((r19 & 112) != 32) goto L109;
        boolean r112 = true;
    L110:
        boolean r35 = r34 | r112;
        Object r36 = r13.rememberedValue();
        if (r35 == false) goto L113;
    L114:
        r36 = new MenuKt$$ExternalSyntheticLambda1(r23, r15, r32);
        r13.updateRememberedValue(r36);
    L115:
        ComposerKt.sourceInformationMarkerEnd(r13);
        CardKt.m2253CardFjzlyU(GraphicsLayerModifierKt.graphicsLayer(r33, (Function1) r36), null, 0, 0, null, MenuElevation, ComposableLambdaKt.rememberComposableLambda(-707086267, true, new AnonymousClass2(r3, r24, r26), r13, 54), r13, 1769472, 30);
        r13 = r13;
        if (ComposerKt.isTraceInProgress() == false) goto L118;
        ComposerKt.traceEventEnd();
    L118:
        final Modifier r37 = r3;
    L120:
        ScopeUpdateScope r38 = r13.endRestartGroup();
        if (r38 == null) goto L124;
        r38.updateScope(new MenuKt$$ExternalSyntheticLambda2(r22, r23, r24, r37, r26, r28, r29));
        return;
    L124:
        return;
    L113:
        if (r36 != Composer.Companion.getEmpty()) goto L115;
    L109:
        r112 = false;
        goto L110
    L93:
        r6 = 0.0f;
        goto L95
    L90:
        r111 = -1;
        goto L91
    L83:
        r1 = 0.8f;
        goto L85
    L74:
        r12 = 0.8f;
        goto L76
    L119:
        r13.skipToGroupEnd();
        r37 = r8;
        goto L120
    L60:
        r9 = false;
        goto L62
    L51:
        if ((r28 & 24576) != 0) goto L58;
        if (r13.changedInstance(r26) == false) goto L55;
        int r39 = 16384;
    L56:
        r4 = r4 | r39;
        goto L58
    L55:
        r39 = 8192;
        goto L56
    L40:
        if ((r28 & 3072) != 0) goto L46;
        r8 = r25;
        if (r13.changed(r8) == false) goto L44;
        int r40 = 2048;
    L45:
        r4 = r4 | r40;
        goto L48
    L44:
        r40 = 1024;
        goto L45
    L30:
        if ((r28 & 384) != 0) goto L36;
        if (r13.changed(r24) == false) goto L34;
        int r41 = 256;
    L35:
        r4 = r4 | r41;
        goto L36
    L34:
        r41 = 128;
        goto L35
    L20:
        if ((r28 & 48) != 0) goto L27;
        if (r13.changed(r23) == false) goto L24;
        int r42 = 32;
    L25:
        r4 = r4 | r42;
        goto L27
    L24:
        r42 = 16;
        goto L25
    L6:
        if ((r28 & 6) == 0) goto L8;
        r4 = r28;
        goto L17
    L8:
        if ((r28 & 8) != 0) goto L10;
        boolean r43 = r13.changed(r22);
    L11:
        if (r43 == false) goto L13;
        int r44 = 4;
    L14:
        r4 = r44 | r28;
        goto L17
    L13:
        r44 = 2;
        goto L14
    L10:
        r43 = r13.changedInstance(r22);
        goto L11
    }

    private static final Unit DropdownMenuContent$lambda$5$lambda$4(MutableState r1, State r2, State r3, GraphicsLayerScope r4) {
        r4.setScaleX(DropdownMenuContent$lambda$1(r2));
        r4.setScaleY(DropdownMenuContent$lambda$1(r2));
        r4.setAlpha(DropdownMenuContent$lambda$3(r3));
        r4.setTransformOrigin-__ExYCQ(((TransformOrigin) r1.getValue()).unbox-impl());
        return Unit.INSTANCE;
    }

    public static final void DropdownMenuItemContent(final Function0<Unit> r21, Modifier r22, boolean r23, PaddingValues r24, MutableInteractionSource r25, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r26, Composer r27, final int r28, final int r29) {
        Composer r1 = r27.startRestartGroup(-674391690);
        ComposerKt.sourceInformation(r1, "C(DropdownMenuItemContent)N(onClick,modifier,enabled,contentPadding,interactionSource,content)230@9650L1031:Menu.kt#jmzs0o");
        if ((r29 & 1) == 0) goto L5;
        int r2 = r28 | 6;
        Function0<Unit> r14 = r21;
    L13:
        int r3 = r29 & 2;
        if (r3 == 0) goto L17;
        r2 = r2 | 48;
    L23:
        Modifier r4 = r22;
    L24:
        int r5 = r29 & 4;
        if (r5 == 0) goto L28;
        r2 = r2 | 384;
    L35:
        int r9 = r29 & 8;
        if (r9 == 0) goto L39;
        r2 = r2 | 3072;
    L45:
        PaddingValues r10 = r24;
    L46:
        int r11 = r29 & 16;
        if (r11 == 0) goto L50;
        r2 = r2 | 24576;
    L58:
        if ((r29 & 32) == 0) goto L61;
        r2 = r2 | 196608;
    L68:
        if ((74899 & r2) == 74898) goto L70;
        boolean r13 = true;
    L72:
        if (r1.shouldExecute(r13, r2 & 1) == false) goto L106;
        if (r3 == 0) goto L75;
        Modifier r8 = (Modifier) Modifier.Companion;
    L77:
        if (r5 == 0) goto L79;
        final boolean r12 = true;
    L80:
        if (r9 == 0) goto L82;
        final PaddingValues r6 = MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
    L84:
        if (r11 == 0) goto L86;
        MutableInteractionSource r15 = null;
    L88:
        if (ComposerKt.isTraceInProgress() == false) goto L90;
        ComposerKt.traceEventStart(-674391690, r2, -1, "androidx.compose.material.DropdownMenuItemContent (Menu.kt:228)");
    L90:
        Modifier r7 = PaddingKt.padding(SizeKt.m1087sizeInqDBjuR0$default(SizeKt.fillMaxWidth$default(ClickableKt.m388clickableO2vRcR0$default(r8, r15, RippleKt.m2463rippleH2RKhps$default(true, 0.0f, 0, 6, null), r12, null, null, r14, 24, null), 0.0f, 1, null), DropdownMenuItemDefaultMinWidth, DropdownMenuItemDefaultMinHeight, DropdownMenuItemDefaultMaxWidth, 0.0f, 8, null), r6);
        Alignment.Vertical r16 = Alignment.Companion.getCenterVertically();
        ComposerKt.sourceInformationMarkerStart(r1, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
        MeasurePolicy r17 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), r16, r1, 48);
        ComposerKt.sourceInformationMarkerStart(r1, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r0 = ComposablesKt.getCurrentCompositeKeyHash(r1, 0);
        CompositionLocalMap r18 = r1.getCurrentCompositionLocalMap();
        Modifier r19 = ComposedModifierKt.materializeModifier(r1, r7);
        Function0 r110 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r1, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r1.getApplier() instanceof Applier) == true) goto L93;
        ComposablesKt.invalidApplier();
    L93:
        r1.startReusableNode();
        if (r1.getInserting() == false) goto L96;
        r1.createNode(r110);
    L97:
        Composer r111 = Updater.constructor-impl(r1);
        Updater.set-impl(r111, r17, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r111, r18, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r20 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r111.getInserting() == false) goto L100;
    L101:
        r111.updateRememberedValue(Integer.valueOf(r0));
        r111.apply(Integer.valueOf(r0), r20);
    L102:
        Updater.set-impl(r111, r19, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r1, -407735110, "C101@5232L9:Row.kt#2w3rfo");
        final RowScopeInstance r30 = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r1, -575380304, "C249@10425L10,250@10483L192,250@10444L231:Menu.kt#jmzs0o");
        TextKt.ProvideTextStyle(MaterialTheme.INSTANCE.getTypography(r1, 6).getSubtitle1(), ComposableLambdaKt.rememberComposableLambda(-77738101, true, new MenuKt$DropdownMenuItemContent$1$1(r12, r26, r30), r1, 54), r1, 48);
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        r1.endNode();
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        if (ComposerKt.isTraceInProgress() == false) goto L105;
        ComposerKt.traceEventEnd();
    L105:
        final Modifier r31 = r8;
        final MutableInteractionSource r32 = r15;
        final boolean r33 = r12;
    L107:
        ScopeUpdateScope r34 = r1.endRestartGroup();
        if (r34 == null) goto L111;
        r34.updateScope(new MenuKt$$ExternalSyntheticLambda0(r21, r31, r33, r6, r32, r26, r28, r29));
        return;
    L111:
        return;
    L100:
        if (Intrinsics.areEqual(r111.rememberedValue(), Integer.valueOf(r0)) == true) goto L102;
    L96:
        r1.useNode();
        goto L97
    L86:
        r15 = r25;
        goto L88
    L82:
        r6 = r10;
        goto L84
    L79:
        r12 = r23;
        goto L80
    L75:
        r8 = r4;
        goto L77
    L106:
        r1.skipToGroupEnd();
        r33 = r23;
        r32 = r25;
        r31 = r4;
        r6 = r10;
        goto L107
    L70:
        r13 = false;
        goto L72
    L61:
        if ((r28 & 196608) != 0) goto L68;
        if (r1.changedInstance(r26) == false) goto L65;
        int r112 = 131072;
    L66:
        r2 = r2 | r112;
        goto L68
    L65:
        r112 = 65536;
        goto L66
    L50:
        if ((r28 & 24576) != 0) goto L58;
        if (r1.changed(r25) == false) goto L54;
        int r113 = 16384;
    L55:
        r2 = r2 | r113;
        goto L58
    L54:
        r113 = 8192;
        goto L55
    L39:
        if ((r28 & 3072) != 0) goto L45;
        r10 = r24;
        if (r1.changed(r10) == false) goto L43;
        int r114 = 2048;
    L44:
        r2 = r2 | r114;
        goto L46
    L43:
        r114 = 1024;
        goto L44
    L28:
        if ((r28 & 384) != 0) goto L35;
        if (r1.changed(r23) == false) goto L32;
        int r35 = 256;
    L33:
        r2 = r2 | r35;
        goto L35
    L32:
        r35 = 128;
        goto L33
    L17:
        if ((r28 & 48) != 0) goto L23;
        r4 = r22;
        if (r1.changed(r4) == false) goto L21;
        int r36 = 32;
    L22:
        r2 = r2 | r36;
        goto L24
    L21:
        r36 = 16;
        goto L22
    L5:
        r14 = r21;
        if ((r28 & 6) == 0) goto L8;
        r2 = r28;
        goto L13
    L8:
        if (r1.changedInstance(r14) == false) goto L10;
        int r37 = 4;
    L11:
        r2 = r37 | r28;
        goto L13
    L10:
        r37 = 2;
        goto L11
    }

    public static final float getMenuVerticalMargin() {
        return MenuVerticalMargin;
    }

    public static final float getDropdownMenuVerticalPadding() {
        return DropdownMenuVerticalPadding;
    }

    public static final long calculateTransformOrigin(IntRect r5, IntRect r6) {
        float r2 = 1.0f;
        if (r6.getLeft() < r5.getRight()) goto L6;
    L4:
        float r0 = 0.0f;
    L13:
        if (r6.getTop() < r5.getBottom()) goto L16;
    L14:
        r2 = 0.0f;
    L23:
        return TransformOriginKt.TransformOrigin(r0, r2);
    L16:
        if (r6.getBottom() <= r5.getTop()) goto L23;
        if (r6.getHeight() == 0) goto L14;
        r2 = (((Math.max(r5.getTop(), r6.getTop()) + Math.min(r5.getBottom(), r6.getBottom())) / 2) - r6.getTop()) / r6.getHeight();
        goto L23
    L6:
        if (r6.getRight() > r5.getLeft()) goto L9;
        r0 = 1.0f;
        goto L13
    L9:
        if (r6.getWidth() == 0) goto L4;
        r0 = (((Math.max(r5.getLeft(), r6.getLeft()) + Math.min(r5.getRight(), r6.getRight())) / 2) - r6.getLeft()) / r6.getWidth();
        goto L13
    }

    private static final float DropdownMenuContent$lambda$1(State<Float> r0) {
        return ((Number) r0.getValue()).floatValue();
    }

    private static final float DropdownMenuContent$lambda$3(State<Float> r0) {
        return ((Number) r0.getValue()).floatValue();
    }

    static {
        float r0 = 8;
        MenuElevation = Dp.constructor-impl(r0);
        float r1 = 48;
        MenuVerticalMargin = Dp.constructor-impl(r1);
        DropdownMenuItemHorizontalPadding = Dp.constructor-impl(16);
        DropdownMenuVerticalPadding = Dp.constructor-impl(r0);
        DropdownMenuItemDefaultMinWidth = Dp.constructor-impl(112);
        DropdownMenuItemDefaultMaxWidth = Dp.constructor-impl(280);
        DropdownMenuItemDefaultMinHeight = Dp.constructor-impl(r1);
    }
}
