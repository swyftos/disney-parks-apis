package androidx.compose.foundation.text;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextOverflow;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ClickableText.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001as\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"ClickableText", "", "text", "Landroidx/compose/ui/text/AnnotatedString;", "modifier", "Landroidx/compose/ui/Modifier;", "style", "Landroidx/compose/ui/text/TextStyle;", "softWrap", "", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "maxLines", "", "onTextLayout", "Lkotlin/Function1;", "Landroidx/compose/ui/text/TextLayoutResult;", "onClick", "ClickableText-4YKlhWE", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;ZIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ClickableTextKt {
    public static /* synthetic */ Unit $r8$lambda$BWZocHXHGA2pbToHeN2MUVOyCLI(TextLayoutResult r0) {
        return ClickableText_4YKlhWE$lambda$1$lambda$0(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$SriuDy2kWECUhvl5xtHIv-Qnkrk, reason: not valid java name */
    public static /* synthetic */ Unit m1500$r8$lambda$SriuDy2kWECUhvl5xtHIvQnkrk(MutableState r0, Function1 r1, TextLayoutResult r2) {
        return ClickableText_4YKlhWE$lambda$5$lambda$4(r0, r1, r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$cr-drR4VRyj08LaxpZA27G5JC0g, reason: not valid java name */
    public static /* synthetic */ Unit m1501$r8$lambda$crdrR4VRyj08LaxpZA27G5JC0g(AnnotatedString r0, Modifier r1, TextStyle r2, boolean r3, int r4, int r5, Function1 r6, Function1 r7, int r8, int r9, Composer r10, int r11) {
        return ClickableText_4YKlhWE$lambda$6(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    private static final Unit ClickableText_4YKlhWE$lambda$6(AnnotatedString r12, Modifier r13, TextStyle r14, boolean r15, int r16, int r17, Function1 r18, Function1 r19, int r20, int r21, Composer r22, int r23) {
        m1502ClickableText4YKlhWE(r12, r13, r14, r15, r16, r17, r18, r19, r22, RecomposeScopeImplKt.updateChangedFlags(r20 | 1), r21);
        return Unit.INSTANCE;
    }

    private static final Unit ClickableText_4YKlhWE$lambda$1$lambda$0(TextLayoutResult r0) {
        return Unit.INSTANCE;
    }

    @Deprecated(message = "Use Text or BasicText and pass an AnnotatedString that contains a LinkAnnotation. Check LinkAnnotation's documentation for more details and samples.")
    /* JADX INFO: renamed from: ClickableText-4YKlhWE, reason: not valid java name */
    public static final void m1502ClickableText4YKlhWE(final AnnotatedString r27, Modifier r28, TextStyle r29, boolean r30, int r31, int r32, Function1<? super TextLayoutResult, Unit> r33, final Function1<? super Integer, Unit> r34, Composer r35, final int r36, final int r37) {
        Composer r1 = r35.startRestartGroup(-246609449);
        ComposerKt.sourceInformation(r1, "C(ClickableText)N(text,modifier,style,softWrap,overflow:c#ui.text.style.TextOverflow,maxLines,onTextLayout,onClick)77@3766L2,80@3825L52,82@3942L208,97@4371L76,90@4156L298:ClickableText.kt#423gt5");
        if ((r37 & 1) == 0) goto L5;
        int r2 = r36 | 6;
        AnnotatedString r11 = r27;
    L13:
        int r4 = r37 & 2;
        if (r4 == 0) goto L17;
        r2 = r2 | 48;
    L23:
        Modifier r5 = r28;
    L24:
        int r6 = r37 & 4;
        if (r6 == 0) goto L28;
        r2 = r2 | 384;
    L34:
        TextStyle r7 = r29;
    L35:
        int r12 = r37 & 8;
        if (r12 == 0) goto L39;
        r2 = r2 | 3072;
    L46:
        int r14 = r37 & 16;
        if (r14 == 0) goto L50;
        r2 = r2 | 24576;
    L56:
        int r15 = r31;
    L57:
        int r16 = r37 & 32;
        if (r16 == 0) goto L61;
        r2 = r2 | 196608;
    L67:
        int r17 = r37 & 64;
        if (r17 == 0) goto L71;
        r2 = r2 | 1572864;
    L78:
        if ((r37 & 128) == 0) goto L81;
        r2 = r2 | 12582912;
    L87:
        boolean r20 = false;
        if ((r2 & 4793491) == 4793490) goto L90;
        boolean r0 = true;
    L92:
        if (r1.shouldExecute(r0, r2 & 1) == false) goto L141;
        if (r4 == 0) goto L95;
        r5 = (Modifier) Modifier.Companion;
    L95:
        if (r6 == 0) goto L97;
        TextStyle r13 = TextStyle.Companion.getDefault();
    L99:
        if (r12 == 0) goto L101;
        boolean r18 = true;
    L102:
        if (r14 == 0) goto L104;
        r15 = TextOverflow.Companion.getClip-gIe3tQ8();
    L104:
        if (r16 == 0) goto L106;
        int r19 = Integer.MAX_VALUE;
        int r3 = r17;
    L108:
        if (r3 == 0) goto L113;
        ComposerKt.sourceInformationMarkerStart(r1, -768463911, "CC(remember):ClickableText.kt#9igjgp");
        Object r8 = r1.rememberedValue();
        if (r8 != Composer.Companion.getEmpty()) goto L112;
        r8 = new ClickableTextKt$$ExternalSyntheticLambda0();
        r1.updateRememberedValue(r8);
    L112:
        final Function1<? super TextLayoutResult, Unit> r9 = (Function1) r8;
        ComposerKt.sourceInformationMarkerEnd(r1);
    L115:
        if (ComposerKt.isTraceInProgress() == false) goto L117;
        ComposerKt.traceEventStart(-246609449, r2, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
    L117:
        ComposerKt.sourceInformationMarkerStart(r1, -768461973, "CC(remember):ClickableText.kt#9igjgp");
        Object r10 = r1.rememberedValue();
        if (r10 != Composer.Companion.getEmpty()) goto L120;
        r10 = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        r1.updateRememberedValue(r10);
    L120:
        final MutableState r21 = (MutableState) r10;
        ComposerKt.sourceInformationMarkerEnd(r1);
        Modifier r22 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r1, -768458073, "CC(remember):ClickableText.kt#9igjgp");
        if ((29360128 & r2) != 8388608) goto L123;
        boolean r23 = true;
    L124:
        ClickableTextKt$ClickableText$pressIndicator$1$1 r110 = r1.rememberedValue();
        if (r23 == false) goto L127;
    L128:
        r110 = new ClickableTextKt$ClickableText$pressIndicator$1$1(r21, r34);
        r1.updateRememberedValue(r110);
    L129:
        ComposerKt.sourceInformationMarkerEnd(r1);
        Modifier r111 = r5.then(SuspendingPointerInputFilterKt.pointerInput(r22, r34, (PointerInputEventHandler) r110));
        ComposerKt.sourceInformationMarkerStart(r1, -768444477, "CC(remember):ClickableText.kt#9igjgp");
        if ((r2 & 3670016) != 1048576) goto L132;
        r20 = true;
    L132:
        Object r24 = r1.rememberedValue();
        if (r20 == false) goto L135;
    L136:
        r24 = new ClickableTextKt$$ExternalSyntheticLambda1(r21, r9);
        r1.updateRememberedValue(r24);
    L137:
        ComposerKt.sourceInformationMarkerEnd(r1);
        Composer r25 = r1;
        BasicTextKt.m1491BasicTextCL7eQgs(r11, r111, r13, (Function1) r24, r15, r18, r19, 0, null, null, null, r25, ((58254 & r2) | (458752 & (r2 << 6))) | ((r2 << 3) & 3670016), 0, 1920);
        if (ComposerKt.isTraceInProgress() == false) goto L140;
        ComposerKt.traceEventEnd();
    L140:
        final Function1<? super TextLayoutResult, Unit> r26 = r9;
        final TextStyle r38 = r13;
        final boolean r39 = r18;
        final int r40 = r19;
    L142:
        final Modifier r41 = r5;
        final int r42 = r15;
        ScopeUpdateScope r112 = r25.endRestartGroup();
        if (r112 == null) goto L146;
        r112.updateScope(new ClickableTextKt$$ExternalSyntheticLambda2(r27, r41, r38, r39, r42, r40, r26, r34, r36, r37));
        return;
    L146:
        return;
    L135:
        if (r24 != Composer.Companion.getEmpty()) goto L137;
    L127:
        if (r110 != Composer.Companion.getEmpty()) goto L129;
    L123:
        r23 = false;
        goto L124
    L113:
        r9 = r33;
        goto L115
    L106:
        r3 = r17;
        r19 = r32;
        goto L108
    L101:
        r18 = r30;
        goto L102
    L97:
        r13 = r7;
        goto L99
    L141:
        r25 = r1;
        r25.skipToGroupEnd();
        r39 = r30;
        r40 = r32;
        r38 = r7;
        r26 = r33;
        goto L142
    L90:
        r0 = false;
        goto L92
    L81:
        if ((r36 & 12582912) != 0) goto L87;
        if (r1.changedInstance(r34) == false) goto L85;
        int r210 = 8388608;
    L86:
        r2 = r2 | r210;
        goto L87
    L85:
        r210 = 4194304;
        goto L86
    L71:
        if ((r36 & 1572864) != 0) goto L78;
        if (r1.changedInstance(r33) == false) goto L75;
        int r211 = 1048576;
    L76:
        r2 = r2 | r211;
        goto L78
    L75:
        r211 = 524288;
        goto L76
    L61:
        if ((r36 & 196608) != 0) goto L67;
        if (r1.changed(r32) == false) goto L65;
        int r113 = 131072;
    L66:
        r2 = r2 | r113;
        goto L67
    L65:
        r113 = 65536;
        goto L66
    L50:
        if ((r36 & 24576) != 0) goto L56;
        r15 = r31;
        if (r1.changed(r15) == false) goto L54;
        int r114 = 16384;
    L55:
        r2 = r2 | r114;
        goto L57
    L54:
        r114 = 8192;
        goto L55
    L39:
        if ((r36 & 3072) != 0) goto L46;
        if (r1.changed(r30) == false) goto L43;
        int r115 = 2048;
    L44:
        r2 = r2 | r115;
        goto L46
    L43:
        r115 = 1024;
        goto L44
    L28:
        if ((r36 & 384) != 0) goto L34;
        r7 = r29;
        if (r1.changed(r7) == false) goto L32;
        int r116 = 256;
    L33:
        r2 = r2 | r116;
        goto L35
    L32:
        r116 = 128;
        goto L33
    L17:
        if ((r36 & 48) != 0) goto L23;
        r5 = r28;
        if (r1.changed(r5) == false) goto L21;
        int r43 = 32;
    L22:
        r2 = r2 | r43;
        goto L24
    L21:
        r43 = 16;
        goto L22
    L5:
        r11 = r27;
        if ((r36 & 6) == 0) goto L8;
        r2 = r36;
        goto L13
    L8:
        if (r1.changed(r11) == false) goto L10;
        int r44 = 4;
    L11:
        r2 = r44 | r36;
        goto L13
    L10:
        r44 = 2;
        goto L11
    }

    private static final Unit ClickableText_4YKlhWE$lambda$5$lambda$4(MutableState r0, Function1 r1, TextLayoutResult r2) {
        r0.setValue(r2);
        r1.invoke(r2);
        return Unit.INSTANCE;
    }
}
