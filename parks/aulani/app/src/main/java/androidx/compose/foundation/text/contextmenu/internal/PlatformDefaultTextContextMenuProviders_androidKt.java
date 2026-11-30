package androidx.compose.foundation.text.contextmenu.internal;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProviderKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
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
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformDefaultTextContextMenuProviders.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u001a*\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0001¢\u0006\u0002\u0010\u0007\u001a(\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0003¢\u0006\u0002\u0010\t¨\u0006\n²\u0006\f\u0010\u000b\u001a\u0004\u0018\u00010\fX\u008a\u008e\u0002"}, d2 = {"ProvideDefaultPlatformTextContextMenuProviders", "", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "ProvideBothDefaultProviders", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "foundation_release", "layoutCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PlatformDefaultTextContextMenuProviders_androidKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.text.contextmenu.internal.PlatformDefaultTextContextMenuProviders_androidKt$ProvideBothDefaultProviders$1, reason: invalid class name */
    /* JADX INFO: compiled from: PlatformDefaultTextContextMenuProviders.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function2<Composer, Integer, Unit> $content;
        final /* synthetic */ BasicTextContextMenuProvider $dropdownProvider;
        final /* synthetic */ MutableState<LayoutCoordinates> $layoutCoordinates$delegate;
        final /* synthetic */ Function0<LayoutCoordinates> $layoutCoordinatesBlock;
        final /* synthetic */ Modifier $modifier;

        /* JADX INFO: renamed from: $r8$lambda$lKuBr4_-GdSHvtWW9KIo_Cm9f9M, reason: not valid java name */
        public static /* synthetic */ Unit m1680$r8$lambda$lKuBr4_GdSHvtWW9KIo_Cm9f9M(MutableState r0, LayoutCoordinates r1) {
            return invoke$lambda$1$lambda$0(r0, r1);
        }

        AnonymousClass1(Modifier r1, MutableState<LayoutCoordinates> r2, Function2<? super Composer, ? super Integer, Unit> r3, BasicTextContextMenuProvider r4, Function0<? extends LayoutCoordinates> r5) {
            this.$modifier = r1;
            this.$layoutCoordinates$delegate = r2;
            this.$content = r3;
            this.$dropdownProvider = r4;
            this.$layoutCoordinatesBlock = r5;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            invoke((Composer) r1, ((Number) r2).intValue());
            return Unit.INSTANCE;
        }

        private static final Unit invoke$lambda$1$lambda$0(MutableState r0, LayoutCoordinates r1) {
            PlatformDefaultTextContextMenuProviders_androidKt.access$ProvideBothDefaultProviders$lambda$4(r0, r1);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer r10, int r11) {
            ComposerKt.sourceInformation(r10, "C78@3447L26,76@3345L238:PlatformDefaultTextContextMenuProviders.android.kt#18dpbw");
            if ((r11 & 3) == 2) goto L5;
            boolean r0 = true;
        L7:
            if (r10.shouldExecute(r0, r11 & 1) == true) goto L9;
            r10.skipToGroupEnd();
            return;
        L9:
            if (ComposerKt.isTraceInProgress() == false) goto L11;
            ComposerKt.traceEventStart(1070596993, r11, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideBothDefaultProviders.<anonymous> (PlatformDefaultTextContextMenuProviders.android.kt:76)");
        L11:
            Modifier r12 = this.$modifier;
            ComposerKt.sourceInformationMarkerStart(r10, -1948437157, "CC(remember):PlatformDefaultTextContextMenuProviders.android.kt#9igjgp");
            final MutableState<LayoutCoordinates> r1 = this.$layoutCoordinates$delegate;
            Object r2 = r10.rememberedValue();
            if (r2 != Composer.Companion.getEmpty()) goto L14;
            r2 = new PlatformDefaultTextContextMenuProviders_androidKt$ProvideBothDefaultProviders$1$$ExternalSyntheticLambda0(r1);
            r10.updateRememberedValue(r2);
        L14:
            ComposerKt.sourceInformationMarkerEnd(r10);
            Modifier r13 = OnGloballyPositionedModifierKt.onGloballyPositioned(r12, (Function1) r2);
            Function2<Composer, Integer, Unit> r3 = this.$content;
            BasicTextContextMenuProvider r4 = this.$dropdownProvider;
            Function0<LayoutCoordinates> r9 = this.$layoutCoordinatesBlock;
            ComposerKt.sourceInformationMarkerStart(r10, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy r5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), true);
            ComposerKt.sourceInformationMarkerStart(r10, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int r6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r10, 0));
            CompositionLocalMap r7 = r10.getCurrentCompositionLocalMap();
            Modifier r14 = ComposedModifierKt.materializeModifier(r10, r13);
            Function0 r8 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(r10, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if ((r10.getApplier() instanceof Applier) == true) goto L17;
            ComposablesKt.invalidApplier();
        L17:
            r10.startReusableNode();
            if (r10.getInserting() == false) goto L20;
            r10.createNode(r8);
        L21:
            Composer r15 = Updater.constructor-impl(r10);
            Updater.set-impl(r15, r5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(r15, r7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 r16 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (r15.getInserting() == false) goto L24;
        L25:
            r15.updateRememberedValue(Integer.valueOf(r6));
            r15.apply(Integer.valueOf(r6), r16);
        L26:
            Updater.set-impl(r15, r14, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(r10, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance r17 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(r10, 2012781650, "C80@3499L9,81@3538L35:PlatformDefaultTextContextMenuProviders.android.kt#18dpbw");
            r3.invoke(r10, 0);
            r4.ContextMenu(r9, r10, 6);
            ComposerKt.sourceInformationMarkerEnd(r10);
            ComposerKt.sourceInformationMarkerEnd(r10);
            r10.endNode();
            ComposerKt.sourceInformationMarkerEnd(r10);
            ComposerKt.sourceInformationMarkerEnd(r10);
            ComposerKt.sourceInformationMarkerEnd(r10);
            if (ComposerKt.isTraceInProgress() == false) goto L32;
            ComposerKt.traceEventEnd();
            return;
        L32:
            return;
        L24:
            if (Intrinsics.areEqual(r15.rememberedValue(), Integer.valueOf(r6)) == true) goto L26;
        L20:
            r10.useNode();
            goto L21
        L5:
            r0 = false;
            goto L7
        }
    }

    public static /* synthetic */ LayoutCoordinates $r8$lambda$Eoi4TeENZ4ttp0g9vbh09znL23U(MutableState r0) {
        return ProvideBothDefaultProviders$lambda$6$lambda$5(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$Y2EFBP0Cpaa20ZCqP7578D5qBDk(Modifier r0, Function2 r1, int r2, Composer r3, int r4) {
        return ProvideBothDefaultProviders$lambda$7(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ Unit $r8$lambda$fYqqJjSSpyaMGuy5X71Nn03YnSM(Modifier r0, Function2 r1, int r2, int r3, Composer r4, int r5) {
        return ProvideDefaultPlatformTextContextMenuProviders$lambda$1(r0, r1, r2, r3, r4, r5);
    }

    private static final Unit ProvideBothDefaultProviders$lambda$7(Modifier r0, Function2 r1, int r2, Composer r3, int r4) {
        ProvideBothDefaultProviders(r0, r1, r3, RecomposeScopeImplKt.updateChangedFlags(r2 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit ProvideDefaultPlatformTextContextMenuProviders$lambda$1(Modifier r0, Function2 r1, int r2, int r3, Composer r4, int r5) {
        ProvideDefaultPlatformTextContextMenuProviders(r0, r1, r4, RecomposeScopeImplKt.updateChangedFlags(r2 | 1), r3);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$ProvideBothDefaultProviders$lambda$4(MutableState r0, LayoutCoordinates r1) {
        ProvideBothDefaultProviders$lambda$4(r0, r1);
    }

    public static final void ProvideDefaultPlatformTextContextMenuProviders(final Modifier r8, final Function2<? super Composer, ? super Integer, Unit> r9, Composer r10, final int r11, final int r12) {
        Composer r13 = r10.startRestartGroup(155925518);
        ComposerKt.sourceInformation(r13, "C(ProvideDefaultPlatformTextContextMenuProviders)N(modifier,content)38@1665L7,39@1742L7:PlatformDefaultTextContextMenuProviders.android.kt#18dpbw");
        int r1 = r12 & 1;
        if (r1 == 0) goto L6;
        int r2 = r11 | 6;
    L14:
        if ((r12 & 2) == 0) goto L17;
        r2 = r2 | 48;
    L24:
        if ((r2 & 19) == 18) goto L26;
        boolean r3 = true;
    L28:
        if (r13.shouldExecute(r3, r2 & 1) == false) goto L65;
        if (r1 == 0) goto L32;
        r8 = (Modifier) Modifier.Companion;
    L32:
        if (ComposerKt.isTraceInProgress() == false) goto L34;
        ComposerKt.traceEventStart(155925518, r2, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideDefaultPlatformTextContextMenuProviders (PlatformDefaultTextContextMenuProviders.android.kt:37)");
    L34:
        CompositionLocal r0 = TextContextMenuProviderKt.getLocalTextContextMenuDropdownProvider();
        ComposerKt.sourceInformationMarkerStart(r13, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r4 = r13.consume(r0);
        ComposerKt.sourceInformationMarkerEnd(r13);
        if (r4 == null) goto L37;
        boolean r5 = true;
    L38:
        CompositionLocal r6 = TextContextMenuProviderKt.getLocalTextContextMenuToolbarProvider();
        ComposerKt.sourceInformationMarkerStart(r13, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r7 = r13.consume(r6);
        ComposerKt.sourceInformationMarkerEnd(r13);
        if (r7 == null) goto L41;
        boolean r14 = true;
    L42:
        if (r5 == false) goto L57;
        if (r14 == false) goto L57;
        r13.startReplaceGroup(-1977156178);
        ComposerKt.sourceInformation(r13, "43@1903L59");
        ComposerKt.sourceInformationMarkerStart(r13, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        MeasurePolicy r15 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), true);
        ComposerKt.sourceInformationMarkerStart(r13, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int r16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r13, 0));
        CompositionLocalMap r17 = r13.getCurrentCompositionLocalMap();
        Modifier r18 = ComposedModifierKt.materializeModifier(r13, r8);
        Function0 r19 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r13, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if ((r13.getApplier() instanceof Applier) == true) goto L47;
        ComposablesKt.invalidApplier();
    L47:
        r13.startReusableNode();
        if (r13.getInserting() == false) goto L50;
        r13.createNode(r19);
    L51:
        Composer r20 = Updater.constructor-impl(r13);
        Updater.set-impl(r20, r15, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r20, r17, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r21 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r20.getInserting() == false) goto L54;
    L55:
        r20.updateRememberedValue(Integer.valueOf(r16));
        r20.apply(Integer.valueOf(r16), r21);
    L56:
        Updater.set-impl(r20, r18, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r13, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScopeInstance r22 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r13, -735768467, "C43@1951L9:PlatformDefaultTextContextMenuProviders.android.kt#18dpbw");
        r9.invoke(r13, Integer.valueOf((r2 >> 3) & 14));
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        r13.endNode();
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerEnd(r13);
        r13.endReplaceGroup();
    L63:
        if (ComposerKt.isTraceInProgress() == false) goto L66;
        ComposerKt.traceEventEnd();
    L66:
        ScopeUpdateScope r110 = r13.endRestartGroup();
        if (r110 == null) goto L70;
        r110.updateScope(new PlatformDefaultTextContextMenuProviders_androidKt$$ExternalSyntheticLambda2(r8, r9, r11, r12));
        return;
    L70:
        return;
    L54:
        if (Intrinsics.areEqual(r20.rememberedValue(), Integer.valueOf(r16)) == true) goto L56;
    L50:
        r13.useNode();
    L57:
        if (r5 == false) goto L59;
        r13.startReplaceGroup(-1976965962);
        ComposerKt.sourceInformation(r13, "46@2059L56");
        AndroidTextContextMenuToolbarProvider_androidKt.ProvidePlatformTextContextMenuToolbar(r8, r9, r13, r2 & 126, 0);
        r13.endReplaceGroup();
        goto L63
    L59:
        if (r14 == false) goto L61;
        r13.startReplaceGroup(-1976815178);
        ComposerKt.sourceInformation(r13, "49@2211L56");
        DefaultTextContextMenuDropdownProvider_androidKt.ProvideDefaultTextContextMenuDropdown(r8, r9, r13, r2 & 126);
        r13.endReplaceGroup();
        goto L63
    L61:
        r13.startReplaceGroup(-1976684761);
        ComposerKt.sourceInformation(r13, "52@2336L46");
        ProvideBothDefaultProviders(r8, r9, r13, r2 & 126);
        r13.endReplaceGroup();
        goto L63
    L41:
        r14 = false;
        goto L42
    L37:
        r5 = false;
        goto L38
    L65:
        r13.skipToGroupEnd();
        goto L66
    L26:
        r3 = false;
        goto L28
    L17:
        if ((r11 & 48) != 0) goto L24;
        if (r13.changedInstance(r9) == false) goto L21;
        int r23 = 32;
    L22:
        r2 = r2 | r23;
        goto L24
    L21:
        r23 = 16;
        goto L22
    L6:
        if ((r11 & 6) == 0) goto L8;
        r2 = r11;
        goto L14
    L8:
        if (r13.changed(r8) == false) goto L10;
        int r24 = 4;
    L11:
        r2 = r24 | r11;
        goto L14
    L10:
        r24 = 2;
        goto L11
    }

    private static final void ProvideBothDefaultProviders(final Modifier r11, final Function2<? super Composer, ? super Integer, Unit> r12, Composer r13, final int r14) {
        Composer r6 = r13.startRestartGroup(790527681);
        ComposerKt.sourceInformation(r6, "C(ProvideBothDefaultProviders)N(modifier,content)59@2603L270,65@2933L72,69@3034L32,70@3093L62,75@3335L254,72@3161L428:PlatformDefaultTextContextMenuProviders.android.kt#18dpbw");
        if ((r14 & 6) == 0) goto L5;
        int r2 = r14;
    L11:
        if ((r14 & 48) != 0) goto L18;
        if (r6.changedInstance(r12) == false) goto L15;
        int r5 = 32;
    L16:
        r2 = r2 | r5;
        goto L18
    L15:
        r5 = 16;
    L18:
        if ((r2 & 19) == 18) goto L20;
        boolean r7 = true;
    L22:
        if (r6.shouldExecute(r7, r2 & 1) == true) goto L24;
        r6.skipToGroupEnd();
    L36:
        ScopeUpdateScope r0 = r6.endRestartGroup();
        if (r0 == null) goto L40;
        r0.updateScope(new PlatformDefaultTextContextMenuProviders_androidKt$$ExternalSyntheticLambda1(r11, r12, r14));
        return;
    L40:
        return;
    L24:
        if (ComposerKt.isTraceInProgress() == false) goto L26;
        ComposerKt.traceEventStart(790527681, r2, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideBothDefaultProviders (PlatformDefaultTextContextMenuProviders.android.kt:58)");
    L26:
        ComposerKt.sourceInformationMarkerStart(r6, -512105329, "CC(remember):PlatformDefaultTextContextMenuProviders.android.kt#9igjgp");
        Object r1 = r6.rememberedValue();
        if (r1 != Composer.Companion.getEmpty()) goto L29;
        r1 = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.neverEqualPolicy());
        r6.updateRememberedValue(r1);
    L29:
        final MutableState r3 = (MutableState) r1;
        ComposerKt.sourceInformationMarkerEnd(r6);
        ComposerKt.sourceInformationMarkerStart(r6, -512094967, "CC(remember):PlatformDefaultTextContextMenuProviders.android.kt#9igjgp");
        Object r4 = r6.rememberedValue();
        if (r4 != Composer.Companion.getEmpty()) goto L32;
        r4 = new PlatformDefaultTextContextMenuProviders_androidKt$$ExternalSyntheticLambda0(r3);
        r6.updateRememberedValue(r4);
    L32:
        Function0 r8 = (Function0) r4;
        ComposerKt.sourceInformationMarkerEnd(r6);
        BasicTextContextMenuProvider r9 = DefaultTextContextMenuDropdownProvider_androidKt.defaultTextContextMenuDropdown(r6, 0);
        CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{TextContextMenuProviderKt.getLocalTextContextMenuToolbarProvider().provides(AndroidTextContextMenuToolbarProvider_androidKt.platformTextContextMenuToolbarProvider(r8, null, r6, 6, 2)), TextContextMenuProviderKt.getLocalTextContextMenuDropdownProvider().provides(r9)}, ComposableLambdaKt.rememberComposableLambda(1070596993, true, new AnonymousClass1(r11, r3, r12, r9, r8), r6, 54), r6, ProvidedValue.$stable | 48);
        if (ComposerKt.isTraceInProgress() == false) goto L36;
        ComposerKt.traceEventEnd();
        goto L36
    L20:
        r7 = false;
        goto L22
    L5:
        if (r6.changed(r11) == false) goto L7;
        int r10 = 4;
    L8:
        r2 = r10 | r14;
        goto L11
    L7:
        r10 = 2;
        goto L8
    }

    private static final LayoutCoordinates ProvideBothDefaultProviders$lambda$3(MutableState<LayoutCoordinates> r0) {
        return (LayoutCoordinates) ((State) r0).getValue();
    }

    private static final LayoutCoordinates ProvideBothDefaultProviders$lambda$6$lambda$5(MutableState r0) {
        LayoutCoordinates r1 = ProvideBothDefaultProviders$lambda$3(r0);
        if (r1 == null) goto L5;
        return r1;
    L5:
        InlineClassHelperKt.throwIllegalStateExceptionForNullCheck("Required value was null.");
        throw new KotlinNothingValueException();
    }

    private static final void ProvideBothDefaultProviders$lambda$4(MutableState<LayoutCoordinates> r0, LayoutCoordinates r1) {
        r0.setValue(r1);
    }
}
