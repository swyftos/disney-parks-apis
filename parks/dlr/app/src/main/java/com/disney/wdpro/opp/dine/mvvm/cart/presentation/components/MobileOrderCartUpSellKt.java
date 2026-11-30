package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import android.graphics.drawable.Drawable;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import c1.oa;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.core.components.DisneyUnevenCurrencyTextKt;
import com.disney.wdpro.opp.dine.mvvm.core.theme.ThemeKt;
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
import n1.i4;
import n1.j4;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b²\u0006\u0010\u0010\n\u001a\u0004\u0018\u00010\t8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartUpSellModel;", "model", "Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onUpsellClicked", "MobileOrderCartUpSell", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartUpSellModel;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "MobileOrderCartUpSellPreview", "(Ln1/m;I)V", "Landroid/graphics/drawable/Drawable;", "upsellImage", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderCartUpSell.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderCartUpSell.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartUpSellKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,163:1\n1282#2,6:164\n1282#2,6:171\n1282#2,6:214\n1282#2,6:264\n113#3:170\n113#3:270\n87#4:177\n84#4,9:178\n94#4:223\n87#4:227\n84#4,9:228\n87#4:308\n84#4,9:309\n94#4:348\n94#4:398\n80#5,6:187\n87#5,3:202\n90#5,2:211\n94#5:222\n80#5,6:237\n87#5,3:252\n90#5,2:261\n80#5,6:281\n87#5,3:296\n90#5,2:305\n80#5,6:318\n87#5,3:333\n90#5,2:342\n94#5:347\n80#5,6:360\n87#5,3:375\n90#5,2:384\n94#5:389\n94#5:393\n94#5:397\n391#6,9:193\n400#6:213\n401#6,2:220\n391#6,9:243\n400#6:263\n391#6,9:287\n400#6:307\n391#6,9:324\n400#6,3:344\n391#6,9:366\n400#6,3:386\n401#6,2:391\n401#6,2:395\n4360#7,6:205\n4360#7,6:255\n4360#7,6:299\n4360#7,6:336\n4360#7,6:378\n85#8:224\n117#8,2:225\n99#9:271\n96#9,9:272\n99#9:349\n95#9,10:350\n106#9:390\n106#9:394\n*S KotlinDebug\n*F\n+ 1 MobileOrderCartUpSell.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartUpSellKt\n*L\n58#1:164,6\n64#1:171,6\n67#1:214,6\n79#1:264,6\n62#1:170\n106#1:270\n60#1:177\n60#1:178,9\n60#1:223\n71#1:227\n71#1:228,9\n108#1:308\n108#1:309,9\n108#1:348\n71#1:398\n60#1:187,6\n60#1:202,3\n60#1:211,2\n60#1:222\n71#1:237,6\n71#1:252,3\n71#1:261,2\n103#1:281,6\n103#1:296,3\n103#1:305,2\n108#1:318,6\n108#1:333,3\n108#1:342,2\n108#1:347\n124#1:360,6\n124#1:375,3\n124#1:384,2\n124#1:389\n103#1:393\n71#1:397\n60#1:193,9\n60#1:213\n60#1:220,2\n71#1:243,9\n71#1:263\n103#1:287,9\n103#1:307\n108#1:324,9\n108#1:344,3\n124#1:366,9\n124#1:386,3\n103#1:391,2\n71#1:395,2\n60#1:205,6\n71#1:255,6\n103#1:299,6\n108#1:336,6\n124#1:378,6\n67#1:224\n67#1:225,2\n103#1:271\n103#1:272,9\n124#1:349\n124#1:350,10\n124#1:390\n103#1:394\n*E\n"})
public final class MobileOrderCartUpSellKt {
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0057  */
    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    /* JADX WARN: Code duplicated, block: B:32:0x006e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    /* JADX WARN: Code duplicated, block: B:38:0x0090  */
    /* JADX WARN: Code duplicated, block: B:39:0x0092  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:56:0x0128  */
    /* JADX WARN: Code duplicated, block: B:59:0x014b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0151  */
    /* JADX WARN: Code duplicated, block: B:62:0x0156  */
    /* JADX WARN: Code duplicated, block: B:66:0x0192  */
    /* JADX WARN: Code duplicated, block: B:67:0x0196  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    public static final void MobileOrderCartUpSell(@NotNull final MobileOrderCartUpSellModel mobileOrderCartUpSellModel, @Nullable Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        Function0<Unit> function1;
        boolean z;
        final Function0<Unit> function2;
        w3 w3VarC;
        final Function0<Unit> function3;
        boolean z2;
        Object objN;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        Object objN2;
        UpsellGif upsellGif;
        Drawable drawable;
        Object objN3;
        Intrinsics.checkNotNullParameter(mobileOrderCartUpSellModel, "model");
        n1.m mVarA2 = mVar.A(526837878);
        if ((i & 6) == 0) {
            i3 = (mVarA2.P(mobileOrderCartUpSellModel) ? 4 : 2) | i;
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
                    objN3 = mVarA2.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.u1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    function3 = (Function0) objN3;
                } else {
                    function3 = function1;
                }
                if (n1.w.P()) {
                    n1.w.Y(526837878, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartUpSell (MobileOrderCartUpSell.kt:58)");
                }
                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarH = i3.h(androidx.compose.foundation.layout.p2.n(aVar, x3.h.h(16)), 0.0f, 1, (Object) null);
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN = mVarA2.N();
                if (z2 || objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v1
                        public final Object invoke() {
                            return MobileOrderCartUpSellKt.MobileOrderCartUpSell$lambda$1$0(function3);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(eVarH, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 15, (Object) null);
                x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarJ);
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
                objN2 = mVarA2.N();
                if (objN2 == n1.m.a.a()) {
                    upsellGif = mobileOrderCartUpSellModel.getUpsellGif();
                    if (upsellGif != null) {
                        drawable = upsellGif.getStatic();
                    } else {
                        drawable = null;
                    }
                    objN2 = j4.i(drawable, (i4) null, 2, (Object) null);
                    mVarA2.G(objN2);
                }
                final n1.b2 b2Var = (n1.b2) objN2;
                function2 = function3;
                c1.k0.a(i3.h(aVar, 0.0f, 1, (Object) null), (androidx.compose.ui.graphics.x1) null, 0L, 0L, (androidx.compose.foundation.t) null, 0.0f, v1.v.e(473181391, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w1
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderCartUpSellKt.MobileOrderCartUpSell$lambda$2$3(mobileOrderCartUpSellModel, b2Var, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54), mVarA2, 1572870, 62);
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVarA2.n();
                function2 = function1;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.x1
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderCartUpSellKt.MobileOrderCartUpSell$lambda$3(mobileOrderCartUpSellModel, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
                objN3 = mVarA2.N();
                if (objN3 == n1.m.a.a()) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.u1
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA2.G(objN3);
                }
                function3 = (Function0) objN3;
            } else {
                function3 = function1;
            }
            if (n1.w.P()) {
                n1.w.Y(526837878, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartUpSell (MobileOrderCartUpSell.kt:58)");
            }
            androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarH2 = i3.h(androidx.compose.foundation.layout.p2.n(aVar3, x3.h.h(16)), 0.0f, 1, (Object) null);
            if ((i3 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            objN = mVarA2.N();
            if (z2) {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v1
                    public final Object invoke() {
                        return MobileOrderCartUpSellKt.MobileOrderCartUpSell$lambda$1$0(function3);
                    }
                };
                mVarA2.G(objN);
            } else {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v1
                    public final Object invoke() {
                        return MobileOrderCartUpSellKt.MobileOrderCartUpSell$lambda$1$0(function3);
                    }
                };
                mVarA2.G(objN);
            }
            androidx.compose.ui.e eVarJ2 = androidx.compose.foundation.z.j(eVarH2, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 15, (Object) null);
            x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA2, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarJ2);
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
            objN2 = mVarA2.N();
            if (objN2 == n1.m.a.a()) {
                upsellGif = mobileOrderCartUpSellModel.getUpsellGif();
                if (upsellGif != null) {
                    drawable = upsellGif.getStatic();
                } else {
                    drawable = null;
                }
                objN2 = j4.i(drawable, (i4) null, 2, (Object) null);
                mVarA2.G(objN2);
            }
            final n1.b2 b2Var2 = (n1.b2) objN2;
            function2 = function3;
            c1.k0.a(i3.h(aVar3, 0.0f, 1, (Object) null), (androidx.compose.ui.graphics.x1) null, 0L, 0L, (androidx.compose.foundation.t) null, 0.0f, v1.v.e(473181391, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w1
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartUpSellKt.MobileOrderCartUpSell$lambda$2$3(mobileOrderCartUpSellModel, b2Var2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA2, 54), mVarA2, 1572870, 62);
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA2.n();
            function2 = function1;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.x1
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartUpSellKt.MobileOrderCartUpSell$lambda$3(mobileOrderCartUpSellModel, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartUpSell$lambda$1$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    private static final Drawable MobileOrderCartUpSell$lambda$2$1(n1.b2<Drawable> b2Var) {
        return (Drawable) b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartUpSell$lambda$2$3(final MobileOrderCartUpSellModel mobileOrderCartUpSellModel, n1.b2 b2Var, n1.m mVar, int i) {
        final n1.b2 b2Var2;
        n1.m mVar2 = mVar;
        if (mVar2.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(473181391, i, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartUpSell.<anonymous>.<anonymous> (MobileOrderCartUpSell.kt:70)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarH = i3.h(aVar, 0.0f, 1, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, aVar2.k(), mVar2, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar2, 0));
            n1.i0 i0VarF = mVar2.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar2, eVarH);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVar2.B() == null) {
                n1.h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A);
            } else {
                mVar2.g();
            }
            n1.m mVarA = z4.a(mVar2);
            z4.b(mVarA, d0VarA, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            if (mobileOrderCartUpSellModel.getUpsellGif() != null) {
                mVar2.s(-1351256364);
                androidx.compose.ui.e eVarB = androidx.compose.foundation.layout.k.b(i3.h(aVar, 0.0f, 1, (Object) null), 1.6f, false, 2, (Object) null);
                boolean zP = mVar2.P(mobileOrderCartUpSellModel);
                Object objN = mVar2.N();
                if (zP || objN == n1.m.a.a()) {
                    b2Var2 = b2Var;
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.s1
                        public final Object invoke(Object obj) {
                            return MobileOrderCartUpSellKt.MobileOrderCartUpSell$lambda$2$3$0$0$0(mobileOrderCartUpSellModel, b2Var2, ((Boolean) obj).booleanValue());
                        }
                    };
                    mVar2.G(objN);
                } else {
                    b2Var2 = b2Var;
                }
                androidx.compose.foundation.d1.c(ib.u.a(MobileOrderCartUpSell$lambda$2$1(b2Var2), (Function1) null, (Function1) null, (x2.h) null, 0, mVar2, 0, 30), (String) null, com.disney.wdpro.fnb.commons.util.f.f(eVarB, (Function1) objN, 0, 2, (Object) null), (b2.e) null, x2.h.a.a(), 0.0f, (androidx.compose.ui.graphics.j0) null, mVar, 24624, 104);
                mVar2 = mVar;
                mVar2.q();
                Unit unit = Unit.INSTANCE;
            } else {
                mVar2.s(-1350490540);
                String upsellImageUrl = mobileOrderCartUpSellModel.getUpsellImageUrl();
                if (upsellImageUrl == null) {
                    mVar2.s(-1350490541);
                } else {
                    mVar2.s(-1350490540);
                    androidx.compose.foundation.d1.c(ib.u.a(upsellImageUrl, (Function1) null, (Function1) null, (x2.h) null, 0, mVar2, 0, 30), (String) null, androidx.compose.foundation.layout.k.b(i3.h(aVar, 0.0f, 1, (Object) null), 1.6f, false, 2, (Object) null), (b2.e) null, x2.h.a.a(), 0.0f, (androidx.compose.ui.graphics.j0) null, mVar, 25008, 104);
                    mVar2 = mVar;
                    Unit unit2 = Unit.INSTANCE;
                }
                mVar2.q();
                mVar2.q();
            }
            androidx.compose.ui.e eVarO = androidx.compose.foundation.layout.p2.o(i3.h(aVar, 0.0f, 1, (Object) null), x3.h.h(12), x3.h.h(20));
            x2.d0 d0VarB = c3.b(jVar.j(), aVar2.l(), mVar2, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar2, 0));
            n1.i0 i0VarF2 = mVar2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar2, eVarO);
            Function0 function0A2 = aVar3.a();
            if (mVar2.B() == null) {
                n1.h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A2);
            } else {
                mVar2.g();
            }
            n1.m mVarA2 = z4.a(mVar2);
            z4.b(mVarA2, d0VarB, aVar3.e());
            z4.b(mVarA2, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            androidx.compose.ui.e eVarD = f3.d(g3.a, aVar, 1.0f, false, 2, (Object) null);
            x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar2.k(), mVar2, 0);
            int iHashCode3 = Long.hashCode(n1.h.b(mVar2, 0));
            n1.i0 i0VarF3 = mVar2.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVar2, eVarD);
            Function0 function0A3 = aVar3.a();
            if (mVar2.B() == null) {
                n1.h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A3);
            } else {
                mVar2.g();
            }
            n1.m mVarA3 = z4.a(mVar2);
            z4.b(mVarA3, d0VarA2, aVar3.e());
            z4.b(mVarA3, i0VarF3, aVar3.g());
            Function2 function2B3 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA3, eVarE3, aVar3.f());
            String upsellTitle = mobileOrderCartUpSellModel.getUpsellTitle();
            if (upsellTitle == null) {
                mVar2.s(-1076921321);
                upsellTitle = e3.h.a(R.string.opp_dine_cart_upsell_title, mVar2, 0);
            } else {
                mVar2.s(-1076921972);
            }
            mVar2.q();
            oa.l(upsellTitle, (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.text_dark_blue, mVar2, 0), x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, xp.c.c(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar, 0, 0, 65534);
            oa.l(mobileOrderCartUpSellModel.getUpsellName(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.sb_NB, mVar, 0), x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, xp.c.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar, 0, 0, 65534);
            mVar.i();
            x2.d0 d0VarB2 = c3.b(jVar.j(), aVar2.i(), mVar, 48);
            int iHashCode4 = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF4 = mVar.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVar, aVar);
            Function0 function0A4 = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A4);
            } else {
                mVar.g();
            }
            n1.m mVarA4 = z4.a(mVar);
            z4.b(mVarA4, d0VarB2, aVar3.e());
            z4.b(mVarA4, i0VarF4, aVar3.g());
            Function2 function2B4 = aVar3.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode4))) {
                mVarA4.G(Integer.valueOf(iHashCode4));
                mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
            }
            z4.b(mVarA4, eVarE4, aVar3.f());
            DisneyUnevenCurrencyTextKt.DisneyUnevenCurrencyText(mobileOrderCartUpSellModel.getUpsellPrice(), null, j3.g3.c(ThemeKt.getDisneyUnevenCurrencyTextStyleBig(), e3.a.a(R.color.sb_AGY, mVar, 0), x3.w.i(16), (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777212, (Object) null), j3.g3.c(ThemeKt.getDisneyUnevenCurrencyTextStyleSmall(), e3.a.a(R.color.sb_AGY, mVar, 0), x3.w.i(10), (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777212, (Object) null), mobileOrderCartUpSellModel.getUpsellPrice(), mVar, 0, 2);
            oa.l(e3.h.a(R.string.icon_next, mVar, 0), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.sb_AB, mVar, 0), x3.w.i(12), (n3.e0) null, (n3.z) null, (n3.a0) null, xp.c.a(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar, 0, 0, 65534);
            mVar.i();
            mVar.i();
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartUpSell$lambda$2$3$0$0$0(MobileOrderCartUpSellModel mobileOrderCartUpSellModel, n1.b2 b2Var, boolean z) {
        b2Var.setValue(z ? mobileOrderCartUpSellModel.getUpsellGif().getAnimated() : mobileOrderCartUpSellModel.getUpsellGif().getStatic());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartUpSell$lambda$3(MobileOrderCartUpSellModel mobileOrderCartUpSellModel, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        MobileOrderCartUpSell(mobileOrderCartUpSellModel, function0, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MobileOrderCartUpSellPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(903944388);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(903944388, i, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartUpSellPreview (MobileOrderCartUpSell.kt:152)");
            }
            MobileOrderCartUpSell(new MobileOrderCartUpSellModel(FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "https://picsum.photos/200/300", "Enhance Your Meal", "Coffee - Regular", "$3.29", null, 32, null), null, mVarA, 0, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.t1
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartUpSellKt.MobileOrderCartUpSellPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartUpSellPreview$lambda$0(int i, n1.m mVar, int i2) {
        MobileOrderCartUpSellPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
