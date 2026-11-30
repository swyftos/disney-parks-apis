package androidx.compose.material;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: Scaffold.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a¤\u0002\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00012\u0013\b\u0002\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\u0002\b\u00102\u0013\b\u0002\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\u0002\b\u00102\u0019\b\u0002\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0013¢\u0006\u0002\b\u00102\u0013\b\u0002\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\u0002\b\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182 \b\u0002\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\b\u0018\u00010\u0013¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020\"2\b\b\u0002\u0010&\u001a\u00020\"2\u0017\u0010'\u001a\u0013\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\b0\u0013¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b)\u0010*\u001a\u009c\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00012\u0013\b\u0002\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\u0002\b\u00102\u0013\b\u0002\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\u0002\b\u00102\u0019\b\u0002\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0013¢\u0006\u0002\b\u00102\u0013\b\u0002\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\u0002\b\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182 \b\u0002\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\b\u0018\u00010\u0013¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020\"2\b\b\u0002\u0010&\u001a\u00020\"2\u0017\u0010'\u001a\u0013\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\b0\u0013¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b+\u0010,\u001a¥\u0001\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00162\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\u0002\b\u0010¢\u0006\u0002\b02\u001c\u0010'\u001a\u0018\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\b0\u0013¢\u0006\u0002\b\u0010¢\u0006\u0002\b02\u0016\u00101\u001a\u0012\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\u0002\b\u0010¢\u0006\u0002\b02\u0016\u00102\u001a\u0012\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\u0002\b\u0010¢\u0006\u0002\b02\u0006\u0010\t\u001a\u00020\n2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\u0002\b\u0010¢\u0006\u0002\b0H\u0003¢\u0006\u0004\b3\u00104\"\u001c\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010706X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00109\"\u0010\u0010:\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010;¨\u0006<"}, d2 = {"rememberScaffoldState", "Landroidx/compose/material/ScaffoldState;", "drawerState", "Landroidx/compose/material/DrawerState;", "snackbarHostState", "Landroidx/compose/material/SnackbarHostState;", "(Landroidx/compose/material/DrawerState;Landroidx/compose/material/SnackbarHostState;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/ScaffoldState;", "Scaffold", "", "contentWindowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "modifier", "Landroidx/compose/ui/Modifier;", "scaffoldState", "topBar", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "bottomBar", "snackbarHost", "Lkotlin/Function1;", "floatingActionButton", "floatingActionButtonPosition", "Landroidx/compose/material/FabPosition;", "isFloatingActionButtonDocked", "", "drawerContent", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "drawerGesturesEnabled", "drawerShape", "Landroidx/compose/ui/graphics/Shape;", "drawerElevation", "Landroidx/compose/ui/unit/Dp;", "drawerBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "drawerContentColor", "drawerScrimColor", "backgroundColor", "contentColor", "content", "Landroidx/compose/foundation/layout/PaddingValues;", "Scaffold-u4IkXBM", "(Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/ui/Modifier;Landroidx/compose/material/ScaffoldState;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/Shape;FJJJJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "Scaffold-27mzLpw", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/ScaffoldState;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/Shape;FJJJJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "ScaffoldLayout", "isFabDocked", "fabPosition", "Landroidx/compose/ui/UiComposable;", "snackbar", "fab", "ScaffoldLayout-i1QSOvI", "(ZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "LocalFabPlacement", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/material/FabPlacement;", "getLocalFabPlacement", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "FabSpacing", "F", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ScaffoldKt {
    private static final float FabSpacing = 0.0f;
    private static final ProvidableCompositionLocal<FabPlacement> LocalFabPlacement = null;

    /* JADX INFO: renamed from: $r8$lambda$2Vtoq-imj7dVoDfpJrgIs1BTGxU, reason: not valid java name */
    public static /* synthetic */ Unit m2467$r8$lambda$2Vtoqimj7dVoDfpJrgIs1BTGxU(Modifier r0, ScaffoldState r1, Function2 r2, Function2 r3, Function3 r4, Function2 r5, int r6, boolean r7, Function3 r8, boolean r9, Shape r10, float r11, long r12, long r14, long r16, long r18, long r20, Function3 r22, int r23, int r24, int r25, Composer r26, int r27) {
        return Scaffold_27mzLpw$lambda$4(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r16, r18, r20, r22, r23, r24, r25, r26, r27);
    }

    public static /* synthetic */ MeasureResult $r8$lambda$K1Byc1bSBbsJl29rAeIAsxykn_M(Function2 r0, Function2 r1, Function2 r2, int r3, boolean r4, WindowInsets r5, ScaffoldKt$ScaffoldLayout$contentPadding$1$1 r6, Function2 r7, Function3 r8, SubcomposeMeasureScope r9, Constraints r10) {
        return ScaffoldLayout_i1QSOvI$lambda$24$lambda$23(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    public static /* synthetic */ FabPlacement $r8$lambda$NeJYG2uKF5fKldCKBNX0w8j6QnE() {
        return LocalFabPlacement$lambda$26();
    }

    public static /* synthetic */ Unit $r8$lambda$lbww4fJ4fR0ViEhiwr6GGSN8_Og(boolean r0, int r1, Function2 r2, Function3 r3, Function2 r4, Function2 r5, WindowInsets r6, Function2 r7, int r8, Composer r9, int r10) {
        return ScaffoldLayout_i1QSOvI$lambda$25(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    public static /* synthetic */ Unit $r8$lambda$wIob6LYOIDqEwyFefBECAYaX_JI(WindowInsets r0, Modifier r1, ScaffoldState r2, Function2 r3, Function2 r4, Function3 r5, Function2 r6, int r7, boolean r8, Function3 r9, boolean r10, Shape r11, float r12, long r13, long r15, long r17, long r19, long r21, Function3 r23, int r24, int r25, int r26, Composer r27, int r28) {
        return Scaffold_u4IkXBM$lambda$3(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r17, r19, r21, r23, r24, r25, r26, r27, r28);
    }

    public static /* synthetic */ Unit $r8$lambda$yZT2SMdgPEoLKIZtSjXbmn2hphM(List r0, List r1, List r2, List r3, List r4, int r5, int r6, int r7, Integer r8, FabPlacement r9, Integer r10, Placeable.PlacementScope r11) {
        return ScaffoldLayout_i1QSOvI$lambda$24$lambda$23$lambda$22(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    private static final FabPlacement LocalFabPlacement$lambda$26() {
        return null;
    }

    private static final Unit ScaffoldLayout_i1QSOvI$lambda$25(boolean r11, int r12, Function2 r13, Function3 r14, Function2 r15, Function2 r16, WindowInsets r17, Function2 r18, int r19, Composer r20, int r21) {
        m2470ScaffoldLayouti1QSOvI(r11, r12, r13, r14, r15, r16, r17, r18, r20, RecomposeScopeImplKt.updateChangedFlags(r19 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit Scaffold_27mzLpw$lambda$4(Modifier r28, ScaffoldState r29, Function2 r30, Function2 r31, Function3 r32, Function2 r33, int r34, boolean r35, Function3 r36, boolean r37, Shape r38, float r39, long r40, long r42, long r44, long r46, long r48, Function3 r50, int r51, int r52, int r53, Composer r54, int r55) {
        m2468Scaffold27mzLpw(r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r42, r44, r46, r48, r50, r54, RecomposeScopeImplKt.updateChangedFlags(r51 | 1), RecomposeScopeImplKt.updateChangedFlags(r52), r53);
        return Unit.INSTANCE;
    }

    private static final Unit Scaffold_u4IkXBM$lambda$3(WindowInsets r29, Modifier r30, ScaffoldState r31, Function2 r32, Function2 r33, Function3 r34, Function2 r35, int r36, boolean r37, Function3 r38, boolean r39, Shape r40, float r41, long r42, long r44, long r46, long r48, long r50, Function3 r52, int r53, int r54, int r55, Composer r56, int r57) {
        m2469Scaffoldu4IkXBM(r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r44, r46, r48, r50, r52, r56, RecomposeScopeImplKt.updateChangedFlags(r53 | 1), RecomposeScopeImplKt.updateChangedFlags(r54), r55);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: access$ScaffoldLayout-i1QSOvI, reason: not valid java name */
    public static final /* synthetic */ void m2471access$ScaffoldLayouti1QSOvI(boolean r0, int r1, Function2 r2, Function3 r3, Function2 r4, Function2 r5, WindowInsets r6, Function2 r7, Composer r8, int r9) {
        m2470ScaffoldLayouti1QSOvI(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    public static final ScaffoldState rememberScaffoldState(DrawerState r4, SnackbarHostState r5, Composer r6, int r7, int r8) {
        ComposerKt.sourceInformationMarkerStart(r6, 1569641925, "C(rememberScaffoldState)N(drawerState,snackbarHostState)71@2876L39,72@2960L32,73@3013L58:Scaffold.kt#jmzs0o");
        if ((r8 & 1) == 0) goto L6;
        r4 = DrawerKt.rememberDrawerState(DrawerValue.Closed, null, r6, 6, 2);
    L6:
        if ((r8 & 2) == 0) goto L12;
        ComposerKt.sourceInformationMarkerStart(r6, 892373989, "CC(remember):Scaffold.kt#9igjgp");
        Object r9 = r6.rememberedValue();
        if (r9 != Composer.Companion.getEmpty()) goto L10;
        r9 = new SnackbarHostState();
        r6.updateRememberedValue(r9);
    L10:
        r5 = (SnackbarHostState) r9;
        ComposerKt.sourceInformationMarkerEnd(r6);
    L12:
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventStart(1569641925, r7, -1, "androidx.compose.material.rememberScaffoldState (Scaffold.kt:73)");
    L14:
        ComposerKt.sourceInformationMarkerStart(r6, 892375711, "CC(remember):Scaffold.kt#9igjgp");
        Object r10 = r6.rememberedValue();
        if (r10 != Composer.Companion.getEmpty()) goto L17;
        r10 = new ScaffoldState(r4, r5);
        r6.updateRememberedValue(r10);
    L17:
        ScaffoldState r11 = (ScaffoldState) r10;
        ComposerKt.sourceInformationMarkerEnd(r6);
        if (ComposerKt.isTraceInProgress() == false) goto L20;
        ComposerKt.traceEventEnd();
    L20:
        ComposerKt.sourceInformationMarkerEnd(r6);
        return r11;
    }

    /* JADX INFO: renamed from: Scaffold-u4IkXBM, reason: not valid java name */
    public static final void m2469Scaffoldu4IkXBM(final WindowInsets r43, Modifier r44, ScaffoldState r45, Function2<? super Composer, ? super Integer, Unit> r46, Function2<? super Composer, ? super Integer, Unit> r47, Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> r48, Function2<? super Composer, ? super Integer, Unit> r49, int r50, boolean r51, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r52, boolean r53, Shape r54, float r55, long r56, long r58, long r60, long r62, long r64, final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> r66, Composer r67, final int r68, final int r69, final int r70) {
        Composer r4 = r67.startRestartGroup(50073903);
        ComposerKt.sourceInformation(r4, "C(Scaffold)N(contentWindowInsets,modifier,scaffoldState,topBar,bottomBar,snackbarHost,floatingActionButton,floatingActionButtonPosition:c#material.FabPosition,isFloatingActionButtonDocked,drawerContent,drawerGesturesEnabled,drawerShape,drawerElevation:c#ui.unit.Dp,drawerBackgroundColor:c#ui.graphics.Color,drawerContentColor:c#ui.graphics.Color,drawerScrimColor:c#ui.graphics.Color,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,content)197@9490L74,199@9601L1024:Scaffold.kt#jmzs0o");
        if ((r70 & 1) == 0) goto L6;
        int r5 = r68 | 6;
    L13:
        int r8 = r70 & 2;
        if (r8 == 0) goto L17;
        r5 = r5 | 48;
    L23:
        Modifier r11 = r44;
    L25:
        if ((r68 & 384) == 0) goto L27;
        ScaffoldState r12 = r45;
    L35:
        int r15 = r70 & 8;
        int r16 = 1024;
        if (r15 == 0) goto L39;
        r5 = r5 | 3072;
    L46:
        int r18 = r70 & 16;
        int r19 = 16384;
        if (r18 == 0) goto L50;
        r5 = r5 | 24576;
    L56:
        Function2<? super Composer, ? super Integer, Unit> r9 = r47;
    L57:
        int r22 = r70 & 32;
        if (r22 == 0) goto L60;
        r5 = r5 | 196608;
        Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> r10 = r48;
    L67:
        int r27 = r70 & 64;
        if (r27 == 0) goto L70;
        r5 = r5 | 1572864;
        Function2<? super Composer, ? super Integer, Unit> r13 = r49;
    L77:
        int r14 = r70 & 128;
        if (r14 == 0) goto L81;
        r5 = r5 | 12582912;
    L87:
        int r0 = r70 & 256;
        if (r0 == 0) goto L91;
        r5 = r5 | 100663296;
    L98:
        int r1 = r70 & 512;
        if (r1 == 0) goto L102;
        r5 = r5 | 805306368;
    L109:
        int r2 = r70 & 1024;
        if (r2 == 0) goto L113;
        int r35 = r69 | 6;
    L121:
        if ((r69 & 48) != 0) goto L131;
        if ((r70 & 2048) != 0) goto L128;
        if (r4.changed(r54) == false) goto L128;
        int r21 = 32;
    L129:
        r35 = r35 | r21;
    L128:
        r21 = 16;
    L131:
        int r3 = r35;
        int r6 = r70 & 4096;
        if (r6 == 0) goto L134;
        int r23 = r3 | 384;
    L143:
        if ((r69 & 3072) == 0) goto L145;
        int r7 = r6;
    L152:
        int r610 = r7;
        if ((r69 & 24576) != 0) goto L163;
        if ((r70 & 16384) == 0) goto L157;
    L159:
        r19 = 8192;
    L160:
        r23 = r23 | r19;
        goto L163
    L157:
        if (r4.changed(r58) == false) goto L159;
    L163:
        if ((r69 & 196608) != 0) goto L173;
        if ((32768 & r70) == 0) goto L167;
    L169:
        int r17 = 65536;
    L170:
        r23 = r23 | r17;
        goto L173
    L167:
        if (r4.changed(r60) == false) goto L169;
        r17 = 131072;
    L173:
        if ((1572864 & r69) != 0) goto L183;
        if ((r70 & 65536) == 0) goto L177;
    L179:
        int r20 = 524288;
    L180:
        r23 = r23 | r20;
        goto L183
    L177:
        if (r4.changed(r62) == false) goto L179;
        r20 = 1048576;
    L183:
        if ((12582912 & r69) != 0) goto L193;
        if ((r70 & 131072) == 0) goto L187;
    L189:
        int r24 = 4194304;
    L190:
        r23 = r23 | r24;
        goto L193
    L187:
        if (r4.changed(r64) == false) goto L189;
        r24 = 8388608;
    L193:
        if ((262144 & r70) == 0) goto L196;
        r23 = r23 | 100663296;
    L204:
        if ((r5 & 306783379) == 306783378) goto L206;
    L209:
        boolean r25 = true;
    L211:
        if (r4.shouldExecute(r25, r5 & 1) == false) goto L314;
        r4.startDefaults();
        ComposerKt.sourceInformation(r4, "179@8523L23,188@9033L6,190@9148L6,191@9196L38,192@9281L10,193@9336L6,194@9381L32");
        if ((r68 & 1) != 0) goto L215;
    L239:
        if (r8 == 0) goto L242;
        r11 = (Modifier) Modifier.Companion;
    L242:
        if ((r70 & 4) == 0) goto L244;
        r5 = r5 & (-897);
        r12 = rememberScaffoldState(null, null, r4, 0, 3);
    L244:
        if (r15 == 0) goto L246;
        Function2<? super Composer, ? super Integer, Unit> r26 = ComposableSingletons$ScaffoldKt.INSTANCE.getLambda$866784315$material();
    L247:
        if (r18 == 0) goto L249;
        r9 = ComposableSingletons$ScaffoldKt.INSTANCE.getLambda$1714259275$material();
    L249:
        if (r22 == 0) goto L251;
        r10 = ComposableSingletons$ScaffoldKt.INSTANCE.m2304getLambda$1836397928$material();
    L251:
        if (r27 == 0) goto L253;
        r13 = ComposableSingletons$ScaffoldKt.INSTANCE.m2302getLambda$1406416085$material();
    L253:
        if (r14 == 0) goto L255;
        int r28 = FabPosition.Companion.m2364getEnd5ygKITE();
    L256:
        if (r0 == 0) goto L258;
        boolean r29 = false;
    L259:
        if (r1 == 0) goto L261;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r110 = null;
    L262:
        if (r2 == 0) goto L264;
        boolean r111 = true;
    L266:
        if ((r70 & 2048) == 0) goto L268;
        CornerBasedShape r30 = MaterialTheme.INSTANCE.getShapes(r4, 6).getLarge();
        r23 = r23 & (-113);
    L269:
        int r37 = r23;
        if (r610 == 0) goto L272;
        float r112 = DrawerDefaults.INSTANCE.m2318getElevationD9Ej5fM();
    L274:
        if ((r70 & 8192) == 0) goto L276;
        long r31 = MaterialTheme.INSTANCE.getColors(r4, 6).m2281getSurface0d7_KjU();
        r37 = r37 & (-7169);
    L278:
        if ((r70 & 16384) == 0) goto L280;
        long r113 = ColorsKt.m2295contentColorForek8zF_U(r31, r4, (r37 >> 9) & 14);
        r37 = r37 & (-57345);
    L282:
        if ((32768 & r70) == 0) goto L284;
        int r32 = 6;
        long r210 = DrawerDefaults.INSTANCE.getScrimColor(r4, 6);
        r37 = r37 & (-458753);
    L286:
        if ((r70 & 65536) == 0) goto L288;
        int r33 = r37 & (-3670017);
        long r34 = MaterialTheme.INSTANCE.getColors(r4, r32).m2270getBackground0d7_KjU();
    L290:
        if ((r70 & 131072) == 0) goto L292;
        Function2<? super Composer, ? super Integer, Unit> r57 = r26;
        int r36 = r33 & (-29360129);
        long r211 = ColorsKt.m2295contentColorForek8zF_U(r34, r4, (r33 >> 18) & 14);
        int r38 = r5;
        long r212 = r34;
        int r39 = r28;
        Shape r40 = r30;
    L293:
        r4.endDefaults();
        int r59 = r39;
        if (ComposerKt.isTraceInProgress() == false) goto L297;
        ComposerKt.traceEventStart(50073903, r38, r36, "androidx.compose.material.Scaffold (Scaffold.kt:196)");
    L297:
        ComposerKt.sourceInformationMarkerStart(r4, 876415865, "CC(remember):Scaffold.kt#9igjgp");
        if ((r38 & 14) != 4) goto L300;
        boolean r114 = true;
    L301:
        Object r41 = r4.rememberedValue();
        if (r114 == false) goto L304;
    L305:
        r41 = new MutableWindowInsets(r43);
        r4.updateRememberedValue(r41);
    L306:
        ComposerKt.sourceInformationMarkerEnd(r4);
        long r410 = r212;
        long r411 = r211;
        ScaffoldKt$Scaffold$child$1 r42 = new ScaffoldKt$Scaffold$child$1((MutableWindowInsets) r41, r43, r410, r411, r29, r59, r57, r66, r13, r9, r10, r12);
        Function2<? super Composer, ? super Integer, Unit> r61 = r57;
        int r115 = r38;
        final Function3 r63 = ComposableLambdaKt.rememberComposableLambda(-1236753028, true, r42, r4, 54);
        if (r110 == null) goto L309;
        r4.startReplaceGroup(1400260027);
        ComposerKt.sourceInformation(r4, "234@11126L19,224@10668L488");
        int r65 = r36 << 9;
        Shape r412 = r40;
        long r510 = r31;
        Modifier r413 = r11;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r414 = r110;
        boolean r415 = r111;
        float r416 = r112;
        long r511 = r113;
        long r512 = r210;
        DrawerKt.m2326ModalDrawerGs3lGvM(r414, r413, r12.getDrawerState(), r415, r412, r416, r510, r511, r512, ComposableLambdaKt.rememberComposableLambda(-1888468172, true, new ScaffoldKt$Scaffold$1(r63), r4, 54), r4, (((((((((r115 >> 27) & 14) | 805306368) | (r115 & 112)) | (r65 & 7168)) | (57344 & r65)) | (458752 & r65)) | (3670016 & r65)) | (29360128 & r65)) | (r65 & 234881024), 0);
        Shape r71 = r412;
        Composer r72 = r4;
        r72.endReplaceGroup();
    L311:
        if (ComposerKt.isTraceInProgress() == false) goto L313;
        ComposerKt.traceEventEnd();
    L313:
        final Function2<? super Composer, ? super Integer, Unit> r73 = r61;
        final ScaffoldState r74 = r12;
        final Function2<? super Composer, ? super Integer, Unit> r75 = r13;
        final float r116 = r112;
        final long r117 = r113;
        final long r118 = r210;
        final long r213 = r212;
        final long r214 = r211;
        final Shape r119 = r71;
        final Modifier r76 = r11;
        final boolean r120 = r111;
        boolean r310 = r29;
        final int r77 = r59;
        Function2<? super Composer, ? super Integer, Unit> r417 = r9;
        final boolean r78 = r310;
        long r418 = r31;
        final Function2<? super Composer, ? super Integer, Unit> r79 = r417;
        final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> r80 = r10;
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r121 = r110;
        final long r122 = r418;
    L315:
        ScopeUpdateScope r81 = r72.endRestartGroup();
        if (r81 == null) goto L319;
        r81.updateScope(new ScaffoldKt$$ExternalSyntheticLambda1(r43, r76, r74, r73, r79, r80, r75, r77, r78, r121, r120, r119, r116, r122, r117, r118, r213, r214, r66, r68, r69, r70));
        return;
    L319:
        return;
    L309:
        r71 = r40;
        r72 = r4;
        r72.startReplaceGroup(1400751284);
        ComposerKt.sourceInformation(r72, "237@11178L15");
        r63.invoke(r11, r72, Integer.valueOf(((r115 >> 3) & 14) | 48));
        r72.endReplaceGroup();
        goto L311
    L304:
        if (r41 != Composer.Companion.getEmpty()) goto L306;
    L300:
        r114 = false;
        goto L301
    L292:
        r57 = r26;
        r211 = r64;
        r36 = r33;
        r212 = r34;
        r39 = r28;
        r40 = r30;
        r38 = r5;
        goto L293
    L288:
        r33 = r37;
        r34 = r62;
        goto L290
    L284:
        r32 = 6;
        r210 = r60;
        goto L286
    L280:
        r113 = r58;
        goto L282
    L276:
        r31 = r56;
        goto L278
    L272:
        r112 = r55;
        goto L274
    L268:
        r30 = r54;
        goto L269
    L264:
        r111 = r53;
        goto L266
    L261:
        r110 = r52;
        goto L262
    L258:
        r29 = r51;
        goto L259
    L255:
        r28 = r50;
        goto L256
    L246:
        r26 = r46;
        goto L247
    L215:
        if (r4.getDefaultsInvalid() == true) goto L239;
        r4.skipToGroupEnd();
        if ((r70 & 4) == 0) goto L221;
        r5 = r5 & (-897);
    L221:
        if ((r70 & 2048) == 0) goto L223;
        r23 = r23 & (-113);
    L223:
        int r82 = r23;
        if ((r70 & 8192) == 0) goto L227;
        r82 = r82 & (-7169);
    L227:
        if ((r70 & 16384) == 0) goto L230;
        r82 = r82 & (-57345);
    L230:
        if ((32768 & r70) == 0) goto L233;
        r82 = r82 & (-458753);
    L233:
        if ((r70 & 65536) == 0) goto L236;
        r82 = r82 & (-3670017);
    L236:
        if ((r70 & 131072) == 0) goto L238;
        r82 = r82 & (-29360129);
    L238:
        r39 = r50;
        r29 = r51;
        r110 = r52;
        r111 = r53;
        r40 = r54;
        r112 = r55;
        r113 = r58;
        r210 = r60;
        r212 = r62;
        r211 = r64;
        r36 = r82;
        r38 = r5;
        r57 = r46;
        r31 = r56;
        goto L293
    L314:
        r72 = r4;
        r72.skipToGroupEnd();
        r73 = r46;
        r77 = r50;
        r122 = r56;
        r117 = r58;
        r118 = r60;
        r213 = r62;
        r214 = r64;
        r79 = r9;
        r80 = r10;
        r76 = r11;
        r74 = r12;
        r75 = r13;
        r78 = r51;
        r121 = r52;
        r120 = r53;
        r119 = r54;
        r116 = r55;
        goto L315
    L206:
        if ((r23 & 38347923) != 38347922) goto L209;
        r25 = false;
        goto L211
    L196:
        if ((r69 & 100663296) != 0) goto L204;
        if (r4.changedInstance(r66) == false) goto L200;
        int r123 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L201:
        r23 = r23 | r123;
        goto L204
    L200:
        r123 = 33554432;
        goto L201
    L145:
        if ((r70 & 8192) != 0) goto L149;
        r7 = r6;
        if (r4.changed(r56) == false) goto L150;
        r16 = 2048;
    L150:
        r23 = r23 | r16;
        goto L152
    L149:
        r7 = r6;
        goto L150
    L134:
        r23 = r3;
        if ((r69 & 384) != 0) goto L143;
        if (r4.changed(r55) == false) goto L139;
        int r215 = 256;
    L140:
        r23 = r23 | r215;
        goto L143
    L139:
        r215 = 128;
        goto L140
    L113:
        if ((r69 & 6) == 0) goto L115;
        r35 = r69;
        goto L121
    L115:
        if (r4.changed(r53) == false) goto L117;
        int r311 = 4;
    L118:
        r35 = r69 | r311;
        goto L121
    L117:
        r311 = 2;
        goto L118
    L102:
        if ((r68 & 805306368) != 0) goto L109;
        if (r4.changedInstance(r52) == false) goto L106;
        int r312 = 536870912;
    L107:
        r5 = r5 | r312;
        goto L109
    L106:
        r312 = 268435456;
        goto L107
    L91:
        if ((r68 & 100663296) != 0) goto L98;
        if (r4.changed(r51) == false) goto L95;
        int r313 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r5 = r5 | r313;
        goto L98
    L95:
        r313 = 33554432;
        goto L96
    L81:
        if ((r68 & 12582912) != 0) goto L87;
        if (r4.changed(r50) == false) goto L85;
        int r314 = 8388608;
    L86:
        r5 = r5 | r314;
        goto L87
    L85:
        r314 = 4194304;
        goto L86
    L70:
        r13 = r49;
        if ((r68 & 1572864) != 0) goto L77;
        if (r4.changedInstance(r13) == false) goto L75;
        int r216 = 1048576;
    L76:
        r5 = r5 | r216;
        goto L77
    L75:
        r216 = 524288;
        goto L76
    L60:
        r10 = r48;
        if ((r68 & 196608) != 0) goto L67;
        if (r4.changedInstance(r10) == false) goto L65;
        int r217 = 131072;
    L66:
        r5 = r5 | r217;
        goto L67
    L65:
        r217 = 65536;
        goto L66
    L50:
        if ((r68 & 24576) != 0) goto L56;
        r9 = r47;
        if (r4.changedInstance(r9) == false) goto L54;
        int r218 = 16384;
    L55:
        r5 = r5 | r218;
        goto L57
    L54:
        r218 = 8192;
        goto L55
    L39:
        if ((r68 & 3072) != 0) goto L46;
        if (r4.changedInstance(r46) == false) goto L43;
        int r124 = 2048;
    L44:
        r5 = r5 | r124;
        goto L46
    L43:
        r124 = 1024;
        goto L44
    L27:
        if ((r70 & 4) != 0) goto L31;
        r12 = r45;
        if (r4.changed(r12) == false) goto L32;
        int r125 = 256;
    L33:
        r5 = r5 | r125;
    L32:
        r125 = 128;
        goto L33
    L31:
        r12 = r45;
        goto L32
    L17:
        if ((r68 & 48) != 0) goto L23;
        r11 = r44;
        if (r4.changed(r11) == false) goto L21;
        int r126 = 32;
    L22:
        r5 = r5 | r126;
        goto L25
    L21:
        r126 = 16;
        goto L22
    L6:
        if ((r68 & 6) == 0) goto L8;
        r5 = r68;
        goto L13
    L8:
        if (r4.changed(r43) == false) goto L10;
        int r83 = 4;
    L11:
        r5 = r83 | r68;
        goto L13
    L10:
        r83 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: Scaffold-27mzLpw, reason: not valid java name */
    public static final void m2468Scaffold27mzLpw(Modifier r39, ScaffoldState r40, Function2<? super Composer, ? super Integer, Unit> r41, Function2<? super Composer, ? super Integer, Unit> r42, Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> r43, Function2<? super Composer, ? super Integer, Unit> r44, int r45, boolean r46, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r47, boolean r48, Shape r49, float r50, long r51, long r53, long r55, long r57, long r59, final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> r61, Composer r62, final int r63, final int r64, final int r65) {
        Composer r3 = r62.startRestartGroup(1135600301);
        ComposerKt.sourceInformation(r3, "C(Scaffold)N(modifier,scaffoldState,topBar,bottomBar,snackbarHost,floatingActionButton,floatingActionButtonPosition:c#material.FabPosition,isFloatingActionButtonDocked,drawerContent,drawerGesturesEnabled,drawerShape,drawerElevation:c#ui.unit.Dp,drawerBackgroundColor:c#ui.graphics.Color,drawerContentColor:c#ui.graphics.Color,drawerScrimColor:c#ui.graphics.Color,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,content)322@16008L496:Scaffold.kt#jmzs0o");
        int r4 = r65 & 1;
        if (r4 == 0) goto L6;
        int r8 = r63 | 6;
        Modifier r7 = r39;
    L14:
        if ((r63 & 48) == 0) goto L16;
        ScaffoldState r9 = r40;
    L24:
        int r12 = r65 & 4;
        if (r12 == 0) goto L28;
        r8 = r8 | 384;
    L34:
        Function2<? super Composer, ? super Integer, Unit> r15 = r41;
    L35:
        int r16 = r65 & 8;
        int r17 = 2048;
        if (r16 == 0) goto L39;
        r8 = r8 | 3072;
    L46:
        int r19 = r65 & 16;
        int r20 = 16384;
        if (r19 == 0) goto L50;
        r8 = r8 | 24576;
    L56:
        Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> r6 = r43;
    L57:
        int r23 = r65 & 32;
        if (r23 == 0) goto L60;
        r8 = r8 | 196608;
        Function2<? super Composer, ? super Integer, Unit> r10 = r44;
    L67:
        int r28 = r65 & 64;
        if (r28 == 0) goto L70;
        r8 = r8 | 1572864;
        int r11 = r45;
    L77:
        int r13 = r65 & 128;
        if (r13 == 0) goto L80;
        r8 = r8 | 12582912;
        boolean r14 = r46;
    L87:
        int r0 = r65 & 256;
        if (r0 == 0) goto L91;
        r8 = r8 | 100663296;
    L98:
        int r1 = r65 & 512;
        if (r1 == 0) goto L102;
        r8 = r8 | 805306368;
    L110:
        if ((r64 & 6) == 0) goto L112;
        int r22 = r64;
    L120:
        int r2 = r65 & 2048;
        if (r2 == 0) goto L124;
        r22 = r22 | 48;
    L132:
        if ((r64 & 384) != 0) goto L142;
        if ((r65 & 4096) == 0) goto L136;
    L138:
        int r31 = 128;
    L139:
        r22 = r22 | r31;
        goto L142
    L136:
        if (r3.changed(r51) == false) goto L138;
        r31 = 256;
    L142:
        if ((r64 & 3072) != 0) goto L152;
        if ((r65 & 8192) == 0) goto L146;
    L148:
        r17 = 1024;
    L149:
        r22 = r22 | r17;
        goto L152
    L146:
        if (r3.changed(r53) == false) goto L148;
    L152:
        if ((r64 & 24576) != 0) goto L163;
        if ((r65 & 16384) != 0) goto L159;
        if (r3.changed(r55) == false) goto L159;
    L160:
        r22 = r22 | r20;
    L159:
        r20 = 8192;
    L163:
        if ((r64 & 196608) != 0) goto L173;
        if ((r65 & 32768) == 0) goto L167;
    L169:
        int r18 = 65536;
    L170:
        r22 = r22 | r18;
        goto L173
    L167:
        if (r3.changed(r57) == false) goto L169;
        r18 = 131072;
    L173:
        if ((r64 & 1572864) != 0) goto L183;
        if ((r65 & 65536) == 0) goto L177;
    L179:
        int r110 = 524288;
    L180:
        r22 = r22 | r110;
        goto L183
    L177:
        if (r3.changed(r59) == false) goto L179;
        r110 = 1048576;
    L183:
        if ((r65 & 131072) == 0) goto L186;
        r22 = r22 | 12582912;
    L192:
        boolean r5 = true;
        if ((306783379 & r8) == 306783378) goto L195;
    L198:
        boolean r21 = true;
    L200:
        if (r3.shouldExecute(r21, r8 & 1) == false) goto L288;
        r3.startDefaults();
        ComposerKt.sourceInformation(r3, "304@15058L23,313@15568L6,315@15683L6,316@15731L38,317@15816L10,318@15871L6,319@15916L32");
        if ((r63 & 1) != 0) goto L204;
    L228:
        if (r4 == 0) goto L231;
        r7 = (Modifier) Modifier.Companion;
    L231:
        if ((r65 & 2) == 0) goto L233;
        r8 = r8 & (-113);
        r9 = rememberScaffoldState(null, null, r3, 0, 3);
    L233:
        if (r12 == 0) goto L235;
        r15 = ComposableSingletons$ScaffoldKt.INSTANCE.getLambda$566090785$material();
    L235:
        if (r16 == 0) goto L237;
        Function2<? super Composer, ? super Integer, Unit> r24 = ComposableSingletons$ScaffoldKt.INSTANCE.m2303getLambda$1624772335$material();
    L238:
        if (r19 == 0) goto L240;
        r6 = ComposableSingletons$ScaffoldKt.INSTANCE.getLambda$939725476$material();
    L240:
        if (r23 == 0) goto L242;
        r10 = ComposableSingletons$ScaffoldKt.INSTANCE.m2301getLambda$1341284559$material();
    L242:
        if (r28 == 0) goto L244;
        r11 = FabPosition.Companion.m2364getEnd5ygKITE();
    L244:
        if (r13 == 0) goto L246;
        r14 = false;
    L246:
        if (r0 == 0) goto L248;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r25 = null;
    L249:
        if (r1 != 0) goto L253;
        r5 = r48;
    L253:
        if ((r65 & 1024) == 0) goto L255;
        CornerBasedShape r111 = MaterialTheme.INSTANCE.getShapes(r3, 6).getLarge();
        r22 = r22 & (-15);
    L256:
        int r26 = r22;
        if (r2 == 0) goto L259;
        float r112 = DrawerDefaults.INSTANCE.m2318getElevationD9Ej5fM();
    L261:
        if ((r65 & 4096) == 0) goto L263;
        r26 = r26 & (-897);
        long r27 = MaterialTheme.INSTANCE.getColors(r3, 6).m2281getSurface0d7_KjU();
    L265:
        if ((r65 & 8192) == 0) goto L267;
        long r113 = ColorsKt.m2295contentColorForek8zF_U(r27, r3, (r26 >> 6) & 14);
        r26 = r26 & (-7169);
    L269:
        if ((r65 & 16384) == 0) goto L271;
        int r29 = 6;
        long r210 = DrawerDefaults.INSTANCE.getScrimColor(r3, 6);
        r26 = r26 & (-57345);
    L273:
        if ((32768 & r65) == 0) goto L275;
        long r30 = MaterialTheme.INSTANCE.getColors(r3, r29).m2270getBackground0d7_KjU();
        r26 = r26 & (-458753);
    L277:
        if ((r65 & 65536) == 0) goto L279;
        long r211 = ColorsKt.m2295contentColorForek8zF_U(r30, r3, (r26 >> 15) & 14);
        r26 = r26 & (-3670017);
        boolean r114 = r14;
        ScaffoldState r32 = r9;
        long r115 = r27;
        long r212 = r211;
    L280:
        long r213 = r30;
        int r33 = r26;
        int r34 = r8;
        Function2<? super Composer, ? super Integer, Unit> r35 = r24;
    L281:
        r3.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L284;
        ComposerKt.traceEventStart(1135600301, r34, r33, "androidx.compose.material.Scaffold (Scaffold.kt:321)");
    L284:
        int r36 = r33 << 3;
        Composer r214 = r3;
        m2469Scaffoldu4IkXBM(WindowInsetsKt.m1116WindowInsetsa9UjIt4$default(Dp.constructor-impl(0), 0.0f, 0.0f, 0.0f, 14, null), r7, r32, r15, r35, r6, r10, r11, r114, r25, r5, r111, r112, r115, r113, r210, r213, r212, r61, r214, (r34 << 3) & 2147483632, (((((((((r34 >> 27) & 14) | (r36 & 112)) | (r36 & 896)) | (r36 & 7168)) | (57344 & r36)) | (458752 & r36)) | (3670016 & r36)) | (29360128 & r36)) | (r36 & 234881024), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L287;
        ComposerKt.traceEventEnd();
    L287:
        final Modifier r37 = r7;
        final ScaffoldState r38 = r32;
        final Function2<? super Composer, ? super Integer, Unit> r52 = r15;
        final Function2<? super Composer, ? super Integer, Unit> r54 = r35;
        final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> r56 = r6;
        final Function2<? super Composer, ? super Integer, Unit> r58 = r10;
        final int r60 = r11;
        final boolean r66 = r114;
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r67 = r25;
        final boolean r116 = r5;
        final Shape r117 = r111;
        final float r118 = r112;
        final long r119 = r115;
        final long r120 = r113;
        final long r121 = r210;
        final long r122 = r213;
        final long r215 = r212;
    L289:
        ScopeUpdateScope r68 = r214.endRestartGroup();
        if (r68 == null) goto L293;
        r68.updateScope(new ScaffoldKt$$ExternalSyntheticLambda4(r37, r38, r52, r54, r56, r58, r60, r66, r67, r116, r117, r118, r119, r120, r121, r122, r215, r61, r63, r64, r65));
        return;
    L293:
        return;
    L279:
        r114 = r14;
        r32 = r9;
        r115 = r27;
        r212 = r59;
        goto L280
    L275:
        r30 = r57;
        goto L277
    L271:
        r29 = 6;
        r210 = r55;
        goto L273
    L267:
        r113 = r53;
        goto L269
    L263:
        r27 = r51;
        goto L265
    L259:
        r112 = r50;
        goto L261
    L255:
        r111 = r49;
        goto L256
    L248:
        r25 = r47;
        goto L249
    L237:
        r24 = r42;
        goto L238
    L204:
        if (r3.getDefaultsInvalid() == true) goto L228;
        r3.skipToGroupEnd();
        if ((r65 & 2) == 0) goto L210;
        r8 = r8 & (-113);
    L210:
        if ((r65 & 1024) == 0) goto L212;
        r22 = r22 & (-15);
    L212:
        r33 = r22;
        if ((r65 & 4096) == 0) goto L216;
        r33 = r33 & (-897);
    L216:
        if ((r65 & 8192) == 0) goto L219;
        r33 = r33 & (-7169);
    L219:
        if ((r65 & 16384) == 0) goto L222;
        r33 = r33 & (-57345);
    L222:
        if ((32768 & r65) == 0) goto L225;
        r33 = r33 & (-458753);
    L225:
        if ((r65 & 65536) == 0) goto L227;
        r33 = r33 & (-3670017);
    L227:
        ScaffoldState r69 = r9;
        r6 = r6;
        r32 = r69;
        r25 = r47;
        r112 = r50;
        r115 = r51;
        r113 = r53;
        r210 = r55;
        r213 = r57;
        r212 = r59;
        r7 = r7;
        r34 = r8;
        r114 = r14;
        r15 = r15;
        r35 = r42;
        r5 = r48;
        r111 = r49;
        goto L281
    L288:
        r214 = r3;
        r214.skipToGroupEnd();
        r54 = r42;
        r118 = r50;
        r121 = r55;
        r122 = r57;
        r215 = r59;
        r56 = r6;
        r37 = r7;
        r38 = r9;
        r58 = r10;
        r60 = r11;
        r66 = r14;
        r52 = r15;
        r67 = r47;
        r116 = r48;
        r117 = r49;
        r119 = r51;
        r120 = r53;
        goto L289
    L195:
        if ((r22 & 4793491) != 4793490) goto L198;
        r21 = false;
        goto L200
    L186:
        if ((r64 & 12582912) != 0) goto L192;
        if (r3.changedInstance(r61) == false) goto L190;
        int r70 = 8388608;
    L191:
        r22 = r22 | r70;
        goto L192
    L190:
        r70 = 4194304;
        goto L191
    L124:
        if ((r64 & 48) != 0) goto L132;
        if (r3.changed(r50) == false) goto L128;
        int r216 = 32;
    L129:
        r22 = r22 | r216;
        goto L132
    L128:
        r216 = 16;
        goto L129
    L112:
        if ((r65 & 1024) != 0) goto L117;
        if (r3.changed(r49) == false) goto L117;
        int r217 = 4;
    L118:
        r22 = r64 | r217;
    L117:
        r217 = 2;
        goto L118
    L102:
        if ((r63 & 805306368) != 0) goto L110;
        if (r3.changed(r48) == false) goto L106;
        int r310 = 536870912;
    L107:
        r8 = r8 | r310;
        goto L110
    L106:
        r310 = 268435456;
        goto L107
    L91:
        if ((r63 & 100663296) != 0) goto L98;
        if (r3.changedInstance(r47) == false) goto L95;
        int r311 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r8 = r8 | r311;
        goto L98
    L95:
        r311 = 33554432;
        goto L96
    L80:
        r14 = r46;
        if ((r63 & 12582912) != 0) goto L87;
        if (r3.changed(r14) == false) goto L85;
        int r312 = 8388608;
    L86:
        r8 = r8 | r312;
        goto L87
    L85:
        r312 = 4194304;
        goto L86
    L70:
        r11 = r45;
        if ((r63 & 1572864) != 0) goto L77;
        if (r3.changed(r11) == false) goto L75;
        int r313 = 1048576;
    L76:
        r8 = r8 | r313;
        goto L77
    L75:
        r313 = 524288;
        goto L76
    L60:
        r10 = r44;
        if ((r63 & 196608) != 0) goto L67;
        if (r3.changedInstance(r10) == false) goto L65;
        int r218 = 131072;
    L66:
        r8 = r8 | r218;
        goto L67
    L65:
        r218 = 65536;
        goto L66
    L50:
        if ((r63 & 24576) != 0) goto L56;
        r6 = r43;
        if (r3.changedInstance(r6) == false) goto L54;
        int r219 = 16384;
    L55:
        r8 = r8 | r219;
        goto L57
    L54:
        r219 = 8192;
        goto L55
    L39:
        if ((r63 & 3072) != 0) goto L46;
        if (r3.changedInstance(r42) == false) goto L43;
        int r123 = 2048;
    L44:
        r8 = r8 | r123;
        goto L46
    L43:
        r123 = 1024;
        goto L44
    L28:
        if ((r63 & 384) != 0) goto L34;
        r15 = r41;
        if (r3.changedInstance(r15) == false) goto L32;
        int r124 = 256;
    L33:
        r8 = r8 | r124;
        goto L35
    L32:
        r124 = 128;
        goto L33
    L16:
        if ((r65 & 2) != 0) goto L20;
        r9 = r40;
        if (r3.changed(r9) == false) goto L21;
        int r125 = 32;
    L22:
        r8 = r8 | r125;
    L21:
        r125 = 16;
        goto L22
    L20:
        r9 = r40;
        goto L21
    L6:
        if ((r63 & 6) != 0) goto L12;
        r7 = r39;
        if (r3.changed(r7) == false) goto L10;
        int r71 = 4;
    L11:
        r8 = r71 | r63;
        goto L14
    L10:
        r71 = 2;
        goto L11
    L12:
        r7 = r39;
        r8 = r63;
        goto L14
    }

    /* JADX INFO: renamed from: ScaffoldLayout-i1QSOvI, reason: not valid java name */
    private static final void m2470ScaffoldLayouti1QSOvI(final boolean r20, final int r21, final Function2<? super Composer, ? super Integer, Unit> r22, final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> r23, final Function2<? super Composer, ? super Integer, Unit> r24, final Function2<? super Composer, ? super Integer, Unit> r25, final WindowInsets r26, final Function2<? super Composer, ? super Integer, Unit> r27, Composer r28, final int r29) {
        Composer r1 = r28.startRestartGroup(675142332);
        ComposerKt.sourceInformation(r1, "C(ScaffoldLayout)N(isFabDocked,fabPosition:c#material.FabPosition,topBar,content,snackbar,fab,contentWindowInsets,bottomBar)381@18185L626,397@18834L6945,397@18817L6962:Scaffold.kt#jmzs0o");
        if ((r29 & 6) == 0) goto L5;
        int r2 = r29;
    L11:
        if ((r29 & 48) != 0) goto L18;
        if (r1.changed(r21) == false) goto L15;
        int r4 = 32;
    L16:
        r2 = r2 | r4;
        goto L18
    L15:
        r4 = 16;
    L18:
        if ((r29 & 384) != 0) goto L25;
        if (r1.changedInstance(r22) == false) goto L22;
        int r5 = 256;
    L23:
        r2 = r2 | r5;
        goto L25
    L22:
        r5 = 128;
    L25:
        if ((r29 & 3072) != 0) goto L31;
        Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> r6 = r23;
        if (r1.changedInstance(r6) == false) goto L29;
        int r8 = 2048;
    L30:
        r2 = r2 | r8;
    L33:
        if ((r29 & 24576) != 0) goto L40;
        if (r1.changedInstance(r24) == false) goto L37;
        int r9 = 16384;
    L38:
        r2 = r2 | r9;
        goto L40
    L37:
        r9 = 8192;
    L40:
        if ((196608 & r29) != 0) goto L46;
        Function2<? super Composer, ? super Integer, Unit> r10 = r25;
        if (r1.changedInstance(r10) == false) goto L44;
        int r16 = 131072;
    L45:
        r2 = r2 | r16;
    L48:
        if ((r29 & 1572864) != 0) goto L55;
        if (r1.changed(r26) == false) goto L52;
        int r17 = 1048576;
    L53:
        r2 = r2 | r17;
        goto L55
    L52:
        r17 = 524288;
    L55:
        if ((r29 & 12582912) != 0) goto L62;
        if (r1.changedInstance(r27) == false) goto L59;
        int r19 = 8388608;
    L60:
        r2 = r2 | r19;
        goto L62
    L59:
        r19 = 4194304;
    L62:
        if ((r2 & 4793491) == 4793490) goto L64;
        boolean r7 = true;
    L66:
        if (r1.shouldExecute(r7, r2 & 1) == true) goto L68;
        r1.skipToGroupEnd();
    L116:
        ScopeUpdateScope r11 = r1.endRestartGroup();
        if (r11 == null) goto L120;
        r11.updateScope(new ScaffoldKt$$ExternalSyntheticLambda3(r20, r21, r22, r23, r24, r25, r26, r27, r29));
        return;
    L120:
        return;
    L68:
        if (ComposerKt.isTraceInProgress() == false) goto L70;
        ComposerKt.traceEventStart(675142332, r2, -1, "androidx.compose.material.ScaffoldLayout (Scaffold.kt:376)");
    L70:
        ComposerKt.sourceInformationMarkerStart(r1, 271742702, "CC(remember):Scaffold.kt#9igjgp");
        Object r0 = r1.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L73;
        r0 = new ScaffoldKt$ScaffoldLayout$contentPadding$1$1();
        r1.updateRememberedValue(r0);
    L73:
        final ScaffoldKt$ScaffoldLayout$contentPadding$1$1 r3 = (ScaffoldKt$ScaffoldLayout$contentPadding$1$1) r0;
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerStart(r1, 271769789, "CC(remember):Scaffold.kt#9igjgp");
        if ((r2 & 896) != 256) goto L76;
        boolean r12 = true;
    L78:
        if ((57344 & r2) != 16384) goto L80;
        boolean r13 = true;
    L81:
        boolean r14 = r12 | r13;
        if ((3670016 & r2) != 1048576) goto L84;
        boolean r15 = true;
    L85:
        boolean r18 = r14 | r15;
        if ((458752 & r2) != 131072) goto L88;
        boolean r110 = true;
    L89:
        boolean r30 = r18 | r110;
        if ((r2 & 112) != 32) goto L92;
        boolean r111 = true;
    L93:
        boolean r31 = r30 | r111;
        if ((r2 & 14) != 4) goto L96;
        boolean r112 = true;
    L97:
        boolean r32 = r31 | r112;
        if ((29360128 & r2) != 8388608) goto L100;
        boolean r113 = true;
    L101:
        boolean r33 = r32 | r113;
        if ((r2 & 7168) != 2048) goto L104;
        boolean r34 = true;
    L105:
        boolean r35 = r34 | r33;
        Object r36 = r1.rememberedValue();
        if (r35 == false) goto L108;
    L111:
        final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> r114 = r6;
        final Function2<? super Composer, ? super Integer, Unit> r115 = r10;
        int r37 = 0;
        Function2 r116 = new ScaffoldKt$$ExternalSyntheticLambda2(r22, r24, r115, r21, r20, r26, r3, r27, r114);
        r1.updateRememberedValue(r116);
        r36 = r116;
    L112:
        ComposerKt.sourceInformationMarkerEnd(r1);
        SubcomposeLayoutKt.SubcomposeLayout(null, (Function2) r36, r1, r37, 1);
        if (ComposerKt.isTraceInProgress() == false) goto L116;
        ComposerKt.traceEventEnd();
        goto L116
    L108:
        if (r36 == Composer.Companion.getEmpty()) goto L111;
        r37 = 0;
        goto L112
    L104:
        r34 = false;
        goto L105
    L100:
        r113 = false;
        goto L101
    L96:
        r112 = false;
        goto L97
    L92:
        r111 = false;
        goto L93
    L88:
        r110 = false;
        goto L89
    L84:
        r15 = false;
        goto L85
    L80:
        r13 = false;
        goto L81
    L76:
        r12 = false;
        goto L78
    L64:
        r7 = false;
        goto L66
    L44:
        r16 = 65536;
        goto L45
    L46:
        r10 = r25;
        goto L48
    L29:
        r8 = 1024;
        goto L30
    L31:
        r6 = r23;
        goto L33
    L5:
        if (r1.changed(r20) == false) goto L7;
        int r38 = 4;
    L8:
        r2 = r38 | r29;
        goto L11
    L7:
        r38 = 2;
        goto L8
    }

    private static final MeasureResult ScaffoldLayout_i1QSOvI$lambda$24$lambda$23(Function2 r26, Function2 r27, Function2 r28, int r29, boolean r30, WindowInsets r31, final ScaffoldKt$ScaffoldLayout$contentPadding$1$1 r32, final Function2 r33, final Function3 r34, SubcomposeMeasureScope r35, Constraints r36) {
        int r5 = Constraints.getMaxWidth-impl(r36.unbox-impl());
        final int r15 = Constraints.getMaxHeight-impl(r36.unbox-impl());
        long r6 = Constraints.copy-Zbe2FdA$default(r36.unbox-impl(), 0, 0, 0, 0, 10, null);
        List r8 = r35.subcompose(ScaffoldLayoutContent.TopBar, r26);
        ArrayList r9 = new ArrayList(r8.size());
        int r10 = r8.size();
        int r12 = 0;
    L3:
        if (r12 >= r10) goto L5;
        r9.add(((Measurable) r8.get(r12)).measure-BRTryo0(r6));
        r12 = r12 + 1;
        goto L3
    L5:
        ArrayList r11 = r9;
        if (r11.isEmpty() == false) goto L8;
        Object r13 = null;
    L16:
        Placeable r14 = (Placeable) r13;
        if (r14 == null) goto L19;
        final int r16 = r14.getHeight();
    L20:
        List r17 = r35.subcompose(ScaffoldLayoutContent.Snackbar, r27);
        ArrayList r18 = new ArrayList(r17.size());
        int r19 = r17.size();
        int r110 = 0;
    L21:
        if (r110 >= r19) goto L23;
        ArrayList r111 = r18;
        int r20 = r5;
        Measurable r7 = (Measurable) r17.get(r110);
        List r210 = r17;
        Density r21 = (Density) r35;
        ArrayList r112 = r18;
        int r22 = r31.getLeft(r21, r35.getLayoutDirection());
        ArrayList r113 = r11;
        r111.add(r7.measure-BRTryo0(ConstraintsKt.offset-NN6Ew-U(r6, (-r22) - r31.getRight(r21, r35.getLayoutDirection()), -r31.getBottom(r21))));
        r110 = r110 + 1;
        r17 = r210;
        r18 = r112;
        r11 = r113;
        r5 = r20;
        goto L21
    L23:
        int r23 = r5;
        final ArrayList r114 = r11;
        ArrayList r115 = r18;
        if (r115.isEmpty() == false) goto L26;
        Object r24 = null;
    L35:
        Placeable r25 = (Placeable) r24;
        if (r25 == null) goto L38;
        int r37 = r25.getHeight();
    L39:
        List r38 = r35.subcompose(ScaffoldLayoutContent.Fab, r28);
        ArrayList r39 = new ArrayList(r38.size());
        int r116 = r38.size();
        int r117 = 0;
    L40:
        if (r117 >= r116) goto L42;
        int r211 = r37;
        ArrayList r40 = r39;
        Measurable r118 = (Measurable) r38.get(r117);
        List r212 = r38;
        Density r41 = (Density) r35;
        ArrayList r119 = r39;
        int r42 = r31.getLeft(r41, r35.getLayoutDirection());
        int r120 = r116;
        r40.add(r118.measure-BRTryo0(ConstraintsKt.offset-NN6Ew-U(r6, (-r42) - r31.getRight(r41, r35.getLayoutDirection()), -r31.getBottom(r41))));
        r117 = r117 + 1;
        r37 = r211;
        r38 = r212;
        r39 = r119;
        r116 = r120;
        goto L40
    L42:
        int r213 = r37;
        final ArrayList r121 = r39;
        if (r121.isEmpty() == false) goto L45;
        ArrayList r214 = r115;
    L96:
        final FabPlacement r43 = null;
    L97:
        List r0 = r35.subcompose(ScaffoldLayoutContent.BottomBar, ComposableLambdaKt.composableLambdaInstance(-502652347, true, new ScaffoldKt$ScaffoldLayout$1$1$bottomBarPlaceables$1(r43, r33)));
        ArrayList r44 = new ArrayList(r0.size());
        int r45 = r0.size();
        int r122 = 0;
    L98:
        if (r122 >= r45) goto L100;
        r44.add(((Measurable) r0.get(r122)).measure-BRTryo0(r6));
        r122 = r122 + 1;
        goto L98
    L100:
        final ArrayList r123 = r44;
        if (r123.isEmpty() == false) goto L103;
        Object r1 = null;
    L112:
        Placeable r2 = (Placeable) r1;
        if (r2 == null) goto L115;
        Integer r3 = Integer.valueOf(r2.getHeight());
    L116:
        if (r43 == null) goto L124;
        if (r3 != null) goto L120;
        int r4 = r43.getHeight() + r35.roundToPx-0680j_4(FabSpacing);
        int r46 = r31.getBottom((Density) r35);
    L123:
        final Integer r124 = Integer.valueOf(r4 + r46);
    L125:
        if (r213 == 0) goto L132;
        if (r124 == null) goto L128;
        int r47 = r124.intValue();
    L131:
        final int r125 = r213 + r47;
    L133:
        PaddingValues r48 = WindowInsetsKt.asPaddingValues(r31, (Density) r35);
        if (r114.isEmpty() == false) goto L136;
        float r49 = r48.mo959calculateTopPaddingD9Ej5fM();
        int r50 = 0;
    L138:
        if (r123.isEmpty() == true) goto L142;
        if (r3 == null) goto L142;
        float r51 = r35.toDp-u2uoSUM(r3.intValue());
    L143:
        r32.setPaddingHolder(PaddingKt.m1020PaddingValuesa9UjIt4(PaddingKt.calculateStartPadding(r48, r35.getLayoutDirection()), r49, PaddingKt.calculateEndPadding(r48, r35.getLayoutDirection()), r51));
        int r52 = r15 - r16;
        List r53 = r35.subcompose(ScaffoldLayoutContent.MainContent, ComposableLambdaKt.composableLambdaInstance(-574531306, true, new ScaffoldKt$ScaffoldLayout$1$1$bodyContentPlaceables$1(r34, r32)));
        ArrayList r54 = new ArrayList(r53.size());
        int r55 = r53.size();
        int r126 = r50;
    L144:
        if (r126 >= r55) goto L146;
        long r215 = r6;
        r54.add(((Measurable) r53.get(r126)).measure-BRTryo0(Constraints.copy-Zbe2FdA$default(r215, 0, 0, 0, r52, 7, null)));
        r126 = r126 + 1;
        r6 = r215;
        goto L144
    L146:
        final ArrayList r56 = r54;
        final Integer r127 = r3;
        final ArrayList r128 = r214;
        final FabPlacement r129 = r43;
        return MeasureScope.layout$default((MeasureScope) r35, r23, r15, null, new ScaffoldKt$$ExternalSyntheticLambda5(r56, r114, r128, r123, r121, r16, r15, r125, r127, r129, r124), 4, null);
    L142:
        r51 = r48.mo956calculateBottomPaddingD9Ej5fM();
        goto L143
    L136:
        r50 = 0;
        r49 = Dp.constructor-impl(0);
        goto L138
    L128:
        if (r3 == null) goto L130;
        r47 = r3.intValue();
        goto L131
    L130:
        r47 = r31.getBottom((Density) r35);
        goto L131
    L132:
        r125 = 0;
        goto L133
    L120:
        if (r30 == false) goto L122;
        r4 = r3.intValue();
        r46 = r43.getHeight() / 2;
        goto L123
    L122:
        r4 = r3.intValue() + r43.getHeight();
        r46 = r35.roundToPx-0680j_4(FabSpacing);
        goto L123
    L124:
        r124 = null;
        goto L125
    L115:
        r3 = null;
        goto L116
    L103:
        r1 = r123.get(0);
        int r57 = ((Placeable) r1).getHeight();
        int r58 = CollectionsKt.getLastIndex(r123);
        if (1 > r58) goto L112;
        int r130 = 1;
    L106:
        Object r131 = r123.get(r130);
        Object r216 = r1;
        int r59 = ((Placeable) r131).getHeight();
        if (r57 >= r59) goto L109;
        r57 = r59;
        r1 = r131;
    L110:
        if (r130 == r58) goto L112;
        r130 = r130 + 1;
        goto L106
    L109:
        r1 = r216;
        goto L110
    L45:
        if (r121.isEmpty() == false) goto L47;
        Object r60 = null;
    L57:
        Placeable r61 = (Placeable) r60;
        if (r61 == null) goto L60;
        int r62 = r61.getWidth();
    L62:
        if (r121.isEmpty() == false) goto L64;
        r214 = r115;
        Object r63 = null;
    L74:
        Placeable r64 = (Placeable) r63;
        if (r64 == null) goto L77;
        int r65 = r64.getHeight();
    L78:
        if (r62 == 0) goto L96;
        if (r65 == 0) goto L96;
        if (FabPosition.m2359equalsimpl0(r29, FabPosition.Companion.m2365getStart5ygKITE()) == false) goto L88;
        if (r35.getLayoutDirection() != LayoutDirection.Ltr) goto L85;
        int r66 = r35.roundToPx-0680j_4(FabSpacing);
    L94:
        r43 = new FabPlacement(r30, r66, r62, r65);
        goto L97
    L85:
        int r67 = r35.roundToPx-0680j_4(FabSpacing);
    L86:
        r66 = (r23 - r67) - r62;
        goto L94
    L88:
        if (FabPosition.m2359equalsimpl0(r29, FabPosition.Companion.m2364getEnd5ygKITE()) == true) goto L90;
        r66 = (r23 - r62) / 2;
        goto L94
    L90:
        if (r35.getLayoutDirection() != LayoutDirection.Ltr) goto L92;
        r67 = r35.roundToPx-0680j_4(FabSpacing);
        goto L86
    L92:
        r66 = r35.roundToPx-0680j_4(FabSpacing);
        goto L94
    L77:
        r65 = 0;
        goto L78
    L64:
        r63 = r121.get(0);
        int r68 = ((Placeable) r63).getHeight();
        int r132 = CollectionsKt.getLastIndex(r121);
        if (1 > r132) goto L73;
        Object r133 = r63;
        int r69 = r68;
        int r70 = 1;
    L67:
        Object r134 = r121.get(r70);
        r214 = r115;
        int r135 = ((Placeable) r134).getHeight();
        if (r69 >= r135) goto L70;
        r69 = r135;
        r133 = r134;
    L70:
        if (r70 == r132) goto L72;
        r70 = r70 + 1;
        r115 = r214;
        goto L67
    L72:
        r63 = r133;
        goto L74
    L73:
        r214 = r115;
        goto L74
    L60:
        r62 = 0;
        goto L62
    L47:
        r60 = r121.get(0);
        int r71 = ((Placeable) r60).getWidth();
        int r72 = CollectionsKt.getLastIndex(r121);
        if (1 > r72) goto L57;
        Object r136 = r60;
        int r73 = r71;
        int r74 = 1;
    L50:
        Object r137 = r121.get(r74);
        Object r217 = r136;
        int r138 = ((Placeable) r137).getWidth();
        if (r73 >= r138) goto L53;
        r73 = r138;
        r136 = r137;
    L54:
        if (r74 == r72) goto L56;
        r74 = r74 + 1;
        goto L50
    L56:
        r60 = r136;
        goto L57
    L53:
        r136 = r217;
        goto L54
    L38:
        r37 = 0;
        goto L39
    L26:
        r24 = r115.get(0);
        int r75 = ((Placeable) r24).getHeight();
        int r76 = CollectionsKt.getLastIndex(r115);
        if (1 > r76) goto L35;
        Object r139 = r24;
        int r77 = r75;
        int r78 = 1;
    L29:
        Object r140 = r115.get(r78);
        int r141 = ((Placeable) r140).getHeight();
        if (r77 >= r141) goto L32;
        r139 = r140;
        r77 = r141;
    L32:
        if (r78 == r76) goto L34;
        r78 = r78 + 1;
        goto L29
    L34:
        r24 = r139;
        goto L35
    L19:
        r16 = 0;
        goto L20
    L8:
        r13 = r11.get(0);
        int r142 = ((Placeable) r13).getHeight();
        int r143 = CollectionsKt.getLastIndex(r11);
        if (1 > r143) goto L16;
        int r79 = 1;
    L11:
        Object r144 = r11.get(r79);
        int r145 = ((Placeable) r144).getHeight();
        if (r142 >= r145) goto L14;
        r142 = r145;
        r13 = r144;
    L14:
        if (r79 == r143) goto L16;
        r79 = r79 + 1;
        goto L11
    }

    static {
        LocalFabPlacement = CompositionLocalKt.staticCompositionLocalOf(new ScaffoldKt$$ExternalSyntheticLambda0());
        FabSpacing = Dp.constructor-impl(16);
    }

    public static final ProvidableCompositionLocal<FabPlacement> getLocalFabPlacement() {
        return LocalFabPlacement;
    }

    private static final Unit ScaffoldLayout_i1QSOvI$lambda$24$lambda$23$lambda$22(List r16, List r17, List r18, List r19, List r20, int r21, int r22, int r23, Integer r24, FabPlacement r25, Integer r26, Placeable.PlacementScope r27) {
        int r5 = r16.size();
        int r7 = 0;
    L3:
        if (r7 >= r5) goto L5;
        Placeable.PlacementScope.place$default(r27, (Placeable) r16.get(r7), 0, r21, 0.0f, 4, null);
        r7 = r7 + 1;
        goto L3
    L5:
        int r0 = r17.size();
        int r6 = 0;
    L6:
        if (r6 >= r0) goto L8;
        Placeable.PlacementScope.place$default(r27, (Placeable) r17.get(r6), 0, 0, 0.0f, 4, null);
        r6 = r6 + 1;
        goto L6
    L8:
        int r1 = r18.size();
        int r2 = 0;
    L9:
        if (r2 >= r1) goto L11;
        Placeable.PlacementScope.place$default(r27, (Placeable) r18.get(r2), 0, r22 - r23, 0.0f, 4, null);
        r2 = r2 + 1;
        goto L9
    L11:
        int r3 = r19.size();
        int r4 = 0;
    L12:
        if (r4 >= r3) goto L18;
        Placeable r9 = (Placeable) r19.get(r4);
        if (r24 == null) goto L16;
        int r8 = r24.intValue();
    L17:
        Placeable.PlacementScope.place$default(r27, r9, 0, r22 - r8, 0.0f, 4, null);
        r4 = r4 + 1;
        goto L12
    L16:
        r8 = 0;
        goto L17
    L18:
        int r10 = r20.size();
        int r11 = 0;
    L19:
        if (r11 >= r10) goto L29;
        Placeable r12 = (Placeable) r20.get(r11);
        if (r25 == null) goto L23;
        int r13 = r25.getLeft();
    L24:
        if (r26 == null) goto L26;
        int r14 = r26.intValue();
    L27:
        Placeable.PlacementScope.place$default(r27, r12, r13, r22 - r14, 0.0f, 4, null);
        r11 = r11 + 1;
        goto L19
    L26:
        r14 = 0;
        goto L27
    L23:
        r13 = 0;
        goto L24
    L29:
        return Unit.INSTANCE;
    }
}
