package com.disney.wdpro.opp.dine.monitoring.wasabi;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.utils.NrMonitoringExtKt;
import com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorderImpl;
import er.a;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xq.b;
import xq.c;
import xq.e;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0015H\u0016Jc\u0010\u0016\u001a\u00020\u000f2\"\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0018j\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0002\u0010!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\""}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorderImpl;", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder;", "eventRecorder", "Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", ServicesConstants.URL_PARAM_SWID, "", "getSwid", "()Ljava/lang/String;", "swid$delegate", "Lkotlin/Lazy;", "pickupMaterial", "", "params", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupMaterial;", "pickupBarcodeExpire", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupBarcodeExpire;", "geofenceValidation", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidation;", "appendCommonOrderData", "map", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "entryPoint", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "facilityId", "orderUuid", "orderState", "", "pickupType", "(Ljava/util/HashMap;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWasabiFoodPodEventRecorderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WasabiFoodPodEventRecorderImpl.kt\ncom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorderImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n1#2:220\n*E\n"})
public final class WasabiFoodPodEventRecorderImpl implements WasabiFoodPodEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final MobileOrderEventRecorder eventRecorder;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public WasabiFoodPodEventRecorderImpl(@NotNull MobileOrderEventRecorder mobileOrderEventRecorder, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(mobileOrderEventRecorder, "eventRecorder");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.eventRecorder = mobileOrderEventRecorder;
        this.authenticationManager = authenticationManager;
        this.swid = LazyKt.lazy(new Function0() { // from class: n30.a
            public final Object invoke() {
                return WasabiFoodPodEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final void appendCommonOrderData(HashMap<String, String> map, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, String facilityId, String orderUuid, Integer orderState, String pickupType) {
        String key = a.EntryPoint.getKey();
        String strName = entryPoint != null ? entryPoint.name() : null;
        if (strName == null) {
            strName = "";
        }
        map.put(key, strName);
        if (facilityId != null) {
            map.put(a.FacilityId.getKey(), facilityId);
        }
        if (orderUuid != null) {
            map.put(a.OrderUUID.getKey(), orderUuid);
        }
        if (orderState != null) {
            map.put(a.OrderState.getKey(), NrMonitoringExtKt.toOrderStateLabel(Integer.valueOf(orderState.intValue())));
        }
        if (pickupType != null) {
            map.put(a.PickupType.getKey(), pickupType);
        }
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(WasabiFoodPodEventRecorderImpl wasabiFoodPodEventRecorderImpl) {
        return com.disney.wdpro.fnb.commons.util.a.a(wasabiFoodPodEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder
    public void geofenceValidation(@NotNull WasabiFoodPodEventRecorder.GeofenceValidation params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if ((params instanceof WasabiFoodPodEventRecorder.GeofenceValidation.Begin) || (params instanceof WasabiFoodPodEventRecorder.GeofenceValidation.Success)) {
            b bVar = new b(getSwid(), (String) null, gr.a.OrderDetails.getSection(), params.getEventName(), params.getState(), params.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap<String, String> map = new HashMap<>();
            appendCommonOrderData(map, params.getEntryPoint(), params.getFacilityId(), params.getOrderUuid(), params.getOrderState(), params.getPickupType());
            pair = new Pair(bVar, map);
        } else {
            if (!(params instanceof WasabiFoodPodEventRecorder.GeofenceValidation.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid = getSwid();
            String section = gr.a.OrderDetails.getSection();
            String eventName = params.getEventName();
            WasabiFoodPodEventRecorder.GeofenceValidation.Failure failure = (WasabiFoodPodEventRecorder.GeofenceValidation.Failure) params;
            c state = failure.getState();
            e logType = failure.getLogType();
            String value = failure.getErrorType().getValue();
            b bVar2 = new b(swid, (String) null, section, eventName, state, logType, failure.getDescription(), failure.getErrorDescription(), value, 2, (DefaultConstructorMarker) null);
            HashMap<String, String> map2 = new HashMap<>();
            appendCommonOrderData(map2, failure.getEntryPoint(), failure.getFacilityId(), failure.getOrderUuid(), failure.getOrderState(), failure.getPickupType());
            if (failure.getErrorType() == WasabiFoodPodEventRecorder.GeofenceValidationErrorType.NOT_IN_RANGE) {
                Double configuredRadiusMeters = failure.getConfiguredRadiusMeters();
                if (configuredRadiusMeters != null) {
                    map2.put(a.ConfiguredRadiusMeters.getKey(), String.valueOf(configuredRadiusMeters.doubleValue()));
                }
                Double distanceFromCenterMeters = failure.getDistanceFromCenterMeters();
                if (distanceFromCenterMeters != null) {
                    map2.put(a.DistanceFromCenterMeters.getKey(), String.valueOf(distanceFromCenterMeters.doubleValue()));
                }
            }
            pair = new Pair(bVar2, map2);
        }
        this.eventRecorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder
    public void pickupBarcodeExpire(@NotNull WasabiFoodPodEventRecorder.PickupBarcodeExpire params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof WasabiFoodPodEventRecorder.PickupBarcodeExpire.Begin)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = gr.a.OrderDetails.getSection();
        String eventName = params.getEventName();
        WasabiFoodPodEventRecorder.PickupBarcodeExpire.Begin begin = (WasabiFoodPodEventRecorder.PickupBarcodeExpire.Begin) params;
        b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap<String, String> map = new HashMap<>();
        appendCommonOrderData(map, begin.getEntryPoint(), begin.getFacilityId(), begin.getOrderUuid(), begin.getOrderState(), begin.getPickupType());
        map.put(a.PickupMaterialRequestId.getKey(), begin.getPickupMaterialRequestId());
        Pair pair = new Pair(bVar, map);
        this.eventRecorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder
    public void pickupMaterial(@NotNull WasabiFoodPodEventRecorder.PickupMaterial params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof WasabiFoodPodEventRecorder.PickupMaterial.Begin) {
            WasabiFoodPodEventRecorder.PickupMaterial.Begin begin = (WasabiFoodPodEventRecorder.PickupMaterial.Begin) params;
            b bVar = new b(getSwid(), (String) null, gr.a.OrderDetails.getSection(), params.getEventName(), begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap<String, String> map = new HashMap<>();
            appendCommonOrderData(map, begin.getEntryPoint(), begin.getFacilityId(), begin.getOrderUuid(), begin.getOrderState(), begin.getPickupType());
            map.put(a.PickupMaterialRequestId.getKey(), begin.getPickupMaterialRequestId());
            map.put(a.MaterialRequest.getKey(), begin.getMaterialRequest().getValue());
            pair = new Pair(bVar, map);
        } else if (params instanceof WasabiFoodPodEventRecorder.PickupMaterial.Success) {
            WasabiFoodPodEventRecorder.PickupMaterial.Success success = (WasabiFoodPodEventRecorder.PickupMaterial.Success) params;
            b bVar2 = new b(getSwid(), (String) null, gr.a.OrderDetails.getSection(), params.getEventName(), success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap<String, String> map2 = new HashMap<>();
            appendCommonOrderData(map2, success.getEntryPoint(), success.getFacilityId(), success.getOrderUuid(), success.getOrderState(), success.getPickupType());
            map2.put(a.PickupMaterialRequestId.getKey(), success.getPickupMaterialRequestId());
            map2.put(a.MaterialRequest.getKey(), success.getMaterialRequest().getValue());
            map2.put(a.ExpirationDate.getKey(), success.getExpirationDate());
            Integer ttlSeconds = success.getTtlSeconds();
            if (ttlSeconds != null) {
                map2.put(a.TtlSeconds.getKey(), String.valueOf(ttlSeconds.intValue()));
            }
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof WasabiFoodPodEventRecorder.PickupMaterial.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid = getSwid();
            String section = gr.a.OrderDetails.getSection();
            String eventName = params.getEventName();
            WasabiFoodPodEventRecorder.PickupMaterial.Failure failure = (WasabiFoodPodEventRecorder.PickupMaterial.Failure) params;
            c state = failure.getState();
            e logType = failure.getLogType();
            String value = failure.getErrorType().getValue();
            b bVar3 = new b(swid, (String) null, section, eventName, state, logType, failure.getDescription(), failure.getErrorDescription(), value, 2, (DefaultConstructorMarker) null);
            HashMap<String, String> map3 = new HashMap<>();
            appendCommonOrderData(map3, failure.getEntryPoint(), failure.getFacilityId(), failure.getOrderUuid(), failure.getOrderState(), failure.getPickupType());
            map3.put(a.PickupMaterialRequestId.getKey(), failure.getPickupMaterialRequestId());
            map3.put(a.MaterialRequest.getKey(), failure.getMaterialRequest().getValue());
            pair = new Pair(bVar3, map3);
        }
        this.eventRecorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
