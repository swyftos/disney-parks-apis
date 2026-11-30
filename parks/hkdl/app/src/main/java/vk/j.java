package vk;

import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.couchbase.lite.internal.core.C4Constants;
import k1.b0;
import k1.c0;
import k1.d3;
import k1.h2;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import s1.v;
import tk.VistaMoleculeTabModel;
import tk.VistaSurfaceModel;
import tk.q;
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lvk/k;", "model", C4Constants.LogDomain.DEFAULT, "e", "(Lvk/k;Landroidx/compose/runtime/Composer;I)V", "vista-components_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVistaNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaNavigationBar.kt\ncom/disney/components/molecules/VistaNavigationBarKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n75#2:86\n123#3:87\n123#3:88\n123#3:89\n123#3:90\n123#3:91\n99#4:92\n97#4,8:93\n106#4:134\n80#5,6:101\n87#5,3:116\n90#5,2:125\n94#5:133\n391#6,9:107\n400#6:127\n401#6,2:131\n4360#7,6:119\n1878#8,3:128\n*S KotlinDebug\n*F\n+ 1 VistaNavigationBar.kt\ncom/disney/components/molecules/VistaNavigationBarKt\n*L\n32#1:86\n49#1:87\n54#1:88\n55#1:89\n56#1:90\n57#1:91\n51#1:92\n51#1:93,8\n51#1:134\n51#1:101,6\n51#1:116,3\n51#1:125,2\n51#1:133\n51#1:107,9\n51#1:127\n51#1:131,2\n51#1:119,6\n61#1:128,3\n*E\n"})
public final class j {
    public static final void e(final VistaNavigationBarModel vistaNavigationBarModel, Composer composer, final int i) {
        int i2;
        d3 d3VarF;
        Function2 function2;
        Intrinsics.checkNotNullParameter(vistaNavigationBarModel, "model");
        Composer composerD = composer.D(-1389337197);
        if ((i & 6) == 0) {
            i2 = (composerD.R(vistaNavigationBarModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1389337197, i2, -1, "com.disney.components.molecules.VistaNavigationBar (VistaNavigationBar.kt:30)");
            }
            final om.e eVarA = ((om.a) composerD.p(mm.j.o())).a();
            if (eVarA == null) {
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                d3VarF = composerD.F();
                if (d3VarF == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: vk.f
                        public final Object invoke(Object obj, Object obj2) {
                            return j.f(vistaNavigationBarModel, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                b0.d(new h2[]{mm.j.q().d(eVarA.g()), mm.j.r().d(eVarA.h()), mm.j.p().d(eVarA.b())}, v.e(445991123, true, new Function2() { // from class: vk.g
                    public final Object invoke(Object obj, Object obj2) {
                        return j.g(eVarA, vistaNavigationBarModel, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), composerD, h2.i | 48);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }
            d3VarF.a(function2);
        }
        composerD.r();
        d3VarF = composerD.F();
        if (d3VarF != null) {
            function2 = new Function2() { // from class: vk.h
                public final Object invoke(Object obj, Object obj2) {
                    return j.i(vistaNavigationBarModel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            d3VarF.a(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(VistaNavigationBarModel vistaNavigationBarModel, int i, Composer composer, int i2) {
        e(vistaNavigationBarModel, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(final om.e eVar, final VistaNavigationBarModel vistaNavigationBarModel, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(445991123, i, -1, "com.disney.components.molecules.VistaNavigationBar.<anonymous> (VistaNavigationBar.kt:38)");
            }
            tk.k.c(new VistaSurfaceModel(eVar.g().a(), new om.c(eVar.g().e(), eVar.g().f(), eVar.g().c(), eVar.g().g(), eVar.g().d(), (DefaultConstructorMarker) null), n0.h.d(u3.h.h(eVar.g().b())), v.e(-169201847, true, new Function2() { // from class: vk.i
                public final Object invoke(Object obj, Object obj2) {
                    return j.h(eVar, vistaNavigationBarModel, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), null), null, composer, om.c.f, 2);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(om.e eVar, VistaNavigationBarModel vistaNavigationBarModel, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-169201847, i, -1, "com.disney.components.molecules.VistaNavigationBar.<anonymous>.<anonymous> (VistaNavigationBar.kt:50)");
            }
            Modifier modifierQ = o2.q(Modifier.a, u3.h.h(eVar.d()), u3.h.h(eVar.f()), u3.h.h(eVar.e()), u3.h.h(eVar.c()));
            d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.i(), y1.e.a.l(), composer, 6);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierQ);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
            if (composer.E() == null) {
                k1.g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarB, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            f3 f3Var = f3.a;
            composer.v(1746249059);
            int i2 = 0;
            for (Object obj : vistaNavigationBarModel.a()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                q.e(VistaMoleculeTabModel.b((VistaMoleculeTabModel) obj, null, null, null, false, null, false, null, null, null, Integer.valueOf(i2), Integer.valueOf(vistaNavigationBarModel.a().size()), 511, null), Modifier.a, composer, 48, 0);
                i2 = i3;
            }
            composer.t();
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(VistaNavigationBarModel vistaNavigationBarModel, int i, Composer composer, int i2) {
        e(vistaNavigationBarModel, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
