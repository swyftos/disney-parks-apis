package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components;

import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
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
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a1\u0010\u0006\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowExpiredOfferModel;", "model", "Lkotlin/Function1;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onPrimaryButton", "MobileOrderRecommendArrivalWindowExpiredOffer", "(Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowExpiredOfferModel;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "MobileOrderRecommendArrivalWindowExpiredOfferPreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderArrivalWindowErrorExpiredOffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderArrivalWindowErrorExpiredOffer.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderArrivalWindowErrorExpiredOfferKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,115:1\n1282#2,6:116\n1282#2,6:155\n1282#2,6:203\n1282#2,6:211\n1282#2,6:223\n87#3,6:122\n87#3:161\n84#3,9:162\n94#3:220\n94#3:233\n80#4,6:128\n87#4,3:143\n90#4,2:152\n80#4,6:171\n87#4,3:186\n90#4,2:195\n94#4:219\n94#4:232\n391#5,9:134\n400#5:154\n391#5,9:177\n400#5:197\n401#5,2:217\n401#5,2:230\n4360#6,6:146\n4360#6,6:189\n113#7:198\n113#7:199\n113#7:200\n113#7:201\n113#7:202\n113#7:209\n113#7:210\n113#7:221\n113#7:222\n113#7:229\n*S KotlinDebug\n*F\n+ 1 MobileOrderArrivalWindowErrorExpiredOffer.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderArrivalWindowErrorExpiredOfferKt\n*L\n47#1:116,6\n58#1:155,6\n75#1:203,6\n84#1:211,6\n96#1:223,6\n49#1:122,6\n56#1:161\n56#1:162,9\n56#1:220\n49#1:233\n49#1:128,6\n49#1:143,3\n49#1:152,2\n56#1:171,6\n56#1:186,3\n56#1:195,2\n56#1:219\n49#1:232\n49#1:134,9\n49#1:154\n56#1:177,9\n56#1:197\n56#1:217,2\n49#1:230,2\n49#1:146,6\n56#1:189,6\n62#1:198\n63#1:199\n64#1:200\n68#1:201\n74#1:202\n77#1:209\n83#1:210\n93#1:221\n94#1:222\n100#1:229\n*E\n"})
public final class MobileOrderArrivalWindowErrorExpiredOfferKt {
    /* JADX WARN: Code duplicated, block: B:100:0x0414  */
    /* JADX WARN: Code duplicated, block: B:104:0x0451  */
    /* JADX WARN: Code duplicated, block: B:105:0x0455  */
    /* JADX WARN: Code duplicated, block: B:108:0x0460  */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:24:0x0042  */
    /* JADX WARN: Code duplicated, block: B:27:0x004b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:50:0x0109  */
    /* JADX WARN: Code duplicated, block: B:51:0x0116  */
    /* JADX WARN: Code duplicated, block: B:53:0x013f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0171  */
    /* JADX WARN: Code duplicated, block: B:59:0x017d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0181  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:68:0x027d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0280  */
    /* JADX WARN: Code duplicated, block: B:74:0x028d  */
    /* JADX WARN: Code duplicated, block: B:77:0x035f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0361  */
    /* JADX WARN: Code duplicated, block: B:85:0x0372  */
    /* JADX WARN: Code duplicated, block: B:88:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:90:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:93:0x0401  */
    public static final void MobileOrderRecommendArrivalWindowExpiredOffer(@Nullable final MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel, @Nullable Function1<? super String, Unit> function1, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        Function1<? super String, Unit> function2;
        boolean z;
        final MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel2;
        final Function1<? super String, Unit> function3;
        w3 w3VarC;
        Function1<? super String, Unit> function4;
        androidx.compose.ui.e.a aVar;
        androidx.compose.foundation.layout.j jVar;
        b2.e.a aVar2;
        int iHashCode;
        z2.g.a aVar3;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        androidx.compose.foundation.layout.g0 g0Var;
        Object objN;
        n1.m.a aVar4;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        Function1<? super String, Unit> function5;
        int i4;
        int i5;
        boolean z2;
        Object objN2;
        boolean z3;
        Object objN3;
        boolean z4;
        boolean z5;
        Object objN4;
        Object objN5;
        n1.m mVarA3 = mVar.A(-112584135);
        if ((i & 6) == 0) {
            i3 = i | (mVarA3.changed(mobileOrderRecommendArrivalWindowExpiredOfferModel) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                function2 = function1;
                i3 |= mVarA3.P(function2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i3 & 1)) {
                if (i6 != 0) {
                    objN5 = mVarA3.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.b
                            public final Object invoke(Object obj) {
                                return MobileOrderArrivalWindowErrorExpiredOfferKt.MobileOrderRecommendArrivalWindowExpiredOffer$lambda$0$0((String) obj);
                            }
                        };
                        mVarA3.G(objN5);
                    }
                    function4 = (Function1) objN5;
                } else {
                    function4 = function2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-112584135, i3, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowExpiredOffer (MobileOrderArrivalWindowErrorExpiredOffer.kt:47)");
                }
                aVar = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(aVar, androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null);
                jVar = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.f fVarE = jVar.e();
                aVar2 = b2.e.a;
                x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(fVarE, aVar2.g(), mVarA3, 54);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF = mVarA3.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVarD);
                aVar3 = z2.g.k0;
                function0A = aVar3.a();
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
                z4.b(mVarA, d0VarA, aVar3.e());
                z4.b(mVarA, i0VarF, aVar3.g());
                function2B = aVar3.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar3.f());
                g0Var = androidx.compose.foundation.layout.g0.a;
                if (mobileOrderRecommendArrivalWindowExpiredOfferModel == null) {
                    mVarA3.s(192606232);
                    mVarA3.q();
                    mobileOrderRecommendArrivalWindowExpiredOfferModel2 = mobileOrderRecommendArrivalWindowExpiredOfferModel;
                    function3 = function4;
                } else {
                    mVarA3.s(192606233);
                    l3.a(androidx.compose.foundation.layout.f0.c(g0Var, aVar, 0.5f, false, 2, (Object) null), mVarA3, 0);
                    b2.e.b bVarG = aVar2.g();
                    objN = mVarA3.N();
                    aVar4 = n1.m.a;
                    if (objN == aVar4.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.c
                            public final Object invoke(Object obj) {
                                return MobileOrderArrivalWindowErrorExpiredOfferKt.MobileOrderRecommendArrivalWindowExpiredOffer$lambda$1$0$0$0((g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN);
                    }
                    androidx.compose.ui.e eVarE2 = g3.u.e(aVar, false, (Function1) objN);
                    x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(jVar.k(), bVarG, mVarA3, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF2 = mVarA3.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarE2);
                    function0A2 = aVar3.a();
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
                    z4.b(mVarA2, d0VarA2, aVar3.e());
                    z4.b(mVarA2, i0VarF2, aVar3.g());
                    function2B2 = aVar3.b();
                    if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE3, aVar3.f());
                    float f = 16;
                    androidx.compose.ui.e eVarI = i3.i(i3.w(p2.n(aVar, x3.h.h(f)), x3.h.h(212)), x3.h.h(143));
                    function5 = function4;
                    i4 = i3;
                    d1.c(e3.d.c(R.drawable.mobile_order_next_arrival_window_illustration, mVarA3, 0), (String) null, eVarI, (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 432, 120);
                    l3.a(i3.k(aVar, x3.h.h(f), 0.0f, 2, (Object) null), mVarA3, 6);
                    String title = mobileOrderRecommendArrivalWindowExpiredOfferModel.getTitle();
                    g3 g3VarC = g3.c(nq.b.k(), nq.a.C(), x3.w.i(18), (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777212, (Object) null);
                    u3.j.a aVar5 = u3.j.b;
                    int iA = aVar5.a();
                    androidx.compose.ui.e eVarR = p2.r(aVar, x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null);
                    i5 = i4 & 14;
                    if (i5 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objN2 = mVarA3.N();
                    if (z2 || objN2 == aVar4.a()) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.d
                            public final Object invoke(Object obj) {
                                return MobileOrderArrivalWindowErrorExpiredOfferKt.MobileOrderRecommendArrivalWindowExpiredOffer$lambda$1$0$1$0$0(mobileOrderRecommendArrivalWindowExpiredOfferModel, (g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    oa.l(title, g3.u.c(eVarR, (Function1) objN2), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA), 0L, 0, false, 0, 0, (Function1) null, g3VarC, mVarA3, 0, 0, 65020);
                    l3.a(i3.k(aVar, x3.h.h(f), 0.0f, 2, (Object) null), mVarA3, 6);
                    String subTitle = mobileOrderRecommendArrivalWindowExpiredOfferModel.getSubTitle();
                    g3 g3VarC2 = g3.c(nq.b.r(), 0L, x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777213, (Object) null);
                    int iA2 = aVar5.a();
                    androidx.compose.ui.e eVarR2 = p2.r(aVar, x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null);
                    if (i5 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objN3 = mVarA3.N();
                    if (z3 || objN3 == aVar4.a()) {
                        objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.e
                            public final Object invoke(Object obj) {
                                return MobileOrderArrivalWindowErrorExpiredOfferKt.MobileOrderRecommendArrivalWindowExpiredOffer$lambda$1$0$1$1$0(mobileOrderRecommendArrivalWindowExpiredOfferModel, (g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    mobileOrderRecommendArrivalWindowExpiredOfferModel2 = mobileOrderRecommendArrivalWindowExpiredOfferModel;
                    oa.l(subTitle, g3.u.c(eVarR2, (Function1) objN3), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA2), 0L, 0, false, 0, 0, (Function1) null, g3VarC2, mVarA3, 0, 0, 65020);
                    mVarA3.i();
                    l3.a(androidx.compose.foundation.layout.f0.c(g0Var, aVar, 1.0f, false, 2, (Object) null), mVarA3, 0);
                    androidx.compose.ui.e eVarR3 = p2.r(i3.i(i3.h(aVar, 0.0f, 1, (Object) null), x3.h.h(44)), x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null);
                    String primaryButtonText = mobileOrderRecommendArrivalWindowExpiredOfferModel2.getPrimaryButtonText();
                    if ((i4 & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | (i5 == 4);
                    objN4 = mVarA3.N();
                    if (!z5 || objN4 == aVar4.a()) {
                        function3 = function5;
                        objN4 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.f
                            public final Object invoke() {
                                return MobileOrderArrivalWindowErrorExpiredOfferKt.MobileOrderRecommendArrivalWindowExpiredOffer$lambda$1$0$2$0(function3, mobileOrderRecommendArrivalWindowExpiredOfferModel2);
                            }
                        };
                        mVarA3.G(objN4);
                    } else {
                        function3 = function5;
                    }
                    fq.r.c(eVarR3, (s2) null, primaryButtonText, 0L, (Function0) objN4, false, false, (g3) null, mVarA3, 6, 234);
                    mVarA3 = mVarA3;
                    l3.a(i3.r(aVar, x3.h.h(f)), mVarA3, 6);
                    Unit unit = Unit.INSTANCE;
                    mVarA3.q();
                }
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mobileOrderRecommendArrivalWindowExpiredOfferModel2 = mobileOrderRecommendArrivalWindowExpiredOfferModel;
                mVarA3.n();
                function3 = function2;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.g
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderArrivalWindowErrorExpiredOfferKt.MobileOrderRecommendArrivalWindowExpiredOffer$lambda$2(mobileOrderRecommendArrivalWindowExpiredOfferModel2, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function2 = function1;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA3.e(z, i3 & 1)) {
            if (i6 != 0) {
                objN5 = mVarA3.N();
                if (objN5 == n1.m.a.a()) {
                    objN5 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.b
                        public final Object invoke(Object obj) {
                            return MobileOrderArrivalWindowErrorExpiredOfferKt.MobileOrderRecommendArrivalWindowExpiredOffer$lambda$0$0((String) obj);
                        }
                    };
                    mVarA3.G(objN5);
                }
                function4 = (Function1) objN5;
            } else {
                function4 = function2;
            }
            if (n1.w.P()) {
                n1.w.Y(-112584135, i3, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowExpiredOffer (MobileOrderArrivalWindowErrorExpiredOffer.kt:47)");
            }
            aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarD2 = androidx.compose.foundation.h.d(aVar, androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null);
            jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.f fVarE2 = jVar.e();
            aVar2 = b2.e.a;
            x2.d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(fVarE2, aVar2.g(), mVarA3, 54);
            iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF3 = mVarA3.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVarD2);
            aVar3 = z2.g.k0;
            function0A = aVar3.a();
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
            z4.b(mVarA, d0VarA3, aVar3.e());
            z4.b(mVarA, i0VarF3, aVar3.g());
            function2B = aVar3.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE4, aVar3.f());
            g0Var = androidx.compose.foundation.layout.g0.a;
            if (mobileOrderRecommendArrivalWindowExpiredOfferModel == null) {
                mVarA3.s(192606232);
                mVarA3.q();
                mobileOrderRecommendArrivalWindowExpiredOfferModel2 = mobileOrderRecommendArrivalWindowExpiredOfferModel;
                function3 = function4;
            } else {
                mVarA3.s(192606233);
                l3.a(androidx.compose.foundation.layout.f0.c(g0Var, aVar, 0.5f, false, 2, (Object) null), mVarA3, 0);
                b2.e.b bVarG2 = aVar2.g();
                objN = mVarA3.N();
                aVar4 = n1.m.a;
                if (objN == aVar4.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.c
                        public final Object invoke(Object obj) {
                            return MobileOrderArrivalWindowErrorExpiredOfferKt.MobileOrderRecommendArrivalWindowExpiredOffer$lambda$1$0$0$0((g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN);
                }
                androidx.compose.ui.e eVarE5 = g3.u.e(aVar, false, (Function1) objN);
                x2.d0 d0VarA4 = androidx.compose.foundation.layout.c0.a(jVar.k(), bVarG2, mVarA3, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF4 = mVarA3.f();
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA3, eVarE5);
                function0A2 = aVar3.a();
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
                z4.b(mVarA2, d0VarA4, aVar3.e());
                z4.b(mVarA2, i0VarF4, aVar3.g());
                function2B2 = aVar3.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE6, aVar3.f());
                float f2 = 16;
                androidx.compose.ui.e eVarI2 = i3.i(i3.w(p2.n(aVar, x3.h.h(f2)), x3.h.h(212)), x3.h.h(143));
                function5 = function4;
                i4 = i3;
                d1.c(e3.d.c(R.drawable.mobile_order_next_arrival_window_illustration, mVarA3, 0), (String) null, eVarI2, (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 432, 120);
                l3.a(i3.k(aVar, x3.h.h(f2), 0.0f, 2, (Object) null), mVarA3, 6);
                String title2 = mobileOrderRecommendArrivalWindowExpiredOfferModel.getTitle();
                g3 g3VarC3 = g3.c(nq.b.k(), nq.a.C(), x3.w.i(18), (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777212, (Object) null);
                u3.j.a aVar6 = u3.j.b;
                int iA3 = aVar6.a();
                androidx.compose.ui.e eVarR4 = p2.r(aVar, x3.h.h(f2), 0.0f, x3.h.h(f2), 0.0f, 10, (Object) null);
                i5 = i4 & 14;
                if (i5 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN2 = mVarA3.N();
                if (z2) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.d
                        public final Object invoke(Object obj) {
                            return MobileOrderArrivalWindowErrorExpiredOfferKt.MobileOrderRecommendArrivalWindowExpiredOffer$lambda$1$0$1$0$0(mobileOrderRecommendArrivalWindowExpiredOfferModel, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.d
                        public final Object invoke(Object obj) {
                            return MobileOrderArrivalWindowErrorExpiredOfferKt.MobileOrderRecommendArrivalWindowExpiredOffer$lambda$1$0$1$0$0(mobileOrderRecommendArrivalWindowExpiredOfferModel, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN2);
                }
                oa.l(title2, g3.u.c(eVarR4, (Function1) objN2), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA3), 0L, 0, false, 0, 0, (Function1) null, g3VarC3, mVarA3, 0, 0, 65020);
                l3.a(i3.k(aVar, x3.h.h(f2), 0.0f, 2, (Object) null), mVarA3, 6);
                String subTitle2 = mobileOrderRecommendArrivalWindowExpiredOfferModel.getSubTitle();
                g3 g3VarC4 = g3.c(nq.b.r(), 0L, x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777213, (Object) null);
                int iA4 = aVar6.a();
                androidx.compose.ui.e eVarR5 = p2.r(aVar, x3.h.h(f2), 0.0f, x3.h.h(f2), 0.0f, 10, (Object) null);
                if (i5 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objN3 = mVarA3.N();
                if (z3) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.e
                        public final Object invoke(Object obj) {
                            return MobileOrderArrivalWindowErrorExpiredOfferKt.MobileOrderRecommendArrivalWindowExpiredOffer$lambda$1$0$1$1$0(mobileOrderRecommendArrivalWindowExpiredOfferModel, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.e
                        public final Object invoke(Object obj) {
                            return MobileOrderArrivalWindowErrorExpiredOfferKt.MobileOrderRecommendArrivalWindowExpiredOffer$lambda$1$0$1$1$0(mobileOrderRecommendArrivalWindowExpiredOfferModel, (g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN3);
                }
                mobileOrderRecommendArrivalWindowExpiredOfferModel2 = mobileOrderRecommendArrivalWindowExpiredOfferModel;
                oa.l(subTitle2, g3.u.c(eVarR5, (Function1) objN3), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA4), 0L, 0, false, 0, 0, (Function1) null, g3VarC4, mVarA3, 0, 0, 65020);
                mVarA3.i();
                l3.a(androidx.compose.foundation.layout.f0.c(g0Var, aVar, 1.0f, false, 2, (Object) null), mVarA3, 0);
                androidx.compose.ui.e eVarR6 = p2.r(i3.i(i3.h(aVar, 0.0f, 1, (Object) null), x3.h.h(44)), x3.h.h(f2), 0.0f, x3.h.h(f2), 0.0f, 10, (Object) null);
                String primaryButtonText2 = mobileOrderRecommendArrivalWindowExpiredOfferModel2.getPrimaryButtonText();
                if ((i4 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | (i5 == 4);
                objN4 = mVarA3.N();
                if (z5) {
                    function3 = function5;
                    objN4 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.f
                        public final Object invoke() {
                            return MobileOrderArrivalWindowErrorExpiredOfferKt.MobileOrderRecommendArrivalWindowExpiredOffer$lambda$1$0$2$0(function3, mobileOrderRecommendArrivalWindowExpiredOfferModel2);
                        }
                    };
                    mVarA3.G(objN4);
                } else {
                    function3 = function5;
                    objN4 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.f
                        public final Object invoke() {
                            return MobileOrderArrivalWindowErrorExpiredOfferKt.MobileOrderRecommendArrivalWindowExpiredOffer$lambda$1$0$2$0(function3, mobileOrderRecommendArrivalWindowExpiredOfferModel2);
                        }
                    };
                    mVarA3.G(objN4);
                }
                fq.r.c(eVarR6, (s2) null, primaryButtonText2, 0L, (Function0) objN4, false, false, (g3) null, mVarA3, 6, 234);
                mVarA3 = mVarA3;
                l3.a(i3.r(aVar, x3.h.h(f2)), mVarA3, 6);
                Unit unit2 = Unit.INSTANCE;
                mVarA3.q();
            }
            mVarA3.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mobileOrderRecommendArrivalWindowExpiredOfferModel2 = mobileOrderRecommendArrivalWindowExpiredOfferModel;
            mVarA3.n();
            function3 = function2;
        }
        w3VarC = mVarA3.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.g
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderArrivalWindowErrorExpiredOfferKt.MobileOrderRecommendArrivalWindowExpiredOffer$lambda$2(mobileOrderRecommendArrivalWindowExpiredOfferModel2, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowExpiredOffer$lambda$0$0(String str) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowExpiredOffer$lambda$1$0$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowExpiredOffer$lambda$1$0$1$0$0(MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, StringExtKt.removeSpecialCharacters(mobileOrderRecommendArrivalWindowExpiredOfferModel.getTitle()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowExpiredOffer$lambda$1$0$1$1$0(MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, StringExtKt.removeSpecialCharacters(mobileOrderRecommendArrivalWindowExpiredOfferModel.getSubTitle()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowExpiredOffer$lambda$1$0$2$0(Function1 function1, MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel) {
        function1.invoke(mobileOrderRecommendArrivalWindowExpiredOfferModel.getSubTitle());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowExpiredOffer$lambda$2(MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel, Function1 function1, int i, int i2, n1.m mVar, int i3) {
        MobileOrderRecommendArrivalWindowExpiredOffer(mobileOrderRecommendArrivalWindowExpiredOfferModel, function1, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MobileOrderRecommendArrivalWindowExpiredOfferPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(404298403);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(404298403, i, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowExpiredOfferPreview (MobileOrderArrivalWindowErrorExpiredOffer.kt:106)");
            }
            MobileOrderRecommendArrivalWindowExpiredOffer(new MobileOrderRecommendArrivalWindowExpiredOfferModel("Sorry!", "The time you selected is no longer available. Please select a new meal time.", "See All Arrival Windows"), null, mVarA, 0, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.a
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderArrivalWindowErrorExpiredOfferKt.MobileOrderRecommendArrivalWindowExpiredOfferPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowExpiredOfferPreview$lambda$0(int i, n1.m mVar, int i2) {
        MobileOrderRecommendArrivalWindowExpiredOfferPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
