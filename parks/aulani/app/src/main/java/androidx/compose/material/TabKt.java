package androidx.compose.material;

import androidx.compose.animation.ColorVectorConverterKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Tab.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000n\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0087\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\n2\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u007f\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\n2\u0011\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\n2\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aw\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\u0017¢\u0006\u0002\b\n¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a:\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\nH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a7\u0010!\u001a\u00020\u00012\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\n2\u0013\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\nH\u0003¢\u0006\u0002\u0010\"\u001a\u001c\u0010#\u001a\u00020\u0001*\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0002\u001aD\u0010)\u001a\u00020\u0001*\u00020$2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020&2\u0006\u0010-\u001a\u00020&2\u0006\u0010.\u001a\u00020(2\u0006\u0010'\u001a\u00020(2\u0006\u0010/\u001a\u00020(2\u0006\u00100\u001a\u00020(H\u0002\"\u0010\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0004\n\u0002\u00103\"\u0010\u00104\u001a\u000202X\u0082\u0004¢\u0006\u0004\n\u0002\u00103\"\u000e\u00105\u001a\u00020(X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00106\u001a\u00020(X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00107\u001a\u00020(X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u00108\u001a\u000202X\u0082\u0004¢\u0006\u0004\n\u0002\u00103\"\u0010\u00109\u001a\u000202X\u0082\u0004¢\u0006\u0004\n\u0002\u00103\"\u0010\u0010:\u001a\u000202X\u0082\u0004¢\u0006\u0004\n\u0002\u00103\"\u0010\u0010;\u001a\u00020<X\u0082\u0004¢\u0006\u0004\n\u0002\u0010=\"\u0010\u0010>\u001a\u000202X\u0082\u0004¢\u0006\u0004\n\u0002\u00103¨\u0006?²\u0006\n\u0010@\u001a\u00020\u000fX\u008a\u0084\u0002"}, d2 = {"Tab", "", "selected", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "text", "Landroidx/compose/runtime/Composable;", "icon", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "selectedContentColor", "Landroidx/compose/ui/graphics/Color;", "unselectedContentColor", "Tab-0nD-MI0", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/MutableInteractionSource;JJLandroidx/compose/runtime/Composer;II)V", "LeadingIconTab", "LeadingIconTab-0nD-MI0", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;JJLandroidx/compose/runtime/Composer;II)V", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "Tab-EVJuX4I", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "TabTransition", "activeColor", "inactiveColor", "TabTransition-Klgx-Pg", "(JJZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "TabBaselineLayout", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "placeTextOrIcon", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "textOrIconPlaceable", "Landroidx/compose/ui/layout/Placeable;", "tabHeight", "", "placeTextAndIcon", "density", "Landroidx/compose/ui/unit/Density;", "textPlaceable", "iconPlaceable", "tabWidth", "firstBaseline", "lastBaseline", "SmallTabHeight", "Landroidx/compose/ui/unit/Dp;", "F", "LargeTabHeight", "TabFadeInAnimationDuration", "TabFadeInAnimationDelay", "TabFadeOutAnimationDuration", "HorizontalTextPadding", "SingleLineTextBaselineWithIcon", "DoubleLineTextBaselineWithIcon", "IconDistanceFromBaseline", "Landroidx/compose/ui/unit/TextUnit;", "J", "TextDistanceFromLeadingIcon", "material", "color"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TabKt {
    private static final float DoubleLineTextBaselineWithIcon = 0.0f;
    private static final float HorizontalTextPadding = 0.0f;
    private static final long IconDistanceFromBaseline = 0;
    private static final float LargeTabHeight = 0.0f;
    private static final float SingleLineTextBaselineWithIcon = 0.0f;
    private static final float SmallTabHeight = 0.0f;
    private static final int TabFadeInAnimationDelay = 100;
    private static final int TabFadeInAnimationDuration = 150;
    private static final int TabFadeOutAnimationDuration = 100;
    private static final float TextDistanceFromLeadingIcon = 0.0f;

    public static /* synthetic */ Unit $r8$lambda$ALaDGHuVI5a265ZISFzHubH__Ac(Function2 r0, Function2 r1, int r2, Composer r3, int r4) {
        return TabBaselineLayout$lambda$11(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ Unit $r8$lambda$Ke34_btbGoOKlkvJXEJqsdvmfCk(boolean r0, Function0 r1, Modifier r2, boolean r3, MutableInteractionSource r4, long r5, long r7, Function3 r9, int r10, int r11, Composer r12, int r13) {
        return Tab_EVJuX4I$lambda$3(r0, r1, r2, r3, r4, r5, r7, r9, r10, r11, r12, r13);
    }

    public static /* synthetic */ Unit $r8$lambda$RKhzLdfIDC93BNyxbLtxcfTLayY(boolean r0, Function0 r1, Function2 r2, Function2 r3, Modifier r4, boolean r5, MutableInteractionSource r6, long r7, long r9, int r11, int r12, Composer r13, int r14) {
        return LeadingIconTab_0nD_MI0$lambda$2(r0, r1, r2, r3, r4, r5, r6, r7, r9, r11, r12, r13, r14);
    }

    public static /* synthetic */ Unit $r8$lambda$c2aT2FXiFdsH_BUh8rv7L3XyX1M(boolean r0, Function0 r1, Modifier r2, boolean r3, Function2 r4, Function2 r5, MutableInteractionSource r6, long r7, long r9, int r11, int r12, Composer r13, int r14) {
        return Tab_0nD_MI0$lambda$1(r0, r1, r2, r3, r4, r5, r6, r7, r9, r11, r12, r13, r14);
    }

    public static /* synthetic */ Unit $r8$lambda$lMMxAT4m7RjHO9EQFgTe50HTtoE(long r0, long r2, boolean r4, Function2 r5, int r6, Composer r7, int r8) {
        return TabTransition_Klgx_Pg$lambda$6(r0, r2, r4, r5, r6, r7, r8);
    }

    private static final Unit LeadingIconTab_0nD_MI0$lambda$2(boolean r15, Function0 r16, Function2 r17, Function2 r18, Modifier r19, boolean r20, MutableInteractionSource r21, long r22, long r24, int r26, int r27, Composer r28, int r29) {
        m2540LeadingIconTab0nDMI0(r15, r16, r17, r18, r19, r20, r21, r22, r24, r28, RecomposeScopeImplKt.updateChangedFlags(r26 | 1), r27);
        return Unit.INSTANCE;
    }

    private static final Unit TabBaselineLayout$lambda$11(Function2 r0, Function2 r1, int r2, Composer r3, int r4) {
        TabBaselineLayout(r0, r1, r3, RecomposeScopeImplKt.updateChangedFlags(r2 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit TabTransition_Klgx_Pg$lambda$6(long r8, long r10, boolean r12, Function2 r13, int r14, Composer r15, int r16) {
        m2543TabTransitionKlgxPg(r8, r10, r12, r13, r15, RecomposeScopeImplKt.updateChangedFlags(r14 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit Tab_0nD_MI0$lambda$1(boolean r15, Function0 r16, Modifier r17, boolean r18, Function2 r19, Function2 r20, MutableInteractionSource r21, long r22, long r24, int r26, int r27, Composer r28, int r29) {
        m2541Tab0nDMI0(r15, r16, r17, r18, r19, r20, r21, r22, r24, r28, RecomposeScopeImplKt.updateChangedFlags(r26 | 1), r27);
        return Unit.INSTANCE;
    }

    private static final Unit Tab_EVJuX4I$lambda$3(boolean r14, Function0 r15, Modifier r16, boolean r17, MutableInteractionSource r18, long r19, long r21, Function3 r23, int r24, int r25, Composer r26, int r27) {
        m2542TabEVJuX4I(r14, r15, r16, r17, r18, r19, r21, r23, r26, RecomposeScopeImplKt.updateChangedFlags(r24 | 1), r25);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$TabBaselineLayout(Function2 r0, Function2 r1, Composer r2, int r3) {
        TabBaselineLayout(r0, r1, r2, r3);
    }

    public static final /* synthetic */ float access$getHorizontalTextPadding$p() {
        return HorizontalTextPadding;
    }

    public static final /* synthetic */ float access$getLargeTabHeight$p() {
        return LargeTabHeight;
    }

    public static final /* synthetic */ float access$getSmallTabHeight$p() {
        return SmallTabHeight;
    }

    public static final /* synthetic */ float access$getTextDistanceFromLeadingIcon$p() {
        return TextDistanceFromLeadingIcon;
    }

    public static final /* synthetic */ void access$placeTextAndIcon(Placeable.PlacementScope r0, Density r1, Placeable r2, Placeable r3, int r4, int r5, int r6, int r7) {
        placeTextAndIcon(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    public static final /* synthetic */ void access$placeTextOrIcon(Placeable.PlacementScope r0, Placeable r1, int r2) {
        placeTextOrIcon(r0, r1, r2);
    }

    /* JADX INFO: renamed from: Tab-0nD-MI0, reason: not valid java name */
    public static final void m2541Tab0nDMI0(final boolean r27, final Function0<Unit> r28, Modifier r29, boolean r30, Function2<? super Composer, ? super Integer, Unit> r31, Function2<? super Composer, ? super Integer, Unit> r32, MutableInteractionSource r33, long r34, long r36, Composer r38, final int r39, final int r40) {
        Composer r1 = r38.startRestartGroup(-610760526);
        ComposerKt.sourceInformation(r1, "C(Tab)N(selected,onClick,modifier,enabled,text,icon,interactionSource,selectedContentColor:c#ui.graphics.Color,unselectedContentColor:c#ui.graphics.Color)113@4852L65,105@4682L235:Tab.kt#jmzs0o");
        if ((r40 & 1) == 0) goto L5;
        int r2 = r39 | 6;
        boolean r14 = r27;
    L14:
        if ((r40 & 2) == 0) goto L16;
        r2 = r2 | 48;
        Function0<Unit> r15 = r28;
    L23:
        int r3 = r40 & 4;
        if (r3 == 0) goto L27;
        r2 = r2 | 384;
    L33:
        Modifier r4 = r29;
    L34:
        int r5 = r40 & 8;
        if (r5 == 0) goto L38;
        r2 = r2 | 3072;
    L44:
        boolean r6 = r30;
    L45:
        int r7 = r40 & 16;
        if (r7 == 0) goto L49;
        r2 = r2 | 24576;
    L55:
        final Function2<? super Composer, ? super Integer, Unit> r8 = r31;
    L56:
        int r9 = r40 & 32;
        if (r9 == 0) goto L60;
        r2 = r2 | 196608;
    L66:
        final Function2<? super Composer, ? super Integer, Unit> r10 = r32;
    L67:
        int r11 = r40 & 64;
        if (r11 == 0) goto L71;
        r2 = r2 | 1572864;
    L77:
        int r17 = 12582912;
        if ((r39 & 12582912) == 0) goto L80;
        int r0 = r2;
        int r310 = r3;
    L89:
        if ((r39 & 100663296) != 0) goto L98;
        int r18 = r0;
        if ((r40 & 256) == 0) goto L93;
    L95:
        int r12 = 33554432;
    L96:
        r0 = r18 | r12;
        goto L98
    L93:
        if (r1.changed(r36) == false) goto L95;
        r12 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L98:
        int r19 = r0;
        if ((r19 & 38347923) == 38347922) goto L101;
        boolean r13 = true;
    L103:
        if (r1.shouldExecute(r13, r19 & 1) == false) goto L148;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "95@4304L7,96@4396L6");
        final Function2 r20 = null;
        if ((r39 & 1) != 0) goto L107;
    L117:
        if (r310 == 0) goto L119;
        r4 = (Modifier) Modifier.Companion;
    L119:
        if (r5 == 0) goto L121;
        r6 = true;
    L121:
        if (r7 == 0) goto L123;
        r8 = null;
    L123:
        if (r9 == 0) goto L125;
        r10 = null;
    L125:
        if (r11 == 0) goto L127;
        MutableInteractionSource r16 = null;
    L129:
        if ((r40 & 128) == 0) goto L131;
        CompositionLocal r21 = ContentColorKt.getLocalContentColor();
        ComposerKt.sourceInformationMarkerStart(r1, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r22 = r1.consume(r21);
        ComposerKt.sourceInformationMarkerEnd(r1);
        long r23 = ((Color) r22).unbox-impl();
        r19 = r19 & (-29360129);
    L133:
        if ((r40 & 256) == 0) goto L135;
        long r210 = r23;
        long r24 = r210;
        int r25 = r19 & (-234881025);
        long r26 = Color.copy-wmQWz5c$default(r210, ContentAlpha.INSTANCE.getMedium(r1, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L136:
        boolean r110 = r6;
        long r111 = r24;
    L137:
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L141;
        ComposerKt.traceEventStart(-610760526, r25, -1, "androidx.compose.material.Tab (Tab.kt:97)");
    L141:
        if (r8 != null) goto L143;
        r1.startReplaceGroup(-1684864799);
    L144:
        r1.endReplaceGroup();
        int r35 = ((((r25 & 14) | r17) | (r25 & 112)) | (r25 & 896)) | (r25 & 7168);
        int r37 = r25 >> 6;
        Composer r211 = r1;
        Modifier r112 = r4;
        m2542TabEVJuX4I(r14, r15, r112, r110, r16, r111, r26, ComposableLambdaKt.rememberComposableLambda(-1088373601, true, new TabKt$Tab$1(r20, r10), r1, 54), r211, (((57344 & r37) | r35) | (458752 & r37)) | (r37 & 3670016), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L147;
        ComposerKt.traceEventEnd();
    L147:
        final Function2<? super Composer, ? super Integer, Unit> r41 = r8;
        final Function2<? super Composer, ? super Integer, Unit> r42 = r10;
        final Modifier r43 = r112;
        final boolean r44 = r110;
        final MutableInteractionSource r45 = r16;
        final long r46 = r111;
        final long r113 = r26;
    L149:
        ScopeUpdateScope r114 = r211.endRestartGroup();
        if (r114 == null) goto L153;
        r114.updateScope(new TabKt$$ExternalSyntheticLambda2(r27, r28, r43, r44, r41, r42, r45, r46, r113, r39, r40));
        return;
    L153:
        return;
    L143:
        r1.startReplaceGroup(-1684864798);
        ComposerKt.sourceInformation(r1, "*100@4501L166");
        r20 = (Function2) ComposableLambdaKt.rememberComposableLambda(1101313667, true, new TabKt$Tab$styledText$1$1(r8), r1, 54);
        goto L144
    L135:
        r24 = r23;
        r26 = r36;
        r25 = r19;
        goto L136
    L131:
        r23 = r34;
        goto L133
    L127:
        r16 = r33;
        goto L129
    L107:
        if (r1.getDefaultsInvalid() == true) goto L117;
        r1.skipToGroupEnd();
        if ((r40 & 128) == 0) goto L112;
        r25 = r19 & (-29360129);
    L114:
        if ((r40 & 256) == 0) goto L116;
        r25 = r25 & (-234881025);
    L116:
        r16 = r33;
        r26 = r36;
        r17 = 12582912;
        r110 = r6;
        r111 = r34;
        goto L137
    L112:
        r25 = r19;
        goto L114
    L148:
        r211 = r1;
        r211.skipToGroupEnd();
        r45 = r33;
        r43 = r4;
        r44 = r6;
        r41 = r8;
        r42 = r10;
        r46 = r34;
        r113 = r36;
        goto L149
    L101:
        r13 = false;
        goto L103
    L80:
        if ((r40 & 128) != 0) goto L84;
        int r47 = r2;
        r310 = r3;
        if (r1.changed(r34) == false) goto L85;
        int r115 = 8388608;
    L86:
        r0 = r47 | r115;
    L85:
        r115 = 4194304;
        goto L86
    L84:
        r47 = r2;
        r310 = r3;
        goto L85
    L71:
        if ((r39 & 1572864) != 0) goto L77;
        if (r1.changed(r33) == false) goto L75;
        int r116 = 1048576;
    L76:
        r2 = r2 | r116;
        goto L77
    L75:
        r116 = 524288;
        goto L76
    L60:
        if ((196608 & r39) != 0) goto L66;
        r10 = r32;
        if (r1.changedInstance(r10) == false) goto L64;
        int r117 = 131072;
    L65:
        r2 = r2 | r117;
        goto L67
    L64:
        r117 = 65536;
        goto L65
    L49:
        if ((r39 & 24576) != 0) goto L55;
        r8 = r31;
        if (r1.changedInstance(r8) == false) goto L53;
        int r48 = 16384;
    L54:
        r2 = r2 | r48;
        goto L56
    L53:
        r48 = 8192;
        goto L54
    L38:
        if ((r39 & 3072) != 0) goto L44;
        r6 = r30;
        if (r1.changed(r6) == false) goto L42;
        int r49 = 2048;
    L43:
        r2 = r2 | r49;
        goto L45
    L42:
        r49 = 1024;
        goto L43
    L27:
        if ((r39 & 384) != 0) goto L33;
        r4 = r29;
        if (r1.changed(r4) == false) goto L31;
        int r50 = 256;
    L32:
        r2 = r2 | r50;
        goto L34
    L31:
        r50 = 128;
        goto L32
    L16:
        r15 = r28;
        if ((r39 & 48) != 0) goto L23;
        if (r1.changedInstance(r15) == false) goto L21;
        int r51 = 32;
    L22:
        r2 = r2 | r51;
        goto L23
    L21:
        r51 = 16;
        goto L22
    L5:
        r14 = r27;
        if ((r39 & 6) == 0) goto L8;
        r2 = r39;
        goto L14
    L8:
        if (r1.changed(r14) == false) goto L10;
        int r52 = 4;
    L11:
        r2 = r52 | r39;
        goto L14
    L10:
        r52 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: LeadingIconTab-0nD-MI0, reason: not valid java name */
    public static final void m2540LeadingIconTab0nDMI0(final boolean r28, final Function0<Unit> r29, final Function2<? super Composer, ? super Integer, Unit> r30, final Function2<? super Composer, ? super Integer, Unit> r31, Modifier r32, boolean r33, MutableInteractionSource r34, long r35, long r37, Composer r39, final int r40, final int r41) {
        Composer r1 = r39.startRestartGroup(-524682663);
        ComposerKt.sourceInformation(r1, "C(LeadingIconTab)N(selected,onClick,text,icon,modifier,enabled,interactionSource,selectedContentColor:c#ui.graphics.Color,unselectedContentColor:c#ui.graphics.Color)165@7275L921,165@7205L991:Tab.kt#jmzs0o");
        if ((r41 & 1) == 0) goto L5;
        int r2 = r40 | 6;
        final boolean r5 = r28;
    L14:
        if ((r41 & 2) == 0) goto L16;
        r2 = r2 | 48;
        final Function0<Unit> r9 = r29;
    L24:
        if ((r41 & 4) == 0) goto L27;
        r2 = r2 | 384;
    L35:
        if ((r41 & 8) == 0) goto L38;
        r2 = r2 | 3072;
    L44:
        Function2<? super Composer, ? super Integer, Unit> r4 = r31;
    L45:
        int r6 = r41 & 16;
        if (r6 == 0) goto L49;
        r2 = r2 | 24576;
    L55:
        Modifier r7 = r32;
    L56:
        int r8 = r41 & 32;
        if (r8 == 0) goto L60;
        r2 = r2 | 196608;
    L66:
        boolean r10 = r33;
    L67:
        int r11 = r41 & 64;
        if (r11 == 0) goto L71;
        r2 = r2 | 1572864;
    L77:
        MutableInteractionSource r14 = r34;
    L79:
        if ((12582912 & r40) != 0) goto L87;
        int r310 = r2;
        if ((r41 & 128) == 0) goto L83;
    L85:
        int r15 = 4194304;
    L86:
        int r16 = r310 | r15;
    L89:
        if ((r40 & 100663296) != 0) goto L99;
        if ((r41 & 256) == 0) goto L93;
    L95:
        int r0 = 33554432;
    L96:
        r16 = r16 | r0;
        goto L99
    L93:
        if (r1.changed(r37) == false) goto L95;
        r0 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L99:
        if ((38347923 & r16) == 38347922) goto L101;
        boolean r3 = true;
    L103:
        if (r1.shouldExecute(r3, r16 & 1) == false) goto L138;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "157@6806L7,158@6898L6");
        if ((r40 & 1) != 0) goto L107;
    L118:
        if (r6 == 0) goto L120;
        r7 = (Modifier) Modifier.Companion;
    L120:
        if (r8 == 0) goto L122;
        r10 = true;
    L122:
        if (r11 == 0) goto L125;
        r14 = null;
    L125:
        if ((r41 & 128) == 0) goto L127;
        CompositionLocal r12 = ContentColorKt.getLocalContentColor();
        ComposerKt.sourceInformationMarkerStart(r1, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r13 = r1.consume(r12);
        ComposerKt.sourceInformationMarkerEnd(r1);
        r16 = r16 & (-29360129);
        long r20 = ((Color) r13).unbox-impl();
    L129:
        if ((r41 & 256) != 0) goto L130;
    L116:
        long r17 = r37;
    L117:
        final boolean r18 = r10;
        final MutableInteractionSource r19 = r14;
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L134;
        ComposerKt.traceEventStart(-524682663, r16, -1, "androidx.compose.material.LeadingIconTab (Tab.kt:159)");
    L134:
        final IndicationNodeFactory r21 = RippleKt.m2463rippleH2RKhps$default(true, 0.0f, r20, 2, null);
        final Modifier r110 = r7;
        final Function2<? super Composer, ? super Integer, Unit> r111 = r4;
        int r22 = r16 >> 21;
        int r23 = (r16 << 6) & 896;
        long r36 = r17;
        long r38 = r20;
        m2543TabTransitionKlgxPg(r38, r36, r28, ComposableLambdaKt.rememberComposableLambda(-1415722219, true, new TabKt$LeadingIconTab$1(r110, r5, r19, r21, r18, r9, r111, r30), r1, 54), r1, r23 | ((r22 & 112) | ((r22 & 14) | 3072)));
        Composer r24 = r1;
        if (ComposerKt.isTraceInProgress() == false) goto L137;
        ComposerKt.traceEventEnd();
    L137:
        final Modifier r25 = r110;
        final MutableInteractionSource r26 = r19;
        final boolean r27 = r18;
        final long r112 = r17;
        final long r42 = r20;
    L139:
        ScopeUpdateScope r113 = r24.endRestartGroup();
        if (r113 == null) goto L143;
        r113.updateScope(new TabKt$$ExternalSyntheticLambda3(r28, r29, r30, r31, r25, r27, r26, r42, r112, r40, r41));
        return;
    L143:
        return;
    L130:
        r17 = Color.copy-wmQWz5c$default(r20, ContentAlpha.INSTANCE.getMedium(r1, 6), 0.0f, 0.0f, 0.0f, 14, null);
        r16 = r16 & (-234881025);
        goto L117
    L127:
        r20 = r35;
        goto L129
    L107:
        if (r1.getDefaultsInvalid() == true) goto L118;
        r1.skipToGroupEnd();
        if ((r41 & 128) == 0) goto L113;
        r16 = r16 & (-29360129);
    L113:
        if ((r41 & 256) == 0) goto L115;
        r16 = r16 & (-234881025);
    L115:
        r20 = r35;
        goto L116
    L138:
        r24 = r1;
        r24.skipToGroupEnd();
        r42 = r35;
        r25 = r7;
        r27 = r10;
        r26 = r14;
        r112 = r37;
        goto L139
    L101:
        r3 = false;
        goto L103
    L83:
        if (r1.changed(r35) == false) goto L85;
        r15 = 8388608;
        goto L86
    L87:
        r16 = r2;
        goto L89
    L71:
        if ((1572864 & r40) != 0) goto L77;
        r14 = r34;
        if (r1.changed(r14) == false) goto L75;
        int r114 = 1048576;
    L76:
        r2 = r2 | r114;
        goto L79
    L75:
        r114 = 524288;
        goto L76
    L60:
        if ((196608 & r40) != 0) goto L66;
        r10 = r33;
        if (r1.changed(r10) == false) goto L64;
        int r115 = 131072;
    L65:
        r2 = r2 | r115;
        goto L67
    L64:
        r115 = 65536;
        goto L65
    L49:
        if ((r40 & 24576) != 0) goto L55;
        r7 = r32;
        if (r1.changed(r7) == false) goto L53;
        int r43 = 16384;
    L54:
        r2 = r2 | r43;
        goto L56
    L53:
        r43 = 8192;
        goto L54
    L38:
        if ((r40 & 3072) != 0) goto L44;
        r4 = r31;
        if (r1.changedInstance(r4) == false) goto L42;
        int r44 = 2048;
    L43:
        r2 = r2 | r44;
        goto L45
    L42:
        r44 = 1024;
        goto L43
    L27:
        if ((r40 & 384) != 0) goto L35;
        if (r1.changedInstance(r30) == false) goto L31;
        int r45 = 256;
    L32:
        r2 = r2 | r45;
        goto L35
    L31:
        r45 = 128;
        goto L32
    L16:
        r9 = r29;
        if ((r40 & 48) != 0) goto L24;
        if (r1.changedInstance(r9) == false) goto L21;
        int r46 = 32;
    L22:
        r2 = r2 | r46;
        goto L24
    L21:
        r46 = 16;
        goto L22
    L5:
        r5 = r28;
        if ((r40 & 6) == 0) goto L8;
        r2 = r40;
        goto L14
    L8:
        if (r1.changed(r5) == false) goto L10;
        int r47 = 4;
    L11:
        r2 = r47 | r40;
        goto L14
    L10:
        r47 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: Tab-EVJuX4I, reason: not valid java name */
    public static final void m2542TabEVJuX4I(final boolean r29, final Function0<Unit> r30, Modifier r31, boolean r32, MutableInteractionSource r33, long r34, long r36, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r38, Composer r39, final int r40, final int r41) {
        Composer r7 = r39.startRestartGroup(-1847932236);
        ComposerKt.sourceInformation(r7, "C(Tab)N(selected,onClick,modifier,enabled,interactionSource,selectedContentColor:c#ui.graphics.Color,unselectedContentColor:c#ui.graphics.Color,content)235@10460L602,235@10390L672:Tab.kt#jmzs0o");
        if ((r41 & 1) == 0) goto L5;
        int r1 = r40 | 6;
        boolean r5 = r29;
    L14:
        if ((r41 & 2) == 0) goto L17;
        r1 = r1 | 48;
    L24:
        int r3 = r41 & 4;
        if (r3 == 0) goto L28;
        r1 = r1 | 384;
    L34:
        final Modifier r4 = r31;
    L35:
        int r6 = r41 & 8;
        if (r6 == 0) goto L39;
        r1 = r1 | 3072;
    L45:
        final boolean r8 = r32;
    L46:
        int r9 = r41 & 16;
        if (r9 == 0) goto L50;
        r1 = r1 | 24576;
    L56:
        MutableInteractionSource r10 = r33;
    L58:
        if ((196608 & r40) == 0) goto L60;
        long r13 = r34;
    L69:
        if ((1572864 & r40) != 0) goto L77;
        int r310 = r1;
        if ((r41 & 64) == 0) goto L73;
    L75:
        int r16 = 524288;
    L76:
        int r17 = r310 | r16;
    L79:
        if ((r41 & 128) == 0) goto L82;
        r17 = r17 | 12582912;
    L88:
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r15 = r38;
    L90:
        if ((r17 & 4793491) == 4793490) goto L92;
        boolean r0 = true;
    L94:
        if (r7.shouldExecute(r0, r17 & 1) == false) goto L128;
        r7.startDefaults();
        ComposerKt.sourceInformation(r7, "226@9945L7,227@10037L6");
        if ((r40 & 1) != 0) goto L98;
    L107:
        if (r3 == 0) goto L109;
        r4 = (Modifier) Modifier.Companion;
    L109:
        if (r6 == 0) goto L111;
        r8 = true;
    L111:
        if (r9 == 0) goto L114;
        r10 = null;
    L114:
        if ((r41 & 32) == 0) goto L116;
        CompositionLocal r2 = ContentColorKt.getLocalContentColor();
        ComposerKt.sourceInformationMarkerStart(r7, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r11 = r7.consume(r2);
        ComposerKt.sourceInformationMarkerEnd(r7);
        r13 = ((Color) r11).unbox-impl();
        r17 = r17 & (-458753);
    L116:
        long r19 = r13;
        if ((r41 & 64) == 0) goto L119;
        long r12 = Color.copy-wmQWz5c$default(r19, ContentAlpha.INSTANCE.getMedium(r7, 6), 0.0f, 0.0f, 0.0f, 14, null);
        int r14 = r17 & (-3670017);
    L120:
        final MutableInteractionSource r18 = r10;
    L121:
        r7.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L124;
        ComposerKt.traceEventStart(-1847932236, r14, -1, "androidx.compose.material.Tab (Tab.kt:229)");
    L124:
        long r35 = r19;
        final IndicationNodeFactory r110 = RippleKt.m2463rippleH2RKhps$default(true, 0.0f, r35, 2, null);
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r20 = r15;
        final boolean r111 = r5;
        int r21 = r14 >> 15;
        int r22 = (r14 << 6) & 896;
        m2543TabTransitionKlgxPg(r35, r12, r29, ComposableLambdaKt.rememberComposableLambda(-652402312, true, new TabKt$Tab$3(r4, r111, r18, r110, r8, r30, r20), r7, 54), r7, r22 | ((r21 & 112) | ((r21 & 14) | 3072)));
        if (ComposerKt.isTraceInProgress() == false) goto L127;
        ComposerKt.traceEventEnd();
    L127:
        final long r23 = r35;
        final MutableInteractionSource r24 = r18;
        final long r25 = r12;
        final Modifier r26 = r4;
        final boolean r27 = r8;
    L129:
        ScopeUpdateScope r112 = r7.endRestartGroup();
        if (r112 == null) goto L133;
        r112.updateScope(new TabKt$$ExternalSyntheticLambda4(r29, r30, r26, r27, r24, r23, r25, r38, r40, r41));
        return;
    L133:
        return;
    L119:
        r14 = r17;
        r12 = r36;
        goto L120
    L98:
        if (r7.getDefaultsInvalid() == true) goto L107;
        r7.skipToGroupEnd();
        if ((r41 & 32) == 0) goto L104;
        r17 = r17 & (-458753);
    L104:
        if ((r41 & 64) == 0) goto L106;
        r17 = r17 & (-3670017);
    L106:
        r8 = r8;
        r19 = r13;
        r14 = r17;
        r4 = r4;
        r18 = r10;
        r12 = r36;
        goto L121
    L128:
        r7.skipToGroupEnd();
        r26 = r4;
        r27 = r8;
        r24 = r10;
        r23 = r13;
        r25 = r36;
        goto L129
    L92:
        r0 = false;
        goto L94
    L82:
        if ((r40 & 12582912) != 0) goto L88;
        r15 = r38;
        if (r7.changedInstance(r15) == false) goto L86;
        int r113 = 8388608;
    L87:
        r17 = r17 | r113;
        goto L90
    L86:
        r113 = 4194304;
        goto L87
    L73:
        if (r7.changed(r36) == false) goto L75;
        r16 = 1048576;
        goto L76
    L77:
        r17 = r1;
        goto L79
    L60:
        if ((r41 & 32) != 0) goto L64;
        r13 = r34;
        if (r7.changed(r13) == false) goto L65;
        int r114 = 131072;
    L66:
        r1 = r1 | r114;
    L65:
        r114 = 65536;
        goto L66
    L64:
        r13 = r34;
        goto L65
    L50:
        if ((r40 & 24576) != 0) goto L56;
        r10 = r33;
        if (r7.changed(r10) == false) goto L54;
        int r115 = 16384;
    L55:
        r1 = r1 | r115;
        goto L58
    L54:
        r115 = 8192;
        goto L55
    L39:
        if ((r40 & 3072) != 0) goto L45;
        r8 = r32;
        if (r7.changed(r8) == false) goto L43;
        int r28 = 2048;
    L44:
        r1 = r1 | r28;
        goto L46
    L43:
        r28 = 1024;
        goto L44
    L28:
        if ((r40 & 384) != 0) goto L34;
        r4 = r31;
        if (r7.changed(r4) == false) goto L32;
        int r37 = 256;
    L33:
        r1 = r1 | r37;
        goto L35
    L32:
        r37 = 128;
        goto L33
    L17:
        if ((r40 & 48) != 0) goto L24;
        if (r7.changedInstance(r30) == false) goto L21;
        int r42 = 32;
    L22:
        r1 = r1 | r42;
        goto L24
    L21:
        r42 = 16;
        goto L22
    L5:
        r5 = r29;
        if ((r40 & 6) == 0) goto L8;
        r1 = r40;
        goto L14
    L8:
        if (r7.changed(r5) == false) goto L10;
        int r43 = 4;
    L11:
        r1 = r43 | r40;
        goto L14
    L10:
        r43 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: TabTransition-Klgx-Pg, reason: not valid java name */
    private static final void m2543TabTransitionKlgxPg(final long r29, final long r31, boolean r33, final Function2<? super Composer, ? super Integer, Unit> r34, Composer r35, final int r36) {
        Composer r14 = r35.startRestartGroup(-1841653376);
        ComposerKt.sourceInformation(r14, "C(TabTransition)N(activeColor:c#ui.graphics.Color,inactiveColor:c#ui.graphics.Color,selected,content)267@11494L26,269@11557L549,284@12111L165:Tab.kt#jmzs0o");
        if ((r36 & 6) == 0) goto L5;
        int r1 = r36;
    L11:
        if ((r36 & 48) != 0) goto L18;
        if (r14.changed(r31) == false) goto L15;
        int r5 = 32;
    L16:
        r1 = r1 | r5;
        goto L18
    L15:
        r5 = 16;
    L18:
        if ((r36 & 384) != 0) goto L24;
        final boolean r6 = r33;
        if (r14.changed(r6) == false) goto L22;
        int r10 = 256;
    L23:
        r1 = r1 | r10;
    L26:
        if ((r36 & 3072) != 0) goto L33;
        if (r14.changedInstance(r34) == false) goto L30;
        int r11 = 2048;
    L31:
        r1 = r1 | r11;
        goto L33
    L30:
        r11 = 1024;
    L33:
        if ((r1 & 1171) == 1170) goto L35;
        boolean r12 = true;
    L37:
        if (r14.shouldExecute(r12, r1 & 1) == true) goto L39;
        r14.skipToGroupEnd();
    L77:
        ScopeUpdateScope r8 = r14.endRestartGroup();
        if (r8 == null) goto L81;
        r8.updateScope(new TabKt$$ExternalSyntheticLambda0(r29, r31, r6, r34, r36));
        return;
    L81:
        return;
    L39:
        if (ComposerKt.isTraceInProgress() == false) goto L41;
        ComposerKt.traceEventStart(-1841653376, r1, -1, "androidx.compose.material.TabTransition (Tab.kt:266)");
    L41:
        int r2 = r1 >> 6;
        Transition r0 = TransitionKt.updateTransition(Boolean.valueOf(r6), null, r14, r2 & 14, 2);
        TabKt$TabTransition$color$2 r13 = TabKt$TabTransition$color$2.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r14, -1939694975, "CC(animateColor)P(2)67@3229L31,68@3296L58,70@3367L70:Transition.kt#xbi5r1");
        boolean r15 = ((Boolean) r0.getTargetState()).booleanValue();
        r14.startReplaceGroup(90393475);
        ComposerKt.sourceInformation(r14, "CN(it):Tab.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L44;
        ComposerKt.traceEventStart(90393475, 0, -1, "androidx.compose.material.TabTransition.<anonymous> (Tab.kt:282)");
    L44:
        if (r15 == false) goto L46;
        long r19 = r29;
    L48:
        if (ComposerKt.isTraceInProgress() == false) goto L50;
        ComposerKt.traceEventEnd();
    L50:
        r14.endReplaceGroup();
        ColorSpace r16 = Color.getColorSpace-impl(r19);
        ComposerKt.sourceInformationMarkerStart(r14, 1918408359, "CC(remember):Transition.kt#9igjgp");
        boolean r17 = r14.changed(r16);
        Object r18 = r14.rememberedValue();
        if (r17 == false) goto L53;
    L54:
        r18 = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.Companion).invoke(r16);
        r14.updateRememberedValue(r18);
    L55:
        TwoWayConverter r110 = (TwoWayConverter) r18;
        ComposerKt.sourceInformationMarkerEnd(r14);
        ComposerKt.sourceInformationMarkerStart(r14, -142660079, "CC(animateValue)P(3,2)1833@77788L32,1834@77843L31,1835@77899L23,1837@77935L89:Transition.kt#pdpnli");
        boolean r111 = ((Boolean) r0.getCurrentState()).booleanValue();
        r14.startReplaceGroup(90393475);
        ComposerKt.sourceInformation(r14, "CN(it):Tab.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L58;
        ComposerKt.traceEventStart(90393475, 0, -1, "androidx.compose.material.TabTransition.<anonymous> (Tab.kt:282)");
    L58:
        if (r111 == false) goto L60;
        long r21 = r29;
    L62:
        if (ComposerKt.isTraceInProgress() == false) goto L64;
        ComposerKt.traceEventEnd();
    L64:
        r14.endReplaceGroup();
        Color r3 = Color.box-impl(r21);
        boolean r112 = ((Boolean) r0.getTargetState()).booleanValue();
        r14.startReplaceGroup(90393475);
        ComposerKt.sourceInformation(r14, "CN(it):Tab.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L67;
        ComposerKt.traceEventStart(90393475, 0, -1, "androidx.compose.material.TabTransition.<anonymous> (Tab.kt:282)");
    L67:
        if (r112 == false) goto L69;
        long r22 = r29;
    L71:
        if (ComposerKt.isTraceInProgress() == false) goto L73;
        ComposerKt.traceEventEnd();
    L73:
        r14.endReplaceGroup();
        State r4 = TransitionKt.createTransitionAnimation(r0, r3, Color.box-impl(r22), (FiniteAnimationSpec) r13.invoke(r0.getSegment(), r14, 0), r110, "ColorAnimation", r14, 0);
        ComposerKt.sourceInformationMarkerEnd(r14);
        ComposerKt.sourceInformationMarkerEnd(r14);
        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(Color.copy-wmQWz5c$default(TabTransition_Klgx_Pg$lambda$5(r4), 1.0f, 0.0f, 0.0f, 0.0f, 14, null))), ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.getAlpha-impl(TabTransition_Klgx_Pg$lambda$5(r4))))}, r34, r14, ProvidedValue.$stable | (r2 & 112));
        if (ComposerKt.isTraceInProgress() == false) goto L77;
        ComposerKt.traceEventEnd();
        goto L77
    L69:
        r22 = r31;
        goto L71
    L60:
        r21 = r31;
        goto L62
    L53:
        if (r18 != Composer.Companion.getEmpty()) goto L55;
    L46:
        r19 = r31;
        goto L48
    L35:
        r12 = false;
        goto L37
    L22:
        r10 = 128;
        goto L23
    L24:
        r6 = r33;
        goto L26
    L5:
        if (r14.changed(r29) == false) goto L7;
        int r7 = 4;
    L8:
        r1 = r7 | r36;
        goto L11
    L7:
        r7 = 2;
        goto L8
    }

    private static final void TabBaselineLayout(final Function2<? super Composer, ? super Integer, Unit> r16, final Function2<? super Composer, ? super Integer, Unit> r17, Composer r18, final int r19) {
        Composer r4 = r18.startRestartGroup(1466813041);
        ComposerKt.sourceInformation(r4, "C(TabBaselineLayout)N(text,icon)305@12918L1803,298@12674L2047:Tab.kt#jmzs0o");
        if ((r19 & 6) == 0) goto L5;
        int r5 = r19;
    L11:
        if ((r19 & 48) == 0) goto L13;
    L17:
        boolean r11 = true;
        if ((r5 & 19) == 18) goto L20;
        boolean r8 = true;
    L22:
        if (r4.shouldExecute(r8, r5 & 1) == true) goto L24;
        r4.skipToGroupEnd();
    L86:
        ScopeUpdateScope r3 = r4.endRestartGroup();
        if (r3 == null) goto L90;
        r3.updateScope(new TabKt$$ExternalSyntheticLambda1(r16, r17, r19));
        return;
    L90:
        return;
    L24:
        if (ComposerKt.isTraceInProgress() == false) goto L26;
        ComposerKt.traceEventStart(1466813041, r5, -1, "androidx.compose.material.TabBaselineLayout (Tab.kt:297)");
    L26:
        ComposerKt.sourceInformationMarkerStart(r4, 858072572, "CC(remember):Tab.kt#9igjgp");
        int r6 = r5 & 14;
        if (r6 != 4) goto L29;
        boolean r7 = true;
    L31:
        if ((r5 & 112) == 32) goto L34;
        r11 = false;
    L34:
        boolean r9 = r7 | r11;
        TabKt$TabBaselineLayout$2$1 r10 = r4.rememberedValue();
        if (r9 == false) goto L37;
    L38:
        r10 = new TabKt$TabBaselineLayout$2$1(r16, r17);
        r4.updateRememberedValue(r10);
    L39:
        MeasurePolicy r12 = (MeasurePolicy) r10;
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerStart(r4, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        Modifier r13 = Modifier.Companion;
        int r14 = ComposablesKt.getCurrentCompositeKeyHash(r4, 0);
        CompositionLocalMap r15 = r4.getCurrentCompositionLocalMap();
        Modifier r110 = ComposedModifierKt.materializeModifier(r4, r13);
        Function0 r111 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r4, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r4.getApplier() instanceof Applier) == true) goto L42;
        ComposablesKt.invalidApplier();
    L42:
        r4.startReusableNode();
        if (r4.getInserting() == false) goto L45;
        r4.createNode(r111);
    L46:
        Composer r112 = Updater.constructor-impl(r4);
        Updater.set-impl(r112, r12, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r112, r15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r20 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r112.getInserting() == false) goto L49;
    L50:
        r112.updateRememberedValue(Integer.valueOf(r14));
        r112.apply(Integer.valueOf(r14), r20);
    L51:
        Updater.set-impl(r112, r110, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r4, -1044963090, "C:Tab.kt#jmzs0o");
        if (r16 == null) goto L66;
        r4.startReplaceGroup(-1044948645);
        ComposerKt.sourceInformation(r4, "300@12723L85");
        Modifier r21 = PaddingKt.m1026paddingVpY3zN4$default(LayoutIdKt.layoutId(Modifier.Companion, "text"), HorizontalTextPadding, 0.0f, 2, null);
        ComposerKt.sourceInformationMarkerStart(r4, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r113 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r4, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r114 = ComposablesKt.getCurrentCompositeKeyHash(r4, 0);
        CompositionLocalMap r115 = r4.getCurrentCompositionLocalMap();
        Modifier r22 = ComposedModifierKt.materializeModifier(r4, r21);
        Function0 r116 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r4, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r4.getApplier() instanceof Applier) == true) goto L56;
        ComposablesKt.invalidApplier();
    L56:
        r4.startReusableNode();
        if (r4.getInserting() == false) goto L59;
        r4.createNode(r116);
    L60:
        Composer r117 = Updater.constructor-impl(r4);
        Updater.set-impl(r117, r113, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r117, r115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r118 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r117.getInserting() == false) goto L63;
    L64:
        r117.updateRememberedValue(Integer.valueOf(r114));
        r117.apply(Integer.valueOf(r114), r118);
    L65:
        Updater.set-impl(r117, r22, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r4, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r23 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r4, -1022846780, "C300@12800L6:Tab.kt#jmzs0o");
        r16.invoke(r4, Integer.valueOf(r6));
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endNode();
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endReplaceGroup();
    L67:
        if (r17 == null) goto L81;
        r4.startReplaceGroup(-1044815097);
        ComposerKt.sourceInformation(r4, "303@12859L41");
        Modifier r24 = LayoutIdKt.layoutId(Modifier.Companion, "icon");
        ComposerKt.sourceInformationMarkerStart(r4, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r25 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r4, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r26 = ComposablesKt.getCurrentCompositeKeyHash(r4, 0);
        CompositionLocalMap r119 = r4.getCurrentCompositionLocalMap();
        Modifier r27 = ComposedModifierKt.materializeModifier(r4, r24);
        Function0 r120 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r4, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r4.getApplier() instanceof Applier) == true) goto L71;
        ComposablesKt.invalidApplier();
    L71:
        r4.startReusableNode();
        if (r4.getInserting() == false) goto L74;
        r4.createNode(r120);
    L75:
        Composer r28 = Updater.constructor-impl(r4);
        Updater.set-impl(r28, r25, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r28, r119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r29 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r28.getInserting() == false) goto L78;
    L79:
        r28.updateRememberedValue(Integer.valueOf(r26));
        r28.apply(Integer.valueOf(r26), r29);
    L80:
        Updater.set-impl(r28, r27, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r4, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r30 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r4, 1180634875, "C303@12892L6:Tab.kt#jmzs0o");
        r17.invoke(r4, Integer.valueOf((r5 >> 3) & 14));
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endNode();
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endReplaceGroup();
    L82:
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endNode();
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        if (ComposerKt.isTraceInProgress() == false) goto L86;
        ComposerKt.traceEventEnd();
        goto L86
    L78:
        if (Intrinsics.areEqual(r28.rememberedValue(), Integer.valueOf(r26)) == true) goto L80;
    L74:
        r4.useNode();
        goto L75
    L81:
        r4.startReplaceGroup(-1044752632);
        r4.endReplaceGroup();
        goto L82
    L63:
        if (Intrinsics.areEqual(r117.rememberedValue(), Integer.valueOf(r114)) == true) goto L65;
    L59:
        r4.useNode();
        goto L60
    L66:
        r4.startReplaceGroup(-1044843896);
        r4.endReplaceGroup();
        goto L67
    L49:
        if (Intrinsics.areEqual(r112.rememberedValue(), Integer.valueOf(r14)) == true) goto L51;
    L45:
        r4.useNode();
        goto L46
    L37:
        if (r10 != Composer.Companion.getEmpty()) goto L39;
    L29:
        r7 = false;
        goto L31
    L20:
        r8 = false;
        goto L22
    L13:
        if (r4.changedInstance(r17) == false) goto L15;
        int r31 = 32;
    L16:
        r5 = r5 | r31;
        goto L17
    L15:
        r31 = 16;
        goto L16
    L5:
        if (r4.changedInstance(r16) == false) goto L7;
        int r32 = 4;
    L8:
        r5 = r32 | r19;
        goto L11
    L7:
        r32 = 2;
        goto L8
    }

    private static final void placeTextOrIcon(Placeable.PlacementScope r7, Placeable r8, int r9) {
        Placeable.PlacementScope.placeRelative$default(r7, r8, 0, (r9 - r8.getHeight()) / 2, 0.0f, 4, null);
    }

    private static final void placeTextAndIcon(Placeable.PlacementScope r19, Density r20, Placeable r21, Placeable r22, int r23, int r24, int r25, int r26) {
        if (r25 != r26) goto L5;
        float r3 = SingleLineTextBaselineWithIcon;
    L6:
        int r4 = r20.roundToPx-0680j_4(r3) + r20.roundToPx-0680j_4(TabRowDefaults.INSTANCE.m2551getIndicatorHeightD9Ej5fM());
        int r5 = (r22.getHeight() + r20.roundToPx--R2X_6o(IconDistanceFromBaseline)) - r25;
        int r7 = (r23 - r21.getWidth()) / 2;
        int r8 = (r24 - r26) - r4;
        Placeable.PlacementScope.placeRelative$default(r19, r21, r7, r8, 0.0f, 4, null);
        Placeable.PlacementScope.placeRelative$default(r19, r22, (r23 - r22.getWidth()) / 2, r8 - r5, 0.0f, 4, null);
        return;
    L5:
        r3 = DoubleLineTextBaselineWithIcon;
        goto L6
    }

    private static final long TabTransition_Klgx_Pg$lambda$5(State<Color> r2) {
        return ((Color) r2.getValue()).unbox-impl();
    }

    static {
        SmallTabHeight = Dp.constructor-impl(48);
        LargeTabHeight = Dp.constructor-impl(72);
        HorizontalTextPadding = Dp.constructor-impl(16);
        SingleLineTextBaselineWithIcon = Dp.constructor-impl(14);
        DoubleLineTextBaselineWithIcon = Dp.constructor-impl(6);
        IconDistanceFromBaseline = TextUnitKt.getSp(20);
        TextDistanceFromLeadingIcon = Dp.constructor-impl(8);
    }
}
