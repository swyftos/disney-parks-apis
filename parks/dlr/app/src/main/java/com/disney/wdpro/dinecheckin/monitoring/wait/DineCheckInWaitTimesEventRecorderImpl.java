package com.disney.wdpro.dinecheckin.monitoring.wait;

import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.wait.DineCheckInWaitTimesEventRecorderImpl;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorderImpl;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder;", "Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorder;", "recorder", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorder;Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$InitializationParams;", "params", "", "initialization", "(Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$InitializationParams;)V", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ContinueActionParams;", "continueAction", "(Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ContinueActionParams;)V", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ChangePartySizeParams;", "changePartySize", "(Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ChangePartySizeParams;)V", "Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorder;", "Lcom/disney/wdpro/httpclient/authentication/f;", "", "swid$delegate", "Lkotlin/Lazy;", "getSwid", "()Ljava/lang/String;", CheckInServiceConstantsKt.PROPERTY_SWID, "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineCheckInWaitTimesEventRecorderImpl implements DineCheckInWaitTimesEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final DineCheckInEventRecorder recorder;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public DineCheckInWaitTimesEventRecorderImpl(@NotNull DineCheckInEventRecorder dineCheckInEventRecorder, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(dineCheckInEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.recorder = dineCheckInEventRecorder;
        this.authenticationManager = fVar;
        this.swid = LazyKt.lazy(new Function0() { // from class: en.a
            public final Object invoke() {
                return DineCheckInWaitTimesEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(DineCheckInWaitTimesEventRecorderImpl dineCheckInWaitTimesEventRecorderImpl) {
        return a.a(dineCheckInWaitTimesEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.dinecheckin.monitoring.wait.DineCheckInWaitTimesEventRecorder
    public void changePartySize(@NotNull DineCheckInWaitTimesEventRecorder.ChangePartySizeParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof DineCheckInWaitTimesEventRecorder.ChangePartySizeParams.Begin) {
            String swid = getSwid();
            String section = kq.a.WaitTimes.getSection();
            String eventName = params.getEventName();
            DineCheckInWaitTimesEventRecorder.ChangePartySizeParams.Begin begin = (DineCheckInWaitTimesEventRecorder.ChangePartySizeParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(iq.a.FacilityId.getKey(), begin.getFacilityId());
            map.put(iq.a.PartySize.getKey(), String.valueOf(begin.getPartySize()));
            pair = new Pair(bVar, map);
        } else if (params instanceof DineCheckInWaitTimesEventRecorder.ChangePartySizeParams.Success) {
            String swid2 = getSwid();
            String section2 = kq.a.WaitTimes.getSection();
            String eventName2 = params.getEventName();
            DineCheckInWaitTimesEventRecorder.ChangePartySizeParams.Success success = (DineCheckInWaitTimesEventRecorder.ChangePartySizeParams.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(iq.a.FacilityId.getKey(), success.getFacilityId());
            map2.put(iq.a.PartySize.getKey(), String.valueOf(success.getPartySize()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof DineCheckInWaitTimesEventRecorder.ChangePartySizeParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = kq.a.WaitTimes.getSection();
            String eventName3 = params.getEventName();
            DineCheckInWaitTimesEventRecorder.ChangePartySizeParams.Failure failure = (DineCheckInWaitTimesEventRecorder.ChangePartySizeParams.Failure) params;
            b bVar3 = new b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(iq.a.FacilityId.getKey(), failure.getFacilityId());
            map3.put(iq.a.PartySize.getKey(), String.valueOf(failure.getPartySize()));
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.dinecheckin.monitoring.wait.DineCheckInWaitTimesEventRecorder
    public void continueAction(@NotNull DineCheckInWaitTimesEventRecorder.ContinueActionParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof DineCheckInWaitTimesEventRecorder.ContinueActionParams.Begin) {
            String swid = getSwid();
            String section = kq.a.WaitTimes.getSection();
            String eventName = params.getEventName();
            DineCheckInWaitTimesEventRecorder.ContinueActionParams.Begin begin = (DineCheckInWaitTimesEventRecorder.ContinueActionParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(iq.a.FacilityId.getKey(), begin.getFacilityId());
            map.put(iq.a.PartySize.getKey(), String.valueOf(begin.getPartySize()));
            pair = new Pair(bVar, map);
        } else if (params instanceof DineCheckInWaitTimesEventRecorder.ContinueActionParams.Success) {
            String swid2 = getSwid();
            String section2 = kq.a.WaitTimes.getSection();
            String eventName2 = params.getEventName();
            DineCheckInWaitTimesEventRecorder.ContinueActionParams.Success success = (DineCheckInWaitTimesEventRecorder.ContinueActionParams.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(iq.a.FacilityId.getKey(), success.getFacilityId());
            map2.put(iq.a.PartySize.getKey(), String.valueOf(success.getPartySize()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof DineCheckInWaitTimesEventRecorder.ContinueActionParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = kq.a.WaitTimes.getSection();
            String eventName3 = params.getEventName();
            DineCheckInWaitTimesEventRecorder.ContinueActionParams.Failure failure = (DineCheckInWaitTimesEventRecorder.ContinueActionParams.Failure) params;
            b bVar3 = new b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(iq.a.FacilityId.getKey(), failure.getFacilityId());
            map3.put(iq.a.PartySize.getKey(), String.valueOf(failure.getPartySize()));
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.dinecheckin.monitoring.wait.DineCheckInWaitTimesEventRecorder
    public void initialization(@NotNull DineCheckInWaitTimesEventRecorder.InitializationParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof DineCheckInWaitTimesEventRecorder.InitializationParams.Begin) {
            String swid = getSwid();
            String section = kq.a.WaitTimes.getSection();
            String eventName = params.getEventName();
            DineCheckInWaitTimesEventRecorder.InitializationParams.Begin begin = (DineCheckInWaitTimesEventRecorder.InitializationParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(iq.a.FacilityId.getKey(), begin.getFacilityId());
            map.put(iq.a.PartySize.getKey(), String.valueOf(begin.getPartySize()));
            pair = new Pair(bVar, map);
        } else if (params instanceof DineCheckInWaitTimesEventRecorder.InitializationParams.Success) {
            String swid2 = getSwid();
            String section2 = kq.a.WaitTimes.getSection();
            String eventName2 = params.getEventName();
            DineCheckInWaitTimesEventRecorder.InitializationParams.Success success = (DineCheckInWaitTimesEventRecorder.InitializationParams.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(iq.a.FacilityId.getKey(), success.getFacilityId());
            map2.put(iq.a.PartySize.getKey(), String.valueOf(success.getPartySize()));
            map2.put(iq.a.IsWaitTimeSuppressed.getKey(), String.valueOf(success.getIsWaitTimeSuppressed()));
            map2.put(iq.a.IsNewPartyConfirmation.getKey(), String.valueOf(success.getIsNewPartyConfirmation()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof DineCheckInWaitTimesEventRecorder.InitializationParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = kq.a.WaitTimes.getSection();
            String eventName3 = params.getEventName();
            DineCheckInWaitTimesEventRecorder.InitializationParams.Failure failure = (DineCheckInWaitTimesEventRecorder.InitializationParams.Failure) params;
            b bVar3 = new b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(iq.a.FacilityId.getKey(), failure.getFacilityId());
            map3.put(iq.a.PartySize.getKey(), String.valueOf(failure.getPartySize()));
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
