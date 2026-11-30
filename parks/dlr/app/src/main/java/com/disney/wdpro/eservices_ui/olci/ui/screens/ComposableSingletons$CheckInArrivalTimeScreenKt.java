package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeDetailCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeError;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeRange;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.ArrivalTimeData;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.ArrivalTimeScreenState;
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
@SourceDebugExtension({"SMAP\nCheckInArrivalTimeScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInArrivalTimeScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/ComposableSingletons$CheckInArrivalTimeScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,272:1\n1282#2,6:273\n1282#2,6:279\n1282#2,6:285\n*S KotlinDebug\n*F\n+ 1 CheckInArrivalTimeScreen.kt\ncom/disney/wdpro/eservices_ui/olci/ui/screens/ComposableSingletons$CheckInArrivalTimeScreenKt\n*L\n266#1:273,6\n267#1:279,6\n268#1:285,6\n*E\n"})
public final class ComposableSingletons$CheckInArrivalTimeScreenKt {

    @NotNull
    public static final ComposableSingletons$CheckInArrivalTimeScreenKt INSTANCE = new ComposableSingletons$CheckInArrivalTimeScreenKt();

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$312338504 = v1.v.c(312338504, false, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.w8
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CheckInArrivalTimeScreenKt.lambda_312338504$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_312338504$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(312338504, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.screens.ComposableSingletons$CheckInArrivalTimeScreenKt.lambda$312338504.<anonymous> (CheckInArrivalTimeScreen.kt:224)");
            }
            ArrivalTimeScreenState arrivalTimeScreenState = new ArrivalTimeScreenState(false, new ArrivalTimeData(CollectionsKt.listOf(new ArrivalTimeRange[]{new ArrivalTimeRange("SLOT_1", "Before 8:00 PM"), new ArrivalTimeRange("SLOT_2", "9:00 AM"), new ArrivalTimeRange("SLOT_3", "9:30 AM"), new ArrivalTimeRange("SLOT_4", "10:00 AM"), new ArrivalTimeRange("SLOT_5", "10:30 AM"), new ArrivalTimeRange("SLOT_6", "11:00 AM"), new ArrivalTimeRange("SLOT_7", "11:30 AM"), new ArrivalTimeRange("SLOT_8", "12:00 PM"), new ArrivalTimeRange("SLOT_9", "12:30 PM"), new ArrivalTimeRange("SLOT_10", "1:00 PM"), new ArrivalTimeRange("SLOT_11", "1:30 PM"), new ArrivalTimeRange("SLOT_12", "2:00 PM"), new ArrivalTimeRange("SLOT_13", "2:30 PM"), new ArrivalTimeRange("SLOT_14", "3:00 PM"), new ArrivalTimeRange("SLOT_15", "3:30 PM"), new ArrivalTimeRange("SLOT_16", "4:00 PM"), new ArrivalTimeRange("SLOT_17", "4:30 PM"), new ArrivalTimeRange("SLOT_18", "5:30 PM"), new ArrivalTimeRange("SLOT_19", "After 5:00 PM")}), new ArrivalTimeDetailCopies("Arrival Time", "Save", "Select your estimated arrival time at your Disney Resort hotel on November 2, 2026. You may return here before your arrival day to change the arrival time.", "We’ll attempt to accommodate a request to have a room ready prior to the Resort’s standard check-in time. However, our ability to satisfy this request is not guaranteed.", new ArrivalTimeError("Please select an arrival time."), null, null)), new ArrivalTimeRange("SLOT_8", "12:00 PM"), true, "Arrival Time selection is required");
            Object objN = mVar.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.x8
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.y8
                    public final Object invoke(Object obj) {
                        return ComposableSingletons$CheckInArrivalTimeScreenKt.lambda_312338504$lambda$0$1$0((ArrivalTimeRange) obj);
                    }
                };
                mVar.G(objN2);
            }
            Function1 function1 = (Function1) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.screens.z8
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN3);
            }
            CheckInArrivalTimeScreenKt.CheckInArrivalTimeScreen(arrivalTimeScreenState, function0, function1, (Function0) objN3, mVar, 3504);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_312338504$lambda$0$1$0(ArrivalTimeRange arrivalTimeRange) {
        Intrinsics.checkNotNullParameter(arrivalTimeRange, "it");
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$312338504$resort_olci_release() {
        return lambda$312338504;
    }
}
