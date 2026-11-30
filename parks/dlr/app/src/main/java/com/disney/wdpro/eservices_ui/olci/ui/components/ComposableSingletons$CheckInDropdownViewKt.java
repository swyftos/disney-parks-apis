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
@SourceDebugExtension({"SMAP\nCheckInDropdownView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInDropdownView.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/ComposableSingletons$CheckInDropdownViewKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,119:1\n87#2:120\n83#2,10:121\n94#2:173\n80#3,6:131\n87#3,3:146\n90#3,2:155\n94#3:172\n391#4,9:137\n400#4:157\n401#4,2:170\n4360#5,6:149\n1282#6,6:158\n1282#6,6:164\n*S KotlinDebug\n*F\n+ 1 CheckInDropdownView.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/ComposableSingletons$CheckInDropdownViewKt\n*L\n90#1:120\n90#1:121,10\n90#1:173\n90#1:131,6\n90#1:146,3\n90#1:155,2\n90#1:172\n90#1:137,9\n90#1:157\n90#1:170,2\n90#1:149,6\n101#1:158,6\n114#1:164,6\n*E\n"})
public final class ComposableSingletons$CheckInDropdownViewKt {

    @NotNull
    public static final ComposableSingletons$CheckInDropdownViewKt INSTANCE = new ComposableSingletons$CheckInDropdownViewKt();

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$1988194885 = v1.v.c(1988194885, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.q6
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInDropdownViewKt.lambda_1988194885$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1988194885$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1988194885, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.ComposableSingletons$CheckInDropdownViewKt.lambda$1988194885.<anonymous> (CheckInDropdownView.kt:89)");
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
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.o6
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInDropdownViewKt.lambda_1988194885$lambda$0$0$0$0((String) obj);
                    }
                };
                mVar.G(objN);
            }
            CheckInDropdownViewKt.DropdownPicker(null, "", (Function1) objN, "Room Requests", listListOf, null, mVar, 28080, 33);
            List listListOf2 = CollectionsKt.listOf(new String[]{"Ground Floor", "Higher Floor", "King Bed", "Near Lobby", "Near Elevator"});
            Object objN2 = mVar.N();
            if (objN2 == aVar3.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.p6
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInDropdownViewKt.lambda_1988194885$lambda$0$0$1$0((String) obj);
                    }
                };
                mVar.G(objN2);
            }
            CheckInDropdownViewKt.DropdownPicker(null, "", (Function1) objN2, "Room Requests With Error", listListOf2, "Error example", mVar, 224688, 1);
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
    public static final Unit lambda_1988194885$lambda$0$0$0$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1988194885$lambda$0$0$1$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$1988194885$resort_olci_release() {
        return lambda$1988194885;
    }
}
