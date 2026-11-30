package androidx.compose.material;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ListItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J~\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\u0013\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0019¢\u0006\u0002\b\u001a2\u0011\u0010\u001b\u001a\r\u0012\u0004\u0012\u00020\u00150\u0019¢\u0006\u0002\b\u001a2\u0013\u0010\u001c\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0019¢\u0006\u0002\b\u001a2\u0013\u0010\u001d\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0019¢\u0006\u0002\b\u001a2\u0013\u0010\u001e\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0019¢\u0006\u0002\b\u001aH\u0007¢\u0006\u0002\u0010\u001fR\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u000e\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u000f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0010\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0011\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0012\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0013\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006 "}, d2 = {"Landroidx/compose/material/TwoLine;", "", "<init>", "()V", "MinHeight", "Landroidx/compose/ui/unit/Dp;", "F", "MinHeightWithIcon", "IconMinPaddedWidth", "IconLeftPadding", "IconVerticalPadding", "ContentLeftPadding", "ContentRightPadding", "OverlineBaselineOffset", "OverlineToPrimaryBaselineOffset", "PrimaryBaselineOffsetNoIcon", "PrimaryBaselineOffsetWithIcon", "PrimaryToSecondaryBaselineOffsetNoIcon", "PrimaryToSecondaryBaselineOffsetWithIcon", "TrailingRightPadding", "ListItem", "", "modifier", "Landroidx/compose/ui/Modifier;", "icon", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "text", "secondaryText", "overlineText", "trailing", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class TwoLine {
    private static final float ContentLeftPadding = 0.0f;
    private static final float ContentRightPadding = 0.0f;
    public static final TwoLine INSTANCE = null;
    private static final float IconLeftPadding = 0.0f;
    private static final float IconMinPaddedWidth = 0.0f;
    private static final float IconVerticalPadding = 0.0f;
    private static final float MinHeight = 0.0f;
    private static final float MinHeightWithIcon = 0.0f;
    private static final float OverlineBaselineOffset = 0.0f;
    private static final float OverlineToPrimaryBaselineOffset = 0.0f;
    private static final float PrimaryBaselineOffsetNoIcon = 0.0f;
    private static final float PrimaryBaselineOffsetWithIcon = 0.0f;
    private static final float PrimaryToSecondaryBaselineOffsetNoIcon = 0.0f;
    private static final float PrimaryToSecondaryBaselineOffsetWithIcon = 0.0f;
    private static final float TrailingRightPadding = 0.0f;

    public static /* synthetic */ Unit $r8$lambda$jE3_zTgleJUGthh9iaRGsuZolss(TwoLine r0, Modifier r1, Function2 r2, Function2 r3, Function2 r4, Function2 r5, Function2 r6, int r7, int r8, Composer r9, int r10) {
        return ListItem$lambda$2(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    private static final Unit ListItem$lambda$2(TwoLine r11, Modifier r12, Function2 r13, Function2 r14, Function2 r15, Function2 r16, Function2 r17, int r18, int r19, Composer r20, int r21) {
        r11.ListItem(r12, r13, r14, r15, r16, r17, r20, RecomposeScopeImplKt.updateChangedFlags(r18 | 1), r19);
        return Unit.INSTANCE;
    }

    private TwoLine() {
    }

    public static final /* synthetic */ float access$getTrailingRightPadding$p() {
        return TrailingRightPadding;
    }

    public final void ListItem(Modifier r39, final Function2<? super Composer, ? super Integer, Unit> r40, final Function2<? super Composer, ? super Integer, Unit> r41, final Function2<? super Composer, ? super Integer, Unit> r42, final Function2<? super Composer, ? super Integer, Unit> r43, final Function2<? super Composer, ? super Integer, Unit> r44, Composer r45, final int r46, final int r47) {
        Composer r12 = r45.startRestartGroup(598947838);
        ComposerKt.sourceInformation(r12, "C(ListItem)N(modifier,icon,text,secondaryText,overlineText,trailing)216@7900L2500:ListItem.kt#jmzs0o");
        int r1 = r47 & 1;
        if (r1 == 0) goto L6;
        int r10 = r46 | 6;
        Modifier r9 = r39;
    L14:
        if ((r47 & 2) == 0) goto L17;
        r10 = r10 | 48;
    L24:
        if ((r47 & 4) == 0) goto L27;
        r10 = r10 | 384;
    L34:
        if ((r47 & 8) == 0) goto L37;
        r10 = r10 | 3072;
    L44:
        if ((r47 & 16) == 0) goto L47;
        r10 = r10 | 24576;
    L54:
        if ((r47 & 32) == 0) goto L57;
        r10 = r10 | 196608;
    L64:
        if ((r47 & 64) == 0) goto L66;
        r10 = r10 | 1572864;
        TwoLine r15 = this;
    L74:
        if ((599187 & r10) == 599186) goto L76;
        boolean r11 = true;
    L78:
        if (r12.shouldExecute(r11, r10 & 1) == false) goto L139;
        if (r1 == 0) goto L81;
        Modifier r2 = (Modifier) Modifier.Companion;
    L83:
        if (ComposerKt.isTraceInProgress() == false) goto L85;
        ComposerKt.traceEventStart(598947838, r10, -1, "androidx.compose.material.TwoLine.ListItem (ListItem.kt:214)");
    L85:
        if (r40 != null) goto L87;
        float r0 = MinHeight;
    L88:
        Modifier r13 = SizeKt.m1071heightInVpY3zN4$default(r2, r0, 0.0f, 2, null);
        ComposerKt.sourceInformationMarkerStart(r12, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
        MeasurePolicy r14 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), r12, 0);
        ComposerKt.sourceInformationMarkerStart(r12, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r16 = ComposablesKt.getCurrentCompositeKeyHash(r12, 0);
        CompositionLocalMap r17 = r12.getCurrentCompositionLocalMap();
        Modifier r18 = ComposedModifierKt.materializeModifier(r12, r13);
        Function0 r19 = ComposeUiNode.Companion.getConstructor();
        final float r110 = r0;
        Modifier r24 = r2;
        ComposerKt.sourceInformationMarkerStart(r12, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r12.getApplier() instanceof Applier) == true) goto L91;
        ComposablesKt.invalidApplier();
    L91:
        r12.startReusableNode();
        if (r12.getInserting() == false) goto L94;
        r12.createNode(r19);
    L95:
        Composer r3 = Updater.constructor-impl(r12);
        Updater.set-impl(r3, r14, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r3, r17, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r111 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r3.getInserting() == false) goto L98;
    L99:
        r3.updateRememberedValue(Integer.valueOf(r16));
        r3.apply(Integer.valueOf(r16), r111);
    L100:
        Updater.set-impl(r3, r18, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r12, -407735110, "C101@5232L9:Row.kt#2w3rfo");
        RowScopeInstance r25 = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r12, 1806926493, "C:ListItem.kt#jmzs0o");
        Modifier r4 = PaddingKt.m1028paddingqDBjuR0$default(RowScope.weight$default(r25, Modifier.Companion, 1.0f, false, 2, null), ContentLeftPadding, 0.0f, ContentRightPadding, 0.0f, 10, null);
        if (r40 == null) goto L115;
        r12.startReplaceGroup(1807018686);
        ComposerKt.sourceInformation(r12, "221@8123L546");
        Modifier r112 = Modifier.Companion;
        float r26 = IconLeftPadding;
        Modifier r27 = SizeKt.m1087sizeInqDBjuR0$default(r112, Dp.constructor-impl(r26 + IconMinPaddedWidth), r110, 0.0f, 0.0f, 12, null);
        float r28 = IconVerticalPadding;
        Modifier r20 = PaddingKt.m1028paddingqDBjuR0$default(r27, r26, r28, 0.0f, r28, 4, null);
        Alignment r113 = Alignment.Companion.getTopStart();
        ComposerKt.sourceInformationMarkerStart(r12, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r114 = BoxKt.maybeCachedBoxMeasurePolicy(r113, false);
        ComposerKt.sourceInformationMarkerStart(r12, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r5 = ComposablesKt.getCurrentCompositeKeyHash(r12, 0);
        CompositionLocalMap r115 = r12.getCurrentCompositionLocalMap();
        Modifier r21 = ComposedModifierKt.materializeModifier(r12, r20);
        Function0 r116 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r12, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r12.getApplier() instanceof Applier) == true) goto L105;
        ComposablesKt.invalidApplier();
    L105:
        r12.startReusableNode();
        if (r12.getInserting() == false) goto L108;
        r12.createNode(r116);
    L109:
        Composer r6 = Updater.constructor-impl(r12);
        Updater.set-impl(r6, r114, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r6, r115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r6.getInserting() == false) goto L112;
    L113:
        r6.updateRememberedValue(Integer.valueOf(r5));
        r6.apply(Integer.valueOf(r5), r7);
    L114:
        Updater.set-impl(r6, r21, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r12, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r8 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r12, -952520358, "C233@8645L6:ListItem.kt#jmzs0o");
        r40.invoke(r12, Integer.valueOf((r10 >> 3) & 14));
        ComposerKt.sourceInformationMarkerEnd(r12);
        ComposerKt.sourceInformationMarkerEnd(r12);
        r12.endNode();
        ComposerKt.sourceInformationMarkerEnd(r12);
        ComposerKt.sourceInformationMarkerEnd(r12);
        ComposerKt.sourceInformationMarkerEnd(r12);
        r12.endReplaceGroup();
    L117:
        if (r43 == null) goto L119;
        r12.startReplaceGroup(1807622349);
        ComposerKt.sourceInformation(r12, "241@8903L81,238@8741L243");
        boolean r22 = true;
        ListItemKt.access$BaselinesOffsetColumn(CollectionsKt.listOf(new Dp[]{Dp.box-impl(OverlineBaselineOffset), Dp.box-impl(OverlineToPrimaryBaselineOffset)}), r4, ComposableLambdaKt.rememberComposableLambda(979717374, true, new TwoLine$ListItem$1$2(r43, r41), r12, 54), r12, 390, 0);
        r12.endReplaceGroup();
    L128:
        if (r44 == null) goto L134;
        r12.startReplaceGroup(1808643799);
        ComposerKt.sourceInformation(r12, "272@10000L376,266@9759L617");
        if (r40 == null) goto L132;
        float r23 = PrimaryBaselineOffsetWithIcon;
    L133:
        ListItemKt.m2384access$OffsetToBaselineOrCenterKz89ssw(r23, null, ComposableLambdaKt.rememberComposableLambda(-1476831345, r22, new TwoLine$ListItem$1$4(r110, r44), r12, 54), r12, 384, 2);
        r12.endReplaceGroup();
    L135:
        ComposerKt.sourceInformationMarkerEnd(r12);
        ComposerKt.sourceInformationMarkerEnd(r12);
        r12.endNode();
        ComposerKt.sourceInformationMarkerEnd(r12);
        ComposerKt.sourceInformationMarkerEnd(r12);
        ComposerKt.sourceInformationMarkerEnd(r12);
        if (ComposerKt.isTraceInProgress() == false) goto L138;
        ComposerKt.traceEventEnd();
    L138:
        final Modifier r29 = r24;
    L140:
        ScopeUpdateScope r117 = r12.endRestartGroup();
        if (r117 == null) goto L144;
        final TwoLine r30 = r15;
        r117.updateScope(new TwoLine$$ExternalSyntheticLambda0(r30, r29, r40, r41, r42, r43, r44, r46, r47));
        return;
    L144:
        return;
    L132:
        r23 = PrimaryBaselineOffsetNoIcon;
        goto L133
    L134:
        r12.startReplaceGroup(1809267488);
        r12.endReplaceGroup();
        goto L135
    L119:
        r22 = true;
        r12.startReplaceGroup(1807914338);
        ComposerKt.sourceInformation(r12, "260@9608L84,246@9022L670");
        Dp[] r31 = new Dp[2];
        if (r40 == null) goto L122;
        float r118 = PrimaryBaselineOffsetWithIcon;
    L123:
        r31[0] = Dp.box-impl(r118);
        if (r40 == null) goto L126;
        float r119 = PrimaryToSecondaryBaselineOffsetWithIcon;
    L127:
        r31[1] = Dp.box-impl(r119);
        ListItemKt.access$BaselinesOffsetColumn(CollectionsKt.listOf(r31), r4, ComposableLambdaKt.rememberComposableLambda(-1888627961, true, new TwoLine$ListItem$1$3(r41, r42), r12, 54), r12, 384, 0);
        r12.endReplaceGroup();
        goto L128
    L126:
        r119 = PrimaryToSecondaryBaselineOffsetNoIcon;
        goto L127
    L122:
        r118 = PrimaryBaselineOffsetNoIcon;
        goto L123
    L112:
        if (Intrinsics.areEqual(r6.rememberedValue(), Integer.valueOf(r5)) == true) goto L114;
    L108:
        r12.useNode();
        goto L109
    L115:
        r12.startReplaceGroup(1807574144);
        r12.endReplaceGroup();
        goto L117
    L98:
        if (Intrinsics.areEqual(r3.rememberedValue(), Integer.valueOf(r16)) == true) goto L100;
    L94:
        r12.useNode();
        goto L95
    L87:
        r0 = MinHeightWithIcon;
        goto L88
    L81:
        r2 = r9;
        goto L83
    L139:
        r12.skipToGroupEnd();
        r29 = r9;
        goto L140
    L76:
        r11 = false;
        goto L78
    L66:
        r15 = this;
        if ((r46 & 1572864) != 0) goto L74;
        if (r12.changed(r15) == false) goto L71;
        int r120 = 1048576;
    L72:
        r10 = r10 | r120;
        goto L74
    L71:
        r120 = 524288;
        goto L72
    L57:
        if ((r46 & 196608) != 0) goto L64;
        if (r12.changedInstance(r44) == false) goto L61;
        int r121 = 131072;
    L62:
        r10 = r10 | r121;
        goto L64
    L61:
        r121 = 65536;
        goto L62
    L47:
        if ((r46 & 24576) != 0) goto L54;
        if (r12.changedInstance(r43) == false) goto L51;
        int r122 = 16384;
    L52:
        r10 = r10 | r122;
        goto L54
    L51:
        r122 = 8192;
        goto L52
    L37:
        if ((r46 & 3072) != 0) goto L44;
        if (r12.changedInstance(r42) == false) goto L41;
        int r123 = 2048;
    L42:
        r10 = r10 | r123;
        goto L44
    L41:
        r123 = 1024;
        goto L42
    L27:
        if ((r46 & 384) != 0) goto L34;
        if (r12.changedInstance(r41) == false) goto L31;
        int r124 = 256;
    L32:
        r10 = r10 | r124;
        goto L34
    L31:
        r124 = 128;
        goto L32
    L17:
        if ((r46 & 48) != 0) goto L24;
        if (r12.changedInstance(r40) == false) goto L21;
        int r125 = 32;
    L22:
        r10 = r10 | r125;
        goto L24
    L21:
        r125 = 16;
        goto L22
    L6:
        if ((r46 & 6) != 0) goto L12;
        r9 = r39;
        if (r12.changed(r9) == false) goto L10;
        int r126 = 4;
    L11:
        r10 = r126 | r46;
        goto L14
    L10:
        r126 = 2;
        goto L11
    L12:
        r9 = r39;
        r10 = r46;
        goto L14
    }

    static {
        INSTANCE = new TwoLine();
        MinHeight = Dp.constructor-impl(64);
        MinHeightWithIcon = Dp.constructor-impl(72);
        IconMinPaddedWidth = Dp.constructor-impl(40);
        float r0 = 16;
        IconLeftPadding = Dp.constructor-impl(r0);
        IconVerticalPadding = Dp.constructor-impl(r0);
        ContentLeftPadding = Dp.constructor-impl(r0);
        ContentRightPadding = Dp.constructor-impl(r0);
        OverlineBaselineOffset = Dp.constructor-impl(24);
        float r1 = 20;
        OverlineToPrimaryBaselineOffset = Dp.constructor-impl(r1);
        PrimaryBaselineOffsetNoIcon = Dp.constructor-impl(28);
        PrimaryBaselineOffsetWithIcon = Dp.constructor-impl(32);
        PrimaryToSecondaryBaselineOffsetNoIcon = Dp.constructor-impl(r1);
        PrimaryToSecondaryBaselineOffsetWithIcon = Dp.constructor-impl(r1);
        TrailingRightPadding = Dp.constructor-impl(r0);
    }
}
