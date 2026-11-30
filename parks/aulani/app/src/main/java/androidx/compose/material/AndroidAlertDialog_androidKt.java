package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: AndroidAlertDialog.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a§\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0015\b\u0002\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0090\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"AlertDialog", "", "onDismissRequest", "Lkotlin/Function0;", "confirmButton", "Landroidx/compose/runtime/Composable;", "modifier", "Landroidx/compose/ui/Modifier;", "dismissButton", "title", "text", "shape", "Landroidx/compose/ui/graphics/Shape;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "properties", "Landroidx/compose/ui/window/DialogProperties;", "AlertDialog-6oU6zVQ", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/ui/window/DialogProperties;Landroidx/compose/runtime/Composer;II)V", "buttons", "AlertDialog-wqdebIU", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/ui/window/DialogProperties;Landroidx/compose/runtime/Composer;II)V", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AndroidAlertDialog_androidKt {
    public static /* synthetic */ Unit $r8$lambda$GJATeh85_28j0sVC_UGKfTpww9w(Function0 r0, Function2 r1, Modifier r2, Function2 r3, Function2 r4, Shape r5, long r6, long r8, DialogProperties r10, int r11, int r12, Composer r13, int r14) {
        return AlertDialog_wqdebIU$lambda$1(r0, r1, r2, r3, r4, r5, r6, r8, r10, r11, r12, r13, r14);
    }

    public static /* synthetic */ Unit $r8$lambda$puOkG6j1gAu9cMhXvL27EZsiG6k(Function0 r0, Function2 r1, Modifier r2, Function2 r3, Function2 r4, Function2 r5, Shape r6, long r7, long r9, DialogProperties r11, int r12, int r13, Composer r14, int r15) {
        return AlertDialog_6oU6zVQ$lambda$0(r0, r1, r2, r3, r4, r5, r6, r7, r9, r11, r12, r13, r14, r15);
    }

    private static final Unit AlertDialog_6oU6zVQ$lambda$0(Function0 r16, Function2 r17, Modifier r18, Function2 r19, Function2 r20, Function2 r21, Shape r22, long r23, long r25, DialogProperties r27, int r28, int r29, Composer r30, int r31) {
        m2168AlertDialog6oU6zVQ(r16, r17, r18, r19, r20, r21, r22, r23, r25, r27, r30, RecomposeScopeImplKt.updateChangedFlags(r28 | 1), r29);
        return Unit.INSTANCE;
    }

    private static final Unit AlertDialog_wqdebIU$lambda$1(Function0 r15, Function2 r16, Modifier r17, Function2 r18, Function2 r19, Shape r20, long r21, long r23, DialogProperties r25, int r26, int r27, Composer r28, int r29) {
        m2169AlertDialogwqdebIU(r15, r16, r17, r18, r19, r20, r21, r23, r25, r28, RecomposeScopeImplKt.updateChangedFlags(r26 | 1), r27);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: AlertDialog-6oU6zVQ, reason: not valid java name */
    public static final void m2168AlertDialog6oU6zVQ(final Function0<Unit> r29, final Function2<? super Composer, ? super Integer, Unit> r30, Modifier r31, Function2<? super Composer, ? super Integer, Unit> r32, Function2<? super Composer, ? super Integer, Unit> r33, Function2<? super Composer, ? super Integer, Unit> r34, Shape r35, long r36, long r38, DialogProperties r40, Composer r41, final int r42, final int r43) {
        Composer r1 = r41.startRestartGroup(1967984963);
        ComposerKt.sourceInformation(r1, "C(AlertDialog)N(onDismissRequest,confirmButton,modifier,dismissButton,title,text,shape,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,properties)41@1490L354:AndroidAlertDialog.android.kt#jmzs0o");
        if ((r43 & 1) == 0) goto L5;
        int r3 = r42 | 6;
        Function0<Unit> r15 = r29;
    L14:
        if ((r43 & 2) == 0) goto L17;
        r3 = r3 | 48;
    L23:
        int r4 = r43 & 4;
        if (r4 == 0) goto L27;
        r3 = r3 | 384;
    L33:
        Modifier r5 = r31;
    L34:
        int r6 = r43 & 8;
        if (r6 == 0) goto L38;
        r3 = r3 | 3072;
    L44:
        Function2<? super Composer, ? super Integer, Unit> r7 = r32;
    L45:
        int r8 = r43 & 16;
        if (r8 == 0) goto L49;
        r3 = r3 | 24576;
    L55:
        Function2<? super Composer, ? super Integer, Unit> r9 = r33;
    L56:
        int r10 = r43 & 32;
        if (r10 == 0) goto L60;
        r3 = r3 | 196608;
    L66:
        Function2<? super Composer, ? super Integer, Unit> r11 = r34;
    L68:
        if ((1572864 & r42) == 0) goto L70;
        Shape r12 = r35;
    L79:
        if ((r42 & 12582912) == 0) goto L81;
        int r0 = r3;
        int r44 = r4;
    L90:
        if ((r42 & 100663296) != 0) goto L99;
        int r17 = r0;
        if ((r43 & 256) == 0) goto L94;
    L96:
        int r2 = 33554432;
    L97:
        r0 = r17 | r2;
        goto L99
    L94:
        if (r1.changed(r38) == false) goto L96;
        r2 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L99:
        int r18 = r0;
        int r13 = r43 & 512;
        if (r13 == 0) goto L103;
        r18 = r18 | 805306368;
    L111:
        if ((r18 & 306783379) == 306783378) goto L113;
        boolean r14 = true;
    L115:
        if (r1.shouldExecute(r14, r18 & 1) == false) goto L162;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "77@4252L6,77@4310L6,77@4352L32");
        if ((r42 & 1) != 0) goto L119;
    L131:
        if (r44 == 0) goto L134;
        r5 = (Modifier) Modifier.Companion;
    L134:
        if (r6 == 0) goto L136;
        r7 = null;
    L136:
        if (r8 == 0) goto L138;
        r9 = null;
    L138:
        if (r10 == 0) goto L141;
        r11 = null;
    L141:
        if ((r43 & 64) == 0) goto L144;
        r18 = r18 & (-3670017);
        r12 = MaterialTheme.INSTANCE.getShapes(r1, 6).getMedium();
    L144:
        if ((r43 & 128) == 0) goto L146;
        r18 = r18 & (-29360129);
        long r16 = MaterialTheme.INSTANCE.getColors(r1, 6).m2281getSurface0d7_KjU();
    L148:
        if ((r43 & 256) == 0) goto L150;
        long r19 = ColorsKt.m2295contentColorForek8zF_U(r16, r1, (r18 >> 21) & 14);
        r18 = r18 & (-234881025);
    L151:
        if (r13 == 0) goto L153;
        DialogProperties r25 = new DialogProperties(false, false, false, 7, null);
    L154:
        long r21 = r16;
        Function2<? super Composer, ? super Integer, Unit> r110 = r9;
        int r20 = r18;
        long r23 = r19;
        Modifier r111 = r5;
        Function2<? super Composer, ? super Integer, Unit> r112 = r11;
        Shape r22 = r12;
    L155:
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L158;
        ComposerKt.traceEventStart(1967984963, r20, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
    L158:
        ComposerKt.sourceInformationMarkerStart(r1, 1483448977, "CC(AlertDialogImpl)N(onDismissRequest,confirmButton,modifier,dismissButton,title,text,shape,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,properties)149@6875L386,147@6799L678:AlertDialog.kt#jmzs0o");
        int r24 = (2147483646 & r20) >> 3;
        Composer r26 = r1;
        m2169AlertDialogwqdebIU(r15, ComposableLambdaKt.rememberComposableLambda(-309297447, true, new AlertDialogKt$AlertDialogImpl$1(r7, r30), r1, 54), r111, r110, r112, r22, r21, r23, r25, r26, (((((((r20 & 896) | ((r20 & 14) | 48)) | (r24 & 7168)) | (57344 & r24)) | (458752 & r24)) | (3670016 & r24)) | (29360128 & r24)) | (r24 & 234881024), 0);
        ComposerKt.sourceInformationMarkerEnd(r26);
        if (ComposerKt.isTraceInProgress() == false) goto L161;
        ComposerKt.traceEventEnd();
    L161:
        final Function2<? super Composer, ? super Integer, Unit> r27 = r7;
        final Modifier r28 = r111;
        final Function2<? super Composer, ? super Integer, Unit> r37 = r110;
        final Function2<? super Composer, ? super Integer, Unit> r39 = r112;
        final Shape r45 = r22;
        final long r46 = r21;
        final long r113 = r23;
        final DialogProperties r114 = r25;
    L163:
        ScopeUpdateScope r115 = r26.endRestartGroup();
        if (r115 == null) goto L167;
        r115.updateScope(new AndroidAlertDialog_androidKt$$ExternalSyntheticLambda0(r29, r30, r28, r27, r37, r39, r45, r46, r113, r114, r42, r43));
        return;
    L167:
        return;
    L153:
        r25 = r40;
        goto L154
    L150:
        r19 = r38;
        goto L151
    L146:
        r16 = r36;
        goto L148
    L119:
        if (r1.getDefaultsInvalid() == true) goto L131;
        r1.skipToGroupEnd();
        if ((r43 & 64) == 0) goto L125;
        r18 = r18 & (-3670017);
    L125:
        if ((r43 & 128) == 0) goto L128;
        r18 = r18 & (-29360129);
    L128:
        if ((r43 & 256) == 0) goto L130;
        r18 = r18 & (-234881025);
    L130:
        r21 = r36;
        r23 = r38;
        r25 = r40;
        r110 = r9;
        r112 = r11;
        r22 = r12;
        r20 = r18;
        r111 = r5;
        goto L155
    L162:
        r26 = r1;
        r26.skipToGroupEnd();
        r28 = r5;
        r27 = r7;
        r37 = r9;
        r39 = r11;
        r45 = r12;
        r46 = r36;
        r113 = r38;
        r114 = r40;
        goto L163
    L113:
        r14 = false;
        goto L115
    L103:
        if ((r42 & 805306368) != 0) goto L111;
        if (r1.changed(r40) == false) goto L107;
        int r116 = 536870912;
    L108:
        r18 = r18 | r116;
        goto L111
    L107:
        r116 = 268435456;
        goto L108
    L81:
        if ((r43 & 128) != 0) goto L85;
        int r47 = r3;
        r44 = r4;
        if (r1.changed(r36) == false) goto L86;
        int r117 = 8388608;
    L87:
        r0 = r47 | r117;
    L86:
        r117 = 4194304;
        goto L87
    L85:
        r47 = r3;
        r44 = r4;
        goto L86
    L70:
        if ((r43 & 64) != 0) goto L74;
        r12 = r35;
        if (r1.changed(r12) == false) goto L75;
        int r118 = 1048576;
    L76:
        r3 = r3 | r118;
    L75:
        r118 = 524288;
        goto L76
    L74:
        r12 = r35;
        goto L75
    L60:
        if ((196608 & r42) != 0) goto L66;
        r11 = r34;
        if (r1.changedInstance(r11) == false) goto L64;
        int r119 = 131072;
    L65:
        r3 = r3 | r119;
        goto L68
    L64:
        r119 = 65536;
        goto L65
    L49:
        if ((r42 & 24576) != 0) goto L55;
        r9 = r33;
        if (r1.changedInstance(r9) == false) goto L53;
        int r120 = 16384;
    L54:
        r3 = r3 | r120;
        goto L56
    L53:
        r120 = 8192;
        goto L54
    L38:
        if ((r42 & 3072) != 0) goto L44;
        r7 = r32;
        if (r1.changedInstance(r7) == false) goto L42;
        int r48 = 2048;
    L43:
        r3 = r3 | r48;
        goto L45
    L42:
        r48 = 1024;
        goto L43
    L27:
        if ((r42 & 384) != 0) goto L33;
        r5 = r31;
        if (r1.changed(r5) == false) goto L31;
        int r49 = 256;
    L32:
        r3 = r3 | r49;
        goto L34
    L31:
        r49 = 128;
        goto L32
    L17:
        if ((r42 & 48) != 0) goto L23;
        if (r1.changedInstance(r30) == false) goto L21;
        int r50 = 32;
    L22:
        r3 = r3 | r50;
        goto L23
    L21:
        r50 = 16;
        goto L22
    L5:
        r15 = r29;
        if ((r42 & 6) == 0) goto L8;
        r3 = r42;
        goto L14
    L8:
        if (r1.changedInstance(r15) == false) goto L10;
        int r51 = 4;
    L11:
        r3 = r51 | r42;
        goto L14
    L10:
        r51 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: AlertDialog-wqdebIU, reason: not valid java name */
    public static final void m2169AlertDialogwqdebIU(final Function0<Unit> r21, final Function2<? super Composer, ? super Integer, Unit> r22, Modifier r23, Function2<? super Composer, ? super Integer, Unit> r24, Function2<? super Composer, ? super Integer, Unit> r25, Shape r26, long r27, long r29, DialogProperties r31, Composer r32, final int r33, final int r34) {
        Composer r1 = r32.startRestartGroup(1409209698);
        ComposerKt.sourceInformation(r1, "C(AlertDialog)N(onDismissRequest,buttons,modifier,title,text,shape,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,properties)66@2171L303:AndroidAlertDialog.android.kt#jmzs0o");
        if ((r34 & 1) == 0) goto L6;
        int r3 = r33 | 6;
    L14:
        if ((r34 & 2) == 0) goto L17;
        r3 = r3 | 48;
    L23:
        Function2<? super Composer, ? super Integer, Unit> r4 = r22;
    L24:
        int r5 = r34 & 4;
        if (r5 == 0) goto L28;
        r3 = r3 | 384;
    L34:
        Modifier r6 = r23;
    L35:
        int r7 = r34 & 8;
        if (r7 == 0) goto L39;
        r3 = r3 | 3072;
    L45:
        Function2<? super Composer, ? super Integer, Unit> r8 = r24;
    L46:
        int r9 = r34 & 16;
        if (r9 == 0) goto L50;
        r3 = r3 | 24576;
    L56:
        Function2<? super Composer, ? super Integer, Unit> r10 = r25;
    L58:
        if ((196608 & r33) == 0) goto L60;
        Shape r11 = r26;
    L69:
        if ((1572864 & r33) == 0) goto L71;
        long r14 = r27;
    L80:
        if ((r33 & 12582912) != 0) goto L88;
        int r35 = r3;
        if ((r34 & 128) == 0) goto L84;
    L86:
        int r0 = 4194304;
    L87:
        int r2 = r35 | r0;
    L89:
        int r36 = r2;
        int r12 = r34 & 256;
        if (r12 == 0) goto L93;
        int r18 = r36 | 100663296;
    L101:
        if ((r18 & 38347923) == 38347922) goto L103;
        boolean r13 = true;
    L105:
        if (r1.shouldExecute(r13, r18 & 1) == false) goto L149;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "77@6141L6,77@6199L6,77@6241L32");
        if ((r33 & 1) != 0) goto L109;
    L123:
        if (r5 == 0) goto L126;
        r6 = (Modifier) Modifier.Companion;
    L126:
        if (r7 == 0) goto L128;
        r8 = null;
    L128:
        if (r9 == 0) goto L131;
        r10 = null;
    L131:
        if ((r34 & 32) == 0) goto L134;
        r18 = r18 & (-458753);
        r11 = MaterialTheme.INSTANCE.getShapes(r1, 6).getMedium();
    L134:
        if ((r34 & 64) == 0) goto L137;
        r14 = MaterialTheme.INSTANCE.getColors(r1, 6).m2281getSurface0d7_KjU();
        r18 = r18 & (-3670017);
    L137:
        if ((r34 & 128) == 0) goto L139;
        long r19 = ColorsKt.m2295contentColorForek8zF_U(r14, r1, (r18 >> 18) & 14);
        r18 = r18 & (-29360129);
    L140:
        if (r12 != 0) goto L141;
    L121:
        DialogProperties r15 = r31;
    L122:
        int r16 = r18;
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L145;
        ComposerKt.traceEventStart(1409209698, r16, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:66)");
    L145:
        ComposerKt.sourceInformationMarkerStart(r1, -214309806, "CC(AlertDialogImpl)N(onDismissRequest,buttons,modifier,title,text,shape,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,properties)180@7953L276,180@7884L345:AlertDialog.kt#jmzs0o");
        DialogProperties r28 = r15;
        AndroidDialog_androidKt.Dialog(r21, r28, ComposableLambdaKt.rememberComposableLambda(-488319269, true, new AlertDialogKt$AlertDialogImpl$2(r4, r6, r8, r10, r11, r14, r19), r1, 54), r1, ((r16 & 14) | 384) | (((268435454 & r16) >> 21) & 112), 0);
        Composer r17 = r1;
        ComposerKt.sourceInformationMarkerEnd(r17);
        if (ComposerKt.isTraceInProgress() == false) goto L148;
        ComposerKt.traceEventEnd();
    L148:
        final Modifier r20 = r6;
        final Function2<? super Composer, ? super Integer, Unit> r30 = r10;
        final Shape r37 = r11;
        final long r38 = r19;
        final DialogProperties r110 = r28;
    L150:
        final Function2<? super Composer, ? super Integer, Unit> r39 = r8;
        final long r40 = r14;
        ScopeUpdateScope r111 = r17.endRestartGroup();
        if (r111 == null) goto L154;
        r111.updateScope(new AndroidAlertDialog_androidKt$$ExternalSyntheticLambda1(r21, r22, r20, r39, r30, r37, r40, r38, r110, r33, r34));
        return;
    L154:
        return;
    L141:
        r15 = new DialogProperties(false, false, false, 7, null);
        goto L122
    L139:
        r19 = r29;
        goto L140
    L109:
        if (r1.getDefaultsInvalid() == true) goto L123;
        r1.skipToGroupEnd();
        if ((r34 & 32) == 0) goto L115;
        r18 = r18 & (-458753);
    L115:
        if ((r34 & 64) == 0) goto L118;
        r18 = r18 & (-3670017);
    L118:
        if ((r34 & 128) == 0) goto L120;
        r18 = r18 & (-29360129);
    L120:
        r19 = r29;
        goto L121
    L149:
        r17 = r1;
        r17.skipToGroupEnd();
        r20 = r6;
        r30 = r10;
        r37 = r11;
        r38 = r29;
        r110 = r31;
        goto L150
    L103:
        r13 = false;
        goto L105
    L93:
        if ((r33 & 100663296) == 0) goto L95;
        r18 = r36;
        goto L101
    L95:
        if (r1.changed(r31) == false) goto L97;
        int r112 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L98:
        r18 = r36 | r112;
        goto L101
    L97:
        r112 = 33554432;
        goto L98
    L84:
        if (r1.changed(r29) == false) goto L86;
        r0 = 8388608;
        goto L87
    L88:
        r2 = r3;
        goto L89
    L71:
        if ((r34 & 64) != 0) goto L75;
        r14 = r27;
        if (r1.changed(r14) == false) goto L76;
        int r113 = 1048576;
    L77:
        r3 = r3 | r113;
    L76:
        r113 = 524288;
        goto L77
    L75:
        r14 = r27;
        goto L76
    L60:
        if ((r34 & 32) != 0) goto L64;
        r11 = r26;
        if (r1.changed(r11) == false) goto L65;
        int r114 = 131072;
    L66:
        r3 = r3 | r114;
    L65:
        r114 = 65536;
        goto L66
    L64:
        r11 = r26;
        goto L65
    L50:
        if ((r33 & 24576) != 0) goto L56;
        r10 = r25;
        if (r1.changedInstance(r10) == false) goto L54;
        int r115 = 16384;
    L55:
        r3 = r3 | r115;
        goto L58
    L54:
        r115 = 8192;
        goto L55
    L39:
        if ((r33 & 3072) != 0) goto L45;
        r8 = r24;
        if (r1.changedInstance(r8) == false) goto L43;
        int r41 = 2048;
    L44:
        r3 = r3 | r41;
        goto L46
    L43:
        r41 = 1024;
        goto L44
    L28:
        if ((r33 & 384) != 0) goto L34;
        r6 = r23;
        if (r1.changed(r6) == false) goto L32;
        int r42 = 256;
    L33:
        r3 = r3 | r42;
        goto L35
    L32:
        r42 = 128;
        goto L33
    L17:
        if ((r33 & 48) != 0) goto L23;
        r4 = r22;
        if (r1.changedInstance(r4) == false) goto L21;
        int r43 = 32;
    L22:
        r3 = r3 | r43;
        goto L24
    L21:
        r43 = 16;
        goto L22
    L6:
        if ((r33 & 6) == 0) goto L8;
        r3 = r33;
        goto L14
    L8:
        if (r1.changedInstance(r21) == false) goto L10;
        int r44 = 4;
    L11:
        r3 = r44 | r33;
        goto L14
    L10:
        r44 = 2;
        goto L11
    }
}
