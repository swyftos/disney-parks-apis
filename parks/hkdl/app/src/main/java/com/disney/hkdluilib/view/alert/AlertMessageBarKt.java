package com.disney.hkdluilib.view.alert;

import android.R;
import android.content.Context;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b3.a;
import com.disney.hkdluilib.view.alert.AlertMessageBarKt;
import com.google.android.gms.vision.barcode.Barcode;
import d3.f0;
import d3.j;
import d3.u;
import e0.l;
import e0.m;
import g1.af;
import g3.z2;
import j70.c;
import j70.f;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q3;
import k3.k;
import k3.s;
import k3.y;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import o0.i3;
import u2.d0;
import u3.w;
import w2.g;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u001a7\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\n\u001aA\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0002\u0010\u0013\u001a\r\u0010\u0014\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0015¨\u0006\u0016"}, d2 = {"AlertMessageBar", "", "modifier", "Landroidx/compose/ui/Modifier;", "model", "Lcom/disney/hkdluilib/view/alert/AlertMessageBarDisplayModel;", "isDescriptionShown", "", "onClickShowMore", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Lcom/disney/hkdluilib/view/alert/AlertMessageBarDisplayModel;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "AlertMessageLabel", "text", "", "fontSizeRes", "", "fontColorRes", "fontTypeRes", "contentDescriptionValue", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;IIILjava/lang/String;Landroidx/compose/runtime/Composer;II)V", "PreviewAlertMessageBar", "(Landroidx/compose/runtime/Composer;I)V", "hkdl-ui-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlertMessageBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertMessageBar.kt\ncom/disney/hkdluilib/view/alert/AlertMessageBarKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,190:1\n113#2:191\n113#2:192\n113#2:273\n113#2:274\n113#2:311\n113#2:316\n113#2:361\n1282#3,6:193\n1282#3,6:355\n1282#3,6:377\n1282#3,6:383\n87#4:199\n84#4,9:200\n87#4:317\n83#4,10:318\n94#4:365\n94#4:373\n80#5,6:209\n87#5,3:224\n90#5,2:233\n80#5,6:246\n87#5,3:261\n90#5,2:270\n80#5,6:284\n87#5,3:299\n90#5,2:308\n94#5:314\n80#5,6:328\n87#5,3:343\n90#5,2:352\n94#5:364\n94#5:368\n94#5:372\n391#6,9:215\n400#6:235\n391#6,9:252\n400#6:272\n391#6,9:290\n400#6:310\n401#6,2:312\n391#6,9:334\n400#6:354\n401#6,2:362\n401#6,2:366\n401#6,2:370\n4360#7,6:227\n4360#7,6:264\n4360#7,6:302\n4360#7,6:346\n99#8:236\n96#8,9:237\n106#8:369\n70#9:275\n68#9,8:276\n77#9:315\n75#10:374\n75#10:375\n75#10:376\n*S KotlinDebug\n*F\n+ 1 AlertMessageBar.kt\ncom/disney/hkdluilib/view/alert/AlertMessageBarKt\n*L\n59#1:191\n60#1:192\n74#1:273\n75#1:274\n81#1:311\n89#1:316\n121#1:361\n62#1:193,6\n110#1:355,6\n164#1:377,6\n187#1:383,6\n54#1:199\n54#1:200,9\n92#1:317\n92#1:318,10\n92#1:365\n54#1:373\n54#1:209,6\n54#1:224,3\n54#1:233,2\n66#1:246,6\n66#1:261,3\n66#1:270,2\n72#1:284,6\n72#1:299,3\n72#1:308,2\n72#1:314\n92#1:328,6\n92#1:343,3\n92#1:352,2\n92#1:364\n66#1:368\n54#1:372\n54#1:215,9\n54#1:235\n66#1:252,9\n66#1:272\n72#1:290,9\n72#1:310\n72#1:312,2\n92#1:334,9\n92#1:354\n92#1:362,2\n66#1:366,2\n54#1:370,2\n54#1:227,6\n66#1:264,6\n72#1:302,6\n92#1:346,6\n66#1:236\n66#1:237,9\n66#1:369\n72#1:275\n72#1:276,8\n72#1:315\n147#1:374\n149#1:375\n152#1:376\n*E\n"})
public final class AlertMessageBarKt {
    /* JADX WARN: Code duplicated, block: B:101:0x0287  */
    /* JADX WARN: Code duplicated, block: B:104:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:107:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:108:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:113:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:116:0x0352  */
    /* JADX WARN: Code duplicated, block: B:119:0x0382  */
    /* JADX WARN: Code duplicated, block: B:122:0x038e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0392  */
    /* JADX WARN: Code duplicated, block: B:128:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:131:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:133:0x040b  */
    /* JADX WARN: Code duplicated, block: B:164:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:167:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:169:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:172:0x0508  */
    /* JADX WARN: Code duplicated, block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    /* JADX WARN: Code duplicated, block: B:35:0x006d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007b  */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0088  */
    /* JADX WARN: Code duplicated, block: B:46:0x008d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0091  */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:52:0x009c  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:65:0x0102  */
    /* JADX WARN: Code duplicated, block: B:70:0x013c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0176  */
    /* JADX WARN: Code duplicated, block: B:76:0x0182  */
    /* JADX WARN: Code duplicated, block: B:77:0x0186  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:85:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:88:0x0208  */
    /* JADX WARN: Code duplicated, block: B:89:0x020c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0239  */
    /* JADX WARN: Code duplicated, block: B:97:0x0257  */
    /* JADX WARN: Code duplicated, block: B:99:0x0281  */
    public static final void AlertMessageBar(Modifier modifier, final AlertMessageBarDisplayModel alertMessageBarDisplayModel, boolean z, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z2;
        boolean z3;
        Composer composer2;
        Modifier modifier3;
        final boolean z4;
        d3 d3VarF;
        Modifier modifier4;
        boolean z5;
        Modifier modifierD;
        float f;
        float f2;
        boolean zR;
        Object objO;
        e.a aVar;
        int iHashCode;
        g.a aVar2;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Modifier modifier5;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        Composer composer3;
        boolean z6;
        int i4;
        int iHashCode3;
        Function0 function0A3;
        Composer composerA3;
        Function2 function2B3;
        Composer composer4;
        CharSequence description;
        Modifier modifier6;
        int i5;
        int i6;
        Integer iconBackgroundColorRes;
        int iIntValue;
        int iHashCode4;
        Function0 function0A4;
        Composer composerA4;
        Function2 function2B4;
        Object objL;
        int i7;
        Intrinsics.checkNotNullParameter(alertMessageBarDisplayModel, "model");
        Intrinsics.checkNotNullParameter(function0, "onClickShowMore");
        Composer composerD = composer.D(-656373786);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(alertMessageBarDisplayModel) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i3 |= composerD.w(z2) ? 256 : Barcode.ITF;
            }
            if ((i & 3072) == 0) {
                if (composerD.R(function0)) {
                    i7 = Barcode.PDF417;
                } else {
                    i7 = Barcode.UPC_E;
                }
                i3 |= i7;
            }
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i3 & 1)) {
                if (i8 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i9 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (d.P()) {
                    d.Y(-656373786, i3, -1, "com.disney.hkdluilib.view.alert.AlertMessageBar (AlertMessageBar.kt:41)");
                }
                if (alertMessageBarDisplayModel.getBackgroundColorRes() != null) {
                    composerD.v(954883004);
                    composerD.v(584992108);
                    try {
                        Result.Companion companion = Result.Companion;
                        objL = Result.constructor-impl(i0.l(a.a(alertMessageBarDisplayModel.getBackgroundColorRes().intValue(), composerD, 0)));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        objL = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    composerD.t();
                    if (Result.exceptionOrNull-impl(objL) != null) {
                        objL = i0.l(a.a(c.white, composerD, 0));
                    }
                    modifierD = h.d(modifier4, ((i0) objL).z(), (x1) null, 2, (Object) null);
                    modifier3 = modifier4;
                    Unit unit = Unit.INSTANCE;
                    composerD.t();
                } else {
                    modifier3 = modifier4;
                    composerD.v(953116252);
                    composerD.t();
                    modifierD = modifier3;
                }
                f = 16;
                f2 = 12;
                Modifier modifierO = o2.o(g3.A(g3.h(modifierD, 0.0f, 1, (Object) null), (e.c) null, false, 3, (Object) null), u3.h.h(f), u3.h.h(f2));
                zR = composerD.R(alertMessageBarDisplayModel);
                objO = composerD.O();
                if (zR || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: zl.e
                        public final Object invoke(Object obj) {
                            return AlertMessageBarKt.AlertMessageBar$lambda$3$0(alertMessageBarDisplayModel, (f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF = u.f(modifierO, false, (Function1) objO, 1, (Object) null);
                i iVar = i.a;
                i.m mVarK = iVar.k();
                aVar = e.a;
                d0 d0VarA = b0.a(mVarK, aVar.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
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
                androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                modifier5 = Modifier.a;
                Modifier modifierA = g3.A(g3.h(modifier5, 0.0f, 1, (Object) null), (e.c) null, false, 3, (Object) null);
                d0 d0VarB = b3.b(iVar.j(), aVar.l(), composerD, 0);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierA);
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
                f3 f3Var = f3.a;
                if (alertMessageBarDisplayModel.getIconRes() != null) {
                    composerD.v(-1378691664);
                    Modifier modifierA2 = c2.e.a(g3.t(modifier5, u3.h.h(32), u3.h.h(24)), n0.h.d(u3.h.h(f2)));
                    iconBackgroundColorRes = alertMessageBarDisplayModel.getIconBackgroundColorRes();
                    if (iconBackgroundColorRes != null) {
                        iIntValue = iconBackgroundColorRes.intValue();
                    } else {
                        iIntValue = R.color.transparent;
                    }
                    Modifier modifierD2 = h.d(modifierA2, a.a(iIntValue, composerD, 0), (x1) null, 2, (Object) null);
                    d0 d0VarI = p.i(aVar.e(), false);
                    iHashCode4 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI3 = composerD.i();
                    Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierD2);
                    function0A4 = aVar2.a();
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
                    q3.b(composerA4, d0VarI, aVar2.e());
                    q3.b(composerA4, c0VarI3, aVar2.g());
                    function2B4 = aVar2.b();
                    if (composerA4.C() || !Intrinsics.areEqual(composerA4.O(), Integer.valueOf(iHashCode4))) {
                        composerA4.I(Integer.valueOf(iHashCode4));
                        composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                    }
                    q3.b(composerA4, modifierE3, aVar2.f());
                    v vVar = v.a;
                    Modifier modifierR = g3.r(modifier5, u3.h.h(f));
                    i2.d dVarC = b3.d.c(alertMessageBarDisplayModel.getIconRes().intValue(), composerD, 0);
                    i4 = 0;
                    z6 = true;
                    d1.c(dVarC, (String) null, modifierR, (e) null, (u2.h) null, 0.0f, (j0) null, composerD, 432, 120);
                    composer3 = composerD;
                    composer3.l();
                    j3.a(g3.w(modifier5, u3.h.h(f2)), composer3, 6);
                } else {
                    composer3 = composerD;
                    z6 = true;
                    i4 = 0;
                    composer3.v(-1381140478);
                }
                composer3.t();
                d0 d0VarA2 = b0.a(iVar.k(), aVar.k(), composer3, i4);
                iHashCode3 = Long.hashCode(k1.g.b(composer3, i4));
                c0 c0VarI4 = composer3.i();
                Modifier modifierE4 = androidx.compose.ui.c.e(composer3, modifier5);
                function0A3 = aVar2.a();
                if (composer3.E() == null) {
                    k1.g.d();
                }
                composer3.n();
                if (composer3.C()) {
                    composer3.V(function0A3);
                } else {
                    composer3.j();
                }
                composerA3 = q3.a(composer3);
                q3.b(composerA3, d0VarA2, aVar2.e());
                q3.b(composerA3, c0VarI4, aVar2.g());
                function2B3 = aVar2.b();
                if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                }
                q3.b(composerA3, modifierE4, aVar2.f());
                if (alertMessageBarDisplayModel.getTitle() != null) {
                    composer3.v(722225088);
                    Composer composer5 = composer3;
                    AlertMessageLabel(null, alertMessageBarDisplayModel.getTitle().toString(), alertMessageBarDisplayModel.getTitleFontSizeRes(), alertMessageBarDisplayModel.getTitleFontColorRes(), alertMessageBarDisplayModel.getTitleFontTypeRes(), alertMessageBarDisplayModel.getTitleContentDescriptionValue(), composer5, 0, 1);
                    composer4 = composer5;
                } else {
                    composer4 = composer3;
                    composer4.v(719076108);
                }
                composer4.t();
                description = alertMessageBarDisplayModel.getDescription();
                if (description != null || (StringsKt.isBlank(description) ^ z6) != z6 || alertMessageBarDisplayModel.getShowMoreText() == null || alertMessageBarDisplayModel.getShowLessText() == null) {
                    composer2 = composer4;
                    composer2.v(719076108);
                } else {
                    composer4.v(722736557);
                    if (alertMessageBarDisplayModel.isShowMoreTextButton()) {
                        composer4.v(722767092);
                        Object objO2 = composer4.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = l.a();
                            composer4.I(objO2);
                        }
                        i6 = 719076108;
                        i5 = 6;
                        modifier6 = modifier5;
                        composer2 = composer4;
                        AlertMessageLabel(z.f(modifier5, (m) objO2, (e1) null, false, (String) null, (j) null, function0, 28, (Object) null), (z5 ? alertMessageBarDisplayModel.getShowLessText() : alertMessageBarDisplayModel.getShowMoreText()).toString(), alertMessageBarDisplayModel.getShowTextFontSizeRes(), alertMessageBarDisplayModel.getShowTextFontColorRes(), alertMessageBarDisplayModel.getShowTextFontTypeRes(), z5 ? alertMessageBarDisplayModel.getShowLessContentDescriptionValue() : alertMessageBarDisplayModel.getShowMoreContentDescriptionValue(), composer2, 0, 0);
                    } else {
                        modifier6 = modifier5;
                        i5 = 6;
                        i6 = 719076108;
                        composer2 = composer4;
                        composer2.v(719076108);
                    }
                    composer2.t();
                    if (z5) {
                        composer2.v(723614477);
                        j3.a(g3.i(modifier6, u3.h.h(f)), composer2, i5);
                        AlertMessageLabel(null, alertMessageBarDisplayModel.getDescription().toString(), alertMessageBarDisplayModel.getDescriptionFontSizeRes(), alertMessageBarDisplayModel.getDescriptionFontColorRes(), alertMessageBarDisplayModel.getDescriptionFontTypeRes(), alertMessageBarDisplayModel.getDescriptionContentDescriptionValue(), composer2, 0, 1);
                    } else {
                        composer2.v(i6);
                    }
                    composer2.t();
                }
                composer2.t();
                composer2.l();
                composer2.l();
                composer2.l();
                if (d.P()) {
                    d.X();
                }
                z4 = z5;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                z4 = z2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                final Modifier modifier7 = modifier3;
                d3VarF.a(new Function2() { // from class: zl.f
                    public final Object invoke(Object obj, Object obj2) {
                        return AlertMessageBarKt.AlertMessageBar$lambda$5(modifier7, alertMessageBarDisplayModel, z4, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z2 = z;
        if ((i & 3072) == 0) {
            if (composerD.R(function0)) {
                i7 = Barcode.PDF417;
            } else {
                i7 = Barcode.UPC_E;
            }
            i3 |= i7;
        }
        if ((i3 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerD.g(z3, i3 & 1)) {
            if (i8 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (i9 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            if (d.P()) {
                d.Y(-656373786, i3, -1, "com.disney.hkdluilib.view.alert.AlertMessageBar (AlertMessageBar.kt:41)");
            }
            if (alertMessageBarDisplayModel.getBackgroundColorRes() != null) {
                composerD.v(954883004);
                composerD.v(584992108);
                Result.Companion companion3 = Result.Companion;
                objL = Result.constructor-impl(i0.l(a.a(alertMessageBarDisplayModel.getBackgroundColorRes().intValue(), composerD, 0)));
                composerD.t();
                if (Result.exceptionOrNull-impl(objL) != null) {
                    objL = i0.l(a.a(c.white, composerD, 0));
                }
                modifierD = h.d(modifier4, ((i0) objL).z(), (x1) null, 2, (Object) null);
                modifier3 = modifier4;
                Unit unit2 = Unit.INSTANCE;
                composerD.t();
            } else {
                modifier3 = modifier4;
                composerD.v(953116252);
                composerD.t();
                modifierD = modifier3;
            }
            f = 16;
            f2 = 12;
            Modifier modifierO2 = o2.o(g3.A(g3.h(modifierD, 0.0f, 1, (Object) null), (e.c) null, false, 3, (Object) null), u3.h.h(f), u3.h.h(f2));
            zR = composerD.R(alertMessageBarDisplayModel);
            objO = composerD.O();
            if (zR) {
                objO = new Function1() { // from class: zl.e
                    public final Object invoke(Object obj) {
                        return AlertMessageBarKt.AlertMessageBar$lambda$3$0(alertMessageBarDisplayModel, (f0) obj);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function1() { // from class: zl.e
                    public final Object invoke(Object obj) {
                        return AlertMessageBarKt.AlertMessageBar$lambda$3$0(alertMessageBarDisplayModel, (f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF2 = u.f(modifierO2, false, (Function1) objO, 1, (Object) null);
            i iVar2 = i.a;
            i.m mVarK2 = iVar2.k();
            aVar = e.a;
            d0 d0VarA3 = b0.a(mVarK2, aVar.k(), composerD, 0);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI5 = composerD.i();
            Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifierF2);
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
            androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
            modifier5 = Modifier.a;
            Modifier modifierA3 = g3.A(g3.h(modifier5, 0.0f, 1, (Object) null), (e.c) null, false, 3, (Object) null);
            d0 d0VarB2 = b3.b(iVar2.j(), aVar.l(), composerD, 0);
            iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI6 = composerD.i();
            Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierA3);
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
            q3.b(composerA2, d0VarB2, aVar2.e());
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
            f3 f3Var2 = f3.a;
            if (alertMessageBarDisplayModel.getIconRes() != null) {
                composerD.v(-1378691664);
                Modifier modifierA4 = c2.e.a(g3.t(modifier5, u3.h.h(32), u3.h.h(24)), n0.h.d(u3.h.h(f2)));
                iconBackgroundColorRes = alertMessageBarDisplayModel.getIconBackgroundColorRes();
                if (iconBackgroundColorRes != null) {
                    iIntValue = iconBackgroundColorRes.intValue();
                } else {
                    iIntValue = R.color.transparent;
                }
                Modifier modifierD3 = h.d(modifierA4, a.a(iIntValue, composerD, 0), (x1) null, 2, (Object) null);
                d0 d0VarI2 = p.i(aVar.e(), false);
                iHashCode4 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI7 = composerD.i();
                Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifierD3);
                function0A4 = aVar2.a();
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
                q3.b(composerA4, d0VarI2, aVar2.e());
                q3.b(composerA4, c0VarI7, aVar2.g());
                function2B4 = aVar2.b();
                if (composerA4.C()) {
                    composerA4.I(Integer.valueOf(iHashCode4));
                    composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                } else {
                    composerA4.I(Integer.valueOf(iHashCode4));
                    composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                }
                q3.b(composerA4, modifierE7, aVar2.f());
                v vVar2 = v.a;
                Modifier modifierR2 = g3.r(modifier5, u3.h.h(f));
                i2.d dVarC2 = b3.d.c(alertMessageBarDisplayModel.getIconRes().intValue(), composerD, 0);
                i4 = 0;
                z6 = true;
                d1.c(dVarC2, (String) null, modifierR2, (e) null, (u2.h) null, 0.0f, (j0) null, composerD, 432, 120);
                composer3 = composerD;
                composer3.l();
                j3.a(g3.w(modifier5, u3.h.h(f2)), composer3, 6);
            } else {
                composer3 = composerD;
                z6 = true;
                i4 = 0;
                composer3.v(-1381140478);
            }
            composer3.t();
            d0 d0VarA4 = b0.a(iVar2.k(), aVar.k(), composer3, i4);
            iHashCode3 = Long.hashCode(k1.g.b(composer3, i4));
            c0 c0VarI8 = composer3.i();
            Modifier modifierE8 = androidx.compose.ui.c.e(composer3, modifier5);
            function0A3 = aVar2.a();
            if (composer3.E() == null) {
                k1.g.d();
            }
            composer3.n();
            if (composer3.C()) {
                composer3.V(function0A3);
            } else {
                composer3.j();
            }
            composerA3 = q3.a(composer3);
            q3.b(composerA3, d0VarA4, aVar2.e());
            q3.b(composerA3, c0VarI8, aVar2.g());
            function2B3 = aVar2.b();
            if (composerA3.C()) {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            } else {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            }
            q3.b(composerA3, modifierE8, aVar2.f());
            if (alertMessageBarDisplayModel.getTitle() != null) {
                composer3.v(722225088);
                Composer composer6 = composer3;
                AlertMessageLabel(null, alertMessageBarDisplayModel.getTitle().toString(), alertMessageBarDisplayModel.getTitleFontSizeRes(), alertMessageBarDisplayModel.getTitleFontColorRes(), alertMessageBarDisplayModel.getTitleFontTypeRes(), alertMessageBarDisplayModel.getTitleContentDescriptionValue(), composer6, 0, 1);
                composer4 = composer6;
            } else {
                composer4 = composer3;
                composer4.v(719076108);
            }
            composer4.t();
            description = alertMessageBarDisplayModel.getDescription();
            if (description != null) {
                composer2 = composer4;
                composer2.v(719076108);
            } else {
                composer2 = composer4;
                composer2.v(719076108);
            }
            composer2.t();
            composer2.l();
            composer2.l();
            composer2.l();
            if (d.P()) {
                d.X();
            }
            z4 = z5;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            z4 = z2;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            final Modifier modifier8 = modifier3;
            d3VarF.a(new Function2() { // from class: zl.f
                public final Object invoke(Object obj, Object obj2) {
                    return AlertMessageBarKt.AlertMessageBar$lambda$5(modifier8, alertMessageBarDisplayModel, z4, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AlertMessageBar$lambda$3$0(AlertMessageBarDisplayModel alertMessageBarDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String containerContentDescriptionValue = alertMessageBarDisplayModel.getContainerContentDescriptionValue();
        if (containerContentDescriptionValue == null) {
            containerContentDescriptionValue = "";
        }
        d3.d0.d0(f0Var, containerContentDescriptionValue);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AlertMessageBar$lambda$5(Modifier modifier, AlertMessageBarDisplayModel alertMessageBarDisplayModel, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        AlertMessageBar(modifier, alertMessageBarDisplayModel, z, function0, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void AlertMessageLabel(Modifier modifier, final String str, final int i, final int i2, final int i3, final String str2, Composer composer, final int i4, final int i5) {
        Modifier modifier2;
        int i6;
        Composer composer2;
        final Modifier modifier3;
        Object objValueOf;
        Object objB;
        Intrinsics.checkNotNullParameter(str, "text");
        Composer composerD = composer.D(-332660037);
        int i7 = i5 & 1;
        if (i7 != 0) {
            i6 = i4 | 6;
            modifier2 = modifier;
        } else if ((i4 & 6) == 0) {
            modifier2 = modifier;
            i6 = (composerD.changed(modifier2) ? 4 : 2) | i4;
        } else {
            modifier2 = modifier;
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= composerD.z(i) ? 256 : Barcode.ITF;
        }
        if ((i4 & 3072) == 0) {
            i6 |= composerD.z(i2) ? Barcode.PDF417 : Barcode.UPC_E;
        }
        if ((i4 & 24576) == 0) {
            i6 |= composerD.z(i3) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i6 |= composerD.changed(str2) ? 131072 : 65536;
        }
        if (composerD.g((74899 & i6) != 74898, i6 & 1)) {
            Modifier modifier4 = i7 != 0 ? Modifier.a : modifier2;
            if (d.P()) {
                d.Y(-332660037, i6, -1, "com.disney.hkdluilib.view.alert.AlertMessageLabel (AlertMessageBar.kt:144)");
            }
            composerD.v(-1858706452);
            composerD.v(-1858709108);
            try {
                Result.Companion companion = Result.Companion;
                objValueOf = Result.constructor-impl(Float.valueOf(((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources().getDimension(i)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                objValueOf = Result.constructor-impl(ResultKt.createFailure(th));
            }
            composerD.t();
            if (Result.exceptionOrNull-impl(objValueOf) != null) {
                objValueOf = Float.valueOf(((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources().getDimension(j70.d.font_size_16));
            }
            float fFloatValue = ((Number) objValueOf).floatValue();
            composerD.t();
            float f = fFloatValue / ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources().getDisplayMetrics().density;
            try {
                objB = Result.constructor-impl(k3.m.b(new k[]{s.b(i3, (k3.d0) null, 0, 0, 14, (Object) null)}));
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                objB = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.exceptionOrNull-impl(objB) != null) {
                objB = k3.m.b(new k[]{s.b(f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)});
            }
            k3.l lVar = (k3.l) objB;
            Modifier modifierA = g3.A(g3.h(modifier4, 0.0f, 1, (Object) null), (e.c) null, false, 3, (Object) null);
            boolean z = (458752 & i6) == 131072;
            Object objO = composerD.O();
            if (z || objO == Composer.a.a()) {
                objO = new Function1() { // from class: zl.c
                    public final Object invoke(Object obj) {
                        return AlertMessageBarKt.AlertMessageLabel$lambda$4$0(str2, (f0) obj);
                    }
                };
                composerD.I(objO);
            }
            composer2 = composerD;
            Modifier modifier5 = modifier4;
            af.g(str, u.f(modifierA, false, (Function1) objO, 1, (Object) null), a.a(i2, composerD, (i6 >> 9) & 14), (i3) null, w.e(f), (y) null, (k3.d0) null, lVar, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer2, (i6 >> 3) & 14, 0, 261992);
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier5;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zl.d
                public final Object invoke(Object obj, Object obj2) {
                    return AlertMessageBarKt.AlertMessageLabel$lambda$5(modifier3, str, i, i2, i3, str2, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AlertMessageLabel$lambda$4$0(String str, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        if (str == null) {
            str = "";
        }
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AlertMessageLabel$lambda$5(Modifier modifier, String str, int i, int i2, int i3, String str2, int i4, int i5, Composer composer, int i6) {
        AlertMessageLabel(modifier, str, i, i2, i3, str2, composer, k2.a(i4 | 1), i5);
        return Unit.INSTANCE;
    }

    public static final void PreviewAlertMessageBar(Composer composer, final int i) {
        Composer composerD = composer.D(1732948124);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(1732948124, i, -1, "com.disney.hkdluilib.view.alert.PreviewAlertMessageBar (AlertMessageBar.kt:175)");
            }
            AlertMessageBarDisplayModel alertMessageBarDisplayModel = new AlertMessageBarDisplayModel(Integer.valueOf(com.disney.hkdluilib.R.drawable.flip_camera), Integer.valueOf(c.hyperion_violet_100), "Title", "Description", true, "Show More", "Show Less", Integer.valueOf(c.hyperion_violet_000), 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, 8388352, null);
            Modifier.a aVar = Modifier.a;
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function0() { // from class: zl.a
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO);
            }
            AlertMessageBar(aVar, alertMessageBarDisplayModel, false, (Function0) objO, composerD, 3078, 4);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zl.b
                public final Object invoke(Object obj, Object obj2) {
                    return AlertMessageBarKt.PreviewAlertMessageBar$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewAlertMessageBar$lambda$1(int i, Composer composer, int i2) {
        PreviewAlertMessageBar(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
