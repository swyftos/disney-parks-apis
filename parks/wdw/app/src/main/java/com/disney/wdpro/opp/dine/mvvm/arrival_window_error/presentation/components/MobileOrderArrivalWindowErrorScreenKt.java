package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components;

import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.graphics.x1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.core.components.MobileOrderLoadingScreenKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u001aa\u0010\r\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\t0\b2\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0011\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0010\u001a\u000f\u0010\u0012\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "loading", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/n;", "locationBannerModel", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferModel;", "newOfferModel", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowExpiredOfferModel;", "expiredOfferModel", "Lkotlin/Function1;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onSelectOffer", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onCancel", "MobileOrderRecommendArrivalWindowScreen", "(ZLcom/disney/wdpro/fnb/commons/compose/ui/components/location/n;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferModel;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowExpiredOfferModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "MobileOrderRecommendArrivalWindowScreenNewOfferPreview", "(Ln1/m;I)V", "MobileOrderRecommendArrivalWindowScreenExpiredOfferPreview", "MobileOrderRecommendArrivalWindowScreenLocationBannerOnly", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderArrivalWindowErrorScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderArrivalWindowErrorScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderArrivalWindowErrorScreenKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,153:1\n87#2:154\n84#2,9:155\n87#2,6:191\n94#2:239\n94#2:243\n80#3,6:164\n87#3,3:179\n90#3,2:188\n80#3,6:197\n87#3,3:212\n90#3,2:221\n94#3:238\n94#3:242\n391#4,9:170\n400#4:190\n391#4,9:203\n400#4:223\n401#4,2:236\n401#4,2:240\n4360#5,6:182\n4360#5,6:215\n1282#6,6:224\n1282#6,6:230\n1282#6,6:244\n1282#6,6:250\n1282#6,6:256\n1282#6,6:262\n1282#6,6:268\n1282#6,6:274\n*S KotlinDebug\n*F\n+ 1 MobileOrderArrivalWindowErrorScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderArrivalWindowErrorScreenKt\n*L\n34#1:154\n34#1:155,9\n46#1:191,6\n46#1:239\n34#1:243\n34#1:164,6\n34#1:179,3\n34#1:188,2\n46#1:197,6\n46#1:212,3\n46#1:221,2\n46#1:238\n34#1:242\n34#1:170,9\n34#1:190\n46#1:203,9\n46#1:223\n46#1:236,2\n34#1:240,2\n34#1:182,6\n46#1:215,6\n53#1:224,6\n54#1:230,6\n109#1:244,6\n110#1:250,6\n131#1:256,6\n132#1:262,6\n149#1:268,6\n150#1:274,6\n*E\n"})
public final class MobileOrderArrivalWindowErrorScreenKt {
    public static final void MobileOrderRecommendArrivalWindowScreen(final boolean z, @Nullable final com.disney.wdpro.fnb.commons.compose.ui.components.location.n nVar, @Nullable final MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, @Nullable final MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel, @NotNull final Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function1, @NotNull final Function1<? super String, Unit> function2, @Nullable n1.m mVar, final int i) {
        int i2;
        int i3;
        i4 i4Var;
        Intrinsics.checkNotNullParameter(function1, "onSelectOffer");
        Intrinsics.checkNotNullParameter(function2, "onCancel");
        n1.m mVarA = mVar.A(1570208958);
        if ((i & 6) == 0) {
            i2 = (mVarA.t(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? mVarA.changed(nVar) : mVarA.P(nVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(mobileOrderRecommendArrivalWindowNewOfferModel) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.changed(mobileOrderRecommendArrivalWindowExpiredOfferModel) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.P(function2) ? 131072 : 65536;
        }
        if (mVarA.e((74899 & i2) != 74898, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1570208958, i2, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowScreen (MobileOrderArrivalWindowErrorScreen.kt:32)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.graphics.i0.a aVar2 = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.e eVarF = i3.f(androidx.compose.foundation.h.d(aVar, aVar2.k(), (x1) null, 2, (Object) null), 0.0f, 1, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.a aVar3 = b2.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, aVar3.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarF);
            z2.g.a aVar4 = z2.g.k0;
            Function0 function0A = aVar4.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar4.e());
            z4.b(mVarA2, i0VarF, aVar4.g());
            Function2 function2B = aVar4.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar4.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            if (z) {
                mVarA.s(2025721128);
                MobileOrderLoadingScreenKt.m88MobileOrderLoadingScreenIv8Zu3U(0L, mVarA, 0, 1);
                mVarA.q();
            } else {
                mVarA.s(2025824699);
                if (nVar == null) {
                    mVarA.s(2025811523);
                } else {
                    mVarA.s(2025811524);
                    com.disney.wdpro.fnb.commons.compose.ui.components.location.m.f(nVar, mVarA, com.disney.wdpro.fnb.commons.compose.ui.components.location.n.$stable);
                    Unit unit = Unit.INSTANCE;
                }
                mVarA.q();
                androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(aVar, aVar2.k(), (x1) null, 2, (Object) null);
                x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(jVar.e(), aVar3.g(), mVarA, 54);
                int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
                n1.i0 i0VarF2 = mVarA.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarD);
                Function0 function0A2 = aVar4.a();
                if (mVarA.B() == null) {
                    n1.h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A2);
                } else {
                    mVarA.g();
                }
                n1.m mVarA3 = z4.a(mVarA);
                z4.b(mVarA3, d0VarA2, aVar4.e());
                z4.b(mVarA3, i0VarF2, aVar4.g());
                Function2 function2B2 = aVar4.b();
                if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                    mVarA3.G(Integer.valueOf(iHashCode2));
                    mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA3, eVarE2, aVar4.f());
                Object objN = mVarA.N();
                n1.m.a aVar5 = n1.m.a;
                if (objN == aVar5.a()) {
                    i3 = 2;
                    i4Var = null;
                    objN = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                    mVarA.G(objN);
                } else {
                    i3 = 2;
                    i4Var = null;
                }
                b2 b2Var = (b2) objN;
                Object objN2 = mVarA.N();
                if (objN2 == aVar5.a()) {
                    objN2 = j4.i(Boolean.FALSE, i4Var, i3, i4Var);
                    mVarA.G(objN2);
                }
                b2 b2Var2 = (b2) objN2;
                b2Var.setValue(Boolean.valueOf(mobileOrderRecommendArrivalWindowNewOfferModel != null));
                b2Var2.setValue(Boolean.valueOf(mobileOrderRecommendArrivalWindowNewOfferModel == null && mobileOrderRecommendArrivalWindowExpiredOfferModel != null));
                z.d.e(g0Var, ((Boolean) b2Var.getValue()).booleanValue(), (androidx.compose.ui.e) null, androidx.compose.animation.f.o((a0.h0) null, 0.0f, 3, (Object) null), androidx.compose.animation.f.q((a0.h0) null, 0.0f, 3, (Object) null), (String) null, v1.v.e(137484886, true, new Function3() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.m
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MobileOrderArrivalWindowErrorScreenKt.MobileOrderRecommendArrivalWindowScreen$lambda$0$1$2(mobileOrderRecommendArrivalWindowNewOfferModel, function1, function2, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, 1600518, 18);
                z.d.e(g0Var, ((Boolean) b2Var2.getValue()).booleanValue(), (androidx.compose.ui.e) null, androidx.compose.animation.f.o((a0.h0) null, 0.0f, 3, (Object) null), androidx.compose.animation.f.q((a0.h0) null, 0.0f, 3, (Object) null), (String) null, v1.v.e(1763237887, true, new Function3() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.n
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MobileOrderArrivalWindowErrorScreenKt.MobileOrderRecommendArrivalWindowScreen$lambda$0$1$3(mobileOrderRecommendArrivalWindowExpiredOfferModel, function2, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, 1600518, 18);
                mVarA.i();
                mVarA.q();
            }
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.o
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderArrivalWindowErrorScreenKt.MobileOrderRecommendArrivalWindowScreen$lambda$1(z, nVar, mobileOrderRecommendArrivalWindowNewOfferModel, mobileOrderRecommendArrivalWindowExpiredOfferModel, function1, function2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowScreen$lambda$0$1$2(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, Function1 function1, Function1 function2, z.e eVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (n1.w.P()) {
            n1.w.Y(137484886, i, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowScreen.<anonymous>.<anonymous>.<anonymous> (MobileOrderArrivalWindowErrorScreen.kt:63)");
        }
        if (mobileOrderRecommendArrivalWindowNewOfferModel == null) {
            mVar.s(-1586516235);
            mVar.q();
        } else {
            mVar.s(-1586516234);
            MobileOrderRecommendArrivalWindowNewOfferKt.MobileOrderRecommendArrivalWindowNewOffer(mobileOrderRecommendArrivalWindowNewOfferModel, function1, function2, mVar, 0, 0);
            mVar.q();
        }
        if (n1.w.P()) {
            n1.w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowScreen$lambda$0$1$3(MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel, Function1 function1, z.e eVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (n1.w.P()) {
            n1.w.Y(1763237887, i, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowScreen.<anonymous>.<anonymous>.<anonymous> (MobileOrderArrivalWindowErrorScreen.kt:77)");
        }
        MobileOrderArrivalWindowErrorExpiredOfferKt.MobileOrderRecommendArrivalWindowExpiredOffer(mobileOrderRecommendArrivalWindowExpiredOfferModel, function1, mVar, 0, 0);
        if (n1.w.P()) {
            n1.w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowScreen$lambda$1(boolean z, com.disney.wdpro.fnb.commons.compose.ui.components.location.n nVar, MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel, Function1 function1, Function1 function2, int i, n1.m mVar, int i2) {
        MobileOrderRecommendArrivalWindowScreen(z, nVar, mobileOrderRecommendArrivalWindowNewOfferModel, mobileOrderRecommendArrivalWindowExpiredOfferModel, function1, function2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MobileOrderRecommendArrivalWindowScreenExpiredOfferPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1846324798);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1846324798, i, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowScreenExpiredOfferPreview (MobileOrderArrivalWindowErrorScreen.kt:115)");
            }
            com.disney.wdpro.fnb.commons.compose.ui.components.location.n nVar = new com.disney.wdpro.fnb.commons.compose.ui.components.location.n("Cosmic Ray's Startlight", "Magic Kingdom Park, Tomorrowland", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, true, (com.disney.wdpro.fnb.commons.compose.ui.components.location.o) null, 16, (DefaultConstructorMarker) null);
            MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel = new MobileOrderRecommendArrivalWindowExpiredOfferModel("Sorry", "The time you selected is no longer available. Please select a new meal time.", "Select a New Time");
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.h
                    public final Object invoke(Object obj) {
                        return MobileOrderArrivalWindowErrorScreenKt.MobileOrderRecommendArrivalWindowScreenExpiredOfferPreview$lambda$0$0((MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                    }
                };
                mVarA.G(objN);
            }
            Function1 function1 = (Function1) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.k
                    public final Object invoke(Object obj) {
                        return MobileOrderArrivalWindowErrorScreenKt.MobileOrderRecommendArrivalWindowScreenExpiredOfferPreview$lambda$1$0((String) obj);
                    }
                };
                mVarA.G(objN2);
            }
            MobileOrderRecommendArrivalWindowScreen(false, nVar, null, mobileOrderRecommendArrivalWindowExpiredOfferModel, function1, (Function1) objN2, mVarA, (com.disney.wdpro.fnb.commons.compose.ui.components.location.n.$stable << 3) | 221574);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.l
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderArrivalWindowErrorScreenKt.MobileOrderRecommendArrivalWindowScreenExpiredOfferPreview$lambda$2(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowScreenExpiredOfferPreview$lambda$0$0(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowScreenExpiredOfferPreview$lambda$1$0(String str) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowScreenExpiredOfferPreview$lambda$2(int i, n1.m mVar, int i2) {
        MobileOrderRecommendArrivalWindowScreenExpiredOfferPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MobileOrderRecommendArrivalWindowScreenLocationBannerOnly(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-102452596);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-102452596, i, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowScreenLocationBannerOnly (MobileOrderArrivalWindowErrorScreen.kt:137)");
            }
            com.disney.wdpro.fnb.commons.compose.ui.components.location.n nVar = new com.disney.wdpro.fnb.commons.compose.ui.components.location.n("Cosmic Ray's Startlight", "Magic Kingdom Park, Tomorrowland", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, true, (com.disney.wdpro.fnb.commons.compose.ui.components.location.o) null, 16, (DefaultConstructorMarker) null);
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.p
                    public final Object invoke(Object obj) {
                        return MobileOrderArrivalWindowErrorScreenKt.MobileOrderRecommendArrivalWindowScreenLocationBannerOnly$lambda$0$0((MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                    }
                };
                mVarA.G(objN);
            }
            Function1 function1 = (Function1) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.q
                    public final Object invoke(Object obj) {
                        return MobileOrderArrivalWindowErrorScreenKt.MobileOrderRecommendArrivalWindowScreenLocationBannerOnly$lambda$1$0((String) obj);
                    }
                };
                mVarA.G(objN2);
            }
            MobileOrderRecommendArrivalWindowScreen(false, nVar, null, null, function1, (Function1) objN2, mVarA, (com.disney.wdpro.fnb.commons.compose.ui.components.location.n.$stable << 3) | 224646);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.r
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderArrivalWindowErrorScreenKt.MobileOrderRecommendArrivalWindowScreenLocationBannerOnly$lambda$2(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowScreenLocationBannerOnly$lambda$0$0(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowScreenLocationBannerOnly$lambda$1$0(String str) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowScreenLocationBannerOnly$lambda$2(int i, n1.m mVar, int i2) {
        MobileOrderRecommendArrivalWindowScreenLocationBannerOnly(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MobileOrderRecommendArrivalWindowScreenNewOfferPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1030120067);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1030120067, i, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowScreenNewOfferPreview (MobileOrderArrivalWindowErrorScreen.kt:89)");
            }
            com.disney.wdpro.fnb.commons.compose.ui.components.location.n nVar = new com.disney.wdpro.fnb.commons.compose.ui.components.location.n("Cosmic Ray's Startlight", "Magic Kingdom Park, Tomorrowland", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, true, (com.disney.wdpro.fnb.commons.compose.ui.components.location.o) null, 16, (DefaultConstructorMarker) null);
            MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel = new MobileOrderRecommendArrivalWindowNewOfferModel("Oops!", "2:15 PM - 2:45 PM is no longer available", "2:40 PM - 3:10 PM", "We've held the next available time for you. Would you like to continue?", "Select this Time", "Choose a Different Time", 1000L);
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.s
                    public final Object invoke(Object obj) {
                        return MobileOrderArrivalWindowErrorScreenKt.MobileOrderRecommendArrivalWindowScreenNewOfferPreview$lambda$0$0((MobileOrderRecommendArrivalWindowNewOfferModel) obj);
                    }
                };
                mVarA.G(objN);
            }
            Function1 function1 = (Function1) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.i
                    public final Object invoke(Object obj) {
                        return MobileOrderArrivalWindowErrorScreenKt.MobileOrderRecommendArrivalWindowScreenNewOfferPreview$lambda$1$0((String) obj);
                    }
                };
                mVarA.G(objN2);
            }
            MobileOrderRecommendArrivalWindowScreen(false, nVar, mobileOrderRecommendArrivalWindowNewOfferModel, null, function1, (Function1) objN2, mVarA, (com.disney.wdpro.fnb.commons.compose.ui.components.location.n.$stable << 3) | 224262);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.j
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderArrivalWindowErrorScreenKt.MobileOrderRecommendArrivalWindowScreenNewOfferPreview$lambda$2(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowScreenNewOfferPreview$lambda$0$0(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowScreenNewOfferPreview$lambda$1$0(String str) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderRecommendArrivalWindowScreenNewOfferPreview$lambda$2(int i, n1.m mVar, int i2) {
        MobileOrderRecommendArrivalWindowScreenNewOfferPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
