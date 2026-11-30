package androidx.compose.material;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IconButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aN\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0002\u0010\f\u001a\\\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00072\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00102\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0002\u0010\u0011\"\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"IconButton", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "content", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "IconToggleButton", "checked", "onCheckedChange", "Lkotlin/Function1;", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "RippleRadius", "Landroidx/compose/ui/unit/Dp;", "F", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class IconButtonKt {
    private static final float RippleRadius = 0.0f;

    /* JADX INFO: renamed from: $r8$lambda$cQdJMI3hgHuB2X-Bab4oN5mWuXk, reason: not valid java name */
    public static /* synthetic */ Unit m2375$r8$lambda$cQdJMI3hgHuB2XBab4oN5mWuXk(Function0 r0, Modifier r1, boolean r2, MutableInteractionSource r3, Function2 r4, int r5, int r6, Composer r7, int r8) {
        return IconButton$lambda$1(r0, r1, r2, r3, r4, r5, r6, r7, r8);
    }

    public static /* synthetic */ Unit $r8$lambda$yhxb7WPdHtYUuGbIC0XgRiIMRv8(boolean r0, Function1 r1, Modifier r2, boolean r3, MutableInteractionSource r4, Function2 r5, int r6, int r7, Composer r8, int r9) {
        return IconToggleButton$lambda$3(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    private static final Unit IconButton$lambda$1(Function0 r8, Modifier r9, boolean r10, MutableInteractionSource r11, Function2 r12, int r13, int r14, Composer r15, int r16) {
        IconButton(r8, r9, r10, r11, r12, r15, RecomposeScopeImplKt.updateChangedFlags(r13 | 1), r14);
        return Unit.INSTANCE;
    }

    private static final Unit IconToggleButton$lambda$3(boolean r10, Function1 r11, Modifier r12, boolean r13, MutableInteractionSource r14, Function2 r15, int r16, int r17, Composer r18, int r19) {
        IconToggleButton(r10, r11, r12, r13, r14, r15, r18, RecomposeScopeImplKt.updateChangedFlags(r16 | 1), r17);
        return Unit.INSTANCE;
    }

    public static final void IconButton(final Function0<Unit> r21, Modifier r22, boolean r23, MutableInteractionSource r24, final Function2<? super Composer, ? super Integer, Unit> r25, Composer r26, final int r27, final int r28) {
        Composer r1 = r26.startRestartGroup(1316660641);
        ComposerKt.sourceInformation(r1, "C(IconButton)N(onClick,modifier,enabled,interactionSource,content)61@2713L645:IconButton.kt#jmzs0o");
        if ((r28 & 1) == 0) goto L5;
        int r2 = r27 | 6;
        Function0<Unit> r13 = r21;
    L13:
        int r3 = r28 & 2;
        if (r3 == 0) goto L17;
        r2 = r2 | 48;
    L23:
        Modifier r4 = r22;
    L24:
        int r7 = r28 & 4;
        if (r7 == 0) goto L28;
        r2 = r2 | 384;
    L34:
        boolean r8 = r23;
    L35:
        int r9 = r28 & 8;
        if (r9 == 0) goto L39;
        r2 = r2 | 3072;
    L47:
        if ((r28 & 16) == 0) goto L50;
        r2 = r2 | 24576;
    L57:
        if ((r2 & 9363) == 9362) goto L59;
        boolean r11 = true;
    L61:
        if (r1.shouldExecute(r11, r2 & 1) == false) goto L94;
        if (r3 == 0) goto L64;
        Modifier r5 = (Modifier) Modifier.Companion;
    L65:
        if (r7 == 0) goto L67;
        boolean r10 = true;
    L68:
        if (r9 == 0) goto L70;
        MutableInteractionSource r12 = null;
    L72:
        if (ComposerKt.isTraceInProgress() == false) goto L74;
        ComposerKt.traceEventStart(1316660641, r2, -1, "androidx.compose.material.IconButton (IconButton.kt:60)");
    L74:
        Modifier r6 = ClickableKt.m388clickableO2vRcR0$default(InteractiveComponentSizeKt.minimumInteractiveComponentSize(r5), r12, RippleKt.m2463rippleH2RKhps$default(false, RippleRadius, 0, 4, null), r10, null, Role.box-impl(Role.Companion.getButton-o7Vup1c()), r13, 8, null);
        Alignment r14 = Alignment.Companion.getCenter();
        ComposerKt.sourceInformationMarkerStart(r1, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r15 = BoxKt.maybeCachedBoxMeasurePolicy(r14, false);
        ComposerKt.sourceInformationMarkerStart(r1, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r0 = ComposablesKt.getCurrentCompositeKeyHash(r1, 0);
        CompositionLocalMap r16 = r1.getCurrentCompositionLocalMap();
        Modifier r17 = ComposedModifierKt.materializeModifier(r1, r6);
        Function0 r18 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r1, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r1.getApplier() instanceof Applier) == true) goto L77;
        ComposablesKt.invalidApplier();
    L77:
        r1.startReusableNode();
        if (r1.getInserting() == false) goto L80;
        r1.createNode(r18);
    L81:
        Composer r19 = Updater.constructor-impl(r1);
        Updater.set-impl(r19, r15, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r19, r16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r20 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r19.getInserting() == false) goto L84;
    L85:
        r19.updateRememberedValue(Integer.valueOf(r0));
        r19.apply(Integer.valueOf(r0), r20);
    L86:
        Updater.set-impl(r19, r17, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r1, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r29 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r1, 2013881207, "C75@3268L84:IconButton.kt#jmzs0o");
        if (r10 == false) goto L89;
        r1.startReplaceGroup(-1874697310);
        ComposerKt.sourceInformation(r1, "74@3225L7");
        CompositionLocal r30 = ContentAlphaKt.getLocalContentAlpha();
        ComposerKt.sourceInformationMarkerStart(r1, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r31 = r1.consume(r30);
        ComposerKt.sourceInformationMarkerEnd(r1);
        float r32 = ((Number) r31).floatValue();
    L90:
        r1.endReplaceGroup();
        CompositionLocalKt.CompositionLocalProvider(ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(r32)), r25, r1, ((r2 >> 9) & 112) | ProvidedValue.$stable);
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        r1.endNode();
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        if (ComposerKt.isTraceInProgress() == false) goto L93;
        ComposerKt.traceEventEnd();
    L93:
        final Modifier r33 = r5;
        final MutableInteractionSource r34 = r12;
        final boolean r35 = r10;
    L95:
        ScopeUpdateScope r36 = r1.endRestartGroup();
        if (r36 == null) goto L99;
        r36.updateScope(new IconButtonKt$$ExternalSyntheticLambda0(r21, r33, r35, r34, r25, r27, r28));
        return;
    L99:
        return;
    L89:
        r1.startReplaceGroup(-1874696477);
        ComposerKt.sourceInformation(r1, "74@3251L8");
        r32 = ContentAlpha.INSTANCE.getDisabled(r1, 6);
        goto L90
    L84:
        if (Intrinsics.areEqual(r19.rememberedValue(), Integer.valueOf(r0)) == true) goto L86;
    L80:
        r1.useNode();
        goto L81
    L70:
        r12 = r24;
        goto L72
    L67:
        r10 = r8;
        goto L68
    L64:
        r5 = r4;
        goto L65
    L94:
        r1.skipToGroupEnd();
        r33 = r4;
        r35 = r8;
        r34 = r24;
        goto L95
    L59:
        r11 = false;
        goto L61
    L50:
        if ((r27 & 24576) != 0) goto L57;
        if (r1.changedInstance(r25) == false) goto L54;
        int r110 = 16384;
    L55:
        r2 = r2 | r110;
        goto L57
    L54:
        r110 = 8192;
        goto L55
    L39:
        if ((r27 & 3072) != 0) goto L47;
        if (r1.changed(r24) == false) goto L43;
        int r111 = 2048;
    L44:
        r2 = r2 | r111;
        goto L47
    L43:
        r111 = 1024;
        goto L44
    L28:
        if ((r27 & 384) != 0) goto L34;
        r8 = r23;
        if (r1.changed(r8) == false) goto L32;
        int r37 = 256;
    L33:
        r2 = r2 | r37;
        goto L35
    L32:
        r37 = 128;
        goto L33
    L17:
        if ((r27 & 48) != 0) goto L23;
        r4 = r22;
        if (r1.changed(r4) == false) goto L21;
        int r38 = 32;
    L22:
        r2 = r2 | r38;
        goto L24
    L21:
        r38 = 16;
        goto L22
    L5:
        r13 = r21;
        if ((r27 & 6) == 0) goto L8;
        r2 = r27;
        goto L13
    L8:
        if (r1.changedInstance(r13) == false) goto L10;
        int r39 = 4;
    L11:
        r2 = r39 | r27;
        goto L13
    L10:
        r39 = 2;
        goto L11
    }

    public static final void IconToggleButton(final boolean r22, final Function1<? super Boolean, Unit> r23, Modifier r24, boolean r25, MutableInteractionSource r26, final Function2<? super Composer, ? super Integer, Unit> r27, Composer r28, final int r29, final int r30) {
        Composer r1 = r28.startRestartGroup(1097147314);
        ComposerKt.sourceInformation(r1, "C(IconToggleButton)N(checked,onCheckedChange,modifier,enabled,interactionSource,content)105@4645L699:IconButton.kt#jmzs0o");
        if ((r30 & 1) == 0) goto L5;
        int r2 = r29 | 6;
        boolean r9 = r22;
    L14:
        if ((r30 & 2) == 0) goto L16;
        r2 = r2 | 48;
        Function1<? super Boolean, Unit> r14 = r23;
    L23:
        int r3 = r30 & 4;
        if (r3 == 0) goto L27;
        r2 = r2 | 384;
    L33:
        Modifier r4 = r24;
    L34:
        int r5 = r30 & 8;
        if (r5 == 0) goto L38;
        r2 = r2 | 3072;
    L44:
        boolean r8 = r25;
    L45:
        int r10 = r30 & 16;
        if (r10 == 0) goto L49;
        r2 = r2 | 24576;
    L55:
        MutableInteractionSource r11 = r26;
    L57:
        if ((r30 & 32) == 0) goto L60;
        r2 = r2 | 196608;
    L67:
        if ((74899 & r2) == 74898) goto L69;
        boolean r12 = true;
    L71:
        if (r1.shouldExecute(r12, r2 & 1) == false) goto L104;
        if (r3 == 0) goto L74;
        final Modifier r6 = (Modifier) Modifier.Companion;
    L75:
        if (r5 == 0) goto L77;
        boolean r13 = true;
    L78:
        if (r10 == 0) goto L80;
        MutableInteractionSource r15 = null;
    L82:
        if (ComposerKt.isTraceInProgress() == false) goto L84;
        ComposerKt.traceEventStart(1097147314, r2, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:104)");
    L84:
        Modifier r0 = ToggleableKt.m1415toggleableO2vRcR0(InteractiveComponentSizeKt.minimumInteractiveComponentSize(r6), r9, r15, RippleKt.m2463rippleH2RKhps$default(false, RippleRadius, 0, 4, null), r13, Role.box-impl(Role.Companion.getCheckbox-o7Vup1c()), r14);
        Alignment r7 = Alignment.Companion.getCenter();
        ComposerKt.sourceInformationMarkerStart(r1, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r16 = BoxKt.maybeCachedBoxMeasurePolicy(r7, false);
        ComposerKt.sourceInformationMarkerStart(r1, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r17 = ComposablesKt.getCurrentCompositeKeyHash(r1, 0);
        CompositionLocalMap r18 = r1.getCurrentCompositionLocalMap();
        Modifier r19 = ComposedModifierKt.materializeModifier(r1, r0);
        Function0 r20 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r1, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r1.getApplier() instanceof Applier) == true) goto L87;
        ComposablesKt.invalidApplier();
    L87:
        r1.startReusableNode();
        if (r1.getInserting() == false) goto L90;
        r1.createNode(r20);
    L91:
        Composer r21 = Updater.constructor-impl(r1);
        Updater.set-impl(r21, r16, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r21, r18, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r31 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r21.getInserting() == false) goto L94;
    L95:
        r21.updateRememberedValue(Integer.valueOf(r17));
        r21.apply(Integer.valueOf(r17), r31);
    L96:
        Updater.set-impl(r21, r19, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r1, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r32 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r1, 386825542, "C120@5254L84:IconButton.kt#jmzs0o");
        if (r13 == false) goto L99;
        r1.startReplaceGroup(1952142323);
        ComposerKt.sourceInformation(r1, "119@5211L7");
        CompositionLocal r33 = ContentAlphaKt.getLocalContentAlpha();
        ComposerKt.sourceInformationMarkerStart(r1, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r34 = r1.consume(r33);
        ComposerKt.sourceInformationMarkerEnd(r1);
        float r35 = ((Number) r34).floatValue();
    L100:
        r1.endReplaceGroup();
        CompositionLocalKt.CompositionLocalProvider(ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(r35)), r27, r1, ((r2 >> 12) & 112) | ProvidedValue.$stable);
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        r1.endNode();
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        ComposerKt.sourceInformationMarkerEnd(r1);
        if (ComposerKt.isTraceInProgress() == false) goto L103;
        ComposerKt.traceEventEnd();
    L103:
        final MutableInteractionSource r36 = r15;
        final boolean r37 = r13;
    L105:
        ScopeUpdateScope r38 = r1.endRestartGroup();
        if (r38 == null) goto L109;
        r38.updateScope(new IconButtonKt$$ExternalSyntheticLambda1(r22, r23, r6, r37, r36, r27, r29, r30));
        return;
    L109:
        return;
    L99:
        r1.startReplaceGroup(1952143156);
        ComposerKt.sourceInformation(r1, "119@5237L8");
        r35 = ContentAlpha.INSTANCE.getDisabled(r1, 6);
        goto L100
    L94:
        if (Intrinsics.areEqual(r21.rememberedValue(), Integer.valueOf(r17)) == true) goto L96;
    L90:
        r1.useNode();
        goto L91
    L80:
        r15 = r11;
        goto L82
    L77:
        r13 = r8;
        goto L78
    L74:
        r6 = r4;
        goto L75
    L104:
        r1.skipToGroupEnd();
        r6 = r4;
        r37 = r8;
        r36 = r11;
        goto L105
    L69:
        r12 = false;
        goto L71
    L60:
        if ((r29 & 196608) != 0) goto L67;
        if (r1.changedInstance(r27) == false) goto L64;
        int r110 = 131072;
    L65:
        r2 = r2 | r110;
        goto L67
    L64:
        r110 = 65536;
        goto L65
    L49:
        if ((r29 & 24576) != 0) goto L55;
        r11 = r26;
        if (r1.changed(r11) == false) goto L53;
        int r111 = 16384;
    L54:
        r2 = r2 | r111;
        goto L57
    L53:
        r111 = 8192;
        goto L54
    L38:
        if ((r29 & 3072) != 0) goto L44;
        r8 = r25;
        if (r1.changed(r8) == false) goto L42;
        int r112 = 2048;
    L43:
        r2 = r2 | r112;
        goto L45
    L42:
        r112 = 1024;
        goto L43
    L27:
        if ((r29 & 384) != 0) goto L33;
        r4 = r24;
        if (r1.changed(r4) == false) goto L31;
        int r39 = 256;
    L32:
        r2 = r2 | r39;
        goto L34
    L31:
        r39 = 128;
        goto L32
    L16:
        r14 = r23;
        if ((r29 & 48) != 0) goto L23;
        if (r1.changedInstance(r14) == false) goto L21;
        int r40 = 32;
    L22:
        r2 = r2 | r40;
        goto L23
    L21:
        r40 = 16;
        goto L22
    L5:
        r9 = r22;
        if ((r29 & 6) == 0) goto L8;
        r2 = r29;
        goto L14
    L8:
        if (r1.changed(r9) == false) goto L10;
        int r41 = 4;
    L11:
        r2 = r41 | r29;
        goto L14
    L10:
        r41 = 2;
        goto L11
    }

    static {
        RippleRadius = Dp.constructor-impl(24);
    }
}
