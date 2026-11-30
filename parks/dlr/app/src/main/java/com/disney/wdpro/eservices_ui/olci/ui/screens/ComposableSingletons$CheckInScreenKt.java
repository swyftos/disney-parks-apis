package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.AddressCard;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeCard;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CardButtonsCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CardStatusCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticCopiesCommons;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CreditCardContainer;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.MainScreen;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PetPolicyCardCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PinsCopiesCard;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ReservationInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortMessagingCard;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.RoomRequestCardCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.TermsAndConditionsCopies;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInMainScreenCardsCopies;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInMainScreenCopies;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInErrorSnackBarKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTopBarKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInInfo;
import i1.ie;
import i1.jb;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/ComposableSingletons$CheckInScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1067:1\n1282#2,6:1068\n1282#2,6:1111\n1282#2,6:1117\n1282#2,6:1123\n1282#2,6:1129\n1282#2,6:1135\n1282#2,6:1141\n1282#2,6:1147\n1282#2,6:1153\n1282#2,6:1159\n70#3:1074\n67#3,9:1075\n77#3:1168\n80#4,6:1084\n87#4,3:1099\n90#4,2:1108\n94#4:1167\n391#5,9:1090\n400#5:1110\n401#5,2:1165\n4360#6,6:1102\n113#7:1169\n*S KotlinDebug\n*F\n+ 1 CheckInScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/ComposableSingletons$CheckInScreenKt\n*L\n919#1:1068,6\n1053#1:1111,6\n1054#1:1117,6\n1055#1:1123,6\n1056#1:1129,6\n1057#1:1135,6\n1058#1:1141,6\n1059#1:1147,6\n1061#1:1153,6\n1060#1:1159,6\n926#1:1074\n926#1:1075,9\n926#1:1168\n926#1:1084,6\n926#1:1099,3\n926#1:1108,2\n926#1:1167\n926#1:1090,9\n926#1:1110\n926#1:1165,2\n926#1:1102,6\n923#1:1169\n*E\n"})
public final class ComposableSingletons$CheckInScreenKt {

    @NotNull
    public static final ComposableSingletons$CheckInScreenKt INSTANCE = new ComposableSingletons$CheckInScreenKt();

    /* JADX INFO: renamed from: lambda$-386527891, reason: not valid java name */
    @NotNull
    private static Function3<ie, n1.m, Integer, Unit> f35lambda$386527891 = v1.v.c(-386527891, false, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.la
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$CheckInScreenKt.lambda__386527891$lambda$0((ie) obj, (n1.m) obj2, ((Integer) obj3).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$141036200 = v1.v.c(141036200, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.qa
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInScreenKt.lambda_141036200$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function3<androidx.compose.foundation.layout.s2, n1.m, Integer, Unit> lambda$2075155581 = v1.v.c(2075155581, false, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.ra
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$CheckInScreenKt.lambda_2075155581$lambda$0((androidx.compose.foundation.layout.s2) obj, (n1.m) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-262733844, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f34lambda$262733844 = v1.v.c(-262733844, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.sa
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInScreenKt.lambda__262733844$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_141036200$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(141036200, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ComposableSingletons$CheckInScreenKt.lambda$141036200.<anonymous> (CheckInScreen.kt:916)");
            }
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.pa
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            CheckInTopBarKt.CheckInTopBar("CheckIn", (Function0) objN, mVar, 54);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2075155581$lambda$0(androidx.compose.foundation.layout.s2 s2Var, n1.m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(s2Var, "paddingValues");
        if ((i & 6) == 0) {
            i2 = i | (mVar.changed(s2Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2075155581, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ComposableSingletons$CheckInScreenKt.lambda$2075155581.<anonymous> (CheckInScreen.kt:925)");
            }
            androidx.compose.ui.e eVarF = androidx.compose.foundation.layout.i3.f(androidx.compose.foundation.layout.p2.l(androidx.compose.ui.e.a, s2Var), ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarF);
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
            n1.z4.b(mVarA, d0VarI, aVar.e());
            n1.z4.b(mVarA, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            CheckInInfo.CheckInReservationInfo checkInReservationInfo = new CheckInInfo.CheckInReservationInfo(null, null, "Disney's Grand Floridian Resort & Spa", "Dec 15 - 20, 2024", "2 Adults, 1 Child", 3, null);
            Boolean bool = Boolean.FALSE;
            CheckInInfo.CheckInAddressInfo checkInAddressInfo = new CheckInInfo.CheckInAddressInfo(bool, null, "FirstLine", "SecondLine", "ThirdLine", 2, null);
            Boolean bool2 = Boolean.TRUE;
            List listListOf = CollectionsKt.listOf(new CheckInInfo[]{checkInReservationInfo, checkInAddressInfo, new CheckInInfo.CheckInCreditCard(bool2, null, "****1234", "Visa", 2, null), new CheckInInfo.CheckInPinInfo(bool, 4, 2, null, 8, null), new CheckInInfo.CheckInMessaging(bool2, null, true, false, 2, null), new CheckInInfo.CheckInOptionals(bool, null, false, true, true, 0, CollectionsKt.emptyList(), 2, null)});
            CheckInMainScreenCardsCopies checkInMainScreenCardsCopies = new CheckInMainScreenCardsCopies(new AddressCard("Address", "Address is required", null), new CreditCardContainer("Payment Method", "Payment method is required", "No card on file", "Invalid credit card"), new PinsCopiesCard("MagicBand+ PINs", "Set up PINs for your MagicBand+", "%s more PINs needed", "All PINs are set", "Set PINs", "PINs are required"), new ResortMessagingCard("Resort Messaging", "Choose how you'd like to receive messages", null, "Email and text messages enabled", "Choose Options", "Messaging preference is required"), new RoomRequestCardCopies("Room Requests", "No room requests selected", null), new PetPolicyCardCopies("Pet Policy", "No pets registered", "1 dog registered", "2 dogs registered"), new ArrivalTimeCard("Title", "No selected", "", ""));
            CheckInMainScreenCopies checkInMainScreenCopies = new CheckInMainScreenCopies(new CheckInStaticCopiesCommons(new CardStatusCopies("Complete", "Incomplete", "Optional"), new CardButtonsCopies("Edit", "Add", "Update"), null), new MainScreen("Let's get you checked in", "Check In", "Checking in...", null, null), null, null, null, new ReservationInfo("Reservation Info", "Adults", "Children", "Adult", "Child"), new TermsAndConditionsCopies("Terms and Conditions", "By completing check-in, you agree to the terms and conditions.", "View Terms"));
            Object objN = mVar.N();
            n1.m.a aVar2 = n1.m.a;
            if (objN == aVar2.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.ta
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar2.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.ua
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN2);
            }
            Function0 function1 = (Function0) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar2.a()) {
                objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.va
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN3);
            }
            Function0 function2 = (Function0) objN3;
            Object objN4 = mVar.N();
            if (objN4 == aVar2.a()) {
                objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.wa
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN4);
            }
            Function0 function3 = (Function0) objN4;
            Object objN5 = mVar.N();
            if (objN5 == aVar2.a()) {
                objN5 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.xa
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN5);
            }
            Function0 function4 = (Function0) objN5;
            Object objN6 = mVar.N();
            if (objN6 == aVar2.a()) {
                objN6 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.ya
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN6);
            }
            Function0 function5 = (Function0) objN6;
            Object objN7 = mVar.N();
            if (objN7 == aVar2.a()) {
                objN7 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.ma
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN7);
            }
            Function0 function6 = (Function0) objN7;
            Object objN8 = mVar.N();
            if (objN8 == aVar2.a()) {
                objN8 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.na
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN8);
            }
            Function0 function7 = (Function0) objN8;
            Object objN9 = mVar.N();
            if (objN9 == aVar2.a()) {
                objN9 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.oa
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN9);
            }
            CheckInScreenKt.CheckInList(null, listListOf, checkInMainScreenCardsCopies, checkInMainScreenCopies, null, "Email messages enabled", function0, function1, function2, function3, function4, function5, function6, function7, (Function0) objN9, mVar, 920346624, 28086, 1);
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
    public static final Unit lambda__262733844$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-262733844, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ComposableSingletons$CheckInScreenKt.lambda$-262733844.<anonymous> (CheckInScreen.kt:914)");
            }
            jb.f((androidx.compose.ui.e) null, lambda$141036200, (Function2) null, (Function2) null, (Function2) null, 0, e3.a.a(R.color.vista_tertiary_gradient_bottom, mVar, 0), 0L, androidx.compose.foundation.layout.x3.d(x3.h.h(0), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 14, (Object) null), lambda$2075155581, mVar, 805306416, 189);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__386527891$lambda$0(ie ieVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(ieVar, "snackbarData");
        if ((i & 6) == 0) {
            i |= mVar.changed(ieVar) ? 4 : 2;
        }
        if (mVar.e((i & 19) != 18, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-386527891, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ComposableSingletons$CheckInScreenKt.lambda$-386527891.<anonymous> (CheckInScreen.kt:199)");
            }
            CheckInErrorSnackBarKt.CheckInErrorSnackBar(ieVar, mVar, i & 14);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-262733844$resort_olci_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m340getLambda$262733844$resort_olci_release() {
        return f34lambda$262733844;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-386527891$resort_olci_release, reason: not valid java name */
    public final Function3<ie, n1.m, Integer, Unit> m341getLambda$386527891$resort_olci_release() {
        return f35lambda$386527891;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$141036200$resort_olci_release() {
        return lambda$141036200;
    }

    @NotNull
    public final Function3<androidx.compose.foundation.layout.s2, n1.m, Integer, Unit> getLambda$2075155581$resort_olci_release() {
        return lambda$2075155581;
    }
}
