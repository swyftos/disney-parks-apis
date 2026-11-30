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
@SourceDebugExtension({"SMAP\nCheckInStatusHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInStatusHeader.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/ComposableSingletons$CheckInStatusHeaderKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,117:1\n87#2:118\n84#2,9:119\n94#2:160\n80#3,6:128\n87#3,3:143\n90#3,2:152\n94#3:159\n391#4,9:134\n400#4:154\n401#4,2:157\n4360#5,6:146\n113#6:155\n113#6:156\n*S KotlinDebug\n*F\n+ 1 CheckInStatusHeader.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/ComposableSingletons$CheckInStatusHeaderKt\n*L\n105#1:118\n105#1:119,9\n105#1:160\n105#1:128,6\n105#1:143,3\n105#1:152,2\n105#1:159\n105#1:134,9\n105#1:154\n105#1:157,2\n105#1:146,6\n109#1:155\n111#1:156\n*E\n"})
public final class ComposableSingletons$CheckInStatusHeaderKt {

    @NotNull
    public static final ComposableSingletons$CheckInStatusHeaderKt INSTANCE = new ComposableSingletons$CheckInStatusHeaderKt();

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$230476373 = v1.v.c(230476373, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a7
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInStatusHeaderKt.lambda_230476373$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_230476373$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(230476373, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.ComposableSingletons$CheckInStatusHeaderKt.lambda$230476373.<anonymous> (CheckInStatusHeader.kt:104)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarF = androidx.compose.foundation.layout.i3.f(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar, 0);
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
            CheckInStatusHeaderKt.CompleteStatusHeader("Complete", mVar, 6);
            float f = 16;
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(f)), mVar, 6);
            CheckInStatusHeaderKt.IncompleteStatusHeader("Incomplete", mVar, 6);
            androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.i(aVar, x3.h.h(f)), mVar, 6);
            CheckInStatusHeaderKt.OptionalStatusHeader("Optional", mVar, 6);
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
    public final Function2<n1.m, Integer, Unit> getLambda$230476373$resort_olci_release() {
        return lambda$230476373;
    }
}
