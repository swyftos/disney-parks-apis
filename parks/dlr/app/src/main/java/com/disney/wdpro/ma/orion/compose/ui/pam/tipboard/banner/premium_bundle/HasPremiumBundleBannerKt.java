package com.disney.wdpro.ma.orion.compose.ui.pam.tipboard.banner.premium_bundle;

import android.content.Context;
import android.provider.Settings;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.z;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAImageComposableKt;
import com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.banner.OrionHasPremiumBundleDataConfig;
import com.disney.wdpro.ma.orion.compose.ui.pam.tipboard.banner.premium_bundle.HasPremiumBundleBannerKt;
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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionHasPremiumBundleDataConfig;", "dataConfig", "", "OrionHasPremiumBundleBannerComposable", "(Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionHasPremiumBundleDataConfig;Ln1/m;I)V", "Landroid/content/Context;", "context", "", "isAccessibilityEnabled", "(Landroid/content/Context;)Z", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHasPremiumBundleBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HasPremiumBundleBanner.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/tipboard/banner/premium_bundle/HasPremiumBundleBannerKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,130:1\n75#2:131\n1282#3,6:132\n1282#3,6:258\n1282#3,6:268\n1282#3,6:275\n70#4:138\n67#4,9:139\n70#4:215\n67#4,9:216\n77#4:256\n70#4:281\n67#4,9:282\n77#4:322\n77#4:330\n80#5,6:148\n87#5,3:163\n90#5,2:172\n80#5,6:187\n87#5,3:202\n90#5,2:211\n80#5,6:225\n87#5,3:240\n90#5,2:249\n94#5:255\n80#5,6:291\n87#5,3:306\n90#5,2:315\n94#5:321\n94#5:325\n94#5:329\n391#6,9:154\n400#6:174\n391#6,9:193\n400#6:213\n391#6,9:231\n400#6:251\n401#6,2:253\n391#6,9:297\n400#6:317\n401#6,2:319\n401#6,2:323\n401#6,2:327\n4360#7,6:166\n4360#7,6:205\n4360#7,6:243\n4360#7,6:309\n113#8:175\n113#8:176\n113#8:214\n113#8:252\n113#8:257\n113#8:264\n118#8:265\n118#8:266\n113#8:267\n113#8:274\n113#8:318\n99#9:177\n96#9,9:178\n106#9:326\n*S KotlinDebug\n*F\n+ 1 HasPremiumBundleBanner.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/tipboard/banner/premium_bundle/HasPremiumBundleBannerKt\n*L\n37#1:131\n46#1:132,6\n84#1:258,6\n99#1:268,6\n108#1:275,6\n39#1:138\n39#1:139,9\n70#1:215\n70#1:216,9\n70#1:256\n97#1:281\n97#1:282,9\n97#1:322\n39#1:330\n39#1:148,6\n39#1:163,3\n39#1:172,2\n61#1:187,6\n61#1:202,3\n61#1:211,2\n70#1:225,6\n70#1:240,3\n70#1:249,2\n70#1:255\n97#1:291,6\n97#1:306,3\n97#1:315,2\n97#1:321\n61#1:325\n39#1:329\n39#1:154,9\n39#1:174\n61#1:193,9\n61#1:213\n70#1:231,9\n70#1:251\n70#1:253,2\n97#1:297,9\n97#1:317\n97#1:319,2\n61#1:323,2\n39#1:327,2\n39#1:166,6\n61#1:205,6\n70#1:243,6\n97#1:309,6\n66#1:175\n67#1:176\n72#1:214\n76#1:252\n83#1:257\n88#1:264\n89#1:265\n90#1:266\n91#1:267\n103#1:274\n118#1:318\n61#1:177\n61#1:178,9\n61#1:326\n*E\n"})
public final class HasPremiumBundleBannerKt {
    public static final void OrionHasPremiumBundleBannerComposable(@NotNull final OrionHasPremiumBundleDataConfig orionHasPremiumBundleDataConfig, @Nullable m mVar, final int i) {
        int i2;
        Object obj;
        v vVar;
        Intrinsics.checkNotNullParameter(orionHasPremiumBundleDataConfig, "dataConfig");
        m mVarA = mVar.A(717046547);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? mVarA.changed(orionHasPremiumBundleDataConfig) : mVarA.P(orionHasPremiumBundleDataConfig) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(717046547, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.tipboard.banner.premium_bundle.OrionHasPremiumBundleBannerComposable (HasPremiumBundleBanner.kt:35)");
            }
            boolean zIsAccessibilityEnabled = isAccessibilityEnabled((Context) mVarA.l(AndroidCompositionLocals_androidKt.g()));
            mVarA.s(1886973511);
            e.a aVar = e.a;
            e eVarH = i3.h(aVar, 0.0f, 1, (Object) null);
            if (zIsAccessibilityEnabled) {
                mVarA.s(739614472);
                mVarA.q();
            } else {
                mVarA.s(739378841);
                Function0<Unit> clickHandler = orionHasPremiumBundleDataConfig.getClickHandler();
                Object objN = mVarA.N();
                if (objN == m.a.a()) {
                    objN = l.a();
                    mVarA.G(objN);
                }
                eVarH = z.f(eVarH, (f0.m) objN, (e1) null, false, (String) null, (j) null, clickHandler, 28, (Object) null);
                mVarA.q();
            }
            e eVar = eVarH;
            mVarA.q();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarI = q.i(aVar2.o(), false);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVar);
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
            v vVar2 = androidx.compose.foundation.layout.w.a;
            if (orionHasPremiumBundleDataConfig.getBackgroundImage() instanceof MAAssetType.MAImageAsset) {
                mVarA.s(1019110076);
                e eVarI = vVar2.i(aVar);
                MAAssetType.MAImageAsset backgroundImage = orionHasPremiumBundleDataConfig.getBackgroundImage();
                Intrinsics.checkNotNull(backgroundImage, "null cannot be cast to non-null type com.disney.wdpro.ma.support.assets.MAAssetType.MAImageAsset");
                vVar = vVar2;
                obj = null;
                MAImageComposableKt.MAImageTypeComposable(eVarI, backgroundImage, (String) null, x2.h.a.a(), mVarA, 3072, 4);
            } else {
                obj = null;
                vVar = vVar2;
                mVarA.s(1016813193);
            }
            mVarA.q();
            b2.e.c cVarI = aVar2.i();
            float f = 16;
            e eVarR = p2.r(i3.h(aVar, 0.0f, 1, obj), x3.h.h(15), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null);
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
            float f2 = 50;
            e eVarT = i3.t(aVar, x3.h.h(f2), x3.h.h(f2));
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
            float f3 = 48;
            MAAssetComposableKt.MAAssetComposable(vVar.h(i3.t(aVar, x3.h.h(f3), x3.h.h(f3)), aVar2.e()), orionHasPremiumBundleDataConfig.getImageAssetType(), (String) null, (x2.h) null, mVarA, 0, 12);
            mVarA.i();
            e eVarY = i3.y(aVar, 0.0f, x3.h.h(239), 1, (Object) null);
            int i3 = i2 & 14;
            boolean z = i3 == 4 || ((i2 & 8) != 0 && mVarA.P(orionHasPremiumBundleDataConfig));
            Object objN2 = mVarA.N();
            if (z || objN2 == m.a.a()) {
                objN2 = new Function1() { // from class: d00.c
                    public final Object invoke(Object obj2) {
                        return HasPremiumBundleBannerKt.OrionHasPremiumBundleBannerComposable$lambda$1$0$1$0(orionHasPremiumBundleDataConfig, (g0) obj2);
                    }
                };
                mVarA.G(objN2);
            }
            float f4 = (float) 20.5d;
            v vVar3 = vVar;
            int i4 = i2;
            oa.l(orionHasPremiumBundleDataConfig.getPremiumContent().getHeading().getText(), f3.d(g3Var, p2.q(u.f(eVarY, false, (Function1) objN2, 1, (Object) null), x3.h.h(f), x3.h.h(f4), x3.h.h(f), x3.h.h(f4)), 1.0f, false, 2, (Object) null), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, orionHasPremiumBundleDataConfig.getPremiumContent().getHeadingStyle(), mVarA, 0, 0, 65532);
            mVarA = mVarA;
            mVarA.s(673742688);
            boolean z2 = i3 == 4 || ((i4 & 8) != 0 && mVarA.P(orionHasPremiumBundleDataConfig));
            Object objN3 = mVarA.N();
            if (z2 || objN3 == m.a.a()) {
                objN3 = new Function1() { // from class: d00.d
                    public final Object invoke(Object obj2) {
                        return HasPremiumBundleBannerKt.OrionHasPremiumBundleBannerComposable$lambda$1$0$2$0(orionHasPremiumBundleDataConfig, (g0) obj2);
                    }
                };
                mVarA.G(objN3);
            }
            float f5 = 24;
            e eVarT2 = i3.t(u.f(aVar, false, (Function1) objN3, 1, (Object) null), x3.h.h(f5), x3.h.h(f5));
            if (zIsAccessibilityEnabled) {
                mVarA.s(-987122792);
                Function0<Unit> clickHandler2 = orionHasPremiumBundleDataConfig.getClickHandler();
                Object objN4 = mVarA.N();
                if (objN4 == m.a.a()) {
                    objN4 = l.a();
                    mVarA.G(objN4);
                }
                eVarT2 = z.f(eVarT2, (f0.m) objN4, (e1) null, false, (String) null, (j) null, clickHandler2, 28, (Object) null);
                mVarA.q();
            } else {
                mVarA.s(-986847977);
                mVarA.q();
            }
            mVarA.q();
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
            MAAssetComposableKt.MAAssetComposable(vVar3.h(i3.t(aVar, x3.h.h(f), x3.h.h(4)), aVar2.f()), orionHasPremiumBundleDataConfig.getRightImageAssetType(), (String) null, (x2.h) null, mVarA, 0, 12);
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
            w3VarC.a(new Function2() { // from class: d00.e
                public final Object invoke(Object obj2, Object obj3) {
                    return HasPremiumBundleBannerKt.OrionHasPremiumBundleBannerComposable$lambda$2(orionHasPremiumBundleDataConfig, i, (m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionHasPremiumBundleBannerComposable$lambda$1$0$1$0(OrionHasPremiumBundleDataConfig orionHasPremiumBundleDataConfig, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, orionHasPremiumBundleDataConfig.getPremiumContent().getHeading().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionHasPremiumBundleBannerComposable$lambda$1$0$2$0(OrionHasPremiumBundleDataConfig orionHasPremiumBundleDataConfig, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.q0(g0Var, j.b.a());
        g3.d0.f0(g0Var, orionHasPremiumBundleDataConfig.getRightImageAssetAccessibility());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionHasPremiumBundleBannerComposable$lambda$2(OrionHasPremiumBundleDataConfig orionHasPremiumBundleDataConfig, int i, m mVar, int i2) {
        OrionHasPremiumBundleBannerComposable(orionHasPremiumBundleDataConfig, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final boolean isAccessibilityEnabled(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Settings.Secure.getInt(context.getContentResolver(), "accessibility_enabled", 0) == 1;
    }
}
