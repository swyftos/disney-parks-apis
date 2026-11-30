package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.v1;
import c1.oa;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStoryError;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStoryModel;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import j3.g3;
import java.util.List;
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

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u008f\u0001\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\f2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00072\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0013\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lop/n;", "headerModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLocationCardModel;", "locations", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "noLocationsMessage", "Lkotlin/Function2;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/k0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onLocationImageClicked", "Lkotlin/Function1;", "onLocationCardClicked", "onArrivalWindowClicked", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onSectionClicked", "MobileOrderListSection", "(Lop/n;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "MobileOrderListSectionPreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderListSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderListSection.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListSectionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,153:1\n1282#2,6:154\n1282#2,6:160\n1282#2,6:166\n1282#2,6:172\n1282#2,6:178\n1282#2,6:224\n1282#2,6:230\n1282#2,6:238\n87#3:184\n83#3,10:185\n94#3:247\n80#4,6:195\n87#4,3:210\n90#4,2:219\n94#4:246\n391#5,9:201\n400#5:221\n401#5,2:244\n4360#6,6:213\n1878#7,2:222\n1880#7:236\n113#8:237\n*S KotlinDebug\n*F\n+ 1 MobileOrderListSection.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListSectionKt\n*L\n58#1:154,6\n147#1:160,6\n148#1:166,6\n149#1:172,6\n151#1:178,6\n70#1:224,6\n74#1:230,6\n92#1:238,6\n62#1:184\n62#1:185,10\n62#1:247\n62#1:195,6\n62#1:210,3\n62#1:219,2\n62#1:246\n62#1:201,9\n62#1:221\n62#1:244,2\n62#1:213,6\n64#1:222,2\n64#1:236\n91#1:237\n*E\n"})
public final class MobileOrderListSectionKt {
    public static final void MobileOrderListSection(@NotNull final op.n nVar, @NotNull final List<MobileOrderLocationCardModel> list, @NotNull final String str, @NotNull final Function2<? super com.disney.wdpro.fnb.commons.compose.ui.components.location.k0, ? super Integer, Unit> function2, @NotNull final Function1<? super com.disney.wdpro.fnb.commons.compose.ui.components.location.k0, Unit> function1, @NotNull final Function2<? super MobileOrderLocationCardModel, ? super Integer, Unit> function3, @NotNull final Function2<? super op.n, ? super Boolean, Unit> function4, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(nVar, "headerModel");
        Intrinsics.checkNotNullParameter(list, "locations");
        Intrinsics.checkNotNullParameter(str, "noLocationsMessage");
        Intrinsics.checkNotNullParameter(function2, "onLocationImageClicked");
        Intrinsics.checkNotNullParameter(function1, "onLocationCardClicked");
        Intrinsics.checkNotNullParameter(function3, "onArrivalWindowClicked");
        Intrinsics.checkNotNullParameter(function4, "onSectionClicked");
        n1.m mVarA = mVar.A(1198127633);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? mVarA.changed(nVar) : mVarA.P(nVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.P(function3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= mVarA.P(function4) ? 1048576 : 524288;
        }
        if (mVarA.e((599187 & i2) != 599186, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1198127633, i2, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListSection (MobileOrderListSection.kt:46)");
            }
            op.n nVar2 = new op.n(nVar.e(), nVar.a(), nVar.g(), nVar.f(), (Integer) null, (androidx.compose.ui.graphics.i0) null, nVar.d(), nVar.b(), 48, (DefaultConstructorMarker) null);
            boolean z = (3670016 & i2) == 1048576;
            Object objN = mVarA.N();
            if (z || objN == n1.m.a.a()) {
                objN = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.q0
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderListSectionKt.MobileOrderListSection$lambda$0$0(function4, (op.n) obj, ((Boolean) obj2).booleanValue());
                    }
                };
                mVarA.G(objN);
            }
            op.m.m((androidx.compose.ui.e) null, nVar2, (Function2) objN, v1.v.e(-339949784, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.r0
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderListSectionKt.MobileOrderListSection$lambda$1(list, str, function2, function1, function3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, (op.n.$stable << 3) | 3072, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.i0
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderListSectionKt.MobileOrderListSection$lambda$2(nVar, list, str, function2, function1, function3, function4, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderListSection$lambda$0$0(Function2 function2, op.n nVar, boolean z) {
        Intrinsics.checkNotNullParameter(nVar, "model");
        function2.invoke(nVar, Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderListSection$lambda$1(List list, final String str, final Function2 function2, Function1 function1, final Function2 function3, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-339949784, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListSection.<anonymous> (MobileOrderListSection.kt:61)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.foundation.layout.j.m mVarK = androidx.compose.foundation.layout.j.a.k();
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, aVar2.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            List list2 = list;
            if (list2.isEmpty()) {
                mVar.s(-849503859);
                androidx.compose.ui.e eVarN = p2.n(g0Var.b(i3.h(aVar, 0.0f, 1, (Object) null), aVar2.g()), x3.h.h(16));
                boolean zChanged = mVar.changed(str);
                Object objN = mVar.N();
                if (zChanged || objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.k0
                        public final Object invoke(Object obj) {
                            return MobileOrderListSectionKt.MobileOrderListSection$lambda$1$0$1$0(str, (g3.g0) obj);
                        }
                    };
                    mVar.G(objN);
                }
                oa.l(str, g3.u.e(eVarN, true, (Function1) objN), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.c(xp.b.m(), xp.a.q(), 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, u3.j.b.a(), 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16744446, (Object) null), mVar, 0, 0, 65532);
                mVar.q();
            } else {
                mVar.s(-850534454);
                final int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    MobileOrderLocationCardModel mobileOrderLocationCardModel = (MobileOrderLocationCardModel) obj;
                    MobileOrderLocationCardModel mobileOrderLocationCardModel2 = new MobileOrderLocationCardModel(mobileOrderLocationCardModel.getLocationDetailCardModel(), mobileOrderLocationCardModel.getArrivalWindowsModel());
                    boolean zChanged2 = mVar.changed(function2) | mVar.w(i2);
                    Object objN2 = mVar.N();
                    if (zChanged2 || objN2 == n1.m.a.a()) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.h0
                            public final Object invoke(Object obj2) {
                                return MobileOrderListSectionKt.MobileOrderListSection$lambda$1$0$0$0$0(function2, i2, (com.disney.wdpro.fnb.commons.compose.ui.components.location.k0) obj2);
                            }
                        };
                        mVar.G(objN2);
                    }
                    Function1 function4 = (Function1) objN2;
                    boolean zChanged3 = mVar.changed(function3) | mVar.w(i2);
                    Object objN3 = mVar.N();
                    if (zChanged3 || objN3 == n1.m.a.a()) {
                        objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.j0
                            public final Object invoke(Object obj2) {
                                return MobileOrderListSectionKt.MobileOrderListSection$lambda$1$0$0$1$0(function3, i2, (MobileOrderLocationCardModel) obj2);
                            }
                        };
                        mVar.G(objN3);
                    }
                    MobileOrderLocationCardKt.MobileOrderLocationCard(null, mobileOrderLocationCardModel2, function4, function1, (Function1) objN3, mVar, (com.disney.wdpro.fnb.commons.compose.ui.components.location.k0.$stable | com.disney.wdpro.fnb.commons.compose.ui.components.location.z.$stable) << 3, 1);
                    if (i2 != list2.size() - 1) {
                        mVar.s(-1969967454);
                        c1.h1.b(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.k0.d(4293127411L), 0.0f, 0.0f, mVar, 54, 12);
                    } else {
                        mVar.s(-1973653974);
                    }
                    mVar.q();
                    i2 = i3;
                }
                mVar.q();
            }
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderListSection$lambda$1$0$0$0$0(Function2 function2, int i, com.disney.wdpro.fnb.commons.compose.ui.components.location.k0 k0Var) {
        Intrinsics.checkNotNullParameter(k0Var, "it");
        function2.invoke(k0Var, Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderListSection$lambda$1$0$0$1$0(Function2 function2, int i, MobileOrderLocationCardModel mobileOrderLocationCardModel) {
        Intrinsics.checkNotNullParameter(mobileOrderLocationCardModel, "it");
        function2.invoke(mobileOrderLocationCardModel, Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderListSection$lambda$1$0$1$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderListSection$lambda$2(op.n nVar, List list, String str, Function2 function2, Function1 function1, Function2 function3, Function2 function4, int i, n1.m mVar, int i2) {
        MobileOrderListSection(nVar, list, str, function2, function1, function3, function4, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MobileOrderListSectionPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1845139171);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1845139171, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListSectionPreview (MobileOrderListSection.kt:107)");
            }
            op.n nVar = new op.n("Magic Kingdom", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, false, "1 Location", (Integer) null, (androidx.compose.ui.graphics.i0) null, Integer.valueOf(com.disney.wdpro.fnb.commons.d.mickeydefault), androidx.compose.ui.graphics.i0.m(xp.a.A()), 48, (DefaultConstructorMarker) null);
            List listListOf = CollectionsKt.listOf(new MobileOrderLocationCardModel(new com.disney.wdpro.fnb.commons.compose.ui.components.location.k0("1", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, com.disney.wdpro.fnb.commons.d.mickeydefault, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Friar's Nork", "FantasyLand", new com.disney.wdpro.fnb.commons.compose.ui.components.location.l0.d("Open", "10:20 AM - 10:00 PM"), new LocationMediaStoryModel(CollectionsKt.emptyList(), new LocationMediaStoryError("E240", "We’re sorry, but something went wrong."), FetchHomeLocationsUseCaseImpl.EMPTY_STRING, 5), MobileOrderLocationCardKt.getAffiliationTagPreview()), new com.disney.wdpro.fnb.commons.compose.ui.components.location.z.c("1234", MapsKt.mapOf(new Pair[]{TuplesKt.to("offerId1", new Pair("11:45 AM - 12:15 PM", "2022-11-11T01:35:00-05:00")), TuplesKt.to("offerId2", new Pair("12:15 PM - 12:30 PM", "2022-11-11T01:35:00-05:00")), TuplesKt.to("offerId3", new Pair("12:30 PM - 12:45 PM", "2022-11-11T01:35:00-05:00")), TuplesKt.to("offerId4", new Pair("12:45 PM - 1:00 PM", "2022-11-11T01:35:00-05:00"))}), (String) null, 4, (DefaultConstructorMarker) null)));
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.l0
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderListSectionKt.MobileOrderListSectionPreview$lambda$0$0((com.disney.wdpro.fnb.commons.compose.ui.components.location.k0) obj, ((Integer) obj2).intValue());
                    }
                };
                mVarA.G(objN);
            }
            Function2 function2 = (Function2) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.m0
                    public final Object invoke(Object obj) {
                        return MobileOrderListSectionKt.MobileOrderListSectionPreview$lambda$1$0((com.disney.wdpro.fnb.commons.compose.ui.components.location.k0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            Function1 function1 = (Function1) objN2;
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.n0
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderListSectionKt.MobileOrderListSectionPreview$lambda$2$0((MobileOrderLocationCardModel) obj, ((Integer) obj2).intValue());
                    }
                };
                mVarA.G(objN3);
            }
            Function2 function3 = (Function2) objN3;
            Object objN4 = mVarA.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.o0
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderListSectionKt.MobileOrderListSectionPreview$lambda$3$0((op.n) obj, ((Boolean) obj2).booleanValue());
                    }
                };
                mVarA.G(objN4);
            }
            MobileOrderListSection(nVar, listListOf, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, function2, function1, function3, (Function2) objN4, mVarA, 1797504 | op.n.$stable | ((com.disney.wdpro.fnb.commons.compose.ui.components.location.k0.$stable | com.disney.wdpro.fnb.commons.compose.ui.components.location.z.$stable) << 3));
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.p0
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderListSectionKt.MobileOrderListSectionPreview$lambda$4(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderListSectionPreview$lambda$0$0(com.disney.wdpro.fnb.commons.compose.ui.components.location.k0 k0Var, int i) {
        Intrinsics.checkNotNullParameter(k0Var, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderListSectionPreview$lambda$1$0(com.disney.wdpro.fnb.commons.compose.ui.components.location.k0 k0Var) {
        Intrinsics.checkNotNullParameter(k0Var, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderListSectionPreview$lambda$2$0(MobileOrderLocationCardModel mobileOrderLocationCardModel, int i) {
        Intrinsics.checkNotNullParameter(mobileOrderLocationCardModel, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderListSectionPreview$lambda$3$0(op.n nVar, boolean z) {
        Intrinsics.checkNotNullParameter(nVar, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderListSectionPreview$lambda$4(int i, n1.m mVar, int i2) {
        MobileOrderListSectionPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
