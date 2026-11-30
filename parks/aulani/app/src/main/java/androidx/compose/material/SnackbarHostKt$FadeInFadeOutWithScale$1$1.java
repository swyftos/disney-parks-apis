package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.LiveRegionMode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.util.ListUtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class SnackbarHostKt$FadeInFadeOutWithScale$1$1 implements Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit> {
    final /* synthetic */ String $a11yPaneTitle;
    final /* synthetic */ SnackbarData $current;
    final /* synthetic */ SnackbarData $key;
    final /* synthetic */ List<SnackbarData> $keys;
    final /* synthetic */ FadeInFadeOutState<SnackbarData> $state;

    /* JADX INFO: renamed from: $r8$lambda$4ggJJb-c_CqFVB2zuY_98WDGKj4, reason: not valid java name */
    public static /* synthetic */ Unit m2487$r8$lambda$4ggJJbc_CqFVB2zuY_98WDGKj4(boolean r0, String r1, SnackbarData r2, SemanticsPropertyReceiver r3) {
        return invoke$lambda$5$lambda$4(r0, r1, r2, r3);
    }

    /* JADX INFO: renamed from: $r8$lambda$B_1t2m0OT-WSaycRWvaS1IV02u8, reason: not valid java name */
    public static /* synthetic */ Unit m2488$r8$lambda$B_1t2m0OTWSaycRWvaS1IV02u8(SnackbarData r0, FadeInFadeOutState r1) {
        return invoke$lambda$2$lambda$1(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$N_eB6m3FyWSIG-OdEdivJkor5yI, reason: not valid java name */
    public static /* synthetic */ boolean m2489$r8$lambda$N_eB6m3FyWSIGOdEdivJkor5yI(SnackbarData r0) {
        return invoke$lambda$5$lambda$4$lambda$3(r0);
    }

    public static /* synthetic */ boolean $r8$lambda$hqTvssmqxmOHd0iYIdbOB_qlYow(SnackbarData r0, FadeInFadeOutAnimationItem r1) {
        return invoke$lambda$2$lambda$1$lambda$0(r0, r1);
    }

    SnackbarHostKt$FadeInFadeOutWithScale$1$1(SnackbarData r1, SnackbarData r2, List<SnackbarData> r3, FadeInFadeOutState<SnackbarData> r4, String r5) {
        this.$key = r1;
        this.$current = r2;
        this.$keys = r3;
        this.$state = r4;
        this.$a11yPaneTitle = r5;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3) {
        invoke((Function2) r1, (Composer) r2, ((Number) r3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Function2<? super Composer, ? super Integer, Unit> r38, Composer r39, int r40) {
        ComposerKt.sourceInformation(r39, "CN(children)275@10748L313,267@10364L720,284@11133L366,299@11777L374,293@11516L704:SnackbarHost.kt#jmzs0o");
        if ((r40 & 6) == 0) goto L5;
        int r8 = r40;
    L11:
        if ((r8 & 19) == 18) goto L13;
        boolean r2 = true;
    L15:
        if (r39.shouldExecute(r2, r8 & 1) == true) goto L17;
        r39.skipToGroupEnd();
        return;
    L17:
        if (ComposerKt.isTraceInProgress() == false) goto L19;
        ComposerKt.traceEventStart(-1032415134, r8, -1, "androidx.compose.material.FadeInFadeOutWithScale.<anonymous>.<anonymous> (SnackbarHost.kt:257)");
    L19:
        final boolean r3 = Intrinsics.areEqual(this.$key, this.$current);
        if (r3 == false) goto L22;
        int r11 = 150;
    L23:
        if (r3 == true) goto L25;
    L27:
        int r12 = 0;
    L28:
        TweenSpec r4 = AnimationSpecKt.tween(r11, r12, EasingKt.getLinearEasing());
        ComposerKt.sourceInformationMarkerStart(r39, -13469637, "CC(remember):SnackbarHost.kt#9igjgp");
        boolean r5 = r39.changedInstance(this.$key) | r39.changedInstance(this.$state);
        final SnackbarData r6 = this.$key;
        final FadeInFadeOutState<SnackbarData> r7 = this.$state;
        Object r14 = r39.rememberedValue();
        if (r5 == false) goto L31;
    L32:
        r14 = new SnackbarHostKt$FadeInFadeOutWithScale$1$1$$ExternalSyntheticLambda2(r6, r7);
        r39.updateRememberedValue(r14);
    L33:
        ComposerKt.sourceInformationMarkerEnd(r39);
        State r9 = SnackbarHostKt.access$animatedOpacity(r4, r3, (Function0) r14, r39, 0, 0);
        State r10 = SnackbarHostKt.access$animatedScale(AnimationSpecKt.tween(r11, r12, EasingKt.getFastOutSlowInEasing()), r3, r39, 0);
        Modifier r13 = GraphicsLayerModifierKt.graphicsLayer-Ap8cVGQ$default(Modifier.Companion, ((Number) r10.getValue()).floatValue(), ((Number) r10.getValue()).floatValue(), ((Number) r9.getValue()).floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, false, null, 0, 0, 0, 131064, null);
        ComposerKt.sourceInformationMarkerStart(r39, -13436648, "CC(remember):SnackbarHost.kt#9igjgp");
        boolean r15 = (r39.changed(r3) | r39.changed(this.$a11yPaneTitle)) | r39.changedInstance(this.$key);
        final String r16 = this.$a11yPaneTitle;
        final SnackbarData r0 = this.$key;
        Object r17 = r39.rememberedValue();
        if (r15 == false) goto L36;
    L37:
        r17 = new SnackbarHostKt$FadeInFadeOutWithScale$1$1$$ExternalSyntheticLambda3(r3, r16, r0);
        r39.updateRememberedValue(r17);
    L38:
        ComposerKt.sourceInformationMarkerEnd(r39);
        Modifier r1 = SemanticsModifierKt.semantics$default(r13, false, (Function1) r17, 1, null);
        ComposerKt.sourceInformationMarkerStart(r39, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r18 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r39, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r19 = ComposablesKt.getCurrentCompositeKeyHash(r39, 0);
        CompositionLocalMap r20 = r39.getCurrentCompositionLocalMap();
        Modifier r21 = ComposedModifierKt.materializeModifier(r39, r1);
        Function0 r22 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r39, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r39.getApplier() instanceof Applier) == true) goto L41;
        ComposablesKt.invalidApplier();
    L41:
        r39.startReusableNode();
        if (r39.getInserting() == false) goto L44;
        r39.createNode(r22);
    L45:
        Composer r23 = Updater.constructor-impl(r39);
        Updater.set-impl(r23, r18, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r23, r20, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r24 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r23.getInserting() == false) goto L48;
    L49:
        r23.updateRememberedValue(Integer.valueOf(r19));
        r23.apply(Integer.valueOf(r19), r24);
    L50:
        Updater.set-impl(r23, r21, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r39, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r25 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r39, 1502911965, "C310@12192L10:SnackbarHost.kt#jmzs0o");
        r38.invoke(r39, Integer.valueOf(r8 & 14));
        ComposerKt.sourceInformationMarkerEnd(r39);
        ComposerKt.sourceInformationMarkerEnd(r39);
        r39.endNode();
        ComposerKt.sourceInformationMarkerEnd(r39);
        ComposerKt.sourceInformationMarkerEnd(r39);
        ComposerKt.sourceInformationMarkerEnd(r39);
        if (ComposerKt.isTraceInProgress() == false) goto L56;
        ComposerKt.traceEventEnd();
        return;
    L56:
        return;
    L48:
        if (Intrinsics.areEqual(r23.rememberedValue(), Integer.valueOf(r19)) == true) goto L50;
    L44:
        r39.useNode();
        goto L45
    L36:
        if (r17 != Composer.Companion.getEmpty()) goto L38;
    L31:
        if (r14 != Composer.Companion.getEmpty()) goto L33;
    L25:
        if (ListUtilsKt.fastFilterNotNull(this.$keys).size() == 1) goto L27;
        r12 = 75;
        goto L28
    L22:
        r11 = 75;
        goto L23
    L13:
        r2 = false;
        goto L15
    L5:
        if (r39.changedInstance(r38) == false) goto L7;
        int r26 = 4;
    L8:
        r8 = r40 | r26;
        goto L11
    L7:
        r26 = 2;
        goto L8
    }

    private static final Unit invoke$lambda$2$lambda$1(final SnackbarData r2, FadeInFadeOutState r3) {
        if (Intrinsics.areEqual(r2, r3.getCurrent()) == true) goto L8;
        CollectionsKt.removeAll(r3.getItems(), new SnackbarHostKt$FadeInFadeOutWithScale$1$1$$ExternalSyntheticLambda1(r2));
        RecomposeScope r4 = r3.getScope();
        if (r4 == null) goto L8;
        r4.invalidate();
    L8:
        return Unit.INSTANCE;
    }

    private static final boolean invoke$lambda$2$lambda$1$lambda$0(SnackbarData r0, FadeInFadeOutAnimationItem r1) {
        return Intrinsics.areEqual(r1.getKey(), r0);
    }

    private static final Unit invoke$lambda$5$lambda$4(boolean r0, String r1, final SnackbarData r2, SemanticsPropertyReceiver r3) {
        if (r0 == false) goto L4;
        SemanticsPropertiesKt.setLiveRegion-hR3wRGc(r3, LiveRegionMode.Companion.getPolite-0phEisY());
    L4:
        SemanticsPropertiesKt.setPaneTitle(r3, r1);
        SemanticsPropertiesKt.dismiss$default(r3, null, new SnackbarHostKt$FadeInFadeOutWithScale$1$1$$ExternalSyntheticLambda0(r2), 1, null);
        return Unit.INSTANCE;
    }

    private static final boolean invoke$lambda$5$lambda$4$lambda$3(SnackbarData r0) {
        r0.dismiss();
        return true;
    }
}
