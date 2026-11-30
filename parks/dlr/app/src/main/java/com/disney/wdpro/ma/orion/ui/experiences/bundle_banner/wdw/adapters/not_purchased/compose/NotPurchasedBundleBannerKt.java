package com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.wdw.adapters.not_purchased.compose;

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
import com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.wdw.adapters.not_purchased.compose.NotPurchasedBundleBannerKt;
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

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/wdw/adapters/not_purchased/compose/OrionNotPurchasedBannerDataConfig;", "dataConfig", "", "OrionNotPurchasedBundleBannerComposable", "(Lcom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/wdw/adapters/not_purchased/compose/OrionNotPurchasedBannerDataConfig;Ln1/m;I)V", "data", "PreviewPurchasedBannerComposablePreview", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotPurchasedBundleBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotPurchasedBundleBanner.kt\ncom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/wdw/adapters/not_purchased/compose/NotPurchasedBundleBannerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,103:1\n1282#2,6:104\n1282#2,6:227\n113#3:110\n113#3:111\n113#3:112\n113#3:113\n113#3:184\n113#3:222\n113#3:233\n70#4:114\n67#4,9:115\n70#4:185\n67#4,9:186\n77#4:226\n77#4:241\n80#5,6:124\n87#5,3:139\n90#5,2:148\n80#5,6:157\n87#5,3:172\n90#5,2:181\n80#5,6:195\n87#5,3:210\n90#5,2:219\n94#5:225\n94#5:236\n94#5:240\n391#6,9:130\n400#6:150\n391#6,9:163\n400#6:183\n391#6,9:201\n400#6:221\n401#6,2:223\n401#6,2:234\n401#6,2:238\n4360#7,6:142\n4360#7,6:175\n4360#7,6:213\n99#8,6:151\n106#8:237\n*S KotlinDebug\n*F\n+ 1 NotPurchasedBundleBanner.kt\ncom/disney/wdpro/ma/orion/ui/experiences/bundle_banner/wdw/adapters/not_purchased/compose/NotPurchasedBundleBannerKt\n*L\n49#1:104,6\n78#1:227,6\n53#1:110\n54#1:111\n55#1:112\n56#1:113\n67#1:184\n71#1:222\n81#1:233\n37#1:114\n37#1:115,9\n65#1:185\n65#1:186,9\n65#1:226\n37#1:241\n37#1:124,6\n37#1:139,3\n37#1:148,2\n60#1:157,6\n60#1:172,3\n60#1:181,2\n65#1:195,6\n65#1:210,3\n65#1:219,2\n65#1:225\n60#1:236\n37#1:240\n37#1:130,9\n37#1:150\n60#1:163,9\n60#1:183\n65#1:201,9\n65#1:221\n65#1:223,2\n60#1:234,2\n37#1:238,2\n37#1:142,6\n60#1:175,6\n65#1:213,6\n60#1:151,6\n60#1:237\n*E\n"})
public final class NotPurchasedBundleBannerKt {
    public static final void OrionNotPurchasedBundleBannerComposable(@NotNull final OrionNotPurchasedBannerDataConfig orionNotPurchasedBannerDataConfig, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(orionNotPurchasedBannerDataConfig, "dataConfig");
        m mVarA = mVar.A(-727967216);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(orionNotPurchasedBannerDataConfig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-727967216, i2, -1, "com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.wdw.adapters.not_purchased.compose.OrionNotPurchasedBundleBannerComposable (NotPurchasedBundleBanner.kt:32)");
            }
            e.a aVar = e.a;
            e eVarB = h.b(aVar, a0.a.i(a0.b, CollectionsKt.listOf(new i0[]{i0.m(k0.d(4294967295L)), i0.m(k0.d(4294967295L))}), 0.0f, 0.0f, 0, 14, (Object) null), (x1) null, 0.0f, 6, (Object) null);
            Function0<Unit> clickHandler = orionNotPurchasedBannerDataConfig.getClickHandler();
            Object objN = mVarA.N();
            m.a aVar2 = m.a;
            if (objN == aVar2.a()) {
                objN = l.a();
                mVarA.G(objN);
            }
            float f = 14;
            e eVarH = i3.h(p2.q(z.f(eVarB, (f0.m) objN, (e1) null, false, (String) null, (j) null, clickHandler, 28, (Object) null), x3.h.h(f), x3.h.h(18), x3.h.h(35), x3.h.h(17)), 0.0f, 1, (Object) null);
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
            androidx.compose.foundation.layout.j.e eVarJ = androidx.compose.foundation.layout.j.a.j();
            e eVarH2 = i3.h(aVar, 0.0f, 1, (Object) null);
            d0 d0VarB = c3.b(eVarJ, cVarI, mVarA, 54);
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
            float f2 = 47;
            e eVarR = i3.r(aVar, x3.h.h(f2));
            d0 d0VarI2 = q.i(aVar3.o(), false);
            int iHashCode3 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF3 = mVarA.f();
            e eVarE3 = c.e(mVarA, eVarR);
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
            MAAssetComposableKt.MAAssetComposable(wVar.h(i3.r(aVar, x3.h.h(f2)), aVar3.e()), orionNotPurchasedBannerDataConfig.getImageAssetType(), (String) null, (x2.h) null, mVarA, 0, 12);
            mVarA.i();
            boolean zP = mVarA.P(orionNotPurchasedBannerDataConfig);
            Object objN2 = mVarA.N();
            if (zP || objN2 == aVar2.a()) {
                objN2 = new Function1() { // from class: g10.b
                    public final Object invoke(Object obj) {
                        return NotPurchasedBundleBannerKt.OrionNotPurchasedBundleBannerComposable$lambda$0$1$0$1$0(orionNotPurchasedBannerDataConfig, (g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            oa.l(orionNotPurchasedBannerDataConfig.getNotPurchasedContent().getHeading().getText(), p2.r(u.f(aVar, false, (Function1) objN2, 1, (Object) null), x3.h.h(f), 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, orionNotPurchasedBannerDataConfig.getNotPurchasedContent().getHeadingStyle(), mVarA, 0, 0, 65532);
            mVarA = mVarA;
            mVarA.i();
            mVarA.i();
            Unit unit = Unit.INSTANCE;
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: g10.c
                public final Object invoke(Object obj, Object obj2) {
                    return NotPurchasedBundleBannerKt.OrionNotPurchasedBundleBannerComposable$lambda$1(orionNotPurchasedBannerDataConfig, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionNotPurchasedBundleBannerComposable$lambda$0$1$0$1$0(OrionNotPurchasedBannerDataConfig orionNotPurchasedBannerDataConfig, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, orionNotPurchasedBannerDataConfig.getNotPurchasedContent().getHeading().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionNotPurchasedBundleBannerComposable$lambda$1(OrionNotPurchasedBannerDataConfig orionNotPurchasedBannerDataConfig, int i, m mVar, int i2) {
        OrionNotPurchasedBundleBannerComposable(orionNotPurchasedBannerDataConfig, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PreviewPurchasedBannerComposablePreview(@NotNull final OrionNotPurchasedBannerDataConfig orionNotPurchasedBannerDataConfig, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(orionNotPurchasedBannerDataConfig, "data");
        m mVarA = mVar.A(-781791756);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(orionNotPurchasedBannerDataConfig) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-781791756, i2, -1, "com.disney.wdpro.ma.orion.ui.experiences.bundle_banner.wdw.adapters.not_purchased.compose.PreviewPurchasedBannerComposablePreview (NotPurchasedBundleBanner.kt:99)");
            }
            OrionNotPurchasedBundleBannerComposable(orionNotPurchasedBannerDataConfig, mVarA, i2 & 14);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: g10.a
                public final Object invoke(Object obj, Object obj2) {
                    return NotPurchasedBundleBannerKt.PreviewPurchasedBannerComposablePreview$lambda$0(orionNotPurchasedBannerDataConfig, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewPurchasedBannerComposablePreview$lambda$0(OrionNotPurchasedBannerDataConfig orionNotPurchasedBannerDataConfig, int i, m mVar, int i2) {
        PreviewPurchasedBannerComposablePreview(orionNotPurchasedBannerDataConfig, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
