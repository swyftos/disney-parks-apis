package com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer;

import androidx.compose.foundation.d1;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.m;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.x1;
import b3.a;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.ApplyOfferSectionComposeKt;
import com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.ApplyOfferType;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import d3.f0;
import d3.j;
import d3.u;
import e0.l;
import g1.a9;
import g1.af;
import g1.j9;
import g1.k7;
import g1.mc;
import g3.z2;
import java.util.ArrayList;
import java.util.List;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.l3;
import k1.o1;
import k1.q3;
import k3.k;
import k3.s;
import k3.y;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;
import s1.v;
import u3.w;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a7\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"ApplyOfferSectionCompose", C4Constants.LogDomain.DEFAULT, "onClickEditLabel", "Lkotlin/Function0;", "onClickOfferType", "Lkotlin/Function1;", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferType;", "applyOfferSectionDisplayModel", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferSectionDisplayModel;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferSectionDisplayModel;Landroidx/compose/runtime/Composer;I)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nApplyOfferSectionCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApplyOfferSectionCompose.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferSectionComposeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,244:1\n1282#2,6:245\n1282#2,6:255\n1282#2,6:298\n1282#2,6:304\n1282#2,6:347\n1282#2,6:353\n1282#2,6:359\n1282#2,6:365\n1282#2,6:458\n1282#2,6:464\n1282#2,6:483\n1282#2,6:494\n1282#2,6:500\n113#3:251\n113#3:252\n113#3:253\n113#3:254\n113#3:379\n113#3:418\n113#3:419\n113#3:478\n113#3:479\n113#3:480\n113#3:481\n113#3:482\n87#4:261\n84#4,9:262\n87#4:420\n83#4,10:421\n94#4:473\n94#4:493\n80#5,6:271\n87#5,3:286\n90#5,2:295\n80#5,6:320\n87#5,3:335\n90#5,2:344\n94#5:373\n80#5,6:391\n87#5,3:406\n90#5,2:415\n80#5,6:431\n87#5,3:446\n90#5,2:455\n94#5:472\n94#5:476\n94#5:492\n391#6,9:277\n400#6:297\n391#6,9:326\n400#6:346\n401#6,2:371\n391#6,9:397\n400#6:417\n391#6,9:437\n400#6:457\n401#6,2:470\n401#6,2:474\n401#6,2:490\n4360#7,6:289\n4360#7,6:338\n4360#7,6:409\n4360#7,6:449\n99#8:310\n96#8,9:311\n106#8:374\n99#8:380\n95#8,10:381\n106#8:477\n1573#9:375\n1604#9,3:376\n1607#9:489\n*S KotlinDebug\n*F\n+ 1 ApplyOfferSectionCompose.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferSectionComposeKt\n*L\n47#1:245,6\n67#1:255,6\n80#1:298,6\n78#1:304,6\n89#1:347,6\n105#1:353,6\n103#1:359,6\n106#1:365,6\n144#1:458,6\n158#1:464,6\n209#1:483,6\n229#1:494,6\n236#1:500,6\n53#1:251\n58#1:252\n60#1:253\n66#1:254\n128#1:379\n134#1:418\n141#1:419\n178#1:478\n183#1:479\n194#1:480\n199#1:481\n205#1:482\n48#1:261\n48#1:262,9\n142#1:420\n142#1:421,10\n142#1:473\n48#1:493\n48#1:271,6\n48#1:286,3\n48#1:295,2\n71#1:320,6\n71#1:335,3\n71#1:344,2\n71#1:373\n131#1:391,6\n131#1:406,3\n131#1:415,2\n142#1:431,6\n142#1:446,3\n142#1:455,2\n142#1:472\n131#1:476\n48#1:492\n48#1:277,9\n48#1:297\n71#1:326,9\n71#1:346\n71#1:371,2\n131#1:397,9\n131#1:417\n142#1:437,9\n142#1:457\n142#1:470,2\n131#1:474,2\n48#1:490,2\n48#1:289,6\n71#1:338,6\n131#1:409,6\n142#1:449,6\n71#1:310\n71#1:311,9\n71#1:374\n131#1:380\n131#1:381,10\n131#1:477\n125#1:375\n125#1:376,3\n125#1:489\n*E\n"})
public final class ApplyOfferSectionComposeKt {
    public static final void ApplyOfferSectionCompose(final Function0<Unit> function0, final Function1<? super ApplyOfferType, Unit> function1, final ApplyOfferSectionDisplayModel applyOfferSectionDisplayModel, Composer composer, final int i) {
        Modifier modifierH;
        int i2;
        Modifier modifierF;
        function1 = function1;
        Intrinsics.checkNotNullParameter(function0, "onClickEditLabel");
        Intrinsics.checkNotNullParameter(function1, "onClickOfferType");
        Intrinsics.checkNotNullParameter(applyOfferSectionDisplayModel, "applyOfferSectionDisplayModel");
        Composer composerD = composer.D(210238821);
        int i3 = (i & 6) == 0 ? (composerD.R(function0) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= composerD.R(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(applyOfferSectionDisplayModel) ? 256 : 128;
        }
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            if (d.P()) {
                d.Y(210238821, i3, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.ApplyOfferSectionCompose (ApplyOfferSectionCompose.kt:45)");
            }
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            final o1 o1Var = (o1) objO;
            e.a aVar2 = e.a;
            e.b bVarK = aVar2.k();
            Modifier modifier = Modifier.a;
            float f = 8;
            Modifier modifierC = h.c(modifier, a.a(R.color.hyperion_blue_000, composerD, 0), n0.h.d(u3.h.h(f)));
            if (applyOfferSectionDisplayModel.isDisplayBorder()) {
                composerD.v(1162978049);
                modifierH = m.h(modifier, u3.h.h(1), a.a(R.color.hyperion_cool_gray_100, composerD, 0), n0.h.d(u3.h.h(f)));
                composerD.t();
            } else {
                composerD.v(1163227661);
                composerD.t();
                modifierH = modifier;
            }
            Modifier modifierThen = modifierC.then(modifierH);
            float f2 = 12;
            Modifier modifierO = o2.o(modifierThen, u3.h.h(f2), u3.h.h(f2));
            Object objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: mk.m
                    public final Object invoke(Object obj) {
                        return ApplyOfferSectionComposeKt.ApplyOfferSectionCompose$lambda$1$0((f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF2 = u.f(modifierO, false, (Function1) objO2, 1, (Object) null);
            i iVar = i.a;
            u2.d0 d0VarA = b0.a(iVar.k(), bVarK, composerD, 48);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierF2);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            e.c cVarI = aVar2.i();
            Modifier modifierH2 = g3.h(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            if (applyOfferSectionDisplayModel.getEditLabel() == null) {
                composerD.v(-1156347956);
                Object objO3 = composerD.O();
                if (objO3 == aVar.a()) {
                    objO3 = l.a();
                    composerD.I(objO3);
                }
                e0.m mVar = (e0.m) objO3;
                Object objO4 = composerD.O();
                if (objO4 == aVar.a()) {
                    objO4 = new Function0() { // from class: mk.o
                        public final Object invoke() {
                            return ApplyOfferSectionComposeKt.ApplyOfferSectionCompose$lambda$2$1$0(o1Var);
                        }
                    };
                    composerD.I(objO4);
                }
                Function0 function2 = (Function0) objO4;
                i2 = 48;
                modifierF = z.f(modifier, mVar, (e1) null, false, (String) null, (j) null, function2, 28, (Object) null);
                composerD.t();
            } else {
                i2 = 48;
                composerD.v(-1156045489);
                composerD.t();
                modifierF = modifier;
            }
            Modifier modifierThen2 = modifierH2.then(modifierF);
            u2.d0 d0VarB = b3.b(iVar.j(), cVarI, composerD, i2);
            int iHashCode2 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = c.e(composerD, modifierThen2);
            Function0 function0A2 = aVar3.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarB, aVar3.e());
            q3.b(composerA2, c0VarI2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar3.f());
            f3 f3Var = f3.a;
            Object objO5 = composerD.O();
            if (objO5 == aVar.a()) {
                objO5 = new Function1() { // from class: mk.p
                    public final Object invoke(Object obj) {
                        return ApplyOfferSectionComposeKt.ApplyOfferSectionCompose$lambda$2$2$0$0((f0) obj);
                    }
                };
                composerD.I(objO5);
            }
            Modifier modifierF3 = u.f(modifier, false, (Function1) objO5, 1, (Object) null);
            String title = applyOfferSectionDisplayModel.getTitle();
            long jA = a.a(applyOfferSectionDisplayModel.getTitleTextColorRes(), composerD, 0);
            long jM160getTitleFontSizeXSAIIZE = applyOfferSectionDisplayModel.m160getTitleFontSizeXSAIIZE();
            long jM161getTitleLineHeightXSAIIZE = applyOfferSectionDisplayModel.m161getTitleLineHeightXSAIIZE();
            k3.d0.a aVar4 = k3.d0.b;
            int i4 = i3;
            int i5 = 0;
            af.g(title, modifierF3, jA, (i3) null, jM160getTitleFontSizeXSAIIZE, (y) null, aVar4.b(), k3.m.b(new k[]{s.b(R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, jM161getTitleLineHeightXSAIIZE, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1572864, 0, 259880);
            j3.a(e3.c(f3Var, modifier, 1.0f, false, 2, (Object) null), composerD, 0);
            if (applyOfferSectionDisplayModel.getEditLabel() != null) {
                composerD.v(-385479850);
                Object objO6 = composerD.O();
                if (objO6 == aVar.a()) {
                    objO6 = l.a();
                    composerD.I(objO6);
                }
                e0.m mVar2 = (e0.m) objO6;
                boolean z = (i4 & 14) == 4;
                Object objO7 = composerD.O();
                if (z || objO7 == aVar.a()) {
                    objO7 = new Function0() { // from class: mk.q
                        public final Object invoke() {
                            return ApplyOfferSectionComposeKt.ApplyOfferSectionCompose$lambda$2$2$2$0(function0);
                        }
                    };
                    composerD.I(objO7);
                }
                Modifier modifierF4 = z.f(modifier, mVar2, (e1) null, false, (String) null, (j) null, (Function0) objO7, 28, (Object) null);
                Object objO8 = composerD.O();
                if (objO8 == aVar.a()) {
                    objO8 = new Function1() { // from class: mk.r
                        public final Object invoke(Object obj) {
                            return ApplyOfferSectionComposeKt.ApplyOfferSectionCompose$lambda$2$2$3$0((f0) obj);
                        }
                    };
                    composerD.I(objO8);
                }
                af.g(applyOfferSectionDisplayModel.getEditLabel(), u.f(modifierF4, false, (Function1) objO8, 1, (Object) null), a.a(j70.c.hyperion_blue_700, composerD, 0), (i3) null, w.f(14), (y) null, aVar4.b(), k3.m.b(new k[]{s.b(R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 0, 261928);
                composerD = composerD;
                composerD.t();
            } else {
                composerD.v(-384700665);
                k7.d(b3.d.c(R.drawable.next, composerD, 0), AutomationID.CHECKOUT_BTN_OFFERS_APPLY.getValue(), (Modifier) null, a.a(R.color.hyperion_blue_700, composerD, 0), composerD, 48, 4);
                composerD = composerD;
                composerD.t();
            }
            composerD.l();
            List<ApplyOfferItemDisplayModel> applyOfferItemDisplayModelList = applyOfferSectionDisplayModel.getApplyOfferItemDisplayModelList();
            if (applyOfferItemDisplayModelList == null) {
                composerD.v(-1153912256);
            } else {
                composerD.v(-1153912255);
                composerD.v(1071157190);
                List<ApplyOfferItemDisplayModel> list = applyOfferItemDisplayModelList;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                int i6 = 0;
                for (Object obj : list) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    ApplyOfferItemDisplayModel applyOfferItemDisplayModel = (ApplyOfferItemDisplayModel) obj;
                    Modifier.a aVar5 = Modifier.a;
                    j3.a(g3.h(g3.r(aVar5, u3.h.h(f)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), composerD, 6);
                    i iVar2 = i.a;
                    i.e eVarJ = iVar2.j();
                    e.a aVar6 = e.a;
                    u2.d0 d0VarB2 = b3.b(eVarJ, aVar6.l(), composerD, i5);
                    int iHashCode3 = Long.hashCode(g.b(composerD, i5));
                    c0 c0VarI3 = composerD.i();
                    Modifier modifierE3 = c.e(composerD, aVar5);
                    w2.g.a aVar7 = w2.g.y0;
                    Function0 function0A3 = aVar7.a();
                    if (composerD.E() == null) {
                        g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A3);
                    } else {
                        composerD.j();
                    }
                    Composer composerA3 = q3.a(composerD);
                    q3.b(composerA3, d0VarB2, aVar7.e());
                    q3.b(composerA3, c0VarI3, aVar7.g());
                    Function2 function2B3 = aVar7.b();
                    if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                        composerA3.I(Integer.valueOf(iHashCode3));
                        composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                    }
                    q3.b(composerA3, modifierE3, aVar7.f());
                    float f3 = 20;
                    final int i8 = i6;
                    ArrayList arrayList2 = arrayList;
                    d1.c(b3.d.c(R.drawable.ic_offer, composerD, i5), ViewXKt.applyValue(AutomationID.CHECKOUT_OFFERS_ICON_NO_OF_ITEMS, MapsKt.mapOf(TuplesKt.to("{# of items}", String.valueOf(i6)))), f3.a.b(g3.t(aVar5, u3.h.h(f3), u3.h.h(f3)), aVar6.i()), (e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (j0) null, composerD, 0, 120);
                    j3.a(g3.r(aVar5, u3.h.h(f)), composerD, 6);
                    u2.d0 d0VarA2 = b0.a(iVar2.k(), aVar6.k(), composerD, 0);
                    int iHashCode4 = Long.hashCode(g.b(composerD, 0));
                    c0 c0VarI4 = composerD.i();
                    Modifier modifierE4 = c.e(composerD, aVar5);
                    Function0 function0A4 = aVar7.a();
                    if (composerD.E() == null) {
                        g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A4);
                    } else {
                        composerD.j();
                    }
                    Composer composerA4 = q3.a(composerD);
                    q3.b(composerA4, d0VarA2, aVar7.e());
                    q3.b(composerA4, c0VarI4, aVar7.g());
                    Function2 function2B4 = aVar7.b();
                    if (composerA4.C() || !Intrinsics.areEqual(composerA4.O(), Integer.valueOf(iHashCode4))) {
                        composerA4.I(Integer.valueOf(iHashCode4));
                        composerA4.e(Integer.valueOf(iHashCode4), function2B4);
                    }
                    q3.b(composerA4, modifierE4, aVar7.f());
                    androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
                    boolean z2 = composerD.z(i8);
                    Object objO9 = composerD.O();
                    if (z2 || objO9 == Composer.a.a()) {
                        objO9 = new Function1() { // from class: mk.s
                            public final Object invoke(Object obj2) {
                                return ApplyOfferSectionComposeKt.ApplyOfferSectionCompose$lambda$2$3$0$0$0$0$0(i8, (f0) obj2);
                            }
                        };
                        composerD.I(objO9);
                    }
                    Modifier modifierF5 = u.f(aVar5, false, (Function1) objO9, 1, (Object) null);
                    String title2 = applyOfferItemDisplayModel.getTitle();
                    long jA2 = a.a(j70.c.hyperion_slate_900, composerD, 0);
                    long jF = w.f(14);
                    long jF2 = w.f(18);
                    k3.d0.a aVar8 = k3.d0.b;
                    Composer composer2 = composerD;
                    af.g(title2, modifierF5, jA2, (i3) null, jF, (y) null, aVar8.f(), k3.m.b(new k[]{s.b(R.font.inspiretwdc_roman, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, jF2, 0, false, 0, 0, (Function1) null, (z2) null, composer2, 1597440, 48, 259880);
                    composerD = composer2;
                    if (applyOfferItemDisplayModel.getSubtitle() == null) {
                        composerD.v(-460417949);
                    } else {
                        composerD.v(-460417948);
                        boolean z3 = composerD.z(i8);
                        Object objO10 = composerD.O();
                        if (z3 || objO10 == Composer.a.a()) {
                            objO10 = new Function1() { // from class: mk.t
                                public final Object invoke(Object obj2) {
                                    return ApplyOfferSectionComposeKt.ApplyOfferSectionCompose$lambda$2$3$0$0$0$1$0$0(i8, (f0) obj2);
                                }
                            };
                            composerD.I(objO10);
                        }
                        af.g(applyOfferItemDisplayModel.getSubtitle(), u.f(aVar5, false, (Function1) objO10, 1, (Object) null), a.a(j70.c.hyperion_cool_gray_700, composerD, 0), (i3) null, w.f(14), (y) null, aVar8.f(), k3.m.b(new k[]{s.b(R.font.inspiretwdc_roman, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, w.f(18), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 259880);
                        composerD = composerD;
                        Unit unit = Unit.INSTANCE;
                    }
                    composerD.t();
                    composerD.l();
                    composerD.l();
                    if (i8 != applyOfferItemDisplayModelList.size() - 1) {
                        composerD.v(80507077);
                        j3.a(g3.h(g3.r(aVar5, u3.h.h(f)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), composerD, 6);
                        j3.a(h.d(g3.h(g3.i(aVar5, u3.h.h(1)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), a.a(R.color.hyperion_cool_gray_100, composerD, 0), (x1) null, 2, (Object) null), composerD, 0);
                    } else {
                        composerD.v(72359285);
                    }
                    composerD.t();
                    if (i8 == applyOfferItemDisplayModelList.size() - 1) {
                        composerD.v(-1521403004);
                        String remarkLabel = applyOfferSectionDisplayModel.getRemarkLabel();
                        if (remarkLabel == null) {
                            composerD.v(81147133);
                            composerD.t();
                        } else {
                            composerD.v(81147134);
                            j3.a(g3.h(g3.r(aVar5, u3.h.h(f)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), composerD, 6);
                            j3.a(h.d(g3.h(g3.i(aVar5, u3.h.h(1)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), a.a(R.color.hyperion_cool_gray_100, composerD, 0), (x1) null, 2, (Object) null), composerD, 0);
                            j3.a(g3.h(g3.r(aVar5, u3.h.h(f)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), composerD, 6);
                            boolean z4 = composerD.z(i8);
                            Object objO11 = composerD.O();
                            if (z4 || objO11 == Composer.a.a()) {
                                objO11 = new Function1() { // from class: mk.u
                                    public final Object invoke(Object obj2) {
                                        return ApplyOfferSectionComposeKt.ApplyOfferSectionCompose$lambda$2$3$0$1$0$0(i8, (f0) obj2);
                                    }
                                };
                                composerD.I(objO11);
                            }
                            Composer composer3 = composerD;
                            af.g(remarkLabel, u.f(aVar5, false, (Function1) objO11, 1, (Object) null), a.a(j70.c.hyperion_cool_gray_700, composerD, 0), (i3) null, w.f(12), (y) null, aVar8.f(), k3.m.b(new k[]{s.b(R.font.inspiretwdc_roman, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, w.f(18), 0, false, 0, 0, (Function1) null, (z2) null, composer3, 1597440, 48, 259880);
                            composerD = composer3;
                            Unit unit2 = Unit.INSTANCE;
                            composerD.t();
                        }
                    } else {
                        composerD.v(72359285);
                    }
                    composerD.t();
                    arrayList2.add(Unit.INSTANCE);
                    i5 = 0;
                    arrayList = arrayList2;
                    i6 = i7;
                }
                composerD.t();
                Unit unit3 = Unit.INSTANCE;
            }
            composerD.t();
            composerD.l();
            if (((Boolean) o1Var.getValue()).booleanValue()) {
                composerD.v(1170885560);
                Object objO12 = composerD.O();
                if (objO12 == Composer.a.a()) {
                    objO12 = new Function0() { // from class: mk.k
                        public final Object invoke() {
                            return ApplyOfferSectionComposeKt.ApplyOfferSectionCompose$lambda$3$0(o1Var);
                        }
                    };
                    composerD.I(objO12);
                }
                Composer composer4 = composerD;
                a9.s((Function0) objO12, (Modifier) null, (mc) null, BitmapDescriptorFactory.HUE_RED, false, (x1) null, i0.b.j(), 0L, BitmapDescriptorFactory.HUE_RED, a.a(applyOfferSectionDisplayModel.getOverlayColor(), composerD, 0), ComposableSingletons$ApplyOfferSectionComposeKt.INSTANCE.m163getLambda$2131254165$hkdl_commerce_lib_release(), (Function2) null, (j9) null, v.e(-1787169506, true, new Function3() { // from class: mk.l
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return ApplyOfferSectionComposeKt.ApplyOfferSectionCompose$lambda$4(applyOfferSectionDisplayModel, function1, o1Var, (e0) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerD, 54), composer4, 1572870, 3078, 6590);
                composerD = composer4;
            } else {
                composerD.v(1160567613);
            }
            composerD.t();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: mk.n
                public final Object invoke(Object obj2, Object obj3) {
                    return ApplyOfferSectionComposeKt.ApplyOfferSectionCompose$lambda$5(function0, function1, applyOfferSectionDisplayModel, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApplyOfferSectionCompose$lambda$1$0(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, AutomationID.CHECKOUT_CONTAINER_OFFERS.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApplyOfferSectionCompose$lambda$2$1$0(o1 o1Var) {
        o1Var.setValue(Boolean.valueOf(!((Boolean) o1Var.getValue()).booleanValue()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApplyOfferSectionCompose$lambda$2$2$0$0(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, AutomationID.CHECKOUT_TEXT_OFFERS_TITLE.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApplyOfferSectionCompose$lambda$2$2$2$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApplyOfferSectionCompose$lambda$2$2$3$0(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, AutomationID.CHECKOUT_BTN_OFFERS_EDIT.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApplyOfferSectionCompose$lambda$2$3$0$0$0$0$0(int i, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, ViewXKt.applyValue(AutomationID.CHECKOUT_OFFERS_TEXT_NO_OF_ITEMS_OFFER_NAME, MapsKt.mapOf(TuplesKt.to("{# of items}", String.valueOf(i)))));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApplyOfferSectionCompose$lambda$2$3$0$0$0$1$0$0(int i, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, ViewXKt.applyValue(AutomationID.CHECKOUT_OFFERS_TEXT_NO_OF_ITEMS_VID, MapsKt.mapOf(TuplesKt.to("{# of items}", String.valueOf(i)))));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApplyOfferSectionCompose$lambda$2$3$0$1$0$0(int i, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, ViewXKt.applyValue(AutomationID.CHECKOUT_OFFERS_TEXT_NO_OF_ITEMS_DESCRIPTION, MapsKt.mapOf(TuplesKt.to("{# of items}", String.valueOf(i)))));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApplyOfferSectionCompose$lambda$3$0(o1 o1Var) {
        o1Var.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApplyOfferSectionCompose$lambda$4(ApplyOfferSectionDisplayModel applyOfferSectionDisplayModel, final Function1 function1, final o1 o1Var, e0 e0Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e0Var, "$this$ModalBottomSheet");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (d.P()) {
                d.Y(-1787169506, i, -1, "com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer.ApplyOfferSectionCompose.<anonymous> (ApplyOfferSectionCompose.kt:233)");
            }
            ApplyOfferBottomSheetDisplayModel applyOfferBottomSheetDisplayModel = applyOfferSectionDisplayModel.getApplyOfferBottomSheetDisplayModel();
            boolean zChanged = composer.changed(function1);
            Object objO = composer.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function1() { // from class: mk.j
                    public final Object invoke(Object obj) {
                        return ApplyOfferSectionComposeKt.ApplyOfferSectionCompose$lambda$4$0$0(o1Var, function1, (ApplyOfferType) obj);
                    }
                };
                composer.I(objO);
            }
            ApplyOfferBottomSheetKt.ApplyOfferBottomSheetContent(applyOfferBottomSheetDisplayModel, (Function1) objO, composer, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApplyOfferSectionCompose$lambda$4$0$0(o1 o1Var, Function1 function1, ApplyOfferType applyOfferType) {
        Intrinsics.checkNotNullParameter(applyOfferType, "selectedType");
        o1Var.setValue(Boolean.FALSE);
        function1.invoke(applyOfferType);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApplyOfferSectionCompose$lambda$5(Function0 function0, Function1 function1, ApplyOfferSectionDisplayModel applyOfferSectionDisplayModel, int i, Composer composer, int i2) {
        ApplyOfferSectionCompose(function0, function1, applyOfferSectionDisplayModel, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
