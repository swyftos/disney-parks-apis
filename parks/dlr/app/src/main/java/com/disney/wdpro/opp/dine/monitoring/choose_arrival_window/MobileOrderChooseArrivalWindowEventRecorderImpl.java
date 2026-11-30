package com.disney.wdpro.opp.dine.monitoring.choose_arrival_window;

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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorderImpl;", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder;", "Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;", "recorder", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$InitializationParams;", "params", "", "initialization", "(Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$InitializationParams;)V", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$GeolocationValidationParams;", "geolocationValidation", "(Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$GeolocationValidationParams;)V", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$FreezeOfferParams;", "freezeOffer", "(Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$FreezeOfferParams;)V", "Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$LoadMenuParams;", "loadMenu", "(Lcom/disney/wdpro/opp/dine/monitoring/choose_arrival_window/MobileOrderChooseArrivalWindowEventRecorder$LoadMenuParams;)V", "Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;", "Lcom/disney/wdpro/httpclient/authentication/f;", "", "swid$delegate", "Lkotlin/Lazy;", "getSwid", "()Ljava/lang/String;", ServicesConstants.URL_PARAM_SWID, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderChooseArrivalWindowEventRecorderImpl implements MobileOrderChooseArrivalWindowEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final MobileOrderEventRecorder recorder;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public MobileOrderChooseArrivalWindowEventRecorderImpl(@NotNull MobileOrderEventRecorder mobileOrderEventRecorder, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(mobileOrderEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.recorder = mobileOrderEventRecorder;
        this.authenticationManager = fVar;
        this.swid = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.opp.dine.monitoring.choose_arrival_window.a
            public final Object invoke() {
                return MobileOrderChooseArrivalWindowEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(MobileOrderChooseArrivalWindowEventRecorderImpl mobileOrderChooseArrivalWindowEventRecorderImpl) {
        return com.disney.wdpro.fnb.commons.util.a.a(mobileOrderChooseArrivalWindowEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.choose_arrival_window.MobileOrderChooseArrivalWindowEventRecorder
    public void freezeOffer(@NotNull MobileOrderChooseArrivalWindowEventRecorder.FreezeOfferParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderChooseArrivalWindowEventRecorder.FreezeOfferParams.Begin) {
            MobileOrderChooseArrivalWindowEventRecorder.FreezeOfferParams.Begin begin = (MobileOrderChooseArrivalWindowEventRecorder.FreezeOfferParams.Begin) params;
            b bVar = new b(getSwid(), (String) null, qq.a.ChooseArrivalWindow.getSection(), params.getEventName(), begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = oq.a.OfferId.getKey();
            String offerId = begin.getOfferId();
            if (offerId == null) {
                offerId = "";
            }
            map.put(key, offerId);
            String key2 = oq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key2, facilityId != null ? facilityId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileOrderChooseArrivalWindowEventRecorder.FreezeOfferParams.Success) {
            MobileOrderChooseArrivalWindowEventRecorder.FreezeOfferParams.Success success = (MobileOrderChooseArrivalWindowEventRecorder.FreezeOfferParams.Success) params;
            b bVar2 = new b(getSwid(), (String) null, qq.a.ChooseArrivalWindow.getSection(), params.getEventName(), success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = oq.a.OfferId.getKey();
            String offerId2 = success.getOfferId();
            if (offerId2 == null) {
                offerId2 = "";
            }
            map2.put(key3, offerId2);
            String key4 = oq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            map2.put(key4, facilityId2 != null ? facilityId2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileOrderChooseArrivalWindowEventRecorder.FreezeOfferParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid = getSwid();
            String section = qq.a.ChooseArrivalWindow.getSection();
            MobileOrderChooseArrivalWindowEventRecorder.FreezeOfferParams.Failure failure = (MobileOrderChooseArrivalWindowEventRecorder.FreezeOfferParams.Failure) params;
            c state = failure.getState();
            e logType = failure.getLogType();
            String eventName = params.getEventName();
            MobileOrderChooseArrivalWindowEventRecorder.FreezeOfferError errorType = failure.getErrorType();
            String error = errorType != null ? errorType.getError() : null;
            MobileOrderChooseArrivalWindowEventRecorder.FreezeOfferError errorType2 = failure.getErrorType();
            b bVar3 = new b(swid, (String) null, section, eventName, state, logType, (String) null, errorType2 != null ? errorType2.getDescription() : null, error, 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key5 = oq.a.OfferId.getKey();
            String offerId3 = failure.getOfferId();
            if (offerId3 == null) {
                offerId3 = "";
            }
            map3.put(key5, offerId3);
            String key6 = oq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key6, facilityId3 != null ? facilityId3 : "");
            map3.put(oq.a.StackTrace.getKey(), z.a(failure.getThrowable()));
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.choose_arrival_window.MobileOrderChooseArrivalWindowEventRecorder
    public void geolocationValidation(@NotNull MobileOrderChooseArrivalWindowEventRecorder.GeolocationValidationParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderChooseArrivalWindowEventRecorder.GeolocationValidationParams.Begin) {
            MobileOrderChooseArrivalWindowEventRecorder.GeolocationValidationParams.Begin begin = (MobileOrderChooseArrivalWindowEventRecorder.GeolocationValidationParams.Begin) params;
            b bVar = new b(getSwid(), (String) null, qq.a.ChooseArrivalWindow.getSection(), params.getEventName(), begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = oq.a.OfferId.getKey();
            String offerId = begin.getOfferId();
            if (offerId == null) {
                offerId = "";
            }
            map.put(key, offerId);
            String key2 = oq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key2, facilityId != null ? facilityId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileOrderChooseArrivalWindowEventRecorder.GeolocationValidationParams.Success) {
            MobileOrderChooseArrivalWindowEventRecorder.GeolocationValidationParams.Success success = (MobileOrderChooseArrivalWindowEventRecorder.GeolocationValidationParams.Success) params;
            b bVar2 = new b(getSwid(), (String) null, qq.a.ChooseArrivalWindow.getSection(), params.getEventName(), success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = oq.a.OfferId.getKey();
            String offerId2 = success.getOfferId();
            if (offerId2 == null) {
                offerId2 = "";
            }
            map2.put(key3, offerId2);
            String key4 = oq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            map2.put(key4, facilityId2 != null ? facilityId2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileOrderChooseArrivalWindowEventRecorder.GeolocationValidationParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid = getSwid();
            String section = qq.a.ChooseArrivalWindow.getSection();
            MobileOrderChooseArrivalWindowEventRecorder.GeolocationValidationParams.Failure failure = (MobileOrderChooseArrivalWindowEventRecorder.GeolocationValidationParams.Failure) params;
            c state = failure.getState();
            e logType = failure.getLogType();
            String eventName = params.getEventName();
            LoadMenuErrorType errorType = failure.getErrorType();
            b bVar3 = new b(swid, (String) null, section, eventName, state, logType, (String) null, (String) null, errorType != null ? errorType.getErrorType() : null, 194, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key5 = oq.a.OfferId.getKey();
            String offerId3 = failure.getOfferId();
            if (offerId3 == null) {
                offerId3 = "";
            }
            map3.put(key5, offerId3);
            String key6 = oq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key6, facilityId3 != null ? facilityId3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.choose_arrival_window.MobileOrderChooseArrivalWindowEventRecorder
    public void initialization(@NotNull MobileOrderChooseArrivalWindowEventRecorder.InitializationParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderChooseArrivalWindowEventRecorder.InitializationParams.Begin) {
            MobileOrderChooseArrivalWindowEventRecorder.InitializationParams.Begin begin = (MobileOrderChooseArrivalWindowEventRecorder.InitializationParams.Begin) params;
            b bVar = new b(getSwid(), (String) null, qq.a.ChooseArrivalWindow.getSection(), params.getEventName(), begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = oq.a.OfferId.getKey();
            String offerId = begin.getOfferId();
            if (offerId == null) {
                offerId = "";
            }
            map.put(key, offerId);
            String key2 = oq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key2, facilityId != null ? facilityId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileOrderChooseArrivalWindowEventRecorder.InitializationParams.Success) {
            MobileOrderChooseArrivalWindowEventRecorder.InitializationParams.Success success = (MobileOrderChooseArrivalWindowEventRecorder.InitializationParams.Success) params;
            b bVar2 = new b(getSwid(), (String) null, qq.a.ChooseArrivalWindow.getSection(), params.getEventName(), success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = oq.a.OfferId.getKey();
            String offerId2 = success.getOfferId();
            if (offerId2 == null) {
                offerId2 = "";
            }
            map2.put(key3, offerId2);
            String key4 = oq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            map2.put(key4, facilityId2 != null ? facilityId2 : "");
            map2.put(oq.a.GeolocationEnabled.getKey(), String.valueOf(success.getGeolocationEnabled()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileOrderChooseArrivalWindowEventRecorder.InitializationParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid = getSwid();
            String section = qq.a.ChooseArrivalWindow.getSection();
            MobileOrderChooseArrivalWindowEventRecorder.InitializationParams.Failure failure = (MobileOrderChooseArrivalWindowEventRecorder.InitializationParams.Failure) params;
            c state = failure.getState();
            e logType = failure.getLogType();
            String eventName = params.getEventName();
            LoadMenuErrorType errorType = failure.getErrorType();
            String errorType2 = errorType != null ? errorType.getErrorType() : null;
            Throwable throwable = failure.getThrowable();
            b bVar3 = new b(swid, (String) null, section, eventName, state, logType, (String) null, throwable != null ? throwable.getMessage() : null, errorType2, 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key5 = oq.a.OfferId.getKey();
            String offerId3 = failure.getOfferId();
            if (offerId3 == null) {
                offerId3 = "";
            }
            map3.put(key5, offerId3);
            String key6 = oq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key6, facilityId3 != null ? facilityId3 : "");
            map3.put(oq.a.StackTrace.getKey(), z.a(failure.getThrowable()));
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.choose_arrival_window.MobileOrderChooseArrivalWindowEventRecorder
    public void loadMenu(@NotNull MobileOrderChooseArrivalWindowEventRecorder.LoadMenuParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderChooseArrivalWindowEventRecorder.LoadMenuParams.Begin) {
            MobileOrderChooseArrivalWindowEventRecorder.LoadMenuParams.Begin begin = (MobileOrderChooseArrivalWindowEventRecorder.LoadMenuParams.Begin) params;
            b bVar = new b(getSwid(), (String) null, qq.a.ChooseArrivalWindow.getSection(), params.getEventName(), begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = oq.a.OfferId.getKey();
            String offerId = begin.getOfferId();
            if (offerId == null) {
                offerId = "";
            }
            map.put(key, offerId);
            String key2 = oq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key2, facilityId != null ? facilityId : "");
            map.put(oq.a.EntryPoint.getKey(), EntryPointTypeKt.getEntryPointType(begin.getIsDeepLink()));
            map.put(oq.a.IsQrCode.getKey(), String.valueOf(begin.getIsQrCode()));
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileOrderChooseArrivalWindowEventRecorder.LoadMenuParams.Success) {
            MobileOrderChooseArrivalWindowEventRecorder.LoadMenuParams.Success success = (MobileOrderChooseArrivalWindowEventRecorder.LoadMenuParams.Success) params;
            b bVar2 = new b(getSwid(), (String) null, qq.a.ChooseArrivalWindow.getSection(), params.getEventName(), success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = oq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            if (facilityId2 == null) {
                facilityId2 = "";
            }
            map2.put(key3, facilityId2);
            String key4 = oq.a.OfferId.getKey();
            String offerId2 = success.getOfferId();
            map2.put(key4, offerId2 != null ? offerId2 : "");
            map2.put(oq.a.DinePlanState.getKey(), NrMonitoringExtKt.mapToEvent(success.getDinePlan()));
            map2.put(oq.a.EntryPoint.getKey(), EntryPointTypeKt.getEntryPointType(success.getIsDeepLink()));
            map2.put(oq.a.IsQrCode.getKey(), String.valueOf(success.getIsQrCode()));
            map2.put(oq.a.InventoryCheckEnabled.getKey(), String.valueOf(success.getInventoryCheckEnabled()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileOrderChooseArrivalWindowEventRecorder.LoadMenuParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid = getSwid();
            MobileOrderChooseArrivalWindowEventRecorder.LoadMenuParams.Failure failure = (MobileOrderChooseArrivalWindowEventRecorder.LoadMenuParams.Failure) params;
            e logType = failure.getLogType();
            String section = qq.a.ChooseArrivalWindow.getSection();
            c state = failure.getState();
            String eventName = params.getEventName();
            LoadMenuErrorType errorType = failure.getErrorType();
            String errorType2 = errorType != null ? errorType.getErrorType() : null;
            Throwable throwable = failure.getThrowable();
            b bVar3 = new b(swid, (String) null, section, eventName, state, logType, (String) null, throwable != null ? z.a(throwable) : null, errorType2, 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key5 = oq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            if (facilityId3 == null) {
                facilityId3 = "";
            }
            map3.put(key5, facilityId3);
            String key6 = oq.a.OfferId.getKey();
            String offerId3 = failure.getOfferId();
            map3.put(key6, offerId3 != null ? offerId3 : "");
            map3.put(oq.a.StackTrace.getKey(), z.a(failure.getThrowable()));
            map3.put(oq.a.EntryPoint.getKey(), EntryPointTypeKt.getEntryPointType(failure.getIsDeepLink()));
            map3.put(oq.a.IsQrCode.getKey(), String.valueOf(failure.getIsQrCode()));
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
