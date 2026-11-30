package androidx.compose.foundation.text.contextmenu.provider;

import androidx.autofill.HintConstants;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BasicTextContextMenuProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0088\u0001\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032V\u0010\u0005\u001aR\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u00102\u0011\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u0010H\u0001¢\u0006\u0002\u0010\u0012\u001a\u0090\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032V\u0010\u0005\u001aR\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u00102\u0011\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u0010H\u0001¢\u0006\u0002\u0010\u0015\u001ae\u0010\u0016\u001a\u00020\u00172V\u0010\u0005\u001aR\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u0010H\u0001¢\u0006\u0002\u0010\u0018¨\u0006\u0019²\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\u000eX\u008a\u008e\u0002"}, d2 = {"ProvideBasicTextContextMenu", "", "providableCompositionLocal", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/foundation/text/contextmenu/provider/TextContextMenuProvider;", "contextMenu", "Lkotlin/Function3;", "Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuSession;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "session", "Landroidx/compose/foundation/text/contextmenu/provider/TextContextMenuDataProvider;", "dataProvider", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "anchorLayoutCoordinates", "Landroidx/compose/runtime/Composable;", "content", "(Landroidx/compose/runtime/ProvidableCompositionLocal;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/ProvidableCompositionLocal;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "basicTextContextMenuProvider", "Landroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProvider;", "(Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProvider;", "foundation_release", "layoutCoordinates"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BasicTextContextMenuProviderKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProviderKt$ProvideBasicTextContextMenu$2, reason: invalid class name */
    /* JADX INFO: compiled from: BasicTextContextMenuProvider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function2<Composer, Integer, Unit> $content;
        final /* synthetic */ MutableState<LayoutCoordinates> $layoutCoordinates$delegate;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ BasicTextContextMenuProvider $provider;

        public static /* synthetic */ LayoutCoordinates $r8$lambda$05ukF9Ki5qUTk28MjAfIa_J0nBM(MutableState r0) {
            return invoke$lambda$4$lambda$3$lambda$2(r0);
        }

        public static /* synthetic */ Unit $r8$lambda$9xIsuEv4yEgQn8rKCiK0DZZ4pXw(MutableState r0, LayoutCoordinates r1) {
            return invoke$lambda$1$lambda$0(r0, r1);
        }

        AnonymousClass2(Modifier r1, MutableState<LayoutCoordinates> r2, Function2<? super Composer, ? super Integer, Unit> r3, BasicTextContextMenuProvider r4) {
            this.$modifier = r1;
            this.$layoutCoordinates$delegate = r2;
            this.$content = r3;
            this.$provider = r4;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            invoke((Composer) r1, ((Number) r2).intValue());
            return Unit.INSTANCE;
        }

        private static final Unit invoke$lambda$1$lambda$0(MutableState r0, LayoutCoordinates r1) {
            BasicTextContextMenuProviderKt.access$ProvideBasicTextContextMenu$lambda$3(r0, r1);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer r11, int r12) {
            ComposerKt.sourceInformation(r11, "C89@3863L26,87@3761L254:BasicTextContextMenuProvider.kt#qzx0zs");
            if ((r12 & 3) == 2) goto L5;
            boolean r0 = true;
        L7:
            if (r11.shouldExecute(r0, r12 & 1) == true) goto L9;
            r11.skipToGroupEnd();
            return;
        L9:
            if (ComposerKt.isTraceInProgress() == false) goto L11;
            ComposerKt.traceEventStart(274270255, r12, -1, "androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu.<anonymous> (BasicTextContextMenuProvider.kt:87)");
        L11:
            Modifier r13 = this.$modifier;
            ComposerKt.sourceInformationMarkerStart(r11, 1580713609, "CC(remember):BasicTextContextMenuProvider.kt#9igjgp");
            final MutableState<LayoutCoordinates> r1 = this.$layoutCoordinates$delegate;
            Object r4 = r11.rememberedValue();
            if (r4 != Composer.Companion.getEmpty()) goto L14;
            r4 = new BasicTextContextMenuProviderKt$ProvideBasicTextContextMenu$2$$ExternalSyntheticLambda0(r1);
            r11.updateRememberedValue(r4);
        L14:
            ComposerKt.sourceInformationMarkerEnd(r11);
            Modifier r14 = OnGloballyPositionedModifierKt.onGloballyPositioned(r13, (Function1) r4);
            Function2<Composer, Integer, Unit> r2 = this.$content;
            BasicTextContextMenuProvider r5 = this.$provider;
            final MutableState<LayoutCoordinates> r10 = this.$layoutCoordinates$delegate;
            ComposerKt.sourceInformationMarkerStart(r11, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy r3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), true);
            ComposerKt.sourceInformationMarkerStart(r11, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int r6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r11, 0));
            CompositionLocalMap r7 = r11.getCurrentCompositionLocalMap();
            Modifier r15 = ComposedModifierKt.materializeModifier(r11, r14);
            Function0 r8 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(r11, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if ((r11.getApplier() instanceof Applier) == true) goto L17;
            ComposablesKt.invalidApplier();
        L17:
            r11.startReusableNode();
            if (r11.getInserting() == false) goto L20;
            r11.createNode(r8);
        L21:
            Composer r9 = Updater.constructor-impl(r11);
            Updater.set-impl(r9, r3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(r9, r7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 r16 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (r9.getInserting() == false) goto L24;
        L25:
            r9.updateRememberedValue(Integer.valueOf(r6));
            r9.apply(Integer.valueOf(r6), r16);
        L26:
            Updater.set-impl(r9, r15, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(r11, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance r17 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(r11, -733481004, "C91@3915L9,92@3958L47,92@3946L59:BasicTextContextMenuProvider.kt#qzx0zs");
            r2.invoke(r11, 0);
            ComposerKt.sourceInformationMarkerStart(r11, 669077316, "CC(remember):BasicTextContextMenuProvider.kt#9igjgp");
            Object r18 = r11.rememberedValue();
            if (r18 != Composer.Companion.getEmpty()) goto L29;
            r18 = new BasicTextContextMenuProviderKt$ProvideBasicTextContextMenu$2$$ExternalSyntheticLambda1(r10);
            r11.updateRememberedValue(r18);
        L29:
            ComposerKt.sourceInformationMarkerEnd(r11);
            r5.ContextMenu((Function0) r18, r11, 6);
            ComposerKt.sourceInformationMarkerEnd(r11);
            ComposerKt.sourceInformationMarkerEnd(r11);
            r11.endNode();
            ComposerKt.sourceInformationMarkerEnd(r11);
            ComposerKt.sourceInformationMarkerEnd(r11);
            ComposerKt.sourceInformationMarkerEnd(r11);
            if (ComposerKt.isTraceInProgress() == false) goto L35;
            ComposerKt.traceEventEnd();
            return;
        L35:
            return;
        L24:
            if (Intrinsics.areEqual(r9.rememberedValue(), Integer.valueOf(r6)) == true) goto L26;
        L20:
            r11.useNode();
            goto L21
        L5:
            r0 = false;
            goto L7
        }

        private static final LayoutCoordinates invoke$lambda$4$lambda$3$lambda$2(MutableState r0) {
            LayoutCoordinates r1 = BasicTextContextMenuProviderKt.access$ProvideBasicTextContextMenu$lambda$2(r0);
            if (r1 == null) goto L5;
            return r1;
        L5:
            InlineClassHelperKt.throwIllegalStateExceptionForNullCheck("Required value was null.");
            throw new KotlinNothingValueException();
        }
    }

    public static /* synthetic */ Unit $r8$lambda$PrU9vEVxms4h0_hecWXwKWvFU_E(Modifier r0, ProvidableCompositionLocal r1, Function5 r2, Function2 r3, int r4, Composer r5, int r6) {
        return ProvideBasicTextContextMenu$lambda$4(r0, r1, r2, r3, r4, r5, r6);
    }

    /* JADX INFO: renamed from: $r8$lambda$r1ILuPOJ-4e5aQPgnhzqAD7QJkY, reason: not valid java name */
    public static /* synthetic */ Unit m1697$r8$lambda$r1ILuPOJ4e5aQPgnhzqAD7QJkY(ProvidableCompositionLocal r0, Function5 r1, Function2 r2, int r3, Composer r4, int r5) {
        return ProvideBasicTextContextMenu$lambda$0(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ DisposableEffectResult $r8$lambda$rgA3Y6wddNT8PrbKvmuMNCFU6CQ(BasicTextContextMenuProvider r0, DisposableEffectScope r1) {
        return basicTextContextMenuProvider$lambda$8$lambda$7(r0, r1);
    }

    private static final Unit ProvideBasicTextContextMenu$lambda$0(ProvidableCompositionLocal r0, Function5 r1, Function2 r2, int r3, Composer r4, int r5) {
        ProvideBasicTextContextMenu(r0, r1, r2, r4, RecomposeScopeImplKt.updateChangedFlags(r3 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit ProvideBasicTextContextMenu$lambda$4(Modifier r6, ProvidableCompositionLocal r7, Function5 r8, Function2 r9, int r10, Composer r11, int r12) {
        ProvideBasicTextContextMenu(r6, r7, r8, r9, r11, RecomposeScopeImplKt.updateChangedFlags(r10 | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ LayoutCoordinates access$ProvideBasicTextContextMenu$lambda$2(MutableState r0) {
        return ProvideBasicTextContextMenu$lambda$2(r0);
    }

    public static final /* synthetic */ void access$ProvideBasicTextContextMenu$lambda$3(MutableState r0, LayoutCoordinates r1) {
        ProvideBasicTextContextMenu$lambda$3(r0, r1);
    }

    public static final void ProvideBasicTextContextMenu(ProvidableCompositionLocal<TextContextMenuProvider> r7, Function5<? super TextContextMenuSession, ? super TextContextMenuDataProvider, ? super Function0<? extends LayoutCoordinates>, ? super Composer, ? super Integer, Unit> r8, Function2<? super Composer, ? super Integer, Unit> r9, Composer r10, final int r11) {
        Composer r5 = r10.startRestartGroup(2072681886);
        ComposerKt.sourceInformation(r5, "C(ProvideBasicTextContextMenu)N(providableCompositionLocal,contextMenu,content)65@2975L87:BasicTextContextMenuProvider.kt#qzx0zs");
        if ((r11 & 6) == 0) goto L5;
        int r12 = r11;
    L11:
        if ((r11 & 48) != 0) goto L18;
        if (r5.changedInstance(r8) == false) goto L15;
        int r1 = 32;
    L16:
        r12 = r12 | r1;
        goto L18
    L15:
        r1 = 16;
    L18:
        if ((r11 & 384) != 0) goto L25;
        if (r5.changedInstance(r9) == false) goto L22;
        int r2 = 256;
    L23:
        r12 = r12 | r2;
        goto L25
    L22:
        r2 = 128;
    L25:
        if ((r12 & 147) == 146) goto L27;
        boolean r3 = true;
    L29:
        if (r5.shouldExecute(r3, r12 & 1) == true) goto L31;
        final ProvidableCompositionLocal<TextContextMenuProvider> r4 = r7;
        final Function5<? super TextContextMenuSession, ? super TextContextMenuDataProvider, ? super Function0<? extends LayoutCoordinates>, ? super Composer, ? super Integer, Unit> r6 = r8;
        final Function2<? super Composer, ? super Integer, Unit> r13 = r9;
        r5.skipToGroupEnd();
    L37:
        ScopeUpdateScope r14 = r5.endRestartGroup();
        if (r14 == null) goto L41;
        r14.updateScope(new BasicTextContextMenuProviderKt$$ExternalSyntheticLambda0(r4, r6, r13, r11));
        return;
    L41:
        return;
    L31:
        if (ComposerKt.isTraceInProgress() == false) goto L33;
        ComposerKt.traceEventStart(2072681886, r12, -1, "androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu (BasicTextContextMenuProvider.kt:64)");
    L33:
        Modifier r15 = Modifier.Companion;
        int r16 = r12 << 3;
        int r17 = (((r16 & 112) | 6) | (r16 & 896)) | (r16 & 7168);
        r4 = r7;
        r6 = r8;
        r13 = r9;
        ProvideBasicTextContextMenu(r15, r4, r6, r13, r5, r17);
        if (ComposerKt.isTraceInProgress() == false) goto L37;
        ComposerKt.traceEventEnd();
        goto L37
    L27:
        r3 = false;
        goto L29
    L5:
        if (r5.changed(r7) == false) goto L7;
        int r18 = 4;
    L8:
        r12 = r18 | r11;
        goto L11
    L7:
        r18 = 2;
        goto L8
    }

    public static final void ProvideBasicTextContextMenu(final Modifier r6, final ProvidableCompositionLocal<TextContextMenuProvider> r7, final Function5<? super TextContextMenuSession, ? super TextContextMenuDataProvider, ? super Function0<? extends LayoutCoordinates>, ? super Composer, ? super Integer, Unit> r8, final Function2<? super Composer, ? super Integer, Unit> r9, Composer r10, final int r11) {
        Composer r12 = r10.startRestartGroup(-714464401);
        ComposerKt.sourceInformation(r12, "C(ProvideBasicTextContextMenu)N(modifier,providableCompositionLocal,contextMenu,content)81@3548L65,85@3634L41,86@3751L270,86@3680L341:BasicTextContextMenuProvider.kt#qzx0zs");
        if ((r11 & 6) == 0) goto L5;
        int r1 = r11;
    L11:
        if ((r11 & 48) != 0) goto L18;
        if (r12.changed(r7) == false) goto L15;
        int r2 = 32;
    L16:
        r1 = r1 | r2;
        goto L18
    L15:
        r2 = 16;
    L18:
        if ((r11 & 384) != 0) goto L25;
        if (r12.changedInstance(r8) == false) goto L22;
        int r3 = 256;
    L23:
        r1 = r1 | r3;
        goto L25
    L22:
        r3 = 128;
    L25:
        if ((r11 & 3072) != 0) goto L32;
        if (r12.changedInstance(r9) == false) goto L29;
        int r4 = 2048;
    L30:
        r1 = r1 | r4;
        goto L32
    L29:
        r4 = 1024;
    L32:
        if ((r1 & 1171) == 1170) goto L34;
        boolean r5 = true;
    L36:
        if (r12.shouldExecute(r5, r1 & 1) == true) goto L38;
        r12.skipToGroupEnd();
    L47:
        ScopeUpdateScope r13 = r12.endRestartGroup();
        if (r13 == null) goto L51;
        r13.updateScope(new BasicTextContextMenuProviderKt$$ExternalSyntheticLambda2(r6, r7, r8, r9, r11));
        return;
    L51:
        return;
    L38:
        if (ComposerKt.isTraceInProgress() == false) goto L40;
        ComposerKt.traceEventStart(-714464401, r1, -1, "androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu (BasicTextContextMenuProvider.kt:80)");
    L40:
        ComposerKt.sourceInformationMarkerStart(r12, 594493488, "CC(remember):BasicTextContextMenuProvider.kt#9igjgp");
        Object r0 = r12.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L43;
        r0 = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.neverEqualPolicy());
        r12.updateRememberedValue(r0);
    L43:
        ComposerKt.sourceInformationMarkerEnd(r12);
        BasicTextContextMenuProvider r14 = basicTextContextMenuProvider(r8, r12, (r1 >> 6) & 14);
        CompositionLocalKt.CompositionLocalProvider(r7.provides(r14), ComposableLambdaKt.rememberComposableLambda(274270255, true, new AnonymousClass2(r6, (MutableState) r0, r9, r14), r12, 54), r12, ProvidedValue.$stable | 48);
        if (ComposerKt.isTraceInProgress() == false) goto L47;
        ComposerKt.traceEventEnd();
        goto L47
    L34:
        r5 = false;
        goto L36
    L5:
        if (r12.changed(r6) == false) goto L7;
        int r15 = 4;
    L8:
        r1 = r15 | r11;
        goto L11
    L7:
        r15 = 2;
        goto L8
    }

    private static final LayoutCoordinates ProvideBasicTextContextMenu$lambda$2(MutableState<LayoutCoordinates> r0) {
        return (LayoutCoordinates) ((State) r0).getValue();
    }

    public static final BasicTextContextMenuProvider basicTextContextMenuProvider(Function5<? super TextContextMenuSession, ? super TextContextMenuDataProvider, ? super Function0<? extends LayoutCoordinates>, ? super Composer, ? super Integer, Unit> r4, Composer r5, int r6) {
        ComposerKt.sourceInformationMarkerStart(r5, 100861460, "C(basicTextContextMenuProvider)N(contextMenu)107@4360L67,108@4459L35,108@4432L62:BasicTextContextMenuProvider.kt#qzx0zs");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(100861460, r6, -1, "androidx.compose.foundation.text.contextmenu.provider.basicTextContextMenuProvider (BasicTextContextMenuProvider.kt:106)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r5, -1856373961, "CC(remember):BasicTextContextMenuProvider.kt#9igjgp");
        if (((r6 & 14) ^ 6) <= 4) goto L10;
        if (r5.changed(r4) == false) goto L10;
    L11:
        boolean r7 = true;
    L13:
        Object r0 = r5.rememberedValue();
        if (r7 == false) goto L16;
    L17:
        r0 = new BasicTextContextMenuProvider(r4);
        r5.updateRememberedValue(r0);
    L18:
        final BasicTextContextMenuProvider r1 = (BasicTextContextMenuProvider) r0;
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerStart(r5, -1856370825, "CC(remember):BasicTextContextMenuProvider.kt#9igjgp");
        boolean r8 = r5.changed(r1);
        Object r9 = r5.rememberedValue();
        if (r8 == false) goto L21;
    L22:
        r9 = new BasicTextContextMenuProviderKt$$ExternalSyntheticLambda1(r1);
        r5.updateRememberedValue(r9);
    L23:
        ComposerKt.sourceInformationMarkerEnd(r5);
        EffectsKt.DisposableEffect(r1, (Function1) r9, r5, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L26;
        ComposerKt.traceEventEnd();
    L26:
        ComposerKt.sourceInformationMarkerEnd(r5);
        return r1;
    L21:
        if (r9 != Composer.Companion.getEmpty()) goto L23;
    L16:
        if (r0 != Composer.Companion.getEmpty()) goto L18;
    L10:
        if ((r6 & 6) == 4) goto L11;
        r7 = false;
        goto L13
    }

    private static final void ProvideBasicTextContextMenu$lambda$3(MutableState<LayoutCoordinates> r0, LayoutCoordinates r1) {
        r0.setValue(r1);
    }

    private static final DisposableEffectResult basicTextContextMenuProvider$lambda$8$lambda$7(final BasicTextContextMenuProvider r0, DisposableEffectScope r1) {
        return new BasicTextContextMenuProviderKt$basicTextContextMenuProvider$lambda$8$lambda$7$$inlined$onDispose$1(r0);
    }
}
