package androidx.compose.foundation;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.window.PopupPositionProvider;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: BasicTooltip.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001ac\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"BasicTooltipBoxAndroid", "", "positionProvider", "Landroidx/compose/ui/window/PopupPositionProvider;", "tooltip", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "state", "Landroidx/compose/foundation/BasicTooltipState;", "modifier", "Landroidx/compose/ui/Modifier;", "focusable", "", "enableUserInput", "content", "BasicTooltipBox", "(Landroidx/compose/ui/window/PopupPositionProvider;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/BasicTooltipState;Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BasicTooltip_androidKt {
    /* JADX INFO: renamed from: $r8$lambda$rvou8ArcPRK-Efc12tHAEZAfXs0, reason: not valid java name */
    public static /* synthetic */ Unit m357$r8$lambda$rvou8ArcPRKEfc12tHAEZAfXs0(PopupPositionProvider r0, Function2 r1, BasicTooltipState r2, Modifier r3, boolean r4, boolean r5, Function2 r6, int r7, int r8, Composer r9, int r10) {
        return BasicTooltipBoxAndroid$lambda$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    private static final Unit BasicTooltipBoxAndroid$lambda$0(PopupPositionProvider r11, Function2 r12, BasicTooltipState r13, Modifier r14, boolean r15, boolean r16, Function2 r17, int r18, int r19, Composer r20, int r21) {
        BasicTooltipBox(r11, r12, r13, r14, r15, r16, r17, r20, RecomposeScopeImplKt.updateChangedFlags(r18 | 1), r19);
        return Unit.INSTANCE;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility.")
    public static final /* synthetic */ void BasicTooltipBox(final PopupPositionProvider r19, final Function2 r20, final BasicTooltipState r21, Modifier r22, boolean r23, boolean r24, final Function2 r25, Composer r26, final int r27, final int r28) {
        Composer r1 = r26.startRestartGroup(-1368136524);
        ComposerKt.sourceInformation(r1, "C(BasicTooltipBoxAndroid)N(positionProvider,tooltip,state,modifier,focusable,enableUserInput,content)62@2703L247:BasicTooltip.android.kt#71ulvw");
        if ((r28 & 1) == 0) goto L5;
        int r2 = r27 | 6;
        PopupPositionProvider r9 = r19;
    L14:
        if ((r28 & 2) == 0) goto L16;
        r2 = r2 | 48;
        Function2 r10 = r20;
    L24:
        if ((r28 & 4) == 0) goto L26;
        r2 = r2 | 384;
        BasicTooltipState r11 = r21;
    L33:
        int r3 = r28 & 8;
        if (r3 == 0) goto L37;
        r2 = r2 | 3072;
    L43:
        final Modifier r4 = r22;
    L44:
        int r5 = r28 & 16;
        if (r5 == 0) goto L48;
        r2 = r2 | 24576;
    L54:
        boolean r6 = r23;
    L55:
        int r7 = r28 & 32;
        if (r7 == 0) goto L59;
        r2 = r2 | 196608;
    L67:
        if ((r28 & 64) == 0) goto L69;
        r2 = r2 | 1572864;
        Function2 r15 = r25;
    L77:
        if ((599187 & r2) == 599186) goto L79;
        boolean r13 = true;
    L81:
        if (r1.shouldExecute(r13, r2 & 1) == false) goto L98;
        if (r3 == 0) goto L84;
        Modifier r12 = (Modifier) Modifier.Companion;
    L85:
        if (r5 == 0) goto L87;
        boolean r14 = true;
    L88:
        if (r7 == 0) goto L90;
        boolean r16 = true;
    L92:
        if (ComposerKt.isTraceInProgress() == false) goto L94;
        ComposerKt.traceEventStart(-1368136524, r2, -1, "androidx.compose.foundation.BasicTooltipBoxAndroid (BasicTooltip.android.kt:61)");
    L94:
        Composer r17 = r1;
        BasicTooltipKt.BasicTooltipBox(r9, r10, r11, r12, r14, r16, r15, r17, r2 & 4194302, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L97;
        ComposerKt.traceEventEnd();
    L97:
        r4 = r12;
        final boolean r8 = r14;
        final boolean r18 = r16;
    L99:
        ScopeUpdateScope r110 = r17.endRestartGroup();
        if (r110 == null) goto L103;
        r110.updateScope(new BasicTooltip_androidKt$$ExternalSyntheticLambda0(r19, r20, r21, r4, r8, r18, r25, r27, r28));
        return;
    L103:
        return;
    L90:
        r16 = r24;
        goto L92
    L87:
        r14 = r6;
        goto L88
    L84:
        r12 = r4;
        goto L85
    L98:
        r17 = r1;
        r17.skipToGroupEnd();
        r8 = r6;
        r18 = r24;
        goto L99
    L79:
        r13 = false;
        goto L81
    L69:
        r15 = r25;
        if ((r27 & 1572864) != 0) goto L77;
        if (r1.changedInstance(r15) == false) goto L74;
        int r111 = 1048576;
    L75:
        r2 = r2 | r111;
        goto L77
    L74:
        r111 = 524288;
        goto L75
    L59:
        if ((196608 & r27) != 0) goto L67;
        if (r1.changed(r24) == false) goto L63;
        int r112 = 131072;
    L64:
        r2 = r2 | r112;
        goto L67
    L63:
        r112 = 65536;
        goto L64
    L48:
        if ((r27 & 24576) != 0) goto L54;
        r6 = r23;
        if (r1.changed(r6) == false) goto L52;
        int r29 = 16384;
    L53:
        r2 = r2 | r29;
        goto L55
    L52:
        r29 = 8192;
        goto L53
    L37:
        if ((r27 & 3072) != 0) goto L43;
        r4 = r22;
        if (r1.changed(r4) == false) goto L41;
        int r30 = 2048;
    L42:
        r2 = r2 | r30;
        goto L44
    L41:
        r30 = 1024;
        goto L42
    L26:
        r11 = r21;
        if ((r27 & 384) != 0) goto L33;
        if (r1.changed(r11) == false) goto L31;
        int r31 = 256;
    L32:
        r2 = r2 | r31;
        goto L33
    L31:
        r31 = 128;
        goto L32
    L16:
        r10 = r20;
        if ((r27 & 48) != 0) goto L24;
        if (r1.changedInstance(r10) == false) goto L21;
        int r32 = 32;
    L22:
        r2 = r2 | r32;
        goto L24
    L21:
        r32 = 16;
        goto L22
    L5:
        r9 = r19;
        if ((r27 & 6) == 0) goto L8;
        r2 = r27;
        goto L14
    L8:
        if (r1.changed(r9) == false) goto L10;
        int r33 = 4;
    L11:
        r2 = r33 | r27;
        goto L14
    L10:
        r33 = 2;
        goto L11
    }
}
