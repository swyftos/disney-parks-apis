package com.disney.wdpro.ma.orion.compose.ui.pam.tipboard.banner.not_purchased;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.z;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.banner.OrionDLRNotPurchasedBannerDataConfig;
import com.disney.wdpro.ma.orion.compose.ui.pam.tipboard.banner.not_purchased.DLRNotPurchasedBundleBannerKt;
import f0.l;
import g3.g0;
import g3.j;
import g3.u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionDLRNotPurchasedBannerDataConfig;", "dataConfig", "", "OrionDLRNotPurchasedBundleBannerComposable", "(Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionDLRNotPurchasedBannerDataConfig;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDLRNotPurchasedBundleBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DLRNotPurchasedBundleBanner.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/tipboard/banner/not_purchased/DLRNotPurchasedBundleBannerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,96:1\n1282#2,6:97\n1282#2,6:218\n113#3:103\n113#3:104\n113#3:175\n113#3:213\n118#3:224\n118#3:225\n113#3:226\n113#3:227\n113#3:265\n70#4:105\n67#4,9:106\n70#4:176\n67#4,9:177\n77#4:217\n70#4:228\n67#4,9:229\n77#4:269\n77#4:277\n80#5,6:115\n87#5,3:130\n90#5,2:139\n80#5,6:148\n87#5,3:163\n90#5,2:172\n80#5,6:186\n87#5,3:201\n90#5,2:210\n94#5:216\n80#5,6:238\n87#5,3:253\n90#5,2:262\n94#5:268\n94#5:272\n94#5:276\n391#6,9:121\n400#6:141\n391#6,9:154\n400#6:174\n391#6,9:192\n400#6:212\n401#6,2:214\n391#6,9:244\n400#6:264\n401#6,2:266\n401#6,2:270\n401#6,2:274\n4360#7,6:133\n4360#7,6:166\n4360#7,6:204\n4360#7,6:256\n99#8,6:142\n106#8:273\n*S KotlinDebug\n*F\n+ 1 DLRNotPurchasedBundleBanner.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/tipboard/banner/not_purchased/DLRNotPurchasedBundleBannerKt\n*L\n44#1:97,6\n71#1:218,6\n48#1:103\n49#1:104\n60#1:175\n64#1:213\n75#1:224\n76#1:225\n77#1:226\n84#1:227\n88#1:265\n32#1:105\n32#1:106,9\n58#1:176\n58#1:177,9\n58#1:217\n82#1:228\n82#1:229,9\n82#1:269\n32#1:277\n32#1:115,6\n32#1:130,3\n32#1:139,2\n53#1:148,6\n53#1:163,3\n53#1:172,2\n58#1:186,6\n58#1:201,3\n58#1:210,2\n58#1:216\n82#1:238,6\n82#1:253,3\n82#1:262,2\n82#1:268\n53#1:272\n32#1:276\n32#1:121,9\n32#1:141\n53#1:154,9\n53#1:174\n58#1:192,9\n58#1:212\n58#1:214,2\n82#1:244,9\n82#1:264\n82#1:266,2\n53#1:270,2\n32#1:274,2\n32#1:133,6\n53#1:166,6\n58#1:204,6\n82#1:256,6\n53#1:142,6\n53#1:273\n*E\n"})
public final class DLRNotPurchasedBundleBannerKt {
    public static final void OrionDLRNotPurchasedBundleBannerComposable(@NotNull final OrionDLRNotPurchasedBannerDataConfig orionDLRNotPurchasedBannerDataConfig, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(orionDLRNotPurchasedBannerDataConfig, "dataConfig");
        m mVarA = mVar.A(-1843374309);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? mVarA.changed(orionDLRNotPurchasedBannerDataConfig) : mVarA.P(orionDLRNotPurchasedBannerDataConfig) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-1843374309, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.tipboard.banner.not_purchased.OrionDLRNotPurchasedBundleBannerComposable (DLRNotPurchasedBundleBanner.kt:29)");
            }
            e.a aVar = e.a;
            e eVarB = h.b(aVar, a0.a.i(a0.b, CollectionsKt.listOf(new i0[]{i0.m(k0.d(4294967295L)), i0.m(k0.d(4294967295L))}), 0.0f, 0.0f, 0, 14, (Object) null), (x1) null, 0.0f, 6, (Object) null);
            Function0<Unit> clickHandler = orionDLRNotPurchasedBannerDataConfig.getClickHandler();
            Object objN = mVarA.N();
            m.a aVar2 = m.a;
            if (objN == aVar2.a()) {
                objN = l.a();
                mVarA.G(objN);
            }
            float f = 16;
            e eVarH = i3.h(p2.r(z.f(eVarB, (f0.m) objN, (e1) null, false, (String) null, (j) null, clickHandler, 28, (Object) null), x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null), 0.0f, 1, (Object) null);
            b2.e.a aVar3 = b2.e.a;
            d0 d0VarI = q.i(aVar3.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarH);
            g.a aVar4 = g.k0;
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
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar4.e());
            z4.b(mVarA2, i0VarF, aVar4.g());
            Function2 function2B = aVar4.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar4.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            b2.e.c cVarI = aVar3.i();
            androidx.compose.foundation.layout.j.f fVarH = androidx.compose.foundation.layout.j.a.h();
            e eVarH2 = i3.h(aVar, 0.0f, 1, (Object) null);
            d0 d0VarB = c3.b(fVarH, cVarI, mVarA, 54);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            e eVarE2 = c.e(mVarA, eVarH2);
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
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarB, aVar4.e());
            z4.b(mVarA3, i0VarF2, aVar4.g());
            Function2 function2B2 = aVar4.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar4.f());
            g3 g3Var = g3.a;
            float f2 = 50;
            float f3 = 46;
            e eVarT = i3.t(aVar, x3.h.h(f2), x3.h.h(f3));
            d0 d0VarI2 = q.i(aVar3.o(), false);
            int iHashCode3 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF3 = mVarA.f();
            e eVarE3 = c.e(mVarA, eVarT);
            Function0 function0A3 = aVar4.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A3);
            } else {
                mVarA.g();
            }
            m mVarA4 = z4.a(mVarA);
            z4.b(mVarA4, d0VarI2, aVar4.e());
            z4.b(mVarA4, i0VarF3, aVar4.g());
            Function2 function2B3 = aVar4.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                mVarA4.G(Integer.valueOf(iHashCode3));
                mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA4, eVarE3, aVar4.f());
            MAAssetComposableKt.MAAssetComposable(wVar.h(i3.t(aVar, x3.h.h(f3), x3.h.h(32)), aVar3.e()), orionDLRNotPurchasedBannerDataConfig.getImageAssetType(), (String) null, (x2.h) null, mVarA, 0, 12);
            mVarA.i();
            boolean z = (i2 & 14) == 4 || ((i2 & 8) != 0 && mVarA.P(orionDLRNotPurchasedBannerDataConfig));
            Object objN2 = mVarA.N();
            if (z || objN2 == aVar2.a()) {
                objN2 = new Function1() { // from class: c00.a
                    public final Object invoke(Object obj) {
                        return DLRNotPurchasedBundleBannerKt.OrionDLRNotPurchasedBundleBannerComposable$lambda$1$0$1$0(orionDLRNotPurchasedBannerDataConfig, (g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            e eVarF = u.f(aVar, false, (Function1) objN2, 1, (Object) null);
            float f4 = (float) 20.5d;
            oa.l(orionDLRNotPurchasedBannerDataConfig.getNotPurchasedContent().getHeading().getText(), p2.r(eVarF, 0.0f, x3.h.h(f4), x3.h.h(f), x3.h.h(f4), 1, (Object) null), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, orionDLRNotPurchasedBannerDataConfig.getNotPurchasedContent().getHeadingStyle(), mVarA, 0, 0, 65532);
            mVarA = mVarA;
            e eVarT2 = i3.t(aVar, x3.h.h(f2), x3.h.h(f3));
            d0 d0VarI3 = q.i(aVar3.o(), false);
            int iHashCode4 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF4 = mVarA.f();
            e eVarE4 = c.e(mVarA, eVarT2);
            Function0 function0A4 = aVar4.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A4);
            } else {
                mVarA.g();
            }
            m mVarA5 = z4.a(mVarA);
            z4.b(mVarA5, d0VarI3, aVar4.e());
            z4.b(mVarA5, i0VarF4, aVar4.g());
            Function2 function2B4 = aVar4.b();
            if (mVarA5.z() || !Intrinsics.areEqual(mVarA5.N(), Integer.valueOf(iHashCode4))) {
                mVarA5.G(Integer.valueOf(iHashCode4));
                mVarA5.c(Integer.valueOf(iHashCode4), function2B4);
            }
            z4.b(mVarA5, eVarE4, aVar4.f());
            MAAssetComposableKt.MAAssetComposable(wVar.h(i3.t(aVar, x3.h.h(15), x3.h.h(12)), aVar3.e()), orionDLRNotPurchasedBannerDataConfig.getRightImageAssetType(), (String) null, (x2.h) null, mVarA, 0, 12);
            mVarA.i();
            mVarA.i();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c00.b
                public final Object invoke(Object obj, Object obj2) {
                    return DLRNotPurchasedBundleBannerKt.OrionDLRNotPurchasedBundleBannerComposable$lambda$2(orionDLRNotPurchasedBannerDataConfig, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionDLRNotPurchasedBundleBannerComposable$lambda$1$0$1$0(OrionDLRNotPurchasedBannerDataConfig orionDLRNotPurchasedBannerDataConfig, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, orionDLRNotPurchasedBannerDataConfig.getNotPurchasedContent().getHeading().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionDLRNotPurchasedBundleBannerComposable$lambda$2(OrionDLRNotPurchasedBannerDataConfig orionDLRNotPurchasedBannerDataConfig, int i, m mVar, int i2) {
        OrionDLRNotPurchasedBundleBannerComposable(orionDLRNotPurchasedBannerDataConfig, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
