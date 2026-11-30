package androidx.compose.material;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AlertDialog.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class AlertDialogKt$AlertDialogImpl$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Function2<Composer, Integer, Unit> $confirmButton;
    final /* synthetic */ Function2<Composer, Integer, Unit> $dismissButton;

    public AlertDialogKt$AlertDialogImpl$1(Function2<? super Composer, ? super Integer, Unit> r1, Function2<? super Composer, ? super Integer, Unit> r2) {
        this.$dismissButton = r1;
        this.$confirmButton = r2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        invoke((Composer) r1, ((Number) r2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer r10, int r11) {
        ComposerKt.sourceInformation(r10, "C151@6978L273:AlertDialog.kt#jmzs0o");
        if ((r11 & 3) == 2) goto L5;
        boolean r0 = true;
    L7:
        if (r10.shouldExecute(r0, r11 & 1) == true) goto L9;
        r10.skipToGroupEnd();
        return;
    L9:
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(-309297447, r11, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:151)");
    L11:
        float r1 = 8;
        Modifier r12 = PaddingKt.m1025paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), Dp.constructor-impl(r1), Dp.constructor-impl(2));
        final Function2<Composer, Integer, Unit> r3 = this.$dismissButton;
        final Function2<Composer, Integer, Unit> r9 = this.$confirmButton;
        ComposerKt.sourceInformationMarkerStart(r10, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r10, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r2 = ComposablesKt.getCurrentCompositeKeyHash(r10, 0);
        CompositionLocalMap r5 = r10.getCurrentCompositionLocalMap();
        Modifier r13 = ComposedModifierKt.materializeModifier(r10, r12);
        Function0 r6 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r10, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r10.getApplier() instanceof Applier) == true) goto L14;
        ComposablesKt.invalidApplier();
    L14:
        r10.startReusableNode();
        if (r10.getInserting() == false) goto L17;
        r10.createNode(r6);
    L18:
        Composer r7 = Updater.constructor-impl(r10);
        Updater.set-impl(r7, r4, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r7, r5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r7.getInserting() == false) goto L21;
    L22:
        r7.updateRememberedValue(Integer.valueOf(r2));
        r7.apply(Integer.valueOf(r2), r8);
    L23:
        Updater.set-impl(r7, r13, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r10, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r14 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r10, -1810978596, "C152@7138L99,152@7069L168:AlertDialog.kt#jmzs0o");
        AlertDialogKt.m2158AlertDialogFlowRowixp7dh8(Dp.constructor-impl(r1), Dp.constructor-impl(12), ComposableLambdaKt.rememberComposableLambda(-1975681962, true, new AlertDialogKt$AlertDialogImpl$1$1$1(r3, r9), r10, 54), r10, 438);
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        r10.endNode();
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        if (ComposerKt.isTraceInProgress() == false) goto L29;
        ComposerKt.traceEventEnd();
        return;
    L29:
        return;
    L21:
        if (Intrinsics.areEqual(r7.rememberedValue(), Integer.valueOf(r2)) == true) goto L23;
    L17:
        r10.useNode();
        goto L18
    L5:
        r0 = false;
        goto L7
    }
}
