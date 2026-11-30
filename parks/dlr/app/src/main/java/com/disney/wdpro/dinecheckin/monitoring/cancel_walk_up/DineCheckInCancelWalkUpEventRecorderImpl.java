package com.disney.wdpro.dinecheckin.monitoring.cancel_walk_up;

import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper;
import com.disney.wdpro.dinecheckin.monitoring.cancel_walk_up.DineCheckInCancelWalkUpEventRecorderImpl;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.fnb.commons.util.z;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/cancel_walk_up/DineCheckInCancelWalkUpEventRecorderImpl;", "Lcom/disney/wdpro/dinecheckin/monitoring/cancel_walk_up/DineCheckInCancelWalkUpEventRecorder;", "Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorder;", "recorder", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorderResourceWrapper;", "resourceWrapper", "<init>", "(Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorder;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorderResourceWrapper;)V", "Lcom/disney/wdpro/dinecheckin/monitoring/cancel_walk_up/DineCheckInCancelWalkUpEventRecorder$CancelWalkUpParams;", "params", "", "cancelWalkUp", "(Lcom/disney/wdpro/dinecheckin/monitoring/cancel_walk_up/DineCheckInCancelWalkUpEventRecorder$CancelWalkUpParams;)V", "Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorder;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorderResourceWrapper;", "", "swid$delegate", "Lkotlin/Lazy;", "getSwid", "()Ljava/lang/String;", CheckInServiceConstantsKt.PROPERTY_SWID, "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineCheckInCancelWalkUpEventRecorderImpl implements DineCheckInCancelWalkUpEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final DineCheckInEventRecorder recorder;

    @NotNull
    private final DineCheckInEventRecorderResourceWrapper resourceWrapper;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public DineCheckInCancelWalkUpEventRecorderImpl(@NotNull DineCheckInEventRecorder dineCheckInEventRecorder, @NotNull f fVar, @NotNull DineCheckInEventRecorderResourceWrapper dineCheckInEventRecorderResourceWrapper) {
        Intrinsics.checkNotNullParameter(dineCheckInEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(dineCheckInEventRecorderResourceWrapper, "resourceWrapper");
        this.recorder = dineCheckInEventRecorder;
        this.authenticationManager = fVar;
        this.resourceWrapper = dineCheckInEventRecorderResourceWrapper;
        this.swid = LazyKt.lazy(new Function0() { // from class: ym.a
            public final Object invoke() {
                return DineCheckInCancelWalkUpEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(DineCheckInCancelWalkUpEventRecorderImpl dineCheckInCancelWalkUpEventRecorderImpl) {
        return a.a(dineCheckInCancelWalkUpEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.dinecheckin.monitoring.cancel_walk_up.DineCheckInCancelWalkUpEventRecorder
    public void cancelWalkUp(@NotNull DineCheckInCancelWalkUpEventRecorder.CancelWalkUpParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof DineCheckInCancelWalkUpEventRecorder.CancelWalkUpParams.Begin) {
            String swid = getSwid();
            String section = kq.a.CancelWalkUp.getSection();
            String eventName = params.getEventName();
            DineCheckInCancelWalkUpEventRecorder.CancelWalkUpParams.Begin begin = (DineCheckInCancelWalkUpEventRecorder.CancelWalkUpParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), this.resourceWrapper.cancelWalkUpBeginDescription(begin.getConfirmationNumber()), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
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
        } else if (params instanceof DineCheckInCancelWalkUpEventRecorder.CancelWalkUpParams.Success) {
            String swid2 = getSwid();
            String section2 = kq.a.CancelWalkUp.getSection();
            String eventName2 = params.getEventName();
            DineCheckInCancelWalkUpEventRecorder.CancelWalkUpParams.Success success = (DineCheckInCancelWalkUpEventRecorder.CancelWalkUpParams.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), this.resourceWrapper.cancelWalkUpSuccessDescription(success.getConfirmationNumber()), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = iq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            if (facilityId2 == null) {
                facilityId2 = "";
            }
            map2.put(key3, facilityId2);
            String key4 = iq.a.ConfirmationNumber.getKey();
            String confirmationNumber2 = success.getConfirmationNumber();
            map2.put(key4, confirmationNumber2 != null ? confirmationNumber2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof DineCheckInCancelWalkUpEventRecorder.CancelWalkUpParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = kq.a.CancelWalkUp.getSection();
            String eventName3 = params.getEventName();
            DineCheckInCancelWalkUpEventRecorder.CancelWalkUpParams.Failure failure = (DineCheckInCancelWalkUpEventRecorder.CancelWalkUpParams.Failure) params;
            b bVar3 = new b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), this.resourceWrapper.cancelWalkUpFailureDescription(failure.getConfirmationNumber()), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key5 = iq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            if (facilityId3 == null) {
                facilityId3 = "";
            }
            map3.put(key5, facilityId3);
            String key6 = iq.a.ConfirmationNumber.getKey();
            String confirmationNumber3 = failure.getConfirmationNumber();
            map3.put(key6, confirmationNumber3 != null ? confirmationNumber3 : "");
            map3.put(iq.a.Description.getKey(), z.a(failure.getError()));
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
