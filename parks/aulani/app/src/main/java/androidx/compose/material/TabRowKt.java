package androidx.compose.material;

import androidx.autofill.HintConstants;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\u001a\u009c\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u000723\b\u0002\u0010\t\u001a-\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u00112\u0018\b\u0002\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u00112\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a¦\u0001\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u001923\b\u0002\u0010\t\u001a-\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u00112\u0018\b\u0002\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u00112\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\"\u0010\u0010\u001c\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001d\"\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"TabRow", "", "selectedTabIndex", "", "modifier", "Landroidx/compose/ui/Modifier;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "indicator", "Lkotlin/Function1;", "", "Landroidx/compose/material/TabPosition;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "tabPositions", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/ui/UiComposable;", "divider", "Lkotlin/Function0;", "tabs", "TabRow-pAZo6Ak", "(ILandroidx/compose/ui/Modifier;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "ScrollableTabRow", "edgePadding", "Landroidx/compose/ui/unit/Dp;", "ScrollableTabRow-sKfQg0A", "(ILandroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "ScrollableTabRowMinimumTabWidth", "F", "ScrollableTabRowScrollSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TabRowKt {
    private static final float ScrollableTabRowMinimumTabWidth = 0.0f;
    private static final AnimationSpec<Float> ScrollableTabRowScrollSpec = null;

    public static /* synthetic */ Unit $r8$lambda$Oo5ZAN9TLlrFikXECWLPjUHzoms(int r0, Modifier r1, long r2, long r4, float r6, Function3 r7, Function2 r8, Function2 r9, int r10, int r11, Composer r12, int r13) {
        return ScrollableTabRow_sKfQg0A$lambda$1(r0, r1, r2, r4, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    public static /* synthetic */ Unit $r8$lambda$q1L71lcrNeX0qMJNsOLOZwZ_6wo(int r0, Modifier r1, long r2, long r4, Function3 r6, Function2 r7, Function2 r8, int r9, int r10, Composer r11, int r12) {
        return TabRow_pAZo6Ak$lambda$0(r0, r1, r2, r4, r6, r7, r8, r9, r10, r11, r12);
    }

    private static final Unit ScrollableTabRow_sKfQg0A$lambda$1(int r14, Modifier r15, long r16, long r18, float r20, Function3 r21, Function2 r22, Function2 r23, int r24, int r25, Composer r26, int r27) {
        m2553ScrollableTabRowsKfQg0A(r14, r15, r16, r18, r20, r21, r22, r23, r26, RecomposeScopeImplKt.updateChangedFlags(r24 | 1), r25);
        return Unit.INSTANCE;
    }

    private static final Unit TabRow_pAZo6Ak$lambda$0(int r13, Modifier r14, long r15, long r17, Function3 r19, Function2 r20, Function2 r21, int r22, int r23, Composer r24, int r25) {
        m2554TabRowpAZo6Ak(r13, r14, r15, r17, r19, r20, r21, r24, RecomposeScopeImplKt.updateChangedFlags(r22 | 1), r23);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ float access$getScrollableTabRowMinimumTabWidth$p() {
        return ScrollableTabRowMinimumTabWidth;
    }

    public static final /* synthetic */ AnimationSpec access$getScrollableTabRowScrollSpec$p() {
        return ScrollableTabRowScrollSpec;
    }

    /* JADX INFO: renamed from: TabRow-pAZo6Ak, reason: not valid java name */
    public static final void m2554TabRowpAZo6Ak(final int r23, Modifier r24, long r25, long r27, Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> r29, Function2<? super Composer, ? super Integer, Unit> r30, final Function2<? super Composer, ? super Integer, Unit> r31, Composer r32, final int r33, final int r34) {
        Composer r2 = r32.startRestartGroup(113221600);
        ComposerKt.sourceInformation(r2, "C(TabRow)N(selectedTabIndex,modifier,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,indicator,divider,tabs)149@7291L1392,145@7159L1524:TabRow.kt#jmzs0o");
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
        Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> r13 = r29;
    L56:
        int r14 = r34 & 32;
        if (r14 == 0) goto L60;
        r3 = r3 | 196608;
    L66:
        Function2<? super Composer, ? super Integer, Unit> r15 = r30;
    L68:
        if ((r34 & 64) == 0) goto L71;
        r3 = r3 | 1572864;
    L78:
        if ((r3 & 599187) == 599186) goto L80;
        boolean r0 = true;
    L82:
        if (r2.shouldExecute(r0, r3 & 1) == false) goto L118;
        r2.startDefaults();
        ComposerKt.sourceInformation(r2, "136@6694L6,137@6743L32,139@6882L125");
        if ((r33 & 1) != 0) goto L86;
    L97:
        if (r4 == 0) goto L99;
        Modifier r1 = (Modifier) Modifier.Companion;
    L101:
        if ((r34 & 4) == 0) goto L104;
        r6 = ColorsKt.getPrimarySurface(MaterialTheme.INSTANCE.getColors(r2, 6));
        r3 = r3 & (-897);
    L104:
        if ((r34 & 8) == 0) goto L106;
        r11 = ColorsKt.m2295contentColorForek8zF_U(r6, r2, (r3 >> 6) & 14);
        r3 = r3 & (-7169);
    L106:
        if (r9 == 0) goto L108;
        Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> r10 = (Function3) ComposableLambdaKt.rememberComposableLambda(1896966245, true, new TabRowKt$TabRow$1(r23), r2, 54);
    L109:
        if (r14 != 0) goto L110;
    L95:
        long r16 = r6;
        int r7 = r3;
        Function2<? super Composer, ? super Integer, Unit> r5 = r15;
    L96:
        long r17 = r11;
        r2.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L114;
        ComposerKt.traceEventStart(113221600, r7, -1, "androidx.compose.material.TabRow (TabRow.kt:144)");
    L114:
        Composer r20 = r2;
        SurfaceKt.m2514SurfaceFjzlyU(SelectableGroupKt.selectableGroup(r1), null, r16, r17, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-638448612, true, new TabRowKt$TabRow$2(r31, r5, r10), r2, 54), r20, ((r7 & 896) | 1572864) | (r7 & 7168), 50);
        if (ComposerKt.isTraceInProgress() == false) goto L117;
        ComposerKt.traceEventEnd();
    L117:
        final Modifier r12 = r1;
        final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> r18 = r10;
        final long r19 = r17;
        final Function2<? super Composer, ? super Integer, Unit> r21 = r5;
        final long r22 = r16;
    L119:
        ScopeUpdateScope r110 = r20.endRestartGroup();
        if (r110 == null) goto L123;
        r110.updateScope(new TabRowKt$$ExternalSyntheticLambda1(r23, r12, r22, r19, r18, r21, r31, r33, r34));
        return;
    L123:
        return;
    L110:
        long r111 = r6;
        r7 = r3;
        r5 = ComposableSingletons$TabRowKt.INSTANCE.m2305getLambda$1216856915$material();
        r16 = r111;
        goto L96
    L108:
        r10 = r13;
        goto L109
    L99:
        r1 = r24;
        goto L101
    L86:
        if (r2.getDefaultsInvalid() == true) goto L97;
        r2.skipToGroupEnd();
        if ((r34 & 4) == 0) goto L92;
        r3 = r3 & (-897);
    L92:
        if ((r34 & 8) == 0) goto L94;
        r3 = r3 & (-7169);
    L94:
        r1 = r24;
        r10 = r13;
        goto L95
    L118:
        r20 = r2;
        r20.skipToGroupEnd();
        r12 = r24;
        r22 = r6;
        r19 = r11;
        r18 = r13;
        r21 = r15;
        goto L119
    L80:
        r0 = false;
        goto L82
    L71:
        if ((r33 & 1572864) != 0) goto L78;
        if (r2.changedInstance(r31) == false) goto L75;
        int r112 = 1048576;
    L76:
        r3 = r3 | r112;
        goto L78
    L75:
        r112 = 524288;
        goto L76
    L60:
        if ((196608 & r33) != 0) goto L66;
        r15 = r30;
        if (r2.changedInstance(r15) == false) goto L64;
        int r113 = 131072;
    L65:
        r3 = r3 | r113;
        goto L68
    L64:
        r113 = 65536;
        goto L65
    L49:
        if ((r33 & 24576) != 0) goto L55;
        r13 = r29;
        if (r2.changedInstance(r13) == false) goto L53;
        int r114 = 16384;
    L54:
        r3 = r3 | r114;
        goto L56
    L53:
        r114 = 8192;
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
        int r26 = 256;
    L33:
        r3 = r3 | r26;
    L32:
        r26 = 128;
        goto L33
    L31:
        r6 = r25;
        goto L32
    L17:
        if ((r33 & 48) != 0) goto L25;
        if (r2.changed(r24) == false) goto L21;
        int r28 = 32;
    L22:
        r3 = r3 | r28;
        goto L25
    L21:
        r28 = 16;
        goto L22
    L6:
        if ((r33 & 6) == 0) goto L8;
        r3 = r33;
        goto L13
    L8:
        if (r2.changed(r23) == false) goto L10;
        int r35 = 4;
    L11:
        r3 = r35 | r33;
        goto L13
    L10:
        r35 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: ScrollableTabRow-sKfQg0A, reason: not valid java name */
    public static final void m2553ScrollableTabRowsKfQg0A(final int r25, Modifier r26, long r27, long r29, float r31, Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> r32, Function2<? super Composer, ? super Integer, Unit> r33, final Function2<? super Composer, ? super Integer, Unit> r34, Composer r35, final int r36, final int r37) {
        Composer r2 = r35.startRestartGroup(-1291546575);
        ComposerKt.sourceInformation(r2, "C(ScrollableTabRow)N(selectedTabIndex,modifier,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,edgePadding:c#ui.unit.Dp,indicator,divider,tabs)235@11885L2929,235@11802L3012:TabRow.kt#jmzs0o");
        if ((r37 & 1) == 0) goto L6;
        int r3 = r36 | 6;
    L13:
        int r4 = r37 & 2;
        if (r4 == 0) goto L17;
        r3 = r3 | 48;
    L25:
        if ((r36 & 384) == 0) goto L27;
        long r6 = r27;
    L36:
        if ((r36 & 3072) == 0) goto L38;
        long r8 = r29;
    L46:
        int r10 = r37 & 16;
        if (r10 == 0) goto L50;
        r3 = r3 | 24576;
    L56:
        float r13 = r31;
    L57:
        int r14 = r37 & 32;
        if (r14 == 0) goto L61;
        r3 = r3 | 196608;
    L67:
        Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> r15 = r32;
    L68:
        int r16 = r37 & 64;
        if (r16 == 0) goto L72;
        r3 = r3 | 1572864;
    L79:
        if ((r37 & 128) == 0) goto L82;
        r3 = r3 | 12582912;
    L90:
        if ((r3 & 4793491) == 4793490) goto L92;
        boolean r0 = true;
    L94:
        if (r2.shouldExecute(r0, r3 & 1) == false) goto L133;
        r2.startDefaults();
        ComposerKt.sourceInformation(r2, "225@11275L6,226@11324L32,229@11525L125");
        if ((r36 & 1) != 0) goto L98;
    L108:
        if (r4 == 0) goto L110;
        Modifier r1 = (Modifier) Modifier.Companion;
    L112:
        if ((r37 & 4) == 0) goto L115;
        r6 = ColorsKt.getPrimarySurface(MaterialTheme.INSTANCE.getColors(r2, 6));
        r3 = r3 & (-897);
    L115:
        if ((r37 & 8) == 0) goto L117;
        r8 = ColorsKt.m2295contentColorForek8zF_U(r6, r2, (r3 >> 6) & 14);
        r3 = r3 & (-7169);
    L117:
        if (r10 == 0) goto L119;
        float r11 = TabRowDefaults.INSTANCE.m2552getScrollableTabRowPaddingD9Ej5fM();
    L120:
        if (r14 == 0) goto L122;
        Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> r17 = (Function3) ComposableLambdaKt.rememberComposableLambda(-233732148, true, new TabRowKt$ScrollableTabRow$1(r25), r2, 54);
    L123:
        if (r16 == 0) goto L125;
        Function2<? super Composer, ? super Integer, Unit> r18 = ComposableSingletons$TabRowKt.INSTANCE.m2306getLambda$222041980$material();
        Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> r19 = r17;
        Modifier r110 = r1;
        Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> r5 = r19;
    L107:
        long r111 = r6;
        long r112 = r8;
        r2.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L129;
        ComposerKt.traceEventStart(-1291546575, r3, -1, "androidx.compose.material.ScrollableTabRow (TabRow.kt:234)");
    L129:
        Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> r30 = r5;
        Function2<? super Composer, ? super Integer, Unit> r210 = r18;
        Composer r22 = r2;
        SurfaceKt.m2514SurfaceFjzlyU(r110, null, r111, r112, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1575164555, true, new TabRowKt$ScrollableTabRow$2(r11, r34, r210, r30, r25), r2, 54), r22, ((((r3 >> 3) & 14) | 1572864) | (r3 & 896)) | (r3 & 7168), 50);
        if (ComposerKt.isTraceInProgress() == false) goto L132;
        ComposerKt.traceEventEnd();
    L132:
        final Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> r9 = r30;
        final Function2<? super Composer, ? super Integer, Unit> r12 = r210;
        final float r7 = r11;
        final Modifier r20 = r110;
        final long r21 = r111;
        final long r23 = r112;
    L134:
        ScopeUpdateScope r113 = r22.endRestartGroup();
        if (r113 == null) goto L138;
        r113.updateScope(new TabRowKt$$ExternalSyntheticLambda0(r25, r20, r21, r23, r7, r9, r12, r34, r36, r37));
        return;
    L138:
        return;
    L125:
        Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> r114 = r17;
        r110 = r1;
        r5 = r114;
        r18 = r33;
        goto L107
    L122:
        r17 = r15;
        goto L123
    L119:
        r11 = r13;
        goto L120
    L110:
        r1 = r26;
        goto L112
    L98:
        if (r2.getDefaultsInvalid() == true) goto L108;
        r2.skipToGroupEnd();
        if ((r37 & 4) == 0) goto L104;
        r3 = r3 & (-897);
    L104:
        if ((r37 & 8) == 0) goto L106;
        r3 = r3 & (-7169);
    L106:
        r18 = r33;
        r11 = r13;
        r5 = r15;
        r110 = r26;
        goto L107
    L133:
        r22 = r2;
        r22.skipToGroupEnd();
        r20 = r26;
        r21 = r6;
        r23 = r8;
        r7 = r13;
        r9 = r15;
        r12 = r33;
        goto L134
    L92:
        r0 = false;
        goto L94
    L82:
        if ((r36 & 12582912) != 0) goto L90;
        if (r2.changedInstance(r34) == false) goto L86;
        int r115 = 8388608;
    L87:
        r3 = r3 | r115;
        goto L90
    L86:
        r115 = 4194304;
        goto L87
    L72:
        if ((r36 & 1572864) != 0) goto L79;
        if (r2.changedInstance(r33) == false) goto L76;
        int r116 = 1048576;
    L77:
        r3 = r3 | r116;
        goto L79
    L76:
        r116 = 524288;
        goto L77
    L61:
        if ((196608 & r36) != 0) goto L67;
        r15 = r32;
        if (r2.changedInstance(r15) == false) goto L65;
        int r117 = 131072;
    L66:
        r3 = r3 | r117;
        goto L68
    L65:
        r117 = 65536;
        goto L66
    L50:
        if ((r36 & 24576) != 0) goto L56;
        r13 = r31;
        if (r2.changed(r13) == false) goto L54;
        int r118 = 16384;
    L55:
        r3 = r3 | r118;
        goto L57
    L54:
        r118 = 8192;
        goto L55
    L38:
        if ((r37 & 8) != 0) goto L42;
        r8 = r29;
        if (r2.changed(r8) == false) goto L43;
        int r119 = 2048;
    L44:
        r3 = r3 | r119;
    L43:
        r119 = 1024;
        goto L44
    L42:
        r8 = r29;
        goto L43
    L27:
        if ((r37 & 4) != 0) goto L31;
        r6 = r27;
        if (r2.changed(r6) == false) goto L32;
        int r24 = 256;
    L33:
        r3 = r3 | r24;
    L32:
        r24 = 128;
        goto L33
    L31:
        r6 = r27;
        goto L32
    L17:
        if ((r36 & 48) != 0) goto L25;
        if (r2.changed(r26) == false) goto L21;
        int r28 = 32;
    L22:
        r3 = r3 | r28;
        goto L25
    L21:
        r28 = 16;
        goto L22
    L6:
        if ((r36 & 6) == 0) goto L8;
        r3 = r36;
        goto L13
    L8:
        if (r2.changed(r25) == false) goto L10;
        int r38 = 4;
    L11:
        r3 = r38 | r36;
        goto L13
    L10:
        r38 = 2;
        goto L11
    }

    static {
        ScrollableTabRowMinimumTabWidth = Dp.constructor-impl(90);
        ScrollableTabRowScrollSpec = AnimationSpecKt.tween$default(250, 0, EasingKt.getFastOutSlowInEasing(), 2, null);
    }
}
