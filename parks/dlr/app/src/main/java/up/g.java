package up;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.q0;
import androidx.compose.ui.graphics.v1;
import c1.oa;
import g3.g0;
import g3.u;
import j3.o0;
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
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.z;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import u3.q;
import u3.s;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lup/h;", "model", StringUtils.EMPTY, "g", "(Landroidx/compose/ui/e;Lup/h;Ln1/m;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFnbStepperNumberPicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FnbStepperNumberPicker.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/stepper/FnbStepperNumberPickerKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,147:1\n99#2:148\n96#2,9:149\n106#2:219\n80#3,6:158\n87#3,3:173\n90#3,2:182\n94#3:218\n391#4,9:164\n400#4:184\n401#4,2:216\n4360#5,6:176\n1282#6,6:185\n1282#6,6:191\n1282#6,6:198\n1282#6,6:204\n1282#6,6:210\n1282#6,6:220\n113#7:197\n*S KotlinDebug\n*F\n+ 1 FnbStepperNumberPicker.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/stepper/FnbStepperNumberPickerKt\n*L\n71#1:148\n71#1:149,9\n71#1:219\n71#1:158,6\n71#1:173,3\n71#1:182,2\n71#1:218\n71#1:164,9\n71#1:184\n71#1:216,2\n71#1:176,6\n78#1:185,6\n85#1:191,6\n100#1:198,6\n116#1:204,6\n123#1:210,6\n142#1:220,6\n98#1:197\n*E\n"})
public final class g {
    public static final void g(@Nullable androidx.compose.ui.e eVar, @NotNull final FnbStepperNumberPickerModel fnbStepperNumberPickerModel, @Nullable m mVar, final int i, final int i2) {
        final androidx.compose.ui.e eVar2;
        int i3;
        Intrinsics.checkNotNullParameter(fnbStepperNumberPickerModel, "model");
        m mVarA = mVar.A(2058629680);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = i | (mVarA.changed(eVar2) ? 4 : 2);
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(fnbStepperNumberPickerModel) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            androidx.compose.ui.e eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (w.P()) {
                w.Y(2058629680, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.stepper.FnbStepperNumberPicker (FnbStepperNumberPicker.kt:66)");
            }
            boolean z = fnbStepperNumberPickerModel.getCurrentValue() > fnbStepperNumberPickerModel.getMinValue();
            boolean z2 = fnbStepperNumberPickerModel.getCurrentValue() < fnbStepperNumberPickerModel.getMaxValue();
            d0 d0VarB = c3.b(j.a.j(), b2.e.a.i(), mVarA, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVar3);
            z2.g.a aVar = z2.g.k0;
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
            androidx.compose.ui.e eVarB = q0.b(fnbStepperNumberPickerModel.getStepperButtonModifier(), true, (f0.m) null, 2, (Object) null);
            boolean zChanged = mVarA.changed(fnbStepperNumberPickerModel);
            Object objN = mVarA.N();
            if (zChanged || objN == m.a.a()) {
                objN = new Function1() { // from class: up.a
                    public final Object invoke(Object obj) {
                        return g.h(fnbStepperNumberPickerModel, (g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarF = u.f(eVarB, false, (Function1) objN, 1, (Object) null);
            Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", e3.d.c(com.disney.wdpro.fnb.commons.d.blue_subtract, mVarA, 0)), TuplesKt.to("active", e3.d.c(com.disney.wdpro.fnb.commons.d.blue_subtract, mVarA, 0)), TuplesKt.to("disabled", e3.d.c(com.disney.wdpro.fnb.commons.d.blue_subtract_disabled, mVarA, 0))});
            boolean zChanged2 = mVarA.changed(fnbStepperNumberPickerModel);
            Object objN2 = mVarA.N();
            if (zChanged2 || objN2 == m.a.a()) {
                objN2 = new Function0() { // from class: up.b
                    public final Object invoke() {
                        return g.i(fnbStepperNumberPickerModel);
                    }
                };
                mVarA.G(objN2);
            }
            kotlin.Function0.b((Function0) objN2, eVarF, z, mapMapOf, mVarA, 0, 0);
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            l3.a(i3.w(aVar2, fnbStepperNumberPickerModel.getStepperSpace()), mVarA, 0);
            androidx.compose.ui.e eVarB2 = q0.b(i3.b(aVar2, x3.h.h(40), 0.0f, 2, (Object) null), true, (f0.m) null, 2, (Object) null);
            boolean zChanged3 = mVarA.changed(fnbStepperNumberPickerModel);
            Object objN3 = mVarA.N();
            if (zChanged3 || objN3 == m.a.a()) {
                objN3 = new Function1() { // from class: up.c
                    public final Object invoke(Object obj) {
                        return g.j(fnbStepperNumberPickerModel, (g0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            androidx.compose.ui.e eVar4 = eVar3;
            boolean z3 = z2;
            oa.l(String.valueOf(fnbStepperNumberPickerModel.getCurrentValue()), u.f(eVarB2, false, (Function1) objN3, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, new j3.g3(e3.a.a(com.disney.wdpro.fnb.commons.c.text_dark_blue, mVarA, 0), fnbStepperNumberPickerModel.getStepperCountFontSize(), (e0) null, (z) null, (a0) null, n3.m.d(), (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVarA, 0, 0, 65020);
            mVarA = mVarA;
            l3.a(i3.w(aVar2, fnbStepperNumberPickerModel.getStepperSpace()), mVarA, 0);
            androidx.compose.ui.e eVarB3 = q0.b(fnbStepperNumberPickerModel.getStepperButtonModifier(), true, (f0.m) null, 2, (Object) null);
            boolean zChanged4 = mVarA.changed(fnbStepperNumberPickerModel);
            Object objN4 = mVarA.N();
            if (zChanged4 || objN4 == m.a.a()) {
                objN4 = new Function1() { // from class: up.d
                    public final Object invoke(Object obj) {
                        return g.k(fnbStepperNumberPickerModel, (g0) obj);
                    }
                };
                mVarA.G(objN4);
            }
            androidx.compose.ui.e eVarF2 = u.f(eVarB3, false, (Function1) objN4, 1, (Object) null);
            Map mapMapOf2 = MapsKt.mapOf(new Pair[]{TuplesKt.to("default", e3.d.c(com.disney.wdpro.fnb.commons.d.blue_add, mVarA, 0)), TuplesKt.to("active", e3.d.c(com.disney.wdpro.fnb.commons.d.blue_add, mVarA, 0)), TuplesKt.to("disabled", e3.d.c(com.disney.wdpro.fnb.commons.d.blue_add_disabled, mVarA, 0))});
            boolean zChanged5 = mVarA.changed(fnbStepperNumberPickerModel);
            Object objN5 = mVarA.N();
            if (zChanged5 || objN5 == m.a.a()) {
                objN5 = new Function0() { // from class: up.e
                    public final Object invoke() {
                        return g.l(fnbStepperNumberPickerModel);
                    }
                };
                mVarA.G(objN5);
            }
            kotlin.Function0.b((Function0) objN5, eVarF2, z3, mapMapOf2, mVarA, 0, 0);
            mVarA.i();
            Unit unit = Unit.INSTANCE;
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar4;
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: up.f
                public final Object invoke(Object obj, Object obj2) {
                    return g.m(eVar2, fnbStepperNumberPickerModel, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(FnbStepperNumberPickerModel fnbStepperNumberPickerModel, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.q0(g0Var, g3.j.b.a());
        String accessibilityMinus = fnbStepperNumberPickerModel.getAccessibilityMinus();
        if (accessibilityMinus != null) {
            g3.d0.f0(g0Var, accessibilityMinus);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(FnbStepperNumberPickerModel fnbStepperNumberPickerModel) {
        if (fnbStepperNumberPickerModel.getCurrentValue() - 1 >= fnbStepperNumberPickerModel.getMinValue()) {
            fnbStepperNumberPickerModel.g().invoke(Integer.valueOf(fnbStepperNumberPickerModel.getCurrentValue() - 1));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(FnbStepperNumberPickerModel fnbStepperNumberPickerModel, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        String accessibilityQuantity = fnbStepperNumberPickerModel.getAccessibilityQuantity();
        if (accessibilityQuantity != null) {
            g3.d0.f0(g0Var, accessibilityQuantity);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(FnbStepperNumberPickerModel fnbStepperNumberPickerModel, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.q0(g0Var, g3.j.b.a());
        String accessibilityPlus = fnbStepperNumberPickerModel.getAccessibilityPlus();
        if (accessibilityPlus != null) {
            g3.d0.f0(g0Var, accessibilityPlus);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(FnbStepperNumberPickerModel fnbStepperNumberPickerModel) {
        if (fnbStepperNumberPickerModel.getCurrentValue() + 1 <= fnbStepperNumberPickerModel.getMaxValue()) {
            fnbStepperNumberPickerModel.g().invoke(Integer.valueOf(fnbStepperNumberPickerModel.getCurrentValue() + 1));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(androidx.compose.ui.e eVar, FnbStepperNumberPickerModel fnbStepperNumberPickerModel, int i, int i2, m mVar, int i3) {
        g(eVar, fnbStepperNumberPickerModel, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
