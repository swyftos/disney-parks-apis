package sy;

import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import b1.y5;
import g3.z2;
import k1.c0;
import k1.d3;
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

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aG\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00030\u00022\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lsy/z;", "model", "Lkotlin/Function1;", "", "onPrimaryButton", "", "onSecondaryButton", "g", "(Lsy/z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderRecommendArrivalWindowNewOffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderRecommendArrivalWindowNewOffer.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,113:1\n1282#2,6:114\n1282#2,6:120\n1282#2,6:160\n1282#2,6:208\n1282#2,6:216\n87#3,6:126\n87#3:166\n84#3,9:167\n94#3:225\n94#3:229\n80#4,6:132\n87#4,3:147\n90#4,2:156\n80#4,6:176\n87#4,3:191\n90#4,2:200\n94#4:224\n94#4:228\n391#5,9:138\n400#5:158\n391#5,9:182\n400#5:202\n401#5,2:222\n401#5,2:226\n4360#6,6:150\n4360#6,6:194\n113#7:159\n113#7:203\n113#7:204\n113#7:205\n113#7:206\n113#7:207\n113#7:214\n113#7:215\n*S KotlinDebug\n*F\n+ 1 MobileOrderRecommendArrivalWindowNewOffer.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferKt\n*L\n48#1:114,6\n49#1:120,6\n61#1:160,6\n78#1:208,6\n84#1:216,6\n51#1:126,6\n59#1:166\n59#1:167,9\n59#1:225\n51#1:229\n51#1:132,6\n51#1:147,3\n51#1:156,2\n59#1:176,6\n59#1:191,3\n59#1:200,2\n59#1:224\n51#1:228\n51#1:138,9\n51#1:158\n59#1:182,9\n59#1:202\n59#1:222,2\n51#1:226,2\n51#1:150,6\n59#1:194,6\n58#1:159\n65#1:203\n66#1:204\n67#1:205\n71#1:206\n77#1:207\n80#1:214\n83#1:215\n*E\n"})
public final class y {
    /* JADX WARN: Code duplicated, block: B:100:0x0403  */
    /* JADX WARN: Code duplicated, block: B:102:0x0409  */
    /* JADX WARN: Code duplicated, block: B:105:0x0416  */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0087  */
    /* JADX WARN: Code duplicated, block: B:45:0x008a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0096  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:59:0x0101  */
    /* JADX WARN: Code duplicated, block: B:62:0x0120  */
    /* JADX WARN: Code duplicated, block: B:64:0x012e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0178  */
    /* JADX WARN: Code duplicated, block: B:70:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:82:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:83:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:86:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:88:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:92:0x0349  */
    /* JADX WARN: Code duplicated, block: B:95:0x0351  */
    /* JADX WARN: Code duplicated, block: B:97:0x0357  */
    public static final void g(final MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function1, Function1<? super String, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function3;
        int i4;
        Function1<? super String, Unit> function4;
        int i5;
        boolean z;
        Composer composer2;
        final Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function5;
        final Function1<? super String, Unit> function6;
        d3 d3VarF;
        Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function7;
        Function1<? super String, Unit> function8;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Object objO;
        Composer.a aVar;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        int i6;
        boolean z2;
        Object objO2;
        boolean z3;
        Object objO3;
        Object objO4;
        Object objO5;
        Intrinsics.checkNotNullParameter(mobileOrderRecommendArrivalWindowNewOfferModel, "model");
        Composer composerD = composer.D(-1245920989);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(mobileOrderRecommendArrivalWindowNewOfferModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                function3 = function1;
                i3 |= composerD.R(function3) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function4 = function2;
                    if (composerD.R(function4)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i3 & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    if (i7 != 0) {
                        objO5 = composerD.O();
                        if (objO5 == Composer.a.a()) {
                            objO5 = new Function1() { // from class: sy.s
                                public final Object invoke(Object obj) {
                                    return y.h((MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                                }
                            };
                            composerD.I(objO5);
                        }
                        function7 = (Function1) objO5;
                    } else {
                        function7 = function3;
                    }
                    if (i4 != 0) {
                        objO4 = composerD.O();
                        if (objO4 == Composer.a.a()) {
                            objO4 = new Function1() { // from class: sy.t
                                public final Object invoke(Object obj) {
                                    return y.i((String) obj);
                                }
                            };
                            composerD.I(objO4);
                        }
                        function8 = (Function1) objO4;
                    } else {
                        function8 = function4;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1245920989, i3, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowNewOffer (MobileOrderRecommendArrivalWindowNewOffer.kt:49)");
                    }
                    Modifier.a aVar2 = Modifier.a;
                    Modifier modifierD = androidx.compose.foundation.h.d(aVar2, i0.b.j(), (x1) null, 2, (Object) null);
                    androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
                    androidx.compose.foundation.layout.i.f fVarE = iVar.e();
                    y1.e.a aVar3 = y1.e.a;
                    d0 d0VarA = b0.a(fVarE, aVar3.g(), composerD, 54);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI = composerD.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierD);
                    w2.g.a aVar4 = w2.g.y0;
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
                    q3.b(composerA, d0VarA, aVar4.e());
                    q3.b(composerA, c0VarI, aVar4.g());
                    function2B = aVar4.b();
                    if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE, aVar4.f());
                    f0 f0Var = f0.a;
                    j3.a(e0.c(f0Var, aVar2, 0.5f, false, 2, (Object) null), composerD, 0);
                    j3.a(g3.i(aVar2, u3.h.h(30)), composerD, 6);
                    y1.e.b bVarG = aVar3.g();
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = new Function1() { // from class: sy.u
                            public final Object invoke(Object obj) {
                                return y.j((d3.f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    Modifier modifierE2 = d3.u.e(aVar2, false, (Function1) objO);
                    d0 d0VarA2 = b0.a(iVar.k(), bVarG, composerD, 48);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI2 = composerD.i();
                    Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierE2);
                    function0A2 = aVar4.a();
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
                    q3.b(composerA2, d0VarA2, aVar4.e());
                    q3.b(composerA2, c0VarI2, aVar4.g());
                    function2B2 = aVar4.b();
                    if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE3, aVar4.f());
                    float f = 16;
                    d1.c(b3.d.c(rx.d.mobile_order_next_arrival_window_illustration, composerD, 0), (String) null, g3.i(g3.w(o2.n(aVar2, u3.h.h(f)), u3.h.h(212)), u3.h.h(143)), (y1.e) null, (u2.h) null, 0.0f, (j0) null, composerD, 432, 120);
                    j3.a(g3.k(aVar2, u3.h.h(f), 0.0f, 2, (Object) null), composerD, 6);
                    String title = mobileOrderRecommendArrivalWindowNewOfferModel.getTitle();
                    z2 z2VarC = z2.c(cv.b.d(), cv.a.t(), u3.w.f(18), (k3.d0) null, (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777212, (Object) null);
                    r3.j.a aVar5 = r3.j.b;
                    int iA = aVar5.a();
                    Modifier modifierR = o2.r(aVar2, u3.h.h(f), 0.0f, u3.h.h(f), 0.0f, 10, (Object) null);
                    i6 = i3 & 14;
                    if (i6 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO2 = composerD.O();
                    if (z2 || objO2 == aVar.a()) {
                        objO2 = new Function1() { // from class: sy.v
                            public final Object invoke(Object obj) {
                                return y.k(mobileOrderRecommendArrivalWindowNewOfferModel, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    y5.l(title, d3.u.c(modifierR, (Function1) objO2), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(iA), 0L, 0, false, 0, 0, (Function1) null, z2VarC, composerD, 0, 0, 65020);
                    j3.a(g3.k(aVar2, u3.h.h(f), 0.0f, 2, (Object) null), composerD, 6);
                    Modifier modifierR2 = o2.r(aVar2, u3.h.h(f), 0.0f, u3.h.h(f), 0.0f, 10, (Object) null);
                    z3 = i6 == 4;
                    objO3 = composerD.O();
                    if (z3 || objO3 == aVar.a()) {
                        objO3 = new Function1() { // from class: sy.w
                            public final Object invoke(Object obj) {
                                return y.l(mobileOrderRecommendArrivalWindowNewOfferModel, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    y5.l(mobileOrderRecommendArrivalWindowNewOfferModel.getSubTitle(), d3.u.c(modifierR2, (Function1) objO3), cv.a.t(), 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(aVar5.a()), 0L, 0, false, 0, 0, (Function1) null, z2.c(cv.b.i(), 0L, u3.w.f(16), (k3.d0) null, (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777213, (Object) null), composerD, 0, 0, 65016);
                    j3.a(e0.c(f0Var, aVar2, 1.0f, false, 2, (Object) null), composerD, 0);
                    int i8 = i3 & 1022;
                    Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function9 = function7;
                    Function1<? super String, Unit> function10 = function8;
                    r.j(mobileOrderRecommendArrivalWindowNewOfferModel, function9, function10, composerD, i8, 0);
                    composer2 = composerD;
                    composer2.l();
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function6 = function10;
                    function5 = function9;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function5 = function3;
                    function6 = function4;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: sy.x
                        public final Object invoke(Object obj, Object obj2) {
                            return y.m(mobileOrderRecommendArrivalWindowNewOfferModel, function5, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            function4 = function2;
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i7 != 0) {
                    objO5 = composerD.O();
                    if (objO5 == Composer.a.a()) {
                        objO5 = new Function1() { // from class: sy.s
                            public final Object invoke(Object obj) {
                                return y.h((MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    function7 = (Function1) objO5;
                } else {
                    function7 = function3;
                }
                if (i4 != 0) {
                    objO4 = composerD.O();
                    if (objO4 == Composer.a.a()) {
                        objO4 = new Function1() { // from class: sy.t
                            public final Object invoke(Object obj) {
                                return y.i((String) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    function8 = (Function1) objO4;
                } else {
                    function8 = function4;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1245920989, i3, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowNewOffer (MobileOrderRecommendArrivalWindowNewOffer.kt:49)");
                }
                Modifier.a aVar6 = Modifier.a;
                Modifier modifierD2 = androidx.compose.foundation.h.d(aVar6, i0.b.j(), (x1) null, 2, (Object) null);
                androidx.compose.foundation.layout.i iVar2 = androidx.compose.foundation.layout.i.a;
                androidx.compose.foundation.layout.i.f fVarE2 = iVar2.e();
                y1.e.a aVar7 = y1.e.a;
                d0 d0VarA3 = b0.a(fVarE2, aVar7.g(), composerD, 54);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI3 = composerD.i();
                Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierD2);
                w2.g.a aVar8 = w2.g.y0;
                function0A = aVar8.a();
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
                q3.b(composerA, d0VarA3, aVar8.e());
                q3.b(composerA, c0VarI3, aVar8.g());
                function2B = aVar8.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE4, aVar8.f());
                f0 f0Var2 = f0.a;
                j3.a(e0.c(f0Var2, aVar6, 0.5f, false, 2, (Object) null), composerD, 0);
                j3.a(g3.i(aVar6, u3.h.h(30)), composerD, 6);
                y1.e.b bVarG2 = aVar7.g();
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = new Function1() { // from class: sy.u
                        public final Object invoke(Object obj) {
                            return y.j((d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierE5 = d3.u.e(aVar6, false, (Function1) objO);
                d0 d0VarA4 = b0.a(iVar2.k(), bVarG2, composerD, 48);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI4 = composerD.i();
                Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierE5);
                function0A2 = aVar8.a();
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
                q3.b(composerA2, d0VarA4, aVar8.e());
                q3.b(composerA2, c0VarI4, aVar8.g());
                function2B2 = aVar8.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE6, aVar8.f());
                float f2 = 16;
                d1.c(b3.d.c(rx.d.mobile_order_next_arrival_window_illustration, composerD, 0), (String) null, g3.i(g3.w(o2.n(aVar6, u3.h.h(f2)), u3.h.h(212)), u3.h.h(143)), (y1.e) null, (u2.h) null, 0.0f, (j0) null, composerD, 432, 120);
                j3.a(g3.k(aVar6, u3.h.h(f2), 0.0f, 2, (Object) null), composerD, 6);
                String title2 = mobileOrderRecommendArrivalWindowNewOfferModel.getTitle();
                z2 z2VarC2 = z2.c(cv.b.d(), cv.a.t(), u3.w.f(18), (k3.d0) null, (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777212, (Object) null);
                r3.j.a aVar9 = r3.j.b;
                int iA2 = aVar9.a();
                Modifier modifierR3 = o2.r(aVar6, u3.h.h(f2), 0.0f, u3.h.h(f2), 0.0f, 10, (Object) null);
                i6 = i3 & 14;
                if (i6 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO2 = composerD.O();
                if (z2) {
                    objO2 = new Function1() { // from class: sy.v
                        public final Object invoke(Object obj) {
                            return y.k(mobileOrderRecommendArrivalWindowNewOfferModel, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: sy.v
                        public final Object invoke(Object obj) {
                            return y.k(mobileOrderRecommendArrivalWindowNewOfferModel, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                y5.l(title2, d3.u.c(modifierR3, (Function1) objO2), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(iA2), 0L, 0, false, 0, 0, (Function1) null, z2VarC2, composerD, 0, 0, 65020);
                j3.a(g3.k(aVar6, u3.h.h(f2), 0.0f, 2, (Object) null), composerD, 6);
                Modifier modifierR4 = o2.r(aVar6, u3.h.h(f2), 0.0f, u3.h.h(f2), 0.0f, 10, (Object) null);
                if (i6 == 4) {
                }
                objO3 = composerD.O();
                if (z3) {
                    objO3 = new Function1() { // from class: sy.w
                        public final Object invoke(Object obj) {
                            return y.l(mobileOrderRecommendArrivalWindowNewOfferModel, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: sy.w
                        public final Object invoke(Object obj) {
                            return y.l(mobileOrderRecommendArrivalWindowNewOfferModel, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                y5.l(mobileOrderRecommendArrivalWindowNewOfferModel.getSubTitle(), d3.u.c(modifierR4, (Function1) objO3), cv.a.t(), 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(aVar9.a()), 0L, 0, false, 0, 0, (Function1) null, z2.c(cv.b.i(), 0L, u3.w.f(16), (k3.d0) null, (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777213, (Object) null), composerD, 0, 0, 65016);
                j3.a(e0.c(f0Var2, aVar6, 1.0f, false, 2, (Object) null), composerD, 0);
                int i9 = i3 & 1022;
                Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function11 = function7;
                Function1<? super String, Unit> function12 = function8;
                r.j(mobileOrderRecommendArrivalWindowNewOfferModel, function11, function12, composerD, i9, 0);
                composer2 = composerD;
                composer2.l();
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function6 = function12;
                function5 = function11;
            } else {
                composer2 = composerD;
                composer2.r();
                function5 = function3;
                function6 = function4;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: sy.x
                    public final Object invoke(Object obj, Object obj2) {
                        return y.m(mobileOrderRecommendArrivalWindowNewOfferModel, function5, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function3 = function1;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                function4 = function2;
                if (composerD.R(function4)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i7 != 0) {
                    objO5 = composerD.O();
                    if (objO5 == Composer.a.a()) {
                        objO5 = new Function1() { // from class: sy.s
                            public final Object invoke(Object obj) {
                                return y.h((MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    function7 = (Function1) objO5;
                } else {
                    function7 = function3;
                }
                if (i4 != 0) {
                    objO4 = composerD.O();
                    if (objO4 == Composer.a.a()) {
                        objO4 = new Function1() { // from class: sy.t
                            public final Object invoke(Object obj) {
                                return y.i((String) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    function8 = (Function1) objO4;
                } else {
                    function8 = function4;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1245920989, i3, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowNewOffer (MobileOrderRecommendArrivalWindowNewOffer.kt:49)");
                }
                Modifier.a aVar10 = Modifier.a;
                Modifier modifierD3 = androidx.compose.foundation.h.d(aVar10, i0.b.j(), (x1) null, 2, (Object) null);
                androidx.compose.foundation.layout.i iVar3 = androidx.compose.foundation.layout.i.a;
                androidx.compose.foundation.layout.i.f fVarE3 = iVar3.e();
                y1.e.a aVar11 = y1.e.a;
                d0 d0VarA5 = b0.a(fVarE3, aVar11.g(), composerD, 54);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI5 = composerD.i();
                Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifierD3);
                w2.g.a aVar12 = w2.g.y0;
                function0A = aVar12.a();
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
                q3.b(composerA, d0VarA5, aVar12.e());
                q3.b(composerA, c0VarI5, aVar12.g());
                function2B = aVar12.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE7, aVar12.f());
                f0 f0Var3 = f0.a;
                j3.a(e0.c(f0Var3, aVar10, 0.5f, false, 2, (Object) null), composerD, 0);
                j3.a(g3.i(aVar10, u3.h.h(30)), composerD, 6);
                y1.e.b bVarG3 = aVar11.g();
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = new Function1() { // from class: sy.u
                        public final Object invoke(Object obj) {
                            return y.j((d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierE8 = d3.u.e(aVar10, false, (Function1) objO);
                d0 d0VarA6 = b0.a(iVar3.k(), bVarG3, composerD, 48);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI6 = composerD.i();
                Modifier modifierE9 = androidx.compose.ui.c.e(composerD, modifierE8);
                function0A2 = aVar12.a();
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
                q3.b(composerA2, d0VarA6, aVar12.e());
                q3.b(composerA2, c0VarI6, aVar12.g());
                function2B2 = aVar12.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE9, aVar12.f());
                float f3 = 16;
                d1.c(b3.d.c(rx.d.mobile_order_next_arrival_window_illustration, composerD, 0), (String) null, g3.i(g3.w(o2.n(aVar10, u3.h.h(f3)), u3.h.h(212)), u3.h.h(143)), (y1.e) null, (u2.h) null, 0.0f, (j0) null, composerD, 432, 120);
                j3.a(g3.k(aVar10, u3.h.h(f3), 0.0f, 2, (Object) null), composerD, 6);
                String title3 = mobileOrderRecommendArrivalWindowNewOfferModel.getTitle();
                z2 z2VarC3 = z2.c(cv.b.d(), cv.a.t(), u3.w.f(18), (k3.d0) null, (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777212, (Object) null);
                r3.j.a aVar13 = r3.j.b;
                int iA3 = aVar13.a();
                Modifier modifierR5 = o2.r(aVar10, u3.h.h(f3), 0.0f, u3.h.h(f3), 0.0f, 10, (Object) null);
                i6 = i3 & 14;
                if (i6 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO2 = composerD.O();
                if (z2) {
                    objO2 = new Function1() { // from class: sy.v
                        public final Object invoke(Object obj) {
                            return y.k(mobileOrderRecommendArrivalWindowNewOfferModel, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: sy.v
                        public final Object invoke(Object obj) {
                            return y.k(mobileOrderRecommendArrivalWindowNewOfferModel, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                y5.l(title3, d3.u.c(modifierR5, (Function1) objO2), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(iA3), 0L, 0, false, 0, 0, (Function1) null, z2VarC3, composerD, 0, 0, 65020);
                j3.a(g3.k(aVar10, u3.h.h(f3), 0.0f, 2, (Object) null), composerD, 6);
                Modifier modifierR6 = o2.r(aVar10, u3.h.h(f3), 0.0f, u3.h.h(f3), 0.0f, 10, (Object) null);
                if (i6 == 4) {
                }
                objO3 = composerD.O();
                if (z3) {
                    objO3 = new Function1() { // from class: sy.w
                        public final Object invoke(Object obj) {
                            return y.l(mobileOrderRecommendArrivalWindowNewOfferModel, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: sy.w
                        public final Object invoke(Object obj) {
                            return y.l(mobileOrderRecommendArrivalWindowNewOfferModel, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                y5.l(mobileOrderRecommendArrivalWindowNewOfferModel.getSubTitle(), d3.u.c(modifierR6, (Function1) objO3), cv.a.t(), 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(aVar13.a()), 0L, 0, false, 0, 0, (Function1) null, z2.c(cv.b.i(), 0L, u3.w.f(16), (k3.d0) null, (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777213, (Object) null), composerD, 0, 0, 65016);
                j3.a(e0.c(f0Var3, aVar10, 1.0f, false, 2, (Object) null), composerD, 0);
                int i11 = i3 & 1022;
                Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function13 = function7;
                Function1<? super String, Unit> function14 = function8;
                r.j(mobileOrderRecommendArrivalWindowNewOfferModel, function13, function14, composerD, i11, 0);
                composer2 = composerD;
                composer2.l();
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function6 = function14;
                function5 = function13;
            } else {
                composer2 = composerD;
                composer2.r();
                function5 = function3;
                function6 = function4;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: sy.x
                    public final Object invoke(Object obj, Object obj2) {
                        return y.m(mobileOrderRecommendArrivalWindowNewOfferModel, function5, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function4 = function2;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i7 != 0) {
                objO5 = composerD.O();
                if (objO5 == Composer.a.a()) {
                    objO5 = new Function1() { // from class: sy.s
                        public final Object invoke(Object obj) {
                            return y.h((MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                function7 = (Function1) objO5;
            } else {
                function7 = function3;
            }
            if (i4 != 0) {
                objO4 = composerD.O();
                if (objO4 == Composer.a.a()) {
                    objO4 = new Function1() { // from class: sy.t
                        public final Object invoke(Object obj) {
                            return y.i((String) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                function8 = (Function1) objO4;
            } else {
                function8 = function4;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1245920989, i3, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowNewOffer (MobileOrderRecommendArrivalWindowNewOffer.kt:49)");
            }
            Modifier.a aVar14 = Modifier.a;
            Modifier modifierD4 = androidx.compose.foundation.h.d(aVar14, i0.b.j(), (x1) null, 2, (Object) null);
            androidx.compose.foundation.layout.i iVar4 = androidx.compose.foundation.layout.i.a;
            androidx.compose.foundation.layout.i.f fVarE4 = iVar4.e();
            y1.e.a aVar15 = y1.e.a;
            d0 d0VarA7 = b0.a(fVarE4, aVar15.g(), composerD, 54);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI7 = composerD.i();
            Modifier modifierE10 = androidx.compose.ui.c.e(composerD, modifierD4);
            w2.g.a aVar16 = w2.g.y0;
            function0A = aVar16.a();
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
            q3.b(composerA, d0VarA7, aVar16.e());
            q3.b(composerA, c0VarI7, aVar16.g());
            function2B = aVar16.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE10, aVar16.f());
            f0 f0Var4 = f0.a;
            j3.a(e0.c(f0Var4, aVar14, 0.5f, false, 2, (Object) null), composerD, 0);
            j3.a(g3.i(aVar14, u3.h.h(30)), composerD, 6);
            y1.e.b bVarG4 = aVar15.g();
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function1() { // from class: sy.u
                    public final Object invoke(Object obj) {
                        return y.j((d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierE11 = d3.u.e(aVar14, false, (Function1) objO);
            d0 d0VarA8 = b0.a(iVar4.k(), bVarG4, composerD, 48);
            iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI8 = composerD.i();
            Modifier modifierE12 = androidx.compose.ui.c.e(composerD, modifierE11);
            function0A2 = aVar16.a();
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
            q3.b(composerA2, d0VarA8, aVar16.e());
            q3.b(composerA2, c0VarI8, aVar16.g());
            function2B2 = aVar16.b();
            if (composerA2.C()) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            } else {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE12, aVar16.f());
            float f4 = 16;
            d1.c(b3.d.c(rx.d.mobile_order_next_arrival_window_illustration, composerD, 0), (String) null, g3.i(g3.w(o2.n(aVar14, u3.h.h(f4)), u3.h.h(212)), u3.h.h(143)), (y1.e) null, (u2.h) null, 0.0f, (j0) null, composerD, 432, 120);
            j3.a(g3.k(aVar14, u3.h.h(f4), 0.0f, 2, (Object) null), composerD, 6);
            String title4 = mobileOrderRecommendArrivalWindowNewOfferModel.getTitle();
            z2 z2VarC4 = z2.c(cv.b.d(), cv.a.t(), u3.w.f(18), (k3.d0) null, (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777212, (Object) null);
            r3.j.a aVar17 = r3.j.b;
            int iA4 = aVar17.a();
            Modifier modifierR7 = o2.r(aVar14, u3.h.h(f4), 0.0f, u3.h.h(f4), 0.0f, 10, (Object) null);
            i6 = i3 & 14;
            if (i6 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO2 = composerD.O();
            if (z2) {
                objO2 = new Function1() { // from class: sy.v
                    public final Object invoke(Object obj) {
                        return y.k(mobileOrderRecommendArrivalWindowNewOfferModel, (d3.f0) obj);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function1() { // from class: sy.v
                    public final Object invoke(Object obj) {
                        return y.k(mobileOrderRecommendArrivalWindowNewOfferModel, (d3.f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            y5.l(title4, d3.u.c(modifierR7, (Function1) objO2), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(iA4), 0L, 0, false, 0, 0, (Function1) null, z2VarC4, composerD, 0, 0, 65020);
            j3.a(g3.k(aVar14, u3.h.h(f4), 0.0f, 2, (Object) null), composerD, 6);
            Modifier modifierR8 = o2.r(aVar14, u3.h.h(f4), 0.0f, u3.h.h(f4), 0.0f, 10, (Object) null);
            if (i6 == 4) {
            }
            objO3 = composerD.O();
            if (z3) {
                objO3 = new Function1() { // from class: sy.w
                    public final Object invoke(Object obj) {
                        return y.l(mobileOrderRecommendArrivalWindowNewOfferModel, (d3.f0) obj);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function1() { // from class: sy.w
                    public final Object invoke(Object obj) {
                        return y.l(mobileOrderRecommendArrivalWindowNewOfferModel, (d3.f0) obj);
                    }
                };
                composerD.I(objO3);
            }
            y5.l(mobileOrderRecommendArrivalWindowNewOfferModel.getSubTitle(), d3.u.c(modifierR8, (Function1) objO3), cv.a.t(), 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(aVar17.a()), 0L, 0, false, 0, 0, (Function1) null, z2.c(cv.b.i(), 0L, u3.w.f(16), (k3.d0) null, (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777213, (Object) null), composerD, 0, 0, 65016);
            j3.a(e0.c(f0Var4, aVar14, 1.0f, false, 2, (Object) null), composerD, 0);
            int i12 = i3 & 1022;
            Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function15 = function7;
            Function1<? super String, Unit> function16 = function8;
            r.j(mobileOrderRecommendArrivalWindowNewOfferModel, function15, function16, composerD, i12, 0);
            composer2 = composerD;
            composer2.l();
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function6 = function16;
            function5 = function15;
        } else {
            composer2 = composerD;
            composer2.r();
            function5 = function3;
            function6 = function4;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: sy.x
                public final Object invoke(Object obj, Object obj2) {
                    return y.m(mobileOrderRecommendArrivalWindowNewOfferModel, function5, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(String str) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        d3.d0.d0(f0Var, v00.p.a(mobileOrderRecommendArrivalWindowNewOfferModel.getTitle()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        d3.d0.d0(f0Var, mobileOrderRecommendArrivalWindowNewOfferModel.getSubTitle());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, Function1 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        g(mobileOrderRecommendArrivalWindowNewOfferModel, function1, function2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
