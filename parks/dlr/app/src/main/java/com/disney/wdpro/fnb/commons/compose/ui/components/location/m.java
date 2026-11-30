package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import j3.g3;
import j3.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/n;", "model", StringUtils.EMPTY, "f", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/n;Ln1/m;I)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocationBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationBanner.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationBannerKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,161:1\n70#2:162\n66#2,10:163\n77#2:313\n80#3,6:173\n87#3,3:188\n90#3,2:197\n80#3,6:210\n87#3,3:225\n90#3,2:234\n80#3,6:248\n87#3,3:263\n90#3,2:272\n94#3:296\n94#3:301\n94#3:312\n391#4,9:179\n400#4:199\n391#4,9:216\n400#4:236\n391#4,9:254\n400#4:274\n401#4,2:294\n401#4,2:299\n401#4,2:310\n4360#5,6:191\n4360#5,6:228\n4360#5,6:266\n87#6:200\n84#6,9:201\n87#6:238\n84#6,9:239\n94#6:297\n94#6:302\n113#7:237\n113#7:281\n113#7:298\n113#7:303\n1282#8,6:275\n1282#8,6:282\n1282#8,6:288\n1282#8,6:304\n*S KotlinDebug\n*F\n+ 1 LocationBanner.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationBannerKt\n*L\n61#1:162\n61#1:163,10\n61#1:313\n61#1:173,6\n61#1:188,3\n61#1:197,2\n62#1:210,6\n62#1:225,3\n62#1:234,2\n67#1:248,6\n67#1:263,3\n67#1:272,2\n67#1:296\n62#1:301\n61#1:312\n61#1:179,9\n61#1:199\n62#1:216,9\n62#1:236\n67#1:254,9\n67#1:274\n67#1:294,2\n62#1:299,2\n61#1:310,2\n61#1:191,6\n62#1:228,6\n67#1:266,6\n62#1:200\n62#1:201,9\n67#1:238\n67#1:239,9\n67#1:297\n62#1:302\n78#1:237\n92#1:281\n117#1:298\n125#1:303\n82#1:275,6\n94#1:282,6\n105#1:288,6\n126#1:304,6\n*E\n"})
public final class m {
    public static final void f(@NotNull final LocationBannerModel locationBannerModel, @Nullable n1.m mVar, final int i) {
        int i2;
        final LocationBannerModel locationBannerModel2;
        final LocationBannerModel locationBannerModel3;
        int i3;
        Intrinsics.checkNotNullParameter(locationBannerModel, "model");
        n1.m mVarA = mVar.A(-20106718);
        if ((i & 6) == 0) {
            i2 = i | (mVarA.changed(locationBannerModel) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-20106718, i2, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationBanner (LocationBanner.kt:59)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, aVar);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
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
            z4.b(mVarA2, d0VarI, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            androidx.compose.ui.e eVarH = wVar.h(aVar, aVar2.m());
            androidx.compose.ui.graphics.i0.a aVar4 = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(eVarH, aVar4.k(), (x1) null, 2, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar2.k(), mVarA, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarD);
            Function0 function0A2 = aVar3.a();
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
            z4.b(mVarA3, d0VarA, aVar3.e());
            z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e eVarO = p2.o(i3.h(androidx.compose.foundation.h.b(aVar, androidx.compose.ui.graphics.a0.a.b(androidx.compose.ui.graphics.a0.b, CollectionsKt.listOf(new androidx.compose.ui.graphics.i0[]{androidx.compose.ui.graphics.i0.m(n3.a.t()), androidx.compose.ui.graphics.i0.m(n3.a.u())}), 0.0f, 0.0f, 0, 14, (Object) null), (x1) null, 0.0f, 6, (Object) null), 0.0f, 1, (Object) null), x3.h.h(16), x3.h.h(28));
            x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar2.g(), mVarA, 48);
            int iHashCode3 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF3 = mVarA.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarO);
            Function0 function0A3 = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A3);
            } else {
                mVarA.g();
            }
            n1.m mVarA4 = z4.a(mVarA);
            z4.b(mVarA4, d0VarA2, aVar3.e());
            z4.b(mVarA4, i0VarF3, aVar3.g());
            Function2 function2B3 = aVar3.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                mVarA4.G(Integer.valueOf(iHashCode3));
                mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA4, eVarE3, aVar3.f());
            int i4 = i2 & 14;
            boolean z = i4 == 4;
            Object objN = mVarA.N();
            if (z || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.h
                    public final Object invoke(Object obj) {
                        return m.g(locationBannerModel, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            oa.l(locationBannerModel.getTitle(), g3.u.c(aVar, (Function1) objN), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new g3(aVar4.k(), x3.w.i(20), (n3.e0) null, (n3.z) null, (n3.a0) null, n3.m.c(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVarA, 0, 0, 65532);
            l3.a(i3.i(aVar, x3.h.h(4)), mVarA, 6);
            boolean z2 = i4 == 4;
            Object objN2 = mVarA.N();
            if (z2 || objN2 == n1.m.a.a()) {
                locationBannerModel3 = locationBannerModel;
                objN2 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.i
                    public final Object invoke(Object obj) {
                        return m.h(locationBannerModel3, (g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            } else {
                locationBannerModel3 = locationBannerModel;
            }
            oa.l(locationBannerModel3.getSubtitle(), g3.u.c(aVar, (Function1) objN2), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new g3(aVar4.k(), x3.w.i(12), (n3.e0) null, (n3.z) null, (n3.a0) null, n3.m.f(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVarA, 0, 0, 65532);
            mVarA = mVarA;
            String mealPeriodName = locationBannerModel.getMealPeriodName();
            if (mealPeriodName == null) {
                mVarA.s(654760564);
                mVarA.q();
                locationBannerModel2 = locationBannerModel;
            } else {
                mVarA.s(654760565);
                boolean z3 = i4 == 4;
                Object objN3 = mVarA.N();
                if (z3 || objN3 == n1.m.a.a()) {
                    locationBannerModel2 = locationBannerModel;
                    objN3 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.j
                        public final Object invoke(Object obj) {
                            return m.i(locationBannerModel2, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    locationBannerModel2 = locationBannerModel;
                }
                oa.l(mealPeriodName, g3.u.c(aVar, (Function1) objN3), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new g3(aVar4.k(), x3.w.i(12), (n3.e0) null, (n3.z) null, (n3.a0) null, n3.m.f(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVarA, 0, 0, 65532);
                mVarA = mVarA;
                Unit unit = Unit.INSTANCE;
                mVarA.q();
            }
            mVarA.i();
            if (locationBannerModel2.getWithClockIcon()) {
                mVarA.s(1620076819);
                i3 = 20;
                l3.a(i3.i(aVar, x3.h.h(20)), mVarA, 6);
            } else {
                i3 = 20;
                mVarA.s(1615488540);
            }
            mVarA.q();
            mVarA.i();
            if (locationBannerModel2.getWithClockIcon()) {
                mVarA.s(-451047286);
                androidx.compose.ui.e eVarN = p2.n(androidx.compose.foundation.h.c(wVar.h(aVar, aVar2.b()), aVar4.k(), o0.h.g()), x3.h.h(8));
                Object objN4 = mVarA.N();
                if (objN4 == n1.m.a.a()) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.k
                        public final Object invoke(Object obj) {
                            return m.j((g3.g0) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                n1.m mVar2 = mVarA;
                oa.l(e3.h.a(com.disney.wdpro.fnb.commons.h.icon_time, mVarA, 0), g3.u.c(eVarN, (Function1) objN4), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.c(n3.g3.a(), n3.a.s(), x3.w.i(i3), (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777212, (Object) null), mVar2, 0, 0, 65532);
                mVarA = mVar2;
            } else {
                mVarA.s(-455777018);
            }
            mVarA.q();
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            locationBannerModel2 = locationBannerModel;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.l
                public final Object invoke(Object obj, Object obj2) {
                    return m.k(locationBannerModel2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(LocationBannerModel locationBannerModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        String title = locationBannerModel.getAccessibility().getTitle();
        if (title == null) {
            title = locationBannerModel.getTitle();
        }
        g3.d0.f0(g0Var, title);
        g3.d0.u(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(LocationBannerModel locationBannerModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        String subtitle = locationBannerModel.getAccessibility().getSubtitle();
        if (subtitle == null) {
            subtitle = locationBannerModel.getSubtitle();
        }
        g3.d0.f0(g0Var, subtitle);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(LocationBannerModel locationBannerModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        String mealPeriodName = locationBannerModel.getAccessibility().getMealPeriodName();
        if (mealPeriodName == null) {
            mealPeriodName = locationBannerModel.getMealPeriodName();
        }
        g3.d0.f0(g0Var, mealPeriodName);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(LocationBannerModel locationBannerModel, int i, n1.m mVar, int i2) {
        f(locationBannerModel, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
