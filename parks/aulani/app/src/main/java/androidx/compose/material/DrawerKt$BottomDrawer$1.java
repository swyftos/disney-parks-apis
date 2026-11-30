package androidx.compose.material;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Drawer.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class DrawerKt$BottomDrawer$1 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
    final /* synthetic */ Function2<Composer, Integer, Unit> $content;
    final /* synthetic */ long $drawerBackgroundColor;
    final /* synthetic */ Function3<ColumnScope, Composer, Integer, Unit> $drawerContent;
    final /* synthetic */ long $drawerContentColor;
    final /* synthetic */ float $drawerElevation;
    final /* synthetic */ Shape $drawerShape;
    final /* synthetic */ BottomDrawerState $drawerState;
    final /* synthetic */ boolean $gesturesEnabled;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ long $scrimColor;

    /* JADX INFO: compiled from: Drawer.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r0 = new int[BottomDrawerValue.values().length];
            r0[BottomDrawerValue.Closed.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[BottomDrawerValue.Open.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[BottomDrawerValue.Expanded.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            $EnumSwitchMapping$0 = r0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$0-vHYZA1m8GdQtRJjszDyOeqLyM, reason: not valid java name */
    public static /* synthetic */ IntOffset m2330$r8$lambda$0vHYZA1m8GdQtRJjszDyOeqLyM(BottomDrawerState r0, Density r1) {
        return invoke$lambda$11$lambda$7$lambda$6(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$9WZhue75BJjJB5-O9S1aMhMG_98, reason: not valid java name */
    public static /* synthetic */ Unit m2331$r8$lambda$9WZhue75BJjJB5O9S1aMhMG_98(String r0, BottomDrawerState r1, CoroutineScope r2, SemanticsPropertyReceiver r3) {
        return invoke$lambda$11$lambda$10$lambda$9(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit $r8$lambda$C6N08jCBAivVKF9pPv5PgMkuU10(BottomDrawerState r0, float r1, boolean r2, IntSize r3) {
        return invoke$lambda$11$lambda$5$lambda$4(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit $r8$lambda$JQDhGwlQQsjdzsjn1AZ54Y8AFRs(boolean r0, BottomDrawerState r1, CoroutineScope r2) {
        return invoke$lambda$11$lambda$2$lambda$1(r0, r1, r2);
    }

    public static /* synthetic */ boolean $r8$lambda$eIGbCtGBVoTAqNhMSOlBiG1ev84(BottomDrawerState r0, CoroutineScope r1) {
        return invoke$lambda$11$lambda$10$lambda$9$lambda$8(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$zEsNV5Q_EvqG8liedWLvKLliE6Q(float r0, float r1, boolean r2, DraggableAnchorsConfig r3) {
        return invoke$lambda$11$lambda$5$lambda$4$lambda$3(r0, r1, r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    DrawerKt$BottomDrawer$1(boolean r1, BottomDrawerState r2, Function2<? super Composer, ? super Integer, Unit> r3, long r4, CoroutineScope r6, Shape r7, long r8, long r10, float r12, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r13) {
        this.$gesturesEnabled = r1;
        this.$drawerState = r2;
        this.$content = r3;
        this.$scrimColor = r4;
        this.$scope = r6;
        this.$drawerShape = r7;
        this.$drawerBackgroundColor = r8;
        this.$drawerContentColor = r10;
        this.$drawerElevation = r12;
        this.$drawerContent = r13;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3) {
        invoke((BoxWithConstraintsScope) r1, (Composer) r2, ((Number) r3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(BoxWithConstraintsScope r25, Composer r26, int r27) {
        ComposerKt.sourceInformation(r26, "C594@24017L7,606@24452L7,617@24824L3657:Drawer.kt#jmzs0o");
        if ((r27 & 6) != 0) goto L9;
        BoxWithConstraintsScope r1 = r25;
        if (r26.changed(r1) == false) goto L7;
        int r3 = 4;
    L8:
        int r4 = r27 | r3;
    L11:
        if ((r4 & 19) == 18) goto L13;
        boolean r5 = true;
    L15:
        if (r26.shouldExecute(r5, r4 & 1) == true) goto L17;
        r26.skipToGroupEnd();
        return;
    L17:
        if (ComposerKt.isTraceInProgress() == false) goto L19;
        ComposerKt.traceEventStart(468886998, r4, -1, "androidx.compose.material.BottomDrawer.<anonymous> (Drawer.kt:591)");
    L19:
        final float r6 = Constraints.getMaxHeight-impl(r1.mo886getConstraintsmsEJaDk());
        if (Constraints.getMaxWidth-impl(r1.mo886getConstraintsmsEJaDk()) <= Constraints.getMaxHeight-impl(r1.mo886getConstraintsmsEJaDk())) goto L22;
        final boolean r9 = true;
    L23:
        CompositionLocal r7 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r26, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r8 = r26.consume(r7);
        ComposerKt.sourceInformationMarkerEnd(r26);
        Density r10 = (Density) r8;
        Modifier r11 = SizeKt.m1087sizeInqDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, r10.toDp-u2uoSUM(Constraints.getMaxWidth-impl(r1.mo886getConstraintsmsEJaDk())), r10.toDp-u2uoSUM(Constraints.getMaxHeight-impl(r1.mo886getConstraintsmsEJaDk())), 3, null);
        if (this.$gesturesEnabled == false) goto L26;
        Modifier r2 = NestedScrollModifierKt.nestedScroll$default(Modifier.Companion, this.$drawerState.getNestedScrollConnection$material(), null, 2, null);
    L27:
        CompositionLocal r12 = CompositionLocalsKt.getLocalLayoutDirection();
        ComposerKt.sourceInformationMarkerStart(r26, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r13 = r26.consume(r12);
        ComposerKt.sourceInformationMarkerEnd(r26);
        if (r13 != LayoutDirection.Rtl) goto L30;
        boolean r17 = true;
    L31:
        Modifier r14 = AnchoredDraggableKt.anchoredDraggable$default(Modifier.Companion.then(r2), this.$drawerState.getAnchoredDraggableState$material(), Orientation.Vertical, this.$gesturesEnabled, r17, null, false, 48, null);
        Function2<Composer, Integer, Unit> r15 = this.$content;
        long r16 = this.$scrimColor;
        final boolean r18 = this.$gesturesEnabled;
        final BottomDrawerState r19 = this.$drawerState;
        final CoroutineScope r110 = this.$scope;
        Shape r20 = this.$drawerShape;
        long r111 = this.$drawerBackgroundColor;
        long r21 = this.$drawerContentColor;
        float r22 = this.$drawerElevation;
        final Function3<ColumnScope, Composer, Integer, Unit> r0 = this.$drawerContent;
        ComposerKt.sourceInformationMarkerStart(r26, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r23 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r26, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r24 = ComposablesKt.getCurrentCompositeKeyHash(r26, 0);
        CompositionLocalMap r28 = r26.getCurrentCompositionLocalMap();
        Modifier r29 = ComposedModifierKt.materializeModifier(r26, r14);
        Function0 r30 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r26, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r26.getApplier() instanceof Applier) == true) goto L34;
        ComposablesKt.invalidApplier();
    L34:
        r26.startReusableNode();
        if (r26.getInserting() == false) goto L37;
        r26.createNode(r30);
    L38:
        Composer r31 = Updater.constructor-impl(r26);
        Updater.set-impl(r31, r23, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r31, r28, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r32 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r31.getInserting() == false) goto L41;
    L42:
        r31.updateRememberedValue(Integer.valueOf(r24));
        r31.apply(Integer.valueOf(r24), r32);
    L43:
        Updater.set-impl(r31, r29, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r26, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r33 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r26, -195134127, "C618@24853L9,621@24958L187,619@24875L346,628@25255L33,631@25379L2130,668@27538L66,669@27636L576,686@28408L63,629@25301L3170:Drawer.kt#jmzs0o");
        r15.invoke(r26, 0);
        ComposerKt.sourceInformationMarkerStart(r26, -699031381, "CC(remember):Drawer.kt#9igjgp");
        boolean r34 = (r26.changed(r18) | r26.changedInstance(r19)) | r26.changedInstance(r110);
        Object r35 = r26.rememberedValue();
        if (r34 == false) goto L46;
    L47:
        r35 = new DrawerKt$BottomDrawer$1$$ExternalSyntheticLambda2(r18, r19, r110);
        r26.updateRememberedValue(r35);
    L48:
        Function0 r36 = (Function0) r35;
        ComposerKt.sourceInformationMarkerEnd(r26);
        if (r19.getTargetValue() == BottomDrawerValue.Closed) goto L51;
        boolean r37 = true;
    L52:
        DrawerKt.m2328access$BottomDrawerScrim3JVO9M(r16, r36, r37, r26, 0);
        final String r38 = Strings_androidKt.m2512getString4foXLRw(Strings.Companion.m2508getNavigationMenuUdPEhr4(), r26, 6);
        ComposerKt.sourceInformationMarkerStart(r26, -699015966, "CC(remember):Drawer.kt#9igjgp");
        boolean r39 = (r26.changed(r6) | r26.changed(r9)) | r26.changedInstance(r19);
        Object r40 = r26.rememberedValue();
        if (r39 == false) goto L55;
    L56:
        r40 = new DrawerKt$BottomDrawer$1$$ExternalSyntheticLambda3(r19, r6, r9);
        r26.updateRememberedValue(r40);
    L57:
        ComposerKt.sourceInformationMarkerEnd(r26);
        Modifier r41 = OnRemeasuredModifierKt.onSizeChanged(r11, (Function1) r40);
        ComposerKt.sourceInformationMarkerStart(r26, -698948942, "CC(remember):Drawer.kt#9igjgp");
        boolean r42 = r26.changedInstance(r19);
        Object r43 = r26.rememberedValue();
        if (r42 == false) goto L60;
    L61:
        r43 = new DrawerKt$BottomDrawer$1$$ExternalSyntheticLambda4(r19);
        r26.updateRememberedValue(r43);
    L62:
        ComposerKt.sourceInformationMarkerEnd(r26);
        Modifier r44 = OffsetKt.offset(r41, (Function1) r43);
        ComposerKt.sourceInformationMarkerStart(r26, -698945296, "CC(remember):Drawer.kt#9igjgp");
        boolean r45 = (r26.changed(r38) | r26.changedInstance(r19)) | r26.changedInstance(r110);
        Object r46 = r26.rememberedValue();
        if (r45 == false) goto L65;
    L66:
        r46 = new DrawerKt$BottomDrawer$1$$ExternalSyntheticLambda5(r38, r19, r110);
        r26.updateRememberedValue(r46);
    L67:
        ComposerKt.sourceInformationMarkerEnd(r26);
        SurfaceKt.m2514SurfaceFjzlyU(SemanticsModifierKt.semantics$default(r44, false, (Function1) r46, 1, null), r20, r111, r21, null, r22, ComposableLambdaKt.rememberComposableLambda(1691510868, true, new DrawerKt$BottomDrawer$1$1$5(r0), r26, 54), r26, 1572864, 16);
        ComposerKt.sourceInformationMarkerEnd(r26);
        ComposerKt.sourceInformationMarkerEnd(r26);
        r26.endNode();
        ComposerKt.sourceInformationMarkerEnd(r26);
        ComposerKt.sourceInformationMarkerEnd(r26);
        ComposerKt.sourceInformationMarkerEnd(r26);
        if (ComposerKt.isTraceInProgress() == false) goto L73;
        ComposerKt.traceEventEnd();
        return;
    L73:
        return;
    L65:
        if (r46 != Composer.Companion.getEmpty()) goto L67;
    L60:
        if (r43 != Composer.Companion.getEmpty()) goto L62;
    L55:
        if (r40 != Composer.Companion.getEmpty()) goto L57;
    L51:
        r37 = false;
        goto L52
    L46:
        if (r35 != Composer.Companion.getEmpty()) goto L48;
    L41:
        if (Intrinsics.areEqual(r31.rememberedValue(), Integer.valueOf(r24)) == true) goto L43;
    L37:
        r26.useNode();
        goto L38
    L30:
        r17 = false;
        goto L31
    L26:
        r2 = Modifier.Companion;
        goto L27
    L22:
        r9 = false;
        goto L23
    L13:
        r5 = false;
        goto L15
    L7:
        r3 = 2;
        goto L8
    L9:
        r1 = r25;
        r4 = r27;
        goto L11
    }

    private static final Unit invoke$lambda$11$lambda$2$lambda$1(boolean r7, BottomDrawerState r8, CoroutineScope r9) {
        if (r7 == false) goto L7;
        if (r8.confirmStateChange$material(BottomDrawerValue.Closed) == false) goto L7;
        BuildersKt.launch$default(r9, null, null, new DrawerKt$BottomDrawer$1$1$1$1$1(r8, null), 3, null);
    L7:
        return Unit.INSTANCE;
    }

    private static final Unit invoke$lambda$11$lambda$5$lambda$4(BottomDrawerState r4, final float r5, final boolean r6, IntSize r7) {
        final float r8 = (int) (r7.unbox-impl() & 4294967295L);
        DraggableAnchors<BottomDrawerValue> r9 = AnchoredDraggableKt.DraggableAnchors(new DrawerKt$BottomDrawer$1$$ExternalSyntheticLambda1(r5, r8, r6));
        if (r4.getAnchoredDraggableState$material().getAnchors().getSize() <= 0) goto L6;
    L8:
        int r10 = WhenMappings.$EnumSwitchMapping$0[r4.getTargetValue().ordinal()];
        if (r10 != 1) goto L11;
        BottomDrawerValue r11 = BottomDrawerValue.Closed;
    L25:
        r4.getAnchoredDraggableState$material().updateAnchors(r9, r11);
        return Unit.INSTANCE;
    L11:
        if (r10 == 2) goto L18;
        if (r10 == 3) goto L18;
        throw new NoWhenBranchMatchedException();
    L18:
        if (r9.hasAnchorFor(BottomDrawerValue.Open) == false) goto L21;
        r11 = BottomDrawerValue.Open;
        goto L25
    L21:
        if (r9.hasAnchorFor(BottomDrawerValue.Expanded) == false) goto L23;
        r11 = BottomDrawerValue.Expanded;
        goto L25
    L23:
        r11 = BottomDrawerValue.Closed;
        goto L25
    L6:
        if (r9.hasAnchorFor(r4.getCurrentValue()) == false) goto L8;
        r11 = r4.getCurrentValue();
        goto L25
    }

    private static final Unit invoke$lambda$11$lambda$5$lambda$4$lambda$3(float r2, float r3, boolean r4, DraggableAnchorsConfig r5) {
        r5.at(BottomDrawerValue.Closed, r2);
        float r0 = 0.5f * r2;
        if (r3 > r0) goto L5;
        if (r4 == true) goto L5;
    L7:
        if (r3 <= 0.0f) goto L10;
        r5.at(BottomDrawerValue.Expanded, Math.max(0.0f, r2 - r3));
    L10:
        return Unit.INSTANCE;
    L5:
        r5.at(BottomDrawerValue.Open, r0);
        goto L7
    }

    private static final IntOffset invoke$lambda$11$lambda$7$lambda$6(BottomDrawerState r4, Density r5) {
        long r6 = ((long) MathKt.roundToInt(r4.requireOffset$material())) & 4294967295L;
        return IntOffset.box-impl(IntOffset.constructor-impl(r6 | (((long) 0) << 32)));
    }

    private static final Unit invoke$lambda$11$lambda$10$lambda$9(String r0, final BottomDrawerState r1, final CoroutineScope r2, SemanticsPropertyReceiver r3) {
        SemanticsPropertiesKt.setPaneTitle(r3, r0);
        if (r1.isOpen() == false) goto L6;
        SemanticsPropertiesKt.dismiss$default(r3, null, new DrawerKt$BottomDrawer$1$$ExternalSyntheticLambda0(r1, r2), 1, null);
    L6:
        return Unit.INSTANCE;
    }

    private static final boolean invoke$lambda$11$lambda$10$lambda$9$lambda$8(BottomDrawerState r8, CoroutineScope r9) {
        if (r8.confirmStateChange$material(BottomDrawerValue.Closed) == false) goto L7;
        BuildersKt.launch$default(r9, null, null, new DrawerKt$BottomDrawer$1$1$4$1$1$1(r8, null), 3, null);
        return true;
    L7:
        return true;
    }
}
