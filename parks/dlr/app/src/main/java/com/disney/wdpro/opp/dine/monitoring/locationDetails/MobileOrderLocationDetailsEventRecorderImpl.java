package com.disney.wdpro.opp.dine.monitoring.locationDetails;

import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.utils.EntryPointTypeKt;
import com.disney.wdpro.opp.dine.monitoring.utils.LoadMenuErrorType;
import com.disney.wdpro.opp.dine.monitoring.utils.NrMonitoringExtKt;
import hq.b;
import hq.c;
import hq.e;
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

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorderImpl;", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder;", "Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;", "recorder", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$ArrivalWindowsParams;", "params", "", "arrivalWindow", "(Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$ArrivalWindowsParams;)V", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$FreezeOfferParams;", "freezeOffer", "(Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$FreezeOfferParams;)V", "Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$LoadMenuParams;", "loadMenu", "(Lcom/disney/wdpro/opp/dine/monitoring/locationDetails/MobileOrderLocationDetailsEventRecorder$LoadMenuParams;)V", "Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;", "Lcom/disney/wdpro/httpclient/authentication/f;", "", "swid$delegate", "Lkotlin/Lazy;", "getSwid", "()Ljava/lang/String;", ServicesConstants.URL_PARAM_SWID, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderLocationDetailsEventRecorderImpl implements MobileOrderLocationDetailsEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final MobileOrderEventRecorder recorder;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public MobileOrderLocationDetailsEventRecorderImpl(@NotNull MobileOrderEventRecorder mobileOrderEventRecorder, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(mobileOrderEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.recorder = mobileOrderEventRecorder;
        this.authenticationManager = fVar;
        this.swid = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.opp.dine.monitoring.locationDetails.a
            public final Object invoke() {
                return MobileOrderLocationDetailsEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(MobileOrderLocationDetailsEventRecorderImpl mobileOrderLocationDetailsEventRecorderImpl) {
        return com.disney.wdpro.fnb.commons.util.a.a(mobileOrderLocationDetailsEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.locationDetails.MobileOrderLocationDetailsEventRecorder
    public void arrivalWindow(@NotNull MobileOrderLocationDetailsEventRecorder.ArrivalWindowsParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderLocationDetailsEventRecorder.ArrivalWindowsParams.Begin) {
            String swid = getSwid();
            String section = qq.a.RestaurantDetails.getSection();
            String eventName = params.getEventName();
            MobileOrderLocationDetailsEventRecorder.ArrivalWindowsParams.Begin begin = (MobileOrderLocationDetailsEventRecorder.ArrivalWindowsParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(oq.a.FacilityId.getKey(), begin.getFacilityId());
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileOrderLocationDetailsEventRecorder.ArrivalWindowsParams.Success) {
            String swid2 = getSwid();
            String section2 = qq.a.RestaurantDetails.getSection();
            String eventName2 = params.getEventName();
            MobileOrderLocationDetailsEventRecorder.ArrivalWindowsParams.Success success = (MobileOrderLocationDetailsEventRecorder.ArrivalWindowsParams.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(oq.a.FacilityId.getKey(), success.getFacilityId());
            map2.put(oq.a.ArrivalWindowsOffers.getKey(), String.valueOf(success.getOffers()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileOrderLocationDetailsEventRecorder.ArrivalWindowsParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = qq.a.RestaurantDetails.getSection();
            String eventName3 = params.getEventName();
            MobileOrderLocationDetailsEventRecorder.ArrivalWindowsParams.Failure failure = (MobileOrderLocationDetailsEventRecorder.ArrivalWindowsParams.Failure) params;
            c state = failure.getState();
            e logType = failure.getLogType();
            LoadMenuErrorType errorType = failure.getErrorType();
            b bVar3 = new b(swid3, (String) null, section3, eventName3, state, logType, (String) null, failure.getErrorDescription(), errorType != null ? errorType.getErrorType() : null, 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(oq.a.FacilityId.getKey(), failure.getFacilityId());
            map3.put(oq.a.StackTrace.getKey(), failure.getStackTrace());
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.locationDetails.MobileOrderLocationDetailsEventRecorder
    public void freezeOffer(@NotNull MobileOrderLocationDetailsEventRecorder.FreezeOfferParams params) throws NoWhenBranchMatchedException {
        String errorDescription;
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderLocationDetailsEventRecorder.FreezeOfferParams.Begin) {
            MobileOrderLocationDetailsEventRecorder.FreezeOfferParams.Begin begin = (MobileOrderLocationDetailsEventRecorder.FreezeOfferParams.Begin) params;
            b bVar = new b(getSwid(), (String) null, qq.a.RestaurantDetails.getSection(), params.getEventName(), begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(oq.a.OfferId.getKey(), begin.getOfferId());
            map.put(oq.a.FacilityId.getKey(), begin.getFacilityId());
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileOrderLocationDetailsEventRecorder.FreezeOfferParams.Success) {
            MobileOrderLocationDetailsEventRecorder.FreezeOfferParams.Success success = (MobileOrderLocationDetailsEventRecorder.FreezeOfferParams.Success) params;
            b bVar2 = new b(getSwid(), (String) null, qq.a.RestaurantDetails.getSection(), params.getEventName(), success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(oq.a.OfferId.getKey(), success.getOfferId());
            map2.put(oq.a.FacilityId.getKey(), success.getFacilityId());
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileOrderLocationDetailsEventRecorder.FreezeOfferParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid = getSwid();
            String section = qq.a.RestaurantDetails.getSection();
            MobileOrderLocationDetailsEventRecorder.FreezeOfferParams.Failure failure = (MobileOrderLocationDetailsEventRecorder.FreezeOfferParams.Failure) params;
            c state = failure.getState();
            e logType = failure.getLogType();
            String eventName = params.getEventName();
            MobileOrderLocationDetailsEventRecorder.FreezeOfferError errorType = failure.getErrorType();
            String error = errorType != null ? errorType.getError() : null;
            MobileOrderLocationDetailsEventRecorder.FreezeOfferError errorType2 = failure.getErrorType();
            if (errorType2 == null || (errorDescription = errorType2.getDescription()) == null) {
                errorDescription = failure.getErrorDescription();
            }
            b bVar3 = new b(swid, (String) null, section, eventName, state, logType, (String) null, errorDescription, error, 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(oq.a.OfferId.getKey(), failure.getOfferId());
            map3.put(oq.a.FacilityId.getKey(), failure.getFacilityId());
            map3.put(oq.a.StackTrace.getKey(), failure.getStackTrace());
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.locationDetails.MobileOrderLocationDetailsEventRecorder
    public void loadMenu(@NotNull MobileOrderLocationDetailsEventRecorder.LoadMenuParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderLocationDetailsEventRecorder.LoadMenuParams.Begin) {
            MobileOrderLocationDetailsEventRecorder.LoadMenuParams.Begin begin = (MobileOrderLocationDetailsEventRecorder.LoadMenuParams.Begin) params;
            b bVar = new b(getSwid(), (String) null, qq.a.RestaurantDetails.getSection(), params.getEventName(), begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(oq.a.OfferId.getKey(), begin.getOfferId());
            map.put(oq.a.FacilityId.getKey(), begin.getFacilityId());
            map.put(oq.a.EntryPoint.getKey(), EntryPointTypeKt.getEntryPointType(begin.getIsDeepLink()));
            map.put(oq.a.IsQrCode.getKey(), String.valueOf(begin.getIsQrCode()));
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileOrderLocationDetailsEventRecorder.LoadMenuParams.Success) {
            MobileOrderLocationDetailsEventRecorder.LoadMenuParams.Success success = (MobileOrderLocationDetailsEventRecorder.LoadMenuParams.Success) params;
            b bVar2 = new b(getSwid(), (String) null, qq.a.RestaurantDetails.getSection(), params.getEventName(), success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(oq.a.FacilityId.getKey(), success.getFacilityId());
            map2.put(oq.a.OfferId.getKey(), success.getOfferId());
            map2.put(oq.a.DinePlanState.getKey(), NrMonitoringExtKt.mapToEvent(success.getDinePlan()));
            map2.put(oq.a.EntryPoint.getKey(), EntryPointTypeKt.getEntryPointType(success.getIsDeepLink()));
            map2.put(oq.a.IsQrCode.getKey(), String.valueOf(success.getIsQrCode()));
            map2.put(oq.a.InventoryCheckEnabled.getKey(), String.valueOf(success.getInventoryCheckEnabled()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileOrderLocationDetailsEventRecorder.LoadMenuParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid = getSwid();
            MobileOrderLocationDetailsEventRecorder.LoadMenuParams.Failure failure = (MobileOrderLocationDetailsEventRecorder.LoadMenuParams.Failure) params;
            e logType = failure.getLogType();
            String section = qq.a.RestaurantDetails.getSection();
            c state = failure.getState();
            String eventName = params.getEventName();
            LoadMenuErrorType errorType = failure.getErrorType();
            String errorType2 = errorType != null ? errorType.getErrorType() : null;
            LoadMenuErrorType errorType3 = failure.getErrorType();
            b bVar3 = new b(swid, (String) null, section, eventName, state, logType, (String) null, errorType3 != null ? errorType3.getErrorDescription() : null, errorType2, 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(oq.a.FacilityId.getKey(), failure.getFacilityId());
            map3.put(oq.a.OfferId.getKey(), failure.getOfferId());
            map3.put(oq.a.StackTrace.getKey(), z.a(failure.getStackTrace()));
            map3.put(oq.a.EntryPoint.getKey(), EntryPointTypeKt.getEntryPointType(failure.getIsDeepLink()));
            map3.put(oq.a.IsQrCode.getKey(), String.valueOf(failure.getIsQrCode()));
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
