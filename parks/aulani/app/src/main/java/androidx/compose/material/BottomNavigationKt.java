package androidx.compose.material;

import androidx.autofill.HintConstants;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationConstants;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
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
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BottomNavigation.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000x\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a]\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aU\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0091\u0001\u0010\u0014\u001a\u00020\u0001*\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00182\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00010\u0018¢\u0006\u0002\b\u000e2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00162\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0018¢\u0006\u0002\b\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u00162\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u00072\b\b\u0002\u0010 \u001a\u00020\u0007H\u0007¢\u0006\u0004\b!\u0010\"\u001aO\u0010#\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00162&\u0010\u000b\u001a\"\u0012\u0013\u0012\u00110&¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\u000eH\u0003¢\u0006\u0004\b*\u0010+\u001a?\u0010,\u001a\u00020\u00012\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00010\u0018¢\u0006\u0002\b\u000e2\u0013\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0018¢\u0006\u0002\b\u000e2\b\b\u0001\u0010-\u001a\u00020&H\u0003¢\u0006\u0002\u0010.\u001a#\u0010/\u001a\u000200*\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0002¢\u0006\u0004\b6\u00107\u001a5\u00108\u001a\u000200*\u0002012\u0006\u00109\u001a\u0002032\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\b\b\u0001\u0010-\u001a\u00020&H\u0002¢\u0006\u0004\b:\u0010;\"\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020&0=X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010>\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010?\"\u0010\u0010@\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010?\"\u0010\u0010A\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010?\"\u000e\u0010B\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006C²\u0006\n\u0010)\u001a\u00020&X\u008a\u0084\u0002"}, d2 = {"BottomNavigation", "", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "modifier", "Landroidx/compose/ui/Modifier;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "elevation", "Landroidx/compose/ui/unit/Dp;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "BottomNavigation-_UMDTes", "(Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "BottomNavigation-PEIptTM", "(Landroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "BottomNavigationItem", "selected", "", "onClick", "Lkotlin/Function0;", "icon", "enabled", "label", "alwaysShowLabel", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "selectedContentColor", "unselectedContentColor", "BottomNavigationItem-jY6E1Zs", "(Landroidx/compose/foundation/layout/RowScope;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;JJLandroidx/compose/runtime/Composer;III)V", "BottomNavigationTransition", "activeColor", "inactiveColor", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "animationProgress", "BottomNavigationTransition-Klgx-Pg", "(JJZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "BottomNavigationItemBaselineLayout", "iconPositionAnimationProgress", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLandroidx/compose/runtime/Composer;I)V", "placeIcon", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "iconPlaceable", "Landroidx/compose/ui/layout/Placeable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "placeIcon-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;J)Landroidx/compose/ui/layout/MeasureResult;", "placeLabelAndIcon", "labelPlaceable", "placeLabelAndIcon-DIyivk0", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;JF)Landroidx/compose/ui/layout/MeasureResult;", "BottomNavigationAnimationSpec", "Landroidx/compose/animation/core/TweenSpec;", "BottomNavigationHeight", "F", "BottomNavigationItemHorizontalPadding", "CombinedItemTextBaseline", "ZeroInsets", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BottomNavigationKt {
    private static final TweenSpec<Float> BottomNavigationAnimationSpec = null;
    private static final float BottomNavigationHeight = 0.0f;
    private static final float BottomNavigationItemHorizontalPadding = 0.0f;
    private static final float CombinedItemTextBaseline = 0.0f;
    private static final WindowInsets ZeroInsets = null;

    /* JADX INFO: renamed from: $r8$lambda$8vYHJPo-CarvQakvksaw91pupz0, reason: not valid java name */
    public static /* synthetic */ Unit m2210$r8$lambda$8vYHJPoCarvQakvksaw91pupz0(RowScope r0, boolean r1, Function0 r2, Function2 r3, Modifier r4, boolean r5, Function2 r6, boolean r7, MutableInteractionSource r8, long r9, long r11, int r13, int r14, int r15, Composer r16, int r17) {
        return BottomNavigationItem_jY6E1Zs$lambda$4(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r13, r14, r15, r16, r17);
    }

    /* JADX INFO: renamed from: $r8$lambda$957tgTPKy3o63hVnW-tkvSUzCZc, reason: not valid java name */
    public static /* synthetic */ Unit m2211$r8$lambda$957tgTPKy3o63hVnWtkvSUzCZc(WindowInsets r0, Modifier r1, long r2, long r4, float r6, Function3 r7, int r8, int r9, Composer r10, int r11) {
        return BottomNavigation__UMDTes$lambda$0(r0, r1, r2, r4, r6, r7, r8, r9, r10, r11);
    }

    public static /* synthetic */ Unit $r8$lambda$G0EoDCrYewjBGjEuR7x9R5UXhJk(Placeable r0, int r1, Placeable.PlacementScope r2) {
        return placeIcon_3p2s80s$lambda$12(r0, r1, r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$_B8iwX_zZTrKN8DXH-B3kA8Wz2s, reason: not valid java name */
    public static /* synthetic */ Unit m2212$r8$lambda$_B8iwX_zZTrKN8DXHB3kA8Wz2s(long r0, long r2, boolean r4, Function3 r5, int r6, Composer r7, int r8) {
        return BottomNavigationTransition_Klgx_Pg$lambda$6(r0, r2, r4, r5, r6, r7, r8);
    }

    public static /* synthetic */ Unit $r8$lambda$_OLK9sAwIPO_yBLfex3kKcFQcYM(Function2 r0, Function2 r1, float r2, int r3, Composer r4, int r5) {
        return BottomNavigationItemBaselineLayout$lambda$11(r0, r1, r2, r3, r4, r5);
    }

    /* JADX INFO: renamed from: $r8$lambda$bcUSws-ZqePRBOik8Bp7YW6ff9k, reason: not valid java name */
    public static /* synthetic */ Unit m2213$r8$lambda$bcUSwsZqePRBOik8Bp7YW6ff9k(float r0, Placeable r1, int r2, int r3, int r4, Placeable r5, int r6, int r7, Placeable.PlacementScope r8) {
        return placeLabelAndIcon_DIyivk0$lambda$13(r0, r1, r2, r3, r4, r5, r6, r7, r8);
    }

    public static /* synthetic */ Unit $r8$lambda$t9z1bAG4vTjI93Wn25urKWfxVDY(Modifier r0, long r1, long r3, float r5, Function3 r6, int r7, int r8, Composer r9, int r10) {
        return BottomNavigation_PEIptTM$lambda$1(r0, r1, r3, r5, r6, r7, r8, r9, r10);
    }

    private static final Unit BottomNavigationItemBaselineLayout$lambda$11(Function2 r0, Function2 r1, float r2, int r3, Composer r4, int r5) {
        BottomNavigationItemBaselineLayout(r0, r1, r2, r4, RecomposeScopeImplKt.updateChangedFlags(r3 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit BottomNavigationItem_jY6E1Zs$lambda$4(RowScope r18, boolean r19, Function0 r20, Function2 r21, Modifier r22, boolean r23, Function2 r24, boolean r25, MutableInteractionSource r26, long r27, long r29, int r31, int r32, int r33, Composer r34, int r35) {
        m2216BottomNavigationItemjY6E1Zs(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r29, r34, RecomposeScopeImplKt.updateChangedFlags(r31 | 1), RecomposeScopeImplKt.updateChangedFlags(r32), r33);
        return Unit.INSTANCE;
    }

    private static final Unit BottomNavigationTransition_Klgx_Pg$lambda$6(long r8, long r10, boolean r12, Function3 r13, int r14, Composer r15, int r16) {
        m2217BottomNavigationTransitionKlgxPg(r8, r10, r12, r13, r15, RecomposeScopeImplKt.updateChangedFlags(r14 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit BottomNavigation_PEIptTM$lambda$1(Modifier r11, long r12, long r14, float r16, Function3 r17, int r18, int r19, Composer r20, int r21) {
        m2214BottomNavigationPEIptTM(r11, r12, r14, r16, r17, r20, RecomposeScopeImplKt.updateChangedFlags(r18 | 1), r19);
        return Unit.INSTANCE;
    }

    private static final Unit BottomNavigation__UMDTes$lambda$0(WindowInsets r12, Modifier r13, long r14, long r16, float r18, Function3 r19, int r20, int r21, Composer r22, int r23) {
        m2215BottomNavigation_UMDTes(r12, r13, r14, r16, r18, r19, r22, RecomposeScopeImplKt.updateChangedFlags(r20 | 1), r21);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$BottomNavigationItemBaselineLayout(Function2 r0, Function2 r1, float r2, Composer r3, int r4) {
        BottomNavigationItemBaselineLayout(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ float access$BottomNavigationTransition_Klgx_Pg$lambda$5(State r0) {
        return BottomNavigationTransition_Klgx_Pg$lambda$5(r0);
    }

    public static final /* synthetic */ float access$getBottomNavigationHeight$p() {
        return BottomNavigationHeight;
    }

    /* JADX INFO: renamed from: access$placeIcon-3p2s80s, reason: not valid java name */
    public static final /* synthetic */ MeasureResult m2218access$placeIcon3p2s80s(MeasureScope r0, Placeable r1, long r2) {
        return m2220placeIcon3p2s80s(r0, r1, r2);
    }

    /* JADX INFO: renamed from: access$placeLabelAndIcon-DIyivk0, reason: not valid java name */
    public static final /* synthetic */ MeasureResult m2219access$placeLabelAndIconDIyivk0(MeasureScope r0, Placeable r1, Placeable r2, long r3, float r5) {
        return m2221placeLabelAndIconDIyivk0(r0, r1, r2, r3, r5);
    }

    /* JADX INFO: renamed from: BottomNavigation-_UMDTes, reason: not valid java name */
    public static final void m2215BottomNavigation_UMDTes(final WindowInsets r22, Modifier r23, long r24, long r26, float r28, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r29, Composer r30, final int r31, final int r32) {
        Composer r2 = r30.startRestartGroup(-636542119);
        ComposerKt.sourceInformation(r2, "C(BottomNavigation)N(windowInsets,modifier,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,elevation:c#ui.unit.Dp,content)112@4927L314,107@4782L459:BottomNavigation.kt#jmzs0o");
        if ((r32 & 1) == 0) goto L6;
        int r3 = r31 | 6;
    L13:
        int r4 = r32 & 2;
        if (r4 == 0) goto L17;
        r3 = r3 | 48;
    L23:
        Modifier r5 = r23;
    L25:
        if ((r31 & 384) == 0) goto L27;
        long r6 = r24;
    L36:
        if ((r31 & 3072) == 0) goto L38;
        long r10 = r26;
    L46:
        int r12 = r32 & 16;
        if (r12 == 0) goto L50;
        r3 = r3 | 24576;
    L56:
        float r13 = r28;
    L58:
        if ((r32 & 32) == 0) goto L61;
        r3 = r3 | 196608;
    L68:
        if ((74899 & r3) == 74898) goto L70;
        boolean r14 = true;
    L72:
        if (r2.shouldExecute(r14, r3 & 1) == false) goto L102;
        r2.startDefaults();
        ComposerKt.sourceInformation(r2, "102@4589L6,103@4638L32");
        if ((r31 & 1) != 0) goto L76;
    L85:
        if (r4 == 0) goto L88;
        r5 = (Modifier) Modifier.Companion;
    L88:
        if ((r32 & 4) == 0) goto L91;
        r6 = ColorsKt.getPrimarySurface(MaterialTheme.INSTANCE.getColors(r2, 6));
        r3 = r3 & (-897);
    L91:
        if ((r32 & 8) == 0) goto L93;
        r10 = ColorsKt.m2295contentColorForek8zF_U(r6, r2, (r3 >> 6) & 14);
        r3 = r3 & (-7169);
    L93:
        if (r12 != 0) goto L94;
    L84:
        long r15 = r10;
        float r17 = r13;
        Modifier r11 = r5;
        long r16 = r6;
    L95:
        r2.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L98;
        ComposerKt.traceEventStart(-636542119, r3, -1, "androidx.compose.material.BottomNavigation (BottomNavigation.kt:106)");
    L98:
        Composer r19 = r2;
        SurfaceKt.m2514SurfaceFjzlyU(r11, null, r16, r15, null, r17, ComposableLambdaKt.rememberComposableLambda(807373717, true, new BottomNavigationKt$BottomNavigation$1(r22, r29), r2, 54), r19, (((((r3 >> 3) & 14) | 1572864) | (r3 & 896)) | (r3 & 7168)) | ((r3 << 3) & 458752), 18);
        if (ComposerKt.isTraceInProgress() == false) goto L101;
        ComposerKt.traceEventEnd();
    L101:
        final Modifier r7 = r11;
        final long r8 = r16;
        final long r9 = r15;
        final float r18 = r17;
    L103:
        ScopeUpdateScope r110 = r19.endRestartGroup();
        if (r110 == null) goto L107;
        r110.updateScope(new BottomNavigationKt$$ExternalSyntheticLambda5(r22, r7, r8, r9, r18, r29, r31, r32));
        return;
    L107:
        return;
    L94:
        r17 = BottomNavigationDefaults.INSTANCE.m2209getElevationD9Ej5fM();
        r16 = r6;
        r15 = r10;
        r11 = r5;
        goto L95
    L76:
        if (r2.getDefaultsInvalid() == true) goto L85;
        r2.skipToGroupEnd();
        if ((r32 & 4) == 0) goto L82;
        r3 = r3 & (-897);
    L82:
        if ((r32 & 8) == 0) goto L84;
        r3 = r3 & (-7169);
        goto L84
    L102:
        r19 = r2;
        r19.skipToGroupEnd();
        r7 = r5;
        r8 = r6;
        r9 = r10;
        r18 = r13;
        goto L103
    L70:
        r14 = false;
        goto L72
    L61:
        if ((r31 & 196608) != 0) goto L68;
        if (r2.changedInstance(r29) == false) goto L65;
        int r111 = 131072;
    L66:
        r3 = r3 | r111;
        goto L68
    L65:
        r111 = 65536;
        goto L66
    L50:
        if ((r31 & 24576) != 0) goto L56;
        r13 = r28;
        if (r2.changed(r13) == false) goto L54;
        int r112 = 16384;
    L55:
        r3 = r3 | r112;
        goto L58
    L54:
        r112 = 8192;
        goto L55
    L38:
        if ((r32 & 8) != 0) goto L42;
        r10 = r26;
        if (r2.changed(r10) == false) goto L43;
        int r113 = 2048;
    L44:
        r3 = r3 | r113;
    L43:
        r113 = 1024;
        goto L44
    L42:
        r10 = r26;
        goto L43
    L27:
        if ((r32 & 4) != 0) goto L31;
        r6 = r24;
        if (r2.changed(r6) == false) goto L32;
        int r114 = 256;
    L33:
        r3 = r3 | r114;
    L32:
        r114 = 128;
        goto L33
    L31:
        r6 = r24;
        goto L32
    L17:
        if ((r31 & 48) != 0) goto L23;
        r5 = r23;
        if (r2.changed(r5) == false) goto L21;
        int r20 = 32;
    L22:
        r3 = r3 | r20;
        goto L25
    L21:
        r20 = 16;
        goto L22
    L6:
        if ((r31 & 6) == 0) goto L8;
        r3 = r31;
        goto L13
    L8:
        if (r2.changed(r22) == false) goto L10;
        int r21 = 4;
    L11:
        r3 = r21 | r31;
        goto L13
    L10:
        r21 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: BottomNavigation-PEIptTM, reason: not valid java name */
    public static final void m2214BottomNavigationPEIptTM(Modifier r22, long r23, long r25, float r27, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r28, Composer r29, final int r30, final int r31) {
        Composer r1 = r29.startRestartGroup(783675913);
        ComposerKt.sourceInformation(r1, "C(BottomNavigation)N(modifier,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,elevation:c#ui.unit.Dp,content)162@6934L89:BottomNavigation.kt#jmzs0o");
        int r2 = r31 & 1;
        if (r2 == 0) goto L6;
        int r4 = r30 | 6;
        Modifier r3 = r22;
    L14:
        if ((r30 & 48) == 0) goto L16;
        long r5 = r23;
    L25:
        if ((r30 & 384) != 0) goto L33;
        long r9 = r25;
        if ((r31 & 4) == 0) goto L29;
    L31:
        int r7 = 128;
    L32:
        r4 = r4 | r7;
    L34:
        int r8 = r31 & 8;
        if (r8 == 0) goto L38;
        r4 = r4 | 3072;
    L44:
        float r11 = r27;
    L46:
        if ((r31 & 16) == 0) goto L49;
        r4 = r4 | 24576;
    L57:
        if ((r4 & 9363) == 9362) goto L59;
        boolean r13 = true;
    L61:
        if (r1.shouldExecute(r13, r4 & 1) == false) goto L94;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "157@6741L6,158@6790L32");
        int r14 = 6;
        if ((r30 & 1) != 0) goto L65;
    L74:
        if (r2 == 0) goto L76;
        Modifier r6 = (Modifier) Modifier.Companion;
    L78:
        if ((r31 & 2) == 0) goto L81;
        r5 = ColorsKt.getPrimarySurface(MaterialTheme.INSTANCE.getColors(r1, 6));
        r4 = r4 & (-113);
    L81:
        if ((r31 & 4) == 0) goto L83;
        r9 = ColorsKt.m2295contentColorForek8zF_U(r5, r1, (r4 >> 3) & 14);
        r4 = r4 & (-897);
    L83:
        if (r8 == 0) goto L85;
        long r15 = r9;
        float r16 = BottomNavigationDefaults.INSTANCE.m2209getElevationD9Ej5fM();
    L86:
        long r12 = r5;
    L87:
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L90;
        ComposerKt.traceEventStart(783675913, r4, -1, "androidx.compose.material.BottomNavigation (BottomNavigation.kt:161)");
    L90:
        int r0 = r4 << 3;
        Composer r17 = r1;
        m2215BottomNavigation_UMDTes(ZeroInsets, r6, r12, r15, r16, r28, r17, ((((r14 | (r0 & 112)) | (r0 & 896)) | (r0 & 7168)) | (57344 & r0)) | (r0 & 458752), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L93;
        ComposerKt.traceEventEnd();
    L93:
        final Modifier r10 = r6;
        final long r18 = r12;
        final long r19 = r15;
        final float r20 = r16;
    L95:
        ScopeUpdateScope r110 = r17.endRestartGroup();
        if (r110 == null) goto L99;
        r110.updateScope(new BottomNavigationKt$$ExternalSyntheticLambda1(r10, r18, r19, r20, r28, r30, r31));
        return;
    L99:
        return;
    L85:
        r15 = r9;
        r16 = r11;
        goto L86
    L76:
        r6 = r3;
        goto L78
    L65:
        if (r1.getDefaultsInvalid() == true) goto L74;
        r1.skipToGroupEnd();
        if ((r31 & 2) == 0) goto L71;
        r4 = r4 & (-113);
    L71:
        if ((r31 & 4) == 0) goto L73;
        r4 = r4 & (-897);
    L73:
        r16 = r11;
        r14 = 6;
        r12 = r5;
        r15 = r9;
        r6 = r3;
        goto L87
    L94:
        r17 = r1;
        r17.skipToGroupEnd();
        r10 = r3;
        r18 = r5;
        r19 = r9;
        r20 = r11;
        goto L95
    L59:
        r13 = false;
        goto L61
    L49:
        if ((r30 & 24576) != 0) goto L57;
        if (r1.changedInstance(r28) == false) goto L53;
        int r111 = 16384;
    L54:
        r4 = r4 | r111;
        goto L57
    L53:
        r111 = 8192;
        goto L54
    L38:
        if ((r30 & 3072) != 0) goto L44;
        r11 = r27;
        if (r1.changed(r11) == false) goto L42;
        int r112 = 2048;
    L43:
        r4 = r4 | r112;
        goto L46
    L42:
        r112 = 1024;
        goto L43
    L29:
        if (r1.changed(r9) == false) goto L31;
        r7 = 256;
        goto L32
    L33:
        r9 = r25;
        goto L34
    L16:
        if ((r31 & 2) != 0) goto L20;
        r5 = r23;
        if (r1.changed(r5) == false) goto L21;
        int r21 = 32;
    L22:
        r4 = r4 | r21;
    L21:
        r21 = 16;
        goto L22
    L20:
        r5 = r23;
        goto L21
    L6:
        if ((r30 & 6) != 0) goto L12;
        r3 = r22;
        if (r1.changed(r3) == false) goto L10;
        int r24 = 4;
    L11:
        r4 = r24 | r30;
        goto L14
    L10:
        r24 = 2;
        goto L11
    L12:
        r3 = r22;
        r4 = r30;
        goto L14
    }

    /* JADX INFO: renamed from: BottomNavigationItem-jY6E1Zs, reason: not valid java name */
    public static final void m2216BottomNavigationItemjY6E1Zs(final RowScope r25, final boolean r26, final Function0<Unit> r27, final Function2<? super Composer, ? super Integer, Unit> r28, Modifier r29, boolean r30, final Function2<? super Composer, ? super Integer, Unit> r31, boolean r32, MutableInteractionSource r33, long r34, long r36, Composer r38, final int r39, final int r40, final int r41) {
        Composer r2 = r38.startRestartGroup(-1744464261);
        ComposerKt.sourceInformation(r2, "C(BottomNavigationItem)N(selected,onClick,icon,modifier,enabled,label,alwaysShowLabel,interactionSource,selectedContentColor:c#ui.graphics.Color,unselectedContentColor:c#ui.graphics.Color)221@10008L773:BottomNavigation.kt#jmzs0o");
        if ((Integer.MIN_VALUE & r41) == 0) goto L6;
        int r7 = r39 | 6;
    L14:
        if ((r41 & 1) == 0) goto L17;
        r7 = r7 | 48;
    L23:
        boolean r8 = r26;
    L25:
        if ((r41 & 2) == 0) goto L28;
        r7 = r7 | 384;
    L34:
        Function0<Unit> r9 = r27;
    L36:
        if ((r41 & 4) == 0) goto L39;
        r7 = r7 | 3072;
    L45:
        int r10 = r41 & 8;
        if (r10 == 0) goto L49;
        r7 = r7 | 24576;
    L55:
        Modifier r11 = r29;
    L56:
        int r12 = r41 & 16;
        if (r12 == 0) goto L60;
        r7 = r7 | 196608;
    L66:
        boolean r13 = r30;
    L67:
        int r15 = r41 & 32;
        if (r15 == 0) goto L71;
        r7 = r7 | 1572864;
    L77:
        int r16 = r41 & 64;
        if (r16 == 0) goto L81;
        r7 = r7 | 12582912;
    L87:
        int r6 = r41 & 128;
        if (r6 == 0) goto L91;
        r7 = r7 | 100663296;
    L98:
        if ((r39 & 805306368) == 0) goto L100;
        int r1 = r6;
    L109:
        if ((r40 & 6) == 0) goto L111;
        int r3 = r40;
    L118:
        int r310 = r3;
        if ((r7 & 306783379) == 306783378) goto L121;
    L124:
        boolean r4 = true;
    L126:
        if (r2.shouldExecute(r4, r7 & 1) == false) goto L184;
        r2.startDefaults();
        ComposerKt.sourceInformation(r2, "206@9325L7,207@9417L6");
        Function2 r18 = null;
        if ((r39 & 1) != 0) goto L130;
    L140:
        if (r10 == 0) goto L142;
        Modifier r5 = (Modifier) Modifier.Companion;
    L143:
        if (r12 == 0) goto L145;
        r13 = true;
    L145:
        if (r15 == 0) goto L147;
        r31 = null;
    L148:
        if (r16 == 0) goto L150;
        final boolean r14 = true;
    L151:
        if (r1 == 0) goto L153;
        r33 = null;
    L155:
        if ((r41 & 256) == 0) goto L157;
        CompositionLocal r17 = ContentColorKt.getLocalContentColor();
        ComposerKt.sourceInformationMarkerStart(r2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r19 = r2.consume(r17);
        ComposerKt.sourceInformationMarkerEnd(r2);
        r34 = ((Color) r19).unbox-impl();
        r7 = r7 & (-1879048193);
    L159:
        if ((r41 & 512) == 0) goto L161;
        r36 = Color.copy-wmQWz5c$default(r34, ContentAlpha.INSTANCE.getMedium(r2, 6), 0.0f, 0.0f, 0.0f, 14, null);
        int r20 = r310 & (-15);
    L162:
        r2.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L165;
        ComposerKt.traceEventStart(-1744464261, r7, r20, "androidx.compose.material.BottomNavigationItem (BottomNavigation.kt:208)");
    L165:
        if (r31 != null) goto L167;
        r2.startReplaceGroup(-229962826);
        r2.endReplaceGroup();
    L168:
        final Function2 r0 = r18;
        Modifier r210 = r5;
        boolean r35 = r8;
        MutableInteractionSource r37 = r33;
        Modifier r21 = RowScope.weight$default(r25, SelectableKt.m1407selectableO2vRcR0(r210, r35, r37, RippleKt.m2463rippleH2RKhps$default(false, 0.0f, r34, 2, null), r13, Role.box-impl(Role.Companion.getTab-o7Vup1c()), r9), 1.0f, false, 2, null);
        Alignment r22 = Alignment.Companion.getCenter();
        ComposerKt.sourceInformationMarkerStart(r2, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r23 = BoxKt.maybeCachedBoxMeasurePolicy(r22, false);
        int r110 = r20;
        ComposerKt.sourceInformationMarkerStart(r2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r24 = ComposablesKt.getCurrentCompositeKeyHash(r2, 0);
        CompositionLocalMap r42 = r2.getCurrentCompositionLocalMap();
        Modifier r43 = ComposedModifierKt.materializeModifier(r2, r21);
        Function0 r44 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r2.getApplier() instanceof Applier) == true) goto L171;
        ComposablesKt.invalidApplier();
    L171:
        r2.startReusableNode();
        if (r2.getInserting() == false) goto L174;
        r2.createNode(r44);
    L175:
        Composer r45 = Updater.constructor-impl(r2);
        Updater.set-impl(r45, r23, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r45, r42, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r46 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r45.getInserting() == false) goto L178;
    L179:
        r45.updateRememberedValue(Integer.valueOf(r24));
        r45.apply(Integer.valueOf(r24), r46);
    L180:
        Updater.set-impl(r45, r43, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r2, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r47 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r2, 1642075038, "C234@10470L305,234@10387L388:BottomNavigation.kt#jmzs0o");
        long r211 = r34;
        m2217BottomNavigationTransitionKlgxPg(r211, r36, r26, ComposableLambdaKt.rememberComposableLambda(2011119551, true, new BottomNavigationKt$BottomNavigationItem$1$1(r14, r28, r0), r2, 54), r2, ((((r7 >> 27) & 14) | 3072) | ((r110 << 3) & 112)) | ((r7 << 3) & 896));
        Composer r48 = r2;
        ComposerKt.sourceInformationMarkerEnd(r48);
        ComposerKt.sourceInformationMarkerEnd(r48);
        r48.endNode();
        ComposerKt.sourceInformationMarkerEnd(r48);
        ComposerKt.sourceInformationMarkerEnd(r48);
        ComposerKt.sourceInformationMarkerEnd(r48);
        if (ComposerKt.isTraceInProgress() == false) goto L183;
        ComposerKt.traceEventEnd();
    L183:
        final Modifier r49 = r210;
        final Function2<? super Composer, ? super Integer, Unit> r50 = r31;
        final boolean r51 = r14;
        final MutableInteractionSource r52 = r33;
        final boolean r53 = r13;
        final long r111 = r36;
        final long r112 = r34;
    L185:
        ScopeUpdateScope r54 = r48.endRestartGroup();
        if (r54 == null) goto L189;
        r54.updateScope(new BottomNavigationKt$$ExternalSyntheticLambda4(r25, r26, r27, r28, r49, r53, r50, r51, r52, r112, r111, r39, r40, r41));
        return;
    L189:
        return;
    L178:
        if (Intrinsics.areEqual(r45.rememberedValue(), Integer.valueOf(r24)) == true) goto L180;
    L174:
        r2.useNode();
        goto L175
    L167:
        r2.startReplaceGroup(-229962825);
        ComposerKt.sourceInformation(r2, "*211@9524L168");
        r18 = (Function2) ComposableLambdaKt.rememberComposableLambda(2120789583, true, new BottomNavigationKt$BottomNavigationItem$styledLabel$1$1(r31), r2, 54);
        r2.endReplaceGroup();
        goto L168
    L161:
        r36 = r36;
        r20 = r310;
        goto L162
    L157:
        r34 = r34;
        goto L159
    L153:
        r33 = r33;
        goto L155
    L150:
        r14 = r32;
        goto L151
    L147:
        r31 = r31;
        goto L148
    L142:
        r5 = r11;
        goto L143
    L130:
        if (r2.getDefaultsInvalid() == true) goto L140;
        r2.skipToGroupEnd();
        if ((r41 & 256) == 0) goto L136;
        r7 = r7 & (-1879048193);
    L136:
        if ((r41 & 512) == 0) goto L138;
        r20 = r310 & (-15);
    L139:
        r5 = r11;
        r14 = r32;
        goto L162
    L138:
        r20 = r310;
        goto L139
    L184:
        r48 = r2;
        r48.skipToGroupEnd();
        r50 = r31;
        r51 = r32;
        r52 = r33;
        r49 = r11;
        r53 = r13;
        r112 = r34;
        r111 = r36;
        goto L185
    L121:
        if ((r310 & 3) != 2) goto L124;
        r4 = false;
        goto L126
    L111:
        if ((r41 & 512) == 0) goto L113;
    L115:
        int r55 = 2;
    L116:
        r3 = r40 | r55;
        goto L118
    L113:
        if (r2.changed(r36) == false) goto L115;
        r55 = 4;
        goto L116
    L100:
        if ((r41 & 256) != 0) goto L104;
        r1 = r6;
        if (r2.changed(r34) == false) goto L105;
        int r113 = 536870912;
    L106:
        r7 = r7 | r113;
    L105:
        r113 = 268435456;
        goto L106
    L104:
        r1 = r6;
        goto L105
    L91:
        if ((r39 & 100663296) != 0) goto L98;
        if (r2.changed(r33) == false) goto L95;
        int r114 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r7 = r7 | r114;
        goto L98
    L95:
        r114 = 33554432;
        goto L96
    L81:
        if ((r39 & 12582912) != 0) goto L87;
        if (r2.changed(r32) == false) goto L85;
        int r115 = 8388608;
    L86:
        r7 = r7 | r115;
        goto L87
    L85:
        r115 = 4194304;
        goto L86
    L71:
        if ((r39 & 1572864) != 0) goto L77;
        if (r2.changedInstance(r31) == false) goto L75;
        int r116 = 1048576;
    L76:
        r7 = r7 | r116;
        goto L77
    L75:
        r116 = 524288;
        goto L76
    L60:
        if ((196608 & r39) != 0) goto L66;
        r13 = r30;
        if (r2.changed(r13) == false) goto L64;
        int r117 = 131072;
    L65:
        r7 = r7 | r117;
        goto L67
    L64:
        r117 = 65536;
        goto L65
    L49:
        if ((r39 & 24576) != 0) goto L55;
        r11 = r29;
        if (r2.changed(r11) == false) goto L53;
        int r118 = 16384;
    L54:
        r7 = r7 | r118;
        goto L56
    L53:
        r118 = 8192;
        goto L54
    L39:
        if ((r39 & 3072) != 0) goto L45;
        if (r2.changedInstance(r28) == false) goto L43;
        int r119 = 2048;
    L44:
        r7 = r7 | r119;
        goto L45
    L43:
        r119 = 1024;
        goto L44
    L28:
        if ((r39 & 384) != 0) goto L34;
        r9 = r27;
        if (r2.changedInstance(r9) == false) goto L32;
        int r120 = 256;
    L33:
        r7 = r7 | r120;
        goto L36
    L32:
        r120 = 128;
        goto L33
    L17:
        if ((r39 & 48) != 0) goto L23;
        r8 = r26;
        if (r2.changed(r8) == false) goto L21;
        int r56 = 32;
    L22:
        r7 = r7 | r56;
        goto L25
    L21:
        r56 = 16;
        goto L22
    L6:
        if ((r39 & 6) == 0) goto L8;
        r7 = r39;
        goto L14
    L8:
        if (r2.changed(r25) == false) goto L10;
        int r57 = 4;
    L11:
        r7 = r57 | r39;
        goto L14
    L10:
        r57 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: BottomNavigationTransition-Klgx-Pg, reason: not valid java name */
    private static final void m2217BottomNavigationTransitionKlgxPg(final long r27, final long r29, final boolean r31, final Function3<? super Float, ? super Composer, ? super Integer, Unit> r32, Composer r33, final int r34) {
        Composer r13 = r33.startRestartGroup(616920545);
        ComposerKt.sourceInformation(r13, "C(BottomNavigationTransition)N(activeColor:c#ui.graphics.Color,inactiveColor:c#ui.graphics.Color,selected,content)281@12195L141,291@12550L42,288@12411L181:BottomNavigation.kt#jmzs0o");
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
        r9.updateScope(new BottomNavigationKt$$ExternalSyntheticLambda0(r27, r29, r31, r32, r34));
        return;
    L51:
        return;
    L38:
        if (ComposerKt.isTraceInProgress() == false) goto L40;
        ComposerKt.traceEventStart(616920545, r8, -1, "androidx.compose.material.BottomNavigationTransition (BottomNavigation.kt:279)");
    L40:
        if (r31 == false) goto L42;
        float r0 = 1.0f;
    L43:
        final State<Float> r15 = AnimateAsStateKt.animateFloatAsState(r0, BottomNavigationAnimationSpec, 0.0f, null, null, r13, 48, 28);
        long r18 = ColorKt.lerp-jxsXWHM(r29, r27, BottomNavigationTransition_Klgx_Pg$lambda$5(r15));
        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.box-impl(Color.copy-wmQWz5c$default(r18, 1.0f, 0.0f, 0.0f, 0.0f, 14, null))), ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(Color.getAlpha-impl(r18)))}, ComposableLambdaKt.rememberComposableLambda(343660833, true, new BottomNavigationKt$BottomNavigationTransition$1(r32, r15), r13, 54), r13, ProvidedValue.$stable | 48);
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

    private static final void BottomNavigationItemBaselineLayout(final Function2<? super Composer, ? super Integer, Unit> r17, final Function2<? super Composer, ? super Integer, Unit> r18, final float r19, Composer r20, final int r21) {
        Composer r5 = r20.startRestartGroup(-1481587758);
        ComposerKt.sourceInformation(r5, "C(BottomNavigationItemBaselineLayout)N(icon,label,iconPositionAnimationProgress)323@13622L928,312@13264L1286:BottomNavigation.kt#jmzs0o");
        if ((r21 & 6) == 0) goto L5;
        int r6 = r21;
    L11:
        if ((r21 & 48) != 0) goto L18;
        if (r5.changedInstance(r18) == false) goto L15;
        int r8 = 32;
    L16:
        r6 = r6 | r8;
        goto L18
    L15:
        r8 = 16;
    L18:
        if ((r21 & 384) == 0) goto L20;
    L24:
        boolean r12 = true;
        if ((r6 & 147) == 146) goto L27;
        boolean r9 = true;
    L29:
        if (r5.shouldExecute(r9, r6 & 1) == true) goto L31;
        r5.skipToGroupEnd();
    L90:
        ScopeUpdateScope r4 = r5.endRestartGroup();
        if (r4 == null) goto L94;
        r4.updateScope(new BottomNavigationKt$$ExternalSyntheticLambda6(r17, r18, r19, r21));
        return;
    L94:
        return;
    L31:
        if (ComposerKt.isTraceInProgress() == false) goto L33;
        ComposerKt.traceEventStart(-1481587758, r6, -1, "androidx.compose.material.BottomNavigationItemBaselineLayout (BottomNavigation.kt:311)");
    L33:
        ComposerKt.sourceInformationMarkerStart(r5, 2123326130, "CC(remember):BottomNavigation.kt#9igjgp");
        if ((r6 & 112) != 32) goto L36;
        boolean r7 = true;
    L38:
        if ((r6 & 896) == 256) goto L41;
        r12 = false;
    L41:
        boolean r10 = r7 | r12;
        MeasurePolicy r11 = r5.rememberedValue();
        if (r10 == false) goto L44;
    L45:
        r11 = new BottomNavigationKt$BottomNavigationItemBaselineLayout$2$1(r18, r19);
        r5.updateRememberedValue(r11);
    L46:
        MeasurePolicy r13 = (MeasurePolicy) r11;
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerStart(r5, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        Modifier r14 = Modifier.Companion;
        int r15 = ComposablesKt.getCurrentCompositeKeyHash(r5, 0);
        CompositionLocalMap r16 = r5.getCurrentCompositionLocalMap();
        Modifier r110 = ComposedModifierKt.materializeModifier(r5, r14);
        Function0 r111 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r5, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r5.getApplier() instanceof Applier) == true) goto L49;
        ComposablesKt.invalidApplier();
    L49:
        r5.startReusableNode();
        if (r5.getInserting() == false) goto L52;
        r5.createNode(r111);
    L53:
        Composer r112 = Updater.constructor-impl(r5);
        Updater.set-impl(r112, r13, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r112, r16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r22 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r112.getInserting() == false) goto L56;
    L57:
        r112.updateRememberedValue(Integer.valueOf(r15));
        r112.apply(Integer.valueOf(r15), r22);
    L58:
        Updater.set-impl(r112, r110, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r5, 1977638459, "C313@13281L41:BottomNavigation.kt#jmzs0o");
        Modifier r23 = LayoutIdKt.layoutId(Modifier.Companion, "icon");
        ComposerKt.sourceInformationMarkerStart(r5, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r113 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r5, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r114 = ComposablesKt.getCurrentCompositeKeyHash(r5, 0);
        CompositionLocalMap r115 = r5.getCurrentCompositionLocalMap();
        Modifier r24 = ComposedModifierKt.materializeModifier(r5, r23);
        Function0 r25 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r5, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r5.getApplier() instanceof Applier) == true) goto L61;
        ComposablesKt.invalidApplier();
    L61:
        r5.startReusableNode();
        if (r5.getInserting() == false) goto L64;
        r5.createNode(r25);
    L65:
        Composer r26 = Updater.constructor-impl(r5);
        Updater.set-impl(r26, r113, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r26, r115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r116 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r26.getInserting() == false) goto L68;
    L69:
        r26.updateRememberedValue(Integer.valueOf(r114));
        r26.apply(Integer.valueOf(r114), r116);
    L70:
        Updater.set-impl(r26, r24, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r5, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r117 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r5, -430660824, "C313@13314L6:BottomNavigation.kt#jmzs0o");
        r17.invoke(r5, Integer.valueOf(r6 & 14));
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerEnd(r5);
        r5.endNode();
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerEnd(r5);
        if (r18 == null) goto L85;
        r5.startReplaceGroup(1977704767);
        ComposerKt.sourceInformation(r5, "315@13364L240");
        Modifier r27 = PaddingKt.m1026paddingVpY3zN4$default(AlphaKt.alpha(LayoutIdKt.layoutId(Modifier.Companion, "label"), r19), BottomNavigationItemHorizontalPadding, 0.0f, 2, null);
        ComposerKt.sourceInformationMarkerStart(r5, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r118 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r5, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r28 = ComposablesKt.getCurrentCompositeKeyHash(r5, 0);
        CompositionLocalMap r119 = r5.getCurrentCompositionLocalMap();
        Modifier r29 = ComposedModifierKt.materializeModifier(r5, r27);
        Function0 r120 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r5, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r5.getApplier() instanceof Applier) == true) goto L75;
        ComposablesKt.invalidApplier();
    L75:
        r5.startReusableNode();
        if (r5.getInserting() == false) goto L78;
        r5.createNode(r120);
    L79:
        Composer r30 = Updater.constructor-impl(r5);
        Updater.set-impl(r30, r118, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r30, r119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r121 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r30.getInserting() == false) goto L82;
    L83:
        r30.updateRememberedValue(Integer.valueOf(r28));
        r30.apply(Integer.valueOf(r28), r121);
    L84:
        Updater.set-impl(r30, r29, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r5, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r31 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r5, -1599731230, "C320@13583L7:BottomNavigation.kt#jmzs0o");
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
        if (Intrinsics.areEqual(r30.rememberedValue(), Integer.valueOf(r28)) == true) goto L84;
    L78:
        r5.useNode();
        goto L79
    L85:
        r5.startReplaceGroup(1977958471);
        r5.endReplaceGroup();
        goto L86
    L68:
        if (Intrinsics.areEqual(r26.rememberedValue(), Integer.valueOf(r114)) == true) goto L70;
    L64:
        r5.useNode();
        goto L65
    L56:
        if (Intrinsics.areEqual(r112.rememberedValue(), Integer.valueOf(r15)) == true) goto L58;
    L52:
        r5.useNode();
        goto L53
    L44:
        if (r11 != Composer.Companion.getEmpty()) goto L46;
    L36:
        r7 = false;
        goto L38
    L27:
        r9 = false;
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
    private static final MeasureResult m2220placeIcon3p2s80s(MeasureScope r8, final Placeable r9, long r10) {
        int r3 = ConstraintsKt.constrainHeight-K40F9xA(r10, r8.roundToPx-0680j_4(BottomNavigationHeight));
        final int r11 = (r3 - r9.getHeight()) / 2;
        return MeasureScope.layout$default(r8, r9.getWidth(), r3, null, new BottomNavigationKt$$ExternalSyntheticLambda3(r9, r11), 4, null);
    }

    private static final Unit placeIcon_3p2s80s$lambda$12(Placeable r7, int r8, Placeable.PlacementScope r9) {
        Placeable.PlacementScope.placeRelative$default(r9, r7, 0, r8, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: placeLabelAndIcon-DIyivk0, reason: not valid java name */
    private static final MeasureResult m2221placeLabelAndIconDIyivk0(MeasureScope r13, final Placeable r14, final Placeable r15, long r16, final float r18) {
        int r2 = r13.roundToPx-0680j_4(CombinedItemTextBaseline) - r14.get(AlignmentLineKt.getFirstBaseline());
        int r1 = (r15.getHeight() + r14.getHeight()) + r2;
        int r11 = ConstraintsKt.constrainHeight-K40F9xA(r16, Math.max(r1, r13.roundToPx-0680j_4(BottomNavigationHeight)));
        final int r10 = RangesKt.coerceAtLeast((r11 - r1) / 2, 0);
        int r3 = (r11 - r15.getHeight()) / 2;
        final int r6 = (r15.getHeight() + r10) + r2;
        int r12 = Math.max(r14.getWidth(), r15.getWidth());
        final int r5 = (r12 - r14.getWidth()) / 2;
        final int r9 = (r12 - r15.getWidth()) / 2;
        final int r7 = MathKt.roundToInt((r3 - r10) * (1 - r18));
        return MeasureScope.layout$default(r13, r12, r11, null, new BottomNavigationKt$$ExternalSyntheticLambda2(r18, r14, r5, r6, r7, r15, r9, r10), 4, null);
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
        BottomNavigationAnimationSpec = new TweenSpec(AnimationConstants.DefaultDurationMillis, 0, EasingKt.getFastOutSlowInEasing(), 2, null);
        BottomNavigationHeight = Dp.constructor-impl(56);
        float r0 = 12;
        BottomNavigationItemHorizontalPadding = Dp.constructor-impl(r0);
        CombinedItemTextBaseline = Dp.constructor-impl(r0);
        float r1 = 0;
        ZeroInsets = WindowInsetsKt.m1115WindowInsetsa9UjIt4(Dp.constructor-impl(r1), Dp.constructor-impl(r1), Dp.constructor-impl(r1), Dp.constructor-impl(r1));
    }

    private static final float BottomNavigationTransition_Klgx_Pg$lambda$5(State<Float> r0) {
        return ((Number) r0.getValue()).floatValue();
    }
}
