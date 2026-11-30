package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u008b\u0001\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u000028\b\u0002\u0010\b\u001a2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0001\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u000228\b\u0002\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModel;", "model", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "newQuantity", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onQuantityChanged", "Laq/e;", "action", "onEdit", "MobileOrderCartItemFooter", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModel;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "CartItemFooterPreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderCartItemFooter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderCartItemFooter.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemFooterKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,103:1\n1282#2,6:104\n1282#2,6:110\n1282#2,6:154\n1282#2,6:160\n99#3:116\n96#3,9:117\n106#3:169\n80#4,6:126\n87#4,3:141\n90#4,2:150\n94#4:168\n391#5,9:132\n400#5:152\n401#5,2:166\n4360#6,6:144\n113#7:153\n*S KotlinDebug\n*F\n+ 1 MobileOrderCartItemFooter.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemFooterKt\n*L\n26#1:104,6\n27#1:110,6\n39#1:154,6\n45#1:160,6\n29#1:116\n29#1:117,9\n29#1:169\n29#1:126,6\n29#1:141,3\n29#1:150,2\n29#1:168\n29#1:132,9\n29#1:152\n29#1:166,2\n29#1:144,6\n37#1:153\n*E\n"})
public final class MobileOrderCartItemFooterKt {
    public static final void CartItemFooterPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-202808110);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-202808110, i, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.CartItemFooterPreview (MobileOrderCartItemFooter.kt:57)");
            }
            MobileOrderCartItemFooter(new MobileOrderCartItemModel(CollectionsKt.listOf("1"), "1", "1/3 lb Angus Cheeseburger", "$4.45", null, CollectionsKt.listOf(new MobileOrderCartItemModifierModel[]{new MobileOrderCartItemModifierModel(null, "French Fries", null, 5, null), new MobileOrderCartItemModifierModel(null, "Bacon - Add", "$2.13", 1, null), new MobileOrderCartItemModifierModel(null, "Cheese - Add", "$1.05", 1, null), new MobileOrderCartItemModifierModel(null, "Tomato - No", null, 5, null)}), null, null, new MobileOrderCartItemSummaryModel("1 Meal", "+ $3.18", null, 4, null), new SwipeToRemoveCopy(57610, "Modify", 58160, "Remove", 58155), new MobileOrderCartStepperModel(0, 0, 1, 58155, "1/3 lb Angus Cheeseburger", false, 34, null), "$4.45 times quantity 1", false, 208, null), null, null, mVarA, 0, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.z
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartItemFooterKt.CartItemFooterPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CartItemFooterPreview$lambda$0(int i, n1.m mVar, int i2) {
        CartItemFooterPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0086  */
    /* JADX WARN: Code duplicated, block: B:45:0x0089  */
    /* JADX WARN: Code duplicated, block: B:47:0x0095  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:59:0x0103  */
    /* JADX WARN: Code duplicated, block: B:62:0x0122  */
    /* JADX WARN: Code duplicated, block: B:64:0x0130  */
    /* JADX WARN: Code duplicated, block: B:67:0x0160  */
    /* JADX WARN: Code duplicated, block: B:68:0x0162  */
    /* JADX WARN: Code duplicated, block: B:71:0x016e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0176  */
    /* JADX WARN: Code duplicated, block: B:76:0x0194  */
    /* JADX WARN: Code duplicated, block: B:77:0x0196  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:90:0x0203  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    public static final void MobileOrderCartItemFooter(@NotNull final MobileOrderCartItemModel mobileOrderCartItemModel, @Nullable Function2<? super MobileOrderCartItemModel, ? super Integer, Unit> function2, @Nullable Function2<? super MobileOrderCartItemModel, ? super aq.e, Unit> function3, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        Function2<? super MobileOrderCartItemModel, ? super Integer, Unit> function4;
        int i4;
        Function2<? super MobileOrderCartItemModel, ? super aq.e, Unit> function5;
        int i5;
        boolean z;
        final Function2<? super MobileOrderCartItemModel, ? super Integer, Unit> function6;
        final Function2<? super MobileOrderCartItemModel, ? super aq.e, Unit> function7;
        w3 w3VarC;
        final Function2<? super MobileOrderCartItemModel, ? super Integer, Unit> function8;
        Function2<? super MobileOrderCartItemModel, ? super aq.e, Unit> function9;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        boolean z2;
        boolean zP;
        Object objN;
        final Function2<? super MobileOrderCartItemModel, ? super aq.e, Unit> function10;
        boolean z3;
        boolean zP2;
        Object objN2;
        Object objN3;
        Object objN4;
        Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "model");
        n1.m mVarA2 = mVar.A(1308548812);
        if ((i & 6) == 0) {
            i3 = (mVarA2.P(mobileOrderCartItemModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                function4 = function2;
                i3 |= mVarA2.P(function4) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function5 = function3;
                    if (mVarA2.P(function5)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i3 & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i6 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.u
                                public final Object invoke(Object obj, Object obj2) {
                                    return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$0$0((MobileOrderCartItemModel) obj, ((Integer) obj2).intValue());
                                }
                            };
                            mVarA2.G(objN4);
                        }
                        function8 = (Function2) objN4;
                    } else {
                        function8 = function4;
                    }
                    if (i4 != 0) {
                        objN3 = mVarA2.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v
                                public final Object invoke(Object obj, Object obj2) {
                                    return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$1$0((MobileOrderCartItemModel) obj, (aq.e) obj2);
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        function9 = (Function2) objN3;
                    } else {
                        function9 = function5;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(1308548812, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItemFooter (MobileOrderCartItemFooter.kt:27)");
                    }
                    b2.e.c cVarI = b2.e.a.i();
                    androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(i3.h(aVar, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                    x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI, mVarA2, 48);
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
                    z4.b(mVarA, d0VarB, aVar2.e());
                    z4.b(mVarA, i0VarF, aVar2.g());
                    function2B = aVar2.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, aVar2.f());
                    g3 g3Var = g3.a;
                    MobileOrderCartStepperModel stepperConfiguration = mobileOrderCartItemModel.getStepperConfiguration();
                    androidx.compose.ui.e eVarR = i3.r(aVar, x3.h.h(24));
                    long jI = x3.w.i(20);
                    if ((i3 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zP = z2 | mVarA2.P(mobileOrderCartItemModel);
                    objN = mVarA2.N();
                    if (zP || objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w
                            public final Object invoke(Object obj) {
                                return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$2$0$0(function8, mobileOrderCartItemModel, ((Integer) obj).intValue());
                            }
                        };
                        mVarA2.G(objN);
                    }
                    function10 = function9;
                    MobileOrderCartStepperKt.m52MobileOrderCartSteppervHmCa5Y(stepperConfiguration, eVarR, jI, (Function1) objN, mVarA2, 432, 0);
                    if ((i3 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zP2 = mVarA2.P(mobileOrderCartItemModel) | z3;
                    objN2 = mVarA2.N();
                    if (zP2 || objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.x
                            public final Object invoke() {
                                return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$2$1$0(function10, mobileOrderCartItemModel);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    MobileOrderCartItemEditButtonsKt.MobileOrderCartItemEditButtons((Function0) objN2, mobileOrderCartItemModel.getSwipeToRemove().getModifyIcon(), mobileOrderCartItemModel.getSwipeToRemove().getModifyText(), mobileOrderCartItemModel.getStepperConfiguration().getItemName(), mVarA2, 0);
                    mVarA2 = mVarA2;
                    l3.a(f3.d(g3Var, aVar, 1.0f, false, 2, (Object) null), mVarA2, 0);
                    MobileOrderCartItemSummaryKt.MobileOrderCartItemSummary(mobileOrderCartItemModel.getItemSummary(), mVarA2, 0);
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function6 = function8;
                    function7 = function10;
                } else {
                    mVarA2.n();
                    function6 = function4;
                    function7 = function5;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.y
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$3(mobileOrderCartItemModel, function6, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            function5 = function3;
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i6 != 0) {
                    objN4 = mVarA2.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.u
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$0$0((MobileOrderCartItemModel) obj, ((Integer) obj2).intValue());
                            }
                        };
                        mVarA2.G(objN4);
                    }
                    function8 = (Function2) objN4;
                } else {
                    function8 = function4;
                }
                if (i4 != 0) {
                    objN3 = mVarA2.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$1$0((MobileOrderCartItemModel) obj, (aq.e) obj2);
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    function9 = (Function2) objN3;
                } else {
                    function9 = function5;
                }
                if (n1.w.P()) {
                    n1.w.Y(1308548812, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItemFooter (MobileOrderCartItemFooter.kt:27)");
                }
                b2.e.c cVarI2 = b2.e.a.i();
                androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarD2 = androidx.compose.foundation.h.d(i3.h(aVar3, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                x2.d0 d0VarB2 = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI2, mVarA2, 48);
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
                z4.b(mVarA, d0VarB2, aVar4.e());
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
                g3 g3Var2 = g3.a;
                MobileOrderCartStepperModel stepperConfiguration2 = mobileOrderCartItemModel.getStepperConfiguration();
                androidx.compose.ui.e eVarR2 = i3.r(aVar3, x3.h.h(24));
                long jI2 = x3.w.i(20);
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zP = z2 | mVarA2.P(mobileOrderCartItemModel);
                objN = mVarA2.N();
                if (zP) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w
                        public final Object invoke(Object obj) {
                            return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$2$0$0(function8, mobileOrderCartItemModel, ((Integer) obj).intValue());
                        }
                    };
                    mVarA2.G(objN);
                } else {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w
                        public final Object invoke(Object obj) {
                            return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$2$0$0(function8, mobileOrderCartItemModel, ((Integer) obj).intValue());
                        }
                    };
                    mVarA2.G(objN);
                }
                function10 = function9;
                MobileOrderCartStepperKt.m52MobileOrderCartSteppervHmCa5Y(stepperConfiguration2, eVarR2, jI2, (Function1) objN, mVarA2, 432, 0);
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zP2 = mVarA2.P(mobileOrderCartItemModel) | z3;
                objN2 = mVarA2.N();
                if (zP2) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.x
                        public final Object invoke() {
                            return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$2$1$0(function10, mobileOrderCartItemModel);
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.x
                        public final Object invoke() {
                            return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$2$1$0(function10, mobileOrderCartItemModel);
                        }
                    };
                    mVarA2.G(objN2);
                }
                MobileOrderCartItemEditButtonsKt.MobileOrderCartItemEditButtons((Function0) objN2, mobileOrderCartItemModel.getSwipeToRemove().getModifyIcon(), mobileOrderCartItemModel.getSwipeToRemove().getModifyText(), mobileOrderCartItemModel.getStepperConfiguration().getItemName(), mVarA2, 0);
                mVarA2 = mVarA2;
                l3.a(f3.d(g3Var2, aVar3, 1.0f, false, 2, (Object) null), mVarA2, 0);
                MobileOrderCartItemSummaryKt.MobileOrderCartItemSummary(mobileOrderCartItemModel.getItemSummary(), mVarA2, 0);
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function6 = function8;
                function7 = function10;
            } else {
                mVarA2.n();
                function6 = function4;
                function7 = function5;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.y
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$3(mobileOrderCartItemModel, function6, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function4 = function2;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                function5 = function3;
                if (mVarA2.P(function5)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i6 != 0) {
                    objN4 = mVarA2.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.u
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$0$0((MobileOrderCartItemModel) obj, ((Integer) obj2).intValue());
                            }
                        };
                        mVarA2.G(objN4);
                    }
                    function8 = (Function2) objN4;
                } else {
                    function8 = function4;
                }
                if (i4 != 0) {
                    objN3 = mVarA2.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$1$0((MobileOrderCartItemModel) obj, (aq.e) obj2);
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    function9 = (Function2) objN3;
                } else {
                    function9 = function5;
                }
                if (n1.w.P()) {
                    n1.w.Y(1308548812, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItemFooter (MobileOrderCartItemFooter.kt:27)");
                }
                b2.e.c cVarI3 = b2.e.a.i();
                androidx.compose.ui.e.a aVar5 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarD3 = androidx.compose.foundation.h.d(i3.h(aVar5, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                x2.d0 d0VarB3 = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI3, mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF3 = mVarA2.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarD3);
                z2.g.a aVar6 = z2.g.k0;
                function0A = aVar6.a();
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
                z4.b(mVarA, d0VarB3, aVar6.e());
                z4.b(mVarA, i0VarF3, aVar6.g());
                function2B = aVar6.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE3, aVar6.f());
                g3 g3Var3 = g3.a;
                MobileOrderCartStepperModel stepperConfiguration3 = mobileOrderCartItemModel.getStepperConfiguration();
                androidx.compose.ui.e eVarR3 = i3.r(aVar5, x3.h.h(24));
                long jI3 = x3.w.i(20);
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zP = z2 | mVarA2.P(mobileOrderCartItemModel);
                objN = mVarA2.N();
                if (zP) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w
                        public final Object invoke(Object obj) {
                            return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$2$0$0(function8, mobileOrderCartItemModel, ((Integer) obj).intValue());
                        }
                    };
                    mVarA2.G(objN);
                } else {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w
                        public final Object invoke(Object obj) {
                            return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$2$0$0(function8, mobileOrderCartItemModel, ((Integer) obj).intValue());
                        }
                    };
                    mVarA2.G(objN);
                }
                function10 = function9;
                MobileOrderCartStepperKt.m52MobileOrderCartSteppervHmCa5Y(stepperConfiguration3, eVarR3, jI3, (Function1) objN, mVarA2, 432, 0);
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zP2 = mVarA2.P(mobileOrderCartItemModel) | z3;
                objN2 = mVarA2.N();
                if (zP2) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.x
                        public final Object invoke() {
                            return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$2$1$0(function10, mobileOrderCartItemModel);
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.x
                        public final Object invoke() {
                            return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$2$1$0(function10, mobileOrderCartItemModel);
                        }
                    };
                    mVarA2.G(objN2);
                }
                MobileOrderCartItemEditButtonsKt.MobileOrderCartItemEditButtons((Function0) objN2, mobileOrderCartItemModel.getSwipeToRemove().getModifyIcon(), mobileOrderCartItemModel.getSwipeToRemove().getModifyText(), mobileOrderCartItemModel.getStepperConfiguration().getItemName(), mVarA2, 0);
                mVarA2 = mVarA2;
                l3.a(f3.d(g3Var3, aVar5, 1.0f, false, 2, (Object) null), mVarA2, 0);
                MobileOrderCartItemSummaryKt.MobileOrderCartItemSummary(mobileOrderCartItemModel.getItemSummary(), mVarA2, 0);
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function6 = function8;
                function7 = function10;
            } else {
                mVarA2.n();
                function6 = function4;
                function7 = function5;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.y
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$3(mobileOrderCartItemModel, function6, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function5 = function3;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i6 != 0) {
                objN4 = mVarA2.N();
                if (objN4 == n1.m.a.a()) {
                    objN4 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.u
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$0$0((MobileOrderCartItemModel) obj, ((Integer) obj2).intValue());
                        }
                    };
                    mVarA2.G(objN4);
                }
                function8 = (Function2) objN4;
            } else {
                function8 = function4;
            }
            if (i4 != 0) {
                objN3 = mVarA2.N();
                if (objN3 == n1.m.a.a()) {
                    objN3 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.v
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$1$0((MobileOrderCartItemModel) obj, (aq.e) obj2);
                        }
                    };
                    mVarA2.G(objN3);
                }
                function9 = (Function2) objN3;
            } else {
                function9 = function5;
            }
            if (n1.w.P()) {
                n1.w.Y(1308548812, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItemFooter (MobileOrderCartItemFooter.kt:27)");
            }
            b2.e.c cVarI4 = b2.e.a.i();
            androidx.compose.ui.e.a aVar7 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarD4 = androidx.compose.foundation.h.d(i3.h(aVar7, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            x2.d0 d0VarB4 = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI4, mVarA2, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF4 = mVarA2.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarD4);
            z2.g.a aVar8 = z2.g.k0;
            function0A = aVar8.a();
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
            z4.b(mVarA, d0VarB4, aVar8.e());
            z4.b(mVarA, i0VarF4, aVar8.g());
            function2B = aVar8.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE4, aVar8.f());
            g3 g3Var4 = g3.a;
            MobileOrderCartStepperModel stepperConfiguration4 = mobileOrderCartItemModel.getStepperConfiguration();
            androidx.compose.ui.e eVarR4 = i3.r(aVar7, x3.h.h(24));
            long jI4 = x3.w.i(20);
            if ((i3 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            zP = z2 | mVarA2.P(mobileOrderCartItemModel);
            objN = mVarA2.N();
            if (zP) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w
                    public final Object invoke(Object obj) {
                        return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$2$0$0(function8, mobileOrderCartItemModel, ((Integer) obj).intValue());
                    }
                };
                mVarA2.G(objN);
            } else {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.w
                    public final Object invoke(Object obj) {
                        return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$2$0$0(function8, mobileOrderCartItemModel, ((Integer) obj).intValue());
                    }
                };
                mVarA2.G(objN);
            }
            function10 = function9;
            MobileOrderCartStepperKt.m52MobileOrderCartSteppervHmCa5Y(stepperConfiguration4, eVarR4, jI4, (Function1) objN, mVarA2, 432, 0);
            if ((i3 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            zP2 = mVarA2.P(mobileOrderCartItemModel) | z3;
            objN2 = mVarA2.N();
            if (zP2) {
                objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.x
                    public final Object invoke() {
                        return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$2$1$0(function10, mobileOrderCartItemModel);
                    }
                };
                mVarA2.G(objN2);
            } else {
                objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.x
                    public final Object invoke() {
                        return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$2$1$0(function10, mobileOrderCartItemModel);
                    }
                };
                mVarA2.G(objN2);
            }
            MobileOrderCartItemEditButtonsKt.MobileOrderCartItemEditButtons((Function0) objN2, mobileOrderCartItemModel.getSwipeToRemove().getModifyIcon(), mobileOrderCartItemModel.getSwipeToRemove().getModifyText(), mobileOrderCartItemModel.getStepperConfiguration().getItemName(), mVarA2, 0);
            mVarA2 = mVarA2;
            l3.a(f3.d(g3Var4, aVar7, 1.0f, false, 2, (Object) null), mVarA2, 0);
            MobileOrderCartItemSummaryKt.MobileOrderCartItemSummary(mobileOrderCartItemModel.getItemSummary(), mVarA2, 0);
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            function6 = function8;
            function7 = function10;
        } else {
            mVarA2.n();
            function6 = function4;
            function7 = function5;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.y
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartItemFooterKt.MobileOrderCartItemFooter$lambda$3(mobileOrderCartItemModel, function6, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemFooter$lambda$0$0(MobileOrderCartItemModel mobileOrderCartItemModel, int i) {
        Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemFooter$lambda$1$0(MobileOrderCartItemModel mobileOrderCartItemModel, aq.e eVar) {
        Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "<unused var>");
        Intrinsics.checkNotNullParameter(eVar, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemFooter$lambda$2$0$0(Function2 function2, MobileOrderCartItemModel mobileOrderCartItemModel, int i) {
        function2.invoke(mobileOrderCartItemModel, Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemFooter$lambda$2$1$0(Function2 function2, MobileOrderCartItemModel mobileOrderCartItemModel) {
        function2.invoke(mobileOrderCartItemModel, aq.e.STEP_COUNTER_MODIFY);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartItemFooter$lambda$3(MobileOrderCartItemModel mobileOrderCartItemModel, Function2 function2, Function2 function3, int i, int i2, n1.m mVar, int i3) {
        MobileOrderCartItemFooter(mobileOrderCartItemModel, function2, function3, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
