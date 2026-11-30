package com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.OrionTipBoardSmartBannerFooterComposableKt;
import kotlin.Metadata;
import kotlin.Unit;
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
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\b\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/OrionTipBoardSmartBannerFooterModel;", "data", "", "OrionTipBoardSmartBannerFooterComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/OrionTipBoardSmartBannerFooterModel;Ln1/m;II)V", "config", "Preview_OrionTipBoardSmartBannerFooterComposable", "(Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/OrionTipBoardSmartBannerFooterModel;Ln1/m;I)V", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionTipBoardSmartBannerFooterComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTipBoardSmartBannerFooterComposable.kt\ncom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/OrionTipBoardSmartBannerFooterComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,90:1\n113#2:91\n113#2:128\n113#2:129\n113#2:130\n113#2:131\n113#2:132\n113#2:133\n99#3:92\n97#3,8:93\n106#3:137\n80#4,6:101\n87#4,3:116\n90#4,2:125\n94#4:136\n391#5,9:107\n400#5:127\n401#5,2:134\n4360#6,6:119\n*S KotlinDebug\n*F\n+ 1 OrionTipBoardSmartBannerFooterComposable.kt\ncom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/OrionTipBoardSmartBannerFooterComposableKt\n*L\n37#1:91\n44#1:128\n45#1:129\n47#1:130\n55#1:131\n56#1:132\n57#1:133\n34#1:92\n34#1:93,8\n34#1:137\n34#1:101,6\n34#1:116,3\n34#1:125,2\n34#1:136\n34#1:107,9\n34#1:127\n34#1:134,2\n34#1:119,6\n*E\n"})
public final class OrionTipBoardSmartBannerFooterComposableKt {
    public static final void OrionTipBoardSmartBannerFooterComposable(@Nullable e eVar, @NotNull final OrionTipBoardSmartBannerFooterModel orionTipBoardSmartBannerFooterModel, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        final e eVar3;
        Intrinsics.checkNotNullParameter(orionTipBoardSmartBannerFooterModel, "data");
        m mVarA = mVar.A(88496480);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(orionTipBoardSmartBannerFooterModel) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            e eVar4 = i4 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(88496480, i3, -1, "com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.OrionTipBoardSmartBannerFooterComposable (OrionTipBoardSmartBannerFooterComposable.kt:32)");
            }
            e eVarC = h.c(i3.h(eVar4, 0.0f, 1, (Object) null), i0.b.k(), o0.h.d(x3.h.h(6)));
            j.f fVarH = j.a.h();
            b2.e.a aVar = b2.e.a;
            d0 d0VarB = c3.b(fVarH, aVar.l(), mVarA, 6);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarC);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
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
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            float f = 10;
            MAAssetComposableKt.MAAssetComposable(g3Var.b(p2.r(i3.i(i3.w(f3.d(g3Var, e.a, 1.0f, false, 2, (Object) null), x3.h.h(19)), x3.h.h(13)), x3.h.h(f), 0.0f, 0.0f, 0.0f, 14, (Object) null), aVar.i()), orionTipBoardSmartBannerFooterModel.getAssetType(), (String) null, (x2.h) null, mVarA, 0, 12);
            eVar3 = eVar4;
            oa.l(orionTipBoardSmartBannerFooterModel.getMessage().getText(), p2.r(f3.d(g3Var, eVar4, 7.0f, false, 2, (Object) null), 0.0f, x3.h.h(f), x3.h.h(16), x3.h.h(f), 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, orionTipBoardSmartBannerFooterModel.getMessageStyle().getFooterMessageStyle(), mVarA, 0, 0, 65532);
            mVarA = mVarA;
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: e10.f
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardSmartBannerFooterComposableKt.OrionTipBoardSmartBannerFooterComposable$lambda$1(eVar3, orionTipBoardSmartBannerFooterModel, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardSmartBannerFooterComposable$lambda$1(e eVar, OrionTipBoardSmartBannerFooterModel orionTipBoardSmartBannerFooterModel, int i, int i2, m mVar, int i3) {
        OrionTipBoardSmartBannerFooterComposable(eVar, orionTipBoardSmartBannerFooterModel, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void Preview_OrionTipBoardSmartBannerFooterComposable(@NotNull final OrionTipBoardSmartBannerFooterModel orionTipBoardSmartBannerFooterModel, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(orionTipBoardSmartBannerFooterModel, "config");
        m mVarA = mVar.A(-2089646638);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(orionTipBoardSmartBannerFooterModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-2089646638, i2, -1, "com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.Preview_OrionTipBoardSmartBannerFooterComposable (OrionTipBoardSmartBannerFooterComposable.kt:84)");
            }
            OrionTipBoardSmartBannerFooterComposable(null, orionTipBoardSmartBannerFooterModel, mVarA, (i2 << 3) & 112, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: e10.e
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardSmartBannerFooterComposableKt.Preview_OrionTipBoardSmartBannerFooterComposable$lambda$0(orionTipBoardSmartBannerFooterModel, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview_OrionTipBoardSmartBannerFooterComposable$lambda$0(OrionTipBoardSmartBannerFooterModel orionTipBoardSmartBannerFooterModel, int i, m mVar, int i2) {
        Preview_OrionTipBoardSmartBannerFooterComposable(orionTipBoardSmartBannerFooterModel, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
