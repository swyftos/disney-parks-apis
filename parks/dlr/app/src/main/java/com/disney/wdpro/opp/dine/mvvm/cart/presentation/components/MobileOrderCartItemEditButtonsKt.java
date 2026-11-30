package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import c1.oa;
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
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a7\u0010\b\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onEdit", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "modifyIcon", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "modifyText", "itemName", "MobileOrderCartItemEditButtons", "(Lkotlin/jvm/functions/Function0;ILjava/lang/String;Ljava/lang/String;Ln1/m;I)V", "editButtonsPreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderCartItemEditButtons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderCartItemEditButtons.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemEditButtonsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,88:1\n113#2:89\n113#2:133\n113#2:134\n113#2:141\n113#2:148\n113#2:161\n1282#3,6:90\n1282#3,6:135\n1282#3,6:142\n1282#3,6:149\n1282#3,6:155\n1282#3,6:166\n99#4:96\n96#4,9:97\n106#4:165\n80#5,6:106\n87#5,3:121\n90#5,2:130\n94#5:164\n391#6,9:112\n400#6:132\n401#6,2:162\n4360#7,6:124\n*S KotlinDebug\n*F\n+ 1 MobileOrderCartItemEditButtons.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemEditButtonsKt\n*L\n44#1:89\n48#1:133\n52#1:134\n55#1:141\n63#1:148\n74#1:161\n46#1:90,6\n53#1:135,6\n57#1:142,6\n68#1:149,6\n69#1:155,6\n82#1:166,6\n41#1:96\n41#1:97,9\n41#1:165\n41#1:106,6\n41#1:121,3\n41#1:130,2\n41#1:164\n41#1:112,9\n41#1:132\n41#1:162,2\n41#1:124,6\n*E\n"})
public final class MobileOrderCartItemEditButtonsKt {
    public static final void MobileOrderCartItemEditButtons(@NotNull final Function0<Unit> function0, final int i, @NotNull final String str, @Nullable final String str2, @Nullable n1.m mVar, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(function0, "onEdit");
        Intrinsics.checkNotNullParameter(str, "modifyText");
        n1.m mVarA = mVar.A(-2117896441);
        if ((i2 & 6) == 0) {
            i3 = (mVarA.P(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= mVarA.w(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= mVarA.changed(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= mVarA.changed(str2) ? 2048 : 1024;
        }
        int i4 = i3;
        if (mVarA.e((i4 & 1171) != 1170, i4 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2117896441, i4, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItemEditButtons (MobileOrderCartItemEditButtons.kt:38)");
            }
            final String str3 = str + " " + (str2 == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str2);
            b2.e.c cVarI = b2.e.a.i();
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(i3.i(aVar, x3.h.h(24)), androidx.compose.ui.graphics.i0.b.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            Object objN = mVarA.N();
            n1.m.a aVar2 = n1.m.a;
            if (objN == aVar2.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.m
                    public final Object invoke(Object obj) {
                        return MobileOrderCartItemEditButtonsKt.MobileOrderCartItemEditButtons$lambda$0$0((g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarE = g3.u.e(eVarD, true, (Function1) objN);
            x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI, mVarA, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarE);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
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
            z4.b(mVarA2, d0VarB, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            g3 g3Var = g3.a;
            float f = 16;
            l3.a(i3.w(aVar, x3.h.h(f)), mVarA, 6);
            androidx.compose.ui.e eVarW = i3.w(i3.d(aVar, 0.0f, 1, (Object) null), x3.h.h(1));
            Object objN2 = mVarA.N();
            if (objN2 == aVar2.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.n
                    public final Object invoke(Object obj) {
                        return MobileOrderCartItemEditButtonsKt.MobileOrderCartItemEditButtons$lambda$1$0$0((g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            c1.h1.b(g3.u.c(eVarW, (Function1) objN2), 0L, 0.0f, 0.0f, mVarA, 0, 14);
            l3.a(i3.w(aVar, x3.h.h(f)), mVarA, 6);
            Object objN3 = mVarA.N();
            if (objN3 == aVar2.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.o
                    public final Object invoke(Object obj) {
                        return MobileOrderCartItemEditButtonsKt.MobileOrderCartItemEditButtons$lambda$1$1$0((g3.g0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            androidx.compose.ui.e eVarC = g3.u.c(aVar, (Function1) objN3);
            if (i < 0 || i > 65535) {
                throw new IllegalArgumentException("Invalid Char code: " + i);
            }
            oa.l(String.valueOf((char) i), eVarC, xp.a.d(), x3.w.i(12), (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, xp.b.a(), mVarA, 3072, 0, 65520);
            l3.a(i3.w(aVar, x3.h.h(6)), mVarA, 6);
            j3.g3 g3VarK = xp.b.k();
            boolean z = (i4 & 14) == 4;
            Object objN4 = mVarA.N();
            if (z || objN4 == aVar2.a()) {
                objN4 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.p
                    public final Object invoke() {
                        return MobileOrderCartItemEditButtonsKt.MobileOrderCartItemEditButtons$lambda$1$2$0(function0);
                    }
                };
                mVarA.G(objN4);
            }
            androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(aVar, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN4, 15, (Object) null);
            boolean zChanged = mVarA.changed(str3);
            Object objN5 = mVarA.N();
            if (zChanged || objN5 == aVar2.a()) {
                objN5 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.q
                    public final Object invoke(Object obj) {
                        return MobileOrderCartItemEditButtonsKt.MobileOrderCartItemEditButtons$lambda$1$3$0(str3, (g3.g0) obj);
                    }
                };
                mVarA.G(objN5);
            }
            oa.l(str, g3.u.c(eVarJ, (Function1) objN5), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3VarK, mVarA, (i4 >> 6) & 14, 0, 65532);
            mVarA = mVarA;
            l3.a(i3.w(aVar, x3.h.h(f)), mVarA, 6);
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.r
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartItemEditButtonsKt.MobileOrderCartItemEditButtons$lambda$2(function0, i, str, str2, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemEditButtons$lambda$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemEditButtons$lambda$1$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemEditButtons$lambda$1$1$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemEditButtons$lambda$1$2$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemEditButtons$lambda$1$3$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.q0(g0Var, g3.j.b.a());
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemEditButtons$lambda$2(Function0 function0, int i, String str, String str2, int i2, n1.m mVar, int i3) {
        MobileOrderCartItemEditButtons(function0, i, str, str2, mVar, b3.a(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final void editButtonsPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1108616585);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1108616585, i, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.editButtonsPreview (MobileOrderCartItemEditButtons.kt:79)");
            }
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.s
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            MobileOrderCartItemEditButtons((Function0) objN, 57610, "Modify", "1/3 lb Angus Cheeseburger", mVarA, 3510);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.t
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartItemEditButtonsKt.editButtonsPreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit editButtonsPreview$lambda$1(int i, n1.m mVar, int i2) {
        editButtonsPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
