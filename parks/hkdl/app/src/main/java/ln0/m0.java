package ln0;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.a4;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.s3;
import androidx.compose.foundation.layout.v3;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import b3.a;
import com.couchbase.lite.Defaults;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.views.loading.LoadingState;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import d3.j;
import e0.l;
import e0.m;
import java.util.Map;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u2.d0;
import y1.e;
import yd.k;
import yd.n;
import yd.q;
import zk.f;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\u0006\u001a\u000f\u0010\t\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000e²\u0006\u000e\u0010\u000b\u001a\u0004\u0018\u00010\n8\nX\u008a\u0084\u0002²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/hkdlcore/views/loading/LoadingState;", "loadingState", C4Constants.LogDomain.DEFAULT, "w", "(Lcom/disney/hkdlcore/views/loading/LoadingState;Landroidx/compose/runtime/Composer;I)V", "r", "(Landroidx/compose/runtime/Composer;I)V", "k", "o", "y", "Lud/j;", "composition", C4Constants.LogDomain.DEFAULT, "progress", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nLoadingScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoadingScreen.kt\ncom/disney/hkdlfulfillment/view/compose/LoadingScreenKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,170:1\n87#2,6:171\n94#2:207\n87#2,6:227\n94#2:263\n87#2:271\n83#2,10:272\n87#2,6:322\n94#2:358\n94#2:362\n87#2,6:375\n94#2:411\n80#3,6:177\n87#3,3:192\n90#3,2:201\n94#3:206\n80#3,6:233\n87#3,3:248\n90#3,2:257\n94#3:262\n80#3,6:282\n87#3,3:297\n90#3,2:306\n80#3,6:328\n87#3,3:343\n90#3,2:352\n94#3:357\n94#3:361\n80#3,6:381\n87#3,3:396\n90#3,2:405\n94#3:410\n391#4,9:183\n400#4,3:203\n391#4,9:239\n400#4,3:259\n391#4,9:288\n400#4:308\n391#4,9:334\n400#4,3:354\n401#4,2:359\n391#4,9:387\n400#4,3:407\n4360#5,6:195\n4360#5,6:251\n4360#5,6:300\n4360#5,6:346\n4360#5,6:399\n113#6:208\n113#6:309\n1282#7,6:209\n1282#7,6:215\n1282#7,6:221\n1282#7,6:264\n1282#7,6:310\n1282#7,6:316\n1282#7,6:363\n1282#7,6:369\n75#8:270\n85#9:412\n85#9:413\n*S KotlinDebug\n*F\n+ 1 LoadingScreen.kt\ncom/disney/hkdlfulfillment/view/compose/LoadingScreenKt\n*L\n58#1:171,6\n58#1:207\n91#1:227,6\n91#1:263\n113#1:271\n113#1:272,10\n115#1:322,6\n115#1:358\n113#1:362\n139#1:375,6\n139#1:411\n58#1:177,6\n58#1:192,3\n58#1:201,2\n58#1:206\n91#1:233,6\n91#1:248,3\n91#1:257,2\n91#1:262\n113#1:282,6\n113#1:297,3\n113#1:306,2\n115#1:328,6\n115#1:343,3\n115#1:352,2\n115#1:357\n113#1:361\n139#1:381,6\n139#1:396,3\n139#1:405,2\n139#1:410\n58#1:183,9\n58#1:203,3\n91#1:239,9\n91#1:259,3\n113#1:288,9\n113#1:308\n115#1:334,9\n115#1:354,3\n113#1:359,2\n139#1:387,9\n139#1:407,3\n58#1:195,6\n91#1:251,6\n113#1:300,6\n115#1:346,6\n139#1:399,6\n82#1:208\n114#1:309\n85#1:209,6\n97#1:215,6\n100#1:221,6\n105#1:264,6\n125#1:310,6\n128#1:316,6\n151#1:363,6\n154#1:369,6\n112#1:270\n71#1:412\n76#1:413\n*E\n"})
public final class m0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(int i, Composer composer, int i2) {
        y(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void k(Composer composer, final int i) {
        Composer composerD = composer.D(-1241604155);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(-1241604155, i, -1, "com.disney.hkdlfulfillment.view.compose.FullScreenLoadingContainer (LoadingScreen.kt:89)");
            }
            Modifier modifierD = h.d(g3.d(g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), a.a(zk.a.b, composerD, 0), (x1) null, 2, (Object) null);
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = l.a();
                composerD.I(objO);
            }
            m mVar = (m) objO;
            Object objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function0() { // from class: ol.d0
                    public final Object invoke() {
                        return m0.l();
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF = z.f(modifierD, mVar, (e1) null, true, (String) null, (j) null, (Function0) objO2, 24, (Object) null);
            d0 d0VarA = b0.a(i.a.e(), e.a.g(), composerD, 54);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierF);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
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
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f0 f0Var = f0.a;
            composerD.l();
            Object objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                objO3 = new Function0() { // from class: ol.e0
                    public final Object invoke() {
                        return m0.m();
                    }
                };
                composerD.I(objO3);
            }
            d.m.g(true, (Function0) objO3, composerD, 54, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ol.f0
                public final Object invoke(Object obj, Object obj2) {
                    return m0.n(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(int i, Composer composer, int i2) {
        k(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void o(Composer composer, final int i) {
        Composer composerD = composer.D(-1960511821);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(-1960511821, i, -1, "com.disney.hkdlfulfillment.view.compose.FullScreenLoadingEnableToolbarContainer (LoadingScreen.kt:110)");
            }
            Modifier.a aVar = Modifier.a;
            i iVar = i.a;
            i.m mVarK = iVar.k();
            e.a aVar2 = e.a;
            d0 d0VarA = b0.a(mVarK, aVar2.k(), composerD, 0);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, aVar);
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
            f0 f0Var = f0.a;
            j3.a(g3.r(aVar, u3.h.h(45)), composerD, 6);
            Modifier modifierL = o2.l(h.d(g3.d(g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), a.a(j70.c.white, composerD, 0), (x1) null, 2, (Object) null), v3.g(a4.e(s3.a, composerD, 6), composerD, 0));
            Object objO = composerD.O();
            Composer.a aVar4 = Composer.a;
            if (objO == aVar4.a()) {
                objO = l.a();
                composerD.I(objO);
            }
            m mVar = (m) objO;
            Object objO2 = composerD.O();
            if (objO2 == aVar4.a()) {
                objO2 = new Function0() { // from class: ol.i0
                    public final Object invoke() {
                        return m0.p();
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF = z.f(modifierL, mVar, (e1) null, true, (String) null, (j) null, (Function0) objO2, 24, (Object) null);
            d0 d0VarA2 = b0.a(iVar.e(), aVar2.g(), composerD, 54);
            int iHashCode2 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = c.e(composerD, modifierF);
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
            q3.b(composerA2, d0VarA2, aVar3.e());
            q3.b(composerA2, c0VarI2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar3.f());
            composerD.l();
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ol.j0
                public final Object invoke(Object obj, Object obj2) {
                    return m0.q(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(int i, Composer composer, int i2) {
        o(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void r(Composer composer, final int i) {
        Composer composer2;
        Composer composerD = composer.D(-588737971);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(-588737971, i, -1, "com.disney.hkdlfulfillment.view.compose.LoadingAnimation (LoadingScreen.kt:69)");
            }
            k kVarR = q.r(yd.m.e.a(yd.m.e.b(f.b)), (String) null, (String) null, (String) null, (String) null, (Function3) null, composerD, 0, 62);
            final yd.h hVarC = yd.a.c(s(kVarR), false, false, false, (yd.j) null, BitmapDescriptorFactory.HUE_RED, Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS, (yd.i) null, false, false, composerD, 1572864, 958);
            Modifier modifierB = androidx.compose.foundation.layout.j.b(g3.r(Modifier.a, u3.h.h(100)), 1.0f, false, 2, (Object) null);
            ud.j jVarS = s(kVarR);
            boolean zChanged = composerD.changed(hVarC);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function0() { // from class: ol.k0
                    public final Object invoke() {
                        return Float.valueOf(m0.u(hVarC));
                    }
                };
                composerD.I(objO);
            }
            composer2 = composerD;
            yd.e.a(jVarS, (Function0) objO, modifierB, false, false, false, false, (ud.m0) null, false, (n) null, (e) null, (u2.h) null, false, false, (Map) null, (ud.a) null, false, composer2, 384, 0, 131064);
            if (d.P()) {
                d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ol.l0
                public final Object invoke(Object obj, Object obj2) {
                    return m0.v(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ud.j s(k kVar) {
        return (ud.j) kVar.getValue();
    }

    private static final float t(yd.h hVar) {
        return ((Number) hVar.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float u(yd.h hVar) {
        return t(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(int i, Composer composer, int i2) {
        r(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void w(final LoadingState loadingState, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
        Composer composerD = composer.D(1627083100);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerD.changed(loadingState) : composerD.R(loadingState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (d.P()) {
                d.Y(1627083100, i2, -1, "com.disney.hkdlfulfillment.view.compose.LoadingScreen (LoadingScreen.kt:38)");
            }
            LoadingState.Completed completed = LoadingState.Completed.INSTANCE;
            if (Intrinsics.areEqual(loadingState, completed)) {
                composerD.v(-568156567);
                composerD.t();
            } else if (Intrinsics.areEqual(loadingState, LoadingState.FullScreenLoading.INSTANCE)) {
                composerD.v(-568083438);
                k(composerD, 0);
                composerD.t();
            } else if (Intrinsics.areEqual(loadingState, LoadingState.FullScreenLoadingEnableToolbar.INSTANCE)) {
                composerD.v(-567974907);
                o(composerD, 0);
                composerD.t();
            } else {
                if (!Intrinsics.areEqual(loadingState, LoadingState.TransparentLoading.INSTANCE)) {
                    composerD.v(258765619);
                    composerD.t();
                    throw new NoWhenBranchMatchedException();
                }
                composerD.v(-567866159);
                y(composerD, 0);
                composerD.t();
            }
            if (Intrinsics.areEqual(loadingState, completed)) {
                composerD.v(-569895450);
            } else {
                composerD.v(258780335);
                Modifier modifierD = g3.d(g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                d0 d0VarA = b0.a(i.a.e(), e.a.g(), composerD, 54);
                int iHashCode = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = c.e(composerD, modifierD);
                w2.g.a aVar = w2.g.y0;
                Function0 function0A = aVar.a();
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
                q3.b(composerA, d0VarA, aVar.e());
                q3.b(composerA, c0VarI, aVar.g());
                Function2 function2B = aVar.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar.f());
                f0 f0Var = f0.a;
                r(composerD, 0);
                composerD.l();
            }
            composerD.t();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ol.c0
                public final Object invoke(Object obj, Object obj2) {
                    return m0.x(loadingState, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit x(LoadingState loadingState, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        w(loadingState, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void y(Composer composer, final int i) {
        Composer composerD = composer.D(964392864);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(964392864, i, -1, "com.disney.hkdlfulfillment.view.compose.TransparentLoadingContainer (LoadingScreen.kt:137)");
            }
            Modifier modifierL = o2.l(h.d(g3.d(g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), i0.p(i0.b.j(), 0.8f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14, (Object) null), (x1) null, 2, (Object) null), v3.g(a4.e(s3.a, composerD, 6), composerD, 0));
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = l.a();
                composerD.I(objO);
            }
            m mVar = (m) objO;
            Object objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function0() { // from class: ol.g0
                    public final Object invoke() {
                        return m0.z();
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF = z.f(modifierL, mVar, (e1) null, true, (String) null, (j) null, (Function0) objO2, 24, (Object) null);
            d0 d0VarA = b0.a(i.a.e(), e.a.g(), composerD, 54);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierF);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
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
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f0 f0Var = f0.a;
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ol.h0
                public final Object invoke(Object obj, Object obj2) {
                    return m0.A(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z() {
        return Unit.INSTANCE;
    }
}
