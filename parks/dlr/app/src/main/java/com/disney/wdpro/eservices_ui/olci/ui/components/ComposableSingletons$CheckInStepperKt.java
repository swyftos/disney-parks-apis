package com.disney.wdpro.eservices_ui.olci.ui.components;

import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInStepper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInStepper.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/ComposableSingletons$CheckInStepperKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,108:1\n87#2:109\n84#2,9:110\n94#2:173\n80#3,6:119\n87#3,3:134\n90#3,2:143\n94#3:172\n391#4,9:125\n400#4:145\n401#4,2:170\n4360#5,6:137\n1282#6,6:146\n1282#6,6:152\n1282#6,6:158\n1282#6,6:164\n*S KotlinDebug\n*F\n+ 1 CheckInStepper.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/ComposableSingletons$CheckInStepperKt\n*L\n85#1:109\n85#1:110,9\n85#1:173\n85#1:119,6\n85#1:134,3\n85#1:143,2\n85#1:172\n85#1:125,9\n85#1:145\n85#1:170,2\n85#1:137,6\n92#1:146,6\n93#1:152,6\n100#1:158,6\n101#1:164,6\n*E\n"})
public final class ComposableSingletons$CheckInStepperKt {

    @NotNull
    public static final ComposableSingletons$CheckInStepperKt INSTANCE = new ComposableSingletons$CheckInStepperKt();

    /* JADX INFO: renamed from: lambda$-333874743, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f16lambda$333874743 = v1.v.c(-333874743, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.b7
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInStepperKt.lambda__333874743$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__333874743$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-333874743, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.ComposableSingletons$CheckInStepperKt.lambda$-333874743.<anonymous> (CheckInStepper.kt:84)");
            }
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.f(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarD);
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
            n1.m mVarA = n1.z4.a(mVar);
            n1.z4.b(mVarA, d0VarA, aVar.e());
            n1.z4.b(mVarA, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            Object objN = mVar.N();
            n1.m.a aVar2 = n1.m.a;
            if (objN == aVar2.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.c7
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar2.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.d7
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN2);
            }
            CheckInStepperKt.Stepper(0, function0, (Function0) objN2, 0, 2, mVar, 28086, 0);
            Object objN3 = mVar.N();
            if (objN3 == aVar2.a()) {
                objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.e7
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN3);
            }
            Function0 function1 = (Function0) objN3;
            Object objN4 = mVar.N();
            if (objN4 == aVar2.a()) {
                objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.f7
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN4);
            }
            CheckInStepperKt.Stepper(2, function1, (Function0) objN4, 0, 2, mVar, 28086, 0);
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
    /* JADX INFO: renamed from: getLambda$-333874743$resort_olci_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m318getLambda$333874743$resort_olci_release() {
        return f16lambda$333874743;
    }
}
