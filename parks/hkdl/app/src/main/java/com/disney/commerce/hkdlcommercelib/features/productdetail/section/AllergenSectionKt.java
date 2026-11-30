package com.disney.commerce.hkdlcommercelib.features.productdetail.section;

import androidx.compose.foundation.d1;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.t;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.r1;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x1;
import b3.a;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.features.productdetail.entity.AllergenAccessibility;
import com.disney.commerce.hkdlcommercelib.features.productdetail.entity.AllergenDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.productdetail.section.AllergenSectionKt;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import d3.f0;
import d3.j;
import d3.u;
import e0.m;
import g1.af;
import g1.pd;
import g3.i0;
import g3.z2;
import j70.f;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.n3;
import k1.q3;
import k3.k;
import k3.s;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;
import r3.q;
import s1.v;
import u2.d0;
import u3.h;
import u3.w;
import z.e;
import z.g0;
import z.l;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\r\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u0084\u0002"}, d2 = {"AllergenSection", C4Constants.LogDomain.DEFAULT, "displayModel", "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/AllergenDisplayModel;", "isExpanded", C4Constants.LogDomain.DEFAULT, "onHeaderClick", "Lkotlin/Function0;", "(Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/AllergenDisplayModel;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AllergenSectionPreview", "(Landroidx/compose/runtime/Composer;I)V", "hkdl-commerce-lib_release", "rotationState", C4Constants.LogDomain.DEFAULT}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nAllergenSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AllergenSection.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/section/AllergenSectionKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,133:1\n113#2:134\n113#2:141\n113#2:227\n113#2:228\n113#2:244\n1282#3,6:135\n1282#3,6:178\n1282#3,6:184\n1282#3,6:229\n1282#3,6:245\n87#4:142\n85#4,8:143\n94#4:242\n80#5,6:151\n87#5,3:166\n90#5,2:175\n80#5,6:200\n87#5,3:215\n90#5,2:224\n94#5:237\n94#5:241\n391#6,9:157\n400#6:177\n391#6,9:206\n400#6:226\n401#6,2:235\n401#6,2:239\n4360#7,6:169\n4360#7,6:218\n99#8:190\n96#8,9:191\n106#8:238\n85#9:243\n*S KotlinDebug\n*F\n+ 1 AllergenSection.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/section/AllergenSectionKt\n*L\n57#1:134\n61#1:141\n76#1:227\n90#1:228\n109#1:244\n58#1:135,6\n68#1:178,6\n70#1:184,6\n91#1:229,6\n111#1:245,6\n54#1:142\n54#1:143,8\n54#1:242\n54#1:151,6\n54#1:166,3\n54#1:175,2\n63#1:200,6\n63#1:215,3\n63#1:224,2\n63#1:237\n54#1:241\n54#1:157,9\n54#1:177\n63#1:206,9\n63#1:226\n63#1:235,2\n54#1:239,2\n54#1:169,6\n63#1:218,6\n63#1:190\n63#1:191,9\n63#1:238\n45#1:243\n*E\n"})
public final class AllergenSectionKt {
    public static final void AllergenSection(final AllergenDisplayModel allergenDisplayModel, boolean z, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        final boolean z2 = z;
        Intrinsics.checkNotNullParameter(allergenDisplayModel, "displayModel");
        Intrinsics.checkNotNullParameter(function0, "onHeaderClick");
        Composer composerD = composer.D(-1736601000);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(allergenDisplayModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.w(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function0) ? 256 : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (d.P()) {
                d.Y(-1736601000, i2, -1, "com.disney.commerce.hkdlcommercelib.features.productdetail.section.AllergenSection (AllergenSection.kt:43)");
            }
            int i3 = i2;
            n3 n3VarE = e.e(z2 ? 0.0f : -90.0f, l.l(200, 0, g0.e(), 2, (Object) null), BitmapDescriptorFactory.HUE_RED, "ArrowRotation", (Function1) null, composerD, 3072, 20);
            Modifier.a aVar = Modifier.a;
            Modifier modifierP = o2.p(g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, h.h(24), 1, (Object) null);
            int i4 = i3 & 14;
            boolean z3 = i4 == 4;
            Object objO = composerD.O();
            if (z3 || objO == Composer.a.a()) {
                objO = new Function1() { // from class: qk.c
                    public final Object invoke(Object obj) {
                        return AllergenSectionKt.AllergenSection$lambda$1$0(allergenDisplayModel, (f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF = u.f(modifierP, false, (Function1) objO, 1, (Object) null);
            i iVar = i.a;
            float fH = h.h(8);
            y1.e.a aVar2 = y1.e.a;
            d0 d0VarA = b0.a(iVar.t(fH, aVar2.l()), aVar2.k(), composerD, 6);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierF);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            y1.e.c cVarI = aVar2.i();
            Modifier modifierH = g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            Object objO2 = composerD.O();
            Composer.a aVar4 = Composer.a;
            if (objO2 == aVar4.a()) {
                objO2 = e0.l.a();
                composerD.I(objO2);
            }
            m mVar = (m) objO2;
            boolean z4 = (i3 & 896) == 256;
            Object objO3 = composerD.O();
            if (z4 || objO3 == aVar4.a()) {
                objO3 = new Function0() { // from class: qk.d
                    public final Object invoke() {
                        return AllergenSectionKt.AllergenSection$lambda$2$1$0(function0);
                    }
                };
                composerD.I(objO3);
            }
            Modifier modifierF2 = z.f(modifierH, mVar, (e1) null, false, (String) null, (j) null, (Function0) objO3, 28, (Object) null);
            d0 d0VarB = b3.b(iVar.j(), cVarI, composerD, 48);
            int iHashCode2 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = c.e(composerD, modifierF2);
            Function0 function0A2 = aVar3.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarB, aVar3.e());
            q3.b(composerA2, c0VarI2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar3.f());
            f3 f3Var = f3.a;
            d1.c(b3.d.c(R.drawable.icon_arrow_down_blue, composerD, 0), (String) null, w0.e(g3.r(aVar, h.h(16)), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, AllergenSection$lambda$0(n3VarE), BitmapDescriptorFactory.HUE_RED, 0L, (x1) null, false, (r1) null, 0L, 0L, 0, 0, (j0) null, 524031, (Object) null), (y1.e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (j0) null, composerD, 48, 120);
            String title = allergenDisplayModel.getTitle();
            z2 z2Var = new z2(a.a(j70.c.hyperion_blue_700, composerD, 0), w.f(18), k3.d0.b.b(), (y) null, (k3.z) null, k3.m.b(new k[]{s.b(f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, w.f(27), (r3.s) null, (i0) null, (r3.h) null, 0, 0, (r3.u) null, 16646104, (DefaultConstructorMarker) null);
            Modifier modifierR = o2.r(aVar, h.h(12), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14, (Object) null);
            boolean z5 = i4 == 4;
            Object objO4 = composerD.O();
            if (z5 || objO4 == aVar4.a()) {
                objO4 = new Function1() { // from class: qk.e
                    public final Object invoke(Object obj) {
                        return AllergenSectionKt.AllergenSection$lambda$2$2$0$0(allergenDisplayModel, (f0) obj);
                    }
                };
                composerD.I(objO4);
            }
            af.g(title, u.f(modifierR, false, (Function1) objO4, 1, (Object) null), 0L, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, z2Var, composerD, 0, 0, 131068);
            composerD.l();
            z2 = z;
            y.d.d(f0Var, z2, (Modifier) null, (androidx.compose.animation.h) null, (androidx.compose.animation.j) null, (String) null, v.e(-1366091574, true, new Function3() { // from class: qk.f
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AllergenSectionKt.AllergenSection$lambda$2$3(allergenDisplayModel, (y.e) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, 1572870 | (i3 & 112), 30);
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: qk.g
                public final Object invoke(Object obj, Object obj2) {
                    return AllergenSectionKt.AllergenSection$lambda$3(allergenDisplayModel, z2, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float AllergenSection$lambda$0(n3<Float> n3Var) {
        return ((Number) n3Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AllergenSection$lambda$1$0(AllergenDisplayModel allergenDisplayModel, f0 f0Var) {
        String containerContentDescription;
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        AllergenAccessibility accessibility = allergenDisplayModel.getAccessibility();
        if (accessibility == null || (containerContentDescription = accessibility.getContainerContentDescription()) == null) {
            containerContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, containerContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AllergenSection$lambda$2$1$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AllergenSection$lambda$2$2$0$0(AllergenDisplayModel allergenDisplayModel, f0 f0Var) {
        String titleContentDescription;
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        AllergenAccessibility accessibility = allergenDisplayModel.getAccessibility();
        if (accessibility == null || (titleContentDescription = accessibility.getTitleContentDescription()) == null) {
            titleContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, titleContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AllergenSection$lambda$2$3(final AllergenDisplayModel allergenDisplayModel, y.e eVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (d.P()) {
            d.Y(-1366091574, i, -1, "com.disney.commerce.hkdlcommercelib.features.productdetail.section.AllergenSection.<anonymous>.<anonymous> (AllergenSection.kt:98)");
        }
        String description = allergenDisplayModel.getDescription();
        z2 z2Var = new z2(a.a(j70.c.hyperion_cool_gray_700, composer, 0), w.f(14), k3.d0.b.f(), (y) null, (k3.z) null, k3.m.b(new k[]{s.b(f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, w.f(21), (r3.s) null, (i0) null, (r3.h) null, 0, 0, (r3.u) null, 16646104, (DefaultConstructorMarker) null);
        Modifier modifierH = g3.h(o2.r(Modifier.a, h.h(28), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14, (Object) null), BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
        boolean zChanged = composer.changed(allergenDisplayModel);
        Object objO = composer.O();
        if (zChanged || objO == Composer.a.a()) {
            objO = new Function1() { // from class: qk.b
                public final Object invoke(Object obj) {
                    return AllergenSectionKt.AllergenSection$lambda$2$3$0$0(allergenDisplayModel, (f0) obj);
                }
            };
            composer.I(objO);
        }
        af.g(description, u.f(modifierH, false, (Function1) objO, 1, (Object) null), 0L, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, z2Var, composer, 0, 0, 131068);
        if (d.P()) {
            d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AllergenSection$lambda$2$3$0$0(AllergenDisplayModel allergenDisplayModel, f0 f0Var) {
        String remarkContentDescription;
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        AllergenAccessibility accessibility = allergenDisplayModel.getAccessibility();
        if (accessibility == null || (remarkContentDescription = accessibility.getRemarkContentDescription()) == null) {
            remarkContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, remarkContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AllergenSection$lambda$3(AllergenDisplayModel allergenDisplayModel, boolean z, Function0 function0, int i, Composer composer, int i2) {
        AllergenSection(allergenDisplayModel, z, function0, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AllergenSectionPreview(Composer composer, final int i) {
        Composer composerD = composer.D(1210922505);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(1210922505, i, -1, "com.disney.commerce.hkdlcommercelib.features.productdetail.section.AllergenSectionPreview (AllergenSection.kt:121)");
            }
            pd.c((Modifier) null, (x1) null, androidx.compose.ui.graphics.i0.b.j(), 0L, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, (t) null, ComposableSingletons$AllergenSectionKt.INSTANCE.m209getLambda$280997148$hkdl_commerce_lib_release(), composerD, 12583296, 123);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: qk.a
                public final Object invoke(Object obj, Object obj2) {
                    return AllergenSectionKt.AllergenSectionPreview$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AllergenSectionPreview$lambda$0(int i, Composer composer, int i2) {
        AllergenSectionPreview(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
