package androidx.compose.material;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: RadioButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aO\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\r\"\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012\"\u0010\u0010\u0013\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012\"\u0010\u0010\u0014\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012\"\u0010\u0010\u0015\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012\"\u0010\u0010\u0016\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012\"\u0010\u0010\u0017\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012¨\u0006\u0018"}, d2 = {"RadioButton", "", "selected", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "colors", "Landroidx/compose/material/RadioButtonColors;", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/material/RadioButtonColors;Landroidx/compose/runtime/Composer;II)V", "RadioAnimationDuration", "", "RadioButtonRippleRadius", "Landroidx/compose/ui/unit/Dp;", "F", "RadioButtonPadding", "RadioButtonSize", "RadioRadius", "RadioButtonDotSize", "RadioStrokeWidth", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RadioButtonKt {
    private static final int RadioAnimationDuration = 100;
    private static final float RadioButtonDotSize = 0.0f;
    private static final float RadioButtonPadding = 0.0f;
    private static final float RadioButtonRippleRadius = 0.0f;
    private static final float RadioButtonSize = 0.0f;
    private static final float RadioRadius = 0.0f;
    private static final float RadioStrokeWidth = 0.0f;

    public static /* synthetic */ Unit $r8$lambda$_nbhtRoxR_pmeUJM9bTZTWPXI7o(boolean r0, Function0 r1, Modifier r2, boolean r3, MutableInteractionSource r4, RadioButtonColors r5, int r6, int r7, Composer r8, int r9) {
        return RadioButton$lambda$2(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    /* JADX INFO: renamed from: $r8$lambda$imuXWLPdwELlyOlp0-tN7eAbGi0, reason: not valid java name */
    public static /* synthetic */ Unit m2458$r8$lambda$imuXWLPdwELlyOlp0tN7eAbGi0(State r0, State r1, DrawScope r2) {
        return RadioButton$lambda$1$lambda$0(r0, r1, r2);
    }

    private static final Unit RadioButton$lambda$2(boolean r10, Function0 r11, Modifier r12, boolean r13, MutableInteractionSource r14, RadioButtonColors r15, int r16, int r17, Composer r18, int r19) {
        RadioButton(r10, r11, r12, r13, r14, r15, r18, RecomposeScopeImplKt.updateChangedFlags(r16 | 1), r17);
        return Unit.INSTANCE;
    }

    public static final void RadioButton(final boolean r24, final Function0<Unit> r25, Modifier r26, boolean r27, MutableInteractionSource r28, RadioButtonColors r29, Composer r30, final int r31, final int r32) {
        Composer r12 = r30.startRestartGroup(1314435585);
        ComposerKt.sourceInformation(r12, "C(RadioButton)N(selected,onClick,modifier,enabled,interactionSource,colors)82@3703L177,86@3909L29,113@4796L386,100@4389L793:RadioButton.kt#jmzs0o");
        if ((r32 & 1) == 0) goto L6;
        int r3 = r31 | 6;
    L14:
        if ((r32 & 2) == 0) goto L17;
        r3 = r3 | 48;
    L23:
        int r5 = r32 & 4;
        if (r5 == 0) goto L27;
        r3 = r3 | 384;
    L33:
        Modifier r6 = r26;
    L34:
        int r8 = r32 & 8;
        if (r8 == 0) goto L38;
        r3 = r3 | 3072;
    L44:
        boolean r9 = r27;
    L45:
        int r10 = r32 & 16;
        if (r10 == 0) goto L49;
        r3 = r3 | 24576;
    L55:
        MutableInteractionSource r11 = r28;
    L57:
        if ((196608 & r31) == 0) goto L59;
        RadioButtonColors r13 = r29;
    L68:
        if ((74899 & r3) == 74898) goto L70;
        boolean r14 = true;
    L72:
        if (r12.shouldExecute(r14, r3 & 1) == false) goto L118;
        r12.startDefaults();
        ComposerKt.sourceInformation(r12, "79@3661L8");
        if ((r31 & 1) != 0) goto L76;
    L82:
        if (r5 == 0) goto L84;
        Modifier r7 = (Modifier) Modifier.Companion;
    L85:
        if (r8 == 0) goto L87;
        boolean r15 = true;
    L88:
        if (r10 == 0) goto L90;
        MutableInteractionSource r19 = null;
    L92:
        if ((r32 & 32) == 0) goto L94;
        Composer r16 = r12;
        int r17 = r3 & (-458753);
        r13 = RadioButtonDefaults.INSTANCE.m2457colorsRGew2ao(0, 0, 0, r16, 3072, 7);
    L95:
        MutableInteractionSource r2 = r19;
    L96:
        r16.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L99;
        ComposerKt.traceEventStart(1314435585, r17, -1, "androidx.compose.material.RadioButton (RadioButton.kt:80)");
    L99:
        if (r24 == false) goto L101;
        char r18 = 2;
        float r0 = Dp.constructor-impl(RadioButtonDotSize / 2);
    L102:
        char r110 = r18;
        int r23 = r17;
        r12 = r16;
        final State<Dp> r20 = AnimateAsStateKt.m230animateDpAsStateAjpBEmI(r0, AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, r12, 48, 12);
        int r21 = r23 >> 9;
        final State<Color> r22 = r13.radioColor(r15, r24, r12, (((r23 << 3) & 112) | (r21 & 14)) | (r21 & 896));
        if (r25 == null) goto L105;
        final boolean r4 = r15;
        Modifier r1 = SelectableKt.m1407selectableO2vRcR0(Modifier.Companion, r24, r2, RippleKt.m2463rippleH2RKhps$default(false, RadioButtonRippleRadius, 0, 4, null), r4, Role.box-impl(Role.Companion.getRadioButton-o7Vup1c()), r25);
    L106:
        if (r25 == null) goto L108;
        Modifier r33 = InteractiveComponentSizeKt.minimumInteractiveComponentSize(Modifier.Companion);
    L109:
        Modifier r34 = SizeKt.m1075requiredSize3ABfNKs(PaddingKt.m1024padding3ABfNKs(SizeKt.wrapContentSize$default(r7.then(r33).then(r1), Alignment.Companion.getCenter(), r4, r110, null), RadioButtonPadding), RadioButtonSize);
        ComposerKt.sourceInformationMarkerStart(r12, 452256963, "CC(remember):RadioButton.kt#9igjgp");
        boolean r35 = r12.changed(r22) | r12.changed(r20);
        Object r36 = r12.rememberedValue();
        if (r35 == false) goto L112;
    L113:
        r36 = new RadioButtonKt$$ExternalSyntheticLambda0(r22, r20);
        r12.updateRememberedValue(r36);
    L114:
        ComposerKt.sourceInformationMarkerEnd(r12);
        CanvasKt.Canvas(r34, (Function1) r36, r12, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L117;
        ComposerKt.traceEventEnd();
    L117:
        final MutableInteractionSource r37 = r2;
        final Modifier r38 = r7;
    L119:
        final RadioButtonColors r39 = r13;
        ScopeUpdateScope r40 = r12.endRestartGroup();
        if (r40 == null) goto L123;
        r40.updateScope(new RadioButtonKt$$ExternalSyntheticLambda1(r24, r25, r38, r4, r37, r39, r31, r32));
        return;
    L123:
        return;
    L112:
        if (r36 != Composer.Companion.getEmpty()) goto L114;
    L108:
        r33 = Modifier.Companion;
        goto L109
    L105:
        r4 = r15;
        r1 = Modifier.Companion;
        goto L106
    L101:
        r18 = 2;
        r0 = Dp.constructor-impl(0);
        goto L102
    L94:
        r16 = r12;
        r17 = r3;
        r13 = r13;
        goto L95
    L90:
        r19 = r11;
        goto L92
    L87:
        r15 = r9;
        goto L88
    L84:
        r7 = r6;
        goto L85
    L76:
        if (r12.getDefaultsInvalid() == true) goto L82;
        r12.skipToGroupEnd();
        if ((r32 & 32) == 0) goto L81;
        r3 = r3 & (-458753);
    L81:
        r17 = r3;
        r7 = r6;
        r15 = r9;
        r2 = r11;
        r16 = r12;
        r13 = r13;
        goto L96
    L118:
        r12.skipToGroupEnd();
        r38 = r6;
        r4 = r9;
        r37 = r11;
        goto L119
    L70:
        r14 = false;
        goto L72
    L59:
        if ((r32 & 32) != 0) goto L63;
        r13 = r29;
        if (r12.changed(r13) == false) goto L64;
        int r111 = 131072;
    L65:
        r3 = r3 | r111;
    L64:
        r111 = 65536;
        goto L65
    L63:
        r13 = r29;
        goto L64
    L49:
        if ((r31 & 24576) != 0) goto L55;
        r11 = r28;
        if (r12.changed(r11) == false) goto L53;
        int r112 = 16384;
    L54:
        r3 = r3 | r112;
        goto L57
    L53:
        r112 = 8192;
        goto L54
    L38:
        if ((r31 & 3072) != 0) goto L44;
        r9 = r27;
        if (r12.changed(r9) == false) goto L42;
        int r113 = 2048;
    L43:
        r3 = r3 | r113;
        goto L45
    L42:
        r113 = 1024;
        goto L43
    L27:
        if ((r31 & 384) != 0) goto L33;
        r6 = r26;
        if (r12.changed(r6) == false) goto L31;
        int r41 = 256;
    L32:
        r3 = r3 | r41;
        goto L34
    L31:
        r41 = 128;
        goto L32
    L17:
        if ((r31 & 48) != 0) goto L23;
        if (r12.changedInstance(r25) == false) goto L21;
        int r42 = 32;
    L22:
        r3 = r3 | r42;
        goto L23
    L21:
        r42 = 16;
        goto L22
    L6:
        if ((r31 & 6) == 0) goto L8;
        r3 = r31;
        goto L14
    L8:
        if (r12.changed(r24) == false) goto L10;
        int r43 = 4;
    L11:
        r3 = r43 | r31;
        goto L14
    L10:
        r43 = 2;
        goto L11
    }

    private static final Unit RadioButton$lambda$1$lambda$0(State r13, State r14, DrawScope r15) {
        float r3 = r15.toPx-0680j_4(RadioStrokeWidth);
        float r12 = r3 / 2;
        DrawScope.drawCircle-VaOC9Bg$default(r15, ((Color) r13.getValue()).unbox-impl(), r15.toPx-0680j_4(RadioRadius) - r12, 0, 0.0f, new Stroke(r3, 0.0f, 0, 0, null, 30, null), null, 0, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
        if (Dp.compareTo-0680j_4(((Dp) r14.getValue()).unbox-impl(), Dp.constructor-impl(0)) <= 0) goto L6;
        DrawScope.drawCircle-VaOC9Bg$default(r15, ((Color) r13.getValue()).unbox-impl(), r15.toPx-0680j_4(((Dp) r14.getValue()).unbox-impl()) - r12, 0, 0.0f, Fill.INSTANCE, null, 0, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
    L6:
        return Unit.INSTANCE;
    }

    static {
        RadioButtonRippleRadius = Dp.constructor-impl(24);
        float r0 = 2;
        RadioButtonPadding = Dp.constructor-impl(r0);
        float r1 = Dp.constructor-impl(20);
        RadioButtonSize = r1;
        RadioRadius = Dp.constructor-impl(r1 / r0);
        RadioButtonDotSize = Dp.constructor-impl(12);
        RadioStrokeWidth = Dp.constructor-impl(r0);
    }
}
