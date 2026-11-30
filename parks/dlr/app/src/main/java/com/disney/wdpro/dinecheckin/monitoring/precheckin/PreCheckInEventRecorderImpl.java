package com.disney.wdpro.dinecheckin.monitoring.precheckin;

import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.precheckin.PreCheckInEventRecorderImpl;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.f;
import hq.b;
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

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/precheckin/PreCheckInEventRecorderImpl;", "Lcom/disney/wdpro/dinecheckin/monitoring/precheckin/PreCheckInEventRecorder;", "Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorder;", "recorder", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorder;Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lcom/disney/wdpro/dinecheckin/monitoring/precheckin/PreCheckInEventRecorder$GetCheckInStatus;", "params", "", "getCheckInStatus", "(Lcom/disney/wdpro/dinecheckin/monitoring/precheckin/PreCheckInEventRecorder$GetCheckInStatus;)V", "Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorder;", "Lcom/disney/wdpro/httpclient/authentication/f;", "", "swid$delegate", "Lkotlin/Lazy;", "getSwid", "()Ljava/lang/String;", CheckInServiceConstantsKt.PROPERTY_SWID, "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PreCheckInEventRecorderImpl implements PreCheckInEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final DineCheckInEventRecorder recorder;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public PreCheckInEventRecorderImpl(@NotNull DineCheckInEventRecorder dineCheckInEventRecorder, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(dineCheckInEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.recorder = dineCheckInEventRecorder;
        this.authenticationManager = fVar;
        this.swid = LazyKt.lazy(new Function0() { // from class: cn.a
            public final Object invoke() {
                return PreCheckInEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(PreCheckInEventRecorderImpl preCheckInEventRecorderImpl) {
        return a.a(preCheckInEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.dinecheckin.monitoring.precheckin.PreCheckInEventRecorder
    public void getCheckInStatus(@NotNull PreCheckInEventRecorder.GetCheckInStatus params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof PreCheckInEventRecorder.GetCheckInStatus.Begin) {
            String swid = getSwid();
            String section = kq.a.PreCheckIn.getSection();
            String eventName = params.getEventName();
            PreCheckInEventRecorder.GetCheckInStatus.Begin begin = (PreCheckInEventRecorder.GetCheckInStatus.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = iq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            if (facilityId == null) {
                facilityId = "";
            }
            map.put(key, facilityId);
            String key2 = iq.a.ConfirmationNumber.getKey();
            String confirmationNumber = begin.getConfirmationNumber();
            map.put(key2, confirmationNumber != null ? confirmationNumber : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof PreCheckInEventRecorder.GetCheckInStatus.Success) {
            String swid2 = getSwid();
            String section2 = kq.a.PreCheckIn.getSection();
            String eventName2 = params.getEventName();
            PreCheckInEventRecorder.GetCheckInStatus.Success success = (PreCheckInEventRecorder.GetCheckInStatus.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = iq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            if (facilityId2 == null) {
                facilityId2 = "";
            }
            map2.put(key3, facilityId2);
            String key4 = iq.a.ConfirmationNumber.getKey();
            String confirmationNumber2 = success.getConfirmationNumber();
            if (confirmationNumber2 == null) {
                confirmationNumber2 = "";
            }
            map2.put(key4, confirmationNumber2);
            String key5 = iq.a.Status.getKey();
            String status = success.getStatus();
            map2.put(key5, status != null ? status : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof PreCheckInEventRecorder.GetCheckInStatus.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = kq.a.PreCheckIn.getSection();
            String eventName3 = params.getEventName();
            PreCheckInEventRecorder.GetCheckInStatus.Failure failure = (PreCheckInEventRecorder.GetCheckInStatus.Failure) params;
            b bVar3 = new b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key6 = iq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            if (facilityId3 == null) {
                facilityId3 = "";
            }
            map3.put(key6, facilityId3);
            String key7 = iq.a.ConfirmationNumber.getKey();
            String confirmationNumber3 = failure.getConfirmationNumber();
            map3.put(key7, confirmationNumber3 != null ? confirmationNumber3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
