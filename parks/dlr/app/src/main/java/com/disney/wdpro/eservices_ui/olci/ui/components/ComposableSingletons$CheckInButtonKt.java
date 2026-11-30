package com.disney.wdpro.eservices_ui.olci.ui.components;

import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import i1.gf;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInButton.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/ComposableSingletons$CheckInButtonKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,112:1\n87#2,6:113\n94#2:174\n80#3,6:119\n87#3,3:134\n90#3,2:143\n94#3:173\n391#4,9:125\n400#4:145\n401#4,2:171\n4360#5,6:137\n113#6:146\n113#6:147\n113#6:154\n113#6:155\n113#6:162\n113#6:169\n113#6:170\n1282#7,6:148\n1282#7,6:156\n1282#7,6:163\n*S KotlinDebug\n*F\n+ 1 CheckInButton.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/ComposableSingletons$CheckInButtonKt\n*L\n80#1:113,6\n80#1:174\n80#1:119,6\n80#1:134,3\n80#1:143,2\n80#1:173\n80#1:125,9\n80#1:145\n80#1:171,2\n80#1:137,6\n90#1:146\n91#1:147\n93#1:154\n97#1:155\n99#1:162\n105#1:169\n106#1:170\n87#1:148,6\n96#1:156,6\n101#1:163,6\n*E\n"})
public final class ComposableSingletons$CheckInButtonKt {

    @NotNull
    public static final ComposableSingletons$CheckInButtonKt INSTANCE = new ComposableSingletons$CheckInButtonKt();

    /* JADX INFO: renamed from: lambda$-321450694, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f4lambda$321450694 = v1.v.c(-321450694, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.o5
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInButtonKt.lambda__321450694$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$1087559327 = v1.v.c(1087559327, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.p5
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInButtonKt.lambda_1087559327$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1087559327$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1087559327, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.ComposableSingletons$CheckInButtonKt.lambda$1087559327.<anonymous> (CheckInButton.kt:78)");
            }
            gf.c((androidx.compose.ui.e) null, (androidx.compose.ui.graphics.x1) null, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.foundation.t) null, f4lambda$321450694, mVar, 12582912, 127);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__321450694$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-321450694, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.ComposableSingletons$CheckInButtonKt.lambda$-321450694.<anonymous> (CheckInButton.kt:79)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarF = androidx.compose.foundation.layout.i3.f(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.e(), b2.e.a.g(), mVar, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarF);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = n1.z4.a(mVar);
            n1.z4.b(mVarA, d0VarA, aVar2.e());
            n1.z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            float f = 56;
            float f2 = 16;
            androidx.compose.ui.e eVarP = androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(f)), x3.h.h(f2), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null);
            Object objN = mVar.N();
            n1.m.a aVar3 = n1.m.a;
            if (objN == aVar3.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.l5
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            CheckInButtonKt.CheckInButton((Function0) objN, "Complete Check-In", eVarP, null, mVar, 438, 8);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(f2)), mVar, 6);
            androidx.compose.ui.e eVarI = androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(34));
            Object objN2 = mVar.N();
            if (objN2 == aVar3.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.m5
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN2);
            }
            CheckInButtonKt.CheckInOutlinedButton((Function0) objN2, "Edit", eVarI, null, mVar, 438, 8);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(f2)), mVar, 6);
            Object objN3 = mVar.N();
            if (objN3 == aVar3.a()) {
                objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.n5
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN3);
            }
            CheckInButtonKt.CheckInTextButton((Function0) objN3, "Go to disneyworld.com", androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(f)), x3.h.h(f2), ResortKeyFragment.ALPHA_INVISIBLE, 2, (Object) null), mVar, 438, 0);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-321450694$resort_olci_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m306getLambda$321450694$resort_olci_release() {
        return f4lambda$321450694;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$1087559327$resort_olci_release() {
        return lambda$1087559327;
    }
}
