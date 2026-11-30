package com.disney.hkdluilib.view.optionpickerrevamp;

import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.x1;
import b3.a;
import com.disney.hkdlprofile.webview.HKDLProfileWebServices;
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerKt;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.google.android.gms.vision.barcode.Barcode;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import d3.u;
import g1.af;
import g3.z2;
import j70.f;
import java.util.List;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q3;
import k3.k;
import k3.l;
import k3.m;
import k3.s;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;
import r3.j;
import u2.d0;
import u3.h;
import u3.w;
import w2.g;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001aM\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\n\u001a\r\u0010\u000b\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\f\u001a\r\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\f¨\u0006\u000e"}, d2 = {"OptionPicker", "", "modifier", "Landroidx/compose/ui/Modifier;", "displayModel", "Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerComposeDisplayModel;", "onOptionClick", "Lkotlin/Function1;", "", "onOptionButtonClick", "(Landroidx/compose/ui/Modifier;Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerComposeDisplayModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "PreviewOptionPicker", "(Landroidx/compose/runtime/Composer;I)V", "PreviewOptionPickerEmptyState", "hkdl-ui-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOptionPicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OptionPicker.kt\ncom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,313:1\n1282#2,6:314\n1282#2,6:358\n1282#2,6:365\n1282#2,6:410\n1282#2,6:420\n1282#2,6:502\n1282#2,6:508\n1282#2,6:524\n1282#2,6:535\n1282#2,6:541\n1282#2,6:547\n1282#2,6:553\n87#3:320\n84#3,9:321\n87#3:426\n84#3,9:427\n94#3:523\n94#3:534\n80#4,6:330\n87#4,3:345\n90#4,2:354\n80#4,6:382\n87#4,3:397\n90#4,2:406\n94#4:418\n80#4,6:436\n87#4,3:451\n90#4,2:460\n80#4,6:474\n87#4,3:489\n90#4,2:498\n94#4:517\n94#4:522\n94#4:533\n391#5,9:336\n400#5:356\n391#5,9:388\n400#5:408\n401#5,2:416\n391#5,9:442\n400#5:462\n391#5,9:480\n400#5:500\n401#5,2:515\n401#5,2:520\n401#5,2:531\n4360#6,6:348\n4360#6,6:400\n4360#6,6:454\n4360#6,6:492\n113#7:357\n113#7:364\n113#7:409\n113#7:464\n113#7:530\n99#8:371\n95#8,10:372\n106#8:419\n99#8:465\n97#8,8:466\n106#8:518\n1869#9:463\n1869#9:501\n1870#9:514\n1870#9:519\n*S KotlinDebug\n*F\n+ 1 OptionPicker.kt\ncom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerKt\n*L\n39#1:314,6\n50#1:358,6\n69#1:365,6\n102#1:410,6\n124#1:420,6\n144#1:502,6\n147#1:508,6\n167#1:524,6\n273#1:535,6\n276#1:541,6\n306#1:547,6\n309#1:553,6\n37#1:320\n37#1:321,9\n122#1:426\n122#1:427,9\n122#1:523\n37#1:534\n37#1:330,6\n37#1:345,3\n37#1:354,2\n88#1:382,6\n88#1:397,3\n88#1:406,2\n88#1:418\n122#1:436,6\n122#1:451,3\n122#1:460,2\n133#1:474,6\n133#1:489,3\n133#1:498,2\n133#1:517\n122#1:522\n37#1:533\n37#1:336,9\n37#1:356\n88#1:388,9\n88#1:408\n88#1:416,2\n122#1:442,9\n122#1:462\n133#1:480,9\n133#1:500\n133#1:515,2\n122#1:520,2\n37#1:531,2\n37#1:348,6\n88#1:400,6\n122#1:454,6\n133#1:492,6\n49#1:357\n68#1:364\n93#1:409\n137#1:464\n172#1:530\n88#1:371\n88#1:372,10\n88#1:419\n133#1:465\n133#1:466,8\n133#1:518\n132#1:463\n140#1:501\n140#1:514\n132#1:519\n*E\n"})
public final class OptionPickerKt {
    /* JADX WARN: Code duplicated, block: B:101:0x0288  */
    /* JADX WARN: Code duplicated, block: B:102:0x029a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0315  */
    /* JADX WARN: Code duplicated, block: B:107:0x0322  */
    /* JADX WARN: Code duplicated, block: B:109:0x0350  */
    /* JADX WARN: Code duplicated, block: B:112:0x035c  */
    /* JADX WARN: Code duplicated, block: B:113:0x0360  */
    /* JADX WARN: Code duplicated, block: B:116:0x037f  */
    /* JADX WARN: Code duplicated, block: B:118:0x038d  */
    /* JADX WARN: Code duplicated, block: B:121:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:123:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:126:0x040f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0411  */
    /* JADX WARN: Code duplicated, block: B:130:0x0418  */
    /* JADX WARN: Code duplicated, block: B:132:0x0420  */
    /* JADX WARN: Code duplicated, block: B:135:0x043b  */
    /* JADX WARN: Code duplicated, block: B:136:0x044d  */
    /* JADX WARN: Code duplicated, block: B:140:0x04be  */
    /* JADX WARN: Code duplicated, block: B:142:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:143:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:146:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:148:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:151:0x050e  */
    /* JADX WARN: Code duplicated, block: B:154:0x051a  */
    /* JADX WARN: Code duplicated, block: B:155:0x051e  */
    /* JADX WARN: Code duplicated, block: B:158:0x053d  */
    /* JADX WARN: Code duplicated, block: B:160:0x054b  */
    /* JADX WARN: Code duplicated, block: B:164:0x0580  */
    /* JADX WARN: Code duplicated, block: B:166:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:169:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:170:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:173:0x0600  */
    /* JADX WARN: Code duplicated, block: B:175:0x060e  */
    /* JADX WARN: Code duplicated, block: B:179:0x0638  */
    /* JADX WARN: Code duplicated, block: B:181:0x0653  */
    /* JADX WARN: Code duplicated, block: B:182:0x0655  */
    /* JADX WARN: Code duplicated, block: B:185:0x065c  */
    /* JADX WARN: Code duplicated, block: B:189:0x0668  */
    /* JADX WARN: Code duplicated, block: B:192:0x067b  */
    /* JADX WARN: Code duplicated, block: B:193:0x067d  */
    /* JADX WARN: Code duplicated, block: B:196:0x0684  */
    /* JADX WARN: Code duplicated, block: B:200:0x0690  */
    /* JADX WARN: Code duplicated, block: B:204:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:211:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:214:0x071d  */
    /* JADX WARN: Code duplicated, block: B:216:0x072b  */
    /* JADX WARN: Code duplicated, block: B:217:0x0738  */
    /* JADX WARN: Code duplicated, block: B:219:0x0744  */
    /* JADX WARN: Code duplicated, block: B:220:0x0746  */
    /* JADX WARN: Code duplicated, block: B:223:0x074d  */
    /* JADX WARN: Code duplicated, block: B:225:0x0755  */
    /* JADX WARN: Code duplicated, block: B:230:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:232:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:235:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:242:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:47:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a  */
    /* JADX WARN: Code duplicated, block: B:56:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:71:0x0114  */
    /* JADX WARN: Code duplicated, block: B:73:0x0122  */
    /* JADX WARN: Code duplicated, block: B:76:0x0140  */
    /* JADX WARN: Code duplicated, block: B:77:0x0151  */
    /* JADX WARN: Code duplicated, block: B:79:0x0176  */
    /* JADX WARN: Code duplicated, block: B:80:0x0178  */
    /* JADX WARN: Code duplicated, block: B:83:0x017f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0187  */
    /* JADX WARN: Code duplicated, block: B:89:0x022e  */
    /* JADX WARN: Code duplicated, block: B:90:0x023a  */
    /* JADX WARN: Code duplicated, block: B:92:0x025c  */
    /* JADX WARN: Code duplicated, block: B:93:0x025e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0265  */
    /* JADX WARN: Code duplicated, block: B:98:0x026d  */
    public static final void OptionPicker(final Modifier modifier, final OptionPickerComposeDisplayModel optionPickerComposeDisplayModel, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, Composer composer, final int i, final int i2) {
        Function1<? super String, Unit> function3;
        int i3;
        Function1<? super String, Unit> function4;
        int i4;
        boolean z;
        Composer composer2;
        final Function1<? super String, Unit> function5;
        final Function1<? super String, Unit> function6;
        d3 d3VarF;
        int i5;
        boolean z2;
        Object objO;
        i iVar;
        e.a aVar;
        int iHashCode;
        g.a aVar2;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        String remark;
        boolean z3;
        Object objO2;
        Object obj;
        Function1<? super String, Unit> function7;
        Function1<? super String, Unit> function8;
        float f;
        String title;
        boolean z4;
        Object objO3;
        long jA;
        int i6;
        String subtitle;
        Modifier modifier2;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        f3 f3Var;
        Integer subtitleIconRes;
        Modifier modifier3;
        boolean z5;
        Object objO4;
        long jA2;
        int i7;
        Function1<? super String, Unit> function9;
        String emptyOptionLabel;
        boolean z6;
        Object objO5;
        boolean z7;
        Object objO6;
        int iHashCode3;
        Function0 function0A3;
        Composer composerA3;
        Function2 function2B3;
        int iHashCode4;
        Function0 function0A4;
        Composer composerA4;
        Function2 function2B4;
        f3 f3Var2;
        Function1<? super String, Unit> function10;
        Function1<? super String, Unit> function11;
        boolean z8;
        Object objO7;
        final Function1<? super String, Unit> function12;
        boolean z9;
        Object objO8;
        final Function1<? super String, Unit> function13;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(optionPickerComposeDisplayModel, "displayModel");
        Composer composerD = composer.D(1549302085);
        int i8 = (i & 6) == 0 ? (composerD.changed(modifier) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i8 |= composerD.changed(optionPickerComposeDisplayModel) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 == 0) {
            if ((i & 384) == 0) {
                function3 = function1;
                i8 |= composerD.R(function3) ? 256 : Barcode.ITF;
            }
            i3 = i2 & 8;
            if (i3 != 0) {
                if ((i & 3072) == 0) {
                    function4 = function2;
                    if (composerD.R(function4)) {
                        i4 = Barcode.PDF417;
                    } else {
                        i4 = Barcode.UPC_E;
                    }
                    i8 |= i4;
                }
                if ((i8 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i8 & 1)) {
                    if (i9 != 0) {
                        function3 = null;
                    }
                    if (i3 != 0) {
                        function4 = null;
                    }
                    if (d.P()) {
                        d.Y(1549302085, i8, -1, "com.disney.hkdluilib.view.optionpickerrevamp.OptionPicker (OptionPicker.kt:35)");
                    }
                    i5 = i8 & 112;
                    if (i5 == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO = composerD.O();
                    if (z2 || objO == Composer.a.a()) {
                        objO = new Function1() { // from class: dm.h1
                            public final Object invoke(Object obj2) {
                                return OptionPickerKt.OptionPicker$lambda$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                            }
                        };
                        composerD.I(objO);
                    }
                    Modifier modifierF = u.f(modifier, false, (Function1) objO, 1, (Object) null);
                    iVar = i.a;
                    i.m mVarK = iVar.k();
                    aVar = e.a;
                    d0 d0VarA = b0.a(mVarK, aVar.k(), composerD, 0);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI = composerD.i();
                    Modifier modifierE = c.e(composerD, modifierF);
                    aVar2 = g.y0;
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
                    q3.b(composerA, d0VarA, aVar2.e());
                    q3.b(composerA, c0VarI, aVar2.g());
                    function2B = aVar2.b();
                    if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE, aVar2.f());
                    f0 f0Var = f0.a;
                    remark = optionPickerComposeDisplayModel.getRemark();
                    if (remark == null) {
                        composerD.v(-1981847675);
                        composerD.t();
                        f = 0.0f;
                        obj = null;
                        function8 = function3;
                        function7 = function4;
                    } else {
                        composerD.v(-1981847674);
                        Modifier modifierR = o2.r(g3.h(Modifier.a, 0.0f, 1, (Object) null), 0.0f, h.h(16), 0.0f, 0.0f, 13, (Object) null);
                        if (i5 == 32) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objO2 = composerD.O();
                        if (z3 || objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: dm.i1
                                public final Object invoke(Object obj2) {
                                    return OptionPickerKt.OptionPicker$lambda$1$0$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                                }
                            };
                            composerD.I(objO2);
                        }
                        obj = null;
                        function7 = function4;
                        function8 = function3;
                        f = 0.0f;
                        af.g(remark, u.f(modifierR, false, (Function1) objO2, 1, (Object) null), a.a(j70.c.hyperion_cool_gray_700, composerD, 0), (i3) null, w.f(16), (y) null, k3.d0.b.f(), m.b(new k[]{s.b(f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, j.h(j.b.b()), w.f(24), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 258856);
                        composerD = composerD;
                        Unit unit = Unit.INSTANCE;
                        composerD.t();
                    }
                    title = optionPickerComposeDisplayModel.getTitle();
                    if (title == null) {
                        composerD.v(-1981102931);
                        composerD.t();
                        i6 = 0;
                    } else {
                        composerD.v(-1981102930);
                        Modifier modifierR2 = o2.r(g3.h(Modifier.a, f, 1, obj), 0.0f, h.h(16), 0.0f, 0.0f, 13, (Object) null);
                        if (i5 == 32) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        objO3 = composerD.O();
                        if (z4 || objO3 == Composer.a.a()) {
                            objO3 = new Function1() { // from class: dm.j1
                                public final Object invoke(Object obj2) {
                                    return OptionPickerKt.OptionPicker$lambda$1$1$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        Modifier modifierF2 = u.f(modifierR2, false, (Function1) objO3, 1, obj);
                        int iF = j.b.f();
                        if (optionPickerComposeDisplayModel.isError()) {
                            composerD.v(481408505);
                            jA = a.a(optionPickerComposeDisplayModel.getTitleErrorColor(), composerD, 0);
                            composerD.t();
                        } else {
                            composerD.v(481496793);
                            jA = a.a(optionPickerComposeDisplayModel.getTitleValidColor(), composerD, 0);
                            composerD.t();
                        }
                        Composer composer3 = composerD;
                        i6 = 0;
                        af.g(title, modifierF2, jA, (i3) null, w.f(18), (y) null, k3.d0.b.b(), m.b(new k[]{s.b(f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, j.h(iF), w.f(27), 0, false, 0, 0, (Function1) null, (z2) null, composer3, 1597440, 48, 258856);
                        composerD = composer3;
                        Unit unit2 = Unit.INSTANCE;
                        composerD.t();
                    }
                    subtitle = optionPickerComposeDisplayModel.getSubtitle();
                    if (subtitle == null) {
                        composerD.v(-1980191779);
                        composerD.t();
                        i7 = 32;
                    } else {
                        composerD.v(-1980191778);
                        modifier2 = Modifier.a;
                        d0 d0VarB = b3.b(iVar.j(), aVar.l(), composerD, i6);
                        iHashCode2 = Long.hashCode(k1.g.b(composerD, i6));
                        c0 c0VarI2 = composerD.i();
                        Modifier modifierE2 = c.e(composerD, modifier2);
                        function0A2 = aVar2.a();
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
                        q3.b(composerA2, d0VarB, aVar2.e());
                        q3.b(composerA2, c0VarI2, aVar2.g());
                        function2B2 = aVar2.b();
                        if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                            composerA2.I(Integer.valueOf(iHashCode2));
                            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                        }
                        q3.b(composerA2, modifierE2, aVar2.f());
                        f3Var = f3.a;
                        subtitleIconRes = optionPickerComposeDisplayModel.getSubtitleIconRes();
                        if (subtitleIconRes == null) {
                            composerD.v(164379963);
                            composerD.t();
                            modifier3 = modifier2;
                        } else {
                            composerD.v(164379964);
                            int iIntValue = subtitleIconRes.intValue();
                            Modifier modifierR3 = g3.r(o2.r(f3Var.b(modifier2, aVar.i()), 0.0f, 0.0f, h.h(4), 0.0f, 11, (Object) null), optionPickerComposeDisplayModel.m110getSubtitleIconSizeD9Ej5fM());
                            i2.d dVarC = b3.d.c(iIntValue, composerD, i6);
                            Composer composer4 = composerD;
                            modifier3 = modifier2;
                            d1.c(dVarC, "", modifierR3, (e) null, (u2.h) null, 0.0f, (j0) null, composer4, 48, 120);
                            composerD = composer4;
                            Unit unit3 = Unit.INSTANCE;
                            composerD.t();
                        }
                        Modifier modifierH = g3.h(modifier3, 0.0f, 1, obj);
                        if (i5 == 32) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objO4 = composerD.O();
                        if (z5 || objO4 == Composer.a.a()) {
                            objO4 = new Function1() { // from class: dm.k1
                                public final Object invoke(Object obj2) {
                                    return OptionPickerKt.OptionPicker$lambda$1$2$0$1$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                                }
                            };
                            composerD.I(objO4);
                        }
                        Modifier modifierF3 = u.f(modifierH, false, (Function1) objO4, 1, obj);
                        int iF2 = j.b.f();
                        if (optionPickerComposeDisplayModel.isError()) {
                            composerD.v(165237579);
                            jA2 = a.a(optionPickerComposeDisplayModel.getSubtitleErrorColor(), composerD, 0);
                            composerD.t();
                        } else {
                            composerD.v(165336779);
                            jA2 = a.a(optionPickerComposeDisplayModel.getSubtitleValidColor(), composerD, 0);
                            composerD.t();
                        }
                        l lVarB = m.b(new k[]{s.b(f.twdc_font_heavy, (k3.d0) null, 0, 0, 14, (Object) null)});
                        long jM109getSubtitleFontSizeXSAIIZE = optionPickerComposeDisplayModel.m109getSubtitleFontSizeXSAIIZE();
                        long jF = w.f(21);
                        k3.d0 subtitleFontType = optionPickerComposeDisplayModel.getSubtitleFontType();
                        j jVarH = j.h(iF2);
                        Composer composer5 = composerD;
                        i7 = 32;
                        af.g(subtitle, modifierF3, jA2, (i3) null, jM109getSubtitleFontSizeXSAIIZE, (y) null, subtitleFontType, lVarB, 0L, (r3.k) null, jVarH, jF, 0, false, 0, 0, (Function1) null, (z2) null, composer5, 0, 48, 258856);
                        composerD = composer5;
                        composerD.l();
                        Unit unit4 = Unit.INSTANCE;
                        composerD.t();
                    }
                    if (optionPickerComposeDisplayModel.getListOfOptionItem().isEmpty()) {
                        function9 = function8;
                        composerD.v(-1976592244);
                        emptyOptionLabel = optionPickerComposeDisplayModel.getEmptyOptionLabel();
                        if (emptyOptionLabel == null) {
                            composerD.v(-1976592245);
                            composerD.t();
                            composer2 = composerD;
                        } else {
                            composerD.v(-1976592244);
                            Modifier modifierH2 = g3.h(Modifier.a, 0.0f, 1, obj);
                            if (i5 == i7) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objO5 = composerD.O();
                            if (z6 || objO5 == Composer.a.a()) {
                                objO5 = new Function1() { // from class: dm.a1
                                    public final Object invoke(Object obj2) {
                                        return OptionPickerKt.OptionPicker$lambda$1$5$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            composer2 = composerD;
                            af.g(emptyOptionLabel, o2.p(u.f(modifierH2, false, (Function1) objO5, 1, obj), 0.0f, h.h(40), 1, obj), a.a(j70.c.hyperion_cool_gray_700, composerD, 0), (i3) null, w.f(14), (y) null, k3.d0.b.f(), m.b(new k[]{s.b(f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, j.h(j.b.a()), w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer2, 1597440, 48, 258856);
                            Unit unit5 = Unit.INSTANCE;
                            composer2.t();
                        }
                        composer2.t();
                    } else {
                        composerD.v(-1978696524);
                        Modifier.a aVar3 = Modifier.a;
                        if (i5 == i7) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objO6 = composerD.O();
                        if (z7 || objO6 == Composer.a.a()) {
                            objO6 = new Function1() { // from class: dm.l1
                                public final Object invoke(Object obj2) {
                                    return OptionPickerKt.OptionPicker$lambda$1$3$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                                }
                            };
                            composerD.I(objO6);
                        }
                        Modifier modifierF4 = u.f(aVar3, false, (Function1) objO6, 1, obj);
                        d0 d0VarA2 = b0.a(iVar.k(), aVar.k(), composerD, 0);
                        iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
                        c0 c0VarI3 = composerD.i();
                        Modifier modifierE3 = c.e(composerD, modifierF4);
                        function0A3 = aVar2.a();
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
                        q3.b(composerA3, d0VarA2, aVar2.e());
                        q3.b(composerA3, c0VarI3, aVar2.g());
                        function2B3 = aVar2.b();
                        if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                            composerA3.I(Integer.valueOf(iHashCode3));
                            composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                        }
                        q3.b(composerA3, modifierE3, aVar2.f());
                        composerD.v(679658395);
                        for (List<OptionPickerItemDisplayModel> list : CollectionsKt.chunked(optionPickerComposeDisplayModel.getListOfOptionItem(), optionPickerComposeDisplayModel.getNumberOfRowItem())) {
                            Modifier modifierR4 = o2.r(g3.h(Modifier.a, 0.0f, 1, obj), 0.0f, optionPickerComposeDisplayModel.m108getOptionItemPaddingTopD9Ej5fM(), 0.0f, 0.0f, 13, (Object) null);
                            d0 d0VarB2 = b3.b(i.a.r(h.h(8)), e.a.l(), composerD, 6);
                            iHashCode4 = Long.hashCode(k1.g.b(composerD, 0));
                            c0 c0VarI4 = composerD.i();
                            Modifier modifierE4 = c.e(composerD, modifierR4);
                            g.a aVar4 = g.y0;
                            function0A4 = aVar4.a();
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
                            q3.b(composerA4, d0VarB2, aVar4.e());
                            q3.b(composerA4, c0VarI4, aVar4.g());
                            function2B4 = aVar4.b();
                            if (composerA4.C() || !Intrinsics.areEqual(composerA4.O(), Integer.valueOf(iHashCode4))) {
                                composerA4.I(Integer.valueOf(iHashCode4));
                                composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                            }
                            q3.b(composerA4, modifierE4, aVar4.f());
                            f3Var2 = f3.a;
                            composerD.v(-1223330263);
                            for (OptionPickerItemDisplayModel optionPickerItemDisplayModel : list) {
                                Modifier modifierC = e3.c(f3Var2, Modifier.a, 1.0f, false, 2, (Object) null);
                                if ((i8 & 896) == 256) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                objO7 = composerD.O();
                                if (!z8 || objO7 == Composer.a.a()) {
                                    function12 = function8;
                                    objO7 = new Function1() { // from class: dm.m1
                                        public final Object invoke(Object obj2) {
                                            return OptionPickerKt.OptionPicker$lambda$1$4$0$0$0$0$0(function12, (String) obj2);
                                        }
                                    };
                                    composerD.I(objO7);
                                } else {
                                    function12 = function8;
                                }
                                Function1 function14 = (Function1) objO7;
                                if ((i8 & 7168) == 2048) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                objO8 = composerD.O();
                                if (!z9 || objO8 == Composer.a.a()) {
                                    function13 = function7;
                                    objO8 = new Function1() { // from class: dm.n1
                                        public final Object invoke(Object obj2) {
                                            return OptionPickerKt.OptionPicker$lambda$1$4$0$0$0$1$0(function13, (String) obj2);
                                        }
                                    };
                                    composerD.I(objO8);
                                } else {
                                    function13 = function7;
                                }
                                function7 = function13;
                                OptionPickerItemKt.OptionPickerItem(modifierC, optionPickerItemDisplayModel, function14, (Function1) objO8, composerD, 0, 0);
                                function8 = function12;
                            }
                            function10 = function8;
                            char c = 256;
                            composerD.t();
                            if (optionPickerComposeDisplayModel.isOptionItemFixedWidth() || list.size() >= optionPickerComposeDisplayModel.getNumberOfRowItem()) {
                                function11 = function10;
                                composerD.v(725735613);
                            } else {
                                composerD.v(732308698);
                                int numberOfRowItem = optionPickerComposeDisplayModel.getNumberOfRowItem() - list.size();
                                int i10 = 0;
                                while (i10 < numberOfRowItem) {
                                    j3.a(e3.c(f3Var2, Modifier.a, 1.0f, false, 2, (Object) null), composerD, 0);
                                    i10++;
                                    function10 = function10;
                                    c = c;
                                }
                                function11 = function10;
                            }
                            composerD.t();
                            composerD.l();
                            function8 = function11;
                        }
                        function9 = function8;
                        composerD.t();
                        composerD.l();
                        composerD.t();
                        Unit unit6 = Unit.INSTANCE;
                        composer2 = composerD;
                    }
                    composer2.l();
                    if (d.P()) {
                        d.X();
                    }
                    function5 = function9;
                    function6 = function7;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function5 = function3;
                    function6 = function4;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: dm.b1
                        public final Object invoke(Object obj2, Object obj3) {
                            return OptionPickerKt.OptionPicker$lambda$2(modifier, optionPickerComposeDisplayModel, function5, function6, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            function4 = function2;
            if ((i8 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i8 & 1)) {
                if (i9 != 0) {
                    function3 = null;
                }
                if (i3 != 0) {
                    function4 = null;
                }
                if (d.P()) {
                    d.Y(1549302085, i8, -1, "com.disney.hkdluilib.view.optionpickerrevamp.OptionPicker (OptionPicker.kt:35)");
                }
                i5 = i8 & 112;
                if (i5 == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO = composerD.O();
                if (z2) {
                    objO = new Function1() { // from class: dm.h1
                        public final Object invoke(Object obj2) {
                            return OptionPickerKt.OptionPicker$lambda$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: dm.h1
                        public final Object invoke(Object obj2) {
                            return OptionPickerKt.OptionPicker$lambda$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF5 = u.f(modifier, false, (Function1) objO, 1, (Object) null);
                iVar = i.a;
                i.m mVarK2 = iVar.k();
                aVar = e.a;
                d0 d0VarA3 = b0.a(mVarK2, aVar.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI5 = composerD.i();
                Modifier modifierE5 = c.e(composerD, modifierF5);
                aVar2 = g.y0;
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
                q3.b(composerA, d0VarA3, aVar2.e());
                q3.b(composerA, c0VarI5, aVar2.g());
                function2B = aVar2.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE5, aVar2.f());
                f0 f0Var2 = f0.a;
                remark = optionPickerComposeDisplayModel.getRemark();
                if (remark == null) {
                    composerD.v(-1981847675);
                    composerD.t();
                    f = 0.0f;
                    obj = null;
                    function8 = function3;
                    function7 = function4;
                } else {
                    composerD.v(-1981847674);
                    Modifier modifierR5 = o2.r(g3.h(Modifier.a, 0.0f, 1, (Object) null), 0.0f, h.h(16), 0.0f, 0.0f, 13, (Object) null);
                    if (i5 == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objO2 = composerD.O();
                    if (z3) {
                        objO2 = new Function1() { // from class: dm.i1
                            public final Object invoke(Object obj2) {
                                return OptionPickerKt.OptionPicker$lambda$1$0$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: dm.i1
                            public final Object invoke(Object obj2) {
                                return OptionPickerKt.OptionPicker$lambda$1$0$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                            }
                        };
                        composerD.I(objO2);
                    }
                    obj = null;
                    function7 = function4;
                    function8 = function3;
                    f = 0.0f;
                    af.g(remark, u.f(modifierR5, false, (Function1) objO2, 1, (Object) null), a.a(j70.c.hyperion_cool_gray_700, composerD, 0), (i3) null, w.f(16), (y) null, k3.d0.b.f(), m.b(new k[]{s.b(f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, j.h(j.b.b()), w.f(24), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 258856);
                    composerD = composerD;
                    Unit unit7 = Unit.INSTANCE;
                    composerD.t();
                }
                title = optionPickerComposeDisplayModel.getTitle();
                if (title == null) {
                    composerD.v(-1981102931);
                    composerD.t();
                    i6 = 0;
                } else {
                    composerD.v(-1981102930);
                    Modifier modifierR6 = o2.r(g3.h(Modifier.a, f, 1, obj), 0.0f, h.h(16), 0.0f, 0.0f, 13, (Object) null);
                    if (i5 == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objO3 = composerD.O();
                    if (z4) {
                        objO3 = new Function1() { // from class: dm.j1
                            public final Object invoke(Object obj2) {
                                return OptionPickerKt.OptionPicker$lambda$1$1$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: dm.j1
                            public final Object invoke(Object obj2) {
                                return OptionPickerKt.OptionPicker$lambda$1$1$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    Modifier modifierF6 = u.f(modifierR6, false, (Function1) objO3, 1, obj);
                    int iF3 = j.b.f();
                    if (optionPickerComposeDisplayModel.isError()) {
                        composerD.v(481408505);
                        jA = a.a(optionPickerComposeDisplayModel.getTitleErrorColor(), composerD, 0);
                        composerD.t();
                    } else {
                        composerD.v(481496793);
                        jA = a.a(optionPickerComposeDisplayModel.getTitleValidColor(), composerD, 0);
                        composerD.t();
                    }
                    Composer composer6 = composerD;
                    i6 = 0;
                    af.g(title, modifierF6, jA, (i3) null, w.f(18), (y) null, k3.d0.b.b(), m.b(new k[]{s.b(f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, j.h(iF3), w.f(27), 0, false, 0, 0, (Function1) null, (z2) null, composer6, 1597440, 48, 258856);
                    composerD = composer6;
                    Unit unit8 = Unit.INSTANCE;
                    composerD.t();
                }
                subtitle = optionPickerComposeDisplayModel.getSubtitle();
                if (subtitle == null) {
                    composerD.v(-1980191779);
                    composerD.t();
                    i7 = 32;
                } else {
                    composerD.v(-1980191778);
                    modifier2 = Modifier.a;
                    d0 d0VarB3 = b3.b(iVar.j(), aVar.l(), composerD, i6);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, i6));
                    c0 c0VarI6 = composerD.i();
                    Modifier modifierE6 = c.e(composerD, modifier2);
                    function0A2 = aVar2.a();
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
                    q3.b(composerA2, d0VarB3, aVar2.e());
                    q3.b(composerA2, c0VarI6, aVar2.g());
                    function2B2 = aVar2.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE6, aVar2.f());
                    f3Var = f3.a;
                    subtitleIconRes = optionPickerComposeDisplayModel.getSubtitleIconRes();
                    if (subtitleIconRes == null) {
                        composerD.v(164379963);
                        composerD.t();
                        modifier3 = modifier2;
                    } else {
                        composerD.v(164379964);
                        int iIntValue2 = subtitleIconRes.intValue();
                        Modifier modifierR7 = g3.r(o2.r(f3Var.b(modifier2, aVar.i()), 0.0f, 0.0f, h.h(4), 0.0f, 11, (Object) null), optionPickerComposeDisplayModel.m110getSubtitleIconSizeD9Ej5fM());
                        i2.d dVarC2 = b3.d.c(iIntValue2, composerD, i6);
                        Composer composer7 = composerD;
                        modifier3 = modifier2;
                        d1.c(dVarC2, "", modifierR7, (e) null, (u2.h) null, 0.0f, (j0) null, composer7, 48, 120);
                        composerD = composer7;
                        Unit unit9 = Unit.INSTANCE;
                        composerD.t();
                    }
                    Modifier modifierH3 = g3.h(modifier3, 0.0f, 1, obj);
                    if (i5 == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO4 = composerD.O();
                    if (z5) {
                        objO4 = new Function1() { // from class: dm.k1
                            public final Object invoke(Object obj2) {
                                return OptionPickerKt.OptionPicker$lambda$1$2$0$1$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: dm.k1
                            public final Object invoke(Object obj2) {
                                return OptionPickerKt.OptionPicker$lambda$1$2$0$1$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Modifier modifierF7 = u.f(modifierH3, false, (Function1) objO4, 1, obj);
                    int iF4 = j.b.f();
                    if (optionPickerComposeDisplayModel.isError()) {
                        composerD.v(165237579);
                        jA2 = a.a(optionPickerComposeDisplayModel.getSubtitleErrorColor(), composerD, 0);
                        composerD.t();
                    } else {
                        composerD.v(165336779);
                        jA2 = a.a(optionPickerComposeDisplayModel.getSubtitleValidColor(), composerD, 0);
                        composerD.t();
                    }
                    l lVarB2 = m.b(new k[]{s.b(f.twdc_font_heavy, (k3.d0) null, 0, 0, 14, (Object) null)});
                    long jM109getSubtitleFontSizeXSAIIZE2 = optionPickerComposeDisplayModel.m109getSubtitleFontSizeXSAIIZE();
                    long jF2 = w.f(21);
                    k3.d0 subtitleFontType2 = optionPickerComposeDisplayModel.getSubtitleFontType();
                    j jVarH2 = j.h(iF4);
                    Composer composer8 = composerD;
                    i7 = 32;
                    af.g(subtitle, modifierF7, jA2, (i3) null, jM109getSubtitleFontSizeXSAIIZE2, (y) null, subtitleFontType2, lVarB2, 0L, (r3.k) null, jVarH2, jF2, 0, false, 0, 0, (Function1) null, (z2) null, composer8, 0, 48, 258856);
                    composerD = composer8;
                    composerD.l();
                    Unit unit10 = Unit.INSTANCE;
                    composerD.t();
                }
                if (optionPickerComposeDisplayModel.getListOfOptionItem().isEmpty()) {
                    composerD.v(-1978696524);
                    Modifier.a aVar5 = Modifier.a;
                    if (i5 == i7) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO6 = composerD.O();
                    if (z7) {
                        objO6 = new Function1() { // from class: dm.l1
                            public final Object invoke(Object obj2) {
                                return OptionPickerKt.OptionPicker$lambda$1$3$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                            }
                        };
                        composerD.I(objO6);
                    } else {
                        objO6 = new Function1() { // from class: dm.l1
                            public final Object invoke(Object obj2) {
                                return OptionPickerKt.OptionPicker$lambda$1$3$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                            }
                        };
                        composerD.I(objO6);
                    }
                    Modifier modifierF8 = u.f(aVar5, false, (Function1) objO6, 1, obj);
                    d0 d0VarA4 = b0.a(iVar.k(), aVar.k(), composerD, 0);
                    iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI7 = composerD.i();
                    Modifier modifierE7 = c.e(composerD, modifierF8);
                    function0A3 = aVar2.a();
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
                    q3.b(composerA3, d0VarA4, aVar2.e());
                    q3.b(composerA3, c0VarI7, aVar2.g());
                    function2B3 = aVar2.b();
                    if (composerA3.C()) {
                        composerA3.I(Integer.valueOf(iHashCode3));
                        composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                    } else {
                        composerA3.I(Integer.valueOf(iHashCode3));
                        composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                    }
                    q3.b(composerA3, modifierE7, aVar2.f());
                    composerD.v(679658395);
                    while (r0.hasNext()) {
                        Modifier modifierR8 = o2.r(g3.h(Modifier.a, 0.0f, 1, obj), 0.0f, optionPickerComposeDisplayModel.m108getOptionItemPaddingTopD9Ej5fM(), 0.0f, 0.0f, 13, (Object) null);
                        d0 d0VarB4 = b3.b(i.a.r(h.h(8)), e.a.l(), composerD, 6);
                        iHashCode4 = Long.hashCode(k1.g.b(composerD, 0));
                        c0 c0VarI8 = composerD.i();
                        Modifier modifierE8 = c.e(composerD, modifierR8);
                        g.a aVar6 = g.y0;
                        function0A4 = aVar6.a();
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
                        q3.b(composerA4, d0VarB4, aVar6.e());
                        q3.b(composerA4, c0VarI8, aVar6.g());
                        function2B4 = aVar6.b();
                        if (composerA4.C()) {
                            composerA4.I(Integer.valueOf(iHashCode4));
                            composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                        } else {
                            composerA4.I(Integer.valueOf(iHashCode4));
                            composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                        }
                        q3.b(composerA4, modifierE8, aVar6.f());
                        f3Var2 = f3.a;
                        composerD.v(-1223330263);
                        while (r19.hasNext()) {
                            Modifier modifierC2 = e3.c(f3Var2, Modifier.a, 1.0f, false, 2, (Object) null);
                            if ((i8 & 896) == 256) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            objO7 = composerD.O();
                            if (z8) {
                                function12 = function8;
                                objO7 = new Function1() { // from class: dm.m1
                                    public final Object invoke(Object obj2) {
                                        return OptionPickerKt.OptionPicker$lambda$1$4$0$0$0$0$0(function12, (String) obj2);
                                    }
                                };
                                composerD.I(objO7);
                            } else {
                                function12 = function8;
                                objO7 = new Function1() { // from class: dm.m1
                                    public final Object invoke(Object obj2) {
                                        return OptionPickerKt.OptionPicker$lambda$1$4$0$0$0$0$0(function12, (String) obj2);
                                    }
                                };
                                composerD.I(objO7);
                            }
                            Function1 function15 = (Function1) objO7;
                            if ((i8 & 7168) == 2048) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            objO8 = composerD.O();
                            if (z9) {
                                function13 = function7;
                                objO8 = new Function1() { // from class: dm.n1
                                    public final Object invoke(Object obj2) {
                                        return OptionPickerKt.OptionPicker$lambda$1$4$0$0$0$1$0(function13, (String) obj2);
                                    }
                                };
                                composerD.I(objO8);
                            } else {
                                function13 = function7;
                                objO8 = new Function1() { // from class: dm.n1
                                    public final Object invoke(Object obj2) {
                                        return OptionPickerKt.OptionPicker$lambda$1$4$0$0$0$1$0(function13, (String) obj2);
                                    }
                                };
                                composerD.I(objO8);
                            }
                            function7 = function13;
                            OptionPickerItemKt.OptionPickerItem(modifierC2, optionPickerItemDisplayModel, function15, (Function1) objO8, composerD, 0, 0);
                            function8 = function12;
                        }
                        function10 = function8;
                        char c2 = 256;
                        composerD.t();
                        if (optionPickerComposeDisplayModel.isOptionItemFixedWidth()) {
                            function11 = function10;
                            composerD.v(725735613);
                        } else {
                            function11 = function10;
                            composerD.v(725735613);
                        }
                        composerD.t();
                        composerD.l();
                        function8 = function11;
                    }
                    function9 = function8;
                    composerD.t();
                    composerD.l();
                    composerD.t();
                    Unit unit11 = Unit.INSTANCE;
                    composer2 = composerD;
                } else {
                    function9 = function8;
                    composerD.v(-1976592244);
                    emptyOptionLabel = optionPickerComposeDisplayModel.getEmptyOptionLabel();
                    if (emptyOptionLabel == null) {
                        composerD.v(-1976592245);
                        composerD.t();
                        composer2 = composerD;
                    } else {
                        composerD.v(-1976592244);
                        Modifier modifierH4 = g3.h(Modifier.a, 0.0f, 1, obj);
                        if (i5 == i7) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objO5 = composerD.O();
                        if (z6) {
                            objO5 = new Function1() { // from class: dm.a1
                                public final Object invoke(Object obj2) {
                                    return OptionPickerKt.OptionPicker$lambda$1$5$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                                }
                            };
                            composerD.I(objO5);
                        } else {
                            objO5 = new Function1() { // from class: dm.a1
                                public final Object invoke(Object obj2) {
                                    return OptionPickerKt.OptionPicker$lambda$1$5$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                                }
                            };
                            composerD.I(objO5);
                        }
                        composer2 = composerD;
                        af.g(emptyOptionLabel, o2.p(u.f(modifierH4, false, (Function1) objO5, 1, obj), 0.0f, h.h(40), 1, obj), a.a(j70.c.hyperion_cool_gray_700, composerD, 0), (i3) null, w.f(14), (y) null, k3.d0.b.f(), m.b(new k[]{s.b(f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, j.h(j.b.a()), w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer2, 1597440, 48, 258856);
                        Unit unit12 = Unit.INSTANCE;
                        composer2.t();
                    }
                    composer2.t();
                }
                composer2.l();
                if (d.P()) {
                    d.X();
                }
                function5 = function9;
                function6 = function7;
            } else {
                composer2 = composerD;
                composer2.r();
                function5 = function3;
                function6 = function4;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: dm.b1
                    public final Object invoke(Object obj2, Object obj3) {
                        return OptionPickerKt.OptionPicker$lambda$2(modifier, optionPickerComposeDisplayModel, function5, function6, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        function3 = function1;
        i3 = i2 & 8;
        if (i3 != 0) {
            if ((i & 3072) == 0) {
                function4 = function2;
                if (composerD.R(function4)) {
                    i4 = Barcode.PDF417;
                } else {
                    i4 = Barcode.UPC_E;
                }
                i8 |= i4;
            }
            if ((i8 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i8 & 1)) {
                if (i9 != 0) {
                    function3 = null;
                }
                if (i3 != 0) {
                    function4 = null;
                }
                if (d.P()) {
                    d.Y(1549302085, i8, -1, "com.disney.hkdluilib.view.optionpickerrevamp.OptionPicker (OptionPicker.kt:35)");
                }
                i5 = i8 & 112;
                if (i5 == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO = composerD.O();
                if (z2) {
                    objO = new Function1() { // from class: dm.h1
                        public final Object invoke(Object obj2) {
                            return OptionPickerKt.OptionPicker$lambda$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: dm.h1
                        public final Object invoke(Object obj2) {
                            return OptionPickerKt.OptionPicker$lambda$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF9 = u.f(modifier, false, (Function1) objO, 1, (Object) null);
                iVar = i.a;
                i.m mVarK3 = iVar.k();
                aVar = e.a;
                d0 d0VarA5 = b0.a(mVarK3, aVar.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI9 = composerD.i();
                Modifier modifierE9 = c.e(composerD, modifierF9);
                aVar2 = g.y0;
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
                q3.b(composerA, d0VarA5, aVar2.e());
                q3.b(composerA, c0VarI9, aVar2.g());
                function2B = aVar2.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE9, aVar2.f());
                f0 f0Var3 = f0.a;
                remark = optionPickerComposeDisplayModel.getRemark();
                if (remark == null) {
                    composerD.v(-1981847675);
                    composerD.t();
                    f = 0.0f;
                    obj = null;
                    function8 = function3;
                    function7 = function4;
                } else {
                    composerD.v(-1981847674);
                    Modifier modifierR9 = o2.r(g3.h(Modifier.a, 0.0f, 1, (Object) null), 0.0f, h.h(16), 0.0f, 0.0f, 13, (Object) null);
                    if (i5 == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objO2 = composerD.O();
                    if (z3) {
                        objO2 = new Function1() { // from class: dm.i1
                            public final Object invoke(Object obj2) {
                                return OptionPickerKt.OptionPicker$lambda$1$0$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: dm.i1
                            public final Object invoke(Object obj2) {
                                return OptionPickerKt.OptionPicker$lambda$1$0$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                            }
                        };
                        composerD.I(objO2);
                    }
                    obj = null;
                    function7 = function4;
                    function8 = function3;
                    f = 0.0f;
                    af.g(remark, u.f(modifierR9, false, (Function1) objO2, 1, (Object) null), a.a(j70.c.hyperion_cool_gray_700, composerD, 0), (i3) null, w.f(16), (y) null, k3.d0.b.f(), m.b(new k[]{s.b(f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, j.h(j.b.b()), w.f(24), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 258856);
                    composerD = composerD;
                    Unit unit13 = Unit.INSTANCE;
                    composerD.t();
                }
                title = optionPickerComposeDisplayModel.getTitle();
                if (title == null) {
                    composerD.v(-1981102931);
                    composerD.t();
                    i6 = 0;
                } else {
                    composerD.v(-1981102930);
                    Modifier modifierR10 = o2.r(g3.h(Modifier.a, f, 1, obj), 0.0f, h.h(16), 0.0f, 0.0f, 13, (Object) null);
                    if (i5 == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objO3 = composerD.O();
                    if (z4) {
                        objO3 = new Function1() { // from class: dm.j1
                            public final Object invoke(Object obj2) {
                                return OptionPickerKt.OptionPicker$lambda$1$1$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: dm.j1
                            public final Object invoke(Object obj2) {
                                return OptionPickerKt.OptionPicker$lambda$1$1$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    Modifier modifierF10 = u.f(modifierR10, false, (Function1) objO3, 1, obj);
                    int iF5 = j.b.f();
                    if (optionPickerComposeDisplayModel.isError()) {
                        composerD.v(481408505);
                        jA = a.a(optionPickerComposeDisplayModel.getTitleErrorColor(), composerD, 0);
                        composerD.t();
                    } else {
                        composerD.v(481496793);
                        jA = a.a(optionPickerComposeDisplayModel.getTitleValidColor(), composerD, 0);
                        composerD.t();
                    }
                    Composer composer9 = composerD;
                    i6 = 0;
                    af.g(title, modifierF10, jA, (i3) null, w.f(18), (y) null, k3.d0.b.b(), m.b(new k[]{s.b(f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, j.h(iF5), w.f(27), 0, false, 0, 0, (Function1) null, (z2) null, composer9, 1597440, 48, 258856);
                    composerD = composer9;
                    Unit unit14 = Unit.INSTANCE;
                    composerD.t();
                }
                subtitle = optionPickerComposeDisplayModel.getSubtitle();
                if (subtitle == null) {
                    composerD.v(-1980191779);
                    composerD.t();
                    i7 = 32;
                } else {
                    composerD.v(-1980191778);
                    modifier2 = Modifier.a;
                    d0 d0VarB5 = b3.b(iVar.j(), aVar.l(), composerD, i6);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, i6));
                    c0 c0VarI10 = composerD.i();
                    Modifier modifierE10 = c.e(composerD, modifier2);
                    function0A2 = aVar2.a();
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
                    q3.b(composerA2, d0VarB5, aVar2.e());
                    q3.b(composerA2, c0VarI10, aVar2.g());
                    function2B2 = aVar2.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE10, aVar2.f());
                    f3Var = f3.a;
                    subtitleIconRes = optionPickerComposeDisplayModel.getSubtitleIconRes();
                    if (subtitleIconRes == null) {
                        composerD.v(164379963);
                        composerD.t();
                        modifier3 = modifier2;
                    } else {
                        composerD.v(164379964);
                        int iIntValue3 = subtitleIconRes.intValue();
                        Modifier modifierR11 = g3.r(o2.r(f3Var.b(modifier2, aVar.i()), 0.0f, 0.0f, h.h(4), 0.0f, 11, (Object) null), optionPickerComposeDisplayModel.m110getSubtitleIconSizeD9Ej5fM());
                        i2.d dVarC3 = b3.d.c(iIntValue3, composerD, i6);
                        Composer composer10 = composerD;
                        modifier3 = modifier2;
                        d1.c(dVarC3, "", modifierR11, (e) null, (u2.h) null, 0.0f, (j0) null, composer10, 48, 120);
                        composerD = composer10;
                        Unit unit15 = Unit.INSTANCE;
                        composerD.t();
                    }
                    Modifier modifierH5 = g3.h(modifier3, 0.0f, 1, obj);
                    if (i5 == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO4 = composerD.O();
                    if (z5) {
                        objO4 = new Function1() { // from class: dm.k1
                            public final Object invoke(Object obj2) {
                                return OptionPickerKt.OptionPicker$lambda$1$2$0$1$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: dm.k1
                            public final Object invoke(Object obj2) {
                                return OptionPickerKt.OptionPicker$lambda$1$2$0$1$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Modifier modifierF11 = u.f(modifierH5, false, (Function1) objO4, 1, obj);
                    int iF6 = j.b.f();
                    if (optionPickerComposeDisplayModel.isError()) {
                        composerD.v(165237579);
                        jA2 = a.a(optionPickerComposeDisplayModel.getSubtitleErrorColor(), composerD, 0);
                        composerD.t();
                    } else {
                        composerD.v(165336779);
                        jA2 = a.a(optionPickerComposeDisplayModel.getSubtitleValidColor(), composerD, 0);
                        composerD.t();
                    }
                    l lVarB3 = m.b(new k[]{s.b(f.twdc_font_heavy, (k3.d0) null, 0, 0, 14, (Object) null)});
                    long jM109getSubtitleFontSizeXSAIIZE3 = optionPickerComposeDisplayModel.m109getSubtitleFontSizeXSAIIZE();
                    long jF3 = w.f(21);
                    k3.d0 subtitleFontType3 = optionPickerComposeDisplayModel.getSubtitleFontType();
                    j jVarH3 = j.h(iF6);
                    Composer composer11 = composerD;
                    i7 = 32;
                    af.g(subtitle, modifierF11, jA2, (i3) null, jM109getSubtitleFontSizeXSAIIZE3, (y) null, subtitleFontType3, lVarB3, 0L, (r3.k) null, jVarH3, jF3, 0, false, 0, 0, (Function1) null, (z2) null, composer11, 0, 48, 258856);
                    composerD = composer11;
                    composerD.l();
                    Unit unit16 = Unit.INSTANCE;
                    composerD.t();
                }
                if (optionPickerComposeDisplayModel.getListOfOptionItem().isEmpty()) {
                    composerD.v(-1978696524);
                    Modifier.a aVar7 = Modifier.a;
                    if (i5 == i7) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO6 = composerD.O();
                    if (z7) {
                        objO6 = new Function1() { // from class: dm.l1
                            public final Object invoke(Object obj2) {
                                return OptionPickerKt.OptionPicker$lambda$1$3$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                            }
                        };
                        composerD.I(objO6);
                    } else {
                        objO6 = new Function1() { // from class: dm.l1
                            public final Object invoke(Object obj2) {
                                return OptionPickerKt.OptionPicker$lambda$1$3$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                            }
                        };
                        composerD.I(objO6);
                    }
                    Modifier modifierF12 = u.f(aVar7, false, (Function1) objO6, 1, obj);
                    d0 d0VarA6 = b0.a(iVar.k(), aVar.k(), composerD, 0);
                    iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI11 = composerD.i();
                    Modifier modifierE11 = c.e(composerD, modifierF12);
                    function0A3 = aVar2.a();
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
                    q3.b(composerA3, d0VarA6, aVar2.e());
                    q3.b(composerA3, c0VarI11, aVar2.g());
                    function2B3 = aVar2.b();
                    if (composerA3.C()) {
                        composerA3.I(Integer.valueOf(iHashCode3));
                        composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                    } else {
                        composerA3.I(Integer.valueOf(iHashCode3));
                        composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                    }
                    q3.b(composerA3, modifierE11, aVar2.f());
                    composerD.v(679658395);
                    while (r0.hasNext()) {
                        Modifier modifierR12 = o2.r(g3.h(Modifier.a, 0.0f, 1, obj), 0.0f, optionPickerComposeDisplayModel.m108getOptionItemPaddingTopD9Ej5fM(), 0.0f, 0.0f, 13, (Object) null);
                        d0 d0VarB6 = b3.b(i.a.r(h.h(8)), e.a.l(), composerD, 6);
                        iHashCode4 = Long.hashCode(k1.g.b(composerD, 0));
                        c0 c0VarI12 = composerD.i();
                        Modifier modifierE12 = c.e(composerD, modifierR12);
                        g.a aVar8 = g.y0;
                        function0A4 = aVar8.a();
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
                        q3.b(composerA4, d0VarB6, aVar8.e());
                        q3.b(composerA4, c0VarI12, aVar8.g());
                        function2B4 = aVar8.b();
                        if (composerA4.C()) {
                            composerA4.I(Integer.valueOf(iHashCode4));
                            composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                        } else {
                            composerA4.I(Integer.valueOf(iHashCode4));
                            composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                        }
                        q3.b(composerA4, modifierE12, aVar8.f());
                        f3Var2 = f3.a;
                        composerD.v(-1223330263);
                        while (r19.hasNext()) {
                            Modifier modifierC3 = e3.c(f3Var2, Modifier.a, 1.0f, false, 2, (Object) null);
                            if ((i8 & 896) == 256) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            objO7 = composerD.O();
                            if (z8) {
                                function12 = function8;
                                objO7 = new Function1() { // from class: dm.m1
                                    public final Object invoke(Object obj2) {
                                        return OptionPickerKt.OptionPicker$lambda$1$4$0$0$0$0$0(function12, (String) obj2);
                                    }
                                };
                                composerD.I(objO7);
                            } else {
                                function12 = function8;
                                objO7 = new Function1() { // from class: dm.m1
                                    public final Object invoke(Object obj2) {
                                        return OptionPickerKt.OptionPicker$lambda$1$4$0$0$0$0$0(function12, (String) obj2);
                                    }
                                };
                                composerD.I(objO7);
                            }
                            Function1 function16 = (Function1) objO7;
                            if ((i8 & 7168) == 2048) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            objO8 = composerD.O();
                            if (z9) {
                                function13 = function7;
                                objO8 = new Function1() { // from class: dm.n1
                                    public final Object invoke(Object obj2) {
                                        return OptionPickerKt.OptionPicker$lambda$1$4$0$0$0$1$0(function13, (String) obj2);
                                    }
                                };
                                composerD.I(objO8);
                            } else {
                                function13 = function7;
                                objO8 = new Function1() { // from class: dm.n1
                                    public final Object invoke(Object obj2) {
                                        return OptionPickerKt.OptionPicker$lambda$1$4$0$0$0$1$0(function13, (String) obj2);
                                    }
                                };
                                composerD.I(objO8);
                            }
                            function7 = function13;
                            OptionPickerItemKt.OptionPickerItem(modifierC3, optionPickerItemDisplayModel, function16, (Function1) objO8, composerD, 0, 0);
                            function8 = function12;
                        }
                        function10 = function8;
                        char c3 = 256;
                        composerD.t();
                        if (optionPickerComposeDisplayModel.isOptionItemFixedWidth()) {
                            function11 = function10;
                            composerD.v(725735613);
                        } else {
                            function11 = function10;
                            composerD.v(725735613);
                        }
                        composerD.t();
                        composerD.l();
                        function8 = function11;
                    }
                    function9 = function8;
                    composerD.t();
                    composerD.l();
                    composerD.t();
                    Unit unit17 = Unit.INSTANCE;
                    composer2 = composerD;
                } else {
                    function9 = function8;
                    composerD.v(-1976592244);
                    emptyOptionLabel = optionPickerComposeDisplayModel.getEmptyOptionLabel();
                    if (emptyOptionLabel == null) {
                        composerD.v(-1976592245);
                        composerD.t();
                        composer2 = composerD;
                    } else {
                        composerD.v(-1976592244);
                        Modifier modifierH6 = g3.h(Modifier.a, 0.0f, 1, obj);
                        if (i5 == i7) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objO5 = composerD.O();
                        if (z6) {
                            objO5 = new Function1() { // from class: dm.a1
                                public final Object invoke(Object obj2) {
                                    return OptionPickerKt.OptionPicker$lambda$1$5$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                                }
                            };
                            composerD.I(objO5);
                        } else {
                            objO5 = new Function1() { // from class: dm.a1
                                public final Object invoke(Object obj2) {
                                    return OptionPickerKt.OptionPicker$lambda$1$5$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                                }
                            };
                            composerD.I(objO5);
                        }
                        composer2 = composerD;
                        af.g(emptyOptionLabel, o2.p(u.f(modifierH6, false, (Function1) objO5, 1, obj), 0.0f, h.h(40), 1, obj), a.a(j70.c.hyperion_cool_gray_700, composerD, 0), (i3) null, w.f(14), (y) null, k3.d0.b.f(), m.b(new k[]{s.b(f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, j.h(j.b.a()), w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer2, 1597440, 48, 258856);
                        Unit unit18 = Unit.INSTANCE;
                        composer2.t();
                    }
                    composer2.t();
                }
                composer2.l();
                if (d.P()) {
                    d.X();
                }
                function5 = function9;
                function6 = function7;
            } else {
                composer2 = composerD;
                composer2.r();
                function5 = function3;
                function6 = function4;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: dm.b1
                    public final Object invoke(Object obj2, Object obj3) {
                        return OptionPickerKt.OptionPicker$lambda$2(modifier, optionPickerComposeDisplayModel, function5, function6, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        function4 = function2;
        if ((i8 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i8 & 1)) {
            if (i9 != 0) {
                function3 = null;
            }
            if (i3 != 0) {
                function4 = null;
            }
            if (d.P()) {
                d.Y(1549302085, i8, -1, "com.disney.hkdluilib.view.optionpickerrevamp.OptionPicker (OptionPicker.kt:35)");
            }
            i5 = i8 & 112;
            if (i5 == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO = composerD.O();
            if (z2) {
                objO = new Function1() { // from class: dm.h1
                    public final Object invoke(Object obj2) {
                        return OptionPickerKt.OptionPicker$lambda$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function1() { // from class: dm.h1
                    public final Object invoke(Object obj2) {
                        return OptionPickerKt.OptionPicker$lambda$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF13 = u.f(modifier, false, (Function1) objO, 1, (Object) null);
            iVar = i.a;
            i.m mVarK4 = iVar.k();
            aVar = e.a;
            d0 d0VarA7 = b0.a(mVarK4, aVar.k(), composerD, 0);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI13 = composerD.i();
            Modifier modifierE13 = c.e(composerD, modifierF13);
            aVar2 = g.y0;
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
            q3.b(composerA, d0VarA7, aVar2.e());
            q3.b(composerA, c0VarI13, aVar2.g());
            function2B = aVar2.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE13, aVar2.f());
            f0 f0Var4 = f0.a;
            remark = optionPickerComposeDisplayModel.getRemark();
            if (remark == null) {
                composerD.v(-1981847675);
                composerD.t();
                f = 0.0f;
                obj = null;
                function8 = function3;
                function7 = function4;
            } else {
                composerD.v(-1981847674);
                Modifier modifierR13 = o2.r(g3.h(Modifier.a, 0.0f, 1, (Object) null), 0.0f, h.h(16), 0.0f, 0.0f, 13, (Object) null);
                if (i5 == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO2 = composerD.O();
                if (z3) {
                    objO2 = new Function1() { // from class: dm.i1
                        public final Object invoke(Object obj2) {
                            return OptionPickerKt.OptionPicker$lambda$1$0$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: dm.i1
                        public final Object invoke(Object obj2) {
                            return OptionPickerKt.OptionPicker$lambda$1$0$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                        }
                    };
                    composerD.I(objO2);
                }
                obj = null;
                function7 = function4;
                function8 = function3;
                f = 0.0f;
                af.g(remark, u.f(modifierR13, false, (Function1) objO2, 1, (Object) null), a.a(j70.c.hyperion_cool_gray_700, composerD, 0), (i3) null, w.f(16), (y) null, k3.d0.b.f(), m.b(new k[]{s.b(f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, j.h(j.b.b()), w.f(24), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 258856);
                composerD = composerD;
                Unit unit19 = Unit.INSTANCE;
                composerD.t();
            }
            title = optionPickerComposeDisplayModel.getTitle();
            if (title == null) {
                composerD.v(-1981102931);
                composerD.t();
                i6 = 0;
            } else {
                composerD.v(-1981102930);
                Modifier modifierR14 = o2.r(g3.h(Modifier.a, f, 1, obj), 0.0f, h.h(16), 0.0f, 0.0f, 13, (Object) null);
                if (i5 == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO3 = composerD.O();
                if (z4) {
                    objO3 = new Function1() { // from class: dm.j1
                        public final Object invoke(Object obj2) {
                            return OptionPickerKt.OptionPicker$lambda$1$1$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: dm.j1
                        public final Object invoke(Object obj2) {
                            return OptionPickerKt.OptionPicker$lambda$1$1$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                        }
                    };
                    composerD.I(objO3);
                }
                Modifier modifierF14 = u.f(modifierR14, false, (Function1) objO3, 1, obj);
                int iF7 = j.b.f();
                if (optionPickerComposeDisplayModel.isError()) {
                    composerD.v(481408505);
                    jA = a.a(optionPickerComposeDisplayModel.getTitleErrorColor(), composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(481496793);
                    jA = a.a(optionPickerComposeDisplayModel.getTitleValidColor(), composerD, 0);
                    composerD.t();
                }
                Composer composer12 = composerD;
                i6 = 0;
                af.g(title, modifierF14, jA, (i3) null, w.f(18), (y) null, k3.d0.b.b(), m.b(new k[]{s.b(f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, j.h(iF7), w.f(27), 0, false, 0, 0, (Function1) null, (z2) null, composer12, 1597440, 48, 258856);
                composerD = composer12;
                Unit unit110 = Unit.INSTANCE;
                composerD.t();
            }
            subtitle = optionPickerComposeDisplayModel.getSubtitle();
            if (subtitle == null) {
                composerD.v(-1980191779);
                composerD.t();
                i7 = 32;
            } else {
                composerD.v(-1980191778);
                modifier2 = Modifier.a;
                d0 d0VarB7 = b3.b(iVar.j(), aVar.l(), composerD, i6);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, i6));
                c0 c0VarI14 = composerD.i();
                Modifier modifierE14 = c.e(composerD, modifier2);
                function0A2 = aVar2.a();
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
                q3.b(composerA2, d0VarB7, aVar2.e());
                q3.b(composerA2, c0VarI14, aVar2.g());
                function2B2 = aVar2.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE14, aVar2.f());
                f3Var = f3.a;
                subtitleIconRes = optionPickerComposeDisplayModel.getSubtitleIconRes();
                if (subtitleIconRes == null) {
                    composerD.v(164379963);
                    composerD.t();
                    modifier3 = modifier2;
                } else {
                    composerD.v(164379964);
                    int iIntValue4 = subtitleIconRes.intValue();
                    Modifier modifierR15 = g3.r(o2.r(f3Var.b(modifier2, aVar.i()), 0.0f, 0.0f, h.h(4), 0.0f, 11, (Object) null), optionPickerComposeDisplayModel.m110getSubtitleIconSizeD9Ej5fM());
                    i2.d dVarC4 = b3.d.c(iIntValue4, composerD, i6);
                    Composer composer13 = composerD;
                    modifier3 = modifier2;
                    d1.c(dVarC4, "", modifierR15, (e) null, (u2.h) null, 0.0f, (j0) null, composer13, 48, 120);
                    composerD = composer13;
                    Unit unit111 = Unit.INSTANCE;
                    composerD.t();
                }
                Modifier modifierH7 = g3.h(modifier3, 0.0f, 1, obj);
                if (i5 == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objO4 = composerD.O();
                if (z5) {
                    objO4 = new Function1() { // from class: dm.k1
                        public final Object invoke(Object obj2) {
                            return OptionPickerKt.OptionPicker$lambda$1$2$0$1$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: dm.k1
                        public final Object invoke(Object obj2) {
                            return OptionPickerKt.OptionPicker$lambda$1$2$0$1$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                        }
                    };
                    composerD.I(objO4);
                }
                Modifier modifierF15 = u.f(modifierH7, false, (Function1) objO4, 1, obj);
                int iF8 = j.b.f();
                if (optionPickerComposeDisplayModel.isError()) {
                    composerD.v(165237579);
                    jA2 = a.a(optionPickerComposeDisplayModel.getSubtitleErrorColor(), composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(165336779);
                    jA2 = a.a(optionPickerComposeDisplayModel.getSubtitleValidColor(), composerD, 0);
                    composerD.t();
                }
                l lVarB4 = m.b(new k[]{s.b(f.twdc_font_heavy, (k3.d0) null, 0, 0, 14, (Object) null)});
                long jM109getSubtitleFontSizeXSAIIZE4 = optionPickerComposeDisplayModel.m109getSubtitleFontSizeXSAIIZE();
                long jF4 = w.f(21);
                k3.d0 subtitleFontType4 = optionPickerComposeDisplayModel.getSubtitleFontType();
                j jVarH4 = j.h(iF8);
                Composer composer14 = composerD;
                i7 = 32;
                af.g(subtitle, modifierF15, jA2, (i3) null, jM109getSubtitleFontSizeXSAIIZE4, (y) null, subtitleFontType4, lVarB4, 0L, (r3.k) null, jVarH4, jF4, 0, false, 0, 0, (Function1) null, (z2) null, composer14, 0, 48, 258856);
                composerD = composer14;
                composerD.l();
                Unit unit112 = Unit.INSTANCE;
                composerD.t();
            }
            if (optionPickerComposeDisplayModel.getListOfOptionItem().isEmpty()) {
                composerD.v(-1978696524);
                Modifier.a aVar9 = Modifier.a;
                if (i5 == i7) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                objO6 = composerD.O();
                if (z7) {
                    objO6 = new Function1() { // from class: dm.l1
                        public final Object invoke(Object obj2) {
                            return OptionPickerKt.OptionPicker$lambda$1$3$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                        }
                    };
                    composerD.I(objO6);
                } else {
                    objO6 = new Function1() { // from class: dm.l1
                        public final Object invoke(Object obj2) {
                            return OptionPickerKt.OptionPicker$lambda$1$3$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                        }
                    };
                    composerD.I(objO6);
                }
                Modifier modifierF16 = u.f(aVar9, false, (Function1) objO6, 1, obj);
                d0 d0VarA8 = b0.a(iVar.k(), aVar.k(), composerD, 0);
                iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI15 = composerD.i();
                Modifier modifierE15 = c.e(composerD, modifierF16);
                function0A3 = aVar2.a();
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
                q3.b(composerA3, d0VarA8, aVar2.e());
                q3.b(composerA3, c0VarI15, aVar2.g());
                function2B3 = aVar2.b();
                if (composerA3.C()) {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                }
                q3.b(composerA3, modifierE15, aVar2.f());
                composerD.v(679658395);
                while (r0.hasNext()) {
                    Modifier modifierR16 = o2.r(g3.h(Modifier.a, 0.0f, 1, obj), 0.0f, optionPickerComposeDisplayModel.m108getOptionItemPaddingTopD9Ej5fM(), 0.0f, 0.0f, 13, (Object) null);
                    d0 d0VarB8 = b3.b(i.a.r(h.h(8)), e.a.l(), composerD, 6);
                    iHashCode4 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI16 = composerD.i();
                    Modifier modifierE16 = c.e(composerD, modifierR16);
                    g.a aVar10 = g.y0;
                    function0A4 = aVar10.a();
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
                    q3.b(composerA4, d0VarB8, aVar10.e());
                    q3.b(composerA4, c0VarI16, aVar10.g());
                    function2B4 = aVar10.b();
                    if (composerA4.C()) {
                        composerA4.I(Integer.valueOf(iHashCode4));
                        composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                    } else {
                        composerA4.I(Integer.valueOf(iHashCode4));
                        composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                    }
                    q3.b(composerA4, modifierE16, aVar10.f());
                    f3Var2 = f3.a;
                    composerD.v(-1223330263);
                    while (r19.hasNext()) {
                        Modifier modifierC4 = e3.c(f3Var2, Modifier.a, 1.0f, false, 2, (Object) null);
                        if ((i8 & 896) == 256) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objO7 = composerD.O();
                        if (z8) {
                            function12 = function8;
                            objO7 = new Function1() { // from class: dm.m1
                                public final Object invoke(Object obj2) {
                                    return OptionPickerKt.OptionPicker$lambda$1$4$0$0$0$0$0(function12, (String) obj2);
                                }
                            };
                            composerD.I(objO7);
                        } else {
                            function12 = function8;
                            objO7 = new Function1() { // from class: dm.m1
                                public final Object invoke(Object obj2) {
                                    return OptionPickerKt.OptionPicker$lambda$1$4$0$0$0$0$0(function12, (String) obj2);
                                }
                            };
                            composerD.I(objO7);
                        }
                        Function1 function17 = (Function1) objO7;
                        if ((i8 & 7168) == 2048) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        objO8 = composerD.O();
                        if (z9) {
                            function13 = function7;
                            objO8 = new Function1() { // from class: dm.n1
                                public final Object invoke(Object obj2) {
                                    return OptionPickerKt.OptionPicker$lambda$1$4$0$0$0$1$0(function13, (String) obj2);
                                }
                            };
                            composerD.I(objO8);
                        } else {
                            function13 = function7;
                            objO8 = new Function1() { // from class: dm.n1
                                public final Object invoke(Object obj2) {
                                    return OptionPickerKt.OptionPicker$lambda$1$4$0$0$0$1$0(function13, (String) obj2);
                                }
                            };
                            composerD.I(objO8);
                        }
                        function7 = function13;
                        OptionPickerItemKt.OptionPickerItem(modifierC4, optionPickerItemDisplayModel, function17, (Function1) objO8, composerD, 0, 0);
                        function8 = function12;
                    }
                    function10 = function8;
                    char c4 = 256;
                    composerD.t();
                    if (optionPickerComposeDisplayModel.isOptionItemFixedWidth()) {
                        function11 = function10;
                        composerD.v(725735613);
                    } else {
                        function11 = function10;
                        composerD.v(725735613);
                    }
                    composerD.t();
                    composerD.l();
                    function8 = function11;
                }
                function9 = function8;
                composerD.t();
                composerD.l();
                composerD.t();
                Unit unit113 = Unit.INSTANCE;
                composer2 = composerD;
            } else {
                function9 = function8;
                composerD.v(-1976592244);
                emptyOptionLabel = optionPickerComposeDisplayModel.getEmptyOptionLabel();
                if (emptyOptionLabel == null) {
                    composerD.v(-1976592245);
                    composerD.t();
                    composer2 = composerD;
                } else {
                    composerD.v(-1976592244);
                    Modifier modifierH8 = g3.h(Modifier.a, 0.0f, 1, obj);
                    if (i5 == i7) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objO5 = composerD.O();
                    if (z6) {
                        objO5 = new Function1() { // from class: dm.a1
                            public final Object invoke(Object obj2) {
                                return OptionPickerKt.OptionPicker$lambda$1$5$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: dm.a1
                            public final Object invoke(Object obj2) {
                                return OptionPickerKt.OptionPicker$lambda$1$5$0$0(optionPickerComposeDisplayModel, (d3.f0) obj2);
                            }
                        };
                        composerD.I(objO5);
                    }
                    composer2 = composerD;
                    af.g(emptyOptionLabel, o2.p(u.f(modifierH8, false, (Function1) objO5, 1, obj), 0.0f, h.h(40), 1, obj), a.a(j70.c.hyperion_cool_gray_700, composerD, 0), (i3) null, w.f(14), (y) null, k3.d0.b.f(), m.b(new k[]{s.b(f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, j.h(j.b.a()), w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer2, 1597440, 48, 258856);
                    Unit unit114 = Unit.INSTANCE;
                    composer2.t();
                }
                composer2.t();
            }
            composer2.l();
            if (d.P()) {
                d.X();
            }
            function5 = function9;
            function6 = function7;
        } else {
            composer2 = composerD;
            composer2.r();
            function5 = function3;
            function6 = function4;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: dm.b1
                public final Object invoke(Object obj2, Object obj3) {
                    return OptionPickerKt.OptionPicker$lambda$2(modifier, optionPickerComposeDisplayModel, function5, function6, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionPicker$lambda$0$0(OptionPickerComposeDisplayModel optionPickerComposeDisplayModel, d3.f0 f0Var) {
        String containerContentDescription;
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        OptionPickerAccessibility accessibility = optionPickerComposeDisplayModel.getAccessibility();
        if (accessibility == null || (containerContentDescription = accessibility.getContainerContentDescription()) == null) {
            containerContentDescription = "";
        }
        d3.d0.d0(f0Var, containerContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionPicker$lambda$1$0$0$0(OptionPickerComposeDisplayModel optionPickerComposeDisplayModel, d3.f0 f0Var) {
        String remarkContentDescription;
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        OptionPickerAccessibility accessibility = optionPickerComposeDisplayModel.getAccessibility();
        if (accessibility == null || (remarkContentDescription = accessibility.getRemarkContentDescription()) == null) {
            remarkContentDescription = "";
        }
        d3.d0.d0(f0Var, remarkContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionPicker$lambda$1$1$0$0(OptionPickerComposeDisplayModel optionPickerComposeDisplayModel, d3.f0 f0Var) {
        String titleContentDescription;
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        OptionPickerAccessibility accessibility = optionPickerComposeDisplayModel.getAccessibility();
        if (accessibility == null || (titleContentDescription = accessibility.getTitleContentDescription()) == null) {
            titleContentDescription = "";
        }
        d3.d0.d0(f0Var, titleContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionPicker$lambda$1$2$0$1$0(OptionPickerComposeDisplayModel optionPickerComposeDisplayModel, d3.f0 f0Var) {
        String subtitleContentDescription;
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        OptionPickerAccessibility accessibility = optionPickerComposeDisplayModel.getAccessibility();
        if (accessibility == null || (subtitleContentDescription = accessibility.getSubtitleContentDescription()) == null) {
            subtitleContentDescription = "";
        }
        d3.d0.d0(f0Var, subtitleContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionPicker$lambda$1$3$0(OptionPickerComposeDisplayModel optionPickerComposeDisplayModel, d3.f0 f0Var) {
        String listContainerContentDescription;
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        OptionPickerAccessibility accessibility = optionPickerComposeDisplayModel.getAccessibility();
        if (accessibility == null || (listContainerContentDescription = accessibility.getListContainerContentDescription()) == null) {
            listContainerContentDescription = "";
        }
        d3.d0.d0(f0Var, listContainerContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionPicker$lambda$1$4$0$0$0$0$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, NotificationCenterActivity.NOTIFICATION_ID);
        if (function1 != null) {
            function1.invoke(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionPicker$lambda$1$4$0$0$0$1$0(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, NotificationCenterActivity.NOTIFICATION_ID);
        if (function1 != null) {
            function1.invoke(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionPicker$lambda$1$5$0$0(OptionPickerComposeDisplayModel optionPickerComposeDisplayModel, d3.f0 f0Var) {
        String emptyOptionLabelContentDescription;
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        OptionPickerAccessibility accessibility = optionPickerComposeDisplayModel.getAccessibility();
        if (accessibility == null || (emptyOptionLabelContentDescription = accessibility.getEmptyOptionLabelContentDescription()) == null) {
            emptyOptionLabelContentDescription = "";
        }
        d3.d0.d0(f0Var, emptyOptionLabelContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionPicker$lambda$2(Modifier modifier, OptionPickerComposeDisplayModel optionPickerComposeDisplayModel, Function1 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        OptionPicker(modifier, optionPickerComposeDisplayModel, function1, function2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void PreviewOptionPicker(Composer composer, final int i) {
        Composer composerD = composer.D(1568777676);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(1568777676, i, -1, "com.disney.hkdluilib.view.optionpickerrevamp.PreviewOptionPicker (OptionPicker.kt:188)");
            }
            Modifier modifierD = androidx.compose.foundation.h.d(g3.h(Modifier.a, 0.0f, 1, (Object) null), a.a(j70.c.white, composerD, 0), (x1) null, 2, (Object) null);
            int i2 = R.drawable.icon_alert;
            int i3 = R.drawable.cokedemo;
            OptionPickerItemAccessibility optionPickerItemAccessibility = new OptionPickerItemAccessibility("container", HKDLProfileWebServices.WEB_MESSAGE_PARAM_IMAGE, "title", null, "button label", "feature tag", null, 72, null);
            j.a aVar = j.b;
            OptionPickerComposeDisplayModel optionPickerComposeDisplayModel = new OptionPickerComposeDisplayModel("123", false, 1, "There's no available options", "* Required", "*Select Drink", 0, 0, 0.0f, 0, 0, Integer.valueOf(i2), "* Required", 0L, null, 0.0f, false, CollectionsKt.listOf(new OptionPickerItemDisplayModel[]{new OptionPickerItemDisplayModel("123", true, "20th Anniversary Party Champagne Flute with “Party Bubbles Soda Cream”", aVar.f(), 0.0f, "+HK$98.00", 0, null, null, null, null, Integer.valueOf(i3), optionPickerItemAccessibility, 0, 0, Integer.valueOf(R.drawable.discount), "Featured", Integer.valueOf(R.array.discount_colors), 0, 0, false, 1861584, null), new OptionPickerItemDisplayModel("123", true, "Option 1", aVar.f(), 0.0f, null, 0, null, null, "customise", null, Integer.valueOf(R.drawable.cokedemo), new OptionPickerItemAccessibility("container", HKDLProfileWebServices.WEB_MESSAGE_PARAM_IMAGE, "title", null, "button label", null, null, 104, null), 0, 0, null, null, null, 0, 0, false, 2090480, null), new OptionPickerItemDisplayModel("123", true, "Option 1", aVar.f(), 0.0f, null, 0, null, null, "customise", null, Integer.valueOf(R.drawable.cokedemo), new OptionPickerItemAccessibility("container", HKDLProfileWebServices.WEB_MESSAGE_PARAM_IMAGE, "title", null, "button label", null, null, 104, null), 0, 0, null, null, null, 0, 0, false, 2090480, null), new OptionPickerItemDisplayModel("123", true, "Option 1", aVar.f(), 0.0f, "+HK$5.00", 0, null, null, "customise", null, Integer.valueOf(R.drawable.cokedemo), new OptionPickerItemAccessibility("container", HKDLProfileWebServices.WEB_MESSAGE_PARAM_IMAGE, "title", null, "button label", null, null, 104, null), 0, 0, null, null, null, 0, 0, true, 1041872, null)}), new OptionPickerAccessibility("container", null, "title", null, "empty option", "remark", HKDLProfileWebServices.WEB_MESSAGE_PARAM_IMAGE, 10, null), 124866, null);
            Object objO = composerD.O();
            Composer.a aVar2 = Composer.a;
            if (objO == aVar2.a()) {
                objO = new Function1() { // from class: dm.c1
                    public final Object invoke(Object obj) {
                        return OptionPickerKt.PreviewOptionPicker$lambda$0$0((String) obj);
                    }
                };
                composerD.I(objO);
            }
            Function1 function1 = (Function1) objO;
            Object objO2 = composerD.O();
            if (objO2 == aVar2.a()) {
                objO2 = new Function1() { // from class: dm.d1
                    public final Object invoke(Object obj) {
                        return OptionPickerKt.PreviewOptionPicker$lambda$1$0((String) obj);
                    }
                };
                composerD.I(objO2);
            }
            OptionPicker(modifierD, optionPickerComposeDisplayModel, function1, (Function1) objO2, composerD, 3456, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: dm.e1
                public final Object invoke(Object obj, Object obj2) {
                    return OptionPickerKt.PreviewOptionPicker$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewOptionPicker$lambda$0$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        LogInstrumentation.d("denny", "PreviewOptionPicker: " + str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewOptionPicker$lambda$1$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        LogInstrumentation.d("denny", "PreviewOptionPicker: button " + str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewOptionPicker$lambda$2(int i, Composer composer, int i2) {
        PreviewOptionPicker(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PreviewOptionPickerEmptyState(Composer composer, final int i) {
        Composer composerD = composer.D(-341642512);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(-341642512, i, -1, "com.disney.hkdluilib.view.optionpickerrevamp.PreviewOptionPickerEmptyState (OptionPicker.kt:284)");
            }
            Modifier modifierD = androidx.compose.foundation.h.d(g3.h(Modifier.a, 0.0f, 1, (Object) null), a.a(j70.c.white, composerD, 0), (x1) null, 2, (Object) null);
            OptionPickerComposeDisplayModel optionPickerComposeDisplayModel = new OptionPickerComposeDisplayModel("123", false, 0, "There's no available options", "* Required", "*Select Drink", 0, 0, 0.0f, 0, 0, Integer.valueOf(R.drawable.icon_alert), "* Required", 0L, null, 0.0f, false, CollectionsKt.emptyList(), new OptionPickerAccessibility("container", null, "title", null, "empty option", "remark", HKDLProfileWebServices.WEB_MESSAGE_PARAM_IMAGE, 10, null), 124870, null);
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function1() { // from class: dm.z0
                    public final Object invoke(Object obj) {
                        return OptionPickerKt.PreviewOptionPickerEmptyState$lambda$0$0((String) obj);
                    }
                };
                composerD.I(objO);
            }
            Function1 function1 = (Function1) objO;
            Object objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: dm.f1
                    public final Object invoke(Object obj) {
                        return OptionPickerKt.PreviewOptionPickerEmptyState$lambda$1$0((String) obj);
                    }
                };
                composerD.I(objO2);
            }
            OptionPicker(modifierD, optionPickerComposeDisplayModel, function1, (Function1) objO2, composerD, 3456, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: dm.g1
                public final Object invoke(Object obj, Object obj2) {
                    return OptionPickerKt.PreviewOptionPickerEmptyState$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewOptionPickerEmptyState$lambda$0$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        LogInstrumentation.d("denny", "PreviewOptionPicker: " + str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewOptionPickerEmptyState$lambda$1$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        LogInstrumentation.d("denny", "PreviewOptionPicker: button " + str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewOptionPickerEmptyState$lambda$2(int i, Composer composer, int i2) {
        PreviewOptionPickerEmptyState(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
