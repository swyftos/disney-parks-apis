package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components;

import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.util.StringExtKt;
import j3.g3;
import j3.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u001aG\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00030\u00022\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferModel;", "model", "Lkotlin/Function1;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onPrimaryButton", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onSecondaryButton", "MobileOrderRecommendArrivalWindowNewOffer", "(Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "MobileOrderRecommendArrivalWindowNewOfferPreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderRecommendArrivalWindowNewOffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderRecommendArrivalWindowNewOffer.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,113:1\n1282#2,6:114\n1282#2,6:120\n1282#2,6:160\n1282#2,6:208\n1282#2,6:216\n87#3,6:126\n87#3:166\n84#3,9:167\n94#3:225\n94#3:229\n80#4,6:132\n87#4,3:147\n90#4,2:156\n80#4,6:176\n87#4,3:191\n90#4,2:200\n94#4:224\n94#4:228\n391#5,9:138\n400#5:158\n391#5,9:182\n400#5:202\n401#5,2:222\n401#5,2:226\n4360#6,6:150\n4360#6,6:194\n113#7:159\n113#7:203\n113#7:204\n113#7:205\n113#7:206\n113#7:207\n113#7:214\n113#7:215\n*S KotlinDebug\n*F\n+ 1 MobileOrderRecommendArrivalWindowNewOffer.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferKt\n*L\n48#1:114,6\n49#1:120,6\n61#1:160,6\n78#1:208,6\n84#1:216,6\n51#1:126,6\n59#1:166\n59#1:167,9\n59#1:225\n51#1:229\n51#1:132,6\n51#1:147,3\n51#1:156,2\n59#1:176,6\n59#1:191,3\n59#1:200,2\n59#1:224\n51#1:228\n51#1:138,9\n51#1:158\n59#1:182,9\n59#1:202\n59#1:222,2\n51#1:226,2\n51#1:150,6\n59#1:194,6\n58#1:159\n65#1:203\n66#1:204\n67#1:205\n71#1:206\n77#1:207\n80#1:214\n83#1:215\n*E\n"})
public final class MobileOrderRecommendArrivalWindowNewOfferKt {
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
    public static final void MobileOrderRecommendArrivalWindowNewOffer(@NotNull final MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, @Nullable Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function1, @Nullable Function1<? super String, Unit> function2, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function3;
        int i4;
        Function1<? super String, Unit> function4;
        int i5;
        boolean z;
        n1.m mVar2;
        final Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function5;
        final Function1<? super String, Unit> function6;
        w3 w3VarC;
        Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function7;
        Function1<? super String, Unit> function8;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        Object objN;
        n1.m.a aVar;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        int i6;
        boolean z2;
        Object objN2;
        boolean z3;
        Object objN3;
        Object objN4;
        Object objN5;
        Intrinsics.checkNotNullParameter(mobileOrderRecommendArrivalWindowNewOfferModel, "model");
        n1.m mVarA3 = mVar.A(-1245920989);
        if ((i & 6) == 0) {
            i3 = (mVarA3.changed(mobileOrderRecommendArrivalWindowNewOfferModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                function3 = function1;
                i3 |= mVarA3.P(function3) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function4 = function2;
                    if (mVarA3.P(function4)) {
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
                if (mVarA3.e(z, i3 & 1)) {
                    if (i7 != 0) {
                        objN5 = mVarA3.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.g0
                                public final Object invoke(Object obj) {
                                    return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$0$0((MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                                }
                            };
                            mVarA3.G(objN5);
                        }
                        function7 = (Function1) objN5;
                    } else {
                        function7 = function3;
                    }
                    if (i4 != 0) {
                        objN4 = mVarA3.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.h0
                                public final Object invoke(Object obj) {
                                    return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$1$0((String) obj);
                                }
                            };
                            mVarA3.G(objN4);
                        }
                        function8 = (Function1) objN4;
                    } else {
                        function8 = function4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1245920989, i3, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowNewOffer (MobileOrderRecommendArrivalWindowNewOffer.kt:49)");
                    }
                    androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(aVar2, androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null);
                    androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                    androidx.compose.foundation.layout.j.f fVarE = jVar.e();
                    b2.e.a aVar3 = b2.e.a;
                    x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(fVarE, aVar3.g(), mVarA3, 54);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF = mVarA3.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVarD);
                    z2.g.a aVar4 = z2.g.k0;
                    function0A = aVar4.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z4.b(mVarA, d0VarA, aVar4.e());
                    z4.b(mVarA, i0VarF, aVar4.g());
                    function2B = aVar4.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, aVar4.f());
                    androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                    l3.a(androidx.compose.foundation.layout.f0.c(g0Var, aVar2, 0.5f, false, 2, (Object) null), mVarA3, 0);
                    l3.a(i3.i(aVar2, x3.h.h(30)), mVarA3, 6);
                    b2.e.b bVarG = aVar3.g();
                    objN = mVarA3.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.i0
                            public final Object invoke(Object obj) {
                                return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$2$0$0((g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN);
                    }
                    androidx.compose.ui.e eVarE2 = g3.u.e(aVar2, false, (Function1) objN);
                    x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(jVar.k(), bVarG, mVarA3, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF2 = mVarA3.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarE2);
                    function0A2 = aVar4.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarA2, aVar4.e());
                    z4.b(mVarA2, i0VarF2, aVar4.g());
                    function2B2 = aVar4.b();
                    if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE3, aVar4.f());
                    float f = 16;
                    d1.c(e3.d.c(R.drawable.mobile_order_next_arrival_window_illustration, mVarA3, 0), (String) null, i3.i(i3.w(p2.n(aVar2, x3.h.h(f)), x3.h.h(212)), x3.h.h(143)), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 432, 120);
                    l3.a(i3.k(aVar2, x3.h.h(f), 0.0f, 2, (Object) null), mVarA3, 6);
                    String title = mobileOrderRecommendArrivalWindowNewOfferModel.getTitle();
                    g3 g3VarC = g3.c(nq.b.k(), nq.a.C(), x3.w.i(18), (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777212, (Object) null);
                    u3.j.a aVar5 = u3.j.b;
                    int iA = aVar5.a();
                    androidx.compose.ui.e eVarR = p2.r(aVar2, x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null);
                    i6 = i3 & 14;
                    if (i6 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objN2 = mVarA3.N();
                    if (z2 || objN2 == aVar.a()) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.j0
                            public final Object invoke(Object obj) {
                                return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$2$1$0$0(mobileOrderRecommendArrivalWindowNewOfferModel, (g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    oa.l(title, g3.u.c(eVarR, (Function1) objN2), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA), 0L, 0, false, 0, 0, (Function1) null, g3VarC, mVarA3, 0, 0, 65020);
                    l3.a(i3.k(aVar2, x3.h.h(f), 0.0f, 2, (Object) null), mVarA3, 6);
                    androidx.compose.ui.e eVarR2 = p2.r(aVar2, x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null);
                    z3 = i6 == 4;
                    objN3 = mVarA3.N();
                    if (z3 || objN3 == aVar.a()) {
                        objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.k0
                            public final Object invoke(Object obj) {
                                return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$2$1$1$0(mobileOrderRecommendArrivalWindowNewOfferModel, (g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    oa.l(mobileOrderRecommendArrivalWindowNewOfferModel.getSubTitle(), g3.u.c(eVarR2, (Function1) objN3), nq.a.C(), 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar5.a()), 0L, 0, false, 0, 0, (Function1) null, g3.c(nq.b.r(), 0L, x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777213, (Object) null), mVarA3, 0, 0, 65016);
                    l3.a(androidx.compose.foundation.layout.f0.c(g0Var, aVar2, 1.0f, false, 2, (Object) null), mVarA3, 0);
                    int i8 = i3 & 1022;
                    Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function9 = function7;
                    Function1<? super String, Unit> function10 = function8;
                    MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter(mobileOrderRecommendArrivalWindowNewOfferModel, function9, function10, mVarA3, i8, 0);
                    mVar2 = mVarA3;
                    mVar2.i();
                    mVar2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function6 = function10;
                    function5 = function9;
                } else {
                    mVar2 = mVarA3;
                    mVar2.n();
                    function5 = function3;
                    function6 = function4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.l0
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$3(mobileOrderRecommendArrivalWindowNewOfferModel, function5, function6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
            if (mVarA3.e(z, i3 & 1)) {
                if (i7 != 0) {
                    objN5 = mVarA3.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.g0
                            public final Object invoke(Object obj) {
                                return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$0$0((MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                            }
                        };
                        mVarA3.G(objN5);
                    }
                    function7 = (Function1) objN5;
                } else {
                    function7 = function3;
                }
                if (i4 != 0) {
                    objN4 = mVarA3.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.h0
                            public final Object invoke(Object obj) {
                                return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$1$0((String) obj);
                            }
                        };
                        mVarA3.G(objN4);
                    }
                    function8 = (Function1) objN4;
                } else {
                    function8 = function4;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1245920989, i3, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowNewOffer (MobileOrderRecommendArrivalWindowNewOffer.kt:49)");
                }
                androidx.compose.ui.e.a aVar6 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarD2 = androidx.compose.foundation.h.d(aVar6, androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null);
                androidx.compose.foundation.layout.j jVar2 = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.f fVarE2 = jVar2.e();
                b2.e.a aVar7 = b2.e.a;
                x2.d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(fVarE2, aVar7.g(), mVarA3, 54);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF3 = mVarA3.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVarD2);
                z2.g.a aVar8 = z2.g.k0;
                function0A = aVar8.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarA3, aVar8.e());
                z4.b(mVarA, i0VarF3, aVar8.g());
                function2B = aVar8.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE4, aVar8.f());
                androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
                l3.a(androidx.compose.foundation.layout.f0.c(g0Var2, aVar6, 0.5f, false, 2, (Object) null), mVarA3, 0);
                l3.a(i3.i(aVar6, x3.h.h(30)), mVarA3, 6);
                b2.e.b bVarG2 = aVar7.g();
                objN = mVarA3.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.i0
                        public final Object invoke(Object obj) {
                            return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$2$0$0((g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN);
                }
                androidx.compose.ui.e eVarE5 = g3.u.e(aVar6, false, (Function1) objN);
                x2.d0 d0VarA4 = androidx.compose.foundation.layout.c0.a(jVar2.k(), bVarG2, mVarA3, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF4 = mVarA3.f();
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA3, eVarE5);
                function0A2 = aVar8.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarA4, aVar8.e());
                z4.b(mVarA2, i0VarF4, aVar8.g());
                function2B2 = aVar8.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE6, aVar8.f());
                float f2 = 16;
                d1.c(e3.d.c(R.drawable.mobile_order_next_arrival_window_illustration, mVarA3, 0), (String) null, i3.i(i3.w(p2.n(aVar6, x3.h.h(f2)), x3.h.h(212)), x3.h.h(143)), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 432, 120);
                l3.a(i3.k(aVar6, x3.h.h(f2), 0.0f, 2, (Object) null), mVarA3, 6);
                String title2 = mobileOrderRecommendArrivalWindowNewOfferModel.getTitle();
                g3 g3VarC2 = g3.c(nq.b.k(), nq.a.C(), x3.w.i(18), (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777212, (Object) null);
                u3.j.a aVar9 = u3.j.b;
                int iA2 = aVar9.a();
                androidx.compose.ui.e eVarR3 = p2.r(aVar6, x3.h.h(f2), 0.0f, x3.h.h(f2), 0.0f, 10, (Object) null);
                i6 = i3 & 14;
                if (i6 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN2 = mVarA3.N();
                if (z2) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.j0
                        public final Object invoke(Object obj) {
                            return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$2$1$0$0(mobileOrderRecommendArrivalWindowNewOfferModel, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.j0
                        public final Object invoke(Object obj) {
                            return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$2$1$0$0(mobileOrderRecommendArrivalWindowNewOfferModel, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN2);
                }
                oa.l(title2, g3.u.c(eVarR3, (Function1) objN2), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA2), 0L, 0, false, 0, 0, (Function1) null, g3VarC2, mVarA3, 0, 0, 65020);
                l3.a(i3.k(aVar6, x3.h.h(f2), 0.0f, 2, (Object) null), mVarA3, 6);
                androidx.compose.ui.e eVarR4 = p2.r(aVar6, x3.h.h(f2), 0.0f, x3.h.h(f2), 0.0f, 10, (Object) null);
                if (i6 == 4) {
                }
                objN3 = mVarA3.N();
                if (z3) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.k0
                        public final Object invoke(Object obj) {
                            return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$2$1$1$0(mobileOrderRecommendArrivalWindowNewOfferModel, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.k0
                        public final Object invoke(Object obj) {
                            return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$2$1$1$0(mobileOrderRecommendArrivalWindowNewOfferModel, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN3);
                }
                oa.l(mobileOrderRecommendArrivalWindowNewOfferModel.getSubTitle(), g3.u.c(eVarR4, (Function1) objN3), nq.a.C(), 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar9.a()), 0L, 0, false, 0, 0, (Function1) null, g3.c(nq.b.r(), 0L, x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777213, (Object) null), mVarA3, 0, 0, 65016);
                l3.a(androidx.compose.foundation.layout.f0.c(g0Var2, aVar6, 1.0f, false, 2, (Object) null), mVarA3, 0);
                int i9 = i3 & 1022;
                Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function11 = function7;
                Function1<? super String, Unit> function12 = function8;
                MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter(mobileOrderRecommendArrivalWindowNewOfferModel, function11, function12, mVarA3, i9, 0);
                mVar2 = mVarA3;
                mVar2.i();
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function6 = function12;
                function5 = function11;
            } else {
                mVar2 = mVarA3;
                mVar2.n();
                function5 = function3;
                function6 = function4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.l0
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$3(mobileOrderRecommendArrivalWindowNewOfferModel, function5, function6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
                if (mVarA3.P(function4)) {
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
            if (mVarA3.e(z, i3 & 1)) {
                if (i7 != 0) {
                    objN5 = mVarA3.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.g0
                            public final Object invoke(Object obj) {
                                return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$0$0((MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                            }
                        };
                        mVarA3.G(objN5);
                    }
                    function7 = (Function1) objN5;
                } else {
                    function7 = function3;
                }
                if (i4 != 0) {
                    objN4 = mVarA3.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.h0
                            public final Object invoke(Object obj) {
                                return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$1$0((String) obj);
                            }
                        };
                        mVarA3.G(objN4);
                    }
                    function8 = (Function1) objN4;
                } else {
                    function8 = function4;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1245920989, i3, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowNewOffer (MobileOrderRecommendArrivalWindowNewOffer.kt:49)");
                }
                androidx.compose.ui.e.a aVar10 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarD3 = androidx.compose.foundation.h.d(aVar10, androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null);
                androidx.compose.foundation.layout.j jVar3 = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.f fVarE3 = jVar3.e();
                b2.e.a aVar11 = b2.e.a;
                x2.d0 d0VarA5 = androidx.compose.foundation.layout.c0.a(fVarE3, aVar11.g(), mVarA3, 54);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF5 = mVarA3.f();
                androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA3, eVarD3);
                z2.g.a aVar12 = z2.g.k0;
                function0A = aVar12.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarA5, aVar12.e());
                z4.b(mVarA, i0VarF5, aVar12.g());
                function2B = aVar12.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE7, aVar12.f());
                androidx.compose.foundation.layout.g0 g0Var3 = androidx.compose.foundation.layout.g0.a;
                l3.a(androidx.compose.foundation.layout.f0.c(g0Var3, aVar10, 0.5f, false, 2, (Object) null), mVarA3, 0);
                l3.a(i3.i(aVar10, x3.h.h(30)), mVarA3, 6);
                b2.e.b bVarG3 = aVar11.g();
                objN = mVarA3.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.i0
                        public final Object invoke(Object obj) {
                            return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$2$0$0((g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN);
                }
                androidx.compose.ui.e eVarE8 = g3.u.e(aVar10, false, (Function1) objN);
                x2.d0 d0VarA6 = androidx.compose.foundation.layout.c0.a(jVar3.k(), bVarG3, mVarA3, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF6 = mVarA3.f();
                androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA3, eVarE8);
                function0A2 = aVar12.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarA6, aVar12.e());
                z4.b(mVarA2, i0VarF6, aVar12.g());
                function2B2 = aVar12.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE9, aVar12.f());
                float f3 = 16;
                d1.c(e3.d.c(R.drawable.mobile_order_next_arrival_window_illustration, mVarA3, 0), (String) null, i3.i(i3.w(p2.n(aVar10, x3.h.h(f3)), x3.h.h(212)), x3.h.h(143)), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 432, 120);
                l3.a(i3.k(aVar10, x3.h.h(f3), 0.0f, 2, (Object) null), mVarA3, 6);
                String title3 = mobileOrderRecommendArrivalWindowNewOfferModel.getTitle();
                g3 g3VarC3 = g3.c(nq.b.k(), nq.a.C(), x3.w.i(18), (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777212, (Object) null);
                u3.j.a aVar13 = u3.j.b;
                int iA3 = aVar13.a();
                androidx.compose.ui.e eVarR5 = p2.r(aVar10, x3.h.h(f3), 0.0f, x3.h.h(f3), 0.0f, 10, (Object) null);
                i6 = i3 & 14;
                if (i6 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN2 = mVarA3.N();
                if (z2) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.j0
                        public final Object invoke(Object obj) {
                            return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$2$1$0$0(mobileOrderRecommendArrivalWindowNewOfferModel, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.j0
                        public final Object invoke(Object obj) {
                            return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$2$1$0$0(mobileOrderRecommendArrivalWindowNewOfferModel, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN2);
                }
                oa.l(title3, g3.u.c(eVarR5, (Function1) objN2), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA3), 0L, 0, false, 0, 0, (Function1) null, g3VarC3, mVarA3, 0, 0, 65020);
                l3.a(i3.k(aVar10, x3.h.h(f3), 0.0f, 2, (Object) null), mVarA3, 6);
                androidx.compose.ui.e eVarR6 = p2.r(aVar10, x3.h.h(f3), 0.0f, x3.h.h(f3), 0.0f, 10, (Object) null);
                if (i6 == 4) {
                }
                objN3 = mVarA3.N();
                if (z3) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.k0
                        public final Object invoke(Object obj) {
                            return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$2$1$1$0(mobileOrderRecommendArrivalWindowNewOfferModel, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.k0
                        public final Object invoke(Object obj) {
                            return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$2$1$1$0(mobileOrderRecommendArrivalWindowNewOfferModel, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN3);
                }
                oa.l(mobileOrderRecommendArrivalWindowNewOfferModel.getSubTitle(), g3.u.c(eVarR6, (Function1) objN3), nq.a.C(), 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar13.a()), 0L, 0, false, 0, 0, (Function1) null, g3.c(nq.b.r(), 0L, x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777213, (Object) null), mVarA3, 0, 0, 65016);
                l3.a(androidx.compose.foundation.layout.f0.c(g0Var3, aVar10, 1.0f, false, 2, (Object) null), mVarA3, 0);
                int i10 = i3 & 1022;
                Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function13 = function7;
                Function1<? super String, Unit> function14 = function8;
                MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter(mobileOrderRecommendArrivalWindowNewOfferModel, function13, function14, mVarA3, i10, 0);
                mVar2 = mVarA3;
                mVar2.i();
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function6 = function14;
                function5 = function13;
            } else {
                mVar2 = mVarA3;
                mVar2.n();
                function5 = function3;
                function6 = function4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.l0
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$3(mobileOrderRecommendArrivalWindowNewOfferModel, function5, function6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
        if (mVarA3.e(z, i3 & 1)) {
            if (i7 != 0) {
                objN5 = mVarA3.N();
                if (objN5 == n1.m.a.a()) {
                    objN5 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.g0
                        public final Object invoke(Object obj) {
                            return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$0$0((MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                        }
                    };
                    mVarA3.G(objN5);
                }
                function7 = (Function1) objN5;
            } else {
                function7 = function3;
            }
            if (i4 != 0) {
                objN4 = mVarA3.N();
                if (objN4 == n1.m.a.a()) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.h0
                        public final Object invoke(Object obj) {
                            return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$1$0((String) obj);
                        }
                    };
                    mVarA3.G(objN4);
                }
                function8 = (Function1) objN4;
            } else {
                function8 = function4;
            }
            if (n1.w.P()) {
                n1.w.Y(-1245920989, i3, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowNewOffer (MobileOrderRecommendArrivalWindowNewOffer.kt:49)");
            }
            androidx.compose.ui.e.a aVar14 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarD4 = androidx.compose.foundation.h.d(aVar14, androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null);
            androidx.compose.foundation.layout.j jVar4 = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.f fVarE4 = jVar4.e();
            b2.e.a aVar15 = b2.e.a;
            x2.d0 d0VarA7 = androidx.compose.foundation.layout.c0.a(fVarE4, aVar15.g(), mVarA3, 54);
            iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF7 = mVarA3.f();
            androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA3, eVarD4);
            z2.g.a aVar16 = z2.g.k0;
            function0A = aVar16.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A);
            } else {
                mVarA3.g();
            }
            mVarA = z4.a(mVarA3);
            z4.b(mVarA, d0VarA7, aVar16.e());
            z4.b(mVarA, i0VarF7, aVar16.g());
            function2B = aVar16.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE10, aVar16.f());
            androidx.compose.foundation.layout.g0 g0Var4 = androidx.compose.foundation.layout.g0.a;
            l3.a(androidx.compose.foundation.layout.f0.c(g0Var4, aVar14, 0.5f, false, 2, (Object) null), mVarA3, 0);
            l3.a(i3.i(aVar14, x3.h.h(30)), mVarA3, 6);
            b2.e.b bVarG4 = aVar15.g();
            objN = mVarA3.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.i0
                    public final Object invoke(Object obj) {
                        return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$2$0$0((g3.g0) obj);
                    }
                };
                mVarA3.G(objN);
            }
            androidx.compose.ui.e eVarE11 = g3.u.e(aVar14, false, (Function1) objN);
            x2.d0 d0VarA8 = androidx.compose.foundation.layout.c0.a(jVar4.k(), bVarG4, mVarA3, 48);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF8 = mVarA3.f();
            androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA3, eVarE11);
            function0A2 = aVar16.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A2);
            } else {
                mVarA3.g();
            }
            mVarA2 = z4.a(mVarA3);
            z4.b(mVarA2, d0VarA8, aVar16.e());
            z4.b(mVarA2, i0VarF8, aVar16.g());
            function2B2 = aVar16.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE12, aVar16.f());
            float f4 = 16;
            d1.c(e3.d.c(R.drawable.mobile_order_next_arrival_window_illustration, mVarA3, 0), (String) null, i3.i(i3.w(p2.n(aVar14, x3.h.h(f4)), x3.h.h(212)), x3.h.h(143)), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 432, 120);
            l3.a(i3.k(aVar14, x3.h.h(f4), 0.0f, 2, (Object) null), mVarA3, 6);
            String title4 = mobileOrderRecommendArrivalWindowNewOfferModel.getTitle();
            g3 g3VarC4 = g3.c(nq.b.k(), nq.a.C(), x3.w.i(18), (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777212, (Object) null);
            u3.j.a aVar17 = u3.j.b;
            int iA4 = aVar17.a();
            androidx.compose.ui.e eVarR7 = p2.r(aVar14, x3.h.h(f4), 0.0f, x3.h.h(f4), 0.0f, 10, (Object) null);
            i6 = i3 & 14;
            if (i6 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objN2 = mVarA3.N();
            if (z2) {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.j0
                    public final Object invoke(Object obj) {
                        return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$2$1$0$0(mobileOrderRecommendArrivalWindowNewOfferModel, (g3.g0) obj);
                    }
                };
                mVarA3.G(objN2);
            } else {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.j0
                    public final Object invoke(Object obj) {
                        return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$2$1$0$0(mobileOrderRecommendArrivalWindowNewOfferModel, (g3.g0) obj);
                    }
                };
                mVarA3.G(objN2);
            }
            oa.l(title4, g3.u.c(eVarR7, (Function1) objN2), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA4), 0L, 0, false, 0, 0, (Function1) null, g3VarC4, mVarA3, 0, 0, 65020);
            l3.a(i3.k(aVar14, x3.h.h(f4), 0.0f, 2, (Object) null), mVarA3, 6);
            androidx.compose.ui.e eVarR8 = p2.r(aVar14, x3.h.h(f4), 0.0f, x3.h.h(f4), 0.0f, 10, (Object) null);
            if (i6 == 4) {
            }
            objN3 = mVarA3.N();
            if (z3) {
                objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.k0
                    public final Object invoke(Object obj) {
                        return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$2$1$1$0(mobileOrderRecommendArrivalWindowNewOfferModel, (g3.g0) obj);
                    }
                };
                mVarA3.G(objN3);
            } else {
                objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.k0
                    public final Object invoke(Object obj) {
                        return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$2$1$1$0(mobileOrderRecommendArrivalWindowNewOfferModel, (g3.g0) obj);
                    }
                };
                mVarA3.G(objN3);
            }
            oa.l(mobileOrderRecommendArrivalWindowNewOfferModel.getSubTitle(), g3.u.c(eVarR8, (Function1) objN3), nq.a.C(), 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar17.a()), 0L, 0, false, 0, 0, (Function1) null, g3.c(nq.b.r(), 0L, x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777213, (Object) null), mVarA3, 0, 0, 65016);
            l3.a(androidx.compose.foundation.layout.f0.c(g0Var4, aVar14, 1.0f, false, 2, (Object) null), mVarA3, 0);
            int i11 = i3 & 1022;
            Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function15 = function7;
            Function1<? super String, Unit> function16 = function8;
            MobileOrderRecommendArrivalWindowFooterKt.MobileOrderRecommendArrivalWindowFooter(mobileOrderRecommendArrivalWindowNewOfferModel, function15, function16, mVarA3, i11, 0);
            mVar2 = mVarA3;
            mVar2.i();
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            function6 = function16;
            function5 = function15;
        } else {
            mVar2 = mVarA3;
            mVar2.n();
            function5 = function3;
            function6 = function4;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.l0
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer$lambda$3(mobileOrderRecommendArrivalWindowNewOfferModel, function5, function6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowNewOffer$lambda$0$0(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowNewOffer$lambda$1$0(String str) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowNewOffer$lambda$2$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowNewOffer$lambda$2$1$0$0(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, StringExtKt.removeSpecialCharacters(mobileOrderRecommendArrivalWindowNewOfferModel.getTitle()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowNewOffer$lambda$2$1$1$0(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, mobileOrderRecommendArrivalWindowNewOfferModel.getSubTitle());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowNewOffer$lambda$3(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, Function1 function1, Function1 function2, int i, int i2, n1.m mVar, int i3) {
        MobileOrderRecommendArrivalWindowNewOffer(mobileOrderRecommendArrivalWindowNewOfferModel, function1, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MobileOrderRecommendArrivalWindowNewOfferPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1806723157);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1806723157, i, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowNewOfferPreview (MobileOrderRecommendArrivalWindowNewOffer.kt:100)");
            }
            MobileOrderRecommendArrivalWindowNewOffer(new MobileOrderRecommendArrivalWindowNewOfferModel("Oops!", "2:15 PM - 2:45 PM is no longer available", "2:40 PM - 3:10 PM", "We've held the next available time for you. Would you like to continue?", "Select this Time", "Choose a Different Time", 1000L), null, null, mVarA, 0, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.f0
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOfferPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowNewOfferPreview$lambda$0(int i, n1.m mVar, int i2) {
        MobileOrderRecommendArrivalWindowNewOfferPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
