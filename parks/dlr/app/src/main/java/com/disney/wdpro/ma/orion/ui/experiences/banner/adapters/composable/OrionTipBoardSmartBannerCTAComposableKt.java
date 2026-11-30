package com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.z;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.v1;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.OrionTipBoardSmartBannerCTADelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.OrionTipBoardSmartBannerCTAComposableKt;
import com.disney.wdpro.ma.orion.ui.experiences.banner.common.OrionAnnotatedStringHelper;
import j3.e;
import j3.o0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.h;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.a0;
import n3.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.a;
import u3.k;
import u3.q;
import u3.s;
import u3.u;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\t\u001a\u00020\u00042\b\b\u0001\u0010\b\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerCTADelegateAdapter$Model;", "input", "Lkotlin/Function1;", "", "", "listener", "OrionTipBoardSmartBannerCTAComposable", "(Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerCTADelegateAdapter$Model;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "data", "PreviewOrionTipBoardSmartBannerCTAComposable", "(Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerCTADelegateAdapter$Model;Ln1/m;I)V", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionTipBoardSmartBannerCTAComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTipBoardSmartBannerCTAComposable.kt\ncom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/OrionTipBoardSmartBannerCTAComposableKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,129:1\n87#2:130\n84#2,9:131\n94#2:223\n80#3,6:140\n87#3,3:155\n90#3,2:164\n80#3,6:181\n87#3,3:196\n90#3,2:205\n94#3:217\n94#3:222\n391#4,9:146\n400#4:166\n391#4,9:187\n400#4:207\n401#4,2:215\n401#4,2:220\n4360#5,6:158\n4360#5,6:199\n113#6:167\n113#6:168\n113#6:208\n113#6:209\n113#6:210\n113#6:211\n113#6:212\n113#6:213\n113#6:214\n113#6:219\n1282#7,6:169\n1282#7,6:224\n99#8,6:175\n106#8:218\n*S KotlinDebug\n*F\n+ 1 OrionTipBoardSmartBannerCTAComposable.kt\ncom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/OrionTipBoardSmartBannerCTAComposableKt\n*L\n47#1:130\n47#1:131,9\n47#1:223\n47#1:140,6\n47#1:155,3\n47#1:164,2\n51#1:181,6\n51#1:196,3\n51#1:205,2\n51#1:217\n47#1:222\n47#1:146,9\n47#1:166\n51#1:187,9\n51#1:207\n51#1:215,2\n47#1:220,2\n47#1:158,6\n51#1:199,6\n59#1:167\n60#1:168\n72#1:208\n73#1:209\n74#1:210\n75#1:211\n88#1:212\n90#1:213\n91#1:214\n97#1:219\n63#1:169,6\n126#1:224,6\n51#1:175,6\n51#1:218\n*E\n"})
public final class OrionTipBoardSmartBannerCTAComposableKt {
    public static final void OrionTipBoardSmartBannerCTAComposable(@NotNull final OrionTipBoardSmartBannerCTADelegateAdapter.Model model, @NotNull final Function1<? super Integer, Unit> function1, @Nullable m mVar, final int i) {
        int i2;
        e eVar;
        Intrinsics.checkNotNullParameter(model, "input");
        Intrinsics.checkNotNullParameter(function1, "listener");
        m mVarA = mVar.A(-1457860270);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(model) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function1) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(-1457860270, i2, -1, "com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.OrionTipBoardSmartBannerCTAComposable (OrionTipBoardSmartBannerCTAComposable.kt:37)");
            }
            OrionAnnotatedStringHelper annotatedStringHelper = model.getAnnotatedStringHelper();
            if (annotatedStringHelper == null || (eVar = annotatedStringHelper.getAnnotatedMessage(model.getText().getText(), model.getSpanContent1(), model.getSpanContent2(), model.getTextStyle().getMessageStyle(), model.getTextStyle().getSpanStyle1(), model.getTextStyle().getSpanStyle2())) == null) {
                eVar = new e("", (List) null, 2, (DefaultConstructorMarker) null);
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarH = i3.h(aVar, 0.0f, 1, (Object) null);
            j jVar = j.a;
            j.m mVarK = jVar.k();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarA = c0.a(mVarK, aVar2.k(), mVarA, 0);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = c.e(mVarA, eVarH);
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
            z4.b(mVarA2, d0VarA, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            g0 g0Var = g0.a;
            b2.e.c cVarI = aVar2.i();
            j.e eVarF = jVar.f();
            float f = 7;
            androidx.compose.ui.e eVarC = androidx.compose.foundation.h.c(i3.h(aVar, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.b.k(), o0.h.f(0.0f, 0.0f, x3.h.h(f), x3.h.h(f), 3, (Object) null));
            boolean zP = ((i2 & 112) == 32) | mVarA.P(model);
            Object objN = mVarA.N();
            if (zP || objN == m.a.a()) {
                objN = new Function0() { // from class: e10.a
                    public final Object invoke() {
                        return OrionTipBoardSmartBannerCTAComposableKt.OrionTipBoardSmartBannerCTAComposable$lambda$0$0$0(model, function1);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarJ = z.j(eVarC, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 15, (Object) null);
            d0 d0VarB = c3.b(eVarF, cVarI, mVarA, 54);
            int iHashCode2 = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = c.e(mVarA, eVarJ);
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
            float f2 = 16;
            float f3 = 10;
            oa.m(eVar, f3.d(g3Var, p2.q(aVar, x3.h.h(f2), x3.h.h(f3), x3.h.h(f2), x3.h.h(f3)), 4.5f, false, 2, (Object) null), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, new j3.g3(0L, 0L, (e0) null, (n3.z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, x3.w.i(model.getTextStyle().getLineHeight()), (s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16646143, (DefaultConstructorMarker) null), mVarA, 0, 0, 131068);
            mVarA = mVarA;
            if (model.getNextAsset() != null) {
                mVarA.s(-1251846440);
                MAAssetComposableKt.MAAssetComposable(g3Var.b(i3.i(i3.w(f3.d(g3Var, p2.r(i3.h(aVar, 0.0f, 1, (Object) null), 0.0f, x3.h.h(f3), 0.0f, 0.0f, 13, (Object) null), 1.0f, false, 2, (Object) null), x3.h.h(15)), x3.h.h(12)), aVar2.l()), model.getNextAsset(), (String) null, (x2.h) null, mVarA, 0, 12);
            } else {
                mVarA.s(-1255318998);
            }
            mVarA.q();
            mVarA.i();
            if (model.isOperationalDay()) {
                mVarA.s(1389761724);
                l3.a(i3.i(aVar, x3.h.h(f2)), mVarA, 6);
                OrionTipBoardSmartBannerFooterComposableKt.OrionTipBoardSmartBannerFooterComposable(null, new OrionTipBoardSmartBannerFooterModel(model.getOperationalDayContent().getMessage(), model.getOperationalDayContent().getAssetType(), model.getOperationalDayContent().getMessageStyle()), mVarA, 0, 1);
            } else {
                mVarA.s(1385859878);
            }
            mVarA.q();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: e10.b
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardSmartBannerCTAComposableKt.OrionTipBoardSmartBannerCTAComposable$lambda$1(model, function1, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardSmartBannerCTAComposable$lambda$0$0$0(OrionTipBoardSmartBannerCTADelegateAdapter.Model model, Function1 function1) {
        ClickableConfig clickableConfig = model.getClickableConfig();
        if (clickableConfig != null) {
            function1.invoke(Integer.valueOf(clickableConfig.getId()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardSmartBannerCTAComposable$lambda$1(OrionTipBoardSmartBannerCTADelegateAdapter.Model model, Function1 function1, int i, m mVar, int i2) {
        OrionTipBoardSmartBannerCTAComposable(model, function1, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PreviewOrionTipBoardSmartBannerCTAComposable(@NotNull final OrionTipBoardSmartBannerCTADelegateAdapter.Model model, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(model, "data");
        m mVarA = mVar.A(1014799883);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(model) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(1014799883, i2, -1, "com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.PreviewOrionTipBoardSmartBannerCTAComposable (OrionTipBoardSmartBannerCTAComposable.kt:122)");
            }
            Object objN = mVarA.N();
            if (objN == m.a.a()) {
                objN = new Function1() { // from class: e10.c
                    public final Object invoke(Object obj) {
                        return OrionTipBoardSmartBannerCTAComposableKt.PreviewOrionTipBoardSmartBannerCTAComposable$lambda$0$0(((Integer) obj).intValue());
                    }
                };
                mVarA.G(objN);
            }
            OrionTipBoardSmartBannerCTAComposable(model, (Function1) objN, mVarA, (i2 & 14) | 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: e10.d
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardSmartBannerCTAComposableKt.PreviewOrionTipBoardSmartBannerCTAComposable$lambda$1(model, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewOrionTipBoardSmartBannerCTAComposable$lambda$0$0(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewOrionTipBoardSmartBannerCTAComposable$lambda$1(OrionTipBoardSmartBannerCTADelegateAdapter.Model model, int i, m mVar, int i2) {
        PreviewOrionTipBoardSmartBannerCTAComposable(model, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
