package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import c1.oa;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import j3.g3;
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
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a'\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartEmptyCopy;", "copy", "Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onViewMenuClicked", "MobileOrderCartEmptyScreen", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartEmptyCopy;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "MobileOrderCartEmptyScreenPreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderCartEmpty.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderCartEmpty.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartEmptyKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,98:1\n1282#2,6:99\n1282#2,6:144\n113#3:105\n113#3:143\n113#3:150\n113#3:151\n113#3:152\n113#3:153\n87#4:106\n84#4,9:107\n94#4:157\n80#5,6:116\n87#5,3:131\n90#5,2:140\n94#5:156\n391#6,9:122\n400#6:142\n401#6,2:154\n4360#7,6:134\n*S KotlinDebug\n*F\n+ 1 MobileOrderCartEmpty.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartEmptyKt\n*L\n44#1:99,6\n56#1:144,6\n48#1:105\n54#1:143\n62#1:150\n70#1:151\n78#1:152\n80#1:153\n46#1:106\n46#1:107,9\n46#1:157\n46#1:116,6\n46#1:131,3\n46#1:140,2\n46#1:156\n46#1:122,9\n46#1:142\n46#1:154,2\n46#1:134,6\n*E\n"})
public final class MobileOrderCartEmptyKt {
    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    /* JADX WARN: Code duplicated, block: B:24:0x0048  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0074  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:47:0x010a  */
    /* JADX WARN: Code duplicated, block: B:50:0x013a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0276  */
    /* JADX WARN: Code duplicated, block: B:55:0x027b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0286  */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    public static final void MobileOrderCartEmptyScreen(@NotNull final MobileOrderCartEmptyCopy mobileOrderCartEmptyCopy, @Nullable Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        final Function0<Unit> function1;
        boolean z;
        n1.m mVar2;
        w3 w3VarC;
        Function0<Unit> function2;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        Object objN;
        Object objN2;
        Intrinsics.checkNotNullParameter(mobileOrderCartEmptyCopy, "copy");
        n1.m mVarA2 = mVar.A(-518873772);
        if ((i & 6) == 0) {
            i3 = i | (mVarA2.changed(mobileOrderCartEmptyCopy) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                function1 = function0;
                i3 |= mVarA2.P(function1) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i4 != 0) {
                    objN2 = mVarA2.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.a
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    function2 = (Function0) objN2;
                } else {
                    function2 = function1;
                }
                if (n1.w.P()) {
                    n1.w.Y(-518873772, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartEmptyScreen (MobileOrderCartEmpty.kt:44)");
                }
                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                float f = 16;
                androidx.compose.ui.e eVarD = i3.d(i3.h(androidx.compose.foundation.h.d(androidx.compose.foundation.layout.p2.n(aVar, x3.h.h(f)), androidx.compose.ui.graphics.i0.b.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
                x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarD);
                z2.g.a aVar2 = z2.g.k0;
                function0A = aVar2.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarA, aVar2.e());
                z4.b(mVarA, i0VarF, aVar2.g());
                function2B = aVar2.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar2.f());
                androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                l3.a(i3.i(aVar, x3.h.h(48)), mVarA2, 6);
                objN = mVarA2.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.b
                        public final Object invoke(Object obj) {
                            return MobileOrderCartEmptyKt.MobileOrderCartEmptyScreen$lambda$1$0$0((g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                mVar2 = mVarA2;
                oa.l(e3.h.a(R.string.icon_dining, mVarA2, 0), g3.u.c(aVar, (Function1) objN), e3.a.a(R.color.hr_gray, mVarA2, 0), x3.w.i(36), (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, xp.b.a(), mVar2, 3072, 0, 65520);
                l3.a(i3.i(aVar, x3.h.h(24)), mVar2, 6);
                oa.l(mobileOrderCartEmptyCopy.getTitle(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new g3(xp.a.q(), x3.w.i(20), (n3.e0) null, (n3.z) null, (n3.a0) null, xp.c.c(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar2, 0, 0, 65534);
                l3.a(i3.i(aVar, x3.h.h(20)), mVar2, 6);
                oa.l(mobileOrderCartEmptyCopy.getMessage(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new g3(xp.a.q(), x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, xp.c.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar2, 0, 0, 65534);
                l3.a(i3.i(aVar, x3.h.h(52)), mVar2, 6);
                Function0<Unit> function3 = function2;
                pp.u.c(i3.h(aVar, 0.0f, 1, (Object) null), androidx.compose.foundation.layout.p2.e(x3.h.h(f)), mobileOrderCartEmptyCopy.getCta(), 0L, function3, false, false, mVar2, ((i3 << 9) & 57344) | 54, 104);
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function1 = function3;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.c
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderCartEmptyKt.MobileOrderCartEmptyScreen$lambda$2(mobileOrderCartEmptyCopy, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function1 = function0;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i4 != 0) {
                objN2 = mVarA2.N();
                if (objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.a
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA2.G(objN2);
                }
                function2 = (Function0) objN2;
            } else {
                function2 = function1;
            }
            if (n1.w.P()) {
                n1.w.Y(-518873772, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartEmptyScreen (MobileOrderCartEmpty.kt:44)");
            }
            androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
            float f2 = 16;
            androidx.compose.ui.e eVarD2 = i3.d(i3.h(androidx.compose.foundation.h.d(androidx.compose.foundation.layout.p2.n(aVar3, x3.h.h(f2)), androidx.compose.ui.graphics.i0.b.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
            x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA2, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarD2);
            z2.g.a aVar4 = z2.g.k0;
            function0A = aVar4.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarA2, aVar4.e());
            z4.b(mVarA, i0VarF2, aVar4.g());
            function2B = aVar4.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE2, aVar4.f());
            androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
            l3.a(i3.i(aVar3, x3.h.h(48)), mVarA2, 6);
            objN = mVarA2.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.b
                    public final Object invoke(Object obj) {
                        return MobileOrderCartEmptyKt.MobileOrderCartEmptyScreen$lambda$1$0$0((g3.g0) obj);
                    }
                };
                mVarA2.G(objN);
            }
            mVar2 = mVarA2;
            oa.l(e3.h.a(R.string.icon_dining, mVarA2, 0), g3.u.c(aVar3, (Function1) objN), e3.a.a(R.color.hr_gray, mVarA2, 0), x3.w.i(36), (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, xp.b.a(), mVar2, 3072, 0, 65520);
            l3.a(i3.i(aVar3, x3.h.h(24)), mVar2, 6);
            oa.l(mobileOrderCartEmptyCopy.getTitle(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new g3(xp.a.q(), x3.w.i(20), (n3.e0) null, (n3.z) null, (n3.a0) null, xp.c.c(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar2, 0, 0, 65534);
            l3.a(i3.i(aVar3, x3.h.h(20)), mVar2, 6);
            oa.l(mobileOrderCartEmptyCopy.getMessage(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new g3(xp.a.q(), x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, xp.c.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar2, 0, 0, 65534);
            l3.a(i3.i(aVar3, x3.h.h(52)), mVar2, 6);
            Function0<Unit> function4 = function2;
            pp.u.c(i3.h(aVar3, 0.0f, 1, (Object) null), androidx.compose.foundation.layout.p2.e(x3.h.h(f2)), mobileOrderCartEmptyCopy.getCta(), 0L, function4, false, false, mVar2, ((i3 << 9) & 57344) | 54, 104);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            function1 = function4;
        } else {
            mVar2 = mVarA2;
            mVar2.n();
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.c
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartEmptyKt.MobileOrderCartEmptyScreen$lambda$2(mobileOrderCartEmptyCopy, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartEmptyScreen$lambda$1$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartEmptyScreen$lambda$2(MobileOrderCartEmptyCopy mobileOrderCartEmptyCopy, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        MobileOrderCartEmptyScreen(mobileOrderCartEmptyCopy, function0, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MobileOrderCartEmptyScreenPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1496409568);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1496409568, i, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartEmptyScreenPreview (MobileOrderCartEmpty.kt:89)");
            }
            MobileOrderCartEmptyScreen(new MobileOrderCartEmptyCopy("Your Cart is Empty!", "Check out the menu to add to your cart!", "View Menu"), null, mVarA, 0, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.d
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartEmptyKt.MobileOrderCartEmptyScreenPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartEmptyScreenPreview$lambda$0(int i, n1.m mVar, int i2) {
        MobileOrderCartEmptyScreenPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
