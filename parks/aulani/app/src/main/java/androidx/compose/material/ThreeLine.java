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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J|\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u0013\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00172\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00120\u0016¢\u0006\u0002\b\u00172\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00120\u0016¢\u0006\u0002\b\u00172\u0013\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00172\u0013\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u0017H\u0007¢\u0006\u0002\u0010\u001cR\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u000e\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u000f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0010\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u001d"}, d2 = {"Landroidx/compose/material/ThreeLine;", "", "<init>", "()V", "MinHeight", "Landroidx/compose/ui/unit/Dp;", "F", "IconMinPaddedWidth", "IconLeftPadding", "IconThreeLineVerticalPadding", "ContentLeftPadding", "ContentRightPadding", "ThreeLineBaselineFirstOffset", "ThreeLineBaselineSecondOffset", "ThreeLineBaselineThirdOffset", "ThreeLineTrailingTopPadding", "TrailingRightPadding", "ListItem", "", "modifier", "Landroidx/compose/ui/Modifier;", "icon", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "text", "secondaryText", "overlineText", "trailing", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class ThreeLine {
    private static final float ContentLeftPadding = 0.0f;
    private static final float ContentRightPadding = 0.0f;
    public static final ThreeLine INSTANCE = null;
    private static final float IconLeftPadding = 0.0f;
    private static final float IconMinPaddedWidth = 0.0f;
    private static final float IconThreeLineVerticalPadding = 0.0f;
    private static final float MinHeight = 0.0f;
    private static final float ThreeLineBaselineFirstOffset = 0.0f;
    private static final float ThreeLineBaselineSecondOffset = 0.0f;
    private static final float ThreeLineBaselineThirdOffset = 0.0f;
    private static final float ThreeLineTrailingTopPadding = 0.0f;
    private static final float TrailingRightPadding = 0.0f;

    public static /* synthetic */ Unit $r8$lambda$XBGJ2odoNIv5e7WruM8cTtiLUtU(ThreeLine r0, Modifier r1, Function2 r2, Function2 r3, Function2 r4, Function2 r5, Function2 r6, int r7, int r8, Composer r9, int r10) {
        return ListItem$lambda$2(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    private static final Unit ListItem$lambda$2(ThreeLine r11, Modifier r12, Function2 r13, Function2 r14, Function2 r15, Function2 r16, Function2 r17, int r18, int r19, Composer r20, int r21) {
        r11.ListItem(r12, r13, r14, r15, r16, r17, r20, RecomposeScopeImplKt.updateChangedFlags(r18 | 1), r19);
        return Unit.INSTANCE;
    }

    private ThreeLine() {
    }

    public final void ListItem(Modifier r35, final Function2<? super Composer, ? super Integer, Unit> r36, final Function2<? super Composer, ? super Integer, Unit> r37, final Function2<? super Composer, ? super Integer, Unit> r38, final Function2<? super Composer, ? super Integer, Unit> r39, final Function2<? super Composer, ? super Integer, Unit> r40, Composer r41, final int r42, final int r43) {
        Composer r10 = r41.startRestartGroup(1651890924);
        ComposerKt.sourceInformation(r10, "C(ListItem)N(modifier,icon,text,secondaryText,overlineText,trailing)315@11400L1426:ListItem.kt#jmzs0o");
        int r2 = r43 & 1;
        if (r2 == 0) goto L6;
        int r11 = r42 | 6;
        Modifier r9 = r35;
    L14:
        if ((r43 & 2) == 0) goto L17;
        r11 = r11 | 48;
    L24:
        if ((r43 & 4) == 0) goto L27;
        r11 = r11 | 384;
    L34:
        if ((r43 & 8) == 0) goto L37;
        r11 = r11 | 3072;
    L44:
        if ((r43 & 16) == 0) goto L47;
        r11 = r11 | 24576;
    L54:
        if ((r43 & 32) == 0) goto L57;
        r11 = r11 | 196608;
    L64:
        if ((r43 & 64) == 0) goto L66;
        r11 = r11 | 1572864;
        ThreeLine r14 = this;
    L73:
        int r15 = r11;
        if ((599187 & r15) == 599186) goto L76;
        boolean r12 = true;
    L78:
        if (r10.shouldExecute(r12, r15 & 1) == false) goto L120;
        if (r2 == 0) goto L81;
        final Modifier r3 = (Modifier) Modifier.Companion;
    L83:
        if (ComposerKt.isTraceInProgress() == false) goto L85;
        ComposerKt.traceEventStart(1651890924, r15, -1, "androidx.compose.material.ThreeLine.ListItem (ListItem.kt:314)");
    L85:
        Modifier r1 = SizeKt.m1071heightInVpY3zN4$default(r3, MinHeight, 0.0f, 2, null);
        ComposerKt.sourceInformationMarkerStart(r10, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
        MeasurePolicy r13 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), r10, 0);
        ComposerKt.sourceInformationMarkerStart(r10, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r17 = ComposablesKt.getCurrentCompositeKeyHash(r10, 0);
        CompositionLocalMap r16 = r10.getCurrentCompositionLocalMap();
        Modifier r4 = ComposedModifierKt.materializeModifier(r10, r1);
        Function0 r18 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r10, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r10.getApplier() instanceof Applier) == true) goto L88;
        ComposablesKt.invalidApplier();
    L88:
        r10.startReusableNode();
        if (r10.getInserting() == false) goto L91;
        r10.createNode(r18);
    L92:
        Composer r19 = Updater.constructor-impl(r10);
        Updater.set-impl(r19, r13, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r19, r16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r20 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r19.getInserting() == false) goto L95;
    L96:
        r19.updateRememberedValue(Integer.valueOf(r17));
        r19.apply(Integer.valueOf(r17), r20);
    L97:
        Updater.set-impl(r19, r4, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r10, -407735110, "C101@5232L9:Row.kt#2w3rfo");
        RowScopeInstance r21 = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r10, 2022193121, "C337@12368L127,330@12037L458:ListItem.kt#jmzs0o");
        if (r36 == null) goto L112;
        r10.startReplaceGroup(2022185866);
        ComposerKt.sourceInformation(r10, "318@11557L453");
        float r22 = IconLeftPadding;
        float r24 = Dp.constructor-impl(r22 + IconMinPaddedWidth);
        Modifier r23 = SizeKt.m1087sizeInqDBjuR0$default(Modifier.Companion, r24, r24, 0.0f, 0.0f, 12, null);
        float r25 = IconThreeLineVerticalPadding;
        Modifier r5 = PaddingKt.m1028paddingqDBjuR0$default(r23, r22, r25, 0.0f, r25, 4, null);
        Alignment r26 = Alignment.Companion.getCenterStart();
        ComposerKt.sourceInformationMarkerStart(r10, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r27 = BoxKt.maybeCachedBoxMeasurePolicy(r26, false);
        ComposerKt.sourceInformationMarkerStart(r10, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r8 = ComposablesKt.getCurrentCompositeKeyHash(r10, 0);
        CompositionLocalMap r110 = r10.getCurrentCompositionLocalMap();
        Modifier r6 = ComposedModifierKt.materializeModifier(r10, r5);
        Function0 r111 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r10, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r10.getApplier() instanceof Applier) == true) goto L102;
        ComposablesKt.invalidApplier();
    L102:
        r10.startReusableNode();
        if (r10.getInserting() == false) goto L105;
        r10.createNode(r111);
    L106:
        Composer r0 = Updater.constructor-impl(r10);
        Updater.set-impl(r0, r27, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r0, r110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r28 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r0.getInserting() == false) goto L109;
    L110:
        r0.updateRememberedValue(Integer.valueOf(r8));
        r0.apply(Integer.valueOf(r8), r28);
    L111:
        Updater.set-impl(r0, r6, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r10, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r7 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r10, 253322476, "C327@11986L6:ListItem.kt#jmzs0o");
        r36.invoke(r10, Integer.valueOf((r15 >> 3) & 14));
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        r10.endNode();
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        r10.endReplaceGroup();
    L113:
        float r29 = ThreeLineBaselineFirstOffset;
        ListItemKt.access$BaselinesOffsetColumn(CollectionsKt.listOf(new Dp[]{Dp.box-impl(r29), Dp.box-impl(ThreeLineBaselineSecondOffset), Dp.box-impl(ThreeLineBaselineThirdOffset)}), PaddingKt.m1028paddingqDBjuR0$default(RowScope.weight$default(r21, Modifier.Companion, 1.0f, false, 2, null), ContentLeftPadding, 0.0f, ContentRightPadding, 0.0f, 10, null), ComposableLambdaKt.rememberComposableLambda(-595668326, true, new ThreeLine$ListItem$1$2(r39, r37, r38), r10, 54), r10, 390, 0);
        r10 = r10;
        if (r40 == null) goto L116;
        r10.startReplaceGroup(2023227156);
        ComposerKt.sourceInformation(r10, "343@12548L254");
        float r112 = ThreeLineTrailingTopPadding;
        ListItemKt.m2384access$OffsetToBaselineOrCenterKz89ssw(Dp.constructor-impl(r29 - r112), PaddingKt.m1028paddingqDBjuR0$default(Modifier.Companion, 0.0f, r112, TrailingRightPadding, 0.0f, 9, null), r40, r10, ((r15 >> 9) & 896) | 54, 0);
        r10.endReplaceGroup();
    L117:
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        r10.endNode();
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        if (ComposerKt.isTraceInProgress() == false) goto L121;
        ComposerKt.traceEventEnd();
    L121:
        ScopeUpdateScope r113 = r10.endRestartGroup();
        if (r113 == null) goto L125;
        final ThreeLine r30 = r14;
        r113.updateScope(new ThreeLine$$ExternalSyntheticLambda0(r30, r3, r36, r37, r38, r39, r40, r42, r43));
        return;
    L125:
        return;
    L116:
        r10.startReplaceGroup(2023502002);
        r10.endReplaceGroup();
        goto L117
    L109:
        if (Intrinsics.areEqual(r0.rememberedValue(), Integer.valueOf(r8)) == true) goto L111;
    L105:
        r10.useNode();
        goto L106
    L112:
        r10.startReplaceGroup(2022716338);
        r10.endReplaceGroup();
        goto L113
    L95:
        if (Intrinsics.areEqual(r19.rememberedValue(), Integer.valueOf(r17)) == true) goto L97;
    L91:
        r10.useNode();
        goto L92
    L81:
        r3 = r9;
        goto L83
    L120:
        r10.skipToGroupEnd();
        r3 = r9;
        goto L121
    L76:
        r12 = false;
        goto L78
    L66:
        r14 = this;
        if ((r42 & 1572864) != 0) goto L73;
        if (r10.changed(r14) == false) goto L71;
        int r114 = 1048576;
    L72:
        r11 = r11 | r114;
        goto L73
    L71:
        r114 = 524288;
        goto L72
    L57:
        if ((r42 & 196608) != 0) goto L64;
        if (r10.changedInstance(r40) == false) goto L61;
        int r115 = 131072;
    L62:
        r11 = r11 | r115;
        goto L64
    L61:
        r115 = 65536;
        goto L62
    L47:
        if ((r42 & 24576) != 0) goto L54;
        if (r10.changedInstance(r39) == false) goto L51;
        int r116 = 16384;
    L52:
        r11 = r11 | r116;
        goto L54
    L51:
        r116 = 8192;
        goto L52
    L37:
        if ((r42 & 3072) != 0) goto L44;
        if (r10.changedInstance(r38) == false) goto L41;
        int r117 = 2048;
    L42:
        r11 = r11 | r117;
        goto L44
    L41:
        r117 = 1024;
        goto L42
    L27:
        if ((r42 & 384) != 0) goto L34;
        if (r10.changedInstance(r37) == false) goto L31;
        int r118 = 256;
    L32:
        r11 = r11 | r118;
        goto L34
    L31:
        r118 = 128;
        goto L32
    L17:
        if ((r42 & 48) != 0) goto L24;
        if (r10.changedInstance(r36) == false) goto L21;
        int r119 = 32;
    L22:
        r11 = r11 | r119;
        goto L24
    L21:
        r119 = 16;
        goto L22
    L6:
        if ((r42 & 6) != 0) goto L12;
        r9 = r35;
        if (r10.changed(r9) == false) goto L10;
        int r120 = 4;
    L11:
        r11 = r120 | r42;
        goto L14
    L10:
        r120 = 2;
        goto L11
    L12:
        r9 = r35;
        r11 = r42;
        goto L14
    }

    static {
        INSTANCE = new ThreeLine();
        MinHeight = Dp.constructor-impl(88);
        IconMinPaddedWidth = Dp.constructor-impl(40);
        float r0 = 16;
        IconLeftPadding = Dp.constructor-impl(r0);
        IconThreeLineVerticalPadding = Dp.constructor-impl(r0);
        ContentLeftPadding = Dp.constructor-impl(r0);
        ContentRightPadding = Dp.constructor-impl(r0);
        ThreeLineBaselineFirstOffset = Dp.constructor-impl(28);
        float r1 = 20;
        ThreeLineBaselineSecondOffset = Dp.constructor-impl(r1);
        ThreeLineBaselineThirdOffset = Dp.constructor-impl(r1);
        ThreeLineTrailingTopPadding = Dp.constructor-impl(r0);
        TrailingRightPadding = Dp.constructor-impl(r0);
    }
}
