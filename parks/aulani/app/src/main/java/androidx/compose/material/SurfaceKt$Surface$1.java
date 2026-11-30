package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Surface.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class SurfaceKt$Surface$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ float $absoluteElevation;
    final /* synthetic */ BorderStroke $border;
    final /* synthetic */ long $color;
    final /* synthetic */ Function2<Composer, Integer, Unit> $content;
    final /* synthetic */ float $elevation;
    final /* synthetic */ Modifier $modifier;
    final /* synthetic */ Shape $shape;

    public static /* synthetic */ Unit $r8$lambda$Savlrm68Y97Vat0TmIYOshJWgxA(SemanticsPropertyReceiver r0) {
        return invoke$lambda$1$lambda$0(r0);
    }

    SurfaceKt$Surface$1(Modifier r1, Shape r2, long r3, float r5, BorderStroke r6, float r7, Function2<? super Composer, ? super Integer, Unit> r8) {
        this.$modifier = r1;
        this.$shape = r2;
        this.$color = r3;
        this.$absoluteElevation = r5;
        this.$border = r6;
        this.$elevation = r7;
        this.$content = r8;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        invoke((Composer) r1, ((Number) r2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer r14, int r15) {
        ComposerKt.sourceInformation(r14, "C115@5768L7,113@5623L254,121@6046L115,125@6202L2,107@5431L862:Surface.kt#jmzs0o");
        if ((r15 & 3) == 2) goto L5;
        boolean r0 = true;
    L7:
        if (r14.shouldExecute(r0, r15 & 1) == true) goto L9;
        r14.skipToGroupEnd();
        return;
    L9:
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(-2004281689, r15, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:107)");
    L11:
        Modifier r5 = this.$modifier;
        Shape r6 = this.$shape;
        long r7 = this.$color;
        CompositionLocal r16 = ElevationOverlayKt.getLocalElevationOverlay();
        ComposerKt.sourceInformationMarkerStart(r14, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r17 = r14.consume(r16);
        ComposerKt.sourceInformationMarkerEnd(r14);
        Modifier r18 = SurfaceKt.m2518access$surface8ww4TTg(r5, r6, SurfaceKt.m2519access$surfaceColorAtElevationcq6XJ1M(r7, (ElevationOverlay) r17, this.$absoluteElevation, r14, 0), this.$border, this.$elevation);
        ComposerKt.sourceInformationMarkerStart(r14, -1969334406, "CC(remember):Surface.kt#9igjgp");
        Object r19 = r14.rememberedValue();
        if (r19 != Composer.Companion.getEmpty()) goto L14;
        r19 = new SurfaceKt$Surface$1$$ExternalSyntheticLambda0();
        r14.updateRememberedValue(r19);
    L14:
        ComposerKt.sourceInformationMarkerEnd(r14);
        Modifier r110 = SemanticsModifierKt.semantics(r18, false, (Function1) r19);
        Unit r111 = Unit.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r14, -1969329527, "CC(remember):Surface.kt#9igjgp");
        SurfaceKt$Surface$1$2$1 r1 = r14.rememberedValue();
        if (r1 != Composer.Companion.getEmpty()) goto L17;
        r1 = SurfaceKt$Surface$1$2$1.INSTANCE;
        r14.updateRememberedValue(r1);
    L17:
        ComposerKt.sourceInformationMarkerEnd(r14);
        Modifier r112 = SuspendingPointerInputFilterKt.pointerInput(r110, r111, (PointerInputEventHandler) r1);
        Function2<Composer, Integer, Unit> r13 = this.$content;
        ComposerKt.sourceInformationMarkerStart(r14, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r113 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), true);
        ComposerKt.sourceInformationMarkerStart(r14, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r2 = ComposablesKt.getCurrentCompositeKeyHash(r14, 0);
        CompositionLocalMap r3 = r14.getCurrentCompositionLocalMap();
        Modifier r114 = ComposedModifierKt.materializeModifier(r14, r112);
        Function0 r4 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r14, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r14.getApplier() instanceof Applier) == true) goto L20;
        ComposablesKt.invalidApplier();
    L20:
        r14.startReusableNode();
        if (r14.getInserting() == false) goto L23;
        r14.createNode(r4);
    L24:
        Composer r8 = Updater.constructor-impl(r14);
        Updater.set-impl(r8, r113, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r8, r3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r115 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r8.getInserting() == false) goto L27;
    L28:
        r8.updateRememberedValue(Integer.valueOf(r2));
        r8.apply(Integer.valueOf(r2), r115);
    L29:
        Updater.set-impl(r8, r114, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r14, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r116 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r14, -305383667, "C128@6274L9:Surface.kt#jmzs0o");
        r13.invoke(r14, 0);
        ComposerKt.sourceInformationMarkerEnd(r14);
        ComposerKt.sourceInformationMarkerEnd(r14);
        r14.endNode();
        ComposerKt.sourceInformationMarkerEnd(r14);
        ComposerKt.sourceInformationMarkerEnd(r14);
        ComposerKt.sourceInformationMarkerEnd(r14);
        if (ComposerKt.isTraceInProgress() == false) goto L35;
        ComposerKt.traceEventEnd();
        return;
    L35:
        return;
    L27:
        if (Intrinsics.areEqual(r8.rememberedValue(), Integer.valueOf(r2)) == true) goto L29;
    L23:
        r14.useNode();
        goto L24
    L5:
        r0 = false;
        goto L7
    }

    private static final Unit invoke$lambda$1$lambda$0(SemanticsPropertyReceiver r1) {
        SemanticsPropertiesKt.setContainer(r1, true);
        return Unit.INSTANCE;
    }
}
