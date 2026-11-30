package androidx.compose.foundation.text;

import androidx.autofill.HintConstants;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.InputTransformationKt;
import androidx.compose.foundation.text.input.KeyboardActionHandler;
import androidx.compose.foundation.text.input.TextFieldDecorator;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.TextObfuscationMode;
import androidx.compose.foundation.text.input.TextObfuscationMode_androidKt;
import androidx.compose.foundation.text.input.internal.CodepointTransformation;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.autofill.ContentType;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Density;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: BasicSecureTextField.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aÛ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u001028\b\u0002\u0010\u0011\u001a2\u0012\u0004\u0012\u00020\u0013\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0012¢\u0006\u0002\b\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%H\u0007¢\u0006\u0004\b&\u0010'\u001a\u001a\u0010(\u001a\u0004\u0018\u00010\n*\u0004\u0018\u00010\n2\b\u0010)\u001a\u0004\u0018\u00010\nH\u0002\u001a \u0010-\u001a\u00020\u00012\u0011\u0010.\u001a\r\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b/H\u0003¢\u0006\u0002\u00100\u001aÇ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u001028\b\u0002\u0010\u0011\u001a2\u0012\u0004\u0012\u00020\u0013\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0012¢\u0006\u0002\b\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#H\u0007¢\u0006\u0004\b1\u00102\u001aÑ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u001028\b\u0002\u0010\u0011\u001a2\u0012\u0004\u0012\u00020\u0013\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0012¢\u0006\u0002\b\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#H\u0007¢\u0006\u0004\b3\u00104\"\u000e\u0010*\u001a\u00020+X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010,\u001a\u00020#X\u0082T¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"BasicSecureTextField", "", "state", "Landroidx/compose/foundation/text/input/TextFieldState;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "readOnly", "inputTransformation", "Landroidx/compose/foundation/text/input/InputTransformation;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "onKeyboardAction", "Landroidx/compose/foundation/text/input/KeyboardActionHandler;", "onTextLayout", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/Density;", "Lkotlin/Function0;", "Landroidx/compose/ui/text/TextLayoutResult;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "getResult", "Lkotlin/ExtensionFunctionType;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "cursorBrush", "Landroidx/compose/ui/graphics/Brush;", "decorator", "Landroidx/compose/foundation/text/input/TextFieldDecorator;", "textObfuscationMode", "Landroidx/compose/foundation/text/input/TextObfuscationMode;", "textObfuscationCharacter", "", "scrollState", "Landroidx/compose/foundation/ScrollState;", "BasicSecureTextField-ltb6GB4", "(Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/input/KeyboardActionHandler;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/foundation/text/input/TextFieldDecorator;ICLandroidx/compose/foundation/ScrollState;Landroidx/compose/runtime/Composer;III)V", "then", "next", "LAST_TYPED_CHARACTER_REVEAL_DURATION_MILLIS", "", "DefaultObfuscationCharacter", "DisableCutCopy", "content", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "BasicSecureTextField-Jb9bMDk", "(Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/input/KeyboardActionHandler;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/foundation/text/input/TextFieldDecorator;ICLandroidx/compose/runtime/Composer;III)V", "BasicSecureTextField-egD4TGM", "(Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/input/KeyboardActionHandler;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/foundation/text/input/TextFieldDecorator;ICLandroidx/compose/runtime/Composer;III)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BasicSecureTextFieldKt {
    private static final char DefaultObfuscationCharacter = 8226;
    private static final long LAST_TYPED_CHARACTER_REVEAL_DURATION_MILLIS = 1500;

    public static /* synthetic */ Unit $r8$lambda$1gQbndCOH6SF0uVz57ONY5SVek0(TextFieldState r0, Modifier r1, boolean r2, boolean r3, InputTransformation r4, TextStyle r5, KeyboardOptions r6, KeyboardActionHandler r7, Function2 r8, MutableInteractionSource r9, Brush r10, TextFieldDecorator r11, int r12, char r13, int r14, int r15, int r16, Composer r17, int r18) {
        return BasicSecureTextField_egD4TGM$lambda$12(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    }

    /* JADX INFO: renamed from: $r8$lambda$QH2bV-EPZFkb5_TimuhCw81nb04, reason: not valid java name */
    public static /* synthetic */ Unit m1461$r8$lambda$QH2bVEPZFkb5_TimuhCw81nb04(TextFieldState r0, Modifier r1, boolean r2, InputTransformation r3, TextStyle r4, KeyboardOptions r5, KeyboardActionHandler r6, Function2 r7, MutableInteractionSource r8, Brush r9, TextFieldDecorator r10, int r11, char r12, int r13, int r14, int r15, Composer r16, int r17) {
        return BasicSecureTextField_Jb9bMDk$lambda$11(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    }

    public static /* synthetic */ Unit $r8$lambda$aB591K2iH9OxRgTCjA5ex58MSxU(SemanticsPropertyReceiver r0) {
        return BasicSecureTextField_ltb6GB4$lambda$6$lambda$5(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$c8CxKinVB8D8uGTfDxy6HyhEeWU(TextFieldState r0, Modifier r1, boolean r2, boolean r3, InputTransformation r4, TextStyle r5, KeyboardOptions r6, KeyboardActionHandler r7, Function2 r8, MutableInteractionSource r9, Brush r10, TextFieldDecorator r11, int r12, char r13, ScrollState r14, int r15, int r16, int r17, Composer r18, int r19) {
        return BasicSecureTextField_ltb6GB4$lambda$8(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19);
    }

    public static /* synthetic */ Unit $r8$lambda$kDDn3limcT20B6iNfc7HqqTUue4(Function2 r0, int r1, Composer r2, int r3) {
        return DisableCutCopy$lambda$10(r0, r1, r2, r3);
    }

    public static /* synthetic */ int $r8$lambda$uF_tQejBRxM7CgLVRIRBzSa0uQ8(State r0, int r1, int r2) {
        return BasicSecureTextField_ltb6GB4$lambda$4$lambda$3(r0, r1, r2);
    }

    private static final Unit BasicSecureTextField_Jb9bMDk$lambda$11(TextFieldState r18, Modifier r19, boolean r20, InputTransformation r21, TextStyle r22, KeyboardOptions r23, KeyboardActionHandler r24, Function2 r25, MutableInteractionSource r26, Brush r27, TextFieldDecorator r28, int r29, char r30, int r31, int r32, int r33, Composer r34, int r35) {
        m1462BasicSecureTextFieldJb9bMDk(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r34, RecomposeScopeImplKt.updateChangedFlags(r31 | 1), RecomposeScopeImplKt.updateChangedFlags(r32), r33);
        return Unit.INSTANCE;
    }

    private static final Unit BasicSecureTextField_egD4TGM$lambda$12(TextFieldState r19, Modifier r20, boolean r21, boolean r22, InputTransformation r23, TextStyle r24, KeyboardOptions r25, KeyboardActionHandler r26, Function2 r27, MutableInteractionSource r28, Brush r29, TextFieldDecorator r30, int r31, char r32, int r33, int r34, int r35, Composer r36, int r37) {
        m1463BasicSecureTextFieldegD4TGM(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r36, RecomposeScopeImplKt.updateChangedFlags(r33 | 1), RecomposeScopeImplKt.updateChangedFlags(r34), r35);
        return Unit.INSTANCE;
    }

    private static final Unit BasicSecureTextField_ltb6GB4$lambda$8(TextFieldState r20, Modifier r21, boolean r22, boolean r23, InputTransformation r24, TextStyle r25, KeyboardOptions r26, KeyboardActionHandler r27, Function2 r28, MutableInteractionSource r29, Brush r30, TextFieldDecorator r31, int r32, char r33, ScrollState r34, int r35, int r36, int r37, Composer r38, int r39) {
        m1464BasicSecureTextFieldltb6GB4(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r38, RecomposeScopeImplKt.updateChangedFlags(r35 | 1), RecomposeScopeImplKt.updateChangedFlags(r36), r37);
        return Unit.INSTANCE;
    }

    private static final Unit DisableCutCopy$lambda$10(Function2 r0, int r1, Composer r2, int r3) {
        DisableCutCopy(r0, r2, RecomposeScopeImplKt.updateChangedFlags(r1 | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ InputTransformation access$then(InputTransformation r0, InputTransformation r1) {
        return then(r0, r1);
    }

    /* JADX INFO: renamed from: BasicSecureTextField-ltb6GB4, reason: not valid java name */
    public static final void m1464BasicSecureTextFieldltb6GB4(final TextFieldState r35, Modifier r36, boolean r37, boolean r38, InputTransformation r39, TextStyle r40, KeyboardOptions r41, KeyboardActionHandler r42, Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> r43, MutableInteractionSource r44, Brush r45, TextFieldDecorator r46, int r47, char r48, ScrollState r49, Composer r50, final int r51, final int r52, final int r53) {
        Composer r5 = r50.startRestartGroup(1568790509);
        ComposerKt.sourceInformation(r5, "C(BasicSecureTextField)N(state,modifier,enabled,readOnly,inputTransformation,textStyle,keyboardOptions,onKeyboardAction,onTextLayout,interactionSource,cursorBrush,decorator,textObfuscationMode:c#foundation.text.input.TextObfuscationMode,textObfuscationCharacter,scrollState)140@8345L46,141@8428L60,142@8535L130,142@8493L172,155@9098L129,155@9059L168,162@9271L424,176@9771L38,177@9841L288,191@10367L891,191@10352L906:BasicSecureTextField.kt#423gt5");
        if ((r53 & 1) == 0) goto L5;
        int r6 = r51 | 6;
        final TextFieldState r13 = r35;
    L13:
        int r9 = r53 & 2;
        if (r9 == 0) goto L17;
        r6 = r6 | 48;
    L23:
        Modifier r12 = r36;
    L24:
        int r14 = r53 & 4;
        if (r14 == 0) goto L28;
        r6 = r6 | 384;
    L34:
        boolean r8 = r37;
    L35:
        int r17 = r53 & 8;
        int r18 = 2048;
        if (r17 == 0) goto L39;
        r6 = r6 | 3072;
    L45:
        boolean r10 = r38;
    L46:
        int r21 = r53 & 16;
        int r22 = 8192;
        if (r21 == 0) goto L50;
        r6 = r6 | 24576;
    L56:
        final InputTransformation r11 = r39;
    L57:
        int r25 = r53 & 32;
        if (r25 == 0) goto L60;
        r6 = r6 | 196608;
        TextStyle r15 = r40;
    L67:
        int r27 = r53 & 64;
        if (r27 == 0) goto L70;
        r6 = r6 | 1572864;
        final KeyboardOptions r7 = r41;
    L77:
        int r4 = r53 & 128;
        if (r4 == 0) goto L81;
        r6 = r6 | 12582912;
    L87:
        int r1 = r53 & 256;
        if (r1 == 0) goto L91;
        r6 = r6 | 100663296;
    L98:
        int r2 = r53 & 512;
        if (r2 == 0) goto L102;
        r6 = r6 | 805306368;
    L109:
        int r3 = r53 & 1024;
        if (r3 == 0) goto L113;
        int r16 = r52 | 6;
    L120:
        int r19 = r53 & 2048;
        if (r19 == 0) goto L124;
        r16 = r16 | 48;
    L134:
        if ((r52 & 384) != 0) goto L144;
        if ((r53 & 4096) != 0) goto L141;
        if (r5.changed(r47) == false) goto L141;
        int r26 = 256;
    L142:
        r16 = r16 | r26;
    L141:
        r26 = 128;
    L144:
        int r0 = r16;
        int r20 = r53 & 8192;
        if (r20 == 0) goto L148;
        int r110 = r0 | 3072;
    L156:
        if ((r52 & 24576) != 0) goto L165;
        if ((r53 & 16384) != 0) goto L163;
        if (r5.changed(r49) == false) goto L163;
        r22 = 16384;
    L163:
        r110 = r110 | r22;
    L165:
        int r23 = r110;
        if ((r6 & 306783379) == 306783378) goto L168;
    L171:
        boolean r24 = true;
    L173:
        if (r5.shouldExecute(r24, r6 & 1) == false) goto L279;
        r5.startDefaults();
        ComposerKt.sourceInformation(r5, "138@8287L21");
        if ((r51 & 1) != 0) goto L177;
    L186:
        if (r9 == 0) goto L188;
        Modifier r28 = (Modifier) Modifier.Companion;
    L189:
        if (r14 == 0) goto L191;
        r8 = true;
    L191:
        if (r17 == 0) goto L193;
        r10 = false;
    L193:
        if (r21 == 0) goto L195;
        r11 = null;
    L195:
        if (r25 == 0) goto L197;
        r15 = TextStyle.Companion.getDefault();
    L197:
        if (r27 == 0) goto L199;
        r7 = KeyboardOptions.Companion.getSecureTextField$foundation_release();
    L199:
        if (r4 == 0) goto L201;
        KeyboardActionHandler r29 = null;
    L202:
        if (r1 == 0) goto L204;
        Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> r111 = null;
    L205:
        if (r2 == 0) goto L207;
        MutableInteractionSource r112 = null;
    L208:
        if (r3 == 0) goto L210;
        Brush r30 = (Brush) new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
    L211:
        if (r19 == 0) goto L213;
        TextFieldDecorator r31 = null;
    L215:
        if ((r53 & 4096) == 0) goto L217;
        int r32 = TextObfuscationMode_androidKt.getDefault(TextObfuscationMode.Companion);
        r23 = r23 & (-897);
    L218:
        if (r20 == 0) goto L220;
        char r113 = DefaultObfuscationCharacter;
    L221:
        int r310 = r23;
        if ((r53 & 16384) == 0) goto L224;
        final Brush r210 = r30;
        final TextFieldDecorator r211 = r31;
        final KeyboardActionHandler r114 = r29;
        final Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> r212 = r111;
        final MutableInteractionSource r213 = r112;
        char r33 = r113;
        final ScrollState r214 = ScrollKt.rememberScrollState(0, r5, 0, 1);
        final KeyboardOptions r115 = r7;
        int r34 = r310 & (-57345);
        final boolean r116 = r10;
        TextStyle r54 = r15;
        final boolean r117 = r8;
    L225:
        r5.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L228;
        ComposerKt.traceEventStart(1568790509, r6, r34, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:139)");
    L228:
        final State r55 = SnapshotStateKt.rememberUpdatedState(Character.valueOf(r33), r5, (r34 >> 9) & 14);
        ComposerKt.sourceInformationMarkerStart(r5, 74193289, "CC(remember):BasicSecureTextField.kt#9igjgp");
        Object r56 = r5.rememberedValue();
        if (r56 != Composer.Companion.getEmpty()) goto L231;
        r56 = new SecureTextFieldController(r55);
        r5.updateRememberedValue(r56);
    L231:
        final SecureTextFieldController r118 = (SecureTextFieldController) r56;
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerStart(r5, 74196783, "CC(remember):BasicSecureTextField.kt#9igjgp");
        boolean r57 = r5.changedInstance(r118);
        BasicSecureTextFieldKt$BasicSecureTextField$1$1 r119 = r5.rememberedValue();
        if (r57 == false) goto L234;
    L235:
        r119 = new BasicSecureTextFieldKt$BasicSecureTextField$1$1(r118, null);
        r5.updateRememberedValue(r119);
    L236:
        ComposerKt.sourceInformationMarkerEnd(r5);
        EffectsKt.LaunchedEffect(r118, (Function2) r119, r5, 0);
        if (TextObfuscationMode.m1740equalsimpl0(r32, TextObfuscationMode.Companion.m1745getRevealLastTypedvTwcZD0()) == false) goto L239;
        r5.startReplaceGroup(74209068);
        ComposerKt.sourceInformation(r5, "152@8922L31");
        final boolean r120 = BasicSecureTextField_androidKt.platformAllowsRevealLastTyped(r5, 0);
        r5.endReplaceGroup();
    L240:
        Boolean r58 = Boolean.valueOf(r120);
        ComposerKt.sourceInformationMarkerStart(r5, 74214798, "CC(remember):BasicSecureTextField.kt#9igjgp");
        boolean r121 = r5.changed(r120) | r5.changedInstance(r118);
        final TextStyle r311 = r54;
        BasicSecureTextFieldKt$BasicSecureTextField$2$1 r59 = r5.rememberedValue();
        if (r121 == false) goto L243;
    L244:
        r59 = new BasicSecureTextFieldKt$BasicSecureTextField$2$1(r120, r118, null);
        r5.updateRememberedValue(r59);
    L245:
        ComposerKt.sourceInformationMarkerEnd(r5);
        EffectsKt.LaunchedEffect(r58, (Function2) r59, r5, 0);
        ComposerKt.sourceInformationMarkerStart(r5, 74220629, "CC(remember):BasicSecureTextField.kt#9igjgp");
        if (((r34 & 896) ^ 384) <= 256) goto L250;
        if (r5.changed(r32) == false) goto L250;
    L251:
        boolean r60 = true;
    L253:
        Object r61 = r5.rememberedValue();
        if (r60 == true) goto L258;
        if (r61 == Composer.Companion.getEmpty()) goto L258;
    L265:
        final CodepointTransformation r215 = (CodepointTransformation) r61;
        ComposerKt.sourceInformationMarkerEnd(r5);
        ComposerKt.sourceInformationMarkerStart(r5, 74236243, "CC(remember):BasicSecureTextField.kt#9igjgp");
        Object r62 = r5.rememberedValue();
        if (r62 != Composer.Companion.getEmpty()) goto L268;
        r62 = new BasicSecureTextFieldKt$$ExternalSyntheticLambda4();
        r5.updateRememberedValue(r62);
    L268:
        ComposerKt.sourceInformationMarkerEnd(r5);
        Modifier r63 = SemanticsModifierKt.semantics$default(r28, false, (Function1) r62, 1, null);
        ComposerKt.sourceInformationMarkerStart(r5, 74238733, "CC(remember):BasicSecureTextField.kt#9igjgp");
        BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$2$1 r64 = r5.rememberedValue();
        if (r64 != Composer.Companion.getEmpty()) goto L271;
        r64 = BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$2$1.INSTANCE;
        r5.updateRememberedValue(r64);
    L271:
        ComposerKt.sourceInformationMarkerEnd(r5);
        Modifier r65 = KeyInputModifierKt.onPreviewKeyEvent(r63, (Function1) r64);
        if (r120 == false) goto L274;
        Modifier r66 = r118.getFocusChangeModifier();
    L275:
        final Modifier r122 = r65.then(r66);
        DisableCutCopy(ComposableLambdaKt.rememberComposableLambda(135148049, true, new BasicSecureTextFieldKt$BasicSecureTextField$3(r120, r11, r118, r13, r122, r117, r116, r311, r115, r114, r212, r213, r210, r215, r211, r214), r5, 54), r5, 6);
        if (ComposerKt.isTraceInProgress() == false) goto L278;
        ComposerKt.traceEventEnd();
    L278:
        final char r123 = r33;
        final int r124 = r32;
        final InputTransformation r67 = r11;
        final boolean r68 = r117;
        final boolean r69 = r116;
        final TextStyle r70 = r311;
        r7 = r115;
        final KeyboardActionHandler r71 = r114;
        final Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> r72 = r212;
        final MutableInteractionSource r125 = r213;
        final Brush r126 = r210;
        final TextFieldDecorator r127 = r211;
        final ScrollState r128 = r214;
        final Modifier r73 = r28;
    L280:
        ScopeUpdateScope r74 = r5.endRestartGroup();
        if (r74 == null) goto L284;
        r74.updateScope(new BasicSecureTextFieldKt$$ExternalSyntheticLambda5(r35, r73, r68, r69, r67, r70, r7, r71, r72, r125, r126, r127, r124, r123, r128, r51, r52, r53));
        return;
    L284:
        return;
    L274:
        r66 = (Modifier) Modifier.Companion;
    L258:
        if (TextObfuscationMode.m1740equalsimpl0(r32, TextObfuscationMode.Companion.m1745getRevealLastTypedvTwcZD0()) == false) goto L261;
        CodepointTransformation r75 = r118.getCodepointTransformation();
    L264:
        r5.updateRememberedValue(r75);
        r61 = r75;
        goto L265
    L261:
        if (TextObfuscationMode.m1740equalsimpl0(r32, TextObfuscationMode.Companion.m1744getHiddenvTwcZD0()) == false) goto L263;
        r75 = new BasicSecureTextFieldKt$$ExternalSyntheticLambda3(r55);
        goto L264
    L263:
        r75 = null;
    L250:
        if ((r34 & 384) == 256) goto L251;
        r60 = false;
        goto L253
    L243:
        if (r59 != Composer.Companion.getEmpty()) goto L245;
    L239:
        r5.startReplaceGroup(-1994484951);
        r5.endReplaceGroup();
        r120 = false;
        goto L240
    L234:
        if (r119 != Composer.Companion.getEmpty()) goto L236;
    L224:
        r115 = r7;
        r214 = r49;
        r210 = r30;
        r211 = r31;
        r114 = r29;
        r212 = r111;
        r213 = r112;
        r54 = r15;
        r33 = r113;
        r117 = r8;
        r34 = r310;
        r116 = r10;
        goto L225
    L220:
        r113 = r48;
        goto L221
    L217:
        r32 = r47;
        goto L218
    L213:
        r31 = r46;
        goto L215
    L210:
        r30 = r45;
        goto L211
    L207:
        r112 = r44;
        goto L208
    L204:
        r111 = r43;
        goto L205
    L201:
        r29 = r42;
        goto L202
    L188:
        r28 = r12;
        goto L189
    L177:
        if (r5.getDefaultsInvalid() == true) goto L186;
        r5.skipToGroupEnd();
        if ((r53 & 4096) == 0) goto L183;
        r23 = r23 & (-897);
    L183:
        if ((r53 & 16384) == 0) goto L185;
        r23 = r23 & (-57345);
    L185:
        r114 = r42;
        r212 = r43;
        r213 = r44;
        r210 = r45;
        r211 = r46;
        r33 = r48;
        r214 = r49;
        r34 = r23;
        r115 = r7;
        r116 = r10;
        r28 = r12;
        r54 = r15;
        r117 = r8;
        r32 = r47;
        goto L225
    L279:
        r5.skipToGroupEnd();
        r72 = r43;
        r124 = r47;
        r123 = r48;
        r68 = r8;
        r69 = r10;
        r67 = r11;
        r73 = r12;
        r70 = r15;
        r71 = r42;
        r125 = r44;
        r126 = r45;
        r127 = r46;
        r128 = r49;
        goto L280
    L168:
        if ((r23 & 9363) != 9362) goto L171;
        r24 = false;
        goto L173
    L148:
        if ((r52 & 3072) == 0) goto L150;
        r110 = r0;
        goto L156
    L150:
        if (r5.changed(r48) == true) goto L153;
        r18 = 1024;
    L153:
        r110 = r0 | r18;
        goto L156
    L124:
        if ((r52 & 48) != 0) goto L134;
        if ((r52 & 64) != 0) goto L128;
        boolean r312 = r5.changed(r46);
    L129:
        if (r312 == false) goto L131;
        int r216 = 32;
    L132:
        r16 = r16 | r216;
        goto L134
    L131:
        r216 = 16;
        goto L132
    L128:
        r312 = r5.changedInstance(r46);
        goto L129
    L113:
        if ((r52 & 6) == 0) goto L115;
        r16 = r52;
        goto L120
    L115:
        if (r5.changed(r45) == false) goto L117;
        int r129 = 4;
    L118:
        r16 = r52 | r129;
        goto L120
    L117:
        r129 = 2;
        goto L118
    L102:
        if ((r51 & 805306368) != 0) goto L109;
        if (r5.changed(r44) == false) goto L106;
        int r313 = 536870912;
    L107:
        r6 = r6 | r313;
        goto L109
    L106:
        r313 = 268435456;
        goto L107
    L91:
        if ((r51 & 100663296) != 0) goto L98;
        if (r5.changedInstance(r43) == false) goto L95;
        int r314 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L96:
        r6 = r6 | r314;
        goto L98
    L95:
        r314 = 33554432;
        goto L96
    L81:
        if ((r51 & 12582912) != 0) goto L87;
        if (r5.changed(r42) == false) goto L85;
        int r315 = 8388608;
    L86:
        r6 = r6 | r315;
        goto L87
    L85:
        r315 = 4194304;
        goto L86
    L70:
        r7 = r41;
        if ((r51 & 1572864) != 0) goto L77;
        if (r5.changed(r7) == false) goto L75;
        int r217 = 1048576;
    L76:
        r6 = r6 | r217;
        goto L77
    L75:
        r217 = 524288;
        goto L76
    L60:
        r15 = r40;
        if ((r51 & 196608) != 0) goto L67;
        if (r5.changed(r15) == false) goto L65;
        int r218 = 131072;
    L66:
        r6 = r6 | r218;
        goto L67
    L65:
        r218 = 65536;
        goto L66
    L50:
        if ((r51 & 24576) != 0) goto L56;
        r11 = r39;
        if (r5.changed(r11) == false) goto L54;
        int r219 = 16384;
    L55:
        r6 = r6 | r219;
        goto L57
    L54:
        r219 = 8192;
        goto L55
    L39:
        if ((r51 & 3072) != 0) goto L45;
        r10 = r38;
        if (r5.changed(r10) == false) goto L43;
        int r220 = 2048;
    L44:
        r6 = r6 | r220;
        goto L46
    L43:
        r220 = 1024;
        goto L44
    L28:
        if ((r51 & 384) != 0) goto L34;
        r8 = r37;
        if (r5.changed(r8) == false) goto L32;
        int r130 = 256;
    L33:
        r6 = r6 | r130;
        goto L35
    L32:
        r130 = 128;
        goto L33
    L17:
        if ((r51 & 48) != 0) goto L23;
        r12 = r36;
        if (r5.changed(r12) == false) goto L21;
        int r131 = 32;
    L22:
        r6 = r6 | r131;
        goto L24
    L21:
        r131 = 16;
        goto L22
    L5:
        r13 = r35;
        if ((r51 & 6) == 0) goto L8;
        r6 = r51;
        goto L13
    L8:
        if (r5.changed(r13) == false) goto L10;
        int r76 = 4;
    L11:
        r6 = r76 | r51;
        goto L13
    L10:
        r76 = 2;
        goto L11
    }

    private static final int BasicSecureTextField_ltb6GB4$lambda$4$lambda$3(State r0, int r1, int r2) {
        return ((Character) r0.getValue()).charValue();
    }

    private static final Unit BasicSecureTextField_ltb6GB4$lambda$6$lambda$5(SemanticsPropertyReceiver r1) {
        SemanticsPropertiesKt.setContentType(r1, ContentType.Companion.getPassword());
        return Unit.INSTANCE;
    }

    private static final InputTransformation then(InputTransformation r0, InputTransformation r1) {
        if (r0 != null) goto L4;
        return r1;
    L4:
        if (r1 != null) goto L7;
        return r0;
    L7:
        return InputTransformationKt.then(r0, r1);
    }

    private static final void DisableCutCopy(final Function2<? super Composer, ? super Integer, Unit> r4, Composer r5, final int r6) {
        Composer r7 = r5.startRestartGroup(1141174275);
        ComposerKt.sourceInformation(r7, "C(DisableCutCopy)N(content)312@14862L7,314@14908L877,335@15790L80:BasicSecureTextField.kt#423gt5");
        if ((r6 & 6) == 0) goto L5;
        int r1 = r6;
    L11:
        if ((r1 & 3) == 2) goto L13;
        boolean r2 = true;
    L15:
        if (r7.shouldExecute(r2, r1 & 1) == true) goto L17;
        r7.skipToGroupEnd();
    L28:
        ScopeUpdateScope r8 = r7.endRestartGroup();
        if (r8 == null) goto L32;
        r8.updateScope(new BasicSecureTextFieldKt$$ExternalSyntheticLambda1(r4, r6));
        return;
    L32:
        return;
    L17:
        if (ComposerKt.isTraceInProgress() == false) goto L19;
        ComposerKt.traceEventStart(1141174275, r1, -1, "androidx.compose.foundation.text.DisableCutCopy (BasicSecureTextField.kt:311)");
    L19:
        CompositionLocal r0 = CompositionLocalsKt.getLocalTextToolbar();
        ComposerKt.sourceInformationMarkerStart(r7, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r3 = r7.consume(r0);
        ComposerKt.sourceInformationMarkerEnd(r7);
        final TextToolbar r9 = (TextToolbar) r3;
        ComposerKt.sourceInformationMarkerStart(r7, 1451823856, "CC(remember):BasicSecureTextField.kt#9igjgp");
        boolean r10 = r7.changed(r9);
        Object r11 = r7.rememberedValue();
        if (r10 == false) goto L22;
    L23:
        r11 = new BasicSecureTextFieldKt$DisableCutCopy$copyDisabledToolbar$1$1(r9);
        r7.updateRememberedValue(r11);
    L24:
        ComposerKt.sourceInformationMarkerEnd(r7);
        CompositionLocalKt.CompositionLocalProvider(CompositionLocalsKt.getLocalTextToolbar().provides((BasicSecureTextFieldKt$DisableCutCopy$copyDisabledToolbar$1$1) r11), r4, r7, ((r1 << 3) & 112) | ProvidedValue.$stable);
        if (ComposerKt.isTraceInProgress() == false) goto L28;
        ComposerKt.traceEventEnd();
        goto L28
    L22:
        if (r11 != Composer.Companion.getEmpty()) goto L24;
    L13:
        r2 = false;
        goto L15
    L5:
        if (r7.changedInstance(r4) == false) goto L7;
        int r12 = 4;
    L8:
        r1 = r12 | r6;
        goto L11
    L7:
        r12 = 2;
        goto L8
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Please use the overload that takes in readOnly parameter.")
    /* JADX INFO: renamed from: BasicSecureTextField-Jb9bMDk, reason: not valid java name */
    public static final /* synthetic */ void m1462BasicSecureTextFieldJb9bMDk(final TextFieldState r37, Modifier r38, boolean r39, InputTransformation r40, TextStyle r41, KeyboardOptions r42, KeyboardActionHandler r43, Function2 r44, MutableInteractionSource r45, Brush r46, TextFieldDecorator r47, int r48, char r49, Composer r50, final int r51, final int r52, final int r53) {
        Composer r3 = r50.startRestartGroup(1399310985);
        ComposerKt.sourceInformation(r3, "C(BasicSecureTextField)N(state,modifier,enabled,inputTransformation,textStyle,keyboardOptions,onKeyboardAction,onTextLayout,interactionSource,cursorBrush,decorator,textObfuscationMode:c#foundation.text.input.TextObfuscationMode,textObfuscationCharacter)364@17059L564:BasicSecureTextField.kt#423gt5");
        if ((r53 & 1) == 0) goto L6;
        int r7 = r51 | 6;
        TextFieldState r4 = r37;
    L13:
        int r8 = r53 & 2;
        if (r8 == 0) goto L17;
        r7 = r7 | 48;
    L23:
        Modifier r11 = r38;
    L24:
        int r12 = r53 & 4;
        int r16 = 128;
        if (r12 == 0) goto L28;
        r7 = r7 | 384;
    L34:
        boolean r5 = r39;
    L35:
        int r17 = r53 & 8;
        if (r17 == 0) goto L39;
        r7 = r7 | 3072;
    L45:
        InputTransformation r6 = r40;
    L46:
        int r19 = r53 & 16;
        if (r19 == 0) goto L50;
        r7 = r7 | 24576;
    L56:
        TextStyle r9 = r41;
    L57:
        int r21 = r53 & 32;
        if (r21 == 0) goto L60;
        r7 = r7 | 196608;
        KeyboardOptions r10 = r42;
    L67:
        int r23 = r53 & 64;
        if (r23 == 0) goto L70;
        r7 = r7 | 1572864;
        KeyboardActionHandler r13 = r43;
    L77:
        int r2 = r53 & 128;
        if (r2 == 0) goto L81;
        r7 = r7 | 12582912;
    L88:
        int r14 = r53 & 256;
        if (r14 == 0) goto L92;
        r7 = r7 | 100663296;
    L99:
        int r15 = r53 & 512;
        if (r15 == 0) goto L103;
        r7 = r7 | 805306368;
    L110:
        int r18 = r53 & 1024;
        if (r18 == 0) goto L114;
        int r110 = r52 | 6;
    L124:
        int r0 = r53 & 2048;
        if (r0 == 0) goto L128;
        r110 = r110 | 48;
    L135:
        int r1 = r110;
        int r20 = r53 & 4096;
        if (r20 == 0) goto L139;
        int r22 = r1 | 384;
    L146:
        if ((r7 & 306783379) == 306783378) goto L148;
    L151:
        boolean r24 = true;
    L153:
        if (r3.shouldExecute(r24, r7 & 1) == false) goto L200;
        if (r8 == 0) goto L156;
        Modifier r111 = (Modifier) Modifier.Companion;
        int r25 = r17;
    L158:
        if (r12 == 0) goto L160;
        boolean r112 = true;
    L162:
        if (r25 == 0) goto L164;
        InputTransformation r26 = null;
    L165:
        if (r19 == 0) goto L167;
        TextStyle r27 = TextStyle.Companion.getDefault();
        int r28 = r21;
    L168:
        if (r28 == 0) goto L170;
        KeyboardOptions r29 = KeyboardOptions.Companion.getSecureTextField$foundation_release();
    L171:
        if (r23 == 0) goto L173;
        KeyboardActionHandler r210 = null;
    L174:
        if (r2 == 0) goto L176;
        Function2 r211 = null;
    L177:
        if (r14 == 0) goto L179;
        MutableInteractionSource r212 = null;
    L181:
        if (r15 == 0) goto L183;
        Brush r213 = (Brush) new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
    L184:
        if (r18 == 0) goto L186;
        TextFieldDecorator r214 = null;
    L187:
        if (r0 == 0) goto L189;
        int r215 = TextObfuscationMode.Companion.m1745getRevealLastTypedvTwcZD0();
    L190:
        if (r20 == 0) goto L192;
        char r216 = 8226;
    L194:
        if (ComposerKt.isTraceInProgress() == false) goto L196;
        ComposerKt.traceEventStart(1399310985, r7, r22, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:363)");
    L196:
        int r30 = r7 << 3;
        int r31 = r22 << 3;
        Composer r32 = r3;
        TextFieldState r113 = r4;
        m1464BasicSecureTextFieldltb6GB4(r113, r111, r112, false, r26, r27, r29, r210, r211, r212, r213, r214, r215, r216, null, r32, (((((((((r7 & 14) | 3072) | (r7 & 112)) | (r7 & 896)) | (57344 & r30)) | (458752 & r30)) | (3670016 & r30)) | (29360128 & r30)) | (234881024 & r30)) | (r30 & 1879048192), ((((r7 >> 27) & 14) | (r31 & 112)) | (r31 & 896)) | (r31 & 7168), 16384);
        if (ComposerKt.isTraceInProgress() == false) goto L199;
        ComposerKt.traceEventEnd();
    L199:
        final Modifier r33 = r111;
        final boolean r34 = r112;
        final InputTransformation r35 = r26;
        final TextStyle r36 = r27;
        final KeyboardOptions r54 = r29;
        final KeyboardActionHandler r55 = r210;
        final Function2 r56 = r211;
        final MutableInteractionSource r57 = r212;
        final Brush r114 = r213;
        final TextFieldDecorator r115 = r214;
        final int r116 = r215;
        final char r117 = r216;
    L201:
        ScopeUpdateScope r58 = r32.endRestartGroup();
        if (r58 == null) goto L205;
        r58.updateScope(new BasicSecureTextFieldKt$$ExternalSyntheticLambda2(r37, r33, r34, r35, r36, r54, r55, r56, r57, r114, r115, r116, r117, r51, r52, r53));
        return;
    L205:
        return;
    L192:
        r216 = r49;
        goto L194
    L189:
        r215 = r48;
        goto L190
    L186:
        r214 = r47;
        goto L187
    L183:
        r213 = r46;
        goto L184
    L179:
        r212 = r45;
        goto L181
    L176:
        r211 = r44;
        goto L177
    L173:
        r210 = r13;
        goto L174
    L170:
        r29 = r10;
        goto L171
    L167:
        r28 = r21;
        r27 = r9;
        goto L168
    L164:
        r26 = r6;
        goto L165
    L160:
        r112 = r5;
        goto L162
    L156:
        r25 = r17;
        r111 = r11;
        goto L158
    L200:
        r32 = r3;
        r32.skipToGroupEnd();
        r56 = r44;
        r116 = r48;
        r34 = r5;
        r35 = r6;
        r36 = r9;
        r54 = r10;
        r33 = r11;
        r55 = r13;
        r57 = r45;
        r114 = r46;
        r115 = r47;
        r117 = r49;
        goto L201
    L148:
        if ((r22 & 147) != 146) goto L151;
        r24 = false;
        goto L153
    L139:
        if ((r52 & 384) == 0) goto L141;
        r22 = r1;
        goto L146
    L141:
        if (r3.changed(r49) == false) goto L143;
        r16 = 256;
    L143:
        r22 = r1 | r16;
        goto L146
    L128:
        if ((r52 & 48) != 0) goto L135;
        if (r3.changed(r48) == false) goto L132;
        int r217 = 32;
    L133:
        r110 = r110 | r217;
        goto L135
    L132:
        r217 = 16;
        goto L133
    L114:
        if ((r52 & 6) == 0) goto L116;
        r110 = r52;
        goto L124
    L116:
        if ((r52 & 8) != 0) goto L118;
        boolean r218 = r3.changed(r47);
    L119:
        if (r218 == false) goto L121;
        int r118 = 4;
    L122:
        r110 = r52 | r118;
        goto L124
    L121:
        r118 = 2;
        goto L122
    L118:
        r218 = r3.changedInstance(r47);
        goto L119
    L103:
        if ((r51 & 805306368) != 0) goto L110;
        if (r3.changed(r46) == false) goto L107;
        int r219 = 536870912;
    L108:
        r7 = r7 | r219;
        goto L110
    L107:
        r219 = 268435456;
        goto L108
    L92:
        if ((r51 & 100663296) != 0) goto L99;
        if (r3.changed(r45) == false) goto L96;
        int r220 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L97:
        r7 = r7 | r220;
        goto L99
    L96:
        r220 = 33554432;
        goto L97
    L81:
        if ((r51 & 12582912) != 0) goto L88;
        if (r3.changedInstance(r44) == false) goto L85;
        int r221 = 8388608;
    L86:
        r7 = r7 | r221;
        goto L88
    L85:
        r221 = 4194304;
        goto L86
    L70:
        r13 = r43;
        if ((r51 & 1572864) != 0) goto L77;
        if (r3.changed(r13) == false) goto L75;
        int r222 = 1048576;
    L76:
        r7 = r7 | r222;
        goto L77
    L75:
        r222 = 524288;
        goto L76
    L60:
        r10 = r42;
        if ((r51 & 196608) != 0) goto L67;
        if (r3.changed(r10) == false) goto L65;
        int r223 = 131072;
    L66:
        r7 = r7 | r223;
        goto L67
    L65:
        r223 = 65536;
        goto L66
    L50:
        if ((r51 & 24576) != 0) goto L56;
        r9 = r41;
        if (r3.changed(r9) == false) goto L54;
        int r224 = 16384;
    L55:
        r7 = r7 | r224;
        goto L57
    L54:
        r224 = 8192;
        goto L55
    L39:
        if ((r51 & 3072) != 0) goto L45;
        r6 = r40;
        if (r3.changed(r6) == false) goto L43;
        int r119 = 2048;
    L44:
        r7 = r7 | r119;
        goto L46
    L43:
        r119 = 1024;
        goto L44
    L28:
        if ((r51 & 384) != 0) goto L34;
        r5 = r39;
        if (r3.changed(r5) == false) goto L32;
        int r120 = 256;
    L33:
        r7 = r7 | r120;
        goto L35
    L32:
        r120 = 128;
        goto L33
    L17:
        if ((r51 & 48) != 0) goto L23;
        r11 = r38;
        if (r3.changed(r11) == false) goto L21;
        int r121 = 32;
    L22:
        r7 = r7 | r121;
        goto L24
    L21:
        r121 = 16;
        goto L22
    L6:
        if ((r51 & 6) != 0) goto L12;
        r4 = r37;
        if (r3.changed(r4) == false) goto L10;
        int r59 = 4;
    L11:
        r7 = r59 | r51;
        goto L13
    L10:
        r59 = 2;
        goto L11
    L12:
        r4 = r37;
        r7 = r51;
        goto L13
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Please use the overload that takes in scrollState parameter.")
    /* JADX INFO: renamed from: BasicSecureTextField-egD4TGM, reason: not valid java name */
    public static final /* synthetic */ void m1463BasicSecureTextFieldegD4TGM(final TextFieldState r37, Modifier r38, boolean r39, boolean r40, InputTransformation r41, TextStyle r42, KeyboardOptions r43, KeyboardActionHandler r44, Function2 r45, MutableInteractionSource r46, Brush r47, TextFieldDecorator r48, int r49, char r50, Composer r51, final int r52, final int r53, final int r54) {
        Composer r4 = r51.startRestartGroup(-817513499);
        ComposerKt.sourceInformation(r4, "C(BasicSecureTextField)N(state,modifier,enabled,readOnly,inputTransformation,textStyle,keyboardOptions,onKeyboardAction,onTextLayout,interactionSource,cursorBrush,decorator,textObfuscationMode:c#foundation.text.input.TextObfuscationMode,textObfuscationCharacter)421@19275L21,406@18694L609:BasicSecureTextField.kt#423gt5");
        if ((r54 & 1) == 0) goto L6;
        int r8 = r52 | 6;
        TextFieldState r5 = r37;
    L13:
        int r9 = r54 & 2;
        if (r9 == 0) goto L17;
        r8 = r8 | 48;
    L23:
        Modifier r12 = r38;
    L24:
        int r13 = r54 & 4;
        int r16 = 128;
        if (r13 == 0) goto L28;
        r8 = r8 | 384;
    L34:
        boolean r6 = r39;
    L35:
        int r17 = r54 & 16;
        if (r17 == 0) goto L39;
        r8 = r8 | 24576;
    L45:
        InputTransformation r7 = r41;
    L46:
        int r19 = r54 & 32;
        if (r19 == 0) goto L49;
        r8 = r8 | 196608;
        TextStyle r10 = r42;
    L56:
        int r21 = r54 & 64;
        if (r21 == 0) goto L59;
        r8 = r8 | 1572864;
        KeyboardOptions r11 = r43;
    L66:
        int r14 = r54 & 128;
        if (r14 == 0) goto L70;
        r8 = r8 | 12582912;
    L76:
        int r3 = r54 & 256;
        if (r3 == 0) goto L80;
        r8 = r8 | 100663296;
    L87:
        int r15 = r54 & 512;
        if (r15 == 0) goto L91;
        r8 = r8 | 805306368;
    L98:
        int r18 = r54 & 1024;
        if (r18 == 0) goto L102;
        int r110 = r53 | 6;
    L109:
        int r20 = r54 & 2048;
        if (r20 == 0) goto L113;
        r110 = r110 | 48;
    L122:
        int r0 = r110;
        int r22 = r54 & 4096;
        if (r22 == 0) goto L126;
        int r1 = r0 | 384;
    L132:
        int r23 = r54 & 8192;
        if (r23 == 0) goto L135;
        int r2 = r1 | 3072;
    L145:
        if ((r8 & 306782355) == 306782354) goto L147;
    L150:
        boolean r24 = true;
    L152:
        if (r4.shouldExecute(r24, r8 & 1) == false) goto L203;
        if (r9 == 0) goto L155;
        Modifier r111 = (Modifier) Modifier.Companion;
        int r25 = r17;
    L157:
        if (r13 == 0) goto L159;
        boolean r112 = true;
    L161:
        if ((r54 & 8) == 0) goto L163;
        boolean r26 = false;
    L165:
        if (r25 == 0) goto L167;
        InputTransformation r27 = null;
    L168:
        if (r19 == 0) goto L170;
        TextStyle r28 = TextStyle.Companion.getDefault();
        int r29 = r21;
    L171:
        if (r29 == 0) goto L173;
        KeyboardOptions r210 = KeyboardOptions.Companion.getSecureTextField$foundation_release();
    L174:
        if (r14 == 0) goto L176;
        KeyboardActionHandler r211 = null;
    L177:
        if (r3 == 0) goto L179;
        Function2 r212 = null;
    L181:
        if (r15 == 0) goto L183;
        MutableInteractionSource r213 = null;
    L184:
        if (r18 == 0) goto L186;
        Brush r214 = (Brush) new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
    L187:
        if (r20 == 0) goto L189;
        TextFieldDecorator r215 = null;
    L190:
        if (r22 == 0) goto L192;
        int r216 = TextObfuscationMode.Companion.m1745getRevealLastTypedvTwcZD0();
    L193:
        if (r23 == 0) goto L195;
        char r217 = 8226;
    L197:
        if (ComposerKt.isTraceInProgress() == false) goto L199;
        ComposerKt.traceEventStart(-817513499, r8, r2, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:405)");
    L199:
        Composer r31 = r4;
        m1464BasicSecureTextFieldltb6GB4(r5, r111, r112, false, r27, r28, r210, r211, r212, r213, r214, r215, r216, r217, ScrollKt.rememberScrollState(0, r4, 0, 1), r31, (((((((((r8 & 14) | 3072) | (r8 & 112)) | (r8 & 896)) | (57344 & r8)) | (458752 & r8)) | (3670016 & r8)) | (29360128 & r8)) | (234881024 & r8)) | (1879048192 & r8), r2 & 8190, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L202;
        ComposerKt.traceEventEnd();
    L202:
        final boolean r30 = r26;
        final Modifier r32 = r111;
        final boolean r33 = r112;
        final InputTransformation r34 = r27;
        final TextStyle r35 = r28;
        final KeyboardOptions r36 = r210;
        final KeyboardActionHandler r55 = r211;
        final Function2 r56 = r212;
        final MutableInteractionSource r113 = r213;
        final Brush r114 = r214;
        final TextFieldDecorator r115 = r215;
        final int r116 = r216;
        final char r117 = r217;
    L204:
        ScopeUpdateScope r57 = r31.endRestartGroup();
        if (r57 == null) goto L208;
        r57.updateScope(new BasicSecureTextFieldKt$$ExternalSyntheticLambda0(r37, r32, r33, r30, r34, r35, r36, r55, r56, r113, r114, r115, r116, r117, r52, r53, r54));
        return;
    L208:
        return;
    L195:
        r217 = r50;
        goto L197
    L192:
        r216 = r49;
        goto L193
    L189:
        r215 = r48;
        goto L190
    L186:
        r214 = r47;
        goto L187
    L183:
        r213 = r46;
        goto L184
    L179:
        r212 = r45;
        goto L181
    L176:
        r211 = r44;
        goto L177
    L173:
        r210 = r11;
        goto L174
    L170:
        r29 = r21;
        r28 = r10;
        goto L171
    L167:
        r27 = r7;
        goto L168
    L163:
        r26 = r40;
        goto L165
    L159:
        r112 = r6;
        goto L161
    L155:
        r25 = r17;
        r111 = r12;
        goto L157
    L203:
        r31 = r4;
        r31.skipToGroupEnd();
        r30 = r40;
        r55 = r44;
        r56 = r45;
        r116 = r49;
        r117 = r50;
        r33 = r6;
        r34 = r7;
        r35 = r10;
        r36 = r11;
        r32 = r12;
        r113 = r46;
        r114 = r47;
        r115 = r48;
        goto L204
    L147:
        if ((r2 & 1171) != 1170) goto L150;
        r24 = false;
        goto L152
    L135:
        int r218 = r1;
        if ((r53 & 3072) != 0) goto L143;
        if (r4.changed(r50) == false) goto L140;
        int r219 = 2048;
    L141:
        r218 = r218 | r219;
        goto L143
    L140:
        r219 = 1024;
    L143:
        r2 = r218;
        goto L145
    L126:
        if ((r53 & 384) == 0) goto L128;
        r1 = r0;
        goto L132
    L128:
        if (r4.changed(r49) == false) goto L130;
        r16 = 256;
    L130:
        r1 = r0 | r16;
        goto L132
    L113:
        if ((r53 & 48) != 0) goto L122;
        if ((r53 & 64) != 0) goto L117;
        boolean r220 = r4.changed(r48);
    L118:
        if (r220 == false) goto L120;
        int r221 = 32;
    L121:
        r110 = r110 | r221;
        goto L122
    L120:
        r221 = 16;
        goto L121
    L117:
        r220 = r4.changedInstance(r48);
        goto L118
    L102:
        if ((r53 & 6) == 0) goto L104;
        r110 = r53;
        goto L109
    L104:
        if (r4.changed(r47) == false) goto L106;
        int r118 = 4;
    L107:
        r110 = r53 | r118;
        goto L109
    L106:
        r118 = 2;
        goto L107
    L91:
        if ((r52 & 805306368) != 0) goto L98;
        if (r4.changed(r46) == false) goto L95;
        int r222 = 536870912;
    L96:
        r8 = r8 | r222;
        goto L98
    L95:
        r222 = 268435456;
        goto L96
    L80:
        if ((r52 & 100663296) != 0) goto L87;
        if (r4.changedInstance(r45) == false) goto L84;
        int r223 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L85:
        r8 = r8 | r223;
        goto L87
    L84:
        r223 = 33554432;
        goto L85
    L70:
        if ((r52 & 12582912) != 0) goto L76;
        if (r4.changed(r44) == false) goto L74;
        int r224 = 8388608;
    L75:
        r8 = r8 | r224;
        goto L76
    L74:
        r224 = 4194304;
        goto L75
    L59:
        r11 = r43;
        if ((r52 & 1572864) != 0) goto L66;
        if (r4.changed(r11) == false) goto L64;
        int r225 = 1048576;
    L65:
        r8 = r8 | r225;
        goto L66
    L64:
        r225 = 524288;
        goto L65
    L49:
        r10 = r42;
        if ((r52 & 196608) != 0) goto L56;
        if (r4.changed(r10) == false) goto L54;
        int r226 = 131072;
    L55:
        r8 = r8 | r226;
        goto L56
    L54:
        r226 = 65536;
        goto L55
    L39:
        if ((r52 & 24576) != 0) goto L45;
        r7 = r41;
        if (r4.changed(r7) == false) goto L43;
        int r119 = 16384;
    L44:
        r8 = r8 | r119;
        goto L46
    L43:
        r119 = 8192;
        goto L44
    L28:
        if ((r52 & 384) != 0) goto L34;
        r6 = r39;
        if (r4.changed(r6) == false) goto L32;
        int r120 = 256;
    L33:
        r8 = r8 | r120;
        goto L35
    L32:
        r120 = 128;
        goto L33
    L17:
        if ((r52 & 48) != 0) goto L23;
        r12 = r38;
        if (r4.changed(r12) == false) goto L21;
        int r121 = 32;
    L22:
        r8 = r8 | r121;
        goto L24
    L21:
        r121 = 16;
        goto L22
    L6:
        if ((r52 & 6) != 0) goto L12;
        r5 = r37;
        if (r4.changed(r5) == false) goto L10;
        int r58 = 4;
    L11:
        r8 = r58 | r52;
        goto L13
    L10:
        r58 = 2;
        goto L11
    L12:
        r5 = r37;
        r8 = r52;
        goto L13
    }
}
