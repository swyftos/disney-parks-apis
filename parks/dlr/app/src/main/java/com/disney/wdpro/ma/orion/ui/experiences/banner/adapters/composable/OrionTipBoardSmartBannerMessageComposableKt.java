package com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v1;
import c1.oa;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.OrionTipBoardSmartBannerMessageDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.OrionTipBoardSmartBannerMessageComposableKt;
import com.disney.wdpro.ma.orion.ui.experiences.banner.common.OrionAnnotatedStringHelper;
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
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.z;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\b\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerMessageDelegateAdapter$Model;", "data", "", "OrionTipBoardSmartBannerMessageComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerMessageDelegateAdapter$Model;Ln1/m;II)V", "config", "Preview_OrionTipBoardSmartBannerMessageComposable", "(Lcom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/OrionTipBoardSmartBannerMessageDelegateAdapter$Model;Ln1/m;I)V", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionTipBoardSmartBannerMessageComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTipBoardSmartBannerMessageComposable.kt\ncom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/OrionTipBoardSmartBannerMessageComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,80:1\n113#2:81\n113#2:82\n113#2:120\n113#2:121\n113#2:122\n113#2:123\n99#3:83\n96#3,9:84\n106#3:127\n80#4,6:93\n87#4,3:108\n90#4,2:117\n94#4:126\n391#5,9:99\n400#5:119\n401#5,2:124\n4360#6,6:111\n*S KotlinDebug\n*F\n+ 1 OrionTipBoardSmartBannerMessageComposable.kt\ncom/disney/wdpro/ma/orion/ui/experiences/banner/adapters/composable/OrionTipBoardSmartBannerMessageComposableKt\n*L\n45#1:81\n46#1:82\n52#1:120\n53#1:121\n54#1:122\n55#1:123\n38#1:83\n38#1:84,9\n38#1:127\n38#1:93,6\n38#1:108,3\n38#1:117,2\n38#1:126\n38#1:99,9\n38#1:119\n38#1:124,2\n38#1:111,6\n*E\n"})
public final class OrionTipBoardSmartBannerMessageComposableKt {
    public static final void OrionTipBoardSmartBannerMessageComposable(@Nullable e eVar, @NotNull final OrionTipBoardSmartBannerMessageDelegateAdapter.Model model, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        m mVar2;
        final e eVar3;
        j3.e eVar4;
        Intrinsics.checkNotNullParameter(model, "data");
        m mVarA = mVar.A(1413001016);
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
            i3 |= mVarA.P(model) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            e eVar5 = i4 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(1413001016, i3, -1, "com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.OrionTipBoardSmartBannerMessageComposable (OrionTipBoardSmartBannerMessageComposable.kt:30)");
            }
            OrionAnnotatedStringHelper annotatedStringHelper = model.getAnnotatedStringHelper();
            if (annotatedStringHelper == null || (eVar4 = OrionAnnotatedStringHelper.getAnnotatedMessage$default(annotatedStringHelper, model.getMessage().getText(), model.getSpan(), null, model.getCtaHeadingStyle().getStyle(), model.getCtaHeadingStyle().getSpanStyle(), null, 36, null)) == null) {
                eVar4 = new j3.e("", (List) null, 2, (DefaultConstructorMarker) null);
            }
            b2.e.c cVarI = b2.e.a.i();
            float f = 7;
            e eVarC = h.c(i3.h(eVar5, 0.0f, 1, (Object) null), i0.b.k(), o0.h.f(x3.h.h(f), x3.h.h(f), 0.0f, 0.0f, 12, (Object) null));
            d0 d0VarB = c3.b(j.a.j(), cVarI, mVarA, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarC);
            g.a aVar = g.k0;
            Function0 function0A = aVar.a();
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
            z4.b(mVarA2, d0VarB, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            g3 g3Var = g3.a;
            float f2 = 16;
            float f3 = 12;
            mVar2 = mVarA;
            eVar3 = eVar5;
            oa.m(eVar4, p2.q(e.a, x3.h.h(f2), x3.h.h(f3), x3.h.h(f2), x3.h.h(f3)), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, new j3.g3(0L, 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, x3.w.i(model.getCtaHeadingStyle().getLineHeight()), (s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16646143, (DefaultConstructorMarker) null), mVar2, 0, 0, 131068);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: e10.g
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardSmartBannerMessageComposableKt.OrionTipBoardSmartBannerMessageComposable$lambda$1(eVar3, model, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionTipBoardSmartBannerMessageComposable$lambda$1(e eVar, OrionTipBoardSmartBannerMessageDelegateAdapter.Model model, int i, int i2, m mVar, int i3) {
        OrionTipBoardSmartBannerMessageComposable(eVar, model, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void Preview_OrionTipBoardSmartBannerMessageComposable(@NotNull final OrionTipBoardSmartBannerMessageDelegateAdapter.Model model, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(model, "config");
        m mVarA = mVar.A(-260355000);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(model) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-260355000, i2, -1, "com.disney.wdpro.ma.orion.ui.experiences.banner.adapters.composable.Preview_OrionTipBoardSmartBannerMessageComposable (OrionTipBoardSmartBannerMessageComposable.kt:74)");
            }
            OrionTipBoardSmartBannerMessageComposable(null, model, mVarA, (i2 << 3) & 112, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: e10.h
                public final Object invoke(Object obj, Object obj2) {
                    return OrionTipBoardSmartBannerMessageComposableKt.Preview_OrionTipBoardSmartBannerMessageComposable$lambda$0(model, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview_OrionTipBoardSmartBannerMessageComposable$lambda$0(OrionTipBoardSmartBannerMessageDelegateAdapter.Model model, int i, m mVar, int i2) {
        Preview_OrionTipBoardSmartBannerMessageComposable(model, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
