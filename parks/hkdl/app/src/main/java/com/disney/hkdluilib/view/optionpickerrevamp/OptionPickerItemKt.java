package com.disney.hkdluilib.view.optionpickerrevamp;

import android.content.Context;
import android.content.res.Resources;
import android.util.Patterns;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e2;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.t;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.r1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b3.a;
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.utils.DimensionExtensionsKt;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerItemKt;
import com.disney.hkdluilib.view.styletextview.StyleTextView;
import com.disney.hkdluilib.view.styletextview.StyleTextViewDisplayModel;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.google.android.gms.vision.barcode.Barcode;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import d3.j;
import d3.u;
import e0.l;
import e0.m;
import g1.af;
import g3.z2;
import i0.b;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q3;
import k3.d0;
import k3.s;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import o0.i3;
import rb.f;
import rb.k;
import u3.h;
import u3.w;
import w2.g;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u001aM\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\n\u001a]\u0010\u000b\u001a\u00020\u00012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0002\u0010\u0015\u001a\r\u0010\u0016\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u0018\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u0019\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\u0015\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u001b\u001a\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!¨\u0006\""}, d2 = {"OptionPickerItem", "", "modifier", "Landroidx/compose/ui/Modifier;", "displayModel", "Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerItemDisplayModel;", "onOptionClick", "Lkotlin/Function1;", "", "onOptionButtonClick", "(Landroidx/compose/ui/Modifier;Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerItemDisplayModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "PickerItemStyleLabel", "styleLabel", "styleImageRes", "", "styleImageWidthRes", "styleImageHeightRes", "styleFontColorRes", "styleFontStyleRes", "styleFontSizeRes", "styleLabelContentDescriptionValue", "(Ljava/lang/String;Ljava/lang/Integer;IILjava/lang/Integer;IILjava/lang/String;Landroidx/compose/runtime/Composer;II)V", "PreviewPicker", "(Landroidx/compose/runtime/Composer;I)V", "PreviewListPicker2", "PreviewListPicker3", "TickBadge", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "isValidResourceId", "", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "resourceId", "", "hkdl-ui-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOptionPickerItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OptionPickerItem.kt\ncom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerItemKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,449:1\n113#2:450\n113#2:506\n113#2:507\n113#2:508\n113#2:509\n113#2:547\n113#2:587\n113#2:625\n113#2:630\n113#2:674\n113#2:675\n113#2:682\n113#2:683\n113#2:684\n113#2:758\n113#2:793\n113#2:794\n113#2:831\n1282#3,6:451\n1282#3,6:457\n1282#3,6:463\n1282#3,6:668\n1282#3,6:676\n1282#3,6:685\n1282#3,6:703\n1282#3,6:713\n1282#3,6:759\n1282#3,6:769\n1282#3,6:775\n1282#3,6:781\n1282#3,6:787\n70#4:469\n67#4,9:470\n70#4:510\n67#4,9:511\n70#4:588\n67#4,9:589\n77#4:629\n77#4:702\n77#4:712\n70#4:795\n68#4,8:796\n70#4:832\n67#4,9:833\n77#4:872\n77#4:876\n80#5,6:479\n87#5,3:494\n90#5,2:503\n80#5,6:520\n87#5,3:535\n90#5,2:544\n80#5,6:558\n87#5,3:573\n90#5,2:582\n80#5,6:598\n87#5,3:613\n90#5,2:622\n94#5:628\n80#5,6:641\n87#5,3:656\n90#5,2:665\n94#5:693\n94#5:697\n94#5:701\n94#5:711\n80#5,6:729\n87#5,3:744\n90#5,2:753\n94#5:767\n80#5,6:804\n87#5,3:819\n90#5,2:828\n80#5,6:842\n87#5,3:857\n90#5,2:866\n94#5:871\n94#5:875\n391#6,9:485\n400#6:505\n391#6,9:526\n400#6:546\n391#6,9:564\n400#6:584\n391#6,9:604\n400#6:624\n401#6,2:626\n391#6,9:647\n400#6:667\n401#6,2:691\n401#6,2:695\n401#6,2:699\n401#6,2:709\n391#6,9:735\n400#6:755\n401#6,2:765\n391#6,9:810\n400#6:830\n391#6,9:848\n400#6,3:868\n401#6,2:873\n4360#7,6:497\n4360#7,6:538\n4360#7,6:576\n4360#7,6:616\n4360#7,6:659\n4360#7,6:747\n4360#7,6:822\n4360#7,6:860\n99#8:548\n96#8,9:549\n106#8:698\n99#8:719\n96#8,9:720\n106#8:768\n75#9:585\n75#9:586\n75#9:756\n75#9:757\n87#10:631\n84#10,9:632\n94#10:694\n*S KotlinDebug\n*F\n+ 1 OptionPickerItem.kt\ncom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerItemKt\n*L\n73#1:450\n95#1:506\n100#1:507\n104#1:508\n106#1:509\n112#1:547\n139#1:587\n147#1:625\n151#1:630\n193#1:674\n196#1:675\n216#1:682\n222#1:683\n231#1:684\n282#1:758\n416#1:793\n417#1:794\n424#1:831\n76#1:451,6\n79#1:457,6\n83#1:463,6\n175#1:668,6\n198#1:676,6\n223#1:685,6\n243#1:703,6\n264#1:713,6\n290#1:759,6\n329#1:769,6\n332#1:775,6\n346#1:781,6\n383#1:787,6\n71#1:469\n71#1:470,9\n89#1:510\n89#1:511,9\n137#1:588\n137#1:589,9\n137#1:629\n89#1:702\n71#1:712\n414#1:795\n414#1:796,8\n421#1:832\n421#1:833,9\n421#1:872\n414#1:876\n71#1:479,6\n71#1:494,3\n71#1:503,2\n89#1:520,6\n89#1:535,3\n89#1:544,2\n109#1:558,6\n109#1:573,3\n109#1:582,2\n137#1:598,6\n137#1:613,3\n137#1:622,2\n137#1:628\n154#1:641,6\n154#1:656,3\n154#1:665,2\n154#1:693\n109#1:697\n89#1:701\n71#1:711\n262#1:729,6\n262#1:744,3\n262#1:753,2\n262#1:767\n414#1:804,6\n414#1:819,3\n414#1:828,2\n421#1:842,6\n421#1:857,3\n421#1:866,2\n421#1:871\n414#1:875\n71#1:485,9\n71#1:505\n89#1:526,9\n89#1:546\n109#1:564,9\n109#1:584\n137#1:604,9\n137#1:624\n137#1:626,2\n154#1:647,9\n154#1:667\n154#1:691,2\n109#1:695,2\n89#1:699,2\n71#1:709,2\n262#1:735,9\n262#1:755\n262#1:765,2\n414#1:810,9\n414#1:830\n421#1:848,9\n421#1:868,3\n414#1:873,2\n71#1:497,6\n89#1:538,6\n109#1:576,6\n137#1:616,6\n154#1:659,6\n262#1:747,6\n414#1:822,6\n421#1:860,6\n109#1:548\n109#1:549,9\n109#1:698\n262#1:719\n262#1:720,9\n262#1:768\n121#1:585\n124#1:586\n271#1:756\n275#1:757\n154#1:631\n154#1:632,9\n154#1:694\n*E\n"})
public final class OptionPickerItemKt {
    /* JADX WARN: Code duplicated, block: B:100:0x0212  */
    /* JADX WARN: Code duplicated, block: B:103:0x0268  */
    /* JADX WARN: Code duplicated, block: B:106:0x0274  */
    /* JADX WARN: Code duplicated, block: B:107:0x0278  */
    /* JADX WARN: Code duplicated, block: B:110:0x0297  */
    /* JADX WARN: Code duplicated, block: B:112:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:115:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:118:0x0305  */
    /* JADX WARN: Code duplicated, block: B:119:0x0309  */
    /* JADX WARN: Code duplicated, block: B:122:0x0328  */
    /* JADX WARN: Code duplicated, block: B:124:0x0336  */
    /* JADX WARN: Code duplicated, block: B:127:0x035b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0364  */
    /* JADX WARN: Code duplicated, block: B:132:0x037b  */
    /* JADX WARN: Code duplicated, block: B:134:0x0385  */
    /* JADX WARN: Code duplicated, block: B:135:0x039d  */
    /* JADX WARN: Code duplicated, block: B:138:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:139:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:141:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:143:0x042e  */
    /* JADX WARN: Code duplicated, block: B:146:0x043a  */
    /* JADX WARN: Code duplicated, block: B:147:0x043e  */
    /* JADX WARN: Code duplicated, block: B:150:0x045f  */
    /* JADX WARN: Code duplicated, block: B:152:0x046d  */
    /* JADX WARN: Code duplicated, block: B:155:0x0488  */
    /* JADX WARN: Code duplicated, block: B:157:0x0491  */
    /* JADX WARN: Code duplicated, block: B:160:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:163:0x0542  */
    /* JADX WARN: Code duplicated, block: B:166:0x054e  */
    /* JADX WARN: Code duplicated, block: B:167:0x0552  */
    /* JADX WARN: Code duplicated, block: B:170:0x0571  */
    /* JADX WARN: Code duplicated, block: B:172:0x057f  */
    /* JADX WARN: Code duplicated, block: B:175:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:183:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:186:0x060c  */
    /* JADX WARN: Code duplicated, block: B:187:0x060e  */
    /* JADX WARN: Code duplicated, block: B:190:0x0615  */
    /* JADX WARN: Code duplicated, block: B:192:0x061b  */
    /* JADX WARN: Code duplicated, block: B:195:0x0699  */
    /* JADX WARN: Code duplicated, block: B:197:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:199:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:201:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:204:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:205:0x06f1  */
    /* JADX WARN: Code duplicated, block: B:208:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:210:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:213:0x074d  */
    /* JADX WARN: Code duplicated, block: B:215:0x0754  */
    /* JADX WARN: Code duplicated, block: B:219:0x0789  */
    /* JADX WARN: Code duplicated, block: B:220:0x079a  */
    /* JADX WARN: Code duplicated, block: B:222:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:224:0x07af  */
    /* JADX WARN: Code duplicated, block: B:227:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:229:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:231:0x07eb  */
    /* JADX WARN: Code duplicated, block: B:234:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:237:0x0808  */
    /* JADX WARN: Code duplicated, block: B:238:0x0823  */
    /* JADX WARN: Code duplicated, block: B:241:0x083c  */
    /* JADX WARN: Code duplicated, block: B:242:0x083e  */
    /* JADX WARN: Code duplicated, block: B:245:0x0845  */
    /* JADX WARN: Code duplicated, block: B:246:0x0847  */
    /* JADX WARN: Code duplicated, block: B:249:0x084f  */
    /* JADX WARN: Code duplicated, block: B:251:0x0855  */
    /* JADX WARN: Code duplicated, block: B:255:0x08a3  */
    /* JADX WARN: Code duplicated, block: B:257:0x08b9  */
    /* JADX WARN: Code duplicated, block: B:258:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:261:0x08c2  */
    /* JADX WARN: Code duplicated, block: B:265:0x08cc  */
    /* JADX WARN: Code duplicated, block: B:268:0x08e6  */
    /* JADX WARN: Code duplicated, block: B:271:0x08fb  */
    /* JADX WARN: Code duplicated, block: B:273:0x0903  */
    /* JADX WARN: Code duplicated, block: B:276:0x090f  */
    /* JADX WARN: Code duplicated, block: B:278:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x0067  */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0088  */
    /* JADX WARN: Code duplicated, block: B:47:0x008b  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0090  */
    /* JADX WARN: Code duplicated, block: B:51:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:60:0x00de  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code duplicated, block: B:74:0x0113  */
    /* JADX WARN: Code duplicated, block: B:77:0x011a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0120  */
    /* JADX WARN: Code duplicated, block: B:82:0x0135  */
    /* JADX WARN: Code duplicated, block: B:84:0x013a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0190  */
    /* JADX WARN: Code duplicated, block: B:90:0x019c  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:94:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:96:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:99:0x01f8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r41v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r41v2 */
    /* JADX WARN: Type inference failed for: r41v3 */
    /* JADX WARN: Type inference failed for: r41v5 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v51 */
    public static final void OptionPickerItem(final Modifier modifier, final OptionPickerItemDisplayModel optionPickerItemDisplayModel, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Function1<? super String, Unit> function3;
        int i4;
        Function1<? super String, Unit> function4;
        int i5;
        boolean z;
        final OptionPickerItemDisplayModel optionPickerItemDisplayModel2;
        final Function1<? super String, Unit> function5;
        final Function1<? super String, Unit> function6;
        d3 d3VarF;
        final Function1<? super String, Unit> function7;
        Function1<? super String, Unit> function8;
        float f;
        int i6;
        Object objO;
        Composer.a aVar;
        boolean z2;
        int i7;
        boolean z3;
        boolean z4;
        Object objO2;
        boolean z5;
        Object objO3;
        float f2;
        e.a aVar2;
        int iHashCode;
        g.a aVar3;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        v vVar;
        Modifier modifier2;
        t tVarA;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        int iHashCode3;
        Function0 function0A3;
        Composer composerA3;
        Function2 function2B3;
        f3 f3Var;
        Object imageRes;
        boolean zIsValidResourceId;
        f fVarA;
        int i8;
        Function1<? super String, Unit> function9;
        char c;
        ?? r4;
        int i9;
        int iHashCode4;
        Function0 function0A4;
        Composer composerA4;
        Function2 function2B4;
        f0 f0Var;
        Modifier modifier3;
        ?? r11;
        Object objO4;
        ?? r41;
        d0.a aVar4;
        Integer subtitleMinHeight;
        float fC;
        ?? r12;
        Object objO5;
        Integer subtitleMaxLines;
        int iIntValue;
        String buttonLabel;
        final Function1<? super String, Unit> function10;
        OptionPickerItemAccessibility accessibility;
        String buttonLabelContentDescription;
        i0 i0VarL;
        boolean z6;
        boolean z7;
        boolean z8;
        Object objO6;
        Function1<? super String, Unit> function11;
        Modifier modifier4;
        int i10;
        d3 d3VarF2;
        boolean z9;
        Object objO7;
        int iHashCode5;
        Function0 function0A5;
        Composer composerA5;
        Function2 function2B5;
        OptionPickerItemAccessibility accessibility2;
        String imageContentDescription;
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(optionPickerItemDisplayModel, "displayModel");
        Composer composerD = composer.D(2079549340);
        int iA = composerD.a();
        if ((i & 6) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(optionPickerItemDisplayModel) ? 32 : 16;
        }
        int i11 = i2 & 4;
        if (i11 == 0) {
            if ((i & 384) == 0) {
                function3 = function1;
                i3 |= composerD.R(function3) ? 256 : Barcode.ITF;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function4 = function2;
                    if (composerD.R(function4)) {
                        i5 = Barcode.PDF417;
                    } else {
                        i5 = Barcode.UPC_E;
                    }
                    i3 |= i5;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    if (i11 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    if (i4 != 0) {
                        function8 = null;
                    } else {
                        function8 = function4;
                    }
                    if (d.P()) {
                        d.Y(2079549340, i3, -1, "com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerItem (OptionPickerItem.kt:68)");
                    }
                    f = 8;
                    i6 = i3;
                    Modifier modifierR = o2.r(modifier, 0.0f, h.h(f), h.h(f), 0.0f, 9, (Object) null);
                    boolean enabled = optionPickerItemDisplayModel.getEnabled();
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = l.a();
                        composerD.I(objO);
                    }
                    m mVar = (m) objO;
                    if ((i6 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i7 = i6 & 112;
                    if (i7 == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = composerD.O();
                    if (z4 || objO2 == aVar.a()) {
                        objO2 = new Function0() { // from class: dm.h0
                            public final Object invoke() {
                                return OptionPickerItemKt.OptionPickerItem$lambda$1$0(function7, optionPickerItemDisplayModel);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Modifier modifierF = z.f(modifierR, mVar, (e1) null, enabled, (String) null, (j) null, (Function0) objO2, 24, (Object) null);
                    if (i7 == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO3 = composerD.O();
                    if (z5 || objO3 == aVar.a()) {
                        objO3 = new Function1() { // from class: dm.i0
                            public final Object invoke(Object obj) {
                                return OptionPickerItemKt.OptionPickerItem$lambda$2$0(optionPickerItemDisplayModel, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    Modifier modifierF2 = u.f(modifierF, false, (Function1) objO3, 1, (Object) null);
                    if (optionPickerItemDisplayModel.getEnabled()) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.5f;
                    }
                    Modifier modifierE = w0.e(modifierF2, 0.0f, 0.0f, f2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (j0) null, 524283, (Object) null);
                    aVar2 = e.a;
                    u2.d0 d0VarI = p.i(aVar2.o(), false);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI = composerD.i();
                    Modifier modifierE2 = c.e(composerD, modifierE);
                    aVar3 = g.y0;
                    function0A = aVar3.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI, aVar3.e());
                    q3.b(composerA, c0VarI, aVar3.g());
                    function2B = aVar3.b();
                    if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE2, aVar3.f());
                    vVar = v.a;
                    composerD.v(708657015);
                    modifier2 = Modifier.a;
                    Modifier modifierH = g3.h(modifier2, 0.0f, 1, (Object) null);
                    if (optionPickerItemDisplayModel.isSelected()) {
                        composerD.v(708579762);
                        tVarA = androidx.compose.foundation.u.a(h.h(2), a.a(j70.c.hyperion_blue_600, composerD, 0));
                        composerD.t();
                    } else {
                        composerD.v(708790004);
                        tVarA = androidx.compose.foundation.u.a(h.h(1), a.a(j70.c.linking_divider, composerD, 0));
                        composerD.t();
                    }
                    float f3 = 12;
                    Modifier modifierA = c2.e.a(androidx.compose.foundation.m.g(modifierH, tVarA, n0.h.d(h.h(f3))), n0.h.d(h.h(f3)));
                    u2.d0 d0VarI2 = p.i(aVar2.o(), false);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI2 = composerD.i();
                    Modifier modifierE3 = c.e(composerD, modifierA);
                    function0A2 = aVar3.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarI2, aVar3.e());
                    q3.b(composerA2, c0VarI2, aVar3.g());
                    function2B2 = aVar3.b();
                    if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE3, aVar3.f());
                    composerD.v(-77289135);
                    Modifier modifierN = o2.n(vVar.k(modifier2, aVar2.e()), h.h(f3));
                    i iVar = i.a;
                    u2.d0 d0VarB = b3.b(iVar.j(), aVar2.l(), composerD, 0);
                    iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI3 = composerD.i();
                    Modifier modifierE4 = c.e(composerD, modifierN);
                    function0A3 = aVar3.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A3);
                    } else {
                        composerD.j();
                    }
                    composerA3 = q3.a(composerD);
                    q3.b(composerA3, d0VarB, aVar3.e());
                    q3.b(composerA3, c0VarI3, aVar3.g());
                    function2B3 = aVar3.b();
                    if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                        composerA3.I(Integer.valueOf(iHashCode3));
                        composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                    }
                    q3.b(composerA3, modifierE4, aVar3.f());
                    f3Var = f3.a;
                    composerD.v(1280412757);
                    imageRes = optionPickerItemDisplayModel.getImageRes();
                    if (imageRes instanceof String) {
                        charSequence = (CharSequence) imageRes;
                        if (charSequence.length() > 0 || !Patterns.WEB_URL.matcher(charSequence).matches()) {
                            composerD.v(872593206);
                            if (imageRes instanceof Integer) {
                                composerD.v(872593795);
                                zIsValidResourceId = isValidResourceId((Context) composerD.p(AndroidCompositionLocals_androidKt.g()), imageRes);
                                composerD.t();
                            } else {
                                composerD.v(1280605106);
                                composerD.t();
                                zIsValidResourceId = false;
                            }
                            composerD.t();
                        } else {
                            composerD.v(1280367082);
                            composerD.t();
                            zIsValidResourceId = true;
                        }
                    } else {
                        composerD.v(872593206);
                        if (imageRes instanceof Integer) {
                            composerD.v(872593795);
                            zIsValidResourceId = isValidResourceId((Context) composerD.p(AndroidCompositionLocals_androidKt.g()), imageRes);
                            composerD.t();
                        } else {
                            composerD.v(1280605106);
                            composerD.t();
                            zIsValidResourceId = false;
                        }
                        composerD.t();
                    }
                    if (zIsValidResourceId) {
                        composerD.v(1280736892);
                        fVarA = k.g(k.e(k.u(rb.g.a(new f.a((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).c(imageRes), true), R.drawable.ic_placeholder), R.drawable.ic_placeholder), R.drawable.ic_placeholder).a();
                        composerD.t();
                    } else {
                        composerD.v(1281222289);
                        composerD.t();
                        fVarA = null;
                    }
                    if (fVarA != null) {
                        composerD.v(1281367959);
                        Modifier modifierB = f3Var.b(g3.r(modifier2, h.h(48)), aVar2.i());
                        u2.d0 d0VarI3 = p.i(aVar2.o(), false);
                        iHashCode5 = Long.hashCode(k1.g.b(composerD, 0));
                        c0 c0VarI4 = composerD.i();
                        Modifier modifierE5 = c.e(composerD, modifierB);
                        function0A5 = aVar3.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A5);
                        } else {
                            composerD.j();
                        }
                        composerA5 = q3.a(composerD);
                        q3.b(composerA5, d0VarI3, aVar3.e());
                        q3.b(composerA5, c0VarI4, aVar3.g());
                        function2B5 = aVar3.b();
                        if (composerA5.C() || !Intrinsics.areEqual(composerA5.O(), Integer.valueOf(iHashCode5))) {
                            composerA5.I(Integer.valueOf(iHashCode5));
                            composerA5.e(Integer.valueOf(iHashCode5), function2B5);
                        }
                        q3.b(composerA5, modifierE5, aVar3.f());
                        accessibility2 = optionPickerItemDisplayModel.getAccessibility();
                        if (accessibility2 != null) {
                            imageContentDescription = accessibility2.getImageContentDescription();
                        } else {
                            imageContentDescription = null;
                        }
                        f fVar = fVarA;
                        i8 = iA;
                        function9 = function7;
                        c = 16;
                        r4 = 0;
                        i9 = 32;
                        bb.t.a(fVar, imageContentDescription, c2.e.a(g3.f(modifier2, 0.0f, 1, (Object) null), n0.h.d(h.h(f))), (Function1) null, (Function1) null, (e) null, (u2.h) null, 0.0f, (j0) null, 0, false, composerD, 0, 0, 2040);
                        composerD = composerD;
                        composerD.l();
                        j3.a(g3.r(modifier2, h.h(16)), composerD, 6);
                    } else {
                        i8 = iA;
                        function9 = function7;
                        c = 16;
                        r4 = 0;
                        i9 = 32;
                        composerD.v(1275706646);
                    }
                    composerD.t();
                    Modifier modifierB2 = f3Var.b(e3.c(f3Var, modifier2, 1.0f, false, 2, (Object) null), aVar2.i());
                    u2.d0 d0VarA = b0.a(iVar.k(), aVar2.k(), composerD, (int) r4);
                    iHashCode4 = Long.hashCode(k1.g.b(composerD, (int) r4));
                    c0 c0VarI5 = composerD.i();
                    Modifier modifierE6 = c.e(composerD, modifierB2);
                    function0A4 = aVar3.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A4);
                    } else {
                        composerD.j();
                    }
                    composerA4 = q3.a(composerD);
                    q3.b(composerA4, d0VarA, aVar3.e());
                    q3.b(composerA4, c0VarI5, aVar3.g());
                    function2B4 = aVar3.b();
                    if (composerA4.C() || !Intrinsics.areEqual(composerA4.O(), Integer.valueOf(iHashCode4))) {
                        composerA4.I(Integer.valueOf(iHashCode4));
                        composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                    }
                    q3.b(composerA4, modifierE6, aVar3.f());
                    f0Var = f0.a;
                    composerD.v(1219918362);
                    if (optionPickerItemDisplayModel.getStyleLabel() != null || StringsKt.isBlank(optionPickerItemDisplayModel.getStyleLabel())) {
                        modifier3 = modifier2;
                        composerD.v(1213174528);
                    } else {
                        composerD.v(1219913711);
                        String string = optionPickerItemDisplayModel.getStyleLabel().toString();
                        Integer styleImageRes = optionPickerItemDisplayModel.getStyleImageRes();
                        Integer styleFontColorRes = optionPickerItemDisplayModel.getStyleFontColorRes();
                        int styleImageWidthRes = optionPickerItemDisplayModel.getStyleImageWidthRes();
                        int styleImageHeightRes = optionPickerItemDisplayModel.getStyleImageHeightRes();
                        OptionPickerItemAccessibility accessibility3 = optionPickerItemDisplayModel.getAccessibility();
                        Composer composer2 = composerD;
                        modifier3 = modifier2;
                        PickerItemStyleLabel(string, styleImageRes, styleImageWidthRes, styleImageHeightRes, styleFontColorRes, optionPickerItemDisplayModel.getStyleFontStyleRes(), optionPickerItemDisplayModel.getStyleFontSizeRes(), accessibility3 != null ? accessibility3.getFeatureTagContentDescription() : null, composer2, 0, 0);
                        composerD = composer2;
                    }
                    composerD.t();
                    Modifier modifierH2 = g3.h(modifier3, 0.0f, 1, (Object) null);
                    if (i7 == i9) {
                        r11 = 1;
                    } else {
                        r11 = r4;
                    }
                    objO4 = composerD.O();
                    if (r11 == 0 || objO4 == aVar.a()) {
                        objO4 = new Function1() { // from class: dm.j0
                            public final Object invoke(Object obj) {
                                return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$0$0(optionPickerItemDisplayModel, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Modifier modifierN2 = o2.n(u.f(modifierH2, (boolean) r4, (Function1) objO4, 1, (Object) null), optionPickerItemDisplayModel.m116getNamePaddingD9Ej5fM());
                    int iM117getNameTextAlignmente0LSkKk = optionPickerItemDisplayModel.m117getNameTextAlignmente0LSkKk();
                    String name = optionPickerItemDisplayModel.getName();
                    long jA = a.a(j70.c.hyperion_slate_900, composerD, (int) r4);
                    r41 = r4;
                    k3.k[] kVarArr = new k3.k[1];
                    kVarArr[r41 == true ? 1 : 0] = s.b(j70.f.inspiretwdc_black, (d0) null, 0, 0, 14, (Object) null);
                    k3.l lVarB = k3.m.b(kVarArr);
                    long jF = w.f(c);
                    long jF2 = w.f(24);
                    aVar4 = d0.b;
                    Composer composer3 = composerD;
                    af.g(name, modifierN2, jA, (i3) null, jF, (y) null, aVar4.c(), lVarB, 0L, (r3.k) null, r3.j.h(iM117getNameTextAlignmente0LSkKk), jF2, 0, false, 0, 0, (Function1) null, (z2) null, composer3, 1597440, 48, 258856);
                    composerD = composer3;
                    if (optionPickerItemDisplayModel.getSubtitle() == null) {
                        composerD.v(1221557299);
                    } else {
                        composerD.v(1221557300);
                        Modifier modifierB3 = f0Var.b(o2.r(g3.h(modifier3, 0.0f, 1, (Object) null), 0.0f, h.h(4), 0.0f, 0.0f, 13, (Object) null), aVar2.g());
                        subtitleMinHeight = optionPickerItemDisplayModel.getSubtitleMinHeight();
                        if (subtitleMinHeight != null) {
                            fC = h.h(subtitleMinHeight.intValue());
                        } else {
                            fC = h.b.c();
                        }
                        Modifier modifierB4 = g3.b(modifierB3, 0.0f, fC, 1, (Object) null);
                        if (i7 == 32) {
                            r12 = 1;
                        } else {
                            r12 = r41 == true ? 1 : 0;
                        }
                        objO5 = composerD.O();
                        if (r12 == 0 || objO5 == aVar.a()) {
                            objO5 = new Function1() { // from class: dm.k0
                                public final Object invoke(Object obj) {
                                    return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$1$0$0(optionPickerItemDisplayModel, (d3.f0) obj);
                                }
                            };
                            composerD.I(objO5);
                        }
                        Modifier modifierF3 = u.f(modifierB4, (boolean) r41, (Function1) objO5, 1, (Object) null);
                        String subtitle = optionPickerItemDisplayModel.getSubtitle();
                        long jA2 = a.a(j70.c.hyperion_cool_gray_700, composerD, r41 == true ? 1 : 0);
                        k3.k[] kVarArr2 = new k3.k[1];
                        kVarArr2[r41 == true ? 1 : 0] = s.b(j70.f.twdc_font_medium, (d0) null, 0, 0, 14, (Object) null);
                        k3.l lVarB2 = k3.m.b(kVarArr2);
                        long jF3 = w.f(14);
                        d0 d0VarF = aVar4.f();
                        int iM118getSubtitleTextAlignmente0LSkKk = optionPickerItemDisplayModel.m118getSubtitleTextAlignmente0LSkKk();
                        int iB = r3.v.a.b();
                        subtitleMaxLines = optionPickerItemDisplayModel.getSubtitleMaxLines();
                        if (subtitleMaxLines != null) {
                            iIntValue = subtitleMaxLines.intValue();
                        } else {
                            iIntValue = Integer.MAX_VALUE;
                        }
                        af.g(subtitle, modifierF3, jA2, (i3) null, jF3, (y) null, d0VarF, lVarB2, 0L, (r3.k) null, r3.j.h(iM118getSubtitleTextAlignmente0LSkKk), 0L, iB, false, iIntValue, 0, (Function1) null, (z2) null, composerD, 1597440, 384, 240424);
                        composerD = composerD;
                        Unit unit = Unit.INSTANCE;
                    }
                    composerD.t();
                    buttonLabel = optionPickerItemDisplayModel.getButtonLabel();
                    if (buttonLabel == null) {
                        composerD.v(1222880162);
                        composerD.t();
                        i10 = i7;
                        modifier4 = modifier3;
                        function11 = function8;
                    } else {
                        composerD.v(1222880163);
                        if (!optionPickerItemDisplayModel.isSelected()) {
                            composerD.h(i8);
                            if (d.P()) {
                                d.X();
                            }
                            d3VarF2 = composerD.F();
                            if (d3VarF2 != null) {
                                final Function1<? super String, Unit> function12 = function8;
                                final Function1<? super String, Unit> function13 = function9;
                                d3VarF2.a(new Function2() { // from class: dm.l0
                                    public final Object invoke(Object obj, Object obj2) {
                                        return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$2$0(modifier, optionPickerItemDisplayModel, function13, function12, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        function10 = function8;
                        Modifier modifier5 = modifier3;
                        Modifier modifierR2 = o2.r(modifier5, 0.0f, h.h(f), 0.0f, 0.0f, 13, (Object) null);
                        accessibility = optionPickerItemDisplayModel.getAccessibility();
                        if (accessibility != null || (buttonLabelContentDescription = accessibility.getButtonLabelContentDescription()) == null) {
                            buttonLabelContentDescription = "";
                        }
                        Modifier modifierP = o2.p(modifier5, 0.0f, h.h(2), 1, (Object) null);
                        if (optionPickerItemDisplayModel.getButtonColor() != null) {
                            composerD.v(-68678304);
                            long jA3 = a.a(optionPickerItemDisplayModel.getButtonColor().intValue(), composerD, 0);
                            composerD.t();
                            i0VarL = i0.l(jA3);
                        } else {
                            composerD.v(-68573246);
                            composerD.t();
                            i0VarL = null;
                        }
                        Modifier modifierP2 = o2.p(modifier5, h.h(f), 0.0f, 2, (Object) null);
                        if (i7 == 32) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if ((i6 & 7168) == 2048) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z7 | z6;
                        objO6 = composerD.O();
                        if (z8 || objO6 == aVar.a()) {
                            objO6 = new Function0() { // from class: dm.m0
                                public final Object invoke() {
                                    return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$2$1$0(optionPickerItemDisplayModel, function10);
                                }
                            };
                            composerD.I(objO6);
                        }
                        function11 = function10;
                        modifier4 = modifier5;
                        i10 = i7;
                        CustomButtonKt.m102CustomButtonAru_TVg(modifierR2, buttonLabel, buttonLabelContentDescription, i0VarL, 0L, 0L, null, null, 0, modifierP, modifierP2, (Function0) objO6, composerD, 805306374, 6, 496);
                        Unit unit2 = Unit.INSTANCE;
                        composerD.t();
                    }
                    composerD.t();
                    composerD.l();
                    composerD.t();
                    composerD.l();
                    composerD.t();
                    composerD.l();
                    if (optionPickerItemDisplayModel.isSelected()) {
                        composerD.v(715650211);
                        Modifier modifierK = vVar.k(modifier4, aVar2.n());
                        if (i10 == 32) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        objO7 = composerD.O();
                        if (!z9 || objO7 == aVar.a()) {
                            optionPickerItemDisplayModel2 = optionPickerItemDisplayModel;
                            objO7 = new Function1() { // from class: dm.n0
                                public final Object invoke(Object obj) {
                                    return OptionPickerItemKt.OptionPickerItem$lambda$3$1$0(optionPickerItemDisplayModel2, (d3.f0) obj);
                                }
                            };
                            composerD.I(objO7);
                        } else {
                            optionPickerItemDisplayModel2 = optionPickerItemDisplayModel;
                        }
                        TickBadge(u.f(modifierK, false, (Function1) objO7, 1, (Object) null), composerD, 0);
                    } else {
                        optionPickerItemDisplayModel2 = optionPickerItemDisplayModel;
                        composerD.v(704795840);
                    }
                    composerD.t();
                    composerD.t();
                    composerD.l();
                    if (d.P()) {
                        d.X();
                    }
                    function6 = function11;
                    function5 = function9;
                } else {
                    optionPickerItemDisplayModel2 = optionPickerItemDisplayModel;
                    composerD.r();
                    function5 = function3;
                    function6 = function4;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: dm.o0
                        public final Object invoke(Object obj, Object obj2) {
                            return OptionPickerItemKt.OptionPickerItem$lambda$4(modifier, optionPickerItemDisplayModel2, function5, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function4 = function2;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i11 != 0) {
                    function7 = null;
                } else {
                    function7 = function3;
                }
                if (i4 != 0) {
                    function8 = null;
                } else {
                    function8 = function4;
                }
                if (d.P()) {
                    d.Y(2079549340, i3, -1, "com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerItem (OptionPickerItem.kt:68)");
                }
                f = 8;
                i6 = i3;
                Modifier modifierR3 = o2.r(modifier, 0.0f, h.h(f), h.h(f), 0.0f, 9, (Object) null);
                boolean enabled2 = optionPickerItemDisplayModel.getEnabled();
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = l.a();
                    composerD.I(objO);
                }
                m mVar2 = (m) objO;
                if ((i6 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i7 = i6 & 112;
                if (i7 == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z2 | z3;
                objO2 = composerD.O();
                if (z4) {
                    objO2 = new Function0() { // from class: dm.h0
                        public final Object invoke() {
                            return OptionPickerItemKt.OptionPickerItem$lambda$1$0(function7, optionPickerItemDisplayModel);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function0() { // from class: dm.h0
                        public final Object invoke() {
                            return OptionPickerItemKt.OptionPickerItem$lambda$1$0(function7, optionPickerItemDisplayModel);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierF4 = z.f(modifierR3, mVar2, (e1) null, enabled2, (String) null, (j) null, (Function0) objO2, 24, (Object) null);
                if (i7 == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objO3 = composerD.O();
                if (z5) {
                    objO3 = new Function1() { // from class: dm.i0
                        public final Object invoke(Object obj) {
                            return OptionPickerItemKt.OptionPickerItem$lambda$2$0(optionPickerItemDisplayModel, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: dm.i0
                        public final Object invoke(Object obj) {
                            return OptionPickerItemKt.OptionPickerItem$lambda$2$0(optionPickerItemDisplayModel, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                Modifier modifierF5 = u.f(modifierF4, false, (Function1) objO3, 1, (Object) null);
                if (optionPickerItemDisplayModel.getEnabled()) {
                    f2 = 0.5f;
                } else {
                    f2 = 1.0f;
                }
                Modifier modifierE7 = w0.e(modifierF5, 0.0f, 0.0f, f2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (j0) null, 524283, (Object) null);
                aVar2 = e.a;
                u2.d0 d0VarI4 = p.i(aVar2.o(), false);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI6 = composerD.i();
                Modifier modifierE8 = c.e(composerD, modifierE7);
                aVar3 = g.y0;
                function0A = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI4, aVar3.e());
                q3.b(composerA, c0VarI6, aVar3.g());
                function2B = aVar3.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE8, aVar3.f());
                vVar = v.a;
                composerD.v(708657015);
                modifier2 = Modifier.a;
                Modifier modifierH3 = g3.h(modifier2, 0.0f, 1, (Object) null);
                if (optionPickerItemDisplayModel.isSelected()) {
                    composerD.v(708579762);
                    tVarA = androidx.compose.foundation.u.a(h.h(2), a.a(j70.c.hyperion_blue_600, composerD, 0));
                    composerD.t();
                } else {
                    composerD.v(708790004);
                    tVarA = androidx.compose.foundation.u.a(h.h(1), a.a(j70.c.linking_divider, composerD, 0));
                    composerD.t();
                }
                float f4 = 12;
                Modifier modifierA2 = c2.e.a(androidx.compose.foundation.m.g(modifierH3, tVarA, n0.h.d(h.h(f4))), n0.h.d(h.h(f4)));
                u2.d0 d0VarI5 = p.i(aVar2.o(), false);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI7 = composerD.i();
                Modifier modifierE9 = c.e(composerD, modifierA2);
                function0A2 = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarI5, aVar3.e());
                q3.b(composerA2, c0VarI7, aVar3.g());
                function2B2 = aVar3.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE9, aVar3.f());
                composerD.v(-77289135);
                Modifier modifierN3 = o2.n(vVar.k(modifier2, aVar2.e()), h.h(f4));
                i iVar2 = i.a;
                u2.d0 d0VarB2 = b3.b(iVar2.j(), aVar2.l(), composerD, 0);
                iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI8 = composerD.i();
                Modifier modifierE10 = c.e(composerD, modifierN3);
                function0A3 = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A3);
                } else {
                    composerD.j();
                }
                composerA3 = q3.a(composerD);
                q3.b(composerA3, d0VarB2, aVar3.e());
                q3.b(composerA3, c0VarI8, aVar3.g());
                function2B3 = aVar3.b();
                if (composerA3.C()) {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                }
                q3.b(composerA3, modifierE10, aVar3.f());
                f3Var = f3.a;
                composerD.v(1280412757);
                imageRes = optionPickerItemDisplayModel.getImageRes();
                if (imageRes instanceof String) {
                    charSequence = (CharSequence) imageRes;
                    if (charSequence.length() > 0) {
                        composerD.v(872593206);
                        if (imageRes instanceof Integer) {
                            composerD.v(872593795);
                            zIsValidResourceId = isValidResourceId((Context) composerD.p(AndroidCompositionLocals_androidKt.g()), imageRes);
                            composerD.t();
                        } else {
                            composerD.v(1280605106);
                            composerD.t();
                            zIsValidResourceId = false;
                        }
                        composerD.t();
                    } else {
                        composerD.v(872593206);
                        if (imageRes instanceof Integer) {
                            composerD.v(872593795);
                            zIsValidResourceId = isValidResourceId((Context) composerD.p(AndroidCompositionLocals_androidKt.g()), imageRes);
                            composerD.t();
                        } else {
                            composerD.v(1280605106);
                            composerD.t();
                            zIsValidResourceId = false;
                        }
                        composerD.t();
                    }
                } else {
                    composerD.v(872593206);
                    if (imageRes instanceof Integer) {
                        composerD.v(872593795);
                        zIsValidResourceId = isValidResourceId((Context) composerD.p(AndroidCompositionLocals_androidKt.g()), imageRes);
                        composerD.t();
                    } else {
                        composerD.v(1280605106);
                        composerD.t();
                        zIsValidResourceId = false;
                    }
                    composerD.t();
                }
                if (zIsValidResourceId) {
                    composerD.v(1280736892);
                    fVarA = k.g(k.e(k.u(rb.g.a(new f.a((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).c(imageRes), true), R.drawable.ic_placeholder), R.drawable.ic_placeholder), R.drawable.ic_placeholder).a();
                    composerD.t();
                } else {
                    composerD.v(1281222289);
                    composerD.t();
                    fVarA = null;
                }
                if (fVarA != null) {
                    composerD.v(1281367959);
                    Modifier modifierB5 = f3Var.b(g3.r(modifier2, h.h(48)), aVar2.i());
                    u2.d0 d0VarI6 = p.i(aVar2.o(), false);
                    iHashCode5 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI9 = composerD.i();
                    Modifier modifierE11 = c.e(composerD, modifierB5);
                    function0A5 = aVar3.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A5);
                    } else {
                        composerD.j();
                    }
                    composerA5 = q3.a(composerD);
                    q3.b(composerA5, d0VarI6, aVar3.e());
                    q3.b(composerA5, c0VarI9, aVar3.g());
                    function2B5 = aVar3.b();
                    if (composerA5.C()) {
                        composerA5.I(Integer.valueOf(iHashCode5));
                        composerA5.e(Integer.valueOf(iHashCode5), function2B5);
                    } else {
                        composerA5.I(Integer.valueOf(iHashCode5));
                        composerA5.e(Integer.valueOf(iHashCode5), function2B5);
                    }
                    q3.b(composerA5, modifierE11, aVar3.f());
                    accessibility2 = optionPickerItemDisplayModel.getAccessibility();
                    if (accessibility2 != null) {
                        imageContentDescription = accessibility2.getImageContentDescription();
                    } else {
                        imageContentDescription = null;
                    }
                    f fVar2 = fVarA;
                    i8 = iA;
                    function9 = function7;
                    c = 16;
                    r4 = 0;
                    i9 = 32;
                    bb.t.a(fVar2, imageContentDescription, c2.e.a(g3.f(modifier2, 0.0f, 1, (Object) null), n0.h.d(h.h(f))), (Function1) null, (Function1) null, (e) null, (u2.h) null, 0.0f, (j0) null, 0, false, composerD, 0, 0, 2040);
                    composerD = composerD;
                    composerD.l();
                    j3.a(g3.r(modifier2, h.h(16)), composerD, 6);
                } else {
                    i8 = iA;
                    function9 = function7;
                    c = 16;
                    r4 = 0;
                    i9 = 32;
                    composerD.v(1275706646);
                }
                composerD.t();
                Modifier modifierB6 = f3Var.b(e3.c(f3Var, modifier2, 1.0f, false, 2, (Object) null), aVar2.i());
                u2.d0 d0VarA2 = b0.a(iVar2.k(), aVar2.k(), composerD, (int) r4);
                iHashCode4 = Long.hashCode(k1.g.b(composerD, (int) r4));
                c0 c0VarI10 = composerD.i();
                Modifier modifierE12 = c.e(composerD, modifierB6);
                function0A4 = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A4);
                } else {
                    composerD.j();
                }
                composerA4 = q3.a(composerD);
                q3.b(composerA4, d0VarA2, aVar3.e());
                q3.b(composerA4, c0VarI10, aVar3.g());
                function2B4 = aVar3.b();
                if (composerA4.C()) {
                    composerA4.I(Integer.valueOf(iHashCode4));
                    composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                } else {
                    composerA4.I(Integer.valueOf(iHashCode4));
                    composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                }
                q3.b(composerA4, modifierE12, aVar3.f());
                f0Var = f0.a;
                composerD.v(1219918362);
                if (optionPickerItemDisplayModel.getStyleLabel() != null) {
                    modifier3 = modifier2;
                    composerD.v(1213174528);
                } else {
                    modifier3 = modifier2;
                    composerD.v(1213174528);
                }
                composerD.t();
                Modifier modifierH4 = g3.h(modifier3, 0.0f, 1, (Object) null);
                if (i7 == i9) {
                    r11 = 1;
                } else {
                    r11 = r4;
                }
                objO4 = composerD.O();
                if (r11 == 0) {
                    objO4 = new Function1() { // from class: dm.j0
                        public final Object invoke(Object obj) {
                            return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$0$0(optionPickerItemDisplayModel, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: dm.j0
                        public final Object invoke(Object obj) {
                            return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$0$0(optionPickerItemDisplayModel, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                Modifier modifierN4 = o2.n(u.f(modifierH4, (boolean) r4, (Function1) objO4, 1, (Object) null), optionPickerItemDisplayModel.m116getNamePaddingD9Ej5fM());
                int iM117getNameTextAlignmente0LSkKk2 = optionPickerItemDisplayModel.m117getNameTextAlignmente0LSkKk();
                String name2 = optionPickerItemDisplayModel.getName();
                long jA4 = a.a(j70.c.hyperion_slate_900, composerD, (int) r4);
                r41 = r4;
                k3.k[] kVarArr3 = new k3.k[1];
                kVarArr3[r41 == true ? 1 : 0] = s.b(j70.f.inspiretwdc_black, (d0) null, 0, 0, 14, (Object) null);
                k3.l lVarB3 = k3.m.b(kVarArr3);
                long jF4 = w.f(c);
                long jF5 = w.f(24);
                aVar4 = d0.b;
                Composer composer4 = composerD;
                af.g(name2, modifierN4, jA4, (i3) null, jF4, (y) null, aVar4.c(), lVarB3, 0L, (r3.k) null, r3.j.h(iM117getNameTextAlignmente0LSkKk2), jF5, 0, false, 0, 0, (Function1) null, (z2) null, composer4, 1597440, 48, 258856);
                composerD = composer4;
                if (optionPickerItemDisplayModel.getSubtitle() == null) {
                    composerD.v(1221557299);
                } else {
                    composerD.v(1221557300);
                    Modifier modifierB7 = f0Var.b(o2.r(g3.h(modifier3, 0.0f, 1, (Object) null), 0.0f, h.h(4), 0.0f, 0.0f, 13, (Object) null), aVar2.g());
                    subtitleMinHeight = optionPickerItemDisplayModel.getSubtitleMinHeight();
                    if (subtitleMinHeight != null) {
                        fC = h.h(subtitleMinHeight.intValue());
                    } else {
                        fC = h.b.c();
                    }
                    Modifier modifierB8 = g3.b(modifierB7, 0.0f, fC, 1, (Object) null);
                    if (i7 == 32) {
                        r12 = 1;
                    } else {
                        r12 = r41 == true ? 1 : 0;
                    }
                    objO5 = composerD.O();
                    if (r12 == 0) {
                        objO5 = new Function1() { // from class: dm.k0
                            public final Object invoke(Object obj) {
                                return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$1$0$0(optionPickerItemDisplayModel, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: dm.k0
                            public final Object invoke(Object obj) {
                                return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$1$0$0(optionPickerItemDisplayModel, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    Modifier modifierF6 = u.f(modifierB8, (boolean) r41, (Function1) objO5, 1, (Object) null);
                    String subtitle2 = optionPickerItemDisplayModel.getSubtitle();
                    long jA5 = a.a(j70.c.hyperion_cool_gray_700, composerD, r41 == true ? 1 : 0);
                    k3.k[] kVarArr4 = new k3.k[1];
                    kVarArr4[r41 == true ? 1 : 0] = s.b(j70.f.twdc_font_medium, (d0) null, 0, 0, 14, (Object) null);
                    k3.l lVarB4 = k3.m.b(kVarArr4);
                    long jF6 = w.f(14);
                    d0 d0VarF2 = aVar4.f();
                    int iM118getSubtitleTextAlignmente0LSkKk2 = optionPickerItemDisplayModel.m118getSubtitleTextAlignmente0LSkKk();
                    int iB2 = r3.v.a.b();
                    subtitleMaxLines = optionPickerItemDisplayModel.getSubtitleMaxLines();
                    if (subtitleMaxLines != null) {
                        iIntValue = subtitleMaxLines.intValue();
                    } else {
                        iIntValue = Integer.MAX_VALUE;
                    }
                    af.g(subtitle2, modifierF6, jA5, (i3) null, jF6, (y) null, d0VarF2, lVarB4, 0L, (r3.k) null, r3.j.h(iM118getSubtitleTextAlignmente0LSkKk2), 0L, iB2, false, iIntValue, 0, (Function1) null, (z2) null, composerD, 1597440, 384, 240424);
                    composerD = composerD;
                    Unit unit3 = Unit.INSTANCE;
                }
                composerD.t();
                buttonLabel = optionPickerItemDisplayModel.getButtonLabel();
                if (buttonLabel == null) {
                    composerD.v(1222880162);
                    composerD.t();
                    i10 = i7;
                    modifier4 = modifier3;
                    function11 = function8;
                } else {
                    composerD.v(1222880163);
                    if (!optionPickerItemDisplayModel.isSelected()) {
                        composerD.h(i8);
                        if (d.P()) {
                            d.X();
                        }
                        d3VarF2 = composerD.F();
                        if (d3VarF2 != null) {
                            final Function1 function14 = function8;
                            final Function1 function15 = function9;
                            d3VarF2.a(new Function2() { // from class: dm.l0
                                public final Object invoke(Object obj, Object obj2) {
                                    return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$2$0(modifier, optionPickerItemDisplayModel, function15, function14, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    function10 = function8;
                    Modifier modifier6 = modifier3;
                    Modifier modifierR4 = o2.r(modifier6, 0.0f, h.h(f), 0.0f, 0.0f, 13, (Object) null);
                    accessibility = optionPickerItemDisplayModel.getAccessibility();
                    if (accessibility != null) {
                        buttonLabelContentDescription = "";
                    } else {
                        buttonLabelContentDescription = "";
                    }
                    Modifier modifierP3 = o2.p(modifier6, 0.0f, h.h(2), 1, (Object) null);
                    if (optionPickerItemDisplayModel.getButtonColor() != null) {
                        composerD.v(-68678304);
                        long jA6 = a.a(optionPickerItemDisplayModel.getButtonColor().intValue(), composerD, 0);
                        composerD.t();
                        i0VarL = i0.l(jA6);
                    } else {
                        composerD.v(-68573246);
                        composerD.t();
                        i0VarL = null;
                    }
                    Modifier modifierP4 = o2.p(modifier6, h.h(f), 0.0f, 2, (Object) null);
                    if (i7 == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if ((i6 & 7168) == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | z6;
                    objO6 = composerD.O();
                    if (z8) {
                        objO6 = new Function0() { // from class: dm.m0
                            public final Object invoke() {
                                return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$2$1$0(optionPickerItemDisplayModel, function10);
                            }
                        };
                        composerD.I(objO6);
                    } else {
                        objO6 = new Function0() { // from class: dm.m0
                            public final Object invoke() {
                                return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$2$1$0(optionPickerItemDisplayModel, function10);
                            }
                        };
                        composerD.I(objO6);
                    }
                    function11 = function10;
                    modifier4 = modifier6;
                    i10 = i7;
                    CustomButtonKt.m102CustomButtonAru_TVg(modifierR4, buttonLabel, buttonLabelContentDescription, i0VarL, 0L, 0L, null, null, 0, modifierP3, modifierP4, (Function0) objO6, composerD, 805306374, 6, 496);
                    Unit unit4 = Unit.INSTANCE;
                    composerD.t();
                }
                composerD.t();
                composerD.l();
                composerD.t();
                composerD.l();
                composerD.t();
                composerD.l();
                if (optionPickerItemDisplayModel.isSelected()) {
                    composerD.v(715650211);
                    Modifier modifierK2 = vVar.k(modifier4, aVar2.n());
                    if (i10 == 32) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objO7 = composerD.O();
                    if (z9) {
                        optionPickerItemDisplayModel2 = optionPickerItemDisplayModel;
                        objO7 = new Function1() { // from class: dm.n0
                            public final Object invoke(Object obj) {
                                return OptionPickerItemKt.OptionPickerItem$lambda$3$1$0(optionPickerItemDisplayModel2, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO7);
                    } else {
                        optionPickerItemDisplayModel2 = optionPickerItemDisplayModel;
                        objO7 = new Function1() { // from class: dm.n0
                            public final Object invoke(Object obj) {
                                return OptionPickerItemKt.OptionPickerItem$lambda$3$1$0(optionPickerItemDisplayModel2, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO7);
                    }
                    TickBadge(u.f(modifierK2, false, (Function1) objO7, 1, (Object) null), composerD, 0);
                } else {
                    optionPickerItemDisplayModel2 = optionPickerItemDisplayModel;
                    composerD.v(704795840);
                }
                composerD.t();
                composerD.t();
                composerD.l();
                if (d.P()) {
                    d.X();
                }
                function6 = function11;
                function5 = function9;
            } else {
                optionPickerItemDisplayModel2 = optionPickerItemDisplayModel;
                composerD.r();
                function5 = function3;
                function6 = function4;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: dm.o0
                    public final Object invoke(Object obj, Object obj2) {
                        return OptionPickerItemKt.OptionPickerItem$lambda$4(modifier, optionPickerItemDisplayModel2, function5, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function3 = function1;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function4 = function2;
                if (composerD.R(function4)) {
                    i5 = Barcode.PDF417;
                } else {
                    i5 = Barcode.UPC_E;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i11 != 0) {
                    function7 = null;
                } else {
                    function7 = function3;
                }
                if (i4 != 0) {
                    function8 = null;
                } else {
                    function8 = function4;
                }
                if (d.P()) {
                    d.Y(2079549340, i3, -1, "com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerItem (OptionPickerItem.kt:68)");
                }
                f = 8;
                i6 = i3;
                Modifier modifierR5 = o2.r(modifier, 0.0f, h.h(f), h.h(f), 0.0f, 9, (Object) null);
                boolean enabled3 = optionPickerItemDisplayModel.getEnabled();
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = l.a();
                    composerD.I(objO);
                }
                m mVar3 = (m) objO;
                if ((i6 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i7 = i6 & 112;
                if (i7 == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z2 | z3;
                objO2 = composerD.O();
                if (z4) {
                    objO2 = new Function0() { // from class: dm.h0
                        public final Object invoke() {
                            return OptionPickerItemKt.OptionPickerItem$lambda$1$0(function7, optionPickerItemDisplayModel);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function0() { // from class: dm.h0
                        public final Object invoke() {
                            return OptionPickerItemKt.OptionPickerItem$lambda$1$0(function7, optionPickerItemDisplayModel);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierF7 = z.f(modifierR5, mVar3, (e1) null, enabled3, (String) null, (j) null, (Function0) objO2, 24, (Object) null);
                if (i7 == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objO3 = composerD.O();
                if (z5) {
                    objO3 = new Function1() { // from class: dm.i0
                        public final Object invoke(Object obj) {
                            return OptionPickerItemKt.OptionPickerItem$lambda$2$0(optionPickerItemDisplayModel, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: dm.i0
                        public final Object invoke(Object obj) {
                            return OptionPickerItemKt.OptionPickerItem$lambda$2$0(optionPickerItemDisplayModel, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                Modifier modifierF8 = u.f(modifierF7, false, (Function1) objO3, 1, (Object) null);
                if (optionPickerItemDisplayModel.getEnabled()) {
                    f2 = 0.5f;
                } else {
                    f2 = 1.0f;
                }
                Modifier modifierE13 = w0.e(modifierF8, 0.0f, 0.0f, f2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (j0) null, 524283, (Object) null);
                aVar2 = e.a;
                u2.d0 d0VarI7 = p.i(aVar2.o(), false);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI11 = composerD.i();
                Modifier modifierE14 = c.e(composerD, modifierE13);
                aVar3 = g.y0;
                function0A = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI7, aVar3.e());
                q3.b(composerA, c0VarI11, aVar3.g());
                function2B = aVar3.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE14, aVar3.f());
                vVar = v.a;
                composerD.v(708657015);
                modifier2 = Modifier.a;
                Modifier modifierH5 = g3.h(modifier2, 0.0f, 1, (Object) null);
                if (optionPickerItemDisplayModel.isSelected()) {
                    composerD.v(708579762);
                    tVarA = androidx.compose.foundation.u.a(h.h(2), a.a(j70.c.hyperion_blue_600, composerD, 0));
                    composerD.t();
                } else {
                    composerD.v(708790004);
                    tVarA = androidx.compose.foundation.u.a(h.h(1), a.a(j70.c.linking_divider, composerD, 0));
                    composerD.t();
                }
                float f5 = 12;
                Modifier modifierA3 = c2.e.a(androidx.compose.foundation.m.g(modifierH5, tVarA, n0.h.d(h.h(f5))), n0.h.d(h.h(f5)));
                u2.d0 d0VarI8 = p.i(aVar2.o(), false);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI12 = composerD.i();
                Modifier modifierE15 = c.e(composerD, modifierA3);
                function0A2 = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarI8, aVar3.e());
                q3.b(composerA2, c0VarI12, aVar3.g());
                function2B2 = aVar3.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE15, aVar3.f());
                composerD.v(-77289135);
                Modifier modifierN5 = o2.n(vVar.k(modifier2, aVar2.e()), h.h(f5));
                i iVar3 = i.a;
                u2.d0 d0VarB3 = b3.b(iVar3.j(), aVar2.l(), composerD, 0);
                iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI13 = composerD.i();
                Modifier modifierE16 = c.e(composerD, modifierN5);
                function0A3 = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A3);
                } else {
                    composerD.j();
                }
                composerA3 = q3.a(composerD);
                q3.b(composerA3, d0VarB3, aVar3.e());
                q3.b(composerA3, c0VarI13, aVar3.g());
                function2B3 = aVar3.b();
                if (composerA3.C()) {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                }
                q3.b(composerA3, modifierE16, aVar3.f());
                f3Var = f3.a;
                composerD.v(1280412757);
                imageRes = optionPickerItemDisplayModel.getImageRes();
                if (imageRes instanceof String) {
                    charSequence = (CharSequence) imageRes;
                    if (charSequence.length() > 0) {
                        composerD.v(872593206);
                        if (imageRes instanceof Integer) {
                            composerD.v(872593795);
                            zIsValidResourceId = isValidResourceId((Context) composerD.p(AndroidCompositionLocals_androidKt.g()), imageRes);
                            composerD.t();
                        } else {
                            composerD.v(1280605106);
                            composerD.t();
                            zIsValidResourceId = false;
                        }
                        composerD.t();
                    } else {
                        composerD.v(872593206);
                        if (imageRes instanceof Integer) {
                            composerD.v(872593795);
                            zIsValidResourceId = isValidResourceId((Context) composerD.p(AndroidCompositionLocals_androidKt.g()), imageRes);
                            composerD.t();
                        } else {
                            composerD.v(1280605106);
                            composerD.t();
                            zIsValidResourceId = false;
                        }
                        composerD.t();
                    }
                } else {
                    composerD.v(872593206);
                    if (imageRes instanceof Integer) {
                        composerD.v(872593795);
                        zIsValidResourceId = isValidResourceId((Context) composerD.p(AndroidCompositionLocals_androidKt.g()), imageRes);
                        composerD.t();
                    } else {
                        composerD.v(1280605106);
                        composerD.t();
                        zIsValidResourceId = false;
                    }
                    composerD.t();
                }
                if (zIsValidResourceId) {
                    composerD.v(1280736892);
                    fVarA = k.g(k.e(k.u(rb.g.a(new f.a((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).c(imageRes), true), R.drawable.ic_placeholder), R.drawable.ic_placeholder), R.drawable.ic_placeholder).a();
                    composerD.t();
                } else {
                    composerD.v(1281222289);
                    composerD.t();
                    fVarA = null;
                }
                if (fVarA != null) {
                    composerD.v(1281367959);
                    Modifier modifierB9 = f3Var.b(g3.r(modifier2, h.h(48)), aVar2.i());
                    u2.d0 d0VarI9 = p.i(aVar2.o(), false);
                    iHashCode5 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI14 = composerD.i();
                    Modifier modifierE17 = c.e(composerD, modifierB9);
                    function0A5 = aVar3.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A5);
                    } else {
                        composerD.j();
                    }
                    composerA5 = q3.a(composerD);
                    q3.b(composerA5, d0VarI9, aVar3.e());
                    q3.b(composerA5, c0VarI14, aVar3.g());
                    function2B5 = aVar3.b();
                    if (composerA5.C()) {
                        composerA5.I(Integer.valueOf(iHashCode5));
                        composerA5.e(Integer.valueOf(iHashCode5), function2B5);
                    } else {
                        composerA5.I(Integer.valueOf(iHashCode5));
                        composerA5.e(Integer.valueOf(iHashCode5), function2B5);
                    }
                    q3.b(composerA5, modifierE17, aVar3.f());
                    accessibility2 = optionPickerItemDisplayModel.getAccessibility();
                    if (accessibility2 != null) {
                        imageContentDescription = accessibility2.getImageContentDescription();
                    } else {
                        imageContentDescription = null;
                    }
                    f fVar3 = fVarA;
                    i8 = iA;
                    function9 = function7;
                    c = 16;
                    r4 = 0;
                    i9 = 32;
                    bb.t.a(fVar3, imageContentDescription, c2.e.a(g3.f(modifier2, 0.0f, 1, (Object) null), n0.h.d(h.h(f))), (Function1) null, (Function1) null, (e) null, (u2.h) null, 0.0f, (j0) null, 0, false, composerD, 0, 0, 2040);
                    composerD = composerD;
                    composerD.l();
                    j3.a(g3.r(modifier2, h.h(16)), composerD, 6);
                } else {
                    i8 = iA;
                    function9 = function7;
                    c = 16;
                    r4 = 0;
                    i9 = 32;
                    composerD.v(1275706646);
                }
                composerD.t();
                Modifier modifierB10 = f3Var.b(e3.c(f3Var, modifier2, 1.0f, false, 2, (Object) null), aVar2.i());
                u2.d0 d0VarA3 = b0.a(iVar3.k(), aVar2.k(), composerD, (int) r4);
                iHashCode4 = Long.hashCode(k1.g.b(composerD, (int) r4));
                c0 c0VarI15 = composerD.i();
                Modifier modifierE18 = c.e(composerD, modifierB10);
                function0A4 = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A4);
                } else {
                    composerD.j();
                }
                composerA4 = q3.a(composerD);
                q3.b(composerA4, d0VarA3, aVar3.e());
                q3.b(composerA4, c0VarI15, aVar3.g());
                function2B4 = aVar3.b();
                if (composerA4.C()) {
                    composerA4.I(Integer.valueOf(iHashCode4));
                    composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                } else {
                    composerA4.I(Integer.valueOf(iHashCode4));
                    composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                }
                q3.b(composerA4, modifierE18, aVar3.f());
                f0Var = f0.a;
                composerD.v(1219918362);
                if (optionPickerItemDisplayModel.getStyleLabel() != null) {
                    modifier3 = modifier2;
                    composerD.v(1213174528);
                } else {
                    modifier3 = modifier2;
                    composerD.v(1213174528);
                }
                composerD.t();
                Modifier modifierH6 = g3.h(modifier3, 0.0f, 1, (Object) null);
                if (i7 == i9) {
                    r11 = 1;
                } else {
                    r11 = r4;
                }
                objO4 = composerD.O();
                if (r11 == 0) {
                    objO4 = new Function1() { // from class: dm.j0
                        public final Object invoke(Object obj) {
                            return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$0$0(optionPickerItemDisplayModel, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: dm.j0
                        public final Object invoke(Object obj) {
                            return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$0$0(optionPickerItemDisplayModel, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                Modifier modifierN6 = o2.n(u.f(modifierH6, (boolean) r4, (Function1) objO4, 1, (Object) null), optionPickerItemDisplayModel.m116getNamePaddingD9Ej5fM());
                int iM117getNameTextAlignmente0LSkKk3 = optionPickerItemDisplayModel.m117getNameTextAlignmente0LSkKk();
                String name3 = optionPickerItemDisplayModel.getName();
                long jA7 = a.a(j70.c.hyperion_slate_900, composerD, (int) r4);
                r41 = r4;
                k3.k[] kVarArr5 = new k3.k[1];
                kVarArr5[r41 == true ? 1 : 0] = s.b(j70.f.inspiretwdc_black, (d0) null, 0, 0, 14, (Object) null);
                k3.l lVarB5 = k3.m.b(kVarArr5);
                long jF7 = w.f(c);
                long jF8 = w.f(24);
                aVar4 = d0.b;
                Composer composer5 = composerD;
                af.g(name3, modifierN6, jA7, (i3) null, jF7, (y) null, aVar4.c(), lVarB5, 0L, (r3.k) null, r3.j.h(iM117getNameTextAlignmente0LSkKk3), jF8, 0, false, 0, 0, (Function1) null, (z2) null, composer5, 1597440, 48, 258856);
                composerD = composer5;
                if (optionPickerItemDisplayModel.getSubtitle() == null) {
                    composerD.v(1221557299);
                } else {
                    composerD.v(1221557300);
                    Modifier modifierB11 = f0Var.b(o2.r(g3.h(modifier3, 0.0f, 1, (Object) null), 0.0f, h.h(4), 0.0f, 0.0f, 13, (Object) null), aVar2.g());
                    subtitleMinHeight = optionPickerItemDisplayModel.getSubtitleMinHeight();
                    if (subtitleMinHeight != null) {
                        fC = h.h(subtitleMinHeight.intValue());
                    } else {
                        fC = h.b.c();
                    }
                    Modifier modifierB12 = g3.b(modifierB11, 0.0f, fC, 1, (Object) null);
                    if (i7 == 32) {
                        r12 = 1;
                    } else {
                        r12 = r41 == true ? 1 : 0;
                    }
                    objO5 = composerD.O();
                    if (r12 == 0) {
                        objO5 = new Function1() { // from class: dm.k0
                            public final Object invoke(Object obj) {
                                return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$1$0$0(optionPickerItemDisplayModel, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: dm.k0
                            public final Object invoke(Object obj) {
                                return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$1$0$0(optionPickerItemDisplayModel, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    Modifier modifierF9 = u.f(modifierB12, (boolean) r41, (Function1) objO5, 1, (Object) null);
                    String subtitle3 = optionPickerItemDisplayModel.getSubtitle();
                    long jA8 = a.a(j70.c.hyperion_cool_gray_700, composerD, r41 == true ? 1 : 0);
                    k3.k[] kVarArr6 = new k3.k[1];
                    kVarArr6[r41 == true ? 1 : 0] = s.b(j70.f.twdc_font_medium, (d0) null, 0, 0, 14, (Object) null);
                    k3.l lVarB6 = k3.m.b(kVarArr6);
                    long jF9 = w.f(14);
                    d0 d0VarF3 = aVar4.f();
                    int iM118getSubtitleTextAlignmente0LSkKk3 = optionPickerItemDisplayModel.m118getSubtitleTextAlignmente0LSkKk();
                    int iB3 = r3.v.a.b();
                    subtitleMaxLines = optionPickerItemDisplayModel.getSubtitleMaxLines();
                    if (subtitleMaxLines != null) {
                        iIntValue = subtitleMaxLines.intValue();
                    } else {
                        iIntValue = Integer.MAX_VALUE;
                    }
                    af.g(subtitle3, modifierF9, jA8, (i3) null, jF9, (y) null, d0VarF3, lVarB6, 0L, (r3.k) null, r3.j.h(iM118getSubtitleTextAlignmente0LSkKk3), 0L, iB3, false, iIntValue, 0, (Function1) null, (z2) null, composerD, 1597440, 384, 240424);
                    composerD = composerD;
                    Unit unit5 = Unit.INSTANCE;
                }
                composerD.t();
                buttonLabel = optionPickerItemDisplayModel.getButtonLabel();
                if (buttonLabel == null) {
                    composerD.v(1222880162);
                    composerD.t();
                    i10 = i7;
                    modifier4 = modifier3;
                    function11 = function8;
                } else {
                    composerD.v(1222880163);
                    if (!optionPickerItemDisplayModel.isSelected()) {
                        composerD.h(i8);
                        if (d.P()) {
                            d.X();
                        }
                        d3VarF2 = composerD.F();
                        if (d3VarF2 != null) {
                            final Function1 function16 = function8;
                            final Function1 function17 = function9;
                            d3VarF2.a(new Function2() { // from class: dm.l0
                                public final Object invoke(Object obj, Object obj2) {
                                    return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$2$0(modifier, optionPickerItemDisplayModel, function17, function16, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    function10 = function8;
                    Modifier modifier7 = modifier3;
                    Modifier modifierR6 = o2.r(modifier7, 0.0f, h.h(f), 0.0f, 0.0f, 13, (Object) null);
                    accessibility = optionPickerItemDisplayModel.getAccessibility();
                    if (accessibility != null) {
                        buttonLabelContentDescription = "";
                    } else {
                        buttonLabelContentDescription = "";
                    }
                    Modifier modifierP5 = o2.p(modifier7, 0.0f, h.h(2), 1, (Object) null);
                    if (optionPickerItemDisplayModel.getButtonColor() != null) {
                        composerD.v(-68678304);
                        long jA9 = a.a(optionPickerItemDisplayModel.getButtonColor().intValue(), composerD, 0);
                        composerD.t();
                        i0VarL = i0.l(jA9);
                    } else {
                        composerD.v(-68573246);
                        composerD.t();
                        i0VarL = null;
                    }
                    Modifier modifierP6 = o2.p(modifier7, h.h(f), 0.0f, 2, (Object) null);
                    if (i7 == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if ((i6 & 7168) == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | z6;
                    objO6 = composerD.O();
                    if (z8) {
                        objO6 = new Function0() { // from class: dm.m0
                            public final Object invoke() {
                                return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$2$1$0(optionPickerItemDisplayModel, function10);
                            }
                        };
                        composerD.I(objO6);
                    } else {
                        objO6 = new Function0() { // from class: dm.m0
                            public final Object invoke() {
                                return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$2$1$0(optionPickerItemDisplayModel, function10);
                            }
                        };
                        composerD.I(objO6);
                    }
                    function11 = function10;
                    modifier4 = modifier7;
                    i10 = i7;
                    CustomButtonKt.m102CustomButtonAru_TVg(modifierR6, buttonLabel, buttonLabelContentDescription, i0VarL, 0L, 0L, null, null, 0, modifierP5, modifierP6, (Function0) objO6, composerD, 805306374, 6, 496);
                    Unit unit6 = Unit.INSTANCE;
                    composerD.t();
                }
                composerD.t();
                composerD.l();
                composerD.t();
                composerD.l();
                composerD.t();
                composerD.l();
                if (optionPickerItemDisplayModel.isSelected()) {
                    composerD.v(715650211);
                    Modifier modifierK3 = vVar.k(modifier4, aVar2.n());
                    if (i10 == 32) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objO7 = composerD.O();
                    if (z9) {
                        optionPickerItemDisplayModel2 = optionPickerItemDisplayModel;
                        objO7 = new Function1() { // from class: dm.n0
                            public final Object invoke(Object obj) {
                                return OptionPickerItemKt.OptionPickerItem$lambda$3$1$0(optionPickerItemDisplayModel2, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO7);
                    } else {
                        optionPickerItemDisplayModel2 = optionPickerItemDisplayModel;
                        objO7 = new Function1() { // from class: dm.n0
                            public final Object invoke(Object obj) {
                                return OptionPickerItemKt.OptionPickerItem$lambda$3$1$0(optionPickerItemDisplayModel2, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO7);
                    }
                    TickBadge(u.f(modifierK3, false, (Function1) objO7, 1, (Object) null), composerD, 0);
                } else {
                    optionPickerItemDisplayModel2 = optionPickerItemDisplayModel;
                    composerD.v(704795840);
                }
                composerD.t();
                composerD.t();
                composerD.l();
                if (d.P()) {
                    d.X();
                }
                function6 = function11;
                function5 = function9;
            } else {
                optionPickerItemDisplayModel2 = optionPickerItemDisplayModel;
                composerD.r();
                function5 = function3;
                function6 = function4;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: dm.o0
                    public final Object invoke(Object obj, Object obj2) {
                        return OptionPickerItemKt.OptionPickerItem$lambda$4(modifier, optionPickerItemDisplayModel2, function5, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function4 = function2;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i11 != 0) {
                function7 = null;
            } else {
                function7 = function3;
            }
            if (i4 != 0) {
                function8 = null;
            } else {
                function8 = function4;
            }
            if (d.P()) {
                d.Y(2079549340, i3, -1, "com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerItem (OptionPickerItem.kt:68)");
            }
            f = 8;
            i6 = i3;
            Modifier modifierR7 = o2.r(modifier, 0.0f, h.h(f), h.h(f), 0.0f, 9, (Object) null);
            boolean enabled4 = optionPickerItemDisplayModel.getEnabled();
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = l.a();
                composerD.I(objO);
            }
            m mVar4 = (m) objO;
            if ((i6 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            i7 = i6 & 112;
            if (i7 == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z2 | z3;
            objO2 = composerD.O();
            if (z4) {
                objO2 = new Function0() { // from class: dm.h0
                    public final Object invoke() {
                        return OptionPickerItemKt.OptionPickerItem$lambda$1$0(function7, optionPickerItemDisplayModel);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function0() { // from class: dm.h0
                    public final Object invoke() {
                        return OptionPickerItemKt.OptionPickerItem$lambda$1$0(function7, optionPickerItemDisplayModel);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF10 = z.f(modifierR7, mVar4, (e1) null, enabled4, (String) null, (j) null, (Function0) objO2, 24, (Object) null);
            if (i7 == 32) {
                z5 = true;
            } else {
                z5 = false;
            }
            objO3 = composerD.O();
            if (z5) {
                objO3 = new Function1() { // from class: dm.i0
                    public final Object invoke(Object obj) {
                        return OptionPickerItemKt.OptionPickerItem$lambda$2$0(optionPickerItemDisplayModel, (d3.f0) obj);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function1() { // from class: dm.i0
                    public final Object invoke(Object obj) {
                        return OptionPickerItemKt.OptionPickerItem$lambda$2$0(optionPickerItemDisplayModel, (d3.f0) obj);
                    }
                };
                composerD.I(objO3);
            }
            Modifier modifierF11 = u.f(modifierF10, false, (Function1) objO3, 1, (Object) null);
            if (optionPickerItemDisplayModel.getEnabled()) {
                f2 = 0.5f;
            } else {
                f2 = 1.0f;
            }
            Modifier modifierE19 = w0.e(modifierF11, 0.0f, 0.0f, f2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (j0) null, 524283, (Object) null);
            aVar2 = e.a;
            u2.d0 d0VarI10 = p.i(aVar2.o(), false);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI16 = composerD.i();
            Modifier modifierE110 = c.e(composerD, modifierE19);
            aVar3 = g.y0;
            function0A = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarI10, aVar3.e());
            q3.b(composerA, c0VarI16, aVar3.g());
            function2B = aVar3.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE110, aVar3.f());
            vVar = v.a;
            composerD.v(708657015);
            modifier2 = Modifier.a;
            Modifier modifierH7 = g3.h(modifier2, 0.0f, 1, (Object) null);
            if (optionPickerItemDisplayModel.isSelected()) {
                composerD.v(708579762);
                tVarA = androidx.compose.foundation.u.a(h.h(2), a.a(j70.c.hyperion_blue_600, composerD, 0));
                composerD.t();
            } else {
                composerD.v(708790004);
                tVarA = androidx.compose.foundation.u.a(h.h(1), a.a(j70.c.linking_divider, composerD, 0));
                composerD.t();
            }
            float f6 = 12;
            Modifier modifierA4 = c2.e.a(androidx.compose.foundation.m.g(modifierH7, tVarA, n0.h.d(h.h(f6))), n0.h.d(h.h(f6)));
            u2.d0 d0VarI11 = p.i(aVar2.o(), false);
            iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI17 = composerD.i();
            Modifier modifierE111 = c.e(composerD, modifierA4);
            function0A2 = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarI11, aVar3.e());
            q3.b(composerA2, c0VarI17, aVar3.g());
            function2B2 = aVar3.b();
            if (composerA2.C()) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            } else {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE111, aVar3.f());
            composerD.v(-77289135);
            Modifier modifierN7 = o2.n(vVar.k(modifier2, aVar2.e()), h.h(f6));
            i iVar4 = i.a;
            u2.d0 d0VarB4 = b3.b(iVar4.j(), aVar2.l(), composerD, 0);
            iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI18 = composerD.i();
            Modifier modifierE112 = c.e(composerD, modifierN7);
            function0A3 = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A3);
            } else {
                composerD.j();
            }
            composerA3 = q3.a(composerD);
            q3.b(composerA3, d0VarB4, aVar3.e());
            q3.b(composerA3, c0VarI18, aVar3.g());
            function2B3 = aVar3.b();
            if (composerA3.C()) {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            } else {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            }
            q3.b(composerA3, modifierE112, aVar3.f());
            f3Var = f3.a;
            composerD.v(1280412757);
            imageRes = optionPickerItemDisplayModel.getImageRes();
            if (imageRes instanceof String) {
                charSequence = (CharSequence) imageRes;
                if (charSequence.length() > 0) {
                    composerD.v(872593206);
                    if (imageRes instanceof Integer) {
                        composerD.v(872593795);
                        zIsValidResourceId = isValidResourceId((Context) composerD.p(AndroidCompositionLocals_androidKt.g()), imageRes);
                        composerD.t();
                    } else {
                        composerD.v(1280605106);
                        composerD.t();
                        zIsValidResourceId = false;
                    }
                    composerD.t();
                } else {
                    composerD.v(872593206);
                    if (imageRes instanceof Integer) {
                        composerD.v(872593795);
                        zIsValidResourceId = isValidResourceId((Context) composerD.p(AndroidCompositionLocals_androidKt.g()), imageRes);
                        composerD.t();
                    } else {
                        composerD.v(1280605106);
                        composerD.t();
                        zIsValidResourceId = false;
                    }
                    composerD.t();
                }
            } else {
                composerD.v(872593206);
                if (imageRes instanceof Integer) {
                    composerD.v(872593795);
                    zIsValidResourceId = isValidResourceId((Context) composerD.p(AndroidCompositionLocals_androidKt.g()), imageRes);
                    composerD.t();
                } else {
                    composerD.v(1280605106);
                    composerD.t();
                    zIsValidResourceId = false;
                }
                composerD.t();
            }
            if (zIsValidResourceId) {
                composerD.v(1280736892);
                fVarA = k.g(k.e(k.u(rb.g.a(new f.a((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).c(imageRes), true), R.drawable.ic_placeholder), R.drawable.ic_placeholder), R.drawable.ic_placeholder).a();
                composerD.t();
            } else {
                composerD.v(1281222289);
                composerD.t();
                fVarA = null;
            }
            if (fVarA != null) {
                composerD.v(1281367959);
                Modifier modifierB13 = f3Var.b(g3.r(modifier2, h.h(48)), aVar2.i());
                u2.d0 d0VarI12 = p.i(aVar2.o(), false);
                iHashCode5 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI19 = composerD.i();
                Modifier modifierE113 = c.e(composerD, modifierB13);
                function0A5 = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A5);
                } else {
                    composerD.j();
                }
                composerA5 = q3.a(composerD);
                q3.b(composerA5, d0VarI12, aVar3.e());
                q3.b(composerA5, c0VarI19, aVar3.g());
                function2B5 = aVar3.b();
                if (composerA5.C()) {
                    composerA5.I(Integer.valueOf(iHashCode5));
                    composerA5.e(Integer.valueOf(iHashCode5), function2B5);
                } else {
                    composerA5.I(Integer.valueOf(iHashCode5));
                    composerA5.e(Integer.valueOf(iHashCode5), function2B5);
                }
                q3.b(composerA5, modifierE113, aVar3.f());
                accessibility2 = optionPickerItemDisplayModel.getAccessibility();
                if (accessibility2 != null) {
                    imageContentDescription = accessibility2.getImageContentDescription();
                } else {
                    imageContentDescription = null;
                }
                f fVar4 = fVarA;
                i8 = iA;
                function9 = function7;
                c = 16;
                r4 = 0;
                i9 = 32;
                bb.t.a(fVar4, imageContentDescription, c2.e.a(g3.f(modifier2, 0.0f, 1, (Object) null), n0.h.d(h.h(f))), (Function1) null, (Function1) null, (e) null, (u2.h) null, 0.0f, (j0) null, 0, false, composerD, 0, 0, 2040);
                composerD = composerD;
                composerD.l();
                j3.a(g3.r(modifier2, h.h(16)), composerD, 6);
            } else {
                i8 = iA;
                function9 = function7;
                c = 16;
                r4 = 0;
                i9 = 32;
                composerD.v(1275706646);
            }
            composerD.t();
            Modifier modifierB14 = f3Var.b(e3.c(f3Var, modifier2, 1.0f, false, 2, (Object) null), aVar2.i());
            u2.d0 d0VarA4 = b0.a(iVar4.k(), aVar2.k(), composerD, (int) r4);
            iHashCode4 = Long.hashCode(k1.g.b(composerD, (int) r4));
            c0 c0VarI110 = composerD.i();
            Modifier modifierE114 = c.e(composerD, modifierB14);
            function0A4 = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A4);
            } else {
                composerD.j();
            }
            composerA4 = q3.a(composerD);
            q3.b(composerA4, d0VarA4, aVar3.e());
            q3.b(composerA4, c0VarI110, aVar3.g());
            function2B4 = aVar3.b();
            if (composerA4.C()) {
                composerA4.I(Integer.valueOf(iHashCode4));
                composerA4.e(Integer.valueOf(iHashCode4), function2B4);
            } else {
                composerA4.I(Integer.valueOf(iHashCode4));
                composerA4.e(Integer.valueOf(iHashCode4), function2B4);
            }
            q3.b(composerA4, modifierE114, aVar3.f());
            f0Var = f0.a;
            composerD.v(1219918362);
            if (optionPickerItemDisplayModel.getStyleLabel() != null) {
                modifier3 = modifier2;
                composerD.v(1213174528);
            } else {
                modifier3 = modifier2;
                composerD.v(1213174528);
            }
            composerD.t();
            Modifier modifierH8 = g3.h(modifier3, 0.0f, 1, (Object) null);
            if (i7 == i9) {
                r11 = 1;
            } else {
                r11 = r4;
            }
            objO4 = composerD.O();
            if (r11 == 0) {
                objO4 = new Function1() { // from class: dm.j0
                    public final Object invoke(Object obj) {
                        return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$0$0(optionPickerItemDisplayModel, (d3.f0) obj);
                    }
                };
                composerD.I(objO4);
            } else {
                objO4 = new Function1() { // from class: dm.j0
                    public final Object invoke(Object obj) {
                        return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$0$0(optionPickerItemDisplayModel, (d3.f0) obj);
                    }
                };
                composerD.I(objO4);
            }
            Modifier modifierN8 = o2.n(u.f(modifierH8, (boolean) r4, (Function1) objO4, 1, (Object) null), optionPickerItemDisplayModel.m116getNamePaddingD9Ej5fM());
            int iM117getNameTextAlignmente0LSkKk4 = optionPickerItemDisplayModel.m117getNameTextAlignmente0LSkKk();
            String name4 = optionPickerItemDisplayModel.getName();
            long jA10 = a.a(j70.c.hyperion_slate_900, composerD, (int) r4);
            r41 = r4;
            k3.k[] kVarArr7 = new k3.k[1];
            kVarArr7[r41 == true ? 1 : 0] = s.b(j70.f.inspiretwdc_black, (d0) null, 0, 0, 14, (Object) null);
            k3.l lVarB7 = k3.m.b(kVarArr7);
            long jF10 = w.f(c);
            long jF11 = w.f(24);
            aVar4 = d0.b;
            Composer composer6 = composerD;
            af.g(name4, modifierN8, jA10, (i3) null, jF10, (y) null, aVar4.c(), lVarB7, 0L, (r3.k) null, r3.j.h(iM117getNameTextAlignmente0LSkKk4), jF11, 0, false, 0, 0, (Function1) null, (z2) null, composer6, 1597440, 48, 258856);
            composerD = composer6;
            if (optionPickerItemDisplayModel.getSubtitle() == null) {
                composerD.v(1221557299);
            } else {
                composerD.v(1221557300);
                Modifier modifierB15 = f0Var.b(o2.r(g3.h(modifier3, 0.0f, 1, (Object) null), 0.0f, h.h(4), 0.0f, 0.0f, 13, (Object) null), aVar2.g());
                subtitleMinHeight = optionPickerItemDisplayModel.getSubtitleMinHeight();
                if (subtitleMinHeight != null) {
                    fC = h.h(subtitleMinHeight.intValue());
                } else {
                    fC = h.b.c();
                }
                Modifier modifierB16 = g3.b(modifierB15, 0.0f, fC, 1, (Object) null);
                if (i7 == 32) {
                    r12 = 1;
                } else {
                    r12 = r41 == true ? 1 : 0;
                }
                objO5 = composerD.O();
                if (r12 == 0) {
                    objO5 = new Function1() { // from class: dm.k0
                        public final Object invoke(Object obj) {
                            return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$1$0$0(optionPickerItemDisplayModel, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO5);
                } else {
                    objO5 = new Function1() { // from class: dm.k0
                        public final Object invoke(Object obj) {
                            return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$1$0$0(optionPickerItemDisplayModel, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                Modifier modifierF12 = u.f(modifierB16, (boolean) r41, (Function1) objO5, 1, (Object) null);
                String subtitle4 = optionPickerItemDisplayModel.getSubtitle();
                long jA11 = a.a(j70.c.hyperion_cool_gray_700, composerD, r41 == true ? 1 : 0);
                k3.k[] kVarArr8 = new k3.k[1];
                kVarArr8[r41 == true ? 1 : 0] = s.b(j70.f.twdc_font_medium, (d0) null, 0, 0, 14, (Object) null);
                k3.l lVarB8 = k3.m.b(kVarArr8);
                long jF12 = w.f(14);
                d0 d0VarF4 = aVar4.f();
                int iM118getSubtitleTextAlignmente0LSkKk4 = optionPickerItemDisplayModel.m118getSubtitleTextAlignmente0LSkKk();
                int iB4 = r3.v.a.b();
                subtitleMaxLines = optionPickerItemDisplayModel.getSubtitleMaxLines();
                if (subtitleMaxLines != null) {
                    iIntValue = subtitleMaxLines.intValue();
                } else {
                    iIntValue = Integer.MAX_VALUE;
                }
                af.g(subtitle4, modifierF12, jA11, (i3) null, jF12, (y) null, d0VarF4, lVarB8, 0L, (r3.k) null, r3.j.h(iM118getSubtitleTextAlignmente0LSkKk4), 0L, iB4, false, iIntValue, 0, (Function1) null, (z2) null, composerD, 1597440, 384, 240424);
                composerD = composerD;
                Unit unit7 = Unit.INSTANCE;
            }
            composerD.t();
            buttonLabel = optionPickerItemDisplayModel.getButtonLabel();
            if (buttonLabel == null) {
                composerD.v(1222880162);
                composerD.t();
                i10 = i7;
                modifier4 = modifier3;
                function11 = function8;
            } else {
                composerD.v(1222880163);
                if (!optionPickerItemDisplayModel.isSelected()) {
                    composerD.h(i8);
                    if (d.P()) {
                        d.X();
                    }
                    d3VarF2 = composerD.F();
                    if (d3VarF2 != null) {
                        final Function1 function18 = function8;
                        final Function1 function19 = function9;
                        d3VarF2.a(new Function2() { // from class: dm.l0
                            public final Object invoke(Object obj, Object obj2) {
                                return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$2$0(modifier, optionPickerItemDisplayModel, function19, function18, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                function10 = function8;
                Modifier modifier8 = modifier3;
                Modifier modifierR8 = o2.r(modifier8, 0.0f, h.h(f), 0.0f, 0.0f, 13, (Object) null);
                accessibility = optionPickerItemDisplayModel.getAccessibility();
                if (accessibility != null) {
                    buttonLabelContentDescription = "";
                } else {
                    buttonLabelContentDescription = "";
                }
                Modifier modifierP7 = o2.p(modifier8, 0.0f, h.h(2), 1, (Object) null);
                if (optionPickerItemDisplayModel.getButtonColor() != null) {
                    composerD.v(-68678304);
                    long jA12 = a.a(optionPickerItemDisplayModel.getButtonColor().intValue(), composerD, 0);
                    composerD.t();
                    i0VarL = i0.l(jA12);
                } else {
                    composerD.v(-68573246);
                    composerD.t();
                    i0VarL = null;
                }
                Modifier modifierP8 = o2.p(modifier8, h.h(f), 0.0f, 2, (Object) null);
                if (i7 == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if ((i6 & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7 | z6;
                objO6 = composerD.O();
                if (z8) {
                    objO6 = new Function0() { // from class: dm.m0
                        public final Object invoke() {
                            return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$2$1$0(optionPickerItemDisplayModel, function10);
                        }
                    };
                    composerD.I(objO6);
                } else {
                    objO6 = new Function0() { // from class: dm.m0
                        public final Object invoke() {
                            return OptionPickerItemKt.OptionPickerItem$lambda$3$0$0$1$2$1$0(optionPickerItemDisplayModel, function10);
                        }
                    };
                    composerD.I(objO6);
                }
                function11 = function10;
                modifier4 = modifier8;
                i10 = i7;
                CustomButtonKt.m102CustomButtonAru_TVg(modifierR8, buttonLabel, buttonLabelContentDescription, i0VarL, 0L, 0L, null, null, 0, modifierP7, modifierP8, (Function0) objO6, composerD, 805306374, 6, 496);
                Unit unit8 = Unit.INSTANCE;
                composerD.t();
            }
            composerD.t();
            composerD.l();
            composerD.t();
            composerD.l();
            composerD.t();
            composerD.l();
            if (optionPickerItemDisplayModel.isSelected()) {
                composerD.v(715650211);
                Modifier modifierK4 = vVar.k(modifier4, aVar2.n());
                if (i10 == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objO7 = composerD.O();
                if (z9) {
                    optionPickerItemDisplayModel2 = optionPickerItemDisplayModel;
                    objO7 = new Function1() { // from class: dm.n0
                        public final Object invoke(Object obj) {
                            return OptionPickerItemKt.OptionPickerItem$lambda$3$1$0(optionPickerItemDisplayModel2, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO7);
                } else {
                    optionPickerItemDisplayModel2 = optionPickerItemDisplayModel;
                    objO7 = new Function1() { // from class: dm.n0
                        public final Object invoke(Object obj) {
                            return OptionPickerItemKt.OptionPickerItem$lambda$3$1$0(optionPickerItemDisplayModel2, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO7);
                }
                TickBadge(u.f(modifierK4, false, (Function1) objO7, 1, (Object) null), composerD, 0);
            } else {
                optionPickerItemDisplayModel2 = optionPickerItemDisplayModel;
                composerD.v(704795840);
            }
            composerD.t();
            composerD.t();
            composerD.l();
            if (d.P()) {
                d.X();
            }
            function6 = function11;
            function5 = function9;
        } else {
            optionPickerItemDisplayModel2 = optionPickerItemDisplayModel;
            composerD.r();
            function5 = function3;
            function6 = function4;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: dm.o0
                public final Object invoke(Object obj, Object obj2) {
                    return OptionPickerItemKt.OptionPickerItem$lambda$4(modifier, optionPickerItemDisplayModel2, function5, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionPickerItem$lambda$1$0(Function1 function1, OptionPickerItemDisplayModel optionPickerItemDisplayModel) {
        if (function1 != null) {
            function1.invoke(optionPickerItemDisplayModel.getId());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionPickerItem$lambda$2$0(OptionPickerItemDisplayModel optionPickerItemDisplayModel, d3.f0 f0Var) {
        String containerContentDescription;
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        OptionPickerItemAccessibility accessibility = optionPickerItemDisplayModel.getAccessibility();
        if (accessibility == null || (containerContentDescription = accessibility.getContainerContentDescription()) == null) {
            containerContentDescription = "";
        }
        d3.d0.d0(f0Var, containerContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionPickerItem$lambda$3$0$0$1$0$0(OptionPickerItemDisplayModel optionPickerItemDisplayModel, d3.f0 f0Var) {
        String titleContentDescription;
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        OptionPickerItemAccessibility accessibility = optionPickerItemDisplayModel.getAccessibility();
        if (accessibility == null || (titleContentDescription = accessibility.getTitleContentDescription()) == null) {
            titleContentDescription = "";
        }
        d3.d0.d0(f0Var, titleContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionPickerItem$lambda$3$0$0$1$1$0$0(OptionPickerItemDisplayModel optionPickerItemDisplayModel, d3.f0 f0Var) {
        String subtitleContentDescription;
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        OptionPickerItemAccessibility accessibility = optionPickerItemDisplayModel.getAccessibility();
        if (accessibility == null || (subtitleContentDescription = accessibility.getSubtitleContentDescription()) == null) {
            subtitleContentDescription = "";
        }
        d3.d0.d0(f0Var, subtitleContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionPickerItem$lambda$3$0$0$1$2$0(Modifier modifier, OptionPickerItemDisplayModel optionPickerItemDisplayModel, Function1 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        OptionPickerItem(modifier, optionPickerItemDisplayModel, function1, function2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionPickerItem$lambda$3$0$0$1$2$1$0(OptionPickerItemDisplayModel optionPickerItemDisplayModel, Function1 function1) {
        if (optionPickerItemDisplayModel.getEnabled() && function1 != null) {
            function1.invoke(optionPickerItemDisplayModel.getId());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionPickerItem$lambda$3$1$0(OptionPickerItemDisplayModel optionPickerItemDisplayModel, d3.f0 f0Var) {
        String tickContentDescription;
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        OptionPickerItemAccessibility accessibility = optionPickerItemDisplayModel.getAccessibility();
        if (accessibility == null || (tickContentDescription = accessibility.getTickContentDescription()) == null) {
            tickContentDescription = "";
        }
        d3.d0.d0(f0Var, tickContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionPickerItem$lambda$4(Modifier modifier, OptionPickerItemDisplayModel optionPickerItemDisplayModel, Function1 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        OptionPickerItem(modifier, optionPickerItemDisplayModel, function1, function2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0120  */
    /* JADX WARN: Code duplicated, block: B:102:0x0128  */
    /* JADX WARN: Code duplicated, block: B:105:0x016a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0176  */
    /* JADX WARN: Code duplicated, block: B:109:0x017a  */
    /* JADX WARN: Code duplicated, block: B:112:0x019b  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:117:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:119:0x0249  */
    /* JADX WARN: Code duplicated, block: B:122:0x0259  */
    /* JADX WARN: Code duplicated, block: B:123:0x025b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0261  */
    /* JADX WARN: Code duplicated, block: B:127:0x0263  */
    /* JADX WARN: Code duplicated, block: B:130:0x026d  */
    /* JADX WARN: Code duplicated, block: B:131:0x026f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0279  */
    /* JADX WARN: Code duplicated, block: B:135:0x027c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0286  */
    /* JADX WARN: Code duplicated, block: B:140:0x028e  */
    /* JADX WARN: Code duplicated, block: B:143:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:146:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:149:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x009c  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:93:0x0105  */
    /* JADX WARN: Code duplicated, block: B:96:0x0117  */
    /* JADX WARN: Code duplicated, block: B:97:0x0119  */
    public static final void PickerItemStyleLabel(String str, Integer num, final int i, final int i2, Integer num2, final int i3, final int i4, String str2, Composer composer, final int i5, final int i6) {
        final String str3;
        int i7;
        Integer num3;
        int i8;
        int i9;
        Integer num4;
        int i10;
        int i11;
        int i12;
        boolean z;
        final Integer num5;
        final Integer num6;
        final String str4;
        final String str5;
        d3 d3VarF;
        final Integer num7;
        final String str6;
        Modifier.a aVar;
        boolean z2;
        Object objO;
        int i13;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        int i14;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        Object objO2;
        int i15;
        int i16;
        int i17;
        int i18;
        Composer composerD = composer.D(1682234656);
        int i19 = i6 & 1;
        if (i19 != 0) {
            i7 = i5 | 6;
            str3 = str;
        } else if ((i5 & 6) == 0) {
            str3 = str;
            i7 = (composerD.changed(str3) ? 4 : 2) | i5;
        } else {
            str3 = str;
            i7 = i5;
        }
        int i20 = i6 & 2;
        if (i20 == 0) {
            if ((i5 & 48) == 0) {
                num3 = num;
                i7 |= composerD.changed(num3) ? 32 : 16;
            }
            if ((i5 & 384) == 0) {
                i8 = i;
                if (composerD.z(i8)) {
                    i18 = 256;
                } else {
                    i18 = Barcode.ITF;
                }
                i7 |= i18;
            } else {
                i8 = i;
            }
            if ((i5 & 3072) != 0) {
                if (composerD.z(i2)) {
                    i17 = Barcode.PDF417;
                } else {
                    i17 = Barcode.UPC_E;
                }
                i7 |= i17;
            }
            i9 = i6 & 16;
            if (i9 != 0) {
                if ((i5 & 24576) == 0) {
                    num4 = num2;
                    if (composerD.changed(num4)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i7 |= i10;
                }
                if ((i5 & 196608) == 0) {
                    if (composerD.z(i3)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i7 |= i16;
                }
                if ((i5 & 1572864) == 0) {
                    if (composerD.z(i4)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i7 |= i15;
                }
                i11 = i6 & Barcode.ITF;
                if (i11 != 0) {
                    i7 |= 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (composerD.changed(str2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i7 |= i12;
                }
                if ((i7 & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i7 & 1)) {
                    if (i19 != 0) {
                        str3 = null;
                    }
                    if (i20 != 0) {
                        num3 = null;
                    }
                    if (i9 != 0) {
                        num7 = null;
                    } else {
                        num7 = num4;
                    }
                    if (i11 != 0) {
                        str6 = null;
                    } else {
                        str6 = str2;
                    }
                    if (d.P()) {
                        d.Y(1682234656, i7, -1, "com.disney.hkdluilib.view.optionpickerrevamp.PickerItemStyleLabel (OptionPickerItem.kt:260)");
                    }
                    aVar = Modifier.a;
                    if ((29360128 & i7) == 8388608) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO = composerD.O();
                    if (z2 || objO == Composer.a.a()) {
                        objO = new Function1() { // from class: dm.r0
                            public final Object invoke(Object obj) {
                                return OptionPickerItemKt.PickerItemStyleLabel$lambda$0$0(str6, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    i13 = i7;
                    Modifier modifierF = u.f(aVar, false, (Function1) objO, 1, (Object) null);
                    String str7 = str6;
                    u2.d0 d0VarB = b3.b(i.a.j(), e.a.i(), composerD, 48);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI = composerD.i();
                    Modifier modifierE = c.e(composerD, modifierF);
                    g.a aVar2 = g.y0;
                    function0A = aVar2.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarB, aVar2.e());
                    q3.b(composerA, c0VarI, aVar2.g());
                    function2B = aVar2.b();
                    if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE, aVar2.f());
                    f3 f3Var = f3.a;
                    if (num3 != null) {
                        composerD.v(1492566719);
                        Resources resources = ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources();
                        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                        i14 = 16384;
                        float fConvertDimensionResToDp = DimensionExtensionsKt.convertDimensionResToDp(i8, resources, Integer.valueOf(j70.d.margin_normal), composerD, (i13 >> 6) & 14, 0);
                        Resources resources2 = ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources();
                        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
                        d1.c(b3.d.c(num3.intValue(), composerD, (i13 >> 3) & 14), (String) null, o2.r(g3.t(aVar, fConvertDimensionResToDp, DimensionExtensionsKt.convertDimensionResToDp(i2, resources2, Integer.valueOf(j70.d.margin_normal), composerD, (i13 >> 9) & 14, 0)), 0.0f, 0.0f, h.h(5), 0.0f, 11, (Object) null), (e) null, (u2.h) null, 0.0f, (j0) null, composerD, 48, 120);
                        composerD = composerD;
                    } else {
                        i14 = 16384;
                        composerD.v(1480849246);
                    }
                    composerD.t();
                    if ((i13 & 57344) == i14) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((i13 & 14) == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z8 = z3 | z4;
                    if ((i13 & 458752) == 131072) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z9 = z8 | z5;
                    if ((i13 & 3670016) == 1048576) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z9 | z6;
                    objO2 = composerD.O();
                    if (z7 || objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: dm.s0
                            public final Object invoke(Object obj) {
                                return OptionPickerItemKt.PickerItemStyleLabel$lambda$1$0$0(num7, str3, i3, i4, (Context) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    androidx.compose.ui.viewinterop.d.a((Function1) objO2, aVar, (Function1) null, composerD, 48, 4);
                    composerD.l();
                    if (d.P()) {
                        d.X();
                    }
                    num6 = num7;
                    num5 = num3;
                    str4 = str7;
                } else {
                    composerD.r();
                    num5 = num3;
                    num6 = num4;
                    str4 = str2;
                }
                str5 = str3;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: dm.t0
                        public final Object invoke(Object obj, Object obj2) {
                            return OptionPickerItemKt.PickerItemStyleLabel$lambda$2(str5, num5, i, i2, num6, i3, i4, str4, i5, i6, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i7 |= 24576;
            num4 = num2;
            if ((i5 & 196608) == 0) {
                if (composerD.z(i3)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i7 |= i16;
            }
            if ((i5 & 1572864) == 0) {
                if (composerD.z(i4)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i7 |= i15;
            }
            i11 = i6 & Barcode.ITF;
            if (i11 != 0) {
                i7 |= 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (composerD.changed(str2)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i7 |= i12;
            }
            if ((i7 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i7 & 1)) {
                if (i19 != 0) {
                    str3 = null;
                }
                if (i20 != 0) {
                    num3 = null;
                }
                if (i9 != 0) {
                    num7 = null;
                } else {
                    num7 = num4;
                }
                if (i11 != 0) {
                    str6 = null;
                } else {
                    str6 = str2;
                }
                if (d.P()) {
                    d.Y(1682234656, i7, -1, "com.disney.hkdluilib.view.optionpickerrevamp.PickerItemStyleLabel (OptionPickerItem.kt:260)");
                }
                aVar = Modifier.a;
                if ((29360128 & i7) == 8388608) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO = composerD.O();
                if (z2) {
                    objO = new Function1() { // from class: dm.r0
                        public final Object invoke(Object obj) {
                            return OptionPickerItemKt.PickerItemStyleLabel$lambda$0$0(str6, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: dm.r0
                        public final Object invoke(Object obj) {
                            return OptionPickerItemKt.PickerItemStyleLabel$lambda$0$0(str6, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                i13 = i7;
                Modifier modifierF2 = u.f(aVar, false, (Function1) objO, 1, (Object) null);
                String str8 = str6;
                u2.d0 d0VarB2 = b3.b(i.a.j(), e.a.i(), composerD, 48);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = c.e(composerD, modifierF2);
                g.a aVar3 = g.y0;
                function0A = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarB2, aVar3.e());
                q3.b(composerA, c0VarI2, aVar3.g());
                function2B = aVar3.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE2, aVar3.f());
                f3 f3Var2 = f3.a;
                if (num3 != null) {
                    composerD.v(1492566719);
                    Resources resources3 = ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources();
                    Intrinsics.checkNotNullExpressionValue(resources3, "getResources(...)");
                    i14 = 16384;
                    float fConvertDimensionResToDp2 = DimensionExtensionsKt.convertDimensionResToDp(i8, resources3, Integer.valueOf(j70.d.margin_normal), composerD, (i13 >> 6) & 14, 0);
                    Resources resources4 = ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources();
                    Intrinsics.checkNotNullExpressionValue(resources4, "getResources(...)");
                    d1.c(b3.d.c(num3.intValue(), composerD, (i13 >> 3) & 14), (String) null, o2.r(g3.t(aVar, fConvertDimensionResToDp2, DimensionExtensionsKt.convertDimensionResToDp(i2, resources4, Integer.valueOf(j70.d.margin_normal), composerD, (i13 >> 9) & 14, 0)), 0.0f, 0.0f, h.h(5), 0.0f, 11, (Object) null), (e) null, (u2.h) null, 0.0f, (j0) null, composerD, 48, 120);
                    composerD = composerD;
                } else {
                    i14 = 16384;
                    composerD.v(1480849246);
                }
                composerD.t();
                if ((i13 & 57344) == i14) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((i13 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z10 = z3 | z4;
                if ((i13 & 458752) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z11 = z10 | z5;
                if ((i13 & 3670016) == 1048576) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z11 | z6;
                objO2 = composerD.O();
                if (z7) {
                    objO2 = new Function1() { // from class: dm.s0
                        public final Object invoke(Object obj) {
                            return OptionPickerItemKt.PickerItemStyleLabel$lambda$1$0$0(num7, str3, i3, i4, (Context) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: dm.s0
                        public final Object invoke(Object obj) {
                            return OptionPickerItemKt.PickerItemStyleLabel$lambda$1$0$0(num7, str3, i3, i4, (Context) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                androidx.compose.ui.viewinterop.d.a((Function1) objO2, aVar, (Function1) null, composerD, 48, 4);
                composerD.l();
                if (d.P()) {
                    d.X();
                }
                num6 = num7;
                num5 = num3;
                str4 = str8;
            } else {
                composerD.r();
                num5 = num3;
                num6 = num4;
                str4 = str2;
            }
            str5 = str3;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: dm.t0
                    public final Object invoke(Object obj, Object obj2) {
                        return OptionPickerItemKt.PickerItemStyleLabel$lambda$2(str5, num5, i, i2, num6, i3, i4, str4, i5, i6, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i7 |= 48;
        num3 = num;
        if ((i5 & 384) == 0) {
            i8 = i;
            if (composerD.z(i8)) {
                i18 = 256;
            } else {
                i18 = Barcode.ITF;
            }
            i7 |= i18;
        } else {
            i8 = i;
        }
        if ((i5 & 3072) != 0) {
            if (composerD.z(i2)) {
                i17 = Barcode.PDF417;
            } else {
                i17 = Barcode.UPC_E;
            }
            i7 |= i17;
        }
        i9 = i6 & 16;
        if (i9 != 0) {
            if ((i5 & 24576) == 0) {
                num4 = num2;
                if (composerD.changed(num4)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i7 |= i10;
            }
            if ((i5 & 196608) == 0) {
                if (composerD.z(i3)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i7 |= i16;
            }
            if ((i5 & 1572864) == 0) {
                if (composerD.z(i4)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i7 |= i15;
            }
            i11 = i6 & Barcode.ITF;
            if (i11 != 0) {
                i7 |= 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (composerD.changed(str2)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i7 |= i12;
            }
            if ((i7 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i7 & 1)) {
                if (i19 != 0) {
                    str3 = null;
                }
                if (i20 != 0) {
                    num3 = null;
                }
                if (i9 != 0) {
                    num7 = null;
                } else {
                    num7 = num4;
                }
                if (i11 != 0) {
                    str6 = null;
                } else {
                    str6 = str2;
                }
                if (d.P()) {
                    d.Y(1682234656, i7, -1, "com.disney.hkdluilib.view.optionpickerrevamp.PickerItemStyleLabel (OptionPickerItem.kt:260)");
                }
                aVar = Modifier.a;
                if ((29360128 & i7) == 8388608) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO = composerD.O();
                if (z2) {
                    objO = new Function1() { // from class: dm.r0
                        public final Object invoke(Object obj) {
                            return OptionPickerItemKt.PickerItemStyleLabel$lambda$0$0(str6, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: dm.r0
                        public final Object invoke(Object obj) {
                            return OptionPickerItemKt.PickerItemStyleLabel$lambda$0$0(str6, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                i13 = i7;
                Modifier modifierF3 = u.f(aVar, false, (Function1) objO, 1, (Object) null);
                String str9 = str6;
                u2.d0 d0VarB3 = b3.b(i.a.j(), e.a.i(), composerD, 48);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = c.e(composerD, modifierF3);
                g.a aVar4 = g.y0;
                function0A = aVar4.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarB3, aVar4.e());
                q3.b(composerA, c0VarI3, aVar4.g());
                function2B = aVar4.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE3, aVar4.f());
                f3 f3Var3 = f3.a;
                if (num3 != null) {
                    composerD.v(1492566719);
                    Resources resources5 = ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources();
                    Intrinsics.checkNotNullExpressionValue(resources5, "getResources(...)");
                    i14 = 16384;
                    float fConvertDimensionResToDp3 = DimensionExtensionsKt.convertDimensionResToDp(i8, resources5, Integer.valueOf(j70.d.margin_normal), composerD, (i13 >> 6) & 14, 0);
                    Resources resources6 = ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources();
                    Intrinsics.checkNotNullExpressionValue(resources6, "getResources(...)");
                    d1.c(b3.d.c(num3.intValue(), composerD, (i13 >> 3) & 14), (String) null, o2.r(g3.t(aVar, fConvertDimensionResToDp3, DimensionExtensionsKt.convertDimensionResToDp(i2, resources6, Integer.valueOf(j70.d.margin_normal), composerD, (i13 >> 9) & 14, 0)), 0.0f, 0.0f, h.h(5), 0.0f, 11, (Object) null), (e) null, (u2.h) null, 0.0f, (j0) null, composerD, 48, 120);
                    composerD = composerD;
                } else {
                    i14 = 16384;
                    composerD.v(1480849246);
                }
                composerD.t();
                if ((i13 & 57344) == i14) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((i13 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z12 = z3 | z4;
                if ((i13 & 458752) == 131072) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z13 = z12 | z5;
                if ((i13 & 3670016) == 1048576) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z13 | z6;
                objO2 = composerD.O();
                if (z7) {
                    objO2 = new Function1() { // from class: dm.s0
                        public final Object invoke(Object obj) {
                            return OptionPickerItemKt.PickerItemStyleLabel$lambda$1$0$0(num7, str3, i3, i4, (Context) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: dm.s0
                        public final Object invoke(Object obj) {
                            return OptionPickerItemKt.PickerItemStyleLabel$lambda$1$0$0(num7, str3, i3, i4, (Context) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                androidx.compose.ui.viewinterop.d.a((Function1) objO2, aVar, (Function1) null, composerD, 48, 4);
                composerD.l();
                if (d.P()) {
                    d.X();
                }
                num6 = num7;
                num5 = num3;
                str4 = str9;
            } else {
                composerD.r();
                num5 = num3;
                num6 = num4;
                str4 = str2;
            }
            str5 = str3;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: dm.t0
                    public final Object invoke(Object obj, Object obj2) {
                        return OptionPickerItemKt.PickerItemStyleLabel$lambda$2(str5, num5, i, i2, num6, i3, i4, str4, i5, i6, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i7 |= 24576;
        num4 = num2;
        if ((i5 & 196608) == 0) {
            if (composerD.z(i3)) {
                i16 = 131072;
            } else {
                i16 = 65536;
            }
            i7 |= i16;
        }
        if ((i5 & 1572864) == 0) {
            if (composerD.z(i4)) {
                i15 = 1048576;
            } else {
                i15 = 524288;
            }
            i7 |= i15;
        }
        i11 = i6 & Barcode.ITF;
        if (i11 != 0) {
            i7 |= 12582912;
        } else if ((i5 & 12582912) == 0) {
            if (composerD.changed(str2)) {
                i12 = 8388608;
            } else {
                i12 = 4194304;
            }
            i7 |= i12;
        }
        if ((i7 & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i7 & 1)) {
            if (i19 != 0) {
                str3 = null;
            }
            if (i20 != 0) {
                num3 = null;
            }
            if (i9 != 0) {
                num7 = null;
            } else {
                num7 = num4;
            }
            if (i11 != 0) {
                str6 = null;
            } else {
                str6 = str2;
            }
            if (d.P()) {
                d.Y(1682234656, i7, -1, "com.disney.hkdluilib.view.optionpickerrevamp.PickerItemStyleLabel (OptionPickerItem.kt:260)");
            }
            aVar = Modifier.a;
            if ((29360128 & i7) == 8388608) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO = composerD.O();
            if (z2) {
                objO = new Function1() { // from class: dm.r0
                    public final Object invoke(Object obj) {
                        return OptionPickerItemKt.PickerItemStyleLabel$lambda$0$0(str6, (d3.f0) obj);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function1() { // from class: dm.r0
                    public final Object invoke(Object obj) {
                        return OptionPickerItemKt.PickerItemStyleLabel$lambda$0$0(str6, (d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            i13 = i7;
            Modifier modifierF4 = u.f(aVar, false, (Function1) objO, 1, (Object) null);
            String str10 = str6;
            u2.d0 d0VarB4 = b3.b(i.a.j(), e.a.i(), composerD, 48);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = c.e(composerD, modifierF4);
            g.a aVar5 = g.y0;
            function0A = aVar5.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarB4, aVar5.e());
            q3.b(composerA, c0VarI4, aVar5.g());
            function2B = aVar5.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE4, aVar5.f());
            f3 f3Var4 = f3.a;
            if (num3 != null) {
                composerD.v(1492566719);
                Resources resources7 = ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources();
                Intrinsics.checkNotNullExpressionValue(resources7, "getResources(...)");
                i14 = 16384;
                float fConvertDimensionResToDp4 = DimensionExtensionsKt.convertDimensionResToDp(i8, resources7, Integer.valueOf(j70.d.margin_normal), composerD, (i13 >> 6) & 14, 0);
                Resources resources8 = ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources();
                Intrinsics.checkNotNullExpressionValue(resources8, "getResources(...)");
                d1.c(b3.d.c(num3.intValue(), composerD, (i13 >> 3) & 14), (String) null, o2.r(g3.t(aVar, fConvertDimensionResToDp4, DimensionExtensionsKt.convertDimensionResToDp(i2, resources8, Integer.valueOf(j70.d.margin_normal), composerD, (i13 >> 9) & 14, 0)), 0.0f, 0.0f, h.h(5), 0.0f, 11, (Object) null), (e) null, (u2.h) null, 0.0f, (j0) null, composerD, 48, 120);
                composerD = composerD;
            } else {
                i14 = 16384;
                composerD.v(1480849246);
            }
            composerD.t();
            if ((i13 & 57344) == i14) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((i13 & 14) == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z14 = z3 | z4;
            if ((i13 & 458752) == 131072) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z15 = z14 | z5;
            if ((i13 & 3670016) == 1048576) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = z15 | z6;
            objO2 = composerD.O();
            if (z7) {
                objO2 = new Function1() { // from class: dm.s0
                    public final Object invoke(Object obj) {
                        return OptionPickerItemKt.PickerItemStyleLabel$lambda$1$0$0(num7, str3, i3, i4, (Context) obj);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function1() { // from class: dm.s0
                    public final Object invoke(Object obj) {
                        return OptionPickerItemKt.PickerItemStyleLabel$lambda$1$0$0(num7, str3, i3, i4, (Context) obj);
                    }
                };
                composerD.I(objO2);
            }
            androidx.compose.ui.viewinterop.d.a((Function1) objO2, aVar, (Function1) null, composerD, 48, 4);
            composerD.l();
            if (d.P()) {
                d.X();
            }
            num6 = num7;
            num5 = num3;
            str4 = str10;
        } else {
            composerD.r();
            num5 = num3;
            num6 = num4;
            str4 = str2;
        }
        str5 = str3;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: dm.t0
                public final Object invoke(Object obj, Object obj2) {
                    return OptionPickerItemKt.PickerItemStyleLabel$lambda$2(str5, num5, i, i2, num6, i3, i4, str4, i5, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PickerItemStyleLabel$lambda$0$0(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        if (str == null) {
            str = "";
        }
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StyleTextView PickerItemStyleLabel$lambda$1$0$0(Integer num, String str, int i, int i2, Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        StyleTextView styleTextView = new StyleTextView(context, null, 0, 6, null);
        styleTextView.bind(num != null ? new StyleTextViewDisplayModel(null, null, str, num.intValue(), i, i2, 0, 0, null, null, 963, null) : new StyleTextViewDisplayModel(null, null, str, 0, i, i2, 0, 0, null, null, 971, null));
        return styleTextView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PickerItemStyleLabel$lambda$2(String str, Integer num, int i, int i2, Integer num2, int i3, int i4, String str2, int i5, int i6, Composer composer, int i7) {
        PickerItemStyleLabel(str, num, i, i2, num2, i3, i4, str2, composer, k2.a(i5 | 1), i6);
        return Unit.INSTANCE;
    }

    public static final void PreviewListPicker2(Composer composer, final int i) {
        Composer composerD = composer.D(-411315576);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(-411315576, i, -1, "com.disney.hkdluilib.view.optionpickerrevamp.PreviewListPicker2 (OptionPickerItem.kt:339)");
            }
            b.a aVar = new b.a(2);
            Modifier modifierD = androidx.compose.foundation.h.d(g3.f(Modifier.a, 0.0f, 1, (Object) null), a.a(j70.c.white, composerD, 0), (x1) null, 2, (Object) null);
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: dm.g0
                    public final Object invoke(Object obj) {
                        return OptionPickerItemKt.PreviewListPicker2$lambda$0$0((LazyGridScope) obj);
                    }
                };
                composerD.I(objO);
            }
            LazyGridDslKt.LazyVerticalGrid(aVar, modifierD, (LazyGridState) null, (r2) null, false, (i.m) null, (i.e) null, (c0.w0) null, false, (OverscrollEffect) null, (Function1) objO, composerD, 0, 6, 1020);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: dm.q0
                public final Object invoke(Object obj, Object obj2) {
                    return OptionPickerItemKt.PreviewListPicker2$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewListPicker2$lambda$0$0(LazyGridScope lazyGridScope) {
        Intrinsics.checkNotNullParameter(lazyGridScope, "$this$LazyVerticalGrid");
        LazyGridScope.items$default(lazyGridScope, 2, (Function1) null, (Function2) null, (Function1) null, ComposableSingletons$OptionPickerItemKt.INSTANCE.m100getLambda$1595815133$hkdl_ui_lib_release(), 14, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewListPicker2$lambda$1(int i, Composer composer, int i2) {
        PreviewListPicker2(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PreviewListPicker3(Composer composer, final int i) {
        Composer composerD = composer.D(-940234615);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(-940234615, i, -1, "com.disney.hkdluilib.view.optionpickerrevamp.PreviewListPicker3 (OptionPickerItem.kt:376)");
            }
            b.a aVar = new b.a(1);
            Modifier modifierD = androidx.compose.foundation.h.d(g3.f(Modifier.a, 0.0f, 1, (Object) null), a.a(j70.c.white, composerD, 0), (x1) null, 2, (Object) null);
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: dm.x0
                    public final Object invoke(Object obj) {
                        return OptionPickerItemKt.PreviewListPicker3$lambda$0$0((LazyGridScope) obj);
                    }
                };
                composerD.I(objO);
            }
            LazyGridDslKt.LazyVerticalGrid(aVar, modifierD, (LazyGridState) null, (r2) null, false, (i.m) null, (i.e) null, (c0.w0) null, false, (OverscrollEffect) null, (Function1) objO, composerD, 0, 6, 1020);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: dm.y0
                public final Object invoke(Object obj, Object obj2) {
                    return OptionPickerItemKt.PreviewListPicker3$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewListPicker3$lambda$0$0(LazyGridScope lazyGridScope) {
        Intrinsics.checkNotNullParameter(lazyGridScope, "$this$LazyVerticalGrid");
        LazyGridScope.items$default(lazyGridScope, 3, (Function1) null, (Function2) null, (Function1) null, ComposableSingletons$OptionPickerItemKt.INSTANCE.m101getLambda$2124734172$hkdl_ui_lib_release(), 14, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewListPicker3$lambda$1(int i, Composer composer, int i2) {
        PreviewListPicker3(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PreviewPicker(Composer composer, final int i) {
        Composer composerD = composer.D(-1935249436);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(-1935249436, i, -1, "com.disney.hkdluilib.view.optionpickerrevamp.PreviewPicker (OptionPickerItem.kt:315)");
            }
            Modifier modifierD = androidx.compose.foundation.h.d(g3.h(Modifier.a, 0.0f, 1, (Object) null), a.a(j70.c.white, composerD, 0), (x1) null, 2, (Object) null);
            OptionPickerItemDisplayModel optionPickerItemDisplayModel = new OptionPickerItemDisplayModel("123", false, "Option 1 testing long stringtesting long stringtesting long stringtesting long stringtesting long string", 0, 0.0f, null, 0, null, null, "Customize", null, Integer.valueOf(R.drawable.cokedemo), null, 0, 0, null, null, null, 0, 0, false, 2090488, null);
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function1() { // from class: dm.u0
                    public final Object invoke(Object obj) {
                        return OptionPickerItemKt.PreviewPicker$lambda$0$0((String) obj);
                    }
                };
                composerD.I(objO);
            }
            Function1 function1 = (Function1) objO;
            Object objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: dm.v0
                    public final Object invoke(Object obj) {
                        return OptionPickerItemKt.PreviewPicker$lambda$1$0((String) obj);
                    }
                };
                composerD.I(objO2);
            }
            OptionPickerItem(modifierD, optionPickerItemDisplayModel, function1, (Function1) objO2, composerD, 3456, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: dm.w0
                public final Object invoke(Object obj, Object obj2) {
                    return OptionPickerItemKt.PreviewPicker$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewPicker$lambda$0$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        LogInstrumentation.d("OptionPickerItem", "PreviewPicker: clicked id " + str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewPicker$lambda$1$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        LogInstrumentation.d("OptionPickerItem", "PreviewPicker: clicked custom id " + str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewPicker$lambda$2(int i, Composer composer, int i2) {
        PreviewPicker(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TickBadge(final Modifier modifier, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer composerD = composer.D(1168035485);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (d.P()) {
                d.Y(1168035485, i2, -1, "com.disney.hkdluilib.view.optionpickerrevamp.TickBadge (OptionPickerItem.kt:412)");
            }
            Modifier modifierA = y1.p.a(g3.r(e2.e(modifier, h.h(8), h.h(-8)), h.h(24)), 1.0f);
            e.a aVar = e.a;
            u2.d0 d0VarI = p.i(aVar.e(), false);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierA);
            g.a aVar2 = g.y0;
            Function0 function0A = aVar2.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            v vVar = v.a;
            Modifier modifierH = androidx.compose.foundation.m.h(Modifier.a, h.h(2), i0.b.j(), n0.h.g());
            u2.d0 d0VarI2 = p.i(aVar.o(), false);
            int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = c.e(composerD, modifierH);
            Function0 function0A2 = aVar2.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarI2, aVar2.e());
            q3.b(composerA2, c0VarI2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar2.f());
            d1.c(b3.d.c(R.drawable.tick, composerD, 0), "tick", (Modifier) null, (e) null, (u2.h) null, 0.0f, (j0) null, composerD, 48, 124);
            composerD.l();
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: dm.p0
                public final Object invoke(Object obj, Object obj2) {
                    return OptionPickerItemKt.TickBadge$lambda$1(modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TickBadge$lambda$1(Modifier modifier, int i, Composer composer, int i2) {
        TickBadge(modifier, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final boolean isValidResourceId(Context context, Object obj) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        if (!(obj instanceof Integer)) {
            return false;
        }
        try {
            context.getResources().getResourceName(((Number) obj).intValue());
            return true;
        } catch (Resources.NotFoundException unused) {
            return false;
        }
    }
}
