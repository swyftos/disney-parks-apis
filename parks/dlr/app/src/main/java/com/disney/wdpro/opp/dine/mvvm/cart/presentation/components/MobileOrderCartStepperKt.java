package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import android.view.View;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import c1.oa;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001aN\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u0010\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartStepperModel;", "model", "Landroidx/compose/ui/e;", "stepperButtonModifier", "Lx3/v;", "stepperCountFontSize", "Lkotlin/Function1;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lkotlin/ParameterName;", "name", "value", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onChangeValue", "MobileOrderCartStepper-vHmCa5Y", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartStepperModel;Landroidx/compose/ui/e;JLkotlin/jvm/functions/Function1;Ln1/m;II)V", "MobileOrderCartStepper", "MobileOrderCartStepperPreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderCartStepper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderCartStepper.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartStepperKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,161:1\n113#2:162\n113#2:213\n113#2:232\n113#2:233\n113#2:240\n75#3:163\n1282#4,6:164\n1282#4,6:207\n1282#4,6:214\n1282#4,6:220\n1282#4,6:226\n1282#4,6:234\n1282#4,6:241\n1282#4,6:247\n1282#4,6:257\n99#5:170\n96#5,9:171\n106#5:256\n80#6,6:180\n87#6,3:195\n90#6,2:204\n94#6:255\n391#7,9:186\n400#7:206\n401#7,2:253\n4360#8,6:198\n*S KotlinDebug\n*F\n+ 1 MobileOrderCartStepper.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartStepperKt\n*L\n59#1:162\n79#1:213\n113#1:232\n116#1:233\n125#1:240\n65#1:163\n69#1:164,6\n76#1:207,6\n80#1:214,6\n97#1:220,6\n101#1:226,6\n117#1:234,6\n129#1:241,6\n133#1:247,6\n158#1:257,6\n69#1:170\n69#1:171,9\n69#1:256\n69#1:180,6\n69#1:195,3\n69#1:204,2\n69#1:255\n69#1:186,9\n69#1:206\n69#1:253,2\n69#1:198,6\n*E\n"})
public final class MobileOrderCartStepperKt {
    /* JADX WARN: Code duplicated, block: B:112:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:114:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:117:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:119:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:122:0x0337  */
    /* JADX WARN: Code duplicated, block: B:123:0x0339  */
    /* JADX WARN: Code duplicated, block: B:126:0x0340  */
    /* JADX WARN: Code duplicated, block: B:127:0x0342  */
    /* JADX WARN: Code duplicated, block: B:130:0x0359  */
    /* JADX WARN: Code duplicated, block: B:134:0x0363  */
    /* JADX WARN: Code duplicated, block: B:138:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:139:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:144:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:148:0x047e  */
    /* JADX WARN: Code duplicated, block: B:153:0x0499  */
    /* JADX WARN: Code duplicated, block: B:156:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:157:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:161:0x04df  */
    /* JADX WARN: Code duplicated, block: B:168:0x0501  */
    /* JADX WARN: Code duplicated, block: B:171:0x0520  */
    /* JADX WARN: Code duplicated, block: B:173:0x0527  */
    /* JADX WARN: Code duplicated, block: B:176:0x0534  */
    /* JADX WARN: Code duplicated, block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x0081  */
    /* JADX WARN: Code duplicated, block: B:46:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:50:0x009b  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:69:0x0133  */
    /* JADX WARN: Code duplicated, block: B:72:0x013f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0143  */
    /* JADX WARN: Code duplicated, block: B:78:0x0172  */
    /* JADX INFO: renamed from: MobileOrderCartStepper-vHmCa5Y, reason: not valid java name */
    public static final void m52MobileOrderCartSteppervHmCa5Y(@NotNull final MobileOrderCartStepperModel mobileOrderCartStepperModel, @Nullable androidx.compose.ui.e eVar, long j, @NotNull Function1<? super Integer, Unit> function1, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        int i4;
        int i5;
        boolean z;
        final MobileOrderCartStepperModel mobileOrderCartStepperModel2;
        final long j2;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVarR;
        long jI;
        boolean z2;
        boolean z3;
        final View view;
        final String strA;
        String strA2;
        androidx.compose.ui.e eVar4;
        Object objN;
        n1.m.a aVar;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        int currentValue;
        String str;
        androidx.compose.ui.e eVar5;
        String str2;
        androidx.compose.ui.e eVar6;
        int i6;
        Object obj;
        String itemName;
        final String strB;
        boolean zChanged;
        Object objN2;
        Object obj2;
        boolean z4;
        boolean z5;
        boolean zP;
        Object objN3;
        final MobileOrderCartStepperModel mobileOrderCartStepperModel3;
        final MobileOrderCartStepperModel mobileOrderCartStepperModel4;
        View view2;
        int i7;
        int i8;
        Object objN4;
        String itemName2;
        final String strB2;
        boolean zChanged2;
        Object objN5;
        boolean z6;
        final View view3;
        final String str3;
        boolean zP2;
        Object objN6;
        int i9;
        final Function1<? super Integer, Unit> function2 = function1;
        Intrinsics.checkNotNullParameter(mobileOrderCartStepperModel, "model");
        Intrinsics.checkNotNullParameter(function2, "onChangeValue");
        n1.m mVarA2 = mVar.A(347755191);
        if ((i & 6) == 0) {
            i3 = (mVarA2.changed(mobileOrderCartStepperModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                if (mVarA2.x(j)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                if (mVarA2.P(function2)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i3 |= i9;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i10 != 0) {
                    eVarR = i3.r(androidx.compose.ui.e.a, x3.h.h(40));
                } else {
                    eVarR = eVar2;
                }
                if (i4 != 0) {
                    jI = x3.w.i(40);
                } else {
                    jI = j;
                }
                if (n1.w.P()) {
                    n1.w.Y(347755191, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartStepper (MobileOrderCartStepper.kt:61)");
                }
                if (mobileOrderCartStepperModel.getCurrentValue() > mobileOrderCartStepperModel.getMinValue()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (mobileOrderCartStepperModel.getCurrentValue() < mobileOrderCartStepperModel.getMaxValue() || !mobileOrderCartStepperModel.getIncreaseStepperEnabled()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                view = (View) mVarA2.l(AndroidCompositionLocals_androidKt.k());
                strA = e3.h.a(R.string.cart_decrement_stepper_button_quantity_changed, mVarA2, 0);
                strA2 = e3.h.a(R.string.cart_increment_stepper_button_quantity_changed, mVarA2, 0);
                final String strA3 = e3.h.a(R.string.cart_delete_button_announcement, mVarA2, 0);
                b2.e.c cVarI = b2.e.a.i();
                eVar4 = androidx.compose.ui.e.a;
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.h1
                        public final Object invoke(Object obj3) {
                            return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$0$0((g3.g0) obj3);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVarE = g3.u.e(eVar4, false, (Function1) objN);
                boolean z7 = z3;
                x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI, mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarE);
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
                z4.b(mVarA, eVarE2, aVar2.f());
                g3 g3Var = g3.a;
                currentValue = mobileOrderCartStepperModel.getCurrentValue();
                str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                if (currentValue == 1 || mobileOrderCartStepperModel.getOnRemoveIcon() == null) {
                    eVar5 = eVarR;
                    str2 = strA2;
                    eVar6 = eVar4;
                    i6 = 0;
                    obj = null;
                    mVarA2.s(1127798515);
                    int i11 = R.string.cart_decrement_stepper_button;
                    itemName = mobileOrderCartStepperModel.getItemName();
                    if (itemName == null) {
                        itemName = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    }
                    strB = e3.h.b(i11, new Object[]{itemName}, mVarA2, 0);
                    zChanged = mVarA2.changed(strB);
                    objN2 = mVarA2.N();
                    if (zChanged || objN2 == aVar.a()) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.l1
                            public final Object invoke(Object obj3) {
                                return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$1$2$0(strB, (g3.g0) obj3);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    androidx.compose.ui.e eVarF = g3.u.f(eVar5, false, (Function1) objN2, 1, (Object) null);
                    obj2 = "default";
                    Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to(obj2, e3.d.c(R.drawable.blue_subtract, mVarA2, 0)), TuplesKt.to("active", e3.d.c(R.drawable.blue_subtract, mVarA2, 0)), TuplesKt.to("disabled", e3.d.c(R.drawable.blue_subtract_disabled, mVarA2, 0))});
                    if ((i3 & 14) == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if ((i3 & 7168) == 2048) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zP = z5 | z4 | mVarA2.P(view) | mVarA2.changed(strA);
                    objN3 = mVarA2.N();
                    if (!zP || objN3 == aVar.a()) {
                        mobileOrderCartStepperModel3 = mobileOrderCartStepperModel;
                        objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.m1
                            public final Object invoke() {
                                return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$1$3$0(mobileOrderCartStepperModel3, function2, view, strA);
                            }
                        };
                        mVarA2.G(objN3);
                    } else {
                        mobileOrderCartStepperModel3 = mobileOrderCartStepperModel;
                    }
                    Function0 function0 = (Function0) objN3;
                    mobileOrderCartStepperModel4 = mobileOrderCartStepperModel3;
                    view2 = view;
                    pp.o.b(function0, eVarF, z2, mapMapOf, mVarA2, 0, 0);
                    mVarA2.q();
                } else {
                    mVarA2.s(1126919045);
                    int i12 = R.string.cart_delete_button;
                    String itemName3 = mobileOrderCartStepperModel.getItemName();
                    if (itemName3 == null) {
                        itemName3 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                    }
                    final String strB3 = e3.h.b(i12, new Object[]{itemName3}, mVarA2, 0);
                    boolean zChanged3 = mVarA2.changed(strB3);
                    Object objN7 = mVarA2.N();
                    if (zChanged3 || objN7 == aVar.a()) {
                        objN7 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.j1
                            public final Object invoke(Object obj3) {
                                return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$1$0$0(strB3, (g3.g0) obj3);
                            }
                        };
                        mVarA2.G(objN7);
                    }
                    androidx.compose.ui.e eVarR2 = androidx.compose.foundation.layout.p2.r(g3.u.f(eVarR, false, (Function1) objN7, 1, (Object) null), 0.0f, x3.h.h(2), 0.0f, 0.0f, 13, (Object) null);
                    boolean zP3 = ((i3 & 7168) == 2048) | ((i3 & 14) == 4) | mVarA2.P(view) | mVarA2.changed(strA3);
                    Object objN8 = mVarA2.N();
                    if (zP3 || objN8 == aVar.a()) {
                        objN8 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.k1
                            public final Object invoke() {
                                return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$1$1$0(mobileOrderCartStepperModel, function2, view, strA3);
                            }
                        };
                        mVarA2.G(objN8);
                    }
                    androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(eVarR2, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN8, 15, (Object) null);
                    int iIntValue = mobileOrderCartStepperModel.getOnRemoveIcon().intValue();
                    if (iIntValue < 0 || iIntValue > 65535) {
                        throw new IllegalArgumentException("Invalid Char code: " + iIntValue);
                    }
                    eVar5 = eVarR;
                    str2 = strA2;
                    eVar6 = eVar4;
                    obj = null;
                    i6 = 0;
                    oa.l(String.valueOf((char) iIntValue), eVarJ, xp.a.d(), x3.w.i(20), (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, xp.b.a(), mVarA2, 3072, 0, 65520);
                    mVarA2 = mVarA2;
                    mVarA2.q();
                    mobileOrderCartStepperModel4 = mobileOrderCartStepperModel;
                    view2 = view;
                    obj2 = "default";
                }
                float f = 1;
                androidx.compose.ui.e eVar7 = eVar6;
                l3.a(i3.w(eVar7, x3.h.h(f)), mVarA2, 6);
                androidx.compose.ui.e eVarB = i3.b(eVar7, x3.h.h(40), 0.0f, 2, obj);
                i7 = i3 & 14;
                if (i7 == 4) {
                    i8 = 1;
                } else {
                    i8 = i6;
                }
                objN4 = mVarA2.N();
                if (i8 == 0 || objN4 == aVar.a()) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.n1
                        public final Object invoke(Object obj3) {
                            return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$1$4$0(mobileOrderCartStepperModel4, (g3.g0) obj3);
                        }
                    };
                    mVarA2.G(objN4);
                }
                long j3 = jI;
                n1.m mVar2 = mVarA2;
                Object obj3 = obj2;
                int i13 = i3;
                oa.l(String.valueOf(mobileOrderCartStepperModel4.getCurrentValue()), g3.u.e(eVarB, true, (Function1) objN4), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.text_dark_blue, mVarA2, i6), j3, (n3.e0) null, (n3.z) null, (n3.a0) null, xp.c.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar2, 0, 0, 65020);
                mVarA2 = mVar2;
                l3.a(i3.w(eVar7, x3.h.h(f)), mVarA2, 6);
                int i14 = R.string.cart_increment_stepper_button;
                itemName2 = mobileOrderCartStepperModel.getItemName();
                if (itemName2 != null) {
                    str = itemName2;
                }
                strB2 = e3.h.b(i14, new Object[]{str}, mVarA2, 0);
                zChanged2 = mVarA2.changed(strB2);
                objN5 = mVarA2.N();
                if (zChanged2 || objN5 == aVar.a()) {
                    objN5 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.o1
                        public final Object invoke(Object obj4) {
                            return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$1$5$0(strB2, (g3.g0) obj4);
                        }
                    };
                    mVarA2.G(objN5);
                }
                androidx.compose.ui.e eVarF2 = g3.u.f(eVar5, false, (Function1) objN5, 1, (Object) null);
                Map mapMapOf2 = MapsKt.mapOf(new Pair[]{TuplesKt.to(obj3, e3.d.c(R.drawable.blue_add, mVarA2, 0)), TuplesKt.to("active", e3.d.c(R.drawable.blue_add, mVarA2, 0)), TuplesKt.to("disabled", e3.d.c(R.drawable.blue_add_disabled, mVarA2, 0))});
                if (i7 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                view3 = view2;
                str3 = str2;
                zP2 = z6 | ((i13 & 7168) == 2048) | mVarA2.P(view3) | mVarA2.changed(str3);
                objN6 = mVarA2.N();
                if (!zP2 || objN6 == aVar.a()) {
                    mobileOrderCartStepperModel2 = mobileOrderCartStepperModel;
                    function2 = function1;
                    objN6 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.p1
                        public final Object invoke() {
                            return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$1$6$0(mobileOrderCartStepperModel2, function2, view3, str3);
                        }
                    };
                    mVarA2.G(objN6);
                } else {
                    mobileOrderCartStepperModel2 = mobileOrderCartStepperModel;
                    function2 = function1;
                }
                pp.o.b((Function0) objN6, eVarF2, z7, mapMapOf2, mVarA2, 0, 0);
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar5;
                j2 = j3;
            } else {
                mobileOrderCartStepperModel2 = mobileOrderCartStepperModel;
                mVarA2.n();
                j2 = j;
                eVar3 = eVar2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final MobileOrderCartStepperModel mobileOrderCartStepperModel5 = mobileOrderCartStepperModel2;
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.q1
                    public final Object invoke(Object obj4, Object obj5) {
                        return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$2(mobileOrderCartStepperModel5, eVar3, j2, function2, i, i2, (n1.m) obj4, ((Integer) obj5).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        eVar2 = eVar;
        i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (mVarA2.x(j)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i3 |= i5;
        }
        if ((i & 3072) == 0) {
            if (mVarA2.P(function2)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i3 |= i9;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i10 != 0) {
                eVarR = i3.r(androidx.compose.ui.e.a, x3.h.h(40));
            } else {
                eVarR = eVar2;
            }
            if (i4 != 0) {
                jI = x3.w.i(40);
            } else {
                jI = j;
            }
            if (n1.w.P()) {
                n1.w.Y(347755191, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartStepper (MobileOrderCartStepper.kt:61)");
            }
            if (mobileOrderCartStepperModel.getCurrentValue() > mobileOrderCartStepperModel.getMinValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (mobileOrderCartStepperModel.getCurrentValue() < mobileOrderCartStepperModel.getMaxValue()) {
                z3 = false;
            } else {
                z3 = false;
            }
            view = (View) mVarA2.l(AndroidCompositionLocals_androidKt.k());
            strA = e3.h.a(R.string.cart_decrement_stepper_button_quantity_changed, mVarA2, 0);
            strA2 = e3.h.a(R.string.cart_increment_stepper_button_quantity_changed, mVarA2, 0);
            final String strA4 = e3.h.a(R.string.cart_delete_button_announcement, mVarA2, 0);
            b2.e.c cVarI2 = b2.e.a.i();
            eVar4 = androidx.compose.ui.e.a;
            objN = mVarA2.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.h1
                    public final Object invoke(Object obj4) {
                        return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$0$0((g3.g0) obj4);
                    }
                };
                mVarA2.G(objN);
            }
            androidx.compose.ui.e eVarE3 = g3.u.e(eVar4, false, (Function1) objN);
            boolean z8 = z3;
            x2.d0 d0VarB2 = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI2, mVarA2, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarE3);
            z2.g.a aVar3 = z2.g.k0;
            function0A = aVar3.a();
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
            z4.b(mVarA, d0VarB2, aVar3.e());
            z4.b(mVarA, i0VarF2, aVar3.g());
            function2B = aVar3.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE4, aVar3.f());
            g3 g3Var2 = g3.a;
            currentValue = mobileOrderCartStepperModel.getCurrentValue();
            str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            if (currentValue == 1) {
                eVar5 = eVarR;
                str2 = strA2;
                eVar6 = eVar4;
                i6 = 0;
                obj = null;
                mVarA2.s(1127798515);
                int i15 = R.string.cart_decrement_stepper_button;
                itemName = mobileOrderCartStepperModel.getItemName();
                if (itemName == null) {
                    itemName = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                strB = e3.h.b(i15, new Object[]{itemName}, mVarA2, 0);
                zChanged = mVarA2.changed(strB);
                objN2 = mVarA2.N();
                if (zChanged) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.l1
                        public final Object invoke(Object obj4) {
                            return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$1$2$0(strB, (g3.g0) obj4);
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.l1
                        public final Object invoke(Object obj4) {
                            return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$1$2$0(strB, (g3.g0) obj4);
                        }
                    };
                    mVarA2.G(objN2);
                }
                androidx.compose.ui.e eVarF3 = g3.u.f(eVar5, false, (Function1) objN2, 1, (Object) null);
                obj2 = "default";
                Map mapMapOf3 = MapsKt.mapOf(new Pair[]{TuplesKt.to(obj2, e3.d.c(R.drawable.blue_subtract, mVarA2, 0)), TuplesKt.to("active", e3.d.c(R.drawable.blue_subtract, mVarA2, 0)), TuplesKt.to("disabled", e3.d.c(R.drawable.blue_subtract_disabled, mVarA2, 0))});
                if ((i3 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if ((i3 & 7168) == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zP = z5 | z4 | mVarA2.P(view) | mVarA2.changed(strA);
                objN3 = mVarA2.N();
                if (zP) {
                    mobileOrderCartStepperModel3 = mobileOrderCartStepperModel;
                    objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.m1
                        public final Object invoke() {
                            return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$1$3$0(mobileOrderCartStepperModel3, function2, view, strA);
                        }
                    };
                    mVarA2.G(objN3);
                } else {
                    mobileOrderCartStepperModel3 = mobileOrderCartStepperModel;
                    objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.m1
                        public final Object invoke() {
                            return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$1$3$0(mobileOrderCartStepperModel3, function2, view, strA);
                        }
                    };
                    mVarA2.G(objN3);
                }
                Function0 function3 = (Function0) objN3;
                mobileOrderCartStepperModel4 = mobileOrderCartStepperModel3;
                view2 = view;
                pp.o.b(function3, eVarF3, z2, mapMapOf3, mVarA2, 0, 0);
                mVarA2.q();
            } else {
                eVar5 = eVarR;
                str2 = strA2;
                eVar6 = eVar4;
                i6 = 0;
                obj = null;
                mVarA2.s(1127798515);
                int i16 = R.string.cart_decrement_stepper_button;
                itemName = mobileOrderCartStepperModel.getItemName();
                if (itemName == null) {
                    itemName = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                strB = e3.h.b(i16, new Object[]{itemName}, mVarA2, 0);
                zChanged = mVarA2.changed(strB);
                objN2 = mVarA2.N();
                if (zChanged) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.l1
                        public final Object invoke(Object obj4) {
                            return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$1$2$0(strB, (g3.g0) obj4);
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.l1
                        public final Object invoke(Object obj4) {
                            return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$1$2$0(strB, (g3.g0) obj4);
                        }
                    };
                    mVarA2.G(objN2);
                }
                androidx.compose.ui.e eVarF4 = g3.u.f(eVar5, false, (Function1) objN2, 1, (Object) null);
                obj2 = "default";
                Map mapMapOf4 = MapsKt.mapOf(new Pair[]{TuplesKt.to(obj2, e3.d.c(R.drawable.blue_subtract, mVarA2, 0)), TuplesKt.to("active", e3.d.c(R.drawable.blue_subtract, mVarA2, 0)), TuplesKt.to("disabled", e3.d.c(R.drawable.blue_subtract_disabled, mVarA2, 0))});
                if ((i3 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if ((i3 & 7168) == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zP = z5 | z4 | mVarA2.P(view) | mVarA2.changed(strA);
                objN3 = mVarA2.N();
                if (zP) {
                    mobileOrderCartStepperModel3 = mobileOrderCartStepperModel;
                    objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.m1
                        public final Object invoke() {
                            return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$1$3$0(mobileOrderCartStepperModel3, function2, view, strA);
                        }
                    };
                    mVarA2.G(objN3);
                } else {
                    mobileOrderCartStepperModel3 = mobileOrderCartStepperModel;
                    objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.m1
                        public final Object invoke() {
                            return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$1$3$0(mobileOrderCartStepperModel3, function2, view, strA);
                        }
                    };
                    mVarA2.G(objN3);
                }
                Function0 function4 = (Function0) objN3;
                mobileOrderCartStepperModel4 = mobileOrderCartStepperModel3;
                view2 = view;
                pp.o.b(function4, eVarF4, z2, mapMapOf4, mVarA2, 0, 0);
                mVarA2.q();
            }
            float f2 = 1;
            androidx.compose.ui.e eVar8 = eVar6;
            l3.a(i3.w(eVar8, x3.h.h(f2)), mVarA2, 6);
            androidx.compose.ui.e eVarB2 = i3.b(eVar8, x3.h.h(40), 0.0f, 2, obj);
            i7 = i3 & 14;
            if (i7 == 4) {
                i8 = 1;
            } else {
                i8 = i6;
            }
            objN4 = mVarA2.N();
            if (i8 == 0) {
                objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.n1
                    public final Object invoke(Object obj4) {
                        return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$1$4$0(mobileOrderCartStepperModel4, (g3.g0) obj4);
                    }
                };
                mVarA2.G(objN4);
            } else {
                objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.n1
                    public final Object invoke(Object obj4) {
                        return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$1$4$0(mobileOrderCartStepperModel4, (g3.g0) obj4);
                    }
                };
                mVarA2.G(objN4);
            }
            long j4 = jI;
            n1.m mVar3 = mVarA2;
            Object obj4 = obj2;
            int i17 = i3;
            oa.l(String.valueOf(mobileOrderCartStepperModel4.getCurrentValue()), g3.u.e(eVarB2, true, (Function1) objN4), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(R.color.text_dark_blue, mVarA2, i6), j4, (n3.e0) null, (n3.z) null, (n3.a0) null, xp.c.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar3, 0, 0, 65020);
            mVarA2 = mVar3;
            l3.a(i3.w(eVar8, x3.h.h(f2)), mVarA2, 6);
            int i18 = R.string.cart_increment_stepper_button;
            itemName2 = mobileOrderCartStepperModel.getItemName();
            if (itemName2 != null) {
                str = itemName2;
            }
            strB2 = e3.h.b(i18, new Object[]{str}, mVarA2, 0);
            zChanged2 = mVarA2.changed(strB2);
            objN5 = mVarA2.N();
            if (zChanged2) {
                objN5 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.o1
                    public final Object invoke(Object obj5) {
                        return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$1$5$0(strB2, (g3.g0) obj5);
                    }
                };
                mVarA2.G(objN5);
            } else {
                objN5 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.o1
                    public final Object invoke(Object obj5) {
                        return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$1$5$0(strB2, (g3.g0) obj5);
                    }
                };
                mVarA2.G(objN5);
            }
            androidx.compose.ui.e eVarF5 = g3.u.f(eVar5, false, (Function1) objN5, 1, (Object) null);
            Map mapMapOf5 = MapsKt.mapOf(new Pair[]{TuplesKt.to(obj4, e3.d.c(R.drawable.blue_add, mVarA2, 0)), TuplesKt.to("active", e3.d.c(R.drawable.blue_add, mVarA2, 0)), TuplesKt.to("disabled", e3.d.c(R.drawable.blue_add_disabled, mVarA2, 0))});
            if (i7 == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            view3 = view2;
            str3 = str2;
            zP2 = z6 | ((i17 & 7168) == 2048) | mVarA2.P(view3) | mVarA2.changed(str3);
            objN6 = mVarA2.N();
            if (zP2) {
                mobileOrderCartStepperModel2 = mobileOrderCartStepperModel;
                function2 = function1;
                objN6 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.p1
                    public final Object invoke() {
                        return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$1$6$0(mobileOrderCartStepperModel2, function2, view3, str3);
                    }
                };
                mVarA2.G(objN6);
            } else {
                mobileOrderCartStepperModel2 = mobileOrderCartStepperModel;
                function2 = function1;
                objN6 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.p1
                    public final Object invoke() {
                        return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$1$6$0(mobileOrderCartStepperModel2, function2, view3, str3);
                    }
                };
                mVarA2.G(objN6);
            }
            pp.o.b((Function0) objN6, eVarF5, z8, mapMapOf5, mVarA2, 0, 0);
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar5;
            j2 = j4;
        } else {
            mobileOrderCartStepperModel2 = mobileOrderCartStepperModel;
            mVarA2.n();
            j2 = j;
            eVar3 = eVar2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            final MobileOrderCartStepperModel mobileOrderCartStepperModel6 = mobileOrderCartStepperModel2;
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.q1
                public final Object invoke(Object obj5, Object obj6) {
                    return MobileOrderCartStepperKt.MobileOrderCartStepper_vHmCa5Y$lambda$2(mobileOrderCartStepperModel6, eVar3, j2, function2, i, i2, (n1.m) obj5, ((Integer) obj6).intValue());
                }
            });
        }
    }

    public static final void MobileOrderCartStepperPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(398979092);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(398979092, i, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartStepperPreview (MobileOrderCartStepper.kt:148)");
            }
            MobileOrderCartStepperModel mobileOrderCartStepperModel = new MobileOrderCartStepperModel(0, 100, 1, 58155, "1/3 lb Angus Cheeseburger", false, 32, null);
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.r1
                    public final Object invoke(Object obj) {
                        return MobileOrderCartStepperKt.MobileOrderCartStepperPreview$lambda$0$0(((Integer) obj).intValue());
                    }
                };
                mVarA.G(objN);
            }
            m52MobileOrderCartSteppervHmCa5Y(mobileOrderCartStepperModel, null, 0L, (Function1) objN, mVarA, 3072, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.i1
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderCartStepperKt.MobileOrderCartStepperPreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartStepperPreview$lambda$0$0(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartStepperPreview$lambda$1(int i, n1.m mVar, int i2) {
        MobileOrderCartStepperPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartStepper_vHmCa5Y$lambda$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartStepper_vHmCa5Y$lambda$1$0$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartStepper_vHmCa5Y$lambda$1$1$0(MobileOrderCartStepperModel mobileOrderCartStepperModel, Function1 function1, View view, String str) {
        if (mobileOrderCartStepperModel.getCurrentValue() - 1 >= mobileOrderCartStepperModel.getMinValue()) {
            function1.invoke(Integer.valueOf(mobileOrderCartStepperModel.getCurrentValue() - 1));
            view.announceForAccessibility(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartStepper_vHmCa5Y$lambda$1$2$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartStepper_vHmCa5Y$lambda$1$3$0(MobileOrderCartStepperModel mobileOrderCartStepperModel, Function1 function1, View view, String str) {
        if (mobileOrderCartStepperModel.getCurrentValue() - 1 >= mobileOrderCartStepperModel.getMinValue()) {
            function1.invoke(Integer.valueOf(mobileOrderCartStepperModel.getCurrentValue() - 1));
            view.announceForAccessibility(str + (mobileOrderCartStepperModel.getCurrentValue() - 1));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartStepper_vHmCa5Y$lambda$1$4$0(MobileOrderCartStepperModel mobileOrderCartStepperModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, String.valueOf(mobileOrderCartStepperModel.getCurrentValue()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartStepper_vHmCa5Y$lambda$1$5$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartStepper_vHmCa5Y$lambda$1$6$0(MobileOrderCartStepperModel mobileOrderCartStepperModel, Function1 function1, View view, String str) {
        if (mobileOrderCartStepperModel.getCurrentValue() + 1 <= mobileOrderCartStepperModel.getMaxValue()) {
            function1.invoke(Integer.valueOf(mobileOrderCartStepperModel.getCurrentValue() + 1));
            view.announceForAccessibility(str + (mobileOrderCartStepperModel.getCurrentValue() + 1));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderCartStepper_vHmCa5Y$lambda$2(MobileOrderCartStepperModel mobileOrderCartStepperModel, androidx.compose.ui.e eVar, long j, Function1 function1, int i, int i2, n1.m mVar, int i3) {
        m52MobileOrderCartSteppervHmCa5Y(mobileOrderCartStepperModel, eVar, j, function1, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
