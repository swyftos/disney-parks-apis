package androidx.compose.foundation.contextmenu;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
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
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.IntOffsetKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextMenuArea.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001as\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0010H\u0001¢\u0006\u0002\u0010\u0011\u001aF\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\tH\u0001¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"ContextMenuArea", "", "state", "Landroidx/compose/foundation/contextmenu/ContextMenuState;", "onDismiss", "Lkotlin/Function0;", "contextMenuBuilderBlock", "Lkotlin/Function1;", "Landroidx/compose/foundation/contextmenu/ContextMenuScope;", "Lkotlin/ExtensionFunctionType;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "onOpenGesture", "content", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/foundation/contextmenu/ContextMenuState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "ContextMenu", "(Landroidx/compose/foundation/contextmenu/ContextMenuState;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ContextMenuArea_androidKt {
    /* JADX INFO: renamed from: $r8$lambda$0QuWPv7wtAJHQEhf9-0BXFLpBbs, reason: not valid java name */
    public static /* synthetic */ Unit m489$r8$lambda$0QuWPv7wtAJHQEhf90BXFLpBbs() {
        return ContextMenuArea$lambda$1$lambda$0();
    }

    public static /* synthetic */ Unit $r8$lambda$ByyDL0t3b9tgzTa6UigRf6MeMsI(ContextMenuState r0, Function0 r1, Modifier r2, Function1 r3, int r4, int r5, Composer r6, int r7) {
        return ContextMenu$lambda$6(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ Unit $r8$lambda$O3qAdasl8c1gJQPuMa_xiQVkEgo(ContextMenuState r0, Function0 r1, Modifier r2, Function1 r3, int r4, int r5, Composer r6, int r7) {
        return ContextMenu$lambda$8(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    /* JADX INFO: renamed from: $r8$lambda$XuVjUYve4w-YMzcFvj-9dMnYOEw, reason: not valid java name */
    public static /* synthetic */ Unit m490$r8$lambda$XuVjUYve4wYMzcFvj9dMnYOEw(Function0 r0, ContextMenuState r1, Offset r2) {
        return ContextMenuArea$lambda$3$lambda$2(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$wgrPtRCcXx6CA7Hqz50HG5CZBhw(ContextMenuState r0, Function0 r1, Function1 r2, Modifier r3, boolean r4, Function0 r5, Function2 r6, int r7, int r8, Composer r9, int r10) {
        return ContextMenuArea$lambda$5(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    private static final Unit ContextMenu$lambda$6(ContextMenuState r7, Function0 r8, Modifier r9, Function1 r10, int r11, int r12, Composer r13, int r14) {
        ContextMenu(r7, r8, r9, r10, r13, RecomposeScopeImplKt.updateChangedFlags(r11 | 1), r12);
        return Unit.INSTANCE;
    }

    private static final Unit ContextMenu$lambda$8(ContextMenuState r7, Function0 r8, Modifier r9, Function1 r10, int r11, int r12, Composer r13, int r14) {
        ContextMenu(r7, r8, r9, r10, r13, RecomposeScopeImplKt.updateChangedFlags(r11 | 1), r12);
        return Unit.INSTANCE;
    }

    private static final Unit ContextMenuArea$lambda$5(ContextMenuState r11, Function0 r12, Function1 r13, Modifier r14, boolean r15, Function0 r16, Function2 r17, int r18, int r19, Composer r20, int r21) {
        ContextMenuArea(r11, r12, r13, r14, r15, r16, r17, r20, RecomposeScopeImplKt.updateChangedFlags(r18 | 1), r19);
        return Unit.INSTANCE;
    }

    private static final Unit ContextMenuArea$lambda$1$lambda$0() {
        return Unit.INSTANCE;
    }

    public static final void ContextMenuArea(final ContextMenuState r18, final Function0<Unit> r19, final Function1<? super ContextMenuScope, Unit> r20, Modifier r21, boolean r22, Function0<Unit> r23, final Function2<? super Composer, ? super Integer, Unit> r24, Composer r25, final int r26, final int r27) {
        Composer r4 = r25.startRestartGroup(1877873755);
        ComposerKt.sourceInformation(r4, "C(ContextMenuArea)N(state,onDismiss,contextMenuBuilderBlock,modifier,enabled,onOpenGesture,content)44@1861L2,56@2150L232:ContextMenuArea.android.kt#3xeu6s");
        if ((r27 & 1) == 0) goto L6;
        int r2 = r26 | 6;
    L14:
        if ((r27 & 2) == 0) goto L17;
        r2 = r2 | 48;
    L23:
        Function0<Unit> r5 = r19;
    L25:
        if ((r27 & 4) == 0) goto L28;
        r2 = r2 | 384;
    L35:
        int r9 = r27 & 8;
        if (r9 == 0) goto L39;
        r2 = r2 | 3072;
    L45:
        Modifier r10 = r21;
    L46:
        int r11 = r27 & 16;
        if (r11 == 0) goto L50;
        r2 = r2 | 24576;
    L56:
        boolean r12 = r22;
    L57:
        int r13 = r27 & 32;
        if (r13 == 0) goto L61;
        r2 = r2 | 196608;
    L67:
        Function0<Unit> r15 = r23;
    L69:
        if ((r27 & 64) == 0) goto L72;
        r2 = r2 | 1572864;
    L79:
        if ((r2 & 599187) == 599186) goto L81;
        boolean r3 = true;
    L83:
        if (r4.shouldExecute(r3, r2 & 1) == false) goto L130;
        if (r9 == 0) goto L86;
        r10 = (Modifier) Modifier.Companion;
    L86:
        if (r11 == 0) goto L89;
        r12 = true;
    L89:
        if (r13 == 0) goto L94;
        ComposerKt.sourceInformationMarkerStart(r4, 750422301, "CC(remember):ContextMenuArea.android.kt#9igjgp");
        Object r14 = r4.rememberedValue();
        if (r14 != Composer.Companion.getEmpty()) goto L93;
        r14 = new ContextMenuArea_androidKt$$ExternalSyntheticLambda2();
        r4.updateRememberedValue(r14);
    L93:
        final Function0<Unit> r16 = (Function0) r14;
        ComposerKt.sourceInformationMarkerEnd(r4);
    L96:
        if (ComposerKt.isTraceInProgress() == false) goto L98;
        ComposerKt.traceEventStart(1877873755, r2, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:46)");
    L98:
        if (r12 == false) goto L113;
        r4.startReplaceGroup(1788348907);
        ComposerKt.sourceInformation(r4, "49@1994L103");
        ComposerKt.sourceInformationMarkerStart(r4, 750426658, "CC(remember):ContextMenuArea.android.kt#9igjgp");
        if ((458752 & r2) != 131072) goto L102;
        boolean r6 = true;
    L104:
        if ((r2 & 14) != 4) goto L106;
        boolean r17 = true;
    L107:
        boolean r7 = r6 | r17;
        Object r110 = r4.rememberedValue();
        if (r7 == false) goto L110;
    L111:
        r110 = new ContextMenuArea_androidKt$$ExternalSyntheticLambda3(r16, r18);
        r4.updateRememberedValue(r110);
    L112:
        ComposerKt.sourceInformationMarkerEnd(r4);
        Modifier r8 = ContextMenuGestures_androidKt.contextMenuGestures(r10, (Function1) r110);
        r4.endReplaceGroup();
    L114:
        ComposerKt.sourceInformationMarkerStart(r4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        MeasurePolicy r1 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), true);
        ComposerKt.sourceInformationMarkerStart(r4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int r111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r4, 0));
        CompositionLocalMap r112 = r4.getCurrentCompositionLocalMap();
        Modifier r28 = ComposedModifierKt.materializeModifier(r4, r8);
        Function0 r113 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if ((r4.getApplier() instanceof Applier) == true) goto L117;
        ComposablesKt.invalidApplier();
    L117:
        r4.startReusableNode();
        if (r4.getInserting() == false) goto L120;
        r4.createNode(r113);
    L121:
        Composer r0 = Updater.constructor-impl(r4);
        Updater.set-impl(r0, r1, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r0, r112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r29 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r0.getInserting() == false) goto L124;
    L125:
        r0.updateRememberedValue(Integer.valueOf(r111));
        r0.apply(Integer.valueOf(r111), r29);
    L126:
        Updater.set-impl(r0, r28, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScopeInstance r30 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r4, -620261367, "C57@2211L9,58@2229L147:ContextMenuArea.android.kt#3xeu6s");
        r24.invoke(r4, Integer.valueOf((r2 >> 18) & 14));
        ContextMenu(r18, r5, null, r20, r4, (r2 & 126) | ((r2 << 3) & 7168), 4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endNode();
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        if (ComposerKt.isTraceInProgress() == false) goto L129;
        ComposerKt.traceEventEnd();
    L129:
        final Function0<Unit> r31 = r16;
    L131:
        final boolean r32 = r12;
        ScopeUpdateScope r114 = r4.endRestartGroup();
        if (r114 == null) goto L135;
        final Modifier r33 = r10;
        r114.updateScope(new ContextMenuArea_androidKt$$ExternalSyntheticLambda4(r18, r19, r20, r33, r32, r31, r24, r26, r27));
        return;
    L135:
        return;
    L124:
        if (Intrinsics.areEqual(r0.rememberedValue(), Integer.valueOf(r111)) == true) goto L126;
    L120:
        r4.useNode();
        goto L121
    L110:
        if (r110 != Composer.Companion.getEmpty()) goto L112;
    L106:
        r17 = false;
        goto L107
    L102:
        r6 = false;
        goto L104
    L113:
        r4.startReplaceGroup(1788505767);
        r4.endReplaceGroup();
        r8 = r10;
        goto L114
    L94:
        r16 = r15;
        goto L96
    L130:
        r4.skipToGroupEnd();
        r31 = r15;
        goto L131
    L81:
        r3 = false;
        goto L83
    L72:
        if ((r26 & 1572864) != 0) goto L79;
        if (r4.changedInstance(r24) == false) goto L76;
        int r115 = 1048576;
    L77:
        r2 = r2 | r115;
        goto L79
    L76:
        r115 = 524288;
        goto L77
    L61:
        if ((196608 & r26) != 0) goto L67;
        r15 = r23;
        if (r4.changedInstance(r15) == false) goto L65;
        int r116 = 131072;
    L66:
        r2 = r2 | r116;
        goto L69
    L65:
        r116 = 65536;
        goto L66
    L50:
        if ((r26 & 24576) != 0) goto L56;
        r12 = r22;
        if (r4.changed(r12) == false) goto L54;
        int r117 = 16384;
    L55:
        r2 = r2 | r117;
        goto L57
    L54:
        r117 = 8192;
        goto L55
    L39:
        if ((r26 & 3072) != 0) goto L45;
        r10 = r21;
        if (r4.changed(r10) == false) goto L43;
        int r118 = 2048;
    L44:
        r2 = r2 | r118;
        goto L46
    L43:
        r118 = 1024;
        goto L44
    L28:
        if ((r26 & 384) != 0) goto L35;
        if (r4.changedInstance(r20) == false) goto L32;
        int r34 = 256;
    L33:
        r2 = r2 | r34;
        goto L35
    L32:
        r34 = 128;
        goto L33
    L17:
        if ((r26 & 48) != 0) goto L23;
        r5 = r19;
        if (r4.changedInstance(r5) == false) goto L21;
        int r35 = 32;
    L22:
        r2 = r2 | r35;
        goto L25
    L21:
        r35 = 16;
        goto L22
    L6:
        if ((r26 & 6) == 0) goto L8;
        r2 = r26;
        goto L14
    L8:
        if (r4.changed(r18) == false) goto L10;
        int r36 = 4;
    L11:
        r2 = r36 | r26;
        goto L14
    L10:
        r36 = 2;
        goto L11
    }

    private static final Unit ContextMenuArea$lambda$3$lambda$2(Function0 r2, ContextMenuState r3, Offset r4) {
        r2.invoke();
        r3.setStatus(new ContextMenuState.Status.Open(r4.unbox-impl(), null));
        return Unit.INSTANCE;
    }

    public static final void ContextMenu(final ContextMenuState r11, final Function0<Unit> r12, Modifier r13, final Function1<? super ContextMenuScope, Unit> r14, Composer r15, final int r16, final int r17) {
        Composer r1 = r15.startRestartGroup(645832757);
        ComposerKt.sourceInformation(r1, "C(ContextMenu)N(state,onDismiss,modifier,contextMenuBuilderBlock)78@2706L76,80@2788L197:ContextMenuArea.android.kt#3xeu6s");
        if ((r17 & 1) == 0) goto L6;
        int r2 = r16 | 6;
    L14:
        if ((r17 & 2) == 0) goto L17;
        r2 = r2 | 48;
    L23:
        int r3 = r17 & 4;
        if (r3 == 0) goto L27;
        r2 = r2 | 384;
    L34:
        if ((r17 & 8) == 0) goto L37;
        r2 = r2 | 3072;
    L44:
        if ((r2 & 1171) == 1170) goto L46;
        boolean r6 = true;
    L48:
        if (r1.shouldExecute(r6, r2 & 1) == false) goto L72;
        if (r3 == 0) goto L51;
        r13 = (Modifier) Modifier.Companion;
    L51:
        final Modifier r4 = r13;
        if (ComposerKt.isTraceInProgress() == false) goto L54;
        ComposerKt.traceEventStart(645832757, r2, -1, "androidx.compose.foundation.contextmenu.ContextMenu (ContextMenuArea.android.kt:73)");
    L54:
        ContextMenuState.Status r18 = r11.getStatus();
        if ((r18 instanceof ContextMenuState.Status.Open) == false) goto L57;
        ContextMenuState.Status.Open r19 = (ContextMenuState.Status.Open) r18;
        ComposerKt.sourceInformationMarkerStart(r1, -2124968127, "CC(remember):ContextMenuArea.android.kt#9igjgp");
        boolean r0 = r1.changed(r19);
        Object r5 = r1.rememberedValue();
        if (r0 == false) goto L67;
    L68:
        ContextMenuPopupPositionProvider r7 = new ContextMenuPopupPositionProvider(IntOffsetKt.round-k-4lQ0M(r19.m513getOffsetF1C5BW0()), null, 2, null);
        r1.updateRememberedValue(r7);
        r5 = r7;
    L69:
        ComposerKt.sourceInformationMarkerEnd(r1);
        Composer r8 = r1;
        ContextMenuUi_androidKt.ContextMenuPopup((ContextMenuPopupPositionProvider) r5, r12, r4, r14, r8, r2 & 8176, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L73;
        ComposerKt.traceEventEnd();
    L73:
        ScopeUpdateScope r110 = r8.endRestartGroup();
        if (r110 == null) goto L77;
        Function2 r9 = new ContextMenuArea_androidKt$$ExternalSyntheticLambda1(r11, r12, r4, r14, r16, r17);
    L62:
        r110.updateScope(r9);
        return;
    L77:
        return;
    L67:
        if (r5 != Composer.Companion.getEmpty()) goto L69;
    L57:
        if (ComposerKt.isTraceInProgress() == false) goto L59;
        ComposerKt.traceEventEnd();
    L59:
        r110 = r1.endRestartGroup();
        if (r110 == null) goto L76;
        r9 = new ContextMenuArea_androidKt$$ExternalSyntheticLambda0(r11, r12, r4, r14, r16, r17);
        goto L62
    L76:
        return;
    L72:
        r8 = r1;
        r8.skipToGroupEnd();
        r4 = r13;
        goto L73
    L46:
        r6 = false;
        goto L48
    L37:
        if ((r16 & 3072) != 0) goto L44;
        if (r1.changedInstance(r14) == false) goto L41;
        int r10 = 2048;
    L42:
        r2 = r2 | r10;
        goto L44
    L41:
        r10 = 1024;
        goto L42
    L27:
        if ((r16 & 384) != 0) goto L34;
        if (r1.changed(r13) == false) goto L31;
        int r20 = 256;
    L32:
        r2 = r2 | r20;
        goto L34
    L31:
        r20 = 128;
        goto L32
    L17:
        if ((r16 & 48) != 0) goto L23;
        if (r1.changedInstance(r12) == false) goto L21;
        int r21 = 32;
    L22:
        r2 = r2 | r21;
        goto L23
    L21:
        r21 = 16;
        goto L22
    L6:
        if ((r16 & 6) == 0) goto L8;
        r2 = r16;
        goto L14
    L8:
        if (r1.changed(r11) == false) goto L10;
        int r22 = 4;
    L11:
        r2 = r22 | r16;
        goto L14
    L10:
        r22 = 2;
        goto L11
    }
}
