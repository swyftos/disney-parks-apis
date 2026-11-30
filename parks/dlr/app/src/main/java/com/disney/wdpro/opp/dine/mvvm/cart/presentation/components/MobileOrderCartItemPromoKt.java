package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.l3;
import c1.oa;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemPromoModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "MobileOrderCartItemPromo", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemPromoModel;Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderCartItemPromo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderCartItemPromo.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemPromoKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,55:1\n113#2:56\n99#3:57\n96#3,9:58\n106#3:97\n80#4,6:67\n87#4,3:82\n90#4,2:91\n94#4:96\n391#5,9:73\n400#5,3:93\n4360#6,6:85\n*S KotlinDebug\n*F\n+ 1 MobileOrderCartItemPromo.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemPromoKt\n*L\n35#1:56\n34#1:57\n34#1:58,9\n34#1:97\n34#1:67,6\n34#1:82,3\n34#1:91,2\n34#1:96\n34#1:73,9\n34#1:93,3\n34#1:85,6\n*E\n"})
public final class MobileOrderCartItemPromoKt {
    public static final void MobileOrderCartItemPromo(@NotNull final MobileOrderCartItemPromoModel mobileOrderCartItemPromoModel, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(mobileOrderCartItemPromoModel, "model");
        n1.m mVarA = mVar.A(1311463397);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(mobileOrderCartItemPromoModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1311463397, i2, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItemPromo (MobileOrderCartItemPromo.kt:32)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(aVar, 0.0f, x3.h.h(8), 0.0f, 0.0f, 13, (Object) null);
            x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.l(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarR);
            z2.g.a aVar2 = z2.g.k0;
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
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            oa.l(mobileOrderCartItemPromoModel.getPromoName(), androidx.compose.foundation.q0.b(aVar, true, (f0.m) null, 2, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.sb_AB, mVarA, 0), x3.w.i(12), (n3.e0) null, (n3.z) null, (n3.a0) null, xp.c.c(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVarA, 48, 0, 65532);
            l3.a(f3.d(g3Var, aVar, 1.0f, false, 2, (Object) null), mVarA, 0);
            mVar2 = mVarA;
            oa.l(mobileOrderCartItemPromoModel.getPromoValue(), androidx.compose.foundation.q0.b(aVar, true, (f0.m) null, 2, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.snowball_selected_grey, mVarA, 0), x3.w.i(12), (n3.e0) null, (n3.z) null, (n3.a0) null, xp.c.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar2, 48, 0, 65532);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.m0
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartItemPromoKt.MobileOrderCartItemPromo$lambda$1(mobileOrderCartItemPromoModel, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemPromo$lambda$1(MobileOrderCartItemPromoModel mobileOrderCartItemPromoModel, int i, n1.m mVar, int i2) {
        MobileOrderCartItemPromo(mobileOrderCartItemPromoModel, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
