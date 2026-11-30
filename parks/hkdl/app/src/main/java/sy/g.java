package sy;

import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.l3;
import k1.o1;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u2.d0;
import z.h0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aa\u0010\r\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\t0\b2\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "loading", "Lzu/n;", "locationBannerModel", "Lsy/z;", "newOfferModel", "Lsy/h;", "expiredOfferModel", "Lkotlin/Function1;", "", "onSelectOffer", "", "onCancel", "d", "(ZLzu/n;Lsy/z;Lsy/h;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderArrivalWindowErrorScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderArrivalWindowErrorScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderArrivalWindowErrorScreenKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,153:1\n87#2:154\n84#2,9:155\n87#2,6:191\n94#2:239\n94#2:243\n80#3,6:164\n87#3,3:179\n90#3,2:188\n80#3,6:197\n87#3,3:212\n90#3,2:221\n94#3:238\n94#3:242\n391#4,9:170\n400#4:190\n391#4,9:203\n400#4:223\n401#4,2:236\n401#4,2:240\n4360#5,6:182\n4360#5,6:215\n1282#6,6:224\n1282#6,6:230\n1282#6,6:244\n1282#6,6:250\n1282#6,6:256\n1282#6,6:262\n1282#6,6:268\n1282#6,6:274\n*S KotlinDebug\n*F\n+ 1 MobileOrderArrivalWindowErrorScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderArrivalWindowErrorScreenKt\n*L\n34#1:154\n34#1:155,9\n46#1:191,6\n46#1:239\n34#1:243\n34#1:164,6\n34#1:179,3\n34#1:188,2\n46#1:197,6\n46#1:212,3\n46#1:221,2\n46#1:238\n34#1:242\n34#1:170,9\n34#1:190\n46#1:203,9\n46#1:223\n46#1:236,2\n34#1:240,2\n34#1:182,6\n46#1:215,6\n53#1:224,6\n54#1:230,6\n109#1:244,6\n110#1:250,6\n131#1:256,6\n132#1:262,6\n149#1:268,6\n150#1:274,6\n*E\n"})
public final class g {
    public static final void d(final boolean z, final zu.n nVar, final MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, final h hVar, final Function1<? super MobileOrderRecommendArrivalWindowNewOfferModel, Unit> function1, final Function1<? super String, Unit> function2, Composer composer, final int i) {
        int i2;
        int i3;
        l3 l3Var;
        Intrinsics.checkNotNullParameter(function1, "onSelectOffer");
        Intrinsics.checkNotNullParameter(function2, "onCancel");
        Composer composerD = composer.D(1570208958);
        if ((i & 6) == 0) {
            i2 = (composerD.w(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerD.changed(nVar) : composerD.R(nVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.changed(mobileOrderRecommendArrivalWindowNewOfferModel) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.changed(hVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerD.R(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerD.R(function2) ? 131072 : 65536;
        }
        if (composerD.g((74899 & i2) != 74898, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1570208958, i2, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowScreen (MobileOrderArrivalWindowErrorScreen.kt:32)");
            }
            Modifier.a aVar = Modifier.a;
            i0.a aVar2 = i0.b;
            Modifier modifierF = g3.f(androidx.compose.foundation.h.d(aVar, aVar2.j(), (x1) null, 2, (Object) null), 0.0f, 1, (Object) null);
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
            androidx.compose.foundation.layout.i.m mVarK = iVar.k();
            y1.e.a aVar3 = y1.e.a;
            d0 d0VarA = b0.a(mVarK, aVar3.k(), composerD, 0);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
            w2.g.a aVar4 = w2.g.y0;
            Function0 function0A = aVar4.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar4.e());
            q3.b(composerA, c0VarI, aVar4.g());
            Function2 function2B = aVar4.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar4.f());
            f0 f0Var = f0.a;
            if (z) {
                composerD.v(2025721128);
                ty.c.c(0L, composerD, 0, 1);
                composerD.t();
            } else {
                composerD.v(2025824699);
                if (nVar == null) {
                    composerD.v(2025811523);
                } else {
                    composerD.v(2025811524);
                    zu.m.f(nVar, composerD, zu.n.$stable);
                    Unit unit = Unit.INSTANCE;
                }
                composerD.t();
                Modifier modifierD = androidx.compose.foundation.h.d(aVar, aVar2.j(), (x1) null, 2, (Object) null);
                d0 d0VarA2 = b0.a(iVar.e(), aVar3.g(), composerD, 54);
                int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierD);
                Function0 function0A2 = aVar4.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                Composer composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarA2, aVar4.e());
                q3.b(composerA2, c0VarI2, aVar4.g());
                Function2 function2B2 = aVar4.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar4.f());
                Object objO = composerD.O();
                Composer.a aVar5 = Composer.a;
                if (objO == aVar5.a()) {
                    i3 = 2;
                    l3Var = null;
                    objO = androidx.compose.runtime.d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                    composerD.I(objO);
                } else {
                    i3 = 2;
                    l3Var = null;
                }
                o1 o1Var = (o1) objO;
                Object objO2 = composerD.O();
                if (objO2 == aVar5.a()) {
                    objO2 = androidx.compose.runtime.d0.i(Boolean.FALSE, l3Var, i3, l3Var);
                    composerD.I(objO2);
                }
                o1 o1Var2 = (o1) objO2;
                o1Var.setValue(Boolean.valueOf(mobileOrderRecommendArrivalWindowNewOfferModel != null));
                o1Var2.setValue(false);
                y.d.d(f0Var, ((Boolean) o1Var.getValue()).booleanValue(), (Modifier) null, androidx.compose.animation.f.o((h0) null, 0.0f, 3, (Object) null), androidx.compose.animation.f.q((h0) null, 0.0f, 3, (Object) null), (String) null, s1.v.e(137484886, true, new Function3() { // from class: sy.d
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return g.e(mobileOrderRecommendArrivalWindowNewOfferModel, function1, function2, (y.e) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, 1600518, 18);
                y.d.d(f0Var, ((Boolean) o1Var2.getValue()).booleanValue(), (Modifier) null, androidx.compose.animation.f.o((h0) null, 0.0f, 3, (Object) null), androidx.compose.animation.f.q((h0) null, 0.0f, 3, (Object) null), (String) null, s1.v.e(1763237887, true, new Function3(hVar, function2) { // from class: sy.e
                    public final /* synthetic */ Function1 a;

                    {
                        this.a = function2;
                    }

                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return g.f(null, this.a, (y.e) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, 1600518, 18);
                composerD.l();
                composerD.t();
            }
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2(z, nVar, mobileOrderRecommendArrivalWindowNewOfferModel, hVar, function1, function2, i) { // from class: sy.f
                public final /* synthetic */ boolean a;
                public final /* synthetic */ zu.n b;
                public final /* synthetic */ MobileOrderRecommendArrivalWindowNewOfferModel c;
                public final /* synthetic */ Function1 d;
                public final /* synthetic */ Function1 e;
                public final /* synthetic */ int f;

                {
                    this.d = function1;
                    this.e = function2;
                    this.f = i;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return g.g(this.a, this.b, this.c, null, this.d, this.e, this.f, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, Function1 function1, Function1 function2, y.e eVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(137484886, i, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowScreen.<anonymous>.<anonymous>.<anonymous> (MobileOrderArrivalWindowErrorScreen.kt:63)");
        }
        if (mobileOrderRecommendArrivalWindowNewOfferModel == null) {
            composer.v(-1586516235);
            composer.t();
        } else {
            composer.v(-1586516234);
            y.g(mobileOrderRecommendArrivalWindowNewOfferModel, function1, function2, composer, 0, 0);
            composer.t();
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(h hVar, Function1 function1, y.e eVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1763237887, i, -1, "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowScreen.<anonymous>.<anonymous>.<anonymous> (MobileOrderArrivalWindowErrorScreen.kt:77)");
        }
        c.c(hVar, function1, composer, 0, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(boolean z, zu.n nVar, MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, h hVar, Function1 function1, Function1 function2, int i, Composer composer, int i2) {
        d(z, nVar, mobileOrderRecommendArrivalWindowNewOfferModel, hVar, function1, function2, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
