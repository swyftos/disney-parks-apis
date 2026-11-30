package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import c1.oa;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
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

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a)\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "itemName", "itemPrice", "itemPriceForAccessibility", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "MobileOrderCartItemTitle", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ln1/m;I)V", "MobileOrderCartItemTitlePreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderCartItemTitle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderCartItemTitle.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemTitleKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,77:1\n113#2:78\n113#2:79\n113#2:123\n113#2:124\n99#3:80\n96#3,9:81\n106#3:134\n80#4,6:90\n87#4,3:105\n90#4,2:114\n94#4:133\n391#5,9:96\n400#5:116\n401#5,2:131\n4360#6,6:108\n1282#7,6:117\n1282#7,6:125\n*S KotlinDebug\n*F\n+ 1 MobileOrderCartItemTitle.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemTitleKt\n*L\n37#1:78\n38#1:79\n52#1:123\n60#1:124\n35#1:80\n35#1:81,9\n35#1:134\n35#1:90,6\n35#1:105,3\n35#1:114,2\n35#1:133\n35#1:96,9\n35#1:116\n35#1:131,2\n35#1:108,6\n45#1:117,6\n62#1:125,6\n*E\n"})
public final class MobileOrderCartItemTitleKt {
    public static final void MobileOrderCartItemTitle(@NotNull final String str, @Nullable String str2, @NotNull String str3, @Nullable n1.m mVar, final int i) {
        int i2;
        final String str4;
        final String str5;
        n1.m mVar2;
        final String str6;
        Intrinsics.checkNotNullParameter(str, "itemName");
        Intrinsics.checkNotNullParameter(str3, "itemPriceForAccessibility");
        n1.m mVarA = mVar.A(962263071);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(str3) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(962263071, i2, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItemTitle (MobileOrderCartItemTitle.kt:33)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            float f = 16;
            androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(aVar, 0.0f, x3.h.h(8), 0.0f, x3.h.h(f), 5, (Object) null);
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
            androidx.compose.ui.e eVarB = androidx.compose.foundation.q0.b(f3.d(g3.a, aVar, 1.0f, false, 2, (Object) null), true, (f0.m) null, 2, (Object) null);
            Object objN = mVarA.N();
            n1.m.a aVar3 = n1.m.a;
            if (objN == aVar3.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.q0
                    public final Object invoke(Object obj) {
                        return MobileOrderCartItemTitleKt.MobileOrderCartItemTitle$lambda$0$0$0((g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            int i3 = i2;
            oa.l(str, g3.u.f(eVarB, false, (Function1) objN, 1, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.text_dark_blue, mVarA, 0), x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, nq.c.c(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVarA, i2 & 14, 0, 65532);
            l3.a(i3.r(aVar, x3.h.h(f)), mVarA, 6);
            str4 = str2;
            String str7 = str4 == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str4;
            j3.g3 g3Var = new j3.g3(e3.a.a(R.color.opp_dine_order_detail_grey_text, mVarA, 0), x3.w.i(12), (n3.e0) null, (n3.z) null, (n3.a0) null, nq.c.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null);
            androidx.compose.ui.e eVarB2 = androidx.compose.foundation.q0.b(androidx.compose.foundation.layout.p2.p(aVar, 0.0f, x3.h.h(4), 1, (Object) null), true, (f0.m) null, 2, (Object) null);
            boolean z = (i3 & 896) == 256;
            Object objN2 = mVarA.N();
            if (z || objN2 == aVar3.a()) {
                str6 = str3;
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.r0
                    public final Object invoke(Object obj) {
                        return MobileOrderCartItemTitleKt.MobileOrderCartItemTitle$lambda$0$1$0(str6, (g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            } else {
                str6 = str3;
            }
            str5 = str6;
            oa.l(str7, g3.u.c(eVarB2, (Function1) objN2), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, u3.v.a.e(), false, 0, 0, (Function1) null, g3Var, mVarA, 0, 48, 63484);
            mVar2 = mVarA;
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            str4 = str2;
            str5 = str3;
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.s0
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartItemTitleKt.MobileOrderCartItemTitle$lambda$1(str, str4, str5, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemTitle$lambda$0$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemTitle$lambda$0$1$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemTitle$lambda$1(String str, String str2, String str3, int i, n1.m mVar, int i2) {
        MobileOrderCartItemTitle(str, str2, str3, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MobileOrderCartItemTitlePreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1762468716);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1762468716, i, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItemTitlePreview (MobileOrderCartItemTitle.kt:69)");
            }
            MobileOrderCartItemTitle("Assorted Fountain Beverages - Regular", "$3.29 x 1", "$3.29 times quantity 1", mVarA, 438);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.p0
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartItemTitleKt.MobileOrderCartItemTitlePreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemTitlePreview$lambda$0(int i, n1.m mVar, int i2) {
        MobileOrderCartItemTitlePreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
