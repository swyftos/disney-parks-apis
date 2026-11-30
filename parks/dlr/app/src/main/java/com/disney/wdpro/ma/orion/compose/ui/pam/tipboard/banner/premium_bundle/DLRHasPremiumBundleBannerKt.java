package com.disney.wdpro.ma.orion.compose.ui.pam.tipboard.banner.premium_bundle;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.z;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAImageComposableKt;
import com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.banner.OrionDLRHasPremiumBundleDataConfig;
import com.disney.wdpro.ma.orion.compose.ui.pam.tipboard.banner.premium_bundle.DLRHasPremiumBundleBannerKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import f0.l;
import g3.g0;
import g3.j;
import g3.u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.h;
import n1.i0;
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
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionDLRHasPremiumBundleDataConfig;", "dataConfig", "", "OrionDLRHasPremiumBundleBannerComposable", "(Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionDLRHasPremiumBundleDataConfig;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDLRHasPremiumBundleBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DLRHasPremiumBundleBanner.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/tipboard/banner/premium_bundle/DLRHasPremiumBundleBannerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,83:1\n1282#2,6:84\n1282#2,6:162\n70#3:90\n67#3,9:91\n70#3:172\n67#3,9:173\n77#3:213\n77#3:221\n80#4,6:100\n87#4,3:115\n90#4,2:124\n80#4,6:135\n87#4,3:150\n90#4,2:159\n80#4,6:182\n87#4,3:197\n90#4,2:206\n94#4:212\n94#4:216\n94#4:220\n391#5,9:106\n400#5:126\n391#5,9:141\n400#5:161\n391#5,9:188\n400#5:208\n401#5,2:210\n401#5,2:214\n401#5,2:218\n4360#6,6:118\n4360#6,6:153\n4360#6,6:200\n113#7:127\n113#7:128\n118#7:168\n118#7:169\n113#7:170\n113#7:171\n113#7:209\n99#8,6:129\n106#8:217\n*S KotlinDebug\n*F\n+ 1 DLRHasPremiumBundleBanner.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/tipboard/banner/premium_bundle/DLRHasPremiumBundleBannerKt\n*L\n36#1:84,6\n58#1:162,6\n32#1:90\n32#1:91,9\n69#1:172\n69#1:173,9\n69#1:213\n32#1:221\n32#1:100,6\n32#1:115,3\n32#1:124,2\n46#1:135,6\n46#1:150,3\n46#1:159,2\n69#1:182,6\n69#1:197,3\n69#1:206,2\n69#1:212\n46#1:216\n32#1:220\n32#1:106,9\n32#1:126\n46#1:141,9\n46#1:161\n69#1:188,9\n69#1:208\n69#1:210,2\n46#1:214,2\n32#1:218,2\n32#1:118,6\n46#1:153,6\n69#1:200,6\n52#1:127\n53#1:128\n62#1:168\n63#1:169\n64#1:170\n71#1:171\n75#1:209\n46#1:129,6\n46#1:217\n*E\n"})
public final class DLRHasPremiumBundleBannerKt {
    public static final void OrionDLRHasPremiumBundleBannerComposable(@NotNull final OrionDLRHasPremiumBundleDataConfig orionDLRHasPremiumBundleDataConfig, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(orionDLRHasPremiumBundleDataConfig, "dataConfig");
        m mVarA = mVar.A(-1510867163);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? mVarA.changed(orionDLRHasPremiumBundleDataConfig) : mVarA.P(orionDLRHasPremiumBundleDataConfig) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-1510867163, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.tipboard.banner.premium_bundle.OrionDLRHasPremiumBundleBannerComposable (DLRHasPremiumBundleBanner.kt:29)");
            }
            e.a aVar = e.a;
            Function0<Unit> clickHandler = orionDLRHasPremiumBundleDataConfig.getClickHandler();
            Object objN = mVarA.N();
            m.a aVar2 = m.a;
            if (objN == aVar2.a()) {
                objN = l.a();
                mVarA.G(objN);
            }
            e eVarH = i3.h(z.f(aVar, (f0.m) objN, (e1) null, false, (String) null, (j) null, clickHandler, 28, (Object) null), 0.0f, 1, (Object) null);
            b2.e.a aVar3 = b2.e.a;
            d0 d0VarI = q.i(aVar3.o(), false);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarH);
            g.a aVar4 = g.k0;
            Function0 function0A = aVar4.a();
            if (mVarA.B() == null) {
                h.d();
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
            e eVarI = wVar.i(aVar);
            MAAssetType.MAImageAsset backgroundImage = orionDLRHasPremiumBundleDataConfig.getBackgroundImage();
            Intrinsics.checkNotNull(backgroundImage, "null cannot be cast to non-null type com.disney.wdpro.ma.support.assets.MAAssetType.MAImageAsset");
            MAImageComposableKt.MAImageTypeComposable(eVarI, backgroundImage, (String) null, x2.h.a.d(), mVarA, 3072, 4);
            b2.e.c cVarI = aVar3.i();
            androidx.compose.foundation.layout.j.f fVarH = androidx.compose.foundation.layout.j.a.h();
            float f = 16;
            e eVarR = p2.r(i3.h(aVar, 0.0f, 1, (Object) null), x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null);
            d0 d0VarB = c3.b(fVarH, cVarI, mVarA, 54);
            int iHashCode2 = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            e eVarE2 = c.e(mVarA, eVarR);
            Function0 function0A2 = aVar4.a();
            if (mVarA.B() == null) {
                h.d();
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
            boolean z = (i2 & 14) == 4 || ((i2 & 8) != 0 && mVarA.P(orionDLRHasPremiumBundleDataConfig));
            Object objN2 = mVarA.N();
            if (z || objN2 == aVar2.a()) {
                objN2 = new Function1() { // from class: d00.a
                    public final Object invoke(Object obj) {
                        return DLRHasPremiumBundleBannerKt.OrionDLRHasPremiumBundleBannerComposable$lambda$1$0$0$0(orionDLRHasPremiumBundleDataConfig, (g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            float f2 = (float) 20.5d;
            oa.l(orionDLRHasPremiumBundleDataConfig.getPremiumContent().getHeading().getText(), p2.r(u.f(aVar, false, (Function1) objN2, 1, (Object) null), 0.0f, x3.h.h(f2), x3.h.h(f), x3.h.h(f2), 1, (Object) null), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, orionDLRHasPremiumBundleDataConfig.getPremiumContent().getHeadingStyle(), mVarA, 0, 0, 65532);
            mVarA = mVarA;
            float f3 = 24;
            e eVarT = i3.t(aVar, x3.h.h(f3), x3.h.h(f3));
            d0 d0VarI2 = q.i(aVar3.o(), false);
            int iHashCode3 = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF3 = mVarA.f();
            e eVarE3 = c.e(mVarA, eVarT);
            Function0 function0A3 = aVar4.a();
            if (mVarA.B() == null) {
                h.d();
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
            MAAssetComposableKt.MAAssetComposable(wVar.h(i3.t(aVar, x3.h.h(f), x3.h.h(4)), aVar3.e()), orionDLRHasPremiumBundleDataConfig.getRightImageAssetType(), (String) null, (x2.h) null, mVarA, 0, 12);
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
            w3VarC.a(new Function2() { // from class: d00.b
                public final Object invoke(Object obj, Object obj2) {
                    return DLRHasPremiumBundleBannerKt.OrionDLRHasPremiumBundleBannerComposable$lambda$2(orionDLRHasPremiumBundleDataConfig, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionDLRHasPremiumBundleBannerComposable$lambda$1$0$0$0(OrionDLRHasPremiumBundleDataConfig orionDLRHasPremiumBundleDataConfig, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, orionDLRHasPremiumBundleDataConfig.getPremiumContent().getHeading().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionDLRHasPremiumBundleBannerComposable$lambda$2(OrionDLRHasPremiumBundleDataConfig orionDLRHasPremiumBundleDataConfig, int i, m mVar, int i2) {
        OrionDLRHasPremiumBundleBannerComposable(orionDLRHasPremiumBundleDataConfig, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
