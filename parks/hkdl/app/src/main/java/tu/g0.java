package tu;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import d3.j;
import e0.m;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mv.n;
import u2.d0;
import zu.d;
import zu.e;
import zu.j0;
import zu.k0;
import zu.y;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a]\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b\"\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lhz/h0;", "model", "Lkotlin/Function1;", "Lzu/k0;", "", "onLocationImageClicked", "onLocationCardClicked", "onArrivalWindowClicked", "d", "(Landroidx/compose/ui/Modifier;Lhz/h0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Lzu/e;", "affiliationTagPreview", "Lzu/e;", "getAffiliationTagPreview", "()Lzu/e;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderLocationCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderLocationCard.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLocationCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,251:1\n1282#2,6:252\n1282#2,6:337\n1282#2,6:347\n1282#2,6:353\n1282#2,6:359\n1282#2,6:365\n1282#2,6:371\n1282#2,6:377\n1282#2,6:383\n1282#2,6:389\n1282#2,6:395\n1282#2,6:401\n1282#2,6:407\n1282#2,6:413\n1282#2,6:419\n1282#2,6:425\n87#3:258\n84#3,9:259\n94#3:346\n80#4,6:268\n87#4,3:283\n90#4,2:292\n80#4,6:306\n87#4,3:321\n90#4,2:330\n94#4:335\n94#4:345\n391#5,9:274\n400#5:294\n391#5,9:312\n400#5,3:332\n401#5,2:343\n4360#6,6:286\n4360#6,6:324\n113#7:295\n70#8:296\n67#8,9:297\n77#8:336\n*S KotlinDebug\n*F\n+ 1 MobileOrderLocationCard.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLocationCardKt\n*L\n46#1:252,6\n62#1:337,6\n107#1:347,6\n110#1:353,6\n111#1:359,6\n112#1:365,6\n151#1:371,6\n154#1:377,6\n155#1:383,6\n156#1:389,6\n197#1:395,6\n198#1:401,6\n199#1:407,6\n232#1:413,6\n233#1:419,6\n234#1:425,6\n43#1:258\n43#1:259,9\n43#1:346\n43#1:268,6\n43#1:283,3\n43#1:292,2\n50#1:306,6\n50#1:321,3\n50#1:330,2\n50#1:335\n43#1:345\n43#1:274,9\n43#1:294\n50#1:312,9\n50#1:332,3\n43#1:343,2\n43#1:286,6\n50#1:324,6\n53#1:295\n50#1:296\n50#1:297,9\n50#1:336\n*E\n"})
public final class g0 {
    private static final e affiliationTagPreview = new e("CAST MEMBER", "#FFFFFF", new d.a(n.c("E38B", ""), "#FFFFFF"), "#063F69", new d.a(n.c("E0FF", ""), "#063F69"));

    public static final void d(Modifier modifier, final MobileOrderLocationCardModel mobileOrderLocationCardModel, final Function1<? super k0, Unit> function1, final Function1<? super k0, Unit> function2, final Function1<? super MobileOrderLocationCardModel, Unit> function3, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(mobileOrderLocationCardModel, "model");
        Intrinsics.checkNotNullParameter(function1, "onLocationImageClicked");
        Intrinsics.checkNotNullParameter(function2, "onLocationCardClicked");
        Intrinsics.checkNotNullParameter(function3, "onArrivalWindowClicked");
        Composer composerD = composer.D(1707500965);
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
            i3 |= (i & 64) == 0 ? composerD.changed(mobileOrderLocationCardModel) : composerD.R(mobileOrderLocationCardModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerD.R(function3) ? 16384 : 8192;
        }
        int i5 = i3;
        if (composerD.g((i5 & 9363) != 9362, i5 & 1)) {
            modifier3 = i4 != 0 ? Modifier.a : modifier2;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1707500965, i5, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderLocationCard (MobileOrderLocationCard.kt:41)");
            }
            Modifier modifierD = h.d(modifier3, i0.b.j(), (x1) null, 2, (Object) null);
            int i6 = i5 & 112;
            boolean z = ((i5 & 7168) == 2048) | (i6 == 32 || ((i5 & 64) != 0 && composerD.R(mobileOrderLocationCardModel)));
            Object objO = composerD.O();
            if (z || objO == Composer.a.a()) {
                objO = new Function0() { // from class: hz.d0
                    public final Object invoke() {
                        return g0.e(function2, mobileOrderLocationCardModel);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierJ = z.j(modifierD, false, (String) null, (j) null, (m) null, (Function0) objO, 15, (Object) null);
            i.m mVarK = i.a.k();
            y1.e.a aVar = y1.e.a;
            d0 d0VarA = b0.a(mVarK, aVar.k(), composerD, 0);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierJ);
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
            float f = 16;
            Modifier modifierR = o2.r(g3.h(Modifier.a, 0.0f, 1, (Object) null), u3.h.h(f), u3.h.h(f), u3.h.h(f), 0.0f, 8, (Object) null);
            d0 d0VarI = p.i(aVar.o(), false);
            int iHashCode2 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = c.e(composerD, modifierR);
            Function0 function0A2 = aVar2.a();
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
            q3.b(composerA2, d0VarI, aVar2.e());
            q3.b(composerA2, c0VarI2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar2.f());
            v vVar = v.a;
            j0.j((Modifier) null, mobileOrderLocationCardModel.getLocationDetailCardModel(), function1, composerD, (k0.$stable << 3) | (i5 & 896), 1);
            composerD.l();
            zu.z arrivalWindowsModel = mobileOrderLocationCardModel.getArrivalWindowsModel();
            boolean z2 = ((57344 & i5) == 16384) | (i6 == 32 || ((i5 & 64) != 0 && composerD.R(mobileOrderLocationCardModel)));
            Object objO2 = composerD.O();
            if (z2 || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: hz.e0
                    public final Object invoke(Object obj) {
                        return g0.f(function3, mobileOrderLocationCardModel, (zu.z) obj);
                    }
                };
                composerD.I(objO2);
            }
            y.j((Modifier) null, arrivalWindowsModel, (Function1) objO2, composerD, zu.z.$stable << 3, 1);
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier4 = modifier3;
            d3VarF.a(new Function2() { // from class: hz.f0
                public final Object invoke(Object obj, Object obj2) {
                    return g0.g(modifier4, mobileOrderLocationCardModel, function1, function2, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Function1 function1, MobileOrderLocationCardModel mobileOrderLocationCardModel) {
        function1.invoke(mobileOrderLocationCardModel.getLocationDetailCardModel());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function1 function1, MobileOrderLocationCardModel mobileOrderLocationCardModel, zu.z zVar) {
        Intrinsics.checkNotNullParameter(zVar, "it");
        function1.invoke(mobileOrderLocationCardModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Modifier modifier, MobileOrderLocationCardModel mobileOrderLocationCardModel, Function1 function1, Function1 function2, Function1 function3, int i, int i2, Composer composer, int i3) {
        d(modifier, mobileOrderLocationCardModel, function1, function2, function3, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
