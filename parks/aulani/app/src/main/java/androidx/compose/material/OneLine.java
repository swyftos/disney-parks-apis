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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ListItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JT\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0013\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0013¢\u0006\u0002\b\u00142\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u000f0\u0013¢\u0006\u0002\b\u00142\u0013\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0013¢\u0006\u0002\b\u0014H\u0007¢\u0006\u0002\u0010\u0017R\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u000b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0018"}, d2 = {"Landroidx/compose/material/OneLine;", "", "<init>", "()V", "MinHeight", "Landroidx/compose/ui/unit/Dp;", "F", "MinHeightWithIcon", "IconMinPaddedWidth", "IconLeftPadding", "IconVerticalPadding", "ContentLeftPadding", "ContentRightPadding", "TrailingRightPadding", "ListItem", "", "modifier", "Landroidx/compose/ui/Modifier;", "icon", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "text", "trailing", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class OneLine {
    private static final float ContentLeftPadding = 0.0f;
    private static final float ContentRightPadding = 0.0f;
    public static final OneLine INSTANCE = null;
    private static final float IconLeftPadding = 0.0f;
    private static final float IconMinPaddedWidth = 0.0f;
    private static final float IconVerticalPadding = 0.0f;
    private static final float MinHeight = 0.0f;
    private static final float MinHeightWithIcon = 0.0f;
    private static final float TrailingRightPadding = 0.0f;

    /* JADX INFO: renamed from: $r8$lambda$o-DLPpABJ7Wtv8bZf3ihPG92AQU, reason: not valid java name */
    public static /* synthetic */ Unit m2421$r8$lambda$oDLPpABJ7Wtv8bZf3ihPG92AQU(OneLine r0, Modifier r1, Function2 r2, Function2 r3, Function2 r4, int r5, int r6, Composer r7, int r8) {
        return ListItem$lambda$4(r0, r1, r2, r3, r4, r5, r6, r7, r8);
    }

    private static final Unit ListItem$lambda$4(OneLine r8, Modifier r9, Function2 r10, Function2 r11, Function2 r12, int r13, int r14, Composer r15, int r16) {
        r8.ListItem(r9, r10, r11, r12, r15, RecomposeScopeImplKt.updateChangedFlags(r13 | 1), r14);
        return Unit.INSTANCE;
    }

    private OneLine() {
    }

    public final void ListItem(Modifier r32, final Function2<? super Composer, ? super Integer, Unit> r33, final Function2<? super Composer, ? super Integer, Unit> r34, final Function2<? super Composer, ? super Integer, Unit> r35, Composer r36, final int r37, final int r38) {
        Composer r1 = r36.startRestartGroup(413592998);
        ComposerKt.sourceInformation(r1, "C(ListItem)N(modifier,icon,text,trailing)149@5513L1155:ListItem.kt#jmzs0o");
        int r2 = r38 & 1;
        if (r2 == 0) goto L6;
        int r9 = r37 | 6;
        Modifier r8 = r32;
    L14:
        if ((r38 & 2) == 0) goto L17;
        r9 = r9 | 48;
    L24:
        if ((r38 & 4) == 0) goto L27;
        r9 = r9 | 384;
    L34:
        if ((r38 & 8) == 0) goto L37;
        r9 = r9 | 3072;
    L44:
        if ((r38 & 16) == 0) goto L47;
        r9 = r9 | 24576;
    L53:
        OneLine r10 = this;
    L55:
        if ((r9 & 9363) == 9362) goto L57;
        boolean r11 = true;
    L59:
        if (r1.shouldExecute(r11, r9 & 1) == false) goto L128;
        if (r2 == 0) goto L63;
        r8 = (Modifier) Modifier.Companion;
    L63:
        if (ComposerKt.isTraceInProgress() == false) goto L65;
        ComposerKt.traceEventStart(413592998, r9, -1, "androidx.compose.material.OneLine.ListItem (ListItem.kt:147)");
    L65:
        if (r33 != null) goto L67;
        float r0 = MinHeight;
    L68:
        Modifier r3 = SizeKt.m1071heightInVpY3zN4$default(r8, r0, 0.0f, 2, null);
        ComposerKt.sourceInformationMarkerStart(r1, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
        MeasurePolicy r12 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), r1, 0);
        ComposerKt.sourceInformationMarkerStart(r1, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r16 = ComposablesKt.getCurrentCompositeKeyHash(r1, 0);
        CompositionLocalMap r14 = r1.getCurrentCompositionLocalMap();
        Modifier r4 = ComposedModifierKt.materializeModifier(r1, r3);
        Function0 r13 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r1, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r1.getApplier() instanceof Applier) == true) goto L71;
        ComposablesKt.invalidApplier();
    L71:
        r1.startReusableNode();
        if (r1.getInserting() == false) goto L74;
        r1.createNode(r13);
    L75:
        Composer r5 = Updater.constructor-impl(r1);
        Updater.set-impl(r5, r12, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r5, r14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r15 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r5.getInserting() == false) goto L78;
    L79:
        r5.updateRememberedValue(Integer.valueOf(r16));
        r5.apply(Integer.valueOf(r16), r15);
    L80:
        Updater.set-impl(r5, r4, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r1, -407735110, "C101@5232L9:Row.kt#2w3rfo");
        RowScopeInstance r6 = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r1, -999770858, "C164@6128L291:ListItem.kt#jmzs0o");
        if (r33 == null) goto L95;
        r1.startReplaceGroup(-999770394);
        ComposerKt.sourceInformation(r1, "151@5603L498");
        Modifier r17 = r6.align((Modifier) Modifier.Companion, Alignment.Companion.getCenterVertically());
        float r25 = IconLeftPadding;
        Modifier r24 = SizeKt.m1090widthInVpY3zN4$default(r17, Dp.constructor-impl(r25 + IconMinPaddedWidth), 0.0f, 2, null);
        float r26 = IconVerticalPadding;
        Modifier r7 = PaddingKt.m1028paddingqDBjuR0$default(r24, r25, r26, 0.0f, r26, 4, null);
        Alignment r18 = Alignment.Companion.getCenterStart();
        ComposerKt.sourceInformationMarkerStart(r1, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r19 = BoxKt.maybeCachedBoxMeasurePolicy(r18, false);
        ComposerKt.sourceInformationMarkerStart(r1, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r110 = ComposablesKt.getCurrentCompositeKeyHash(r1, 0);
        CompositionLocalMap r111 = r1.getCurrentCompositionLocalMap();
        Modifier r20 = ComposedModifierKt.materializeModifier(r1, r7);
        Function0 r112 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r1, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r1.getApplier() instanceof Applier) == true) goto L85;
        ComposablesKt.invalidApplier();
    L85:
        r1.startReusableNode();
        if (r1.getInserting() == false) goto L88;
        r1.createNode(r112);
    L89:
        Composer r21 = Updater.constructor-impl(r1);
        Updater.set-impl(r21, r19, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r21, r111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r22 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r21.getInserting() == false) goto L92;
    L93:
        r21.updateRememberedValue(Integer.valueOf(r110));
        r21.apply(Integer.valueOf(r110), r22);
    L94:
        Updater.set-impl(r21, r20, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r1, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r23 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r1, 138719666, "C161@6077L6:ListItem.kt#jmzs0o");
        r33.invoke(r1, Integer.valueOf((r9 >> 3) & 14));
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        r1.endNode();
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        r1.endReplaceGroup();
    L96:
        Modifier r27 = PaddingKt.m1028paddingqDBjuR0$default(r6.align(RowScope.weight$default(r6, Modifier.Companion, 1.0f, false, 2, null), Alignment.Companion.getCenterVertically()), ContentLeftPadding, 0.0f, ContentRightPadding, 0.0f, 10, null);
        Alignment r28 = Alignment.Companion.getCenterStart();
        ComposerKt.sourceInformationMarkerStart(r1, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r29 = BoxKt.maybeCachedBoxMeasurePolicy(r28, false);
        ComposerKt.sourceInformationMarkerStart(r1, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r113 = ComposablesKt.getCurrentCompositeKeyHash(r1, 0);
        CompositionLocalMap r114 = r1.getCurrentCompositionLocalMap();
        Modifier r30 = ComposedModifierKt.materializeModifier(r1, r27);
        Function0 r115 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r1, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r1.getApplier() instanceof Applier) == true) goto L99;
        ComposablesKt.invalidApplier();
    L99:
        r1.startReusableNode();
        if (r1.getInserting() == false) goto L102;
        r1.createNode(r115);
    L103:
        Composer r31 = Updater.constructor-impl(r1);
        Updater.set-impl(r31, r29, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r31, r114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r39 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r31.getInserting() == false) goto L106;
    L107:
        r31.updateRememberedValue(Integer.valueOf(r113));
        r31.apply(Integer.valueOf(r113), r39);
    L108:
        Updater.set-impl(r31, r30, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r1, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r40 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r1, 1431391341, "C170@6399L6:ListItem.kt#jmzs0o");
        r34.invoke(r1, Integer.valueOf((r9 >> 6) & 14));
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        r1.endNode();
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        if (r35 == null) goto L123;
        r1.startReplaceGroup(-998918452);
        ComposerKt.sourceInformation(r1, "173@6472L172");
        Modifier r41 = PaddingKt.m1028paddingqDBjuR0$default(r6.align((Modifier) Modifier.Companion, Alignment.Companion.getCenterVertically()), 0.0f, 0.0f, TrailingRightPadding, 0.0f, 11, null);
        ComposerKt.sourceInformationMarkerStart(r1, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r42 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r1, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r43 = ComposablesKt.getCurrentCompositeKeyHash(r1, 0);
        CompositionLocalMap r44 = r1.getCurrentCompositionLocalMap();
        Modifier r45 = ComposedModifierKt.materializeModifier(r1, r41);
        Function0 r116 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r1, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r1.getApplier() instanceof Applier) == true) goto L113;
        ComposablesKt.invalidApplier();
    L113:
        r1.startReusableNode();
        if (r1.getInserting() == false) goto L116;
        r1.createNode(r116);
    L117:
        Composer r46 = Updater.constructor-impl(r1);
        Updater.set-impl(r46, r42, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r46, r44, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r47 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r46.getInserting() == false) goto L120;
    L121:
        r46.updateRememberedValue(Integer.valueOf(r43));
        r46.apply(Integer.valueOf(r43), r47);
    L122:
        Updater.set-impl(r46, r45, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r1, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r48 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r1, -324703913, "C176@6616L10:ListItem.kt#jmzs0o");
        r35.invoke(r1, Integer.valueOf((r9 >> 9) & 14));
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        r1.endNode();
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        r1.endReplaceGroup();
    L124:
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        r1.endNode();
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        if (ComposerKt.isTraceInProgress() == false) goto L127;
        ComposerKt.traceEventEnd();
    L127:
        final Modifier r49 = r8;
    L129:
        ScopeUpdateScope r50 = r1.endRestartGroup();
        if (r50 == null) goto L133;
        final OneLine r51 = r10;
        r50.updateScope(new OneLine$$ExternalSyntheticLambda0(r51, r49, r33, r34, r35, r37, r38));
        return;
    L133:
        return;
    L120:
        if (Intrinsics.areEqual(r46.rememberedValue(), Integer.valueOf(r43)) == true) goto L122;
    L116:
        r1.useNode();
        goto L117
    L123:
        r1.startReplaceGroup(-998722408);
        r1.endReplaceGroup();
        goto L124
    L106:
        if (Intrinsics.areEqual(r31.rememberedValue(), Integer.valueOf(r113)) == true) goto L108;
    L102:
        r1.useNode();
        goto L103
    L92:
        if (Intrinsics.areEqual(r21.rememberedValue(), Integer.valueOf(r110)) == true) goto L94;
    L88:
        r1.useNode();
        goto L89
    L95:
        r1.startReplaceGroup(-999261064);
        r1.endReplaceGroup();
        goto L96
    L78:
        if (Intrinsics.areEqual(r5.rememberedValue(), Integer.valueOf(r16)) == true) goto L80;
    L74:
        r1.useNode();
        goto L75
    L67:
        r0 = MinHeightWithIcon;
        goto L68
    L128:
        r1.skipToGroupEnd();
        r49 = r8;
        goto L129
    L57:
        r11 = false;
        goto L59
    L47:
        if ((r37 & 24576) != 0) goto L53;
        r10 = this;
        if (r1.changed(r10) == false) goto L51;
        int r117 = 16384;
    L52:
        r9 = r9 | r117;
        goto L55
    L51:
        r117 = 8192;
        goto L52
    L37:
        if ((r37 & 3072) != 0) goto L44;
        if (r1.changedInstance(r35) == false) goto L41;
        int r118 = 2048;
    L42:
        r9 = r9 | r118;
        goto L44
    L41:
        r118 = 1024;
        goto L42
    L27:
        if ((r37 & 384) != 0) goto L34;
        if (r1.changedInstance(r34) == false) goto L31;
        int r119 = 256;
    L32:
        r9 = r9 | r119;
        goto L34
    L31:
        r119 = 128;
        goto L32
    L17:
        if ((r37 & 48) != 0) goto L24;
        if (r1.changedInstance(r33) == false) goto L21;
        int r120 = 32;
    L22:
        r9 = r9 | r120;
        goto L24
    L21:
        r120 = 16;
        goto L22
    L6:
        if ((r37 & 6) != 0) goto L12;
        r8 = r32;
        if (r1.changed(r8) == false) goto L10;
        int r52 = 4;
    L11:
        r9 = r52 | r37;
        goto L14
    L10:
        r52 = 2;
        goto L11
    L12:
        r8 = r32;
        r9 = r37;
        goto L14
    }

    static {
        INSTANCE = new OneLine();
        MinHeight = Dp.constructor-impl(48);
        MinHeightWithIcon = Dp.constructor-impl(56);
        IconMinPaddedWidth = Dp.constructor-impl(40);
        float r0 = 16;
        IconLeftPadding = Dp.constructor-impl(r0);
        IconVerticalPadding = Dp.constructor-impl(8);
        ContentLeftPadding = Dp.constructor-impl(r0);
        ContentRightPadding = Dp.constructor-impl(r0);
        TrailingRightPadding = Dp.constructor-impl(r0);
    }
}
