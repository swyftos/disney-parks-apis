package com.disney.wdpro.ma.orion.compose.ui.pam.tipboard.banner.multi_pass;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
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
import com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.banner.OrionPurchasedBannerDataConfig;
import com.disney.wdpro.ma.orion.compose.ui.pam.tipboard.banner.multi_pass.PurchasedBundleBannerKt;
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
import u3.v;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionPurchasedBannerDataConfig;", "dataConfig", "", "OrionPurchasedBundleBannerComposable", "(Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionPurchasedBannerDataConfig;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPurchasedBundleBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PurchasedBundleBanner.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/tipboard/banner/multi_pass/PurchasedBundleBannerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,118:1\n1282#2,6:119\n1282#2,6:244\n1282#2,6:254\n70#3:125\n67#3,9:126\n70#3:202\n67#3,9:203\n77#3:243\n70#3:265\n67#3,9:266\n77#3:306\n77#3:314\n80#4,6:135\n87#4,3:150\n90#4,2:159\n80#4,6:174\n87#4,3:189\n90#4,2:198\n80#4,6:212\n87#4,3:227\n90#4,2:236\n94#4:242\n80#4,6:275\n87#4,3:290\n90#4,2:299\n94#4:305\n94#4:309\n94#4:313\n391#5,9:141\n400#5:161\n391#5,9:180\n400#5:200\n391#5,9:218\n400#5:238\n401#5,2:240\n391#5,9:281\n400#5:301\n401#5,2:303\n401#5,2:307\n401#5,2:311\n4360#6,6:153\n4360#6,6:192\n4360#6,6:230\n4360#6,6:293\n113#7:162\n113#7:163\n113#7:201\n113#7:239\n113#7:250\n113#7:251\n113#7:252\n113#7:253\n113#7:260\n118#7:261\n118#7:262\n113#7:263\n113#7:264\n113#7:302\n99#8:164\n96#8,9:165\n106#8:310\n*S KotlinDebug\n*F\n+ 1 PurchasedBundleBanner.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/tipboard/banner/multi_pass/PurchasedBundleBannerKt\n*L\n37#1:119,6\n72#1:244,6\n89#1:254,6\n33#1:125\n33#1:126,9\n58#1:202\n58#1:203,9\n58#1:243\n103#1:265\n103#1:266,9\n103#1:306\n33#1:314\n33#1:135,6\n33#1:150,3\n33#1:159,2\n49#1:174,6\n49#1:189,3\n49#1:198,2\n58#1:212,6\n58#1:227,3\n58#1:236,2\n58#1:242\n103#1:275,6\n103#1:290,3\n103#1:299,2\n103#1:305\n49#1:309\n33#1:313\n33#1:141,9\n33#1:161\n49#1:180,9\n49#1:200\n58#1:218,9\n58#1:238\n58#1:240,2\n103#1:281,9\n103#1:301\n103#1:303,2\n49#1:307,2\n33#1:311,2\n33#1:153,6\n49#1:192,6\n58#1:230,6\n103#1:293,6\n54#1:162\n55#1:163\n60#1:201\n64#1:239\n76#1:250\n77#1:251\n78#1:252\n79#1:253\n93#1:260\n94#1:261\n95#1:262\n96#1:263\n105#1:264\n109#1:302\n49#1:164\n49#1:165,9\n49#1:310\n*E\n"})
public final class PurchasedBundleBannerKt {
    public static final void OrionPurchasedBundleBannerComposable(@NotNull final OrionPurchasedBannerDataConfig orionPurchasedBannerDataConfig, @Nullable m mVar, final int i) {
        int i2;
        Object obj;
        e eVar;
        float f;
        int i3;
        Intrinsics.checkNotNullParameter(orionPurchasedBannerDataConfig, "dataConfig");
        m mVarA = mVar.A(213476812);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? mVarA.changed(orionPurchasedBannerDataConfig) : mVarA.P(orionPurchasedBannerDataConfig) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(213476812, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.tipboard.banner.multi_pass.OrionPurchasedBundleBannerComposable (PurchasedBundleBanner.kt:29)");
            }
            e eVar2 = e.a;
            Function0<Unit> clickHandler = orionPurchasedBannerDataConfig.getClickHandler();
            Object objN = mVarA.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = l.a();
                mVarA.G(objN);
            }
            e eVarH = i3.h(z.f(eVar2, (f0.m) objN, (e1) null, false, (String) null, (j) null, clickHandler, 28, (Object) null), 0.0f, 1, (Object) null);
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarI = q.i(aVar2.o(), false);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarH);
            g.a aVar3 = g.k0;
            Function0 function0A = aVar3.a();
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
            z4.b(mVarA2, d0VarI, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            if (orionPurchasedBannerDataConfig.getBackgroundImage() instanceof MAAssetType.MAImageAsset) {
                mVarA.s(272142979);
                e eVarI = wVar.i(eVar2);
                MAAssetType.MAImageAsset backgroundImage = orionPurchasedBannerDataConfig.getBackgroundImage();
                Intrinsics.checkNotNull(backgroundImage, "null cannot be cast to non-null type com.disney.wdpro.ma.support.assets.MAAssetType.MAImageAsset");
                obj = null;
                MAImageComposableKt.MAImageTypeComposable(eVarI, backgroundImage, (String) null, x2.h.a.a(), mVarA, 3072, 4);
            } else {
                obj = null;
                mVarA.s(270306632);
            }
            mVarA.q();
            b2.e.c cVarI = aVar2.i();
            float f2 = 16;
            e eVarR = p2.r(i3.h(eVar2, 0.0f, 1, obj), x3.h.h(15), 0.0f, x3.h.h(f2), 0.0f, 10, (Object) null);
            d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI, mVarA, 48);
            int iHashCode2 = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            e eVarE2 = c.e(mVarA, eVarR);
            Function0 function0A2 = aVar3.a();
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
            z4.b(mVarA3, d0VarB, aVar3.e());
            z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar3.f());
            g3 g3Var = g3.a;
            float f3 = 50;
            e eVarT = i3.t(eVar2, x3.h.h(f3), x3.h.h(f3));
            d0 d0VarI2 = q.i(aVar2.o(), false);
            int iHashCode3 = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF3 = mVarA.f();
            e eVarE3 = c.e(mVarA, eVarT);
            Function0 function0A3 = aVar3.a();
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
            z4.b(mVarA4, d0VarI2, aVar3.e());
            z4.b(mVarA4, i0VarF3, aVar3.g());
            Function2 function2B3 = aVar3.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                mVarA4.G(Integer.valueOf(iHashCode3));
                mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA4, eVarE3, aVar3.f());
            float f4 = 48;
            MAAssetComposableKt.MAAssetComposable(wVar.h(i3.t(eVar2, x3.h.h(f4), x3.h.h(f4)), aVar2.e()), orionPurchasedBannerDataConfig.getImageAssetType(), (String) null, (x2.h) null, mVarA, 0, 12);
            mVarA.i();
            if (orionPurchasedBannerDataConfig.getPurchasedContent().isRedeem()) {
                mVarA.s(-1449478341);
                boolean z = (i2 & 14) == 4 || ((i2 & 8) != 0 && mVarA.P(orionPurchasedBannerDataConfig));
                Object objN2 = mVarA.N();
                if (z || objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: b00.e
                        public final Object invoke(Object obj2) {
                            return PurchasedBundleBannerKt.OrionPurchasedBundleBannerComposable$lambda$0$1$0$1$0(orionPurchasedBannerDataConfig, (g0) obj2);
                        }
                    };
                    mVarA.G(objN2);
                }
                float f5 = 8;
                f = f2;
                i3 = 4;
                eVar = eVar2;
                oa.l(orionPurchasedBannerDataConfig.getPurchasedContent().getHeading().getText(), f3.d(g3Var, p2.q(u.f(eVar2, false, (Function1) objN2, 1, (Object) null), x3.h.h(f2), x3.h.h(f5), x3.h.h(f2), x3.h.h(f5)), 1.0f, false, 2, (Object) null), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, v.a.e(), false, 0, 0, (Function1) null, orionPurchasedBannerDataConfig.getPurchasedContent().getHeadingStyle(), mVarA, 0, 48, 63484);
                mVarA = mVarA;
                mVarA.q();
            } else {
                eVar = eVar2;
                f = f2;
                i3 = 4;
                mVarA.s(-1448695281);
                boolean z2 = (i2 & 14) == 4 || ((i2 & 8) != 0 && mVarA.P(orionPurchasedBannerDataConfig));
                Object objN3 = mVarA.N();
                if (z2 || objN3 == aVar.a()) {
                    objN3 = new Function1() { // from class: b00.f
                        public final Object invoke(Object obj2) {
                            return PurchasedBundleBannerKt.OrionPurchasedBundleBannerComposable$lambda$0$1$0$2$0(orionPurchasedBannerDataConfig, (g0) obj2);
                        }
                    };
                    mVarA.G(objN3);
                }
                float f6 = (float) 20.5d;
                oa.l(orionPurchasedBannerDataConfig.getPurchasedContent().getHeading().getText(), f3.d(g3Var, p2.q(u.f(eVar, false, (Function1) objN3, 1, (Object) null), x3.h.h(f), x3.h.h(f6), x3.h.h(f), x3.h.h(f6)), 1.0f, false, 2, (Object) null), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, orionPurchasedBannerDataConfig.getPurchasedContent().getHeadingStyle(), mVarA, 0, 0, 65532);
                mVarA = mVarA;
                mVarA.q();
            }
            float f7 = 24;
            e eVarT2 = i3.t(eVar, x3.h.h(f7), x3.h.h(f7));
            d0 d0VarI3 = q.i(aVar2.o(), false);
            int iHashCode4 = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF4 = mVarA.f();
            e eVarE4 = c.e(mVarA, eVarT2);
            Function0 function0A4 = aVar3.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A4);
            } else {
                mVarA.g();
            }
            m mVarA5 = z4.a(mVarA);
            z4.b(mVarA5, d0VarI3, aVar3.e());
            z4.b(mVarA5, i0VarF4, aVar3.g());
            Function2 function2B4 = aVar3.b();
            if (mVarA5.z() || !Intrinsics.areEqual(mVarA5.N(), Integer.valueOf(iHashCode4))) {
                mVarA5.G(Integer.valueOf(iHashCode4));
                mVarA5.c(Integer.valueOf(iHashCode4), function2B4);
            }
            z4.b(mVarA5, eVarE4, aVar3.f());
            MAAssetComposableKt.MAAssetComposable(wVar.h(i3.t(eVar, x3.h.h(f), x3.h.h(i3)), aVar2.f()), orionPurchasedBannerDataConfig.getButtonAssetType(), (String) null, (x2.h) null, mVarA, 0, 12);
            mVarA.i();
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
            w3VarC.a(new Function2() { // from class: b00.g
                public final Object invoke(Object obj2, Object obj3) {
                    return PurchasedBundleBannerKt.OrionPurchasedBundleBannerComposable$lambda$1(orionPurchasedBannerDataConfig, i, (m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionPurchasedBundleBannerComposable$lambda$0$1$0$1$0(OrionPurchasedBannerDataConfig orionPurchasedBannerDataConfig, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, orionPurchasedBannerDataConfig.getPurchasedContent().getHeading().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionPurchasedBundleBannerComposable$lambda$0$1$0$2$0(OrionPurchasedBannerDataConfig orionPurchasedBannerDataConfig, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, orionPurchasedBannerDataConfig.getPurchasedContent().getHeading().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionPurchasedBundleBannerComposable$lambda$1(OrionPurchasedBannerDataConfig orionPurchasedBannerDataConfig, int i, m mVar, int i2) {
        OrionPurchasedBundleBannerComposable(orionPurchasedBannerDataConfig, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
