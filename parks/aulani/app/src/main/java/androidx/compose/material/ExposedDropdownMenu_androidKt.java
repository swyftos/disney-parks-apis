package androidx.compose.material;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.Ref;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntRect;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExposedDropdownMenu.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001aQ\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u001c\u0010\b\u001a\u0018\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\n¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0002\u0010\f\u001a\"\u0010\r\u001a\u00020\u0007*\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002\u001a6\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u0005H\u0002¨\u0006\u0019²\u0006\n\u0010\u001a\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\u0017X\u008a\u008e\u0002"}, d2 = {"ExposedDropdownMenuBox", "", "expanded", "", "onExpandedChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Landroidx/compose/material/ExposedDropdownMenuBoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "expandable", "Lkotlin/Function0;", "menuLabel", "", "updateHeight", "windowBounds", "Landroidx/compose/ui/unit/IntRect;", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "verticalMarginInPx", "", "onHeightUpdate", "material", "width", "menuHeight"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ExposedDropdownMenu_androidKt {
    public static /* synthetic */ Unit $r8$lambda$5_7aVkcVoXs0y9ikG2yAnK5LalM(WindowBoundsCalculator r0, Ref r1, int r2, MutableIntState r3) {
        return ExposedDropdownMenuBox$lambda$20$lambda$19(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit $r8$lambda$O7WAXjb1cvDaF3Cu1MP3gw6Re7s(Function1 r0, boolean r1) {
        return ExposedDropdownMenuBox$lambda$14$lambda$13(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$OrGC6YAxn7v4ztAGF2O_Yi2En9g(Ref r0, WindowBoundsCalculator r1, int r2, MutableIntState r3, MutableIntState r4, LayoutCoordinates r5) {
        return ExposedDropdownMenuBox$lambda$12$lambda$11(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ Unit $r8$lambda$TEmUk2cziYW9TGeGd86fPiVKpIA(MutableIntState r0, int r1) {
        return ExposedDropdownMenuBox$lambda$12$lambda$11$lambda$10(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$cVpEKxfWxxY20heW7kYWNPsrSQM(MutableIntState r0, int r1) {
        return ExposedDropdownMenuBox$lambda$20$lambda$19$lambda$18(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$ix0aq-PSsA3C2j6j3sTYMbHAveQ, reason: not valid java name */
    public static /* synthetic */ Unit m2354$r8$lambda$ix0aqPSsA3C2j6j3sTYMbHAveQ(boolean r0, Function1 r1, Modifier r2, Function3 r3, int r4, int r5, Composer r6, int r7) {
        return ExposedDropdownMenuBox$lambda$21(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ Unit $r8$lambda$prv_6PWMC5yRICsMZ4gbLjv5z40(String r0, Function0 r1, SemanticsPropertyReceiver r2) {
        return expandable$lambda$23(r0, r1, r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$sfdG2axVUh52-VRxf1rBm_NCuH8, reason: not valid java name */
    public static /* synthetic */ boolean m2355$r8$lambda$sfdG2axVUh52VRxf1rBm_NCuH8(Function0 r0) {
        return expandable$lambda$23$lambda$22(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$yc59xuTwkI3T1Axr_ZLboI0PTYE(boolean r0, FocusRequester r1) {
        return ExposedDropdownMenuBox$lambda$17$lambda$16(r0, r1);
    }

    private static final Unit ExposedDropdownMenuBox$lambda$21(boolean r7, Function1 r8, Modifier r9, Function3 r10, int r11, int r12, Composer r13, int r14) {
        ExposedDropdownMenuBox(r7, r8, r9, r10, r13, RecomposeScopeImplKt.updateChangedFlags(r11 | 1), r12);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ int access$ExposedDropdownMenuBox$lambda$1(MutableIntState r0) {
        return ExposedDropdownMenuBox$lambda$1(r0);
    }

    public static final /* synthetic */ int access$ExposedDropdownMenuBox$lambda$4(MutableIntState r0) {
        return ExposedDropdownMenuBox$lambda$4(r0);
    }

    public static final void ExposedDropdownMenuBox(final boolean r21, final Function1<? super Boolean, Unit> r22, Modifier r23, final Function3<? super ExposedDropdownMenuBoxScope, ? super Composer, ? super Integer, Unit> r24, Composer r25, final int r26, final int r27) {
        Composer r3 = r25.startRestartGroup(-1337700255);
        ComposerKt.sourceInformation(r3, "C(ExposedDropdownMenuBox)N(expanded,onExpandedChange,modifier,content)95@4064L7,96@4105L32,97@4155L33,98@4211L33,100@4345L37,103@4408L536,116@4970L29,120@5061L414,132@5536L31,133@5597L38,118@5005L727,140@5749L47,140@5738L58,142@5831L273,142@5802L302:ExposedDropdownMenu.kt#jmzs0o");
        if ((r27 & 1) == 0) goto L6;
        int r6 = r26 | 6;
    L14:
        if ((r27 & 2) == 0) goto L17;
        r6 = r6 | 48;
    L23:
        int r8 = r27 & 4;
        if (r8 == 0) goto L27;
        r6 = r6 | 384;
    L33:
        Modifier r10 = r23;
    L35:
        if ((r27 & 8) == 0) goto L38;
        r6 = r6 | 3072;
    L45:
        if ((r6 & 1171) == 1170) goto L47;
        boolean r11 = true;
    L49:
        if (r3.shouldExecute(r11, r6 & 1) == false) goto L122;
        if (r8 == 0) goto L53;
        r10 = (Modifier) Modifier.Companion;
    L53:
        if (ComposerKt.isTraceInProgress() == false) goto L55;
        ComposerKt.traceEventStart(-1337700255, r6, -1, "androidx.compose.material.ExposedDropdownMenuBox (ExposedDropdownMenu.kt:94)");
    L55:
        CompositionLocal r0 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r1 = r3.consume(r0);
        ComposerKt.sourceInformationMarkerEnd(r3);
        final Density r2 = (Density) r1;
        final WindowBoundsCalculator r9 = ExposedDropdownMenu_android.platformWindowBoundsCalculator(r3, 0);
        ComposerKt.sourceInformationMarkerStart(r3, -1334712158, "CC(remember):ExposedDropdownMenu.kt#9igjgp");
        Object r12 = r3.rememberedValue();
        if (r12 != Composer.Companion.getEmpty()) goto L58;
        r12 = SnapshotIntStateKt.mutableIntStateOf(0);
        r3.updateRememberedValue(r12);
    L58:
        final MutableIntState r13 = (MutableIntState) r12;
        ComposerKt.sourceInformationMarkerEnd(r3);
        ComposerKt.sourceInformationMarkerStart(r3, -1334710366, "CC(remember):ExposedDropdownMenu.kt#9igjgp");
        Object r15 = r3.rememberedValue();
        if (r15 != Composer.Companion.getEmpty()) goto L61;
        r15 = SnapshotIntStateKt.mutableIntStateOf(0);
        r3.updateRememberedValue(r15);
    L61:
        final MutableIntState r16 = (MutableIntState) r15;
        ComposerKt.sourceInformationMarkerEnd(r3);
        final int r14 = r2.roundToPx-0680j_4(MenuKt.getMenuVerticalMargin());
        ComposerKt.sourceInformationMarkerStart(r3, -1334706074, "CC(remember):ExposedDropdownMenu.kt#9igjgp");
        Object r17 = r3.rememberedValue();
        if (r17 != Composer.Companion.getEmpty()) goto L64;
        r17 = new Ref();
        r3.updateRememberedValue(r17);
    L64:
        final Ref r18 = (Ref) r17;
        ComposerKt.sourceInformationMarkerEnd(r3);
        int r7 = ExposedDropdownMenuBox$lambda$4(r16);
        int r19 = ExposedDropdownMenuBox$lambda$1(r13);
        ComposerKt.sourceInformationMarkerStart(r3, -1334703559, "CC(remember):ExposedDropdownMenu.kt#9igjgp");
        boolean r5 = (r3.changed(r2) | r3.changed(r7)) | r3.changed(r19);
        Object r20 = r3.rememberedValue();
        if (r5 == false) goto L67;
    L68:
        r20 = new ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1(r2, r16, r13);
        r3.updateRememberedValue(r20);
    L69:
        ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1 r28 = (ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1) r20;
        ComposerKt.sourceInformationMarkerEnd(r3);
        ComposerKt.sourceInformationMarkerStart(r3, -1334686082, "CC(remember):ExposedDropdownMenu.kt#9igjgp");
        Object r4 = r3.rememberedValue();
        if (r4 != Composer.Companion.getEmpty()) goto L72;
        r4 = new FocusRequester();
        r3.updateRememberedValue(r4);
    L72:
        final FocusRequester r29 = (FocusRequester) r4;
        ComposerKt.sourceInformationMarkerEnd(r3);
        ComposerKt.sourceInformationMarkerStart(r3, -1334682785, "CC(remember):ExposedDropdownMenu.kt#9igjgp");
        boolean r30 = (r3.changedInstance(r18) | r3.changedInstance(r9)) | r3.changed(r14);
        Object r31 = r3.rememberedValue();
        if (r30 == false) goto L75;
    L78:
        Object r110 = new ExposedDropdownMenu_androidKt$$ExternalSyntheticLambda0(r18, r9, r14, r13, r16);
        final WindowBoundsCalculator r32 = r9;
        final int r33 = r14;
        MutableIntState r34 = r16;
        r3.updateRememberedValue(r110);
    L79:
        ComposerKt.sourceInformationMarkerEnd(r3);
        Modifier r111 = OnGloballyPositionedModifierKt.onGloballyPositioned(r10, (Function1) r110);
        ComposerKt.sourceInformationMarkerStart(r3, -1334667968, "CC(remember):ExposedDropdownMenu.kt#9igjgp");
        if ((r6 & 112) != 32) goto L82;
        boolean r112 = true;
    L83:
        int r113 = r6 & 14;
        int r114 = r6;
        if (r113 != 4) goto L86;
        boolean r35 = true;
    L87:
        boolean r36 = r35 | r112;
        Object r115 = r3.rememberedValue();
        if (r36 == false) goto L90;
    L91:
        r115 = new ExposedDropdownMenu_androidKt$$ExternalSyntheticLambda1(r22, r21);
        r3.updateRememberedValue(r115);
    L92:
        ComposerKt.sourceInformationMarkerEnd(r3);
        Modifier r37 = FocusRequesterModifierKt.focusRequester(expandable(r111, (Function0) r115, Strings_androidKt.m2512getString4foXLRw(Strings.Companion.m2507getExposedDropdownMenuUdPEhr4(), r3, 6)), r29);
        ComposerKt.sourceInformationMarkerStart(r3, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r116 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        Modifier r117 = r10;
        ComposerKt.sourceInformationMarkerStart(r3, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r38 = ComposablesKt.getCurrentCompositeKeyHash(r3, 0);
        CompositionLocalMap r118 = r3.getCurrentCompositionLocalMap();
        Modifier r39 = ComposedModifierKt.materializeModifier(r3, r37);
        Function0 r119 = ComposeUiNode.Companion.getConstructor();
        final MutableIntState r210 = r34;
        ComposerKt.sourceInformationMarkerStart(r3, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r3.getApplier() instanceof Applier) == true) goto L95;
        ComposablesKt.invalidApplier();
    L95:
        r3.startReusableNode();
        if (r3.getInserting() == false) goto L98;
        r3.createNode(r119);
    L99:
        Composer r40 = Updater.constructor-impl(r3);
        Updater.set-impl(r40, r116, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r40, r118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r41 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r40.getInserting() == false) goto L102;
    L103:
        r40.updateRememberedValue(Integer.valueOf(r38));
        r40.apply(Integer.valueOf(r38), r41);
    L104:
        Updater.set-impl(r40, r39, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r3, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r42 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r3, 527294489, "C137@5717L9:ExposedDropdownMenu.kt#jmzs0o");
        r24.invoke(r28, r3, Integer.valueOf((r114 >> 6) & 112));
        ComposerKt.sourceInformationMarkerEnd(r3);
        ComposerKt.sourceInformationMarkerEnd(r3);
        r3.endNode();
        ComposerKt.sourceInformationMarkerEnd(r3);
        ComposerKt.sourceInformationMarkerEnd(r3);
        ComposerKt.sourceInformationMarkerEnd(r3);
        ComposerKt.sourceInformationMarkerStart(r3, -1334661136, "CC(remember):ExposedDropdownMenu.kt#9igjgp");
        if (r113 != 4) goto L107;
        boolean r120 = true;
    L108:
        Object r43 = r3.rememberedValue();
        if (r120 == false) goto L111;
    L112:
        r43 = new ExposedDropdownMenu_androidKt$$ExternalSyntheticLambda2(r21, r29);
        r3.updateRememberedValue(r43);
    L113:
        ComposerKt.sourceInformationMarkerEnd(r3);
        EffectsKt.SideEffect((Function0) r43, r3, 0);
        ComposerKt.sourceInformationMarkerStart(r3, -1334658286, "CC(remember):ExposedDropdownMenu.kt#9igjgp");
        boolean r44 = (r3.changedInstance(r32) | r3.changedInstance(r18)) | r3.changed(r33);
        Object r45 = r3.rememberedValue();
        if (r44 == false) goto L116;
    L117:
        r45 = new ExposedDropdownMenu_androidKt$$ExternalSyntheticLambda3(r32, r18, r33, r210);
        r3.updateRememberedValue(r45);
    L118:
        ComposerKt.sourceInformationMarkerEnd(r3);
        ExposedDropdownMenu_android.OnPlatformWindowBoundsChange((Function0) r45, r3, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L121;
        ComposerKt.traceEventEnd();
    L121:
        r10 = r117;
    L123:
        ScopeUpdateScope r46 = r3.endRestartGroup();
        if (r46 == null) goto L127;
        final Modifier r47 = r10;
        r46.updateScope(new ExposedDropdownMenu_androidKt$$ExternalSyntheticLambda4(r21, r22, r47, r24, r26, r27));
        return;
    L127:
        return;
    L116:
        if (r45 != Composer.Companion.getEmpty()) goto L118;
    L111:
        if (r43 != Composer.Companion.getEmpty()) goto L113;
    L107:
        r120 = false;
        goto L108
    L102:
        if (Intrinsics.areEqual(r40.rememberedValue(), Integer.valueOf(r38)) == true) goto L104;
    L98:
        r3.useNode();
        goto L99
    L90:
        if (r115 != Composer.Companion.getEmpty()) goto L92;
    L86:
        r35 = false;
        goto L87
    L82:
        r112 = false;
        goto L83
    L75:
        if (r31 == Composer.Companion.getEmpty()) goto L78;
        r32 = r9;
        r34 = r16;
        r110 = r31;
        r33 = r14;
        goto L79
    L67:
        if (r20 != Composer.Companion.getEmpty()) goto L69;
    L122:
        r3.skipToGroupEnd();
        goto L123
    L47:
        r11 = false;
        goto L49
    L38:
        if ((r26 & 3072) != 0) goto L45;
        if (r3.changedInstance(r24) == false) goto L42;
        int r121 = 2048;
    L43:
        r6 = r6 | r121;
        goto L45
    L42:
        r121 = 1024;
        goto L43
    L27:
        if ((r26 & 384) != 0) goto L33;
        r10 = r23;
        if (r3.changed(r10) == false) goto L31;
        int r122 = 256;
    L32:
        r6 = r6 | r122;
        goto L35
    L31:
        r122 = 128;
        goto L32
    L17:
        if ((r26 & 48) != 0) goto L23;
        if (r3.changedInstance(r22) == false) goto L21;
        int r48 = 32;
    L22:
        r6 = r6 | r48;
        goto L23
    L21:
        r48 = 16;
        goto L22
    L6:
        if ((r26 & 6) == 0) goto L8;
        r6 = r26;
        goto L14
    L8:
        if (r3.changed(r21) == false) goto L10;
        int r49 = 4;
    L11:
        r6 = r49 | r26;
        goto L14
    L10:
        r49 = 2;
        goto L11
    }

    private static final int ExposedDropdownMenuBox$lambda$1(MutableIntState r0) {
        return ((IntState) r0).getIntValue();
    }

    private static final int ExposedDropdownMenuBox$lambda$4(MutableIntState r0) {
        return ((IntState) r0).getIntValue();
    }

    private static final Unit ExposedDropdownMenuBox$lambda$12$lambda$11(Ref r3, WindowBoundsCalculator r4, int r5, MutableIntState r6, final MutableIntState r7, LayoutCoordinates r8) {
        ExposedDropdownMenuBox$lambda$2(r6, (int) (r8.getSize-YbymL2g() >> 32));
        r3.setValue(r8);
        updateHeight(r4.getVisibleWindowBounds(), (LayoutCoordinates) r3.getValue(), r5, new ExposedDropdownMenu_androidKt$$ExternalSyntheticLambda6(r7));
        return Unit.INSTANCE;
    }

    private static final Unit ExposedDropdownMenuBox$lambda$12$lambda$11$lambda$10(MutableIntState r0, int r1) {
        ExposedDropdownMenuBox$lambda$5(r0, r1);
        return Unit.INSTANCE;
    }

    private static final Unit ExposedDropdownMenuBox$lambda$14$lambda$13(Function1 r0, boolean r1) {
        r0.invoke(Boolean.valueOf(!r1));
        return Unit.INSTANCE;
    }

    private static final Unit ExposedDropdownMenuBox$lambda$17$lambda$16(boolean r2, FocusRequester r3) {
        if (r2 == false) goto L5;
        FocusRequester.requestFocus-3ESFkO8$default(r3, 0, 1, null);
    L5:
        return Unit.INSTANCE;
    }

    private static final Unit ExposedDropdownMenuBox$lambda$20$lambda$19(WindowBoundsCalculator r1, Ref r2, int r3, final MutableIntState r4) {
        updateHeight(r1.getVisibleWindowBounds(), (LayoutCoordinates) r2.getValue(), r3, new ExposedDropdownMenu_androidKt$$ExternalSyntheticLambda5(r4));
        return Unit.INSTANCE;
    }

    private static final Unit ExposedDropdownMenuBox$lambda$20$lambda$19$lambda$18(MutableIntState r0, int r1) {
        ExposedDropdownMenuBox$lambda$5(r0, r1);
        return Unit.INSTANCE;
    }

    private static final Modifier expandable(Modifier r2, final Function0<Unit> r3, final String r4) {
        return SemanticsModifierKt.semantics$default(SuspendingPointerInputFilterKt.pointerInput(r2, r3, new AnonymousClass1(r3)), false, new ExposedDropdownMenu_androidKt$$ExternalSyntheticLambda8(r4, r3), 1, null);
    }

    private static final Unit expandable$lambda$23(String r1, final Function0 r2, SemanticsPropertyReceiver r3) {
        SemanticsPropertiesKt.setContentDescription(r3, r1);
        SemanticsPropertiesKt.onClick$default(r3, null, new ExposedDropdownMenu_androidKt$$ExternalSyntheticLambda7(r2), 1, null);
        return Unit.INSTANCE;
    }

    private static final boolean expandable$lambda$23$lambda$22(Function0 r0) {
        r0.invoke();
        return true;
    }

    private static final void updateHeight(IntRect r2, LayoutCoordinates r3, int r4, Function1<? super Integer, Unit> r5) {
        if (r3 != null) goto L4;
        return;
    L4:
        r5.invoke(Integer.valueOf(((int) Math.max(LayoutCoordinatesKt.boundsInWindow(r3).getTop() - r2.getTop(), (r2.getBottom() - r2.getTop()) - LayoutCoordinatesKt.boundsInWindow(r3).getBottom())) - r4));
    }

    private static final void ExposedDropdownMenuBox$lambda$2(MutableIntState r0, int r1) {
        r0.setIntValue(r1);
    }

    private static final void ExposedDropdownMenuBox$lambda$5(MutableIntState r0, int r1) {
        r0.setIntValue(r1);
    }
}
