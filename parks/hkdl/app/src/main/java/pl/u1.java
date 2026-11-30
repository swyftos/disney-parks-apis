package pl;

import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import g1.af;
import g3.z2;
import jl.PrepareFoodSectionDisplayModel;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a1\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ljl/n;", "prepareFoodSectionDisplayModel", "Lkotlin/Function0;", C4Constants.LogDomain.DEFAULT, "onClickButton", "f", "(Landroidx/compose/ui/Modifier;Ljl/n;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nPrepareMyFood.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrepareMyFood.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/PrepareMyFoodKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,104:1\n87#2:105\n83#2,10:106\n94#2:169\n87#2:170\n84#2,9:171\n94#2:216\n80#3,6:116\n87#3,3:131\n90#3,2:140\n94#3:168\n80#3,6:180\n87#3,3:195\n90#3,2:204\n94#3:215\n391#4,9:122\n400#4:142\n401#4,2:166\n391#4,9:186\n400#4:206\n401#4,2:213\n4360#5,6:134\n4360#5,6:198\n118#6:143\n113#6:144\n113#6:151\n113#6:158\n113#6:159\n113#6:217\n1282#7,6:145\n1282#7,6:152\n1282#7,6:160\n1282#7,6:207\n*S KotlinDebug\n*F\n+ 1 PrepareMyFood.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencedetail/PrepareMyFoodKt\n*L\n35#1:105\n35#1:106,10\n35#1:169\n88#1:170\n88#1:171,9\n88#1:216\n35#1:116,6\n35#1:131,3\n35#1:140,2\n35#1:168\n88#1:180,6\n88#1:195,3\n88#1:204,2\n88#1:215\n35#1:122,9\n35#1:142\n35#1:166,2\n88#1:186,9\n88#1:206\n88#1:213,2\n35#1:134,6\n88#1:198,6\n41#1:143\n41#1:144\n45#1:151\n61#1:158\n66#1:159\n48#1:217\n42#1:145,6\n58#1:152,6\n68#1:160,6\n100#1:207,6\n*E\n"})
public final class u1 {
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0067  */
    /* JADX WARN: Code duplicated, block: B:36:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:56:0x0113  */
    /* JADX WARN: Code duplicated, block: B:58:0x0176  */
    /* JADX WARN: Code duplicated, block: B:61:0x0194  */
    /* JADX WARN: Code duplicated, block: B:62:0x0196  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:75:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:77:0x0234  */
    /* JADX WARN: Code duplicated, block: B:81:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:83:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:86:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    public static final void f(final Modifier modifier, final PrepareFoodSectionDisplayModel prepareFoodSectionDisplayModel, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function1;
        boolean z;
        final Function0<Unit> function2;
        d3 d3VarF;
        Modifier.a aVar;
        y1.e.a aVar2;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        androidx.compose.foundation.layout.e0 e0Var;
        Function0<Unit> function3;
        Object obj;
        androidx.compose.foundation.layout.e0 e0Var2;
        ?? r2;
        Object objO;
        Composer.a aVar3;
        boolean z2;
        Object objO2;
        final Function0<Unit> function4;
        Function0<Unit> function5;
        float f;
        String content;
        Object objO3;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(prepareFoodSectionDisplayModel, "prepareFoodSectionDisplayModel");
        Composer composerD = composer.D(-222816526);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(prepareFoodSectionDisplayModel) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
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
                    function1 = null;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-222816526, i3, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.PrepareMyFood (PrepareMyFood.kt:33)");
                }
                aVar = Modifier.a;
                androidx.compose.foundation.layout.i.m mVarK = androidx.compose.foundation.layout.i.a.k();
                aVar2 = y1.e.a;
                u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(mVarK, aVar2.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, aVar);
                w2.g.a aVar4 = w2.g.y0;
                function0A = aVar4.a();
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
                q3.b(composerA, d0VarA, aVar4.e());
                q3.b(composerA, c0VarI, aVar4.g());
                function2B = aVar4.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar4.f());
                e0Var = androidx.compose.foundation.layout.f0.a;
                if (prepareFoodSectionDisplayModel.getButtonLabel() == null) {
                    composerD.v(-228241711);
                    composerD.t();
                    e0Var2 = e0Var;
                    function5 = function1;
                    obj = null;
                    r2 = 0;
                } else {
                    composerD.v(-228241710);
                    function3 = function1;
                    obj = null;
                    e0Var2 = e0Var;
                    r2 = 0;
                    g1.r0 r0VarB = g1.s0.a.b(b3.a.a(j70.c.hyperion_blue_700, composerD, 0), 0L, 0L, 0L, composerD, g1.s0.r << 12, 14);
                    Modifier modifierO = o2.o(e0Var2.b(modifier, aVar2.g()), u3.h.h((float) 59.5d), u3.h.h(8));
                    objO = composerD.O();
                    aVar3 = Composer.a;
                    if (objO == aVar3.a()) {
                        objO = new Function1() { // from class: pl.p1
                            public final Object invoke(Object obj2) {
                                return u1.g((d3.f0) obj2);
                            }
                        };
                        composerD.I(objO);
                    }
                    Modifier modifierF = d3.u.f(modifierO, false, (Function1) objO, 1, (Object) null);
                    r2 r2VarE = o2.e(u3.h.h(0));
                    if ((i3 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO2 = composerD.O();
                    if (!z2 || objO2 == aVar3.a()) {
                        function4 = function3;
                        objO2 = new Function0() { // from class: pl.q1
                            public final Object invoke() {
                                return u1.h(function4);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        function4 = function3;
                    }
                    function5 = function4;
                    g1.z0.f((Function0) objO2, modifierF, false, (androidx.compose.ui.graphics.x1) null, r0VarB, (g1.t0) null, (androidx.compose.foundation.t) null, r2VarE, (e0.m) null, s1.v.e(-1616804742, true, new Function3() { // from class: pl.r1
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return u1.i(prepareFoodSectionDisplayModel, (e3) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerD, 54), composerD, 817889280, 364);
                    composerD = composerD;
                    composerD.t();
                }
                f = 16;
                j3.a(g3.i(aVar, u3.h.h(f)), composerD, 6);
                content = prepareFoodSectionDisplayModel.getContent();
                if (content == null) {
                    composerD.v(-226880594);
                } else {
                    composerD.v(-226880593);
                    Modifier modifierB = e0Var2.b(o2.r(g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, obj), u3.h.h(f), BitmapDescriptorFactory.HUE_RED, u3.h.h(f), u3.h.h(f), 2, (Object) null), aVar2.g());
                    objO3 = composerD.O();
                    if (objO3 == Composer.a.a()) {
                        objO3 = new Function1() { // from class: pl.s1
                            public final Object invoke(Object obj2) {
                                return u1.j((d3.f0) obj2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    Modifier modifierF2 = d3.u.f(modifierB, (boolean) r2, (Function1) objO3, 1, obj);
                    int iA = r3.j.b.a();
                    long jA = b3.a.a(j70.c.hyperion_slate_900, composerD, (int) r2);
                    long jF = u3.w.f(14);
                    k3.k[] kVarArr = new k3.k[1];
                    kVarArr[r2] = k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null);
                    Composer composer2 = composerD;
                    af.g(content, modifierF2, jA, (i3) null, jF, (k3.y) null, k3.d0.b.c(), k3.m.b(kVarArr), 0L, (r3.k) null, r3.j.h(iA), u3.w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer2, 1597440, 48, 258856);
                    composerD = composer2;
                }
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function2 = function5;
            } else {
                composerD.r();
                function2 = function1;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: pl.t1
                    public final Object invoke(Object obj2, Object obj3) {
                        return u1.k(modifier, prepareFoodSectionDisplayModel, function2, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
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
                function1 = null;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-222816526, i3, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.PrepareMyFood (PrepareMyFood.kt:33)");
            }
            aVar = Modifier.a;
            androidx.compose.foundation.layout.i.m mVarK2 = androidx.compose.foundation.layout.i.a.k();
            aVar2 = y1.e.a;
            u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(mVarK2, aVar2.k(), composerD, 0);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, aVar);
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
            q3.b(composerA, d0VarA2, aVar5.e());
            q3.b(composerA, c0VarI2, aVar5.g());
            function2B = aVar5.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar5.f());
            e0Var = androidx.compose.foundation.layout.f0.a;
            if (prepareFoodSectionDisplayModel.getButtonLabel() == null) {
                composerD.v(-228241711);
                composerD.t();
                e0Var2 = e0Var;
                function5 = function1;
                obj = null;
                r2 = 0;
            } else {
                composerD.v(-228241710);
                function3 = function1;
                obj = null;
                e0Var2 = e0Var;
                r2 = 0;
                g1.r0 r0VarB2 = g1.s0.a.b(b3.a.a(j70.c.hyperion_blue_700, composerD, 0), 0L, 0L, 0L, composerD, g1.s0.r << 12, 14);
                Modifier modifierO2 = o2.o(e0Var2.b(modifier, aVar2.g()), u3.h.h((float) 59.5d), u3.h.h(8));
                objO = composerD.O();
                aVar3 = Composer.a;
                if (objO == aVar3.a()) {
                    objO = new Function1() { // from class: pl.p1
                        public final Object invoke(Object obj2) {
                            return u1.g((d3.f0) obj2);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF3 = d3.u.f(modifierO2, false, (Function1) objO, 1, (Object) null);
                r2 r2VarE2 = o2.e(u3.h.h(0));
                if ((i3 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO2 = composerD.O();
                if (z2) {
                    function4 = function3;
                    objO2 = new Function0() { // from class: pl.q1
                        public final Object invoke() {
                            return u1.h(function4);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    function4 = function3;
                    objO2 = new Function0() { // from class: pl.q1
                        public final Object invoke() {
                            return u1.h(function4);
                        }
                    };
                    composerD.I(objO2);
                }
                function5 = function4;
                g1.z0.f((Function0) objO2, modifierF3, false, (androidx.compose.ui.graphics.x1) null, r0VarB2, (g1.t0) null, (androidx.compose.foundation.t) null, r2VarE2, (e0.m) null, s1.v.e(-1616804742, true, new Function3() { // from class: pl.r1
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return u1.i(prepareFoodSectionDisplayModel, (e3) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerD, 54), composerD, 817889280, 364);
                composerD = composerD;
                composerD.t();
            }
            f = 16;
            j3.a(g3.i(aVar, u3.h.h(f)), composerD, 6);
            content = prepareFoodSectionDisplayModel.getContent();
            if (content == null) {
                composerD.v(-226880594);
            } else {
                composerD.v(-226880593);
                Modifier modifierB2 = e0Var2.b(o2.r(g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, obj), u3.h.h(f), BitmapDescriptorFactory.HUE_RED, u3.h.h(f), u3.h.h(f), 2, (Object) null), aVar2.g());
                objO3 = composerD.O();
                if (objO3 == Composer.a.a()) {
                    objO3 = new Function1() { // from class: pl.s1
                        public final Object invoke(Object obj2) {
                            return u1.j((d3.f0) obj2);
                        }
                    };
                    composerD.I(objO3);
                }
                Modifier modifierF4 = d3.u.f(modifierB2, (boolean) r2, (Function1) objO3, 1, obj);
                int iA2 = r3.j.b.a();
                long jA2 = b3.a.a(j70.c.hyperion_slate_900, composerD, (int) r2);
                long jF2 = u3.w.f(14);
                k3.k[] kVarArr2 = new k3.k[1];
                kVarArr2[r2] = k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null);
                Composer composer3 = composerD;
                af.g(content, modifierF4, jA2, (i3) null, jF2, (k3.y) null, k3.d0.b.c(), k3.m.b(kVarArr2), 0L, (r3.k) null, r3.j.h(iA2), u3.w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer3, 1597440, 48, 258856);
                composerD = composer3;
            }
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function2 = function5;
        } else {
            composerD.r();
            function2 = function1;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pl.t1
                public final Object invoke(Object obj2, Object obj3) {
                    return u1.k(modifier, prepareFoodSectionDisplayModel, function2, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, bl.a.MY_EXP_BUTTON_ORDER_STATUS_PREPARE_FOOD.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(PrepareFoodSectionDisplayModel prepareFoodSectionDisplayModel, e3 e3Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e3Var, "$this$Button");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1616804742, i, -1, "com.disney.hkdlfulfillment.view.compose.myexperiencedetail.PrepareMyFood.<anonymous>.<anonymous>.<anonymous> (PrepareMyFood.kt:46)");
            }
            float f = 30;
            af.g(prepareFoodSectionDisplayModel.getButtonLabel(), o2.q(Modifier.a, u3.h.h(f), u3.h.h(15), u3.h.h(f), u3.h.h(13)), b3.a.a(j70.c.white, composer, 0), (i3) null, u3.w.f(16), (k3.y) null, k3.d0.b.b(), k3.m.b(new k3.k[]{k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.a()), u3.w.f(16), 0, false, 0, 0, (Function1) null, (z2) null, composer, 1597440, 48, 258856);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, bl.a.MY_EXP_TEXT_ORDER_STATUS_WAIT_TIME.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Modifier modifier, PrepareFoodSectionDisplayModel prepareFoodSectionDisplayModel, Function0 function0, int i, int i2, Composer composer, int i3) {
        f(modifier, prepareFoodSectionDisplayModel, function0, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
