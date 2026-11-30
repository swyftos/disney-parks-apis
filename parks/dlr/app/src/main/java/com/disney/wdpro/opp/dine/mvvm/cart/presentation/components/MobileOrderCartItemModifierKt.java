package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import c1.oa;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModifierModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "MobileOrderCartItemModifier", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModifierModel;Ln1/m;I)V", "previewMobileOrderCartItemModifier", "(Ln1/m;I)V", "MobileOrderCartItemModifierPreview", "MobileOrderCartItemModifierWithNoPricePreview", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderCartItemModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderCartItemModifier.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModifierKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,95:1\n113#2:96\n113#2:134\n113#2:135\n99#3:97\n96#3,9:98\n106#3:139\n80#4,6:107\n87#4,3:122\n90#4,2:131\n94#4:138\n391#5,9:113\n400#5:133\n401#5,2:136\n4360#6,6:125\n*S KotlinDebug\n*F\n+ 1 MobileOrderCartItemModifier.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModifierKt\n*L\n37#1:96\n54#1:134\n55#1:135\n36#1:97\n36#1:98,9\n36#1:139\n36#1:107,6\n36#1:122,3\n36#1:131,2\n36#1:138\n36#1:113,9\n36#1:133\n36#1:136,2\n36#1:125,6\n*E\n"})
public final class MobileOrderCartItemModifierKt {
    public static final void MobileOrderCartItemModifier(@NotNull final MobileOrderCartItemModifierModel mobileOrderCartItemModifierModel, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(mobileOrderCartItemModifierModel, "model");
        n1.m mVarA = mVar.A(258642655);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(mobileOrderCartItemModifierModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(258642655, i2, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItemModifier (MobileOrderCartItemModifier.kt:34)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            float f = 1;
            androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(aVar, 0.0f, x3.h.h(f), 0.0f, 0.0f, 13, (Object) null);
            x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA, 48);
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
            oa.l(mobileOrderCartItemModifierModel.getModifierName(), f3.d(g3Var, androidx.compose.foundation.q0.b(aVar, true, (f0.m) null, 2, (Object) null), 2.0f, false, 2, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, xp.b.n(), mVarA, 0, 0, 65532);
            l3.a(f3.d(g3Var, aVar, 0.5f, false, 2, (Object) null), mVarA, 0);
            String modifierValue = mobileOrderCartItemModifierModel.getModifierValue();
            if (modifierValue == null || modifierValue.length() == 0) {
                mVarA.s(1815773579);
                c1.h1.b(i3.w(aVar, x3.h.h(5)), e3.a.a(R.color.snowball_selected_grey, mVarA, 0), x3.h.h(f), 0.0f, mVarA, 390, 8);
                mVar2 = mVarA;
                mVar2.q();
            } else {
                mVarA.s(1815585440);
                mVar2 = mVarA;
                oa.l(mobileOrderCartItemModifierModel.getModifierValue(), androidx.compose.foundation.q0.b(aVar, true, (f0.m) null, 2, (Object) null), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, xp.b.n(), mVar2, 48, 0, 65532);
                mVar2.q();
            }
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
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.k0
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartItemModifierKt.MobileOrderCartItemModifier$lambda$1(mobileOrderCartItemModifierModel, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemModifier$lambda$1(MobileOrderCartItemModifierModel mobileOrderCartItemModifierModel, int i, n1.m mVar, int i2) {
        MobileOrderCartItemModifier(mobileOrderCartItemModifierModel, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MobileOrderCartItemModifierPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(690616138);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(690616138, i, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItemModifierPreview (MobileOrderCartItemModifier.kt:74)");
            }
            MobileOrderCartItemModifier(new MobileOrderCartItemModifierModel("Select your Product", "Cheeseburger", "15.99"), mVarA, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.j0
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartItemModifierKt.MobileOrderCartItemModifierPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemModifierPreview$lambda$0(int i, n1.m mVar, int i2) {
        MobileOrderCartItemModifierPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MobileOrderCartItemModifierWithNoPricePreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-463760424);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-463760424, i, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItemModifierWithNoPricePreview (MobileOrderCartItemModifier.kt:86)");
            }
            MobileOrderCartItemModifier(new MobileOrderCartItemModifierModel("Select your Product", "Cheeseburger", FetchHomeLocationsUseCaseImpl.EMPTY_STRING), mVarA, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.i0
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartItemModifierKt.MobileOrderCartItemModifierWithNoPricePreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemModifierWithNoPricePreview$lambda$0(int i, n1.m mVar, int i2) {
        MobileOrderCartItemModifierWithNoPricePreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void previewMobileOrderCartItemModifier(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1601634502);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1601634502, i, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.previewMobileOrderCartItemModifier (MobileOrderCartItemModifier.kt:63)");
            }
            MobileOrderCartItemModifier(new MobileOrderCartItemModifierModel(null, "Add Add Add Add Add Add Add Add Add Add Add Add Add Add Add Add Add Add Add Add", "$5.00", 1, null), mVarA, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.l0
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartItemModifierKt.previewMobileOrderCartItemModifier$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit previewMobileOrderCartItemModifier$lambda$0(int i, n1.m mVar, int i2) {
        previewMobileOrderCartItemModifier(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
