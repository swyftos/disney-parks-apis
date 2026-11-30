package ok;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.p2;
import com.couchbase.lite.internal.core.C4Constants;
import gl.ComponentThemes;
import gl.Elevation;
import gl.NavigationBarTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mk.VistaMoleculeTabModel;
import mk.VistaSurfaceModel;
import mk.q;
import n1.b3;
import n1.h0;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.x2;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;
import x2.d0;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lok/k;", "model", C4Constants.LogDomain.DEFAULT, "e", "(Lok/k;Ln1/m;I)V", "vista-components_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVistaNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaNavigationBar.kt\ncom/disney/components/molecules/VistaNavigationBarKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n75#2:86\n123#3:87\n123#3:88\n123#3:89\n123#3:90\n123#3:91\n99#4:92\n97#4,8:93\n106#4:134\n80#5,6:101\n87#5,3:116\n90#5,2:125\n94#5:133\n391#6,9:107\n400#6:127\n401#6,2:131\n4360#7,6:119\n1878#8,3:128\n*S KotlinDebug\n*F\n+ 1 VistaNavigationBar.kt\ncom/disney/components/molecules/VistaNavigationBarKt\n*L\n32#1:86\n49#1:87\n54#1:88\n55#1:89\n56#1:90\n57#1:91\n51#1:92\n51#1:93,8\n51#1:134\n51#1:101,6\n51#1:116,3\n51#1:125,2\n51#1:133\n51#1:107,9\n51#1:127\n51#1:131,2\n51#1:119,6\n61#1:128,3\n*E\n"})
public final class j {
    public static final void e(@NotNull final VistaNavigationBarModel vistaNavigationBarModel, @Nullable m mVar, final int i) {
        int i2;
        w3 w3VarC;
        Function2 function2;
        Intrinsics.checkNotNullParameter(vistaNavigationBarModel, "model");
        m mVarA = mVar.A(-1389337197);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(vistaNavigationBarModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-1389337197, i2, -1, "com.disney.components.molecules.VistaNavigationBar (VistaNavigationBar.kt:30)");
            }
            final NavigationBarTheme navigationBar = ((ComponentThemes) mVarA.l(n1.j.o())).getNavigationBar();
            if (navigationBar == null) {
                if (w.P()) {
                    w.X();
                }
                w3VarC = mVarA.C();
                if (w3VarC == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: ok.f
                        public final Object invoke(Object obj, Object obj2) {
                            return j.f(vistaNavigationBarModel, i, (m) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                h0.d(new x2[]{n1.j.q().d(navigationBar.getSurface()), n1.j.r().d(navigationBar.getTab()), n1.j.p().d(navigationBar.getNotificationIndicator())}, v.e(445991123, true, new Function2() { // from class: ok.g
                    public final Object invoke(Object obj, Object obj2) {
                        return j.g(navigationBar, vistaNavigationBarModel, (m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, x2.i | 48);
                if (w.P()) {
                    w.X();
                }
            }
            w3VarC.a(function2);
        }
        mVarA.n();
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            function2 = new Function2() { // from class: ok.h
                public final Object invoke(Object obj, Object obj2) {
                    return j.i(vistaNavigationBarModel, i, (m) obj, ((Integer) obj2).intValue());
                }
            };
            w3VarC.a(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(VistaNavigationBarModel vistaNavigationBarModel, int i, m mVar, int i2) {
        e(vistaNavigationBarModel, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(final NavigationBarTheme navigationBarTheme, final VistaNavigationBarModel vistaNavigationBarModel, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(445991123, i, -1, "com.disney.components.molecules.VistaNavigationBar.<anonymous> (VistaNavigationBar.kt:38)");
            }
            mk.k.c(new VistaSurfaceModel(navigationBarTheme.getSurface().getBackgroundColor(), new Elevation(navigationBarTheme.getSurface().getShadowOffsetX(), navigationBarTheme.getSurface().getShadowOffsetY(), navigationBarTheme.getSurface().getShadowBlurRadius(), navigationBarTheme.getSurface().getShadowSpread(), navigationBarTheme.getSurface().getShadowColor(), null), o0.h.d(x3.h.h(navigationBarTheme.getSurface().getBorderRadius())), v.e(-169201847, true, new Function2() { // from class: ok.i
                public final Object invoke(Object obj, Object obj2) {
                    return j.h(navigationBarTheme, vistaNavigationBarModel, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), null), null, mVar, Elevation.f, 2);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(NavigationBarTheme navigationBarTheme, VistaNavigationBarModel vistaNavigationBarModel, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-169201847, i, -1, "com.disney.components.molecules.VistaNavigationBar.<anonymous>.<anonymous> (VistaNavigationBar.kt:50)");
            }
            androidx.compose.ui.e eVarQ = p2.q(androidx.compose.ui.e.a, x3.h.h(navigationBarTheme.getPaddingLeft()), x3.h.h(navigationBarTheme.getPaddingTop()), x3.h.h(navigationBarTheme.getPaddingRight()), x3.h.h(navigationBarTheme.getPaddingBottom()));
            d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.i(), b2.e.a.l(), mVar, 6);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarQ);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarB, aVar.e());
            z4.b(mVarA, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar.f());
            g3 g3Var = g3.a;
            mVar.s(1746249059);
            int i2 = 0;
            for (Object obj : vistaNavigationBarModel.a()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                q.e(VistaMoleculeTabModel.b((VistaMoleculeTabModel) obj, null, null, null, false, null, false, null, null, null, Integer.valueOf(i2), Integer.valueOf(vistaNavigationBarModel.a().size()), 511, null), androidx.compose.ui.e.a, mVar, 48, 0);
                i2 = i3;
            }
            mVar.q();
            mVar.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(VistaNavigationBarModel vistaNavigationBarModel, int i, m mVar, int i2) {
        e(vistaNavigationBarModel, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
