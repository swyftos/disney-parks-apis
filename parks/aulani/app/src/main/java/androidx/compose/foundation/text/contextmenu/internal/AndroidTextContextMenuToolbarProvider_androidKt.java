package androidx.compose.foundation.text.contextmenu.internal;

import android.view.View;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProviderKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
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
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidTextContextMenuToolbarProvider.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0001¢\u0006\u0002\u0010\u0007\u001a@\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0001¢\u0006\u0002\u0010\u000b\u001a3\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0001¢\u0006\u0002\u0010\u0010¨\u0006\u0011²\u0006\f\u0010\u0012\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002"}, d2 = {"ProvidePlatformTextContextMenuToolbar", "", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "callbackInjector", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/contextmenu/internal/TextActionModeCallback;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "platformTextContextMenuToolbarProvider", "Landroidx/compose/foundation/text/contextmenu/provider/TextContextMenuProvider;", "coordinatesProvider", "Landroidx/compose/ui/layout/LayoutCoordinates;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/text/contextmenu/provider/TextContextMenuProvider;", "foundation_release", "layoutCoordinates"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AndroidTextContextMenuToolbarProvider_androidKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider_androidKt$ProvidePlatformTextContextMenuToolbar$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidTextContextMenuToolbarProvider.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function2<Composer, Integer, Unit> $content;
        final /* synthetic */ MutableState<LayoutCoordinates> $layoutCoordinates$delegate;
        final /* synthetic */ Modifier $modifier;

        public static /* synthetic */ Unit $r8$lambda$oEXIf8SJhwEx2ojaWKPkQyz0V68(MutableState r0, LayoutCoordinates r1) {
            return invoke$lambda$1$lambda$0(r0, r1);
        }

        AnonymousClass2(Modifier r1, MutableState<LayoutCoordinates> r2, Function2<? super Composer, ? super Integer, Unit> r3) {
            this.$modifier = r1;
            this.$layoutCoordinates$delegate = r2;
            this.$content = r3;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            invoke((Composer) r1, ((Number) r2).intValue());
            return Unit.INSTANCE;
        }

        private static final Unit invoke$lambda$1$lambda$0(MutableState r0, LayoutCoordinates r1) {
            AndroidTextContextMenuToolbarProvider_androidKt.access$ProvidePlatformTextContextMenuToolbar$lambda$3(r0, r1);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer r8, int r9) {
            ComposerKt.sourceInformation(r8, "C99@4395L26,97@4293L173:AndroidTextContextMenuToolbarProvider.android.kt#18dpbw");
            if ((r9 & 3) == 2) goto L5;
            boolean r0 = true;
        L7:
            if (r8.shouldExecute(r0, r9 & 1) == true) goto L9;
            r8.skipToGroupEnd();
            return;
        L9:
            if (ComposerKt.isTraceInProgress() == false) goto L11;
            ComposerKt.traceEventStart(-291176396, r9, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvidePlatformTextContextMenuToolbar.<anonymous> (AndroidTextContextMenuToolbarProvider.android.kt:97)");
        L11:
            Modifier r10 = this.$modifier;
            ComposerKt.sourceInformationMarkerStart(r8, -647638706, "CC(remember):AndroidTextContextMenuToolbarProvider.android.kt#9igjgp");
            final MutableState<LayoutCoordinates> r1 = this.$layoutCoordinates$delegate;
            Object r2 = r8.rememberedValue();
            if (r2 != Composer.Companion.getEmpty()) goto L14;
            r2 = new AndroidTextContextMenuToolbarProvider_androidKt$ProvidePlatformTextContextMenuToolbar$2$$ExternalSyntheticLambda0(r1);
            r8.updateRememberedValue(r2);
        L14:
            ComposerKt.sourceInformationMarkerEnd(r8);
            Modifier r11 = OnGloballyPositionedModifierKt.onGloballyPositioned(r10, (Function1) r2);
            Function2<Composer, Integer, Unit> r7 = this.$content;
            ComposerKt.sourceInformationMarkerStart(r8, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy r3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), true);
            ComposerKt.sourceInformationMarkerStart(r8, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int r4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r8, 0));
            CompositionLocalMap r5 = r8.getCurrentCompositionLocalMap();
            Modifier r12 = ComposedModifierKt.materializeModifier(r8, r11);
            Function0 r6 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(r8, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if ((r8.getApplier() instanceof Applier) == true) goto L17;
            ComposablesKt.invalidApplier();
        L17:
            r8.startReusableNode();
            if (r8.getInserting() == false) goto L20;
            r8.createNode(r6);
        L21:
            Composer r13 = Updater.constructor-impl(r8);
            Updater.set-impl(r13, r3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(r13, r5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 r14 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (r13.getInserting() == false) goto L24;
        L25:
            r13.updateRememberedValue(Integer.valueOf(r4));
            r13.apply(Integer.valueOf(r4), r14);
        L26:
            Updater.set-impl(r13, r12, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(r8, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance r15 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(r8, -1683055520, "C101@4447L9:AndroidTextContextMenuToolbarProvider.android.kt#18dpbw");
            r7.invoke(r8, 0);
            ComposerKt.sourceInformationMarkerEnd(r8);
            ComposerKt.sourceInformationMarkerEnd(r8);
            r8.endNode();
            ComposerKt.sourceInformationMarkerEnd(r8);
            ComposerKt.sourceInformationMarkerEnd(r8);
            ComposerKt.sourceInformationMarkerEnd(r8);
            if (ComposerKt.isTraceInProgress() == false) goto L32;
            ComposerKt.traceEventEnd();
            return;
        L32:
            return;
        L24:
            if (Intrinsics.areEqual(r13.rememberedValue(), Integer.valueOf(r4)) == true) goto L26;
        L20:
            r8.useNode();
            goto L21
        L5:
            r0 = false;
            goto L7
        }
    }

    public static /* synthetic */ DisposableEffectResult $r8$lambda$3rleaqGRv02TuNFFth3q8X2YIBo(AndroidTextContextMenuToolbarProvider r0, DisposableEffectScope r1) {
        return platformTextContextMenuToolbarProvider$lambda$10$lambda$9(r0, r1);
    }

    public static /* synthetic */ LayoutCoordinates $r8$lambda$4eJT7K6_q5R06tsU6nM51C8GQVY(MutableState r0) {
        return ProvidePlatformTextContextMenuToolbar$lambda$5$lambda$4(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$9mYK57EDmwZR1zjbOPcuFoL2qIQ(Modifier r0, Function1 r1, Function2 r2, int r3, int r4, Composer r5, int r6) {
        return ProvidePlatformTextContextMenuToolbar$lambda$6(r0, r1, r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ Unit $r8$lambda$rJ8DBjqUCWXVDPgAcrrHXLf2Qx0(Modifier r0, Function2 r1, int r2, int r3, Composer r4, int r5) {
        return ProvidePlatformTextContextMenuToolbar$lambda$0(r0, r1, r2, r3, r4, r5);
    }

    private static final Unit ProvidePlatformTextContextMenuToolbar$lambda$0(Modifier r0, Function2 r1, int r2, int r3, Composer r4, int r5) {
        ProvidePlatformTextContextMenuToolbar(r0, r1, r4, RecomposeScopeImplKt.updateChangedFlags(r2 | 1), r3);
        return Unit.INSTANCE;
    }

    private static final Unit ProvidePlatformTextContextMenuToolbar$lambda$6(Modifier r6, Function1 r7, Function2 r8, int r9, int r10, Composer r11, int r12) {
        ProvidePlatformTextContextMenuToolbar(r6, r7, r8, r11, RecomposeScopeImplKt.updateChangedFlags(r9 | 1), r10);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$ProvidePlatformTextContextMenuToolbar$lambda$3(MutableState r0, LayoutCoordinates r1) {
        ProvidePlatformTextContextMenuToolbar$lambda$3(r0, r1);
    }

    public static final void ProvidePlatformTextContextMenuToolbar(final Modifier r7, Function2<? super Composer, ? super Integer, Unit> r8, Composer r9, final int r10, final int r11) {
        Composer r4 = r9.startRestartGroup(2064964257);
        ComposerKt.sourceInformation(r4, "C(ProvidePlatformTextContextMenuToolbar)N(modifier,content)67@3059L62:AndroidTextContextMenuToolbarProvider.android.kt#18dpbw");
        int r12 = r11 & 1;
        if (r12 == 0) goto L6;
        int r1 = r10 | 6;
    L14:
        if ((r11 & 2) == 0) goto L17;
        r1 = r1 | 48;
    L24:
        if ((r1 & 19) == 18) goto L26;
        boolean r2 = true;
    L28:
        if (r4.shouldExecute(r2, r1 & 1) == false) goto L38;
        if (r12 == 0) goto L32;
        r7 = (Modifier) Modifier.Companion;
    L32:
        if (ComposerKt.isTraceInProgress() == false) goto L34;
        ComposerKt.traceEventStart(2064964257, r1, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvidePlatformTextContextMenuToolbar (AndroidTextContextMenuToolbarProvider.android.kt:66)");
    L34:
        int r5 = ((r1 & 14) | 48) | ((r1 << 3) & 896);
        Modifier r3 = r7;
        final Function2<? super Composer, ? super Integer, Unit> r6 = r8;
        ProvidePlatformTextContextMenuToolbar(r3, null, r6, r4, r5, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L37;
        ComposerKt.traceEventEnd();
    L37:
        r7 = r3;
    L39:
        ScopeUpdateScope r13 = r4.endRestartGroup();
        if (r13 == null) goto L43;
        r13.updateScope(new AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda0(r7, r6, r10, r11));
        return;
    L43:
        return;
    L38:
        r6 = r8;
        r4.skipToGroupEnd();
        goto L39
    L26:
        r2 = false;
        goto L28
    L17:
        if ((r10 & 48) != 0) goto L24;
        if (r4.changedInstance(r8) == false) goto L21;
        int r14 = 32;
    L22:
        r1 = r1 | r14;
        goto L24
    L21:
        r14 = 16;
        goto L22
    L6:
        if ((r10 & 6) == 0) goto L8;
        r1 = r10;
        goto L14
    L8:
        if (r4.changed(r7) == false) goto L10;
        int r15 = 4;
    L11:
        r1 = r15 | r10;
        goto L14
    L10:
        r15 = 2;
        goto L11
    }

    public static final void ProvidePlatformTextContextMenuToolbar(Modifier r7, final Function1<? super TextActionModeCallback, ? extends TextActionModeCallback> r8, final Function2<? super Composer, ? super Integer, Unit> r9, Composer r10, final int r11, final int r12) {
        Composer r13 = r10.startRestartGroup(771959668);
        ComposerKt.sourceInformation(r13, "C(ProvidePlatformTextContextMenuToolbar)N(modifier,callbackInjector,content)84@3717L270,92@4090L47,91@4016L181,96@4283L189,96@4203L269:AndroidTextContextMenuToolbarProvider.android.kt#18dpbw");
        int r1 = r12 & 1;
        if (r1 == 0) goto L6;
        int r2 = r11 | 6;
    L14:
        if ((r12 & 2) == 0) goto L17;
        r2 = r2 | 48;
    L24:
        if ((r12 & 4) == 0) goto L27;
        r2 = r2 | 384;
    L34:
        if ((r2 & 147) == 146) goto L36;
        boolean r3 = true;
    L38:
        if (r13.shouldExecute(r3, r2 & 1) == false) goto L53;
        if (r1 == 0) goto L42;
        r7 = (Modifier) Modifier.Companion;
    L42:
        if (ComposerKt.isTraceInProgress() == false) goto L44;
        ComposerKt.traceEventStart(771959668, r2, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvidePlatformTextContextMenuToolbar (AndroidTextContextMenuToolbarProvider.android.kt:83)");
    L44:
        ComposerKt.sourceInformationMarkerStart(r13, -1176092510, "CC(remember):AndroidTextContextMenuToolbarProvider.android.kt#9igjgp");
        Object r0 = r13.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L47;
        r0 = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.neverEqualPolicy());
        r13.updateRememberedValue(r0);
    L47:
        final MutableState r4 = (MutableState) r0;
        ComposerKt.sourceInformationMarkerEnd(r13);
        ComposerKt.sourceInformationMarkerStart(r13, -1176080797, "CC(remember):AndroidTextContextMenuToolbarProvider.android.kt#9igjgp");
        Object r5 = r13.rememberedValue();
        if (r5 != Composer.Companion.getEmpty()) goto L50;
        r5 = new AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda2(r4);
        r13.updateRememberedValue(r5);
    L50:
        ComposerKt.sourceInformationMarkerEnd(r13);
        CompositionLocalKt.CompositionLocalProvider(TextContextMenuProviderKt.getLocalTextContextMenuToolbarProvider().provides(platformTextContextMenuToolbarProvider((Function0) r5, r8, r13, (r2 & 112) | 6, 0)), ComposableLambdaKt.rememberComposableLambda(-291176396, true, new AnonymousClass2(r7, r4, r9), r13, 54), r13, ProvidedValue.$stable | 48);
        if (ComposerKt.isTraceInProgress() == false) goto L54;
        ComposerKt.traceEventEnd();
    L54:
        final Modifier r6 = r7;
        ScopeUpdateScope r14 = r13.endRestartGroup();
        if (r14 == null) goto L58;
        r14.updateScope(new AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda3(r6, r8, r9, r11, r12));
        return;
    L58:
        return;
    L53:
        r13.skipToGroupEnd();
        goto L54
    L36:
        r3 = false;
        goto L38
    L27:
        if ((r11 & 384) != 0) goto L34;
        if (r13.changedInstance(r9) == false) goto L31;
        int r15 = 256;
    L32:
        r2 = r2 | r15;
        goto L34
    L31:
        r15 = 128;
        goto L32
    L17:
        if ((r11 & 48) != 0) goto L24;
        if (r13.changedInstance(r8) == false) goto L21;
        int r16 = 32;
    L22:
        r2 = r2 | r16;
        goto L24
    L21:
        r16 = 16;
        goto L22
    L6:
        if ((r11 & 6) == 0) goto L8;
        r2 = r11;
        goto L14
    L8:
        if (r13.changed(r7) == false) goto L10;
        int r17 = 4;
    L11:
        r2 = r17 | r11;
        goto L14
    L10:
        r17 = 2;
        goto L11
    }

    private static final LayoutCoordinates ProvidePlatformTextContextMenuToolbar$lambda$2(MutableState<LayoutCoordinates> r0) {
        return (LayoutCoordinates) ((State) r0).getValue();
    }

    private static final LayoutCoordinates ProvidePlatformTextContextMenuToolbar$lambda$5$lambda$4(MutableState r0) {
        LayoutCoordinates r1 = ProvidePlatformTextContextMenuToolbar$lambda$2(r0);
        if (r1 == null) goto L5;
        return r1;
    L5:
        InlineClassHelperKt.throwIllegalStateExceptionForNullCheck("Required value was null.");
        throw new KotlinNothingValueException();
    }

    public static final TextContextMenuProvider platformTextContextMenuToolbarProvider(Function0<? extends LayoutCoordinates> r2, Function1<? super TextActionModeCallback, ? extends TextActionModeCallback> r3, Composer r4, int r5, int r6) {
        ComposerKt.sourceInformationMarkerStart(r4, 549805508, "C(platformTextContextMenuToolbarProvider)N(coordinatesProvider,callbackInjector)111@4729L7,113@4764L121,117@4918L73,117@4891L100:AndroidTextContextMenuToolbarProvider.android.kt#18dpbw");
        if ((r6 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventStart(549805508, r5, -1, "androidx.compose.foundation.text.contextmenu.internal.platformTextContextMenuToolbarProvider (AndroidTextContextMenuToolbarProvider.android.kt:110)");
    L8:
        CompositionLocal r7 = AndroidCompositionLocals_androidKt.getLocalView();
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r8 = r4.consume(r7);
        ComposerKt.sourceInformationMarkerEnd(r4);
        View r9 = (View) r8;
        ComposerKt.sourceInformationMarkerStart(r4, 82125117, "CC(remember):AndroidTextContextMenuToolbarProvider.android.kt#9igjgp");
        boolean r10 = r4.changed(r9);
        Object r1 = r4.rememberedValue();
        if (r10 == false) goto L11;
    L12:
        r1 = new AndroidTextContextMenuToolbarProvider(r9, r3, r2);
        r4.updateRememberedValue(r1);
    L13:
        final AndroidTextContextMenuToolbarProvider r11 = (AndroidTextContextMenuToolbarProvider) r1;
        ComposerKt.sourceInformationMarkerEnd(r4);
        ComposerKt.sourceInformationMarkerStart(r4, 82129997, "CC(remember):AndroidTextContextMenuToolbarProvider.android.kt#9igjgp");
        boolean r12 = r4.changedInstance(r11);
        Object r13 = r4.rememberedValue();
        if (r12 == false) goto L16;
    L17:
        r13 = new AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda1(r11);
        r4.updateRememberedValue(r13);
    L18:
        ComposerKt.sourceInformationMarkerEnd(r4);
        EffectsKt.DisposableEffect(r11, (Function1) r13, r4, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L21;
        ComposerKt.traceEventEnd();
    L21:
        ComposerKt.sourceInformationMarkerEnd(r4);
        return r11;
    L16:
        if (r13 != Composer.Companion.getEmpty()) goto L18;
    L11:
        if (r1 != Composer.Companion.getEmpty()) goto L13;
        goto L12
    }

    private static final DisposableEffectResult platformTextContextMenuToolbarProvider$lambda$10$lambda$9(final AndroidTextContextMenuToolbarProvider r0, DisposableEffectScope r1) {
        r0.start();
        return new AndroidTextContextMenuToolbarProvider_androidKt$platformTextContextMenuToolbarProvider$lambda$10$lambda$9$$inlined$onDispose$1(r0);
    }

    private static final void ProvidePlatformTextContextMenuToolbar$lambda$3(MutableState<LayoutCoordinates> r0, LayoutCoordinates r1) {
        r0.setValue(r1);
    }
}
