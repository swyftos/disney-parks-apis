package androidx.compose.material;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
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
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AlertDialog.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a¢\u0001\u0010\u0000\u001a\u00020\u00012\u000e\b\b\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0013\b\b\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0015\b\b\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\u0015\b\b\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\u0015\b\b\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0081\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u008b\u0001\u0010\u0000\u001a\u00020\u00012\u000e\b\b\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0013\b\b\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0015\b\b\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\u0015\b\b\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0081\b¢\u0006\u0004\b\u0015\u0010\u0016\u001ax\u0010\u0017\u001a\u00020\u00012\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a;\u0010\u001a\u001a\u00020\u0001*\u00020\u001b2\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\u0013\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u0005H\u0001¢\u0006\u0002\u0010\u001c\u001a2\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0005H\u0001¢\u0006\u0004\b\"\u0010#\"\u000e\u0010$\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010%\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0004\n\u0002\u0010(\"\u0010\u0010)\u001a\u00020'X\u0082\u0004¢\u0006\u0004\n\u0002\u0010(\"\u0010\u0010*\u001a\u00020'X\u0082\u0004¢\u0006\u0004\n\u0002\u0010(¨\u0006+"}, d2 = {"AlertDialogImpl", "", "onDismissRequest", "Lkotlin/Function0;", "confirmButton", "Landroidx/compose/runtime/Composable;", "modifier", "Landroidx/compose/ui/Modifier;", "dismissButton", "title", "text", "shape", "Landroidx/compose/ui/graphics/Shape;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "properties", "Landroidx/compose/ui/window/DialogProperties;", "AlertDialogImpl-0nD-MI0", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/ui/window/DialogProperties;Landroidx/compose/runtime/Composer;I)V", "buttons", "AlertDialogImpl-SxpAMN0", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/ui/window/DialogProperties;Landroidx/compose/runtime/Composer;I)V", "AlertDialogContent", "AlertDialogContent-WMdw5o4", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/runtime/Composer;II)V", "AlertDialogBaselineLayout", "Landroidx/compose/foundation/layout/ColumnScope;", "(Landroidx/compose/foundation/layout/ColumnScope;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "AlertDialogFlowRow", "mainAxisSpacing", "Landroidx/compose/ui/unit/Dp;", "crossAxisSpacing", "content", "AlertDialogFlowRow-ixp7dh8", "(FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "TitlePadding", "TextPadding", "TitleBaselineDistanceFromTop", "Landroidx/compose/ui/unit/TextUnit;", "J", "TextBaselineDistanceFromTitle", "TextBaselineDistanceFromTop", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AlertDialogKt {
    private static final long TextBaselineDistanceFromTitle = 0;
    private static final long TextBaselineDistanceFromTop = 0;
    private static final Modifier TextPadding = null;
    private static final long TitleBaselineDistanceFromTop = 0;
    private static final Modifier TitlePadding = null;

    public static /* synthetic */ Unit $r8$lambda$B7igaWywMNVqFuekZpNujHKyFDI(Function2 r0, Modifier r1, Function2 r2, Function2 r3, Shape r4, long r5, long r7, int r9, int r10, Composer r11, int r12) {
        return AlertDialogContent_WMdw5o4$lambda$0(r0, r1, r2, r3, r4, r5, r7, r9, r10, r11, r12);
    }

    public static /* synthetic */ Unit $r8$lambda$GhF_xKOVtAzrKIOXjkKsZwqzxSI(float r0, float r1, Function2 r2, int r3, Composer r4, int r5) {
        return AlertDialogFlowRow_ixp7dh8$lambda$9(r0, r1, r2, r3, r4, r5);
    }

    /* JADX INFO: renamed from: $r8$lambda$Px-T2bLKtknpauUaMpYVPGC6XFM, reason: not valid java name */
    public static /* synthetic */ Unit m2156$r8$lambda$PxT2bLKtknpauUaMpYVPGC6XFM(ColumnScope r0, Function2 r1, Function2 r2, int r3, Composer r4, int r5) {
        return AlertDialogBaselineLayout$lambda$7(r0, r1, r2, r3, r4, r5);
    }

    private static final Unit AlertDialogBaselineLayout$lambda$7(ColumnScope r0, Function2 r1, Function2 r2, int r3, Composer r4, int r5) {
        AlertDialogBaselineLayout(r0, r1, r2, r4, RecomposeScopeImplKt.updateChangedFlags(r3 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit AlertDialogContent_WMdw5o4$lambda$0(Function2 r13, Modifier r14, Function2 r15, Function2 r16, Shape r17, long r18, long r20, int r22, int r23, Composer r24, int r25) {
        m2157AlertDialogContentWMdw5o4(r13, r14, r15, r16, r17, r18, r20, r24, RecomposeScopeImplKt.updateChangedFlags(r22 | 1), r23);
        return Unit.INSTANCE;
    }

    private static final Unit AlertDialogFlowRow_ixp7dh8$lambda$9(float r0, float r1, Function2 r2, int r3, Composer r4, int r5) {
        m2158AlertDialogFlowRowixp7dh8(r0, r1, r2, r4, RecomposeScopeImplKt.updateChangedFlags(r3 | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ long access$getTextBaselineDistanceFromTitle$p() {
        return TextBaselineDistanceFromTitle;
    }

    public static final /* synthetic */ long access$getTextBaselineDistanceFromTop$p() {
        return TextBaselineDistanceFromTop;
    }

    public static final /* synthetic */ long access$getTitleBaselineDistanceFromTop$p() {
        return TitleBaselineDistanceFromTop;
    }

    /* JADX INFO: renamed from: AlertDialogImpl-0nD-MI0, reason: not valid java name */
    public static final void m2159AlertDialogImpl0nDMI0(Function0<Unit> r14, Function2<? super Composer, ? super Integer, Unit> r15, Modifier r16, Function2<? super Composer, ? super Integer, Unit> r17, Function2<? super Composer, ? super Integer, Unit> r18, Function2<? super Composer, ? super Integer, Unit> r19, Shape r20, long r21, long r23, DialogProperties r25, Composer r26, int r27) {
        ComposerKt.sourceInformationMarkerStart(r26, 1483448977, "CC(AlertDialogImpl)N(onDismissRequest,confirmButton,modifier,dismissButton,title,text,shape,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,properties)149@6875L386,147@6799L678:AlertDialog.kt#jmzs0o");
        int r0 = r27 >> 3;
        AndroidAlertDialog_androidKt.m2169AlertDialogwqdebIU(r14, ComposableLambdaKt.rememberComposableLambda(-309297447, true, new AlertDialogKt$AlertDialogImpl$1(r17, r15), r26, 54), r16, r18, r19, r20, r21, r23, r25, r26, ((((((((r27 & 14) | 48) | (r27 & 896)) | (r0 & 7168)) | (57344 & r0)) | (458752 & r0)) | (3670016 & r0)) | (29360128 & r0)) | (r0 & 234881024), 0);
        ComposerKt.sourceInformationMarkerEnd(r26);
    }

    /* JADX INFO: renamed from: AlertDialogImpl-SxpAMN0, reason: not valid java name */
    public static final void m2160AlertDialogImplSxpAMN0(Function0<Unit> r13, Function2<? super Composer, ? super Integer, Unit> r14, Modifier r15, Function2<? super Composer, ? super Integer, Unit> r16, Function2<? super Composer, ? super Integer, Unit> r17, Shape r18, long r19, long r21, DialogProperties r23, Composer r24, int r25) {
        ComposerKt.sourceInformationMarkerStart(r24, -214309806, "CC(AlertDialogImpl)N(onDismissRequest,buttons,modifier,title,text,shape,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,properties)180@7953L276,180@7884L345:AlertDialog.kt#jmzs0o");
        AndroidDialog_androidKt.Dialog(r13, r23, ComposableLambdaKt.rememberComposableLambda(-488319269, true, new AlertDialogKt$AlertDialogImpl$2(r14, r15, r16, r17, r18, r19, r21), r24, 54), r24, ((r25 & 14) | 384) | ((r25 >> 21) & 112), 0);
        ComposerKt.sourceInformationMarkerEnd(r24);
    }

    /* JADX INFO: renamed from: AlertDialogContent-WMdw5o4, reason: not valid java name */
    public static final void m2157AlertDialogContentWMdw5o4(final Function2<? super Composer, ? super Integer, Unit> r23, Modifier r24, Function2<? super Composer, ? super Integer, Unit> r25, Function2<? super Composer, ? super Integer, Unit> r26, Shape r27, long r28, long r30, Composer r32, final int r33, final int r34) {
        Composer r2 = r32.startRestartGroup(1945098332);
        ComposerKt.sourceInformation(r2, "C(AlertDialogContent)N(buttons,modifier,title,text,shape,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color)207@8749L1016,202@8612L1153:AlertDialog.kt#jmzs0o");
        if ((r34 & 1) == 0) goto L6;
        int r3 = r33 | 6;
    L13:
        int r4 = r34 & 2;
        if (r4 == 0) goto L17;
        r3 = r3 | 48;
    L23:
        Modifier r5 = r24;
    L24:
        int r6 = r34 & 4;
        if (r6 == 0) goto L28;
        r3 = r3 | 384;
    L34:
        final Function2<? super Composer, ? super Integer, Unit> r7 = r25;
    L35:
        int r8 = r34 & 8;
        if (r8 == 0) goto L39;
        r3 = r3 | 3072;
    L45:
        final Function2<? super Composer, ? super Integer, Unit> r9 = r26;
    L47:
        if ((r33 & 24576) == 0) goto L49;
        Shape r11 = r27;
    L58:
        if ((196608 & r33) == 0) goto L60;
        long r12 = r28;
    L69:
        if ((r33 & 1572864) == 0) goto L71;
        long r14 = r30;
    L79:
        int r16 = r3;
        if ((r3 & 599187) == 599186) goto L82;
        boolean r0 = true;
    L84:
        if (r2.shouldExecute(r0, r16 & 1) == false) goto L125;
        r2.startDefaults();
        ComposerKt.sourceInformation(r2, "198@8470L6,199@8528L6,200@8570L32");
        if ((r33 & 1) != 0) goto L88;
    L100:
        if (r4 == 0) goto L103;
        r5 = (Modifier) Modifier.Companion;
    L103:
        if (r6 == 0) goto L105;
        r7 = null;
    L105:
        if (r8 == 0) goto L108;
        r9 = null;
    L108:
        if ((r34 & 16) == 0) goto L110;
        int r10 = r16 & (-57345);
        r11 = MaterialTheme.INSTANCE.getShapes(r2, 6).getMedium();
    L112:
        if ((r34 & 32) == 0) goto L114;
        r12 = MaterialTheme.INSTANCE.getColors(r2, 6).m2281getSurface0d7_KjU();
        r16 = r10 & (-458753);
    L116:
        if ((r34 & 64) != 0) goto L117;
    L99:
        int r1 = r16;
        long r15 = r14;
        long r13 = r12;
        Shape r17 = r11;
        Modifier r18 = r5;
        r2.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L121;
        ComposerKt.traceEventStart(1945098332, r1, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:201)");
    L121:
        int r19 = ((r1 >> 3) & 14) | 1572864;
        int r20 = r1 >> 9;
        Composer r21 = r2;
        SurfaceKt.m2514SurfaceFjzlyU(r18, r17, r13, r15, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(802957984, true, new AlertDialogKt$AlertDialogContent$1(r7, r9, r23), r2, 54), r21, ((r19 | (r20 & 112)) | (r20 & 896)) | (r20 & 7168), 48);
        if (ComposerKt.isTraceInProgress() == false) goto L124;
        ComposerKt.traceEventEnd();
    L124:
        final Function2<? super Composer, ? super Integer, Unit> r22 = r7;
        final Function2<? super Composer, ? super Integer, Unit> r29 = r9;
        final Modifier r31 = r18;
        final Shape r35 = r17;
        final long r36 = r13;
        final long r37 = r15;
    L126:
        ScopeUpdateScope r110 = r21.endRestartGroup();
        if (r110 == null) goto L130;
        r110.updateScope(new AlertDialogKt$$ExternalSyntheticLambda0(r23, r31, r22, r29, r35, r36, r37, r33, r34));
        return;
    L130:
        return;
    L117:
        r14 = ColorsKt.m2295contentColorForek8zF_U(r12, r2, (r16 >> 15) & 14);
    L98:
        r16 = r16 & (-3670017);
        goto L99
    L114:
        r16 = r10;
        goto L116
    L110:
        r10 = r16;
        goto L112
    L88:
        if (r2.getDefaultsInvalid() == true) goto L100;
        r2.skipToGroupEnd();
        if ((r34 & 16) == 0) goto L94;
        r16 = r16 & (-57345);
    L94:
        if ((r34 & 32) == 0) goto L97;
        r16 = r16 & (-458753);
    L97:
        if ((r34 & 64) == 0) goto L99;
    L125:
        r21 = r2;
        r21.skipToGroupEnd();
        r31 = r5;
        r22 = r7;
        r29 = r9;
        r35 = r11;
        r36 = r12;
        r37 = r14;
        goto L126
    L82:
        r0 = false;
        goto L84
    L71:
        if ((r34 & 64) != 0) goto L75;
        r14 = r30;
        if (r2.changed(r14) == false) goto L76;
        int r111 = 1048576;
    L77:
        r3 = r3 | r111;
    L76:
        r111 = 524288;
        goto L77
    L75:
        r14 = r30;
        goto L76
    L60:
        if ((r34 & 32) != 0) goto L64;
        r12 = r28;
        if (r2.changed(r12) == false) goto L65;
        int r112 = 131072;
    L66:
        r3 = r3 | r112;
    L65:
        r112 = 65536;
        goto L66
    L64:
        r12 = r28;
        goto L65
    L49:
        if ((r34 & 16) != 0) goto L53;
        r11 = r27;
        if (r2.changed(r11) == false) goto L54;
        int r113 = 16384;
    L55:
        r3 = r3 | r113;
    L54:
        r113 = 8192;
        goto L55
    L53:
        r11 = r27;
        goto L54
    L39:
        if ((r33 & 3072) != 0) goto L45;
        r9 = r26;
        if (r2.changedInstance(r9) == false) goto L43;
        int r114 = 2048;
    L44:
        r3 = r3 | r114;
        goto L47
    L43:
        r114 = 1024;
        goto L44
    L28:
        if ((r33 & 384) != 0) goto L34;
        r7 = r25;
        if (r2.changedInstance(r7) == false) goto L32;
        int r38 = 256;
    L33:
        r3 = r3 | r38;
        goto L35
    L32:
        r38 = 128;
        goto L33
    L17:
        if ((r33 & 48) != 0) goto L23;
        r5 = r24;
        if (r2.changed(r5) == false) goto L21;
        int r39 = 32;
    L22:
        r3 = r3 | r39;
        goto L24
    L21:
        r39 = 16;
        goto L22
    L6:
        if ((r33 & 6) == 0) goto L8;
        r3 = r33;
        goto L13
    L8:
        if (r2.changedInstance(r23) == false) goto L10;
        int r40 = 4;
    L11:
        r3 = r40 | r33;
        goto L13
    L10:
        r40 = 2;
        goto L11
    }

    public static final void AlertDialogBaselineLayout(final ColumnScope r19, final Function2<? super Composer, ? super Integer, Unit> r20, final Function2<? super Composer, ? super Integer, Unit> r21, Composer r22, final int r23) {
        Composer r5 = r22.startRestartGroup(1213983107);
        ComposerKt.sourceInformation(r5, "C(AlertDialogBaselineLayout)N(title,text)258@10578L3363,248@10242L3699:AlertDialog.kt#jmzs0o");
        if ((r23 & 6) == 0) goto L5;
        int r6 = r23;
    L11:
        if ((r23 & 48) != 0) goto L18;
        if (r5.changedInstance(r20) == false) goto L15;
        int r7 = 32;
    L16:
        r6 = r6 | r7;
        goto L18
    L15:
        r7 = 16;
    L18:
        if ((r23 & 384) != 0) goto L25;
        if (r5.changedInstance(r21) == false) goto L22;
        int r8 = 256;
    L23:
        r6 = r6 | r8;
        goto L25
    L22:
        r8 = 128;
    L25:
        if ((r6 & 147) == 146) goto L27;
        boolean r9 = true;
    L29:
        if (r5.shouldExecute(r9, r6 & 1) == true) goto L31;
        r5.skipToGroupEnd();
    L84:
        ScopeUpdateScope r4 = r5.endRestartGroup();
        if (r4 == null) goto L88;
        r4.updateScope(new AlertDialogKt$$ExternalSyntheticLambda1(r19, r20, r21, r23));
        return;
    L88:
        return;
    L31:
        if (ComposerKt.isTraceInProgress() == false) goto L33;
        ComposerKt.traceEventStart(1213983107, r6, -1, "androidx.compose.material.AlertDialogBaselineLayout (AlertDialog.kt:247)");
    L33:
        Modifier r10 = r19.weight((Modifier) Modifier.Companion, 1.0f, false);
        ComposerKt.sourceInformationMarkerStart(r5, -1593319866, "CC(remember):AlertDialog.kt#9igjgp");
        AlertDialogKt$AlertDialogBaselineLayout$2$1 r11 = r5.rememberedValue();
        if (r11 != Composer.Companion.getEmpty()) goto L36;
        r11 = AlertDialogKt$AlertDialogBaselineLayout$2$1.INSTANCE;
        r5.updateRememberedValue(r11);
    L36:
        MeasurePolicy r12 = (MeasurePolicy) r11;
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerStart(r5, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r13 = ComposablesKt.getCurrentCompositeKeyHash(r5, 0);
        CompositionLocalMap r14 = r5.getCurrentCompositionLocalMap();
        Modifier r15 = ComposedModifierKt.materializeModifier(r5, r10);
        Function0 r16 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r5, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r5.getApplier() instanceof Applier) == true) goto L39;
        ComposablesKt.invalidApplier();
    L39:
        r5.startReusableNode();
        if (r5.getInserting() == false) goto L42;
        r5.createNode(r16);
    L43:
        Composer r17 = Updater.constructor-impl(r5);
        Updater.set-impl(r17, r12, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r17, r14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r18 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r17.getInserting() == false) goto L46;
    L47:
        r17.updateRememberedValue(Integer.valueOf(r13));
        r17.apply(Integer.valueOf(r13), r18);
    L48:
        Updater.set-impl(r17, r15, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r5, 1809234843, "C:AlertDialog.kt#jmzs0o");
        if (r20 != null) goto L51;
        r5.startReplaceGroup(1809237538);
        r5.endReplaceGroup();
        boolean r110 = false;
    L64:
        if (r21 != null) goto L67;
        r5.startReplaceGroup(1809370342);
    L66:
        r5.endReplaceGroup();
        ComposerKt.sourceInformationMarkerEnd(r5);
        r5.endNode();
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerEnd(r5);
        if (ComposerKt.isTraceInProgress() == false) goto L84;
        ComposerKt.traceEventEnd();
        goto L84
    L67:
        r5.startReplaceGroup(1809370343);
        ComposerKt.sourceInformation(r5, "*254@10443L67");
        Modifier r24 = r19.align(LayoutIdKt.layoutId(TextPadding, "text"), Alignment.Companion.getStart());
        ComposerKt.sourceInformationMarkerStart(r5, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        boolean r111 = r110;
        MeasurePolicy r25 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), r111);
        ComposerKt.sourceInformationMarkerStart(r5, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r26 = ComposablesKt.getCurrentCompositeKeyHash(r5, r111 ? 1 : 0);
        CompositionLocalMap r112 = r5.getCurrentCompositionLocalMap();
        Modifier r27 = ComposedModifierKt.materializeModifier(r5, r24);
        Function0 r113 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r5, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r5.getApplier() instanceof Applier) == true) goto L70;
        ComposablesKt.invalidApplier();
    L70:
        r5.startReusableNode();
        if (r5.getInserting() == false) goto L73;
        r5.createNode(r113);
    L74:
        Composer r114 = Updater.constructor-impl(r5);
        Updater.set-impl(r114, r25, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r114, r112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r28 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r114.getInserting() == false) goto L77;
    L78:
        r114.updateRememberedValue(Integer.valueOf(r26));
        r114.apply(Integer.valueOf(r26), r28);
    L79:
        Updater.set-impl(r114, r27, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r5, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r29 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r5, -2120720012, "C254@10502L6:AlertDialog.kt#jmzs0o");
        r21.invoke(r5, 0);
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerEnd(r5);
        r5.endNode();
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerEnd(r5);
        goto L66
    L77:
        if (Intrinsics.areEqual(r114.rememberedValue(), Integer.valueOf(r26)) == true) goto L79;
    L73:
        r5.useNode();
        goto L74
    L51:
        r5.startReplaceGroup(1809237539);
        ComposerKt.sourceInformation(r5, "*251@10310L70");
        Modifier r115 = r19.align(LayoutIdKt.layoutId(TitlePadding, "title"), Alignment.Companion.getStart());
        ComposerKt.sourceInformationMarkerStart(r5, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r116 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r5, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r117 = ComposablesKt.getCurrentCompositeKeyHash(r5, 0);
        CompositionLocalMap r30 = r5.getCurrentCompositionLocalMap();
        Modifier r118 = ComposedModifierKt.materializeModifier(r5, r115);
        r110 = false;
        Function0 r31 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r5, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r5.getApplier() instanceof Applier) == true) goto L54;
        ComposablesKt.invalidApplier();
    L54:
        r5.startReusableNode();
        if (r5.getInserting() == false) goto L57;
        r5.createNode(r31);
    L58:
        Composer r32 = Updater.constructor-impl(r5);
        Updater.set-impl(r32, r116, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r32, r30, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r33 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r32.getInserting() == false) goto L61;
    L62:
        r32.updateRememberedValue(Integer.valueOf(r117));
        r32.apply(Integer.valueOf(r117), r33);
    L63:
        Updater.set-impl(r32, r118, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r5, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r34 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r5, 1262627484, "C251@10371L7:AlertDialog.kt#jmzs0o");
        r20.invoke(r5, 0);
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerEnd(r5);
        r5.endNode();
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerEnd(r5);
        r5.endReplaceGroup();
        goto L64
    L61:
        if (Intrinsics.areEqual(r32.rememberedValue(), Integer.valueOf(r117)) == true) goto L63;
    L57:
        r5.useNode();
        goto L58
    L46:
        if (Intrinsics.areEqual(r17.rememberedValue(), Integer.valueOf(r13)) == true) goto L48;
    L42:
        r5.useNode();
        goto L43
    L27:
        r9 = false;
        goto L29
    L5:
        if (r5.changed(r19) == false) goto L7;
        int r35 = 4;
    L8:
        r6 = r35 | r23;
        goto L11
    L7:
        r35 = 2;
        goto L8
    }

    /* JADX INFO: renamed from: AlertDialogFlowRow-ixp7dh8, reason: not valid java name */
    public static final void m2158AlertDialogFlowRowixp7dh8(final float r8, final float r9, final Function2<? super Composer, ? super Integer, Unit> r10, Composer r11, final int r12) {
        Composer r13 = r11.startRestartGroup(1271829505);
        ComposerKt.sourceInformation(r13, "C(AlertDialogFlowRow)N(mainAxisSpacing:c#ui.unit.Dp,crossAxisSpacing:c#ui.unit.Dp,content)350@14216L3557,350@14200L3573:AlertDialog.kt#jmzs0o");
        if ((r12 & 6) == 0) goto L5;
        int r1 = r12;
    L11:
        if ((r12 & 48) != 0) goto L18;
        if (r13.changed(r9) == false) goto L15;
        int r3 = 32;
    L16:
        r1 = r1 | r3;
        goto L18
    L15:
        r3 = 16;
    L18:
        if ((r12 & 384) == 0) goto L20;
    L24:
        boolean r6 = true;
        if ((r1 & 147) == 146) goto L27;
        boolean r4 = true;
    L29:
        if (r13.shouldExecute(r4, r1 & 1) == true) goto L31;
        r13.skipToGroupEnd();
    L62:
        ScopeUpdateScope r14 = r13.endRestartGroup();
        if (r14 == null) goto L66;
        r14.updateScope(new AlertDialogKt$$ExternalSyntheticLambda2(r8, r9, r10, r12));
        return;
    L66:
        return;
    L31:
        if (ComposerKt.isTraceInProgress() == false) goto L33;
        ComposerKt.traceEventStart(1271829505, r1, -1, "androidx.compose.material.AlertDialogFlowRow (AlertDialog.kt:349)");
    L33:
        ComposerKt.sourceInformationMarkerStart(r13, -1837516474, "CC(remember):AlertDialog.kt#9igjgp");
        if ((r1 & 14) != 4) goto L36;
        boolean r0 = true;
    L38:
        if ((r1 & 112) == 32) goto L41;
        r6 = false;
    L41:
        boolean r2 = r0 | r6;
        AlertDialogKt$AlertDialogFlowRow$1$1 r5 = r13.rememberedValue();
        if (r2 == false) goto L44;
    L45:
        r5 = new AlertDialogKt$AlertDialogFlowRow$1$1(r8, r9);
        r13.updateRememberedValue(r5);
    L46:
        MeasurePolicy r7 = (MeasurePolicy) r5;
        ComposerKt.sourceInformationMarkerEnd(r13);
        int r15 = (r1 >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart(r13, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        Modifier r16 = Modifier.Companion;
        int r17 = ComposablesKt.getCurrentCompositeKeyHash(r13, 0);
        CompositionLocalMap r18 = r13.getCurrentCompositionLocalMap();
        Modifier r19 = ComposedModifierKt.materializeModifier(r13, r16);
        Function0 r20 = ComposeUiNode.Companion.getConstructor();
        int r21 = ((r15 << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart(r13, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r13.getApplier() instanceof Applier) == true) goto L49;
        ComposablesKt.invalidApplier();
    L49:
        r13.startReusableNode();
        if (r13.getInserting() == false) goto L52;
        r13.createNode(r20);
    L53:
        Composer r22 = Updater.constructor-impl(r13);
        Updater.set-impl(r22, r7, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r22, r18, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r23 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r22.getInserting() == false) goto L56;
    L57:
        r22.updateRememberedValue(Integer.valueOf(r17));
        r22.apply(Integer.valueOf(r17), r23);
    L58:
        Updater.set-impl(r22, r19, ComposeUiNode.Companion.getSetModifier());
        r10.invoke(r13, Integer.valueOf((r21 >> 6) & 14));
        r13.endNode();
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        if (ComposerKt.isTraceInProgress() == false) goto L62;
        ComposerKt.traceEventEnd();
        goto L62
    L56:
        if (Intrinsics.areEqual(r22.rememberedValue(), Integer.valueOf(r17)) == true) goto L58;
    L52:
        r13.useNode();
        goto L53
    L44:
        if (r5 != Composer.Companion.getEmpty()) goto L46;
    L36:
        r0 = false;
        goto L38
    L27:
        r4 = false;
        goto L29
    L20:
        if (r13.changedInstance(r10) == false) goto L22;
        int r24 = 256;
    L23:
        r1 = r1 | r24;
        goto L24
    L22:
        r24 = 128;
        goto L23
    L5:
        if (r13.changed(r8) == false) goto L7;
        int r25 = 4;
    L8:
        r1 = r25 | r12;
        goto L11
    L7:
        r25 = 2;
        goto L8
    }

    static {
        float r0 = 24;
        TitlePadding = PaddingKt.m1028paddingqDBjuR0$default(Modifier.Companion, Dp.constructor-impl(r0), 0.0f, Dp.constructor-impl(r0), 0.0f, 10, null);
        TextPadding = PaddingKt.m1028paddingqDBjuR0$default(Modifier.Companion, Dp.constructor-impl(r0), 0.0f, Dp.constructor-impl(r0), Dp.constructor-impl(28), 2, null);
        TitleBaselineDistanceFromTop = TextUnitKt.getSp(40);
        TextBaselineDistanceFromTitle = TextUnitKt.getSp(36);
        TextBaselineDistanceFromTop = TextUnitKt.getSp(38);
    }
}
