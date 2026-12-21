package androidx.compose.foundation.text;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.text.input.TextFieldDecorator;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import apptentive.com.android.encryption.AESEncryption23;
import apptentive.com.android.encryption.KeyResolver23;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BasicTextField.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u001aæ\u0001\u0010!\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2)\b\u0002\u0010 \u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00030\u001c¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b!\u0010\"\"\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%\"\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u00060²\u0006\f\u0010*\u001a\u00020)8\nX\u008a\u0084\u0002²\u0006\f\u0010+\u001a\u00020)8\nX\u008a\u0084\u0002²\u0006\f\u0010,\u001a\u00020)8\nX\u008a\u0084\u0002²\u0006\u000e\u0010-\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010/\u001a\u00020.8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/text/input/TextFieldValue;", "value", "Lkotlin/Function1;", "", "onValueChange", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "readOnly", "Landroidx/compose/ui/text/TextStyle;", "textStyle", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardActions;", "keyboardActions", "singleLine", "", "maxLines", "minLines", "Landroidx/compose/ui/text/input/VisualTransformation;", "visualTransformation", "Landroidx/compose/ui/text/TextLayoutResult;", "onTextLayout", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Landroidx/compose/ui/graphics/Brush;", "cursorBrush", "Lkotlin/Function0;", "Lkotlin/ParameterName;", "name", "innerTextField", "decorationBox", "BasicTextField", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/foundation/text/input/TextFieldDecorator;", "DefaultTextFieldDecorator", "Landroidx/compose/foundation/text/input/TextFieldDecorator;", "Landroidx/compose/ui/unit/DpSize;", "MinTouchTargetSizeForHandles", "J", "", "cursorHandleState", "startHandleState", "endHandleState", "textFieldValueState", "", "lastTextValue", "foundation_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,971:1\n75#2:972\n75#2:973\n75#2:974\n75#2:1020\n75#2:1021\n75#2:1022\n1247#3,6:975\n1247#3,6:981\n1247#3,3:987\n1250#3,3:991\n1247#3,6:994\n1247#3,6:1000\n1247#3,3:1013\n1250#3,3:1017\n1247#3,6:1023\n1247#3,6:1029\n1247#3,6:1035\n1247#3,6:1041\n1247#3,6:1088\n1247#3,6:1094\n1247#3,6:1100\n1247#3,6:1106\n1247#3,6:1112\n1247#3,6:1118\n1247#3,6:1124\n1247#3,6:1130\n1247#3,6:1136\n1247#3,6:1142\n1247#3,6:1148\n1247#3,6:1154\n1247#3,6:1160\n1247#3,6:1166\n1247#3,6:1172\n1247#3,6:1178\n1#4:990\n557#5:1006\n554#5,6:1007\n555#6:1016\n70#7:1047\n67#7,9:1048\n77#7:1087\n79#8,6:1057\n86#8,3:1072\n89#8,2:1081\n93#8:1086\n347#9,9:1063\n356#9,3:1083\n4206#10,6:1075\n85#11:1184\n85#11:1185\n85#11:1186\n85#11:1187\n113#11,2:1188\n85#11:1190\n113#11,2:1191\n113#12:1193\n*S KotlinDebug\n*F\n+ 1 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt\n*L\n246#1:972\n247#1:973\n248#1:974\n300#1:1020\n301#1:1021\n302#1:1022\n252#1:975,6\n257#1:981,6\n262#1:987,3\n262#1:991,3\n280#1:994,6\n288#1:1000,6\n299#1:1013,3\n299#1:1017,3\n305#1:1023,6\n349#1:1029,6\n365#1:1035,6\n390#1:1041,6\n505#1:1088,6\n510#1:1094,6\n514#1:1100,6\n526#1:1106,6\n536#1:1112,6\n545#1:1118,6\n555#1:1124,6\n565#1:1130,6\n574#1:1136,6\n713#1:1142,6\n719#1:1148,6\n730#1:1154,6\n734#1:1160,6\n870#1:1166,6\n907#1:1172,6\n947#1:1178,6\n299#1:1006\n299#1:1007,6\n299#1:1016\n430#1:1047\n430#1:1048,9\n430#1:1087\n430#1:1057,6\n430#1:1072,3\n430#1:1081,2\n430#1:1086\n430#1:1063,9\n430#1:1083,3\n430#1:1075,6\n505#1:1184\n526#1:1185\n555#1:1186\n713#1:1187\n713#1:1188,2\n730#1:1190\n730#1:1191,2\n594#1:1193\n*E\n"})
public final class BasicTextFieldKt {
    private static final TextFieldDecorator DefaultTextFieldDecorator = new TextFieldDecorator() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$DefaultTextFieldDecorator$1
    };
    private static final long MinTouchTargetSizeForHandles;

    static {
        float f = 40;
        MinTouchTargetSizeForHandles = DpKt.m2761DpSizeYgX7TsA(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(f));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0123  */
    /* JADX WARN: Code duplicated, block: B:103:0x012e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x0135  */
    /* JADX WARN: Code duplicated, block: B:109:0x013b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0144  */
    /* JADX WARN: Code duplicated, block: B:112:0x0148  */
    /* JADX WARN: Code duplicated, block: B:114:0x0152  */
    /* JADX WARN: Code duplicated, block: B:115:0x0155  */
    /* JADX WARN: Code duplicated, block: B:117:0x015a  */
    /* JADX WARN: Code duplicated, block: B:120:0x0164  */
    /* JADX WARN: Code duplicated, block: B:122:0x016b  */
    /* JADX WARN: Code duplicated, block: B:124:0x016f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0179  */
    /* JADX WARN: Code duplicated, block: B:127:0x017c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0181  */
    /* JADX WARN: Code duplicated, block: B:132:0x018c  */
    /* JADX WARN: Code duplicated, block: B:133:0x018f  */
    /* JADX WARN: Code duplicated, block: B:135:0x0195  */
    /* JADX WARN: Code duplicated, block: B:137:0x019d  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:146:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:150:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:155:0x01da  */
    /* JADX WARN: Code duplicated, block: B:157:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:159:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:163:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:167:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:169:0x0204  */
    /* JADX WARN: Code duplicated, block: B:173:0x0219  */
    /* JADX WARN: Code duplicated, block: B:177:0x0226  */
    /* JADX WARN: Code duplicated, block: B:180:0x0230  */
    /* JADX WARN: Code duplicated, block: B:182:0x0237  */
    /* JADX WARN: Code duplicated, block: B:189:0x0261 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:190:0x0263  */
    /* JADX WARN: Code duplicated, block: B:192:0x0268  */
    /* JADX WARN: Code duplicated, block: B:194:0x026c  */
    /* JADX WARN: Code duplicated, block: B:196:0x0270  */
    /* JADX WARN: Code duplicated, block: B:198:0x0279  */
    /* JADX WARN: Code duplicated, block: B:200:0x0282  */
    /* JADX WARN: Code duplicated, block: B:201:0x0289  */
    /* JADX WARN: Code duplicated, block: B:203:0x028c  */
    /* JADX WARN: Code duplicated, block: B:204:0x028f  */
    /* JADX WARN: Code duplicated, block: B:207:0x0295 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:208:0x0297  */
    /* JADX WARN: Code duplicated, block: B:209:0x029a  */
    /* JADX WARN: Code duplicated, block: B:211:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:213:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:214:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:216:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:217:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:219:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:220:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:222:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:223:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:226:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:227:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:229:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:231:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:234:0x0316  */
    /* JADX WARN: Code duplicated, block: B:235:0x0321  */
    /* JADX WARN: Code duplicated, block: B:238:0x032e  */
    /* JADX WARN: Code duplicated, block: B:239:0x0331  */
    /* JADX WARN: Code duplicated, block: B:242:0x0339  */
    /* JADX WARN: Code duplicated, block: B:243:0x033c  */
    /* JADX WARN: Code duplicated, block: B:246:0x0347  */
    /* JADX WARN: Code duplicated, block: B:247:0x034a  */
    /* JADX WARN: Code duplicated, block: B:250:0x0354  */
    /* JADX WARN: Code duplicated, block: B:253:0x035e  */
    /* JADX WARN: Code duplicated, block: B:255:0x0366  */
    /* JADX WARN: Code duplicated, block: B:258:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:260:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:263:0x0401  */
    /* JADX WARN: Code duplicated, block: B:265:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:49:0x008a  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:88:0x0101  */
    /* JADX WARN: Code duplicated, block: B:89:0x0106  */
    /* JADX WARN: Code duplicated, block: B:91:0x010c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0112  */
    /* JADX WARN: Code duplicated, block: B:94:0x0115  */
    /* JADX WARN: Code duplicated, block: B:98:0x011f  */
    public static final void BasicTextField(final TextFieldValue textFieldValue, final Function1<? super TextFieldValue, Unit> function1, Modifier modifier, boolean z, boolean z2, TextStyle textStyle, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z3, int i, int i2, VisualTransformation visualTransformation, Function1<? super TextLayoutResult, Unit> function2, MutableInteractionSource mutableInteractionSource, Brush brush, Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        int i7;
        boolean z4;
        int i8;
        int i9;
        boolean z5;
        int i10;
        int i11;
        TextStyle textStyle2;
        int i12;
        int i13;
        KeyboardOptions keyboardOptions2;
        int i14;
        int i15;
        KeyboardActions keyboardActions2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        boolean z6;
        Composer composer2;
        final int i35;
        final VisualTransformation visualTransformation2;
        final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function4;
        final boolean z7;
        final KeyboardActions keyboardActions3;
        final boolean z8;
        final TextStyle textStyle3;
        final KeyboardOptions keyboardOptions3;
        final Modifier modifier3;
        final boolean z9;
        final int i36;
        final Function1<? super TextLayoutResult, Unit> function5;
        final MutableInteractionSource mutableInteractionSource2;
        final Brush brush2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        KeyboardActions keyboardActions4;
        boolean z10;
        int i37;
        int i38;
        VisualTransformation none;
        Function1<? super TextLayoutResult, Unit> function6;
        MutableInteractionSource mutableInteractionSource3;
        KeyboardActions keyboardActions5;
        Brush solidColor;
        boolean z11;
        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3M465getLambda2$foundation_release;
        boolean z12;
        int i39;
        int i40;
        boolean z13;
        boolean z14;
        Object objRememberedValue;
        Composer composerStartRestartGroup = composer.startRestartGroup(1804514146);
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = (composerStartRestartGroup.changed(textFieldValue) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else if ((i3 & 48) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        int i41 = i5 & 4;
        if (i41 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i6 |= composerStartRestartGroup.changed(modifier2) ? KeyResolver23.KEY_LENGTH : 128;
            }
            i7 = i5 & 8;
            if (i7 != 0) {
                if ((i3 & 3072) == 0) {
                    z4 = z;
                    if (composerStartRestartGroup.changed(z4)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 16;
                if (i9 != 0) {
                    if ((i3 & 24576) == 0) {
                        z5 = z2;
                        if (composerStartRestartGroup.changed(z5)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i6 |= i10;
                    }
                    i11 = i5 & 32;
                    if (i11 != 0) {
                        i6 |= 196608;
                        textStyle2 = textStyle;
                    } else {
                        textStyle2 = textStyle;
                        if ((i3 & 196608) == 0) {
                            if (composerStartRestartGroup.changed(textStyle2)) {
                                i12 = 131072;
                            } else {
                                i12 = 65536;
                            }
                            i6 |= i12;
                        }
                    }
                    i13 = i5 & 64;
                    if (i13 != 0) {
                        i6 |= 1572864;
                        keyboardOptions2 = keyboardOptions;
                    } else {
                        keyboardOptions2 = keyboardOptions;
                        if ((i3 & 1572864) == 0) {
                            if (composerStartRestartGroup.changed(keyboardOptions2)) {
                                i14 = 1048576;
                            } else {
                                i14 = 524288;
                            }
                            i6 |= i14;
                        }
                    }
                    i15 = i5 & 128;
                    if (i15 != 0) {
                        i6 |= 12582912;
                        keyboardActions2 = keyboardActions;
                    } else {
                        keyboardActions2 = keyboardActions;
                        if ((i3 & 12582912) == 0) {
                            if (composerStartRestartGroup.changed(keyboardActions2)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i6 |= i16;
                        }
                    }
                    i17 = i5 & KeyResolver23.KEY_LENGTH;
                    if (i17 != 0) {
                        i6 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(z3)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i6 |= i18;
                    }
                    if ((i3 & 805306368) != 0) {
                        i6 |= ((i5 & AESEncryption23.CIPHER_CHUNK) == 0 || !composerStartRestartGroup.changed(i)) ? 268435456 : 536870912;
                    }
                    i19 = i5 & 1024;
                    if (i19 != 0) {
                        i20 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerStartRestartGroup.changed(i2)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i4 | i21;
                    } else {
                        i20 = i4;
                    }
                    i22 = i5 & 2048;
                    if (i22 != 0) {
                        i20 |= 48;
                    } else if ((i4 & 48) != 0) {
                        if (composerStartRestartGroup.changed(visualTransformation)) {
                            i23 = 32;
                        } else {
                            i23 = 16;
                        }
                        i20 |= i23;
                    }
                    i24 = i20;
                    i25 = i5 & 4096;
                    if (i25 != 0) {
                        i26 = i24 | 384;
                    } else if ((i4 & 384) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i27 = KeyResolver23.KEY_LENGTH;
                        } else {
                            i27 = 128;
                        }
                        i26 = i24 | i27;
                    } else {
                        i26 = i24;
                    }
                    i28 = i5 & 8192;
                    if (i28 != 0) {
                        i30 = i26 | 3072;
                    } else {
                        i29 = i26;
                        if ((i4 & 3072) == 0) {
                            i30 = i29 | (composerStartRestartGroup.changed(mutableInteractionSource) ? 2048 : 1024);
                        } else {
                            i30 = i29;
                        }
                    }
                    i31 = i5 & 16384;
                    if (i31 != 0) {
                        i32 = i30;
                        if ((i4 & 24576) == 0) {
                            i32 |= composerStartRestartGroup.changed(brush) ? 16384 : 8192;
                        }
                        i33 = i5 & 32768;
                        if (i33 != 0) {
                            i32 |= 196608;
                        } else if ((i4 & 196608) == 0) {
                            i32 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
                        }
                        i34 = i32;
                        if ((i6 & 306783379) == 306783378 || (74899 & i34) != 74898) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z6, i6 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            if ((i3 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if (i41 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i7 != 0) {
                                    z4 = true;
                                }
                                if (i9 != 0) {
                                    z5 = false;
                                }
                                if (i11 != 0) {
                                    textStyle2 = TextStyle.INSTANCE.getDefault();
                                }
                                if (i13 != 0) {
                                    keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                                }
                                if (i15 != 0) {
                                    keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                                } else {
                                    keyboardActions4 = keyboardActions2;
                                }
                                if (i17 != 0) {
                                    z10 = false;
                                } else {
                                    z10 = z3;
                                }
                                if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                                    if (z10) {
                                        i37 = 1;
                                    } else {
                                        i37 = Integer.MAX_VALUE;
                                    }
                                    i6 &= -1879048193;
                                } else {
                                    i37 = i;
                                }
                                if (i19 != 0) {
                                    i38 = 1;
                                } else {
                                    i38 = i2;
                                }
                                if (i22 != 0) {
                                    none = VisualTransformation.INSTANCE.getNone();
                                } else {
                                    none = visualTransformation;
                                }
                                if (i25 != 0) {
                                    function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                        public final void invoke(TextLayoutResult textLayoutResult) {
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((TextLayoutResult) obj);
                                            return Unit.INSTANCE;
                                        }
                                    };
                                } else {
                                    function6 = function2;
                                }
                                if (i28 != 0) {
                                    mutableInteractionSource3 = null;
                                } else {
                                    mutableInteractionSource3 = mutableInteractionSource;
                                }
                                keyboardActions5 = keyboardActions4;
                                if (i31 != 0) {
                                    solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                                } else {
                                    solidColor = brush;
                                }
                                if (i33 != 0) {
                                    z11 = z4;
                                    function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                                } else {
                                    z11 = z4;
                                    function3M465getLambda2$foundation_release = function3;
                                }
                                z12 = z5;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                                    i6 &= -1879048193;
                                }
                                z10 = z3;
                                i37 = i;
                                i38 = i2;
                                function6 = function2;
                                mutableInteractionSource3 = mutableInteractionSource;
                                i6 = i6;
                                keyboardActions5 = keyboardActions2;
                                textStyle2 = textStyle2;
                                keyboardOptions2 = keyboardOptions2;
                                none = visualTransformation;
                                function3M465getLambda2$foundation_release = function3;
                                z11 = z4;
                                z12 = z5;
                                solidColor = brush;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1804514146, i6, i34, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:866)");
                            }
                            ImeOptions imeOptions$foundation_release = keyboardOptions2.toImeOptions$foundation_release(z10);
                            KeyboardOptions keyboardOptions4 = keyboardOptions2;
                            VisualTransformation visualTransformation3 = none;
                            Brush brush3 = solidColor;
                            boolean z15 = !z10;
                            if (z10) {
                                i39 = 1;
                            } else {
                                i39 = i38;
                            }
                            Modifier modifier4 = modifier2;
                            Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function7 = function3M465getLambda2$foundation_release;
                            if (z10) {
                                i40 = 1;
                            } else {
                                i40 = i37;
                            }
                            if ((i6 & 14) == 4) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            z14 = z13 | ((i6 & 112) == 32);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z14 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((TextFieldValue) obj);
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(TextFieldValue textFieldValue2) {
                                        if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                            return;
                                        }
                                        function1.invoke(textFieldValue2);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            int i42 = i34 << 9;
                            boolean z16 = z10;
                            Function1<? super TextLayoutResult, Unit> function8 = function6;
                            MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource3;
                            composer2 = composerStartRestartGroup;
                            TextStyle textStyle4 = textStyle2;
                            CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) objRememberedValue, modifier4, textStyle4, visualTransformation3, function8, mutableInteractionSource4, brush3, z15, i40, i39, imeOptions$foundation_release, keyboardActions5, z11, z12, function7, null, composer2, ((i6 >> 6) & 7168) | (i6 & 910) | (i42 & 57344) | (i42 & 458752) | (i42 & 3670016) | (i42 & 29360128), (i6 & 7168) | ((i6 >> 15) & 896) | (57344 & i6) | (i34 & 458752), 65536);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            keyboardActions3 = keyboardActions5;
                            function4 = function7;
                            i35 = i37;
                            i36 = i38;
                            z9 = z16;
                            visualTransformation2 = visualTransformation3;
                            brush2 = brush3;
                            z7 = z11;
                            keyboardOptions3 = keyboardOptions4;
                            function5 = function8;
                            z8 = z12;
                            mutableInteractionSource2 = mutableInteractionSource4;
                            textStyle3 = textStyle4;
                            modifier3 = modifier4;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            i35 = i;
                            visualTransformation2 = visualTransformation;
                            function4 = function3;
                            z7 = z4;
                            keyboardActions3 = keyboardActions2;
                            z8 = z5;
                            textStyle3 = textStyle2;
                            keyboardOptions3 = keyboardOptions2;
                            modifier3 = modifier2;
                            z9 = z3;
                            i36 = i2;
                            function5 = function2;
                            mutableInteractionSource2 = mutableInteractionSource;
                            brush2 = brush;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.12
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i43) {
                                    BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifier3, z7, z8, textStyle3, keyboardOptions3, keyboardActions3, z9, i35, i36, visualTransformation2, function5, mutableInteractionSource2, brush2, function4, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                                }
                            });
                        }
                    }
                    i32 = i30 | 24576;
                    i33 = i5 & 32768;
                    if (i33 != 0) {
                        i32 |= 196608;
                    } else if ((i4 & 196608) == 0) {
                        i32 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
                    }
                    i34 = i32;
                    if ((i6 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i6 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i3 & 1) != 0) {
                            if (i41 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i7 != 0) {
                                z4 = true;
                            }
                            if (i9 != 0) {
                                z5 = false;
                            }
                            if (i11 != 0) {
                                textStyle2 = TextStyle.INSTANCE.getDefault();
                            }
                            if (i13 != 0) {
                                keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                            }
                            if (i15 != 0) {
                                keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                            } else {
                                keyboardActions4 = keyboardActions2;
                            }
                            if (i17 != 0) {
                                z10 = false;
                            } else {
                                z10 = z3;
                            }
                            if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                                if (z10) {
                                    i37 = 1;
                                } else {
                                    i37 = Integer.MAX_VALUE;
                                }
                                i6 &= -1879048193;
                            } else {
                                i37 = i;
                            }
                            if (i19 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i22 != 0) {
                                none = VisualTransformation.INSTANCE.getNone();
                            } else {
                                none = visualTransformation;
                            }
                            if (i25 != 0) {
                                function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                    public final void invoke(TextLayoutResult textLayoutResult) {
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((TextLayoutResult) obj);
                                        return Unit.INSTANCE;
                                    }
                                };
                            } else {
                                function6 = function2;
                            }
                            if (i28 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                            keyboardActions5 = keyboardActions4;
                            if (i31 != 0) {
                                solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                            } else {
                                solidColor = brush;
                            }
                            if (i33 != 0) {
                                z11 = z4;
                                function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                            } else {
                                z11 = z4;
                                function3M465getLambda2$foundation_release = function3;
                            }
                            z12 = z5;
                        } else {
                            if (i41 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i7 != 0) {
                                z4 = true;
                            }
                            if (i9 != 0) {
                                z5 = false;
                            }
                            if (i11 != 0) {
                                textStyle2 = TextStyle.INSTANCE.getDefault();
                            }
                            if (i13 != 0) {
                                keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                            }
                            if (i15 != 0) {
                                keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                            } else {
                                keyboardActions4 = keyboardActions2;
                            }
                            if (i17 != 0) {
                                z10 = false;
                            } else {
                                z10 = z3;
                            }
                            if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                                if (z10) {
                                    i37 = 1;
                                } else {
                                    i37 = Integer.MAX_VALUE;
                                }
                                i6 &= -1879048193;
                            } else {
                                i37 = i;
                            }
                            if (i19 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i22 != 0) {
                                none = VisualTransformation.INSTANCE.getNone();
                            } else {
                                none = visualTransformation;
                            }
                            if (i25 != 0) {
                                function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                    public final void invoke(TextLayoutResult textLayoutResult) {
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((TextLayoutResult) obj);
                                        return Unit.INSTANCE;
                                    }
                                };
                            } else {
                                function6 = function2;
                            }
                            if (i28 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                            keyboardActions5 = keyboardActions4;
                            if (i31 != 0) {
                                solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                            } else {
                                solidColor = brush;
                            }
                            if (i33 != 0) {
                                z11 = z4;
                                function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                            } else {
                                z11 = z4;
                                function3M465getLambda2$foundation_release = function3;
                            }
                            z12 = z5;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1804514146, i6, i34, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:866)");
                        }
                        ImeOptions imeOptions$foundation_release2 = keyboardOptions2.toImeOptions$foundation_release(z10);
                        KeyboardOptions keyboardOptions5 = keyboardOptions2;
                        VisualTransformation visualTransformation4 = none;
                        Brush brush4 = solidColor;
                        boolean z17 = !z10;
                        if (z10) {
                            i39 = 1;
                        } else {
                            i39 = i38;
                        }
                        Modifier modifier5 = modifier2;
                        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function9 = function3M465getLambda2$foundation_release;
                        if (z10) {
                            i40 = 1;
                        } else {
                            i40 = i37;
                        }
                        if ((i6 & 14) == 4) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = z13 | ((i6 & 112) == 32);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z14) {
                            objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((TextFieldValue) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldValue textFieldValue2) {
                                    if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                        return;
                                    }
                                    function1.invoke(textFieldValue2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((TextFieldValue) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldValue textFieldValue2) {
                                    if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                        return;
                                    }
                                    function1.invoke(textFieldValue2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        int i43 = i34 << 9;
                        boolean z18 = z10;
                        Function1<? super TextLayoutResult, Unit> function10 = function6;
                        MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource3;
                        composer2 = composerStartRestartGroup;
                        TextStyle textStyle5 = textStyle2;
                        CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) objRememberedValue, modifier5, textStyle5, visualTransformation4, function10, mutableInteractionSource5, brush4, z17, i40, i39, imeOptions$foundation_release2, keyboardActions5, z11, z12, function9, null, composer2, ((i6 >> 6) & 7168) | (i6 & 910) | (i43 & 57344) | (i43 & 458752) | (i43 & 3670016) | (i43 & 29360128), (i6 & 7168) | ((i6 >> 15) & 896) | (57344 & i6) | (i34 & 458752), 65536);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        keyboardActions3 = keyboardActions5;
                        function4 = function9;
                        i35 = i37;
                        i36 = i38;
                        z9 = z18;
                        visualTransformation2 = visualTransformation4;
                        brush2 = brush4;
                        z7 = z11;
                        keyboardOptions3 = keyboardOptions5;
                        function5 = function10;
                        z8 = z12;
                        mutableInteractionSource2 = mutableInteractionSource5;
                        textStyle3 = textStyle5;
                        modifier3 = modifier5;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        i35 = i;
                        visualTransformation2 = visualTransformation;
                        function4 = function3;
                        z7 = z4;
                        keyboardActions3 = keyboardActions2;
                        z8 = z5;
                        textStyle3 = textStyle2;
                        keyboardOptions3 = keyboardOptions2;
                        modifier3 = modifier2;
                        z9 = z3;
                        i36 = i2;
                        function5 = function2;
                        mutableInteractionSource2 = mutableInteractionSource;
                        brush2 = brush;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.12
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i44) {
                                BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifier3, z7, z8, textStyle3, keyboardOptions3, keyboardActions3, z9, i35, i36, visualTransformation2, function5, mutableInteractionSource2, brush2, function4, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                            }
                        });
                    }
                }
                i6 |= 24576;
                z5 = z2;
                i11 = i5 & 32;
                if (i11 != 0) {
                    i6 |= 196608;
                    textStyle2 = textStyle;
                } else {
                    textStyle2 = textStyle;
                    if ((i3 & 196608) == 0) {
                        if (composerStartRestartGroup.changed(textStyle2)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i6 |= i12;
                    }
                }
                i13 = i5 & 64;
                if (i13 != 0) {
                    i6 |= 1572864;
                    keyboardOptions2 = keyboardOptions;
                } else {
                    keyboardOptions2 = keyboardOptions;
                    if ((i3 & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(keyboardOptions2)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i6 |= i14;
                    }
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    i6 |= 12582912;
                    keyboardActions2 = keyboardActions;
                } else {
                    keyboardActions2 = keyboardActions;
                    if ((i3 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(keyboardActions2)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i6 |= i16;
                    }
                }
                i17 = i5 & KeyResolver23.KEY_LENGTH;
                if (i17 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i6 |= i18;
                }
                if ((i3 & 805306368) != 0) {
                    i6 |= ((i5 & AESEncryption23.CIPHER_CHUNK) == 0 || !composerStartRestartGroup.changed(i)) ? 268435456 : 536870912;
                }
                i19 = i5 & 1024;
                if (i19 != 0) {
                    i20 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerStartRestartGroup.changed(i2)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i4 | i21;
                } else {
                    i20 = i4;
                }
                i22 = i5 & 2048;
                if (i22 != 0) {
                    i20 |= 48;
                } else if ((i4 & 48) != 0) {
                    if (composerStartRestartGroup.changed(visualTransformation)) {
                        i23 = 32;
                    } else {
                        i23 = 16;
                    }
                    i20 |= i23;
                }
                i24 = i20;
                i25 = i5 & 4096;
                if (i25 != 0) {
                    i26 = i24 | 384;
                } else if ((i4 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i27 = KeyResolver23.KEY_LENGTH;
                    } else {
                        i27 = 128;
                    }
                    i26 = i24 | i27;
                } else {
                    i26 = i24;
                }
                i28 = i5 & 8192;
                if (i28 != 0) {
                    i30 = i26 | 3072;
                } else {
                    i29 = i26;
                    if ((i4 & 3072) == 0) {
                        i30 = i29 | (composerStartRestartGroup.changed(mutableInteractionSource) ? 2048 : 1024);
                    } else {
                        i30 = i29;
                    }
                }
                i31 = i5 & 16384;
                if (i31 != 0) {
                    i32 = i30;
                    if ((i4 & 24576) == 0) {
                        i32 |= composerStartRestartGroup.changed(brush) ? 16384 : 8192;
                    }
                    i33 = i5 & 32768;
                    if (i33 != 0) {
                        i32 |= 196608;
                    } else if ((i4 & 196608) == 0) {
                        i32 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
                    }
                    i34 = i32;
                    if ((i6 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i6 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i3 & 1) != 0) {
                            if (i41 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i7 != 0) {
                                z4 = true;
                            }
                            if (i9 != 0) {
                                z5 = false;
                            }
                            if (i11 != 0) {
                                textStyle2 = TextStyle.INSTANCE.getDefault();
                            }
                            if (i13 != 0) {
                                keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                            }
                            if (i15 != 0) {
                                keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                            } else {
                                keyboardActions4 = keyboardActions2;
                            }
                            if (i17 != 0) {
                                z10 = false;
                            } else {
                                z10 = z3;
                            }
                            if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                                if (z10) {
                                    i37 = 1;
                                } else {
                                    i37 = Integer.MAX_VALUE;
                                }
                                i6 &= -1879048193;
                            } else {
                                i37 = i;
                            }
                            if (i19 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i22 != 0) {
                                none = VisualTransformation.INSTANCE.getNone();
                            } else {
                                none = visualTransformation;
                            }
                            if (i25 != 0) {
                                function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                    public final void invoke(TextLayoutResult textLayoutResult) {
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((TextLayoutResult) obj);
                                        return Unit.INSTANCE;
                                    }
                                };
                            } else {
                                function6 = function2;
                            }
                            if (i28 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                            keyboardActions5 = keyboardActions4;
                            if (i31 != 0) {
                                solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                            } else {
                                solidColor = brush;
                            }
                            if (i33 != 0) {
                                z11 = z4;
                                function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                            } else {
                                z11 = z4;
                                function3M465getLambda2$foundation_release = function3;
                            }
                            z12 = z5;
                        } else {
                            if (i41 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i7 != 0) {
                                z4 = true;
                            }
                            if (i9 != 0) {
                                z5 = false;
                            }
                            if (i11 != 0) {
                                textStyle2 = TextStyle.INSTANCE.getDefault();
                            }
                            if (i13 != 0) {
                                keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                            }
                            if (i15 != 0) {
                                keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                            } else {
                                keyboardActions4 = keyboardActions2;
                            }
                            if (i17 != 0) {
                                z10 = false;
                            } else {
                                z10 = z3;
                            }
                            if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                                if (z10) {
                                    i37 = 1;
                                } else {
                                    i37 = Integer.MAX_VALUE;
                                }
                                i6 &= -1879048193;
                            } else {
                                i37 = i;
                            }
                            if (i19 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i22 != 0) {
                                none = VisualTransformation.INSTANCE.getNone();
                            } else {
                                none = visualTransformation;
                            }
                            if (i25 != 0) {
                                function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                    public final void invoke(TextLayoutResult textLayoutResult) {
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((TextLayoutResult) obj);
                                        return Unit.INSTANCE;
                                    }
                                };
                            } else {
                                function6 = function2;
                            }
                            if (i28 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                            keyboardActions5 = keyboardActions4;
                            if (i31 != 0) {
                                solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                            } else {
                                solidColor = brush;
                            }
                            if (i33 != 0) {
                                z11 = z4;
                                function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                            } else {
                                z11 = z4;
                                function3M465getLambda2$foundation_release = function3;
                            }
                            z12 = z5;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1804514146, i6, i34, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:866)");
                        }
                        ImeOptions imeOptions$foundation_release3 = keyboardOptions2.toImeOptions$foundation_release(z10);
                        KeyboardOptions keyboardOptions6 = keyboardOptions2;
                        VisualTransformation visualTransformation5 = none;
                        Brush brush5 = solidColor;
                        boolean z19 = !z10;
                        if (z10) {
                            i39 = 1;
                        } else {
                            i39 = i38;
                        }
                        Modifier modifier6 = modifier2;
                        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function11 = function3M465getLambda2$foundation_release;
                        if (z10) {
                            i40 = 1;
                        } else {
                            i40 = i37;
                        }
                        if ((i6 & 14) == 4) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = z13 | ((i6 & 112) == 32);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z14) {
                            objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((TextFieldValue) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldValue textFieldValue2) {
                                    if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                        return;
                                    }
                                    function1.invoke(textFieldValue2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((TextFieldValue) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldValue textFieldValue2) {
                                    if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                        return;
                                    }
                                    function1.invoke(textFieldValue2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        int i44 = i34 << 9;
                        boolean z110 = z10;
                        Function1<? super TextLayoutResult, Unit> function12 = function6;
                        MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource3;
                        composer2 = composerStartRestartGroup;
                        TextStyle textStyle6 = textStyle2;
                        CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) objRememberedValue, modifier6, textStyle6, visualTransformation5, function12, mutableInteractionSource6, brush5, z19, i40, i39, imeOptions$foundation_release3, keyboardActions5, z11, z12, function11, null, composer2, ((i6 >> 6) & 7168) | (i6 & 910) | (i44 & 57344) | (i44 & 458752) | (i44 & 3670016) | (i44 & 29360128), (i6 & 7168) | ((i6 >> 15) & 896) | (57344 & i6) | (i34 & 458752), 65536);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        keyboardActions3 = keyboardActions5;
                        function4 = function11;
                        i35 = i37;
                        i36 = i38;
                        z9 = z110;
                        visualTransformation2 = visualTransformation5;
                        brush2 = brush5;
                        z7 = z11;
                        keyboardOptions3 = keyboardOptions6;
                        function5 = function12;
                        z8 = z12;
                        mutableInteractionSource2 = mutableInteractionSource6;
                        textStyle3 = textStyle6;
                        modifier3 = modifier6;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        i35 = i;
                        visualTransformation2 = visualTransformation;
                        function4 = function3;
                        z7 = z4;
                        keyboardActions3 = keyboardActions2;
                        z8 = z5;
                        textStyle3 = textStyle2;
                        keyboardOptions3 = keyboardOptions2;
                        modifier3 = modifier2;
                        z9 = z3;
                        i36 = i2;
                        function5 = function2;
                        mutableInteractionSource2 = mutableInteractionSource;
                        brush2 = brush;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.12
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i45) {
                                BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifier3, z7, z8, textStyle3, keyboardOptions3, keyboardActions3, z9, i35, i36, visualTransformation2, function5, mutableInteractionSource2, brush2, function4, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                            }
                        });
                    }
                }
                i32 = i30 | 24576;
                i33 = i5 & 32768;
                if (i33 != 0) {
                    i32 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    i32 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
                }
                i34 = i32;
                if ((i6 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i6 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i3 & 1) != 0) {
                        if (i41 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (i9 != 0) {
                            z5 = false;
                        }
                        if (i11 != 0) {
                            textStyle2 = TextStyle.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i15 != 0) {
                            keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions4 = keyboardActions2;
                        }
                        if (i17 != 0) {
                            z10 = false;
                        } else {
                            z10 = z3;
                        }
                        if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                            if (z10) {
                                i37 = 1;
                            } else {
                                i37 = Integer.MAX_VALUE;
                            }
                            i6 &= -1879048193;
                        } else {
                            i37 = i;
                        }
                        if (i19 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i22 != 0) {
                            none = VisualTransformation.INSTANCE.getNone();
                        } else {
                            none = visualTransformation;
                        }
                        if (i25 != 0) {
                            function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                public final void invoke(TextLayoutResult textLayoutResult) {
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((TextLayoutResult) obj);
                                    return Unit.INSTANCE;
                                }
                            };
                        } else {
                            function6 = function2;
                        }
                        if (i28 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        keyboardActions5 = keyboardActions4;
                        if (i31 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i33 != 0) {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                        } else {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = function3;
                        }
                        z12 = z5;
                    } else {
                        if (i41 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (i9 != 0) {
                            z5 = false;
                        }
                        if (i11 != 0) {
                            textStyle2 = TextStyle.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i15 != 0) {
                            keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions4 = keyboardActions2;
                        }
                        if (i17 != 0) {
                            z10 = false;
                        } else {
                            z10 = z3;
                        }
                        if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                            if (z10) {
                                i37 = 1;
                            } else {
                                i37 = Integer.MAX_VALUE;
                            }
                            i6 &= -1879048193;
                        } else {
                            i37 = i;
                        }
                        if (i19 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i22 != 0) {
                            none = VisualTransformation.INSTANCE.getNone();
                        } else {
                            none = visualTransformation;
                        }
                        if (i25 != 0) {
                            function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                public final void invoke(TextLayoutResult textLayoutResult) {
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((TextLayoutResult) obj);
                                    return Unit.INSTANCE;
                                }
                            };
                        } else {
                            function6 = function2;
                        }
                        if (i28 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        keyboardActions5 = keyboardActions4;
                        if (i31 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i33 != 0) {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                        } else {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = function3;
                        }
                        z12 = z5;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1804514146, i6, i34, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:866)");
                    }
                    ImeOptions imeOptions$foundation_release4 = keyboardOptions2.toImeOptions$foundation_release(z10);
                    KeyboardOptions keyboardOptions7 = keyboardOptions2;
                    VisualTransformation visualTransformation6 = none;
                    Brush brush6 = solidColor;
                    boolean z111 = !z10;
                    if (z10) {
                        i39 = 1;
                    } else {
                        i39 = i38;
                    }
                    Modifier modifier7 = modifier2;
                    Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function13 = function3M465getLambda2$foundation_release;
                    if (z10) {
                        i40 = 1;
                    } else {
                        i40 = i37;
                    }
                    if ((i6 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = z13 | ((i6 & 112) == 32);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z14) {
                        objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((TextFieldValue) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldValue textFieldValue2) {
                                if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                    return;
                                }
                                function1.invoke(textFieldValue2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((TextFieldValue) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldValue textFieldValue2) {
                                if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                    return;
                                }
                                function1.invoke(textFieldValue2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    int i45 = i34 << 9;
                    boolean z112 = z10;
                    Function1<? super TextLayoutResult, Unit> function14 = function6;
                    MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource3;
                    composer2 = composerStartRestartGroup;
                    TextStyle textStyle7 = textStyle2;
                    CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) objRememberedValue, modifier7, textStyle7, visualTransformation6, function14, mutableInteractionSource7, brush6, z111, i40, i39, imeOptions$foundation_release4, keyboardActions5, z11, z12, function13, null, composer2, ((i6 >> 6) & 7168) | (i6 & 910) | (i45 & 57344) | (i45 & 458752) | (i45 & 3670016) | (i45 & 29360128), (i6 & 7168) | ((i6 >> 15) & 896) | (57344 & i6) | (i34 & 458752), 65536);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    keyboardActions3 = keyboardActions5;
                    function4 = function13;
                    i35 = i37;
                    i36 = i38;
                    z9 = z112;
                    visualTransformation2 = visualTransformation6;
                    brush2 = brush6;
                    z7 = z11;
                    keyboardOptions3 = keyboardOptions7;
                    function5 = function14;
                    z8 = z12;
                    mutableInteractionSource2 = mutableInteractionSource7;
                    textStyle3 = textStyle7;
                    modifier3 = modifier7;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    i35 = i;
                    visualTransformation2 = visualTransformation;
                    function4 = function3;
                    z7 = z4;
                    keyboardActions3 = keyboardActions2;
                    z8 = z5;
                    textStyle3 = textStyle2;
                    keyboardOptions3 = keyboardOptions2;
                    modifier3 = modifier2;
                    z9 = z3;
                    i36 = i2;
                    function5 = function2;
                    mutableInteractionSource2 = mutableInteractionSource;
                    brush2 = brush;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.12
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i46) {
                            BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifier3, z7, z8, textStyle3, keyboardOptions3, keyboardActions3, z9, i35, i36, visualTransformation2, function5, mutableInteractionSource2, brush2, function4, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                        }
                    });
                }
            }
            i6 |= 3072;
            z4 = z;
            i9 = i5 & 16;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    z5 = z2;
                    if (composerStartRestartGroup.changed(z5)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 32;
                if (i11 != 0) {
                    i6 |= 196608;
                    textStyle2 = textStyle;
                } else {
                    textStyle2 = textStyle;
                    if ((i3 & 196608) == 0) {
                        if (composerStartRestartGroup.changed(textStyle2)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i6 |= i12;
                    }
                }
                i13 = i5 & 64;
                if (i13 != 0) {
                    i6 |= 1572864;
                    keyboardOptions2 = keyboardOptions;
                } else {
                    keyboardOptions2 = keyboardOptions;
                    if ((i3 & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(keyboardOptions2)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i6 |= i14;
                    }
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    i6 |= 12582912;
                    keyboardActions2 = keyboardActions;
                } else {
                    keyboardActions2 = keyboardActions;
                    if ((i3 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(keyboardActions2)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i6 |= i16;
                    }
                }
                i17 = i5 & KeyResolver23.KEY_LENGTH;
                if (i17 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i6 |= i18;
                }
                if ((i3 & 805306368) != 0) {
                    i6 |= ((i5 & AESEncryption23.CIPHER_CHUNK) == 0 || !composerStartRestartGroup.changed(i)) ? 268435456 : 536870912;
                }
                i19 = i5 & 1024;
                if (i19 != 0) {
                    i20 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerStartRestartGroup.changed(i2)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i4 | i21;
                } else {
                    i20 = i4;
                }
                i22 = i5 & 2048;
                if (i22 != 0) {
                    i20 |= 48;
                } else if ((i4 & 48) != 0) {
                    if (composerStartRestartGroup.changed(visualTransformation)) {
                        i23 = 32;
                    } else {
                        i23 = 16;
                    }
                    i20 |= i23;
                }
                i24 = i20;
                i25 = i5 & 4096;
                if (i25 != 0) {
                    i26 = i24 | 384;
                } else if ((i4 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i27 = KeyResolver23.KEY_LENGTH;
                    } else {
                        i27 = 128;
                    }
                    i26 = i24 | i27;
                } else {
                    i26 = i24;
                }
                i28 = i5 & 8192;
                if (i28 != 0) {
                    i30 = i26 | 3072;
                } else {
                    i29 = i26;
                    if ((i4 & 3072) == 0) {
                        i30 = i29 | (composerStartRestartGroup.changed(mutableInteractionSource) ? 2048 : 1024);
                    } else {
                        i30 = i29;
                    }
                }
                i31 = i5 & 16384;
                if (i31 != 0) {
                    i32 = i30;
                    if ((i4 & 24576) == 0) {
                        i32 |= composerStartRestartGroup.changed(brush) ? 16384 : 8192;
                    }
                    i33 = i5 & 32768;
                    if (i33 != 0) {
                        i32 |= 196608;
                    } else if ((i4 & 196608) == 0) {
                        i32 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
                    }
                    i34 = i32;
                    if ((i6 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i6 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i3 & 1) != 0) {
                            if (i41 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i7 != 0) {
                                z4 = true;
                            }
                            if (i9 != 0) {
                                z5 = false;
                            }
                            if (i11 != 0) {
                                textStyle2 = TextStyle.INSTANCE.getDefault();
                            }
                            if (i13 != 0) {
                                keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                            }
                            if (i15 != 0) {
                                keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                            } else {
                                keyboardActions4 = keyboardActions2;
                            }
                            if (i17 != 0) {
                                z10 = false;
                            } else {
                                z10 = z3;
                            }
                            if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                                if (z10) {
                                    i37 = 1;
                                } else {
                                    i37 = Integer.MAX_VALUE;
                                }
                                i6 &= -1879048193;
                            } else {
                                i37 = i;
                            }
                            if (i19 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i22 != 0) {
                                none = VisualTransformation.INSTANCE.getNone();
                            } else {
                                none = visualTransformation;
                            }
                            if (i25 != 0) {
                                function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                    public final void invoke(TextLayoutResult textLayoutResult) {
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((TextLayoutResult) obj);
                                        return Unit.INSTANCE;
                                    }
                                };
                            } else {
                                function6 = function2;
                            }
                            if (i28 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                            keyboardActions5 = keyboardActions4;
                            if (i31 != 0) {
                                solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                            } else {
                                solidColor = brush;
                            }
                            if (i33 != 0) {
                                z11 = z4;
                                function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                            } else {
                                z11 = z4;
                                function3M465getLambda2$foundation_release = function3;
                            }
                            z12 = z5;
                        } else {
                            if (i41 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i7 != 0) {
                                z4 = true;
                            }
                            if (i9 != 0) {
                                z5 = false;
                            }
                            if (i11 != 0) {
                                textStyle2 = TextStyle.INSTANCE.getDefault();
                            }
                            if (i13 != 0) {
                                keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                            }
                            if (i15 != 0) {
                                keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                            } else {
                                keyboardActions4 = keyboardActions2;
                            }
                            if (i17 != 0) {
                                z10 = false;
                            } else {
                                z10 = z3;
                            }
                            if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                                if (z10) {
                                    i37 = 1;
                                } else {
                                    i37 = Integer.MAX_VALUE;
                                }
                                i6 &= -1879048193;
                            } else {
                                i37 = i;
                            }
                            if (i19 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i22 != 0) {
                                none = VisualTransformation.INSTANCE.getNone();
                            } else {
                                none = visualTransformation;
                            }
                            if (i25 != 0) {
                                function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                    public final void invoke(TextLayoutResult textLayoutResult) {
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((TextLayoutResult) obj);
                                        return Unit.INSTANCE;
                                    }
                                };
                            } else {
                                function6 = function2;
                            }
                            if (i28 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                            keyboardActions5 = keyboardActions4;
                            if (i31 != 0) {
                                solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                            } else {
                                solidColor = brush;
                            }
                            if (i33 != 0) {
                                z11 = z4;
                                function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                            } else {
                                z11 = z4;
                                function3M465getLambda2$foundation_release = function3;
                            }
                            z12 = z5;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1804514146, i6, i34, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:866)");
                        }
                        ImeOptions imeOptions$foundation_release5 = keyboardOptions2.toImeOptions$foundation_release(z10);
                        KeyboardOptions keyboardOptions8 = keyboardOptions2;
                        VisualTransformation visualTransformation7 = none;
                        Brush brush7 = solidColor;
                        boolean z113 = !z10;
                        if (z10) {
                            i39 = 1;
                        } else {
                            i39 = i38;
                        }
                        Modifier modifier8 = modifier2;
                        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function15 = function3M465getLambda2$foundation_release;
                        if (z10) {
                            i40 = 1;
                        } else {
                            i40 = i37;
                        }
                        if ((i6 & 14) == 4) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = z13 | ((i6 & 112) == 32);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z14) {
                            objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((TextFieldValue) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldValue textFieldValue2) {
                                    if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                        return;
                                    }
                                    function1.invoke(textFieldValue2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((TextFieldValue) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldValue textFieldValue2) {
                                    if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                        return;
                                    }
                                    function1.invoke(textFieldValue2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        int i46 = i34 << 9;
                        boolean z114 = z10;
                        Function1<? super TextLayoutResult, Unit> function16 = function6;
                        MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource3;
                        composer2 = composerStartRestartGroup;
                        TextStyle textStyle8 = textStyle2;
                        CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) objRememberedValue, modifier8, textStyle8, visualTransformation7, function16, mutableInteractionSource8, brush7, z113, i40, i39, imeOptions$foundation_release5, keyboardActions5, z11, z12, function15, null, composer2, ((i6 >> 6) & 7168) | (i6 & 910) | (i46 & 57344) | (i46 & 458752) | (i46 & 3670016) | (i46 & 29360128), (i6 & 7168) | ((i6 >> 15) & 896) | (57344 & i6) | (i34 & 458752), 65536);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        keyboardActions3 = keyboardActions5;
                        function4 = function15;
                        i35 = i37;
                        i36 = i38;
                        z9 = z114;
                        visualTransformation2 = visualTransformation7;
                        brush2 = brush7;
                        z7 = z11;
                        keyboardOptions3 = keyboardOptions8;
                        function5 = function16;
                        z8 = z12;
                        mutableInteractionSource2 = mutableInteractionSource8;
                        textStyle3 = textStyle8;
                        modifier3 = modifier8;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        i35 = i;
                        visualTransformation2 = visualTransformation;
                        function4 = function3;
                        z7 = z4;
                        keyboardActions3 = keyboardActions2;
                        z8 = z5;
                        textStyle3 = textStyle2;
                        keyboardOptions3 = keyboardOptions2;
                        modifier3 = modifier2;
                        z9 = z3;
                        i36 = i2;
                        function5 = function2;
                        mutableInteractionSource2 = mutableInteractionSource;
                        brush2 = brush;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.12
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i47) {
                                BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifier3, z7, z8, textStyle3, keyboardOptions3, keyboardActions3, z9, i35, i36, visualTransformation2, function5, mutableInteractionSource2, brush2, function4, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                            }
                        });
                    }
                }
                i32 = i30 | 24576;
                i33 = i5 & 32768;
                if (i33 != 0) {
                    i32 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    i32 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
                }
                i34 = i32;
                if ((i6 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i6 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i3 & 1) != 0) {
                        if (i41 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (i9 != 0) {
                            z5 = false;
                        }
                        if (i11 != 0) {
                            textStyle2 = TextStyle.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i15 != 0) {
                            keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions4 = keyboardActions2;
                        }
                        if (i17 != 0) {
                            z10 = false;
                        } else {
                            z10 = z3;
                        }
                        if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                            if (z10) {
                                i37 = 1;
                            } else {
                                i37 = Integer.MAX_VALUE;
                            }
                            i6 &= -1879048193;
                        } else {
                            i37 = i;
                        }
                        if (i19 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i22 != 0) {
                            none = VisualTransformation.INSTANCE.getNone();
                        } else {
                            none = visualTransformation;
                        }
                        if (i25 != 0) {
                            function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                public final void invoke(TextLayoutResult textLayoutResult) {
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((TextLayoutResult) obj);
                                    return Unit.INSTANCE;
                                }
                            };
                        } else {
                            function6 = function2;
                        }
                        if (i28 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        keyboardActions5 = keyboardActions4;
                        if (i31 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i33 != 0) {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                        } else {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = function3;
                        }
                        z12 = z5;
                    } else {
                        if (i41 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (i9 != 0) {
                            z5 = false;
                        }
                        if (i11 != 0) {
                            textStyle2 = TextStyle.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i15 != 0) {
                            keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions4 = keyboardActions2;
                        }
                        if (i17 != 0) {
                            z10 = false;
                        } else {
                            z10 = z3;
                        }
                        if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                            if (z10) {
                                i37 = 1;
                            } else {
                                i37 = Integer.MAX_VALUE;
                            }
                            i6 &= -1879048193;
                        } else {
                            i37 = i;
                        }
                        if (i19 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i22 != 0) {
                            none = VisualTransformation.INSTANCE.getNone();
                        } else {
                            none = visualTransformation;
                        }
                        if (i25 != 0) {
                            function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                public final void invoke(TextLayoutResult textLayoutResult) {
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((TextLayoutResult) obj);
                                    return Unit.INSTANCE;
                                }
                            };
                        } else {
                            function6 = function2;
                        }
                        if (i28 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        keyboardActions5 = keyboardActions4;
                        if (i31 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i33 != 0) {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                        } else {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = function3;
                        }
                        z12 = z5;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1804514146, i6, i34, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:866)");
                    }
                    ImeOptions imeOptions$foundation_release6 = keyboardOptions2.toImeOptions$foundation_release(z10);
                    KeyboardOptions keyboardOptions9 = keyboardOptions2;
                    VisualTransformation visualTransformation8 = none;
                    Brush brush8 = solidColor;
                    boolean z115 = !z10;
                    if (z10) {
                        i39 = 1;
                    } else {
                        i39 = i38;
                    }
                    Modifier modifier9 = modifier2;
                    Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function17 = function3M465getLambda2$foundation_release;
                    if (z10) {
                        i40 = 1;
                    } else {
                        i40 = i37;
                    }
                    if ((i6 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = z13 | ((i6 & 112) == 32);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z14) {
                        objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((TextFieldValue) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldValue textFieldValue2) {
                                if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                    return;
                                }
                                function1.invoke(textFieldValue2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((TextFieldValue) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldValue textFieldValue2) {
                                if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                    return;
                                }
                                function1.invoke(textFieldValue2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    int i47 = i34 << 9;
                    boolean z116 = z10;
                    Function1<? super TextLayoutResult, Unit> function18 = function6;
                    MutableInteractionSource mutableInteractionSource9 = mutableInteractionSource3;
                    composer2 = composerStartRestartGroup;
                    TextStyle textStyle9 = textStyle2;
                    CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) objRememberedValue, modifier9, textStyle9, visualTransformation8, function18, mutableInteractionSource9, brush8, z115, i40, i39, imeOptions$foundation_release6, keyboardActions5, z11, z12, function17, null, composer2, ((i6 >> 6) & 7168) | (i6 & 910) | (i47 & 57344) | (i47 & 458752) | (i47 & 3670016) | (i47 & 29360128), (i6 & 7168) | ((i6 >> 15) & 896) | (57344 & i6) | (i34 & 458752), 65536);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    keyboardActions3 = keyboardActions5;
                    function4 = function17;
                    i35 = i37;
                    i36 = i38;
                    z9 = z116;
                    visualTransformation2 = visualTransformation8;
                    brush2 = brush8;
                    z7 = z11;
                    keyboardOptions3 = keyboardOptions9;
                    function5 = function18;
                    z8 = z12;
                    mutableInteractionSource2 = mutableInteractionSource9;
                    textStyle3 = textStyle9;
                    modifier3 = modifier9;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    i35 = i;
                    visualTransformation2 = visualTransformation;
                    function4 = function3;
                    z7 = z4;
                    keyboardActions3 = keyboardActions2;
                    z8 = z5;
                    textStyle3 = textStyle2;
                    keyboardOptions3 = keyboardOptions2;
                    modifier3 = modifier2;
                    z9 = z3;
                    i36 = i2;
                    function5 = function2;
                    mutableInteractionSource2 = mutableInteractionSource;
                    brush2 = brush;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.12
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i48) {
                            BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifier3, z7, z8, textStyle3, keyboardOptions3, keyboardActions3, z9, i35, i36, visualTransformation2, function5, mutableInteractionSource2, brush2, function4, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                        }
                    });
                }
            }
            i6 |= 24576;
            z5 = z2;
            i11 = i5 & 32;
            if (i11 != 0) {
                i6 |= 196608;
                textStyle2 = textStyle;
            } else {
                textStyle2 = textStyle;
                if ((i3 & 196608) == 0) {
                    if (composerStartRestartGroup.changed(textStyle2)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i6 |= i12;
                }
            }
            i13 = i5 & 64;
            if (i13 != 0) {
                i6 |= 1572864;
                keyboardOptions2 = keyboardOptions;
            } else {
                keyboardOptions2 = keyboardOptions;
                if ((i3 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(keyboardOptions2)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
            }
            i15 = i5 & 128;
            if (i15 != 0) {
                i6 |= 12582912;
                keyboardActions2 = keyboardActions;
            } else {
                keyboardActions2 = keyboardActions;
                if ((i3 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(keyboardActions2)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
            }
            i17 = i5 & KeyResolver23.KEY_LENGTH;
            if (i17 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i6 |= i18;
            }
            if ((i3 & 805306368) != 0) {
                i6 |= ((i5 & AESEncryption23.CIPHER_CHUNK) == 0 || !composerStartRestartGroup.changed(i)) ? 268435456 : 536870912;
            }
            i19 = i5 & 1024;
            if (i19 != 0) {
                i20 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerStartRestartGroup.changed(i2)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i4 | i21;
            } else {
                i20 = i4;
            }
            i22 = i5 & 2048;
            if (i22 != 0) {
                i20 |= 48;
            } else if ((i4 & 48) != 0) {
                if (composerStartRestartGroup.changed(visualTransformation)) {
                    i23 = 32;
                } else {
                    i23 = 16;
                }
                i20 |= i23;
            }
            i24 = i20;
            i25 = i5 & 4096;
            if (i25 != 0) {
                i26 = i24 | 384;
            } else if ((i4 & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i27 = KeyResolver23.KEY_LENGTH;
                } else {
                    i27 = 128;
                }
                i26 = i24 | i27;
            } else {
                i26 = i24;
            }
            i28 = i5 & 8192;
            if (i28 != 0) {
                i30 = i26 | 3072;
            } else {
                i29 = i26;
                if ((i4 & 3072) == 0) {
                    i30 = i29 | (composerStartRestartGroup.changed(mutableInteractionSource) ? 2048 : 1024);
                } else {
                    i30 = i29;
                }
            }
            i31 = i5 & 16384;
            if (i31 != 0) {
                i32 = i30;
                if ((i4 & 24576) == 0) {
                    i32 |= composerStartRestartGroup.changed(brush) ? 16384 : 8192;
                }
                i33 = i5 & 32768;
                if (i33 != 0) {
                    i32 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    i32 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
                }
                i34 = i32;
                if ((i6 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i6 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i3 & 1) != 0) {
                        if (i41 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (i9 != 0) {
                            z5 = false;
                        }
                        if (i11 != 0) {
                            textStyle2 = TextStyle.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i15 != 0) {
                            keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions4 = keyboardActions2;
                        }
                        if (i17 != 0) {
                            z10 = false;
                        } else {
                            z10 = z3;
                        }
                        if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                            if (z10) {
                                i37 = 1;
                            } else {
                                i37 = Integer.MAX_VALUE;
                            }
                            i6 &= -1879048193;
                        } else {
                            i37 = i;
                        }
                        if (i19 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i22 != 0) {
                            none = VisualTransformation.INSTANCE.getNone();
                        } else {
                            none = visualTransformation;
                        }
                        if (i25 != 0) {
                            function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                public final void invoke(TextLayoutResult textLayoutResult) {
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((TextLayoutResult) obj);
                                    return Unit.INSTANCE;
                                }
                            };
                        } else {
                            function6 = function2;
                        }
                        if (i28 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        keyboardActions5 = keyboardActions4;
                        if (i31 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i33 != 0) {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                        } else {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = function3;
                        }
                        z12 = z5;
                    } else {
                        if (i41 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (i9 != 0) {
                            z5 = false;
                        }
                        if (i11 != 0) {
                            textStyle2 = TextStyle.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i15 != 0) {
                            keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions4 = keyboardActions2;
                        }
                        if (i17 != 0) {
                            z10 = false;
                        } else {
                            z10 = z3;
                        }
                        if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                            if (z10) {
                                i37 = 1;
                            } else {
                                i37 = Integer.MAX_VALUE;
                            }
                            i6 &= -1879048193;
                        } else {
                            i37 = i;
                        }
                        if (i19 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i22 != 0) {
                            none = VisualTransformation.INSTANCE.getNone();
                        } else {
                            none = visualTransformation;
                        }
                        if (i25 != 0) {
                            function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                public final void invoke(TextLayoutResult textLayoutResult) {
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((TextLayoutResult) obj);
                                    return Unit.INSTANCE;
                                }
                            };
                        } else {
                            function6 = function2;
                        }
                        if (i28 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        keyboardActions5 = keyboardActions4;
                        if (i31 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i33 != 0) {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                        } else {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = function3;
                        }
                        z12 = z5;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1804514146, i6, i34, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:866)");
                    }
                    ImeOptions imeOptions$foundation_release7 = keyboardOptions2.toImeOptions$foundation_release(z10);
                    KeyboardOptions keyboardOptions10 = keyboardOptions2;
                    VisualTransformation visualTransformation9 = none;
                    Brush brush9 = solidColor;
                    boolean z117 = !z10;
                    if (z10) {
                        i39 = 1;
                    } else {
                        i39 = i38;
                    }
                    Modifier modifier10 = modifier2;
                    Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function19 = function3M465getLambda2$foundation_release;
                    if (z10) {
                        i40 = 1;
                    } else {
                        i40 = i37;
                    }
                    if ((i6 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = z13 | ((i6 & 112) == 32);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z14) {
                        objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((TextFieldValue) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldValue textFieldValue2) {
                                if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                    return;
                                }
                                function1.invoke(textFieldValue2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((TextFieldValue) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldValue textFieldValue2) {
                                if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                    return;
                                }
                                function1.invoke(textFieldValue2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    int i48 = i34 << 9;
                    boolean z118 = z10;
                    Function1<? super TextLayoutResult, Unit> function110 = function6;
                    MutableInteractionSource mutableInteractionSource10 = mutableInteractionSource3;
                    composer2 = composerStartRestartGroup;
                    TextStyle textStyle10 = textStyle2;
                    CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) objRememberedValue, modifier10, textStyle10, visualTransformation9, function110, mutableInteractionSource10, brush9, z117, i40, i39, imeOptions$foundation_release7, keyboardActions5, z11, z12, function19, null, composer2, ((i6 >> 6) & 7168) | (i6 & 910) | (i48 & 57344) | (i48 & 458752) | (i48 & 3670016) | (i48 & 29360128), (i6 & 7168) | ((i6 >> 15) & 896) | (57344 & i6) | (i34 & 458752), 65536);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    keyboardActions3 = keyboardActions5;
                    function4 = function19;
                    i35 = i37;
                    i36 = i38;
                    z9 = z118;
                    visualTransformation2 = visualTransformation9;
                    brush2 = brush9;
                    z7 = z11;
                    keyboardOptions3 = keyboardOptions10;
                    function5 = function110;
                    z8 = z12;
                    mutableInteractionSource2 = mutableInteractionSource10;
                    textStyle3 = textStyle10;
                    modifier3 = modifier10;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    i35 = i;
                    visualTransformation2 = visualTransformation;
                    function4 = function3;
                    z7 = z4;
                    keyboardActions3 = keyboardActions2;
                    z8 = z5;
                    textStyle3 = textStyle2;
                    keyboardOptions3 = keyboardOptions2;
                    modifier3 = modifier2;
                    z9 = z3;
                    i36 = i2;
                    function5 = function2;
                    mutableInteractionSource2 = mutableInteractionSource;
                    brush2 = brush;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.12
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i49) {
                            BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifier3, z7, z8, textStyle3, keyboardOptions3, keyboardActions3, z9, i35, i36, visualTransformation2, function5, mutableInteractionSource2, brush2, function4, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                        }
                    });
                }
            }
            i32 = i30 | 24576;
            i33 = i5 & 32768;
            if (i33 != 0) {
                i32 |= 196608;
            } else if ((i4 & 196608) == 0) {
                i32 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
            }
            i34 = i32;
            if ((i6 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z6, i6 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i3 & 1) != 0) {
                    if (i41 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (i9 != 0) {
                        z5 = false;
                    }
                    if (i11 != 0) {
                        textStyle2 = TextStyle.INSTANCE.getDefault();
                    }
                    if (i13 != 0) {
                        keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                    }
                    if (i15 != 0) {
                        keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                    } else {
                        keyboardActions4 = keyboardActions2;
                    }
                    if (i17 != 0) {
                        z10 = false;
                    } else {
                        z10 = z3;
                    }
                    if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                        if (z10) {
                            i37 = 1;
                        } else {
                            i37 = Integer.MAX_VALUE;
                        }
                        i6 &= -1879048193;
                    } else {
                        i37 = i;
                    }
                    if (i19 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i22 != 0) {
                        none = VisualTransformation.INSTANCE.getNone();
                    } else {
                        none = visualTransformation;
                    }
                    if (i25 != 0) {
                        function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                            public final void invoke(TextLayoutResult textLayoutResult) {
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((TextLayoutResult) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        function6 = function2;
                    }
                    if (i28 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    keyboardActions5 = keyboardActions4;
                    if (i31 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i33 != 0) {
                        z11 = z4;
                        function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                    } else {
                        z11 = z4;
                        function3M465getLambda2$foundation_release = function3;
                    }
                    z12 = z5;
                } else {
                    if (i41 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (i9 != 0) {
                        z5 = false;
                    }
                    if (i11 != 0) {
                        textStyle2 = TextStyle.INSTANCE.getDefault();
                    }
                    if (i13 != 0) {
                        keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                    }
                    if (i15 != 0) {
                        keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                    } else {
                        keyboardActions4 = keyboardActions2;
                    }
                    if (i17 != 0) {
                        z10 = false;
                    } else {
                        z10 = z3;
                    }
                    if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                        if (z10) {
                            i37 = 1;
                        } else {
                            i37 = Integer.MAX_VALUE;
                        }
                        i6 &= -1879048193;
                    } else {
                        i37 = i;
                    }
                    if (i19 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i22 != 0) {
                        none = VisualTransformation.INSTANCE.getNone();
                    } else {
                        none = visualTransformation;
                    }
                    if (i25 != 0) {
                        function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                            public final void invoke(TextLayoutResult textLayoutResult) {
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((TextLayoutResult) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        function6 = function2;
                    }
                    if (i28 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    keyboardActions5 = keyboardActions4;
                    if (i31 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i33 != 0) {
                        z11 = z4;
                        function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                    } else {
                        z11 = z4;
                        function3M465getLambda2$foundation_release = function3;
                    }
                    z12 = z5;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1804514146, i6, i34, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:866)");
                }
                ImeOptions imeOptions$foundation_release8 = keyboardOptions2.toImeOptions$foundation_release(z10);
                KeyboardOptions keyboardOptions11 = keyboardOptions2;
                VisualTransformation visualTransformation10 = none;
                Brush brush10 = solidColor;
                boolean z119 = !z10;
                if (z10) {
                    i39 = 1;
                } else {
                    i39 = i38;
                }
                Modifier modifier11 = modifier2;
                Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function111 = function3M465getLambda2$foundation_release;
                if (z10) {
                    i40 = 1;
                } else {
                    i40 = i37;
                }
                if ((i6 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = z13 | ((i6 & 112) == 32);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z14) {
                    objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((TextFieldValue) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(TextFieldValue textFieldValue2) {
                            if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                return;
                            }
                            function1.invoke(textFieldValue2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((TextFieldValue) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(TextFieldValue textFieldValue2) {
                            if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                return;
                            }
                            function1.invoke(textFieldValue2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                int i49 = i34 << 9;
                boolean z1110 = z10;
                Function1<? super TextLayoutResult, Unit> function112 = function6;
                MutableInteractionSource mutableInteractionSource11 = mutableInteractionSource3;
                composer2 = composerStartRestartGroup;
                TextStyle textStyle11 = textStyle2;
                CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) objRememberedValue, modifier11, textStyle11, visualTransformation10, function112, mutableInteractionSource11, brush10, z119, i40, i39, imeOptions$foundation_release8, keyboardActions5, z11, z12, function111, null, composer2, ((i6 >> 6) & 7168) | (i6 & 910) | (i49 & 57344) | (i49 & 458752) | (i49 & 3670016) | (i49 & 29360128), (i6 & 7168) | ((i6 >> 15) & 896) | (57344 & i6) | (i34 & 458752), 65536);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                keyboardActions3 = keyboardActions5;
                function4 = function111;
                i35 = i37;
                i36 = i38;
                z9 = z1110;
                visualTransformation2 = visualTransformation10;
                brush2 = brush10;
                z7 = z11;
                keyboardOptions3 = keyboardOptions11;
                function5 = function112;
                z8 = z12;
                mutableInteractionSource2 = mutableInteractionSource11;
                textStyle3 = textStyle11;
                modifier3 = modifier11;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                i35 = i;
                visualTransformation2 = visualTransformation;
                function4 = function3;
                z7 = z4;
                keyboardActions3 = keyboardActions2;
                z8 = z5;
                textStyle3 = textStyle2;
                keyboardOptions3 = keyboardOptions2;
                modifier3 = modifier2;
                z9 = z3;
                i36 = i2;
                function5 = function2;
                mutableInteractionSource2 = mutableInteractionSource;
                brush2 = brush;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.12
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i410) {
                        BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifier3, z7, z8, textStyle3, keyboardOptions3, keyboardActions3, z9, i35, i36, visualTransformation2, function5, mutableInteractionSource2, brush2, function4, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                    }
                });
            }
        }
        i6 |= 384;
        modifier2 = modifier;
        i7 = i5 & 8;
        if (i7 != 0) {
            if ((i3 & 3072) == 0) {
                z4 = z;
                if (composerStartRestartGroup.changed(z4)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i6 |= i8;
            }
            i9 = i5 & 16;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    z5 = z2;
                    if (composerStartRestartGroup.changed(z5)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 32;
                if (i11 != 0) {
                    i6 |= 196608;
                    textStyle2 = textStyle;
                } else {
                    textStyle2 = textStyle;
                    if ((i3 & 196608) == 0) {
                        if (composerStartRestartGroup.changed(textStyle2)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i6 |= i12;
                    }
                }
                i13 = i5 & 64;
                if (i13 != 0) {
                    i6 |= 1572864;
                    keyboardOptions2 = keyboardOptions;
                } else {
                    keyboardOptions2 = keyboardOptions;
                    if ((i3 & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(keyboardOptions2)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i6 |= i14;
                    }
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    i6 |= 12582912;
                    keyboardActions2 = keyboardActions;
                } else {
                    keyboardActions2 = keyboardActions;
                    if ((i3 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(keyboardActions2)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i6 |= i16;
                    }
                }
                i17 = i5 & KeyResolver23.KEY_LENGTH;
                if (i17 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i6 |= i18;
                }
                if ((i3 & 805306368) != 0) {
                    i6 |= ((i5 & AESEncryption23.CIPHER_CHUNK) == 0 || !composerStartRestartGroup.changed(i)) ? 268435456 : 536870912;
                }
                i19 = i5 & 1024;
                if (i19 != 0) {
                    i20 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerStartRestartGroup.changed(i2)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i4 | i21;
                } else {
                    i20 = i4;
                }
                i22 = i5 & 2048;
                if (i22 != 0) {
                    i20 |= 48;
                } else if ((i4 & 48) != 0) {
                    if (composerStartRestartGroup.changed(visualTransformation)) {
                        i23 = 32;
                    } else {
                        i23 = 16;
                    }
                    i20 |= i23;
                }
                i24 = i20;
                i25 = i5 & 4096;
                if (i25 != 0) {
                    i26 = i24 | 384;
                } else if ((i4 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i27 = KeyResolver23.KEY_LENGTH;
                    } else {
                        i27 = 128;
                    }
                    i26 = i24 | i27;
                } else {
                    i26 = i24;
                }
                i28 = i5 & 8192;
                if (i28 != 0) {
                    i30 = i26 | 3072;
                } else {
                    i29 = i26;
                    if ((i4 & 3072) == 0) {
                        i30 = i29 | (composerStartRestartGroup.changed(mutableInteractionSource) ? 2048 : 1024);
                    } else {
                        i30 = i29;
                    }
                }
                i31 = i5 & 16384;
                if (i31 != 0) {
                    i32 = i30;
                    if ((i4 & 24576) == 0) {
                        i32 |= composerStartRestartGroup.changed(brush) ? 16384 : 8192;
                    }
                    i33 = i5 & 32768;
                    if (i33 != 0) {
                        i32 |= 196608;
                    } else if ((i4 & 196608) == 0) {
                        i32 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
                    }
                    i34 = i32;
                    if ((i6 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i6 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i3 & 1) != 0) {
                            if (i41 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i7 != 0) {
                                z4 = true;
                            }
                            if (i9 != 0) {
                                z5 = false;
                            }
                            if (i11 != 0) {
                                textStyle2 = TextStyle.INSTANCE.getDefault();
                            }
                            if (i13 != 0) {
                                keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                            }
                            if (i15 != 0) {
                                keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                            } else {
                                keyboardActions4 = keyboardActions2;
                            }
                            if (i17 != 0) {
                                z10 = false;
                            } else {
                                z10 = z3;
                            }
                            if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                                if (z10) {
                                    i37 = 1;
                                } else {
                                    i37 = Integer.MAX_VALUE;
                                }
                                i6 &= -1879048193;
                            } else {
                                i37 = i;
                            }
                            if (i19 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i22 != 0) {
                                none = VisualTransformation.INSTANCE.getNone();
                            } else {
                                none = visualTransformation;
                            }
                            if (i25 != 0) {
                                function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                    public final void invoke(TextLayoutResult textLayoutResult) {
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((TextLayoutResult) obj);
                                        return Unit.INSTANCE;
                                    }
                                };
                            } else {
                                function6 = function2;
                            }
                            if (i28 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                            keyboardActions5 = keyboardActions4;
                            if (i31 != 0) {
                                solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                            } else {
                                solidColor = brush;
                            }
                            if (i33 != 0) {
                                z11 = z4;
                                function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                            } else {
                                z11 = z4;
                                function3M465getLambda2$foundation_release = function3;
                            }
                            z12 = z5;
                        } else {
                            if (i41 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i7 != 0) {
                                z4 = true;
                            }
                            if (i9 != 0) {
                                z5 = false;
                            }
                            if (i11 != 0) {
                                textStyle2 = TextStyle.INSTANCE.getDefault();
                            }
                            if (i13 != 0) {
                                keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                            }
                            if (i15 != 0) {
                                keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                            } else {
                                keyboardActions4 = keyboardActions2;
                            }
                            if (i17 != 0) {
                                z10 = false;
                            } else {
                                z10 = z3;
                            }
                            if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                                if (z10) {
                                    i37 = 1;
                                } else {
                                    i37 = Integer.MAX_VALUE;
                                }
                                i6 &= -1879048193;
                            } else {
                                i37 = i;
                            }
                            if (i19 != 0) {
                                i38 = 1;
                            } else {
                                i38 = i2;
                            }
                            if (i22 != 0) {
                                none = VisualTransformation.INSTANCE.getNone();
                            } else {
                                none = visualTransformation;
                            }
                            if (i25 != 0) {
                                function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                    public final void invoke(TextLayoutResult textLayoutResult) {
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((TextLayoutResult) obj);
                                        return Unit.INSTANCE;
                                    }
                                };
                            } else {
                                function6 = function2;
                            }
                            if (i28 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                            keyboardActions5 = keyboardActions4;
                            if (i31 != 0) {
                                solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                            } else {
                                solidColor = brush;
                            }
                            if (i33 != 0) {
                                z11 = z4;
                                function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                            } else {
                                z11 = z4;
                                function3M465getLambda2$foundation_release = function3;
                            }
                            z12 = z5;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1804514146, i6, i34, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:866)");
                        }
                        ImeOptions imeOptions$foundation_release9 = keyboardOptions2.toImeOptions$foundation_release(z10);
                        KeyboardOptions keyboardOptions12 = keyboardOptions2;
                        VisualTransformation visualTransformation11 = none;
                        Brush brush11 = solidColor;
                        boolean z1111 = !z10;
                        if (z10) {
                            i39 = 1;
                        } else {
                            i39 = i38;
                        }
                        Modifier modifier12 = modifier2;
                        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function113 = function3M465getLambda2$foundation_release;
                        if (z10) {
                            i40 = 1;
                        } else {
                            i40 = i37;
                        }
                        if ((i6 & 14) == 4) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = z13 | ((i6 & 112) == 32);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z14) {
                            objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((TextFieldValue) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldValue textFieldValue2) {
                                    if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                        return;
                                    }
                                    function1.invoke(textFieldValue2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((TextFieldValue) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldValue textFieldValue2) {
                                    if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                        return;
                                    }
                                    function1.invoke(textFieldValue2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        int i410 = i34 << 9;
                        boolean z1112 = z10;
                        Function1<? super TextLayoutResult, Unit> function114 = function6;
                        MutableInteractionSource mutableInteractionSource12 = mutableInteractionSource3;
                        composer2 = composerStartRestartGroup;
                        TextStyle textStyle12 = textStyle2;
                        CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) objRememberedValue, modifier12, textStyle12, visualTransformation11, function114, mutableInteractionSource12, brush11, z1111, i40, i39, imeOptions$foundation_release9, keyboardActions5, z11, z12, function113, null, composer2, ((i6 >> 6) & 7168) | (i6 & 910) | (i410 & 57344) | (i410 & 458752) | (i410 & 3670016) | (i410 & 29360128), (i6 & 7168) | ((i6 >> 15) & 896) | (57344 & i6) | (i34 & 458752), 65536);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        keyboardActions3 = keyboardActions5;
                        function4 = function113;
                        i35 = i37;
                        i36 = i38;
                        z9 = z1112;
                        visualTransformation2 = visualTransformation11;
                        brush2 = brush11;
                        z7 = z11;
                        keyboardOptions3 = keyboardOptions12;
                        function5 = function114;
                        z8 = z12;
                        mutableInteractionSource2 = mutableInteractionSource12;
                        textStyle3 = textStyle12;
                        modifier3 = modifier12;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        i35 = i;
                        visualTransformation2 = visualTransformation;
                        function4 = function3;
                        z7 = z4;
                        keyboardActions3 = keyboardActions2;
                        z8 = z5;
                        textStyle3 = textStyle2;
                        keyboardOptions3 = keyboardOptions2;
                        modifier3 = modifier2;
                        z9 = z3;
                        i36 = i2;
                        function5 = function2;
                        mutableInteractionSource2 = mutableInteractionSource;
                        brush2 = brush;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.12
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i411) {
                                BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifier3, z7, z8, textStyle3, keyboardOptions3, keyboardActions3, z9, i35, i36, visualTransformation2, function5, mutableInteractionSource2, brush2, function4, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                            }
                        });
                    }
                }
                i32 = i30 | 24576;
                i33 = i5 & 32768;
                if (i33 != 0) {
                    i32 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    i32 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
                }
                i34 = i32;
                if ((i6 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i6 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i3 & 1) != 0) {
                        if (i41 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (i9 != 0) {
                            z5 = false;
                        }
                        if (i11 != 0) {
                            textStyle2 = TextStyle.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i15 != 0) {
                            keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions4 = keyboardActions2;
                        }
                        if (i17 != 0) {
                            z10 = false;
                        } else {
                            z10 = z3;
                        }
                        if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                            if (z10) {
                                i37 = 1;
                            } else {
                                i37 = Integer.MAX_VALUE;
                            }
                            i6 &= -1879048193;
                        } else {
                            i37 = i;
                        }
                        if (i19 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i22 != 0) {
                            none = VisualTransformation.INSTANCE.getNone();
                        } else {
                            none = visualTransformation;
                        }
                        if (i25 != 0) {
                            function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                public final void invoke(TextLayoutResult textLayoutResult) {
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((TextLayoutResult) obj);
                                    return Unit.INSTANCE;
                                }
                            };
                        } else {
                            function6 = function2;
                        }
                        if (i28 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        keyboardActions5 = keyboardActions4;
                        if (i31 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i33 != 0) {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                        } else {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = function3;
                        }
                        z12 = z5;
                    } else {
                        if (i41 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (i9 != 0) {
                            z5 = false;
                        }
                        if (i11 != 0) {
                            textStyle2 = TextStyle.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i15 != 0) {
                            keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions4 = keyboardActions2;
                        }
                        if (i17 != 0) {
                            z10 = false;
                        } else {
                            z10 = z3;
                        }
                        if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                            if (z10) {
                                i37 = 1;
                            } else {
                                i37 = Integer.MAX_VALUE;
                            }
                            i6 &= -1879048193;
                        } else {
                            i37 = i;
                        }
                        if (i19 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i22 != 0) {
                            none = VisualTransformation.INSTANCE.getNone();
                        } else {
                            none = visualTransformation;
                        }
                        if (i25 != 0) {
                            function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                public final void invoke(TextLayoutResult textLayoutResult) {
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((TextLayoutResult) obj);
                                    return Unit.INSTANCE;
                                }
                            };
                        } else {
                            function6 = function2;
                        }
                        if (i28 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        keyboardActions5 = keyboardActions4;
                        if (i31 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i33 != 0) {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                        } else {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = function3;
                        }
                        z12 = z5;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1804514146, i6, i34, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:866)");
                    }
                    ImeOptions imeOptions$foundation_release10 = keyboardOptions2.toImeOptions$foundation_release(z10);
                    KeyboardOptions keyboardOptions13 = keyboardOptions2;
                    VisualTransformation visualTransformation12 = none;
                    Brush brush12 = solidColor;
                    boolean z1113 = !z10;
                    if (z10) {
                        i39 = 1;
                    } else {
                        i39 = i38;
                    }
                    Modifier modifier13 = modifier2;
                    Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function115 = function3M465getLambda2$foundation_release;
                    if (z10) {
                        i40 = 1;
                    } else {
                        i40 = i37;
                    }
                    if ((i6 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = z13 | ((i6 & 112) == 32);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z14) {
                        objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((TextFieldValue) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldValue textFieldValue2) {
                                if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                    return;
                                }
                                function1.invoke(textFieldValue2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((TextFieldValue) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldValue textFieldValue2) {
                                if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                    return;
                                }
                                function1.invoke(textFieldValue2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    int i411 = i34 << 9;
                    boolean z1114 = z10;
                    Function1<? super TextLayoutResult, Unit> function116 = function6;
                    MutableInteractionSource mutableInteractionSource13 = mutableInteractionSource3;
                    composer2 = composerStartRestartGroup;
                    TextStyle textStyle13 = textStyle2;
                    CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) objRememberedValue, modifier13, textStyle13, visualTransformation12, function116, mutableInteractionSource13, brush12, z1113, i40, i39, imeOptions$foundation_release10, keyboardActions5, z11, z12, function115, null, composer2, ((i6 >> 6) & 7168) | (i6 & 910) | (i411 & 57344) | (i411 & 458752) | (i411 & 3670016) | (i411 & 29360128), (i6 & 7168) | ((i6 >> 15) & 896) | (57344 & i6) | (i34 & 458752), 65536);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    keyboardActions3 = keyboardActions5;
                    function4 = function115;
                    i35 = i37;
                    i36 = i38;
                    z9 = z1114;
                    visualTransformation2 = visualTransformation12;
                    brush2 = brush12;
                    z7 = z11;
                    keyboardOptions3 = keyboardOptions13;
                    function5 = function116;
                    z8 = z12;
                    mutableInteractionSource2 = mutableInteractionSource13;
                    textStyle3 = textStyle13;
                    modifier3 = modifier13;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    i35 = i;
                    visualTransformation2 = visualTransformation;
                    function4 = function3;
                    z7 = z4;
                    keyboardActions3 = keyboardActions2;
                    z8 = z5;
                    textStyle3 = textStyle2;
                    keyboardOptions3 = keyboardOptions2;
                    modifier3 = modifier2;
                    z9 = z3;
                    i36 = i2;
                    function5 = function2;
                    mutableInteractionSource2 = mutableInteractionSource;
                    brush2 = brush;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.12
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i412) {
                            BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifier3, z7, z8, textStyle3, keyboardOptions3, keyboardActions3, z9, i35, i36, visualTransformation2, function5, mutableInteractionSource2, brush2, function4, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                        }
                    });
                }
            }
            i6 |= 24576;
            z5 = z2;
            i11 = i5 & 32;
            if (i11 != 0) {
                i6 |= 196608;
                textStyle2 = textStyle;
            } else {
                textStyle2 = textStyle;
                if ((i3 & 196608) == 0) {
                    if (composerStartRestartGroup.changed(textStyle2)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i6 |= i12;
                }
            }
            i13 = i5 & 64;
            if (i13 != 0) {
                i6 |= 1572864;
                keyboardOptions2 = keyboardOptions;
            } else {
                keyboardOptions2 = keyboardOptions;
                if ((i3 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(keyboardOptions2)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
            }
            i15 = i5 & 128;
            if (i15 != 0) {
                i6 |= 12582912;
                keyboardActions2 = keyboardActions;
            } else {
                keyboardActions2 = keyboardActions;
                if ((i3 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(keyboardActions2)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
            }
            i17 = i5 & KeyResolver23.KEY_LENGTH;
            if (i17 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i6 |= i18;
            }
            if ((i3 & 805306368) != 0) {
                i6 |= ((i5 & AESEncryption23.CIPHER_CHUNK) == 0 || !composerStartRestartGroup.changed(i)) ? 268435456 : 536870912;
            }
            i19 = i5 & 1024;
            if (i19 != 0) {
                i20 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerStartRestartGroup.changed(i2)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i4 | i21;
            } else {
                i20 = i4;
            }
            i22 = i5 & 2048;
            if (i22 != 0) {
                i20 |= 48;
            } else if ((i4 & 48) != 0) {
                if (composerStartRestartGroup.changed(visualTransformation)) {
                    i23 = 32;
                } else {
                    i23 = 16;
                }
                i20 |= i23;
            }
            i24 = i20;
            i25 = i5 & 4096;
            if (i25 != 0) {
                i26 = i24 | 384;
            } else if ((i4 & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i27 = KeyResolver23.KEY_LENGTH;
                } else {
                    i27 = 128;
                }
                i26 = i24 | i27;
            } else {
                i26 = i24;
            }
            i28 = i5 & 8192;
            if (i28 != 0) {
                i30 = i26 | 3072;
            } else {
                i29 = i26;
                if ((i4 & 3072) == 0) {
                    i30 = i29 | (composerStartRestartGroup.changed(mutableInteractionSource) ? 2048 : 1024);
                } else {
                    i30 = i29;
                }
            }
            i31 = i5 & 16384;
            if (i31 != 0) {
                i32 = i30;
                if ((i4 & 24576) == 0) {
                    i32 |= composerStartRestartGroup.changed(brush) ? 16384 : 8192;
                }
                i33 = i5 & 32768;
                if (i33 != 0) {
                    i32 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    i32 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
                }
                i34 = i32;
                if ((i6 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i6 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i3 & 1) != 0) {
                        if (i41 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (i9 != 0) {
                            z5 = false;
                        }
                        if (i11 != 0) {
                            textStyle2 = TextStyle.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i15 != 0) {
                            keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions4 = keyboardActions2;
                        }
                        if (i17 != 0) {
                            z10 = false;
                        } else {
                            z10 = z3;
                        }
                        if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                            if (z10) {
                                i37 = 1;
                            } else {
                                i37 = Integer.MAX_VALUE;
                            }
                            i6 &= -1879048193;
                        } else {
                            i37 = i;
                        }
                        if (i19 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i22 != 0) {
                            none = VisualTransformation.INSTANCE.getNone();
                        } else {
                            none = visualTransformation;
                        }
                        if (i25 != 0) {
                            function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                public final void invoke(TextLayoutResult textLayoutResult) {
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((TextLayoutResult) obj);
                                    return Unit.INSTANCE;
                                }
                            };
                        } else {
                            function6 = function2;
                        }
                        if (i28 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        keyboardActions5 = keyboardActions4;
                        if (i31 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i33 != 0) {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                        } else {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = function3;
                        }
                        z12 = z5;
                    } else {
                        if (i41 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (i9 != 0) {
                            z5 = false;
                        }
                        if (i11 != 0) {
                            textStyle2 = TextStyle.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i15 != 0) {
                            keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions4 = keyboardActions2;
                        }
                        if (i17 != 0) {
                            z10 = false;
                        } else {
                            z10 = z3;
                        }
                        if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                            if (z10) {
                                i37 = 1;
                            } else {
                                i37 = Integer.MAX_VALUE;
                            }
                            i6 &= -1879048193;
                        } else {
                            i37 = i;
                        }
                        if (i19 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i22 != 0) {
                            none = VisualTransformation.INSTANCE.getNone();
                        } else {
                            none = visualTransformation;
                        }
                        if (i25 != 0) {
                            function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                public final void invoke(TextLayoutResult textLayoutResult) {
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((TextLayoutResult) obj);
                                    return Unit.INSTANCE;
                                }
                            };
                        } else {
                            function6 = function2;
                        }
                        if (i28 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        keyboardActions5 = keyboardActions4;
                        if (i31 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i33 != 0) {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                        } else {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = function3;
                        }
                        z12 = z5;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1804514146, i6, i34, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:866)");
                    }
                    ImeOptions imeOptions$foundation_release11 = keyboardOptions2.toImeOptions$foundation_release(z10);
                    KeyboardOptions keyboardOptions14 = keyboardOptions2;
                    VisualTransformation visualTransformation13 = none;
                    Brush brush13 = solidColor;
                    boolean z1115 = !z10;
                    if (z10) {
                        i39 = 1;
                    } else {
                        i39 = i38;
                    }
                    Modifier modifier14 = modifier2;
                    Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function117 = function3M465getLambda2$foundation_release;
                    if (z10) {
                        i40 = 1;
                    } else {
                        i40 = i37;
                    }
                    if ((i6 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = z13 | ((i6 & 112) == 32);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z14) {
                        objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((TextFieldValue) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldValue textFieldValue2) {
                                if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                    return;
                                }
                                function1.invoke(textFieldValue2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((TextFieldValue) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldValue textFieldValue2) {
                                if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                    return;
                                }
                                function1.invoke(textFieldValue2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    int i412 = i34 << 9;
                    boolean z1116 = z10;
                    Function1<? super TextLayoutResult, Unit> function118 = function6;
                    MutableInteractionSource mutableInteractionSource14 = mutableInteractionSource3;
                    composer2 = composerStartRestartGroup;
                    TextStyle textStyle14 = textStyle2;
                    CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) objRememberedValue, modifier14, textStyle14, visualTransformation13, function118, mutableInteractionSource14, brush13, z1115, i40, i39, imeOptions$foundation_release11, keyboardActions5, z11, z12, function117, null, composer2, ((i6 >> 6) & 7168) | (i6 & 910) | (i412 & 57344) | (i412 & 458752) | (i412 & 3670016) | (i412 & 29360128), (i6 & 7168) | ((i6 >> 15) & 896) | (57344 & i6) | (i34 & 458752), 65536);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    keyboardActions3 = keyboardActions5;
                    function4 = function117;
                    i35 = i37;
                    i36 = i38;
                    z9 = z1116;
                    visualTransformation2 = visualTransformation13;
                    brush2 = brush13;
                    z7 = z11;
                    keyboardOptions3 = keyboardOptions14;
                    function5 = function118;
                    z8 = z12;
                    mutableInteractionSource2 = mutableInteractionSource14;
                    textStyle3 = textStyle14;
                    modifier3 = modifier14;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    i35 = i;
                    visualTransformation2 = visualTransformation;
                    function4 = function3;
                    z7 = z4;
                    keyboardActions3 = keyboardActions2;
                    z8 = z5;
                    textStyle3 = textStyle2;
                    keyboardOptions3 = keyboardOptions2;
                    modifier3 = modifier2;
                    z9 = z3;
                    i36 = i2;
                    function5 = function2;
                    mutableInteractionSource2 = mutableInteractionSource;
                    brush2 = brush;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.12
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i413) {
                            BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifier3, z7, z8, textStyle3, keyboardOptions3, keyboardActions3, z9, i35, i36, visualTransformation2, function5, mutableInteractionSource2, brush2, function4, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                        }
                    });
                }
            }
            i32 = i30 | 24576;
            i33 = i5 & 32768;
            if (i33 != 0) {
                i32 |= 196608;
            } else if ((i4 & 196608) == 0) {
                i32 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
            }
            i34 = i32;
            if ((i6 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z6, i6 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i3 & 1) != 0) {
                    if (i41 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (i9 != 0) {
                        z5 = false;
                    }
                    if (i11 != 0) {
                        textStyle2 = TextStyle.INSTANCE.getDefault();
                    }
                    if (i13 != 0) {
                        keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                    }
                    if (i15 != 0) {
                        keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                    } else {
                        keyboardActions4 = keyboardActions2;
                    }
                    if (i17 != 0) {
                        z10 = false;
                    } else {
                        z10 = z3;
                    }
                    if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                        if (z10) {
                            i37 = 1;
                        } else {
                            i37 = Integer.MAX_VALUE;
                        }
                        i6 &= -1879048193;
                    } else {
                        i37 = i;
                    }
                    if (i19 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i22 != 0) {
                        none = VisualTransformation.INSTANCE.getNone();
                    } else {
                        none = visualTransformation;
                    }
                    if (i25 != 0) {
                        function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                            public final void invoke(TextLayoutResult textLayoutResult) {
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((TextLayoutResult) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        function6 = function2;
                    }
                    if (i28 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    keyboardActions5 = keyboardActions4;
                    if (i31 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i33 != 0) {
                        z11 = z4;
                        function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                    } else {
                        z11 = z4;
                        function3M465getLambda2$foundation_release = function3;
                    }
                    z12 = z5;
                } else {
                    if (i41 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (i9 != 0) {
                        z5 = false;
                    }
                    if (i11 != 0) {
                        textStyle2 = TextStyle.INSTANCE.getDefault();
                    }
                    if (i13 != 0) {
                        keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                    }
                    if (i15 != 0) {
                        keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                    } else {
                        keyboardActions4 = keyboardActions2;
                    }
                    if (i17 != 0) {
                        z10 = false;
                    } else {
                        z10 = z3;
                    }
                    if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                        if (z10) {
                            i37 = 1;
                        } else {
                            i37 = Integer.MAX_VALUE;
                        }
                        i6 &= -1879048193;
                    } else {
                        i37 = i;
                    }
                    if (i19 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i22 != 0) {
                        none = VisualTransformation.INSTANCE.getNone();
                    } else {
                        none = visualTransformation;
                    }
                    if (i25 != 0) {
                        function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                            public final void invoke(TextLayoutResult textLayoutResult) {
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((TextLayoutResult) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        function6 = function2;
                    }
                    if (i28 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    keyboardActions5 = keyboardActions4;
                    if (i31 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i33 != 0) {
                        z11 = z4;
                        function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                    } else {
                        z11 = z4;
                        function3M465getLambda2$foundation_release = function3;
                    }
                    z12 = z5;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1804514146, i6, i34, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:866)");
                }
                ImeOptions imeOptions$foundation_release12 = keyboardOptions2.toImeOptions$foundation_release(z10);
                KeyboardOptions keyboardOptions15 = keyboardOptions2;
                VisualTransformation visualTransformation14 = none;
                Brush brush14 = solidColor;
                boolean z1117 = !z10;
                if (z10) {
                    i39 = 1;
                } else {
                    i39 = i38;
                }
                Modifier modifier15 = modifier2;
                Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function119 = function3M465getLambda2$foundation_release;
                if (z10) {
                    i40 = 1;
                } else {
                    i40 = i37;
                }
                if ((i6 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = z13 | ((i6 & 112) == 32);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z14) {
                    objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((TextFieldValue) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(TextFieldValue textFieldValue2) {
                            if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                return;
                            }
                            function1.invoke(textFieldValue2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((TextFieldValue) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(TextFieldValue textFieldValue2) {
                            if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                return;
                            }
                            function1.invoke(textFieldValue2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                int i413 = i34 << 9;
                boolean z1118 = z10;
                Function1<? super TextLayoutResult, Unit> function1110 = function6;
                MutableInteractionSource mutableInteractionSource15 = mutableInteractionSource3;
                composer2 = composerStartRestartGroup;
                TextStyle textStyle15 = textStyle2;
                CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) objRememberedValue, modifier15, textStyle15, visualTransformation14, function1110, mutableInteractionSource15, brush14, z1117, i40, i39, imeOptions$foundation_release12, keyboardActions5, z11, z12, function119, null, composer2, ((i6 >> 6) & 7168) | (i6 & 910) | (i413 & 57344) | (i413 & 458752) | (i413 & 3670016) | (i413 & 29360128), (i6 & 7168) | ((i6 >> 15) & 896) | (57344 & i6) | (i34 & 458752), 65536);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                keyboardActions3 = keyboardActions5;
                function4 = function119;
                i35 = i37;
                i36 = i38;
                z9 = z1118;
                visualTransformation2 = visualTransformation14;
                brush2 = brush14;
                z7 = z11;
                keyboardOptions3 = keyboardOptions15;
                function5 = function1110;
                z8 = z12;
                mutableInteractionSource2 = mutableInteractionSource15;
                textStyle3 = textStyle15;
                modifier3 = modifier15;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                i35 = i;
                visualTransformation2 = visualTransformation;
                function4 = function3;
                z7 = z4;
                keyboardActions3 = keyboardActions2;
                z8 = z5;
                textStyle3 = textStyle2;
                keyboardOptions3 = keyboardOptions2;
                modifier3 = modifier2;
                z9 = z3;
                i36 = i2;
                function5 = function2;
                mutableInteractionSource2 = mutableInteractionSource;
                brush2 = brush;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.12
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i414) {
                        BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifier3, z7, z8, textStyle3, keyboardOptions3, keyboardActions3, z9, i35, i36, visualTransformation2, function5, mutableInteractionSource2, brush2, function4, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                    }
                });
            }
        }
        i6 |= 3072;
        z4 = z;
        i9 = i5 & 16;
        if (i9 != 0) {
            if ((i3 & 24576) == 0) {
                z5 = z2;
                if (composerStartRestartGroup.changed(z5)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i6 |= i10;
            }
            i11 = i5 & 32;
            if (i11 != 0) {
                i6 |= 196608;
                textStyle2 = textStyle;
            } else {
                textStyle2 = textStyle;
                if ((i3 & 196608) == 0) {
                    if (composerStartRestartGroup.changed(textStyle2)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i6 |= i12;
                }
            }
            i13 = i5 & 64;
            if (i13 != 0) {
                i6 |= 1572864;
                keyboardOptions2 = keyboardOptions;
            } else {
                keyboardOptions2 = keyboardOptions;
                if ((i3 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(keyboardOptions2)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
            }
            i15 = i5 & 128;
            if (i15 != 0) {
                i6 |= 12582912;
                keyboardActions2 = keyboardActions;
            } else {
                keyboardActions2 = keyboardActions;
                if ((i3 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(keyboardActions2)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
            }
            i17 = i5 & KeyResolver23.KEY_LENGTH;
            if (i17 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i6 |= i18;
            }
            if ((i3 & 805306368) != 0) {
                i6 |= ((i5 & AESEncryption23.CIPHER_CHUNK) == 0 || !composerStartRestartGroup.changed(i)) ? 268435456 : 536870912;
            }
            i19 = i5 & 1024;
            if (i19 != 0) {
                i20 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerStartRestartGroup.changed(i2)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i4 | i21;
            } else {
                i20 = i4;
            }
            i22 = i5 & 2048;
            if (i22 != 0) {
                i20 |= 48;
            } else if ((i4 & 48) != 0) {
                if (composerStartRestartGroup.changed(visualTransformation)) {
                    i23 = 32;
                } else {
                    i23 = 16;
                }
                i20 |= i23;
            }
            i24 = i20;
            i25 = i5 & 4096;
            if (i25 != 0) {
                i26 = i24 | 384;
            } else if ((i4 & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i27 = KeyResolver23.KEY_LENGTH;
                } else {
                    i27 = 128;
                }
                i26 = i24 | i27;
            } else {
                i26 = i24;
            }
            i28 = i5 & 8192;
            if (i28 != 0) {
                i30 = i26 | 3072;
            } else {
                i29 = i26;
                if ((i4 & 3072) == 0) {
                    i30 = i29 | (composerStartRestartGroup.changed(mutableInteractionSource) ? 2048 : 1024);
                } else {
                    i30 = i29;
                }
            }
            i31 = i5 & 16384;
            if (i31 != 0) {
                i32 = i30;
                if ((i4 & 24576) == 0) {
                    i32 |= composerStartRestartGroup.changed(brush) ? 16384 : 8192;
                }
                i33 = i5 & 32768;
                if (i33 != 0) {
                    i32 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    i32 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
                }
                i34 = i32;
                if ((i6 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i6 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i3 & 1) != 0) {
                        if (i41 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (i9 != 0) {
                            z5 = false;
                        }
                        if (i11 != 0) {
                            textStyle2 = TextStyle.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i15 != 0) {
                            keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions4 = keyboardActions2;
                        }
                        if (i17 != 0) {
                            z10 = false;
                        } else {
                            z10 = z3;
                        }
                        if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                            if (z10) {
                                i37 = 1;
                            } else {
                                i37 = Integer.MAX_VALUE;
                            }
                            i6 &= -1879048193;
                        } else {
                            i37 = i;
                        }
                        if (i19 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i22 != 0) {
                            none = VisualTransformation.INSTANCE.getNone();
                        } else {
                            none = visualTransformation;
                        }
                        if (i25 != 0) {
                            function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                public final void invoke(TextLayoutResult textLayoutResult) {
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((TextLayoutResult) obj);
                                    return Unit.INSTANCE;
                                }
                            };
                        } else {
                            function6 = function2;
                        }
                        if (i28 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        keyboardActions5 = keyboardActions4;
                        if (i31 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i33 != 0) {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                        } else {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = function3;
                        }
                        z12 = z5;
                    } else {
                        if (i41 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if (i9 != 0) {
                            z5 = false;
                        }
                        if (i11 != 0) {
                            textStyle2 = TextStyle.INSTANCE.getDefault();
                        }
                        if (i13 != 0) {
                            keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                        }
                        if (i15 != 0) {
                            keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                        } else {
                            keyboardActions4 = keyboardActions2;
                        }
                        if (i17 != 0) {
                            z10 = false;
                        } else {
                            z10 = z3;
                        }
                        if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                            if (z10) {
                                i37 = 1;
                            } else {
                                i37 = Integer.MAX_VALUE;
                            }
                            i6 &= -1879048193;
                        } else {
                            i37 = i;
                        }
                        if (i19 != 0) {
                            i38 = 1;
                        } else {
                            i38 = i2;
                        }
                        if (i22 != 0) {
                            none = VisualTransformation.INSTANCE.getNone();
                        } else {
                            none = visualTransformation;
                        }
                        if (i25 != 0) {
                            function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                                public final void invoke(TextLayoutResult textLayoutResult) {
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((TextLayoutResult) obj);
                                    return Unit.INSTANCE;
                                }
                            };
                        } else {
                            function6 = function2;
                        }
                        if (i28 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        keyboardActions5 = keyboardActions4;
                        if (i31 != 0) {
                            solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                        } else {
                            solidColor = brush;
                        }
                        if (i33 != 0) {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                        } else {
                            z11 = z4;
                            function3M465getLambda2$foundation_release = function3;
                        }
                        z12 = z5;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1804514146, i6, i34, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:866)");
                    }
                    ImeOptions imeOptions$foundation_release13 = keyboardOptions2.toImeOptions$foundation_release(z10);
                    KeyboardOptions keyboardOptions16 = keyboardOptions2;
                    VisualTransformation visualTransformation15 = none;
                    Brush brush15 = solidColor;
                    boolean z1119 = !z10;
                    if (z10) {
                        i39 = 1;
                    } else {
                        i39 = i38;
                    }
                    Modifier modifier16 = modifier2;
                    Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function1111 = function3M465getLambda2$foundation_release;
                    if (z10) {
                        i40 = 1;
                    } else {
                        i40 = i37;
                    }
                    if ((i6 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = z13 | ((i6 & 112) == 32);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z14) {
                        objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((TextFieldValue) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldValue textFieldValue2) {
                                if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                    return;
                                }
                                function1.invoke(textFieldValue2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((TextFieldValue) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldValue textFieldValue2) {
                                if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                    return;
                                }
                                function1.invoke(textFieldValue2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    int i414 = i34 << 9;
                    boolean z11110 = z10;
                    Function1<? super TextLayoutResult, Unit> function1112 = function6;
                    MutableInteractionSource mutableInteractionSource16 = mutableInteractionSource3;
                    composer2 = composerStartRestartGroup;
                    TextStyle textStyle16 = textStyle2;
                    CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) objRememberedValue, modifier16, textStyle16, visualTransformation15, function1112, mutableInteractionSource16, brush15, z1119, i40, i39, imeOptions$foundation_release13, keyboardActions5, z11, z12, function1111, null, composer2, ((i6 >> 6) & 7168) | (i6 & 910) | (i414 & 57344) | (i414 & 458752) | (i414 & 3670016) | (i414 & 29360128), (i6 & 7168) | ((i6 >> 15) & 896) | (57344 & i6) | (i34 & 458752), 65536);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    keyboardActions3 = keyboardActions5;
                    function4 = function1111;
                    i35 = i37;
                    i36 = i38;
                    z9 = z11110;
                    visualTransformation2 = visualTransformation15;
                    brush2 = brush15;
                    z7 = z11;
                    keyboardOptions3 = keyboardOptions16;
                    function5 = function1112;
                    z8 = z12;
                    mutableInteractionSource2 = mutableInteractionSource16;
                    textStyle3 = textStyle16;
                    modifier3 = modifier16;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    i35 = i;
                    visualTransformation2 = visualTransformation;
                    function4 = function3;
                    z7 = z4;
                    keyboardActions3 = keyboardActions2;
                    z8 = z5;
                    textStyle3 = textStyle2;
                    keyboardOptions3 = keyboardOptions2;
                    modifier3 = modifier2;
                    z9 = z3;
                    i36 = i2;
                    function5 = function2;
                    mutableInteractionSource2 = mutableInteractionSource;
                    brush2 = brush;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.12
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i415) {
                            BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifier3, z7, z8, textStyle3, keyboardOptions3, keyboardActions3, z9, i35, i36, visualTransformation2, function5, mutableInteractionSource2, brush2, function4, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                        }
                    });
                }
            }
            i32 = i30 | 24576;
            i33 = i5 & 32768;
            if (i33 != 0) {
                i32 |= 196608;
            } else if ((i4 & 196608) == 0) {
                i32 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
            }
            i34 = i32;
            if ((i6 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z6, i6 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i3 & 1) != 0) {
                    if (i41 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (i9 != 0) {
                        z5 = false;
                    }
                    if (i11 != 0) {
                        textStyle2 = TextStyle.INSTANCE.getDefault();
                    }
                    if (i13 != 0) {
                        keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                    }
                    if (i15 != 0) {
                        keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                    } else {
                        keyboardActions4 = keyboardActions2;
                    }
                    if (i17 != 0) {
                        z10 = false;
                    } else {
                        z10 = z3;
                    }
                    if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                        if (z10) {
                            i37 = 1;
                        } else {
                            i37 = Integer.MAX_VALUE;
                        }
                        i6 &= -1879048193;
                    } else {
                        i37 = i;
                    }
                    if (i19 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i22 != 0) {
                        none = VisualTransformation.INSTANCE.getNone();
                    } else {
                        none = visualTransformation;
                    }
                    if (i25 != 0) {
                        function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                            public final void invoke(TextLayoutResult textLayoutResult) {
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((TextLayoutResult) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        function6 = function2;
                    }
                    if (i28 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    keyboardActions5 = keyboardActions4;
                    if (i31 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i33 != 0) {
                        z11 = z4;
                        function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                    } else {
                        z11 = z4;
                        function3M465getLambda2$foundation_release = function3;
                    }
                    z12 = z5;
                } else {
                    if (i41 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (i9 != 0) {
                        z5 = false;
                    }
                    if (i11 != 0) {
                        textStyle2 = TextStyle.INSTANCE.getDefault();
                    }
                    if (i13 != 0) {
                        keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                    }
                    if (i15 != 0) {
                        keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                    } else {
                        keyboardActions4 = keyboardActions2;
                    }
                    if (i17 != 0) {
                        z10 = false;
                    } else {
                        z10 = z3;
                    }
                    if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                        if (z10) {
                            i37 = 1;
                        } else {
                            i37 = Integer.MAX_VALUE;
                        }
                        i6 &= -1879048193;
                    } else {
                        i37 = i;
                    }
                    if (i19 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i22 != 0) {
                        none = VisualTransformation.INSTANCE.getNone();
                    } else {
                        none = visualTransformation;
                    }
                    if (i25 != 0) {
                        function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                            public final void invoke(TextLayoutResult textLayoutResult) {
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((TextLayoutResult) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        function6 = function2;
                    }
                    if (i28 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    keyboardActions5 = keyboardActions4;
                    if (i31 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i33 != 0) {
                        z11 = z4;
                        function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                    } else {
                        z11 = z4;
                        function3M465getLambda2$foundation_release = function3;
                    }
                    z12 = z5;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1804514146, i6, i34, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:866)");
                }
                ImeOptions imeOptions$foundation_release14 = keyboardOptions2.toImeOptions$foundation_release(z10);
                KeyboardOptions keyboardOptions17 = keyboardOptions2;
                VisualTransformation visualTransformation16 = none;
                Brush brush16 = solidColor;
                boolean z11111 = !z10;
                if (z10) {
                    i39 = 1;
                } else {
                    i39 = i38;
                }
                Modifier modifier17 = modifier2;
                Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function1113 = function3M465getLambda2$foundation_release;
                if (z10) {
                    i40 = 1;
                } else {
                    i40 = i37;
                }
                if ((i6 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = z13 | ((i6 & 112) == 32);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z14) {
                    objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((TextFieldValue) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(TextFieldValue textFieldValue2) {
                            if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                return;
                            }
                            function1.invoke(textFieldValue2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((TextFieldValue) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(TextFieldValue textFieldValue2) {
                            if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                return;
                            }
                            function1.invoke(textFieldValue2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                int i415 = i34 << 9;
                boolean z11112 = z10;
                Function1<? super TextLayoutResult, Unit> function1114 = function6;
                MutableInteractionSource mutableInteractionSource17 = mutableInteractionSource3;
                composer2 = composerStartRestartGroup;
                TextStyle textStyle17 = textStyle2;
                CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) objRememberedValue, modifier17, textStyle17, visualTransformation16, function1114, mutableInteractionSource17, brush16, z11111, i40, i39, imeOptions$foundation_release14, keyboardActions5, z11, z12, function1113, null, composer2, ((i6 >> 6) & 7168) | (i6 & 910) | (i415 & 57344) | (i415 & 458752) | (i415 & 3670016) | (i415 & 29360128), (i6 & 7168) | ((i6 >> 15) & 896) | (57344 & i6) | (i34 & 458752), 65536);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                keyboardActions3 = keyboardActions5;
                function4 = function1113;
                i35 = i37;
                i36 = i38;
                z9 = z11112;
                visualTransformation2 = visualTransformation16;
                brush2 = brush16;
                z7 = z11;
                keyboardOptions3 = keyboardOptions17;
                function5 = function1114;
                z8 = z12;
                mutableInteractionSource2 = mutableInteractionSource17;
                textStyle3 = textStyle17;
                modifier3 = modifier17;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                i35 = i;
                visualTransformation2 = visualTransformation;
                function4 = function3;
                z7 = z4;
                keyboardActions3 = keyboardActions2;
                z8 = z5;
                textStyle3 = textStyle2;
                keyboardOptions3 = keyboardOptions2;
                modifier3 = modifier2;
                z9 = z3;
                i36 = i2;
                function5 = function2;
                mutableInteractionSource2 = mutableInteractionSource;
                brush2 = brush;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.12
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i416) {
                        BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifier3, z7, z8, textStyle3, keyboardOptions3, keyboardActions3, z9, i35, i36, visualTransformation2, function5, mutableInteractionSource2, brush2, function4, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                    }
                });
            }
        }
        i6 |= 24576;
        z5 = z2;
        i11 = i5 & 32;
        if (i11 != 0) {
            i6 |= 196608;
            textStyle2 = textStyle;
        } else {
            textStyle2 = textStyle;
            if ((i3 & 196608) == 0) {
                if (composerStartRestartGroup.changed(textStyle2)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i6 |= i12;
            }
        }
        i13 = i5 & 64;
        if (i13 != 0) {
            i6 |= 1572864;
            keyboardOptions2 = keyboardOptions;
        } else {
            keyboardOptions2 = keyboardOptions;
            if ((i3 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(keyboardOptions2)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i6 |= i14;
            }
        }
        i15 = i5 & 128;
        if (i15 != 0) {
            i6 |= 12582912;
            keyboardActions2 = keyboardActions;
        } else {
            keyboardActions2 = keyboardActions;
            if ((i3 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(keyboardActions2)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i6 |= i16;
            }
        }
        i17 = i5 & KeyResolver23.KEY_LENGTH;
        if (i17 != 0) {
            i6 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerStartRestartGroup.changed(z3)) {
                i18 = 67108864;
            } else {
                i18 = 33554432;
            }
            i6 |= i18;
        }
        if ((i3 & 805306368) != 0) {
            i6 |= ((i5 & AESEncryption23.CIPHER_CHUNK) == 0 || !composerStartRestartGroup.changed(i)) ? 268435456 : 536870912;
        }
        i19 = i5 & 1024;
        if (i19 != 0) {
            i20 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (composerStartRestartGroup.changed(i2)) {
                i21 = 4;
            } else {
                i21 = 2;
            }
            i20 = i4 | i21;
        } else {
            i20 = i4;
        }
        i22 = i5 & 2048;
        if (i22 != 0) {
            i20 |= 48;
        } else if ((i4 & 48) != 0) {
            if (composerStartRestartGroup.changed(visualTransformation)) {
                i23 = 32;
            } else {
                i23 = 16;
            }
            i20 |= i23;
        }
        i24 = i20;
        i25 = i5 & 4096;
        if (i25 != 0) {
            i26 = i24 | 384;
        } else if ((i4 & 384) == 0) {
            if (composerStartRestartGroup.changedInstance(function2)) {
                i27 = KeyResolver23.KEY_LENGTH;
            } else {
                i27 = 128;
            }
            i26 = i24 | i27;
        } else {
            i26 = i24;
        }
        i28 = i5 & 8192;
        if (i28 != 0) {
            i30 = i26 | 3072;
        } else {
            i29 = i26;
            if ((i4 & 3072) == 0) {
                i30 = i29 | (composerStartRestartGroup.changed(mutableInteractionSource) ? 2048 : 1024);
            } else {
                i30 = i29;
            }
        }
        i31 = i5 & 16384;
        if (i31 != 0) {
            i32 = i30;
            if ((i4 & 24576) == 0) {
                i32 |= composerStartRestartGroup.changed(brush) ? 16384 : 8192;
            }
            i33 = i5 & 32768;
            if (i33 != 0) {
                i32 |= 196608;
            } else if ((i4 & 196608) == 0) {
                i32 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
            }
            i34 = i32;
            if ((i6 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z6, i6 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i3 & 1) != 0) {
                    if (i41 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (i9 != 0) {
                        z5 = false;
                    }
                    if (i11 != 0) {
                        textStyle2 = TextStyle.INSTANCE.getDefault();
                    }
                    if (i13 != 0) {
                        keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                    }
                    if (i15 != 0) {
                        keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                    } else {
                        keyboardActions4 = keyboardActions2;
                    }
                    if (i17 != 0) {
                        z10 = false;
                    } else {
                        z10 = z3;
                    }
                    if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                        if (z10) {
                            i37 = 1;
                        } else {
                            i37 = Integer.MAX_VALUE;
                        }
                        i6 &= -1879048193;
                    } else {
                        i37 = i;
                    }
                    if (i19 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i22 != 0) {
                        none = VisualTransformation.INSTANCE.getNone();
                    } else {
                        none = visualTransformation;
                    }
                    if (i25 != 0) {
                        function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                            public final void invoke(TextLayoutResult textLayoutResult) {
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((TextLayoutResult) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        function6 = function2;
                    }
                    if (i28 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    keyboardActions5 = keyboardActions4;
                    if (i31 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i33 != 0) {
                        z11 = z4;
                        function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                    } else {
                        z11 = z4;
                        function3M465getLambda2$foundation_release = function3;
                    }
                    z12 = z5;
                } else {
                    if (i41 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if (i9 != 0) {
                        z5 = false;
                    }
                    if (i11 != 0) {
                        textStyle2 = TextStyle.INSTANCE.getDefault();
                    }
                    if (i13 != 0) {
                        keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                    }
                    if (i15 != 0) {
                        keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                    } else {
                        keyboardActions4 = keyboardActions2;
                    }
                    if (i17 != 0) {
                        z10 = false;
                    } else {
                        z10 = z3;
                    }
                    if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                        if (z10) {
                            i37 = 1;
                        } else {
                            i37 = Integer.MAX_VALUE;
                        }
                        i6 &= -1879048193;
                    } else {
                        i37 = i;
                    }
                    if (i19 != 0) {
                        i38 = 1;
                    } else {
                        i38 = i2;
                    }
                    if (i22 != 0) {
                        none = VisualTransformation.INSTANCE.getNone();
                    } else {
                        none = visualTransformation;
                    }
                    if (i25 != 0) {
                        function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                            public final void invoke(TextLayoutResult textLayoutResult) {
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((TextLayoutResult) obj);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        function6 = function2;
                    }
                    if (i28 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    keyboardActions5 = keyboardActions4;
                    if (i31 != 0) {
                        solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                    } else {
                        solidColor = brush;
                    }
                    if (i33 != 0) {
                        z11 = z4;
                        function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                    } else {
                        z11 = z4;
                        function3M465getLambda2$foundation_release = function3;
                    }
                    z12 = z5;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1804514146, i6, i34, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:866)");
                }
                ImeOptions imeOptions$foundation_release15 = keyboardOptions2.toImeOptions$foundation_release(z10);
                KeyboardOptions keyboardOptions18 = keyboardOptions2;
                VisualTransformation visualTransformation17 = none;
                Brush brush17 = solidColor;
                boolean z11113 = !z10;
                if (z10) {
                    i39 = 1;
                } else {
                    i39 = i38;
                }
                Modifier modifier18 = modifier2;
                Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function1115 = function3M465getLambda2$foundation_release;
                if (z10) {
                    i40 = 1;
                } else {
                    i40 = i37;
                }
                if ((i6 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = z13 | ((i6 & 112) == 32);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z14) {
                    objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((TextFieldValue) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(TextFieldValue textFieldValue2) {
                            if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                return;
                            }
                            function1.invoke(textFieldValue2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((TextFieldValue) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(TextFieldValue textFieldValue2) {
                            if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                                return;
                            }
                            function1.invoke(textFieldValue2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                int i416 = i34 << 9;
                boolean z11114 = z10;
                Function1<? super TextLayoutResult, Unit> function1116 = function6;
                MutableInteractionSource mutableInteractionSource18 = mutableInteractionSource3;
                composer2 = composerStartRestartGroup;
                TextStyle textStyle18 = textStyle2;
                CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) objRememberedValue, modifier18, textStyle18, visualTransformation17, function1116, mutableInteractionSource18, brush17, z11113, i40, i39, imeOptions$foundation_release15, keyboardActions5, z11, z12, function1115, null, composer2, ((i6 >> 6) & 7168) | (i6 & 910) | (i416 & 57344) | (i416 & 458752) | (i416 & 3670016) | (i416 & 29360128), (i6 & 7168) | ((i6 >> 15) & 896) | (57344 & i6) | (i34 & 458752), 65536);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                keyboardActions3 = keyboardActions5;
                function4 = function1115;
                i35 = i37;
                i36 = i38;
                z9 = z11114;
                visualTransformation2 = visualTransformation17;
                brush2 = brush17;
                z7 = z11;
                keyboardOptions3 = keyboardOptions18;
                function5 = function1116;
                z8 = z12;
                mutableInteractionSource2 = mutableInteractionSource18;
                textStyle3 = textStyle18;
                modifier3 = modifier18;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                i35 = i;
                visualTransformation2 = visualTransformation;
                function4 = function3;
                z7 = z4;
                keyboardActions3 = keyboardActions2;
                z8 = z5;
                textStyle3 = textStyle2;
                keyboardOptions3 = keyboardOptions2;
                modifier3 = modifier2;
                z9 = z3;
                i36 = i2;
                function5 = function2;
                mutableInteractionSource2 = mutableInteractionSource;
                brush2 = brush;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.12
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i417) {
                        BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifier3, z7, z8, textStyle3, keyboardOptions3, keyboardActions3, z9, i35, i36, visualTransformation2, function5, mutableInteractionSource2, brush2, function4, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                    }
                });
            }
        }
        i32 = i30 | 24576;
        i33 = i5 & 32768;
        if (i33 != 0) {
            i32 |= 196608;
        } else if ((i4 & 196608) == 0) {
            i32 |= composerStartRestartGroup.changedInstance(function3) ? 131072 : 65536;
        }
        i34 = i32;
        if ((i6 & 306783379) == 306783378) {
            z6 = true;
        } else {
            z6 = true;
        }
        if (composerStartRestartGroup.shouldExecute(z6, i6 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i3 & 1) != 0) {
                if (i41 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if (i9 != 0) {
                    z5 = false;
                }
                if (i11 != 0) {
                    textStyle2 = TextStyle.INSTANCE.getDefault();
                }
                if (i13 != 0) {
                    keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                }
                if (i15 != 0) {
                    keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                } else {
                    keyboardActions4 = keyboardActions2;
                }
                if (i17 != 0) {
                    z10 = false;
                } else {
                    z10 = z3;
                }
                if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    if (z10) {
                        i37 = 1;
                    } else {
                        i37 = Integer.MAX_VALUE;
                    }
                    i6 &= -1879048193;
                } else {
                    i37 = i;
                }
                if (i19 != 0) {
                    i38 = 1;
                } else {
                    i38 = i2;
                }
                if (i22 != 0) {
                    none = VisualTransformation.INSTANCE.getNone();
                } else {
                    none = visualTransformation;
                }
                if (i25 != 0) {
                    function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                        public final void invoke(TextLayoutResult textLayoutResult) {
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((TextLayoutResult) obj);
                            return Unit.INSTANCE;
                        }
                    };
                } else {
                    function6 = function2;
                }
                if (i28 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                keyboardActions5 = keyboardActions4;
                if (i31 != 0) {
                    solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                } else {
                    solidColor = brush;
                }
                if (i33 != 0) {
                    z11 = z4;
                    function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                } else {
                    z11 = z4;
                    function3M465getLambda2$foundation_release = function3;
                }
                z12 = z5;
            } else {
                if (i41 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if (i9 != 0) {
                    z5 = false;
                }
                if (i11 != 0) {
                    textStyle2 = TextStyle.INSTANCE.getDefault();
                }
                if (i13 != 0) {
                    keyboardOptions2 = KeyboardOptions.INSTANCE.getDefault();
                }
                if (i15 != 0) {
                    keyboardActions4 = KeyboardActions.INSTANCE.getDefault();
                } else {
                    keyboardActions4 = keyboardActions2;
                }
                if (i17 != 0) {
                    z10 = false;
                } else {
                    z10 = z3;
                }
                if ((i5 & AESEncryption23.CIPHER_CHUNK) != 0) {
                    if (z10) {
                        i37 = 1;
                    } else {
                        i37 = Integer.MAX_VALUE;
                    }
                    i6 &= -1879048193;
                } else {
                    i37 = i;
                }
                if (i19 != 0) {
                    i38 = 1;
                } else {
                    i38 = i2;
                }
                if (i22 != 0) {
                    none = VisualTransformation.INSTANCE.getNone();
                } else {
                    none = visualTransformation;
                }
                if (i25 != 0) {
                    function6 = new Function1<TextLayoutResult, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.10
                        public final void invoke(TextLayoutResult textLayoutResult) {
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((TextLayoutResult) obj);
                            return Unit.INSTANCE;
                        }
                    };
                } else {
                    function6 = function2;
                }
                if (i28 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                keyboardActions5 = keyboardActions4;
                if (i31 != 0) {
                    solidColor = new SolidColor(Color.INSTANCE.m1464getBlack0d7_KjU(), null);
                } else {
                    solidColor = brush;
                }
                if (i33 != 0) {
                    z11 = z4;
                    function3M465getLambda2$foundation_release = ComposableSingletons$BasicTextFieldKt.INSTANCE.m465getLambda2$foundation_release();
                } else {
                    z11 = z4;
                    function3M465getLambda2$foundation_release = function3;
                }
                z12 = z5;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1804514146, i6, i34, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:866)");
            }
            ImeOptions imeOptions$foundation_release16 = keyboardOptions2.toImeOptions$foundation_release(z10);
            KeyboardOptions keyboardOptions19 = keyboardOptions2;
            VisualTransformation visualTransformation18 = none;
            Brush brush18 = solidColor;
            boolean z11115 = !z10;
            if (z10) {
                i39 = 1;
            } else {
                i39 = i38;
            }
            Modifier modifier19 = modifier2;
            Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function1117 = function3M465getLambda2$foundation_release;
            if (z10) {
                i40 = 1;
            } else {
                i40 = i37;
            }
            if ((i6 & 14) == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = z13 | ((i6 & 112) == 32);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z14) {
                objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((TextFieldValue) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(TextFieldValue textFieldValue2) {
                        if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                            return;
                        }
                        function1.invoke(textFieldValue2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((TextFieldValue) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(TextFieldValue textFieldValue2) {
                        if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                            return;
                        }
                        function1.invoke(textFieldValue2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            int i417 = i34 << 9;
            boolean z11116 = z10;
            Function1<? super TextLayoutResult, Unit> function1118 = function6;
            MutableInteractionSource mutableInteractionSource19 = mutableInteractionSource3;
            composer2 = composerStartRestartGroup;
            TextStyle textStyle19 = textStyle2;
            CoreTextFieldKt.CoreTextField(textFieldValue, (Function1) objRememberedValue, modifier19, textStyle19, visualTransformation18, function1118, mutableInteractionSource19, brush18, z11115, i40, i39, imeOptions$foundation_release16, keyboardActions5, z11, z12, function1117, null, composer2, ((i6 >> 6) & 7168) | (i6 & 910) | (i417 & 57344) | (i417 & 458752) | (i417 & 3670016) | (i417 & 29360128), (i6 & 7168) | ((i6 >> 15) & 896) | (57344 & i6) | (i34 & 458752), 65536);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            keyboardActions3 = keyboardActions5;
            function4 = function1117;
            i35 = i37;
            i36 = i38;
            z9 = z11116;
            visualTransformation2 = visualTransformation18;
            brush2 = brush18;
            z7 = z11;
            keyboardOptions3 = keyboardOptions19;
            function5 = function1118;
            z8 = z12;
            mutableInteractionSource2 = mutableInteractionSource19;
            textStyle3 = textStyle19;
            modifier3 = modifier19;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            i35 = i;
            visualTransformation2 = visualTransformation;
            function4 = function3;
            z7 = z4;
            keyboardActions3 = keyboardActions2;
            z8 = z5;
            textStyle3 = textStyle2;
            keyboardOptions3 = keyboardOptions2;
            modifier3 = modifier2;
            z9 = z3;
            i36 = i2;
            function5 = function2;
            mutableInteractionSource2 = mutableInteractionSource;
            brush2 = brush;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField.12
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i418) {
                    BasicTextFieldKt.BasicTextField(textFieldValue, function1, modifier3, z7, z8, textStyle3, keyboardOptions3, keyboardActions3, z9, i35, i36, visualTransformation2, function5, mutableInteractionSource2, brush2, function4, composer3, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
                }
            });
        }
    }
}
