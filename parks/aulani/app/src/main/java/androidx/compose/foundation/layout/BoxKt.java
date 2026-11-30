package androidx.compose.foundation.layout;

import androidx.collection.MutableScatterMap;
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
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Box.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aJ\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u001c\u0010\b\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\u000b¢\u0006\u0002\b\fH\u0087\b¢\u0006\u0002\u0010\r\u001a\u001c\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0007H\u0002\u001a\u0018\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001\u001a\u001d\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010\u0017\u001a<\u0010\u0019\u001a\u00020\u0001*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u0005H\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010$\"\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010%\u001a\u00020\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'\"\u001a\u0010(\u001a\u0004\u0018\u00010)*\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+\"\u0018\u0010,\u001a\u00020\u0007*\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Box", "", "modifier", "Landroidx/compose/ui/Modifier;", "contentAlignment", "Landroidx/compose/ui/Alignment;", "propagateMinConstraints", "", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "cacheFor", "Landroidx/collection/MutableScatterMap;", "Landroidx/compose/ui/layout/MeasurePolicy;", "propagate", "Cache1", "Cache2", "maybeCachedBoxMeasurePolicy", "alignment", "rememberBoxMeasurePolicy", "(Landroidx/compose/ui/Alignment;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;", "DefaultBoxMeasurePolicy", "placeInBox", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "placeable", "Landroidx/compose/ui/layout/Placeable;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "boxWidth", "", "boxHeight", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "EmptyBoxMeasurePolicy", "getEmptyBoxMeasurePolicy", "()Landroidx/compose/ui/layout/MeasurePolicy;", "boxChildDataNode", "Landroidx/compose/foundation/layout/BoxChildDataNode;", "getBoxChildDataNode", "(Landroidx/compose/ui/layout/Measurable;)Landroidx/compose/foundation/layout/BoxChildDataNode;", "matchesParentSize", "getMatchesParentSize", "(Landroidx/compose/ui/layout/Measurable;)Z", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BoxKt {
    private static final MutableScatterMap<Alignment, MeasurePolicy> Cache1 = null;
    private static final MutableScatterMap<Alignment, MeasurePolicy> Cache2 = null;
    private static final MeasurePolicy DefaultBoxMeasurePolicy = null;
    private static final MeasurePolicy EmptyBoxMeasurePolicy = null;

    /* JADX INFO: renamed from: $r8$lambda$g0JCQ84HR6TJ9PmRWGvCzghz-gI, reason: not valid java name */
    public static /* synthetic */ Unit m882$r8$lambda$g0JCQ84HR6TJ9PmRWGvCzghzgI(Modifier r0, int r1, Composer r2, int r3) {
        return Box$lambda$3(r0, r1, r2, r3);
    }

    private static final Unit Box$lambda$3(Modifier r0, int r1, Composer r2, int r3) {
        Box(r0, r2, RecomposeScopeImplKt.updateChangedFlags(r1 | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ boolean access$getMatchesParentSize(Measurable r0) {
        return getMatchesParentSize(r0);
    }

    public static final /* synthetic */ void access$placeInBox(Placeable.PlacementScope r0, Placeable r1, Measurable r2, LayoutDirection r3, int r4, int r5, Alignment r6) {
        placeInBox(r0, r1, r2, r3, r4, r5, r6);
    }

    public static final void Box(Modifier r3, Alignment r4, boolean r5, Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> r6, Composer r7, int r8, int r9) {
        ComposerKt.sourceInformationMarkerStart(r7, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        if ((r9 & 1) == 0) goto L6;
        r3 = (Modifier) Modifier.Companion;
    L6:
        if ((r9 & 2) == 0) goto L9;
        r4 = Alignment.Companion.getTopStart();
    L9:
        if ((r9 & 4) == 0) goto L11;
        r5 = false;
    L11:
        MeasurePolicy r10 = maybeCachedBoxMeasurePolicy(r4, r5);
        ComposerKt.sourceInformationMarkerStart(r7, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int r11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r7, 0));
        CompositionLocalMap r12 = r7.getCurrentCompositionLocalMap();
        Modifier r13 = ComposedModifierKt.materializeModifier(r7, r3);
        Function0 r0 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if ((r7.getApplier() instanceof Applier) == true) goto L14;
        ComposablesKt.invalidApplier();
    L14:
        r7.startReusableNode();
        if (r7.getInserting() == false) goto L17;
        r7.createNode(r0);
    L18:
        Composer r1 = Updater.constructor-impl(r7);
        Updater.set-impl(r1, r10, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r1, r12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r14 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r1.getInserting() == false) goto L21;
    L22:
        r1.updateRememberedValue(Integer.valueOf(r11));
        r1.apply(Integer.valueOf(r11), r14);
    L23:
        Updater.set-impl(r1, r13, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r7, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        r6.invoke(BoxScopeInstance.INSTANCE, r7, Integer.valueOf(((r8 >> 6) & 112) | 6));
        ComposerKt.sourceInformationMarkerEnd(r7);
        r7.endNode();
        ComposerKt.sourceInformationMarkerEnd(r7);
        ComposerKt.sourceInformationMarkerEnd(r7);
        ComposerKt.sourceInformationMarkerEnd(r7);
        return;
    L21:
        if (Intrinsics.areEqual(r1.rememberedValue(), Integer.valueOf(r11)) == true) goto L23;
    L17:
        r7.useNode();
        goto L18
    }

    private static final MutableScatterMap<Alignment, MeasurePolicy> cacheFor(boolean r4) {
        MutableScatterMap<Alignment, MeasurePolicy> r0 = new MutableScatterMap(9);
        r0.set(Alignment.Companion.getTopStart(), new BoxMeasurePolicy(Alignment.Companion.getTopStart(), r4));
        r0.set(Alignment.Companion.getTopCenter(), new BoxMeasurePolicy(Alignment.Companion.getTopCenter(), r4));
        r0.set(Alignment.Companion.getTopEnd(), new BoxMeasurePolicy(Alignment.Companion.getTopEnd(), r4));
        r0.set(Alignment.Companion.getCenterStart(), new BoxMeasurePolicy(Alignment.Companion.getCenterStart(), r4));
        r0.set(Alignment.Companion.getCenter(), new BoxMeasurePolicy(Alignment.Companion.getCenter(), r4));
        r0.set(Alignment.Companion.getCenterEnd(), new BoxMeasurePolicy(Alignment.Companion.getCenterEnd(), r4));
        r0.set(Alignment.Companion.getBottomStart(), new BoxMeasurePolicy(Alignment.Companion.getBottomStart(), r4));
        r0.set(Alignment.Companion.getBottomCenter(), new BoxMeasurePolicy(Alignment.Companion.getBottomCenter(), r4));
        r0.set(Alignment.Companion.getBottomEnd(), new BoxMeasurePolicy(Alignment.Companion.getBottomEnd(), r4));
        return r0;
    }

    static {
        Cache1 = cacheFor(true);
        Cache2 = cacheFor(false);
        DefaultBoxMeasurePolicy = new BoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        EmptyBoxMeasurePolicy = BoxKt$EmptyBoxMeasurePolicy$1.INSTANCE;
    }

    public static final MeasurePolicy maybeCachedBoxMeasurePolicy(Alignment r1, boolean r2) {
        if (r2 == false) goto L4;
        MutableScatterMap<Alignment, MeasurePolicy> r0 = Cache1;
    L5:
        MeasurePolicy r3 = r0.get(r1);
        if (r3 == null) goto L8;
        return r3;
    L8:
        return new BoxMeasurePolicy(r1, r2);
    L4:
        r0 = Cache2;
        goto L5
    }

    public static final MeasurePolicy rememberBoxMeasurePolicy(Alignment r5, boolean r6, Composer r7, int r8) {
        ComposerKt.sourceInformationMarkerStart(r7, 56522820, "C(rememberBoxMeasurePolicy)N(alignment,propagateMinConstraints):Box.kt#2w3rfo");
        if (ComposerKt.isTraceInProgress() == false) goto L6;
        ComposerKt.traceEventStart(56522820, r8, -1, "androidx.compose.foundation.layout.rememberBoxMeasurePolicy (Box.kt:109)");
    L6:
        if (Intrinsics.areEqual(r5, Alignment.Companion.getTopStart()) == false) goto L9;
        if (r6 == true) goto L9;
        r7.startReplaceGroup(244367063);
        r7.endReplaceGroup();
        BoxMeasurePolicy r9 = DefaultBoxMeasurePolicy;
    L31:
        if (ComposerKt.isTraceInProgress() == false) goto L33;
        ComposerKt.traceEventEnd();
    L33:
        ComposerKt.sourceInformationMarkerEnd(r7);
        return r9;
    L9:
        r7.startReplaceGroup(244414741);
        ComposerKt.sourceInformation(r7, "112@5069L121");
        ComposerKt.sourceInformationMarkerStart(r7, -1516136003, "CC(remember):Box.kt#9igjgp");
        boolean r1 = false;
        if (((r8 & 14) ^ 6) <= 4) goto L14;
        if (r7.changed(r5) == false) goto L14;
    L15:
        boolean r0 = true;
    L18:
        if (((r8 & 112) ^ 48) <= 32) goto L22;
        if (r7.changed(r6) == false) goto L22;
    L23:
        r1 = true;
    L24:
        boolean r10 = r0 | r1;
        Object r2 = r7.rememberedValue();
        if (r10 == false) goto L27;
    L28:
        r2 = new BoxMeasurePolicy(r5, r6);
        r7.updateRememberedValue(r2);
    L29:
        ComposerKt.sourceInformationMarkerEnd(r7);
        r7.endReplaceGroup();
        r9 = (BoxMeasurePolicy) r2;
        goto L31
    L27:
        if (r2 != Composer.Companion.getEmpty()) goto L29;
    L22:
        if ((r8 & 48) != 32) goto L24;
    L14:
        if ((r8 & 6) == 4) goto L15;
        r0 = false;
        goto L18
    }

    private static final void placeInBox(Placeable.PlacementScope r7, Placeable r8, Measurable r9, LayoutDirection r10, int r11, int r12, Alignment r13) {
        BoxChildDataNode r14 = getBoxChildDataNode(r9);
        if (r14 == null) goto L8;
        Alignment r15 = r14.getAlignment();
        if (r15 == null) goto L8;
        Alignment r0 = r15;
    L9:
        int r16 = r8.getWidth();
        long r1 = IntSize.constructor-impl((((long) r16) << 32) | (((long) r8.getHeight()) & 4294967295L));
        long r3 = ((long) r11) << 32;
        Placeable.PlacementScope.place-70tqf50$default(r7, r8, r0.align-KFBX0sM(r1, IntSize.constructor-impl((((long) r12) & 4294967295L) | r3), r10), 0.0f, 2, null);
        return;
    L8:
        r0 = r13;
        goto L9
    }

    public static final void Box(final Modifier r7, Composer r8, final int r9) {
        Composer r10 = r8.startRestartGroup(-211209833);
        ComposerKt.sourceInformation(r10, "C(Box)N(modifier)233@9541L66:Box.kt#2w3rfo");
        if ((r9 & 6) == 0) goto L5;
        int r1 = r9;
    L11:
        if ((r1 & 3) == 2) goto L13;
        boolean r2 = true;
    L15:
        if (r10.shouldExecute(r2, r1 & 1) == true) goto L17;
        r10.skipToGroupEnd();
    L35:
        ScopeUpdateScope r11 = r10.endRestartGroup();
        if (r11 == null) goto L39;
        r11.updateScope(new BoxKt$$ExternalSyntheticLambda0(r7, r9));
        return;
    L39:
        return;
    L17:
        if (ComposerKt.isTraceInProgress() == false) goto L19;
        ComposerKt.traceEventStart(-211209833, r1, -1, "androidx.compose.foundation.layout.Box (Box.kt:232)");
    L19:
        MeasurePolicy r0 = EmptyBoxMeasurePolicy;
        ComposerKt.sourceInformationMarkerStart(r10, 544976794, "CC(Layout)P(1)122@4875L27,125@5041L333:Layout.kt#80mrfh");
        int r3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r10, 0));
        Modifier r4 = ComposedModifierKt.materializeModifier(r10, r7);
        CompositionLocalMap r5 = r10.getCurrentCompositionLocalMap();
        Function0 r6 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r10, 1405779621, "CC(ReusableComposeNode)N(factory,update):Composables.kt#9igjgp");
        if ((r10.getApplier() instanceof Applier) == true) goto L22;
        ComposablesKt.invalidApplier();
    L22:
        r10.startReusableNode();
        if (r10.getInserting() == false) goto L25;
        r10.createNode(r6);
    L26:
        Composer r12 = Updater.constructor-impl(r10);
        Updater.set-impl(r12, r0, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r12, r5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Updater.set-impl(r12, r4, ComposeUiNode.Companion.getSetModifier());
        Function2 r13 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r12.getInserting() == false) goto L29;
    L30:
        r12.updateRememberedValue(Integer.valueOf(r3));
        r12.apply(Integer.valueOf(r3), r13);
    L31:
        r10.endNode();
        ComposerKt.sourceInformationMarkerEnd(r10);
        ComposerKt.sourceInformationMarkerEnd(r10);
        if (ComposerKt.isTraceInProgress() == false) goto L35;
        ComposerKt.traceEventEnd();
        goto L35
    L29:
        if (Intrinsics.areEqual(r12.rememberedValue(), Integer.valueOf(r3)) == true) goto L31;
    L25:
        r10.useNode();
        goto L26
    L13:
        r2 = false;
        goto L15
    L5:
        if (r10.changed(r7) == false) goto L7;
        int r14 = 4;
    L8:
        r1 = r14 | r9;
        goto L11
    L7:
        r14 = 2;
        goto L8
    }

    public static final MeasurePolicy getEmptyBoxMeasurePolicy() {
        return EmptyBoxMeasurePolicy;
    }

    private static final BoxChildDataNode getBoxChildDataNode(Measurable r1) {
        Object r2 = r1.getParentData();
        if ((r2 instanceof BoxChildDataNode) == true) goto L5;
        return null;
    L5:
        return (BoxChildDataNode) r2;
    }

    private static final boolean getMatchesParentSize(Measurable r0) {
        BoxChildDataNode r1 = getBoxChildDataNode(r0);
        if (r1 != null) goto L5;
        return false;
    L5:
        return r1.getMatchParentSize();
    }
}
