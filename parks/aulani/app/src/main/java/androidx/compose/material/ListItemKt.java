package androidx.compose.material;

import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.unit.Dp;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ListItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a\u0090\u0001\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0015\b\u0002\u0010\u0004\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u00062\u0015\b\u0002\u0010\u0007\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u00062\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u00062\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0002\u0010\r\u001a8\u0010\u000e\u001a\u00020\u00012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0003¢\u0006\u0002\u0010\u0013\u001a4\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a?\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u00062\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0013\u0010\u0004\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u0006H\u0002¢\u0006\u0002\u0010\u001d¨\u0006\u001e"}, d2 = {"ListItem", "", "modifier", "Landroidx/compose/ui/Modifier;", "icon", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "secondaryText", "singleLineSecondaryText", "", "overlineText", "trailing", "text", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "BaselinesOffsetColumn", "offsets", "", "Landroidx/compose/ui/unit/Dp;", "content", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "OffsetToBaselineOrCenter", "offset", "OffsetToBaselineOrCenter-Kz89ssw", "(FLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "applyTextStyle", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "contentAlpha", "", "(Landroidx/compose/ui/text/TextStyle;FLkotlin/jvm/functions/Function2;)Lkotlin/jvm/functions/Function2;", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ListItemKt {
    public static /* synthetic */ Unit $r8$lambda$Nf8QqhqD3dWZ_UfuljDuDR_evec(Modifier r0, Function2 r1, Function2 r2, boolean r3, Function2 r4, Function2 r5, Function2 r6, int r7, int r8, Composer r9, int r10) {
        return ListItem$lambda$2(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    /* JADX INFO: renamed from: $r8$lambda$Q06Y9WzCarh6AolmGt5AqSRF0-E, reason: not valid java name */
    public static /* synthetic */ Unit m2380$r8$lambda$Q06Y9WzCarh6AolmGt5AqSRF0E(SemanticsPropertyReceiver r0) {
        return ListItem$lambda$1$lambda$0(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$_hpFtEyNF3ECOg_prxqS8IZK-fQ, reason: not valid java name */
    public static /* synthetic */ Unit m2381$r8$lambda$_hpFtEyNF3ECOg_prxqS8IZKfQ(List r0, Modifier r1, Function2 r2, int r3, int r4, Composer r5, int r6) {
        return BaselinesOffsetColumn$lambda$4(r0, r1, r2, r3, r4, r5, r6);
    }

    /* JADX INFO: renamed from: $r8$lambda$nD-iVOeo-HjjPAiHq7N0QYqneQ4, reason: not valid java name */
    public static /* synthetic */ Unit m2382$r8$lambda$nDiVOeoHjjPAiHq7N0QYqneQ4(float r0, Modifier r1, Function2 r2, int r3, int r4, Composer r5, int r6) {
        return OffsetToBaselineOrCenter_Kz89ssw$lambda$6(r0, r1, r2, r3, r4, r5, r6);
    }

    private static final Unit BaselinesOffsetColumn$lambda$4(List r6, Modifier r7, Function2 r8, int r9, int r10, Composer r11, int r12) {
        BaselinesOffsetColumn(r6, r7, r8, r11, RecomposeScopeImplKt.updateChangedFlags(r9 | 1), r10);
        return Unit.INSTANCE;
    }

    private static final Unit ListItem$lambda$2(Modifier r11, Function2 r12, Function2 r13, boolean r14, Function2 r15, Function2 r16, Function2 r17, int r18, int r19, Composer r20, int r21) {
        ListItem(r11, r12, r13, r14, r15, r16, r17, r20, RecomposeScopeImplKt.updateChangedFlags(r18 | 1), r19);
        return Unit.INSTANCE;
    }

    private static final Unit OffsetToBaselineOrCenter_Kz89ssw$lambda$6(float r6, Modifier r7, Function2 r8, int r9, int r10, Composer r11, int r12) {
        m2383OffsetToBaselineOrCenterKz89ssw(r6, r7, r8, r11, RecomposeScopeImplKt.updateChangedFlags(r9 | 1), r10);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$BaselinesOffsetColumn(List r0, Modifier r1, Function2 r2, Composer r3, int r4, int r5) {
        BaselinesOffsetColumn(r0, r1, r2, r3, r4, r5);
    }

    /* JADX INFO: renamed from: access$OffsetToBaselineOrCenter-Kz89ssw, reason: not valid java name */
    public static final /* synthetic */ void m2384access$OffsetToBaselineOrCenterKz89ssw(float r0, Modifier r1, Function2 r2, Composer r3, int r4, int r5) {
        m2383OffsetToBaselineOrCenterKz89ssw(r0, r1, r2, r3, r4, r5);
    }

    public static final void ListItem(Modifier r19, Function2<? super Composer, ? super Integer, Unit> r20, Function2<? super Composer, ? super Integer, Unit> r21, boolean r22, Function2<? super Composer, ? super Integer, Unit> r23, Function2<? super Composer, ? super Integer, Unit> r24, final Function2<? super Composer, ? super Integer, Unit> r25, Composer r26, final int r27, final int r28) {
        Composer r14 = r26.startRestartGroup(1618131318);
        ComposerKt.sourceInformation(r14, "C(ListItem)N(modifier,icon,secondaryText,singleLineSecondaryText,overlineText,trailing,text)88@3495L10,90@3578L4,91@3668L6,92@3769L4,93@3862L4,95@3951L2:ListItem.kt#jmzs0o");
        int r1 = r28 & 1;
        if (r1 == 0) goto L6;
        int r3 = r27 | 6;
    L13:
        int r4 = r28 & 2;
        if (r4 == 0) goto L17;
        r3 = r3 | 48;
    L23:
        Function2<? super Composer, ? super Integer, Unit> r5 = r20;
    L24:
        int r6 = r28 & 4;
        if (r6 == 0) goto L28;
        r3 = r3 | 384;
    L34:
        Function2<? super Composer, ? super Integer, Unit> r9 = r21;
    L35:
        int r10 = r28 & 8;
        if (r10 == 0) goto L39;
        r3 = r3 | 3072;
    L46:
        int r12 = r28 & 16;
        if (r12 == 0) goto L50;
        r3 = r3 | 24576;
    L56:
        Function2<? super Composer, ? super Integer, Unit> r13 = r23;
    L57:
        int r15 = r28 & 32;
        if (r15 == 0) goto L61;
        r3 = r3 | 196608;
    L68:
        if ((r28 & 64) == 0) goto L71;
        r3 = r3 | 1572864;
    L78:
        if ((r3 & 599187) == 599186) goto L80;
        boolean r0 = true;
    L82:
        if (r14.shouldExecute(r0, r3 & 1) == false) goto L121;
        if (r1 == 0) goto L85;
        Modifier r2 = (Modifier) Modifier.Companion;
    L86:
        Function2<? super Composer, ? super Integer, Unit> r7 = null;
        if (r4 == 0) goto L89;
        Function2<? super Composer, ? super Integer, Unit> r11 = null;
    L90:
        if (r6 == 0) goto L92;
        Function2<? super Composer, ? super Integer, Unit> r8 = null;
    L93:
        if (r10 == 0) goto L95;
        boolean r16 = true;
    L96:
        if (r12 == 0) goto L98;
        Function2<? super Composer, ? super Integer, Unit> r17 = null;
    L99:
        if (r15 != 0) goto L103;
        r7 = r24;
    L103:
        if (ComposerKt.isTraceInProgress() == false) goto L105;
        ComposerKt.traceEventStart(1618131318, r3, -1, "androidx.compose.material.ListItem (ListItem.kt:87)");
    L105:
        Typography r18 = MaterialTheme.INSTANCE.getTypography(r14, 6);
        Function2<? super Composer, ? super Integer, Unit> r110 = applyTextStyle(r18.getSubtitle1(), ContentAlpha.INSTANCE.getHigh(r14, 6), r25);
        Intrinsics.checkNotNull(r110);
        Function2<? super Composer, ? super Integer, Unit> r111 = applyTextStyle(r18.getBody2(), ContentAlpha.INSTANCE.getMedium(r14, 6), r8);
        Function2<? super Composer, ? super Integer, Unit> r29 = applyTextStyle(r18.getOverline(), ContentAlpha.INSTANCE.getHigh(r14, 6), r17);
        Function2<? super Composer, ? super Integer, Unit> r112 = applyTextStyle(r18.getCaption(), ContentAlpha.INSTANCE.getHigh(r14, 6), r7);
        ComposerKt.sourceInformationMarkerStart(r14, 246062872, "CC(remember):ListItem.kt#9igjgp");
        Object r30 = r14.rememberedValue();
        if (r30 != Composer.Companion.getEmpty()) goto L108;
        r30 = new ListItemKt$$ExternalSyntheticLambda2();
        r14.updateRememberedValue(r30);
    L108:
        ComposerKt.sourceInformationMarkerEnd(r14);
        Modifier r113 = SemanticsModifierKt.semantics(r2, true, (Function1) r30);
        if (r111 != null) goto L112;
        if (r29 != null) goto L112;
        r14.startReplaceGroup(-961912553);
        ComposerKt.sourceInformation(r14, "98@4040L61");
        OneLine.INSTANCE.ListItem(r113, r11, r110, r112, r14, (r3 & 112) | 24576, 0);
        r14.endReplaceGroup();
    L118:
        if (ComposerKt.isTraceInProgress() == false) goto L120;
        ComposerKt.traceEventEnd();
    L120:
        final Function2<? super Composer, ? super Integer, Unit> r31 = r8;
        final boolean r32 = r16;
        final Function2<? super Composer, ? super Integer, Unit> r33 = r17;
        final Function2<? super Composer, ? super Integer, Unit> r34 = r11;
        final Function2<? super Composer, ? super Integer, Unit> r35 = r7;
        final Modifier r36 = r2;
    L122:
        ScopeUpdateScope r114 = r14.endRestartGroup();
        if (r114 == null) goto L126;
        r114.updateScope(new ListItemKt$$ExternalSyntheticLambda3(r36, r34, r31, r32, r33, r35, r25, r27, r28));
        return;
    L126:
        return;
    L112:
        if (r29 != null) goto L114;
        if (r16 == false) goto L114;
    L115:
        r14.startReplaceGroup(-961713285);
        ComposerKt.sourceInformation(r14, "102@4237L185");
        TwoLine.INSTANCE.ListItem(r113, r11, r110, r111, r29, r112, r14, (r3 & 112) | 1572864, 0);
        r14 = r14;
        r14.endReplaceGroup();
    L114:
        if (r111 == null) goto L115;
        r14.startReplaceGroup(-961499943);
        ComposerKt.sourceInformation(r14, "111@4454L185");
        ThreeLine.INSTANCE.ListItem(r113, r11, r110, r111, r29, r112, r14, (r3 & 112) | 1572864, 0);
        r14 = r14;
        r14.endReplaceGroup();
        goto L118
    L98:
        r17 = r13;
        goto L99
    L95:
        r16 = r22;
        goto L96
    L92:
        r8 = r9;
        goto L93
    L89:
        r11 = r5;
        goto L90
    L85:
        r2 = r19;
        goto L86
    L121:
        r14.skipToGroupEnd();
        r36 = r19;
        r32 = r22;
        r35 = r24;
        r34 = r5;
        r31 = r9;
        r33 = r13;
        goto L122
    L80:
        r0 = false;
        goto L82
    L71:
        if ((r27 & 1572864) != 0) goto L78;
        if (r14.changedInstance(r25) == false) goto L75;
        int r115 = 1048576;
    L76:
        r3 = r3 | r115;
        goto L78
    L75:
        r115 = 524288;
        goto L76
    L61:
        if ((r27 & 196608) != 0) goto L68;
        if (r14.changedInstance(r24) == false) goto L65;
        int r116 = 131072;
    L66:
        r3 = r3 | r116;
        goto L68
    L65:
        r116 = 65536;
        goto L66
    L50:
        if ((r27 & 24576) != 0) goto L56;
        r13 = r23;
        if (r14.changedInstance(r13) == false) goto L54;
        int r117 = 16384;
    L55:
        r3 = r3 | r117;
        goto L57
    L54:
        r117 = 8192;
        goto L55
    L39:
        if ((r27 & 3072) != 0) goto L46;
        if (r14.changed(r22) == false) goto L43;
        int r118 = 2048;
    L44:
        r3 = r3 | r118;
        goto L46
    L43:
        r118 = 1024;
        goto L44
    L28:
        if ((r27 & 384) != 0) goto L34;
        r9 = r21;
        if (r14.changedInstance(r9) == false) goto L32;
        int r119 = 256;
    L33:
        r3 = r3 | r119;
        goto L35
    L32:
        r119 = 128;
        goto L33
    L17:
        if ((r27 & 48) != 0) goto L23;
        r5 = r20;
        if (r14.changedInstance(r5) == false) goto L21;
        int r37 = 32;
    L22:
        r3 = r3 | r37;
        goto L24
    L21:
        r37 = 16;
        goto L22
    L6:
        if ((r27 & 6) == 0) goto L8;
        r3 = r27;
        goto L13
    L8:
        if (r14.changed(r19) == false) goto L10;
        int r38 = 4;
    L11:
        r3 = r38 | r27;
        goto L13
    L10:
        r38 = 2;
        goto L11
    }

    private static final Unit ListItem$lambda$1$lambda$0(SemanticsPropertyReceiver r0) {
        return Unit.INSTANCE;
    }

    private static final void BaselinesOffsetColumn(final List<Dp> r8, Modifier r9, final Function2<? super Composer, ? super Integer, Unit> r10, Composer r11, final int r12, final int r13) {
        Composer r14 = r11.startRestartGroup(872528548);
        ComposerKt.sourceInformation(r14, "C(BaselinesOffsetColumn)N(offsets,modifier,content)365@13317L1092,365@13291L1118:ListItem.kt#jmzs0o");
        if ((r13 & 1) == 0) goto L6;
        int r1 = r12 | 6;
    L13:
        int r2 = r13 & 2;
        if (r2 == 0) goto L17;
        r1 = r1 | 48;
    L24:
        if ((r13 & 4) == 0) goto L27;
        r1 = r1 | 384;
    L34:
        if ((r1 & 147) == 146) goto L36;
        boolean r3 = true;
    L38:
        if (r14.shouldExecute(r3, r1 & 1) == false) goto L64;
        if (r2 == 0) goto L42;
        r9 = (Modifier) Modifier.Companion;
    L42:
        if (ComposerKt.isTraceInProgress() == false) goto L44;
        ComposerKt.traceEventStart(872528548, r1, -1, "androidx.compose.material.BaselinesOffsetColumn (ListItem.kt:364)");
    L44:
        ComposerKt.sourceInformationMarkerStart(r14, 981318632, "CC(remember):ListItem.kt#9igjgp");
        boolean r0 = r14.changedInstance(r8);
        ListItemKt$BaselinesOffsetColumn$1$1 r4 = r14.rememberedValue();
        if (r0 == false) goto L47;
    L48:
        r4 = new ListItemKt$BaselinesOffsetColumn$1$1(r8);
        r14.updateRememberedValue(r4);
    L49:
        MeasurePolicy r5 = (MeasurePolicy) r4;
        ComposerKt.sourceInformationMarkerEnd(r14);
        int r6 = ((r1 >> 6) & 14) | (r1 & 112);
        ComposerKt.sourceInformationMarkerStart(r14, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r7 = ComposablesKt.getCurrentCompositeKeyHash(r14, 0);
        CompositionLocalMap r15 = r14.getCurrentCompositionLocalMap();
        Modifier r16 = ComposedModifierKt.materializeModifier(r14, r9);
        Function0 r17 = ComposeUiNode.Companion.getConstructor();
        int r18 = ((r6 << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart(r14, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r14.getApplier() instanceof Applier) == true) goto L52;
        ComposablesKt.invalidApplier();
    L52:
        r14.startReusableNode();
        if (r14.getInserting() == false) goto L55;
        r14.createNode(r17);
    L56:
        Composer r19 = Updater.constructor-impl(r14);
        Updater.set-impl(r19, r5, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r19, r15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r20 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r19.getInserting() == false) goto L59;
    L60:
        r19.updateRememberedValue(Integer.valueOf(r7));
        r19.apply(Integer.valueOf(r7), r20);
    L61:
        Updater.set-impl(r19, r16, ComposeUiNode.Companion.getSetModifier());
        r10.invoke(r14, Integer.valueOf((r18 >> 6) & 14));
        r14.endNode();
        ComposerKt.sourceInformationMarkerEnd(r14);
        ComposerKt.sourceInformationMarkerEnd(r14);
        if (ComposerKt.isTraceInProgress() == false) goto L65;
        ComposerKt.traceEventEnd();
    L65:
        final Modifier r21 = r9;
        ScopeUpdateScope r22 = r14.endRestartGroup();
        if (r22 == null) goto L69;
        r22.updateScope(new ListItemKt$$ExternalSyntheticLambda0(r8, r21, r10, r12, r13));
        return;
    L69:
        return;
    L59:
        if (Intrinsics.areEqual(r19.rememberedValue(), Integer.valueOf(r7)) == true) goto L61;
    L55:
        r14.useNode();
        goto L56
    L47:
        if (r4 != Composer.Companion.getEmpty()) goto L49;
    L64:
        r14.skipToGroupEnd();
        goto L65
    L36:
        r3 = false;
        goto L38
    L27:
        if ((r12 & 384) != 0) goto L34;
        if (r14.changedInstance(r10) == false) goto L31;
        int r23 = 256;
    L32:
        r1 = r1 | r23;
        goto L34
    L31:
        r23 = 128;
        goto L32
    L17:
        if ((r12 & 48) != 0) goto L24;
        if (r14.changed(r9) == false) goto L21;
        int r24 = 32;
    L22:
        r1 = r1 | r24;
        goto L24
    L21:
        r24 = 16;
        goto L22
    L6:
        if ((r12 & 6) == 0) goto L8;
        r1 = r12;
        goto L13
    L8:
        if (r14.changedInstance(r8) == false) goto L10;
        int r25 = 4;
    L11:
        r1 = r25 | r12;
        goto L13
    L10:
        r25 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: OffsetToBaselineOrCenter-Kz89ssw, reason: not valid java name */
    private static final void m2383OffsetToBaselineOrCenterKz89ssw(final float r8, Modifier r9, final Function2<? super Composer, ? super Integer, Unit> r10, Composer r11, final int r12, final int r13) {
        Composer r14 = r11.startRestartGroup(953221030);
        ComposerKt.sourceInformation(r14, "C(OffsetToBaselineOrCenter)N(offset:c#ui.unit.Dp,modifier,content)404@14961L830,404@14935L856:ListItem.kt#jmzs0o");
        if ((r13 & 1) == 0) goto L6;
        int r1 = r12 | 6;
    L13:
        int r3 = r13 & 2;
        if (r3 == 0) goto L17;
        r1 = r1 | 48;
    L24:
        if ((r13 & 4) == 0) goto L27;
        r1 = r1 | 384;
    L33:
        boolean r7 = true;
        if ((r1 & 147) == 146) goto L36;
        boolean r4 = true;
    L38:
        if (r14.shouldExecute(r4, r1 & 1) == false) goto L68;
        if (r3 == 0) goto L42;
        r9 = (Modifier) Modifier.Companion;
    L42:
        if (ComposerKt.isTraceInProgress() == false) goto L44;
        ComposerKt.traceEventStart(953221030, r1, -1, "androidx.compose.material.OffsetToBaselineOrCenter (ListItem.kt:403)");
    L44:
        ComposerKt.sourceInformationMarkerStart(r14, 1217382116, "CC(remember):ListItem.kt#9igjgp");
        if ((r1 & 14) == 4) goto L48;
        r7 = false;
    L48:
        ListItemKt$OffsetToBaselineOrCenter$1$1 r0 = r14.rememberedValue();
        if (r7 == false) goto L51;
    L52:
        r0 = new ListItemKt$OffsetToBaselineOrCenter$1$1(r8);
        r14.updateRememberedValue(r0);
    L53:
        MeasurePolicy r2 = (MeasurePolicy) r0;
        ComposerKt.sourceInformationMarkerEnd(r14);
        int r5 = (r1 & 112) | ((r1 >> 6) & 14);
        ComposerKt.sourceInformationMarkerStart(r14, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r6 = ComposablesKt.getCurrentCompositeKeyHash(r14, 0);
        CompositionLocalMap r15 = r14.getCurrentCompositionLocalMap();
        Modifier r16 = ComposedModifierKt.materializeModifier(r14, r9);
        Function0 r17 = ComposeUiNode.Companion.getConstructor();
        int r18 = ((r5 << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart(r14, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r14.getApplier() instanceof Applier) == true) goto L56;
        ComposablesKt.invalidApplier();
    L56:
        r14.startReusableNode();
        if (r14.getInserting() == false) goto L59;
        r14.createNode(r17);
    L60:
        Composer r19 = Updater.constructor-impl(r14);
        Updater.set-impl(r19, r2, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r19, r15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r20 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r19.getInserting() == false) goto L63;
    L64:
        r19.updateRememberedValue(Integer.valueOf(r6));
        r19.apply(Integer.valueOf(r6), r20);
    L65:
        Updater.set-impl(r19, r16, ComposeUiNode.Companion.getSetModifier());
        r10.invoke(r14, Integer.valueOf((r18 >> 6) & 14));
        r14.endNode();
        ComposerKt.sourceInformationMarkerEnd(r14);
        ComposerKt.sourceInformationMarkerEnd(r14);
        if (ComposerKt.isTraceInProgress() == false) goto L69;
        ComposerKt.traceEventEnd();
    L69:
        final Modifier r21 = r9;
        ScopeUpdateScope r22 = r14.endRestartGroup();
        if (r22 == null) goto L73;
        r22.updateScope(new ListItemKt$$ExternalSyntheticLambda1(r8, r21, r10, r12, r13));
        return;
    L73:
        return;
    L63:
        if (Intrinsics.areEqual(r19.rememberedValue(), Integer.valueOf(r6)) == true) goto L65;
    L59:
        r14.useNode();
        goto L60
    L51:
        if (r0 != Composer.Companion.getEmpty()) goto L53;
    L68:
        r14.skipToGroupEnd();
        goto L69
    L36:
        r4 = false;
        goto L38
    L27:
        if ((r12 & 384) != 0) goto L33;
        if (r14.changedInstance(r10) == false) goto L31;
        int r23 = 256;
    L32:
        r1 = r1 | r23;
        goto L33
    L31:
        r23 = 128;
        goto L32
    L17:
        if ((r12 & 48) != 0) goto L24;
        if (r14.changed(r9) == false) goto L21;
        int r24 = 32;
    L22:
        r1 = r1 | r24;
        goto L24
    L21:
        r24 = 16;
        goto L22
    L6:
        if ((r12 & 6) == 0) goto L8;
        r1 = r12;
        goto L13
    L8:
        if (r14.changed(r8) == false) goto L10;
        int r25 = 4;
    L11:
        r1 = r25 | r12;
        goto L13
    L10:
        r25 = 2;
        goto L11
    }

    private static final Function2<Composer, Integer, Unit> applyTextStyle(final TextStyle r4, final float r5, final Function2<? super Composer, ? super Integer, Unit> r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        final LineHeightStyle r1 = new LineHeightStyle(LineHeightStyle.Alignment.Companion.getProportional-PIaL0Z0(), LineHeightStyle.Trim.Companion.getBoth-EVpEnUU(), null);
        return ComposableLambdaKt.composableLambdaInstance(-1000595778, true, new AnonymousClass1(r5, r4, r1, r6));
    }
}
