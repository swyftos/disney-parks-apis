package androidx.compose.foundation;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.LiveRegionMode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.PopupPositionProvider;
import androidx.compose.ui.window.PopupProperties;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BasicTooltip.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aa\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0002\u0010\u000f\u001a:\u0010\u0010\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0003¢\u0006\u0002\u0010\u0011\u001a@\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\f2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0003¢\u0006\u0002\u0010\u0015\u001a\u001c\u0010\u0016\u001a\u00020\n*\u00020\n2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a,\u0010\u0018\u001a\u00020\n*\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002\u001a+\u0010\u001b\u001a\u00020\b2\b\b\u0002\u0010\u001c\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\f2\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u0007¢\u0006\u0002\u0010 \u001a&\u0010!\u001a\u00020\b2\b\b\u0002\u0010\u001c\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\f2\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u0007¨\u0006\""}, d2 = {"BasicTooltipBox", "", "positionProvider", "Landroidx/compose/ui/window/PopupPositionProvider;", "tooltip", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "state", "Landroidx/compose/foundation/BasicTooltipState;", "modifier", "Landroidx/compose/ui/Modifier;", "focusable", "", "enableUserInput", "content", "(Landroidx/compose/ui/window/PopupPositionProvider;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/BasicTooltipState;Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "WrappedAnchor", "(ZLandroidx/compose/foundation/BasicTooltipState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "TooltipPopup", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Landroidx/compose/ui/window/PopupPositionProvider;Landroidx/compose/foundation/BasicTooltipState;Lkotlinx/coroutines/CoroutineScope;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "handleGestures", "enabled", "anchorSemantics", "label", "", "rememberBasicTooltipState", "initialIsVisible", "isPersistent", "mutatorMutex", "Landroidx/compose/foundation/MutatorMutex;", "(ZZLandroidx/compose/foundation/MutatorMutex;Landroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BasicTooltipState;", "BasicTooltipState", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BasicTooltipKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.BasicTooltipKt$TooltipPopup$2, reason: invalid class name */
    /* JADX INFO: compiled from: BasicTooltip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function2<Composer, Integer, Unit> $content;
        final /* synthetic */ String $tooltipDescription;

        public static /* synthetic */ Unit $r8$lambda$MYvKpKhT9PL7BCIFRgEQI2hxMjo(String r0, SemanticsPropertyReceiver r1) {
            return invoke$lambda$1$lambda$0(r0, r1);
        }

        AnonymousClass2(String r1, Function2<? super Composer, ? super Integer, Unit> r2) {
            this.$tooltipDescription = r1;
            this.$content = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            invoke((Composer) r1, ((Number) r2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer r8, int r9) {
            ComposerKt.sourceInformation(r8, "C146@5452L128,144@5389L235:BasicTooltip.kt#71ulvw");
            if ((r9 & 3) == 2) goto L5;
            boolean r0 = true;
        L7:
            if (r8.shouldExecute(r0, r9 & 1) == true) goto L9;
            r8.skipToGroupEnd();
            return;
        L9:
            if (ComposerKt.isTraceInProgress() == false) goto L11;
            ComposerKt.traceEventStart(916917707, r9, -1, "androidx.compose.foundation.TooltipPopup.<anonymous> (BasicTooltip.kt:144)");
        L11:
            Modifier r10 = Modifier.Companion;
            ComposerKt.sourceInformationMarkerStart(r8, 689623211, "CC(remember):BasicTooltip.kt#9igjgp");
            boolean r1 = r8.changed(this.$tooltipDescription);
            final String r2 = this.$tooltipDescription;
            Object r4 = r8.rememberedValue();
            if (r1 == false) goto L14;
        L15:
            r4 = new BasicTooltipKt$TooltipPopup$2$$ExternalSyntheticLambda0(r2);
            r8.updateRememberedValue(r4);
        L16:
            ComposerKt.sourceInformationMarkerEnd(r8);
            Modifier r11 = SemanticsModifierKt.semantics$default(r10, false, (Function1) r4, 1, null);
            Function2<Composer, Integer, Unit> r7 = this.$content;
            ComposerKt.sourceInformationMarkerStart(r8, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy r3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(r8, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int r5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r8, 0));
            CompositionLocalMap r6 = r8.getCurrentCompositionLocalMap();
            Modifier r12 = ComposedModifierKt.materializeModifier(r8, r11);
            Function0 r13 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(r8, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if ((r8.getApplier() instanceof Applier) == true) goto L19;
            ComposablesKt.invalidApplier();
        L19:
            r8.startReusableNode();
            if (r8.getInserting() == false) goto L22;
            r8.createNode(r13);
        L23:
            Composer r14 = Updater.constructor-impl(r8);
            Updater.set-impl(r14, r3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(r14, r6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 r15 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (r14.getInserting() == false) goto L26;
        L27:
            r14.updateRememberedValue(Integer.valueOf(r5));
            r14.apply(Integer.valueOf(r5), r15);
        L28:
            Updater.set-impl(r14, r12, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(r8, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance r16 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(r8, 1506788405, "C151@5605L9:BasicTooltip.kt#71ulvw");
            r7.invoke(r8, 0);
            ComposerKt.sourceInformationMarkerEnd(r8);
            ComposerKt.sourceInformationMarkerEnd(r8);
            r8.endNode();
            ComposerKt.sourceInformationMarkerEnd(r8);
            ComposerKt.sourceInformationMarkerEnd(r8);
            ComposerKt.sourceInformationMarkerEnd(r8);
            if (ComposerKt.isTraceInProgress() == false) goto L34;
            ComposerKt.traceEventEnd();
            return;
        L34:
            return;
        L26:
            if (Intrinsics.areEqual(r14.rememberedValue(), Integer.valueOf(r5)) == true) goto L28;
        L22:
            r8.useNode();
            goto L23
        L14:
            if (r4 != Composer.Companion.getEmpty()) goto L16;
        L5:
            r0 = false;
            goto L7
        }

        private static final Unit invoke$lambda$1$lambda$0(String r1, SemanticsPropertyReceiver r2) {
            SemanticsPropertiesKt.setLiveRegion-hR3wRGc(r2, LiveRegionMode.Companion.getAssertive-0phEisY());
            SemanticsPropertiesKt.setPaneTitle(r2, r1);
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$6bLKkNWmZFms7ppbmb7TmaqPqbE(PopupPositionProvider r0, Function2 r1, BasicTooltipState r2, Modifier r3, boolean r4, boolean r5, Function2 r6, int r7, int r8, Composer r9, int r10) {
        return BasicTooltipBox$lambda$4(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    public static /* synthetic */ Unit $r8$lambda$D54cWOn6xAOEv3VLVLsFXSbS2Xc(boolean r0, BasicTooltipState r1, Modifier r2, Function2 r3, int r4, int r5, Composer r6, int r7) {
        return WrappedAnchor$lambda$6(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ Unit $r8$lambda$F0R4q8XNVNjhlwBhsQycxDWwVyw(String r0, CoroutineScope r1, BasicTooltipState r2, SemanticsPropertyReceiver r3) {
        return anchorSemantics$lambda$11(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit $r8$lambda$Wi4tuf3903RBMSUkYyIIV3wyM2Q(PopupPositionProvider r0, BasicTooltipState r1, CoroutineScope r2, boolean r3, Function2 r4, int r5, Composer r6, int r7) {
        return TooltipPopup$lambda$9(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ Unit $r8$lambda$ZbhsDmhZI7jG903jWxxJn84HsnI(BasicTooltipState r0, CoroutineScope r1) {
        return TooltipPopup$lambda$8$lambda$7(r0, r1);
    }

    public static /* synthetic */ DisposableEffectResult $r8$lambda$ezAKXEALbNTAJsY7KmRN4gkCvoA(BasicTooltipState r0, DisposableEffectScope r1) {
        return BasicTooltipBox$lambda$3$lambda$2(r0, r1);
    }

    public static /* synthetic */ boolean $r8$lambda$ouGdeRlkFNJ62wrVqofjaX4dA4k(CoroutineScope r0, BasicTooltipState r1) {
        return anchorSemantics$lambda$11$lambda$10(r0, r1);
    }

    private static final Unit BasicTooltipBox$lambda$4(PopupPositionProvider r11, Function2 r12, BasicTooltipState r13, Modifier r14, boolean r15, boolean r16, Function2 r17, int r18, int r19, Composer r20, int r21) {
        BasicTooltipBox(r11, r12, r13, r14, r15, r16, r17, r20, RecomposeScopeImplKt.updateChangedFlags(r18 | 1), r19);
        return Unit.INSTANCE;
    }

    private static final Unit TooltipPopup$lambda$9(PopupPositionProvider r7, BasicTooltipState r8, CoroutineScope r9, boolean r10, Function2 r11, int r12, Composer r13, int r14) {
        TooltipPopup(r7, r8, r9, r10, r11, r13, RecomposeScopeImplKt.updateChangedFlags(r12 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit WrappedAnchor$lambda$6(boolean r7, BasicTooltipState r8, Modifier r9, Function2 r10, int r11, int r12, Composer r13, int r14) {
        WrappedAnchor(r7, r8, r9, r10, r13, RecomposeScopeImplKt.updateChangedFlags(r11 | 1), r12);
        return Unit.INSTANCE;
    }

    public static final void BasicTooltipBox(final PopupPositionProvider r19, final Function2<? super Composer, ? super Integer, Unit> r20, BasicTooltipState r21, Modifier r22, boolean r23, boolean r24, final Function2<? super Composer, ? super Integer, Unit> r25, Composer r26, final int r27, final int r28) {
        final BasicTooltipState r1 = r21;
        Composer r4 = r26.startRestartGroup(196062260);
        ComposerKt.sourceInformation(r4, "C(BasicTooltipBox)N(positionProvider,tooltip,state,modifier,focusable,enableUserInput,content)82@3723L24,83@3752L453,102@4235L35,102@4211L59:BasicTooltip.kt#71ulvw");
        if ((r28 & 1) == 0) goto L6;
        int r3 = r27 | 6;
    L14:
        if ((r28 & 2) == 0) goto L17;
        r3 = r3 | 48;
    L23:
        Function2<? super Composer, ? super Integer, Unit> r5 = r20;
    L25:
        if ((r28 & 4) == 0) goto L28;
        r3 = r3 | 384;
    L34:
        int r6 = r28 & 8;
        if (r6 == 0) goto L38;
        r3 = r3 | 3072;
    L44:
        Modifier r9 = r22;
    L45:
        int r10 = r28 & 16;
        if (r10 == 0) goto L49;
        r3 = r3 | 24576;
    L55:
        boolean r11 = r23;
    L56:
        int r12 = r28 & 32;
        if (r12 == 0) goto L60;
        r3 = r3 | 196608;
    L66:
        boolean r13 = r24;
    L68:
        if ((r28 & 64) == 0) goto L71;
        r3 = r3 | 1572864;
    L77:
        Function2<? super Composer, ? super Integer, Unit> r14 = r25;
    L78:
        int r15 = r3;
        boolean r17 = true;
        if ((599187 & r15) == 599186) goto L81;
        boolean r7 = true;
    L83:
        if (r4.shouldExecute(r7, r15 & 1) == false) goto L126;
        if (r6 == 0) goto L86;
        r9 = (Modifier) Modifier.Companion;
    L86:
        if (r10 == 0) goto L88;
        r11 = true;
    L89:
        if (r12 == 0) goto L92;
        r13 = true;
    L92:
        if (ComposerKt.isTraceInProgress() == false) goto L94;
        ComposerKt.traceEventStart(196062260, r15, -1, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.kt:81)");
    L94:
        ComposerKt.sourceInformationMarkerStart(r4, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(r4, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object r8 = r4.rememberedValue();
        if (r8 != Composer.Companion.getEmpty()) goto L97;
        r8 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, r4);
        r4.updateRememberedValue(r8);
    L97:
        CoroutineScope r16 = (CoroutineScope) r8;
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerStart(r4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        Modifier r18 = Modifier.Companion;
        MeasurePolicy r110 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int r111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r4, 0));
        CompositionLocalMap r112 = r4.getCurrentCompositionLocalMap();
        Modifier r29 = ComposedModifierKt.materializeModifier(r4, r18);
        Function0 r0 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if ((r4.getApplier() instanceof Applier) == true) goto L100;
        ComposablesKt.invalidApplier();
    L100:
        r4.startReusableNode();
        if (r4.getInserting() == false) goto L103;
        r4.createNode(r0);
    L104:
        Composer r2 = Updater.constructor-impl(r4);
        Updater.set-impl(r2, r110, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r2, r112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r30 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r2.getInserting() == false) goto L107;
    L108:
        r2.updateRememberedValue(Integer.valueOf(r111));
        r2.apply(Integer.valueOf(r111), r30);
    L109:
        Updater.set-impl(r2, r29, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScopeInstance r31 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r4, 1833338756, "C94@4037L162:BasicTooltip.kt#71ulvw");
        if (r21.isVisible() == false) goto L112;
        r4.startReplaceGroup(1833353604);
        ComposerKt.sourceInformation(r4, "85@3801L216");
        int r32 = r15 >> 3;
        boolean r113 = false;
        TooltipPopup(r19, r21, r16, r11, r5, r4, (((r15 & 14) | (r32 & 112)) | (r32 & 7168)) | ((r15 << 9) & 57344));
        r4 = r4;
        r4.endReplaceGroup();
    L113:
        int r33 = r15 >> 3;
        int r34 = ((((r15 >> 15) & 14) | (r33 & 112)) | (r33 & 896)) | ((r15 >> 9) & 7168);
        r1 = r21;
        Modifier r35 = r9;
        boolean r36 = r13;
        WrappedAnchor(r36, r1, r35, r14, r4, r34, 0);
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        r4.endNode();
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerStart(r4, -562702121, "CC(remember):BasicTooltip.kt#9igjgp");
        if ((r15 & 896) == 256) goto L117;
        r17 = r113;
    L117:
        Object r37 = r4.rememberedValue();
        if (r17 == false) goto L120;
    L121:
        r37 = new BasicTooltipKt$$ExternalSyntheticLambda4(r1);
        r4.updateRememberedValue(r37);
    L122:
        ComposerKt.sourceInformationMarkerEnd(r4);
        EffectsKt.DisposableEffect(r1, (Function1) r37, r4, (r15 >> 6) & 14);
        if (ComposerKt.isTraceInProgress() == false) goto L125;
        ComposerKt.traceEventEnd();
    L125:
        final boolean r38 = r36;
        r9 = r35;
    L127:
        final boolean r39 = r11;
        ScopeUpdateScope r114 = r4.endRestartGroup();
        if (r114 == null) goto L131;
        final BasicTooltipState r40 = r1;
        final Modifier r41 = r9;
        r114.updateScope(new BasicTooltipKt$$ExternalSyntheticLambda5(r19, r20, r40, r41, r39, r38, r25, r27, r28));
        return;
    L131:
        return;
    L120:
        if (r37 != Composer.Companion.getEmpty()) goto L122;
    L112:
        r113 = false;
        r4.startReplaceGroup(1833584244);
        r4.endReplaceGroup();
        goto L113
    L107:
        if (Intrinsics.areEqual(r2.rememberedValue(), Integer.valueOf(r111)) == true) goto L109;
    L103:
        r4.useNode();
        goto L104
    L88:
        r11 = r11;
        goto L89
    L126:
        r4.skipToGroupEnd();
        r38 = r13;
        goto L127
    L81:
        r7 = false;
        goto L83
    L71:
        if ((r27 & 1572864) != 0) goto L77;
        r14 = r25;
        if (r4.changedInstance(r14) == false) goto L75;
        int r115 = 1048576;
    L76:
        r3 = r3 | r115;
        goto L78
    L75:
        r115 = 524288;
        goto L76
    L60:
        if ((196608 & r27) != 0) goto L66;
        r13 = r24;
        if (r4.changed(r13) == false) goto L64;
        int r116 = 131072;
    L65:
        r3 = r3 | r116;
        goto L68
    L64:
        r116 = 65536;
        goto L65
    L49:
        if ((r27 & 24576) != 0) goto L55;
        r11 = r23;
        if (r4.changed(r11) == false) goto L53;
        int r117 = 16384;
    L54:
        r3 = r3 | r117;
        goto L56
    L53:
        r117 = 8192;
        goto L54
    L38:
        if ((r27 & 3072) != 0) goto L44;
        r9 = r22;
        if (r4.changed(r9) == false) goto L42;
        int r118 = 2048;
    L43:
        r3 = r3 | r118;
        goto L45
    L42:
        r118 = 1024;
        goto L43
    L28:
        if ((r27 & 384) != 0) goto L34;
        if (r4.changed(r1) == false) goto L32;
        int r42 = 256;
    L33:
        r3 = r3 | r42;
        goto L34
    L32:
        r42 = 128;
        goto L33
    L17:
        if ((r27 & 48) != 0) goto L23;
        r5 = r20;
        if (r4.changedInstance(r5) == false) goto L21;
        int r43 = 32;
    L22:
        r3 = r3 | r43;
        goto L25
    L21:
        r43 = 16;
        goto L22
    L6:
        if ((r27 & 6) == 0) goto L8;
        r3 = r27;
        goto L14
    L8:
        if (r4.changed(r19) == false) goto L10;
        int r44 = 4;
    L11:
        r3 = r44 | r27;
        goto L14
    L10:
        r44 = 2;
        goto L11
    }

    private static final void WrappedAnchor(final boolean r8, final BasicTooltipState r9, Modifier r10, final Function2<? super Composer, ? super Integer, Unit> r11, Composer r12, final int r13, final int r14) {
        Composer r15 = r12.startRestartGroup(1381511093);
        ComposerKt.sourceInformation(r15, "C(WrappedAnchor)N(enableUserInput,state,modifier,content)113@4506L24,114@4576L7,115@4588L212:BasicTooltip.kt#71ulvw");
        if ((r14 & 1) == 0) goto L6;
        int r1 = r13 | 6;
    L14:
        if ((r14 & 2) == 0) goto L17;
        r1 = r1 | 48;
    L23:
        int r2 = r14 & 4;
        if (r2 == 0) goto L27;
        r1 = r1 | 384;
    L34:
        if ((r14 & 8) == 0) goto L37;
        r1 = r1 | 3072;
    L44:
        if ((r1 & 1171) == 1170) goto L46;
        boolean r3 = true;
    L48:
        if (r15.shouldExecute(r3, r1 & 1) == false) goto L72;
        if (r2 == 0) goto L52;
        r10 = (Modifier) Modifier.Companion;
    L52:
        if (ComposerKt.isTraceInProgress() == false) goto L54;
        ComposerKt.traceEventStart(1381511093, r1, -1, "androidx.compose.foundation.WrappedAnchor (BasicTooltip.kt:112)");
    L54:
        ComposerKt.sourceInformationMarkerStart(r15, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(r15, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object r0 = r15.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L57;
        r0 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, r15);
        r15.updateRememberedValue(r0);
    L57:
        ComposerKt.sourceInformationMarkerEnd(r15);
        ComposerKt.sourceInformationMarkerEnd(r15);
        String r4 = BasicTooltipStrings.INSTANCE.label(r15, 6);
        Modifier r5 = anchorSemantics(handleGestures(r10, r8, r9), r4, r8, r9, (CoroutineScope) r0);
        ComposerKt.sourceInformationMarkerStart(r15, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        MeasurePolicy r6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r15, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int r7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r15, 0));
        CompositionLocalMap r16 = r15.getCurrentCompositionLocalMap();
        Modifier r17 = ComposedModifierKt.materializeModifier(r15, r5);
        Function0 r18 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r15, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if ((r15.getApplier() instanceof Applier) == true) goto L60;
        ComposablesKt.invalidApplier();
    L60:
        r15.startReusableNode();
        if (r15.getInserting() == false) goto L63;
        r15.createNode(r18);
    L64:
        Composer r19 = Updater.constructor-impl(r15);
        Updater.set-impl(r19, r6, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r19, r16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r20 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r19.getInserting() == false) goto L67;
    L68:
        r19.updateRememberedValue(Integer.valueOf(r7));
        r19.apply(Integer.valueOf(r7), r20);
    L69:
        Updater.set-impl(r19, r17, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r15, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScopeInstance r21 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r15, -529306613, "C121@4785L9:BasicTooltip.kt#71ulvw");
        r11.invoke(r15, Integer.valueOf((r1 >> 9) & 14));
        ComposerKt.sourceInformationMarkerEnd(r15);
        ComposerKt.sourceInformationMarkerEnd(r15);
        r15.endNode();
        ComposerKt.sourceInformationMarkerEnd(r15);
        ComposerKt.sourceInformationMarkerEnd(r15);
        ComposerKt.sourceInformationMarkerEnd(r15);
        if (ComposerKt.isTraceInProgress() == false) goto L73;
        ComposerKt.traceEventEnd();
    L73:
        final Modifier r22 = r10;
        ScopeUpdateScope r110 = r15.endRestartGroup();
        if (r110 == null) goto L77;
        r110.updateScope(new BasicTooltipKt$$ExternalSyntheticLambda3(r8, r9, r22, r11, r13, r14));
        return;
    L77:
        return;
    L67:
        if (Intrinsics.areEqual(r19.rememberedValue(), Integer.valueOf(r7)) == true) goto L69;
    L63:
        r15.useNode();
        goto L64
    L72:
        r15.skipToGroupEnd();
        goto L73
    L46:
        r3 = false;
        goto L48
    L37:
        if ((r13 & 3072) != 0) goto L44;
        if (r15.changedInstance(r11) == false) goto L41;
        int r23 = 2048;
    L42:
        r1 = r1 | r23;
        goto L44
    L41:
        r23 = 1024;
        goto L42
    L27:
        if ((r13 & 384) != 0) goto L34;
        if (r15.changed(r10) == false) goto L31;
        int r24 = 256;
    L32:
        r1 = r1 | r24;
        goto L34
    L31:
        r24 = 128;
        goto L32
    L17:
        if ((r13 & 48) != 0) goto L23;
        if (r15.changed(r9) == false) goto L21;
        int r25 = 32;
    L22:
        r1 = r1 | r25;
        goto L23
    L21:
        r25 = 16;
        goto L22
    L6:
        if ((r13 & 6) == 0) goto L8;
        r1 = r13;
        goto L14
    L8:
        if (r15.changed(r8) == false) goto L10;
        int r26 = 4;
    L11:
        r1 = r26 | r13;
        goto L14
    L10:
        r26 = 2;
        goto L11
    }

    private static final void TooltipPopup(final PopupPositionProvider r19, final BasicTooltipState r20, final CoroutineScope r21, final boolean r22, final Function2<? super Composer, ? super Integer, Unit> r23, Composer r24, final int r25) {
        Composer r11 = r24.startRestartGroup(-1882542163);
        ComposerKt.sourceInformation(r11, "C(TooltipPopup)N(positionProvider,state,scope,focusable,content)134@5099L13,137@5201L109,143@5379L251,135@5117L513:BasicTooltip.kt#71ulvw");
        if ((r25 & 6) != 0) goto L9;
        PopupPositionProvider r1 = r19;
        if (r11.changed(r1) == false) goto L7;
        int r4 = 4;
    L8:
        int r5 = r4 | r25;
    L11:
        if ((r25 & 48) != 0) goto L18;
        if (r11.changed(r20) == false) goto L15;
        int r7 = 32;
    L16:
        r5 = r5 | r7;
        goto L18
    L15:
        r7 = 16;
    L18:
        if ((r25 & 384) != 0) goto L25;
        if (r11.changedInstance(r21) == false) goto L22;
        int r8 = 256;
    L23:
        r5 = r5 | r8;
        goto L25
    L22:
        r8 = 128;
    L25:
        if ((r25 & 3072) != 0) goto L32;
        if (r11.changed(r22) == false) goto L29;
        int r9 = 2048;
    L30:
        r5 = r5 | r9;
        goto L32
    L29:
        r9 = 1024;
    L32:
        if ((r25 & 24576) == 0) goto L34;
    L38:
        boolean r10 = false;
        if ((r5 & 9363) == 9362) goto L41;
        boolean r12 = true;
    L43:
        if (r11.shouldExecute(r12, r5 & 1) == true) goto L45;
        r11.skipToGroupEnd();
    L59:
        ScopeUpdateScope r13 = r11.endRestartGroup();
        if (r13 == null) goto L63;
        r13.updateScope(new BasicTooltipKt$$ExternalSyntheticLambda2(r19, r20, r21, r22, r23, r25));
        return;
    L63:
        return;
    L45:
        if (ComposerKt.isTraceInProgress() == false) goto L47;
        ComposerKt.traceEventStart(-1882542163, r5, -1, "androidx.compose.foundation.TooltipPopup (BasicTooltip.kt:133)");
    L47:
        String r0 = BasicTooltipStrings.INSTANCE.description(r11, 6);
        ComposerKt.sourceInformationMarkerStart(r11, -941774214, "CC(remember):BasicTooltip.kt#9igjgp");
        if ((r5 & 112) != 32) goto L50;
        r10 = true;
    L50:
        boolean r14 = r11.changedInstance(r21) | r10;
        Object r15 = r11.rememberedValue();
        if (r14 == false) goto L53;
    L54:
        r15 = new BasicTooltipKt$$ExternalSyntheticLambda1(r20, r21);
        r11.updateRememberedValue(r15);
    L55:
        ComposerKt.sourceInformationMarkerEnd(r11);
        AndroidPopup_androidKt.Popup(r1, (Function0) r15, new PopupProperties(r22, false, false, false, 14, null), ComposableLambdaKt.rememberComposableLambda(916917707, true, new AnonymousClass2(r0, r23), r11, 54), r11, (r5 & 14) | 3072, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L59;
        ComposerKt.traceEventEnd();
        goto L59
    L53:
        if (r15 != Composer.Companion.getEmpty()) goto L55;
    L41:
        r12 = false;
        goto L43
    L34:
        if (r11.changedInstance(r23) == false) goto L36;
        int r16 = 16384;
    L37:
        r5 = r5 | r16;
        goto L38
    L36:
        r16 = 8192;
        goto L37
    L7:
        r4 = 2;
        goto L8
    L9:
        r1 = r19;
        r5 = r25;
        goto L11
    }

    private static final Unit TooltipPopup$lambda$8$lambda$7(BasicTooltipState r8, CoroutineScope r9) {
        if (r8.isVisible() == false) goto L6;
        BuildersKt.launch$default(r9, null, null, new BasicTooltipKt$TooltipPopup$1$1$1(r8, null), 3, null);
    L6:
        return Unit.INSTANCE;
    }

    private static final Modifier handleGestures(Modifier r0, boolean r1, final BasicTooltipState r2) {
        if (r1 == true) goto L4;
        return r0;
    L4:
        return SuspendingPointerInputFilterKt.pointerInput(SuspendingPointerInputFilterKt.pointerInput(r0, r2, new AnonymousClass1(r2)), r2, new C01022(r2));
    }

    private static final Modifier anchorSemantics(Modifier r0, final String r1, boolean r2, final BasicTooltipState r3, final CoroutineScope r4) {
        if (r2 == true) goto L4;
        return r0;
    L4:
        return SemanticsModifierKt.semantics(r0, true, new BasicTooltipKt$$ExternalSyntheticLambda6(r1, r4, r3));
    }

    private static final Unit anchorSemantics$lambda$11(String r1, final CoroutineScope r2, final BasicTooltipState r3, SemanticsPropertyReceiver r4) {
        SemanticsPropertiesKt.onLongClick(r4, r1, new BasicTooltipKt$$ExternalSyntheticLambda0(r2, r3));
        return Unit.INSTANCE;
    }

    private static final boolean anchorSemantics$lambda$11$lambda$10(CoroutineScope r8, BasicTooltipState r9) {
        BuildersKt.launch$default(r8, null, null, new BasicTooltipKt$anchorSemantics$1$1$1(r9, null), 3, null);
        return true;
    }

    public static final BasicTooltipState rememberBasicTooltipState(boolean r4, boolean r5, MutatorMutex r6, Composer r7, int r8, int r9) {
        ComposerKt.sourceInformationMarkerStart(r7, 1123859613, "C(rememberBasicTooltipState)N(initialIsVisible,isPersistent,mutatorMutex)245@9396L216:BasicTooltip.kt#71ulvw");
        boolean r2 = false;
        if ((r9 & 1) == 0) goto L6;
        r4 = false;
    L6:
        if ((r9 & 2) == 0) goto L9;
        r5 = true;
    L9:
        if ((r9 & 4) == 0) goto L12;
        r6 = BasicTooltipDefaults.INSTANCE.getGlobalMutatorMutex();
    L12:
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventStart(1123859613, r8, -1, "androidx.compose.foundation.rememberBasicTooltipState (BasicTooltip.kt:245)");
    L14:
        ComposerKt.sourceInformationMarkerStart(r7, 1992304821, "CC(remember):BasicTooltip.kt#9igjgp");
        if (((r8 & 112) ^ 48) <= 32) goto L19;
        if (r7.changed(r5) == false) goto L19;
    L20:
        boolean r10 = true;
    L23:
        if (((r8 & 896) ^ 384) <= 256) goto L27;
        if (r7.changed(r6) == false) goto L27;
    L28:
        r2 = true;
    L29:
        boolean r11 = r10 | r2;
        Object r12 = r7.rememberedValue();
        if (r11 == false) goto L32;
    L33:
        r12 = new BasicTooltipStateImpl(r4, r5, r6);
        r7.updateRememberedValue(r12);
    L34:
        BasicTooltipStateImpl r13 = (BasicTooltipStateImpl) r12;
        ComposerKt.sourceInformationMarkerEnd(r7);
        if (ComposerKt.isTraceInProgress() == false) goto L37;
        ComposerKt.traceEventEnd();
    L37:
        ComposerKt.sourceInformationMarkerEnd(r7);
        return r13;
    L32:
        if (r12 != Composer.Companion.getEmpty()) goto L34;
    L27:
        if ((r8 & 384) != 256) goto L29;
    L19:
        if ((r8 & 48) == 32) goto L20;
        r10 = false;
        goto L23
    }

    public static /* synthetic */ BasicTooltipState BasicTooltipState$default(boolean r0, boolean r1, MutatorMutex r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r0 = false;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r1 = true;
    L9:
        if ((r3 & 4) == 0) goto L12;
        r2 = BasicTooltipDefaults.INSTANCE.getGlobalMutatorMutex();
    L12:
        return BasicTooltipState(r0, r1, r2);
    }

    public static final BasicTooltipState BasicTooltipState(boolean r1, boolean r2, MutatorMutex r3) {
        return new BasicTooltipStateImpl(r1, r2, r3);
    }

    private static final DisposableEffectResult BasicTooltipBox$lambda$3$lambda$2(final BasicTooltipState r0, DisposableEffectScope r1) {
        return new BasicTooltipKt$BasicTooltipBox$lambda$3$lambda$2$$inlined$onDispose$1(r0);
    }
}
