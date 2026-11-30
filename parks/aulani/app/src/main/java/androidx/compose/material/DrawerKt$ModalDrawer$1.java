package androidx.compose.material;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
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
final class DrawerKt$ModalDrawer$1 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
    final /* synthetic */ Function2<Composer, Integer, Unit> $content;
    final /* synthetic */ long $drawerBackgroundColor;
    final /* synthetic */ Function3<ColumnScope, Composer, Integer, Unit> $drawerContent;
    final /* synthetic */ long $drawerContentColor;
    final /* synthetic */ float $drawerElevation;
    final /* synthetic */ Shape $drawerShape;
    final /* synthetic */ DrawerState $drawerState;
    final /* synthetic */ boolean $gesturesEnabled;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ long $scrimColor;

    public static /* synthetic */ Unit $r8$lambda$WXd5oJT8CmUOzhcEIeygqdKXwdg(DrawerState r0, Density r1, float r2, float r3) {
        return invoke$lambda$2$lambda$1(r0, r1, r2, r3);
    }

    public static /* synthetic */ float $r8$lambda$XsSAap1ovvzZEjY5EJSrX_LReAQ(float r0, float r1, DrawerState r2) {
        return invoke$lambda$14$lambda$7$lambda$6(r0, r1, r2);
    }

    public static /* synthetic */ IntOffset $r8$lambda$b_vZvrxpCNxPoAru6zha9xTqhCI(DrawerState r0, Density r1) {
        return invoke$lambda$14$lambda$10$lambda$9(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$ejRsoUI-sOQKs2tu482S7-tTo-U, reason: not valid java name */
    public static /* synthetic */ Unit m2337$r8$lambda$ejRsoUIsOQKs2tu482S7tToU(float r0, float r1, DraggableAnchorsConfig r2) {
        return invoke$lambda$2$lambda$1$lambda$0(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$hb8HDy_clXwXxTvrVOVkrDnntDI(boolean r0, DrawerState r1, CoroutineScope r2) {
        return invoke$lambda$14$lambda$5$lambda$4(r0, r1, r2);
    }

    public static /* synthetic */ boolean $r8$lambda$xPOgaQ2yFnTsR0ag1PpelqocJHE(DrawerState r0, CoroutineScope r1) {
        return invoke$lambda$14$lambda$13$lambda$12$lambda$11(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$yNJi1u9NsaU6AU0ZXhkr5fQa00M(String r0, DrawerState r1, CoroutineScope r2, SemanticsPropertyReceiver r3) {
        return invoke$lambda$14$lambda$13$lambda$12(r0, r1, r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    DrawerKt$ModalDrawer$1(DrawerState r1, boolean r2, CoroutineScope r3, long r4, Shape r6, long r7, long r9, float r11, Function2<? super Composer, ? super Integer, Unit> r12, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r13) {
        this.$drawerState = r1;
        this.$gesturesEnabled = r2;
        this.$scope = r3;
        this.$scrimColor = r4;
        this.$drawerShape = r6;
        this.$drawerBackgroundColor = r7;
        this.$drawerContentColor = r9;
        this.$drawerElevation = r11;
        this.$content = r12;
        this.$drawerContent = r13;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3) {
        invoke((BoxWithConstraintsScope) r1, (Composer) r2, ((Number) r3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(BoxWithConstraintsScope r34, Composer r35, int r36) {
        ComposerKt.sourceInformation(r35, "C472@18435L7,473@18462L274,473@18451L285,482@18779L7,483@18818L2653:Drawer.kt#jmzs0o");
        if ((r36 & 6) != 0) goto L9;
        BoxWithConstraintsScope r1 = r34;
        if (r35.changed(r1) == false) goto L7;
        int r2 = 4;
    L8:
        int r3 = r36 | r2;
    L11:
        if ((r3 & 19) == 18) goto L13;
        boolean r4 = true;
    L15:
        if (r35.shouldExecute(r4, r3 & 1) == true) goto L17;
        r35.skipToGroupEnd();
        return;
    L17:
        if (ComposerKt.isTraceInProgress() == false) goto L19;
        ComposerKt.traceEventStart(-1549911011, r3, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:464)");
    L19:
        long r9 = r1.mo886getConstraintsmsEJaDk();
        if (Constraints.getHasBoundedWidth-impl(r9) == false) goto L79;
        final float r5 = -Constraints.getMaxWidth-impl(r9);
        CompositionLocal r6 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r35, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r7 = r35.consume(r6);
        ComposerKt.sourceInformationMarkerEnd(r35);
        final Density r8 = (Density) r7;
        ComposerKt.sourceInformationMarkerStart(r35, 889183407, "CC(remember):Drawer.kt#9igjgp");
        boolean r10 = (r35.changed(this.$drawerState) | r35.changed(r8)) | r35.changed(r5);
        final DrawerState r11 = this.$drawerState;
        Object r12 = r35.rememberedValue();
        final float r14 = 0.0f;
        if (r10 == false) goto L24;
    L25:
        r12 = new DrawerKt$ModalDrawer$1$$ExternalSyntheticLambda1(r11, r8, r5, r14);
        r35.updateRememberedValue(r12);
    L26:
        ComposerKt.sourceInformationMarkerEnd(r35);
        EffectsKt.SideEffect((Function0) r12, r35, 0);
        CompositionLocal r13 = CompositionLocalsKt.getLocalLayoutDirection();
        ComposerKt.sourceInformationMarkerStart(r35, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r15 = r35.consume(r13);
        ComposerKt.sourceInformationMarkerEnd(r35);
        if (r15 != LayoutDirection.Rtl) goto L29;
        boolean r19 = true;
    L30:
        Modifier r16 = AnchoredDraggableKt.anchoredDraggable$default(Modifier.Companion, this.$drawerState.getAnchoredDraggableState$material(), Orientation.Horizontal, this.$gesturesEnabled, r19, null, false, 48, null);
        final DrawerState r17 = this.$drawerState;
        final boolean r18 = this.$gesturesEnabled;
        final CoroutineScope r20 = this.$scope;
        long r110 = this.$scrimColor;
        Shape r21 = this.$drawerShape;
        long r22 = this.$drawerBackgroundColor;
        long r23 = this.$drawerContentColor;
        float r24 = this.$drawerElevation;
        Function2<Composer, Integer, Unit> r25 = this.$content;
        final Function3<ColumnScope, Composer, Integer, Unit> r0 = this.$drawerContent;
        ComposerKt.sourceInformationMarkerStart(r35, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r111 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r35, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r27 = ComposablesKt.getCurrentCompositeKeyHash(r35, 0);
        CompositionLocalMap r26 = r35.getCurrentCompositionLocalMap();
        Modifier r28 = ComposedModifierKt.materializeModifier(r35, r16);
        Function0 r29 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r35, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r35.getApplier() instanceof Applier) == true) goto L33;
        ComposablesKt.invalidApplier();
    L33:
        r35.startReusableNode();
        if (r35.getInserting() == false) goto L36;
        r35.createNode(r29);
    L37:
        Composer r30 = Updater.constructor-impl(r35);
        Updater.set-impl(r30, r111, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r30, r26, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r31 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r30.getInserting() == false) goto L40;
    L41:
        r30.updateRememberedValue(Integer.valueOf(r27));
        r30.apply(Integer.valueOf(r27), r31);
    L42:
        Updater.set-impl(r30, r28, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r35, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r32 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r35, -215522521, "C491@19100L17,494@19206L358,504@19593L70,492@19130L584,507@19748L33,510@19868L7,518@20348L58,520@20499L679,539@21374L87,508@19794L1667:Drawer.kt#jmzs0o");
        ComposerKt.sourceInformationMarkerStart(r35, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        Modifier r33 = Modifier.Companion;
        MeasurePolicy r37 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r35, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r38 = ComposablesKt.getCurrentCompositeKeyHash(r35, 0);
        CompositionLocalMap r112 = r35.getCurrentCompositionLocalMap();
        Modifier r39 = ComposedModifierKt.materializeModifier(r35, r33);
        Function0 r113 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r35, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r35.getApplier() instanceof Applier) == true) goto L45;
        ComposablesKt.invalidApplier();
    L45:
        r35.startReusableNode();
        if (r35.getInserting() == false) goto L48;
        r35.createNode(r113);
    L49:
        Composer r114 = Updater.constructor-impl(r35);
        Updater.set-impl(r114, r37, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r114, r112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r40 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r114.getInserting() == false) goto L52;
    L53:
        r114.updateRememberedValue(Integer.valueOf(r38));
        r114.apply(Integer.valueOf(r38), r40);
    L54:
        Updater.set-impl(r114, r39, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r35, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r41 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r35, -1269670255, "C491@19106L9:Drawer.kt#jmzs0o");
        r25.invoke(r35, 0);
        ComposerKt.sourceInformationMarkerEnd(r35);
        ComposerKt.sourceInformationMarkerEnd(r35);
        r35.endNode();
        ComposerKt.sourceInformationMarkerEnd(r35);
        ComposerKt.sourceInformationMarkerEnd(r35);
        ComposerKt.sourceInformationMarkerEnd(r35);
        boolean r42 = r17.isOpen();
        ComposerKt.sourceInformationMarkerStart(r35, -561140279, "CC(remember):Drawer.kt#9igjgp");
        boolean r43 = (r35.changed(r18) | r35.changed(r17)) | r35.changedInstance(r20);
        Object r44 = r35.rememberedValue();
        if (r43 == false) goto L57;
    L58:
        r44 = new DrawerKt$ModalDrawer$1$$ExternalSyntheticLambda2(r18, r17, r20);
        r35.updateRememberedValue(r44);
    L59:
        Function0 r45 = (Function0) r44;
        ComposerKt.sourceInformationMarkerEnd(r35);
        ComposerKt.sourceInformationMarkerStart(r35, -561128183, "CC(remember):Drawer.kt#9igjgp");
        boolean r46 = r35.changed(r5) | r35.changed(r17);
        Object r47 = r35.rememberedValue();
        if (r46 == false) goto L62;
    L63:
        final float r48 = 0.0f;
        r47 = new DrawerKt$ModalDrawer$1$$ExternalSyntheticLambda3(r5, r48, r17);
        r35.updateRememberedValue(r47);
    L64:
        ComposerKt.sourceInformationMarkerEnd(r35);
        DrawerKt.m2329access$ScrimBx497Mc(r42, r45, (Function0) r47, r110, r35, 0);
        final String r49 = Strings_androidKt.m2512getString4foXLRw(Strings.Companion.m2508getNavigationMenuUdPEhr4(), r35, 6);
        CompositionLocal r50 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r35, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r51 = r35.consume(r50);
        ComposerKt.sourceInformationMarkerEnd(r35);
        Density r52 = (Density) r51;
        Modifier r53 = SizeKt.m1086sizeInqDBjuR0(Modifier.Companion, r52.toDp-u2uoSUM(Constraints.getMinWidth-impl(r9)), r52.toDp-u2uoSUM(Constraints.getMinHeight-impl(r9)), r52.toDp-u2uoSUM(Constraints.getMaxWidth-impl(r9)), r52.toDp-u2uoSUM(Constraints.getMaxHeight-impl(r9)));
        ComposerKt.sourceInformationMarkerStart(r35, -561104035, "CC(remember):Drawer.kt#9igjgp");
        boolean r54 = r35.changed(r17);
        Object r55 = r35.rememberedValue();
        if (r54 == false) goto L67;
    L68:
        r55 = new DrawerKt$ModalDrawer$1$$ExternalSyntheticLambda4(r17);
        r35.updateRememberedValue(r55);
    L69:
        ComposerKt.sourceInformationMarkerEnd(r35);
        Modifier r56 = PaddingKt.m1028paddingqDBjuR0$default(OffsetKt.offset(r53, (Function1) r55), 0.0f, 0.0f, DrawerKt.access$getEndDrawerPadding$p(), 0.0f, 11, null);
        ComposerKt.sourceInformationMarkerStart(r35, -561098582, "CC(remember):Drawer.kt#9igjgp");
        boolean r57 = (r35.changed(r49) | r35.changed(r17)) | r35.changedInstance(r20);
        Object r58 = r35.rememberedValue();
        if (r57 == false) goto L72;
    L73:
        r58 = new DrawerKt$ModalDrawer$1$$ExternalSyntheticLambda5(r49, r17, r20);
        r35.updateRememberedValue(r58);
    L74:
        ComposerKt.sourceInformationMarkerEnd(r35);
        SurfaceKt.m2514SurfaceFjzlyU(SemanticsModifierKt.semantics$default(r56, false, (Function1) r58, 1, null), r21, r22, r23, null, r24, ComposableLambdaKt.rememberComposableLambda(1265707871, true, new DrawerKt$ModalDrawer$1$2$7(r0), r35, 54), r35, 1572864, 16);
        ComposerKt.sourceInformationMarkerEnd(r35);
        ComposerKt.sourceInformationMarkerEnd(r35);
        r35.endNode();
        ComposerKt.sourceInformationMarkerEnd(r35);
        ComposerKt.sourceInformationMarkerEnd(r35);
        ComposerKt.sourceInformationMarkerEnd(r35);
        if (ComposerKt.isTraceInProgress() == false) goto L82;
        ComposerKt.traceEventEnd();
        return;
    L82:
        return;
    L72:
        if (r58 != Composer.Companion.getEmpty()) goto L74;
    L67:
        if (r55 != Composer.Companion.getEmpty()) goto L69;
    L62:
        if (r47 != Composer.Companion.getEmpty()) goto L64;
    L57:
        if (r44 != Composer.Companion.getEmpty()) goto L59;
    L52:
        if (Intrinsics.areEqual(r114.rememberedValue(), Integer.valueOf(r38)) == true) goto L54;
    L48:
        r35.useNode();
        goto L49
    L40:
        if (Intrinsics.areEqual(r30.rememberedValue(), Integer.valueOf(r27)) == true) goto L42;
    L36:
        r35.useNode();
        goto L37
    L29:
        r19 = false;
        goto L30
    L24:
        if (r12 != Composer.Companion.getEmpty()) goto L26;
    L79:
        throw new IllegalStateException("Drawer shouldn't have infinite width");
    L13:
        r4 = false;
        goto L15
    L7:
        r2 = 2;
        goto L8
    L9:
        r1 = r34;
        r3 = r36;
        goto L11
    }

    private static final Unit invoke$lambda$2$lambda$1(DrawerState r0, Density r1, final float r2, final float r3) {
        r0.setDensity$material(r1);
        DraggableAnchors r4 = AnchoredDraggableKt.DraggableAnchors(new DrawerKt$ModalDrawer$1$$ExternalSyntheticLambda6(r2, r3));
        AnchoredDraggableState.updateAnchors$default(r0.getAnchoredDraggableState$material(), r4, null, 2, null);
        return Unit.INSTANCE;
    }

    private static final Unit invoke$lambda$2$lambda$1$lambda$0(float r1, float r2, DraggableAnchorsConfig r3) {
        r3.at(DrawerValue.Closed, r1);
        r3.at(DrawerValue.Open, r2);
        return Unit.INSTANCE;
    }

    private static final Unit invoke$lambda$14$lambda$5$lambda$4(boolean r7, DrawerState r8, CoroutineScope r9) {
        if (r7 == false) goto L7;
        if (((Boolean) r8.getAnchoredDraggableState$material().getConfirmValueChange$material().invoke(DrawerValue.Closed)).booleanValue() == false) goto L7;
        BuildersKt.launch$default(r9, null, null, new DrawerKt$ModalDrawer$1$2$2$1$1(r8, null), 3, null);
    L7:
        return Unit.INSTANCE;
    }

    private static final float invoke$lambda$14$lambda$7$lambda$6(float r0, float r1, DrawerState r2) {
        return DrawerKt.access$calculateFraction(r0, r1, r2.requireOffset$material());
    }

    private static final IntOffset invoke$lambda$14$lambda$10$lambda$9(DrawerState r4, Density r5) {
        return IntOffset.box-impl(IntOffset.constructor-impl((((long) MathKt.roundToInt(r4.requireOffset$material())) << 32) | (((long) 0) & 4294967295L)));
    }

    private static final Unit invoke$lambda$14$lambda$13$lambda$12(String r0, final DrawerState r1, final CoroutineScope r2, SemanticsPropertyReceiver r3) {
        SemanticsPropertiesKt.setPaneTitle(r3, r0);
        if (r1.isOpen() == false) goto L6;
        SemanticsPropertiesKt.dismiss$default(r3, null, new DrawerKt$ModalDrawer$1$$ExternalSyntheticLambda0(r1, r2), 1, null);
    L6:
        return Unit.INSTANCE;
    }

    private static final boolean invoke$lambda$14$lambda$13$lambda$12$lambda$11(DrawerState r8, CoroutineScope r9) {
        if (((Boolean) r8.getAnchoredDraggableState$material().getConfirmValueChange$material().invoke(DrawerValue.Closed)).booleanValue() == false) goto L7;
        BuildersKt.launch$default(r9, null, null, new DrawerKt$ModalDrawer$1$2$6$1$1$1(r8, null), 3, null);
        return true;
    L7:
        return true;
    }
}
