package androidx.compose.material;

import androidx.autofill.HintConstants;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationConstants;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.selection.SelectableKt;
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
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: NavigationRail.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000x\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u007f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2 \b\u0002\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000f2\u001c\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aw\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2 \b\u0002\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000f2\u001c\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u008d\u0001\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00192\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u00010\u0019¢\u0006\u0002\b\u000e2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u00172\u0015\b\u0002\u0010\u001c\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0019¢\u0006\u0002\b\u000e2\b\b\u0002\u0010\u001d\u001a\u00020\u00172\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020\u00072\b\b\u0002\u0010!\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\"\u0010#\u001aO\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00172&\u0010\u0010\u001a\"\u0012\u0013\u0012\u00110'¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(*\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\u000eH\u0003¢\u0006\u0004\b+\u0010,\u001a?\u0010-\u001a\u00020\u00012\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u00010\u0019¢\u0006\u0002\b\u000e2\u0013\u0010\u001c\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0019¢\u0006\u0002\b\u000e2\b\b\u0001\u0010.\u001a\u00020'H\u0003¢\u0006\u0002\u0010/\u001a#\u00100\u001a\u000201*\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108\u001a5\u00109\u001a\u000201*\u0002022\u0006\u0010:\u001a\u0002042\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\b\b\u0001\u0010.\u001a\u00020'H\u0002¢\u0006\u0004\b;\u0010<\"\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020'0>X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010?\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010@\"\u0010\u0010A\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010@\"\u0010\u0010B\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010@\"\u0010\u0010C\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010@\"\u0010\u0010D\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010@\"\u0010\u0010E\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010@\"\u000e\u0010F\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006G²\u0006\n\u0010*\u001a\u00020'X\u008a\u0084\u0002"}, d2 = {"NavigationRail", "", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "modifier", "Landroidx/compose/ui/Modifier;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "elevation", "Landroidx/compose/ui/unit/Dp;", "header", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", "NavigationRail-afqeVBk", "(Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "NavigationRail-HsRjFd4", "(Landroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "NavigationRailItem", "selected", "", "onClick", "Lkotlin/Function0;", "icon", "enabled", "label", "alwaysShowLabel", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "selectedContentColor", "unselectedContentColor", "NavigationRailItem-0S3VyRs", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;JJLandroidx/compose/runtime/Composer;II)V", "NavigationRailTransition", "activeColor", "inactiveColor", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "animationProgress", "NavigationRailTransition-Klgx-Pg", "(JJZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "NavigationRailItemBaselineLayout", "iconPositionAnimationProgress", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLandroidx/compose/runtime/Composer;I)V", "placeIcon", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "iconPlaceable", "Landroidx/compose/ui/layout/Placeable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "placeIcon-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;J)Landroidx/compose/ui/layout/MeasureResult;", "placeLabelAndIcon", "labelPlaceable", "placeLabelAndIcon-DIyivk0", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;JF)Landroidx/compose/ui/layout/MeasureResult;", "NavigationRailAnimationSpec", "Landroidx/compose/animation/core/TweenSpec;", "NavigationRailItemSize", "F", "NavigationRailItemCompactSize", "NavigationRailPadding", "HeaderPadding", "ItemLabelBaselineBottomOffset", "ItemIconTopOffset", "ZeroInsets", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class NavigationRailKt {
    private static final float HeaderPadding = 0.0f;
    private static final float ItemIconTopOffset = 0.0f;
    private static final float ItemLabelBaselineBottomOffset = 0.0f;
    private static final TweenSpec<Float> NavigationRailAnimationSpec = null;
    private static final float NavigationRailItemCompactSize = 0.0f;
    private static final float NavigationRailItemSize = 0.0f;
    private static final float NavigationRailPadding = 0.0f;
    private static final WindowInsets ZeroInsets = null;

    public static /* synthetic */ Unit $r8$lambda$97vImoR2O23TFETQeW18HX6TTfw(long r0, long r2, boolean r4, Function3 r5, int r6, Composer r7, int r8) {
        return NavigationRailTransition_Klgx_Pg$lambda$6(r0, r2, r4, r5, r6, r7, r8);
    }

    /* JADX INFO: renamed from: $r8$lambda$APAbL_M20Emr-AtzFEy9nhQjrRY, reason: not valid java name */
    public static /* synthetic */ Unit m2410$r8$lambda$APAbL_M20EmrAtzFEy9nhQjrRY(WindowInsets r0, Modifier r1, long r2, long r4, float r6, Function3 r7, Function3 r8, int r9, int r10, Composer r11, int r12) {
        return NavigationRail_afqeVBk$lambda$0(r0, r1, r2, r4, r6, r7, r8, r9, r10, r11, r12);
    }

    public static /* synthetic */ Unit $r8$lambda$LfxTWUHpyb4Tql5INZ1xTOtC6Lc(boolean r0, Function0 r1, Function2 r2, Modifier r3, boolean r4, Function2 r5, boolean r6, MutableInteractionSource r7, long r8, long r10, int r12, int r13, Composer r14, int r15) {
        return NavigationRailItem_0S3VyRs$lambda$4(r0, r1, r2, r3, r4, r5, r6, r7, r8, r10, r12, r13, r14, r15);
    }

    /* JADX INFO: renamed from: $r8$lambda$aD1oisPW1ya4NW-QN4xP20XAIVg, reason: not valid java name */
    public static /* synthetic */ Unit m2411$r8$lambda$aD1oisPW1ya4NWQN4xP20XAIVg(Placeable r0, int r1, int r2, Placeable.PlacementScope r3) {
        return placeIcon_3p2s80s$lambda$12(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit $r8$lambda$dUuiE76BicGLJ7iicT6SaloEb6Y(Function2 r0, Function2 r1, float r2, int r3, Composer r4, int r5) {
        return NavigationRailItemBaselineLayout$lambda$11(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ Unit $r8$lambda$f_rftX2q96Z_TteiGEHUyO4sffc(Modifier r0, long r1, long r3, float r5, Function3 r6, Function3 r7, int r8, int r9, Composer r10, int r11) {
        return NavigationRail_HsRjFd4$lambda$1(r0, r1, r3, r5, r6, r7, r8, r9, r10, r11);
    }

    public static /* synthetic */ Unit $r8$lambda$s0hlFGc8s1AS9c_eM9h52rTykOc(float r0, Placeable r1, int r2, int r3, int r4, Placeable r5, int r6, int r7, Placeable.PlacementScope r8) {
        return placeLabelAndIcon_DIyivk0$lambda$13(r0, r1, r2, r3, r4, r5, r6, r7, r8);
    }

    private static final Unit NavigationRailItemBaselineLayout$lambda$11(Function2 r0, Function2 r1, float r2, int r3, Composer r4, int r5) {
        NavigationRailItemBaselineLayout(r0, r1, r2, r4, RecomposeScopeImplKt.updateChangedFlags(r3 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit NavigationRailItem_0S3VyRs$lambda$4(boolean r16, Function0 r17, Function2 r18, Modifier r19, boolean r20, Function2 r21, boolean r22, MutableInteractionSource r23, long r24, long r26, int r28, int r29, Composer r30, int r31) {
        m2414NavigationRailItem0S3VyRs(r16, r17, r18, r19, r20, r21, r22, r23, r24, r26, r30, RecomposeScopeImplKt.updateChangedFlags(r28 | 1), r29);
        return Unit.INSTANCE;
    }

    private static final Unit NavigationRailTransition_Klgx_Pg$lambda$6(long r8, long r10, boolean r12, Function3 r13, int r14, Composer r15, int r16) {
        m2415NavigationRailTransitionKlgxPg(r8, r10, r12, r13, r15, RecomposeScopeImplKt.updateChangedFlags(r14 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit NavigationRail_HsRjFd4$lambda$1(Modifier r12, long r13, long r15, float r17, Function3 r18, Function3 r19, int r20, int r21, Composer r22, int r23) {
        m2412NavigationRailHsRjFd4(r12, r13, r15, r17, r18, r19, r22, RecomposeScopeImplKt.updateChangedFlags(r20 | 1), r21);
        return Unit.INSTANCE;
    }

    private static final Unit NavigationRail_afqeVBk$lambda$0(WindowInsets r13, Modifier r14, long r15, long r17, float r19, Function3 r20, Function3 r21, int r22, int r23, Composer r24, int r25) {
        m2413NavigationRailafqeVBk(r13, r14, r15, r17, r19, r20, r21, r24, RecomposeScopeImplKt.updateChangedFlags(r22 | 1), r23);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$NavigationRailItemBaselineLayout(Function2 r0, Function2 r1, float r2, Composer r3, int r4) {
        NavigationRailItemBaselineLayout(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ float access$NavigationRailTransition_Klgx_Pg$lambda$5(State r0) {
        return NavigationRailTransition_Klgx_Pg$lambda$5(r0);
    }

    public static final /* synthetic */ float access$getHeaderPadding$p() {
        return HeaderPadding;
    }

    public static final /* synthetic */ float access$getNavigationRailPadding$p() {
        return NavigationRailPadding;
    }

    /* JADX INFO: renamed from: access$placeIcon-3p2s80s, reason: not valid java name */
    public static final /* synthetic */ MeasureResult m2416access$placeIcon3p2s80s(MeasureScope r0, Placeable r1, long r2) {
        return m2418placeIcon3p2s80s(r0, r1, r2);
    }

    /* JADX INFO: renamed from: access$placeLabelAndIcon-DIyivk0, reason: not valid java name */
    public static final /* synthetic */ MeasureResult m2417access$placeLabelAndIconDIyivk0(MeasureScope r0, Placeable r1, Placeable r2, long r3, float r5) {
        return m2419placeLabelAndIconDIyivk0(r0, r1, r2, r3, r5);
    }

    /* JADX INFO: renamed from: NavigationRail-afqeVBk, reason: not valid java name */
    public static final void m2413NavigationRailafqeVBk(final WindowInsets r23, Modifier r24, long r25, long r27, float r29, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r30, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r31, Composer r32, final int r33, final int r34) {
        Composer r2 = r32.startRestartGroup(-171916405);
        ComposerKt.sourceInformation(r2, "C(NavigationRail)N(windowInsets,modifier,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,elevation:c#ui.unit.Dp,header,content)114@5148L442,109@5003L587:NavigationRail.kt#jmzs0o");
        if ((r34 & 1) == 0) goto L6;
        int r3 = r33 | 6;
    L13:
        int r4 = r34 & 2;
        if (r4 == 0) goto L17;
        r3 = r3 | 48;
    L25:
        if ((r33 & 384) == 0) goto L27;
        long r6 = r25;
    L36:
        if ((r33 & 3072) != 0) goto L44;
        long r11 = r27;
        if ((r34 & 8) == 0) goto L40;
    L42:
        int r8 = 1024;
    L43:
        r3 = r3 | r8;
    L45:
        int r9 = r34 & 16;
        if (r9 == 0) goto L49;
        r3 = r3 | 24576;
    L55:
        float r13 = r29;
    L56:
        int r14 = r34 & 32;
        if (r14 == 0) goto L60;
        r3 = r3 | 196608;
    L66:
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r15 = r30;
    L68:
        if ((r34 & 64) == 0) goto L71;
        r3 = r3 | 1572864;
    L78:
        if ((r3 & 599187) == 599186) goto L80;
        boolean r0 = true;
    L82:
        if (r2.shouldExecute(r0, r3 & 1) == false) goto L118;
        r2.startDefaults();
        ComposerKt.sourceInformation(r2, "103@4758L6,104@4800L32");
        if ((r33 & 1) != 0) goto L86;
    L95:
        if (r4 == 0) goto L97;
        Modifier r1 = (Modifier) Modifier.Companion;
    L99:
        if ((r34 & 4) == 0) goto L102;
        r6 = MaterialTheme.INSTANCE.getColors(r2, 6).m2281getSurface0d7_KjU();
        r3 = r3 & (-897);
    L102:
        if ((r34 & 8) == 0) goto L104;
        r11 = ColorsKt.m2295contentColorForek8zF_U(r6, r2, (r3 >> 6) & 14);
        r3 = r3 & (-7169);
    L104:
        if (r9 == 0) goto L106;
        float r5 = NavigationRailDefaults.INSTANCE.m2409getElevationD9Ej5fM();
    L107:
        if (r14 == 0) goto L109;
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r10 = null;
    L110:
        long r16 = r11;
        Modifier r12 = r1;
        int r7 = -171916405;
    L111:
        r2.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L114;
        ComposerKt.traceEventStart(r7, r3, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:108)");
    L114:
        Composer r20 = r2;
        SurfaceKt.m2514SurfaceFjzlyU(r12, null, r6, r16, null, r5, ComposableLambdaKt.rememberComposableLambda(366031815, true, new NavigationRailKt$NavigationRail$1(r23, r10, r31), r2, 54), r20, (((((r3 >> 3) & 14) | 1572864) | (r3 & 896)) | (r3 & 7168)) | ((r3 << 3) & 458752), 18);
        if (ComposerKt.isTraceInProgress() == false) goto L117;
        ComposerKt.traceEventEnd();
    L117:
        final Modifier r17 = r12;
        final long r18 = r6;
        final long r19 = r16;
        final float r21 = r5;
    L119:
        ScopeUpdateScope r110 = r20.endRestartGroup();
        if (r110 == null) goto L123;
        r110.updateScope(new NavigationRailKt$$ExternalSyntheticLambda4(r23, r17, r18, r19, r21, r10, r31, r33, r34));
        return;
    L123:
        return;
    L109:
        r10 = r15;
        goto L110
    L106:
        r5 = r13;
        goto L107
    L97:
        r1 = r24;
        goto L99
    L86:
        if (r2.getDefaultsInvalid() == true) goto L95;
        r2.skipToGroupEnd();
        if ((r34 & 4) == 0) goto L92;
        r3 = r3 & (-897);
    L92:
        if ((r34 & 8) == 0) goto L94;
        r3 = r3 & (-7169);
    L94:
        r5 = r13;
        r10 = r15;
        r7 = -171916405;
        r6 = r6;
        r16 = r11;
        r12 = r24;
        goto L111
    L118:
        r20 = r2;
        r20.skipToGroupEnd();
        r17 = r24;
        r18 = r6;
        r19 = r11;
        r21 = r13;
        r10 = r15;
        goto L119
    L80:
        r0 = false;
        goto L82
    L71:
        if ((r33 & 1572864) != 0) goto L78;
        if (r2.changedInstance(r31) == false) goto L75;
        int r111 = 1048576;
    L76:
        r3 = r3 | r111;
        goto L78
    L75:
        r111 = 524288;
        goto L76
    L60:
        if ((196608 & r33) != 0) goto L66;
        r15 = r30;
        if (r2.changedInstance(r15) == false) goto L64;
        int r112 = 131072;
    L65:
        r3 = r3 | r112;
        goto L68
    L64:
        r112 = 65536;
        goto L65
    L49:
        if ((r33 & 24576) != 0) goto L55;
        r13 = r29;
        if (r2.changed(r13) == false) goto L53;
        int r113 = 16384;
    L54:
        r3 = r3 | r113;
        goto L56
    L53:
        r113 = 8192;
        goto L54
    L40:
        if (r2.changed(r11) == false) goto L42;
        r8 = 2048;
        goto L43
    L44:
        r11 = r27;
        goto L45
    L27:
        if ((r34 & 4) != 0) goto L31;
        r6 = r25;
        if (r2.changed(r6) == false) goto L32;
        int r22 = 256;
    L33:
        r3 = r3 | r22;
    L32:
        r22 = 128;
        goto L33
    L31:
        r6 = r25;
        goto L32
    L17:
        if ((r33 & 48) != 0) goto L25;
        if (r2.changed(r24) == false) goto L21;
        int r26 = 32;
    L22:
        r3 = r3 | r26;
        goto L25
    L21:
        r26 = 16;
        goto L22
    L6:
        if ((r33 & 6) == 0) goto L8;
        r3 = r33;
        goto L13
    L8:
        if (r2.changed(r23) == false) goto L10;
        int r28 = 4;
    L11:
        r3 = r28 | r33;
        goto L13
    L10:
        r28 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: NavigationRail-HsRjFd4, reason: not valid java name */
    public static final void m2412NavigationRailHsRjFd4(Modifier r22, long r23, long r25, float r27, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r28, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r29, Composer r30, final int r31, final int r32) {
        Composer r1 = r30.startRestartGroup(-2116369751);
        ComposerKt.sourceInformation(r1, "C(NavigationRail)N(modifier,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,elevation:c#ui.unit.Dp,header,content)173@7644L95:NavigationRail.kt#jmzs0o");
        int r2 = r32 & 1;
        if (r2 == 0) goto L6;
        int r4 = r31 | 6;
        Modifier r3 = r22;
    L14:
        if ((r31 & 48) == 0) goto L16;
        long r5 = r23;
    L25:
        if ((r31 & 384) == 0) goto L27;
        long r7 = r25;
    L35:
        int r10 = r32 & 8;
        if (r10 == 0) goto L39;
        r4 = r4 | 3072;
    L45:
        float r11 = r27;
    L46:
        int r12 = r32 & 16;
        if (r12 == 0) goto L50;
        r4 = r4 | 24576;
    L56:
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r13 = r28;
    L58:
        if ((r32 & 32) == 0) goto L61;
        r4 = r4 | 196608;
    L69:
        if ((74899 & r4) == 74898) goto L71;
        boolean r0 = true;
    L73:
        if (r1.shouldExecute(r0, r4 & 1) == false) goto L109;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "167@7399L6,168@7441L32");
        if ((r31 & 1) != 0) goto L77;
    L87:
        if (r2 == 0) goto L89;
        Modifier r6 = (Modifier) Modifier.Companion;
    L91:
        if ((r32 & 2) == 0) goto L94;
        r4 = r4 & (-113);
        r5 = MaterialTheme.INSTANCE.getColors(r1, 6).m2281getSurface0d7_KjU();
    L94:
        if ((r32 & 4) == 0) goto L96;
        long r8 = ColorsKt.m2295contentColorForek8zF_U(r5, r1, (r4 >> 3) & 14);
        r4 = r4 & (-897);
        r7 = r8;
    L96:
        if (r10 == 0) goto L98;
        r11 = NavigationRailDefaults.INSTANCE.m2409getElevationD9Ej5fM();
    L98:
        if (r12 == 0) goto L100;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r17 = null;
        int r9 = -2116369751;
    L86:
        long r14 = r7;
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L105;
        ComposerKt.traceEventStart(r9, r4, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:172)");
    L105:
        int r15 = r4 << 3;
        Composer r19 = r1;
        m2413NavigationRailafqeVBk(ZeroInsets, r6, r5, r14, r11, r17, r29, r19, (((((6 | (r15 & 112)) | (r15 & 896)) | (r15 & 7168)) | (57344 & r15)) | (458752 & r15)) | (r15 & 3670016), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L108;
        ComposerKt.traceEventEnd();
    L108:
        final Modifier r16 = r6;
        final long r18 = r5;
        final long r20 = r14;
        final float r21 = r11;
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r24 = r17;
    L110:
        ScopeUpdateScope r110 = r19.endRestartGroup();
        if (r110 == null) goto L114;
        r110.updateScope(new NavigationRailKt$$ExternalSyntheticLambda3(r16, r18, r20, r21, r24, r29, r31, r32));
        return;
    L114:
        return;
    L100:
        r17 = r13;
        r9 = -2116369751;
        goto L86
    L89:
        r6 = r3;
        goto L91
    L77:
        if (r1.getDefaultsInvalid() == true) goto L87;
        r1.skipToGroupEnd();
        if ((r32 & 2) == 0) goto L83;
        r4 = r4 & (-113);
    L83:
        if ((r32 & 4) == 0) goto L85;
        r4 = r4 & (-897);
    L85:
        r11 = r11;
        r17 = r13;
        r9 = -2116369751;
        r6 = r3;
        r5 = r5;
        goto L86
    L109:
        r19 = r1;
        r19.skipToGroupEnd();
        r16 = r3;
        r18 = r5;
        r20 = r7;
        r21 = r11;
        r24 = r13;
        goto L110
    L71:
        r0 = false;
        goto L73
    L61:
        if ((r31 & 196608) != 0) goto L69;
        if (r1.changedInstance(r29) == false) goto L65;
        int r111 = 131072;
    L66:
        r4 = r4 | r111;
        goto L69
    L65:
        r111 = 65536;
        goto L66
    L50:
        if ((r31 & 24576) != 0) goto L56;
        r13 = r28;
        if (r1.changedInstance(r13) == false) goto L54;
        int r112 = 16384;
    L55:
        r4 = r4 | r112;
        goto L58
    L54:
        r112 = 8192;
        goto L55
    L39:
        if ((r31 & 3072) != 0) goto L45;
        r11 = r27;
        if (r1.changed(r11) == false) goto L43;
        int r113 = 2048;
    L44:
        r4 = r4 | r113;
        goto L46
    L43:
        r113 = 1024;
        goto L44
    L27:
        if ((r32 & 4) != 0) goto L31;
        r7 = r25;
        if (r1.changed(r7) == false) goto L32;
        int r114 = 256;
    L33:
        r4 = r4 | r114;
    L32:
        r114 = 128;
        goto L33
    L31:
        r7 = r25;
        goto L32
    L16:
        if ((r32 & 2) != 0) goto L20;
        r5 = r23;
        if (r1.changed(r5) == false) goto L21;
        int r26 = 32;
    L22:
        r4 = r4 | r26;
    L21:
        r26 = 16;
        goto L22
    L20:
        r5 = r23;
        goto L21
    L6:
        if ((r31 & 6) != 0) goto L12;
        r3 = r22;
        if (r1.changed(r3) == false) goto L10;
        int r33 = 4;
    L11:
        r4 = r33 | r31;
        goto L14
    L10:
        r33 = 2;
        goto L11
    L12:
        r3 = r22;
        r4 = r31;
        goto L14
    }

    /* JADX INFO: renamed from: NavigationRailItem-0S3VyRs, reason: not valid java name */
    public static final void m2414NavigationRailItem0S3VyRs(final boolean r26, final Function0<Unit> r27, final Function2<? super Composer, ? super Integer, Unit> r28, Modifier r29, boolean r30, Function2<? super Composer, ? super Integer, Unit> r31, boolean r32, MutableInteractionSource r33, long r34, long r36, Composer r38, final int r39, final int r40) {
        Composer r1 = r38.startRestartGroup(83562179);
        ComposerKt.sourceInformation(r1, "C(NavigationRailItem)N(selected,onClick,icon,modifier,enabled,label,alwaysShowLabel,interactionSource,selectedContentColor:c#ui.graphics.Color,unselectedContentColor:c#ui.graphics.Color)227@10507L773:NavigationRail.kt#jmzs0o");
        if ((r40 & 1) == 0) goto L6;
        int r4 = r39 | 6;
    L14:
        if ((r40 & 2) == 0) goto L17;
        r4 = r4 | 48;
    L25:
        if ((r40 & 4) == 0) goto L28;
        r4 = r4 | 384;
    L34:
        int r6 = r40 & 8;
        if (r6 == 0) goto L38;
        r4 = r4 | 3072;
    L44:
        Modifier r7 = r29;
    L45:
        int r8 = r40 & 16;
        if (r8 == 0) goto L49;
        r4 = r4 | 24576;
    L55:
        boolean r9 = r30;
    L56:
        int r10 = r40 & 32;
        if (r10 == 0) goto L60;
        r4 = r4 | 196608;
    L66:
        final Function2<? super Composer, ? super Integer, Unit> r11 = r31;
    L67:
        int r12 = r40 & 64;
        if (r12 == 0) goto L71;
        r4 = r4 | 1572864;
    L77:
        final boolean r15 = r32;
    L78:
        int r0 = r40 & 128;
        if (r0 == 0) goto L82;
        r4 = r4 | 12582912;
    L90:
        if ((r39 & 100663296) != 0) goto L98;
        int r310 = r4;
        if ((r40 & 256) == 0) goto L94;
    L96:
        int r2 = 33554432;
    L97:
        int r3 = r310 | r2;
    L100:
        if ((r39 & 805306368) != 0) goto L109;
        int r311 = r3;
        if ((r40 & 512) == 0) goto L104;
    L106:
        int r5 = 268435456;
    L107:
        r3 = r311 | r5;
        goto L109
    L104:
        if (r1.changed(r36) == false) goto L106;
        r5 = 536870912;
    L109:
        int r312 = r3;
        if ((r312 & 306783379) == 306783378) goto L112;
        boolean r13 = true;
    L114:
        if (r1.shouldExecute(r13, r312 & 1) == false) goto L174;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "209@9518L6,210@9588L7,210@9622L6");
        Function2 r19 = null;
        if ((r39 & 1) != 0) goto L118;
    L128:
        if (r6 == 0) goto L130;
        r7 = (Modifier) Modifier.Companion;
    L130:
        if (r8 == 0) goto L132;
        r9 = true;
    L132:
        if (r10 == 0) goto L134;
        r11 = null;
    L134:
        if (r12 == 0) goto L136;
        r15 = true;
    L136:
        if (r0 == 0) goto L138;
        MutableInteractionSource r14 = null;
    L140:
        if ((r40 & 256) == 0) goto L142;
        long r21 = MaterialTheme.INSTANCE.getColors(r1, 6).m2277getPrimary0d7_KjU();
        int r16 = r312 & (-234881025);
    L144:
        if ((r40 & 512) == 0) goto L146;
        CompositionLocal r17 = ContentColorKt.getLocalContentColor();
        ComposerKt.sourceInformationMarkerStart(r1, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r18 = r1.consume(r17);
        ComposerKt.sourceInformationMarkerEnd(r1);
        long r110 = Color.copy-wmQWz5c$default(((Color) r18).unbox-impl(), ContentAlpha.INSTANCE.getMedium(r1, 6), 0.0f, 0.0f, 0.0f, 14, null);
        r16 = r16 & (-1879048193);
    L147:
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L151;
        ComposerKt.traceEventStart(83562179, r16, -1, "androidx.compose.material.NavigationRailItem (NavigationRail.kt:211)");
    L151:
        if (r11 != null) goto L153;
        r1.startReplaceGroup(-1679605042);
    L154:
        r1.endReplaceGroup();
        final Function2 r111 = r19;
        if (r11 != null) goto L157;
        float r112 = NavigationRailItemCompactSize;
    L158:
        MutableInteractionSource r35 = r14;
        Modifier r210 = r7;
        boolean r37 = r9;
        Modifier r20 = SizeKt.m1083size3ABfNKs(SelectableKt.m1407selectableO2vRcR0(r210, r26, r35, RippleKt.m2463rippleH2RKhps$default(false, 0.0f, r21, 2, null), r37, Role.box-impl(Role.Companion.getTab-o7Vup1c()), r27), r112);
        Alignment r113 = Alignment.Companion.getCenter();
        ComposerKt.sourceInformationMarkerStart(r1, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r22 = BoxKt.maybeCachedBoxMeasurePolicy(r113, false);
        ComposerKt.sourceInformationMarkerStart(r1, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r23 = ComposablesKt.getCurrentCompositeKeyHash(r1, 0);
        CompositionLocalMap r24 = r1.getCurrentCompositionLocalMap();
        Modifier r25 = ComposedModifierKt.materializeModifier(r1, r20);
        Function0 r114 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r1, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r1.getApplier() instanceof Applier) == true) goto L161;
        ComposablesKt.invalidApplier();
    L161:
        r1.startReusableNode();
        if (r1.getInserting() == false) goto L164;
        r1.createNode(r114);
    L165:
        Composer r41 = Updater.constructor-impl(r1);
        Updater.set-impl(r41, r22, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r41, r24, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r42 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r41.getInserting() == false) goto L168;
    L169:
        r41.updateRememberedValue(Integer.valueOf(r23));
        r41.apply(Integer.valueOf(r23), r42);
    L170:
        Updater.set-impl(r41, r25, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r1, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r43 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r1, 415492902, "C240@10971L303,240@10890L384:NavigationRail.kt#jmzs0o");
        int r44 = r16 >> 24;
        long r313 = r110;
        long r211 = r21;
        m2415NavigationRailTransitionKlgxPg(r211, r313, r26, ComposableLambdaKt.rememberComposableLambda(317431928, true, new NavigationRailKt$NavigationRailItem$1$1(r15, r28, r111), r1, 54), r1, ((r44 & 112) | ((r44 & 14) | 3072)) | ((r16 << 6) & 896));
        Composer r45 = r1;
        ComposerKt.sourceInformationMarkerEnd(r45);
        ComposerKt.sourceInformationMarkerEnd(r45);
        r45.endNode();
        ComposerKt.sourceInformationMarkerEnd(r45);
        ComposerKt.sourceInformationMarkerEnd(r45);
        ComposerKt.sourceInformationMarkerEnd(r45);
        if (ComposerKt.isTraceInProgress() == false) goto L173;
        ComposerKt.traceEventEnd();
    L173:
        final MutableInteractionSource r46 = r35;
        final Function2<? super Composer, ? super Integer, Unit> r47 = r11;
        final boolean r48 = r37;
        final long r115 = r110;
        final long r49 = r21;
    L175:
        final Modifier r50 = r7;
        final boolean r51 = r15;
        ScopeUpdateScope r116 = r45.endRestartGroup();
        if (r116 == null) goto L179;
        r116.updateScope(new NavigationRailKt$$ExternalSyntheticLambda2(r26, r27, r28, r50, r48, r47, r51, r46, r49, r115, r39, r40));
        return;
    L179:
        return;
    L168:
        if (Intrinsics.areEqual(r41.rememberedValue(), Integer.valueOf(r23)) == true) goto L170;
    L164:
        r1.useNode();
        goto L165
    L157:
        r112 = NavigationRailItemSize;
        goto L158
    L153:
        r1.startReplaceGroup(-1679605041);
        ComposerKt.sourceInformation(r1, "*214@9729L168");
        r19 = (Function2) ComposableLambdaKt.rememberComposableLambda(-674640273, true, new NavigationRailKt$NavigationRailItem$styledLabel$1$1(r11), r1, 54);
        goto L154
    L146:
        r110 = r36;
        goto L147
    L142:
        r21 = r34;
        r16 = r312;
        goto L144
    L138:
        r14 = r33;
        goto L140
    L118:
        if (r1.getDefaultsInvalid() == true) goto L128;
        r1.skipToGroupEnd();
        if ((r40 & 256) == 0) goto L123;
        int r52 = r312 & (-234881025);
    L125:
        if ((r40 & 512) == 0) goto L127;
        r52 = r52 & (-1879048193);
    L127:
        r21 = r34;
        r110 = r36;
        r16 = r52;
        r14 = r33;
        goto L147
    L123:
        r52 = r312;
        goto L125
    L174:
        r45 = r1;
        r45.skipToGroupEnd();
        r46 = r33;
        r48 = r9;
        r47 = r11;
        r49 = r34;
        r115 = r36;
        goto L175
    L112:
        r13 = false;
        goto L114
    L94:
        if (r1.changed(r34) == false) goto L96;
        r2 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
        goto L97
    L98:
        r3 = r4;
        goto L100
    L82:
        if ((r39 & 12582912) != 0) goto L90;
        if (r1.changed(r33) == false) goto L86;
        int r117 = 8388608;
    L87:
        r4 = r4 | r117;
        goto L90
    L86:
        r117 = 4194304;
        goto L87
    L71:
        if ((1572864 & r39) != 0) goto L77;
        r15 = r32;
        if (r1.changed(r15) == false) goto L75;
        int r118 = 1048576;
    L76:
        r4 = r4 | r118;
        goto L78
    L75:
        r118 = 524288;
        goto L76
    L60:
        if ((196608 & r39) != 0) goto L66;
        r11 = r31;
        if (r1.changedInstance(r11) == false) goto L64;
        int r119 = 131072;
    L65:
        r4 = r4 | r119;
        goto L67
    L64:
        r119 = 65536;
        goto L65
    L49:
        if ((r39 & 24576) != 0) goto L55;
        r9 = r30;
        if (r1.changed(r9) == false) goto L53;
        int r120 = 16384;
    L54:
        r4 = r4 | r120;
        goto L56
    L53:
        r120 = 8192;
        goto L54
    L38:
        if ((r39 & 3072) != 0) goto L44;
        r7 = r29;
        if (r1.changed(r7) == false) goto L42;
        int r53 = 2048;
    L43:
        r4 = r4 | r53;
        goto L45
    L42:
        r53 = 1024;
        goto L43
    L28:
        if ((r39 & 384) != 0) goto L34;
        if (r1.changedInstance(r28) == false) goto L32;
        int r54 = 256;
    L33:
        r4 = r4 | r54;
        goto L34
    L32:
        r54 = 128;
        goto L33
    L17:
        if ((r39 & 48) != 0) goto L25;
        if (r1.changedInstance(r27) == false) goto L21;
        int r55 = 32;
    L22:
        r4 = r4 | r55;
        goto L25
    L21:
        r55 = 16;
        goto L22
    L6:
        if ((r39 & 6) == 0) goto L8;
        r4 = r39;
        goto L14
    L8:
        if (r1.changed(r26) == false) goto L10;
        int r56 = 4;
    L11:
        r4 = r56 | r39;
        goto L14
    L10:
        r56 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: NavigationRailTransition-Klgx-Pg, reason: not valid java name */
    private static final void m2415NavigationRailTransitionKlgxPg(final long r27, final long r29, final boolean r31, final Function3<? super Float, ? super Composer, ? super Integer, Unit> r32, Composer r33, final int r34) {
        Composer r13 = r33.startRestartGroup(140356545);
        ComposerKt.sourceInformation(r13, "C(NavigationRailTransition)N(activeColor:c#ui.graphics.Color,inactiveColor:c#ui.graphics.Color,selected,content)287@12657L139,297@13010L42,294@12871L181:NavigationRail.kt#jmzs0o");
        if ((r34 & 6) == 0) goto L5;
        int r8 = r34;
    L11:
        if ((r34 & 48) != 0) goto L18;
        if (r13.changed(r29) == false) goto L15;
        int r10 = 32;
    L16:
        r8 = r8 | r10;
        goto L18
    L15:
        r10 = 16;
    L18:
        if ((r34 & 384) != 0) goto L25;
        if (r13.changed(r31) == false) goto L22;
        int r11 = 256;
    L23:
        r8 = r8 | r11;
        goto L25
    L22:
        r11 = 128;
    L25:
        if ((r34 & 3072) != 0) goto L32;
        if (r13.changedInstance(r32) == false) goto L29;
        int r12 = 2048;
    L30:
        r8 = r8 | r12;
        goto L32
    L29:
        r12 = 1024;
    L32:
        if ((r8 & 1171) == 1170) goto L34;
        boolean r14 = true;
    L36:
        if (r13.shouldExecute(r14, r8 & 1) == true) goto L38;
        r13.skipToGroupEnd();
    L47:
        ScopeUpdateScope r9 = r13.endRestartGroup();
        if (r9 == null) goto L51;
        r9.updateScope(new NavigationRailKt$$ExternalSyntheticLambda0(r27, r29, r31, r32, r34));
        return;
    L51:
        return;
    L38:
        if (ComposerKt.isTraceInProgress() == false) goto L40;
        ComposerKt.traceEventStart(140356545, r8, -1, "androidx.compose.material.NavigationRailTransition (NavigationRail.kt:285)");
    L40:
        if (r31 == false) goto L42;
        float r0 = 1.0f;
    L43:
        final State<Float> r15 = AnimateAsStateKt.animateFloatAsState(r0, NavigationRailAnimationSpec, 0.0f, null, null, r13, 48, 28);
        long r18 = ColorKt.lerp-jxsXWHM(r29, r27, NavigationRailTransition_Klgx_Pg$lambda$5(r15));
        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(Color.copy-wmQWz5c$default(r18, 1.0f, 0.0f, 0.0f, 0.0f, 14, null))), ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.getAlpha-impl(r18)))}, ComposableLambdaKt.rememberComposableLambda(1330097921, true, new NavigationRailKt$NavigationRailTransition$1(r32, r15), r13, 54), r13, ProvidedValue.$stable | 48);
        if (ComposerKt.isTraceInProgress() == false) goto L47;
        ComposerKt.traceEventEnd();
        goto L47
    L42:
        r0 = 0.0f;
        goto L43
    L34:
        r14 = false;
        goto L36
    L5:
        if (r13.changed(r27) == false) goto L7;
        int r16 = 4;
    L8:
        r8 = r16 | r34;
        goto L11
    L7:
        r16 = 2;
        goto L8
    }

    private static final void NavigationRailItemBaselineLayout(final Function2<? super Composer, ? super Integer, Unit> r17, final Function2<? super Composer, ? super Integer, Unit> r18, final float r19, Composer r20, final int r21) {
        Composer r5 = r20.startRestartGroup(-1276874318);
        ComposerKt.sourceInformation(r5, "C(NavigationRailItemBaselineLayout)N(icon,label,iconPositionAnimationProgress)323@13918L928,318@13720L1126:NavigationRail.kt#jmzs0o");
        if ((r21 & 6) == 0) goto L5;
        int r6 = r21;
    L11:
        if ((r21 & 48) != 0) goto L18;
        if (r5.changedInstance(r18) == false) goto L15;
        int r7 = 32;
    L16:
        r6 = r6 | r7;
        goto L18
    L15:
        r7 = 16;
    L18:
        if ((r21 & 384) == 0) goto L20;
    L24:
        boolean r11 = true;
        if ((r6 & 147) == 146) goto L27;
        boolean r8 = true;
    L29:
        if (r5.shouldExecute(r8, r6 & 1) == true) goto L31;
        r5.skipToGroupEnd();
    L90:
        ScopeUpdateScope r4 = r5.endRestartGroup();
        if (r4 == null) goto L94;
        r4.updateScope(new NavigationRailKt$$ExternalSyntheticLambda6(r17, r18, r19, r21));
        return;
    L94:
        return;
    L31:
        if (ComposerKt.isTraceInProgress() == false) goto L33;
        ComposerKt.traceEventStart(-1276874318, r6, -1, "androidx.compose.material.NavigationRailItemBaselineLayout (NavigationRail.kt:317)");
    L33:
        ComposerKt.sourceInformationMarkerStart(r5, 1284441170, "CC(remember):NavigationRail.kt#9igjgp");
        if ((r6 & 112) != 32) goto L36;
        boolean r9 = true;
    L38:
        if ((r6 & 896) == 256) goto L41;
        r11 = false;
    L41:
        boolean r10 = r9 | r11;
        MeasurePolicy r12 = r5.rememberedValue();
        if (r10 == false) goto L44;
    L45:
        r12 = new NavigationRailKt$NavigationRailItemBaselineLayout$2$1(r18, r19);
        r5.updateRememberedValue(r12);
    L46:
        MeasurePolicy r13 = (MeasurePolicy) r12;
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerStart(r5, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        Modifier r14 = Modifier.Companion;
        int r15 = ComposablesKt.getCurrentCompositeKeyHash(r5, 0);
        CompositionLocalMap r16 = r5.getCurrentCompositionLocalMap();
        Modifier r22 = ComposedModifierKt.materializeModifier(r5, r14);
        Function0 r110 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r5, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r5.getApplier() instanceof Applier) == true) goto L49;
        ComposablesKt.invalidApplier();
    L49:
        r5.startReusableNode();
        if (r5.getInserting() == false) goto L52;
        r5.createNode(r110);
    L53:
        Composer r111 = Updater.constructor-impl(r5);
        Updater.set-impl(r111, r13, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r111, r16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r23 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r111.getInserting() == false) goto L56;
    L57:
        r111.updateRememberedValue(Integer.valueOf(r15));
        r111.apply(Integer.valueOf(r15), r23);
    L58:
        Updater.set-impl(r111, r22, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r5, -1177287557, "C319@13737L41:NavigationRail.kt#jmzs0o");
        Modifier r24 = LayoutIdKt.layoutId(Modifier.Companion, "icon");
        ComposerKt.sourceInformationMarkerStart(r5, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r112 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r5, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r113 = ComposablesKt.getCurrentCompositeKeyHash(r5, 0);
        CompositionLocalMap r114 = r5.getCurrentCompositionLocalMap();
        Modifier r25 = ComposedModifierKt.materializeModifier(r5, r24);
        Function0 r26 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r5, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r5.getApplier() instanceof Applier) == true) goto L61;
        ComposablesKt.invalidApplier();
    L61:
        r5.startReusableNode();
        if (r5.getInserting() == false) goto L64;
        r5.createNode(r26);
    L65:
        Composer r27 = Updater.constructor-impl(r5);
        Updater.set-impl(r27, r112, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r27, r114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r115 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r27.getInserting() == false) goto L68;
    L69:
        r27.updateRememberedValue(Integer.valueOf(r113));
        r27.apply(Integer.valueOf(r113), r115);
    L70:
        Updater.set-impl(r27, r25, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r5, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r116 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r5, -491319352, "C319@13770L6:NavigationRail.kt#jmzs0o");
        r17.invoke(r5, Integer.valueOf(r6 & 14));
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerEnd(r5);
        r5.endNode();
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerEnd(r5);
        if (r18 == null) goto L85;
        r5.startReplaceGroup(-1177221249);
        ComposerKt.sourceInformation(r5, "321@13820L80");
        Modifier r117 = AlphaKt.alpha(LayoutIdKt.layoutId(Modifier.Companion, "label"), r19);
        ComposerKt.sourceInformationMarkerStart(r5, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r28 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r5, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r29 = ComposablesKt.getCurrentCompositeKeyHash(r5, 0);
        CompositionLocalMap r118 = r5.getCurrentCompositionLocalMap();
        Modifier r119 = ComposedModifierKt.materializeModifier(r5, r117);
        Function0 r120 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r5, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r5.getApplier() instanceof Applier) == true) goto L75;
        ComposablesKt.invalidApplier();
    L75:
        r5.startReusableNode();
        if (r5.getInserting() == false) goto L78;
        r5.createNode(r120);
    L79:
        Composer r121 = Updater.constructor-impl(r5);
        Updater.set-impl(r121, r28, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r121, r118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r30 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r121.getInserting() == false) goto L82;
    L83:
        r121.updateRememberedValue(Integer.valueOf(r29));
        r121.apply(Integer.valueOf(r29), r30);
    L84:
        Updater.set-impl(r121, r119, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r5, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r31 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r5, -1391280638, "C321@13891L7:NavigationRail.kt#jmzs0o");
        r18.invoke(r5, Integer.valueOf((r6 >> 3) & 14));
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerEnd(r5);
        r5.endNode();
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerEnd(r5);
        r5.endReplaceGroup();
    L86:
        ComposerKt.sourceInformationMarkerEnd(r5);
        r5.endNode();
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerEnd(r5);
        if (ComposerKt.isTraceInProgress() == false) goto L90;
        ComposerKt.traceEventEnd();
        goto L90
    L82:
        if (Intrinsics.areEqual(r121.rememberedValue(), Integer.valueOf(r29)) == true) goto L84;
    L78:
        r5.useNode();
        goto L79
    L85:
        r5.startReplaceGroup(-1177121305);
        r5.endReplaceGroup();
        goto L86
    L68:
        if (Intrinsics.areEqual(r27.rememberedValue(), Integer.valueOf(r113)) == true) goto L70;
    L64:
        r5.useNode();
        goto L65
    L56:
        if (Intrinsics.areEqual(r111.rememberedValue(), Integer.valueOf(r15)) == true) goto L58;
    L52:
        r5.useNode();
        goto L53
    L44:
        if (r12 != Composer.Companion.getEmpty()) goto L46;
    L36:
        r9 = false;
        goto L38
    L27:
        r8 = false;
        goto L29
    L20:
        if (r5.changed(r19) == false) goto L22;
        int r32 = 256;
    L23:
        r6 = r6 | r32;
        goto L24
    L22:
        r32 = 128;
        goto L23
    L5:
        if (r5.changedInstance(r17) == false) goto L7;
        int r33 = 4;
    L8:
        r6 = r33 | r21;
        goto L11
    L7:
        r33 = 2;
        goto L8
    }

    /* JADX INFO: renamed from: placeIcon-3p2s80s, reason: not valid java name */
    private static final MeasureResult m2418placeIcon3p2s80s(MeasureScope r9, final Placeable r10, long r11) {
        final int r0 = Math.max(0, (Constraints.getMaxWidth-impl(r11) - r10.getWidth()) / 2);
        final int r1 = Math.max(0, (Constraints.getMaxHeight-impl(r11) - r10.getHeight()) / 2);
        return MeasureScope.layout$default(r9, Constraints.getMaxWidth-impl(r11), Constraints.getMaxHeight-impl(r11), null, new NavigationRailKt$$ExternalSyntheticLambda5(r10, r0, r1), 4, null);
    }

    private static final Unit placeIcon_3p2s80s$lambda$12(Placeable r7, int r8, int r9, Placeable.PlacementScope r10) {
        Placeable.PlacementScope.placeRelative$default(r10, r7, r8, r9, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: placeLabelAndIcon-DIyivk0, reason: not valid java name */
    private static final MeasureResult m2419placeLabelAndIconDIyivk0(MeasureScope r12, final Placeable r13, final Placeable r14, long r15, final float r17) {
        int r1 = r13.get(AlignmentLineKt.getLastBaseline());
        final int r6 = (Constraints.getMaxHeight-impl(r15) - r1) - r12.roundToPx-0680j_4(ItemLabelBaselineBottomOffset);
        final int r5 = (Constraints.getMaxWidth-impl(r15) - r13.getWidth()) / 2;
        final int r10 = r12.roundToPx-0680j_4(ItemIconTopOffset);
        int r2 = (Constraints.getMaxHeight-impl(r15) - r14.getHeight()) / 2;
        final int r9 = (Constraints.getMaxWidth-impl(r15) - r14.getWidth()) / 2;
        final int r7 = MathKt.roundToInt((r2 - r10) * (1 - r17));
        return MeasureScope.layout$default(r12, Constraints.getMaxWidth-impl(r15), Constraints.getMaxHeight-impl(r15), null, new NavigationRailKt$$ExternalSyntheticLambda1(r17, r13, r5, r6, r7, r14, r9, r10), 4, null);
    }

    private static final Unit placeLabelAndIcon_DIyivk0$lambda$13(float r7, Placeable r8, int r9, int r10, int r11, Placeable r12, int r13, int r14, Placeable.PlacementScope r15) {
        if (r7 != 0.0f) goto L5;
        Placeable.PlacementScope r16 = r15;
    L6:
        Placeable.PlacementScope.placeRelative$default(r16, r12, r13, r14 + r11, 0.0f, 4, null);
        return Unit.INSTANCE;
    L5:
        Placeable.PlacementScope.placeRelative$default(r15, r8, r9, r10 + r11, 0.0f, 4, null);
        r16 = r15;
        goto L6
    }

    static {
        NavigationRailAnimationSpec = new TweenSpec(AnimationConstants.DefaultDurationMillis, 0, EasingKt.getFastOutSlowInEasing(), 2, null);
        NavigationRailItemSize = Dp.constructor-impl(72);
        NavigationRailItemCompactSize = Dp.constructor-impl(56);
        float r0 = 8;
        NavigationRailPadding = Dp.constructor-impl(r0);
        HeaderPadding = Dp.constructor-impl(r0);
        ItemLabelBaselineBottomOffset = Dp.constructor-impl(16);
        ItemIconTopOffset = Dp.constructor-impl(14);
        ZeroInsets = WindowInsetsKt.m1116WindowInsetsa9UjIt4$default(Dp.constructor-impl(0), 0.0f, 0.0f, 0.0f, 14, null);
    }

    private static final float NavigationRailTransition_Klgx_Pg$lambda$5(State<Float> r0) {
        return ((Number) r0.getValue()).floatValue();
    }
}
