package androidx.compose.material;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.text.input.TextFieldDecorator;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.input.VisualTransformation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SecureTextField.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0004H\n"}, d2 = {"<anonymous>", "", "innerTextField", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;"}, k = 3, mv = {2, 0, 0}, xi = 48)
final class SecureTextFieldKt$OutlinedSecureTextField$3 implements TextFieldDecorator {
    final /* synthetic */ TextFieldColors $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ MutableInteractionSource $interactionSource;
    final /* synthetic */ boolean $isError;
    final /* synthetic */ Function2<Composer, Integer, Unit> $label;
    final /* synthetic */ Function2<Composer, Integer, Unit> $leadingIcon;
    final /* synthetic */ Function2<Composer, Integer, Unit> $placeholder;
    final /* synthetic */ Shape $shape;
    final /* synthetic */ TextFieldState $state;
    final /* synthetic */ Function2<Composer, Integer, Unit> $trailingIcon;

    /* JADX INFO: renamed from: $r8$lambda$jh78gje-lRBbP-lChW2ymm7FcUc, reason: not valid java name */
    public static /* synthetic */ Unit m2475$r8$lambda$jh78gjelRBbPlChW2ymm7FcUc(SecureTextFieldKt$OutlinedSecureTextField$3 r0, Function2 r1, int r2, Composer r3, int r4) {
        return Decoration$lambda$0(r0, r1, r2, r3, r4);
    }

    SecureTextFieldKt$OutlinedSecureTextField$3(TextFieldState r1, boolean r2, MutableInteractionSource r3, boolean r4, Function2<? super Composer, ? super Integer, Unit> r5, Function2<? super Composer, ? super Integer, Unit> r6, Function2<? super Composer, ? super Integer, Unit> r7, Function2<? super Composer, ? super Integer, Unit> r8, Shape r9, TextFieldColors r10) {
        this.$state = r1;
        this.$enabled = r2;
        this.$interactionSource = r3;
        this.$isError = r4;
        this.$label = r5;
        this.$placeholder = r6;
        this.$leadingIcon = r7;
        this.$trailingIcon = r8;
        this.$shape = r9;
        this.$colors = r10;
    }

    private static final Unit Decoration$lambda$0(SecureTextFieldKt$OutlinedSecureTextField$3 r0, Function2 r1, int r2, Composer r3, int r4) {
        r0.Decoration(r1, r3, RecomposeScopeImplKt.updateChangedFlags(r2 | 1));
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.text.input.TextFieldDecorator
    public final void Decoration(Function2<? super Composer, ? super Integer, Unit> r25, Composer r26, final int r27) {
        final Function2<? super Composer, ? super Integer, Unit> r3 = r25;
        Composer r2 = r26.startRestartGroup(-741592697);
        ComposerKt.sourceInformation(r2, "C(Decoration)N(innerTextField)296@16549L119,282@15944L739:SecureTextField.kt#jmzs0o");
        if ((r27 & 6) == 0) goto L5;
        int r4 = r27;
    L11:
        if ((r27 & 48) != 0) goto L18;
        if (r2.changed(this) == false) goto L15;
        int r5 = 32;
    L16:
        r4 = r4 | r5;
        goto L18
    L15:
        r5 = 16;
    L18:
        if ((r4 & 19) == 18) goto L20;
        boolean r6 = true;
    L22:
        if (r2.shouldExecute(r6, r4 & 1) == true) goto L24;
        Composer r17 = r2;
        r17.skipToGroupEnd();
    L30:
        ScopeUpdateScope r1 = r17.endRestartGroup();
        if (r1 == null) goto L34;
        r1.updateScope(new SecureTextFieldKt$OutlinedSecureTextField$3$$ExternalSyntheticLambda0(this, r3, r27));
        return;
    L34:
        return;
    L24:
        if (ComposerKt.isTraceInProgress() == false) goto L26;
        ComposerKt.traceEventStart(-741592697, r4, -1, "androidx.compose.material.OutlinedSecureTextField.<no name provided>.Decoration (SecureTextField.kt:282)");
    L26:
        TextFieldDefaults r7 = TextFieldDefaults.INSTANCE;
        String r8 = this.$state.getText().toString();
        VisualTransformation r9 = VisualTransformation.Companion.getNone();
        int r10 = r4;
        boolean r11 = this.$enabled;
        MutableInteractionSource r12 = this.$interactionSource;
        boolean r13 = this.$isError;
        Function2<Composer, Integer, Unit> r14 = this.$label;
        Function2<Composer, Integer, Unit> r15 = this.$placeholder;
        Function2<Composer, Integer, Unit> r16 = this.$leadingIcon;
        Function2<Composer, Integer, Unit> r18 = this.$trailingIcon;
        Shape r19 = this.$shape;
        TextFieldColors r110 = this.$colors;
        final boolean r20 = this.$enabled;
        final boolean r21 = this.$isError;
        final MutableInteractionSource r22 = this.$interactionSource;
        final TextFieldColors r23 = this.$colors;
        final Shape r24 = this.$shape;
        Function2<? super Composer, ? super Integer, Unit> r28 = (Function2) ComposableLambdaKt.rememberComposableLambda(910489071, true, new SecureTextFieldKt$OutlinedSecureTextField$3$Decoration$1(r20, r21, r22, r23, r24), r2, 54);
        int r29 = ((r10 << 3) & 112) | 27648;
        r17 = r2;
        r3 = r25;
        r7.OutlinedTextFieldDecorationBox(r8, r3, r11, true, r9, r12, r13, r14, r15, r16, r18, r19, r110, null, r28, r17, r29, 221184, 8192);
        if (ComposerKt.isTraceInProgress() == false) goto L30;
        ComposerKt.traceEventEnd();
        goto L30
    L20:
        r6 = false;
        goto L22
    L5:
        if (r2.changedInstance(r3) == false) goto L7;
        int r30 = 4;
    L8:
        r4 = r27 | r30;
        goto L11
    L7:
        r30 = 2;
        goto L8
    }
}
