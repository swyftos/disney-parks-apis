package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: Chip.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\u0090\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00112\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0002\u0010\u0016\u001aÆ\u0001\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00192\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00112\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00112\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00112\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0002\u0010\u001c\"\u0010\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001f\"\u0010\u0010 \u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001f\"\u0010\u0010!\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001f\"\u0010\u0010\"\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001f\"\u000e\u0010#\u001a\u00020$X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010%\u001a\u00020$X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010&\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001f¨\u0006'²\u0006\n\u0010(\u001a\u00020)X\u008a\u0084\u0002²\u0006\n\u0010*\u001a\u00020)X\u008a\u0084\u0002"}, d2 = {"Chip", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "shape", "Landroidx/compose/ui/graphics/Shape;", OutlinedTextFieldKt.BorderId, "Landroidx/compose/foundation/BorderStroke;", "colors", "Landroidx/compose/material/ChipColors;", "leadingIcon", "Landroidx/compose/runtime/Composable;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/material/ChipColors;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "FilterChip", "selected", "Landroidx/compose/material/SelectableChipColors;", "selectedIcon", "trailingIcon", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/material/SelectableChipColors;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "HorizontalPadding", "Landroidx/compose/ui/unit/Dp;", "F", "LeadingIconStartSpacing", "LeadingIconEndSpacing", "TrailingIconSpacing", "SurfaceOverlayOpacity", "", "SelectedOverlayOpacity", "SelectedIconContainerSize", "material", "contentColor", "Landroidx/compose/ui/graphics/Color;", "leadingIconContentColor"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ChipKt {
    private static final float HorizontalPadding = 0.0f;
    private static final float LeadingIconEndSpacing = 0.0f;
    private static final float LeadingIconStartSpacing = 0.0f;
    private static final float SelectedIconContainerSize = 0.0f;
    private static final float SelectedOverlayOpacity = 0.16f;
    private static final float SurfaceOverlayOpacity = 0.12f;
    private static final float TrailingIconSpacing = 0.0f;

    /* JADX INFO: renamed from: $r8$lambda$-Y44naQMT9AAvBtvF2-xXiVUnw4, reason: not valid java name */
    public static /* synthetic */ Unit m2267$r8$lambda$Y44naQMT9AAvBtvF2xXiVUnw4(SemanticsPropertyReceiver r0) {
        return Chip$lambda$2$lambda$1(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$CtjKpeht6s7bNd6Ek7L3HDu95YE(boolean r0, Function0 r1, Modifier r2, boolean r3, MutableInteractionSource r4, Shape r5, BorderStroke r6, SelectableChipColors r7, Function2 r8, Function2 r9, Function2 r10, Function3 r11, int r12, int r13, int r14, Composer r15, int r16) {
        return FilterChip$lambda$6(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    }

    public static /* synthetic */ Unit $r8$lambda$JoMdg7WWik86TyYazWhkoFFOOA0(Function0 r0, Modifier r1, boolean r2, MutableInteractionSource r3, Shape r4, BorderStroke r5, ChipColors r6, Function2 r7, Function3 r8, int r9, int r10, Composer r11, int r12) {
        return Chip$lambda$3(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    public static /* synthetic */ Unit $r8$lambda$cFAT13vwd8YagURA_TFp9yt2yX8(SemanticsPropertyReceiver r0) {
        return FilterChip$lambda$5$lambda$4(r0);
    }

    private static final Unit Chip$lambda$3(Function0 r13, Modifier r14, boolean r15, MutableInteractionSource r16, Shape r17, BorderStroke r18, ChipColors r19, Function2 r20, Function3 r21, int r22, int r23, Composer r24, int r25) {
        Chip(r13, r14, r15, r16, r17, r18, r19, r20, r21, r24, RecomposeScopeImplKt.updateChangedFlags(r22 | 1), r23);
        return Unit.INSTANCE;
    }

    private static final Unit FilterChip$lambda$6(boolean r17, Function0 r18, Modifier r19, boolean r20, MutableInteractionSource r21, Shape r22, BorderStroke r23, SelectableChipColors r24, Function2 r25, Function2 r26, Function2 r27, Function3 r28, int r29, int r30, int r31, Composer r32, int r33) {
        FilterChip(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r32, RecomposeScopeImplKt.updateChangedFlags(r29 | 1), RecomposeScopeImplKt.updateChangedFlags(r30), r31);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ long access$Chip$lambda$0(State r2) {
        return Chip$lambda$0(r2);
    }

    public static final /* synthetic */ float access$getHorizontalPadding$p() {
        return HorizontalPadding;
    }

    public static final /* synthetic */ float access$getLeadingIconEndSpacing$p() {
        return LeadingIconEndSpacing;
    }

    public static final /* synthetic */ float access$getLeadingIconStartSpacing$p() {
        return LeadingIconStartSpacing;
    }

    public static final /* synthetic */ float access$getSelectedIconContainerSize$p() {
        return SelectedIconContainerSize;
    }

    public static final /* synthetic */ float access$getTrailingIconSpacing$p() {
        return TrailingIconSpacing;
    }

    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r6v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v14 */
    public static final void Chip(final Function0<Unit> r31, Modifier r32, boolean r33, MutableInteractionSource r34, Shape r35, BorderStroke r36, ChipColors r37, Function2<? super Composer, ? super Integer, Unit> r38, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r39, Composer r40, final int r41, final int r42) {
        Composer r1 = r40.startRestartGroup(-1232125330);
        ComposerKt.sourceInformation(r1, "C(Chip)N(onClick,modifier,enabled,interactionSource,shape,border,colors,leadingIcon,content)100@4561L21,103@4661L22,106@4758L24,110@4916L1391,101@4587L1720:Chip.kt#jmzs0o");
        if ((r42 & 1) == 0) goto L6;
        int r3 = r41 | 6;
    L13:
        int r4 = r42 & 2;
        if (r4 == 0) goto L17;
        r3 = r3 | 48;
    L23:
        Modifier r5 = r32;
    L24:
        int r6 = r42 & 4;
        if (r6 == 0) goto L28;
        r3 = r3 | 384;
    L34:
        boolean r7 = r33;
    L35:
        int r8 = r42 & 8;
        if (r8 == 0) goto L39;
        r3 = r3 | 3072;
    L45:
        MutableInteractionSource r9 = r34;
    L47:
        if ((r41 & 24576) == 0) goto L49;
        Shape r12 = r35;
    L57:
        int r13 = r42 & 32;
        if (r13 == 0) goto L61;
        r3 = r3 | 196608;
    L67:
        BorderStroke r14 = r36;
    L69:
        if ((1572864 & r41) == 0) goto L71;
        ChipColors r15 = r37;
    L79:
        int r0 = r42 & 128;
        if (r0 == 0) goto L82;
        r3 = r3 | 12582912;
        int r43 = r13;
    L90:
        if ((r42 & 256) == 0) goto L93;
        r3 = r3 | 100663296;
    L100:
        ?? r16 = 1;
        if ((r3 & 38347923) == 38347922) goto L103;
        boolean r2 = true;
    L105:
        if (r1.shouldExecute(r2, r3 & 1) == false) goto L150;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "94@4298L6,96@4415L12");
        if ((r41 & 1) != 0) goto L109;
    L118:
        if (r4 == 0) goto L120;
        r5 = (Modifier) Modifier.Companion;
    L120:
        if (r6 == 0) goto L122;
        r7 = true;
    L122:
        if (r8 == 0) goto L125;
        r9 = null;
    L125:
        if ((r42 & 16) == 0) goto L127;
        CornerBasedShape r10 = MaterialTheme.INSTANCE.getShapes(r1, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
        r3 = r3 & (-57345);
    L128:
        if (r43 == 0) goto L130;
        BorderStroke r11 = null;
    L132:
        if ((r42 & 64) == 0) goto L134;
        boolean r17 = false;
        Composer r18 = r1;
        r3 = r3 & (-3670017);
        r15 = ChipDefaults.INSTANCE.m2259chipColors5tl4gsc(0, 0, 0, 0, 0, 0, r1, 1572864, 63);
    L135:
        ChipColors r19 = r15;
        Shape r110 = r10;
        ChipColors r20 = r19;
        if (r0 == 0) goto L138;
        Function2<? super Composer, ? super Integer, Unit> r21 = null;
    L139:
        BorderStroke r22 = r11;
        boolean r111 = r7;
        MutableInteractionSource r23 = r9;
    L140:
        r18.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L143;
        ComposerKt.traceEventStart(-1232125330, r3, -1, "androidx.compose.material.Chip (Chip.kt:99)");
    L143:
        int r24 = ((r3 >> 6) & 14) | ((r3 >> 15) & 112);
        final State<Color> r25 = r20.contentColor(r111, r18, r24);
        ComposerKt.sourceInformationMarkerStart(r18, 1338550436, "CC(remember):Chip.kt#9igjgp");
        Object r26 = r18.rememberedValue();
        if (r26 != Composer.Companion.getEmpty()) goto L146;
        r26 = new ChipKt$$ExternalSyntheticLambda2();
        r18.updateRememberedValue(r26);
    L146:
        ComposerKt.sourceInformationMarkerEnd(r18);
        final ChipColors r310 = r20;
        final Function2<? super Composer, ? super Integer, Unit> r311 = r21;
        final boolean r312 = r111;
        Composer r27 = r18;
        SurfaceKt.m2515SurfaceLPr_se0(r31, SemanticsModifierKt.semantics$default(r5, r17, (Function1) r26, r16, null), r111, r110, ((Color) r20.backgroundColor(r111, r18, r24).getValue()).unbox-impl(), Color.copy-wmQWz5c$default(Chip$lambda$0(r25), 1.0f, 0.0f, 0.0f, 0.0f, 14, null), r22, 0.0f, r23, ComposableLambdaKt.rememberComposableLambda(-1849195083, r16, new AnonymousClass2(r25, r311, r310, r312, r39), r18, 54), r27, (((((r3 & 14) | 805306368) | (r3 & 896)) | ((r3 >> 3) & 7168)) | ((r3 << 3) & 3670016)) | ((r3 << 15) & 234881024), 128);
        if (ComposerKt.isTraceInProgress() == false) goto L149;
        ComposerKt.traceEventEnd();
    L149:
        final ChipColors r28 = r20;
        final Function2<? super Composer, ? super Integer, Unit> r29 = r311;
        final Modifier r30 = r5;
        final boolean r44 = r111;
        final Shape r45 = r110;
        final BorderStroke r46 = r22;
        final MutableInteractionSource r47 = r23;
    L151:
        ScopeUpdateScope r112 = r27.endRestartGroup();
        if (r112 == null) goto L155;
        r112.updateScope(new ChipKt$$ExternalSyntheticLambda3(r31, r30, r44, r47, r45, r46, r28, r29, r39, r41, r42));
        return;
    L155:
        return;
    L138:
        r21 = r38;
        goto L139
    L134:
        r18 = r1;
        r17 = false;
        goto L135
    L130:
        r11 = r14;
        goto L132
    L127:
        r10 = r12;
        goto L128
    L109:
        if (r1.getDefaultsInvalid() == true) goto L118;
        r1.skipToGroupEnd();
        if ((r42 & 16) == 0) goto L115;
        r3 = r3 & (-57345);
    L115:
        if ((r42 & 64) == 0) goto L117;
        r3 = r3 & (-3670017);
    L117:
        r23 = r9;
        r16 = 1;
        r22 = r14;
        r20 = r15;
        r17 = false;
        r111 = r7;
        r110 = r12;
        r18 = r1;
        r21 = r38;
        goto L140
    L150:
        r27 = r1;
        r27.skipToGroupEnd();
        r29 = r38;
        r30 = r5;
        r44 = r7;
        r47 = r9;
        r45 = r12;
        r46 = r14;
        r28 = r15;
        goto L151
    L103:
        r2 = false;
        goto L105
    L93:
        if ((r41 & 100663296) != 0) goto L100;
        if (r1.changedInstance(r39) == false) goto L97;
        int r113 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L98:
        r3 = r3 | r113;
        goto L100
    L97:
        r113 = 33554432;
        goto L98
    L82:
        r43 = r13;
        if ((r41 & 12582912) != 0) goto L90;
        if (r1.changedInstance(r38) == false) goto L87;
        int r114 = 8388608;
    L88:
        r3 = r3 | r114;
        goto L90
    L87:
        r114 = 4194304;
        goto L88
    L71:
        if ((r42 & 64) != 0) goto L75;
        r15 = r37;
        if (r1.changed(r15) == false) goto L76;
        int r115 = 1048576;
    L77:
        r3 = r3 | r115;
    L76:
        r115 = 524288;
        goto L77
    L75:
        r15 = r37;
        goto L76
    L61:
        if ((196608 & r41) != 0) goto L67;
        r14 = r36;
        if (r1.changed(r14) == false) goto L65;
        int r116 = 131072;
    L66:
        r3 = r3 | r116;
        goto L69
    L65:
        r116 = 65536;
        goto L66
    L49:
        if ((r42 & 16) != 0) goto L53;
        r12 = r35;
        if (r1.changed(r12) == false) goto L54;
        int r117 = 16384;
    L55:
        r3 = r3 | r117;
    L54:
        r117 = 8192;
        goto L55
    L53:
        r12 = r35;
        goto L54
    L39:
        if ((r41 & 3072) != 0) goto L45;
        r9 = r34;
        if (r1.changed(r9) == false) goto L43;
        int r118 = 2048;
    L44:
        r3 = r3 | r118;
        goto L47
    L43:
        r118 = 1024;
        goto L44
    L28:
        if ((r41 & 384) != 0) goto L34;
        r7 = r33;
        if (r1.changed(r7) == false) goto L32;
        int r48 = 256;
    L33:
        r3 = r3 | r48;
        goto L35
    L32:
        r48 = 128;
        goto L33
    L17:
        if ((r41 & 48) != 0) goto L23;
        r5 = r32;
        if (r1.changed(r5) == false) goto L21;
        int r49 = 32;
    L22:
        r3 = r3 | r49;
        goto L24
    L21:
        r49 = 16;
        goto L22
    L6:
        if ((r41 & 6) == 0) goto L8;
        r3 = r41;
        goto L13
    L8:
        if (r1.changedInstance(r31) == false) goto L10;
        int r50 = 4;
    L11:
        r3 = r50 | r41;
        goto L13
    L10:
        r50 = 2;
        goto L11
    }

    private static final Unit Chip$lambda$2$lambda$1(SemanticsPropertyReceiver r1) {
        SemanticsPropertiesKt.setRole-kuIjeqM(r1, Role.Companion.getButton-o7Vup1c());
        return Unit.INSTANCE;
    }

    public static final void FilterChip(final boolean r39, final Function0<Unit> r40, Modifier r41, boolean r42, MutableInteractionSource r43, Shape r44, BorderStroke r45, SelectableChipColors r46, Function2<? super Composer, ? super Integer, Unit> r47, Function2<? super Composer, ? super Integer, Unit> r48, Function2<? super Composer, ? super Integer, Unit> r49, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> r50, Composer r51, final int r52, final int r53, final int r54) {
        Composer r13 = r51.startRestartGroup(69602198);
        ComposerKt.sourceInformation(r13, "C(FilterChip)N(selected,onClick,modifier,enabled,interactionSource,shape,border,colors,leadingIcon,selectedIcon,trailingIcon,content)196@9190L31,200@9329L24,203@9428L34,207@9602L3857,197@9226L4233:Chip.kt#jmzs0o");
        if ((r54 & 1) == 0) goto L6;
        int r5 = r52 | 6;
    L14:
        if ((r54 & 2) == 0) goto L17;
        r5 = r5 | 48;
    L24:
        int r11 = r54 & 4;
        if (r11 == 0) goto L28;
        r5 = r5 | 384;
    L34:
        Modifier r12 = r41;
    L35:
        int r14 = r54 & 8;
        if (r14 == 0) goto L39;
        r5 = r5 | 3072;
    L45:
        boolean r15 = r42;
    L46:
        int r16 = r54 & 16;
        if (r16 == 0) goto L50;
        r5 = r5 | 24576;
    L58:
        if ((r52 & 196608) != 0) goto L66;
        CornerBasedShape r7 = r44;
        if ((r54 & 32) == 0) goto L62;
    L64:
        int r18 = 65536;
    L65:
        r5 = r5 | r18;
    L67:
        int r19 = r54 & 64;
        if (r19 == 0) goto L70;
        r5 = r5 | 1572864;
        BorderStroke r9 = r45;
    L78:
        if ((r52 & 12582912) == 0) goto L80;
    L89:
        int r10 = r54 & 256;
        if (r10 == 0) goto L92;
        r5 = r5 | 100663296;
        Function2<? super Composer, ? super Integer, Unit> r4 = r47;
    L99:
        int r6 = r54 & 512;
        if (r6 == 0) goto L103;
        r5 = r5 | 805306368;
    L110:
        int r8 = r54 & 1024;
        if (r8 == 0) goto L114;
        int r17 = r53 | 6;
    L122:
        if ((r54 & 2048) == 0) goto L125;
        r17 = r17 | 48;
    L132:
        int r55 = r17;
        if ((r5 & 306783379) == 306783378) goto L135;
    L138:
        boolean r1 = true;
    L140:
        if (r13.shouldExecute(r1, r5 & 1) == false) goto L192;
        r13.startDefaults();
        ComposerKt.sourceInformation(r13, "187@8731L6,189@8858L18");
        if ((r52 & 1) != 0) goto L144;
    L153:
        if (r11 == 0) goto L155;
        Modifier r2 = (Modifier) Modifier.Companion;
    L156:
        if (r14 == 0) goto L158;
        r15 = true;
    L159:
        if (r16 == 0) goto L161;
        MutableInteractionSource r29 = null;
    L163:
        if ((r54 & 32) == 0) goto L165;
        r7 = MaterialTheme.INSTANCE.getShapes(r13, 6).getSmall().copy(CornerSizeKt.CornerSize(50));
        r5 = r5 & (-458753);
    L165:
        int r31 = r5;
        r7 = r7;
        if (r19 == 0) goto L168;
        r9 = null;
    L170:
        if ((r54 & 128) == 0) goto L172;
        int r36 = r10;
        SelectableChipColors r20 = ChipDefaults.INSTANCE.m2260filterChipColorsJ08w3E(0, 0, 0, 0, 0, 0, 0, 0, 0, r13, 805306368, 511);
        r13 = r13;
        r31 = r31 & (-29360129);
    L173:
        if (r36 == 0) goto L175;
        r4 = null;
    L175:
        if (r6 == 0) goto L177;
        Function2<? super Composer, ? super Integer, Unit> r21 = null;
    L178:
        if (r8 == 0) goto L180;
        Function2<? super Composer, ? super Integer, Unit> r110 = null;
    L181:
        Function2<? super Composer, ? super Integer, Unit> r22 = r4;
        Modifier r23 = r2;
    L182:
        r13.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L185;
        ComposerKt.traceEventStart(69602198, r31, r55, "androidx.compose.material.FilterChip (Chip.kt:194)");
    L185:
        int r3 = r31 << 3;
        int r24 = (((r31 >> 9) & 14) | (r3 & 112)) | ((r31 >> 15) & 896);
        final State<Color> r111 = r20.contentColor(r15, r39, r13, r24);
        ComposerKt.sourceInformationMarkerStart(r13, -1831737138, "CC(remember):Chip.kt#9igjgp");
        Object r25 = r13.rememberedValue();
        if (r25 != Composer.Companion.getEmpty()) goto L188;
        r25 = new ChipKt$$ExternalSyntheticLambda0();
        r13.updateRememberedValue(r25);
    L188:
        ComposerKt.sourceInformationMarkerEnd(r13);
        final Function2<? super Composer, ? super Integer, Unit> r410 = r22;
        Shape r56 = r7;
        final SelectableChipColors r411 = r20;
        final Function2<? super Composer, ? super Integer, Unit> r412 = r21;
        final Function2<? super Composer, ? super Integer, Unit> r413 = r110;
        final boolean r414 = r15;
        Modifier r112 = r23;
        SurfaceKt.m2516SurfaceNy5ogXk(r39, r40, SemanticsModifierKt.semantics$default(r23, false, (Function1) r25, 1, null), r414, r56, ((Color) r20.backgroundColor(r15, r39, r13, r24).getValue()).unbox-impl(), Color.copy-wmQWz5c$default(((Color) r111.getValue()).unbox-impl(), 1.0f, 0.0f, 0.0f, 0.0f, 14, null), r9, 0.0f, r29, ComposableLambdaKt.rememberComposableLambda(-60565717, true, new C02182(r111, r410, r39, r412, r413, r50, r411, r414), r13, 54), r13, (((r31 & 7294) | ((r31 >> 3) & 57344)) | (r3 & 29360128)) | ((r31 << 15) & 1879048192), 6, 256);
        Composer r26 = r13;
        if (ComposerKt.isTraceInProgress() == false) goto L191;
        ComposerKt.traceEventEnd();
    L191:
        final Shape r27 = r56;
        final BorderStroke r28 = r9;
        final MutableInteractionSource r30 = r29;
        final SelectableChipColors r32 = r411;
        final Function2<? super Composer, ? super Integer, Unit> r33 = r410;
        final Function2<? super Composer, ? super Integer, Unit> r113 = r412;
        final Function2<? super Composer, ? super Integer, Unit> r114 = r413;
        final boolean r34 = r414;
        final Modifier r35 = r112;
    L193:
        ScopeUpdateScope r0 = r26.endRestartGroup();
        if (r0 == null) goto L197;
        r0.updateScope(new ChipKt$$ExternalSyntheticLambda1(r39, r40, r35, r34, r30, r27, r28, r32, r33, r113, r114, r50, r52, r53, r54));
        return;
    L197:
        return;
    L180:
        r110 = r49;
        goto L181
    L177:
        r21 = r48;
        goto L178
    L172:
        r36 = r10;
        r20 = r46;
        goto L173
    L168:
        r9 = r9;
        goto L170
    L161:
        r29 = r43;
        goto L163
    L158:
        r15 = r15;
        goto L159
    L155:
        r2 = r12;
        goto L156
    L144:
        if (r13.getDefaultsInvalid() == true) goto L153;
        r13.skipToGroupEnd();
        if ((r54 & 32) == 0) goto L150;
        r5 = r5 & (-458753);
    L150:
        if ((r54 & 128) == 0) goto L152;
        r5 = r5 & (-29360129);
    L152:
        r29 = r43;
        r21 = r48;
        r110 = r49;
        r55 = r55;
        r22 = r4;
        r23 = r12;
        r31 = r5;
        r20 = r46;
        goto L182
    L192:
        r26 = r13;
        r26.skipToGroupEnd();
        r30 = r43;
        r32 = r46;
        r113 = r48;
        r114 = r49;
        r27 = r7;
        r28 = r9;
        r35 = r12;
        r33 = r4;
        r34 = r15;
        goto L193
    L135:
        if ((r55 & 19) != 18) goto L138;
        r1 = false;
        goto L140
    L125:
        if ((r53 & 48) != 0) goto L132;
        if (r13.changedInstance(r50) == false) goto L129;
        int r115 = 32;
    L130:
        r17 = r17 | r115;
        goto L132
    L129:
        r115 = 16;
        goto L130
    L114:
        if ((r53 & 6) == 0) goto L116;
        r17 = r53;
        goto L122
    L116:
        if (r13.changedInstance(r49) == false) goto L118;
        int r116 = 4;
    L119:
        r17 = r53 | r116;
        goto L122
    L118:
        r116 = 2;
        goto L119
    L103:
        if ((r52 & 805306368) != 0) goto L110;
        if (r13.changedInstance(r48) == false) goto L107;
        int r210 = 536870912;
    L108:
        r5 = r5 | r210;
        goto L110
    L107:
        r210 = 268435456;
        goto L108
    L92:
        r4 = r47;
        if ((r52 & 100663296) != 0) goto L99;
        if (r13.changedInstance(r4) == false) goto L97;
        int r211 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L98:
        r5 = r5 | r211;
        goto L99
    L97:
        r211 = 33554432;
        goto L98
    L80:
        if ((r54 & 128) == 0) goto L82;
    L87:
        int r117 = 4194304;
    L88:
        r5 = r5 | r117;
        goto L89
    L82:
        if ((16777216 & r52) != 0) goto L84;
        boolean r118 = r13.changed(r46);
    L85:
        if (r118 == false) goto L87;
        r117 = 8388608;
        goto L88
    L84:
        r118 = r13.changedInstance(r46);
        goto L85
    L70:
        r9 = r45;
        if ((r52 & 1572864) != 0) goto L78;
        if (r13.changed(r9) == false) goto L75;
        int r212 = 1048576;
    L76:
        r5 = r5 | r212;
        goto L78
    L75:
        r212 = 524288;
        goto L76
    L62:
        if (r13.changed(r7) == false) goto L64;
        r18 = 131072;
        goto L65
    L66:
        r7 = r44;
        goto L67
    L50:
        if ((r52 & 24576) != 0) goto L58;
        if (r13.changed(r43) == false) goto L54;
        int r119 = 16384;
    L55:
        r5 = r5 | r119;
        goto L58
    L54:
        r119 = 8192;
        goto L55
    L39:
        if ((r52 & 3072) != 0) goto L45;
        r15 = r42;
        if (r13.changed(r15) == false) goto L43;
        int r120 = 2048;
    L44:
        r5 = r5 | r120;
        goto L46
    L43:
        r120 = 1024;
        goto L44
    L28:
        if ((r52 & 384) != 0) goto L34;
        r12 = r41;
        if (r13.changed(r12) == false) goto L32;
        int r121 = 256;
    L33:
        r5 = r5 | r121;
        goto L35
    L32:
        r121 = 128;
        goto L33
    L17:
        if ((r52 & 48) != 0) goto L24;
        if (r13.changedInstance(r40) == false) goto L21;
        int r122 = 32;
    L22:
        r5 = r5 | r122;
        goto L24
    L21:
        r122 = 16;
        goto L22
    L6:
        if ((r52 & 6) == 0) goto L8;
        r5 = r52;
        goto L14
    L8:
        if (r13.changed(r39) == false) goto L10;
        int r37 = 4;
    L11:
        r5 = r37 | r52;
        goto L14
    L10:
        r37 = 2;
        goto L11
    }

    private static final Unit FilterChip$lambda$5$lambda$4(SemanticsPropertyReceiver r1) {
        SemanticsPropertiesKt.setRole-kuIjeqM(r1, Role.Companion.getCheckbox-o7Vup1c());
        return Unit.INSTANCE;
    }

    private static final long Chip$lambda$0(State<Color> r2) {
        return ((Color) r2.getValue()).unbox-impl();
    }

    static {
        HorizontalPadding = Dp.constructor-impl(12);
        LeadingIconStartSpacing = Dp.constructor-impl(4);
        float r0 = 8;
        LeadingIconEndSpacing = Dp.constructor-impl(r0);
        TrailingIconSpacing = Dp.constructor-impl(r0);
        SelectedIconContainerSize = Dp.constructor-impl(24);
    }
}
