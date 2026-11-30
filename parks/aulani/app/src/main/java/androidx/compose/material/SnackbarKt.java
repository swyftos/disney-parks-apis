package androidx.compose.material;

import androidx.compose.foundation.layout.AlignmentLineKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Snackbar.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\u001au\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0015\b\u0002\u0010\u0004\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a]\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a \u0010\u0018\u001a\u00020\u00012\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0003¢\u0006\u0002\u0010\u0019\u001a3\u0010\u001a\u001a\u00020\u00012\u0011\u0010\u001b\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u00062\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0003¢\u0006\u0002\u0010\u001c\u001a3\u0010\u001d\u001a\u00020\u00012\u0011\u0010\u001b\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u00062\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0003¢\u0006\u0002\u0010\u001c\"\u0010\u0010\u001e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001f\"\u0010\u0010 \u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001f\"\u0010\u0010!\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001f\"\u0010\u0010\"\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001f\"\u0010\u0010#\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001f\"\u0010\u0010$\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001f\"\u0010\u0010%\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001f\"\u0010\u0010&\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001f\"\u0010\u0010'\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001f¨\u0006("}, d2 = {"Snackbar", "", "modifier", "Landroidx/compose/ui/Modifier;", "action", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "actionOnNewLine", "", "shape", "Landroidx/compose/ui/graphics/Shape;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "elevation", "Landroidx/compose/ui/unit/Dp;", "content", "Snackbar-7zSek6w", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/graphics/Shape;JJFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "snackbarData", "Landroidx/compose/material/SnackbarData;", "actionColor", "Snackbar-sPrSdHI", "(Landroidx/compose/material/SnackbarData;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJJFLandroidx/compose/runtime/Composer;II)V", "TextOnlySnackbar", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "NewLineButtonSnackbar", "text", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "OneRowSnackbar", "HeightToFirstLine", "F", "HorizontalSpacing", "HorizontalSpacingButtonSide", "SeparateButtonExtraY", "SnackbarVerticalPadding", "TextEndExtraSpacing", "LongButtonVerticalOffset", "SnackbarMinHeightOneLine", "SnackbarMinHeightTwoLines", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SnackbarKt {
    private static final float HeightToFirstLine = 0.0f;
    private static final float HorizontalSpacing = 0.0f;
    private static final float HorizontalSpacingButtonSide = 0.0f;
    private static final float LongButtonVerticalOffset = 0.0f;
    private static final float SeparateButtonExtraY = 0.0f;
    private static final float SnackbarMinHeightOneLine = 0.0f;
    private static final float SnackbarMinHeightTwoLines = 0.0f;
    private static final float SnackbarVerticalPadding = 0.0f;
    private static final float TextEndExtraSpacing = 0.0f;

    public static /* synthetic */ Unit $r8$lambda$22FQnUqrnkcrshJtZ1qcjmgBYG4(Function2 r0, Function2 r1, int r2, Composer r3, int r4) {
        return OneRowSnackbar$lambda$14(r0, r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: $r8$lambda$SuJOcfUAcXSUrmRSEQZ4iv-3eqM, reason: not valid java name */
    public static /* synthetic */ Unit m2490$r8$lambda$SuJOcfUAcXSUrmRSEQZ4iv3eqM(Modifier r0, Function2 r1, boolean r2, Shape r3, long r4, long r6, float r8, Function2 r9, int r10, int r11, Composer r12, int r13) {
        return Snackbar_7zSek6w$lambda$0(r0, r1, r2, r3, r4, r6, r8, r9, r10, r11, r12, r13);
    }

    /* JADX INFO: renamed from: $r8$lambda$cc3rBGFrOgu1m5cfNBOpM_wA-Mo, reason: not valid java name */
    public static /* synthetic */ Unit m2491$r8$lambda$cc3rBGFrOgu1m5cfNBOpM_wAMo(SnackbarData r0, Modifier r1, boolean r2, Shape r3, long r4, long r6, long r8, float r10, int r11, int r12, Composer r13, int r14) {
        return Snackbar_sPrSdHI$lambda$1(r0, r1, r2, r3, r4, r6, r8, r10, r11, r12, r13, r14);
    }

    public static /* synthetic */ Unit $r8$lambda$qLSo2LQ2p_OBqaqmn178Mw9PPAY(Function2 r0, int r1, Composer r2, int r3) {
        return TextOnlySnackbar$lambda$5(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit $r8$lambda$xgxSEDJLkvDkyHj9YI98DFzlI30(Function2 r0, Function2 r1, int r2, Composer r3, int r4) {
        return NewLineButtonSnackbar$lambda$9(r0, r1, r2, r3, r4);
    }

    private static final Unit NewLineButtonSnackbar$lambda$9(Function2 r0, Function2 r1, int r2, Composer r3, int r4) {
        NewLineButtonSnackbar(r0, r1, r3, RecomposeScopeImplKt.updateChangedFlags(r2 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit OneRowSnackbar$lambda$14(Function2 r0, Function2 r1, int r2, Composer r3, int r4) {
        OneRowSnackbar(r0, r1, r3, RecomposeScopeImplKt.updateChangedFlags(r2 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit Snackbar_7zSek6w$lambda$0(Modifier r14, Function2 r15, boolean r16, Shape r17, long r18, long r20, float r22, Function2 r23, int r24, int r25, Composer r26, int r27) {
        m2492Snackbar7zSek6w(r14, r15, r16, r17, r18, r20, r22, r23, r26, RecomposeScopeImplKt.updateChangedFlags(r24 | 1), r25);
        return Unit.INSTANCE;
    }

    private static final Unit Snackbar_sPrSdHI$lambda$1(SnackbarData r15, Modifier r16, boolean r17, Shape r18, long r19, long r21, long r23, float r25, int r26, int r27, Composer r28, int r29) {
        m2493SnackbarsPrSdHI(r15, r16, r17, r18, r19, r21, r23, r25, r28, RecomposeScopeImplKt.updateChangedFlags(r26 | 1), r27);
        return Unit.INSTANCE;
    }

    private static final Unit TextOnlySnackbar$lambda$5(Function2 r0, int r1, Composer r2, int r3) {
        TextOnlySnackbar(r0, r2, RecomposeScopeImplKt.updateChangedFlags(r1 | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$NewLineButtonSnackbar(Function2 r0, Function2 r1, Composer r2, int r3) {
        NewLineButtonSnackbar(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void access$OneRowSnackbar(Function2 r0, Function2 r1, Composer r2, int r3) {
        OneRowSnackbar(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void access$TextOnlySnackbar(Function2 r0, Composer r1, int r2) {
        TextOnlySnackbar(r0, r1, r2);
    }

    public static final /* synthetic */ float access$getHeightToFirstLine$p() {
        return HeightToFirstLine;
    }

    public static final /* synthetic */ float access$getSnackbarMinHeightOneLine$p() {
        return SnackbarMinHeightOneLine;
    }

    public static final /* synthetic */ float access$getSnackbarMinHeightTwoLines$p() {
        return SnackbarMinHeightTwoLines;
    }

    public static final /* synthetic */ float access$getTextEndExtraSpacing$p() {
        return TextEndExtraSpacing;
    }

    /* JADX INFO: renamed from: Snackbar-7zSek6w, reason: not valid java name */
    public static final void m2492Snackbar7zSek6w(Modifier r27, Function2<? super Composer, ? super Integer, Unit> r28, boolean r29, Shape r30, long r31, long r33, float r35, final Function2<? super Composer, ? super Integer, Unit> r36, Composer r37, final int r38, final int r39) {
        Composer r1 = r37.startRestartGroup(-662779944);
        ComposerKt.sourceInformation(r1, "C(Snackbar)N(modifier,action,actionOnNewLine,shape,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,elevation:c#ui.unit.Dp,content)100@4429L464,94@4261L632:Snackbar.kt#jmzs0o");
        int r2 = r39 & 1;
        if (r2 == 0) goto L6;
        int r4 = r38 | 6;
    L13:
        int r5 = r39 & 2;
        if (r5 == 0) goto L17;
        r4 = r4 | 48;
    L23:
        Function2<? super Composer, ? super Integer, Unit> r6 = r28;
    L24:
        int r7 = r39 & 4;
        if (r7 == 0) goto L28;
        r4 = r4 | 384;
    L34:
        final boolean r8 = r29;
    L36:
        if ((r38 & 3072) == 0) goto L38;
        Shape r9 = r30;
    L47:
        if ((r38 & 24576) == 0) goto L49;
        long r13 = r31;
    L58:
        if ((196608 & r38) != 0) goto L67;
        if ((r39 & 32) == 0) goto L62;
    L64:
        int r15 = 65536;
    L65:
        r4 = r4 | r15;
        goto L67
    L62:
        if (r1.changed(r33) == false) goto L64;
        r15 = 131072;
    L67:
        int r16 = r39 & 64;
        int r17 = 1572864;
        if (r16 == 0) goto L71;
        r4 = r4 | 1572864;
    L78:
        if ((r39 & 128) == 0) goto L81;
        r4 = r4 | 12582912;
    L88:
        if ((4793491 & r4) == 4793490) goto L90;
        boolean r0 = true;
    L92:
        if (r1.shouldExecute(r0, r4 & 1) == false) goto L138;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "88@4057L6,89@4117L15,90@4174L6");
        if ((r38 & 1) != 0) goto L96;
    L108:
        if (r2 == 0) goto L110;
        Modifier r3 = (Modifier) Modifier.Companion;
    L111:
        if (r5 == 0) goto L113;
        final Function2<? super Composer, ? super Integer, Unit> r10 = null;
    L114:
        if (r7 == 0) goto L117;
        r8 = false;
    L117:
        if ((r39 & 8) == 0) goto L119;
        CornerBasedShape r11 = MaterialTheme.INSTANCE.getShapes(r1, 6).getSmall();
        r4 = r4 & (-7169);
    L121:
        if ((r39 & 16) == 0) goto L124;
        r13 = SnackbarDefaults.INSTANCE.getBackgroundColor(r1, 6);
        r4 = r4 & (-57345);
    L124:
        if ((r39 & 32) == 0) goto L126;
        long r18 = MaterialTheme.INSTANCE.getColors(r1, 6).m2281getSurface0d7_KjU();
        r4 = (-458753) & r4;
    L127:
        if (r16 == 0) goto L129;
        long r19 = r13;
        float r20 = Dp.constructor-impl(6);
    L130:
        Shape r14 = r11;
        long r110 = r18;
        int r12 = -662779944;
    L131:
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L134;
        ComposerKt.traceEventStart(r12, r4, -1, "androidx.compose.material.Snackbar (Snackbar.kt:93)");
    L134:
        int r21 = r4 >> 6;
        Composer r22 = r1;
        SurfaceKt.m2514SurfaceFjzlyU(r3, r14, r19, r110, null, r20, ComposableLambdaKt.rememberComposableLambda(-1429068516, true, new SnackbarKt$Snackbar$1(r10, r36, r8), r1, 54), r22, ((((r17 | (r4 & 14)) | (r21 & 112)) | (r21 & 896)) | (r21 & 7168)) | ((r4 >> 3) & 458752), 16);
        if (ComposerKt.isTraceInProgress() == false) goto L137;
        ComposerKt.traceEventEnd();
    L137:
        final Function2<? super Composer, ? super Integer, Unit> r23 = r10;
        final boolean r24 = r8;
        final Modifier r25 = r3;
        final Shape r26 = r14;
        final long r32 = r19;
        final long r34 = r110;
        final float r40 = r20;
    L139:
        ScopeUpdateScope r111 = r22.endRestartGroup();
        if (r111 == null) goto L143;
        r111.updateScope(new SnackbarKt$$ExternalSyntheticLambda2(r25, r23, r24, r26, r32, r34, r40, r36, r38, r39));
        return;
    L143:
        return;
    L129:
        r19 = r13;
        r20 = r35;
        goto L130
    L126:
        r18 = r33;
        goto L127
    L119:
        r11 = r9;
        goto L121
    L113:
        r10 = r6;
        goto L114
    L110:
        r3 = r27;
        goto L111
    L96:
        if (r1.getDefaultsInvalid() == true) goto L108;
        r1.skipToGroupEnd();
        if ((r39 & 8) == 0) goto L102;
        r4 = r4 & (-7169);
    L102:
        if ((r39 & 16) == 0) goto L105;
        r4 = r4 & (-57345);
    L105:
        if ((r39 & 32) == 0) goto L107;
        r4 = r4 & (-458753);
    L107:
        r110 = r33;
        r20 = r35;
        r10 = r6;
        r17 = 1572864;
        r12 = -662779944;
        r19 = r13;
        r3 = r27;
        r14 = r9;
        goto L131
    L138:
        r22 = r1;
        r22.skipToGroupEnd();
        r25 = r27;
        r23 = r6;
        r24 = r8;
        r26 = r9;
        r32 = r13;
        r34 = r33;
        r40 = r35;
        goto L139
    L90:
        r0 = false;
        goto L92
    L81:
        if ((r38 & 12582912) != 0) goto L88;
        if (r1.changedInstance(r36) == false) goto L85;
        int r41 = 8388608;
    L86:
        r4 = r4 | r41;
        goto L88
    L85:
        r41 = 4194304;
        goto L86
    L71:
        if ((r38 & 1572864) != 0) goto L78;
        if (r1.changed(r35) == false) goto L75;
        int r112 = 1048576;
    L76:
        r4 = r4 | r112;
        goto L78
    L75:
        r112 = 524288;
        goto L76
    L49:
        if ((r39 & 16) != 0) goto L53;
        r13 = r31;
        if (r1.changed(r13) == false) goto L54;
        int r113 = 16384;
    L55:
        r4 = r4 | r113;
    L54:
        r113 = 8192;
        goto L55
    L53:
        r13 = r31;
        goto L54
    L38:
        if ((r39 & 8) != 0) goto L42;
        r9 = r30;
        if (r1.changed(r9) == false) goto L43;
        int r114 = 2048;
    L44:
        r4 = r4 | r114;
    L43:
        r114 = 1024;
        goto L44
    L42:
        r9 = r30;
        goto L43
    L28:
        if ((r38 & 384) != 0) goto L34;
        r8 = r29;
        if (r1.changed(r8) == false) goto L32;
        int r42 = 256;
    L33:
        r4 = r4 | r42;
        goto L36
    L32:
        r42 = 128;
        goto L33
    L17:
        if ((r38 & 48) != 0) goto L23;
        r6 = r28;
        if (r1.changedInstance(r6) == false) goto L21;
        int r43 = 32;
    L22:
        r4 = r4 | r43;
        goto L24
    L21:
        r43 = 16;
        goto L22
    L6:
        if ((r38 & 6) == 0) goto L8;
        r4 = r38;
        goto L13
    L8:
        if (r1.changed(r27) == false) goto L10;
        int r44 = 4;
    L11:
        r4 = r44 | r38;
        goto L13
    L10:
        r44 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: Snackbar-sPrSdHI, reason: not valid java name */
    public static final void m2493SnackbarsPrSdHI(final SnackbarData r27, Modifier r28, boolean r29, Shape r30, long r31, long r33, long r35, float r37, Composer r38, final int r39, final int r40) {
        Composer r2 = r38.startRestartGroup(258660814);
        ComposerKt.sourceInformation(r2, "C(Snackbar)N(snackbarData,modifier,actionOnNewLine,shape,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,actionColor:c#ui.graphics.Color,elevation:c#ui.unit.Dp)181@7976L30,179@7904L321:Snackbar.kt#jmzs0o");
        if ((r40 & 1) == 0) goto L6;
        int r3 = r39 | 6;
    L16:
        int r4 = r40 & 2;
        if (r4 == 0) goto L20;
        r3 = r3 | 48;
    L26:
        Modifier r5 = r28;
    L27:
        int r6 = r40 & 4;
        if (r6 == 0) goto L31;
        r3 = r3 | 384;
    L37:
        boolean r7 = r29;
    L39:
        if ((r39 & 3072) == 0) goto L41;
        Shape r8 = r30;
    L50:
        if ((r39 & 24576) == 0) goto L52;
        long r9 = r31;
    L61:
        if ((196608 & r39) != 0) goto L69;
        long r14 = r33;
        if ((r40 & 32) == 0) goto L65;
    L67:
        int r11 = 65536;
    L68:
        r3 = r3 | r11;
    L71:
        if ((1572864 & r39) != 0) goto L80;
        if ((r40 & 64) == 0) goto L75;
    L77:
        int r16 = 524288;
    L78:
        r3 = r3 | r16;
        goto L80
    L75:
        if (r2.changed(r35) == false) goto L77;
        r16 = 1048576;
    L80:
        int r12 = r40 & 128;
        if (r12 == 0) goto L84;
        r3 = r3 | 12582912;
    L91:
        if ((4793491 & r3) == 4793490) goto L93;
        boolean r0 = true;
    L95:
        if (r2.shouldExecute(r0, r3 & 1) == false) goto L146;
        r2.startDefaults();
        ComposerKt.sourceInformation(r2, "160@7202L6,161@7262L15,162@7319L6,163@7377L18");
        if ((r39 & 1) != 0) goto L99;
    L114:
        if (r4 == 0) goto L116;
        r5 = (Modifier) Modifier.Companion;
    L116:
        if (r6 == 0) goto L119;
        r7 = false;
    L119:
        if ((r40 & 8) == 0) goto L122;
        r3 = r3 & (-7169);
        r8 = MaterialTheme.INSTANCE.getShapes(r2, 6).getSmall();
    L122:
        if ((r40 & 16) == 0) goto L125;
        r9 = SnackbarDefaults.INSTANCE.getBackgroundColor(r2, 6);
        r3 = r3 & (-57345);
    L125:
        if ((r40 & 32) == 0) goto L128;
        r14 = MaterialTheme.INSTANCE.getColors(r2, 6).m2281getSurface0d7_KjU();
        r3 = r3 & (-458753);
    L128:
        if ((r40 & 64) == 0) goto L130;
        long r17 = SnackbarDefaults.INSTANCE.getPrimaryActionColor(r2, 6);
        r3 = r3 & (-3670017);
    L131:
        if (r12 == 0) goto L133;
        float r22 = Dp.constructor-impl(6);
    L134:
        long r20 = r14;
        long r1 = r17;
        boolean r18 = r7;
        Shape r19 = r8;
        long r110 = r9;
    L135:
        r2.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L138;
        ComposerKt.traceEventStart(258660814, r3, -1, "androidx.compose.material.Snackbar (Snackbar.kt:165)");
    L138:
        String r10 = r27.getActionLabel();
        if (r10 == null) goto L141;
        r2.startReplaceGroup(593509092);
        ComposerKt.sourceInformation(r2, "169@7587L268");
        final SnackbarData r13 = r27;
        Function2 r15 = (Function2) ComposableLambdaKt.rememberComposableLambda(1843479216, true, new SnackbarKt$Snackbar$actionComposable$1(r1, r13, r10), r2, 54);
        r2.endReplaceGroup();
    L142:
        Composer r24 = r2;
        m2492Snackbar7zSek6w(PaddingKt.m1024padding3ABfNKs(r5, Dp.constructor-impl(12)), r15, r18, r19, r110, r20, r22, ComposableLambdaKt.rememberComposableLambda(-261845785, true, new SnackbarKt$Snackbar$3(r13), r2, 54), r24, (((((r3 & 896) | 12582912) | (r3 & 7168)) | (57344 & r3)) | (458752 & r3)) | ((r3 >> 3) & 3670016), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L145;
        ComposerKt.traceEventEnd();
    L145:
        final long r21 = r1;
        final Modifier r23 = r5;
        final boolean r25 = r18;
        final Shape r26 = r19;
        final long r32 = r110;
        final long r34 = r20;
        final float r111 = r22;
    L147:
        ScopeUpdateScope r112 = r24.endRestartGroup();
        if (r112 == null) goto L151;
        r112.updateScope(new SnackbarKt$$ExternalSyntheticLambda0(r27, r23, r25, r26, r32, r34, r21, r111, r39, r40));
        return;
    L151:
        return;
    L141:
        r13 = r27;
        r2.startReplaceGroup(593808056);
        r2.endReplaceGroup();
        r15 = null;
        goto L142
    L133:
        r22 = r37;
        goto L134
    L130:
        r17 = r35;
        goto L131
    L99:
        if (r2.getDefaultsInvalid() == true) goto L114;
        r2.skipToGroupEnd();
        if ((r40 & 8) == 0) goto L105;
        r3 = r3 & (-7169);
    L105:
        if ((r40 & 16) == 0) goto L108;
        r3 = r3 & (-57345);
    L108:
        if ((r40 & 32) == 0) goto L111;
        r3 = r3 & (-458753);
    L111:
        if ((r40 & 64) == 0) goto L113;
        r3 = r3 & (-3670017);
    L113:
        r1 = r35;
        r22 = r37;
        r19 = r8;
        r110 = r9;
        r20 = r14;
        r18 = r7;
        goto L135
    L146:
        r24 = r2;
        r24.skipToGroupEnd();
        r111 = r37;
        r23 = r5;
        r25 = r7;
        r26 = r8;
        r32 = r9;
        r34 = r14;
        r21 = r35;
        goto L147
    L93:
        r0 = false;
        goto L95
    L84:
        if ((r39 & 12582912) != 0) goto L91;
        if (r2.changed(r37) == false) goto L88;
        int r36 = 8388608;
    L89:
        r3 = r3 | r36;
        goto L91
    L88:
        r36 = 4194304;
        goto L89
    L65:
        if (r2.changed(r14) == false) goto L67;
        r11 = 131072;
        goto L68
    L69:
        r14 = r33;
        goto L71
    L52:
        if ((r40 & 16) != 0) goto L56;
        r9 = r31;
        if (r2.changed(r9) == false) goto L57;
        int r113 = 16384;
    L58:
        r3 = r3 | r113;
    L57:
        r113 = 8192;
        goto L58
    L56:
        r9 = r31;
        goto L57
    L41:
        if ((r40 & 8) != 0) goto L45;
        r8 = r30;
        if (r2.changed(r8) == false) goto L46;
        int r41 = 2048;
    L47:
        r3 = r3 | r41;
    L46:
        r41 = 1024;
        goto L47
    L45:
        r8 = r30;
        goto L46
    L31:
        if ((r39 & 384) != 0) goto L37;
        r7 = r29;
        if (r2.changed(r7) == false) goto L35;
        int r42 = 256;
    L36:
        r3 = r3 | r42;
        goto L39
    L35:
        r42 = 128;
        goto L36
    L20:
        if ((r39 & 48) != 0) goto L26;
        r5 = r28;
        if (r2.changed(r5) == false) goto L24;
        int r43 = 32;
    L25:
        r3 = r3 | r43;
        goto L27
    L24:
        r43 = 16;
        goto L25
    L6:
        if ((r39 & 6) == 0) goto L8;
        r3 = r39;
        goto L16
    L8:
        if ((r39 & 8) != 0) goto L10;
        boolean r44 = r2.changed(r27);
    L11:
        if (r44 == false) goto L13;
        int r45 = 4;
    L14:
        r3 = r45 | r39;
        goto L16
    L13:
        r45 = 2;
        goto L14
    L10:
        r44 = r2.changedInstance(r27);
        goto L11
    }

    private static final void TextOnlySnackbar(final Function2<? super Composer, ? super Integer, Unit> r12, Composer r13, final int r14) {
        Composer r15 = r13.startRestartGroup(343813818);
        ComposerKt.sourceInformation(r15, "C(TextOnlySnackbar)N(content)243@10217L1665,236@10020L1862:Snackbar.kt#jmzs0o");
        if ((r14 & 6) == 0) goto L5;
        int r1 = r14;
    L11:
        if ((r1 & 3) == 2) goto L13;
        boolean r2 = true;
    L15:
        if (r15.shouldExecute(r2, r1 & 1) == true) goto L17;
        r15.skipToGroupEnd();
    L50:
        ScopeUpdateScope r16 = r15.endRestartGroup();
        if (r16 == null) goto L54;
        r16.updateScope(new SnackbarKt$$ExternalSyntheticLambda1(r12, r14));
        return;
    L54:
        return;
    L17:
        if (ComposerKt.isTraceInProgress() == false) goto L19;
        ComposerKt.traceEventStart(343813818, r1, -1, "androidx.compose.material.TextOnlySnackbar (Snackbar.kt:235)");
    L19:
        ComposerKt.sourceInformationMarkerStart(r15, -307392165, "CC(remember):Snackbar.kt#9igjgp");
        SnackbarKt$TextOnlySnackbar$2$1 r0 = r15.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L22;
        r0 = SnackbarKt$TextOnlySnackbar$2$1.INSTANCE;
        r15.updateRememberedValue(r0);
    L22:
        MeasurePolicy r3 = (MeasurePolicy) r0;
        ComposerKt.sourceInformationMarkerEnd(r15);
        ComposerKt.sourceInformationMarkerStart(r15, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        Modifier r5 = Modifier.Companion;
        int r6 = ComposablesKt.getCurrentCompositeKeyHash(r15, 0);
        CompositionLocalMap r7 = r15.getCurrentCompositionLocalMap();
        Modifier r8 = ComposedModifierKt.materializeModifier(r15, r5);
        Function0 r9 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r15, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r15.getApplier() instanceof Applier) == true) goto L25;
        ComposablesKt.invalidApplier();
    L25:
        r15.startReusableNode();
        if (r15.getInserting() == false) goto L28;
        r15.createNode(r9);
    L29:
        Composer r10 = Updater.constructor-impl(r15);
        Updater.set-impl(r10, r3, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r10, r7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r10.getInserting() == false) goto L32;
    L33:
        r10.updateRememberedValue(Integer.valueOf(r6));
        r10.apply(Integer.valueOf(r6), r4);
    L34:
        Updater.set-impl(r10, r8, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r15, 329364564, "C237@10037L172:Snackbar.kt#jmzs0o");
        Modifier r11 = PaddingKt.m1025paddingVpY3zN4(Modifier.Companion, HorizontalSpacing, SnackbarVerticalPadding);
        ComposerKt.sourceInformationMarkerStart(r15, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r17 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r15, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r18 = ComposablesKt.getCurrentCompositeKeyHash(r15, 0);
        CompositionLocalMap r19 = r15.getCurrentCompositionLocalMap();
        Modifier r20 = ComposedModifierKt.materializeModifier(r15, r11);
        Function0 r21 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r15, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r15.getApplier() instanceof Applier) == true) goto L37;
        ComposablesKt.invalidApplier();
    L37:
        r15.startReusableNode();
        if (r15.getInserting() == false) goto L40;
        r15.createNode(r21);
    L41:
        Composer r22 = Updater.constructor-impl(r15);
        Updater.set-impl(r22, r17, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r22, r19, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r23 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r22.getInserting() == false) goto L44;
    L45:
        r22.updateRememberedValue(Integer.valueOf(r18));
        r22.apply(Integer.valueOf(r18), r23);
    L46:
        Updater.set-impl(r22, r20, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r15, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r24 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r15, -687189347, "C241@10190L9:Snackbar.kt#jmzs0o");
        r12.invoke(r15, Integer.valueOf(r1 & 14));
        ComposerKt.sourceInformationMarkerEnd(r15);
        ComposerKt.sourceInformationMarkerEnd(r15);
        r15.endNode();
        ComposerKt.sourceInformationMarkerEnd(r15);
        ComposerKt.sourceInformationMarkerEnd(r15);
        ComposerKt.sourceInformationMarkerEnd(r15);
        ComposerKt.sourceInformationMarkerEnd(r15);
        r15.endNode();
        ComposerKt.sourceInformationMarkerEnd(r15);
        ComposerKt.sourceInformationMarkerEnd(r15);
        if (ComposerKt.isTraceInProgress() == false) goto L50;
        ComposerKt.traceEventEnd();
        goto L50
    L44:
        if (Intrinsics.areEqual(r22.rememberedValue(), Integer.valueOf(r18)) == true) goto L46;
    L40:
        r15.useNode();
        goto L41
    L32:
        if (Intrinsics.areEqual(r10.rememberedValue(), Integer.valueOf(r6)) == true) goto L34;
    L28:
        r15.useNode();
        goto L29
    L13:
        r2 = false;
        goto L15
    L5:
        if (r15.changedInstance(r12) == false) goto L7;
        int r25 = 4;
    L8:
        r1 = r25 | r14;
        goto L11
    L7:
        r25 = 2;
        goto L8
    }

    private static final void NewLineButtonSnackbar(final Function2<? super Composer, ? super Integer, Unit> r19, final Function2<? super Composer, ? super Integer, Unit> r20, Composer r21, final int r22) {
        Composer r4 = r21.startRestartGroup(-1534293206);
        ComposerKt.sourceInformation(r4, "C(NewLineButtonSnackbar)N(text,action)290@12000L529:Snackbar.kt#jmzs0o");
        if ((r22 & 6) == 0) goto L5;
        int r5 = r22;
    L11:
        if ((r22 & 48) != 0) goto L18;
        if (r4.changedInstance(r20) == false) goto L15;
        int r6 = 32;
    L16:
        r5 = r5 | r6;
        goto L18
    L15:
        r6 = 16;
    L18:
        if ((r5 & 19) == 18) goto L20;
        boolean r7 = true;
    L22:
        if (r4.shouldExecute(r7, r5 & 1) == true) goto L24;
        r4.skipToGroupEnd();
    L66:
        ScopeUpdateScope r3 = r4.endRestartGroup();
        if (r3 == null) goto L70;
        r3.updateScope(new SnackbarKt$$ExternalSyntheticLambda4(r19, r20, r22));
        return;
    L70:
        return;
    L24:
        if (ComposerKt.isTraceInProgress() == false) goto L26;
        ComposerKt.traceEventStart(-1534293206, r5, -1, "androidx.compose.material.NewLineButtonSnackbar (Snackbar.kt:289)");
    L26:
        Modifier r10 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null);
        float r11 = HorizontalSpacing;
        float r13 = HorizontalSpacingButtonSide;
        Modifier r8 = PaddingKt.m1028paddingqDBjuR0$default(r10, r11, 0.0f, r13, SeparateButtonExtraY, 2, null);
        ComposerKt.sourceInformationMarkerStart(r4, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
        MeasurePolicy r9 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), r4, 0);
        ComposerKt.sourceInformationMarkerStart(r4, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r12 = ComposablesKt.getCurrentCompositeKeyHash(r4, 0);
        CompositionLocalMap r14 = r4.getCurrentCompositionLocalMap();
        Modifier r15 = ComposedModifierKt.materializeModifier(r4, r8);
        Function0 r16 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r4, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r4.getApplier() instanceof Applier) == true) goto L29;
        ComposablesKt.invalidApplier();
    L29:
        r4.startReusableNode();
        if (r4.getInserting() == false) goto L32;
        r4.createNode(r16);
    L33:
        Composer r17 = Updater.constructor-impl(r4);
        Updater.set-impl(r17, r9, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r17, r14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r18 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r17.getInserting() == false) goto L36;
    L37:
        r17.updateRememberedValue(Integer.valueOf(r12));
        r17.apply(Integer.valueOf(r12), r18);
    L38:
        Updater.set-impl(r17, r15, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r4, -384672921, "C89@4556L9:Column.kt#2w3rfo");
        ColumnScopeInstance r23 = ColumnScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r4, 1930803468, "C299@12276L191,305@12476L47:Snackbar.kt#jmzs0o");
        Modifier r110 = PaddingKt.m1028paddingqDBjuR0$default(AlignmentLineKt.m819paddingFromBaselineVpY3zN4(Modifier.Companion, HeightToFirstLine, LongButtonVerticalOffset), 0.0f, 0.0f, r13, 0.0f, 11, null);
        ComposerKt.sourceInformationMarkerStart(r4, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r111 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r4, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r112 = ComposablesKt.getCurrentCompositeKeyHash(r4, 0);
        CompositionLocalMap r24 = r4.getCurrentCompositionLocalMap();
        Modifier r113 = ComposedModifierKt.materializeModifier(r4, r110);
        Function0 r25 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r4, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r4.getApplier() instanceof Applier) == true) goto L41;
        ComposablesKt.invalidApplier();
    L41:
        r4.startReusableNode();
        if (r4.getInserting() == false) goto L44;
        r4.createNode(r25);
    L45:
        Composer r26 = Updater.constructor-impl(r4);
        Updater.set-impl(r26, r111, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r26, r24, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r27 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r26.getInserting() == false) goto L48;
    L49:
        r26.updateRememberedValue(Integer.valueOf(r112));
        r26.apply(Integer.valueOf(r112), r27);
    L50:
        Updater.set-impl(r26, r113, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r4, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r114 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r4, 1762149527, "C303@12451L6:Snackbar.kt#jmzs0o");
        r19.invoke(r4, Integer.valueOf(r5 & 14));
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endNode();
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        Modifier r28 = r23.align((Modifier) Modifier.Companion, Alignment.Companion.getEnd());
        ComposerKt.sourceInformationMarkerStart(r4, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r115 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r4, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r29 = ComposablesKt.getCurrentCompositeKeyHash(r4, 0);
        CompositionLocalMap r116 = r4.getCurrentCompositionLocalMap();
        Modifier r30 = ComposedModifierKt.materializeModifier(r4, r28);
        Function0 r117 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r4, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r4.getApplier() instanceof Applier) == true) goto L53;
        ComposablesKt.invalidApplier();
    L53:
        r4.startReusableNode();
        if (r4.getInserting() == false) goto L56;
        r4.createNode(r117);
    L57:
        Composer r31 = Updater.constructor-impl(r4);
        Updater.set-impl(r31, r115, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r31, r116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r118 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r31.getInserting() == false) goto L60;
    L61:
        r31.updateRememberedValue(Integer.valueOf(r29));
        r31.apply(Integer.valueOf(r29), r118);
    L62:
        Updater.set-impl(r31, r30, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r4, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r32 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r4, -488335938, "C305@12513L8:Snackbar.kt#jmzs0o");
        r20.invoke(r4, Integer.valueOf((r5 >> 3) & 14));
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endNode();
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endNode();
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        if (ComposerKt.isTraceInProgress() == false) goto L66;
        ComposerKt.traceEventEnd();
        goto L66
    L60:
        if (Intrinsics.areEqual(r31.rememberedValue(), Integer.valueOf(r29)) == true) goto L62;
    L56:
        r4.useNode();
        goto L57
    L48:
        if (Intrinsics.areEqual(r26.rememberedValue(), Integer.valueOf(r112)) == true) goto L50;
    L44:
        r4.useNode();
        goto L45
    L36:
        if (Intrinsics.areEqual(r17.rememberedValue(), Integer.valueOf(r12)) == true) goto L38;
    L32:
        r4.useNode();
        goto L33
    L20:
        r7 = false;
        goto L22
    L5:
        if (r4.changedInstance(r19) == false) goto L7;
        int r33 = 4;
    L8:
        r5 = r33 | r22;
        goto L11
    L7:
        r33 = 2;
        goto L8
    }

    private static final void OneRowSnackbar(final Function2<? super Composer, ? super Integer, Unit> r17, final Function2<? super Composer, ? super Integer, Unit> r18, Composer r19, final int r20) {
        Composer r4 = r19.startRestartGroup(1302703572);
        ComposerKt.sourceInformation(r4, "C(OneRowSnackbar)N(text,action)319@12986L2277,313@12694L2569:Snackbar.kt#jmzs0o");
        if ((r20 & 6) == 0) goto L5;
        int r5 = r20;
    L11:
        if ((r20 & 48) != 0) goto L18;
        if (r4.changedInstance(r18) == false) goto L15;
        int r6 = 32;
    L16:
        r5 = r5 | r6;
        goto L18
    L15:
        r6 = 16;
    L18:
        if ((r5 & 19) == 18) goto L20;
        boolean r7 = true;
    L22:
        if (r4.shouldExecute(r7, r5 & 1) == true) goto L24;
        r4.skipToGroupEnd();
    L69:
        ScopeUpdateScope r3 = r4.endRestartGroup();
        if (r3 == null) goto L73;
        r3.updateScope(new SnackbarKt$$ExternalSyntheticLambda3(r17, r18, r20));
        return;
    L73:
        return;
    L24:
        if (ComposerKt.isTraceInProgress() == false) goto L26;
        ComposerKt.traceEventStart(1302703572, r5, -1, "androidx.compose.material.OneRowSnackbar (Snackbar.kt:310)");
    L26:
        Modifier r8 = PaddingKt.m1028paddingqDBjuR0$default(Modifier.Companion, HorizontalSpacing, 0.0f, HorizontalSpacingButtonSide, 0.0f, 10, null);
        ComposerKt.sourceInformationMarkerStart(r4, 2062666329, "CC(remember):Snackbar.kt#9igjgp");
        SnackbarKt$OneRowSnackbar$2$1 r9 = r4.rememberedValue();
        if (r9 != Composer.Companion.getEmpty()) goto L29;
        r9 = new SnackbarKt$OneRowSnackbar$2$1("action", "text");
        r4.updateRememberedValue(r9);
    L29:
        MeasurePolicy r10 = (MeasurePolicy) r9;
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerStart(r4, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r13 = ComposablesKt.getCurrentCompositeKeyHash(r4, 0);
        CompositionLocalMap r14 = r4.getCurrentCompositionLocalMap();
        Modifier r11 = ComposedModifierKt.materializeModifier(r4, r8);
        Function0 r15 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r4, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r4.getApplier() instanceof Applier) == true) goto L32;
        ComposablesKt.invalidApplier();
    L32:
        r4.startReusableNode();
        if (r4.getInserting() == false) goto L35;
        r4.createNode(r15);
    L36:
        Composer r12 = Updater.constructor-impl(r4);
        Updater.set-impl(r12, r10, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r12, r14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r16 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r12.getInserting() == false) goto L39;
    L40:
        r12.updateRememberedValue(Integer.valueOf(r13));
        r12.apply(Integer.valueOf(r13), r16);
    L41:
        Updater.set-impl(r12, r11, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r4, 1514754933, "C315@12724L86,316@12823L46:Snackbar.kt#jmzs0o");
        Modifier r21 = PaddingKt.m1026paddingVpY3zN4$default(LayoutIdKt.layoutId(Modifier.Companion, "text"), 0.0f, SnackbarVerticalPadding, 1, null);
        ComposerKt.sourceInformationMarkerStart(r4, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r22 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r4, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r110 = ComposablesKt.getCurrentCompositeKeyHash(r4, 0);
        CompositionLocalMap r111 = r4.getCurrentCompositionLocalMap();
        Modifier r23 = ComposedModifierKt.materializeModifier(r4, r21);
        Function0 r112 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r4, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r4.getApplier() instanceof Applier) == true) goto L44;
        ComposablesKt.invalidApplier();
    L44:
        r4.startReusableNode();
        if (r4.getInserting() == false) goto L47;
        r4.createNode(r112);
    L48:
        Composer r113 = Updater.constructor-impl(r4);
        Updater.set-impl(r113, r22, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r113, r111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r24 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r113.getInserting() == false) goto L51;
    L52:
        r113.updateRememberedValue(Integer.valueOf(r110));
        r113.apply(Integer.valueOf(r110), r24);
    L53:
        Updater.set-impl(r113, r23, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r4, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r114 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r4, -1933811418, "C315@12802L6:Snackbar.kt#jmzs0o");
        r17.invoke(r4, Integer.valueOf(r5 & 14));
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endNode();
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        Modifier r115 = LayoutIdKt.layoutId(Modifier.Companion, "action");
        ComposerKt.sourceInformationMarkerStart(r4, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r25 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r4, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r26 = ComposablesKt.getCurrentCompositeKeyHash(r4, 0);
        CompositionLocalMap r116 = r4.getCurrentCompositionLocalMap();
        Modifier r117 = ComposedModifierKt.materializeModifier(r4, r115);
        Function0 r118 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r4, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r4.getApplier() instanceof Applier) == true) goto L56;
        ComposablesKt.invalidApplier();
    L56:
        r4.startReusableNode();
        if (r4.getInserting() == false) goto L59;
        r4.createNode(r118);
    L60:
        Composer r27 = Updater.constructor-impl(r4);
        Updater.set-impl(r27, r25, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r27, r116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r28 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r27.getInserting() == false) goto L63;
    L64:
        r27.updateRememberedValue(Integer.valueOf(r26));
        r27.apply(Integer.valueOf(r26), r28);
    L65:
        Updater.set-impl(r27, r117, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r4, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r29 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r4, 243306651, "C316@12859L8:Snackbar.kt#jmzs0o");
        r18.invoke(r4, Integer.valueOf((r5 >> 3) & 14));
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endNode();
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endNode();
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        if (ComposerKt.isTraceInProgress() == false) goto L69;
        ComposerKt.traceEventEnd();
        goto L69
    L63:
        if (Intrinsics.areEqual(r27.rememberedValue(), Integer.valueOf(r26)) == true) goto L65;
    L59:
        r4.useNode();
        goto L60
    L51:
        if (Intrinsics.areEqual(r113.rememberedValue(), Integer.valueOf(r110)) == true) goto L53;
    L47:
        r4.useNode();
        goto L48
    L39:
        if (Intrinsics.areEqual(r12.rememberedValue(), Integer.valueOf(r13)) == true) goto L41;
    L35:
        r4.useNode();
        goto L36
    L20:
        r7 = false;
        goto L22
    L5:
        if (r4.changedInstance(r17) == false) goto L7;
        int r30 = 4;
    L8:
        r5 = r30 | r20;
        goto L11
    L7:
        r30 = 2;
        goto L8
    }

    static {
        HeightToFirstLine = Dp.constructor-impl(30);
        HorizontalSpacing = Dp.constructor-impl(16);
        float r0 = 8;
        HorizontalSpacingButtonSide = Dp.constructor-impl(r0);
        SeparateButtonExtraY = Dp.constructor-impl(2);
        SnackbarVerticalPadding = Dp.constructor-impl(6);
        TextEndExtraSpacing = Dp.constructor-impl(r0);
        LongButtonVerticalOffset = Dp.constructor-impl(12);
        SnackbarMinHeightOneLine = Dp.constructor-impl(48);
        SnackbarMinHeightTwoLines = Dp.constructor-impl(68);
    }
}
