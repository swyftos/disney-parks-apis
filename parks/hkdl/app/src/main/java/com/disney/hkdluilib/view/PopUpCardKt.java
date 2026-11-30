package com.disney.hkdluilib.view;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f0;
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
import androidx.compose.ui.graphics.x1;
import b3.a;
import com.disney.hkdluilib.view.PopUpCardKt;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.android.gms.vision.barcode.Barcode;
import d3.j;
import d3.u;
import e0.l;
import e0.m;
import g1.c7;
import g1.g7;
import j70.c;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u2.d0;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aM\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", UXProxyConstants.FlowControl.CONTENT_KEY, "onClickClose", "onClickBackground", "Lcom/disney/hkdluilib/view/PopUpCardAccessibility;", "accessibility", "PopUpCard", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/disney/hkdluilib/view/PopUpCardAccessibility;Landroidx/compose/runtime/Composer;II)V", "hkdl-ui-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPopUpCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PopUpCard.kt\ncom/disney/hkdluilib/view/PopUpCardKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,81:1\n70#2:82\n67#2,9:83\n70#2:133\n67#2,9:134\n77#2:262\n77#2:266\n80#3,6:92\n87#3,3:107\n90#3,2:116\n80#3,6:143\n87#3,3:158\n90#3,2:167\n80#3,6:181\n87#3,3:196\n90#3,2:205\n80#3,6:217\n87#3,3:232\n90#3,2:241\n94#3:252\n94#3:257\n94#3:261\n94#3:265\n391#4,9:98\n400#4:118\n391#4,9:149\n400#4:169\n391#4,9:187\n400#4:207\n391#4,9:223\n400#4:243\n401#4,2:250\n401#4,2:255\n401#4,2:259\n401#4,2:263\n4360#5,6:110\n4360#5,6:161\n4360#5,6:199\n4360#5,6:235\n1282#6,6:119\n1282#6,6:125\n1282#6,6:244\n113#7:131\n113#7:132\n113#7:170\n113#7:254\n87#8:171\n84#8,9:172\n94#8:258\n99#9:208\n97#9,8:209\n106#9:253\n*S KotlinDebug\n*F\n+ 1 PopUpCard.kt\ncom/disney/hkdluilib/view/PopUpCardKt\n*L\n37#1:82\n37#1:83,9\n43#1:133\n43#1:134,9\n43#1:262\n37#1:266\n37#1:92,6\n37#1:107,3\n37#1:116,2\n43#1:143,6\n43#1:158,3\n43#1:167,2\n54#1:181,6\n54#1:196,3\n54#1:205,2\n58#1:217,6\n58#1:232,3\n58#1:241,2\n58#1:252\n54#1:257\n43#1:261\n37#1:265\n37#1:98,9\n37#1:118\n43#1:149,9\n43#1:169\n54#1:187,9\n54#1:207\n58#1:223,9\n58#1:243\n58#1:250,2\n54#1:255,2\n43#1:259,2\n37#1:263,2\n37#1:110,6\n43#1:161,6\n54#1:199,6\n58#1:235,6\n49#1:119,6\n47#1:125,6\n63#1:244,6\n51#1:131\n52#1:132\n55#1:170\n76#1:254\n54#1:171\n54#1:172,9\n54#1:258\n58#1:208\n58#1:209,8\n58#1:253\n*E\n"})
public final class PopUpCardKt {
    /* JADX WARN: Code duplicated, block: B:101:0x0303  */
    /* JADX WARN: Code duplicated, block: B:102:0x0307  */
    /* JADX WARN: Code duplicated, block: B:107:0x0334  */
    /* JADX WARN: Code duplicated, block: B:110:0x0354  */
    /* JADX WARN: Code duplicated, block: B:111:0x0356  */
    /* JADX WARN: Code duplicated, block: B:118:0x0367  */
    /* JADX WARN: Code duplicated, block: B:121:0x03be  */
    /* JADX WARN: Code duplicated, block: B:123:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:126:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:45:0x008e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0097  */
    /* JADX WARN: Code duplicated, block: B:50:0x009a  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x010e  */
    /* JADX WARN: Code duplicated, block: B:59:0x011a  */
    /* JADX WARN: Code duplicated, block: B:60:0x011e  */
    /* JADX WARN: Code duplicated, block: B:65:0x014b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0178  */
    /* JADX WARN: Code duplicated, block: B:71:0x018d  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:78:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:83:0x022a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0274  */
    /* JADX WARN: Code duplicated, block: B:89:0x0280  */
    /* JADX WARN: Code duplicated, block: B:90:0x0284  */
    /* JADX WARN: Code duplicated, block: B:95:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:98:0x02f7  */
    public static final void PopUpCard(final Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> function2, final Function0<Unit> function0, final Function0<Unit> function1, PopUpCardAccessibility popUpCardAccessibility, Composer composer, final int i, final int i2) {
        int i3;
        PopUpCardAccessibility popUpCardAccessibility2;
        boolean z;
        Composer composer2;
        final PopUpCardAccessibility popUpCardAccessibility3;
        d3 d3VarF;
        int i4;
        PopUpCardAccessibility popUpCardAccessibility4;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Object objO;
        Composer.a aVar;
        Object objO2;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        int iHashCode3;
        Function0 function0A3;
        Composer composerA3;
        Function2 function2B3;
        int iHashCode4;
        Function0 function0A4;
        Composer composerA4;
        Function2 function2B4;
        boolean z2;
        Object objO3;
        final PopUpCardAccessibility popUpCardAccessibility5;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(function2, UXProxyConstants.FlowControl.CONTENT_KEY);
        Intrinsics.checkNotNullParameter(function0, "onClickClose");
        Intrinsics.checkNotNullParameter(function1, "onClickBackground");
        Composer composerD = composer.D(-797919042);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function0) ? 256 : Barcode.ITF;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(function1) ? Barcode.PDF417 : Barcode.UPC_E;
        }
        int i5 = i2 & 16;
        if (i5 == 0) {
            if ((i & 24576) == 0) {
                popUpCardAccessibility2 = popUpCardAccessibility;
                i3 |= composerD.changed(popUpCardAccessibility2) ? 16384 : 8192;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i5 != 0) {
                    popUpCardAccessibility2 = null;
                }
                if (d.P()) {
                    d.Y(-797919042, i3, -1, "com.disney.hkdluilib.view.PopUpCard (PopUpCard.kt:35)");
                }
                i4 = i3;
                popUpCardAccessibility4 = popUpCardAccessibility2;
                Modifier modifierJ = z.j(h.d(g3.f(modifier, 0.0f, 1, (Object) null), i0.p(a.a(c.hyperion_blue_900, composerD, 0), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (x1) null, 2, (Object) null), false, (String) null, (j) null, (m) null, function1, 15, (Object) null);
                e.a aVar2 = e.a;
                d0 d0VarI = p.i(aVar2.o(), false);
                iHashCode = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierJ);
                w2.g.a aVar3 = w2.g.y0;
                function0A = aVar3.a();
                if (composerD.E() == null) {
                    g.d();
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
                q3.b(composerA, modifierE, aVar3.f());
                v vVar = v.a;
                Modifier.a aVar4 = Modifier.a;
                Modifier modifierK = vVar.k(aVar4, aVar2.e());
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = l.a();
                    composerD.I(objO);
                }
                m mVar = (m) objO;
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = new Function0() { // from class: yl.c
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerD.I(objO2);
                }
                composer2 = composerD;
                Modifier modifierC = h.c(o2.p(z.f(modifierK, mVar, (e1) null, false, (String) null, (j) null, (Function0) objO2, 28, (Object) null), u3.h.h(24), 0.0f, 2, (Object) null), i0.b.j(), n0.h.d(u3.h.h(40)));
                d0 d0VarI2 = p.i(aVar2.o(), false);
                iHashCode2 = Long.hashCode(g.b(composer2, 0));
                c0 c0VarI2 = composer2.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composer2, modifierC);
                function0A2 = aVar3.a();
                if (composer2.E() == null) {
                    g.d();
                }
                composer2.n();
                if (composer2.C()) {
                    composer2.V(function0A2);
                } else {
                    composer2.j();
                }
                composerA2 = q3.a(composer2);
                q3.b(composerA2, d0VarI2, aVar3.e());
                q3.b(composerA2, c0VarI2, aVar3.g());
                function2B2 = aVar3.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar3.f());
                Modifier modifierN = o2.n(aVar4, u3.h.h(16));
                e.b bVarG = aVar2.g();
                i iVar = i.a;
                d0 d0VarA = b0.a(iVar.k(), bVarG, composer2, 48);
                iHashCode3 = Long.hashCode(g.b(composer2, 0));
                c0 c0VarI3 = composer2.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composer2, modifierN);
                function0A3 = aVar3.a();
                if (composer2.E() == null) {
                    g.d();
                }
                composer2.n();
                if (composer2.C()) {
                    composer2.V(function0A3);
                } else {
                    composer2.j();
                }
                composerA3 = q3.a(composer2);
                q3.b(composerA3, d0VarA, aVar3.e());
                q3.b(composerA3, c0VarI3, aVar3.g());
                function2B3 = aVar3.b();
                if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                }
                q3.b(composerA3, modifierE3, aVar3.f());
                f0 f0Var = f0.a;
                Modifier modifierH = g3.h(aVar4, 0.0f, 1, (Object) null);
                d0 d0VarB = b3.b(iVar.f(), aVar2.l(), composer2, 6);
                iHashCode4 = Long.hashCode(g.b(composer2, 0));
                c0 c0VarI4 = composer2.i();
                Modifier modifierE4 = androidx.compose.ui.c.e(composer2, modifierH);
                function0A4 = aVar3.a();
                if (composer2.E() == null) {
                    g.d();
                }
                composer2.n();
                if (composer2.C()) {
                    composer2.V(function0A4);
                } else {
                    composer2.j();
                }
                composerA4 = q3.a(composer2);
                q3.b(composerA4, d0VarB, aVar3.e());
                q3.b(composerA4, c0VarI4, aVar3.g());
                function2B4 = aVar3.b();
                if (composerA4.C() || !Intrinsics.areEqual(composerA4.O(), Integer.valueOf(iHashCode4))) {
                    composerA4.I(Integer.valueOf(iHashCode4));
                    composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                }
                q3.b(composerA4, modifierE4, aVar3.f());
                f3 f3Var = f3.a;
                if ((i4 & 57344) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO3 = composer2.O();
                if (!z2 || objO3 == aVar.a()) {
                    popUpCardAccessibility5 = popUpCardAccessibility4;
                    objO3 = new Function1() { // from class: yl.d
                        public final Object invoke(Object obj) {
                            return PopUpCardKt.PopUpCard$lambda$0$2$0$0$0$0(popUpCardAccessibility5, (d3.f0) obj);
                        }
                    };
                    composer2.I(objO3);
                } else {
                    popUpCardAccessibility5 = popUpCardAccessibility4;
                }
                g7.c(function0, u.f(aVar4, false, (Function1) objO3, 1, (Object) null), false, (c7) null, (m) null, (x1) null, ComposableSingletons$PopUpCardKt.INSTANCE.getLambda$1052783930$hkdl_ui_lib_release(), composer2, ((i4 >> 6) & 14) | 1572864, 60);
                composer2.l();
                j3.a(g3.r(aVar4, u3.h.h(4)), composer2, 6);
                function2.invoke(composer2, Integer.valueOf((i4 >> 3) & 14));
                composer2.l();
                composer2.l();
                composer2.l();
                if (d.P()) {
                    d.X();
                }
                popUpCardAccessibility3 = popUpCardAccessibility5;
            } else {
                composer2 = composerD;
                composer2.r();
                popUpCardAccessibility3 = popUpCardAccessibility2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: yl.e
                    public final Object invoke(Object obj, Object obj2) {
                        return PopUpCardKt.PopUpCard$lambda$1(modifier, function2, function0, function1, popUpCardAccessibility3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        popUpCardAccessibility2 = popUpCardAccessibility;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i5 != 0) {
                popUpCardAccessibility2 = null;
            }
            if (d.P()) {
                d.Y(-797919042, i3, -1, "com.disney.hkdluilib.view.PopUpCard (PopUpCard.kt:35)");
            }
            i4 = i3;
            popUpCardAccessibility4 = popUpCardAccessibility2;
            Modifier modifierJ2 = z.j(h.d(g3.f(modifier, 0.0f, 1, (Object) null), i0.p(a.a(c.hyperion_blue_900, composerD, 0), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (x1) null, 2, (Object) null), false, (String) null, (j) null, (m) null, function1, 15, (Object) null);
            e.a aVar5 = e.a;
            d0 d0VarI3 = p.i(aVar5.o(), false);
            iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI5 = composerD.i();
            Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifierJ2);
            w2.g.a aVar6 = w2.g.y0;
            function0A = aVar6.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarI3, aVar6.e());
            q3.b(composerA, c0VarI5, aVar6.g());
            function2B = aVar6.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE5, aVar6.f());
            v vVar2 = v.a;
            Modifier.a aVar7 = Modifier.a;
            Modifier modifierK2 = vVar2.k(aVar7, aVar5.e());
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = l.a();
                composerD.I(objO);
            }
            m mVar2 = (m) objO;
            objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function0() { // from class: yl.c
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO2);
            }
            composer2 = composerD;
            Modifier modifierC2 = h.c(o2.p(z.f(modifierK2, mVar2, (e1) null, false, (String) null, (j) null, (Function0) objO2, 28, (Object) null), u3.h.h(24), 0.0f, 2, (Object) null), i0.b.j(), n0.h.d(u3.h.h(40)));
            d0 d0VarI4 = p.i(aVar5.o(), false);
            iHashCode2 = Long.hashCode(g.b(composer2, 0));
            c0 c0VarI6 = composer2.i();
            Modifier modifierE6 = androidx.compose.ui.c.e(composer2, modifierC2);
            function0A2 = aVar6.a();
            if (composer2.E() == null) {
                g.d();
            }
            composer2.n();
            if (composer2.C()) {
                composer2.V(function0A2);
            } else {
                composer2.j();
            }
            composerA2 = q3.a(composer2);
            q3.b(composerA2, d0VarI4, aVar6.e());
            q3.b(composerA2, c0VarI6, aVar6.g());
            function2B2 = aVar6.b();
            if (composerA2.C()) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            } else {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE6, aVar6.f());
            Modifier modifierN2 = o2.n(aVar7, u3.h.h(16));
            e.b bVarG2 = aVar5.g();
            i iVar2 = i.a;
            d0 d0VarA2 = b0.a(iVar2.k(), bVarG2, composer2, 48);
            iHashCode3 = Long.hashCode(g.b(composer2, 0));
            c0 c0VarI7 = composer2.i();
            Modifier modifierE7 = androidx.compose.ui.c.e(composer2, modifierN2);
            function0A3 = aVar6.a();
            if (composer2.E() == null) {
                g.d();
            }
            composer2.n();
            if (composer2.C()) {
                composer2.V(function0A3);
            } else {
                composer2.j();
            }
            composerA3 = q3.a(composer2);
            q3.b(composerA3, d0VarA2, aVar6.e());
            q3.b(composerA3, c0VarI7, aVar6.g());
            function2B3 = aVar6.b();
            if (composerA3.C()) {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            } else {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            }
            q3.b(composerA3, modifierE7, aVar6.f());
            f0 f0Var2 = f0.a;
            Modifier modifierH2 = g3.h(aVar7, 0.0f, 1, (Object) null);
            d0 d0VarB2 = b3.b(iVar2.f(), aVar5.l(), composer2, 6);
            iHashCode4 = Long.hashCode(g.b(composer2, 0));
            c0 c0VarI8 = composer2.i();
            Modifier modifierE8 = androidx.compose.ui.c.e(composer2, modifierH2);
            function0A4 = aVar6.a();
            if (composer2.E() == null) {
                g.d();
            }
            composer2.n();
            if (composer2.C()) {
                composer2.V(function0A4);
            } else {
                composer2.j();
            }
            composerA4 = q3.a(composer2);
            q3.b(composerA4, d0VarB2, aVar6.e());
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
            f3 f3Var2 = f3.a;
            if ((i4 & 57344) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO3 = composer2.O();
            if (z2) {
                popUpCardAccessibility5 = popUpCardAccessibility4;
                objO3 = new Function1() { // from class: yl.d
                    public final Object invoke(Object obj) {
                        return PopUpCardKt.PopUpCard$lambda$0$2$0$0$0$0(popUpCardAccessibility5, (d3.f0) obj);
                    }
                };
                composer2.I(objO3);
            } else {
                popUpCardAccessibility5 = popUpCardAccessibility4;
                objO3 = new Function1() { // from class: yl.d
                    public final Object invoke(Object obj) {
                        return PopUpCardKt.PopUpCard$lambda$0$2$0$0$0$0(popUpCardAccessibility5, (d3.f0) obj);
                    }
                };
                composer2.I(objO3);
            }
            g7.c(function0, u.f(aVar7, false, (Function1) objO3, 1, (Object) null), false, (c7) null, (m) null, (x1) null, ComposableSingletons$PopUpCardKt.INSTANCE.getLambda$1052783930$hkdl_ui_lib_release(), composer2, ((i4 >> 6) & 14) | 1572864, 60);
            composer2.l();
            j3.a(g3.r(aVar7, u3.h.h(4)), composer2, 6);
            function2.invoke(composer2, Integer.valueOf((i4 >> 3) & 14));
            composer2.l();
            composer2.l();
            composer2.l();
            if (d.P()) {
                d.X();
            }
            popUpCardAccessibility3 = popUpCardAccessibility5;
        } else {
            composer2 = composerD;
            composer2.r();
            popUpCardAccessibility3 = popUpCardAccessibility2;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: yl.e
                public final Object invoke(Object obj, Object obj2) {
                    return PopUpCardKt.PopUpCard$lambda$1(modifier, function2, function0, function1, popUpCardAccessibility3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PopUpCard$lambda$0$2$0$0$0$0(PopUpCardAccessibility popUpCardAccessibility, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String closeBtnContentDescription = popUpCardAccessibility != null ? popUpCardAccessibility.getCloseBtnContentDescription() : null;
        if (closeBtnContentDescription == null) {
            closeBtnContentDescription = "";
        }
        d3.d0.d0(f0Var, closeBtnContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PopUpCard$lambda$1(Modifier modifier, Function2 function2, Function0 function0, Function0 function1, PopUpCardAccessibility popUpCardAccessibility, int i, int i2, Composer composer, int i3) {
        PopUpCard(modifier, function2, function0, function1, popUpCardAccessibility, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
