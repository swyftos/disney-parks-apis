package androidx.compose.foundation.layout;

import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Spacer.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Spacer", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SpacerKt {
    public static final void Spacer(Modifier r5, Composer r6, int r7) {
        ComposerKt.sourceInformationMarkerStart(r6, -72882467, "C(Spacer)N(modifier)38@1430L64:Spacer.kt#2w3rfo");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-72882467, r7, -1, "androidx.compose.foundation.layout.Spacer (Spacer.kt:37)");
    L5:
        SpacerMeasurePolicy r8 = SpacerMeasurePolicy.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r6, 544976794, "CC(Layout)P(1)122@4875L27,125@5041L333:Layout.kt#80mrfh");
        int r0 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r6, 0));
        Modifier r9 = ComposedModifierKt.materializeModifier(r6, r5);
        CompositionLocalMap r1 = r6.getCurrentCompositionLocalMap();
        Function0 r2 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r6, 1405779621, "CC(ReusableComposeNode)N(factory,update):Composables.kt#9igjgp");
        if ((r6.getApplier() instanceof Applier) == true) goto L8;
        ComposablesKt.invalidApplier();
    L8:
        r6.startReusableNode();
        if (r6.getInserting() == false) goto L11;
        r6.createNode(r2);
    L12:
        Composer r3 = Updater.constructor-impl(r6);
        Updater.set-impl(r3, r8, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r3, r1, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Updater.set-impl(r3, r9, ComposeUiNode.Companion.getSetModifier());
        Function2 r10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r3.getInserting() == false) goto L15;
    L16:
        r3.updateRememberedValue(Integer.valueOf(r0));
        r3.apply(Integer.valueOf(r0), r10);
    L17:
        r6.endNode();
        ComposerKt.sourceInformationMarkerEnd(r6);
        ComposerKt.sourceInformationMarkerEnd(r6);
        if (ComposerKt.isTraceInProgress() == false) goto L20;
        ComposerKt.traceEventEnd();
    L20:
        ComposerKt.sourceInformationMarkerEnd(r6);
        return;
    L15:
        if (Intrinsics.areEqual(r3.rememberedValue(), Integer.valueOf(r0)) == true) goto L17;
    L11:
        r6.useNode();
        goto L12
    }
}
