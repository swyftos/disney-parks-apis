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
import com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.banner.OrionHasMultiPassBundleDataConfig;
import com.disney.wdpro.ma.orion.compose.ui.pam.tipboard.banner.multi_pass.HasMultiPassBannerKt;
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
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionHasMultiPassBundleDataConfig;", "dataConfig", "", "OrionHasMultiPassBannerComposable", "(Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/banner/OrionHasMultiPassBundleDataConfig;Ln1/m;I)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHasMultiPassBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HasMultiPassBanner.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/tipboard/banner/multi_pass/HasMultiPassBannerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,120:1\n1282#2,6:121\n1282#2,6:202\n113#3:127\n113#3:128\n118#3:199\n118#3:200\n113#3:201\n113#3:245\n113#3:283\n113#3:322\n113#3:327\n113#3:328\n113#3:366\n70#4:129\n67#4,9:130\n70#4:285\n67#4,9:286\n77#4:326\n70#4:329\n67#4,9:330\n77#4:370\n77#4:382\n80#5,6:139\n87#5,3:154\n90#5,2:163\n80#5,6:172\n87#5,3:187\n90#5,2:196\n80#5,6:214\n87#5,3:229\n90#5,2:238\n94#5:243\n80#5,6:256\n87#5,3:271\n90#5,2:280\n80#5,6:295\n87#5,3:310\n90#5,2:319\n94#5:325\n80#5,6:339\n87#5,3:354\n90#5,2:363\n94#5:369\n94#5:373\n94#5:377\n94#5:381\n391#6,9:145\n400#6:165\n391#6,9:178\n400#6:198\n391#6,9:220\n400#6,3:240\n391#6,9:262\n400#6:282\n391#6,9:301\n400#6:321\n401#6,2:323\n391#6,9:345\n400#6:365\n401#6,2:367\n401#6,2:371\n401#6,2:375\n401#6,2:379\n4360#7,6:157\n4360#7,6:190\n4360#7,6:232\n4360#7,6:274\n4360#7,6:313\n4360#7,6:357\n99#8,6:166\n99#8:246\n96#8,9:247\n106#8:374\n106#8:378\n87#9,6:208\n94#9:244\n404#10:284\n*S KotlinDebug\n*F\n+ 1 HasMultiPassBanner.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/tipboard/banner/multi_pass/HasMultiPassBannerKt\n*L\n48#1:121,6\n69#1:202,6\n52#1:127\n53#1:128\n65#1:199\n66#1:200\n67#1:201\n85#1:245\n90#1:283\n97#1:322\n105#1:327\n106#1:328\n110#1:366\n34#1:129\n34#1:130,9\n88#1:285\n88#1:286,9\n88#1:326\n103#1:329\n103#1:330,9\n103#1:370\n34#1:382\n34#1:139,6\n34#1:154,3\n34#1:163,2\n57#1:172,6\n57#1:187,3\n57#1:196,2\n62#1:214,6\n62#1:229,3\n62#1:238,2\n62#1:243\n84#1:256,6\n84#1:271,3\n84#1:280,2\n88#1:295,6\n88#1:310,3\n88#1:319,2\n88#1:325\n103#1:339,6\n103#1:354,3\n103#1:363,2\n103#1:369\n84#1:373\n57#1:377\n34#1:381\n34#1:145,9\n34#1:165\n57#1:178,9\n57#1:198\n62#1:220,9\n62#1:240,3\n84#1:262,9\n84#1:282\n88#1:301,9\n88#1:321\n88#1:323,2\n103#1:345,9\n103#1:365\n103#1:367,2\n84#1:371,2\n57#1:375,2\n34#1:379,2\n34#1:157,6\n57#1:190,6\n62#1:232,6\n84#1:274,6\n88#1:313,6\n103#1:357,6\n57#1:166,6\n84#1:246\n84#1:247,9\n84#1:374\n57#1:378\n62#1:208,6\n62#1:244\n92#1:284\n*E\n"})
public final class HasMultiPassBannerKt {
    public static final void OrionHasMultiPassBannerComposable(@NotNull final OrionHasMultiPassBundleDataConfig orionHasMultiPassBundleDataConfig, @Nullable m mVar, final int i) {
        int i2;
        m mVar2;
        Intrinsics.checkNotNullParameter(orionHasMultiPassBundleDataConfig, "dataConfig");
        m mVarA = mVar.A(-1984114567);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? mVarA.changed(orionHasMultiPassBundleDataConfig) : mVarA.P(orionHasMultiPassBundleDataConfig) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-1984114567, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.tipboard.banner.multi_pass.OrionHasMultiPassBannerComposable (HasMultiPassBanner.kt:32)");
            }
            e.a aVar = e.a;
            e eVarB = h.b(aVar, a0.a.i(a0.b, CollectionsKt.listOf(new i0[]{i0.m(k0.d(4292143359L)), i0.m(k0.d(4292143359L)), i0.m(k0.d(4292406015L)), i0.m(k0.d(4292668671L))}), 0.0f, 0.0f, 0, 14, (Object) null), (x1) null, 0.0f, 6, (Object) null);
            Function0<Unit> clickHandler = orionHasMultiPassBundleDataConfig.getClickHandler();
            Object objN = mVarA.N();
            m.a aVar2 = m.a;
            if (objN == aVar2.a()) {
                objN = l.a();
                mVarA.G(objN);
            }
            e eVarF = z.f(eVarB, (f0.m) objN, (e1) null, false, (String) null, (j) null, clickHandler, 28, (Object) null);
            float f = 16;
            e eVarH = i3.h(p2.r(eVarF, x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null), 0.0f, 1, (Object) null);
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
            float f2 = (float) 20.5d;
            e eVarR = p2.r(aVar, 0.0f, x3.h.h(f2), x3.h.h(f), x3.h.h(f2), 1, (Object) null);
            boolean z = (i2 & 14) == 4 || ((i2 & 8) != 0 && mVarA.P(orionHasMultiPassBundleDataConfig));
            Object objN2 = mVarA.N();
            if (z || objN2 == aVar2.a()) {
                objN2 = new Function1() { // from class: b00.c
                    public final Object invoke(Object obj) {
                        return HasMultiPassBannerKt.OrionHasMultiPassBannerComposable$lambda$1$0$0$0(orionHasMultiPassBundleDataConfig, (g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            e eVarF2 = u.f(eVarR, false, (Function1) objN2, 1, (Object) null);
            d0 d0VarA = c0.a(jVar.e(), aVar3.k(), mVarA, 54);
            int iHashCode3 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF3 = mVarA.f();
            e eVarE3 = c.e(mVarA, eVarF2);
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
            oa.l(orionHasMultiPassBundleDataConfig.getMultiPassContent().getHeading().getText(), (e) null, 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, orionHasMultiPassBundleDataConfig.getMultiPassContent().getHeadingStyle(), mVarA, 0, 0, 65534);
            oa.l(orionHasMultiPassBundleDataConfig.getMultiPassContent().getTime(), (e) null, 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, orionHasMultiPassBundleDataConfig.getMultiPassContent().getTimeTextStyle(), mVarA, 0, 0, 65534);
            mVarA.i();
            float f3 = 4;
            e eVarR2 = p2.r(aVar, 0.0f, 0.0f, x3.h.h(f3), 0.0f, 11, (Object) null);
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
            e eVarD = h.d(i3.t(aVar, x3.h.h(f4), x3.h.h(f4)), k0.b(Color.parseColor(orionHasMultiPassBundleDataConfig.getMultiPassContent().getImageTextColor())), (x1) null, 2, (Object) null);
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
            oa.l(orionHasMultiPassBundleDataConfig.getMultiPassContent().getImageText(), wVar.h(i3.t(aVar, x3.h.h(26), x3.h.h(f5)), aVar3.e()), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, orionHasMultiPassBundleDataConfig.getMultiPassContent().getImageTextStyle(), mVarA, 0, 0, 65532);
            mVarA.i();
            e eVarR3 = p2.r(i3.t(aVar, x3.h.h(f5), x3.h.h(f5)), x3.h.h(f), 0.0f, 0.0f, 0.0f, 14, (Object) null);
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
            MAAssetComposableKt.MAAssetComposable(wVar.h(i3.t(aVar, x3.h.h(f), x3.h.h(f3)), aVar3.e()), orionHasMultiPassBundleDataConfig.getRightImageAssetType(), (String) null, (x2.h) null, mVarA, 0, 12);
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
            w3VarC.a(new Function2() { // from class: b00.d
                public final Object invoke(Object obj, Object obj2) {
                    return HasMultiPassBannerKt.OrionHasMultiPassBannerComposable$lambda$2(orionHasMultiPassBundleDataConfig, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionHasMultiPassBannerComposable$lambda$1$0$0$0(OrionHasMultiPassBundleDataConfig orionHasMultiPassBundleDataConfig, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, orionHasMultiPassBundleDataConfig.getMultiPassContent().getHeading().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionHasMultiPassBannerComposable$lambda$2(OrionHasMultiPassBundleDataConfig orionHasMultiPassBundleDataConfig, int i, m mVar, int i2) {
        OrionHasMultiPassBannerComposable(orionHasMultiPassBundleDataConfig, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
