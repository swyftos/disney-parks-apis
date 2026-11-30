package androidx.compose.material;

import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.BasicSecureTextFieldKt;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.KeyboardActionHandler;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.TextObfuscationMode;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.unit.Density;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SecureTextField.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001añ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\u0002\b\f2\u0015\b\u0002\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\u0002\b\f2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\u0002\b\f2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\u0002\b\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0004\b!\u0010\"\u001añ\u0001\u0010#\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\u0002\b\f2\u0015\b\u0002\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\u0002\b\f2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\u0002\b\f2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\u0002\b\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0004\b$\u0010\"\"\u000e\u0010%\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010&\u001a\u00020\u0016X\u0082T¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"SecureTextField", "", "state", "Landroidx/compose/foundation/text/input/TextFieldState;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "label", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "placeholder", "leadingIcon", "trailingIcon", "isError", "inputTransformation", "Landroidx/compose/foundation/text/input/InputTransformation;", "textObfuscationMode", "Landroidx/compose/foundation/text/input/TextObfuscationMode;", "textObfuscationCharacter", "", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "onKeyboardAction", "Landroidx/compose/foundation/text/input/KeyboardActionHandler;", "shape", "Landroidx/compose/ui/graphics/Shape;", "colors", "Landroidx/compose/material/TextFieldColors;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "SecureTextField-0vce7ms", "(Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/InputTransformation;ICLandroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/input/KeyboardActionHandler;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;III)V", "OutlinedSecureTextField", "OutlinedSecureTextField-0vce7ms", "SecureTextFieldKeyboardOptions", "DefaultObfuscationCharacter", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SecureTextFieldKt {
    private static final char DefaultObfuscationCharacter = 8226;
    private static final KeyboardOptions SecureTextFieldKeyboardOptions = null;

    public static /* synthetic */ Unit $r8$lambda$R7uDf4LLxkm2_8In8y_RAwDla7E(TextFieldState r0, Modifier r1, boolean r2, TextStyle r3, Function2 r4, Function2 r5, Function2 r6, Function2 r7, boolean r8, InputTransformation r9, int r10, char r11, KeyboardOptions r12, KeyboardActionHandler r13, Shape r14, TextFieldColors r15, MutableInteractionSource r16, int r17, int r18, int r19, Composer r20, int r21) {
        return OutlinedSecureTextField_0vce7ms$lambda$8(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    }

    /* JADX INFO: renamed from: $r8$lambda$yfpDm_1m-DOp22km8ae2WmzUbzw, reason: not valid java name */
    public static /* synthetic */ Unit m2472$r8$lambda$yfpDm_1mDOp22km8ae2WmzUbzw(TextFieldState r0, Modifier r1, boolean r2, TextStyle r3, Function2 r4, Function2 r5, Function2 r6, Function2 r7, boolean r8, InputTransformation r9, int r10, char r11, KeyboardOptions r12, KeyboardActionHandler r13, Shape r14, TextFieldColors r15, MutableInteractionSource r16, int r17, int r18, int r19, Composer r20, int r21) {
        return SecureTextField_0vce7ms$lambda$2(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    }

    public static /* synthetic */ Unit $r8$lambda$yfs9dwPLxT1EiwaZejVnFKbOUos(SemanticsPropertyReceiver r0) {
        return OutlinedSecureTextField_0vce7ms$lambda$6$lambda$5(r0);
    }

    private static final Unit OutlinedSecureTextField_0vce7ms$lambda$8(TextFieldState r22, Modifier r23, boolean r24, TextStyle r25, Function2 r26, Function2 r27, Function2 r28, Function2 r29, boolean r30, InputTransformation r31, int r32, char r33, KeyboardOptions r34, KeyboardActionHandler r35, Shape r36, TextFieldColors r37, MutableInteractionSource r38, int r39, int r40, int r41, Composer r42, int r43) {
        m2473OutlinedSecureTextField0vce7ms(r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r42, RecomposeScopeImplKt.updateChangedFlags(r39 | 1), RecomposeScopeImplKt.updateChangedFlags(r40), r41);
        return Unit.INSTANCE;
    }

    private static final Unit SecureTextField_0vce7ms$lambda$2(TextFieldState r22, Modifier r23, boolean r24, TextStyle r25, Function2 r26, Function2 r27, Function2 r28, Function2 r29, boolean r30, InputTransformation r31, int r32, char r33, KeyboardOptions r34, KeyboardActionHandler r35, Shape r36, TextFieldColors r37, MutableInteractionSource r38, int r39, int r40, int r41, Composer r42, int r43) {
        m2474SecureTextField0vce7ms(r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r42, RecomposeScopeImplKt.updateChangedFlags(r39 | 1), RecomposeScopeImplKt.updateChangedFlags(r40), r41);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: SecureTextField-0vce7ms, reason: not valid java name */
    public static final void m2474SecureTextField0vce7ms(final TextFieldState r70, Modifier r71, boolean r72, TextStyle r73, Function2<? super Composer, ? super Integer, Unit> r74, Function2<? super Composer, ? super Integer, Unit> r75, Function2<? super Composer, ? super Integer, Unit> r76, Function2<? super Composer, ? super Integer, Unit> r77, boolean r78, InputTransformation r79, int r80, char r81, KeyboardOptions r82, KeyboardActionHandler r83, Shape r84, TextFieldColors r85, MutableInteractionSource r86, Composer r87, final int r88, final int r89, final int r90) {
        Composer r3 = r87.startRestartGroup(-308805078);
        ComposerKt.sourceInformation(r3, "C(SecureTextField)N(state,modifier,enabled,textStyle,label,placeholder,leadingIcon,trailingIcon,isError,inputTransformation,textObfuscationMode:c#foundation.text.input.TextObfuscationMode,textObfuscationCharacter,keyboardOptions,onKeyboardAction,shape,colors,interactionSource)133@7665L38,140@7981L20,128@7456L1524:SecureTextField.kt#jmzs0o");
        if ((r90 & 1) == 0) goto L6;
        int r7 = r88 | 6;
    L13:
        int r8 = r90 & 2;
        if (r8 == 0) goto L17;
        r7 = r7 | 48;
    L23:
        Modifier r11 = r71;
    L24:
        int r12 = r90 & 4;
        if (r12 == 0) goto L28;
        r7 = r7 | 384;
    L34:
        boolean r15 = r72;
    L35:
        int r16 = 2048;
        if ((r88 & 3072) != 0) goto L46;
        if ((r90 & 8) != 0) goto L43;
        if (r3.changed(r73) == false) goto L43;
        int r18 = 2048;
    L44:
        r7 = r7 | r18;
    L43:
        r18 = 1024;
    L46:
        int r19 = r90 & 16;
        int r110 = 8192;
        if (r19 == 0) goto L50;
        r7 = r7 | 24576;
    L56:
        Function2<? super Composer, ? super Integer, Unit> r6 = r74;
    L57:
        int r22 = r90 & 32;
        if (r22 == 0) goto L60;
        r7 = r7 | 196608;
        Function2<? super Composer, ? super Integer, Unit> r9 = r75;
    L67:
        int r26 = r90 & 64;
        if (r26 == 0) goto L70;
        r7 = r7 | 1572864;
        Function2<? super Composer, ? super Integer, Unit> r10 = r76;
    L77:
        int r13 = r90 & 128;
        if (r13 == 0) goto L80;
        r7 = r7 | 12582912;
        Function2<? super Composer, ? super Integer, Unit> r14 = r77;
    L87:
        int r0 = r90 & 256;
        if (r0 == 0) goto L91;
        r7 = r7 | 100663296;
    L98:
        int r1 = r90 & 512;
        if (r1 == 0) goto L102;
        r7 = r7 | 805306368;
    L110:
        if ((r89 & 6) == 0) goto L112;
        int r21 = r89;
    L120:
        int r2 = r90 & 2048;
        if (r2 == 0) goto L124;
        r21 = r21 | 48;
    L131:
        int r4 = r21;
        int r5 = r90 & 4096;
        if (r5 == 0) goto L134;
        int r17 = r4 | 384;
    L143:
        int r20 = r90 & 8192;
        if (r20 == 0) goto L146;
        int r111 = r17 | 3072;
    L155:
        if ((r89 & 24576) != 0) goto L165;
        if ((r90 & 16384) != 0) goto L162;
        if (r3.changed(r84) == false) goto L162;
        r110 = 16384;
    L162:
        r111 = r111 | r110;
    L165:
        if ((r89 & 196608) != 0) goto L174;
        if ((r90 & 32768) == 0) goto L169;
    L171:
        int r112 = 65536;
    L172:
        r111 = r111 | r112;
        goto L174
    L169:
        if (r3.changed(r85) == false) goto L171;
        r112 = 131072;
    L174:
        int r52 = r90 & 65536;
        if (r52 == 0) goto L178;
        r111 = r111 | 1572864;
    L185:
        if ((r7 & 306783379) == 306783378) goto L187;
    L190:
        boolean r23 = true;
    L192:
        if (r3.shouldExecute(r23, r7 & 1) == false) goto L282;
        r3.startDefaults();
        ComposerKt.sourceInformation(r3, "107@6345L7,118@6948L14,119@7012L17");
        if ((r88 & 1) != 0) goto L196;
    L211:
        if (r8 == 0) goto L213;
        r11 = (Modifier) Modifier.Companion;
    L214:
        if (r12 == 0) goto L216;
        boolean r53 = true;
    L218:
        if ((r90 & 8) == 0) goto L220;
        CompositionLocal r24 = TextKt.getLocalTextStyle();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r25 = r3.consume(r24);
        ComposerKt.sourceInformationMarkerEnd(r3);
        r7 = r7 & (-7169);
        TextStyle r54 = (TextStyle) r25;
    L221:
        int r55 = r7;
        if (r19 == 0) goto L224;
        Function2<? super Composer, ? super Integer, Unit> r56 = null;
    L225:
        if (r22 == 0) goto L227;
        Function2<? super Composer, ? super Integer, Unit> r57 = null;
    L228:
        if (r26 == 0) goto L230;
        Function2<? super Composer, ? super Integer, Unit> r58 = null;
    L231:
        if (r13 == 0) goto L233;
        Function2<? super Composer, ? super Integer, Unit> r59 = null;
    L234:
        if (r0 == 0) goto L236;
        boolean r60 = false;
    L237:
        if (r1 == 0) goto L239;
        InputTransformation r61 = null;
    L241:
        if ((r90 & 1024) == 0) goto L243;
        r111 = r111 & (-15);
        int r62 = TextObfuscationMode.Companion.m1745getRevealLastTypedvTwcZD0();
    L244:
        if (r2 == 0) goto L246;
        char r63 = 8226;
    L247:
        if (r5 == 0) goto L249;
        KeyboardOptions r64 = SecureTextFieldKeyboardOptions;
    L250:
        if (r20 == 0) goto L252;
        KeyboardActionHandler r65 = null;
    L254:
        if ((r90 & 16384) == 0) goto L256;
        r111 = r111 & (-57345);
        Shape r66 = TextFieldDefaults.INSTANCE.getTextFieldShape(r3, 6);
    L257:
        int r67 = r111;
        if ((r90 & 32768) == 0) goto L260;
        MutableInteractionSource r27 = null;
        TextFieldColors r28 = TextFieldDefaults.INSTANCE.m2569textFieldColorsdx8h9Zs(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, r3, 0, 0, 48, 2097151);
        Composer r29 = r3;
        int r113 = r67 & (-458753);
    L261:
        if (r52 == 0) goto L263;
        MutableInteractionSource r210 = r27;
    L264:
        int r114 = r113;
        boolean r30 = r53;
        TextStyle r31 = r54;
        r7 = r55;
        r9 = r57;
        r10 = r58;
        InputTransformation r32 = r61;
        int r115 = r62;
        char r116 = r63;
    L265:
        r29.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L268;
        ComposerKt.traceEventStart(-308805078, r7, r114, "androidx.compose.material.SecureTextField (SecureTextField.kt:121)");
    L268:
        if (r210 != null) goto L273;
        r29.startReplaceGroup(208856593);
        ComposerKt.sourceInformation(r29, "123@7173L39");
        ComposerKt.sourceInformationMarkerStart(r29, -408904687, "CC(remember):SecureTextField.kt#9igjgp");
        Object r117 = r29.rememberedValue();
        if (r117 != Composer.Companion.getEmpty()) goto L272;
        r117 = InteractionSourceKt.MutableInteractionSource();
        r29.updateRememberedValue(r117);
    L272:
        MutableInteractionSource r118 = (MutableInteractionSource) r117;
        ComposerKt.sourceInformationMarkerEnd(r29);
        r29.endReplaceGroup();
    L274:
        r29.startReplaceGroup(-408899592);
        ComposerKt.sourceInformation(r29, "*125@7352L18");
        long r119 = r31.getColor-0d7_KjU();
        if (r119 != 16) goto L278;
        r119 = ((Color) r28.textColor(r30, r29, ((r7 >> 6) & 14) | ((r114 >> 12) & 112)).getValue()).unbox-impl();
    L278:
        r29.endReplaceGroup();
        TextStyle r120 = r31.merge(new TextStyle(r119, 0, null, null, null, null, null, 0, null, null, null, 0, null, null, null, 0, 0, 0, null, null, null, 0, 0, null, 16777214, null));
        TextFieldColors r710 = r28;
        boolean r711 = r30;
        Modifier r712 = r11;
        boolean r713 = r60;
        TextStyle r810 = r31;
        Function2<? super Composer, ? super Integer, Unit> r714 = r9;
        Function2<? super Composer, ? super Integer, Unit> r715 = r10;
        TextFieldColors r33 = r710;
        int r34 = r114 << 12;
        Composer r121 = r29;
        KeyboardOptions r122 = r64;
        KeyboardActionHandler r123 = r65;
        BasicSecureTextFieldKt.m1463BasicSecureTextFieldegD4TGM(r70, SizeKt.m1067defaultMinSizeVpY3zN4(TextFieldImplKt.defaultErrorSemantics(TextFieldDefaults.m2557indicatorLinegv0btCI$default(TextFieldDefaults.INSTANCE, r712, r711, r713, r118, r710, 0.0f, 0.0f, 48, null), r713, Strings_androidKt.m2512getString4foXLRw(Strings.Companion.m2506getDefaultErrorMessageUdPEhr4(), r29, 6)), TextFieldDefaults.INSTANCE.m2564getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m2563getMinHeightD9Ej5fM()), r711, false, r32, r120, r122, r123, null, r118, new SolidColor(((Color) r710.cursorColor(r713, r29, ((r7 >> 24) & 14) | ((r114 >> 12) & 112)).getValue()).unbox-impl(), null), new SecureTextFieldKt$SecureTextField$1(r70, r711, r118, r713, r56, r714, r715, r59, r66, r710), r115, r116, r121, (((r7 & 910) | ((r7 >> 15) & 57344)) | (3670016 & r34)) | (r34 & 29360128), (r114 << 6) & 8064, 264);
        Composer r47 = r121;
        if (ComposerKt.isTraceInProgress() == false) goto L281;
        ComposerKt.traceEventEnd();
    L281:
        final TextStyle r35 = r810;
        final KeyboardOptions r124 = r122;
        final KeyboardActionHandler r125 = r123;
        final boolean r36 = r711;
        final char r126 = r116;
        final MutableInteractionSource r127 = r210;
        r11 = r712;
        final Function2<? super Composer, ? super Integer, Unit> r37 = r56;
        final Function2<? super Composer, ? super Integer, Unit> r38 = r714;
        final Function2<? super Composer, ? super Integer, Unit> r39 = r715;
        final boolean r40 = r713;
        final Shape r128 = r66;
        final InputTransformation r129 = r32;
        final Function2<? super Composer, ? super Integer, Unit> r41 = r59;
    L283:
        ScopeUpdateScope r42 = r47.endRestartGroup();
        if (r42 == null) goto L287;
        final Modifier r43 = r11;
        final int r130 = r115;
        final TextFieldColors r131 = r33;
        r42.updateScope(new SecureTextFieldKt$$ExternalSyntheticLambda0(r70, r43, r36, r35, r37, r38, r39, r41, r40, r129, r130, r126, r124, r125, r128, r131, r127, r88, r89, r90));
        return;
    L287:
        return;
    L273:
        r29.startReplaceGroup(-408905338);
        r29.endReplaceGroup();
        r118 = r210;
        goto L274
    L263:
        r210 = r86;
        goto L264
    L260:
        r29 = r3;
        r27 = null;
        r28 = r85;
        r113 = r67;
        goto L261
    L256:
        r66 = r84;
        goto L257
    L252:
        r65 = r83;
        goto L254
    L249:
        r64 = r82;
        goto L250
    L246:
        r63 = r81;
        goto L247
    L243:
        r62 = r80;
        goto L244
    L239:
        r61 = r79;
        goto L241
    L236:
        r60 = r78;
        goto L237
    L233:
        r59 = r14;
        goto L234
    L230:
        r58 = r10;
        goto L231
    L227:
        r57 = r9;
        goto L228
    L224:
        r56 = r6;
        goto L225
    L220:
        r54 = r73;
        goto L221
    L216:
        r53 = r15;
        goto L218
    L213:
        r11 = r11;
        goto L214
    L196:
        if (r3.getDefaultsInvalid() == true) goto L211;
        r3.skipToGroupEnd();
        if ((r90 & 8) == 0) goto L202;
        r7 = r7 & (-7169);
    L202:
        if ((r90 & 1024) == 0) goto L205;
        r111 = r111 & (-15);
    L205:
        if ((r90 & 16384) == 0) goto L208;
        r111 = r111 & (-57345);
    L208:
        if ((r90 & 32768) == 0) goto L210;
        r111 = r111 & (-458753);
    L210:
        r29 = r3;
        r31 = r73;
        r60 = r78;
        r32 = r79;
        r116 = r81;
        r64 = r82;
        r65 = r83;
        r66 = r84;
        r28 = r85;
        r210 = r86;
        r56 = r6;
        r59 = r14;
        r30 = r15;
        r114 = r111;
        r115 = r80;
        goto L265
    L282:
        r47 = r3;
        r47.skipToGroupEnd();
        r35 = r73;
        r115 = r80;
        r126 = r81;
        r124 = r82;
        r33 = r85;
        r127 = r86;
        r37 = r6;
        r38 = r9;
        r39 = r10;
        r41 = r14;
        r36 = r15;
        r40 = r78;
        r129 = r79;
        r125 = r83;
        r128 = r84;
        goto L283
    L187:
        if ((r111 & 599187) != 599186) goto L190;
        r23 = false;
        goto L192
    L178:
        if ((r89 & 1572864) != 0) goto L185;
        if (r3.changed(r86) == false) goto L182;
        int r132 = 1048576;
    L183:
        r111 = r111 | r132;
        goto L185
    L182:
        r132 = 524288;
        goto L183
    L146:
        int r211 = r17;
        if ((r89 & 3072) == 0) goto L149;
        r111 = r211;
        goto L155
    L149:
        if (r3.changed(r83) == true) goto L152;
        r16 = 1024;
    L152:
        r111 = r211 | r16;
        goto L155
    L134:
        int r212 = r4;
        if ((r89 & 384) != 0) goto L142;
        if (r3.changed(r82) == false) goto L139;
        int r213 = 256;
    L140:
        r212 = r212 | r213;
        goto L142
    L139:
        r213 = 128;
    L142:
        r17 = r212;
        goto L143
    L124:
        if ((r89 & 48) != 0) goto L131;
        if (r3.changed(r81) == false) goto L128;
        int r214 = 32;
    L129:
        r21 = r21 | r214;
        goto L131
    L128:
        r214 = 16;
        goto L129
    L112:
        if ((r90 & 1024) != 0) goto L117;
        if (r3.changed(r80) == false) goto L117;
        int r215 = 4;
    L118:
        r21 = r89 | r215;
    L117:
        r215 = 2;
        goto L118
    L102:
        if ((r88 & 805306368) != 0) goto L110;
        if (r3.changed(r79) == false) goto L106;
        int r310 = 536870912;
    L107:
        r7 = r7 | r310;
        goto L110
    L106:
        r310 = 268435456;
        goto L107
    L91:
        if ((r88 & 100663296) != 0) goto L98;
        if (r3.changed(r78) == false) goto L95;
        int r311 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r7 = r7 | r311;
        goto L98
    L95:
        r311 = 33554432;
        goto L96
    L80:
        r14 = r77;
        if ((r88 & 12582912) != 0) goto L87;
        if (r3.changedInstance(r14) == false) goto L85;
        int r312 = 8388608;
    L86:
        r7 = r7 | r312;
        goto L87
    L85:
        r312 = 4194304;
        goto L86
    L70:
        r10 = r76;
        if ((r88 & 1572864) != 0) goto L77;
        if (r3.changedInstance(r10) == false) goto L75;
        int r216 = 1048576;
    L76:
        r7 = r7 | r216;
        goto L77
    L75:
        r216 = 524288;
        goto L76
    L60:
        r9 = r75;
        if ((r88 & 196608) != 0) goto L67;
        if (r3.changedInstance(r9) == false) goto L65;
        int r217 = 131072;
    L66:
        r7 = r7 | r217;
        goto L67
    L65:
        r217 = 65536;
        goto L66
    L50:
        if ((r88 & 24576) != 0) goto L56;
        r6 = r74;
        if (r3.changedInstance(r6) == false) goto L54;
        int r218 = 16384;
    L55:
        r7 = r7 | r218;
        goto L57
    L54:
        r218 = 8192;
        goto L55
    L28:
        if ((r88 & 384) != 0) goto L34;
        r15 = r72;
        if (r3.changed(r15) == false) goto L32;
        int r133 = 256;
    L33:
        r7 = r7 | r133;
        goto L35
    L32:
        r133 = 128;
        goto L33
    L17:
        if ((r88 & 48) != 0) goto L23;
        r11 = r71;
        if (r3.changed(r11) == false) goto L21;
        int r134 = 32;
    L22:
        r7 = r7 | r134;
        goto L24
    L21:
        r134 = 16;
        goto L22
    L6:
        if ((r88 & 6) == 0) goto L8;
        r7 = r88;
        goto L13
    L8:
        if (r3.changed(r70) == false) goto L10;
        int r44 = 4;
    L11:
        r7 = r44 | r88;
        goto L13
    L10:
        r44 = 2;
        goto L11
    }

    /* JADX INFO: renamed from: OutlinedSecureTextField-0vce7ms, reason: not valid java name */
    public static final void m2473OutlinedSecureTextField0vce7ms(final TextFieldState r69, Modifier r70, boolean r71, TextStyle r72, Function2<? super Composer, ? super Integer, Unit> r73, Function2<? super Composer, ? super Integer, Unit> r74, Function2<? super Composer, ? super Integer, Unit> r75, Function2<? super Composer, ? super Integer, Unit> r76, boolean r77, InputTransformation r78, int r79, char r80, KeyboardOptions r81, KeyboardActionHandler r82, Shape r83, TextFieldColors r84, MutableInteractionSource r85, Composer r86, final int r87, final int r88, final int r89) {
        Composer r3 = r86.startRestartGroup(-1856037588);
        ComposerKt.sourceInformation(r3, "C(OutlinedSecureTextField)N(state,modifier,enabled,textStyle,label,placeholder,leadingIcon,trailingIcon,isError,inputTransformation,textObfuscationMode:c#foundation.text.input.TextObfuscationMode,textObfuscationCharacter,keyboardOptions,onKeyboardAction,shape,colors,interactionSource)250@14549L7,267@15231L38,274@15547L20,252@14562L2138:SecureTextField.kt#jmzs0o");
        if ((r89 & 1) == 0) goto L6;
        int r7 = r87 | 6;
    L13:
        int r8 = r89 & 2;
        if (r8 == 0) goto L17;
        r7 = r7 | 48;
    L23:
        Modifier r11 = r70;
    L24:
        int r12 = r89 & 4;
        if (r12 == 0) goto L28;
        r7 = r7 | 384;
    L34:
        boolean r15 = r71;
    L35:
        int r16 = 2048;
        if ((r87 & 3072) != 0) goto L46;
        if ((r89 & 8) != 0) goto L43;
        if (r3.changed(r72) == false) goto L43;
        int r18 = 2048;
    L44:
        r7 = r7 | r18;
    L43:
        r18 = 1024;
    L46:
        int r19 = r89 & 16;
        int r110 = 8192;
        if (r19 == 0) goto L50;
        r7 = r7 | 24576;
    L56:
        Function2<? super Composer, ? super Integer, Unit> r6 = r73;
    L57:
        int r22 = r89 & 32;
        if (r22 == 0) goto L60;
        r7 = r7 | 196608;
        Function2<? super Composer, ? super Integer, Unit> r9 = r74;
    L67:
        int r26 = r89 & 64;
        if (r26 == 0) goto L70;
        r7 = r7 | 1572864;
        Function2<? super Composer, ? super Integer, Unit> r10 = r75;
    L77:
        int r13 = r89 & 128;
        if (r13 == 0) goto L80;
        r7 = r7 | 12582912;
        Function2<? super Composer, ? super Integer, Unit> r14 = r76;
    L87:
        int r0 = r89 & 256;
        if (r0 == 0) goto L91;
        r7 = r7 | 100663296;
    L98:
        int r1 = r89 & 512;
        if (r1 == 0) goto L102;
        r7 = r7 | 805306368;
    L110:
        if ((r88 & 6) == 0) goto L112;
        int r21 = r88;
    L120:
        int r2 = r89 & 2048;
        if (r2 == 0) goto L124;
        r21 = r21 | 48;
    L131:
        int r4 = r21;
        int r5 = r89 & 4096;
        if (r5 == 0) goto L134;
        int r17 = r4 | 384;
    L143:
        int r20 = r89 & 8192;
        if (r20 == 0) goto L146;
        int r111 = r17 | 3072;
    L155:
        if ((r88 & 24576) != 0) goto L165;
        if ((r89 & 16384) != 0) goto L162;
        if (r3.changed(r83) == false) goto L162;
        r110 = 16384;
    L162:
        r111 = r111 | r110;
    L165:
        if ((r88 & 196608) != 0) goto L174;
        if ((r89 & 32768) == 0) goto L169;
    L171:
        int r112 = 65536;
    L172:
        r111 = r111 | r112;
        goto L174
    L169:
        if (r3.changed(r84) == false) goto L171;
        r112 = 131072;
    L174:
        int r52 = r89 & 65536;
        if (r52 == 0) goto L178;
        r111 = r111 | 1572864;
    L185:
        if ((r7 & 306783379) == 306783378) goto L187;
    L190:
        boolean r23 = true;
    L192:
        if (r3.shouldExecute(r23, r7 & 1) == false) goto L288;
        r3.startDefaults();
        ComposerKt.sourceInformation(r3, "229@13395L7,240@13998L22,241@14070L25");
        if ((r87 & 1) != 0) goto L196;
    L211:
        if (r8 == 0) goto L213;
        Modifier r24 = (Modifier) Modifier.Companion;
    L214:
        if (r12 == 0) goto L216;
        boolean r53 = true;
    L218:
        if ((r89 & 8) == 0) goto L220;
        CompositionLocal r25 = TextKt.getLocalTextStyle();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r27 = r3.consume(r25);
        ComposerKt.sourceInformationMarkerEnd(r3);
        r7 = r7 & (-7169);
        TextStyle r54 = (TextStyle) r27;
    L221:
        int r55 = r7;
        if (r19 == 0) goto L224;
        Function2<? super Composer, ? super Integer, Unit> r56 = null;
    L225:
        if (r22 == 0) goto L227;
        Function2<? super Composer, ? super Integer, Unit> r57 = null;
    L228:
        if (r26 == 0) goto L230;
        Function2<? super Composer, ? super Integer, Unit> r58 = null;
    L231:
        if (r13 == 0) goto L233;
        Function2<? super Composer, ? super Integer, Unit> r59 = null;
    L234:
        if (r0 == 0) goto L236;
        boolean r60 = false;
    L237:
        if (r1 == 0) goto L239;
        InputTransformation r61 = null;
    L241:
        if ((r89 & 1024) == 0) goto L243;
        r111 = r111 & (-15);
        int r62 = TextObfuscationMode.Companion.m1745getRevealLastTypedvTwcZD0();
    L244:
        if (r2 == 0) goto L246;
        char r63 = 8226;
    L247:
        if (r5 == 0) goto L249;
        KeyboardOptions r64 = SecureTextFieldKeyboardOptions;
    L250:
        if (r20 == 0) goto L252;
        KeyboardActionHandler r65 = null;
    L254:
        if ((r89 & 16384) == 0) goto L256;
        r111 = r111 & (-57345);
        Shape r66 = TextFieldDefaults.INSTANCE.getOutlinedTextFieldShape(r3, 6);
    L257:
        int r67 = r111;
        if ((r89 & 32768) == 0) goto L260;
        TextFieldColors r28 = TextFieldDefaults.INSTANCE.m2567outlinedTextFieldColorsdx8h9Zs(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, r3, 0, 0, 48, 2097151);
        Composer r29 = r3;
        int r113 = r67 & (-458753);
    L261:
        if (r52 == 0) goto L263;
        TextFieldColors r114 = r28;
        int r115 = r113;
        boolean r30 = r53;
        TextStyle r31 = r54;
        int r116 = r55;
        r9 = r57;
        r10 = r58;
        boolean r32 = r60;
        InputTransformation r33 = r61;
        int r117 = r62;
        char r118 = r63;
        KeyboardActionHandler r119 = r65;
        MutableInteractionSource r210 = null;
    L264:
        r29.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L267;
        ComposerKt.traceEventStart(-1856037588, r116, r115, "androidx.compose.material.OutlinedSecureTextField (SecureTextField.kt:243)");
    L267:
        if (r210 != null) goto L272;
        r29.startReplaceGroup(194195663);
        ComposerKt.sourceInformation(r29, "245@14239L39");
        ComposerKt.sourceInformationMarkerStart(r29, -1240661613, "CC(remember):SecureTextField.kt#9igjgp");
        Object r34 = r29.rememberedValue();
        if (r34 != Composer.Companion.getEmpty()) goto L271;
        r34 = InteractionSourceKt.MutableInteractionSource();
        r29.updateRememberedValue(r34);
    L271:
        MutableInteractionSource r35 = (MutableInteractionSource) r34;
        ComposerKt.sourceInformationMarkerEnd(r29);
        r29.endReplaceGroup();
    L273:
        r29.startReplaceGroup(-1240656518);
        ComposerKt.sourceInformation(r29, "*247@14418L18");
        long r120 = r31.getColor-0d7_KjU();
        if (r120 != 16) goto L277;
        r120 = ((Color) r114.textColor(r30, r29, ((r116 >> 6) & 14) | ((r115 >> 12) & 112)).getValue()).unbox-impl();
    L277:
        r29.endReplaceGroup();
        TextStyle r121 = r31.merge(new TextStyle(r120, 0, null, null, null, null, null, 0, null, null, null, 0, null, null, null, 0, 0, 0, null, null, null, 0, 0, null, 16777214, null));
        CompositionLocal r36 = CompositionLocalsKt.getLocalDensity();
        MutableInteractionSource r710 = r35;
        ComposerKt.sourceInformationMarkerStart(r29, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r37 = r29.consume(r36);
        ComposerKt.sourceInformationMarkerEnd(r29);
        Density r38 = (Density) r37;
        if (r56 == null) goto L283;
        r29.startReplaceGroup(194672877);
        ComposerKt.sourceInformation(r29, "261@14981L2");
        Modifier r39 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r29, -1240637906, "CC(remember):SecureTextField.kt#9igjgp");
        Object r40 = r29.rememberedValue();
        if (r40 != Composer.Companion.getEmpty()) goto L282;
        r40 = new SecureTextFieldKt$$ExternalSyntheticLambda1();
        r29.updateRememberedValue(r40);
    L282:
        ComposerKt.sourceInformationMarkerEnd(r29);
        Modifier r41 = PaddingKt.m1028paddingqDBjuR0$default(SemanticsModifierKt.semantics(r39, true, (Function1) r40), 0.0f, r38.toDp-GaN1DYA(OutlinedTextFieldKt.getOutlinedTextFieldTopPadding()), 0.0f, 0.0f, 13, null);
        r29.endReplaceGroup();
    L284:
        Modifier r211 = r24;
        boolean r711 = r32;
        Function2<? super Composer, ? super Integer, Unit> r712 = r9;
        Function2<? super Composer, ? super Integer, Unit> r713 = r10;
        TextFieldColors r810 = r114;
        int r42 = r115 << 12;
        TextStyle r510 = r31;
        Composer r122 = r29;
        KeyboardOptions r123 = r64;
        BasicSecureTextFieldKt.m1463BasicSecureTextFieldegD4TGM(r69, SizeKt.m1067defaultMinSizeVpY3zN4(TextFieldImplKt.defaultErrorSemantics(r24.then(r41), r32, Strings_androidKt.m2512getString4foXLRw(Strings.Companion.m2506getDefaultErrorMessageUdPEhr4(), r29, 6)), TextFieldDefaults.INSTANCE.m2564getMinWidthD9Ej5fM(), TextFieldDefaults.INSTANCE.m2563getMinHeightD9Ej5fM()), r30, false, r33, r121, r123, r119, null, r710, new SolidColor(((Color) r114.cursorColor(r32, r29, ((r116 >> 24) & 14) | ((r115 >> 12) & 112)).getValue()).unbox-impl(), null), new SecureTextFieldKt$OutlinedSecureTextField$3(r69, r30, r710, r711, r56, r712, r713, r59, r66, r810), r117, r118, r122, (((r116 & 910) | ((r116 >> 15) & 57344)) | (3670016 & r42)) | (r42 & 29360128), (r115 << 6) & 8064, 264);
        Composer r47 = r122;
        if (ComposerKt.isTraceInProgress() == false) goto L287;
        ComposerKt.traceEventEnd();
    L287:
        final KeyboardOptions r124 = r123;
        final KeyboardActionHandler r125 = r119;
        final int r126 = r117;
        final char r127 = r118;
        final MutableInteractionSource r128 = r210;
        final Modifier r43 = r211;
        final TextStyle r44 = r510;
        final Function2<? super Composer, ? super Integer, Unit> r45 = r56;
        final Function2<? super Composer, ? super Integer, Unit> r46 = r713;
        final boolean r48 = r711;
        final Shape r129 = r66;
        final TextFieldColors r130 = r810;
        final boolean r49 = r30;
        final InputTransformation r131 = r33;
        final Function2<? super Composer, ? super Integer, Unit> r50 = r712;
        final Function2<? super Composer, ? super Integer, Unit> r51 = r59;
    L289:
        ScopeUpdateScope r68 = r47.endRestartGroup();
        if (r68 == null) goto L293;
        r68.updateScope(new SecureTextFieldKt$$ExternalSyntheticLambda2(r69, r43, r49, r44, r45, r50, r46, r51, r48, r131, r126, r127, r124, r125, r129, r130, r128, r87, r88, r89));
        return;
    L293:
        return;
    L283:
        r29.startReplaceGroup(195058238);
        r29.endReplaceGroup();
        r41 = Modifier.Companion;
        goto L284
    L272:
        r29.startReplaceGroup(-1240662264);
        r29.endReplaceGroup();
        r35 = r210;
        goto L273
    L263:
        r210 = r85;
        r114 = r28;
        r115 = r113;
        r30 = r53;
        r31 = r54;
        r116 = r55;
        r9 = r57;
        r10 = r58;
        r32 = r60;
        r33 = r61;
        r117 = r62;
        r118 = r63;
        r119 = r65;
        goto L264
    L260:
        r29 = r3;
        r28 = r84;
        r113 = r67;
        goto L261
    L256:
        r66 = r83;
        goto L257
    L252:
        r65 = r82;
        goto L254
    L249:
        r64 = r81;
        goto L250
    L246:
        r63 = r80;
        goto L247
    L243:
        r62 = r79;
        goto L244
    L239:
        r61 = r78;
        goto L241
    L236:
        r60 = r77;
        goto L237
    L233:
        r59 = r14;
        goto L234
    L230:
        r58 = r10;
        goto L231
    L227:
        r57 = r9;
        goto L228
    L224:
        r56 = r6;
        goto L225
    L220:
        r54 = r72;
        goto L221
    L216:
        r53 = r15;
        goto L218
    L213:
        r24 = r11;
        goto L214
    L196:
        if (r3.getDefaultsInvalid() == true) goto L211;
        r3.skipToGroupEnd();
        if ((r89 & 8) == 0) goto L202;
        r7 = r7 & (-7169);
    L202:
        if ((r89 & 1024) == 0) goto L205;
        r111 = r111 & (-15);
    L205:
        if ((r89 & 16384) == 0) goto L208;
        r111 = r111 & (-57345);
    L208:
        if ((r89 & 32768) == 0) goto L210;
        r111 = r111 & (-458753);
    L210:
        r31 = r72;
        r33 = r78;
        r118 = r80;
        r64 = r81;
        r66 = r83;
        r114 = r84;
        r210 = r85;
        r29 = r3;
        r56 = r6;
        r116 = r7;
        r24 = r11;
        r59 = r14;
        r30 = r15;
        r115 = r111;
        r32 = r77;
        r117 = r79;
        r119 = r82;
        goto L264
    L288:
        r47 = r3;
        r47.skipToGroupEnd();
        r44 = r72;
        r127 = r80;
        r124 = r81;
        r130 = r84;
        r128 = r85;
        r45 = r6;
        r50 = r9;
        r46 = r10;
        r43 = r11;
        r51 = r14;
        r49 = r15;
        r48 = r77;
        r131 = r78;
        r126 = r79;
        r125 = r82;
        r129 = r83;
        goto L289
    L187:
        if ((r111 & 599187) != 599186) goto L190;
        r23 = false;
        goto L192
    L178:
        if ((r88 & 1572864) != 0) goto L185;
        if (r3.changed(r85) == false) goto L182;
        int r132 = 1048576;
    L183:
        r111 = r111 | r132;
        goto L185
    L182:
        r132 = 524288;
        goto L183
    L146:
        int r212 = r17;
        if ((r88 & 3072) == 0) goto L149;
        r111 = r212;
        goto L155
    L149:
        if (r3.changed(r82) == true) goto L152;
        r16 = 1024;
    L152:
        r111 = r212 | r16;
        goto L155
    L134:
        int r213 = r4;
        if ((r88 & 384) != 0) goto L142;
        if (r3.changed(r81) == false) goto L139;
        int r214 = 256;
    L140:
        r213 = r213 | r214;
        goto L142
    L139:
        r214 = 128;
    L142:
        r17 = r213;
        goto L143
    L124:
        if ((r88 & 48) != 0) goto L131;
        if (r3.changed(r80) == false) goto L128;
        int r215 = 32;
    L129:
        r21 = r21 | r215;
        goto L131
    L128:
        r215 = 16;
        goto L129
    L112:
        if ((r89 & 1024) != 0) goto L117;
        if (r3.changed(r79) == false) goto L117;
        int r216 = 4;
    L118:
        r21 = r88 | r216;
    L117:
        r216 = 2;
        goto L118
    L102:
        if ((r87 & 805306368) != 0) goto L110;
        if (r3.changed(r78) == false) goto L106;
        int r310 = 536870912;
    L107:
        r7 = r7 | r310;
        goto L110
    L106:
        r310 = 268435456;
        goto L107
    L91:
        if ((r87 & 100663296) != 0) goto L98;
        if (r3.changed(r77) == false) goto L95;
        int r311 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r7 = r7 | r311;
        goto L98
    L95:
        r311 = 33554432;
        goto L96
    L80:
        r14 = r76;
        if ((r87 & 12582912) != 0) goto L87;
        if (r3.changedInstance(r14) == false) goto L85;
        int r312 = 8388608;
    L86:
        r7 = r7 | r312;
        goto L87
    L85:
        r312 = 4194304;
        goto L86
    L70:
        r10 = r75;
        if ((r87 & 1572864) != 0) goto L77;
        if (r3.changedInstance(r10) == false) goto L75;
        int r217 = 1048576;
    L76:
        r7 = r7 | r217;
        goto L77
    L75:
        r217 = 524288;
        goto L76
    L60:
        r9 = r74;
        if ((r87 & 196608) != 0) goto L67;
        if (r3.changedInstance(r9) == false) goto L65;
        int r218 = 131072;
    L66:
        r7 = r7 | r218;
        goto L67
    L65:
        r218 = 65536;
        goto L66
    L50:
        if ((r87 & 24576) != 0) goto L56;
        r6 = r73;
        if (r3.changedInstance(r6) == false) goto L54;
        int r219 = 16384;
    L55:
        r7 = r7 | r219;
        goto L57
    L54:
        r219 = 8192;
        goto L55
    L28:
        if ((r87 & 384) != 0) goto L34;
        r15 = r71;
        if (r3.changed(r15) == false) goto L32;
        int r133 = 256;
    L33:
        r7 = r7 | r133;
        goto L35
    L32:
        r133 = 128;
        goto L33
    L17:
        if ((r87 & 48) != 0) goto L23;
        r11 = r70;
        if (r3.changed(r11) == false) goto L21;
        int r134 = 32;
    L22:
        r7 = r7 | r134;
        goto L24
    L21:
        r134 = 16;
        goto L22
    L6:
        if ((r87 & 6) == 0) goto L8;
        r7 = r87;
        goto L13
    L8:
        if (r3.changed(r69) == false) goto L10;
        int r90 = 4;
    L11:
        r7 = r90 | r87;
        goto L13
    L10:
        r90 = 2;
        goto L11
    }

    private static final Unit OutlinedSecureTextField_0vce7ms$lambda$6$lambda$5(SemanticsPropertyReceiver r0) {
        return Unit.INSTANCE;
    }

    static {
        SecureTextFieldKeyboardOptions = new KeyboardOptions(0, false, KeyboardType.Companion.getPassword-PjHm6EE(), 0, null, null, null, 121, null);
    }
}
