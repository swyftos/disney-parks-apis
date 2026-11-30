package com.disney.wdpro.eservices_ui.olci.ui.components;

import com.disney.wdpro.eservices_ui.olci.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInErrorBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInErrorBanner.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/ComposableSingletons$CheckInErrorBannerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,121:1\n113#2:122\n113#2:173\n1282#3,6:123\n1282#3,6:167\n87#4:129\n83#4,10:130\n94#4:177\n80#5,6:140\n87#5,3:155\n90#5,2:164\n94#5:176\n391#6,9:146\n400#6:166\n401#6,2:174\n4360#7,6:158\n*S KotlinDebug\n*F\n+ 1 CheckInErrorBanner.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/ComposableSingletons$CheckInErrorBannerKt\n*L\n64#1:122\n113#1:173\n64#1:123,6\n111#1:167,6\n106#1:129\n106#1:130,10\n106#1:177\n106#1:140,6\n106#1:155,3\n106#1:164,2\n106#1:176\n106#1:146,9\n106#1:166\n106#1:174,2\n106#1:158,6\n*E\n"})
public final class ComposableSingletons$CheckInErrorBannerKt {

    @NotNull
    public static final ComposableSingletons$CheckInErrorBannerKt INSTANCE = new ComposableSingletons$CheckInErrorBannerKt();

    /* JADX INFO: renamed from: lambda$-1350497439, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f11lambda$1350497439 = v1.v.c(-1350497439, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.r6
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInErrorBannerKt.lambda__1350497439$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1765657228, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f12lambda$1765657228 = v1.v.c(-1765657228, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.s6
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInErrorBannerKt.lambda__1765657228$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1350497439$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1350497439, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.ComposableSingletons$CheckInErrorBannerKt.lambda$-1350497439.<anonymous> (CheckInErrorBanner.kt:59)");
            }
            m2.d dVarB = e3.i.b(m2.d.k, R.drawable.icon_error_v2, mVar, 6);
            long jA = e3.a.a(com.disney.wdpro.eservices_ui.commons.R.color.vista_on_error_text, mVar, 0);
            androidx.compose.ui.e eVarN = androidx.compose.foundation.layout.p2.n(androidx.compose.ui.e.a, x3.h.h(4));
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.t6
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInErrorBannerKt.lambda__1350497439$lambda$0$0$0((g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            i1.p7.e(dVarB, (String) null, g3.u.f(eVarN, false, (Function1) objN, 1, (Object) null), jA, mVar, 48, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1350497439$lambda$0$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.v(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1765657228$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1765657228, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.ComposableSingletons$CheckInErrorBannerKt.lambda$-1765657228.<anonymous> (CheckInErrorBanner.kt:105)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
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
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.u6
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            CheckInErrorBannerKt.CheckInErrorBanner("Trouble Processing Request", null, "We did not receive your Online Check-in \ninformation due to a technical issue.", (Function0) objN, null, mVar, 3078, 18);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(16)), mVar, 6);
            CheckInErrorBannerKt.CheckInErrorBanner("Required Check-in Areas Incomplete", null, null, null, null, mVar, 6, 30);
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
    /* JADX INFO: renamed from: getLambda$-1350497439$resort_olci_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m313getLambda$1350497439$resort_olci_release() {
        return f11lambda$1350497439;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-1765657228$resort_olci_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m314getLambda$1765657228$resort_olci_release() {
        return f12lambda$1765657228;
    }
}
