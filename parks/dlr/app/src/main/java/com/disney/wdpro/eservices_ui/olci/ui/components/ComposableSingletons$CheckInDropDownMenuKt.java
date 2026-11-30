package com.disney.wdpro.eservices_ui.olci.ui.components;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInDropDownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInDropDownMenu.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/ComposableSingletons$CheckInDropDownMenuKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,120:1\n87#2:121\n83#2,10:122\n94#2:180\n80#3,6:132\n87#3,3:147\n90#3,2:156\n94#3:179\n391#4,9:138\n400#4:158\n401#4,2:177\n4360#5,6:150\n1282#6,6:159\n1282#6,6:165\n1282#6,6:171\n*S KotlinDebug\n*F\n+ 1 CheckInDropDownMenu.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/ComposableSingletons$CheckInDropDownMenuKt\n*L\n101#1:121\n101#1:122,10\n101#1:180\n101#1:132,6\n101#1:147,3\n101#1:156,2\n101#1:179\n101#1:138,9\n101#1:158\n101#1:177,2\n101#1:150,6\n115#1:159,6\n113#1:165,6\n114#1:171,6\n*E\n"})
public final class ComposableSingletons$CheckInDropDownMenuKt {

    @NotNull
    public static final ComposableSingletons$CheckInDropDownMenuKt INSTANCE = new ComposableSingletons$CheckInDropDownMenuKt();

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$1779024828 = v1.v.c(1779024828, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k6
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInDropDownMenuKt.lambda_1779024828$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1779024828$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1779024828, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.ComposableSingletons$CheckInDropDownMenuKt.lambda$1779024828.<anonymous> (CheckInDropDownMenu.kt:100)");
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
            List listListOf = CollectionsKt.listOf(new String[]{"Ground Floor", "Higher Floor", "King Bed", "Near Lobby", "Near Elevator"});
            Object objN = mVar.N();
            n1.m.a aVar3 = n1.m.a;
            if (objN == aVar3.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.l6
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInDropDownMenuKt.lambda_1779024828$lambda$0$0$0$0(((Boolean) obj).booleanValue());
                    }
                };
                mVar.G(objN);
            }
            Function1 function1 = (Function1) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar3.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.m6
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN2);
            }
            Function0 function0 = (Function0) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar3.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.n6
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInDropDownMenuKt.lambda_1779024828$lambda$0$0$2$0((String) obj);
                    }
                };
                mVar.G(objN3);
            }
            CheckInDropDownMenuKt.DropdownMenu(null, "", "Room Requests", listListOf, false, function1, function0, (Function1) objN3, mVar, 14380464, 1);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1779024828$lambda$0$0$0$0(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1779024828$lambda$0$0$2$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$1779024828$resort_olci_release() {
        return lambda$1779024828;
    }
}
