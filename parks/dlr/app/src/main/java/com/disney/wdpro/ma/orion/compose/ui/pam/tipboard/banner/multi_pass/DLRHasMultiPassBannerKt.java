package com.disney.wdpro.ma.orion.compose.ui.pam.tipboard.banner.multi_pass;

import android.graphics.Color;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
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
import com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.banner.OrionDLRHasMultiPassBundleDataConfig;
import com.disney.wdpro.ma.orion.compose.ui.pam.tipboard.banner.multi_pass.DLRHasMultiPassBannerKt;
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
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionDLRHasMultiPassBundleDataConfig;", "dataConfig", "", "OrionDLRHasMultiPassBannerComposable", "(Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionDLRHasMultiPassBundleDataConfig;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDLRHasMultiPassBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DLRHasMultiPassBanner.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/tipboard/banner/multi_pass/DLRHasMultiPassBannerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,128:1\n1282#2,6:129\n1282#2,6:210\n113#3:135\n113#3:136\n118#3:207\n118#3:208\n113#3:209\n113#3:253\n113#3:291\n113#3:330\n113#3:335\n113#3:336\n113#3:374\n70#4:137\n67#4,9:138\n70#4:293\n67#4,9:294\n77#4:334\n70#4:337\n67#4,9:338\n77#4:378\n77#4:390\n80#5,6:147\n87#5,3:162\n90#5,2:171\n80#5,6:180\n87#5,3:195\n90#5,2:204\n80#5,6:222\n87#5,3:237\n90#5,2:246\n94#5:251\n80#5,6:264\n87#5,3:279\n90#5,2:288\n80#5,6:303\n87#5,3:318\n90#5,2:327\n94#5:333\n80#5,6:347\n87#5,3:362\n90#5,2:371\n94#5:377\n94#5:381\n94#5:385\n94#5:389\n391#6,9:153\n400#6:173\n391#6,9:186\n400#6:206\n391#6,9:228\n400#6,3:248\n391#6,9:270\n400#6:290\n391#6,9:309\n400#6:329\n401#6,2:331\n391#6,9:353\n400#6:373\n401#6,2:375\n401#6,2:379\n401#6,2:383\n401#6,2:387\n4360#7,6:165\n4360#7,6:198\n4360#7,6:240\n4360#7,6:282\n4360#7,6:321\n4360#7,6:365\n99#8,6:174\n99#8:254\n96#8,9:255\n106#8:382\n106#8:386\n87#9,6:216\n94#9:252\n404#10:292\n*S KotlinDebug\n*F\n+ 1 DLRHasMultiPassBanner.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/tipboard/banner/multi_pass/DLRHasMultiPassBannerKt\n*L\n35#1:129,6\n77#1:210,6\n60#1:135\n61#1:136\n73#1:207\n74#1:208\n75#1:209\n93#1:253\n98#1:291\n105#1:330\n113#1:335\n114#1:336\n118#1:374\n37#1:137\n37#1:138,9\n96#1:293\n96#1:294,9\n96#1:334\n111#1:337\n111#1:338,9\n111#1:378\n37#1:390\n37#1:147,6\n37#1:162,3\n37#1:171,2\n65#1:180,6\n65#1:195,3\n65#1:204,2\n70#1:222,6\n70#1:237,3\n70#1:246,2\n70#1:251\n92#1:264,6\n92#1:279,3\n92#1:288,2\n96#1:303,6\n96#1:318,3\n96#1:327,2\n96#1:333\n111#1:347,6\n111#1:362,3\n111#1:371,2\n111#1:377\n92#1:381\n65#1:385\n37#1:389\n37#1:153,9\n37#1:173\n65#1:186,9\n65#1:206\n70#1:228,9\n70#1:248,3\n92#1:270,9\n92#1:290\n96#1:309,9\n96#1:329\n96#1:331,2\n111#1:353,9\n111#1:373\n111#1:375,2\n92#1:379,2\n65#1:383,2\n37#1:387,2\n37#1:165,6\n65#1:198,6\n70#1:240,6\n92#1:282,6\n96#1:321,6\n111#1:365,6\n65#1:174,6\n92#1:254\n92#1:255,9\n92#1:382\n65#1:386\n70#1:216,6\n70#1:252\n100#1:292\n*E\n"})
public final class DLRHasMultiPassBannerKt {
    public static final void OrionDLRHasMultiPassBannerComposable(@NotNull final OrionDLRHasMultiPassBundleDataConfig orionDLRHasMultiPassBundleDataConfig, @Nullable m mVar, final int i) {
        int i2;
        m mVar2;
        Intrinsics.checkNotNullParameter(orionDLRHasMultiPassBundleDataConfig, "dataConfig");
        m mVarA = mVar.A(-1356707201);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? mVarA.changed(orionDLRHasMultiPassBundleDataConfig) : mVarA.P(orionDLRHasMultiPassBundleDataConfig) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-1356707201, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.tipboard.banner.multi_pass.OrionDLRHasMultiPassBannerComposable (DLRHasMultiPassBanner.kt:32)");
            }
            Object objN = mVarA.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = l.a();
                mVarA.G(objN);
            }
            e.a aVar2 = e.a;
            float f = 16;
            e eVarH = i3.h(p2.r(z.f(h.b(aVar2, a0.a.i(a0.b, CollectionsKt.listOf(new i0[]{i0.m(k0.d(4292143359L)), i0.m(k0.d(4292143359L)), i0.m(k0.d(4292406015L)), i0.m(k0.d(4292668671L)), i0.m(k0.d(4292931327L)), i0.m(k0.d(4293259775L)), i0.m(k0.d(4293522431L)), i0.m(k0.d(4293785087L)), i0.m(k0.d(4294113535L))}), 0.0f, 0.0f, 0, 14, (Object) null), (x1) null, 0.0f, 6, (Object) null), (f0.m) objN, (e1) null, false, (String) null, (j) null, orionDLRHasMultiPassBundleDataConfig.getClickHandler(), 28, (Object) null), x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null), 0.0f, 1, (Object) null);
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
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.f fVarH = jVar.h();
            e eVarH2 = i3.h(aVar2, 0.0f, 1, (Object) null);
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
            float f2 = (float) 20.5d;
            e eVarR = p2.r(aVar2, 0.0f, x3.h.h(f2), x3.h.h(f), x3.h.h(f2), 1, (Object) null);
            boolean z = (i2 & 14) == 4 || ((i2 & 8) != 0 && mVarA.P(orionDLRHasMultiPassBundleDataConfig));
            Object objN2 = mVarA.N();
            if (z || objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: b00.a
                    public final Object invoke(Object obj) {
                        return DLRHasMultiPassBannerKt.OrionDLRHasMultiPassBannerComposable$lambda$1$0$0$0(orionDLRHasMultiPassBundleDataConfig, (g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            e eVarF = u.f(eVarR, false, (Function1) objN2, 1, (Object) null);
            d0 d0VarA = c0.a(jVar.e(), aVar3.k(), mVarA, 54);
            int iHashCode3 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF3 = mVarA.f();
            e eVarE3 = c.e(mVarA, eVarF);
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
            z4.b(mVarA4, d0VarA, aVar4.e());
            z4.b(mVarA4, i0VarF3, aVar4.g());
            Function2 function2B3 = aVar4.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                mVarA4.G(Integer.valueOf(iHashCode3));
                mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA4, eVarE3, aVar4.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            oa.l(orionDLRHasMultiPassBundleDataConfig.getMultiPassContent().getHeading().getText(), (e) null, 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, orionDLRHasMultiPassBundleDataConfig.getMultiPassContent().getHeadingStyle(), mVarA, 0, 0, 65534);
            oa.l(orionDLRHasMultiPassBundleDataConfig.getMultiPassContent().getTime(), (e) null, 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, orionDLRHasMultiPassBundleDataConfig.getMultiPassContent().getTimeTextStyle(), mVarA, 0, 0, 65534);
            mVarA.i();
            float f3 = 4;
            e eVarR2 = p2.r(aVar2, 0.0f, 0.0f, x3.h.h(f3), 0.0f, 11, (Object) null);
            d0 d0VarB2 = c3.b(jVar.j(), aVar3.i(), mVarA, 48);
            int iHashCode4 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF4 = mVarA.f();
            e eVarE4 = c.e(mVarA, eVarR2);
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
            z4.b(mVarA5, d0VarB2, aVar4.e());
            z4.b(mVarA5, i0VarF4, aVar4.g());
            Function2 function2B4 = aVar4.b();
            if (mVarA5.z() || !Intrinsics.areEqual(mVarA5.N(), Integer.valueOf(iHashCode4))) {
                mVarA5.G(Integer.valueOf(iHashCode4));
                mVarA5.c(Integer.valueOf(iHashCode4), function2B4);
            }
            z4.b(mVarA5, eVarE4, aVar4.f());
            float f4 = 48;
            e eVarD = h.d(i3.t(aVar2, x3.h.h(f4), x3.h.h(f4)), k0.b(Color.parseColor(orionDLRHasMultiPassBundleDataConfig.getMultiPassContent().getImageTextColor())), (x1) null, 2, (Object) null);
            d0 d0VarI2 = q.i(aVar3.o(), false);
            int iHashCode5 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF5 = mVarA.f();
            e eVarE5 = c.e(mVarA, eVarD);
            Function0 function0A5 = aVar4.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A5);
            } else {
                mVarA.g();
            }
            m mVarA6 = z4.a(mVarA);
            z4.b(mVarA6, d0VarI2, aVar4.e());
            z4.b(mVarA6, i0VarF5, aVar4.g());
            Function2 function2B5 = aVar4.b();
            if (mVarA6.z() || !Intrinsics.areEqual(mVarA6.N(), Integer.valueOf(iHashCode5))) {
                mVarA6.G(Integer.valueOf(iHashCode5));
                mVarA6.c(Integer.valueOf(iHashCode5), function2B5);
            }
            z4.b(mVarA6, eVarE5, aVar4.f());
            float f5 = 24;
            oa.l(orionDLRHasMultiPassBundleDataConfig.getMultiPassContent().getImageText(), wVar.h(i3.t(aVar2, x3.h.h(26), x3.h.h(f5)), aVar3.e()), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, orionDLRHasMultiPassBundleDataConfig.getMultiPassContent().getImageTextStyle(), mVarA, 0, 0, 65532);
            mVarA.i();
            e eVarR3 = p2.r(i3.t(aVar2, x3.h.h(f5), x3.h.h(f5)), x3.h.h(f), 0.0f, 0.0f, 0.0f, 14, (Object) null);
            d0 d0VarI3 = q.i(aVar3.o(), false);
            int iHashCode6 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF6 = mVarA.f();
            e eVarE6 = c.e(mVarA, eVarR3);
            Function0 function0A6 = aVar4.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A6);
            } else {
                mVarA.g();
            }
            m mVarA7 = z4.a(mVarA);
            z4.b(mVarA7, d0VarI3, aVar4.e());
            z4.b(mVarA7, i0VarF6, aVar4.g());
            Function2 function2B6 = aVar4.b();
            if (mVarA7.z() || !Intrinsics.areEqual(mVarA7.N(), Integer.valueOf(iHashCode6))) {
                mVarA7.G(Integer.valueOf(iHashCode6));
                mVarA7.c(Integer.valueOf(iHashCode6), function2B6);
            }
            z4.b(mVarA7, eVarE6, aVar4.f());
            MAAssetComposableKt.MAAssetComposable(wVar.h(i3.t(aVar2, x3.h.h(f), x3.h.h(f3)), aVar3.e()), orionDLRHasMultiPassBundleDataConfig.getRightImageAssetType(), (String) null, (x2.h) null, mVarA, 0, 12);
            mVar2 = mVarA;
            mVar2.i();
            mVar2.i();
            mVar2.i();
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: b00.b
                public final Object invoke(Object obj, Object obj2) {
                    return DLRHasMultiPassBannerKt.OrionDLRHasMultiPassBannerComposable$lambda$2(orionDLRHasMultiPassBundleDataConfig, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionDLRHasMultiPassBannerComposable$lambda$1$0$0$0(OrionDLRHasMultiPassBundleDataConfig orionDLRHasMultiPassBundleDataConfig, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, orionDLRHasMultiPassBundleDataConfig.getMultiPassContent().getHeading().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionDLRHasMultiPassBannerComposable$lambda$2(OrionDLRHasMultiPassBundleDataConfig orionDLRHasMultiPassBundleDataConfig, int i, m mVar, int i2) {
        OrionDLRHasMultiPassBannerComposable(orionDLRHasMultiPassBundleDataConfig, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
