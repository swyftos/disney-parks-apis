package com.disney.wdpro.dinecheckin.monitoring.wait;

import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.wait.DineCheckInWaitTimesEventRecorderImpl;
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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorderImpl;", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder;", "recorder", "Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorder;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorder;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "swid", "", "getSwid", "()Ljava/lang/String;", "swid$delegate", "Lkotlin/Lazy;", "initialization", "", "params", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$InitializationParams;", "continueAction", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ContinueActionParams;", "changePartySize", "Lcom/disney/wdpro/dinecheckin/monitoring/wait/DineCheckInWaitTimesEventRecorder$ChangePartySizeParams;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineCheckInWaitTimesEventRecorderImpl implements DineCheckInWaitTimesEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final DineCheckInEventRecorder recorder;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public DineCheckInWaitTimesEventRecorderImpl(@NotNull DineCheckInEventRecorder dineCheckInEventRecorder, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(dineCheckInEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.recorder = dineCheckInEventRecorder;
        this.authenticationManager = authenticationManager;
        this.swid = LazyKt.lazy(new Function0() { // from class: wn.a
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
            String section = ar.a.WaitTimes.getSection();
            String eventName = params.getEventName();
            DineCheckInWaitTimesEventRecorder.ChangePartySizeParams.Begin begin = (DineCheckInWaitTimesEventRecorder.ChangePartySizeParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(yq.a.FacilityId.getKey(), begin.getFacilityId());
            map.put(yq.a.PartySize.getKey(), String.valueOf(begin.getPartySize()));
            pair = new Pair(bVar, map);
        } else if (params instanceof DineCheckInWaitTimesEventRecorder.ChangePartySizeParams.Success) {
            String swid2 = getSwid();
            String section2 = ar.a.WaitTimes.getSection();
            String eventName2 = params.getEventName();
            DineCheckInWaitTimesEventRecorder.ChangePartySizeParams.Success success = (DineCheckInWaitTimesEventRecorder.ChangePartySizeParams.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(yq.a.FacilityId.getKey(), success.getFacilityId());
            map2.put(yq.a.PartySize.getKey(), String.valueOf(success.getPartySize()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof DineCheckInWaitTimesEventRecorder.ChangePartySizeParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = ar.a.WaitTimes.getSection();
            String eventName3 = params.getEventName();
            DineCheckInWaitTimesEventRecorder.ChangePartySizeParams.Failure failure = (DineCheckInWaitTimesEventRecorder.ChangePartySizeParams.Failure) params;
            b bVar3 = new b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(yq.a.FacilityId.getKey(), failure.getFacilityId());
            map3.put(yq.a.PartySize.getKey(), String.valueOf(failure.getPartySize()));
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
            String section = ar.a.WaitTimes.getSection();
            String eventName = params.getEventName();
            DineCheckInWaitTimesEventRecorder.ContinueActionParams.Begin begin = (DineCheckInWaitTimesEventRecorder.ContinueActionParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(yq.a.FacilityId.getKey(), begin.getFacilityId());
            map.put(yq.a.PartySize.getKey(), String.valueOf(begin.getPartySize()));
            pair = new Pair(bVar, map);
        } else if (params instanceof DineCheckInWaitTimesEventRecorder.ContinueActionParams.Success) {
            String swid2 = getSwid();
            String section2 = ar.a.WaitTimes.getSection();
            String eventName2 = params.getEventName();
            DineCheckInWaitTimesEventRecorder.ContinueActionParams.Success success = (DineCheckInWaitTimesEventRecorder.ContinueActionParams.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(yq.a.FacilityId.getKey(), success.getFacilityId());
            map2.put(yq.a.PartySize.getKey(), String.valueOf(success.getPartySize()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof DineCheckInWaitTimesEventRecorder.ContinueActionParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = ar.a.WaitTimes.getSection();
            String eventName3 = params.getEventName();
            DineCheckInWaitTimesEventRecorder.ContinueActionParams.Failure failure = (DineCheckInWaitTimesEventRecorder.ContinueActionParams.Failure) params;
            b bVar3 = new b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(yq.a.FacilityId.getKey(), failure.getFacilityId());
            map3.put(yq.a.PartySize.getKey(), String.valueOf(failure.getPartySize()));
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
            String section = ar.a.WaitTimes.getSection();
            String eventName = params.getEventName();
            DineCheckInWaitTimesEventRecorder.InitializationParams.Begin begin = (DineCheckInWaitTimesEventRecorder.InitializationParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(yq.a.FacilityId.getKey(), begin.getFacilityId());
            map.put(yq.a.PartySize.getKey(), String.valueOf(begin.getPartySize()));
            pair = new Pair(bVar, map);
        } else if (params instanceof DineCheckInWaitTimesEventRecorder.InitializationParams.Success) {
            String swid2 = getSwid();
            String section2 = ar.a.WaitTimes.getSection();
            String eventName2 = params.getEventName();
            DineCheckInWaitTimesEventRecorder.InitializationParams.Success success = (DineCheckInWaitTimesEventRecorder.InitializationParams.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(yq.a.FacilityId.getKey(), success.getFacilityId());
            map2.put(yq.a.PartySize.getKey(), String.valueOf(success.getPartySize()));
            map2.put(yq.a.IsWaitTimeSuppressed.getKey(), String.valueOf(success.getIsWaitTimeSuppressed()));
            map2.put(yq.a.IsNewPartyConfirmation.getKey(), String.valueOf(success.getIsNewPartyConfirmation()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof DineCheckInWaitTimesEventRecorder.InitializationParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = ar.a.WaitTimes.getSection();
            String eventName3 = params.getEventName();
            DineCheckInWaitTimesEventRecorder.InitializationParams.Failure failure = (DineCheckInWaitTimesEventRecorder.InitializationParams.Failure) params;
            b bVar3 = new b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(yq.a.FacilityId.getKey(), failure.getFacilityId());
            map3.put(yq.a.PartySize.getKey(), String.valueOf(failure.getPartySize()));
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
