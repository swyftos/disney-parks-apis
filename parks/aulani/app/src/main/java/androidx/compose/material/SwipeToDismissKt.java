package androidx.compose.material;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: SwipeToDismiss.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a-\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0002\u0010\u0007\u001a\u0081\u0001\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00110\u00052\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u00152\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0002\u0010\u0017\u001a\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0003H\u0002\"\u0010\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001d¨\u0006\u001e"}, d2 = {"rememberDismissState", "Landroidx/compose/material/DismissState;", "initialValue", "Landroidx/compose/material/DismissValue;", "confirmStateChange", "Lkotlin/Function1;", "", "(Landroidx/compose/material/DismissValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/DismissState;", "SwipeToDismiss", "", "state", "modifier", "Landroidx/compose/ui/Modifier;", "directions", "", "Landroidx/compose/material/DismissDirection;", "dismissThresholds", "Landroidx/compose/material/ThresholdConfig;", "background", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "dismissContent", "(Landroidx/compose/material/DismissState;Landroidx/compose/ui/Modifier;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "getDismissDirection", "from", "to", "DISMISS_THRESHOLD", "Landroidx/compose/ui/unit/Dp;", "F", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SwipeToDismissKt {
    private static final float DISMISS_THRESHOLD = 0.0f;

    /* JADX INFO: renamed from: androidx.compose.material.SwipeToDismissKt$SwipeToDismiss$2, reason: invalid class name */
    /* JADX INFO: compiled from: SwipeToDismiss.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
        final /* synthetic */ Function3<RowScope, Composer, Integer, Unit> $background;
        final /* synthetic */ Set<DismissDirection> $directions;
        final /* synthetic */ Function3<RowScope, Composer, Integer, Unit> $dismissContent;
        final /* synthetic */ Function1<DismissDirection, ThresholdConfig> $dismissThresholds;
        final /* synthetic */ DismissState $state;

        public static /* synthetic */ ThresholdConfig $r8$lambda$3nTN43mAlI9b_u56waWkzvqQ01M(Function1 r0, DismissValue r1, DismissValue r2) {
            return invoke$lambda$1$lambda$0(r0, r1, r2);
        }

        public static /* synthetic */ IntOffset $r8$lambda$3w78xkcjjei4D29E32jrjw33ng0(DismissState r0, Density r1) {
            return invoke$lambda$4$lambda$3$lambda$2(r0, r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Set<? extends DismissDirection> r1, Function1<? super DismissDirection, ? extends ThresholdConfig> r2, DismissState r3, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r4, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r5) {
            this.$directions = r1;
            this.$dismissThresholds = r2;
            this.$state = r3;
            this.$background = r4;
            this.$dismissContent = r5;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3) {
            invoke((BoxWithConstraintsScope) r1, (Composer) r2, ((Number) r3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(BoxWithConstraintsScope r21, Composer r22, int r23) {
            ComposerKt.sourceInformation(r22, "C168@6707L7,174@6964L114,181@7323L803:SwipeToDismiss.kt#jmzs0o");
            if ((r23 & 6) != 0) goto L9;
            BoxWithConstraintsScope r2 = r21;
            if (r22.changed(r2) == false) goto L7;
            int r3 = 4;
        L8:
            int r4 = r23 | r3;
        L11:
            if ((r4 & 19) == 18) goto L13;
            boolean r5 = true;
        L15:
            if (r22.shouldExecute(r5, r4 & 1) == true) goto L17;
            r22.skipToGroupEnd();
            return;
        L17:
            if (ComposerKt.isTraceInProgress() == false) goto L19;
            ComposerKt.traceEventStart(-1281726977, r4, -1, "androidx.compose.material.SwipeToDismiss.<anonymous> (SwipeToDismiss.kt:167)");
        L19:
            float r6 = Constraints.getMaxWidth-impl(r2.mo886getConstraintsmsEJaDk());
            CompositionLocal r7 = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(r22, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object r8 = r22.consume(r7);
            ComposerKt.sourceInformationMarkerEnd(r22);
            if (r8 != LayoutDirection.Rtl) goto L22;
            boolean r13 = true;
        L23:
            Map r10 = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Float.valueOf(0.0f), DismissValue.Default)});
            if (this.$directions.contains(DismissDirection.StartToEnd) == false) goto L27;
            Pair r9 = TuplesKt.to(Float.valueOf(r6), DismissValue.DismissedToEnd);
            r10.put(r9.getFirst(), r9.getSecond());
        L27:
            if (this.$directions.contains(DismissDirection.EndToStart) == false) goto L29;
            Pair r11 = TuplesKt.to(Float.valueOf(-r6), DismissValue.DismissedToStart);
            r10.put(r11.getFirst(), r11.getSecond());
        L29:
            ComposerKt.sourceInformationMarkerStart(r22, 916000401, "CC(remember):SwipeToDismiss.kt#9igjgp");
            boolean r12 = r22.changed(this.$dismissThresholds);
            final Function1<DismissDirection, ThresholdConfig> r14 = this.$dismissThresholds;
            Object r15 = r22.rememberedValue();
            if (r12 == false) goto L32;
        L33:
            r15 = new SwipeToDismissKt$SwipeToDismiss$2$$ExternalSyntheticLambda0(r14);
            r22.updateRememberedValue(r15);
        L34:
            Function2 r16 = (Function2) r15;
            ComposerKt.sourceInformationMarkerEnd(r22);
            float r17 = 10.0f;
            if (this.$directions.contains(DismissDirection.EndToStart) == false) goto L37;
            float r18 = 10.0f;
        L39:
            if (this.$directions.contains(DismissDirection.StartToEnd) == true) goto L42;
            r17 = 20.0f;
        L42:
            Modifier r19 = Modifier.Companion;
            Orientation r110 = Orientation.Horizontal;
            if (this.$state.getCurrentValue() != DismissValue.Default) goto L45;
            boolean r111 = true;
        L46:
            Modifier r20 = SwipeableKt.m2530swipeablepPrIpRY$default(r19, this.$state, r10, r110, r111, r13, null, r16, new ResistanceConfig(r6, r18, r17), 0.0f, 288, null);
            Function3<RowScope, Composer, Integer, Unit> r24 = this.$background;
            final DismissState r25 = this.$state;
            Function3<RowScope, Composer, Integer, Unit> r0 = this.$dismissContent;
            ComposerKt.sourceInformationMarkerStart(r22, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy r26 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(r22, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int r112 = ComposablesKt.getCurrentCompositeKeyHash(r22, 0);
            CompositionLocalMap r113 = r22.getCurrentCompositionLocalMap();
            Modifier r27 = ComposedModifierKt.materializeModifier(r22, r20);
            Function0 r114 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(r22, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if ((r22.getApplier() instanceof Applier) == true) goto L49;
            ComposablesKt.invalidApplier();
        L49:
            r22.startReusableNode();
            if (r22.getInserting() == false) goto L52;
            r22.createNode(r114);
        L53:
            Composer r115 = Updater.constructor-impl(r22);
            Updater.set-impl(r115, r26, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(r115, r113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 r28 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (r115.getInserting() == false) goto L56;
        L57:
            r115.updateRememberedValue(Integer.valueOf(r112));
            r115.apply(Integer.valueOf(r112), r28);
        L58:
            Updater.set-impl(r115, r27, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(r22, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
            BoxScopeInstance r29 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(r22, 1756992099, "C197@7885L64,200@8052L49,198@7962L154:SwipeToDismiss.kt#jmzs0o");
            Modifier r30 = r29.matchParentSize((Modifier) Modifier.Companion);
            ComposerKt.sourceInformationMarkerStart(r22, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy r116 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), r22, 0);
            ComposerKt.sourceInformationMarkerStart(r22, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int r117 = ComposablesKt.getCurrentCompositeKeyHash(r22, 0);
            CompositionLocalMap r118 = r22.getCurrentCompositionLocalMap();
            Modifier r31 = ComposedModifierKt.materializeModifier(r22, r30);
            Function0 r32 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(r22, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if ((r22.getApplier() instanceof Applier) == true) goto L61;
            ComposablesKt.invalidApplier();
        L61:
            r22.startReusableNode();
            if (r22.getInserting() == false) goto L64;
            r22.createNode(r32);
        L65:
            Composer r33 = Updater.constructor-impl(r22);
            Updater.set-impl(r33, r116, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(r33, r118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 r119 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (r33.getInserting() == false) goto L68;
        L69:
            r33.updateRememberedValue(Integer.valueOf(r117));
            r33.apply(Integer.valueOf(r117), r119);
        L70:
            Updater.set-impl(r33, r31, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(r22, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            r24.invoke(RowScopeInstance.INSTANCE, r22, 6);
            ComposerKt.sourceInformationMarkerEnd(r22);
            r22.endNode();
            ComposerKt.sourceInformationMarkerEnd(r22);
            ComposerKt.sourceInformationMarkerEnd(r22);
            ComposerKt.sourceInformationMarkerEnd(r22);
            Modifier r34 = Modifier.Companion;
            ComposerKt.sourceInformationMarkerStart(r22, -358959670, "CC(remember):SwipeToDismiss.kt#9igjgp");
            boolean r35 = r22.changed(r25);
            Object r120 = r22.rememberedValue();
            if (r35 == false) goto L73;
        L74:
            r120 = new SwipeToDismissKt$SwipeToDismiss$2$$ExternalSyntheticLambda1(r25);
            r22.updateRememberedValue(r120);
        L75:
            ComposerKt.sourceInformationMarkerEnd(r22);
            Modifier r36 = OffsetKt.offset(r34, (Function1) r120);
            ComposerKt.sourceInformationMarkerStart(r22, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy r37 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), r22, 0);
            ComposerKt.sourceInformationMarkerStart(r22, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int r38 = ComposablesKt.getCurrentCompositeKeyHash(r22, 0);
            CompositionLocalMap r39 = r22.getCurrentCompositionLocalMap();
            Modifier r40 = ComposedModifierKt.materializeModifier(r22, r36);
            Function0 r41 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(r22, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if ((r22.getApplier() instanceof Applier) == true) goto L78;
            ComposablesKt.invalidApplier();
        L78:
            r22.startReusableNode();
            if (r22.getInserting() == false) goto L81;
            r22.createNode(r41);
        L82:
            Composer r42 = Updater.constructor-impl(r22);
            Updater.set-impl(r42, r37, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(r42, r39, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 r43 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (r42.getInserting() == false) goto L85;
        L86:
            r42.updateRememberedValue(Integer.valueOf(r38));
            r42.apply(Integer.valueOf(r38), r43);
        L87:
            Updater.set-impl(r42, r40, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(r22, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            r0.invoke(RowScopeInstance.INSTANCE, r22, 6);
            ComposerKt.sourceInformationMarkerEnd(r22);
            r22.endNode();
            ComposerKt.sourceInformationMarkerEnd(r22);
            ComposerKt.sourceInformationMarkerEnd(r22);
            ComposerKt.sourceInformationMarkerEnd(r22);
            ComposerKt.sourceInformationMarkerEnd(r22);
            ComposerKt.sourceInformationMarkerEnd(r22);
            r22.endNode();
            ComposerKt.sourceInformationMarkerEnd(r22);
            ComposerKt.sourceInformationMarkerEnd(r22);
            ComposerKt.sourceInformationMarkerEnd(r22);
            if (ComposerKt.isTraceInProgress() == false) goto L93;
            ComposerKt.traceEventEnd();
            return;
        L93:
            return;
        L85:
            if (Intrinsics.areEqual(r42.rememberedValue(), Integer.valueOf(r38)) == true) goto L87;
        L81:
            r22.useNode();
            goto L82
        L73:
            if (r120 != Composer.Companion.getEmpty()) goto L75;
        L68:
            if (Intrinsics.areEqual(r33.rememberedValue(), Integer.valueOf(r117)) == true) goto L70;
        L64:
            r22.useNode();
            goto L65
        L56:
            if (Intrinsics.areEqual(r115.rememberedValue(), Integer.valueOf(r112)) == true) goto L58;
        L52:
            r22.useNode();
            goto L53
        L45:
            r111 = false;
            goto L46
        L37:
            r18 = 20.0f;
            goto L39
        L32:
            if (r15 != Composer.Companion.getEmpty()) goto L34;
        L22:
            r13 = false;
            goto L23
        L13:
            r5 = false;
            goto L15
        L7:
            r3 = 2;
            goto L8
        L9:
            r2 = r21;
            r4 = r23;
            goto L11
        }

        private static final ThresholdConfig invoke$lambda$1$lambda$0(Function1 r0, DismissValue r1, DismissValue r2) {
            DismissDirection r3 = SwipeToDismissKt.access$getDismissDirection(r1, r2);
            Intrinsics.checkNotNull(r3);
            return (ThresholdConfig) r0.invoke(r3);
        }

        private static final IntOffset invoke$lambda$4$lambda$3$lambda$2(DismissState r4, Density r5) {
            return IntOffset.box-impl(IntOffset.constructor-impl((((long) MathKt.roundToInt(((Number) r4.getOffset().getValue()).floatValue())) << 32) | (((long) 0) & 4294967295L)));
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$-J5bj3uXuVxeeMUQCfsYxevTZPU, reason: not valid java name */
    public static /* synthetic */ boolean m2522$r8$lambda$J5bj3uXuVxeeMUQCfsYxevTZPU(DismissValue r0) {
        return rememberDismissState$lambda$1$lambda$0(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$85M-gmMgi4qEvCF-sH3FgVvGQms, reason: not valid java name */
    public static /* synthetic */ FixedThreshold m2523$r8$lambda$85MgmMgi4qEvCFsH3FgVvGQms(DismissDirection r0) {
        return SwipeToDismiss$lambda$5$lambda$4(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$TRPwUQUEMWiRmK14zIag-vd0654, reason: not valid java name */
    public static /* synthetic */ Unit m2524$r8$lambda$TRPwUQUEMWiRmK14zIagvd0654(DismissState r0, Modifier r1, Set r2, Function1 r3, Function3 r4, Function3 r5, int r6, int r7, Composer r8, int r9) {
        return SwipeToDismiss$lambda$6(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    /* JADX INFO: renamed from: $r8$lambda$h-NvyFwgOjxdD5KBIDUELlVdgIs, reason: not valid java name */
    public static /* synthetic */ DismissState m2525$r8$lambda$hNvyFwgOjxdD5KBIDUELlVdgIs(DismissValue r0, Function1 r1) {
        return rememberDismissState$lambda$3$lambda$2(r0, r1);
    }

    private static final Unit SwipeToDismiss$lambda$6(DismissState r10, Modifier r11, Set r12, Function1 r13, Function3 r14, Function3 r15, int r16, int r17, Composer r18, int r19) {
        SwipeToDismiss(r10, r11, r12, r13, r14, r15, r18, RecomposeScopeImplKt.updateChangedFlags(r16 | 1), r17);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ DismissDirection access$getDismissDirection(DismissValue r0, DismissValue r1) {
        return getDismissDirection(r0, r1);
    }

    private static final boolean rememberDismissState$lambda$1$lambda$0(DismissValue r0) {
        return true;
    }

    public static final DismissState rememberDismissState(final DismissValue r6, final Function1<? super DismissValue, Boolean> r7, Composer r8, int r9, int r10) {
        ComposerKt.sourceInformationMarkerStart(r8, -1753522702, "C(rememberDismissState)N(initialValue,confirmStateChange)134@5287L8,136@5391L62,136@5326L127:SwipeToDismiss.kt#jmzs0o");
        if ((r10 & 1) == 0) goto L6;
        r6 = DismissValue.Default;
    L6:
        if ((r10 & 2) == 0) goto L12;
        ComposerKt.sourceInformationMarkerStart(r8, -1508131558, "CC(remember):SwipeToDismiss.kt#9igjgp");
        Object r11 = r8.rememberedValue();
        if (r11 != Composer.Companion.getEmpty()) goto L10;
        r11 = new SwipeToDismissKt$$ExternalSyntheticLambda0();
        r8.updateRememberedValue(r11);
    L10:
        r7 = (Function1) r11;
        ComposerKt.sourceInformationMarkerEnd(r8);
    L12:
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventStart(-1753522702, r9, -1, "androidx.compose.material.rememberDismissState (SwipeToDismiss.kt:135)");
    L14:
        Object[] r1 = new Object[0];
        Saver<DismissState, DismissValue> r2 = DismissState.Companion.Saver(r7);
        ComposerKt.sourceInformationMarkerStart(r8, -1508128176, "CC(remember):SwipeToDismiss.kt#9igjgp");
        boolean r4 = true;
        if (((r9 & 14) ^ 6) <= 4) goto L19;
        if (r8.changed(r6.ordinal()) == false) goto L19;
    L20:
        boolean r0 = true;
    L23:
        if (((r9 & 112) ^ 48) <= 32) goto L27;
        if (r8.changed(r7) == false) goto L27;
    L30:
        boolean r12 = r0 | r4;
        Object r3 = r8.rememberedValue();
        if (r12 == false) goto L33;
    L34:
        r3 = new SwipeToDismissKt$$ExternalSyntheticLambda1(r6, r7);
        r8.updateRememberedValue(r3);
    L35:
        ComposerKt.sourceInformationMarkerEnd(r8);
        DismissState r13 = (DismissState) RememberSaveableKt.rememberSaveable(r1, r2, (Function0) r3, r8, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L38;
        ComposerKt.traceEventEnd();
    L38:
        ComposerKt.sourceInformationMarkerEnd(r8);
        return r13;
    L33:
        if (r3 != Composer.Companion.getEmpty()) goto L35;
    L27:
        if ((r9 & 48) == 32) goto L30;
        r4 = false;
    L19:
        if ((r9 & 6) == 4) goto L20;
        r0 = false;
        goto L23
    }

    private static final DismissState rememberDismissState$lambda$3$lambda$2(DismissValue r1, Function1 r2) {
        return new DismissState(r1, r2);
    }

    private static final FixedThreshold SwipeToDismiss$lambda$5$lambda$4(DismissDirection r2) {
        return new FixedThreshold(DISMISS_THRESHOLD, null);
    }

    public static final void SwipeToDismiss(final DismissState r19, Modifier r20, Set<? extends DismissDirection> r21, Function1<? super DismissDirection, ? extends ThresholdConfig> r22, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r23, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r24, Composer r25, final int r26, final int r27) {
        Composer r12 = r25.startRestartGroup(-9746411);
        ComposerKt.sourceInformation(r12, "C(SwipeToDismiss)N(state,modifier,directions,dismissThresholds,background,dismissContent)160@6423L49,166@6613L1519,166@6584L1548:SwipeToDismiss.kt#jmzs0o");
        if ((r27 & 1) == 0) goto L6;
        int r3 = r26 | 6;
        DismissState r1 = r19;
    L13:
        int r4 = r27 & 2;
        if (r4 == 0) goto L17;
        r3 = r3 | 48;
    L23:
        Modifier r5 = r20;
    L24:
        int r6 = r27 & 4;
        if (r6 == 0) goto L28;
        r3 = r3 | 384;
    L35:
        int r9 = r27 & 8;
        if (r9 == 0) goto L39;
        r3 = r3 | 3072;
    L45:
        Function1<? super DismissDirection, ? extends ThresholdConfig> r10 = r22;
    L47:
        if ((r27 & 16) == 0) goto L50;
        r3 = r3 | 24576;
    L56:
        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r11 = r23;
    L58:
        if ((r27 & 32) == 0) goto L61;
        r3 = r3 | 196608;
    L69:
        if ((74899 & r3) == 74898) goto L71;
        boolean r14 = true;
    L73:
        if (r12.shouldExecute(r14, r3 & 1) == false) goto L93;
        if (r4 == 0) goto L76;
        Modifier r8 = (Modifier) Modifier.Companion;
    L77:
        if (r6 == 0) goto L79;
        Set<? extends DismissDirection> r15 = SetsKt.setOf(new DismissDirection[]{DismissDirection.EndToStart, DismissDirection.StartToEnd});
    L80:
        if (r9 == 0) goto L85;
        ComposerKt.sourceInformationMarkerStart(r12, -776357210, "CC(remember):SwipeToDismiss.kt#9igjgp");
        Object r2 = r12.rememberedValue();
        if (r2 != Composer.Companion.getEmpty()) goto L84;
        r2 = new SwipeToDismissKt$$ExternalSyntheticLambda2();
        r12.updateRememberedValue(r2);
    L84:
        ComposerKt.sourceInformationMarkerEnd(r12);
        Function1<? super DismissDirection, ? extends ThresholdConfig> r16 = (Function1) r2;
    L87:
        if (ComposerKt.isTraceInProgress() == false) goto L89;
        ComposerKt.traceEventStart(-9746411, r3, -1, "androidx.compose.material.SwipeToDismiss (SwipeToDismiss.kt:166)");
    L89:
        Set<? extends DismissDirection> r7 = r15;
        BoxWithConstraintsKt.BoxWithConstraints(r8, null, false, ComposableLambdaKt.rememberComposableLambda(-1281726977, true, new AnonymousClass2(r15, r16, r1, r11, r24), r12, 54), r12, ((r3 >> 3) & 14) | 3072, 6);
        if (ComposerKt.isTraceInProgress() == false) goto L92;
        ComposerKt.traceEventEnd();
    L92:
        final Set<? extends DismissDirection> r13 = r7;
        final Modifier r17 = r8;
        final Function1<? super DismissDirection, ? extends ThresholdConfig> r18 = r16;
    L94:
        ScopeUpdateScope r28 = r12.endRestartGroup();
        if (r28 == null) goto L98;
        r28.updateScope(new SwipeToDismissKt$$ExternalSyntheticLambda3(r19, r17, r13, r18, r23, r24, r26, r27));
        return;
    L98:
        return;
    L85:
        r16 = r10;
        goto L87
    L79:
        r15 = r21;
        goto L80
    L76:
        r8 = r5;
        goto L77
    L93:
        r12.skipToGroupEnd();
        r13 = r21;
        r17 = r5;
        r18 = r10;
        goto L94
    L71:
        r14 = false;
        goto L73
    L61:
        if ((r26 & 196608) != 0) goto L69;
        if (r12.changedInstance(r24) == false) goto L65;
        int r110 = 131072;
    L66:
        r3 = r3 | r110;
        goto L69
    L65:
        r110 = 65536;
        goto L66
    L50:
        if ((r26 & 24576) != 0) goto L56;
        r11 = r23;
        if (r12.changedInstance(r11) == false) goto L54;
        int r111 = 16384;
    L55:
        r3 = r3 | r111;
        goto L58
    L54:
        r111 = 8192;
        goto L55
    L39:
        if ((r26 & 3072) != 0) goto L45;
        r10 = r22;
        if (r12.changedInstance(r10) == false) goto L43;
        int r112 = 2048;
    L44:
        r3 = r3 | r112;
        goto L47
    L43:
        r112 = 1024;
        goto L44
    L28:
        if ((r26 & 384) != 0) goto L35;
        if (r12.changedInstance(r21) == false) goto L32;
        int r29 = 256;
    L33:
        r3 = r3 | r29;
        goto L35
    L32:
        r29 = 128;
        goto L33
    L17:
        if ((r26 & 48) != 0) goto L23;
        r5 = r20;
        if (r12.changed(r5) == false) goto L21;
        int r30 = 32;
    L22:
        r3 = r3 | r30;
        goto L24
    L21:
        r30 = 16;
        goto L22
    L6:
        if ((r26 & 6) != 0) goto L12;
        r1 = r19;
        if (r12.changed(r1) == false) goto L10;
        int r31 = 4;
    L11:
        r3 = r31 | r26;
        goto L13
    L10:
        r31 = 2;
        goto L11
    L12:
        r1 = r19;
        r3 = r26;
        goto L13
    }

    private static final DismissDirection getDismissDirection(DismissValue r2, DismissValue r3) {
        if (r2 == r3) goto L5;
    L7:
        if (r2 == r3) goto L9;
    L12:
        if (r2 != r3) goto L18;
        if (r2 != DismissValue.DismissedToStart) goto L18;
        return DismissDirection.EndToStart;
    L18:
        if (r2 != DismissValue.Default) goto L24;
        if (r3 != DismissValue.DismissedToEnd) goto L24;
        return DismissDirection.StartToEnd;
    L24:
        if (r2 != DismissValue.Default) goto L30;
        if (r3 != DismissValue.DismissedToStart) goto L30;
        return DismissDirection.EndToStart;
    L30:
        if (r2 != DismissValue.DismissedToEnd) goto L36;
        if (r3 != DismissValue.Default) goto L36;
        return DismissDirection.StartToEnd;
    L36:
        if (r2 == DismissValue.DismissedToStart) goto L38;
    L41:
        return null;
    L38:
        if (r3 != DismissValue.Default) goto L41;
        return DismissDirection.EndToStart;
    L9:
        if (r2 != DismissValue.DismissedToEnd) goto L12;
        return DismissDirection.StartToEnd;
    L5:
        if (r2 != DismissValue.Default) goto L7;
        return null;
    }

    static {
        DISMISS_THRESHOLD = Dp.constructor-impl(56);
    }
}
