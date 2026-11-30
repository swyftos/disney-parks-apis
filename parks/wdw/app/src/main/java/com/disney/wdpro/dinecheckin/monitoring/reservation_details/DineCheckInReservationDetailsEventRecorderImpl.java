package com.disney.wdpro.dinecheckin.monitoring.reservation_details;

import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.reservation_details.DineCheckInReservationDetailsEventRecorderImpl;
import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xq.b;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorderImpl;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder;", "recorder", "Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorder;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorder;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "swid", "", "getSwid", "()Ljava/lang/String;", "swid$delegate", "Lkotlin/Lazy;", "getCheckInStatus", "", "params", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetCheckInStatus;", "getReservationDetails", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$GetReservationDetails;", "startCheckIn", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$StartCheckIn;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineCheckInReservationDetailsEventRecorderImpl implements DineCheckInReservationDetailsEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final DineCheckInEventRecorder recorder;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public DineCheckInReservationDetailsEventRecorderImpl(@NotNull DineCheckInEventRecorder dineCheckInEventRecorder, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(dineCheckInEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.recorder = dineCheckInEventRecorder;
        this.authenticationManager = authenticationManager;
        this.swid = LazyKt.lazy(new Function0() { // from class: vn.a
            public final Object invoke() {
                return DineCheckInReservationDetailsEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(DineCheckInReservationDetailsEventRecorderImpl dineCheckInReservationDetailsEventRecorderImpl) {
        return a.a(dineCheckInReservationDetailsEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.dinecheckin.monitoring.reservation_details.DineCheckInReservationDetailsEventRecorder
    public void getCheckInStatus(@NotNull DineCheckInReservationDetailsEventRecorder.GetCheckInStatus params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof DineCheckInReservationDetailsEventRecorder.GetCheckInStatus.Begin) {
            String swid = getSwid();
            String section = ar.a.ReservationDetails.getSection();
            String eventName = params.getEventName();
            DineCheckInReservationDetailsEventRecorder.GetCheckInStatus.Begin begin = (DineCheckInReservationDetailsEventRecorder.GetCheckInStatus.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = yq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            if (facilityId == null) {
                facilityId = "";
            }
            map.put(key, facilityId);
            String key2 = yq.a.ConfirmationNumber.getKey();
            String confirmationNumber = begin.getConfirmationNumber();
            map.put(key2, confirmationNumber != null ? confirmationNumber : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof DineCheckInReservationDetailsEventRecorder.GetCheckInStatus.Success) {
            String swid2 = getSwid();
            String section2 = ar.a.ReservationDetails.getSection();
            String eventName2 = params.getEventName();
            DineCheckInReservationDetailsEventRecorder.GetCheckInStatus.Success success = (DineCheckInReservationDetailsEventRecorder.GetCheckInStatus.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = yq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            if (facilityId2 == null) {
                facilityId2 = "";
            }
            map2.put(key3, facilityId2);
            String key4 = yq.a.ConfirmationNumber.getKey();
            String confirmationNumber2 = success.getConfirmationNumber();
            if (confirmationNumber2 == null) {
                confirmationNumber2 = "";
            }
            map2.put(key4, confirmationNumber2);
            String key5 = yq.a.Status.getKey();
            String status = success.getStatus();
            map2.put(key5, status != null ? status : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof DineCheckInReservationDetailsEventRecorder.GetCheckInStatus.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = ar.a.ReservationDetails.getSection();
            String eventName3 = params.getEventName();
            DineCheckInReservationDetailsEventRecorder.GetCheckInStatus.Failure failure = (DineCheckInReservationDetailsEventRecorder.GetCheckInStatus.Failure) params;
            b bVar3 = new b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key6 = yq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            if (facilityId3 == null) {
                facilityId3 = "";
            }
            map3.put(key6, facilityId3);
            String key7 = yq.a.ConfirmationNumber.getKey();
            String confirmationNumber3 = failure.getConfirmationNumber();
            map3.put(key7, confirmationNumber3 != null ? confirmationNumber3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.dinecheckin.monitoring.reservation_details.DineCheckInReservationDetailsEventRecorder
    public void getReservationDetails(@NotNull DineCheckInReservationDetailsEventRecorder.GetReservationDetails params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof DineCheckInReservationDetailsEventRecorder.GetReservationDetails.Begin) {
            String swid = getSwid();
            String section = ar.a.ReservationDetails.getSection();
            String eventName = params.getEventName();
            DineCheckInReservationDetailsEventRecorder.GetReservationDetails.Begin begin = (DineCheckInReservationDetailsEventRecorder.GetReservationDetails.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = yq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            if (facilityId == null) {
                facilityId = "";
            }
            map.put(key, facilityId);
            String key2 = yq.a.ConfirmationNumber.getKey();
            String confirmationNumber = begin.getConfirmationNumber();
            map.put(key2, confirmationNumber != null ? confirmationNumber : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof DineCheckInReservationDetailsEventRecorder.GetReservationDetails.Success) {
            String swid2 = getSwid();
            String section2 = ar.a.ReservationDetails.getSection();
            String eventName2 = params.getEventName();
            DineCheckInReservationDetailsEventRecorder.GetReservationDetails.Success success = (DineCheckInReservationDetailsEventRecorder.GetReservationDetails.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = yq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            if (facilityId2 == null) {
                facilityId2 = "";
            }
            map2.put(key3, facilityId2);
            String key4 = yq.a.ConfirmationNumber.getKey();
            String confirmationNumber2 = success.getConfirmationNumber();
            if (confirmationNumber2 == null) {
                confirmationNumber2 = "";
            }
            map2.put(key4, confirmationNumber2);
            String key5 = yq.a.Status.getKey();
            String status = success.getStatus();
            map2.put(key5, status != null ? status : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof DineCheckInReservationDetailsEventRecorder.GetReservationDetails.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = ar.a.ReservationDetails.getSection();
            String eventName3 = params.getEventName();
            DineCheckInReservationDetailsEventRecorder.GetReservationDetails.Failure failure = (DineCheckInReservationDetailsEventRecorder.GetReservationDetails.Failure) params;
            b bVar3 = new b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key6 = yq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            if (facilityId3 == null) {
                facilityId3 = "";
            }
            map3.put(key6, facilityId3);
            String key7 = yq.a.ConfirmationNumber.getKey();
            String confirmationNumber3 = failure.getConfirmationNumber();
            map3.put(key7, confirmationNumber3 != null ? confirmationNumber3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.dinecheckin.monitoring.reservation_details.DineCheckInReservationDetailsEventRecorder
    public void startCheckIn(@NotNull DineCheckInReservationDetailsEventRecorder.StartCheckIn params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof DineCheckInReservationDetailsEventRecorder.StartCheckIn.Begin) {
            String swid = getSwid();
            String section = ar.a.ReservationDetails.getSection();
            String eventName = params.getEventName();
            DineCheckInReservationDetailsEventRecorder.StartCheckIn.Begin begin = (DineCheckInReservationDetailsEventRecorder.StartCheckIn.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = yq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            if (facilityId == null) {
                facilityId = "";
            }
            map.put(key, facilityId);
            String key2 = yq.a.ConfirmationNumber.getKey();
            String confirmationNumber = begin.getConfirmationNumber();
            map.put(key2, confirmationNumber != null ? confirmationNumber : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof DineCheckInReservationDetailsEventRecorder.StartCheckIn.Success) {
            String swid2 = getSwid();
            String section2 = ar.a.ReservationDetails.getSection();
            String eventName2 = params.getEventName();
            DineCheckInReservationDetailsEventRecorder.StartCheckIn.Success success = (DineCheckInReservationDetailsEventRecorder.StartCheckIn.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = yq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            if (facilityId2 == null) {
                facilityId2 = "";
            }
            map2.put(key3, facilityId2);
            String key4 = yq.a.ConfirmationNumber.getKey();
            String confirmationNumber2 = success.getConfirmationNumber();
            map2.put(key4, confirmationNumber2 != null ? confirmationNumber2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof DineCheckInReservationDetailsEventRecorder.StartCheckIn.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = ar.a.ReservationDetails.getSection();
            String eventName3 = params.getEventName();
            DineCheckInReservationDetailsEventRecorder.StartCheckIn.Failure failure = (DineCheckInReservationDetailsEventRecorder.StartCheckIn.Failure) params;
            b bVar3 = new b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key5 = yq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            if (facilityId3 == null) {
                facilityId3 = "";
            }
            map3.put(key5, facilityId3);
            String key6 = yq.a.ConfirmationNumber.getKey();
            String confirmationNumber3 = failure.getConfirmationNumber();
            map3.put(key6, confirmationNumber3 != null ? confirmationNumber3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
