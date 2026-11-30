package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccommodationProfile;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomRequestContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.RoomRequestDetailView;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.RoomRequestState;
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
@SourceDebugExtension({"SMAP\nCheckInRoomRequestScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInRoomRequestScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/ComposableSingletons$CheckInRoomRequestScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,278:1\n1282#2,6:279\n1282#2,6:285\n1282#2,6:291\n1282#2,6:297\n1282#2,6:303\n1282#2,6:309\n1282#2,6:315\n1282#2,6:321\n1282#2,6:327\n*S KotlinDebug\n*F\n+ 1 CheckInRoomRequestScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/ComposableSingletons$CheckInRoomRequestScreenKt\n*L\n266#1:279,6\n267#1:285,6\n268#1:291,6\n269#1:297,6\n270#1:303,6\n271#1:309,6\n272#1:315,6\n273#1:321,6\n274#1:327,6\n*E\n"})
public final class ComposableSingletons$CheckInRoomRequestScreenKt {

    @NotNull
    public static final ComposableSingletons$CheckInRoomRequestScreenKt INSTANCE = new ComposableSingletons$CheckInRoomRequestScreenKt();

    /* JADX INFO: renamed from: lambda$-2069187192, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f33lambda$2069187192 = v1.v.c(-2069187192, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.ka
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInRoomRequestScreenKt.lambda__2069187192$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2069187192$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2069187192, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ComposableSingletons$CheckInRoomRequestScreenKt.lambda$-2069187192.<anonymous> (CheckInRoomRequestScreen.kt:238)");
            }
            RoomRequestState roomRequestState = new RoomRequestState(false, false, false, new AccommodationProfile(0L, null, "King Bed", null, false, 27, null), new AccommodationProfile(0L, null, "Near Elevator", null, false, 27, null), false, new RoomRequestContent(new RoomRequestDetailView("Room Request", "We'll attempt to accommodate a request to have a room ready prior to the Resort's standard check-in time.", "Prioritize Room Readiness", "Prioritize having my room ready early over these room requests", "Requests", "Primary Room Request", "Secondary Room Request", "Save"), null, null), CollectionsKt.listOf(new String[]{AccommodationProfile.NONE, "King Bed", "Two Queen Beds"}), CollectionsKt.listOf(new String[]{AccommodationProfile.NONE, "Near Elevator", "High Floor"}), 4, null);
            Object objN = mVar.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.ba
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.ca
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN2);
            }
            Function0 function1 = (Function0) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.da
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInRoomRequestScreenKt.lambda__2069187192$lambda$0$2$0(((Boolean) obj).booleanValue());
                    }
                };
                mVar.G(objN3);
            }
            Function1 function2 = (Function1) objN3;
            Object objN4 = mVar.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.ea
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN4);
            }
            Function0 function3 = (Function0) objN4;
            Object objN5 = mVar.N();
            if (objN5 == aVar.a()) {
                objN5 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.fa
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInRoomRequestScreenKt.lambda__2069187192$lambda$0$4$0((String) obj);
                    }
                };
                mVar.G(objN5);
            }
            Function1 function4 = (Function1) objN5;
            Object objN6 = mVar.N();
            if (objN6 == aVar.a()) {
                objN6 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.ga
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInRoomRequestScreenKt.lambda__2069187192$lambda$0$5$0(((Boolean) obj).booleanValue());
                    }
                };
                mVar.G(objN6);
            }
            Function1 function5 = (Function1) objN6;
            Object objN7 = mVar.N();
            if (objN7 == aVar.a()) {
                objN7 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.ha
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN7);
            }
            Function0 function6 = (Function0) objN7;
            Object objN8 = mVar.N();
            if (objN8 == aVar.a()) {
                objN8 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.ia
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInRoomRequestScreenKt.lambda__2069187192$lambda$0$7$0((String) obj);
                    }
                };
                mVar.G(objN8);
            }
            Function1 function7 = (Function1) objN8;
            Object objN9 = mVar.N();
            if (objN9 == aVar.a()) {
                objN9 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.ja
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN9);
            }
            CheckInRoomRequestScreenKt.CheckInRoomRequestScreen(roomRequestState, false, false, false, function0, function1, function2, function3, function4, function5, function6, function7, (Function0) objN9, mVar, 920350128, 438);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2069187192$lambda$0$2$0(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2069187192$lambda$0$4$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2069187192$lambda$0$5$0(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2069187192$lambda$0$7$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-2069187192$resort_olci_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m339getLambda$2069187192$resort_olci_release() {
        return f33lambda$2069187192;
    }
}
