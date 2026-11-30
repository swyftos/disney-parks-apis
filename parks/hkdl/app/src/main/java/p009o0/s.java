package p009o0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.k0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import com.baidu.location.LocationConst;
import e0.m;
import g3.TextLayoutResult;
import g3.TextStyle;
import g3.x2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l3.ImeOptions;
import l3.TextFieldValue;
import l3.e1;
import p008k1.d3;
import p008k1.k2;
import p008k1.o1;
import u3.h;
import u3.i;
import x0.a;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\u001aæ\u0001\u0010!\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2)\b\u0002\u0010 \u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00030\u001c¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b!\u0010\"\u001aæ\u0001\u0010$\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020#2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2)\b\u0002\u0010 \u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00030\u001c¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b$\u0010%\"\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(\"\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u00064²\u0006\f\u0010/\u001a\u00020.8\nX\u008a\u0084\u0002²\u0006\f\u00100\u001a\u00020.8\nX\u008a\u0084\u0002²\u0006\f\u00101\u001a\u00020.8\nX\u008a\u0084\u0002²\u0006\u000e\u00102\u001a\u00020#8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00103\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, d2 = {"", "value", "Lkotlin/Function1;", "", "onValueChange", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "readOnly", "Lg3/z2;", "textStyle", "Lo0/n2;", "keyboardOptions", "Lo0/m2;", "keyboardActions", "singleLine", "", "maxLines", "minLines", "Ll3/e1;", "visualTransformation", "Lg3/u2;", "onTextLayout", "Le0/m;", "interactionSource", "Landroidx/compose/ui/graphics/a0;", "cursorBrush", "Lkotlin/Function0;", "Lkotlin/ParameterName;", "name", "innerTextField", "decorationBox", "h", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLg3/z2;Lo0/n2;Lo0/m2;ZIILl3/e1;Lkotlin/jvm/functions/Function1;Le0/m;Landroidx/compose/ui/graphics/a0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "Ll3/t0;", "i", "(Ll3/t0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLg3/z2;Lo0/n2;Lo0/m2;ZIILl3/e1;Lkotlin/jvm/functions/Function1;Le0/m;Landroidx/compose/ui/graphics/a0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "Lx0/a;", "a", "Lx0/a;", "DefaultTextFieldDecorator", "Lu3/k;", "b", "J", "MinTouchTargetSizeForHandles", "", "cursorHandleState", "startHandleState", "endHandleState", "textFieldValueState", "lastTextValue", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n+ 11 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,999:1\n75#2:1000\n75#2:1001\n75#2:1008\n75#2:1048\n75#2:1055\n75#2:1056\n1282#3,6:1002\n1282#3,6:1009\n1282#3,3:1015\n1285#3,3:1019\n1282#3,6:1022\n1282#3,3:1035\n1285#3,3:1039\n1282#3,6:1042\n1282#3,6:1049\n1282#3,6:1057\n1282#3,6:1063\n1282#3,6:1069\n1282#3,6:1075\n1282#3,6:1122\n1282#3,6:1128\n1282#3,6:1134\n1282#3,6:1140\n1282#3,6:1146\n1282#3,6:1152\n1282#3,6:1158\n1282#3,6:1164\n1282#3,6:1170\n1282#3,6:1176\n1282#3,6:1182\n1282#3,6:1188\n1282#3,6:1194\n1282#3,6:1200\n1282#3,6:1206\n1282#3,6:1212\n1282#3,6:1218\n1282#3,6:1224\n1282#3,6:1230\n1282#3,6:1236\n1#4:1018\n607#5:1028\n604#5,6:1029\n605#6:1038\n70#7:1081\n67#7,9:1082\n77#7:1121\n80#8,6:1091\n87#8,3:1106\n90#8,2:1115\n94#8:1120\n391#9,9:1097\n400#9,3:1117\n4360#10,6:1109\n66#11,5:1242\n85#12:1247\n85#12:1248\n85#12:1249\n85#12:1250\n117#12,2:1251\n85#12:1253\n117#12,2:1254\n113#13:1256\n*S KotlinDebug\n*F\n+ 1 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt\n*L\n253#1:1000\n254#1:1001\n264#1:1008\n305#1:1048\n322#1:1055\n323#1:1056\n258#1:1002,6\n265#1:1009,6\n270#1:1015,3\n270#1:1019,3\n288#1:1022,6\n295#1:1035,3\n295#1:1039,3\n304#1:1042,6\n307#1:1049,6\n326#1:1057,6\n371#1:1063,6\n387#1:1069,6\n395#1:1075,6\n533#1:1122,6\n538#1:1128,6\n542#1:1134,6\n554#1:1140,6\n564#1:1146,6\n573#1:1152,6\n583#1:1158,6\n593#1:1164,6\n602#1:1170,6\n733#1:1176,6\n741#1:1182,6\n747#1:1188,6\n758#1:1194,6\n762#1:1200,6\n890#1:1206,6\n898#1:1212,6\n934#1:1218,6\n935#1:1224,6\n974#1:1230,6\n975#1:1236,6\n295#1:1028\n295#1:1029,6\n295#1:1038\n451#1:1081\n451#1:1082,9\n451#1:1121\n451#1:1091,6\n451#1:1106,3\n451#1:1115,2\n451#1:1120\n451#1:1097,9\n451#1:1117,3\n451#1:1109,6\n387#1:1242,5\n533#1:1247\n554#1:1248\n583#1:1249\n741#1:1250\n741#1:1251,2\n758#1:1253\n758#1:1254,2\n622#1:1256\n*E\n"})
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f20407a = Function0.f20409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f20408b;

    /* JADX INFO: renamed from: o0.s$a, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/Function0;", "", "it", "<anonymous>", "(Lkotlin/jvm/functions/Function0;)V"}, k = 3, mv = {2, 0, 0})
    static final class Function0 implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Function0 f20409a = new Function0();

        Function0() {
        }
    }

    static {
        float f6 = 40;
        f20408b = i.a(h.h(f6), h.h(f6));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0121  */
    /* JADX WARN: Code duplicated, block: B:103:0x012c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x0133  */
    /* JADX WARN: Code duplicated, block: B:109:0x0139  */
    /* JADX WARN: Code duplicated, block: B:110:0x0142  */
    /* JADX WARN: Code duplicated, block: B:112:0x0146  */
    /* JADX WARN: Code duplicated, block: B:114:0x0150  */
    /* JADX WARN: Code duplicated, block: B:115:0x0153  */
    /* JADX WARN: Code duplicated, block: B:117:0x0158  */
    /* JADX WARN: Code duplicated, block: B:120:0x0162  */
    /* JADX WARN: Code duplicated, block: B:122:0x0169  */
    /* JADX WARN: Code duplicated, block: B:124:0x016d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0177  */
    /* JADX WARN: Code duplicated, block: B:127:0x017a  */
    /* JADX WARN: Code duplicated, block: B:129:0x017f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0188  */
    /* JADX WARN: Code duplicated, block: B:133:0x018b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0191  */
    /* JADX WARN: Code duplicated, block: B:137:0x0199  */
    /* JADX WARN: Code duplicated, block: B:138:0x019c  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:146:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:148:0x01be  */
    /* JADX WARN: Code duplicated, block: B:150:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:153:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:155:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:157:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:159:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:163:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:167:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:170:0x0201  */
    /* JADX WARN: Code duplicated, block: B:174:0x0216  */
    /* JADX WARN: Code duplicated, block: B:178:0x0222  */
    /* JADX WARN: Code duplicated, block: B:181:0x022c  */
    /* JADX WARN: Code duplicated, block: B:183:0x0233  */
    /* JADX WARN: Code duplicated, block: B:190:0x025f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x0261  */
    /* JADX WARN: Code duplicated, block: B:193:0x0266  */
    /* JADX WARN: Code duplicated, block: B:195:0x026a  */
    /* JADX WARN: Code duplicated, block: B:197:0x026d  */
    /* JADX WARN: Code duplicated, block: B:199:0x0276  */
    /* JADX WARN: Code duplicated, block: B:201:0x027f  */
    /* JADX WARN: Code duplicated, block: B:202:0x0286  */
    /* JADX WARN: Code duplicated, block: B:204:0x0289  */
    /* JADX WARN: Code duplicated, block: B:205:0x028b  */
    /* JADX WARN: Code duplicated, block: B:208:0x0291 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:209:0x0293  */
    /* JADX WARN: Code duplicated, block: B:210:0x0296  */
    /* JADX WARN: Code duplicated, block: B:212:0x029e  */
    /* JADX WARN: Code duplicated, block: B:214:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:215:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:217:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:218:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:220:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:222:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:224:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:226:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:227:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:230:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:231:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:233:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:235:0x030c  */
    /* JADX WARN: Code duplicated, block: B:238:0x031a  */
    /* JADX WARN: Code duplicated, block: B:239:0x0325  */
    /* JADX WARN: Code duplicated, block: B:242:0x0335  */
    /* JADX WARN: Code duplicated, block: B:243:0x035a  */
    /* JADX WARN: Code duplicated, block: B:246:0x0389  */
    /* JADX WARN: Code duplicated, block: B:248:0x038f  */
    /* JADX WARN: Code duplicated, block: B:251:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:252:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:255:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:257:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:260:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:261:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:264:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:265:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:269:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:272:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:274:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:277:0x0444  */
    /* JADX WARN: Code duplicated, block: B:280:0x045d  */
    /* JADX WARN: Code duplicated, block: B:283:0x047d  */
    /* JADX WARN: Code duplicated, block: B:285:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:89:0x0104  */
    /* JADX WARN: Code duplicated, block: B:91:0x010a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0110  */
    /* JADX WARN: Code duplicated, block: B:94:0x0113  */
    /* JADX WARN: Code duplicated, block: B:98:0x011d  */
    public static final void h(final String str, final Function1<? super String, Unit> function1, Modifier modifier, boolean z6, boolean z7, TextStyle textStyle, KeyboardOptions keyboardOptions, m2 m2Var, boolean z8, int i6, int i7, e1 e1Var, Function1<? super TextLayoutResult, Unit> function2, m mVar, a0 a0Var, Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i8, final int i9, final int i10) {
        int i11;
        Modifier modifier2;
        int i12;
        boolean z9;
        int i13;
        int i14;
        boolean z10;
        int i15;
        int i16;
        TextStyle textStyleA;
        int i17;
        int i18;
        KeyboardOptions keyboardOptionsA;
        int i19;
        int i20;
        m2 m2Var2;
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
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        boolean z11;
        Composer composer2;
        final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function4;
        final m2 m2Var3;
        final boolean z12;
        final KeyboardOptions keyboardOptions2;
        final boolean z13;
        final TextStyle textStyle2;
        final Modifier modifier3;
        final boolean z14;
        final e1 e1Var2;
        final Function1<? super TextLayoutResult, Unit> function5;
        final m mVar2;
        final a0 a0Var2;
        final int i40;
        final int i41;
        d3 d3VarF;
        m2 m2VarA;
        boolean z15;
        int i42;
        int i43;
        e1 e1VarC;
        Function1<? super TextLayoutResult, Unit> function6;
        m mVar3;
        m2 m2Var4;
        a0 solidColor;
        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3B;
        boolean z16;
        boolean z17;
        TextStyle textStyle3;
        Modifier modifier4;
        e1 e1Var3;
        a0 a0Var3;
        int i44;
        KeyboardOptions keyboardOptions3;
        Function1<? super TextLayoutResult, Unit> function7;
        m mVar4;
        Object objO;
        Object objO2;
        Composer.Companion companion;
        final o1 o1Var;
        final TextFieldValue textFieldValueI;
        boolean zChanged;
        Object objO3;
        boolean z18;
        Object objO4;
        final o1 o1Var2;
        int i45;
        int i46;
        boolean zChanged2;
        Object objO5;
        Composer composerD = composer.D(2026950908);
        if ((i10 & 1) != 0) {
            i11 = i8 | 6;
        } else if ((i8 & 6) == 0) {
            i11 = (composerD.changed(str) ? 4 : 2) | i8;
        } else {
            i11 = i8;
        }
        if ((i10 & 2) != 0) {
            i11 |= 48;
        } else if ((i8 & 48) == 0) {
            i11 |= composerD.R(function1) ? 32 : 16;
        }
        int i47 = i10 & 4;
        if (i47 == 0) {
            if ((i8 & 384) == 0) {
                modifier2 = modifier;
                i11 |= composerD.changed(modifier2) ? 256 : 128;
            }
            i12 = i10 & 8;
            if (i12 != 0) {
                if ((i8 & 3072) == 0) {
                    z9 = z6;
                    if (composerD.w(z9)) {
                        i13 = 2048;
                    } else {
                        i13 = 1024;
                    }
                    i11 |= i13;
                }
                i14 = i10 & 16;
                if (i14 != 0) {
                    if ((i8 & 24576) == 0) {
                        z10 = z7;
                        if (composerD.w(z10)) {
                            i15 = 16384;
                        } else {
                            i15 = 8192;
                        }
                        i11 |= i15;
                    }
                    i16 = i10 & 32;
                    if (i16 != 0) {
                        i11 |= 196608;
                        textStyleA = textStyle;
                    } else {
                        textStyleA = textStyle;
                        if ((i8 & 196608) == 0) {
                            if (composerD.changed(textStyleA)) {
                                i17 = 131072;
                            } else {
                                i17 = 65536;
                            }
                            i11 |= i17;
                        }
                    }
                    i18 = i10 & 64;
                    if (i18 != 0) {
                        i11 |= 1572864;
                        keyboardOptionsA = keyboardOptions;
                    } else {
                        keyboardOptionsA = keyboardOptions;
                        if ((i8 & 1572864) == 0) {
                            if (composerD.changed(keyboardOptionsA)) {
                                i19 = 1048576;
                            } else {
                                i19 = 524288;
                            }
                            i11 |= i19;
                        }
                    }
                    i20 = i10 & 128;
                    if (i20 != 0) {
                        i11 |= 12582912;
                        m2Var2 = m2Var;
                    } else {
                        m2Var2 = m2Var;
                        if ((i8 & 12582912) == 0) {
                            if (composerD.changed(m2Var2)) {
                                i21 = 8388608;
                            } else {
                                i21 = 4194304;
                            }
                            i11 |= i21;
                        }
                    }
                    i22 = i10 & 256;
                    if (i22 != 0) {
                        i11 |= 100663296;
                    } else if ((i8 & 100663296) == 0) {
                        if (composerD.w(z8)) {
                            i23 = 67108864;
                        } else {
                            i23 = 33554432;
                        }
                        i11 |= i23;
                    }
                    if ((i8 & 805306368) != 0) {
                        i11 |= ((i10 & 512) == 0 || !composerD.z(i6)) ? 268435456 : 536870912;
                    }
                    i24 = i10 & 1024;
                    if (i24 != 0) {
                        i25 = i9 | 6;
                    } else if ((i9 & 6) == 0) {
                        if (composerD.z(i7)) {
                            i26 = 4;
                        } else {
                            i26 = 2;
                        }
                        i25 = i9 | i26;
                    } else {
                        i25 = i9;
                    }
                    i27 = i10 & 2048;
                    if (i27 != 0) {
                        i25 |= 48;
                    } else if ((i9 & 48) != 0) {
                        if (composerD.changed(e1Var)) {
                            i28 = 32;
                        } else {
                            i28 = 16;
                        }
                        i25 |= i28;
                    }
                    i29 = i25;
                    i30 = i10 & 4096;
                    if (i30 != 0) {
                        i31 = i29 | 384;
                    } else if ((i9 & 384) == 0) {
                        if (composerD.R(function2)) {
                            i32 = 256;
                        } else {
                            i32 = 128;
                        }
                        i31 = i29 | i32;
                    } else {
                        i31 = i29;
                    }
                    i33 = i10 & 8192;
                    if (i33 != 0) {
                        i35 = i31 | 3072;
                    } else {
                        i34 = i31;
                        if ((i9 & 3072) == 0) {
                            i35 = i34 | (composerD.changed(mVar) ? 2048 : 1024);
                        } else {
                            i35 = i34;
                        }
                    }
                    i36 = i10 & 16384;
                    if (i36 != 0) {
                        i37 = i35;
                        if ((i9 & 24576) == 0) {
                            i37 |= composerD.changed(a0Var) ? 16384 : 8192;
                        }
                        i38 = i10 & 32768;
                        if (i38 != 0) {
                            i37 |= 196608;
                        } else if ((i9 & 196608) == 0) {
                            i37 |= composerD.R(function3) ? 131072 : 65536;
                        }
                        i39 = i37;
                        if ((i11 & 306783379) == 306783378 || (74899 & i39) != 74898) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (composerD.g(z11, i11 & 1)) {
                            composerD.S();
                            if ((i8 & 1) != 0 || composerD.s()) {
                                if (i47 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    z9 = true;
                                }
                                if (i14 != 0) {
                                    z10 = false;
                                }
                                if (i16 != 0) {
                                    textStyleA = TextStyle.INSTANCE.a();
                                }
                                if (i18 != 0) {
                                    keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                                }
                                if (i20 != 0) {
                                    m2VarA = m2.INSTANCE.a();
                                } else {
                                    m2VarA = m2Var2;
                                }
                                if (i22 != 0) {
                                    z15 = false;
                                } else {
                                    z15 = z8;
                                }
                                if ((i10 & 512) != 0) {
                                    if (z15) {
                                        i42 = 1;
                                    } else {
                                        i42 = Integer.MAX_VALUE;
                                    }
                                    i11 &= -1879048193;
                                } else {
                                    i42 = i6;
                                }
                                if (i24 != 0) {
                                    i43 = 1;
                                } else {
                                    i43 = i7;
                                }
                                if (i27 != 0) {
                                    e1VarC = e1.INSTANCE.c();
                                } else {
                                    e1VarC = e1Var;
                                }
                                if (i30 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.INSTANCE.a()) {
                                        objO = new Function1() { // from class: o0.o
                                            public final Object invoke(Object obj) {
                                                return s.j((TextLayoutResult) obj);
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function6 = (Function1) objO;
                                } else {
                                    function6 = function2;
                                }
                                if (i33 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                m2Var4 = m2VarA;
                                if (i36 != 0) {
                                    solidColor = new SolidColor(i0.INSTANCE.a(), null);
                                } else {
                                    solidColor = a0Var;
                                }
                                if (i38 != 0) {
                                    function3B = s0.f20410a.b();
                                } else {
                                    function3B = function3;
                                }
                                z16 = z15;
                                i6 = i42;
                                i7 = i43;
                                z17 = z10;
                                textStyle3 = textStyleA;
                                modifier4 = modifier2;
                                e1Var3 = e1VarC;
                                a0Var3 = solidColor;
                                i44 = i11;
                                keyboardOptions3 = keyboardOptionsA;
                                function7 = function6;
                                mVar4 = mVar3;
                            } else {
                                composerD.r();
                                if ((i10 & 512) != 0) {
                                    i11 &= -1879048193;
                                }
                                z16 = z8;
                                i6 = i6;
                                i7 = i7;
                                e1Var3 = e1Var;
                                function3B = function3;
                                m2Var4 = m2Var2;
                                keyboardOptions3 = keyboardOptionsA;
                                z17 = z10;
                                textStyle3 = textStyleA;
                                modifier4 = modifier2;
                                mVar4 = mVar;
                                a0Var3 = a0Var;
                                i44 = i11;
                                function7 = function2;
                            }
                            composerD.J();
                            if (d.P()) {
                                d.Y(2026950908, i44, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                            }
                            objO2 = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO2 == companion.a()) {
                                o1 o1VarD = k0.d(new TextFieldValue(str, 0L, (x2) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                                composerD.I(o1VarD);
                                objO2 = o1VarD;
                            }
                            o1Var = (o1) objO2;
                            textFieldValueI = TextFieldValue.i(k(o1Var), str, 0L, null, 6, null);
                            zChanged = composerD.changed(textFieldValueI);
                            Function1<? super TextLayoutResult, Unit> function8 = function7;
                            objO3 = composerD.O();
                            Modifier modifier5 = modifier4;
                            if (zChanged || objO3 == companion.a()) {
                                objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                                    public final Object invoke() {
                                        return s.m(textFieldValueI, o1Var);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            p008k1.Function0.i((kotlin.jvm.functions.Function0) objO3, composerD, 0);
                            if ((i44 & 14) == 4) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            objO4 = composerD.O();
                            if (z18 || objO4 == companion.a()) {
                                objO4 = k0.d(str, null, 2, null);
                                composerD.I(objO4);
                            }
                            o1Var2 = (o1) objO4;
                            ImeOptions imeOptionsI = keyboardOptions3.i(z16);
                            boolean z19 = !z16;
                            if (z16) {
                                i45 = 1;
                            } else {
                                i45 = i7;
                            }
                            if (z16) {
                                i46 = 1;
                            } else {
                                i46 = i6;
                            }
                            KeyboardOptions keyboardOptions4 = keyboardOptions3;
                            zChanged2 = composerD.changed(o1Var2) | ((i44 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                            objO5 = composerD.O();
                            if (zChanged2 || objO5 == companion.a()) {
                                objO5 = new Function1() { // from class: o0.q
                                    public final Object invoke(Object obj) {
                                        return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            int i48 = i39 << 9;
                            composer2 = composerD;
                            boolean z20 = z9;
                            r1.q(textFieldValueI, (Function1) objO5, modifier5, textStyle3, e1Var3, function8, mVar4, a0Var3, z19, i46, i45, imeOptionsI, m2Var4, z20, z17, function3B, null, composer2, (i44 & 896) | ((i44 >> 6) & 7168) | (57344 & i48) | (458752 & i48) | (3670016 & i48) | (i48 & 29360128), ((i44 >> 15) & 896) | (i44 & 7168) | (57344 & i44) | (i39 & 458752), 65536);
                            if (d.P()) {
                                d.X();
                            }
                            textStyle2 = textStyle3;
                            mVar2 = mVar4;
                            a0Var2 = a0Var3;
                            z12 = z20;
                            z13 = z17;
                            function4 = function3B;
                            keyboardOptions2 = keyboardOptions4;
                            z14 = z16;
                            modifier3 = modifier5;
                            e1Var2 = e1Var3;
                            function5 = function8;
                            m2Var3 = m2Var4;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            function4 = function3;
                            m2Var3 = m2Var2;
                            z12 = z9;
                            keyboardOptions2 = keyboardOptionsA;
                            z13 = z10;
                            textStyle2 = textStyleA;
                            modifier3 = modifier2;
                            z14 = z8;
                            e1Var2 = e1Var;
                            function5 = function2;
                            mVar2 = mVar;
                            a0Var2 = a0Var;
                        }
                        i40 = i6;
                        i41 = i7;
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: o0.r
                                public final Object invoke(Object obj, Object obj2) {
                                    return s.q(str, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i37 = i35 | 24576;
                    i38 = i10 & 32768;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i9 & 196608) == 0) {
                        i37 |= composerD.R(function3) ? 131072 : 65536;
                    }
                    i39 = i37;
                    if ((i11 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (composerD.g(z11, i11 & 1)) {
                        composerD.S();
                        if ((i8 & 1) != 0) {
                            if (i47 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                z9 = true;
                            }
                            if (i14 != 0) {
                                z10 = false;
                            }
                            if (i16 != 0) {
                                textStyleA = TextStyle.INSTANCE.a();
                            }
                            if (i18 != 0) {
                                keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                            }
                            if (i20 != 0) {
                                m2VarA = m2.INSTANCE.a();
                            } else {
                                m2VarA = m2Var2;
                            }
                            if (i22 != 0) {
                                z15 = false;
                            } else {
                                z15 = z8;
                            }
                            if ((i10 & 512) != 0) {
                                if (z15) {
                                    i42 = 1;
                                } else {
                                    i42 = Integer.MAX_VALUE;
                                }
                                i11 &= -1879048193;
                            } else {
                                i42 = i6;
                            }
                            if (i24 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i7;
                            }
                            if (i27 != 0) {
                                e1VarC = e1.INSTANCE.c();
                            } else {
                                e1VarC = e1Var;
                            }
                            if (i30 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new Function1() { // from class: o0.o
                                        public final Object invoke(Object obj) {
                                            return s.j((TextLayoutResult) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function6 = (Function1) objO;
                            } else {
                                function6 = function2;
                            }
                            if (i33 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            m2Var4 = m2VarA;
                            if (i36 != 0) {
                                solidColor = new SolidColor(i0.INSTANCE.a(), null);
                            } else {
                                solidColor = a0Var;
                            }
                            if (i38 != 0) {
                                function3B = s0.f20410a.b();
                            } else {
                                function3B = function3;
                            }
                            z16 = z15;
                            i6 = i42;
                            i7 = i43;
                            z17 = z10;
                            textStyle3 = textStyleA;
                            modifier4 = modifier2;
                            e1Var3 = e1VarC;
                            a0Var3 = solidColor;
                            i44 = i11;
                            keyboardOptions3 = keyboardOptionsA;
                            function7 = function6;
                            mVar4 = mVar3;
                        } else {
                            if (i47 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                z9 = true;
                            }
                            if (i14 != 0) {
                                z10 = false;
                            }
                            if (i16 != 0) {
                                textStyleA = TextStyle.INSTANCE.a();
                            }
                            if (i18 != 0) {
                                keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                            }
                            if (i20 != 0) {
                                m2VarA = m2.INSTANCE.a();
                            } else {
                                m2VarA = m2Var2;
                            }
                            if (i22 != 0) {
                                z15 = false;
                            } else {
                                z15 = z8;
                            }
                            if ((i10 & 512) != 0) {
                                if (z15) {
                                    i42 = 1;
                                } else {
                                    i42 = Integer.MAX_VALUE;
                                }
                                i11 &= -1879048193;
                            } else {
                                i42 = i6;
                            }
                            if (i24 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i7;
                            }
                            if (i27 != 0) {
                                e1VarC = e1.INSTANCE.c();
                            } else {
                                e1VarC = e1Var;
                            }
                            if (i30 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new Function1() { // from class: o0.o
                                        public final Object invoke(Object obj) {
                                            return s.j((TextLayoutResult) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function6 = (Function1) objO;
                            } else {
                                function6 = function2;
                            }
                            if (i33 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            m2Var4 = m2VarA;
                            if (i36 != 0) {
                                solidColor = new SolidColor(i0.INSTANCE.a(), null);
                            } else {
                                solidColor = a0Var;
                            }
                            if (i38 != 0) {
                                function3B = s0.f20410a.b();
                            } else {
                                function3B = function3;
                            }
                            z16 = z15;
                            i6 = i42;
                            i7 = i43;
                            z17 = z10;
                            textStyle3 = textStyleA;
                            modifier4 = modifier2;
                            e1Var3 = e1VarC;
                            a0Var3 = solidColor;
                            i44 = i11;
                            keyboardOptions3 = keyboardOptionsA;
                            function7 = function6;
                            mVar4 = mVar3;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2026950908, i44, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                        }
                        objO2 = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO2 == companion.a()) {
                            o1 o1VarD2 = k0.d(new TextFieldValue(str, 0L, (x2) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                            composerD.I(o1VarD2);
                            objO2 = o1VarD2;
                        }
                        o1Var = (o1) objO2;
                        textFieldValueI = TextFieldValue.i(k(o1Var), str, 0L, null, 6, null);
                        zChanged = composerD.changed(textFieldValueI);
                        Function1<? super TextLayoutResult, Unit> function9 = function7;
                        objO3 = composerD.O();
                        Modifier modifier6 = modifier4;
                        if (zChanged) {
                            objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                                public final Object invoke() {
                                    return s.m(textFieldValueI, o1Var);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                                public final Object invoke() {
                                    return s.m(textFieldValueI, o1Var);
                                }
                            };
                            composerD.I(objO3);
                        }
                        p008k1.Function0.i((kotlin.jvm.functions.Function0) objO3, composerD, 0);
                        if ((i44 & 14) == 4) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        objO4 = composerD.O();
                        if (z18) {
                            objO4 = k0.d(str, null, 2, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = k0.d(str, null, 2, null);
                            composerD.I(objO4);
                        }
                        o1Var2 = (o1) objO4;
                        ImeOptions imeOptionsI2 = keyboardOptions3.i(z16);
                        boolean z110 = !z16;
                        if (z16) {
                            i45 = 1;
                        } else {
                            i45 = i7;
                        }
                        if (z16) {
                            i46 = 1;
                        } else {
                            i46 = i6;
                        }
                        KeyboardOptions keyboardOptions5 = keyboardOptions3;
                        zChanged2 = composerD.changed(o1Var2) | ((i44 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                        objO5 = composerD.O();
                        if (zChanged2) {
                            objO5 = new Function1() { // from class: o0.q
                                public final Object invoke(Object obj) {
                                    return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                                }
                            };
                            composerD.I(objO5);
                        } else {
                            objO5 = new Function1() { // from class: o0.q
                                public final Object invoke(Object obj) {
                                    return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                                }
                            };
                            composerD.I(objO5);
                        }
                        int i49 = i39 << 9;
                        composer2 = composerD;
                        boolean z21 = z9;
                        r1.q(textFieldValueI, (Function1) objO5, modifier6, textStyle3, e1Var3, function9, mVar4, a0Var3, z110, i46, i45, imeOptionsI2, m2Var4, z21, z17, function3B, null, composer2, (i44 & 896) | ((i44 >> 6) & 7168) | (57344 & i49) | (458752 & i49) | (3670016 & i49) | (i49 & 29360128), ((i44 >> 15) & 896) | (i44 & 7168) | (57344 & i44) | (i39 & 458752), 65536);
                        if (d.P()) {
                            d.X();
                        }
                        textStyle2 = textStyle3;
                        mVar2 = mVar4;
                        a0Var2 = a0Var3;
                        z12 = z21;
                        z13 = z17;
                        function4 = function3B;
                        keyboardOptions2 = keyboardOptions5;
                        z14 = z16;
                        modifier3 = modifier6;
                        e1Var2 = e1Var3;
                        function5 = function9;
                        m2Var3 = m2Var4;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function4 = function3;
                        m2Var3 = m2Var2;
                        z12 = z9;
                        keyboardOptions2 = keyboardOptionsA;
                        z13 = z10;
                        textStyle2 = textStyleA;
                        modifier3 = modifier2;
                        z14 = z8;
                        e1Var2 = e1Var;
                        function5 = function2;
                        mVar2 = mVar;
                        a0Var2 = a0Var;
                    }
                    i40 = i6;
                    i41 = i7;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: o0.r
                            public final Object invoke(Object obj, Object obj2) {
                                return s.q(str, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i11 |= 24576;
                z10 = z7;
                i16 = i10 & 32;
                if (i16 != 0) {
                    i11 |= 196608;
                    textStyleA = textStyle;
                } else {
                    textStyleA = textStyle;
                    if ((i8 & 196608) == 0) {
                        if (composerD.changed(textStyleA)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i11 |= i17;
                    }
                }
                i18 = i10 & 64;
                if (i18 != 0) {
                    i11 |= 1572864;
                    keyboardOptionsA = keyboardOptions;
                } else {
                    keyboardOptionsA = keyboardOptions;
                    if ((i8 & 1572864) == 0) {
                        if (composerD.changed(keyboardOptionsA)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i11 |= i19;
                    }
                }
                i20 = i10 & 128;
                if (i20 != 0) {
                    i11 |= 12582912;
                    m2Var2 = m2Var;
                } else {
                    m2Var2 = m2Var;
                    if ((i8 & 12582912) == 0) {
                        if (composerD.changed(m2Var2)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i11 |= i21;
                    }
                }
                i22 = i10 & 256;
                if (i22 != 0) {
                    i11 |= 100663296;
                } else if ((i8 & 100663296) == 0) {
                    if (composerD.w(z8)) {
                        i23 = 67108864;
                    } else {
                        i23 = 33554432;
                    }
                    i11 |= i23;
                }
                if ((i8 & 805306368) != 0) {
                    i11 |= ((i10 & 512) == 0 || !composerD.z(i6)) ? 268435456 : 536870912;
                }
                i24 = i10 & 1024;
                if (i24 != 0) {
                    i25 = i9 | 6;
                } else if ((i9 & 6) == 0) {
                    if (composerD.z(i7)) {
                        i26 = 4;
                    } else {
                        i26 = 2;
                    }
                    i25 = i9 | i26;
                } else {
                    i25 = i9;
                }
                i27 = i10 & 2048;
                if (i27 != 0) {
                    i25 |= 48;
                } else if ((i9 & 48) != 0) {
                    if (composerD.changed(e1Var)) {
                        i28 = 32;
                    } else {
                        i28 = 16;
                    }
                    i25 |= i28;
                }
                i29 = i25;
                i30 = i10 & 4096;
                if (i30 != 0) {
                    i31 = i29 | 384;
                } else if ((i9 & 384) == 0) {
                    if (composerD.R(function2)) {
                        i32 = 256;
                    } else {
                        i32 = 128;
                    }
                    i31 = i29 | i32;
                } else {
                    i31 = i29;
                }
                i33 = i10 & 8192;
                if (i33 != 0) {
                    i35 = i31 | 3072;
                } else {
                    i34 = i31;
                    if ((i9 & 3072) == 0) {
                        i35 = i34 | (composerD.changed(mVar) ? 2048 : 1024);
                    } else {
                        i35 = i34;
                    }
                }
                i36 = i10 & 16384;
                if (i36 != 0) {
                    i37 = i35;
                    if ((i9 & 24576) == 0) {
                        i37 |= composerD.changed(a0Var) ? 16384 : 8192;
                    }
                    i38 = i10 & 32768;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i9 & 196608) == 0) {
                        i37 |= composerD.R(function3) ? 131072 : 65536;
                    }
                    i39 = i37;
                    if ((i11 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (composerD.g(z11, i11 & 1)) {
                        composerD.S();
                        if ((i8 & 1) != 0) {
                            if (i47 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                z9 = true;
                            }
                            if (i14 != 0) {
                                z10 = false;
                            }
                            if (i16 != 0) {
                                textStyleA = TextStyle.INSTANCE.a();
                            }
                            if (i18 != 0) {
                                keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                            }
                            if (i20 != 0) {
                                m2VarA = m2.INSTANCE.a();
                            } else {
                                m2VarA = m2Var2;
                            }
                            if (i22 != 0) {
                                z15 = false;
                            } else {
                                z15 = z8;
                            }
                            if ((i10 & 512) != 0) {
                                if (z15) {
                                    i42 = 1;
                                } else {
                                    i42 = Integer.MAX_VALUE;
                                }
                                i11 &= -1879048193;
                            } else {
                                i42 = i6;
                            }
                            if (i24 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i7;
                            }
                            if (i27 != 0) {
                                e1VarC = e1.INSTANCE.c();
                            } else {
                                e1VarC = e1Var;
                            }
                            if (i30 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new Function1() { // from class: o0.o
                                        public final Object invoke(Object obj) {
                                            return s.j((TextLayoutResult) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function6 = (Function1) objO;
                            } else {
                                function6 = function2;
                            }
                            if (i33 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            m2Var4 = m2VarA;
                            if (i36 != 0) {
                                solidColor = new SolidColor(i0.INSTANCE.a(), null);
                            } else {
                                solidColor = a0Var;
                            }
                            if (i38 != 0) {
                                function3B = s0.f20410a.b();
                            } else {
                                function3B = function3;
                            }
                            z16 = z15;
                            i6 = i42;
                            i7 = i43;
                            z17 = z10;
                            textStyle3 = textStyleA;
                            modifier4 = modifier2;
                            e1Var3 = e1VarC;
                            a0Var3 = solidColor;
                            i44 = i11;
                            keyboardOptions3 = keyboardOptionsA;
                            function7 = function6;
                            mVar4 = mVar3;
                        } else {
                            if (i47 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                z9 = true;
                            }
                            if (i14 != 0) {
                                z10 = false;
                            }
                            if (i16 != 0) {
                                textStyleA = TextStyle.INSTANCE.a();
                            }
                            if (i18 != 0) {
                                keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                            }
                            if (i20 != 0) {
                                m2VarA = m2.INSTANCE.a();
                            } else {
                                m2VarA = m2Var2;
                            }
                            if (i22 != 0) {
                                z15 = false;
                            } else {
                                z15 = z8;
                            }
                            if ((i10 & 512) != 0) {
                                if (z15) {
                                    i42 = 1;
                                } else {
                                    i42 = Integer.MAX_VALUE;
                                }
                                i11 &= -1879048193;
                            } else {
                                i42 = i6;
                            }
                            if (i24 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i7;
                            }
                            if (i27 != 0) {
                                e1VarC = e1.INSTANCE.c();
                            } else {
                                e1VarC = e1Var;
                            }
                            if (i30 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new Function1() { // from class: o0.o
                                        public final Object invoke(Object obj) {
                                            return s.j((TextLayoutResult) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function6 = (Function1) objO;
                            } else {
                                function6 = function2;
                            }
                            if (i33 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            m2Var4 = m2VarA;
                            if (i36 != 0) {
                                solidColor = new SolidColor(i0.INSTANCE.a(), null);
                            } else {
                                solidColor = a0Var;
                            }
                            if (i38 != 0) {
                                function3B = s0.f20410a.b();
                            } else {
                                function3B = function3;
                            }
                            z16 = z15;
                            i6 = i42;
                            i7 = i43;
                            z17 = z10;
                            textStyle3 = textStyleA;
                            modifier4 = modifier2;
                            e1Var3 = e1VarC;
                            a0Var3 = solidColor;
                            i44 = i11;
                            keyboardOptions3 = keyboardOptionsA;
                            function7 = function6;
                            mVar4 = mVar3;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2026950908, i44, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                        }
                        objO2 = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO2 == companion.a()) {
                            o1 o1VarD3 = k0.d(new TextFieldValue(str, 0L, (x2) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                            composerD.I(o1VarD3);
                            objO2 = o1VarD3;
                        }
                        o1Var = (o1) objO2;
                        textFieldValueI = TextFieldValue.i(k(o1Var), str, 0L, null, 6, null);
                        zChanged = composerD.changed(textFieldValueI);
                        Function1<? super TextLayoutResult, Unit> function10 = function7;
                        objO3 = composerD.O();
                        Modifier modifier7 = modifier4;
                        if (zChanged) {
                            objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                                public final Object invoke() {
                                    return s.m(textFieldValueI, o1Var);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                                public final Object invoke() {
                                    return s.m(textFieldValueI, o1Var);
                                }
                            };
                            composerD.I(objO3);
                        }
                        p008k1.Function0.i((kotlin.jvm.functions.Function0) objO3, composerD, 0);
                        if ((i44 & 14) == 4) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        objO4 = composerD.O();
                        if (z18) {
                            objO4 = k0.d(str, null, 2, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = k0.d(str, null, 2, null);
                            composerD.I(objO4);
                        }
                        o1Var2 = (o1) objO4;
                        ImeOptions imeOptionsI3 = keyboardOptions3.i(z16);
                        boolean z111 = !z16;
                        if (z16) {
                            i45 = 1;
                        } else {
                            i45 = i7;
                        }
                        if (z16) {
                            i46 = 1;
                        } else {
                            i46 = i6;
                        }
                        KeyboardOptions keyboardOptions6 = keyboardOptions3;
                        zChanged2 = composerD.changed(o1Var2) | ((i44 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                        objO5 = composerD.O();
                        if (zChanged2) {
                            objO5 = new Function1() { // from class: o0.q
                                public final Object invoke(Object obj) {
                                    return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                                }
                            };
                            composerD.I(objO5);
                        } else {
                            objO5 = new Function1() { // from class: o0.q
                                public final Object invoke(Object obj) {
                                    return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                                }
                            };
                            composerD.I(objO5);
                        }
                        int i410 = i39 << 9;
                        composer2 = composerD;
                        boolean z22 = z9;
                        r1.q(textFieldValueI, (Function1) objO5, modifier7, textStyle3, e1Var3, function10, mVar4, a0Var3, z111, i46, i45, imeOptionsI3, m2Var4, z22, z17, function3B, null, composer2, (i44 & 896) | ((i44 >> 6) & 7168) | (57344 & i410) | (458752 & i410) | (3670016 & i410) | (i410 & 29360128), ((i44 >> 15) & 896) | (i44 & 7168) | (57344 & i44) | (i39 & 458752), 65536);
                        if (d.P()) {
                            d.X();
                        }
                        textStyle2 = textStyle3;
                        mVar2 = mVar4;
                        a0Var2 = a0Var3;
                        z12 = z22;
                        z13 = z17;
                        function4 = function3B;
                        keyboardOptions2 = keyboardOptions6;
                        z14 = z16;
                        modifier3 = modifier7;
                        e1Var2 = e1Var3;
                        function5 = function10;
                        m2Var3 = m2Var4;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function4 = function3;
                        m2Var3 = m2Var2;
                        z12 = z9;
                        keyboardOptions2 = keyboardOptionsA;
                        z13 = z10;
                        textStyle2 = textStyleA;
                        modifier3 = modifier2;
                        z14 = z8;
                        e1Var2 = e1Var;
                        function5 = function2;
                        mVar2 = mVar;
                        a0Var2 = a0Var;
                    }
                    i40 = i6;
                    i41 = i7;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: o0.r
                            public final Object invoke(Object obj, Object obj2) {
                                return s.q(str, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i37 = i35 | 24576;
                i38 = i10 & 32768;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i9 & 196608) == 0) {
                    i37 |= composerD.R(function3) ? 131072 : 65536;
                }
                i39 = i37;
                if ((i11 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (composerD.g(z11, i11 & 1)) {
                    composerD.S();
                    if ((i8 & 1) != 0) {
                        if (i47 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.o
                                    public final Object invoke(Object obj) {
                                        return s.j((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        m2Var4 = m2VarA;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            function3B = s0.f20410a.b();
                        } else {
                            function3B = function3;
                        }
                        z16 = z15;
                        i6 = i42;
                        i7 = i43;
                        z17 = z10;
                        textStyle3 = textStyleA;
                        modifier4 = modifier2;
                        e1Var3 = e1VarC;
                        a0Var3 = solidColor;
                        i44 = i11;
                        keyboardOptions3 = keyboardOptionsA;
                        function7 = function6;
                        mVar4 = mVar3;
                    } else {
                        if (i47 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.o
                                    public final Object invoke(Object obj) {
                                        return s.j((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        m2Var4 = m2VarA;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            function3B = s0.f20410a.b();
                        } else {
                            function3B = function3;
                        }
                        z16 = z15;
                        i6 = i42;
                        i7 = i43;
                        z17 = z10;
                        textStyle3 = textStyleA;
                        modifier4 = modifier2;
                        e1Var3 = e1VarC;
                        a0Var3 = solidColor;
                        i44 = i11;
                        keyboardOptions3 = keyboardOptionsA;
                        function7 = function6;
                        mVar4 = mVar3;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(2026950908, i44, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                    }
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        o1 o1VarD4 = k0.d(new TextFieldValue(str, 0L, (x2) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                        composerD.I(o1VarD4);
                        objO2 = o1VarD4;
                    }
                    o1Var = (o1) objO2;
                    textFieldValueI = TextFieldValue.i(k(o1Var), str, 0L, null, 6, null);
                    zChanged = composerD.changed(textFieldValueI);
                    Function1<? super TextLayoutResult, Unit> function11 = function7;
                    objO3 = composerD.O();
                    Modifier modifier8 = modifier4;
                    if (zChanged) {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                            public final Object invoke() {
                                return s.m(textFieldValueI, o1Var);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                            public final Object invoke() {
                                return s.m(textFieldValueI, o1Var);
                            }
                        };
                        composerD.I(objO3);
                    }
                    p008k1.Function0.i((kotlin.jvm.functions.Function0) objO3, composerD, 0);
                    if ((i44 & 14) == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    objO4 = composerD.O();
                    if (z18) {
                        objO4 = k0.d(str, null, 2, null);
                        composerD.I(objO4);
                    } else {
                        objO4 = k0.d(str, null, 2, null);
                        composerD.I(objO4);
                    }
                    o1Var2 = (o1) objO4;
                    ImeOptions imeOptionsI4 = keyboardOptions3.i(z16);
                    boolean z112 = !z16;
                    if (z16) {
                        i45 = 1;
                    } else {
                        i45 = i7;
                    }
                    if (z16) {
                        i46 = 1;
                    } else {
                        i46 = i6;
                    }
                    KeyboardOptions keyboardOptions7 = keyboardOptions3;
                    zChanged2 = composerD.changed(o1Var2) | ((i44 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                    objO5 = composerD.O();
                    if (zChanged2) {
                        objO5 = new Function1() { // from class: o0.q
                            public final Object invoke(Object obj) {
                                return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: o0.q
                            public final Object invoke(Object obj) {
                                return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    int i411 = i39 << 9;
                    composer2 = composerD;
                    boolean z23 = z9;
                    r1.q(textFieldValueI, (Function1) objO5, modifier8, textStyle3, e1Var3, function11, mVar4, a0Var3, z112, i46, i45, imeOptionsI4, m2Var4, z23, z17, function3B, null, composer2, (i44 & 896) | ((i44 >> 6) & 7168) | (57344 & i411) | (458752 & i411) | (3670016 & i411) | (i411 & 29360128), ((i44 >> 15) & 896) | (i44 & 7168) | (57344 & i44) | (i39 & 458752), 65536);
                    if (d.P()) {
                        d.X();
                    }
                    textStyle2 = textStyle3;
                    mVar2 = mVar4;
                    a0Var2 = a0Var3;
                    z12 = z23;
                    z13 = z17;
                    function4 = function3B;
                    keyboardOptions2 = keyboardOptions7;
                    z14 = z16;
                    modifier3 = modifier8;
                    e1Var2 = e1Var3;
                    function5 = function11;
                    m2Var3 = m2Var4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function4 = function3;
                    m2Var3 = m2Var2;
                    z12 = z9;
                    keyboardOptions2 = keyboardOptionsA;
                    z13 = z10;
                    textStyle2 = textStyleA;
                    modifier3 = modifier2;
                    z14 = z8;
                    e1Var2 = e1Var;
                    function5 = function2;
                    mVar2 = mVar;
                    a0Var2 = a0Var;
                }
                i40 = i6;
                i41 = i7;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: o0.r
                        public final Object invoke(Object obj, Object obj2) {
                            return s.q(str, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i11 |= 3072;
            z9 = z6;
            i14 = i10 & 16;
            if (i14 != 0) {
                if ((i8 & 24576) == 0) {
                    z10 = z7;
                    if (composerD.w(z10)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i11 |= i15;
                }
                i16 = i10 & 32;
                if (i16 != 0) {
                    i11 |= 196608;
                    textStyleA = textStyle;
                } else {
                    textStyleA = textStyle;
                    if ((i8 & 196608) == 0) {
                        if (composerD.changed(textStyleA)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i11 |= i17;
                    }
                }
                i18 = i10 & 64;
                if (i18 != 0) {
                    i11 |= 1572864;
                    keyboardOptionsA = keyboardOptions;
                } else {
                    keyboardOptionsA = keyboardOptions;
                    if ((i8 & 1572864) == 0) {
                        if (composerD.changed(keyboardOptionsA)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i11 |= i19;
                    }
                }
                i20 = i10 & 128;
                if (i20 != 0) {
                    i11 |= 12582912;
                    m2Var2 = m2Var;
                } else {
                    m2Var2 = m2Var;
                    if ((i8 & 12582912) == 0) {
                        if (composerD.changed(m2Var2)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i11 |= i21;
                    }
                }
                i22 = i10 & 256;
                if (i22 != 0) {
                    i11 |= 100663296;
                } else if ((i8 & 100663296) == 0) {
                    if (composerD.w(z8)) {
                        i23 = 67108864;
                    } else {
                        i23 = 33554432;
                    }
                    i11 |= i23;
                }
                if ((i8 & 805306368) != 0) {
                    i11 |= ((i10 & 512) == 0 || !composerD.z(i6)) ? 268435456 : 536870912;
                }
                i24 = i10 & 1024;
                if (i24 != 0) {
                    i25 = i9 | 6;
                } else if ((i9 & 6) == 0) {
                    if (composerD.z(i7)) {
                        i26 = 4;
                    } else {
                        i26 = 2;
                    }
                    i25 = i9 | i26;
                } else {
                    i25 = i9;
                }
                i27 = i10 & 2048;
                if (i27 != 0) {
                    i25 |= 48;
                } else if ((i9 & 48) != 0) {
                    if (composerD.changed(e1Var)) {
                        i28 = 32;
                    } else {
                        i28 = 16;
                    }
                    i25 |= i28;
                }
                i29 = i25;
                i30 = i10 & 4096;
                if (i30 != 0) {
                    i31 = i29 | 384;
                } else if ((i9 & 384) == 0) {
                    if (composerD.R(function2)) {
                        i32 = 256;
                    } else {
                        i32 = 128;
                    }
                    i31 = i29 | i32;
                } else {
                    i31 = i29;
                }
                i33 = i10 & 8192;
                if (i33 != 0) {
                    i35 = i31 | 3072;
                } else {
                    i34 = i31;
                    if ((i9 & 3072) == 0) {
                        i35 = i34 | (composerD.changed(mVar) ? 2048 : 1024);
                    } else {
                        i35 = i34;
                    }
                }
                i36 = i10 & 16384;
                if (i36 != 0) {
                    i37 = i35;
                    if ((i9 & 24576) == 0) {
                        i37 |= composerD.changed(a0Var) ? 16384 : 8192;
                    }
                    i38 = i10 & 32768;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i9 & 196608) == 0) {
                        i37 |= composerD.R(function3) ? 131072 : 65536;
                    }
                    i39 = i37;
                    if ((i11 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (composerD.g(z11, i11 & 1)) {
                        composerD.S();
                        if ((i8 & 1) != 0) {
                            if (i47 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                z9 = true;
                            }
                            if (i14 != 0) {
                                z10 = false;
                            }
                            if (i16 != 0) {
                                textStyleA = TextStyle.INSTANCE.a();
                            }
                            if (i18 != 0) {
                                keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                            }
                            if (i20 != 0) {
                                m2VarA = m2.INSTANCE.a();
                            } else {
                                m2VarA = m2Var2;
                            }
                            if (i22 != 0) {
                                z15 = false;
                            } else {
                                z15 = z8;
                            }
                            if ((i10 & 512) != 0) {
                                if (z15) {
                                    i42 = 1;
                                } else {
                                    i42 = Integer.MAX_VALUE;
                                }
                                i11 &= -1879048193;
                            } else {
                                i42 = i6;
                            }
                            if (i24 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i7;
                            }
                            if (i27 != 0) {
                                e1VarC = e1.INSTANCE.c();
                            } else {
                                e1VarC = e1Var;
                            }
                            if (i30 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new Function1() { // from class: o0.o
                                        public final Object invoke(Object obj) {
                                            return s.j((TextLayoutResult) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function6 = (Function1) objO;
                            } else {
                                function6 = function2;
                            }
                            if (i33 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            m2Var4 = m2VarA;
                            if (i36 != 0) {
                                solidColor = new SolidColor(i0.INSTANCE.a(), null);
                            } else {
                                solidColor = a0Var;
                            }
                            if (i38 != 0) {
                                function3B = s0.f20410a.b();
                            } else {
                                function3B = function3;
                            }
                            z16 = z15;
                            i6 = i42;
                            i7 = i43;
                            z17 = z10;
                            textStyle3 = textStyleA;
                            modifier4 = modifier2;
                            e1Var3 = e1VarC;
                            a0Var3 = solidColor;
                            i44 = i11;
                            keyboardOptions3 = keyboardOptionsA;
                            function7 = function6;
                            mVar4 = mVar3;
                        } else {
                            if (i47 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                z9 = true;
                            }
                            if (i14 != 0) {
                                z10 = false;
                            }
                            if (i16 != 0) {
                                textStyleA = TextStyle.INSTANCE.a();
                            }
                            if (i18 != 0) {
                                keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                            }
                            if (i20 != 0) {
                                m2VarA = m2.INSTANCE.a();
                            } else {
                                m2VarA = m2Var2;
                            }
                            if (i22 != 0) {
                                z15 = false;
                            } else {
                                z15 = z8;
                            }
                            if ((i10 & 512) != 0) {
                                if (z15) {
                                    i42 = 1;
                                } else {
                                    i42 = Integer.MAX_VALUE;
                                }
                                i11 &= -1879048193;
                            } else {
                                i42 = i6;
                            }
                            if (i24 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i7;
                            }
                            if (i27 != 0) {
                                e1VarC = e1.INSTANCE.c();
                            } else {
                                e1VarC = e1Var;
                            }
                            if (i30 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new Function1() { // from class: o0.o
                                        public final Object invoke(Object obj) {
                                            return s.j((TextLayoutResult) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function6 = (Function1) objO;
                            } else {
                                function6 = function2;
                            }
                            if (i33 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            m2Var4 = m2VarA;
                            if (i36 != 0) {
                                solidColor = new SolidColor(i0.INSTANCE.a(), null);
                            } else {
                                solidColor = a0Var;
                            }
                            if (i38 != 0) {
                                function3B = s0.f20410a.b();
                            } else {
                                function3B = function3;
                            }
                            z16 = z15;
                            i6 = i42;
                            i7 = i43;
                            z17 = z10;
                            textStyle3 = textStyleA;
                            modifier4 = modifier2;
                            e1Var3 = e1VarC;
                            a0Var3 = solidColor;
                            i44 = i11;
                            keyboardOptions3 = keyboardOptionsA;
                            function7 = function6;
                            mVar4 = mVar3;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2026950908, i44, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                        }
                        objO2 = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO2 == companion.a()) {
                            o1 o1VarD5 = k0.d(new TextFieldValue(str, 0L, (x2) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                            composerD.I(o1VarD5);
                            objO2 = o1VarD5;
                        }
                        o1Var = (o1) objO2;
                        textFieldValueI = TextFieldValue.i(k(o1Var), str, 0L, null, 6, null);
                        zChanged = composerD.changed(textFieldValueI);
                        Function1<? super TextLayoutResult, Unit> function12 = function7;
                        objO3 = composerD.O();
                        Modifier modifier9 = modifier4;
                        if (zChanged) {
                            objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                                public final Object invoke() {
                                    return s.m(textFieldValueI, o1Var);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                                public final Object invoke() {
                                    return s.m(textFieldValueI, o1Var);
                                }
                            };
                            composerD.I(objO3);
                        }
                        p008k1.Function0.i((kotlin.jvm.functions.Function0) objO3, composerD, 0);
                        if ((i44 & 14) == 4) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        objO4 = composerD.O();
                        if (z18) {
                            objO4 = k0.d(str, null, 2, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = k0.d(str, null, 2, null);
                            composerD.I(objO4);
                        }
                        o1Var2 = (o1) objO4;
                        ImeOptions imeOptionsI5 = keyboardOptions3.i(z16);
                        boolean z113 = !z16;
                        if (z16) {
                            i45 = 1;
                        } else {
                            i45 = i7;
                        }
                        if (z16) {
                            i46 = 1;
                        } else {
                            i46 = i6;
                        }
                        KeyboardOptions keyboardOptions8 = keyboardOptions3;
                        zChanged2 = composerD.changed(o1Var2) | ((i44 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                        objO5 = composerD.O();
                        if (zChanged2) {
                            objO5 = new Function1() { // from class: o0.q
                                public final Object invoke(Object obj) {
                                    return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                                }
                            };
                            composerD.I(objO5);
                        } else {
                            objO5 = new Function1() { // from class: o0.q
                                public final Object invoke(Object obj) {
                                    return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                                }
                            };
                            composerD.I(objO5);
                        }
                        int i412 = i39 << 9;
                        composer2 = composerD;
                        boolean z24 = z9;
                        r1.q(textFieldValueI, (Function1) objO5, modifier9, textStyle3, e1Var3, function12, mVar4, a0Var3, z113, i46, i45, imeOptionsI5, m2Var4, z24, z17, function3B, null, composer2, (i44 & 896) | ((i44 >> 6) & 7168) | (57344 & i412) | (458752 & i412) | (3670016 & i412) | (i412 & 29360128), ((i44 >> 15) & 896) | (i44 & 7168) | (57344 & i44) | (i39 & 458752), 65536);
                        if (d.P()) {
                            d.X();
                        }
                        textStyle2 = textStyle3;
                        mVar2 = mVar4;
                        a0Var2 = a0Var3;
                        z12 = z24;
                        z13 = z17;
                        function4 = function3B;
                        keyboardOptions2 = keyboardOptions8;
                        z14 = z16;
                        modifier3 = modifier9;
                        e1Var2 = e1Var3;
                        function5 = function12;
                        m2Var3 = m2Var4;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function4 = function3;
                        m2Var3 = m2Var2;
                        z12 = z9;
                        keyboardOptions2 = keyboardOptionsA;
                        z13 = z10;
                        textStyle2 = textStyleA;
                        modifier3 = modifier2;
                        z14 = z8;
                        e1Var2 = e1Var;
                        function5 = function2;
                        mVar2 = mVar;
                        a0Var2 = a0Var;
                    }
                    i40 = i6;
                    i41 = i7;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: o0.r
                            public final Object invoke(Object obj, Object obj2) {
                                return s.q(str, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i37 = i35 | 24576;
                i38 = i10 & 32768;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i9 & 196608) == 0) {
                    i37 |= composerD.R(function3) ? 131072 : 65536;
                }
                i39 = i37;
                if ((i11 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (composerD.g(z11, i11 & 1)) {
                    composerD.S();
                    if ((i8 & 1) != 0) {
                        if (i47 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.o
                                    public final Object invoke(Object obj) {
                                        return s.j((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        m2Var4 = m2VarA;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            function3B = s0.f20410a.b();
                        } else {
                            function3B = function3;
                        }
                        z16 = z15;
                        i6 = i42;
                        i7 = i43;
                        z17 = z10;
                        textStyle3 = textStyleA;
                        modifier4 = modifier2;
                        e1Var3 = e1VarC;
                        a0Var3 = solidColor;
                        i44 = i11;
                        keyboardOptions3 = keyboardOptionsA;
                        function7 = function6;
                        mVar4 = mVar3;
                    } else {
                        if (i47 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.o
                                    public final Object invoke(Object obj) {
                                        return s.j((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        m2Var4 = m2VarA;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            function3B = s0.f20410a.b();
                        } else {
                            function3B = function3;
                        }
                        z16 = z15;
                        i6 = i42;
                        i7 = i43;
                        z17 = z10;
                        textStyle3 = textStyleA;
                        modifier4 = modifier2;
                        e1Var3 = e1VarC;
                        a0Var3 = solidColor;
                        i44 = i11;
                        keyboardOptions3 = keyboardOptionsA;
                        function7 = function6;
                        mVar4 = mVar3;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(2026950908, i44, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                    }
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        o1 o1VarD6 = k0.d(new TextFieldValue(str, 0L, (x2) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                        composerD.I(o1VarD6);
                        objO2 = o1VarD6;
                    }
                    o1Var = (o1) objO2;
                    textFieldValueI = TextFieldValue.i(k(o1Var), str, 0L, null, 6, null);
                    zChanged = composerD.changed(textFieldValueI);
                    Function1<? super TextLayoutResult, Unit> function13 = function7;
                    objO3 = composerD.O();
                    Modifier modifier10 = modifier4;
                    if (zChanged) {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                            public final Object invoke() {
                                return s.m(textFieldValueI, o1Var);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                            public final Object invoke() {
                                return s.m(textFieldValueI, o1Var);
                            }
                        };
                        composerD.I(objO3);
                    }
                    p008k1.Function0.i((kotlin.jvm.functions.Function0) objO3, composerD, 0);
                    if ((i44 & 14) == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    objO4 = composerD.O();
                    if (z18) {
                        objO4 = k0.d(str, null, 2, null);
                        composerD.I(objO4);
                    } else {
                        objO4 = k0.d(str, null, 2, null);
                        composerD.I(objO4);
                    }
                    o1Var2 = (o1) objO4;
                    ImeOptions imeOptionsI6 = keyboardOptions3.i(z16);
                    boolean z114 = !z16;
                    if (z16) {
                        i45 = 1;
                    } else {
                        i45 = i7;
                    }
                    if (z16) {
                        i46 = 1;
                    } else {
                        i46 = i6;
                    }
                    KeyboardOptions keyboardOptions9 = keyboardOptions3;
                    zChanged2 = composerD.changed(o1Var2) | ((i44 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                    objO5 = composerD.O();
                    if (zChanged2) {
                        objO5 = new Function1() { // from class: o0.q
                            public final Object invoke(Object obj) {
                                return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: o0.q
                            public final Object invoke(Object obj) {
                                return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    int i413 = i39 << 9;
                    composer2 = composerD;
                    boolean z25 = z9;
                    r1.q(textFieldValueI, (Function1) objO5, modifier10, textStyle3, e1Var3, function13, mVar4, a0Var3, z114, i46, i45, imeOptionsI6, m2Var4, z25, z17, function3B, null, composer2, (i44 & 896) | ((i44 >> 6) & 7168) | (57344 & i413) | (458752 & i413) | (3670016 & i413) | (i413 & 29360128), ((i44 >> 15) & 896) | (i44 & 7168) | (57344 & i44) | (i39 & 458752), 65536);
                    if (d.P()) {
                        d.X();
                    }
                    textStyle2 = textStyle3;
                    mVar2 = mVar4;
                    a0Var2 = a0Var3;
                    z12 = z25;
                    z13 = z17;
                    function4 = function3B;
                    keyboardOptions2 = keyboardOptions9;
                    z14 = z16;
                    modifier3 = modifier10;
                    e1Var2 = e1Var3;
                    function5 = function13;
                    m2Var3 = m2Var4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function4 = function3;
                    m2Var3 = m2Var2;
                    z12 = z9;
                    keyboardOptions2 = keyboardOptionsA;
                    z13 = z10;
                    textStyle2 = textStyleA;
                    modifier3 = modifier2;
                    z14 = z8;
                    e1Var2 = e1Var;
                    function5 = function2;
                    mVar2 = mVar;
                    a0Var2 = a0Var;
                }
                i40 = i6;
                i41 = i7;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: o0.r
                        public final Object invoke(Object obj, Object obj2) {
                            return s.q(str, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i11 |= 24576;
            z10 = z7;
            i16 = i10 & 32;
            if (i16 != 0) {
                i11 |= 196608;
                textStyleA = textStyle;
            } else {
                textStyleA = textStyle;
                if ((i8 & 196608) == 0) {
                    if (composerD.changed(textStyleA)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i11 |= i17;
                }
            }
            i18 = i10 & 64;
            if (i18 != 0) {
                i11 |= 1572864;
                keyboardOptionsA = keyboardOptions;
            } else {
                keyboardOptionsA = keyboardOptions;
                if ((i8 & 1572864) == 0) {
                    if (composerD.changed(keyboardOptionsA)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i11 |= i19;
                }
            }
            i20 = i10 & 128;
            if (i20 != 0) {
                i11 |= 12582912;
                m2Var2 = m2Var;
            } else {
                m2Var2 = m2Var;
                if ((i8 & 12582912) == 0) {
                    if (composerD.changed(m2Var2)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i11 |= i21;
                }
            }
            i22 = i10 & 256;
            if (i22 != 0) {
                i11 |= 100663296;
            } else if ((i8 & 100663296) == 0) {
                if (composerD.w(z8)) {
                    i23 = 67108864;
                } else {
                    i23 = 33554432;
                }
                i11 |= i23;
            }
            if ((i8 & 805306368) != 0) {
                i11 |= ((i10 & 512) == 0 || !composerD.z(i6)) ? 268435456 : 536870912;
            }
            i24 = i10 & 1024;
            if (i24 != 0) {
                i25 = i9 | 6;
            } else if ((i9 & 6) == 0) {
                if (composerD.z(i7)) {
                    i26 = 4;
                } else {
                    i26 = 2;
                }
                i25 = i9 | i26;
            } else {
                i25 = i9;
            }
            i27 = i10 & 2048;
            if (i27 != 0) {
                i25 |= 48;
            } else if ((i9 & 48) != 0) {
                if (composerD.changed(e1Var)) {
                    i28 = 32;
                } else {
                    i28 = 16;
                }
                i25 |= i28;
            }
            i29 = i25;
            i30 = i10 & 4096;
            if (i30 != 0) {
                i31 = i29 | 384;
            } else if ((i9 & 384) == 0) {
                if (composerD.R(function2)) {
                    i32 = 256;
                } else {
                    i32 = 128;
                }
                i31 = i29 | i32;
            } else {
                i31 = i29;
            }
            i33 = i10 & 8192;
            if (i33 != 0) {
                i35 = i31 | 3072;
            } else {
                i34 = i31;
                if ((i9 & 3072) == 0) {
                    i35 = i34 | (composerD.changed(mVar) ? 2048 : 1024);
                } else {
                    i35 = i34;
                }
            }
            i36 = i10 & 16384;
            if (i36 != 0) {
                i37 = i35;
                if ((i9 & 24576) == 0) {
                    i37 |= composerD.changed(a0Var) ? 16384 : 8192;
                }
                i38 = i10 & 32768;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i9 & 196608) == 0) {
                    i37 |= composerD.R(function3) ? 131072 : 65536;
                }
                i39 = i37;
                if ((i11 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (composerD.g(z11, i11 & 1)) {
                    composerD.S();
                    if ((i8 & 1) != 0) {
                        if (i47 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.o
                                    public final Object invoke(Object obj) {
                                        return s.j((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        m2Var4 = m2VarA;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            function3B = s0.f20410a.b();
                        } else {
                            function3B = function3;
                        }
                        z16 = z15;
                        i6 = i42;
                        i7 = i43;
                        z17 = z10;
                        textStyle3 = textStyleA;
                        modifier4 = modifier2;
                        e1Var3 = e1VarC;
                        a0Var3 = solidColor;
                        i44 = i11;
                        keyboardOptions3 = keyboardOptionsA;
                        function7 = function6;
                        mVar4 = mVar3;
                    } else {
                        if (i47 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.o
                                    public final Object invoke(Object obj) {
                                        return s.j((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        m2Var4 = m2VarA;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            function3B = s0.f20410a.b();
                        } else {
                            function3B = function3;
                        }
                        z16 = z15;
                        i6 = i42;
                        i7 = i43;
                        z17 = z10;
                        textStyle3 = textStyleA;
                        modifier4 = modifier2;
                        e1Var3 = e1VarC;
                        a0Var3 = solidColor;
                        i44 = i11;
                        keyboardOptions3 = keyboardOptionsA;
                        function7 = function6;
                        mVar4 = mVar3;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(2026950908, i44, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                    }
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        o1 o1VarD7 = k0.d(new TextFieldValue(str, 0L, (x2) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                        composerD.I(o1VarD7);
                        objO2 = o1VarD7;
                    }
                    o1Var = (o1) objO2;
                    textFieldValueI = TextFieldValue.i(k(o1Var), str, 0L, null, 6, null);
                    zChanged = composerD.changed(textFieldValueI);
                    Function1<? super TextLayoutResult, Unit> function14 = function7;
                    objO3 = composerD.O();
                    Modifier modifier11 = modifier4;
                    if (zChanged) {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                            public final Object invoke() {
                                return s.m(textFieldValueI, o1Var);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                            public final Object invoke() {
                                return s.m(textFieldValueI, o1Var);
                            }
                        };
                        composerD.I(objO3);
                    }
                    p008k1.Function0.i((kotlin.jvm.functions.Function0) objO3, composerD, 0);
                    if ((i44 & 14) == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    objO4 = composerD.O();
                    if (z18) {
                        objO4 = k0.d(str, null, 2, null);
                        composerD.I(objO4);
                    } else {
                        objO4 = k0.d(str, null, 2, null);
                        composerD.I(objO4);
                    }
                    o1Var2 = (o1) objO4;
                    ImeOptions imeOptionsI7 = keyboardOptions3.i(z16);
                    boolean z115 = !z16;
                    if (z16) {
                        i45 = 1;
                    } else {
                        i45 = i7;
                    }
                    if (z16) {
                        i46 = 1;
                    } else {
                        i46 = i6;
                    }
                    KeyboardOptions keyboardOptions10 = keyboardOptions3;
                    zChanged2 = composerD.changed(o1Var2) | ((i44 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                    objO5 = composerD.O();
                    if (zChanged2) {
                        objO5 = new Function1() { // from class: o0.q
                            public final Object invoke(Object obj) {
                                return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: o0.q
                            public final Object invoke(Object obj) {
                                return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    int i414 = i39 << 9;
                    composer2 = composerD;
                    boolean z26 = z9;
                    r1.q(textFieldValueI, (Function1) objO5, modifier11, textStyle3, e1Var3, function14, mVar4, a0Var3, z115, i46, i45, imeOptionsI7, m2Var4, z26, z17, function3B, null, composer2, (i44 & 896) | ((i44 >> 6) & 7168) | (57344 & i414) | (458752 & i414) | (3670016 & i414) | (i414 & 29360128), ((i44 >> 15) & 896) | (i44 & 7168) | (57344 & i44) | (i39 & 458752), 65536);
                    if (d.P()) {
                        d.X();
                    }
                    textStyle2 = textStyle3;
                    mVar2 = mVar4;
                    a0Var2 = a0Var3;
                    z12 = z26;
                    z13 = z17;
                    function4 = function3B;
                    keyboardOptions2 = keyboardOptions10;
                    z14 = z16;
                    modifier3 = modifier11;
                    e1Var2 = e1Var3;
                    function5 = function14;
                    m2Var3 = m2Var4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function4 = function3;
                    m2Var3 = m2Var2;
                    z12 = z9;
                    keyboardOptions2 = keyboardOptionsA;
                    z13 = z10;
                    textStyle2 = textStyleA;
                    modifier3 = modifier2;
                    z14 = z8;
                    e1Var2 = e1Var;
                    function5 = function2;
                    mVar2 = mVar;
                    a0Var2 = a0Var;
                }
                i40 = i6;
                i41 = i7;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: o0.r
                        public final Object invoke(Object obj, Object obj2) {
                            return s.q(str, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i37 = i35 | 24576;
            i38 = i10 & 32768;
            if (i38 != 0) {
                i37 |= 196608;
            } else if ((i9 & 196608) == 0) {
                i37 |= composerD.R(function3) ? 131072 : 65536;
            }
            i39 = i37;
            if ((i11 & 306783379) == 306783378) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (composerD.g(z11, i11 & 1)) {
                composerD.S();
                if ((i8 & 1) != 0) {
                    if (i47 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z9 = true;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    }
                    if (i16 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    }
                    if (i18 != 0) {
                        keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                    }
                    if (i20 != 0) {
                        m2VarA = m2.INSTANCE.a();
                    } else {
                        m2VarA = m2Var2;
                    }
                    if (i22 != 0) {
                        z15 = false;
                    } else {
                        z15 = z8;
                    }
                    if ((i10 & 512) != 0) {
                        if (z15) {
                            i42 = 1;
                        } else {
                            i42 = Integer.MAX_VALUE;
                        }
                        i11 &= -1879048193;
                    } else {
                        i42 = i6;
                    }
                    if (i24 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i7;
                    }
                    if (i27 != 0) {
                        e1VarC = e1.INSTANCE.c();
                    } else {
                        e1VarC = e1Var;
                    }
                    if (i30 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new Function1() { // from class: o0.o
                                public final Object invoke(Object obj) {
                                    return s.j((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function2;
                    }
                    if (i33 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    m2Var4 = m2VarA;
                    if (i36 != 0) {
                        solidColor = new SolidColor(i0.INSTANCE.a(), null);
                    } else {
                        solidColor = a0Var;
                    }
                    if (i38 != 0) {
                        function3B = s0.f20410a.b();
                    } else {
                        function3B = function3;
                    }
                    z16 = z15;
                    i6 = i42;
                    i7 = i43;
                    z17 = z10;
                    textStyle3 = textStyleA;
                    modifier4 = modifier2;
                    e1Var3 = e1VarC;
                    a0Var3 = solidColor;
                    i44 = i11;
                    keyboardOptions3 = keyboardOptionsA;
                    function7 = function6;
                    mVar4 = mVar3;
                } else {
                    if (i47 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z9 = true;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    }
                    if (i16 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    }
                    if (i18 != 0) {
                        keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                    }
                    if (i20 != 0) {
                        m2VarA = m2.INSTANCE.a();
                    } else {
                        m2VarA = m2Var2;
                    }
                    if (i22 != 0) {
                        z15 = false;
                    } else {
                        z15 = z8;
                    }
                    if ((i10 & 512) != 0) {
                        if (z15) {
                            i42 = 1;
                        } else {
                            i42 = Integer.MAX_VALUE;
                        }
                        i11 &= -1879048193;
                    } else {
                        i42 = i6;
                    }
                    if (i24 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i7;
                    }
                    if (i27 != 0) {
                        e1VarC = e1.INSTANCE.c();
                    } else {
                        e1VarC = e1Var;
                    }
                    if (i30 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new Function1() { // from class: o0.o
                                public final Object invoke(Object obj) {
                                    return s.j((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function2;
                    }
                    if (i33 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    m2Var4 = m2VarA;
                    if (i36 != 0) {
                        solidColor = new SolidColor(i0.INSTANCE.a(), null);
                    } else {
                        solidColor = a0Var;
                    }
                    if (i38 != 0) {
                        function3B = s0.f20410a.b();
                    } else {
                        function3B = function3;
                    }
                    z16 = z15;
                    i6 = i42;
                    i7 = i43;
                    z17 = z10;
                    textStyle3 = textStyleA;
                    modifier4 = modifier2;
                    e1Var3 = e1VarC;
                    a0Var3 = solidColor;
                    i44 = i11;
                    keyboardOptions3 = keyboardOptionsA;
                    function7 = function6;
                    mVar4 = mVar3;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(2026950908, i44, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                }
                objO2 = composerD.O();
                companion = Composer.INSTANCE;
                if (objO2 == companion.a()) {
                    o1 o1VarD8 = k0.d(new TextFieldValue(str, 0L, (x2) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                    composerD.I(o1VarD8);
                    objO2 = o1VarD8;
                }
                o1Var = (o1) objO2;
                textFieldValueI = TextFieldValue.i(k(o1Var), str, 0L, null, 6, null);
                zChanged = composerD.changed(textFieldValueI);
                Function1<? super TextLayoutResult, Unit> function15 = function7;
                objO3 = composerD.O();
                Modifier modifier12 = modifier4;
                if (zChanged) {
                    objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                        public final Object invoke() {
                            return s.m(textFieldValueI, o1Var);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                        public final Object invoke() {
                            return s.m(textFieldValueI, o1Var);
                        }
                    };
                    composerD.I(objO3);
                }
                p008k1.Function0.i((kotlin.jvm.functions.Function0) objO3, composerD, 0);
                if ((i44 & 14) == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                objO4 = composerD.O();
                if (z18) {
                    objO4 = k0.d(str, null, 2, null);
                    composerD.I(objO4);
                } else {
                    objO4 = k0.d(str, null, 2, null);
                    composerD.I(objO4);
                }
                o1Var2 = (o1) objO4;
                ImeOptions imeOptionsI8 = keyboardOptions3.i(z16);
                boolean z116 = !z16;
                if (z16) {
                    i45 = 1;
                } else {
                    i45 = i7;
                }
                if (z16) {
                    i46 = 1;
                } else {
                    i46 = i6;
                }
                KeyboardOptions keyboardOptions11 = keyboardOptions3;
                zChanged2 = composerD.changed(o1Var2) | ((i44 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                objO5 = composerD.O();
                if (zChanged2) {
                    objO5 = new Function1() { // from class: o0.q
                        public final Object invoke(Object obj) {
                            return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                        }
                    };
                    composerD.I(objO5);
                } else {
                    objO5 = new Function1() { // from class: o0.q
                        public final Object invoke(Object obj) {
                            return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                int i415 = i39 << 9;
                composer2 = composerD;
                boolean z27 = z9;
                r1.q(textFieldValueI, (Function1) objO5, modifier12, textStyle3, e1Var3, function15, mVar4, a0Var3, z116, i46, i45, imeOptionsI8, m2Var4, z27, z17, function3B, null, composer2, (i44 & 896) | ((i44 >> 6) & 7168) | (57344 & i415) | (458752 & i415) | (3670016 & i415) | (i415 & 29360128), ((i44 >> 15) & 896) | (i44 & 7168) | (57344 & i44) | (i39 & 458752), 65536);
                if (d.P()) {
                    d.X();
                }
                textStyle2 = textStyle3;
                mVar2 = mVar4;
                a0Var2 = a0Var3;
                z12 = z27;
                z13 = z17;
                function4 = function3B;
                keyboardOptions2 = keyboardOptions11;
                z14 = z16;
                modifier3 = modifier12;
                e1Var2 = e1Var3;
                function5 = function15;
                m2Var3 = m2Var4;
            } else {
                composer2 = composerD;
                composer2.r();
                function4 = function3;
                m2Var3 = m2Var2;
                z12 = z9;
                keyboardOptions2 = keyboardOptionsA;
                z13 = z10;
                textStyle2 = textStyleA;
                modifier3 = modifier2;
                z14 = z8;
                e1Var2 = e1Var;
                function5 = function2;
                mVar2 = mVar;
                a0Var2 = a0Var;
            }
            i40 = i6;
            i41 = i7;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: o0.r
                    public final Object invoke(Object obj, Object obj2) {
                        return s.q(str, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i11 |= 384;
        modifier2 = modifier;
        i12 = i10 & 8;
        if (i12 != 0) {
            if ((i8 & 3072) == 0) {
                z9 = z6;
                if (composerD.w(z9)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i11 |= i13;
            }
            i14 = i10 & 16;
            if (i14 != 0) {
                if ((i8 & 24576) == 0) {
                    z10 = z7;
                    if (composerD.w(z10)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i11 |= i15;
                }
                i16 = i10 & 32;
                if (i16 != 0) {
                    i11 |= 196608;
                    textStyleA = textStyle;
                } else {
                    textStyleA = textStyle;
                    if ((i8 & 196608) == 0) {
                        if (composerD.changed(textStyleA)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i11 |= i17;
                    }
                }
                i18 = i10 & 64;
                if (i18 != 0) {
                    i11 |= 1572864;
                    keyboardOptionsA = keyboardOptions;
                } else {
                    keyboardOptionsA = keyboardOptions;
                    if ((i8 & 1572864) == 0) {
                        if (composerD.changed(keyboardOptionsA)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i11 |= i19;
                    }
                }
                i20 = i10 & 128;
                if (i20 != 0) {
                    i11 |= 12582912;
                    m2Var2 = m2Var;
                } else {
                    m2Var2 = m2Var;
                    if ((i8 & 12582912) == 0) {
                        if (composerD.changed(m2Var2)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i11 |= i21;
                    }
                }
                i22 = i10 & 256;
                if (i22 != 0) {
                    i11 |= 100663296;
                } else if ((i8 & 100663296) == 0) {
                    if (composerD.w(z8)) {
                        i23 = 67108864;
                    } else {
                        i23 = 33554432;
                    }
                    i11 |= i23;
                }
                if ((i8 & 805306368) != 0) {
                    i11 |= ((i10 & 512) == 0 || !composerD.z(i6)) ? 268435456 : 536870912;
                }
                i24 = i10 & 1024;
                if (i24 != 0) {
                    i25 = i9 | 6;
                } else if ((i9 & 6) == 0) {
                    if (composerD.z(i7)) {
                        i26 = 4;
                    } else {
                        i26 = 2;
                    }
                    i25 = i9 | i26;
                } else {
                    i25 = i9;
                }
                i27 = i10 & 2048;
                if (i27 != 0) {
                    i25 |= 48;
                } else if ((i9 & 48) != 0) {
                    if (composerD.changed(e1Var)) {
                        i28 = 32;
                    } else {
                        i28 = 16;
                    }
                    i25 |= i28;
                }
                i29 = i25;
                i30 = i10 & 4096;
                if (i30 != 0) {
                    i31 = i29 | 384;
                } else if ((i9 & 384) == 0) {
                    if (composerD.R(function2)) {
                        i32 = 256;
                    } else {
                        i32 = 128;
                    }
                    i31 = i29 | i32;
                } else {
                    i31 = i29;
                }
                i33 = i10 & 8192;
                if (i33 != 0) {
                    i35 = i31 | 3072;
                } else {
                    i34 = i31;
                    if ((i9 & 3072) == 0) {
                        i35 = i34 | (composerD.changed(mVar) ? 2048 : 1024);
                    } else {
                        i35 = i34;
                    }
                }
                i36 = i10 & 16384;
                if (i36 != 0) {
                    i37 = i35;
                    if ((i9 & 24576) == 0) {
                        i37 |= composerD.changed(a0Var) ? 16384 : 8192;
                    }
                    i38 = i10 & 32768;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i9 & 196608) == 0) {
                        i37 |= composerD.R(function3) ? 131072 : 65536;
                    }
                    i39 = i37;
                    if ((i11 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (composerD.g(z11, i11 & 1)) {
                        composerD.S();
                        if ((i8 & 1) != 0) {
                            if (i47 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                z9 = true;
                            }
                            if (i14 != 0) {
                                z10 = false;
                            }
                            if (i16 != 0) {
                                textStyleA = TextStyle.INSTANCE.a();
                            }
                            if (i18 != 0) {
                                keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                            }
                            if (i20 != 0) {
                                m2VarA = m2.INSTANCE.a();
                            } else {
                                m2VarA = m2Var2;
                            }
                            if (i22 != 0) {
                                z15 = false;
                            } else {
                                z15 = z8;
                            }
                            if ((i10 & 512) != 0) {
                                if (z15) {
                                    i42 = 1;
                                } else {
                                    i42 = Integer.MAX_VALUE;
                                }
                                i11 &= -1879048193;
                            } else {
                                i42 = i6;
                            }
                            if (i24 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i7;
                            }
                            if (i27 != 0) {
                                e1VarC = e1.INSTANCE.c();
                            } else {
                                e1VarC = e1Var;
                            }
                            if (i30 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new Function1() { // from class: o0.o
                                        public final Object invoke(Object obj) {
                                            return s.j((TextLayoutResult) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function6 = (Function1) objO;
                            } else {
                                function6 = function2;
                            }
                            if (i33 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            m2Var4 = m2VarA;
                            if (i36 != 0) {
                                solidColor = new SolidColor(i0.INSTANCE.a(), null);
                            } else {
                                solidColor = a0Var;
                            }
                            if (i38 != 0) {
                                function3B = s0.f20410a.b();
                            } else {
                                function3B = function3;
                            }
                            z16 = z15;
                            i6 = i42;
                            i7 = i43;
                            z17 = z10;
                            textStyle3 = textStyleA;
                            modifier4 = modifier2;
                            e1Var3 = e1VarC;
                            a0Var3 = solidColor;
                            i44 = i11;
                            keyboardOptions3 = keyboardOptionsA;
                            function7 = function6;
                            mVar4 = mVar3;
                        } else {
                            if (i47 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                z9 = true;
                            }
                            if (i14 != 0) {
                                z10 = false;
                            }
                            if (i16 != 0) {
                                textStyleA = TextStyle.INSTANCE.a();
                            }
                            if (i18 != 0) {
                                keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                            }
                            if (i20 != 0) {
                                m2VarA = m2.INSTANCE.a();
                            } else {
                                m2VarA = m2Var2;
                            }
                            if (i22 != 0) {
                                z15 = false;
                            } else {
                                z15 = z8;
                            }
                            if ((i10 & 512) != 0) {
                                if (z15) {
                                    i42 = 1;
                                } else {
                                    i42 = Integer.MAX_VALUE;
                                }
                                i11 &= -1879048193;
                            } else {
                                i42 = i6;
                            }
                            if (i24 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i7;
                            }
                            if (i27 != 0) {
                                e1VarC = e1.INSTANCE.c();
                            } else {
                                e1VarC = e1Var;
                            }
                            if (i30 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new Function1() { // from class: o0.o
                                        public final Object invoke(Object obj) {
                                            return s.j((TextLayoutResult) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function6 = (Function1) objO;
                            } else {
                                function6 = function2;
                            }
                            if (i33 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            m2Var4 = m2VarA;
                            if (i36 != 0) {
                                solidColor = new SolidColor(i0.INSTANCE.a(), null);
                            } else {
                                solidColor = a0Var;
                            }
                            if (i38 != 0) {
                                function3B = s0.f20410a.b();
                            } else {
                                function3B = function3;
                            }
                            z16 = z15;
                            i6 = i42;
                            i7 = i43;
                            z17 = z10;
                            textStyle3 = textStyleA;
                            modifier4 = modifier2;
                            e1Var3 = e1VarC;
                            a0Var3 = solidColor;
                            i44 = i11;
                            keyboardOptions3 = keyboardOptionsA;
                            function7 = function6;
                            mVar4 = mVar3;
                        }
                        composerD.J();
                        if (d.P()) {
                            d.Y(2026950908, i44, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                        }
                        objO2 = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO2 == companion.a()) {
                            o1 o1VarD9 = k0.d(new TextFieldValue(str, 0L, (x2) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                            composerD.I(o1VarD9);
                            objO2 = o1VarD9;
                        }
                        o1Var = (o1) objO2;
                        textFieldValueI = TextFieldValue.i(k(o1Var), str, 0L, null, 6, null);
                        zChanged = composerD.changed(textFieldValueI);
                        Function1<? super TextLayoutResult, Unit> function16 = function7;
                        objO3 = composerD.O();
                        Modifier modifier13 = modifier4;
                        if (zChanged) {
                            objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                                public final Object invoke() {
                                    return s.m(textFieldValueI, o1Var);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                                public final Object invoke() {
                                    return s.m(textFieldValueI, o1Var);
                                }
                            };
                            composerD.I(objO3);
                        }
                        p008k1.Function0.i((kotlin.jvm.functions.Function0) objO3, composerD, 0);
                        if ((i44 & 14) == 4) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        objO4 = composerD.O();
                        if (z18) {
                            objO4 = k0.d(str, null, 2, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = k0.d(str, null, 2, null);
                            composerD.I(objO4);
                        }
                        o1Var2 = (o1) objO4;
                        ImeOptions imeOptionsI9 = keyboardOptions3.i(z16);
                        boolean z117 = !z16;
                        if (z16) {
                            i45 = 1;
                        } else {
                            i45 = i7;
                        }
                        if (z16) {
                            i46 = 1;
                        } else {
                            i46 = i6;
                        }
                        KeyboardOptions keyboardOptions12 = keyboardOptions3;
                        zChanged2 = composerD.changed(o1Var2) | ((i44 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                        objO5 = composerD.O();
                        if (zChanged2) {
                            objO5 = new Function1() { // from class: o0.q
                                public final Object invoke(Object obj) {
                                    return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                                }
                            };
                            composerD.I(objO5);
                        } else {
                            objO5 = new Function1() { // from class: o0.q
                                public final Object invoke(Object obj) {
                                    return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                                }
                            };
                            composerD.I(objO5);
                        }
                        int i416 = i39 << 9;
                        composer2 = composerD;
                        boolean z28 = z9;
                        r1.q(textFieldValueI, (Function1) objO5, modifier13, textStyle3, e1Var3, function16, mVar4, a0Var3, z117, i46, i45, imeOptionsI9, m2Var4, z28, z17, function3B, null, composer2, (i44 & 896) | ((i44 >> 6) & 7168) | (57344 & i416) | (458752 & i416) | (3670016 & i416) | (i416 & 29360128), ((i44 >> 15) & 896) | (i44 & 7168) | (57344 & i44) | (i39 & 458752), 65536);
                        if (d.P()) {
                            d.X();
                        }
                        textStyle2 = textStyle3;
                        mVar2 = mVar4;
                        a0Var2 = a0Var3;
                        z12 = z28;
                        z13 = z17;
                        function4 = function3B;
                        keyboardOptions2 = keyboardOptions12;
                        z14 = z16;
                        modifier3 = modifier13;
                        e1Var2 = e1Var3;
                        function5 = function16;
                        m2Var3 = m2Var4;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function4 = function3;
                        m2Var3 = m2Var2;
                        z12 = z9;
                        keyboardOptions2 = keyboardOptionsA;
                        z13 = z10;
                        textStyle2 = textStyleA;
                        modifier3 = modifier2;
                        z14 = z8;
                        e1Var2 = e1Var;
                        function5 = function2;
                        mVar2 = mVar;
                        a0Var2 = a0Var;
                    }
                    i40 = i6;
                    i41 = i7;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: o0.r
                            public final Object invoke(Object obj, Object obj2) {
                                return s.q(str, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i37 = i35 | 24576;
                i38 = i10 & 32768;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i9 & 196608) == 0) {
                    i37 |= composerD.R(function3) ? 131072 : 65536;
                }
                i39 = i37;
                if ((i11 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (composerD.g(z11, i11 & 1)) {
                    composerD.S();
                    if ((i8 & 1) != 0) {
                        if (i47 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.o
                                    public final Object invoke(Object obj) {
                                        return s.j((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        m2Var4 = m2VarA;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            function3B = s0.f20410a.b();
                        } else {
                            function3B = function3;
                        }
                        z16 = z15;
                        i6 = i42;
                        i7 = i43;
                        z17 = z10;
                        textStyle3 = textStyleA;
                        modifier4 = modifier2;
                        e1Var3 = e1VarC;
                        a0Var3 = solidColor;
                        i44 = i11;
                        keyboardOptions3 = keyboardOptionsA;
                        function7 = function6;
                        mVar4 = mVar3;
                    } else {
                        if (i47 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.o
                                    public final Object invoke(Object obj) {
                                        return s.j((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        m2Var4 = m2VarA;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            function3B = s0.f20410a.b();
                        } else {
                            function3B = function3;
                        }
                        z16 = z15;
                        i6 = i42;
                        i7 = i43;
                        z17 = z10;
                        textStyle3 = textStyleA;
                        modifier4 = modifier2;
                        e1Var3 = e1VarC;
                        a0Var3 = solidColor;
                        i44 = i11;
                        keyboardOptions3 = keyboardOptionsA;
                        function7 = function6;
                        mVar4 = mVar3;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(2026950908, i44, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                    }
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        o1 o1VarD10 = k0.d(new TextFieldValue(str, 0L, (x2) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                        composerD.I(o1VarD10);
                        objO2 = o1VarD10;
                    }
                    o1Var = (o1) objO2;
                    textFieldValueI = TextFieldValue.i(k(o1Var), str, 0L, null, 6, null);
                    zChanged = composerD.changed(textFieldValueI);
                    Function1<? super TextLayoutResult, Unit> function17 = function7;
                    objO3 = composerD.O();
                    Modifier modifier14 = modifier4;
                    if (zChanged) {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                            public final Object invoke() {
                                return s.m(textFieldValueI, o1Var);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                            public final Object invoke() {
                                return s.m(textFieldValueI, o1Var);
                            }
                        };
                        composerD.I(objO3);
                    }
                    p008k1.Function0.i((kotlin.jvm.functions.Function0) objO3, composerD, 0);
                    if ((i44 & 14) == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    objO4 = composerD.O();
                    if (z18) {
                        objO4 = k0.d(str, null, 2, null);
                        composerD.I(objO4);
                    } else {
                        objO4 = k0.d(str, null, 2, null);
                        composerD.I(objO4);
                    }
                    o1Var2 = (o1) objO4;
                    ImeOptions imeOptionsI10 = keyboardOptions3.i(z16);
                    boolean z118 = !z16;
                    if (z16) {
                        i45 = 1;
                    } else {
                        i45 = i7;
                    }
                    if (z16) {
                        i46 = 1;
                    } else {
                        i46 = i6;
                    }
                    KeyboardOptions keyboardOptions13 = keyboardOptions3;
                    zChanged2 = composerD.changed(o1Var2) | ((i44 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                    objO5 = composerD.O();
                    if (zChanged2) {
                        objO5 = new Function1() { // from class: o0.q
                            public final Object invoke(Object obj) {
                                return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: o0.q
                            public final Object invoke(Object obj) {
                                return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    int i417 = i39 << 9;
                    composer2 = composerD;
                    boolean z29 = z9;
                    r1.q(textFieldValueI, (Function1) objO5, modifier14, textStyle3, e1Var3, function17, mVar4, a0Var3, z118, i46, i45, imeOptionsI10, m2Var4, z29, z17, function3B, null, composer2, (i44 & 896) | ((i44 >> 6) & 7168) | (57344 & i417) | (458752 & i417) | (3670016 & i417) | (i417 & 29360128), ((i44 >> 15) & 896) | (i44 & 7168) | (57344 & i44) | (i39 & 458752), 65536);
                    if (d.P()) {
                        d.X();
                    }
                    textStyle2 = textStyle3;
                    mVar2 = mVar4;
                    a0Var2 = a0Var3;
                    z12 = z29;
                    z13 = z17;
                    function4 = function3B;
                    keyboardOptions2 = keyboardOptions13;
                    z14 = z16;
                    modifier3 = modifier14;
                    e1Var2 = e1Var3;
                    function5 = function17;
                    m2Var3 = m2Var4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function4 = function3;
                    m2Var3 = m2Var2;
                    z12 = z9;
                    keyboardOptions2 = keyboardOptionsA;
                    z13 = z10;
                    textStyle2 = textStyleA;
                    modifier3 = modifier2;
                    z14 = z8;
                    e1Var2 = e1Var;
                    function5 = function2;
                    mVar2 = mVar;
                    a0Var2 = a0Var;
                }
                i40 = i6;
                i41 = i7;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: o0.r
                        public final Object invoke(Object obj, Object obj2) {
                            return s.q(str, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i11 |= 24576;
            z10 = z7;
            i16 = i10 & 32;
            if (i16 != 0) {
                i11 |= 196608;
                textStyleA = textStyle;
            } else {
                textStyleA = textStyle;
                if ((i8 & 196608) == 0) {
                    if (composerD.changed(textStyleA)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i11 |= i17;
                }
            }
            i18 = i10 & 64;
            if (i18 != 0) {
                i11 |= 1572864;
                keyboardOptionsA = keyboardOptions;
            } else {
                keyboardOptionsA = keyboardOptions;
                if ((i8 & 1572864) == 0) {
                    if (composerD.changed(keyboardOptionsA)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i11 |= i19;
                }
            }
            i20 = i10 & 128;
            if (i20 != 0) {
                i11 |= 12582912;
                m2Var2 = m2Var;
            } else {
                m2Var2 = m2Var;
                if ((i8 & 12582912) == 0) {
                    if (composerD.changed(m2Var2)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i11 |= i21;
                }
            }
            i22 = i10 & 256;
            if (i22 != 0) {
                i11 |= 100663296;
            } else if ((i8 & 100663296) == 0) {
                if (composerD.w(z8)) {
                    i23 = 67108864;
                } else {
                    i23 = 33554432;
                }
                i11 |= i23;
            }
            if ((i8 & 805306368) != 0) {
                i11 |= ((i10 & 512) == 0 || !composerD.z(i6)) ? 268435456 : 536870912;
            }
            i24 = i10 & 1024;
            if (i24 != 0) {
                i25 = i9 | 6;
            } else if ((i9 & 6) == 0) {
                if (composerD.z(i7)) {
                    i26 = 4;
                } else {
                    i26 = 2;
                }
                i25 = i9 | i26;
            } else {
                i25 = i9;
            }
            i27 = i10 & 2048;
            if (i27 != 0) {
                i25 |= 48;
            } else if ((i9 & 48) != 0) {
                if (composerD.changed(e1Var)) {
                    i28 = 32;
                } else {
                    i28 = 16;
                }
                i25 |= i28;
            }
            i29 = i25;
            i30 = i10 & 4096;
            if (i30 != 0) {
                i31 = i29 | 384;
            } else if ((i9 & 384) == 0) {
                if (composerD.R(function2)) {
                    i32 = 256;
                } else {
                    i32 = 128;
                }
                i31 = i29 | i32;
            } else {
                i31 = i29;
            }
            i33 = i10 & 8192;
            if (i33 != 0) {
                i35 = i31 | 3072;
            } else {
                i34 = i31;
                if ((i9 & 3072) == 0) {
                    i35 = i34 | (composerD.changed(mVar) ? 2048 : 1024);
                } else {
                    i35 = i34;
                }
            }
            i36 = i10 & 16384;
            if (i36 != 0) {
                i37 = i35;
                if ((i9 & 24576) == 0) {
                    i37 |= composerD.changed(a0Var) ? 16384 : 8192;
                }
                i38 = i10 & 32768;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i9 & 196608) == 0) {
                    i37 |= composerD.R(function3) ? 131072 : 65536;
                }
                i39 = i37;
                if ((i11 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (composerD.g(z11, i11 & 1)) {
                    composerD.S();
                    if ((i8 & 1) != 0) {
                        if (i47 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.o
                                    public final Object invoke(Object obj) {
                                        return s.j((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        m2Var4 = m2VarA;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            function3B = s0.f20410a.b();
                        } else {
                            function3B = function3;
                        }
                        z16 = z15;
                        i6 = i42;
                        i7 = i43;
                        z17 = z10;
                        textStyle3 = textStyleA;
                        modifier4 = modifier2;
                        e1Var3 = e1VarC;
                        a0Var3 = solidColor;
                        i44 = i11;
                        keyboardOptions3 = keyboardOptionsA;
                        function7 = function6;
                        mVar4 = mVar3;
                    } else {
                        if (i47 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.o
                                    public final Object invoke(Object obj) {
                                        return s.j((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        m2Var4 = m2VarA;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            function3B = s0.f20410a.b();
                        } else {
                            function3B = function3;
                        }
                        z16 = z15;
                        i6 = i42;
                        i7 = i43;
                        z17 = z10;
                        textStyle3 = textStyleA;
                        modifier4 = modifier2;
                        e1Var3 = e1VarC;
                        a0Var3 = solidColor;
                        i44 = i11;
                        keyboardOptions3 = keyboardOptionsA;
                        function7 = function6;
                        mVar4 = mVar3;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(2026950908, i44, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                    }
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        o1 o1VarD11 = k0.d(new TextFieldValue(str, 0L, (x2) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                        composerD.I(o1VarD11);
                        objO2 = o1VarD11;
                    }
                    o1Var = (o1) objO2;
                    textFieldValueI = TextFieldValue.i(k(o1Var), str, 0L, null, 6, null);
                    zChanged = composerD.changed(textFieldValueI);
                    Function1<? super TextLayoutResult, Unit> function18 = function7;
                    objO3 = composerD.O();
                    Modifier modifier15 = modifier4;
                    if (zChanged) {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                            public final Object invoke() {
                                return s.m(textFieldValueI, o1Var);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                            public final Object invoke() {
                                return s.m(textFieldValueI, o1Var);
                            }
                        };
                        composerD.I(objO3);
                    }
                    p008k1.Function0.i((kotlin.jvm.functions.Function0) objO3, composerD, 0);
                    if ((i44 & 14) == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    objO4 = composerD.O();
                    if (z18) {
                        objO4 = k0.d(str, null, 2, null);
                        composerD.I(objO4);
                    } else {
                        objO4 = k0.d(str, null, 2, null);
                        composerD.I(objO4);
                    }
                    o1Var2 = (o1) objO4;
                    ImeOptions imeOptionsI11 = keyboardOptions3.i(z16);
                    boolean z119 = !z16;
                    if (z16) {
                        i45 = 1;
                    } else {
                        i45 = i7;
                    }
                    if (z16) {
                        i46 = 1;
                    } else {
                        i46 = i6;
                    }
                    KeyboardOptions keyboardOptions14 = keyboardOptions3;
                    zChanged2 = composerD.changed(o1Var2) | ((i44 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                    objO5 = composerD.O();
                    if (zChanged2) {
                        objO5 = new Function1() { // from class: o0.q
                            public final Object invoke(Object obj) {
                                return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: o0.q
                            public final Object invoke(Object obj) {
                                return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    int i418 = i39 << 9;
                    composer2 = composerD;
                    boolean z210 = z9;
                    r1.q(textFieldValueI, (Function1) objO5, modifier15, textStyle3, e1Var3, function18, mVar4, a0Var3, z119, i46, i45, imeOptionsI11, m2Var4, z210, z17, function3B, null, composer2, (i44 & 896) | ((i44 >> 6) & 7168) | (57344 & i418) | (458752 & i418) | (3670016 & i418) | (i418 & 29360128), ((i44 >> 15) & 896) | (i44 & 7168) | (57344 & i44) | (i39 & 458752), 65536);
                    if (d.P()) {
                        d.X();
                    }
                    textStyle2 = textStyle3;
                    mVar2 = mVar4;
                    a0Var2 = a0Var3;
                    z12 = z210;
                    z13 = z17;
                    function4 = function3B;
                    keyboardOptions2 = keyboardOptions14;
                    z14 = z16;
                    modifier3 = modifier15;
                    e1Var2 = e1Var3;
                    function5 = function18;
                    m2Var3 = m2Var4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function4 = function3;
                    m2Var3 = m2Var2;
                    z12 = z9;
                    keyboardOptions2 = keyboardOptionsA;
                    z13 = z10;
                    textStyle2 = textStyleA;
                    modifier3 = modifier2;
                    z14 = z8;
                    e1Var2 = e1Var;
                    function5 = function2;
                    mVar2 = mVar;
                    a0Var2 = a0Var;
                }
                i40 = i6;
                i41 = i7;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: o0.r
                        public final Object invoke(Object obj, Object obj2) {
                            return s.q(str, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i37 = i35 | 24576;
            i38 = i10 & 32768;
            if (i38 != 0) {
                i37 |= 196608;
            } else if ((i9 & 196608) == 0) {
                i37 |= composerD.R(function3) ? 131072 : 65536;
            }
            i39 = i37;
            if ((i11 & 306783379) == 306783378) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (composerD.g(z11, i11 & 1)) {
                composerD.S();
                if ((i8 & 1) != 0) {
                    if (i47 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z9 = true;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    }
                    if (i16 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    }
                    if (i18 != 0) {
                        keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                    }
                    if (i20 != 0) {
                        m2VarA = m2.INSTANCE.a();
                    } else {
                        m2VarA = m2Var2;
                    }
                    if (i22 != 0) {
                        z15 = false;
                    } else {
                        z15 = z8;
                    }
                    if ((i10 & 512) != 0) {
                        if (z15) {
                            i42 = 1;
                        } else {
                            i42 = Integer.MAX_VALUE;
                        }
                        i11 &= -1879048193;
                    } else {
                        i42 = i6;
                    }
                    if (i24 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i7;
                    }
                    if (i27 != 0) {
                        e1VarC = e1.INSTANCE.c();
                    } else {
                        e1VarC = e1Var;
                    }
                    if (i30 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new Function1() { // from class: o0.o
                                public final Object invoke(Object obj) {
                                    return s.j((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function2;
                    }
                    if (i33 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    m2Var4 = m2VarA;
                    if (i36 != 0) {
                        solidColor = new SolidColor(i0.INSTANCE.a(), null);
                    } else {
                        solidColor = a0Var;
                    }
                    if (i38 != 0) {
                        function3B = s0.f20410a.b();
                    } else {
                        function3B = function3;
                    }
                    z16 = z15;
                    i6 = i42;
                    i7 = i43;
                    z17 = z10;
                    textStyle3 = textStyleA;
                    modifier4 = modifier2;
                    e1Var3 = e1VarC;
                    a0Var3 = solidColor;
                    i44 = i11;
                    keyboardOptions3 = keyboardOptionsA;
                    function7 = function6;
                    mVar4 = mVar3;
                } else {
                    if (i47 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z9 = true;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    }
                    if (i16 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    }
                    if (i18 != 0) {
                        keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                    }
                    if (i20 != 0) {
                        m2VarA = m2.INSTANCE.a();
                    } else {
                        m2VarA = m2Var2;
                    }
                    if (i22 != 0) {
                        z15 = false;
                    } else {
                        z15 = z8;
                    }
                    if ((i10 & 512) != 0) {
                        if (z15) {
                            i42 = 1;
                        } else {
                            i42 = Integer.MAX_VALUE;
                        }
                        i11 &= -1879048193;
                    } else {
                        i42 = i6;
                    }
                    if (i24 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i7;
                    }
                    if (i27 != 0) {
                        e1VarC = e1.INSTANCE.c();
                    } else {
                        e1VarC = e1Var;
                    }
                    if (i30 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new Function1() { // from class: o0.o
                                public final Object invoke(Object obj) {
                                    return s.j((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function2;
                    }
                    if (i33 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    m2Var4 = m2VarA;
                    if (i36 != 0) {
                        solidColor = new SolidColor(i0.INSTANCE.a(), null);
                    } else {
                        solidColor = a0Var;
                    }
                    if (i38 != 0) {
                        function3B = s0.f20410a.b();
                    } else {
                        function3B = function3;
                    }
                    z16 = z15;
                    i6 = i42;
                    i7 = i43;
                    z17 = z10;
                    textStyle3 = textStyleA;
                    modifier4 = modifier2;
                    e1Var3 = e1VarC;
                    a0Var3 = solidColor;
                    i44 = i11;
                    keyboardOptions3 = keyboardOptionsA;
                    function7 = function6;
                    mVar4 = mVar3;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(2026950908, i44, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                }
                objO2 = composerD.O();
                companion = Composer.INSTANCE;
                if (objO2 == companion.a()) {
                    o1 o1VarD12 = k0.d(new TextFieldValue(str, 0L, (x2) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                    composerD.I(o1VarD12);
                    objO2 = o1VarD12;
                }
                o1Var = (o1) objO2;
                textFieldValueI = TextFieldValue.i(k(o1Var), str, 0L, null, 6, null);
                zChanged = composerD.changed(textFieldValueI);
                Function1<? super TextLayoutResult, Unit> function19 = function7;
                objO3 = composerD.O();
                Modifier modifier16 = modifier4;
                if (zChanged) {
                    objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                        public final Object invoke() {
                            return s.m(textFieldValueI, o1Var);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                        public final Object invoke() {
                            return s.m(textFieldValueI, o1Var);
                        }
                    };
                    composerD.I(objO3);
                }
                p008k1.Function0.i((kotlin.jvm.functions.Function0) objO3, composerD, 0);
                if ((i44 & 14) == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                objO4 = composerD.O();
                if (z18) {
                    objO4 = k0.d(str, null, 2, null);
                    composerD.I(objO4);
                } else {
                    objO4 = k0.d(str, null, 2, null);
                    composerD.I(objO4);
                }
                o1Var2 = (o1) objO4;
                ImeOptions imeOptionsI12 = keyboardOptions3.i(z16);
                boolean z1110 = !z16;
                if (z16) {
                    i45 = 1;
                } else {
                    i45 = i7;
                }
                if (z16) {
                    i46 = 1;
                } else {
                    i46 = i6;
                }
                KeyboardOptions keyboardOptions15 = keyboardOptions3;
                zChanged2 = composerD.changed(o1Var2) | ((i44 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                objO5 = composerD.O();
                if (zChanged2) {
                    objO5 = new Function1() { // from class: o0.q
                        public final Object invoke(Object obj) {
                            return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                        }
                    };
                    composerD.I(objO5);
                } else {
                    objO5 = new Function1() { // from class: o0.q
                        public final Object invoke(Object obj) {
                            return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                int i419 = i39 << 9;
                composer2 = composerD;
                boolean z211 = z9;
                r1.q(textFieldValueI, (Function1) objO5, modifier16, textStyle3, e1Var3, function19, mVar4, a0Var3, z1110, i46, i45, imeOptionsI12, m2Var4, z211, z17, function3B, null, composer2, (i44 & 896) | ((i44 >> 6) & 7168) | (57344 & i419) | (458752 & i419) | (3670016 & i419) | (i419 & 29360128), ((i44 >> 15) & 896) | (i44 & 7168) | (57344 & i44) | (i39 & 458752), 65536);
                if (d.P()) {
                    d.X();
                }
                textStyle2 = textStyle3;
                mVar2 = mVar4;
                a0Var2 = a0Var3;
                z12 = z211;
                z13 = z17;
                function4 = function3B;
                keyboardOptions2 = keyboardOptions15;
                z14 = z16;
                modifier3 = modifier16;
                e1Var2 = e1Var3;
                function5 = function19;
                m2Var3 = m2Var4;
            } else {
                composer2 = composerD;
                composer2.r();
                function4 = function3;
                m2Var3 = m2Var2;
                z12 = z9;
                keyboardOptions2 = keyboardOptionsA;
                z13 = z10;
                textStyle2 = textStyleA;
                modifier3 = modifier2;
                z14 = z8;
                e1Var2 = e1Var;
                function5 = function2;
                mVar2 = mVar;
                a0Var2 = a0Var;
            }
            i40 = i6;
            i41 = i7;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: o0.r
                    public final Object invoke(Object obj, Object obj2) {
                        return s.q(str, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i11 |= 3072;
        z9 = z6;
        i14 = i10 & 16;
        if (i14 != 0) {
            if ((i8 & 24576) == 0) {
                z10 = z7;
                if (composerD.w(z10)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i11 |= i15;
            }
            i16 = i10 & 32;
            if (i16 != 0) {
                i11 |= 196608;
                textStyleA = textStyle;
            } else {
                textStyleA = textStyle;
                if ((i8 & 196608) == 0) {
                    if (composerD.changed(textStyleA)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i11 |= i17;
                }
            }
            i18 = i10 & 64;
            if (i18 != 0) {
                i11 |= 1572864;
                keyboardOptionsA = keyboardOptions;
            } else {
                keyboardOptionsA = keyboardOptions;
                if ((i8 & 1572864) == 0) {
                    if (composerD.changed(keyboardOptionsA)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i11 |= i19;
                }
            }
            i20 = i10 & 128;
            if (i20 != 0) {
                i11 |= 12582912;
                m2Var2 = m2Var;
            } else {
                m2Var2 = m2Var;
                if ((i8 & 12582912) == 0) {
                    if (composerD.changed(m2Var2)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i11 |= i21;
                }
            }
            i22 = i10 & 256;
            if (i22 != 0) {
                i11 |= 100663296;
            } else if ((i8 & 100663296) == 0) {
                if (composerD.w(z8)) {
                    i23 = 67108864;
                } else {
                    i23 = 33554432;
                }
                i11 |= i23;
            }
            if ((i8 & 805306368) != 0) {
                i11 |= ((i10 & 512) == 0 || !composerD.z(i6)) ? 268435456 : 536870912;
            }
            i24 = i10 & 1024;
            if (i24 != 0) {
                i25 = i9 | 6;
            } else if ((i9 & 6) == 0) {
                if (composerD.z(i7)) {
                    i26 = 4;
                } else {
                    i26 = 2;
                }
                i25 = i9 | i26;
            } else {
                i25 = i9;
            }
            i27 = i10 & 2048;
            if (i27 != 0) {
                i25 |= 48;
            } else if ((i9 & 48) != 0) {
                if (composerD.changed(e1Var)) {
                    i28 = 32;
                } else {
                    i28 = 16;
                }
                i25 |= i28;
            }
            i29 = i25;
            i30 = i10 & 4096;
            if (i30 != 0) {
                i31 = i29 | 384;
            } else if ((i9 & 384) == 0) {
                if (composerD.R(function2)) {
                    i32 = 256;
                } else {
                    i32 = 128;
                }
                i31 = i29 | i32;
            } else {
                i31 = i29;
            }
            i33 = i10 & 8192;
            if (i33 != 0) {
                i35 = i31 | 3072;
            } else {
                i34 = i31;
                if ((i9 & 3072) == 0) {
                    i35 = i34 | (composerD.changed(mVar) ? 2048 : 1024);
                } else {
                    i35 = i34;
                }
            }
            i36 = i10 & 16384;
            if (i36 != 0) {
                i37 = i35;
                if ((i9 & 24576) == 0) {
                    i37 |= composerD.changed(a0Var) ? 16384 : 8192;
                }
                i38 = i10 & 32768;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i9 & 196608) == 0) {
                    i37 |= composerD.R(function3) ? 131072 : 65536;
                }
                i39 = i37;
                if ((i11 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (composerD.g(z11, i11 & 1)) {
                    composerD.S();
                    if ((i8 & 1) != 0) {
                        if (i47 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.o
                                    public final Object invoke(Object obj) {
                                        return s.j((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        m2Var4 = m2VarA;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            function3B = s0.f20410a.b();
                        } else {
                            function3B = function3;
                        }
                        z16 = z15;
                        i6 = i42;
                        i7 = i43;
                        z17 = z10;
                        textStyle3 = textStyleA;
                        modifier4 = modifier2;
                        e1Var3 = e1VarC;
                        a0Var3 = solidColor;
                        i44 = i11;
                        keyboardOptions3 = keyboardOptionsA;
                        function7 = function6;
                        mVar4 = mVar3;
                    } else {
                        if (i47 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.o
                                    public final Object invoke(Object obj) {
                                        return s.j((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        m2Var4 = m2VarA;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            function3B = s0.f20410a.b();
                        } else {
                            function3B = function3;
                        }
                        z16 = z15;
                        i6 = i42;
                        i7 = i43;
                        z17 = z10;
                        textStyle3 = textStyleA;
                        modifier4 = modifier2;
                        e1Var3 = e1VarC;
                        a0Var3 = solidColor;
                        i44 = i11;
                        keyboardOptions3 = keyboardOptionsA;
                        function7 = function6;
                        mVar4 = mVar3;
                    }
                    composerD.J();
                    if (d.P()) {
                        d.Y(2026950908, i44, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                    }
                    objO2 = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO2 == companion.a()) {
                        o1 o1VarD13 = k0.d(new TextFieldValue(str, 0L, (x2) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                        composerD.I(o1VarD13);
                        objO2 = o1VarD13;
                    }
                    o1Var = (o1) objO2;
                    textFieldValueI = TextFieldValue.i(k(o1Var), str, 0L, null, 6, null);
                    zChanged = composerD.changed(textFieldValueI);
                    Function1<? super TextLayoutResult, Unit> function110 = function7;
                    objO3 = composerD.O();
                    Modifier modifier17 = modifier4;
                    if (zChanged) {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                            public final Object invoke() {
                                return s.m(textFieldValueI, o1Var);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                            public final Object invoke() {
                                return s.m(textFieldValueI, o1Var);
                            }
                        };
                        composerD.I(objO3);
                    }
                    p008k1.Function0.i((kotlin.jvm.functions.Function0) objO3, composerD, 0);
                    if ((i44 & 14) == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    objO4 = composerD.O();
                    if (z18) {
                        objO4 = k0.d(str, null, 2, null);
                        composerD.I(objO4);
                    } else {
                        objO4 = k0.d(str, null, 2, null);
                        composerD.I(objO4);
                    }
                    o1Var2 = (o1) objO4;
                    ImeOptions imeOptionsI13 = keyboardOptions3.i(z16);
                    boolean z1111 = !z16;
                    if (z16) {
                        i45 = 1;
                    } else {
                        i45 = i7;
                    }
                    if (z16) {
                        i46 = 1;
                    } else {
                        i46 = i6;
                    }
                    KeyboardOptions keyboardOptions16 = keyboardOptions3;
                    zChanged2 = composerD.changed(o1Var2) | ((i44 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                    objO5 = composerD.O();
                    if (zChanged2) {
                        objO5 = new Function1() { // from class: o0.q
                            public final Object invoke(Object obj) {
                                return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: o0.q
                            public final Object invoke(Object obj) {
                                return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    int i4110 = i39 << 9;
                    composer2 = composerD;
                    boolean z212 = z9;
                    r1.q(textFieldValueI, (Function1) objO5, modifier17, textStyle3, e1Var3, function110, mVar4, a0Var3, z1111, i46, i45, imeOptionsI13, m2Var4, z212, z17, function3B, null, composer2, (i44 & 896) | ((i44 >> 6) & 7168) | (57344 & i4110) | (458752 & i4110) | (3670016 & i4110) | (i4110 & 29360128), ((i44 >> 15) & 896) | (i44 & 7168) | (57344 & i44) | (i39 & 458752), 65536);
                    if (d.P()) {
                        d.X();
                    }
                    textStyle2 = textStyle3;
                    mVar2 = mVar4;
                    a0Var2 = a0Var3;
                    z12 = z212;
                    z13 = z17;
                    function4 = function3B;
                    keyboardOptions2 = keyboardOptions16;
                    z14 = z16;
                    modifier3 = modifier17;
                    e1Var2 = e1Var3;
                    function5 = function110;
                    m2Var3 = m2Var4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function4 = function3;
                    m2Var3 = m2Var2;
                    z12 = z9;
                    keyboardOptions2 = keyboardOptionsA;
                    z13 = z10;
                    textStyle2 = textStyleA;
                    modifier3 = modifier2;
                    z14 = z8;
                    e1Var2 = e1Var;
                    function5 = function2;
                    mVar2 = mVar;
                    a0Var2 = a0Var;
                }
                i40 = i6;
                i41 = i7;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: o0.r
                        public final Object invoke(Object obj, Object obj2) {
                            return s.q(str, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i37 = i35 | 24576;
            i38 = i10 & 32768;
            if (i38 != 0) {
                i37 |= 196608;
            } else if ((i9 & 196608) == 0) {
                i37 |= composerD.R(function3) ? 131072 : 65536;
            }
            i39 = i37;
            if ((i11 & 306783379) == 306783378) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (composerD.g(z11, i11 & 1)) {
                composerD.S();
                if ((i8 & 1) != 0) {
                    if (i47 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z9 = true;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    }
                    if (i16 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    }
                    if (i18 != 0) {
                        keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                    }
                    if (i20 != 0) {
                        m2VarA = m2.INSTANCE.a();
                    } else {
                        m2VarA = m2Var2;
                    }
                    if (i22 != 0) {
                        z15 = false;
                    } else {
                        z15 = z8;
                    }
                    if ((i10 & 512) != 0) {
                        if (z15) {
                            i42 = 1;
                        } else {
                            i42 = Integer.MAX_VALUE;
                        }
                        i11 &= -1879048193;
                    } else {
                        i42 = i6;
                    }
                    if (i24 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i7;
                    }
                    if (i27 != 0) {
                        e1VarC = e1.INSTANCE.c();
                    } else {
                        e1VarC = e1Var;
                    }
                    if (i30 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new Function1() { // from class: o0.o
                                public final Object invoke(Object obj) {
                                    return s.j((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function2;
                    }
                    if (i33 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    m2Var4 = m2VarA;
                    if (i36 != 0) {
                        solidColor = new SolidColor(i0.INSTANCE.a(), null);
                    } else {
                        solidColor = a0Var;
                    }
                    if (i38 != 0) {
                        function3B = s0.f20410a.b();
                    } else {
                        function3B = function3;
                    }
                    z16 = z15;
                    i6 = i42;
                    i7 = i43;
                    z17 = z10;
                    textStyle3 = textStyleA;
                    modifier4 = modifier2;
                    e1Var3 = e1VarC;
                    a0Var3 = solidColor;
                    i44 = i11;
                    keyboardOptions3 = keyboardOptionsA;
                    function7 = function6;
                    mVar4 = mVar3;
                } else {
                    if (i47 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z9 = true;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    }
                    if (i16 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    }
                    if (i18 != 0) {
                        keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                    }
                    if (i20 != 0) {
                        m2VarA = m2.INSTANCE.a();
                    } else {
                        m2VarA = m2Var2;
                    }
                    if (i22 != 0) {
                        z15 = false;
                    } else {
                        z15 = z8;
                    }
                    if ((i10 & 512) != 0) {
                        if (z15) {
                            i42 = 1;
                        } else {
                            i42 = Integer.MAX_VALUE;
                        }
                        i11 &= -1879048193;
                    } else {
                        i42 = i6;
                    }
                    if (i24 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i7;
                    }
                    if (i27 != 0) {
                        e1VarC = e1.INSTANCE.c();
                    } else {
                        e1VarC = e1Var;
                    }
                    if (i30 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new Function1() { // from class: o0.o
                                public final Object invoke(Object obj) {
                                    return s.j((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function2;
                    }
                    if (i33 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    m2Var4 = m2VarA;
                    if (i36 != 0) {
                        solidColor = new SolidColor(i0.INSTANCE.a(), null);
                    } else {
                        solidColor = a0Var;
                    }
                    if (i38 != 0) {
                        function3B = s0.f20410a.b();
                    } else {
                        function3B = function3;
                    }
                    z16 = z15;
                    i6 = i42;
                    i7 = i43;
                    z17 = z10;
                    textStyle3 = textStyleA;
                    modifier4 = modifier2;
                    e1Var3 = e1VarC;
                    a0Var3 = solidColor;
                    i44 = i11;
                    keyboardOptions3 = keyboardOptionsA;
                    function7 = function6;
                    mVar4 = mVar3;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(2026950908, i44, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                }
                objO2 = composerD.O();
                companion = Composer.INSTANCE;
                if (objO2 == companion.a()) {
                    o1 o1VarD14 = k0.d(new TextFieldValue(str, 0L, (x2) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                    composerD.I(o1VarD14);
                    objO2 = o1VarD14;
                }
                o1Var = (o1) objO2;
                textFieldValueI = TextFieldValue.i(k(o1Var), str, 0L, null, 6, null);
                zChanged = composerD.changed(textFieldValueI);
                Function1<? super TextLayoutResult, Unit> function111 = function7;
                objO3 = composerD.O();
                Modifier modifier18 = modifier4;
                if (zChanged) {
                    objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                        public final Object invoke() {
                            return s.m(textFieldValueI, o1Var);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                        public final Object invoke() {
                            return s.m(textFieldValueI, o1Var);
                        }
                    };
                    composerD.I(objO3);
                }
                p008k1.Function0.i((kotlin.jvm.functions.Function0) objO3, composerD, 0);
                if ((i44 & 14) == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                objO4 = composerD.O();
                if (z18) {
                    objO4 = k0.d(str, null, 2, null);
                    composerD.I(objO4);
                } else {
                    objO4 = k0.d(str, null, 2, null);
                    composerD.I(objO4);
                }
                o1Var2 = (o1) objO4;
                ImeOptions imeOptionsI14 = keyboardOptions3.i(z16);
                boolean z1112 = !z16;
                if (z16) {
                    i45 = 1;
                } else {
                    i45 = i7;
                }
                if (z16) {
                    i46 = 1;
                } else {
                    i46 = i6;
                }
                KeyboardOptions keyboardOptions17 = keyboardOptions3;
                zChanged2 = composerD.changed(o1Var2) | ((i44 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                objO5 = composerD.O();
                if (zChanged2) {
                    objO5 = new Function1() { // from class: o0.q
                        public final Object invoke(Object obj) {
                            return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                        }
                    };
                    composerD.I(objO5);
                } else {
                    objO5 = new Function1() { // from class: o0.q
                        public final Object invoke(Object obj) {
                            return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                int i4111 = i39 << 9;
                composer2 = composerD;
                boolean z213 = z9;
                r1.q(textFieldValueI, (Function1) objO5, modifier18, textStyle3, e1Var3, function111, mVar4, a0Var3, z1112, i46, i45, imeOptionsI14, m2Var4, z213, z17, function3B, null, composer2, (i44 & 896) | ((i44 >> 6) & 7168) | (57344 & i4111) | (458752 & i4111) | (3670016 & i4111) | (i4111 & 29360128), ((i44 >> 15) & 896) | (i44 & 7168) | (57344 & i44) | (i39 & 458752), 65536);
                if (d.P()) {
                    d.X();
                }
                textStyle2 = textStyle3;
                mVar2 = mVar4;
                a0Var2 = a0Var3;
                z12 = z213;
                z13 = z17;
                function4 = function3B;
                keyboardOptions2 = keyboardOptions17;
                z14 = z16;
                modifier3 = modifier18;
                e1Var2 = e1Var3;
                function5 = function111;
                m2Var3 = m2Var4;
            } else {
                composer2 = composerD;
                composer2.r();
                function4 = function3;
                m2Var3 = m2Var2;
                z12 = z9;
                keyboardOptions2 = keyboardOptionsA;
                z13 = z10;
                textStyle2 = textStyleA;
                modifier3 = modifier2;
                z14 = z8;
                e1Var2 = e1Var;
                function5 = function2;
                mVar2 = mVar;
                a0Var2 = a0Var;
            }
            i40 = i6;
            i41 = i7;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: o0.r
                    public final Object invoke(Object obj, Object obj2) {
                        return s.q(str, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i11 |= 24576;
        z10 = z7;
        i16 = i10 & 32;
        if (i16 != 0) {
            i11 |= 196608;
            textStyleA = textStyle;
        } else {
            textStyleA = textStyle;
            if ((i8 & 196608) == 0) {
                if (composerD.changed(textStyleA)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i11 |= i17;
            }
        }
        i18 = i10 & 64;
        if (i18 != 0) {
            i11 |= 1572864;
            keyboardOptionsA = keyboardOptions;
        } else {
            keyboardOptionsA = keyboardOptions;
            if ((i8 & 1572864) == 0) {
                if (composerD.changed(keyboardOptionsA)) {
                    i19 = 1048576;
                } else {
                    i19 = 524288;
                }
                i11 |= i19;
            }
        }
        i20 = i10 & 128;
        if (i20 != 0) {
            i11 |= 12582912;
            m2Var2 = m2Var;
        } else {
            m2Var2 = m2Var;
            if ((i8 & 12582912) == 0) {
                if (composerD.changed(m2Var2)) {
                    i21 = 8388608;
                } else {
                    i21 = 4194304;
                }
                i11 |= i21;
            }
        }
        i22 = i10 & 256;
        if (i22 != 0) {
            i11 |= 100663296;
        } else if ((i8 & 100663296) == 0) {
            if (composerD.w(z8)) {
                i23 = 67108864;
            } else {
                i23 = 33554432;
            }
            i11 |= i23;
        }
        if ((i8 & 805306368) != 0) {
            i11 |= ((i10 & 512) == 0 || !composerD.z(i6)) ? 268435456 : 536870912;
        }
        i24 = i10 & 1024;
        if (i24 != 0) {
            i25 = i9 | 6;
        } else if ((i9 & 6) == 0) {
            if (composerD.z(i7)) {
                i26 = 4;
            } else {
                i26 = 2;
            }
            i25 = i9 | i26;
        } else {
            i25 = i9;
        }
        i27 = i10 & 2048;
        if (i27 != 0) {
            i25 |= 48;
        } else if ((i9 & 48) != 0) {
            if (composerD.changed(e1Var)) {
                i28 = 32;
            } else {
                i28 = 16;
            }
            i25 |= i28;
        }
        i29 = i25;
        i30 = i10 & 4096;
        if (i30 != 0) {
            i31 = i29 | 384;
        } else if ((i9 & 384) == 0) {
            if (composerD.R(function2)) {
                i32 = 256;
            } else {
                i32 = 128;
            }
            i31 = i29 | i32;
        } else {
            i31 = i29;
        }
        i33 = i10 & 8192;
        if (i33 != 0) {
            i35 = i31 | 3072;
        } else {
            i34 = i31;
            if ((i9 & 3072) == 0) {
                i35 = i34 | (composerD.changed(mVar) ? 2048 : 1024);
            } else {
                i35 = i34;
            }
        }
        i36 = i10 & 16384;
        if (i36 != 0) {
            i37 = i35;
            if ((i9 & 24576) == 0) {
                i37 |= composerD.changed(a0Var) ? 16384 : 8192;
            }
            i38 = i10 & 32768;
            if (i38 != 0) {
                i37 |= 196608;
            } else if ((i9 & 196608) == 0) {
                i37 |= composerD.R(function3) ? 131072 : 65536;
            }
            i39 = i37;
            if ((i11 & 306783379) == 306783378) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (composerD.g(z11, i11 & 1)) {
                composerD.S();
                if ((i8 & 1) != 0) {
                    if (i47 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z9 = true;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    }
                    if (i16 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    }
                    if (i18 != 0) {
                        keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                    }
                    if (i20 != 0) {
                        m2VarA = m2.INSTANCE.a();
                    } else {
                        m2VarA = m2Var2;
                    }
                    if (i22 != 0) {
                        z15 = false;
                    } else {
                        z15 = z8;
                    }
                    if ((i10 & 512) != 0) {
                        if (z15) {
                            i42 = 1;
                        } else {
                            i42 = Integer.MAX_VALUE;
                        }
                        i11 &= -1879048193;
                    } else {
                        i42 = i6;
                    }
                    if (i24 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i7;
                    }
                    if (i27 != 0) {
                        e1VarC = e1.INSTANCE.c();
                    } else {
                        e1VarC = e1Var;
                    }
                    if (i30 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new Function1() { // from class: o0.o
                                public final Object invoke(Object obj) {
                                    return s.j((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function2;
                    }
                    if (i33 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    m2Var4 = m2VarA;
                    if (i36 != 0) {
                        solidColor = new SolidColor(i0.INSTANCE.a(), null);
                    } else {
                        solidColor = a0Var;
                    }
                    if (i38 != 0) {
                        function3B = s0.f20410a.b();
                    } else {
                        function3B = function3;
                    }
                    z16 = z15;
                    i6 = i42;
                    i7 = i43;
                    z17 = z10;
                    textStyle3 = textStyleA;
                    modifier4 = modifier2;
                    e1Var3 = e1VarC;
                    a0Var3 = solidColor;
                    i44 = i11;
                    keyboardOptions3 = keyboardOptionsA;
                    function7 = function6;
                    mVar4 = mVar3;
                } else {
                    if (i47 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z9 = true;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    }
                    if (i16 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    }
                    if (i18 != 0) {
                        keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                    }
                    if (i20 != 0) {
                        m2VarA = m2.INSTANCE.a();
                    } else {
                        m2VarA = m2Var2;
                    }
                    if (i22 != 0) {
                        z15 = false;
                    } else {
                        z15 = z8;
                    }
                    if ((i10 & 512) != 0) {
                        if (z15) {
                            i42 = 1;
                        } else {
                            i42 = Integer.MAX_VALUE;
                        }
                        i11 &= -1879048193;
                    } else {
                        i42 = i6;
                    }
                    if (i24 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i7;
                    }
                    if (i27 != 0) {
                        e1VarC = e1.INSTANCE.c();
                    } else {
                        e1VarC = e1Var;
                    }
                    if (i30 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new Function1() { // from class: o0.o
                                public final Object invoke(Object obj) {
                                    return s.j((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function2;
                    }
                    if (i33 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    m2Var4 = m2VarA;
                    if (i36 != 0) {
                        solidColor = new SolidColor(i0.INSTANCE.a(), null);
                    } else {
                        solidColor = a0Var;
                    }
                    if (i38 != 0) {
                        function3B = s0.f20410a.b();
                    } else {
                        function3B = function3;
                    }
                    z16 = z15;
                    i6 = i42;
                    i7 = i43;
                    z17 = z10;
                    textStyle3 = textStyleA;
                    modifier4 = modifier2;
                    e1Var3 = e1VarC;
                    a0Var3 = solidColor;
                    i44 = i11;
                    keyboardOptions3 = keyboardOptionsA;
                    function7 = function6;
                    mVar4 = mVar3;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(2026950908, i44, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
                }
                objO2 = composerD.O();
                companion = Composer.INSTANCE;
                if (objO2 == companion.a()) {
                    o1 o1VarD15 = k0.d(new TextFieldValue(str, 0L, (x2) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                    composerD.I(o1VarD15);
                    objO2 = o1VarD15;
                }
                o1Var = (o1) objO2;
                textFieldValueI = TextFieldValue.i(k(o1Var), str, 0L, null, 6, null);
                zChanged = composerD.changed(textFieldValueI);
                Function1<? super TextLayoutResult, Unit> function112 = function7;
                objO3 = composerD.O();
                Modifier modifier19 = modifier4;
                if (zChanged) {
                    objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                        public final Object invoke() {
                            return s.m(textFieldValueI, o1Var);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                        public final Object invoke() {
                            return s.m(textFieldValueI, o1Var);
                        }
                    };
                    composerD.I(objO3);
                }
                p008k1.Function0.i((kotlin.jvm.functions.Function0) objO3, composerD, 0);
                if ((i44 & 14) == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                objO4 = composerD.O();
                if (z18) {
                    objO4 = k0.d(str, null, 2, null);
                    composerD.I(objO4);
                } else {
                    objO4 = k0.d(str, null, 2, null);
                    composerD.I(objO4);
                }
                o1Var2 = (o1) objO4;
                ImeOptions imeOptionsI15 = keyboardOptions3.i(z16);
                boolean z1113 = !z16;
                if (z16) {
                    i45 = 1;
                } else {
                    i45 = i7;
                }
                if (z16) {
                    i46 = 1;
                } else {
                    i46 = i6;
                }
                KeyboardOptions keyboardOptions18 = keyboardOptions3;
                zChanged2 = composerD.changed(o1Var2) | ((i44 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                objO5 = composerD.O();
                if (zChanged2) {
                    objO5 = new Function1() { // from class: o0.q
                        public final Object invoke(Object obj) {
                            return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                        }
                    };
                    composerD.I(objO5);
                } else {
                    objO5 = new Function1() { // from class: o0.q
                        public final Object invoke(Object obj) {
                            return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                int i4112 = i39 << 9;
                composer2 = composerD;
                boolean z214 = z9;
                r1.q(textFieldValueI, (Function1) objO5, modifier19, textStyle3, e1Var3, function112, mVar4, a0Var3, z1113, i46, i45, imeOptionsI15, m2Var4, z214, z17, function3B, null, composer2, (i44 & 896) | ((i44 >> 6) & 7168) | (57344 & i4112) | (458752 & i4112) | (3670016 & i4112) | (i4112 & 29360128), ((i44 >> 15) & 896) | (i44 & 7168) | (57344 & i44) | (i39 & 458752), 65536);
                if (d.P()) {
                    d.X();
                }
                textStyle2 = textStyle3;
                mVar2 = mVar4;
                a0Var2 = a0Var3;
                z12 = z214;
                z13 = z17;
                function4 = function3B;
                keyboardOptions2 = keyboardOptions18;
                z14 = z16;
                modifier3 = modifier19;
                e1Var2 = e1Var3;
                function5 = function112;
                m2Var3 = m2Var4;
            } else {
                composer2 = composerD;
                composer2.r();
                function4 = function3;
                m2Var3 = m2Var2;
                z12 = z9;
                keyboardOptions2 = keyboardOptionsA;
                z13 = z10;
                textStyle2 = textStyleA;
                modifier3 = modifier2;
                z14 = z8;
                e1Var2 = e1Var;
                function5 = function2;
                mVar2 = mVar;
                a0Var2 = a0Var;
            }
            i40 = i6;
            i41 = i7;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: o0.r
                    public final Object invoke(Object obj, Object obj2) {
                        return s.q(str, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i37 = i35 | 24576;
        i38 = i10 & 32768;
        if (i38 != 0) {
            i37 |= 196608;
        } else if ((i9 & 196608) == 0) {
            i37 |= composerD.R(function3) ? 131072 : 65536;
        }
        i39 = i37;
        if ((i11 & 306783379) == 306783378) {
            z11 = true;
        } else {
            z11 = true;
        }
        if (composerD.g(z11, i11 & 1)) {
            composerD.S();
            if ((i8 & 1) != 0) {
                if (i47 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i12 != 0) {
                    z9 = true;
                }
                if (i14 != 0) {
                    z10 = false;
                }
                if (i16 != 0) {
                    textStyleA = TextStyle.INSTANCE.a();
                }
                if (i18 != 0) {
                    keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                }
                if (i20 != 0) {
                    m2VarA = m2.INSTANCE.a();
                } else {
                    m2VarA = m2Var2;
                }
                if (i22 != 0) {
                    z15 = false;
                } else {
                    z15 = z8;
                }
                if ((i10 & 512) != 0) {
                    if (z15) {
                        i42 = 1;
                    } else {
                        i42 = Integer.MAX_VALUE;
                    }
                    i11 &= -1879048193;
                } else {
                    i42 = i6;
                }
                if (i24 != 0) {
                    i43 = 1;
                } else {
                    i43 = i7;
                }
                if (i27 != 0) {
                    e1VarC = e1.INSTANCE.c();
                } else {
                    e1VarC = e1Var;
                }
                if (i30 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = new Function1() { // from class: o0.o
                            public final Object invoke(Object obj) {
                                return s.j((TextLayoutResult) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function6 = (Function1) objO;
                } else {
                    function6 = function2;
                }
                if (i33 != 0) {
                    mVar3 = null;
                } else {
                    mVar3 = mVar;
                }
                m2Var4 = m2VarA;
                if (i36 != 0) {
                    solidColor = new SolidColor(i0.INSTANCE.a(), null);
                } else {
                    solidColor = a0Var;
                }
                if (i38 != 0) {
                    function3B = s0.f20410a.b();
                } else {
                    function3B = function3;
                }
                z16 = z15;
                i6 = i42;
                i7 = i43;
                z17 = z10;
                textStyle3 = textStyleA;
                modifier4 = modifier2;
                e1Var3 = e1VarC;
                a0Var3 = solidColor;
                i44 = i11;
                keyboardOptions3 = keyboardOptionsA;
                function7 = function6;
                mVar4 = mVar3;
            } else {
                if (i47 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i12 != 0) {
                    z9 = true;
                }
                if (i14 != 0) {
                    z10 = false;
                }
                if (i16 != 0) {
                    textStyleA = TextStyle.INSTANCE.a();
                }
                if (i18 != 0) {
                    keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                }
                if (i20 != 0) {
                    m2VarA = m2.INSTANCE.a();
                } else {
                    m2VarA = m2Var2;
                }
                if (i22 != 0) {
                    z15 = false;
                } else {
                    z15 = z8;
                }
                if ((i10 & 512) != 0) {
                    if (z15) {
                        i42 = 1;
                    } else {
                        i42 = Integer.MAX_VALUE;
                    }
                    i11 &= -1879048193;
                } else {
                    i42 = i6;
                }
                if (i24 != 0) {
                    i43 = 1;
                } else {
                    i43 = i7;
                }
                if (i27 != 0) {
                    e1VarC = e1.INSTANCE.c();
                } else {
                    e1VarC = e1Var;
                }
                if (i30 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = new Function1() { // from class: o0.o
                            public final Object invoke(Object obj) {
                                return s.j((TextLayoutResult) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function6 = (Function1) objO;
                } else {
                    function6 = function2;
                }
                if (i33 != 0) {
                    mVar3 = null;
                } else {
                    mVar3 = mVar;
                }
                m2Var4 = m2VarA;
                if (i36 != 0) {
                    solidColor = new SolidColor(i0.INSTANCE.a(), null);
                } else {
                    solidColor = a0Var;
                }
                if (i38 != 0) {
                    function3B = s0.f20410a.b();
                } else {
                    function3B = function3;
                }
                z16 = z15;
                i6 = i42;
                i7 = i43;
                z17 = z10;
                textStyle3 = textStyleA;
                modifier4 = modifier2;
                e1Var3 = e1VarC;
                a0Var3 = solidColor;
                i44 = i11;
                keyboardOptions3 = keyboardOptionsA;
                function7 = function6;
                mVar4 = mVar3;
            }
            composerD.J();
            if (d.P()) {
                d.Y(2026950908, i44, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:737)");
            }
            objO2 = composerD.O();
            companion = Composer.INSTANCE;
            if (objO2 == companion.a()) {
                o1 o1VarD16 = k0.d(new TextFieldValue(str, 0L, (x2) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                composerD.I(o1VarD16);
                objO2 = o1VarD16;
            }
            o1Var = (o1) objO2;
            textFieldValueI = TextFieldValue.i(k(o1Var), str, 0L, null, 6, null);
            zChanged = composerD.changed(textFieldValueI);
            Function1<? super TextLayoutResult, Unit> function113 = function7;
            objO3 = composerD.O();
            Modifier modifier110 = modifier4;
            if (zChanged) {
                objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                    public final Object invoke() {
                        return s.m(textFieldValueI, o1Var);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new kotlin.jvm.functions.Function0() { // from class: o0.p
                    public final Object invoke() {
                        return s.m(textFieldValueI, o1Var);
                    }
                };
                composerD.I(objO3);
            }
            p008k1.Function0.i((kotlin.jvm.functions.Function0) objO3, composerD, 0);
            if ((i44 & 14) == 4) {
                z18 = true;
            } else {
                z18 = false;
            }
            objO4 = composerD.O();
            if (z18) {
                objO4 = k0.d(str, null, 2, null);
                composerD.I(objO4);
            } else {
                objO4 = k0.d(str, null, 2, null);
                composerD.I(objO4);
            }
            o1Var2 = (o1) objO4;
            ImeOptions imeOptionsI16 = keyboardOptions3.i(z16);
            boolean z1114 = !z16;
            if (z16) {
                i45 = 1;
            } else {
                i45 = i7;
            }
            if (z16) {
                i46 = 1;
            } else {
                i46 = i6;
            }
            KeyboardOptions keyboardOptions19 = keyboardOptions3;
            zChanged2 = composerD.changed(o1Var2) | ((i44 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
            objO5 = composerD.O();
            if (zChanged2) {
                objO5 = new Function1() { // from class: o0.q
                    public final Object invoke(Object obj) {
                        return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                    }
                };
                composerD.I(objO5);
            } else {
                objO5 = new Function1() { // from class: o0.q
                    public final Object invoke(Object obj) {
                        return s.p(function1, o1Var, o1Var2, (TextFieldValue) obj);
                    }
                };
                composerD.I(objO5);
            }
            int i4113 = i39 << 9;
            composer2 = composerD;
            boolean z215 = z9;
            r1.q(textFieldValueI, (Function1) objO5, modifier110, textStyle3, e1Var3, function113, mVar4, a0Var3, z1114, i46, i45, imeOptionsI16, m2Var4, z215, z17, function3B, null, composer2, (i44 & 896) | ((i44 >> 6) & 7168) | (57344 & i4113) | (458752 & i4113) | (3670016 & i4113) | (i4113 & 29360128), ((i44 >> 15) & 896) | (i44 & 7168) | (57344 & i44) | (i39 & 458752), 65536);
            if (d.P()) {
                d.X();
            }
            textStyle2 = textStyle3;
            mVar2 = mVar4;
            a0Var2 = a0Var3;
            z12 = z215;
            z13 = z17;
            function4 = function3B;
            keyboardOptions2 = keyboardOptions19;
            z14 = z16;
            modifier3 = modifier110;
            e1Var2 = e1Var3;
            function5 = function113;
            m2Var3 = m2Var4;
        } else {
            composer2 = composerD;
            composer2.r();
            function4 = function3;
            m2Var3 = m2Var2;
            z12 = z9;
            keyboardOptions2 = keyboardOptionsA;
            z13 = z10;
            textStyle2 = textStyleA;
            modifier3 = modifier2;
            z14 = z8;
            e1Var2 = e1Var;
            function5 = function2;
            mVar2 = mVar;
            a0Var2 = a0Var;
        }
        i40 = i6;
        i41 = i7;
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: o0.r
                public final Object invoke(Object obj, Object obj2) {
                    return s.q(str, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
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
    /* JADX WARN: Code duplicated, block: B:189:0x0262 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:190:0x0264  */
    /* JADX WARN: Code duplicated, block: B:192:0x0269  */
    /* JADX WARN: Code duplicated, block: B:194:0x026d  */
    /* JADX WARN: Code duplicated, block: B:196:0x0271  */
    /* JADX WARN: Code duplicated, block: B:198:0x027a  */
    /* JADX WARN: Code duplicated, block: B:200:0x0283  */
    /* JADX WARN: Code duplicated, block: B:201:0x028a  */
    /* JADX WARN: Code duplicated, block: B:203:0x028d  */
    /* JADX WARN: Code duplicated, block: B:204:0x0290  */
    /* JADX WARN: Code duplicated, block: B:207:0x0296 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:208:0x0298  */
    /* JADX WARN: Code duplicated, block: B:209:0x029b  */
    /* JADX WARN: Code duplicated, block: B:211:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:213:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:214:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:216:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:217:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:220:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:222:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:224:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:226:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:227:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:230:0x02de  */
    /* JADX WARN: Code duplicated, block: B:231:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:233:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:235:0x0319  */
    /* JADX WARN: Code duplicated, block: B:238:0x0339  */
    /* JADX WARN: Code duplicated, block: B:240:0x0348  */
    /* JADX WARN: Code duplicated, block: B:243:0x0354  */
    /* JADX WARN: Code duplicated, block: B:244:0x0357  */
    /* JADX WARN: Code duplicated, block: B:247:0x035d  */
    /* JADX WARN: Code duplicated, block: B:248:0x0360  */
    /* JADX WARN: Code duplicated, block: B:251:0x036b  */
    /* JADX WARN: Code duplicated, block: B:252:0x036e  */
    /* JADX WARN: Code duplicated, block: B:255:0x0378  */
    /* JADX WARN: Code duplicated, block: B:258:0x0382  */
    /* JADX WARN: Code duplicated, block: B:260:0x038a  */
    /* JADX WARN: Code duplicated, block: B:263:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:265:0x0404  */
    /* JADX WARN: Code duplicated, block: B:268:0x0425  */
    /* JADX WARN: Code duplicated, block: B:270:? A[RETURN, SYNTHETIC] */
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
    public static final void i(final TextFieldValue textFieldValue, final Function1<? super TextFieldValue, Unit> function1, Modifier modifier, boolean z6, boolean z7, TextStyle textStyle, KeyboardOptions keyboardOptions, m2 m2Var, boolean z8, int i6, int i7, e1 e1Var, Function1<? super TextLayoutResult, Unit> function2, m mVar, a0 a0Var, Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i8, final int i9, final int i10) {
        int i11;
        Modifier modifier2;
        int i12;
        boolean z9;
        int i13;
        int i14;
        boolean z10;
        int i15;
        int i16;
        TextStyle textStyleA;
        int i17;
        int i18;
        KeyboardOptions keyboardOptionsA;
        int i19;
        int i20;
        m2 m2Var2;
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
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        boolean z11;
        Composer composer2;
        final int i40;
        final e1 e1Var2;
        final Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function4;
        final boolean z12;
        final m2 m2Var3;
        final boolean z13;
        final TextStyle textStyle2;
        final KeyboardOptions keyboardOptions2;
        final Modifier modifier3;
        final boolean z14;
        final int i41;
        final Function1<? super TextLayoutResult, Unit> function5;
        final m mVar2;
        final a0 a0Var2;
        d3 d3VarF;
        m2 m2VarA;
        boolean z15;
        int i42;
        int i43;
        e1 e1VarC;
        m2 m2Var4;
        Function1<? super TextLayoutResult, Unit> function6;
        m mVar3;
        a0 solidColor;
        boolean z16;
        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function3A;
        boolean z17;
        Function1<? super TextLayoutResult, Unit> function7;
        Object objO;
        int i44;
        int i45;
        boolean z18;
        boolean z19;
        Object objO2;
        Composer composerD = composer.D(-971111025);
        if ((i10 & 1) != 0) {
            i11 = i8 | 6;
        } else if ((i8 & 6) == 0) {
            i11 = (composerD.changed(textFieldValue) ? 4 : 2) | i8;
        } else {
            i11 = i8;
        }
        if ((i10 & 2) != 0) {
            i11 |= 48;
        } else if ((i8 & 48) == 0) {
            i11 |= composerD.R(function1) ? 32 : 16;
        }
        int i46 = i10 & 4;
        if (i46 == 0) {
            if ((i8 & 384) == 0) {
                modifier2 = modifier;
                i11 |= composerD.changed(modifier2) ? 256 : 128;
            }
            i12 = i10 & 8;
            if (i12 != 0) {
                if ((i8 & 3072) == 0) {
                    z9 = z6;
                    if (composerD.w(z9)) {
                        i13 = 2048;
                    } else {
                        i13 = 1024;
                    }
                    i11 |= i13;
                }
                i14 = i10 & 16;
                if (i14 != 0) {
                    if ((i8 & 24576) == 0) {
                        z10 = z7;
                        if (composerD.w(z10)) {
                            i15 = 16384;
                        } else {
                            i15 = 8192;
                        }
                        i11 |= i15;
                    }
                    i16 = i10 & 32;
                    if (i16 != 0) {
                        i11 |= 196608;
                        textStyleA = textStyle;
                    } else {
                        textStyleA = textStyle;
                        if ((i8 & 196608) == 0) {
                            if (composerD.changed(textStyleA)) {
                                i17 = 131072;
                            } else {
                                i17 = 65536;
                            }
                            i11 |= i17;
                        }
                    }
                    i18 = i10 & 64;
                    if (i18 != 0) {
                        i11 |= 1572864;
                        keyboardOptionsA = keyboardOptions;
                    } else {
                        keyboardOptionsA = keyboardOptions;
                        if ((i8 & 1572864) == 0) {
                            if (composerD.changed(keyboardOptionsA)) {
                                i19 = 1048576;
                            } else {
                                i19 = 524288;
                            }
                            i11 |= i19;
                        }
                    }
                    i20 = i10 & 128;
                    if (i20 != 0) {
                        i11 |= 12582912;
                        m2Var2 = m2Var;
                    } else {
                        m2Var2 = m2Var;
                        if ((i8 & 12582912) == 0) {
                            if (composerD.changed(m2Var2)) {
                                i21 = 8388608;
                            } else {
                                i21 = 4194304;
                            }
                            i11 |= i21;
                        }
                    }
                    i22 = i10 & 256;
                    if (i22 != 0) {
                        i11 |= 100663296;
                    } else if ((i8 & 100663296) == 0) {
                        if (composerD.w(z8)) {
                            i23 = 67108864;
                        } else {
                            i23 = 33554432;
                        }
                        i11 |= i23;
                    }
                    if ((i8 & 805306368) != 0) {
                        i11 |= ((i10 & 512) == 0 || !composerD.z(i6)) ? 268435456 : 536870912;
                    }
                    i24 = i10 & 1024;
                    if (i24 != 0) {
                        i25 = i9 | 6;
                    } else if ((i9 & 6) == 0) {
                        if (composerD.z(i7)) {
                            i26 = 4;
                        } else {
                            i26 = 2;
                        }
                        i25 = i9 | i26;
                    } else {
                        i25 = i9;
                    }
                    i27 = i10 & 2048;
                    if (i27 != 0) {
                        i25 |= 48;
                    } else if ((i9 & 48) != 0) {
                        if (composerD.changed(e1Var)) {
                            i28 = 32;
                        } else {
                            i28 = 16;
                        }
                        i25 |= i28;
                    }
                    i29 = i25;
                    i30 = i10 & 4096;
                    if (i30 != 0) {
                        i31 = i29 | 384;
                    } else if ((i9 & 384) == 0) {
                        if (composerD.R(function2)) {
                            i32 = 256;
                        } else {
                            i32 = 128;
                        }
                        i31 = i29 | i32;
                    } else {
                        i31 = i29;
                    }
                    i33 = i10 & 8192;
                    if (i33 != 0) {
                        i35 = i31 | 3072;
                    } else {
                        i34 = i31;
                        if ((i9 & 3072) == 0) {
                            i35 = i34 | (composerD.changed(mVar) ? 2048 : 1024);
                        } else {
                            i35 = i34;
                        }
                    }
                    i36 = i10 & 16384;
                    if (i36 != 0) {
                        i37 = i35;
                        if ((i9 & 24576) == 0) {
                            i37 |= composerD.changed(a0Var) ? 16384 : 8192;
                        }
                        i38 = i10 & 32768;
                        if (i38 != 0) {
                            i37 |= 196608;
                        } else if ((i9 & 196608) == 0) {
                            i37 |= composerD.R(function3) ? 131072 : 65536;
                        }
                        i39 = i37;
                        if ((i11 & 306783379) == 306783378 || (74899 & i39) != 74898) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (composerD.g(z11, i11 & 1)) {
                            composerD.S();
                            if ((i8 & 1) != 0 || composerD.s()) {
                                if (i46 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i12 != 0) {
                                    z9 = true;
                                }
                                if (i14 != 0) {
                                    z10 = false;
                                }
                                if (i16 != 0) {
                                    textStyleA = TextStyle.INSTANCE.a();
                                }
                                if (i18 != 0) {
                                    keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                                }
                                if (i20 != 0) {
                                    m2VarA = m2.INSTANCE.a();
                                } else {
                                    m2VarA = m2Var2;
                                }
                                if (i22 != 0) {
                                    z15 = false;
                                } else {
                                    z15 = z8;
                                }
                                if ((i10 & 512) != 0) {
                                    if (z15) {
                                        i42 = 1;
                                    } else {
                                        i42 = Integer.MAX_VALUE;
                                    }
                                    i11 &= -1879048193;
                                } else {
                                    i42 = i6;
                                }
                                if (i24 != 0) {
                                    i43 = 1;
                                } else {
                                    i43 = i7;
                                }
                                if (i27 != 0) {
                                    e1VarC = e1.INSTANCE.c();
                                } else {
                                    e1VarC = e1Var;
                                }
                                m2Var4 = m2VarA;
                                if (i30 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.INSTANCE.a()) {
                                        objO = new Function1() { // from class: o0.l
                                            public final Object invoke(Object obj) {
                                                return s.r((TextLayoutResult) obj);
                                            }
                                        };
                                        composerD.I(objO);
                                    }
                                    function6 = (Function1) objO;
                                } else {
                                    function6 = function2;
                                }
                                if (i33 != 0) {
                                    mVar3 = null;
                                } else {
                                    mVar3 = mVar;
                                }
                                Function1<? super TextLayoutResult, Unit> function8 = function6;
                                if (i36 != 0) {
                                    solidColor = new SolidColor(i0.INSTANCE.a(), null);
                                } else {
                                    solidColor = a0Var;
                                }
                                if (i38 != 0) {
                                    boolean z20 = z10;
                                    function3A = s0.f20410a.a();
                                    z16 = z20;
                                } else {
                                    z16 = z10;
                                    function3A = function3;
                                }
                                z17 = z9;
                                function7 = function8;
                            } else {
                                composerD.r();
                                if ((i10 & 512) != 0) {
                                    i11 &= -1879048193;
                                }
                                z15 = z8;
                                i42 = i6;
                                i43 = i7;
                                solidColor = a0Var;
                                i11 = i11;
                                m2Var4 = m2Var2;
                                textStyleA = textStyleA;
                                keyboardOptionsA = keyboardOptionsA;
                                e1VarC = e1Var;
                                mVar3 = mVar;
                                z17 = z9;
                                z16 = z10;
                                function7 = function2;
                                function3A = function3;
                            }
                            composerD.J();
                            e1 e1Var3 = e1VarC;
                            if (d.P()) {
                                d.Y(-971111025, i11, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:894)");
                            }
                            Modifier modifier4 = modifier2;
                            Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function9 = function3A;
                            ImeOptions imeOptionsI = keyboardOptionsA.i(z15);
                            boolean z21 = !z15;
                            a0 a0Var3 = solidColor;
                            if (z15) {
                                i44 = 1;
                            } else {
                                i44 = i43;
                            }
                            m mVar4 = mVar3;
                            if (z15) {
                                i45 = 1;
                            } else {
                                i45 = i42;
                            }
                            KeyboardOptions keyboardOptions3 = keyboardOptionsA;
                            if ((i11 & 14) == 4) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            z19 = z18 | ((i11 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                            objO2 = composerD.O();
                            if (z19 || objO2 == Composer.INSTANCE.a()) {
                                objO2 = new Function1() { // from class: o0.m
                                    public final Object invoke(Object obj) {
                                        return s.s(textFieldValue, function1, (TextFieldValue) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            int i47 = i39 << 9;
                            int i48 = ((i11 >> 6) & 7168) | (i11 & 910) | (i47 & 57344) | (i47 & 458752) | (i47 & 3670016) | (i47 & 29360128);
                            int i49 = (i11 & 7168) | ((i11 >> 15) & 896) | (57344 & i11) | (i39 & 458752);
                            composer2 = composerD;
                            TextStyle textStyle3 = textStyleA;
                            boolean z22 = z15;
                            Function1<? super TextLayoutResult, Unit> function10 = function7;
                            r1.q(textFieldValue, (Function1) objO2, modifier4, textStyle3, e1Var3, function10, mVar4, a0Var3, z21, i45, i44, imeOptionsI, m2Var4, z17, z16, function9, null, composer2, i48, i49, 65536);
                            if (d.P()) {
                                d.X();
                            }
                            m2Var3 = m2Var4;
                            function4 = function9;
                            i40 = i42;
                            i41 = i43;
                            z14 = z22;
                            e1Var2 = e1Var3;
                            a0Var2 = a0Var3;
                            z12 = z17;
                            keyboardOptions2 = keyboardOptions3;
                            function5 = function10;
                            z13 = z16;
                            mVar2 = mVar4;
                            textStyle2 = textStyle3;
                            modifier3 = modifier4;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            i40 = i6;
                            e1Var2 = e1Var;
                            function4 = function3;
                            z12 = z9;
                            m2Var3 = m2Var2;
                            z13 = z10;
                            textStyle2 = textStyleA;
                            keyboardOptions2 = keyboardOptionsA;
                            modifier3 = modifier2;
                            z14 = z8;
                            i41 = i7;
                            function5 = function2;
                            mVar2 = mVar;
                            a0Var2 = a0Var;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: o0.n
                                public final Object invoke(Object obj, Object obj2) {
                                    return s.t(textFieldValue, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i37 = i35 | 24576;
                    i38 = i10 & 32768;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i9 & 196608) == 0) {
                        i37 |= composerD.R(function3) ? 131072 : 65536;
                    }
                    i39 = i37;
                    if ((i11 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (composerD.g(z11, i11 & 1)) {
                        composerD.S();
                        if ((i8 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                z9 = true;
                            }
                            if (i14 != 0) {
                                z10 = false;
                            }
                            if (i16 != 0) {
                                textStyleA = TextStyle.INSTANCE.a();
                            }
                            if (i18 != 0) {
                                keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                            }
                            if (i20 != 0) {
                                m2VarA = m2.INSTANCE.a();
                            } else {
                                m2VarA = m2Var2;
                            }
                            if (i22 != 0) {
                                z15 = false;
                            } else {
                                z15 = z8;
                            }
                            if ((i10 & 512) != 0) {
                                if (z15) {
                                    i42 = 1;
                                } else {
                                    i42 = Integer.MAX_VALUE;
                                }
                                i11 &= -1879048193;
                            } else {
                                i42 = i6;
                            }
                            if (i24 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i7;
                            }
                            if (i27 != 0) {
                                e1VarC = e1.INSTANCE.c();
                            } else {
                                e1VarC = e1Var;
                            }
                            m2Var4 = m2VarA;
                            if (i30 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new Function1() { // from class: o0.l
                                        public final Object invoke(Object obj) {
                                            return s.r((TextLayoutResult) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function6 = (Function1) objO;
                            } else {
                                function6 = function2;
                            }
                            if (i33 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            Function1<? super TextLayoutResult, Unit> function11 = function6;
                            if (i36 != 0) {
                                solidColor = new SolidColor(i0.INSTANCE.a(), null);
                            } else {
                                solidColor = a0Var;
                            }
                            if (i38 != 0) {
                                boolean z23 = z10;
                                function3A = s0.f20410a.a();
                                z16 = z23;
                            } else {
                                z16 = z10;
                                function3A = function3;
                            }
                            z17 = z9;
                            function7 = function11;
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                z9 = true;
                            }
                            if (i14 != 0) {
                                z10 = false;
                            }
                            if (i16 != 0) {
                                textStyleA = TextStyle.INSTANCE.a();
                            }
                            if (i18 != 0) {
                                keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                            }
                            if (i20 != 0) {
                                m2VarA = m2.INSTANCE.a();
                            } else {
                                m2VarA = m2Var2;
                            }
                            if (i22 != 0) {
                                z15 = false;
                            } else {
                                z15 = z8;
                            }
                            if ((i10 & 512) != 0) {
                                if (z15) {
                                    i42 = 1;
                                } else {
                                    i42 = Integer.MAX_VALUE;
                                }
                                i11 &= -1879048193;
                            } else {
                                i42 = i6;
                            }
                            if (i24 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i7;
                            }
                            if (i27 != 0) {
                                e1VarC = e1.INSTANCE.c();
                            } else {
                                e1VarC = e1Var;
                            }
                            m2Var4 = m2VarA;
                            if (i30 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new Function1() { // from class: o0.l
                                        public final Object invoke(Object obj) {
                                            return s.r((TextLayoutResult) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function6 = (Function1) objO;
                            } else {
                                function6 = function2;
                            }
                            if (i33 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            Function1<? super TextLayoutResult, Unit> function12 = function6;
                            if (i36 != 0) {
                                solidColor = new SolidColor(i0.INSTANCE.a(), null);
                            } else {
                                solidColor = a0Var;
                            }
                            if (i38 != 0) {
                                boolean z24 = z10;
                                function3A = s0.f20410a.a();
                                z16 = z24;
                            } else {
                                z16 = z10;
                                function3A = function3;
                            }
                            z17 = z9;
                            function7 = function12;
                        }
                        composerD.J();
                        e1 e1Var4 = e1VarC;
                        if (d.P()) {
                            d.Y(-971111025, i11, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:894)");
                        }
                        Modifier modifier5 = modifier2;
                        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function13 = function3A;
                        ImeOptions imeOptionsI2 = keyboardOptionsA.i(z15);
                        boolean z25 = !z15;
                        a0 a0Var4 = solidColor;
                        if (z15) {
                            i44 = 1;
                        } else {
                            i44 = i43;
                        }
                        m mVar5 = mVar3;
                        if (z15) {
                            i45 = 1;
                        } else {
                            i45 = i42;
                        }
                        KeyboardOptions keyboardOptions4 = keyboardOptionsA;
                        if ((i11 & 14) == 4) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        z19 = z18 | ((i11 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                        objO2 = composerD.O();
                        if (z19) {
                            objO2 = new Function1() { // from class: o0.m
                                public final Object invoke(Object obj) {
                                    return s.s(textFieldValue, function1, (TextFieldValue) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: o0.m
                                public final Object invoke(Object obj) {
                                    return s.s(textFieldValue, function1, (TextFieldValue) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        int i410 = i39 << 9;
                        int i411 = ((i11 >> 6) & 7168) | (i11 & 910) | (i410 & 57344) | (i410 & 458752) | (i410 & 3670016) | (i410 & 29360128);
                        int i412 = (i11 & 7168) | ((i11 >> 15) & 896) | (57344 & i11) | (i39 & 458752);
                        composer2 = composerD;
                        TextStyle textStyle4 = textStyleA;
                        boolean z26 = z15;
                        Function1<? super TextLayoutResult, Unit> function14 = function7;
                        r1.q(textFieldValue, (Function1) objO2, modifier5, textStyle4, e1Var4, function14, mVar5, a0Var4, z25, i45, i44, imeOptionsI2, m2Var4, z17, z16, function13, null, composer2, i411, i412, 65536);
                        if (d.P()) {
                            d.X();
                        }
                        m2Var3 = m2Var4;
                        function4 = function13;
                        i40 = i42;
                        i41 = i43;
                        z14 = z26;
                        e1Var2 = e1Var4;
                        a0Var2 = a0Var4;
                        z12 = z17;
                        keyboardOptions2 = keyboardOptions4;
                        function5 = function14;
                        z13 = z16;
                        mVar2 = mVar5;
                        textStyle2 = textStyle4;
                        modifier3 = modifier5;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        i40 = i6;
                        e1Var2 = e1Var;
                        function4 = function3;
                        z12 = z9;
                        m2Var3 = m2Var2;
                        z13 = z10;
                        textStyle2 = textStyleA;
                        keyboardOptions2 = keyboardOptionsA;
                        modifier3 = modifier2;
                        z14 = z8;
                        i41 = i7;
                        function5 = function2;
                        mVar2 = mVar;
                        a0Var2 = a0Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: o0.n
                            public final Object invoke(Object obj, Object obj2) {
                                return s.t(textFieldValue, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i11 |= 24576;
                z10 = z7;
                i16 = i10 & 32;
                if (i16 != 0) {
                    i11 |= 196608;
                    textStyleA = textStyle;
                } else {
                    textStyleA = textStyle;
                    if ((i8 & 196608) == 0) {
                        if (composerD.changed(textStyleA)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i11 |= i17;
                    }
                }
                i18 = i10 & 64;
                if (i18 != 0) {
                    i11 |= 1572864;
                    keyboardOptionsA = keyboardOptions;
                } else {
                    keyboardOptionsA = keyboardOptions;
                    if ((i8 & 1572864) == 0) {
                        if (composerD.changed(keyboardOptionsA)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i11 |= i19;
                    }
                }
                i20 = i10 & 128;
                if (i20 != 0) {
                    i11 |= 12582912;
                    m2Var2 = m2Var;
                } else {
                    m2Var2 = m2Var;
                    if ((i8 & 12582912) == 0) {
                        if (composerD.changed(m2Var2)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i11 |= i21;
                    }
                }
                i22 = i10 & 256;
                if (i22 != 0) {
                    i11 |= 100663296;
                } else if ((i8 & 100663296) == 0) {
                    if (composerD.w(z8)) {
                        i23 = 67108864;
                    } else {
                        i23 = 33554432;
                    }
                    i11 |= i23;
                }
                if ((i8 & 805306368) != 0) {
                    i11 |= ((i10 & 512) == 0 || !composerD.z(i6)) ? 268435456 : 536870912;
                }
                i24 = i10 & 1024;
                if (i24 != 0) {
                    i25 = i9 | 6;
                } else if ((i9 & 6) == 0) {
                    if (composerD.z(i7)) {
                        i26 = 4;
                    } else {
                        i26 = 2;
                    }
                    i25 = i9 | i26;
                } else {
                    i25 = i9;
                }
                i27 = i10 & 2048;
                if (i27 != 0) {
                    i25 |= 48;
                } else if ((i9 & 48) != 0) {
                    if (composerD.changed(e1Var)) {
                        i28 = 32;
                    } else {
                        i28 = 16;
                    }
                    i25 |= i28;
                }
                i29 = i25;
                i30 = i10 & 4096;
                if (i30 != 0) {
                    i31 = i29 | 384;
                } else if ((i9 & 384) == 0) {
                    if (composerD.R(function2)) {
                        i32 = 256;
                    } else {
                        i32 = 128;
                    }
                    i31 = i29 | i32;
                } else {
                    i31 = i29;
                }
                i33 = i10 & 8192;
                if (i33 != 0) {
                    i35 = i31 | 3072;
                } else {
                    i34 = i31;
                    if ((i9 & 3072) == 0) {
                        i35 = i34 | (composerD.changed(mVar) ? 2048 : 1024);
                    } else {
                        i35 = i34;
                    }
                }
                i36 = i10 & 16384;
                if (i36 != 0) {
                    i37 = i35;
                    if ((i9 & 24576) == 0) {
                        i37 |= composerD.changed(a0Var) ? 16384 : 8192;
                    }
                    i38 = i10 & 32768;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i9 & 196608) == 0) {
                        i37 |= composerD.R(function3) ? 131072 : 65536;
                    }
                    i39 = i37;
                    if ((i11 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (composerD.g(z11, i11 & 1)) {
                        composerD.S();
                        if ((i8 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                z9 = true;
                            }
                            if (i14 != 0) {
                                z10 = false;
                            }
                            if (i16 != 0) {
                                textStyleA = TextStyle.INSTANCE.a();
                            }
                            if (i18 != 0) {
                                keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                            }
                            if (i20 != 0) {
                                m2VarA = m2.INSTANCE.a();
                            } else {
                                m2VarA = m2Var2;
                            }
                            if (i22 != 0) {
                                z15 = false;
                            } else {
                                z15 = z8;
                            }
                            if ((i10 & 512) != 0) {
                                if (z15) {
                                    i42 = 1;
                                } else {
                                    i42 = Integer.MAX_VALUE;
                                }
                                i11 &= -1879048193;
                            } else {
                                i42 = i6;
                            }
                            if (i24 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i7;
                            }
                            if (i27 != 0) {
                                e1VarC = e1.INSTANCE.c();
                            } else {
                                e1VarC = e1Var;
                            }
                            m2Var4 = m2VarA;
                            if (i30 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new Function1() { // from class: o0.l
                                        public final Object invoke(Object obj) {
                                            return s.r((TextLayoutResult) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function6 = (Function1) objO;
                            } else {
                                function6 = function2;
                            }
                            if (i33 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            Function1<? super TextLayoutResult, Unit> function15 = function6;
                            if (i36 != 0) {
                                solidColor = new SolidColor(i0.INSTANCE.a(), null);
                            } else {
                                solidColor = a0Var;
                            }
                            if (i38 != 0) {
                                boolean z27 = z10;
                                function3A = s0.f20410a.a();
                                z16 = z27;
                            } else {
                                z16 = z10;
                                function3A = function3;
                            }
                            z17 = z9;
                            function7 = function15;
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                z9 = true;
                            }
                            if (i14 != 0) {
                                z10 = false;
                            }
                            if (i16 != 0) {
                                textStyleA = TextStyle.INSTANCE.a();
                            }
                            if (i18 != 0) {
                                keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                            }
                            if (i20 != 0) {
                                m2VarA = m2.INSTANCE.a();
                            } else {
                                m2VarA = m2Var2;
                            }
                            if (i22 != 0) {
                                z15 = false;
                            } else {
                                z15 = z8;
                            }
                            if ((i10 & 512) != 0) {
                                if (z15) {
                                    i42 = 1;
                                } else {
                                    i42 = Integer.MAX_VALUE;
                                }
                                i11 &= -1879048193;
                            } else {
                                i42 = i6;
                            }
                            if (i24 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i7;
                            }
                            if (i27 != 0) {
                                e1VarC = e1.INSTANCE.c();
                            } else {
                                e1VarC = e1Var;
                            }
                            m2Var4 = m2VarA;
                            if (i30 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new Function1() { // from class: o0.l
                                        public final Object invoke(Object obj) {
                                            return s.r((TextLayoutResult) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function6 = (Function1) objO;
                            } else {
                                function6 = function2;
                            }
                            if (i33 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            Function1<? super TextLayoutResult, Unit> function16 = function6;
                            if (i36 != 0) {
                                solidColor = new SolidColor(i0.INSTANCE.a(), null);
                            } else {
                                solidColor = a0Var;
                            }
                            if (i38 != 0) {
                                boolean z28 = z10;
                                function3A = s0.f20410a.a();
                                z16 = z28;
                            } else {
                                z16 = z10;
                                function3A = function3;
                            }
                            z17 = z9;
                            function7 = function16;
                        }
                        composerD.J();
                        e1 e1Var5 = e1VarC;
                        if (d.P()) {
                            d.Y(-971111025, i11, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:894)");
                        }
                        Modifier modifier6 = modifier2;
                        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function17 = function3A;
                        ImeOptions imeOptionsI3 = keyboardOptionsA.i(z15);
                        boolean z29 = !z15;
                        a0 a0Var5 = solidColor;
                        if (z15) {
                            i44 = 1;
                        } else {
                            i44 = i43;
                        }
                        m mVar6 = mVar3;
                        if (z15) {
                            i45 = 1;
                        } else {
                            i45 = i42;
                        }
                        KeyboardOptions keyboardOptions5 = keyboardOptionsA;
                        if ((i11 & 14) == 4) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        z19 = z18 | ((i11 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                        objO2 = composerD.O();
                        if (z19) {
                            objO2 = new Function1() { // from class: o0.m
                                public final Object invoke(Object obj) {
                                    return s.s(textFieldValue, function1, (TextFieldValue) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: o0.m
                                public final Object invoke(Object obj) {
                                    return s.s(textFieldValue, function1, (TextFieldValue) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        int i413 = i39 << 9;
                        int i414 = ((i11 >> 6) & 7168) | (i11 & 910) | (i413 & 57344) | (i413 & 458752) | (i413 & 3670016) | (i413 & 29360128);
                        int i415 = (i11 & 7168) | ((i11 >> 15) & 896) | (57344 & i11) | (i39 & 458752);
                        composer2 = composerD;
                        TextStyle textStyle5 = textStyleA;
                        boolean z210 = z15;
                        Function1<? super TextLayoutResult, Unit> function18 = function7;
                        r1.q(textFieldValue, (Function1) objO2, modifier6, textStyle5, e1Var5, function18, mVar6, a0Var5, z29, i45, i44, imeOptionsI3, m2Var4, z17, z16, function17, null, composer2, i414, i415, 65536);
                        if (d.P()) {
                            d.X();
                        }
                        m2Var3 = m2Var4;
                        function4 = function17;
                        i40 = i42;
                        i41 = i43;
                        z14 = z210;
                        e1Var2 = e1Var5;
                        a0Var2 = a0Var5;
                        z12 = z17;
                        keyboardOptions2 = keyboardOptions5;
                        function5 = function18;
                        z13 = z16;
                        mVar2 = mVar6;
                        textStyle2 = textStyle5;
                        modifier3 = modifier6;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        i40 = i6;
                        e1Var2 = e1Var;
                        function4 = function3;
                        z12 = z9;
                        m2Var3 = m2Var2;
                        z13 = z10;
                        textStyle2 = textStyleA;
                        keyboardOptions2 = keyboardOptionsA;
                        modifier3 = modifier2;
                        z14 = z8;
                        i41 = i7;
                        function5 = function2;
                        mVar2 = mVar;
                        a0Var2 = a0Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: o0.n
                            public final Object invoke(Object obj, Object obj2) {
                                return s.t(textFieldValue, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i37 = i35 | 24576;
                i38 = i10 & 32768;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i9 & 196608) == 0) {
                    i37 |= composerD.R(function3) ? 131072 : 65536;
                }
                i39 = i37;
                if ((i11 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (composerD.g(z11, i11 & 1)) {
                    composerD.S();
                    if ((i8 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        m2Var4 = m2VarA;
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.l
                                    public final Object invoke(Object obj) {
                                        return s.r((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        Function1<? super TextLayoutResult, Unit> function19 = function6;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            boolean z211 = z10;
                            function3A = s0.f20410a.a();
                            z16 = z211;
                        } else {
                            z16 = z10;
                            function3A = function3;
                        }
                        z17 = z9;
                        function7 = function19;
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        m2Var4 = m2VarA;
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.l
                                    public final Object invoke(Object obj) {
                                        return s.r((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        Function1<? super TextLayoutResult, Unit> function110 = function6;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            boolean z212 = z10;
                            function3A = s0.f20410a.a();
                            z16 = z212;
                        } else {
                            z16 = z10;
                            function3A = function3;
                        }
                        z17 = z9;
                        function7 = function110;
                    }
                    composerD.J();
                    e1 e1Var6 = e1VarC;
                    if (d.P()) {
                        d.Y(-971111025, i11, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:894)");
                    }
                    Modifier modifier7 = modifier2;
                    Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function111 = function3A;
                    ImeOptions imeOptionsI4 = keyboardOptionsA.i(z15);
                    boolean z213 = !z15;
                    a0 a0Var6 = solidColor;
                    if (z15) {
                        i44 = 1;
                    } else {
                        i44 = i43;
                    }
                    m mVar7 = mVar3;
                    if (z15) {
                        i45 = 1;
                    } else {
                        i45 = i42;
                    }
                    KeyboardOptions keyboardOptions6 = keyboardOptionsA;
                    if ((i11 & 14) == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    z19 = z18 | ((i11 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                    objO2 = composerD.O();
                    if (z19) {
                        objO2 = new Function1() { // from class: o0.m
                            public final Object invoke(Object obj) {
                                return s.s(textFieldValue, function1, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: o0.m
                            public final Object invoke(Object obj) {
                                return s.s(textFieldValue, function1, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    int i416 = i39 << 9;
                    int i417 = ((i11 >> 6) & 7168) | (i11 & 910) | (i416 & 57344) | (i416 & 458752) | (i416 & 3670016) | (i416 & 29360128);
                    int i418 = (i11 & 7168) | ((i11 >> 15) & 896) | (57344 & i11) | (i39 & 458752);
                    composer2 = composerD;
                    TextStyle textStyle6 = textStyleA;
                    boolean z214 = z15;
                    Function1<? super TextLayoutResult, Unit> function112 = function7;
                    r1.q(textFieldValue, (Function1) objO2, modifier7, textStyle6, e1Var6, function112, mVar7, a0Var6, z213, i45, i44, imeOptionsI4, m2Var4, z17, z16, function111, null, composer2, i417, i418, 65536);
                    if (d.P()) {
                        d.X();
                    }
                    m2Var3 = m2Var4;
                    function4 = function111;
                    i40 = i42;
                    i41 = i43;
                    z14 = z214;
                    e1Var2 = e1Var6;
                    a0Var2 = a0Var6;
                    z12 = z17;
                    keyboardOptions2 = keyboardOptions6;
                    function5 = function112;
                    z13 = z16;
                    mVar2 = mVar7;
                    textStyle2 = textStyle6;
                    modifier3 = modifier7;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    i40 = i6;
                    e1Var2 = e1Var;
                    function4 = function3;
                    z12 = z9;
                    m2Var3 = m2Var2;
                    z13 = z10;
                    textStyle2 = textStyleA;
                    keyboardOptions2 = keyboardOptionsA;
                    modifier3 = modifier2;
                    z14 = z8;
                    i41 = i7;
                    function5 = function2;
                    mVar2 = mVar;
                    a0Var2 = a0Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: o0.n
                        public final Object invoke(Object obj, Object obj2) {
                            return s.t(textFieldValue, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i11 |= 3072;
            z9 = z6;
            i14 = i10 & 16;
            if (i14 != 0) {
                if ((i8 & 24576) == 0) {
                    z10 = z7;
                    if (composerD.w(z10)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i11 |= i15;
                }
                i16 = i10 & 32;
                if (i16 != 0) {
                    i11 |= 196608;
                    textStyleA = textStyle;
                } else {
                    textStyleA = textStyle;
                    if ((i8 & 196608) == 0) {
                        if (composerD.changed(textStyleA)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i11 |= i17;
                    }
                }
                i18 = i10 & 64;
                if (i18 != 0) {
                    i11 |= 1572864;
                    keyboardOptionsA = keyboardOptions;
                } else {
                    keyboardOptionsA = keyboardOptions;
                    if ((i8 & 1572864) == 0) {
                        if (composerD.changed(keyboardOptionsA)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i11 |= i19;
                    }
                }
                i20 = i10 & 128;
                if (i20 != 0) {
                    i11 |= 12582912;
                    m2Var2 = m2Var;
                } else {
                    m2Var2 = m2Var;
                    if ((i8 & 12582912) == 0) {
                        if (composerD.changed(m2Var2)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i11 |= i21;
                    }
                }
                i22 = i10 & 256;
                if (i22 != 0) {
                    i11 |= 100663296;
                } else if ((i8 & 100663296) == 0) {
                    if (composerD.w(z8)) {
                        i23 = 67108864;
                    } else {
                        i23 = 33554432;
                    }
                    i11 |= i23;
                }
                if ((i8 & 805306368) != 0) {
                    i11 |= ((i10 & 512) == 0 || !composerD.z(i6)) ? 268435456 : 536870912;
                }
                i24 = i10 & 1024;
                if (i24 != 0) {
                    i25 = i9 | 6;
                } else if ((i9 & 6) == 0) {
                    if (composerD.z(i7)) {
                        i26 = 4;
                    } else {
                        i26 = 2;
                    }
                    i25 = i9 | i26;
                } else {
                    i25 = i9;
                }
                i27 = i10 & 2048;
                if (i27 != 0) {
                    i25 |= 48;
                } else if ((i9 & 48) != 0) {
                    if (composerD.changed(e1Var)) {
                        i28 = 32;
                    } else {
                        i28 = 16;
                    }
                    i25 |= i28;
                }
                i29 = i25;
                i30 = i10 & 4096;
                if (i30 != 0) {
                    i31 = i29 | 384;
                } else if ((i9 & 384) == 0) {
                    if (composerD.R(function2)) {
                        i32 = 256;
                    } else {
                        i32 = 128;
                    }
                    i31 = i29 | i32;
                } else {
                    i31 = i29;
                }
                i33 = i10 & 8192;
                if (i33 != 0) {
                    i35 = i31 | 3072;
                } else {
                    i34 = i31;
                    if ((i9 & 3072) == 0) {
                        i35 = i34 | (composerD.changed(mVar) ? 2048 : 1024);
                    } else {
                        i35 = i34;
                    }
                }
                i36 = i10 & 16384;
                if (i36 != 0) {
                    i37 = i35;
                    if ((i9 & 24576) == 0) {
                        i37 |= composerD.changed(a0Var) ? 16384 : 8192;
                    }
                    i38 = i10 & 32768;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i9 & 196608) == 0) {
                        i37 |= composerD.R(function3) ? 131072 : 65536;
                    }
                    i39 = i37;
                    if ((i11 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (composerD.g(z11, i11 & 1)) {
                        composerD.S();
                        if ((i8 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                z9 = true;
                            }
                            if (i14 != 0) {
                                z10 = false;
                            }
                            if (i16 != 0) {
                                textStyleA = TextStyle.INSTANCE.a();
                            }
                            if (i18 != 0) {
                                keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                            }
                            if (i20 != 0) {
                                m2VarA = m2.INSTANCE.a();
                            } else {
                                m2VarA = m2Var2;
                            }
                            if (i22 != 0) {
                                z15 = false;
                            } else {
                                z15 = z8;
                            }
                            if ((i10 & 512) != 0) {
                                if (z15) {
                                    i42 = 1;
                                } else {
                                    i42 = Integer.MAX_VALUE;
                                }
                                i11 &= -1879048193;
                            } else {
                                i42 = i6;
                            }
                            if (i24 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i7;
                            }
                            if (i27 != 0) {
                                e1VarC = e1.INSTANCE.c();
                            } else {
                                e1VarC = e1Var;
                            }
                            m2Var4 = m2VarA;
                            if (i30 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new Function1() { // from class: o0.l
                                        public final Object invoke(Object obj) {
                                            return s.r((TextLayoutResult) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function6 = (Function1) objO;
                            } else {
                                function6 = function2;
                            }
                            if (i33 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            Function1<? super TextLayoutResult, Unit> function113 = function6;
                            if (i36 != 0) {
                                solidColor = new SolidColor(i0.INSTANCE.a(), null);
                            } else {
                                solidColor = a0Var;
                            }
                            if (i38 != 0) {
                                boolean z215 = z10;
                                function3A = s0.f20410a.a();
                                z16 = z215;
                            } else {
                                z16 = z10;
                                function3A = function3;
                            }
                            z17 = z9;
                            function7 = function113;
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                z9 = true;
                            }
                            if (i14 != 0) {
                                z10 = false;
                            }
                            if (i16 != 0) {
                                textStyleA = TextStyle.INSTANCE.a();
                            }
                            if (i18 != 0) {
                                keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                            }
                            if (i20 != 0) {
                                m2VarA = m2.INSTANCE.a();
                            } else {
                                m2VarA = m2Var2;
                            }
                            if (i22 != 0) {
                                z15 = false;
                            } else {
                                z15 = z8;
                            }
                            if ((i10 & 512) != 0) {
                                if (z15) {
                                    i42 = 1;
                                } else {
                                    i42 = Integer.MAX_VALUE;
                                }
                                i11 &= -1879048193;
                            } else {
                                i42 = i6;
                            }
                            if (i24 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i7;
                            }
                            if (i27 != 0) {
                                e1VarC = e1.INSTANCE.c();
                            } else {
                                e1VarC = e1Var;
                            }
                            m2Var4 = m2VarA;
                            if (i30 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new Function1() { // from class: o0.l
                                        public final Object invoke(Object obj) {
                                            return s.r((TextLayoutResult) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function6 = (Function1) objO;
                            } else {
                                function6 = function2;
                            }
                            if (i33 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            Function1<? super TextLayoutResult, Unit> function114 = function6;
                            if (i36 != 0) {
                                solidColor = new SolidColor(i0.INSTANCE.a(), null);
                            } else {
                                solidColor = a0Var;
                            }
                            if (i38 != 0) {
                                boolean z216 = z10;
                                function3A = s0.f20410a.a();
                                z16 = z216;
                            } else {
                                z16 = z10;
                                function3A = function3;
                            }
                            z17 = z9;
                            function7 = function114;
                        }
                        composerD.J();
                        e1 e1Var7 = e1VarC;
                        if (d.P()) {
                            d.Y(-971111025, i11, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:894)");
                        }
                        Modifier modifier8 = modifier2;
                        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function115 = function3A;
                        ImeOptions imeOptionsI5 = keyboardOptionsA.i(z15);
                        boolean z217 = !z15;
                        a0 a0Var7 = solidColor;
                        if (z15) {
                            i44 = 1;
                        } else {
                            i44 = i43;
                        }
                        m mVar8 = mVar3;
                        if (z15) {
                            i45 = 1;
                        } else {
                            i45 = i42;
                        }
                        KeyboardOptions keyboardOptions7 = keyboardOptionsA;
                        if ((i11 & 14) == 4) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        z19 = z18 | ((i11 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                        objO2 = composerD.O();
                        if (z19) {
                            objO2 = new Function1() { // from class: o0.m
                                public final Object invoke(Object obj) {
                                    return s.s(textFieldValue, function1, (TextFieldValue) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: o0.m
                                public final Object invoke(Object obj) {
                                    return s.s(textFieldValue, function1, (TextFieldValue) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        int i419 = i39 << 9;
                        int i4110 = ((i11 >> 6) & 7168) | (i11 & 910) | (i419 & 57344) | (i419 & 458752) | (i419 & 3670016) | (i419 & 29360128);
                        int i4111 = (i11 & 7168) | ((i11 >> 15) & 896) | (57344 & i11) | (i39 & 458752);
                        composer2 = composerD;
                        TextStyle textStyle7 = textStyleA;
                        boolean z218 = z15;
                        Function1<? super TextLayoutResult, Unit> function116 = function7;
                        r1.q(textFieldValue, (Function1) objO2, modifier8, textStyle7, e1Var7, function116, mVar8, a0Var7, z217, i45, i44, imeOptionsI5, m2Var4, z17, z16, function115, null, composer2, i4110, i4111, 65536);
                        if (d.P()) {
                            d.X();
                        }
                        m2Var3 = m2Var4;
                        function4 = function115;
                        i40 = i42;
                        i41 = i43;
                        z14 = z218;
                        e1Var2 = e1Var7;
                        a0Var2 = a0Var7;
                        z12 = z17;
                        keyboardOptions2 = keyboardOptions7;
                        function5 = function116;
                        z13 = z16;
                        mVar2 = mVar8;
                        textStyle2 = textStyle7;
                        modifier3 = modifier8;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        i40 = i6;
                        e1Var2 = e1Var;
                        function4 = function3;
                        z12 = z9;
                        m2Var3 = m2Var2;
                        z13 = z10;
                        textStyle2 = textStyleA;
                        keyboardOptions2 = keyboardOptionsA;
                        modifier3 = modifier2;
                        z14 = z8;
                        i41 = i7;
                        function5 = function2;
                        mVar2 = mVar;
                        a0Var2 = a0Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: o0.n
                            public final Object invoke(Object obj, Object obj2) {
                                return s.t(textFieldValue, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i37 = i35 | 24576;
                i38 = i10 & 32768;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i9 & 196608) == 0) {
                    i37 |= composerD.R(function3) ? 131072 : 65536;
                }
                i39 = i37;
                if ((i11 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (composerD.g(z11, i11 & 1)) {
                    composerD.S();
                    if ((i8 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        m2Var4 = m2VarA;
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.l
                                    public final Object invoke(Object obj) {
                                        return s.r((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        Function1<? super TextLayoutResult, Unit> function117 = function6;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            boolean z219 = z10;
                            function3A = s0.f20410a.a();
                            z16 = z219;
                        } else {
                            z16 = z10;
                            function3A = function3;
                        }
                        z17 = z9;
                        function7 = function117;
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        m2Var4 = m2VarA;
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.l
                                    public final Object invoke(Object obj) {
                                        return s.r((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        Function1<? super TextLayoutResult, Unit> function118 = function6;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            boolean z2110 = z10;
                            function3A = s0.f20410a.a();
                            z16 = z2110;
                        } else {
                            z16 = z10;
                            function3A = function3;
                        }
                        z17 = z9;
                        function7 = function118;
                    }
                    composerD.J();
                    e1 e1Var8 = e1VarC;
                    if (d.P()) {
                        d.Y(-971111025, i11, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:894)");
                    }
                    Modifier modifier9 = modifier2;
                    Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function119 = function3A;
                    ImeOptions imeOptionsI6 = keyboardOptionsA.i(z15);
                    boolean z2111 = !z15;
                    a0 a0Var8 = solidColor;
                    if (z15) {
                        i44 = 1;
                    } else {
                        i44 = i43;
                    }
                    m mVar9 = mVar3;
                    if (z15) {
                        i45 = 1;
                    } else {
                        i45 = i42;
                    }
                    KeyboardOptions keyboardOptions8 = keyboardOptionsA;
                    if ((i11 & 14) == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    z19 = z18 | ((i11 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                    objO2 = composerD.O();
                    if (z19) {
                        objO2 = new Function1() { // from class: o0.m
                            public final Object invoke(Object obj) {
                                return s.s(textFieldValue, function1, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: o0.m
                            public final Object invoke(Object obj) {
                                return s.s(textFieldValue, function1, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    int i4112 = i39 << 9;
                    int i4113 = ((i11 >> 6) & 7168) | (i11 & 910) | (i4112 & 57344) | (i4112 & 458752) | (i4112 & 3670016) | (i4112 & 29360128);
                    int i4114 = (i11 & 7168) | ((i11 >> 15) & 896) | (57344 & i11) | (i39 & 458752);
                    composer2 = composerD;
                    TextStyle textStyle8 = textStyleA;
                    boolean z2112 = z15;
                    Function1<? super TextLayoutResult, Unit> function1110 = function7;
                    r1.q(textFieldValue, (Function1) objO2, modifier9, textStyle8, e1Var8, function1110, mVar9, a0Var8, z2111, i45, i44, imeOptionsI6, m2Var4, z17, z16, function119, null, composer2, i4113, i4114, 65536);
                    if (d.P()) {
                        d.X();
                    }
                    m2Var3 = m2Var4;
                    function4 = function119;
                    i40 = i42;
                    i41 = i43;
                    z14 = z2112;
                    e1Var2 = e1Var8;
                    a0Var2 = a0Var8;
                    z12 = z17;
                    keyboardOptions2 = keyboardOptions8;
                    function5 = function1110;
                    z13 = z16;
                    mVar2 = mVar9;
                    textStyle2 = textStyle8;
                    modifier3 = modifier9;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    i40 = i6;
                    e1Var2 = e1Var;
                    function4 = function3;
                    z12 = z9;
                    m2Var3 = m2Var2;
                    z13 = z10;
                    textStyle2 = textStyleA;
                    keyboardOptions2 = keyboardOptionsA;
                    modifier3 = modifier2;
                    z14 = z8;
                    i41 = i7;
                    function5 = function2;
                    mVar2 = mVar;
                    a0Var2 = a0Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: o0.n
                        public final Object invoke(Object obj, Object obj2) {
                            return s.t(textFieldValue, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i11 |= 24576;
            z10 = z7;
            i16 = i10 & 32;
            if (i16 != 0) {
                i11 |= 196608;
                textStyleA = textStyle;
            } else {
                textStyleA = textStyle;
                if ((i8 & 196608) == 0) {
                    if (composerD.changed(textStyleA)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i11 |= i17;
                }
            }
            i18 = i10 & 64;
            if (i18 != 0) {
                i11 |= 1572864;
                keyboardOptionsA = keyboardOptions;
            } else {
                keyboardOptionsA = keyboardOptions;
                if ((i8 & 1572864) == 0) {
                    if (composerD.changed(keyboardOptionsA)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i11 |= i19;
                }
            }
            i20 = i10 & 128;
            if (i20 != 0) {
                i11 |= 12582912;
                m2Var2 = m2Var;
            } else {
                m2Var2 = m2Var;
                if ((i8 & 12582912) == 0) {
                    if (composerD.changed(m2Var2)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i11 |= i21;
                }
            }
            i22 = i10 & 256;
            if (i22 != 0) {
                i11 |= 100663296;
            } else if ((i8 & 100663296) == 0) {
                if (composerD.w(z8)) {
                    i23 = 67108864;
                } else {
                    i23 = 33554432;
                }
                i11 |= i23;
            }
            if ((i8 & 805306368) != 0) {
                i11 |= ((i10 & 512) == 0 || !composerD.z(i6)) ? 268435456 : 536870912;
            }
            i24 = i10 & 1024;
            if (i24 != 0) {
                i25 = i9 | 6;
            } else if ((i9 & 6) == 0) {
                if (composerD.z(i7)) {
                    i26 = 4;
                } else {
                    i26 = 2;
                }
                i25 = i9 | i26;
            } else {
                i25 = i9;
            }
            i27 = i10 & 2048;
            if (i27 != 0) {
                i25 |= 48;
            } else if ((i9 & 48) != 0) {
                if (composerD.changed(e1Var)) {
                    i28 = 32;
                } else {
                    i28 = 16;
                }
                i25 |= i28;
            }
            i29 = i25;
            i30 = i10 & 4096;
            if (i30 != 0) {
                i31 = i29 | 384;
            } else if ((i9 & 384) == 0) {
                if (composerD.R(function2)) {
                    i32 = 256;
                } else {
                    i32 = 128;
                }
                i31 = i29 | i32;
            } else {
                i31 = i29;
            }
            i33 = i10 & 8192;
            if (i33 != 0) {
                i35 = i31 | 3072;
            } else {
                i34 = i31;
                if ((i9 & 3072) == 0) {
                    i35 = i34 | (composerD.changed(mVar) ? 2048 : 1024);
                } else {
                    i35 = i34;
                }
            }
            i36 = i10 & 16384;
            if (i36 != 0) {
                i37 = i35;
                if ((i9 & 24576) == 0) {
                    i37 |= composerD.changed(a0Var) ? 16384 : 8192;
                }
                i38 = i10 & 32768;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i9 & 196608) == 0) {
                    i37 |= composerD.R(function3) ? 131072 : 65536;
                }
                i39 = i37;
                if ((i11 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (composerD.g(z11, i11 & 1)) {
                    composerD.S();
                    if ((i8 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        m2Var4 = m2VarA;
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.l
                                    public final Object invoke(Object obj) {
                                        return s.r((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        Function1<? super TextLayoutResult, Unit> function1111 = function6;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            boolean z2113 = z10;
                            function3A = s0.f20410a.a();
                            z16 = z2113;
                        } else {
                            z16 = z10;
                            function3A = function3;
                        }
                        z17 = z9;
                        function7 = function1111;
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        m2Var4 = m2VarA;
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.l
                                    public final Object invoke(Object obj) {
                                        return s.r((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        Function1<? super TextLayoutResult, Unit> function1112 = function6;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            boolean z2114 = z10;
                            function3A = s0.f20410a.a();
                            z16 = z2114;
                        } else {
                            z16 = z10;
                            function3A = function3;
                        }
                        z17 = z9;
                        function7 = function1112;
                    }
                    composerD.J();
                    e1 e1Var9 = e1VarC;
                    if (d.P()) {
                        d.Y(-971111025, i11, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:894)");
                    }
                    Modifier modifier10 = modifier2;
                    Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function1113 = function3A;
                    ImeOptions imeOptionsI7 = keyboardOptionsA.i(z15);
                    boolean z2115 = !z15;
                    a0 a0Var9 = solidColor;
                    if (z15) {
                        i44 = 1;
                    } else {
                        i44 = i43;
                    }
                    m mVar10 = mVar3;
                    if (z15) {
                        i45 = 1;
                    } else {
                        i45 = i42;
                    }
                    KeyboardOptions keyboardOptions9 = keyboardOptionsA;
                    if ((i11 & 14) == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    z19 = z18 | ((i11 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                    objO2 = composerD.O();
                    if (z19) {
                        objO2 = new Function1() { // from class: o0.m
                            public final Object invoke(Object obj) {
                                return s.s(textFieldValue, function1, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: o0.m
                            public final Object invoke(Object obj) {
                                return s.s(textFieldValue, function1, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    int i4115 = i39 << 9;
                    int i4116 = ((i11 >> 6) & 7168) | (i11 & 910) | (i4115 & 57344) | (i4115 & 458752) | (i4115 & 3670016) | (i4115 & 29360128);
                    int i4117 = (i11 & 7168) | ((i11 >> 15) & 896) | (57344 & i11) | (i39 & 458752);
                    composer2 = composerD;
                    TextStyle textStyle9 = textStyleA;
                    boolean z2116 = z15;
                    Function1<? super TextLayoutResult, Unit> function1114 = function7;
                    r1.q(textFieldValue, (Function1) objO2, modifier10, textStyle9, e1Var9, function1114, mVar10, a0Var9, z2115, i45, i44, imeOptionsI7, m2Var4, z17, z16, function1113, null, composer2, i4116, i4117, 65536);
                    if (d.P()) {
                        d.X();
                    }
                    m2Var3 = m2Var4;
                    function4 = function1113;
                    i40 = i42;
                    i41 = i43;
                    z14 = z2116;
                    e1Var2 = e1Var9;
                    a0Var2 = a0Var9;
                    z12 = z17;
                    keyboardOptions2 = keyboardOptions9;
                    function5 = function1114;
                    z13 = z16;
                    mVar2 = mVar10;
                    textStyle2 = textStyle9;
                    modifier3 = modifier10;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    i40 = i6;
                    e1Var2 = e1Var;
                    function4 = function3;
                    z12 = z9;
                    m2Var3 = m2Var2;
                    z13 = z10;
                    textStyle2 = textStyleA;
                    keyboardOptions2 = keyboardOptionsA;
                    modifier3 = modifier2;
                    z14 = z8;
                    i41 = i7;
                    function5 = function2;
                    mVar2 = mVar;
                    a0Var2 = a0Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: o0.n
                        public final Object invoke(Object obj, Object obj2) {
                            return s.t(textFieldValue, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i37 = i35 | 24576;
            i38 = i10 & 32768;
            if (i38 != 0) {
                i37 |= 196608;
            } else if ((i9 & 196608) == 0) {
                i37 |= composerD.R(function3) ? 131072 : 65536;
            }
            i39 = i37;
            if ((i11 & 306783379) == 306783378) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (composerD.g(z11, i11 & 1)) {
                composerD.S();
                if ((i8 & 1) != 0) {
                    if (i46 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z9 = true;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    }
                    if (i16 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    }
                    if (i18 != 0) {
                        keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                    }
                    if (i20 != 0) {
                        m2VarA = m2.INSTANCE.a();
                    } else {
                        m2VarA = m2Var2;
                    }
                    if (i22 != 0) {
                        z15 = false;
                    } else {
                        z15 = z8;
                    }
                    if ((i10 & 512) != 0) {
                        if (z15) {
                            i42 = 1;
                        } else {
                            i42 = Integer.MAX_VALUE;
                        }
                        i11 &= -1879048193;
                    } else {
                        i42 = i6;
                    }
                    if (i24 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i7;
                    }
                    if (i27 != 0) {
                        e1VarC = e1.INSTANCE.c();
                    } else {
                        e1VarC = e1Var;
                    }
                    m2Var4 = m2VarA;
                    if (i30 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new Function1() { // from class: o0.l
                                public final Object invoke(Object obj) {
                                    return s.r((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function2;
                    }
                    if (i33 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    Function1<? super TextLayoutResult, Unit> function1115 = function6;
                    if (i36 != 0) {
                        solidColor = new SolidColor(i0.INSTANCE.a(), null);
                    } else {
                        solidColor = a0Var;
                    }
                    if (i38 != 0) {
                        boolean z2117 = z10;
                        function3A = s0.f20410a.a();
                        z16 = z2117;
                    } else {
                        z16 = z10;
                        function3A = function3;
                    }
                    z17 = z9;
                    function7 = function1115;
                } else {
                    if (i46 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z9 = true;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    }
                    if (i16 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    }
                    if (i18 != 0) {
                        keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                    }
                    if (i20 != 0) {
                        m2VarA = m2.INSTANCE.a();
                    } else {
                        m2VarA = m2Var2;
                    }
                    if (i22 != 0) {
                        z15 = false;
                    } else {
                        z15 = z8;
                    }
                    if ((i10 & 512) != 0) {
                        if (z15) {
                            i42 = 1;
                        } else {
                            i42 = Integer.MAX_VALUE;
                        }
                        i11 &= -1879048193;
                    } else {
                        i42 = i6;
                    }
                    if (i24 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i7;
                    }
                    if (i27 != 0) {
                        e1VarC = e1.INSTANCE.c();
                    } else {
                        e1VarC = e1Var;
                    }
                    m2Var4 = m2VarA;
                    if (i30 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new Function1() { // from class: o0.l
                                public final Object invoke(Object obj) {
                                    return s.r((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function2;
                    }
                    if (i33 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    Function1<? super TextLayoutResult, Unit> function1116 = function6;
                    if (i36 != 0) {
                        solidColor = new SolidColor(i0.INSTANCE.a(), null);
                    } else {
                        solidColor = a0Var;
                    }
                    if (i38 != 0) {
                        boolean z2118 = z10;
                        function3A = s0.f20410a.a();
                        z16 = z2118;
                    } else {
                        z16 = z10;
                        function3A = function3;
                    }
                    z17 = z9;
                    function7 = function1116;
                }
                composerD.J();
                e1 e1Var10 = e1VarC;
                if (d.P()) {
                    d.Y(-971111025, i11, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:894)");
                }
                Modifier modifier11 = modifier2;
                Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function1117 = function3A;
                ImeOptions imeOptionsI8 = keyboardOptionsA.i(z15);
                boolean z2119 = !z15;
                a0 a0Var10 = solidColor;
                if (z15) {
                    i44 = 1;
                } else {
                    i44 = i43;
                }
                m mVar11 = mVar3;
                if (z15) {
                    i45 = 1;
                } else {
                    i45 = i42;
                }
                KeyboardOptions keyboardOptions10 = keyboardOptionsA;
                if ((i11 & 14) == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                z19 = z18 | ((i11 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                objO2 = composerD.O();
                if (z19) {
                    objO2 = new Function1() { // from class: o0.m
                        public final Object invoke(Object obj) {
                            return s.s(textFieldValue, function1, (TextFieldValue) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: o0.m
                        public final Object invoke(Object obj) {
                            return s.s(textFieldValue, function1, (TextFieldValue) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                int i4118 = i39 << 9;
                int i4119 = ((i11 >> 6) & 7168) | (i11 & 910) | (i4118 & 57344) | (i4118 & 458752) | (i4118 & 3670016) | (i4118 & 29360128);
                int i41110 = (i11 & 7168) | ((i11 >> 15) & 896) | (57344 & i11) | (i39 & 458752);
                composer2 = composerD;
                TextStyle textStyle10 = textStyleA;
                boolean z21110 = z15;
                Function1<? super TextLayoutResult, Unit> function1118 = function7;
                r1.q(textFieldValue, (Function1) objO2, modifier11, textStyle10, e1Var10, function1118, mVar11, a0Var10, z2119, i45, i44, imeOptionsI8, m2Var4, z17, z16, function1117, null, composer2, i4119, i41110, 65536);
                if (d.P()) {
                    d.X();
                }
                m2Var3 = m2Var4;
                function4 = function1117;
                i40 = i42;
                i41 = i43;
                z14 = z21110;
                e1Var2 = e1Var10;
                a0Var2 = a0Var10;
                z12 = z17;
                keyboardOptions2 = keyboardOptions10;
                function5 = function1118;
                z13 = z16;
                mVar2 = mVar11;
                textStyle2 = textStyle10;
                modifier3 = modifier11;
            } else {
                composer2 = composerD;
                composer2.r();
                i40 = i6;
                e1Var2 = e1Var;
                function4 = function3;
                z12 = z9;
                m2Var3 = m2Var2;
                z13 = z10;
                textStyle2 = textStyleA;
                keyboardOptions2 = keyboardOptionsA;
                modifier3 = modifier2;
                z14 = z8;
                i41 = i7;
                function5 = function2;
                mVar2 = mVar;
                a0Var2 = a0Var;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: o0.n
                    public final Object invoke(Object obj, Object obj2) {
                        return s.t(textFieldValue, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i11 |= 384;
        modifier2 = modifier;
        i12 = i10 & 8;
        if (i12 != 0) {
            if ((i8 & 3072) == 0) {
                z9 = z6;
                if (composerD.w(z9)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i11 |= i13;
            }
            i14 = i10 & 16;
            if (i14 != 0) {
                if ((i8 & 24576) == 0) {
                    z10 = z7;
                    if (composerD.w(z10)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i11 |= i15;
                }
                i16 = i10 & 32;
                if (i16 != 0) {
                    i11 |= 196608;
                    textStyleA = textStyle;
                } else {
                    textStyleA = textStyle;
                    if ((i8 & 196608) == 0) {
                        if (composerD.changed(textStyleA)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i11 |= i17;
                    }
                }
                i18 = i10 & 64;
                if (i18 != 0) {
                    i11 |= 1572864;
                    keyboardOptionsA = keyboardOptions;
                } else {
                    keyboardOptionsA = keyboardOptions;
                    if ((i8 & 1572864) == 0) {
                        if (composerD.changed(keyboardOptionsA)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i11 |= i19;
                    }
                }
                i20 = i10 & 128;
                if (i20 != 0) {
                    i11 |= 12582912;
                    m2Var2 = m2Var;
                } else {
                    m2Var2 = m2Var;
                    if ((i8 & 12582912) == 0) {
                        if (composerD.changed(m2Var2)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i11 |= i21;
                    }
                }
                i22 = i10 & 256;
                if (i22 != 0) {
                    i11 |= 100663296;
                } else if ((i8 & 100663296) == 0) {
                    if (composerD.w(z8)) {
                        i23 = 67108864;
                    } else {
                        i23 = 33554432;
                    }
                    i11 |= i23;
                }
                if ((i8 & 805306368) != 0) {
                    i11 |= ((i10 & 512) == 0 || !composerD.z(i6)) ? 268435456 : 536870912;
                }
                i24 = i10 & 1024;
                if (i24 != 0) {
                    i25 = i9 | 6;
                } else if ((i9 & 6) == 0) {
                    if (composerD.z(i7)) {
                        i26 = 4;
                    } else {
                        i26 = 2;
                    }
                    i25 = i9 | i26;
                } else {
                    i25 = i9;
                }
                i27 = i10 & 2048;
                if (i27 != 0) {
                    i25 |= 48;
                } else if ((i9 & 48) != 0) {
                    if (composerD.changed(e1Var)) {
                        i28 = 32;
                    } else {
                        i28 = 16;
                    }
                    i25 |= i28;
                }
                i29 = i25;
                i30 = i10 & 4096;
                if (i30 != 0) {
                    i31 = i29 | 384;
                } else if ((i9 & 384) == 0) {
                    if (composerD.R(function2)) {
                        i32 = 256;
                    } else {
                        i32 = 128;
                    }
                    i31 = i29 | i32;
                } else {
                    i31 = i29;
                }
                i33 = i10 & 8192;
                if (i33 != 0) {
                    i35 = i31 | 3072;
                } else {
                    i34 = i31;
                    if ((i9 & 3072) == 0) {
                        i35 = i34 | (composerD.changed(mVar) ? 2048 : 1024);
                    } else {
                        i35 = i34;
                    }
                }
                i36 = i10 & 16384;
                if (i36 != 0) {
                    i37 = i35;
                    if ((i9 & 24576) == 0) {
                        i37 |= composerD.changed(a0Var) ? 16384 : 8192;
                    }
                    i38 = i10 & 32768;
                    if (i38 != 0) {
                        i37 |= 196608;
                    } else if ((i9 & 196608) == 0) {
                        i37 |= composerD.R(function3) ? 131072 : 65536;
                    }
                    i39 = i37;
                    if ((i11 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (composerD.g(z11, i11 & 1)) {
                        composerD.S();
                        if ((i8 & 1) != 0) {
                            if (i46 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                z9 = true;
                            }
                            if (i14 != 0) {
                                z10 = false;
                            }
                            if (i16 != 0) {
                                textStyleA = TextStyle.INSTANCE.a();
                            }
                            if (i18 != 0) {
                                keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                            }
                            if (i20 != 0) {
                                m2VarA = m2.INSTANCE.a();
                            } else {
                                m2VarA = m2Var2;
                            }
                            if (i22 != 0) {
                                z15 = false;
                            } else {
                                z15 = z8;
                            }
                            if ((i10 & 512) != 0) {
                                if (z15) {
                                    i42 = 1;
                                } else {
                                    i42 = Integer.MAX_VALUE;
                                }
                                i11 &= -1879048193;
                            } else {
                                i42 = i6;
                            }
                            if (i24 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i7;
                            }
                            if (i27 != 0) {
                                e1VarC = e1.INSTANCE.c();
                            } else {
                                e1VarC = e1Var;
                            }
                            m2Var4 = m2VarA;
                            if (i30 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new Function1() { // from class: o0.l
                                        public final Object invoke(Object obj) {
                                            return s.r((TextLayoutResult) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function6 = (Function1) objO;
                            } else {
                                function6 = function2;
                            }
                            if (i33 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            Function1<? super TextLayoutResult, Unit> function1119 = function6;
                            if (i36 != 0) {
                                solidColor = new SolidColor(i0.INSTANCE.a(), null);
                            } else {
                                solidColor = a0Var;
                            }
                            if (i38 != 0) {
                                boolean z21111 = z10;
                                function3A = s0.f20410a.a();
                                z16 = z21111;
                            } else {
                                z16 = z10;
                                function3A = function3;
                            }
                            z17 = z9;
                            function7 = function1119;
                        } else {
                            if (i46 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i12 != 0) {
                                z9 = true;
                            }
                            if (i14 != 0) {
                                z10 = false;
                            }
                            if (i16 != 0) {
                                textStyleA = TextStyle.INSTANCE.a();
                            }
                            if (i18 != 0) {
                                keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                            }
                            if (i20 != 0) {
                                m2VarA = m2.INSTANCE.a();
                            } else {
                                m2VarA = m2Var2;
                            }
                            if (i22 != 0) {
                                z15 = false;
                            } else {
                                z15 = z8;
                            }
                            if ((i10 & 512) != 0) {
                                if (z15) {
                                    i42 = 1;
                                } else {
                                    i42 = Integer.MAX_VALUE;
                                }
                                i11 &= -1879048193;
                            } else {
                                i42 = i6;
                            }
                            if (i24 != 0) {
                                i43 = 1;
                            } else {
                                i43 = i7;
                            }
                            if (i27 != 0) {
                                e1VarC = e1.INSTANCE.c();
                            } else {
                                e1VarC = e1Var;
                            }
                            m2Var4 = m2VarA;
                            if (i30 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new Function1() { // from class: o0.l
                                        public final Object invoke(Object obj) {
                                            return s.r((TextLayoutResult) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function6 = (Function1) objO;
                            } else {
                                function6 = function2;
                            }
                            if (i33 != 0) {
                                mVar3 = null;
                            } else {
                                mVar3 = mVar;
                            }
                            Function1<? super TextLayoutResult, Unit> function11110 = function6;
                            if (i36 != 0) {
                                solidColor = new SolidColor(i0.INSTANCE.a(), null);
                            } else {
                                solidColor = a0Var;
                            }
                            if (i38 != 0) {
                                boolean z21112 = z10;
                                function3A = s0.f20410a.a();
                                z16 = z21112;
                            } else {
                                z16 = z10;
                                function3A = function3;
                            }
                            z17 = z9;
                            function7 = function11110;
                        }
                        composerD.J();
                        e1 e1Var11 = e1VarC;
                        if (d.P()) {
                            d.Y(-971111025, i11, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:894)");
                        }
                        Modifier modifier12 = modifier2;
                        Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function11111 = function3A;
                        ImeOptions imeOptionsI9 = keyboardOptionsA.i(z15);
                        boolean z21113 = !z15;
                        a0 a0Var11 = solidColor;
                        if (z15) {
                            i44 = 1;
                        } else {
                            i44 = i43;
                        }
                        m mVar12 = mVar3;
                        if (z15) {
                            i45 = 1;
                        } else {
                            i45 = i42;
                        }
                        KeyboardOptions keyboardOptions11 = keyboardOptionsA;
                        if ((i11 & 14) == 4) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        z19 = z18 | ((i11 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                        objO2 = composerD.O();
                        if (z19) {
                            objO2 = new Function1() { // from class: o0.m
                                public final Object invoke(Object obj) {
                                    return s.s(textFieldValue, function1, (TextFieldValue) obj);
                                }
                            };
                            composerD.I(objO2);
                        } else {
                            objO2 = new Function1() { // from class: o0.m
                                public final Object invoke(Object obj) {
                                    return s.s(textFieldValue, function1, (TextFieldValue) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        int i41111 = i39 << 9;
                        int i41112 = ((i11 >> 6) & 7168) | (i11 & 910) | (i41111 & 57344) | (i41111 & 458752) | (i41111 & 3670016) | (i41111 & 29360128);
                        int i41113 = (i11 & 7168) | ((i11 >> 15) & 896) | (57344 & i11) | (i39 & 458752);
                        composer2 = composerD;
                        TextStyle textStyle11 = textStyleA;
                        boolean z21114 = z15;
                        Function1<? super TextLayoutResult, Unit> function11112 = function7;
                        r1.q(textFieldValue, (Function1) objO2, modifier12, textStyle11, e1Var11, function11112, mVar12, a0Var11, z21113, i45, i44, imeOptionsI9, m2Var4, z17, z16, function11111, null, composer2, i41112, i41113, 65536);
                        if (d.P()) {
                            d.X();
                        }
                        m2Var3 = m2Var4;
                        function4 = function11111;
                        i40 = i42;
                        i41 = i43;
                        z14 = z21114;
                        e1Var2 = e1Var11;
                        a0Var2 = a0Var11;
                        z12 = z17;
                        keyboardOptions2 = keyboardOptions11;
                        function5 = function11112;
                        z13 = z16;
                        mVar2 = mVar12;
                        textStyle2 = textStyle11;
                        modifier3 = modifier12;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        i40 = i6;
                        e1Var2 = e1Var;
                        function4 = function3;
                        z12 = z9;
                        m2Var3 = m2Var2;
                        z13 = z10;
                        textStyle2 = textStyleA;
                        keyboardOptions2 = keyboardOptionsA;
                        modifier3 = modifier2;
                        z14 = z8;
                        i41 = i7;
                        function5 = function2;
                        mVar2 = mVar;
                        a0Var2 = a0Var;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: o0.n
                            public final Object invoke(Object obj, Object obj2) {
                                return s.t(textFieldValue, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i37 = i35 | 24576;
                i38 = i10 & 32768;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i9 & 196608) == 0) {
                    i37 |= composerD.R(function3) ? 131072 : 65536;
                }
                i39 = i37;
                if ((i11 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (composerD.g(z11, i11 & 1)) {
                    composerD.S();
                    if ((i8 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        m2Var4 = m2VarA;
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.l
                                    public final Object invoke(Object obj) {
                                        return s.r((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        Function1<? super TextLayoutResult, Unit> function11113 = function6;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            boolean z21115 = z10;
                            function3A = s0.f20410a.a();
                            z16 = z21115;
                        } else {
                            z16 = z10;
                            function3A = function3;
                        }
                        z17 = z9;
                        function7 = function11113;
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        m2Var4 = m2VarA;
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.l
                                    public final Object invoke(Object obj) {
                                        return s.r((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        Function1<? super TextLayoutResult, Unit> function11114 = function6;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            boolean z21116 = z10;
                            function3A = s0.f20410a.a();
                            z16 = z21116;
                        } else {
                            z16 = z10;
                            function3A = function3;
                        }
                        z17 = z9;
                        function7 = function11114;
                    }
                    composerD.J();
                    e1 e1Var12 = e1VarC;
                    if (d.P()) {
                        d.Y(-971111025, i11, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:894)");
                    }
                    Modifier modifier13 = modifier2;
                    Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function11115 = function3A;
                    ImeOptions imeOptionsI10 = keyboardOptionsA.i(z15);
                    boolean z21117 = !z15;
                    a0 a0Var12 = solidColor;
                    if (z15) {
                        i44 = 1;
                    } else {
                        i44 = i43;
                    }
                    m mVar13 = mVar3;
                    if (z15) {
                        i45 = 1;
                    } else {
                        i45 = i42;
                    }
                    KeyboardOptions keyboardOptions12 = keyboardOptionsA;
                    if ((i11 & 14) == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    z19 = z18 | ((i11 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                    objO2 = composerD.O();
                    if (z19) {
                        objO2 = new Function1() { // from class: o0.m
                            public final Object invoke(Object obj) {
                                return s.s(textFieldValue, function1, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: o0.m
                            public final Object invoke(Object obj) {
                                return s.s(textFieldValue, function1, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    int i41114 = i39 << 9;
                    int i41115 = ((i11 >> 6) & 7168) | (i11 & 910) | (i41114 & 57344) | (i41114 & 458752) | (i41114 & 3670016) | (i41114 & 29360128);
                    int i41116 = (i11 & 7168) | ((i11 >> 15) & 896) | (57344 & i11) | (i39 & 458752);
                    composer2 = composerD;
                    TextStyle textStyle12 = textStyleA;
                    boolean z21118 = z15;
                    Function1<? super TextLayoutResult, Unit> function11116 = function7;
                    r1.q(textFieldValue, (Function1) objO2, modifier13, textStyle12, e1Var12, function11116, mVar13, a0Var12, z21117, i45, i44, imeOptionsI10, m2Var4, z17, z16, function11115, null, composer2, i41115, i41116, 65536);
                    if (d.P()) {
                        d.X();
                    }
                    m2Var3 = m2Var4;
                    function4 = function11115;
                    i40 = i42;
                    i41 = i43;
                    z14 = z21118;
                    e1Var2 = e1Var12;
                    a0Var2 = a0Var12;
                    z12 = z17;
                    keyboardOptions2 = keyboardOptions12;
                    function5 = function11116;
                    z13 = z16;
                    mVar2 = mVar13;
                    textStyle2 = textStyle12;
                    modifier3 = modifier13;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    i40 = i6;
                    e1Var2 = e1Var;
                    function4 = function3;
                    z12 = z9;
                    m2Var3 = m2Var2;
                    z13 = z10;
                    textStyle2 = textStyleA;
                    keyboardOptions2 = keyboardOptionsA;
                    modifier3 = modifier2;
                    z14 = z8;
                    i41 = i7;
                    function5 = function2;
                    mVar2 = mVar;
                    a0Var2 = a0Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: o0.n
                        public final Object invoke(Object obj, Object obj2) {
                            return s.t(textFieldValue, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i11 |= 24576;
            z10 = z7;
            i16 = i10 & 32;
            if (i16 != 0) {
                i11 |= 196608;
                textStyleA = textStyle;
            } else {
                textStyleA = textStyle;
                if ((i8 & 196608) == 0) {
                    if (composerD.changed(textStyleA)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i11 |= i17;
                }
            }
            i18 = i10 & 64;
            if (i18 != 0) {
                i11 |= 1572864;
                keyboardOptionsA = keyboardOptions;
            } else {
                keyboardOptionsA = keyboardOptions;
                if ((i8 & 1572864) == 0) {
                    if (composerD.changed(keyboardOptionsA)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i11 |= i19;
                }
            }
            i20 = i10 & 128;
            if (i20 != 0) {
                i11 |= 12582912;
                m2Var2 = m2Var;
            } else {
                m2Var2 = m2Var;
                if ((i8 & 12582912) == 0) {
                    if (composerD.changed(m2Var2)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i11 |= i21;
                }
            }
            i22 = i10 & 256;
            if (i22 != 0) {
                i11 |= 100663296;
            } else if ((i8 & 100663296) == 0) {
                if (composerD.w(z8)) {
                    i23 = 67108864;
                } else {
                    i23 = 33554432;
                }
                i11 |= i23;
            }
            if ((i8 & 805306368) != 0) {
                i11 |= ((i10 & 512) == 0 || !composerD.z(i6)) ? 268435456 : 536870912;
            }
            i24 = i10 & 1024;
            if (i24 != 0) {
                i25 = i9 | 6;
            } else if ((i9 & 6) == 0) {
                if (composerD.z(i7)) {
                    i26 = 4;
                } else {
                    i26 = 2;
                }
                i25 = i9 | i26;
            } else {
                i25 = i9;
            }
            i27 = i10 & 2048;
            if (i27 != 0) {
                i25 |= 48;
            } else if ((i9 & 48) != 0) {
                if (composerD.changed(e1Var)) {
                    i28 = 32;
                } else {
                    i28 = 16;
                }
                i25 |= i28;
            }
            i29 = i25;
            i30 = i10 & 4096;
            if (i30 != 0) {
                i31 = i29 | 384;
            } else if ((i9 & 384) == 0) {
                if (composerD.R(function2)) {
                    i32 = 256;
                } else {
                    i32 = 128;
                }
                i31 = i29 | i32;
            } else {
                i31 = i29;
            }
            i33 = i10 & 8192;
            if (i33 != 0) {
                i35 = i31 | 3072;
            } else {
                i34 = i31;
                if ((i9 & 3072) == 0) {
                    i35 = i34 | (composerD.changed(mVar) ? 2048 : 1024);
                } else {
                    i35 = i34;
                }
            }
            i36 = i10 & 16384;
            if (i36 != 0) {
                i37 = i35;
                if ((i9 & 24576) == 0) {
                    i37 |= composerD.changed(a0Var) ? 16384 : 8192;
                }
                i38 = i10 & 32768;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i9 & 196608) == 0) {
                    i37 |= composerD.R(function3) ? 131072 : 65536;
                }
                i39 = i37;
                if ((i11 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (composerD.g(z11, i11 & 1)) {
                    composerD.S();
                    if ((i8 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        m2Var4 = m2VarA;
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.l
                                    public final Object invoke(Object obj) {
                                        return s.r((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        Function1<? super TextLayoutResult, Unit> function11117 = function6;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            boolean z21119 = z10;
                            function3A = s0.f20410a.a();
                            z16 = z21119;
                        } else {
                            z16 = z10;
                            function3A = function3;
                        }
                        z17 = z9;
                        function7 = function11117;
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        m2Var4 = m2VarA;
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.l
                                    public final Object invoke(Object obj) {
                                        return s.r((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        Function1<? super TextLayoutResult, Unit> function11118 = function6;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            boolean z211110 = z10;
                            function3A = s0.f20410a.a();
                            z16 = z211110;
                        } else {
                            z16 = z10;
                            function3A = function3;
                        }
                        z17 = z9;
                        function7 = function11118;
                    }
                    composerD.J();
                    e1 e1Var13 = e1VarC;
                    if (d.P()) {
                        d.Y(-971111025, i11, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:894)");
                    }
                    Modifier modifier14 = modifier2;
                    Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function11119 = function3A;
                    ImeOptions imeOptionsI11 = keyboardOptionsA.i(z15);
                    boolean z211111 = !z15;
                    a0 a0Var13 = solidColor;
                    if (z15) {
                        i44 = 1;
                    } else {
                        i44 = i43;
                    }
                    m mVar14 = mVar3;
                    if (z15) {
                        i45 = 1;
                    } else {
                        i45 = i42;
                    }
                    KeyboardOptions keyboardOptions13 = keyboardOptionsA;
                    if ((i11 & 14) == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    z19 = z18 | ((i11 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                    objO2 = composerD.O();
                    if (z19) {
                        objO2 = new Function1() { // from class: o0.m
                            public final Object invoke(Object obj) {
                                return s.s(textFieldValue, function1, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: o0.m
                            public final Object invoke(Object obj) {
                                return s.s(textFieldValue, function1, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    int i41117 = i39 << 9;
                    int i41118 = ((i11 >> 6) & 7168) | (i11 & 910) | (i41117 & 57344) | (i41117 & 458752) | (i41117 & 3670016) | (i41117 & 29360128);
                    int i41119 = (i11 & 7168) | ((i11 >> 15) & 896) | (57344 & i11) | (i39 & 458752);
                    composer2 = composerD;
                    TextStyle textStyle13 = textStyleA;
                    boolean z211112 = z15;
                    Function1<? super TextLayoutResult, Unit> function111110 = function7;
                    r1.q(textFieldValue, (Function1) objO2, modifier14, textStyle13, e1Var13, function111110, mVar14, a0Var13, z211111, i45, i44, imeOptionsI11, m2Var4, z17, z16, function11119, null, composer2, i41118, i41119, 65536);
                    if (d.P()) {
                        d.X();
                    }
                    m2Var3 = m2Var4;
                    function4 = function11119;
                    i40 = i42;
                    i41 = i43;
                    z14 = z211112;
                    e1Var2 = e1Var13;
                    a0Var2 = a0Var13;
                    z12 = z17;
                    keyboardOptions2 = keyboardOptions13;
                    function5 = function111110;
                    z13 = z16;
                    mVar2 = mVar14;
                    textStyle2 = textStyle13;
                    modifier3 = modifier14;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    i40 = i6;
                    e1Var2 = e1Var;
                    function4 = function3;
                    z12 = z9;
                    m2Var3 = m2Var2;
                    z13 = z10;
                    textStyle2 = textStyleA;
                    keyboardOptions2 = keyboardOptionsA;
                    modifier3 = modifier2;
                    z14 = z8;
                    i41 = i7;
                    function5 = function2;
                    mVar2 = mVar;
                    a0Var2 = a0Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: o0.n
                        public final Object invoke(Object obj, Object obj2) {
                            return s.t(textFieldValue, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i37 = i35 | 24576;
            i38 = i10 & 32768;
            if (i38 != 0) {
                i37 |= 196608;
            } else if ((i9 & 196608) == 0) {
                i37 |= composerD.R(function3) ? 131072 : 65536;
            }
            i39 = i37;
            if ((i11 & 306783379) == 306783378) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (composerD.g(z11, i11 & 1)) {
                composerD.S();
                if ((i8 & 1) != 0) {
                    if (i46 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z9 = true;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    }
                    if (i16 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    }
                    if (i18 != 0) {
                        keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                    }
                    if (i20 != 0) {
                        m2VarA = m2.INSTANCE.a();
                    } else {
                        m2VarA = m2Var2;
                    }
                    if (i22 != 0) {
                        z15 = false;
                    } else {
                        z15 = z8;
                    }
                    if ((i10 & 512) != 0) {
                        if (z15) {
                            i42 = 1;
                        } else {
                            i42 = Integer.MAX_VALUE;
                        }
                        i11 &= -1879048193;
                    } else {
                        i42 = i6;
                    }
                    if (i24 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i7;
                    }
                    if (i27 != 0) {
                        e1VarC = e1.INSTANCE.c();
                    } else {
                        e1VarC = e1Var;
                    }
                    m2Var4 = m2VarA;
                    if (i30 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new Function1() { // from class: o0.l
                                public final Object invoke(Object obj) {
                                    return s.r((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function2;
                    }
                    if (i33 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    Function1<? super TextLayoutResult, Unit> function111111 = function6;
                    if (i36 != 0) {
                        solidColor = new SolidColor(i0.INSTANCE.a(), null);
                    } else {
                        solidColor = a0Var;
                    }
                    if (i38 != 0) {
                        boolean z211113 = z10;
                        function3A = s0.f20410a.a();
                        z16 = z211113;
                    } else {
                        z16 = z10;
                        function3A = function3;
                    }
                    z17 = z9;
                    function7 = function111111;
                } else {
                    if (i46 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z9 = true;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    }
                    if (i16 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    }
                    if (i18 != 0) {
                        keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                    }
                    if (i20 != 0) {
                        m2VarA = m2.INSTANCE.a();
                    } else {
                        m2VarA = m2Var2;
                    }
                    if (i22 != 0) {
                        z15 = false;
                    } else {
                        z15 = z8;
                    }
                    if ((i10 & 512) != 0) {
                        if (z15) {
                            i42 = 1;
                        } else {
                            i42 = Integer.MAX_VALUE;
                        }
                        i11 &= -1879048193;
                    } else {
                        i42 = i6;
                    }
                    if (i24 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i7;
                    }
                    if (i27 != 0) {
                        e1VarC = e1.INSTANCE.c();
                    } else {
                        e1VarC = e1Var;
                    }
                    m2Var4 = m2VarA;
                    if (i30 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new Function1() { // from class: o0.l
                                public final Object invoke(Object obj) {
                                    return s.r((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function2;
                    }
                    if (i33 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    Function1<? super TextLayoutResult, Unit> function111112 = function6;
                    if (i36 != 0) {
                        solidColor = new SolidColor(i0.INSTANCE.a(), null);
                    } else {
                        solidColor = a0Var;
                    }
                    if (i38 != 0) {
                        boolean z211114 = z10;
                        function3A = s0.f20410a.a();
                        z16 = z211114;
                    } else {
                        z16 = z10;
                        function3A = function3;
                    }
                    z17 = z9;
                    function7 = function111112;
                }
                composerD.J();
                e1 e1Var14 = e1VarC;
                if (d.P()) {
                    d.Y(-971111025, i11, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:894)");
                }
                Modifier modifier15 = modifier2;
                Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function111113 = function3A;
                ImeOptions imeOptionsI12 = keyboardOptionsA.i(z15);
                boolean z211115 = !z15;
                a0 a0Var14 = solidColor;
                if (z15) {
                    i44 = 1;
                } else {
                    i44 = i43;
                }
                m mVar15 = mVar3;
                if (z15) {
                    i45 = 1;
                } else {
                    i45 = i42;
                }
                KeyboardOptions keyboardOptions14 = keyboardOptionsA;
                if ((i11 & 14) == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                z19 = z18 | ((i11 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                objO2 = composerD.O();
                if (z19) {
                    objO2 = new Function1() { // from class: o0.m
                        public final Object invoke(Object obj) {
                            return s.s(textFieldValue, function1, (TextFieldValue) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: o0.m
                        public final Object invoke(Object obj) {
                            return s.s(textFieldValue, function1, (TextFieldValue) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                int i411110 = i39 << 9;
                int i411111 = ((i11 >> 6) & 7168) | (i11 & 910) | (i411110 & 57344) | (i411110 & 458752) | (i411110 & 3670016) | (i411110 & 29360128);
                int i411112 = (i11 & 7168) | ((i11 >> 15) & 896) | (57344 & i11) | (i39 & 458752);
                composer2 = composerD;
                TextStyle textStyle14 = textStyleA;
                boolean z211116 = z15;
                Function1<? super TextLayoutResult, Unit> function111114 = function7;
                r1.q(textFieldValue, (Function1) objO2, modifier15, textStyle14, e1Var14, function111114, mVar15, a0Var14, z211115, i45, i44, imeOptionsI12, m2Var4, z17, z16, function111113, null, composer2, i411111, i411112, 65536);
                if (d.P()) {
                    d.X();
                }
                m2Var3 = m2Var4;
                function4 = function111113;
                i40 = i42;
                i41 = i43;
                z14 = z211116;
                e1Var2 = e1Var14;
                a0Var2 = a0Var14;
                z12 = z17;
                keyboardOptions2 = keyboardOptions14;
                function5 = function111114;
                z13 = z16;
                mVar2 = mVar15;
                textStyle2 = textStyle14;
                modifier3 = modifier15;
            } else {
                composer2 = composerD;
                composer2.r();
                i40 = i6;
                e1Var2 = e1Var;
                function4 = function3;
                z12 = z9;
                m2Var3 = m2Var2;
                z13 = z10;
                textStyle2 = textStyleA;
                keyboardOptions2 = keyboardOptionsA;
                modifier3 = modifier2;
                z14 = z8;
                i41 = i7;
                function5 = function2;
                mVar2 = mVar;
                a0Var2 = a0Var;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: o0.n
                    public final Object invoke(Object obj, Object obj2) {
                        return s.t(textFieldValue, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i11 |= 3072;
        z9 = z6;
        i14 = i10 & 16;
        if (i14 != 0) {
            if ((i8 & 24576) == 0) {
                z10 = z7;
                if (composerD.w(z10)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i11 |= i15;
            }
            i16 = i10 & 32;
            if (i16 != 0) {
                i11 |= 196608;
                textStyleA = textStyle;
            } else {
                textStyleA = textStyle;
                if ((i8 & 196608) == 0) {
                    if (composerD.changed(textStyleA)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i11 |= i17;
                }
            }
            i18 = i10 & 64;
            if (i18 != 0) {
                i11 |= 1572864;
                keyboardOptionsA = keyboardOptions;
            } else {
                keyboardOptionsA = keyboardOptions;
                if ((i8 & 1572864) == 0) {
                    if (composerD.changed(keyboardOptionsA)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i11 |= i19;
                }
            }
            i20 = i10 & 128;
            if (i20 != 0) {
                i11 |= 12582912;
                m2Var2 = m2Var;
            } else {
                m2Var2 = m2Var;
                if ((i8 & 12582912) == 0) {
                    if (composerD.changed(m2Var2)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i11 |= i21;
                }
            }
            i22 = i10 & 256;
            if (i22 != 0) {
                i11 |= 100663296;
            } else if ((i8 & 100663296) == 0) {
                if (composerD.w(z8)) {
                    i23 = 67108864;
                } else {
                    i23 = 33554432;
                }
                i11 |= i23;
            }
            if ((i8 & 805306368) != 0) {
                i11 |= ((i10 & 512) == 0 || !composerD.z(i6)) ? 268435456 : 536870912;
            }
            i24 = i10 & 1024;
            if (i24 != 0) {
                i25 = i9 | 6;
            } else if ((i9 & 6) == 0) {
                if (composerD.z(i7)) {
                    i26 = 4;
                } else {
                    i26 = 2;
                }
                i25 = i9 | i26;
            } else {
                i25 = i9;
            }
            i27 = i10 & 2048;
            if (i27 != 0) {
                i25 |= 48;
            } else if ((i9 & 48) != 0) {
                if (composerD.changed(e1Var)) {
                    i28 = 32;
                } else {
                    i28 = 16;
                }
                i25 |= i28;
            }
            i29 = i25;
            i30 = i10 & 4096;
            if (i30 != 0) {
                i31 = i29 | 384;
            } else if ((i9 & 384) == 0) {
                if (composerD.R(function2)) {
                    i32 = 256;
                } else {
                    i32 = 128;
                }
                i31 = i29 | i32;
            } else {
                i31 = i29;
            }
            i33 = i10 & 8192;
            if (i33 != 0) {
                i35 = i31 | 3072;
            } else {
                i34 = i31;
                if ((i9 & 3072) == 0) {
                    i35 = i34 | (composerD.changed(mVar) ? 2048 : 1024);
                } else {
                    i35 = i34;
                }
            }
            i36 = i10 & 16384;
            if (i36 != 0) {
                i37 = i35;
                if ((i9 & 24576) == 0) {
                    i37 |= composerD.changed(a0Var) ? 16384 : 8192;
                }
                i38 = i10 & 32768;
                if (i38 != 0) {
                    i37 |= 196608;
                } else if ((i9 & 196608) == 0) {
                    i37 |= composerD.R(function3) ? 131072 : 65536;
                }
                i39 = i37;
                if ((i11 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (composerD.g(z11, i11 & 1)) {
                    composerD.S();
                    if ((i8 & 1) != 0) {
                        if (i46 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        m2Var4 = m2VarA;
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.l
                                    public final Object invoke(Object obj) {
                                        return s.r((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        Function1<? super TextLayoutResult, Unit> function111115 = function6;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            boolean z211117 = z10;
                            function3A = s0.f20410a.a();
                            z16 = z211117;
                        } else {
                            z16 = z10;
                            function3A = function3;
                        }
                        z17 = z9;
                        function7 = function111115;
                    } else {
                        if (i46 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        }
                        if (i14 != 0) {
                            z10 = false;
                        }
                        if (i16 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        }
                        if (i18 != 0) {
                            keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                        }
                        if (i20 != 0) {
                            m2VarA = m2.INSTANCE.a();
                        } else {
                            m2VarA = m2Var2;
                        }
                        if (i22 != 0) {
                            z15 = false;
                        } else {
                            z15 = z8;
                        }
                        if ((i10 & 512) != 0) {
                            if (z15) {
                                i42 = 1;
                            } else {
                                i42 = Integer.MAX_VALUE;
                            }
                            i11 &= -1879048193;
                        } else {
                            i42 = i6;
                        }
                        if (i24 != 0) {
                            i43 = 1;
                        } else {
                            i43 = i7;
                        }
                        if (i27 != 0) {
                            e1VarC = e1.INSTANCE.c();
                        } else {
                            e1VarC = e1Var;
                        }
                        m2Var4 = m2VarA;
                        if (i30 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: o0.l
                                    public final Object invoke(Object obj) {
                                        return s.r((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function6 = (Function1) objO;
                        } else {
                            function6 = function2;
                        }
                        if (i33 != 0) {
                            mVar3 = null;
                        } else {
                            mVar3 = mVar;
                        }
                        Function1<? super TextLayoutResult, Unit> function111116 = function6;
                        if (i36 != 0) {
                            solidColor = new SolidColor(i0.INSTANCE.a(), null);
                        } else {
                            solidColor = a0Var;
                        }
                        if (i38 != 0) {
                            boolean z211118 = z10;
                            function3A = s0.f20410a.a();
                            z16 = z211118;
                        } else {
                            z16 = z10;
                            function3A = function3;
                        }
                        z17 = z9;
                        function7 = function111116;
                    }
                    composerD.J();
                    e1 e1Var15 = e1VarC;
                    if (d.P()) {
                        d.Y(-971111025, i11, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:894)");
                    }
                    Modifier modifier16 = modifier2;
                    Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function111117 = function3A;
                    ImeOptions imeOptionsI13 = keyboardOptionsA.i(z15);
                    boolean z211119 = !z15;
                    a0 a0Var15 = solidColor;
                    if (z15) {
                        i44 = 1;
                    } else {
                        i44 = i43;
                    }
                    m mVar16 = mVar3;
                    if (z15) {
                        i45 = 1;
                    } else {
                        i45 = i42;
                    }
                    KeyboardOptions keyboardOptions15 = keyboardOptionsA;
                    if ((i11 & 14) == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    z19 = z18 | ((i11 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                    objO2 = composerD.O();
                    if (z19) {
                        objO2 = new Function1() { // from class: o0.m
                            public final Object invoke(Object obj) {
                                return s.s(textFieldValue, function1, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: o0.m
                            public final Object invoke(Object obj) {
                                return s.s(textFieldValue, function1, (TextFieldValue) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    int i411113 = i39 << 9;
                    int i411114 = ((i11 >> 6) & 7168) | (i11 & 910) | (i411113 & 57344) | (i411113 & 458752) | (i411113 & 3670016) | (i411113 & 29360128);
                    int i411115 = (i11 & 7168) | ((i11 >> 15) & 896) | (57344 & i11) | (i39 & 458752);
                    composer2 = composerD;
                    TextStyle textStyle15 = textStyleA;
                    boolean z2111110 = z15;
                    Function1<? super TextLayoutResult, Unit> function111118 = function7;
                    r1.q(textFieldValue, (Function1) objO2, modifier16, textStyle15, e1Var15, function111118, mVar16, a0Var15, z211119, i45, i44, imeOptionsI13, m2Var4, z17, z16, function111117, null, composer2, i411114, i411115, 65536);
                    if (d.P()) {
                        d.X();
                    }
                    m2Var3 = m2Var4;
                    function4 = function111117;
                    i40 = i42;
                    i41 = i43;
                    z14 = z2111110;
                    e1Var2 = e1Var15;
                    a0Var2 = a0Var15;
                    z12 = z17;
                    keyboardOptions2 = keyboardOptions15;
                    function5 = function111118;
                    z13 = z16;
                    mVar2 = mVar16;
                    textStyle2 = textStyle15;
                    modifier3 = modifier16;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    i40 = i6;
                    e1Var2 = e1Var;
                    function4 = function3;
                    z12 = z9;
                    m2Var3 = m2Var2;
                    z13 = z10;
                    textStyle2 = textStyleA;
                    keyboardOptions2 = keyboardOptionsA;
                    modifier3 = modifier2;
                    z14 = z8;
                    i41 = i7;
                    function5 = function2;
                    mVar2 = mVar;
                    a0Var2 = a0Var;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: o0.n
                        public final Object invoke(Object obj, Object obj2) {
                            return s.t(textFieldValue, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i37 = i35 | 24576;
            i38 = i10 & 32768;
            if (i38 != 0) {
                i37 |= 196608;
            } else if ((i9 & 196608) == 0) {
                i37 |= composerD.R(function3) ? 131072 : 65536;
            }
            i39 = i37;
            if ((i11 & 306783379) == 306783378) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (composerD.g(z11, i11 & 1)) {
                composerD.S();
                if ((i8 & 1) != 0) {
                    if (i46 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z9 = true;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    }
                    if (i16 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    }
                    if (i18 != 0) {
                        keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                    }
                    if (i20 != 0) {
                        m2VarA = m2.INSTANCE.a();
                    } else {
                        m2VarA = m2Var2;
                    }
                    if (i22 != 0) {
                        z15 = false;
                    } else {
                        z15 = z8;
                    }
                    if ((i10 & 512) != 0) {
                        if (z15) {
                            i42 = 1;
                        } else {
                            i42 = Integer.MAX_VALUE;
                        }
                        i11 &= -1879048193;
                    } else {
                        i42 = i6;
                    }
                    if (i24 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i7;
                    }
                    if (i27 != 0) {
                        e1VarC = e1.INSTANCE.c();
                    } else {
                        e1VarC = e1Var;
                    }
                    m2Var4 = m2VarA;
                    if (i30 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new Function1() { // from class: o0.l
                                public final Object invoke(Object obj) {
                                    return s.r((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function2;
                    }
                    if (i33 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    Function1<? super TextLayoutResult, Unit> function111119 = function6;
                    if (i36 != 0) {
                        solidColor = new SolidColor(i0.INSTANCE.a(), null);
                    } else {
                        solidColor = a0Var;
                    }
                    if (i38 != 0) {
                        boolean z2111111 = z10;
                        function3A = s0.f20410a.a();
                        z16 = z2111111;
                    } else {
                        z16 = z10;
                        function3A = function3;
                    }
                    z17 = z9;
                    function7 = function111119;
                } else {
                    if (i46 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z9 = true;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    }
                    if (i16 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    }
                    if (i18 != 0) {
                        keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                    }
                    if (i20 != 0) {
                        m2VarA = m2.INSTANCE.a();
                    } else {
                        m2VarA = m2Var2;
                    }
                    if (i22 != 0) {
                        z15 = false;
                    } else {
                        z15 = z8;
                    }
                    if ((i10 & 512) != 0) {
                        if (z15) {
                            i42 = 1;
                        } else {
                            i42 = Integer.MAX_VALUE;
                        }
                        i11 &= -1879048193;
                    } else {
                        i42 = i6;
                    }
                    if (i24 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i7;
                    }
                    if (i27 != 0) {
                        e1VarC = e1.INSTANCE.c();
                    } else {
                        e1VarC = e1Var;
                    }
                    m2Var4 = m2VarA;
                    if (i30 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new Function1() { // from class: o0.l
                                public final Object invoke(Object obj) {
                                    return s.r((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function2;
                    }
                    if (i33 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    Function1<? super TextLayoutResult, Unit> function1111110 = function6;
                    if (i36 != 0) {
                        solidColor = new SolidColor(i0.INSTANCE.a(), null);
                    } else {
                        solidColor = a0Var;
                    }
                    if (i38 != 0) {
                        boolean z2111112 = z10;
                        function3A = s0.f20410a.a();
                        z16 = z2111112;
                    } else {
                        z16 = z10;
                        function3A = function3;
                    }
                    z17 = z9;
                    function7 = function1111110;
                }
                composerD.J();
                e1 e1Var16 = e1VarC;
                if (d.P()) {
                    d.Y(-971111025, i11, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:894)");
                }
                Modifier modifier17 = modifier2;
                Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function1111111 = function3A;
                ImeOptions imeOptionsI14 = keyboardOptionsA.i(z15);
                boolean z2111113 = !z15;
                a0 a0Var16 = solidColor;
                if (z15) {
                    i44 = 1;
                } else {
                    i44 = i43;
                }
                m mVar17 = mVar3;
                if (z15) {
                    i45 = 1;
                } else {
                    i45 = i42;
                }
                KeyboardOptions keyboardOptions16 = keyboardOptionsA;
                if ((i11 & 14) == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                z19 = z18 | ((i11 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                objO2 = composerD.O();
                if (z19) {
                    objO2 = new Function1() { // from class: o0.m
                        public final Object invoke(Object obj) {
                            return s.s(textFieldValue, function1, (TextFieldValue) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: o0.m
                        public final Object invoke(Object obj) {
                            return s.s(textFieldValue, function1, (TextFieldValue) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                int i411116 = i39 << 9;
                int i411117 = ((i11 >> 6) & 7168) | (i11 & 910) | (i411116 & 57344) | (i411116 & 458752) | (i411116 & 3670016) | (i411116 & 29360128);
                int i411118 = (i11 & 7168) | ((i11 >> 15) & 896) | (57344 & i11) | (i39 & 458752);
                composer2 = composerD;
                TextStyle textStyle16 = textStyleA;
                boolean z2111114 = z15;
                Function1<? super TextLayoutResult, Unit> function1111112 = function7;
                r1.q(textFieldValue, (Function1) objO2, modifier17, textStyle16, e1Var16, function1111112, mVar17, a0Var16, z2111113, i45, i44, imeOptionsI14, m2Var4, z17, z16, function1111111, null, composer2, i411117, i411118, 65536);
                if (d.P()) {
                    d.X();
                }
                m2Var3 = m2Var4;
                function4 = function1111111;
                i40 = i42;
                i41 = i43;
                z14 = z2111114;
                e1Var2 = e1Var16;
                a0Var2 = a0Var16;
                z12 = z17;
                keyboardOptions2 = keyboardOptions16;
                function5 = function1111112;
                z13 = z16;
                mVar2 = mVar17;
                textStyle2 = textStyle16;
                modifier3 = modifier17;
            } else {
                composer2 = composerD;
                composer2.r();
                i40 = i6;
                e1Var2 = e1Var;
                function4 = function3;
                z12 = z9;
                m2Var3 = m2Var2;
                z13 = z10;
                textStyle2 = textStyleA;
                keyboardOptions2 = keyboardOptionsA;
                modifier3 = modifier2;
                z14 = z8;
                i41 = i7;
                function5 = function2;
                mVar2 = mVar;
                a0Var2 = a0Var;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: o0.n
                    public final Object invoke(Object obj, Object obj2) {
                        return s.t(textFieldValue, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i11 |= 24576;
        z10 = z7;
        i16 = i10 & 32;
        if (i16 != 0) {
            i11 |= 196608;
            textStyleA = textStyle;
        } else {
            textStyleA = textStyle;
            if ((i8 & 196608) == 0) {
                if (composerD.changed(textStyleA)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i11 |= i17;
            }
        }
        i18 = i10 & 64;
        if (i18 != 0) {
            i11 |= 1572864;
            keyboardOptionsA = keyboardOptions;
        } else {
            keyboardOptionsA = keyboardOptions;
            if ((i8 & 1572864) == 0) {
                if (composerD.changed(keyboardOptionsA)) {
                    i19 = 1048576;
                } else {
                    i19 = 524288;
                }
                i11 |= i19;
            }
        }
        i20 = i10 & 128;
        if (i20 != 0) {
            i11 |= 12582912;
            m2Var2 = m2Var;
        } else {
            m2Var2 = m2Var;
            if ((i8 & 12582912) == 0) {
                if (composerD.changed(m2Var2)) {
                    i21 = 8388608;
                } else {
                    i21 = 4194304;
                }
                i11 |= i21;
            }
        }
        i22 = i10 & 256;
        if (i22 != 0) {
            i11 |= 100663296;
        } else if ((i8 & 100663296) == 0) {
            if (composerD.w(z8)) {
                i23 = 67108864;
            } else {
                i23 = 33554432;
            }
            i11 |= i23;
        }
        if ((i8 & 805306368) != 0) {
            i11 |= ((i10 & 512) == 0 || !composerD.z(i6)) ? 268435456 : 536870912;
        }
        i24 = i10 & 1024;
        if (i24 != 0) {
            i25 = i9 | 6;
        } else if ((i9 & 6) == 0) {
            if (composerD.z(i7)) {
                i26 = 4;
            } else {
                i26 = 2;
            }
            i25 = i9 | i26;
        } else {
            i25 = i9;
        }
        i27 = i10 & 2048;
        if (i27 != 0) {
            i25 |= 48;
        } else if ((i9 & 48) != 0) {
            if (composerD.changed(e1Var)) {
                i28 = 32;
            } else {
                i28 = 16;
            }
            i25 |= i28;
        }
        i29 = i25;
        i30 = i10 & 4096;
        if (i30 != 0) {
            i31 = i29 | 384;
        } else if ((i9 & 384) == 0) {
            if (composerD.R(function2)) {
                i32 = 256;
            } else {
                i32 = 128;
            }
            i31 = i29 | i32;
        } else {
            i31 = i29;
        }
        i33 = i10 & 8192;
        if (i33 != 0) {
            i35 = i31 | 3072;
        } else {
            i34 = i31;
            if ((i9 & 3072) == 0) {
                i35 = i34 | (composerD.changed(mVar) ? 2048 : 1024);
            } else {
                i35 = i34;
            }
        }
        i36 = i10 & 16384;
        if (i36 != 0) {
            i37 = i35;
            if ((i9 & 24576) == 0) {
                i37 |= composerD.changed(a0Var) ? 16384 : 8192;
            }
            i38 = i10 & 32768;
            if (i38 != 0) {
                i37 |= 196608;
            } else if ((i9 & 196608) == 0) {
                i37 |= composerD.R(function3) ? 131072 : 65536;
            }
            i39 = i37;
            if ((i11 & 306783379) == 306783378) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (composerD.g(z11, i11 & 1)) {
                composerD.S();
                if ((i8 & 1) != 0) {
                    if (i46 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z9 = true;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    }
                    if (i16 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    }
                    if (i18 != 0) {
                        keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                    }
                    if (i20 != 0) {
                        m2VarA = m2.INSTANCE.a();
                    } else {
                        m2VarA = m2Var2;
                    }
                    if (i22 != 0) {
                        z15 = false;
                    } else {
                        z15 = z8;
                    }
                    if ((i10 & 512) != 0) {
                        if (z15) {
                            i42 = 1;
                        } else {
                            i42 = Integer.MAX_VALUE;
                        }
                        i11 &= -1879048193;
                    } else {
                        i42 = i6;
                    }
                    if (i24 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i7;
                    }
                    if (i27 != 0) {
                        e1VarC = e1.INSTANCE.c();
                    } else {
                        e1VarC = e1Var;
                    }
                    m2Var4 = m2VarA;
                    if (i30 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new Function1() { // from class: o0.l
                                public final Object invoke(Object obj) {
                                    return s.r((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function2;
                    }
                    if (i33 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    Function1<? super TextLayoutResult, Unit> function1111113 = function6;
                    if (i36 != 0) {
                        solidColor = new SolidColor(i0.INSTANCE.a(), null);
                    } else {
                        solidColor = a0Var;
                    }
                    if (i38 != 0) {
                        boolean z2111115 = z10;
                        function3A = s0.f20410a.a();
                        z16 = z2111115;
                    } else {
                        z16 = z10;
                        function3A = function3;
                    }
                    z17 = z9;
                    function7 = function1111113;
                } else {
                    if (i46 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i12 != 0) {
                        z9 = true;
                    }
                    if (i14 != 0) {
                        z10 = false;
                    }
                    if (i16 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    }
                    if (i18 != 0) {
                        keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                    }
                    if (i20 != 0) {
                        m2VarA = m2.INSTANCE.a();
                    } else {
                        m2VarA = m2Var2;
                    }
                    if (i22 != 0) {
                        z15 = false;
                    } else {
                        z15 = z8;
                    }
                    if ((i10 & 512) != 0) {
                        if (z15) {
                            i42 = 1;
                        } else {
                            i42 = Integer.MAX_VALUE;
                        }
                        i11 &= -1879048193;
                    } else {
                        i42 = i6;
                    }
                    if (i24 != 0) {
                        i43 = 1;
                    } else {
                        i43 = i7;
                    }
                    if (i27 != 0) {
                        e1VarC = e1.INSTANCE.c();
                    } else {
                        e1VarC = e1Var;
                    }
                    m2Var4 = m2VarA;
                    if (i30 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new Function1() { // from class: o0.l
                                public final Object invoke(Object obj) {
                                    return s.r((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function6 = (Function1) objO;
                    } else {
                        function6 = function2;
                    }
                    if (i33 != 0) {
                        mVar3 = null;
                    } else {
                        mVar3 = mVar;
                    }
                    Function1<? super TextLayoutResult, Unit> function1111114 = function6;
                    if (i36 != 0) {
                        solidColor = new SolidColor(i0.INSTANCE.a(), null);
                    } else {
                        solidColor = a0Var;
                    }
                    if (i38 != 0) {
                        boolean z2111116 = z10;
                        function3A = s0.f20410a.a();
                        z16 = z2111116;
                    } else {
                        z16 = z10;
                        function3A = function3;
                    }
                    z17 = z9;
                    function7 = function1111114;
                }
                composerD.J();
                e1 e1Var17 = e1VarC;
                if (d.P()) {
                    d.Y(-971111025, i11, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:894)");
                }
                Modifier modifier18 = modifier2;
                Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function1111115 = function3A;
                ImeOptions imeOptionsI15 = keyboardOptionsA.i(z15);
                boolean z2111117 = !z15;
                a0 a0Var17 = solidColor;
                if (z15) {
                    i44 = 1;
                } else {
                    i44 = i43;
                }
                m mVar18 = mVar3;
                if (z15) {
                    i45 = 1;
                } else {
                    i45 = i42;
                }
                KeyboardOptions keyboardOptions17 = keyboardOptionsA;
                if ((i11 & 14) == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                z19 = z18 | ((i11 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
                objO2 = composerD.O();
                if (z19) {
                    objO2 = new Function1() { // from class: o0.m
                        public final Object invoke(Object obj) {
                            return s.s(textFieldValue, function1, (TextFieldValue) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: o0.m
                        public final Object invoke(Object obj) {
                            return s.s(textFieldValue, function1, (TextFieldValue) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                int i411119 = i39 << 9;
                int i4111110 = ((i11 >> 6) & 7168) | (i11 & 910) | (i411119 & 57344) | (i411119 & 458752) | (i411119 & 3670016) | (i411119 & 29360128);
                int i4111111 = (i11 & 7168) | ((i11 >> 15) & 896) | (57344 & i11) | (i39 & 458752);
                composer2 = composerD;
                TextStyle textStyle17 = textStyleA;
                boolean z2111118 = z15;
                Function1<? super TextLayoutResult, Unit> function1111116 = function7;
                r1.q(textFieldValue, (Function1) objO2, modifier18, textStyle17, e1Var17, function1111116, mVar18, a0Var17, z2111117, i45, i44, imeOptionsI15, m2Var4, z17, z16, function1111115, null, composer2, i4111110, i4111111, 65536);
                if (d.P()) {
                    d.X();
                }
                m2Var3 = m2Var4;
                function4 = function1111115;
                i40 = i42;
                i41 = i43;
                z14 = z2111118;
                e1Var2 = e1Var17;
                a0Var2 = a0Var17;
                z12 = z17;
                keyboardOptions2 = keyboardOptions17;
                function5 = function1111116;
                z13 = z16;
                mVar2 = mVar18;
                textStyle2 = textStyle17;
                modifier3 = modifier18;
            } else {
                composer2 = composerD;
                composer2.r();
                i40 = i6;
                e1Var2 = e1Var;
                function4 = function3;
                z12 = z9;
                m2Var3 = m2Var2;
                z13 = z10;
                textStyle2 = textStyleA;
                keyboardOptions2 = keyboardOptionsA;
                modifier3 = modifier2;
                z14 = z8;
                i41 = i7;
                function5 = function2;
                mVar2 = mVar;
                a0Var2 = a0Var;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: o0.n
                    public final Object invoke(Object obj, Object obj2) {
                        return s.t(textFieldValue, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i37 = i35 | 24576;
        i38 = i10 & 32768;
        if (i38 != 0) {
            i37 |= 196608;
        } else if ((i9 & 196608) == 0) {
            i37 |= composerD.R(function3) ? 131072 : 65536;
        }
        i39 = i37;
        if ((i11 & 306783379) == 306783378) {
            z11 = true;
        } else {
            z11 = true;
        }
        if (composerD.g(z11, i11 & 1)) {
            composerD.S();
            if ((i8 & 1) != 0) {
                if (i46 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i12 != 0) {
                    z9 = true;
                }
                if (i14 != 0) {
                    z10 = false;
                }
                if (i16 != 0) {
                    textStyleA = TextStyle.INSTANCE.a();
                }
                if (i18 != 0) {
                    keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                }
                if (i20 != 0) {
                    m2VarA = m2.INSTANCE.a();
                } else {
                    m2VarA = m2Var2;
                }
                if (i22 != 0) {
                    z15 = false;
                } else {
                    z15 = z8;
                }
                if ((i10 & 512) != 0) {
                    if (z15) {
                        i42 = 1;
                    } else {
                        i42 = Integer.MAX_VALUE;
                    }
                    i11 &= -1879048193;
                } else {
                    i42 = i6;
                }
                if (i24 != 0) {
                    i43 = 1;
                } else {
                    i43 = i7;
                }
                if (i27 != 0) {
                    e1VarC = e1.INSTANCE.c();
                } else {
                    e1VarC = e1Var;
                }
                m2Var4 = m2VarA;
                if (i30 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = new Function1() { // from class: o0.l
                            public final Object invoke(Object obj) {
                                return s.r((TextLayoutResult) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function6 = (Function1) objO;
                } else {
                    function6 = function2;
                }
                if (i33 != 0) {
                    mVar3 = null;
                } else {
                    mVar3 = mVar;
                }
                Function1<? super TextLayoutResult, Unit> function1111117 = function6;
                if (i36 != 0) {
                    solidColor = new SolidColor(i0.INSTANCE.a(), null);
                } else {
                    solidColor = a0Var;
                }
                if (i38 != 0) {
                    boolean z2111119 = z10;
                    function3A = s0.f20410a.a();
                    z16 = z2111119;
                } else {
                    z16 = z10;
                    function3A = function3;
                }
                z17 = z9;
                function7 = function1111117;
            } else {
                if (i46 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i12 != 0) {
                    z9 = true;
                }
                if (i14 != 0) {
                    z10 = false;
                }
                if (i16 != 0) {
                    textStyleA = TextStyle.INSTANCE.a();
                }
                if (i18 != 0) {
                    keyboardOptionsA = KeyboardOptions.INSTANCE.a();
                }
                if (i20 != 0) {
                    m2VarA = m2.INSTANCE.a();
                } else {
                    m2VarA = m2Var2;
                }
                if (i22 != 0) {
                    z15 = false;
                } else {
                    z15 = z8;
                }
                if ((i10 & 512) != 0) {
                    if (z15) {
                        i42 = 1;
                    } else {
                        i42 = Integer.MAX_VALUE;
                    }
                    i11 &= -1879048193;
                } else {
                    i42 = i6;
                }
                if (i24 != 0) {
                    i43 = 1;
                } else {
                    i43 = i7;
                }
                if (i27 != 0) {
                    e1VarC = e1.INSTANCE.c();
                } else {
                    e1VarC = e1Var;
                }
                m2Var4 = m2VarA;
                if (i30 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = new Function1() { // from class: o0.l
                            public final Object invoke(Object obj) {
                                return s.r((TextLayoutResult) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function6 = (Function1) objO;
                } else {
                    function6 = function2;
                }
                if (i33 != 0) {
                    mVar3 = null;
                } else {
                    mVar3 = mVar;
                }
                Function1<? super TextLayoutResult, Unit> function1111118 = function6;
                if (i36 != 0) {
                    solidColor = new SolidColor(i0.INSTANCE.a(), null);
                } else {
                    solidColor = a0Var;
                }
                if (i38 != 0) {
                    boolean z21111110 = z10;
                    function3A = s0.f20410a.a();
                    z16 = z21111110;
                } else {
                    z16 = z10;
                    function3A = function3;
                }
                z17 = z9;
                function7 = function1111118;
            }
            composerD.J();
            e1 e1Var18 = e1VarC;
            if (d.P()) {
                d.Y(-971111025, i11, i39, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:894)");
            }
            Modifier modifier19 = modifier2;
            Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> function1111119 = function3A;
            ImeOptions imeOptionsI16 = keyboardOptionsA.i(z15);
            boolean z21111111 = !z15;
            a0 a0Var18 = solidColor;
            if (z15) {
                i44 = 1;
            } else {
                i44 = i43;
            }
            m mVar19 = mVar3;
            if (z15) {
                i45 = 1;
            } else {
                i45 = i42;
            }
            KeyboardOptions keyboardOptions18 = keyboardOptionsA;
            if ((i11 & 14) == 4) {
                z18 = true;
            } else {
                z18 = false;
            }
            z19 = z18 | ((i11 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32);
            objO2 = composerD.O();
            if (z19) {
                objO2 = new Function1() { // from class: o0.m
                    public final Object invoke(Object obj) {
                        return s.s(textFieldValue, function1, (TextFieldValue) obj);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function1() { // from class: o0.m
                    public final Object invoke(Object obj) {
                        return s.s(textFieldValue, function1, (TextFieldValue) obj);
                    }
                };
                composerD.I(objO2);
            }
            int i4111112 = i39 << 9;
            int i4111113 = ((i11 >> 6) & 7168) | (i11 & 910) | (i4111112 & 57344) | (i4111112 & 458752) | (i4111112 & 3670016) | (i4111112 & 29360128);
            int i4111114 = (i11 & 7168) | ((i11 >> 15) & 896) | (57344 & i11) | (i39 & 458752);
            composer2 = composerD;
            TextStyle textStyle18 = textStyleA;
            boolean z21111112 = z15;
            Function1<? super TextLayoutResult, Unit> function11111110 = function7;
            r1.q(textFieldValue, (Function1) objO2, modifier19, textStyle18, e1Var18, function11111110, mVar19, a0Var18, z21111111, i45, i44, imeOptionsI16, m2Var4, z17, z16, function1111119, null, composer2, i4111113, i4111114, 65536);
            if (d.P()) {
                d.X();
            }
            m2Var3 = m2Var4;
            function4 = function1111119;
            i40 = i42;
            i41 = i43;
            z14 = z21111112;
            e1Var2 = e1Var18;
            a0Var2 = a0Var18;
            z12 = z17;
            keyboardOptions2 = keyboardOptions18;
            function5 = function11111110;
            z13 = z16;
            mVar2 = mVar19;
            textStyle2 = textStyle18;
            modifier3 = modifier19;
        } else {
            composer2 = composerD;
            composer2.r();
            i40 = i6;
            e1Var2 = e1Var;
            function4 = function3;
            z12 = z9;
            m2Var3 = m2Var2;
            z13 = z10;
            textStyle2 = textStyleA;
            keyboardOptions2 = keyboardOptionsA;
            modifier3 = modifier2;
            z14 = z8;
            i41 = i7;
            function5 = function2;
            mVar2 = mVar;
            a0Var2 = a0Var;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: o0.n
                public final Object invoke(Object obj, Object obj2) {
                    return s.t(textFieldValue, function1, modifier3, z12, z13, textStyle2, keyboardOptions2, m2Var3, z14, i40, i41, e1Var2, function5, mVar2, a0Var2, function4, i8, i9, i10, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(TextLayoutResult textLayoutResult) {
        return Unit.INSTANCE;
    }

    private static final TextFieldValue k(o1<TextFieldValue> o1Var) {
        return o1Var.getValue();
    }

    private static final void l(o1<TextFieldValue> o1Var, TextFieldValue textFieldValue) {
        o1Var.setValue(textFieldValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(TextFieldValue textFieldValue, o1 o1Var) {
        if (!x2.g(textFieldValue.getSelection(), k(o1Var).getSelection()) || !Intrinsics.areEqual(textFieldValue.getComposition(), k(o1Var).getComposition())) {
            l(o1Var, textFieldValue);
        }
        return Unit.INSTANCE;
    }

    private static final String n(o1<String> o1Var) {
        return o1Var.getValue();
    }

    private static final void o(o1<String> o1Var, String str) {
        o1Var.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(Function1 function1, o1 o1Var, o1 o1Var2, TextFieldValue textFieldValue) {
        l(o1Var, textFieldValue);
        boolean zAreEqual = Intrinsics.areEqual(n(o1Var2), textFieldValue.m());
        o(o1Var2, textFieldValue.m());
        if (!zAreEqual) {
            function1.invoke(textFieldValue.m());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(String str, Function1 function1, Modifier modifier, boolean z6, boolean z7, TextStyle textStyle, KeyboardOptions keyboardOptions, m2 m2Var, boolean z8, int i6, int i7, e1 e1Var, Function1 function2, m mVar, a0 a0Var, Function3 function3, int i8, int i9, int i10, Composer composer, int i11) {
        h(str, function1, modifier, z6, z7, textStyle, keyboardOptions, m2Var, z8, i6, i7, e1Var, function2, mVar, a0Var, function3, composer, k2.a(i8 | 1), k2.a(i9), i10);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(TextLayoutResult textLayoutResult) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(TextFieldValue textFieldValue, Function1 function1, TextFieldValue textFieldValue2) {
        if (!Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
            function1.invoke(textFieldValue2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(TextFieldValue textFieldValue, Function1 function1, Modifier modifier, boolean z6, boolean z7, TextStyle textStyle, KeyboardOptions keyboardOptions, m2 m2Var, boolean z8, int i6, int i7, e1 e1Var, Function1 function2, m mVar, a0 a0Var, Function3 function3, int i8, int i9, int i10, Composer composer, int i11) {
        i(textFieldValue, function1, modifier, z6, z7, textStyle, keyboardOptions, m2Var, z8, i6, i7, e1Var, function2, mVar, a0Var, function3, composer, k2.a(i8 | 1), k2.a(i9), i10);
        return Unit.INSTANCE;
    }
}
