package androidx.compose.material;

import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.state.ToggleableStateKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: compiled from: Checkbox.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001aU\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\r\u001aO\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00122\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\u0013\u001a-\u0010\u0014\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0003¢\u0006\u0002\u0010\u0016\u001a3\u0010\u0017\u001a\u00020\u0001*\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a;\u0010!\u001a\u00020\u0001*\u00020\u00182\u0006\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)\"\u000e\u0010*\u001a\u00020+X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010,\u001a\u00020+X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010-\u001a\u00020+X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0004\n\u0002\u00100\"\u0010\u00101\u001a\u00020/X\u0082\u0004¢\u0006\u0004\n\u0002\u00100\"\u0010\u00102\u001a\u00020/X\u0082\u0004¢\u0006\u0004\n\u0002\u00100\"\u0010\u00103\u001a\u00020/X\u0082\u0004¢\u0006\u0004\n\u0002\u00100\"\u0010\u00104\u001a\u00020/X\u0082\u0004¢\u0006\u0004\n\u0002\u00100¨\u00065²\u0006\n\u00106\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u00107\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020\u001aX\u008a\u0084\u0002²\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\u001aX\u008a\u0084\u0002"}, d2 = {"Checkbox", "", "checked", "", "onCheckedChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "colors", "Landroidx/compose/material/CheckboxColors;", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/material/CheckboxColors;Landroidx/compose/runtime/Composer;II)V", "TriStateCheckbox", "state", "Landroidx/compose/ui/state/ToggleableState;", "onClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/state/ToggleableState;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/material/CheckboxColors;Landroidx/compose/runtime/Composer;II)V", "CheckboxImpl", "value", "(ZLandroidx/compose/ui/state/ToggleableState;Landroidx/compose/ui/Modifier;Landroidx/compose/material/CheckboxColors;Landroidx/compose/runtime/Composer;I)V", "drawBox", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "boxColor", "Landroidx/compose/ui/graphics/Color;", "borderColor", "radius", "", "strokeWidth", "drawBox-1wkBAMs", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JJFF)V", "drawCheck", "checkColor", "checkFraction", "crossCenterGravitation", "strokeWidthPx", "drawingCache", "Landroidx/compose/material/CheckDrawingCache;", "drawCheck-3IgeMak", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFFFLandroidx/compose/material/CheckDrawingCache;)V", "BoxInDuration", "", "BoxOutDuration", "CheckAnimationDuration", "CheckboxRippleRadius", "Landroidx/compose/ui/unit/Dp;", "F", "CheckboxDefaultPadding", "CheckboxSize", "StrokeWidth", "RadiusSize", "material", "checkDrawFraction", "checkCenterGravitationShiftFraction"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CheckboxKt {
    private static final int BoxInDuration = 50;
    private static final int BoxOutDuration = 100;
    private static final int CheckAnimationDuration = 100;
    private static final float CheckboxDefaultPadding = 0.0f;
    private static final float CheckboxRippleRadius = 0.0f;
    private static final float CheckboxSize = 0.0f;
    private static final float RadiusSize = 0.0f;
    private static final float StrokeWidth = 0.0f;

    /* JADX INFO: compiled from: Checkbox.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r0 = new int[ToggleableState.values().length];
            r0[ToggleableState.On.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[ToggleableState.Off.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[ToggleableState.Indeterminate.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            $EnumSwitchMapping$0 = r0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$MGQlpdL9YRQfq8HJFeRnxSsivgc(boolean r0, Function1 r1, Modifier r2, boolean r3, MutableInteractionSource r4, CheckboxColors r5, int r6, int r7, Composer r8, int r9) {
        return Checkbox$lambda$2(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    /* JADX INFO: renamed from: $r8$lambda$O-gVOj2KqnDViNsqyE4UiUgB4W8, reason: not valid java name */
    public static /* synthetic */ Unit m2256$r8$lambda$OgVOj2KqnDViNsqyE4UiUgB4W8(boolean r0, ToggleableState r1, Modifier r2, CheckboxColors r3, int r4, Composer r5, int r6) {
        return CheckboxImpl$lambda$14(r0, r1, r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ Unit $r8$lambda$X5rhbGus4D5hOUsfoKCg_NwTWSg(ToggleableState r0, Function0 r1, Modifier r2, boolean r3, MutableInteractionSource r4, CheckboxColors r5, int r6, int r7, Composer r8, int r9) {
        return TriStateCheckbox$lambda$3(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    public static /* synthetic */ Unit $r8$lambda$cFmAbC2O8B_hrys9vZT88mhpgEs(CheckDrawingCache r0, State r1, State r2, State r3, State r4, State r5, DrawScope r6) {
        return CheckboxImpl$lambda$13$lambda$12(r0, r1, r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ Unit $r8$lambda$eyojPXU6hqZiuXrstI6oI8ak2Kk(Function1 r0, boolean r1) {
        return Checkbox$lambda$1$lambda$0(r0, r1);
    }

    private static final Unit Checkbox$lambda$2(boolean r10, Function1 r11, Modifier r12, boolean r13, MutableInteractionSource r14, CheckboxColors r15, int r16, int r17, Composer r18, int r19) {
        Checkbox(r10, r11, r12, r13, r14, r15, r18, RecomposeScopeImplKt.updateChangedFlags(r16 | 1), r17);
        return Unit.INSTANCE;
    }

    private static final Unit CheckboxImpl$lambda$14(boolean r6, ToggleableState r7, Modifier r8, CheckboxColors r9, int r10, Composer r11, int r12) {
        CheckboxImpl(r6, r7, r8, r9, r11, RecomposeScopeImplKt.updateChangedFlags(r10 | 1));
        return Unit.INSTANCE;
    }

    private static final Unit TriStateCheckbox$lambda$3(ToggleableState r10, Function0 r11, Modifier r12, boolean r13, MutableInteractionSource r14, CheckboxColors r15, int r16, int r17, Composer r18, int r19) {
        TriStateCheckbox(r10, r11, r12, r13, r14, r15, r18, RecomposeScopeImplKt.updateChangedFlags(r16 | 1), r17);
        return Unit.INSTANCE;
    }

    public static final void Checkbox(final boolean r27, final Function1<? super Boolean, Unit> r28, Modifier r29, boolean r30, MutableInteractionSource r31, CheckboxColors r32, Composer r33, final int r34, final int r35) {
        Composer r14 = r33.startRestartGroup(-2118660998);
        ComposerKt.sourceInformation(r14, "C(Checkbox)N(checked,onCheckedChange,modifier,enabled,interactionSource,colors)91@4126L325:Checkbox.kt#jmzs0o");
        if ((r35 & 1) == 0) goto L6;
        int r3 = r34 | 6;
    L14:
        if ((r35 & 2) == 0) goto L17;
        r3 = r3 | 48;
    L23:
        int r5 = r35 & 4;
        if (r5 == 0) goto L27;
        r3 = r3 | 384;
    L33:
        Modifier r8 = r29;
    L34:
        int r9 = r35 & 8;
        if (r9 == 0) goto L38;
        r3 = r3 | 3072;
    L44:
        boolean r10 = r30;
    L45:
        int r11 = r35 & 16;
        if (r11 == 0) goto L49;
        r3 = r3 | 24576;
    L55:
        MutableInteractionSource r12 = r31;
    L57:
        if ((196608 & r34) == 0) goto L59;
        CheckboxColors r13 = r32;
    L67:
        boolean r22 = false;
        if ((74899 & r3) == 74898) goto L70;
        boolean r4 = true;
    L72:
        if (r14.shouldExecute(r4, r3 & 1) == false) goto L119;
        r14.startDefaults();
        ComposerKt.sourceInformation(r14, "89@4108L8");
        Function0 r24 = null;
        if ((r34 & 1) != 0) goto L76;
    L82:
        if (r5 == 0) goto L84;
        Modifier r6 = (Modifier) Modifier.Companion;
    L85:
        if (r9 == 0) goto L87;
        boolean r7 = true;
    L88:
        if (r11 == 0) goto L90;
        MutableInteractionSource r26 = null;
    L92:
        if ((r35 & 32) == 0) goto L95;
        CheckboxColors r15 = CheckboxDefaults.INSTANCE.m2255colorszjMxDiM(0, 0, 0, 0, 0, r14, 196608, 31);
        r14 = r14;
        r3 = r3 & (-458753);
        r13 = r15;
    L95:
        r12 = r26;
    L96:
        r14.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L99;
        ComposerKt.traceEventStart(-2118660998, r3, -1, "androidx.compose.material.Checkbox (Checkbox.kt:90)");
    L99:
        ToggleableState r16 = ToggleableStateKt.ToggleableState(r27);
        if (r28 == null) goto L114;
        r14.startReplaceGroup(1809984331);
        ComposerKt.sourceInformation(r14, "95@4263L29");
        ComposerKt.sourceInformationMarkerStart(r14, -218707529, "CC(remember):Checkbox.kt#9igjgp");
        if ((r3 & 112) != 32) goto L104;
        boolean r0 = true;
    L106:
        if ((r3 & 14) != 4) goto L108;
        r22 = true;
    L108:
        boolean r1 = r0 | r22;
        Object r17 = r14.rememberedValue();
        if (r1 == false) goto L111;
    L112:
        r17 = new CheckboxKt$$ExternalSyntheticLambda3(r28, r27);
        r14.updateRememberedValue(r17);
    L113:
        r24 = (Function0) r17;
        ComposerKt.sourceInformationMarkerEnd(r14);
        r14.endReplaceGroup();
    L115:
        TriStateCheckbox(r16, r24, r6, r7, r12, r13, r14, r3 & 524160, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L118;
        ComposerKt.traceEventEnd();
    L118:
        final Modifier r18 = r6;
        final boolean r19 = r7;
    L120:
        final MutableInteractionSource r20 = r12;
        final CheckboxColors r21 = r13;
        ScopeUpdateScope r23 = r14.endRestartGroup();
        if (r23 == null) goto L124;
        r23.updateScope(new CheckboxKt$$ExternalSyntheticLambda4(r27, r28, r18, r19, r20, r21, r34, r35));
        return;
    L124:
        return;
    L111:
        if (r17 != Composer.Companion.getEmpty()) goto L113;
    L104:
        r0 = false;
        goto L106
    L114:
        r14.startReplaceGroup(1810049027);
        r14.endReplaceGroup();
        goto L115
    L90:
        r26 = r12;
        goto L92
    L87:
        r7 = r10;
        goto L88
    L84:
        r6 = r8;
        goto L85
    L76:
        if (r14.getDefaultsInvalid() == true) goto L82;
        r14.skipToGroupEnd();
        if ((r35 & 32) == 0) goto L81;
        r3 = r3 & (-458753);
    L81:
        r7 = r10;
        r6 = r8;
        goto L96
    L119:
        r14.skipToGroupEnd();
        r18 = r8;
        r19 = r10;
        goto L120
    L70:
        r4 = false;
        goto L72
    L59:
        if ((r35 & 32) != 0) goto L63;
        r13 = r32;
        if (r14.changed(r13) == false) goto L64;
        int r110 = 131072;
    L65:
        r3 = r3 | r110;
    L64:
        r110 = 65536;
        goto L65
    L63:
        r13 = r32;
        goto L64
    L49:
        if ((r34 & 24576) != 0) goto L55;
        r12 = r31;
        if (r14.changed(r12) == false) goto L53;
        int r111 = 16384;
    L54:
        r3 = r3 | r111;
        goto L57
    L53:
        r111 = 8192;
        goto L54
    L38:
        if ((r34 & 3072) != 0) goto L44;
        r10 = r30;
        if (r14.changed(r10) == false) goto L42;
        int r112 = 2048;
    L43:
        r3 = r3 | r112;
        goto L45
    L42:
        r112 = 1024;
        goto L43
    L27:
        if ((r34 & 384) != 0) goto L33;
        r8 = r29;
        if (r14.changed(r8) == false) goto L31;
        int r25 = 256;
    L32:
        r3 = r3 | r25;
        goto L34
    L31:
        r25 = 128;
        goto L32
    L17:
        if ((r34 & 48) != 0) goto L23;
        if (r14.changedInstance(r28) == false) goto L21;
        int r36 = 32;
    L22:
        r3 = r3 | r36;
        goto L23
    L21:
        r36 = 16;
        goto L22
    L6:
        if ((r34 & 6) == 0) goto L8;
        r3 = r34;
        goto L14
    L8:
        if (r14.changed(r27) == false) goto L10;
        int r37 = 4;
    L11:
        r3 = r37 | r34;
        goto L14
    L10:
        r37 = 2;
        goto L11
    }

    private static final Unit Checkbox$lambda$1$lambda$0(Function1 r0, boolean r1) {
        r0.invoke(Boolean.valueOf(!r1));
        return Unit.INSTANCE;
    }

    public static final void TriStateCheckbox(final ToggleableState r23, final Function0<Unit> r24, Modifier r25, boolean r26, MutableInteractionSource r27, CheckboxColors r28, Composer r29, final int r30, final int r31) {
        Composer r5 = r29.startRestartGroup(2031255194);
        ComposerKt.sourceInformation(r5, "C(TriStateCheckbox)N(state,onClick,modifier,enabled,interactionSource,colors)152@6815L461:Checkbox.kt#jmzs0o");
        if ((r31 & 1) == 0) goto L6;
        int r1 = r30 | 6;
    L14:
        if ((r31 & 2) == 0) goto L17;
        r1 = r1 | 48;
    L23:
        int r3 = r31 & 4;
        if (r3 == 0) goto L27;
        r1 = r1 | 384;
    L33:
        Modifier r4 = r25;
    L34:
        int r6 = r31 & 8;
        if (r6 == 0) goto L38;
        r1 = r1 | 3072;
    L44:
        boolean r8 = r26;
    L45:
        int r9 = r31 & 16;
        if (r9 == 0) goto L49;
        r1 = r1 | 24576;
    L55:
        MutableInteractionSource r10 = r27;
    L57:
        if ((196608 & r30) == 0) goto L59;
        CheckboxColors r11 = r28;
    L68:
        if ((74899 & r1) == 74898) goto L70;
        boolean r12 = true;
    L72:
        if (r5.shouldExecute(r12, r1 & 1) == false) goto L109;
        r5.startDefaults();
        ComposerKt.sourceInformation(r5, "137@6355L8");
        if ((r30 & 1) != 0) goto L76;
    L82:
        if (r3 == 0) goto L84;
        Modifier r7 = (Modifier) Modifier.Companion;
    L85:
        if (r6 == 0) goto L87;
        boolean r13 = true;
    L88:
        if (r9 == 0) goto L90;
        MutableInteractionSource r14 = null;
    L92:
        if ((r31 & 32) == 0) goto L94;
        Composer r19 = r5;
        int r15 = r1 & (-458753);
        r11 = CheckboxDefaults.INSTANCE.m2255colorszjMxDiM(0, 0, 0, 0, 0, r19, 196608, 31);
    L95:
        r10 = r14;
    L96:
        r19.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L99;
        ComposerKt.traceEventStart(2031255194, r15, -1, "androidx.compose.material.TriStateCheckbox (Checkbox.kt:138)");
    L99:
        if (r24 == null) goto L101;
        boolean r16 = r13;
        Modifier r0 = ToggleableKt.m1421triStateToggleableO2vRcR0(Modifier.Companion, r23, r10, RippleKt.m2463rippleH2RKhps$default(false, CheckboxRippleRadius, 0, 4, null), r16, Role.box-impl(Role.Companion.getCheckbox-o7Vup1c()), r24);
        r13 = r16;
    L102:
        if (r24 == null) goto L104;
        Modifier r2 = InteractiveComponentSizeKt.minimumInteractiveComponentSize(Modifier.Companion);
    L105:
        CheckboxColors r17 = r11;
        CheckboxImpl(r13, r23, PaddingKt.m1024padding3ABfNKs(r7.then(r2).then(r0), CheckboxDefaultPadding), r17, r19, (((r15 >> 9) & 14) | ((r15 << 3) & 112)) | ((r15 >> 6) & 7168));
        if (ComposerKt.isTraceInProgress() == false) goto L108;
        ComposerKt.traceEventEnd();
    L108:
        final CheckboxColors r18 = r17;
        final Modifier r20 = r7;
        final boolean r21 = r13;
    L110:
        final MutableInteractionSource r22 = r10;
        ScopeUpdateScope r32 = r19.endRestartGroup();
        if (r32 == null) goto L114;
        r32.updateScope(new CheckboxKt$$ExternalSyntheticLambda2(r23, r24, r20, r21, r22, r18, r30, r31));
        return;
    L114:
        return;
    L104:
        r2 = Modifier.Companion;
        goto L105
    L101:
        r0 = Modifier.Companion;
        goto L102
    L94:
        r19 = r5;
        r15 = r1;
        goto L95
    L90:
        r14 = r10;
        goto L92
    L87:
        r13 = r8;
        goto L88
    L84:
        r7 = r4;
        goto L85
    L76:
        if (r5.getDefaultsInvalid() == true) goto L82;
        r5.skipToGroupEnd();
        if ((r31 & 32) == 0) goto L81;
        r1 = r1 & (-458753);
    L81:
        r15 = r1;
        r19 = r5;
        r13 = r8;
        r10 = r10;
        r7 = r4;
        goto L96
    L109:
        r19 = r5;
        r19.skipToGroupEnd();
        r20 = r4;
        r21 = r8;
        r18 = r11;
        goto L110
    L70:
        r12 = false;
        goto L72
    L59:
        if ((r31 & 32) != 0) goto L63;
        r11 = r28;
        if (r5.changed(r11) == false) goto L64;
        int r110 = 131072;
    L65:
        r1 = r1 | r110;
    L64:
        r110 = 65536;
        goto L65
    L63:
        r11 = r28;
        goto L64
    L49:
        if ((r30 & 24576) != 0) goto L55;
        r10 = r27;
        if (r5.changed(r10) == false) goto L53;
        int r111 = 16384;
    L54:
        r1 = r1 | r111;
        goto L57
    L53:
        r111 = 8192;
        goto L54
    L38:
        if ((r30 & 3072) != 0) goto L44;
        r8 = r26;
        if (r5.changed(r8) == false) goto L42;
        int r33 = 2048;
    L43:
        r1 = r1 | r33;
        goto L45
    L42:
        r33 = 1024;
        goto L43
    L27:
        if ((r30 & 384) != 0) goto L33;
        r4 = r25;
        if (r5.changed(r4) == false) goto L31;
        int r34 = 256;
    L32:
        r1 = r1 | r34;
        goto L34
    L31:
        r34 = 128;
        goto L32
    L17:
        if ((r30 & 48) != 0) goto L23;
        if (r5.changedInstance(r24) == false) goto L21;
        int r35 = 32;
    L22:
        r1 = r1 | r35;
        goto L23
    L21:
        r35 = 16;
        goto L22
    L6:
        if ((r30 & 6) == 0) goto L8;
        r1 = r30;
        goto L14
    L8:
        if (r5.changed(((Enum) r23).ordinal()) == false) goto L10;
        int r36 = 4;
    L11:
        r1 = r36 | r30;
        goto L14
    L10:
        r36 = 2;
        goto L11
    }

    private static final void CheckboxImpl(boolean r34, final ToggleableState r35, Modifier r36, final CheckboxColors r37, Composer r38, final int r39) {
        Composer r12 = r38.startRestartGroup(-2118895727);
        ComposerKt.sourceInformation(r12, "C(CheckboxImpl)N(enabled,value,modifier,colors)257@10849L23,259@10921L499,276@11488L514,291@12024L32,292@12086L21,293@12135L24,294@12190L27,295@12300L510,295@12222L588:Checkbox.kt#jmzs0o");
        if ((r39 & 6) == 0) goto L5;
        int r6 = r39;
    L11:
        if ((r39 & 48) != 0) goto L18;
        if (r12.changed(((Enum) r35).ordinal()) == false) goto L15;
        int r7 = 32;
    L16:
        r6 = r6 | r7;
        goto L18
    L15:
        r7 = 16;
    L18:
        if ((r39 & 384) != 0) goto L25;
        if (r12.changed(r36) == false) goto L22;
        int r8 = 256;
    L23:
        r6 = r6 | r8;
        goto L25
    L22:
        r8 = 128;
    L25:
        if ((r39 & 3072) == 0) goto L27;
    L31:
        int r15 = r6;
        if ((r15 & 1171) == 1170) goto L34;
        boolean r9 = true;
    L36:
        if (r12.shouldExecute(r9, r15 & 1) == true) goto L38;
        boolean r10 = r34;
        Modifier r11 = r36;
        r12.skipToGroupEnd();
    L118:
        ScopeUpdateScope r13 = r12.endRestartGroup();
        if (r13 == null) goto L122;
        final boolean r1 = r10;
        final Modifier r3 = r11;
        r13.updateScope(new CheckboxKt$$ExternalSyntheticLambda1(r1, r35, r3, r37, r39));
        return;
    L122:
        return;
    L38:
        if (ComposerKt.isTraceInProgress() == false) goto L40;
        ComposerKt.traceEventStart(-2118895727, r15, -1, "androidx.compose.material.CheckboxImpl (Checkbox.kt:256)");
    L40:
        int r0 = r15 >> 3;
        int r14 = r0 & 14;
        Transition r16 = TransitionKt.updateTransition(r35, null, r12, r14, 2);
        CheckboxKt$CheckboxImpl$checkDrawFraction$2 r17 = CheckboxKt$CheckboxImpl$checkDrawFraction$2.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r12, -1338768149, "CC(animateFloat)P(2)1924@81822L78:Transition.kt#pdpnli");
        TwoWayConverter<Float, AnimationVector1D> r18 = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
        ComposerKt.sourceInformationMarkerStart(r12, -142660079, "CC(animateValue)P(3,2)1833@77788L32,1834@77843L31,1835@77899L23,1837@77935L89:Transition.kt#pdpnli");
        ToggleableState r20 = (ToggleableState) r16.getCurrentState();
        r12.startReplaceGroup(-1798345588);
        ComposerKt.sourceInformation(r12, "CN(it):Checkbox.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L44;
        ComposerKt.traceEventStart(-1798345588, 0, -1, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:268)");
    L44:
        int r19 = WhenMappings.$EnumSwitchMapping$0[r20.ordinal()];
        float r24 = 0.0f;
        if (r19 != 1) goto L47;
    L53:
        float r21 = 1.0f;
    L55:
        if (ComposerKt.isTraceInProgress() == false) goto L57;
        ComposerKt.traceEventEnd();
    L57:
        r12.endReplaceGroup();
        Float r22 = Float.valueOf(r21);
        ToggleableState r110 = (ToggleableState) r16.getTargetState();
        r12.startReplaceGroup(-1798345588);
        ComposerKt.sourceInformation(r12, "CN(it):Checkbox.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L61;
        ComposerKt.traceEventStart(-1798345588, 0, -1, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:268)");
    L61:
        int r5 = WhenMappings.$EnumSwitchMapping$0[r110.ordinal()];
        if (r5 == 1) goto L72;
        if (r5 != 2) goto L66;
        float r23 = 0.0f;
    L74:
        if (ComposerKt.isTraceInProgress() == false) goto L76;
        ComposerKt.traceEventEnd();
    L76:
        r12.endReplaceGroup();
        final State r32 = TransitionKt.createTransitionAnimation(r16, r22, Float.valueOf(r23), (FiniteAnimationSpec) r17.invoke(r16.getSegment(), r12, 0), r18, "FloatAnimation", r12, 0);
        ComposerKt.sourceInformationMarkerEnd(r12);
        ComposerKt.sourceInformationMarkerEnd(r12);
        CheckboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$2 r25 = CheckboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$2.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r12, -1338768149, "CC(animateFloat)P(2)1924@81822L78:Transition.kt#pdpnli");
        TwoWayConverter<Float, AnimationVector1D> r111 = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
        ComposerKt.sourceInformationMarkerStart(r12, -142660079, "CC(animateValue)P(3,2)1833@77788L32,1834@77843L31,1835@77899L23,1837@77935L89:Transition.kt#pdpnli");
        ToggleableState r26 = (ToggleableState) r16.getCurrentState();
        r12.startReplaceGroup(-2098942571);
        ComposerKt.sourceInformation(r12, "CN(it):Checkbox.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L79;
        ComposerKt.traceEventStart(-2098942571, 0, -1, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:285)");
    L79:
        int r27 = WhenMappings.$EnumSwitchMapping$0[r26.ordinal()];
        if (r27 != 1) goto L82;
    L88:
        int r112 = 3;
        float r28 = 0.0f;
    L90:
        if (ComposerKt.isTraceInProgress() == false) goto L92;
        ComposerKt.traceEventEnd();
    L92:
        r12.endReplaceGroup();
        Float r29 = Float.valueOf(r28);
        ToggleableState r113 = (ToggleableState) r16.getTargetState();
        r12.startReplaceGroup(-2098942571);
        ComposerKt.sourceInformation(r12, "CN(it):Checkbox.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L95;
        ComposerKt.traceEventStart(-2098942571, 0, -1, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:285)");
    L95:
        int r4 = WhenMappings.$EnumSwitchMapping$0[r113.ordinal()];
        if (r4 == 1) goto L104;
        if (r4 == 2) goto L104;
        if (r4 != r112) goto L102;
        r24 = 1.0f;
        goto L104
    L102:
        throw new NoWhenBranchMatchedException();
    L104:
        if (ComposerKt.isTraceInProgress() == false) goto L106;
        ComposerKt.traceEventEnd();
    L106:
        r12.endReplaceGroup();
        final State r30 = TransitionKt.createTransitionAnimation(r16, r29, Float.valueOf(r24), (FiniteAnimationSpec) r25.invoke(r16.getSegment(), r12, 0), r111, "FloatAnimation", r12, 0);
        ComposerKt.sourceInformationMarkerEnd(r12);
        ComposerKt.sourceInformationMarkerEnd(r12);
        ComposerKt.sourceInformationMarkerStart(r12, -444252431, "CC(remember):Checkbox.kt#9igjgp");
        Object r31 = r12.rememberedValue();
        if (r31 != Composer.Companion.getEmpty()) goto L109;
        r31 = new CheckDrawingCache(null, null, null, 7, null);
        r12.updateRememberedValue(r31);
    L109:
        final CheckDrawingCache r210 = (CheckDrawingCache) r31;
        ComposerKt.sourceInformationMarkerEnd(r12);
        final State<Color> r33 = r37.checkmarkColor(r35, r12, r14 | ((r15 >> 6) & 112));
        int r2 = (r0 & 896) | (r15 & 126);
        r10 = r34;
        final State<Color> r40 = r37.boxColor(r10, r35, r12, r2);
        final State<Color> r41 = r37.borderColor(r10, r35, r12, r2);
        r11 = r36;
        Modifier r114 = SizeKt.m1075requiredSize3ABfNKs(SizeKt.wrapContentSize$default(r11, Alignment.Companion.getCenter(), false, 2, null), CheckboxSize);
        ComposerKt.sourceInformationMarkerStart(r12, -444243121, "CC(remember):Checkbox.kt#9igjgp");
        boolean r42 = (((r12.changed(r40) | r12.changed(r41)) | r12.changed(r33)) | r12.changed(r32)) | r12.changed(r30);
        Object r115 = r12.rememberedValue();
        if (r42 == false) goto L112;
    L113:
        r115 = new CheckboxKt$$ExternalSyntheticLambda0(r210, r40, r41, r33, r32, r30);
        r12.updateRememberedValue(r115);
    L114:
        ComposerKt.sourceInformationMarkerEnd(r12);
        CanvasKt.Canvas(r114, (Function1) r115, r12, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L118;
        ComposerKt.traceEventEnd();
        goto L118
    L112:
        if (r115 != Composer.Companion.getEmpty()) goto L114;
    L82:
        if (r27 == 2) goto L88;
        r112 = 3;
        if (r27 != 3) goto L87;
        r28 = 1.0f;
        goto L90
    L87:
        throw new NoWhenBranchMatchedException();
    L66:
        if (r5 == 3) goto L72;
        throw new NoWhenBranchMatchedException();
    L72:
        r23 = 1.0f;
        goto L74
    L47:
        if (r19 == 2) goto L52;
        if (r19 == 3) goto L53;
        throw new NoWhenBranchMatchedException();
    L52:
        r21 = 0.0f;
        goto L55
    L34:
        r9 = false;
        goto L36
    L27:
        if (r12.changed(r37) == false) goto L29;
        int r43 = 2048;
    L30:
        r6 = r6 | r43;
        goto L31
    L29:
        r43 = 1024;
        goto L30
    L5:
        if (r12.changed(r34) == false) goto L7;
        int r44 = 4;
    L8:
        r6 = r44 | r39;
        goto L11
    L7:
        r44 = 2;
        goto L8
    }

    private static final Unit CheckboxImpl$lambda$13$lambda$12(CheckDrawingCache r9, State r10, State r11, State r12, State r13, State r14, DrawScope r15) {
        float r8 = (float) Math.floor(r15.toPx-0680j_4(StrokeWidth));
        m2257drawBox1wkBAMs(r15, CheckboxImpl$lambda$10(r10), CheckboxImpl$lambda$11(r11), r15.toPx-0680j_4(RadiusSize), r8);
        m2258drawCheck3IgeMak(r15, CheckboxImpl$lambda$9(r12), CheckboxImpl$lambda$5(r13), CheckboxImpl$lambda$7(r14), r8, r9);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: drawBox-1wkBAMs, reason: not valid java name */
    private static final void m2257drawBox1wkBAMs(DrawScope r37, long r38, long r40, float r42, float r43) {
        float r0 = r43 / 2.0f;
        DrawStyle r1 = new Stroke(r43, 0.0f, 0, 0, null, 30, null);
        float r2 = Float.intBitsToFloat((int) (r37.getSize-NH-jbRc() >> 32));
        if (Color.equals-impl0(r38, r40) == false) goto L6;
        DrawScope.drawRoundRect-u-Aw5IA$default(r37, r38, 0, Size.constructor-impl((Float.floatToRawIntBits(r2) << 32) | (((long) Float.floatToRawIntBits(r2)) & 4294967295L)), CornerRadius.constructor-impl((Float.floatToRawIntBits(r42) << 32) | (((long) Float.floatToRawIntBits(r42)) & 4294967295L)), Fill.INSTANCE, 0.0f, null, 0, 226, null);
        return;
    L6:
        long r25 = Offset.constructor-impl((Float.floatToRawIntBits(r43) << 32) | (((long) Float.floatToRawIntBits(r43)) & 4294967295L));
        float r3 = r2 - (2 * r43);
        long r27 = Size.constructor-impl((Float.floatToRawIntBits(r3) << 32) | (((long) Float.floatToRawIntBits(r3)) & 4294967295L));
        float r4 = Math.max(0.0f, r42 - r43);
        DrawScope.drawRoundRect-u-Aw5IA$default(r37, r38, r25, r27, CornerRadius.constructor-impl((Float.floatToRawIntBits(r4) << 32) | (((long) Float.floatToRawIntBits(r4)) & 4294967295L)), Fill.INSTANCE, 0.0f, null, 0, 224, null);
        long r26 = Offset.constructor-impl((Float.floatToRawIntBits(r0) << 32) | (((long) Float.floatToRawIntBits(r0)) & 4294967295L));
        float r5 = r2 - r43;
        long r7 = Float.floatToRawIntBits(r5);
        float r6 = r42 - r0;
        DrawScope.drawRoundRect-u-Aw5IA$default(r37, r40, r26, Size.constructor-impl((((long) Float.floatToRawIntBits(r5)) & 4294967295L) | (r7 << 32)), CornerRadius.constructor-impl((Float.floatToRawIntBits(r6) << 32) | (((long) Float.floatToRawIntBits(r6)) & 4294967295L)), r1, 0.0f, null, 0, 224, null);
    }

    /* JADX INFO: renamed from: drawCheck-3IgeMak, reason: not valid java name */
    private static final void m2258drawCheck3IgeMak(DrawScope r16, long r17, float r19, float r20, float r21, CheckDrawingCache r22) {
        DrawStyle r1 = new Stroke(r21, 0.0f, StrokeCap.Companion.getSquare-KaPHkGw(), 0, null, 26, null);
        float r2 = Float.intBitsToFloat((int) (r16.getSize-NH-jbRc() >> 32));
        float r3 = MathHelpersKt.lerp(0.4f, 0.5f, r20);
        float r5 = MathHelpersKt.lerp(0.7f, 0.5f, r20);
        float r6 = MathHelpersKt.lerp(0.5f, 0.5f, r20);
        float r0 = MathHelpersKt.lerp(0.3f, 0.5f, r20);
        r22.getCheckPath().reset();
        r22.getCheckPath().moveTo(0.2f * r2, r6 * r2);
        r22.getCheckPath().lineTo(r3 * r2, r5 * r2);
        r22.getCheckPath().lineTo(0.8f * r2, r2 * r0);
        r22.getPathMeasure().setPath(r22.getCheckPath(), false);
        r22.getPathToDraw().reset();
        r22.getPathMeasure().getSegment(0.0f, r22.getPathMeasure().getLength() * r19, r22.getPathToDraw(), true);
        DrawScope.drawPath-LG529CI$default(r16, r22.getPathToDraw(), r17, 0.0f, r1, null, 0, 52, null);
    }

    private static final float CheckboxImpl$lambda$5(State<Float> r0) {
        return ((Number) r0.getValue()).floatValue();
    }

    private static final float CheckboxImpl$lambda$7(State<Float> r0) {
        return ((Number) r0.getValue()).floatValue();
    }

    private static final long CheckboxImpl$lambda$9(State<Color> r2) {
        return ((Color) r2.getValue()).unbox-impl();
    }

    private static final long CheckboxImpl$lambda$10(State<Color> r2) {
        return ((Color) r2.getValue()).unbox-impl();
    }

    private static final long CheckboxImpl$lambda$11(State<Color> r2) {
        return ((Color) r2.getValue()).unbox-impl();
    }

    static {
        CheckboxRippleRadius = Dp.constructor-impl(24);
        float r0 = 2;
        CheckboxDefaultPadding = Dp.constructor-impl(r0);
        CheckboxSize = Dp.constructor-impl(20);
        StrokeWidth = Dp.constructor-impl(r0);
        RadiusSize = Dp.constructor-impl(r0);
    }
}
