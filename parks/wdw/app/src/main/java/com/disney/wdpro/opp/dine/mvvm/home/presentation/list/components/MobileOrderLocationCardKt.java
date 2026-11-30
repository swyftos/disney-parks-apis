package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.x1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStoryError;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStoryModel;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.UseCaseConstantsKt;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.list.MobileOrderHomeListAnalyticsConstantsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a]\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\r\u001a\u000f\u0010\u000f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\r\u001a\u000f\u0010\u0010\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\r\"\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLocationCardModel;", "model", "Lkotlin/Function1;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/k0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onLocationImageClicked", "onLocationCardClicked", "onArrivalWindowClicked", "MobileOrderLocationCard", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLocationCardModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "MobileOrderLocationCardAsapPreview", "(Ln1/m;I)V", "MobileOrderLocationCardAsapWaitTimePreview", "MobileOrderLocationCardScheduleForLaterPreview", "MobileOrderLocationCardClosedPreview", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/e;", "affiliationTagPreview", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/e;", "getAffiliationTagPreview", "()Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/e;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderLocationCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderLocationCard.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLocationCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,251:1\n1282#2,6:252\n1282#2,6:337\n1282#2,6:347\n1282#2,6:353\n1282#2,6:359\n1282#2,6:365\n1282#2,6:371\n1282#2,6:377\n1282#2,6:383\n1282#2,6:389\n1282#2,6:395\n1282#2,6:401\n1282#2,6:407\n1282#2,6:413\n1282#2,6:419\n1282#2,6:425\n87#3:258\n84#3,9:259\n94#3:346\n80#4,6:268\n87#4,3:283\n90#4,2:292\n80#4,6:306\n87#4,3:321\n90#4,2:330\n94#4:335\n94#4:345\n391#5,9:274\n400#5:294\n391#5,9:312\n400#5,3:332\n401#5,2:343\n4360#6,6:286\n4360#6,6:324\n113#7:295\n70#8:296\n67#8,9:297\n77#8:336\n*S KotlinDebug\n*F\n+ 1 MobileOrderLocationCard.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLocationCardKt\n*L\n46#1:252,6\n62#1:337,6\n107#1:347,6\n110#1:353,6\n111#1:359,6\n112#1:365,6\n151#1:371,6\n154#1:377,6\n155#1:383,6\n156#1:389,6\n197#1:395,6\n198#1:401,6\n199#1:407,6\n232#1:413,6\n233#1:419,6\n234#1:425,6\n43#1:258\n43#1:259,9\n43#1:346\n43#1:268,6\n43#1:283,3\n43#1:292,2\n50#1:306,6\n50#1:321,3\n50#1:330,2\n50#1:335\n43#1:345\n43#1:274,9\n43#1:294\n50#1:312,9\n50#1:332,3\n43#1:343,2\n43#1:286,6\n50#1:324,6\n53#1:295\n50#1:296\n50#1:297,9\n50#1:336\n*E\n"})
public final class MobileOrderLocationCardKt {

    @NotNull
    private static final com.disney.wdpro.fnb.commons.compose.ui.components.location.e affiliationTagPreview = new com.disney.wdpro.fnb.commons.compose.ui.components.location.e("CAST MEMBER", UseCaseConstantsKt.AFFILIATION_TAG_DEFAULT_COLOR_SECONDARY, new com.disney.wdpro.fnb.commons.compose.ui.components.location.d.a(com.disney.wdpro.fnb.commons.util.y.n("E38B", FetchHomeLocationsUseCaseImpl.EMPTY_STRING), UseCaseConstantsKt.AFFILIATION_TAG_DEFAULT_COLOR_SECONDARY), UseCaseConstantsKt.AFFILIATION_TAG_DEFAULT_COLOR_PRIMARY, new com.disney.wdpro.fnb.commons.compose.ui.components.location.d.a(com.disney.wdpro.fnb.commons.util.y.n("E0FF", FetchHomeLocationsUseCaseImpl.EMPTY_STRING), UseCaseConstantsKt.AFFILIATION_TAG_DEFAULT_COLOR_PRIMARY));

    public static final void MobileOrderLocationCard(@Nullable androidx.compose.ui.e eVar, @NotNull final MobileOrderLocationCardModel mobileOrderLocationCardModel, @NotNull final Function1<? super com.disney.wdpro.fnb.commons.compose.ui.components.location.k0, Unit> function1, @NotNull final Function1<? super com.disney.wdpro.fnb.commons.compose.ui.components.location.k0, Unit> function2, @NotNull final Function1<? super MobileOrderLocationCardModel, Unit> function3, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(mobileOrderLocationCardModel, "model");
        Intrinsics.checkNotNullParameter(function1, "onLocationImageClicked");
        Intrinsics.checkNotNullParameter(function2, "onLocationCardClicked");
        Intrinsics.checkNotNullParameter(function3, "onArrivalWindowClicked");
        n1.m mVarA = mVar.A(1707500965);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? mVarA.changed(mobileOrderLocationCardModel) : mVarA.P(mobileOrderLocationCardModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.P(function3) ? 16384 : 8192;
        }
        int i5 = i3;
        if (mVarA.e((i5 & 9363) != 9362, i5 & 1)) {
            eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(1707500965, i5, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderLocationCard (MobileOrderLocationCard.kt:41)");
            }
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(eVar3, androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null);
            int i6 = i5 & 112;
            boolean z = ((i5 & 7168) == 2048) | (i6 == 32 || ((i5 & 64) != 0 && mVarA.P(mobileOrderLocationCardModel)));
            Object objN = mVarA.N();
            if (z || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.s0
                    public final Object invoke() {
                        return MobileOrderLocationCardKt.MobileOrderLocationCard$lambda$0$0(function2, mobileOrderLocationCardModel);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(eVarD, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 15, (Object) null);
            androidx.compose.foundation.layout.j.m mVarK = androidx.compose.foundation.layout.j.a.k();
            b2.e.a aVar = b2.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, aVar.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarJ);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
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
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            float f = 16;
            androidx.compose.ui.e eVarR = p2.r(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), x3.h.h(f), x3.h.h(f), x3.h.h(f), 0.0f, 8, (Object) null);
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar.o(), false);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarR);
            Function0 function0A2 = aVar2.a();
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
            z4.b(mVarA3, d0VarI, aVar2.e());
            z4.b(mVarA3, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            com.disney.wdpro.fnb.commons.compose.ui.components.location.j0.j((androidx.compose.ui.e) null, mobileOrderLocationCardModel.getLocationDetailCardModel(), function1, mVarA, (com.disney.wdpro.fnb.commons.compose.ui.components.location.k0.$stable << 3) | (i5 & 896), 1);
            mVarA.i();
            com.disney.wdpro.fnb.commons.compose.ui.components.location.z arrivalWindowsModel = mobileOrderLocationCardModel.getArrivalWindowsModel();
            boolean z2 = ((57344 & i5) == 16384) | (i6 == 32 || ((i5 & 64) != 0 && mVarA.P(mobileOrderLocationCardModel)));
            Object objN2 = mVarA.N();
            if (z2 || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.d1
                    public final Object invoke(Object obj) {
                        return MobileOrderLocationCardKt.MobileOrderLocationCard$lambda$1$1$0(function3, mobileOrderLocationCardModel, (com.disney.wdpro.fnb.commons.compose.ui.components.location.z) obj);
                    }
                };
                mVarA.G(objN2);
            }
            com.disney.wdpro.fnb.commons.compose.ui.components.location.y.j((androidx.compose.ui.e) null, arrivalWindowsModel, (Function1) objN2, mVarA, com.disney.wdpro.fnb.commons.compose.ui.components.location.z.$stable << 3, 1);
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            final androidx.compose.ui.e eVar4 = eVar3;
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.f1
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderLocationCardKt.MobileOrderLocationCard$lambda$2(eVar4, mobileOrderLocationCardModel, function1, function2, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationCard$lambda$0$0(Function1 function1, MobileOrderLocationCardModel mobileOrderLocationCardModel) {
        function1.invoke(mobileOrderLocationCardModel.getLocationDetailCardModel());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationCard$lambda$1$1$0(Function1 function1, MobileOrderLocationCardModel mobileOrderLocationCardModel, com.disney.wdpro.fnb.commons.compose.ui.components.location.z zVar) {
        Intrinsics.checkNotNullParameter(zVar, "it");
        function1.invoke(mobileOrderLocationCardModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationCard$lambda$2(androidx.compose.ui.e eVar, MobileOrderLocationCardModel mobileOrderLocationCardModel, Function1 function1, Function1 function2, Function1 function3, int i, int i2, n1.m mVar, int i3) {
        MobileOrderLocationCard(eVar, mobileOrderLocationCardModel, function1, function2, function3, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MobileOrderLocationCardAsapPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1949881382);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1949881382, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderLocationCardAsapPreview (MobileOrderLocationCard.kt:73)");
            }
            com.disney.wdpro.fnb.commons.compose.ui.components.location.k0 k0Var = new com.disney.wdpro.fnb.commons.compose.ui.components.location.k0("1", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, com.disney.wdpro.fnb.commons.d.mickeydefault, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Friar's Nork", "FantasyLand", new com.disney.wdpro.fnb.commons.compose.ui.components.location.l0.a(57979, "Next Arrival: ", MobileOrderHomeListAnalyticsConstantsKt.NOW), new LocationMediaStoryModel(CollectionsKt.emptyList(), new LocationMediaStoryError("E240", "We’re sorry, but something went wrong."), FetchHomeLocationsUseCaseImpl.EMPTY_STRING, 5), affiliationTagPreview);
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.u0
                    public final Object invoke(Object obj) {
                        return MobileOrderLocationCardKt.MobileOrderLocationCardAsapPreview$lambda$0$0((String) obj);
                    }
                };
                mVarA.G(objN);
            }
            MobileOrderLocationCardModel mobileOrderLocationCardModel = new MobileOrderLocationCardModel(k0Var, new com.disney.wdpro.fnb.commons.compose.ui.components.location.z.b(FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, 57856, (Function1) objN, "10 mi", "Begin Order"));
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.v0
                    public final Object invoke(Object obj) {
                        return MobileOrderLocationCardKt.MobileOrderLocationCardAsapPreview$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.location.k0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            Function1 function1 = (Function1) objN2;
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.w0
                    public final Object invoke(Object obj) {
                        return MobileOrderLocationCardKt.MobileOrderLocationCardAsapPreview$lambda$2$0((com.disney.wdpro.fnb.commons.compose.ui.components.location.k0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            Function1 function2 = (Function1) objN3;
            Object objN4 = mVarA.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.x0
                    public final Object invoke(Object obj) {
                        return MobileOrderLocationCardKt.MobileOrderLocationCardAsapPreview$lambda$3$0((MobileOrderLocationCardModel) obj);
                    }
                };
                mVarA.G(objN4);
            }
            MobileOrderLocationCard(null, mobileOrderLocationCardModel, function1, function2, (Function1) objN4, mVarA, ((com.disney.wdpro.fnb.commons.compose.ui.components.location.k0.$stable | com.disney.wdpro.fnb.commons.compose.ui.components.location.z.$stable) << 3) | 28032, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.y0
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderLocationCardKt.MobileOrderLocationCardAsapPreview$lambda$4(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationCardAsapPreview$lambda$0$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationCardAsapPreview$lambda$1$0(com.disney.wdpro.fnb.commons.compose.ui.components.location.k0 k0Var) {
        Intrinsics.checkNotNullParameter(k0Var, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationCardAsapPreview$lambda$2$0(com.disney.wdpro.fnb.commons.compose.ui.components.location.k0 k0Var) {
        Intrinsics.checkNotNullParameter(k0Var, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationCardAsapPreview$lambda$3$0(MobileOrderLocationCardModel mobileOrderLocationCardModel) {
        Intrinsics.checkNotNullParameter(mobileOrderLocationCardModel, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationCardAsapPreview$lambda$4(int i, n1.m mVar, int i2) {
        MobileOrderLocationCardAsapPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MobileOrderLocationCardAsapWaitTimePreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-611963556);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-611963556, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderLocationCardAsapWaitTimePreview (MobileOrderLocationCard.kt:117)");
            }
            com.disney.wdpro.fnb.commons.compose.ui.components.location.k0 k0Var = new com.disney.wdpro.fnb.commons.compose.ui.components.location.k0("1", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, com.disney.wdpro.fnb.commons.d.mickeydefault, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Friar's Nork", "FantasyLand", new com.disney.wdpro.fnb.commons.compose.ui.components.location.l0.a(57979, "Next Arrival: ", "30 - 60 Mins"), new LocationMediaStoryModel(CollectionsKt.emptyList(), new LocationMediaStoryError("E240", "We’re sorry, but something went wrong."), FetchHomeLocationsUseCaseImpl.EMPTY_STRING, 5), affiliationTagPreview);
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.z0
                    public final Object invoke(Object obj) {
                        return MobileOrderLocationCardKt.MobileOrderLocationCardAsapWaitTimePreview$lambda$0$0((String) obj);
                    }
                };
                mVarA.G(objN);
            }
            MobileOrderLocationCardModel mobileOrderLocationCardModel = new MobileOrderLocationCardModel(k0Var, new com.disney.wdpro.fnb.commons.compose.ui.components.location.z.b(FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, 57856, (Function1) objN, "300 ft", "Begin Order"));
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.a1
                    public final Object invoke(Object obj) {
                        return MobileOrderLocationCardKt.MobileOrderLocationCardAsapWaitTimePreview$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.location.k0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            Function1 function1 = (Function1) objN2;
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.b1
                    public final Object invoke(Object obj) {
                        return MobileOrderLocationCardKt.MobileOrderLocationCardAsapWaitTimePreview$lambda$2$0((com.disney.wdpro.fnb.commons.compose.ui.components.location.k0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            Function1 function2 = (Function1) objN3;
            Object objN4 = mVarA.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.c1
                    public final Object invoke(Object obj) {
                        return MobileOrderLocationCardKt.MobileOrderLocationCardAsapWaitTimePreview$lambda$3$0((MobileOrderLocationCardModel) obj);
                    }
                };
                mVarA.G(objN4);
            }
            MobileOrderLocationCard(null, mobileOrderLocationCardModel, function1, function2, (Function1) objN4, mVarA, ((com.disney.wdpro.fnb.commons.compose.ui.components.location.k0.$stable | com.disney.wdpro.fnb.commons.compose.ui.components.location.z.$stable) << 3) | 28032, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.e1
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderLocationCardKt.MobileOrderLocationCardAsapWaitTimePreview$lambda$4(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationCardAsapWaitTimePreview$lambda$0$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationCardAsapWaitTimePreview$lambda$1$0(com.disney.wdpro.fnb.commons.compose.ui.components.location.k0 k0Var) {
        Intrinsics.checkNotNullParameter(k0Var, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationCardAsapWaitTimePreview$lambda$2$0(com.disney.wdpro.fnb.commons.compose.ui.components.location.k0 k0Var) {
        Intrinsics.checkNotNullParameter(k0Var, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationCardAsapWaitTimePreview$lambda$3$0(MobileOrderLocationCardModel mobileOrderLocationCardModel) {
        Intrinsics.checkNotNullParameter(mobileOrderLocationCardModel, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationCardAsapWaitTimePreview$lambda$4(int i, n1.m mVar, int i2) {
        MobileOrderLocationCardAsapWaitTimePreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MobileOrderLocationCardClosedPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(176382949);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(176382949, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderLocationCardClosedPreview (MobileOrderLocationCard.kt:204)");
            }
            MobileOrderLocationCardModel mobileOrderLocationCardModel = new MobileOrderLocationCardModel(new com.disney.wdpro.fnb.commons.compose.ui.components.location.k0("1", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, com.disney.wdpro.fnb.commons.d.mickeydefault, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Friar's Nork", "FantasyLand", new com.disney.wdpro.fnb.commons.compose.ui.components.location.l0.b("Closed"), new LocationMediaStoryModel(CollectionsKt.emptyList(), new LocationMediaStoryError("E240", "We’re sorry, but something went wrong."), FetchHomeLocationsUseCaseImpl.EMPTY_STRING, 5), affiliationTagPreview), new com.disney.wdpro.fnb.commons.compose.ui.components.location.z.e(57482, "No mobile order arrival windows available"));
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.k1
                    public final Object invoke(Object obj) {
                        return MobileOrderLocationCardKt.MobileOrderLocationCardClosedPreview$lambda$0$0((com.disney.wdpro.fnb.commons.compose.ui.components.location.k0) obj);
                    }
                };
                mVarA.G(objN);
            }
            Function1 function1 = (Function1) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.l1
                    public final Object invoke(Object obj) {
                        return MobileOrderLocationCardKt.MobileOrderLocationCardClosedPreview$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.location.k0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            Function1 function2 = (Function1) objN2;
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m1
                    public final Object invoke(Object obj) {
                        return MobileOrderLocationCardKt.MobileOrderLocationCardClosedPreview$lambda$2$0((MobileOrderLocationCardModel) obj);
                    }
                };
                mVarA.G(objN3);
            }
            MobileOrderLocationCard(null, mobileOrderLocationCardModel, function1, function2, (Function1) objN3, mVarA, ((com.disney.wdpro.fnb.commons.compose.ui.components.location.k0.$stable | com.disney.wdpro.fnb.commons.compose.ui.components.location.z.$stable) << 3) | 28032, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.t0
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderLocationCardKt.MobileOrderLocationCardClosedPreview$lambda$3(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationCardClosedPreview$lambda$0$0(com.disney.wdpro.fnb.commons.compose.ui.components.location.k0 k0Var) {
        Intrinsics.checkNotNullParameter(k0Var, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationCardClosedPreview$lambda$1$0(com.disney.wdpro.fnb.commons.compose.ui.components.location.k0 k0Var) {
        Intrinsics.checkNotNullParameter(k0Var, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationCardClosedPreview$lambda$2$0(MobileOrderLocationCardModel mobileOrderLocationCardModel) {
        Intrinsics.checkNotNullParameter(mobileOrderLocationCardModel, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationCardClosedPreview$lambda$3(int i, n1.m mVar, int i2) {
        MobileOrderLocationCardClosedPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MobileOrderLocationCardScheduleForLaterPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-2138900941);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2138900941, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderLocationCardScheduleForLaterPreview (MobileOrderLocationCard.kt:161)");
            }
            MobileOrderLocationCardModel mobileOrderLocationCardModel = new MobileOrderLocationCardModel(new com.disney.wdpro.fnb.commons.compose.ui.components.location.k0("1", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, com.disney.wdpro.fnb.commons.d.mickeydefault, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Friar's Nork", "FantasyLand", new com.disney.wdpro.fnb.commons.compose.ui.components.location.l0.d("Open:", "10:20 AM - 10:00 PM"), new LocationMediaStoryModel(CollectionsKt.emptyList(), new LocationMediaStoryError("E240", "We’re sorry, but something went wrong."), FetchHomeLocationsUseCaseImpl.EMPTY_STRING, 5), affiliationTagPreview), new com.disney.wdpro.fnb.commons.compose.ui.components.location.z.c("1234", MapsKt.mapOf(new Pair[]{TuplesKt.to("offerId1", new Pair("11:45 AM - 12:15 PM", "2022-11-11T01:35:00-05:00")), TuplesKt.to("offerId2", new Pair("12:15 PM - 12:30 PM", "2022-11-11T01:35:00-05:00")), TuplesKt.to("offerId3", new Pair("12:30 PM - 12:45 PM", "2022-11-11T01:35:00-05:00")), TuplesKt.to("offerId4", new Pair("12:45 PM - 1:00 PM", "2022-11-11T01:35:00-05:00"))}), (String) null, 4, (DefaultConstructorMarker) null));
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.g1
                    public final Object invoke(Object obj) {
                        return MobileOrderLocationCardKt.MobileOrderLocationCardScheduleForLaterPreview$lambda$0$0((com.disney.wdpro.fnb.commons.compose.ui.components.location.k0) obj);
                    }
                };
                mVarA.G(objN);
            }
            Function1 function1 = (Function1) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.h1
                    public final Object invoke(Object obj) {
                        return MobileOrderLocationCardKt.MobileOrderLocationCardScheduleForLaterPreview$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.location.k0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            Function1 function2 = (Function1) objN2;
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.i1
                    public final Object invoke(Object obj) {
                        return MobileOrderLocationCardKt.MobileOrderLocationCardScheduleForLaterPreview$lambda$2$0((MobileOrderLocationCardModel) obj);
                    }
                };
                mVarA.G(objN3);
            }
            MobileOrderLocationCard(null, mobileOrderLocationCardModel, function1, function2, (Function1) objN3, mVarA, ((com.disney.wdpro.fnb.commons.compose.ui.components.location.k0.$stable | com.disney.wdpro.fnb.commons.compose.ui.components.location.z.$stable) << 3) | 28032, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.j1
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderLocationCardKt.MobileOrderLocationCardScheduleForLaterPreview$lambda$3(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationCardScheduleForLaterPreview$lambda$0$0(com.disney.wdpro.fnb.commons.compose.ui.components.location.k0 k0Var) {
        Intrinsics.checkNotNullParameter(k0Var, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationCardScheduleForLaterPreview$lambda$1$0(com.disney.wdpro.fnb.commons.compose.ui.components.location.k0 k0Var) {
        Intrinsics.checkNotNullParameter(k0Var, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationCardScheduleForLaterPreview$lambda$2$0(MobileOrderLocationCardModel mobileOrderLocationCardModel) {
        Intrinsics.checkNotNullParameter(mobileOrderLocationCardModel, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLocationCardScheduleForLaterPreview$lambda$3(int i, n1.m mVar, int i2) {
        MobileOrderLocationCardScheduleForLaterPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    @NotNull
    public static final com.disney.wdpro.fnb.commons.compose.ui.components.location.e getAffiliationTagPreview() {
        return affiliationTagPreview;
    }
}
