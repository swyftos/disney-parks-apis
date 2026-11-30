package pl;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.couchbase.lite.internal.core.C4Constants;
import g1.af;
import g1.k7;
import g3.z2;
import jl.OrderNumberTextDisplayModel;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a3\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ljl/g;", "model", "Lkotlin/Function0;", C4Constants.LogDomain.DEFAULT, "onClickIcon", "e", "(Landroidx/compose/ui/Modifier;Ljl/g;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nOrderNumberText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderNumberText.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/OrderNumberTextKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,97:1\n113#2:98\n113#2:136\n113#2:137\n113#2:177\n70#3:99\n67#3,9:100\n77#3:203\n80#4,6:109\n87#4,3:124\n90#4,2:133\n80#4,6:144\n87#4,3:159\n90#4,2:168\n94#4:198\n94#4:202\n391#5,9:115\n400#5:135\n391#5,9:150\n400#5:170\n401#5,2:196\n401#5,2:200\n4360#6,6:127\n4360#6,6:162\n99#7,6:138\n106#7:199\n1282#8,6:171\n1282#8,6:178\n1282#8,6:184\n1282#8,6:190\n*S KotlinDebug\n*F\n+ 1 OrderNumberText.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/OrderNumberTextKt\n*L\n40#1:98\n45#1:136\n46#1:137\n69#1:177\n38#1:99\n38#1:100,9\n38#1:203\n38#1:109,6\n38#1:124,3\n38#1:133,2\n43#1:144,6\n43#1:159,3\n43#1:168,2\n43#1:198\n38#1:202\n38#1:115,9\n38#1:135\n43#1:150,9\n43#1:170\n43#1:196,2\n38#1:200,2\n38#1:127,6\n43#1:162,6\n43#1:138,6\n43#1:199\n52#1:171,6\n71#1:178,6\n74#1:184,6\n78#1:190,6\n*E\n"})
public final class f1 {
    /* JADX WARN: Code duplicated, block: B:102:0x032d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0332  */
    /* JADX WARN: Code duplicated, block: B:107:0x033d  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0064  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:56:0x0108  */
    /* JADX WARN: Code duplicated, block: B:59:0x015d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0169  */
    /* JADX WARN: Code duplicated, block: B:63:0x016d  */
    /* JADX WARN: Code duplicated, block: B:68:0x019a  */
    /* JADX WARN: Code duplicated, block: B:78:0x026b  */
    /* JADX WARN: Code duplicated, block: B:81:0x027f  */
    /* JADX WARN: Code duplicated, block: B:82:0x028c  */
    /* JADX WARN: Code duplicated, block: B:84:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:87:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:88:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:95:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:98:0x02fb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v4 */
    public static final void e(Modifier modifier, final OrderNumberTextDisplayModel orderNumberTextDisplayModel, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Function0<Unit> function1;
        boolean z;
        final Modifier modifier3;
        final Function0<Unit> function2;
        d3 d3VarF;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Modifier modifier4;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        String title;
        Modifier modifier5;
        Function0<Unit> function3;
        ?? r0;
        Integer rightIconResId;
        Object objO;
        Composer.a aVar;
        ?? r14;
        Object objO2;
        final Function0<Unit> function4;
        Object objO3;
        Function0<Unit> function5;
        Intrinsics.checkNotNullParameter(orderNumberTextDisplayModel, "model");
        Composer composerD = composer.D(-1329040176);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(orderNumberTextDisplayModel) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                function1 = function0;
                i3 |= composerD.R(function1) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i4 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i5 != 0) {
                    function1 = null;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1329040176, i3, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.OrderNumberText (OrderNumberText.kt:36)");
                }
                float f = 8;
                Modifier modifierD = androidx.compose.foundation.h.d(c2.e.a(modifier3, n0.h.d(u3.h.h(f))), b3.a.a(j70.c.hyperion_blue_000, composerD, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                y1.e.a aVar2 = y1.e.a;
                u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(aVar2.o(), false);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierD);
                w2.g.a aVar3 = w2.g.y0;
                function0A = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI, aVar3.e());
                q3.b(composerA, c0VarI, aVar3.g());
                function2B = aVar3.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar3.f());
                androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
                modifier4 = Modifier.a;
                Modifier modifierO = o2.o(modifier4, u3.h.h(16), u3.h.h(4));
                u2.d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.r(u3.h.h(f)), aVar2.i(), composerD, 54);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierO);
                function0A2 = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarB, aVar3.e());
                q3.b(composerA2, c0VarI2, aVar3.g());
                function2B2 = aVar3.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar3.f());
                f3 f3Var = f3.a;
                title = orderNumberTextDisplayModel.getTitle();
                if (title == null && (!StringsKt.isBlank(title))) {
                    composerD.v(1457263258);
                    Object objO4 = composerD.O();
                    if (objO4 == Composer.a.a()) {
                        objO4 = new Function1() { // from class: pl.b1
                            public final Object invoke(Object obj) {
                                return f1.f((d3.f0) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Modifier modifierF = d3.u.f(modifier4, false, (Function1) objO4, 1, (Object) null);
                    function3 = function1;
                    modifier5 = modifier4;
                    r0 = 0;
                    af.g(orderNumberTextDisplayModel.getTitle(), modifierF, b3.a.a(j70.c.hyperion_slate_900, composerD, 0), (i3) null, u3.w.f(20), (k3.y) null, k3.d0.b.c(), k3.m.b(new k3.k[]{k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, u3.w.f(30), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 259880);
                    composerD = composerD;
                } else {
                    modifier5 = modifier4;
                    function3 = function1;
                    r0 = 0;
                    composerD.v(1455222652);
                }
                composerD.t();
                rightIconResId = orderNumberTextDisplayModel.getRightIconResId();
                if (rightIconResId == null) {
                    composerD.v(1457925076);
                    composerD.t();
                    function5 = function3;
                } else {
                    composerD.v(1457925077);
                    i2.d dVarC = b3.d.c(rightIconResId.intValue(), composerD, (int) r0);
                    Modifier modifierR = g3.r(modifier5, u3.h.h(20));
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = e0.l.a();
                        composerD.I(objO);
                    }
                    e0.m mVar = (e0.m) objO;
                    if ((i3 & 896) == 256) {
                        r14 = 1;
                    } else {
                        r14 = r0;
                    }
                    objO2 = composerD.O();
                    if (r14 == 0 || objO2 == aVar.a()) {
                        function4 = function3;
                        objO2 = new Function0() { // from class: pl.c1
                            public final Object invoke() {
                                return f1.g(function4);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        function4 = function3;
                    }
                    Modifier modifierF2 = androidx.compose.foundation.z.f(modifierR, mVar, (androidx.compose.foundation.e1) null, true, (String) null, (d3.j) null, (Function0) objO2, 24, (Object) null);
                    objO3 = composerD.O();
                    if (objO3 == aVar.a()) {
                        objO3 = new Function1() { // from class: pl.d1
                            public final Object invoke(Object obj) {
                                return f1.h((d3.f0) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    function5 = function4;
                    k7.d(dVarC, (String) null, d3.u.f(modifierF2, (boolean) r0, (Function1) objO3, 1, (Object) null), b3.a.a(orderNumberTextDisplayModel.getRightIconColorResId(), composerD, (int) r0), composerD, 48, 0);
                    Unit unit = Unit.INSTANCE;
                    composerD.t();
                }
                composerD.l();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function2 = function5;
            } else {
                composerD.r();
                modifier3 = modifier2;
                function2 = function1;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: pl.e1
                    public final Object invoke(Object obj, Object obj2) {
                        return f1.i(modifier3, orderNumberTextDisplayModel, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function1 = function0;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i4 != 0) {
                modifier3 = Modifier.a;
            } else {
                modifier3 = modifier2;
            }
            if (i5 != 0) {
                function1 = null;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1329040176, i3, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.OrderNumberText (OrderNumberText.kt:36)");
            }
            float f2 = 8;
            Modifier modifierD2 = androidx.compose.foundation.h.d(c2.e.a(modifier3, n0.h.d(u3.h.h(f2))), b3.a.a(j70.c.hyperion_blue_000, composerD, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            y1.e.a aVar4 = y1.e.a;
            u2.d0 d0VarI2 = androidx.compose.foundation.layout.p.i(aVar4.o(), false);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI3 = composerD.i();
            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierD2);
            w2.g.a aVar5 = w2.g.y0;
            function0A = aVar5.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarI2, aVar5.e());
            q3.b(composerA, c0VarI3, aVar5.g());
            function2B = aVar5.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE3, aVar5.f());
            androidx.compose.foundation.layout.v vVar2 = androidx.compose.foundation.layout.v.a;
            modifier4 = Modifier.a;
            Modifier modifierO2 = o2.o(modifier4, u3.h.h(16), u3.h.h(4));
            u2.d0 d0VarB2 = b3.b(androidx.compose.foundation.layout.i.a.r(u3.h.h(f2)), aVar4.i(), composerD, 54);
            iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierO2);
            function0A2 = aVar5.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarB2, aVar5.e());
            q3.b(composerA2, c0VarI4, aVar5.g());
            function2B2 = aVar5.b();
            if (composerA2.C()) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            } else {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE4, aVar5.f());
            f3 f3Var2 = f3.a;
            title = orderNumberTextDisplayModel.getTitle();
            if (title == null) {
                modifier5 = modifier4;
                function3 = function1;
                r0 = 0;
                composerD.v(1455222652);
            } else {
                modifier5 = modifier4;
                function3 = function1;
                r0 = 0;
                composerD.v(1455222652);
            }
            composerD.t();
            rightIconResId = orderNumberTextDisplayModel.getRightIconResId();
            if (rightIconResId == null) {
                composerD.v(1457925076);
                composerD.t();
                function5 = function3;
            } else {
                composerD.v(1457925077);
                i2.d dVarC2 = b3.d.c(rightIconResId.intValue(), composerD, (int) r0);
                Modifier modifierR2 = g3.r(modifier5, u3.h.h(20));
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = e0.l.a();
                    composerD.I(objO);
                }
                e0.m mVar2 = (e0.m) objO;
                if ((i3 & 896) == 256) {
                    r14 = 1;
                } else {
                    r14 = r0;
                }
                objO2 = composerD.O();
                if (r14 == 0) {
                    function4 = function3;
                    objO2 = new Function0() { // from class: pl.c1
                        public final Object invoke() {
                            return f1.g(function4);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    function4 = function3;
                    objO2 = new Function0() { // from class: pl.c1
                        public final Object invoke() {
                            return f1.g(function4);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierF3 = androidx.compose.foundation.z.f(modifierR2, mVar2, (androidx.compose.foundation.e1) null, true, (String) null, (d3.j) null, (Function0) objO2, 24, (Object) null);
                objO3 = composerD.O();
                if (objO3 == aVar.a()) {
                    objO3 = new Function1() { // from class: pl.d1
                        public final Object invoke(Object obj) {
                            return f1.h((d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                function5 = function4;
                k7.d(dVarC2, (String) null, d3.u.f(modifierF3, (boolean) r0, (Function1) objO3, 1, (Object) null), b3.a.a(orderNumberTextDisplayModel.getRightIconColorResId(), composerD, (int) r0), composerD, 48, 0);
                Unit unit2 = Unit.INSTANCE;
                composerD.t();
            }
            composerD.l();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function2 = function5;
        } else {
            composerD.r();
            modifier3 = modifier2;
            function2 = function1;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pl.e1
                public final Object invoke(Object obj, Object obj2) {
                    return f1.i(modifier3, orderNumberTextDisplayModel, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, bl.a.MY_EXP_TEXT_ORDER_STATUS_ORDER_NUMBER.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, bl.a.MY_EXP_ICON_ORDER_STATUS_QR_CODE.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Modifier modifier, OrderNumberTextDisplayModel orderNumberTextDisplayModel, Function0 function0, int i, int i2, Composer composer, int i3) {
        e(modifier, orderNumberTextDisplayModel, function0, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
