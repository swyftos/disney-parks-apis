package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.PickupMaterialError;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xq.c;
import xq.e;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u0013\u001a\u00020\u00142\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¢\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0016J)\u0010\u0019\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J\u0018\u0010\u001d\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J\u0018\u0010\"\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J\u0018\u0010#\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0016J\u0018\u0010$\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0016JC\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0002\u0010,J\b\u0010-\u001a\u00020\u0012H\u0002J\u0010\u0010.\u001a\u00020/2\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u00100\u001a\u00020/2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u00101\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodRecordEventUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodRecordEventUseCase;", "wasabiFoodPodEventRecorder", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder;", "<init>", "(Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder;)V", "currentPickupMaterialRequestId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isFirstFetch", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, WasabiAnalyticsHelper.KEY_ORDER_STATE, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Ljava/lang/Integer;", WasabiAnalyticsHelper.KEY_PICKUP_TYPE, WasabiAnalyticsHelper.KEY_ENTRY_POINT, "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "currentOrderVnId", "currentMaterialRequestSnapshot", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$MaterialRequest;", "initialize", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "(Ljava/lang/Integer;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;)V", "onPickupMaterialStarted", "locationId", "orderVnId", "onPickupMaterialSucceeded", "expirationDate", "ttlSeconds", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "onPickupMaterialFailed", "error", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;", "throwable", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onPickupBarcodeExpired", "onGeofenceValidationStarted", "onGeofenceValidationSucceeded", "onGeofenceValidationFailed", "errorType", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidationErrorType;", "errorDescription", "configuredRadiusMeters", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "distanceFromCenterMeters", "(Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidationErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V", "currentMaterialRequest", "mapToErrorType", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$PickupMaterialErrorType;", "mapPickupMaterialError", "generatePickupMaterialRequestId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WasabiFoodPodRecordEventUseCaseImpl implements WasabiFoodPodRecordEventUseCase {
    public static final int $stable = 8;

    @NotNull
    private WasabiFoodPodEventRecorder.MaterialRequest currentMaterialRequestSnapshot;

    @NotNull
    private String currentOrderVnId;

    @NotNull
    private String currentPickupMaterialRequestId;

    @NotNull
    private MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint;
    private boolean isFirstFetch;

    @Nullable
    private Integer orderState;

    @Nullable
    private String pickupType;

    @NotNull
    private final WasabiFoodPodEventRecorder wasabiFoodPodEventRecorder;

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PickupMaterialError.values().length];
            try {
                iArr[PickupMaterialError.INVENTORY_INSUFFICIENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PickupMaterialError.POD_MAINTENANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PickupMaterialError.POD_UNAVAILABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PickupMaterialError.UPSTREAM_UNAVAILABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PickupMaterialError.DEPENDENCY_UNAVAILABLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PickupMaterialError.OTHER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public WasabiFoodPodRecordEventUseCaseImpl(@NotNull WasabiFoodPodEventRecorder wasabiFoodPodEventRecorder) {
        Intrinsics.checkNotNullParameter(wasabiFoodPodEventRecorder, "wasabiFoodPodEventRecorder");
        this.wasabiFoodPodEventRecorder = wasabiFoodPodEventRecorder;
        this.currentPickupMaterialRequestId = generatePickupMaterialRequestId();
        this.isFirstFetch = true;
        this.entryPoint = MobileOrderOrderDetailEventRecorder.EntryPoint.Unknown;
        this.currentOrderVnId = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        this.currentMaterialRequestSnapshot = WasabiFoodPodEventRecorder.MaterialRequest.INITIAL;
    }

    private final WasabiFoodPodEventRecorder.MaterialRequest currentMaterialRequest() {
        return this.isFirstFetch ? WasabiFoodPodEventRecorder.MaterialRequest.INITIAL : WasabiFoodPodEventRecorder.MaterialRequest.REFRESH;
    }

    private final String generatePickupMaterialRequestId() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final WasabiFoodPodEventRecorder.PickupMaterialErrorType mapPickupMaterialError(PickupMaterialError error) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[error.ordinal()]) {
            case 1:
                return WasabiFoodPodEventRecorder.PickupMaterialErrorType.INVENTORY_INSUFFICIENT;
            case 2:
                return WasabiFoodPodEventRecorder.PickupMaterialErrorType.POD_MAINTENANCE;
            case OppVnInitErrorType.VN_CORE_MODULE_ERROR /* 3 */:
                return WasabiFoodPodEventRecorder.PickupMaterialErrorType.POD_UNAVAILABLE;
            case 4:
                return WasabiFoodPodEventRecorder.PickupMaterialErrorType.POD_UNAVAILABLE;
            case OppVnInitErrorType.VN_FM_MODULE_ERROR /* 5 */:
                return WasabiFoodPodEventRecorder.PickupMaterialErrorType.DEPENDENCY_UNAVAILABLE;
            case OppVnInitErrorType.JWT_TOKEN /* 6 */:
                return WasabiFoodPodEventRecorder.PickupMaterialErrorType.SERVICE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final WasabiFoodPodEventRecorder.PickupMaterialErrorType mapToErrorType(Throwable throwable) {
        return throwable instanceof FoodPodPickupMaterialException ? mapPickupMaterialError(((FoodPodPickupMaterialException) throwable).getIssueError()) : WasabiFoodPodEventRecorder.PickupMaterialErrorType.SERVICE;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodRecordEventUseCase
    public void initialize(@Nullable Integer orderState, @Nullable String pickupType, @NotNull MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint) {
        Intrinsics.checkNotNullParameter(entryPoint, WasabiAnalyticsHelper.KEY_ENTRY_POINT);
        this.orderState = orderState;
        this.pickupType = pickupType;
        this.entryPoint = entryPoint;
        this.isFirstFetch = true;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodRecordEventUseCase
    public void onGeofenceValidationFailed(@NotNull WasabiFoodPodEventRecorder.GeofenceValidationErrorType errorType, @Nullable String errorDescription, @NotNull String locationId, @NotNull String orderVnId, @Nullable Double configuredRadiusMeters, @Nullable Double distanceFromCenterMeters) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(orderVnId, "orderVnId");
        this.wasabiFoodPodEventRecorder.geofenceValidation(new WasabiFoodPodEventRecorder.GeofenceValidation.Failure((c) null, (e) null, this.entryPoint, locationId, orderVnId, this.orderState, this.pickupType, errorType, errorDescription, configuredRadiusMeters, distanceFromCenterMeters, (String) null, 2051, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodRecordEventUseCase
    public void onGeofenceValidationStarted(@NotNull String locationId, @NotNull String orderVnId) {
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(orderVnId, "orderVnId");
        this.wasabiFoodPodEventRecorder.geofenceValidation(new WasabiFoodPodEventRecorder.GeofenceValidation.Begin((c) null, (e) null, this.entryPoint, locationId, orderVnId, this.orderState, this.pickupType, 3, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodRecordEventUseCase
    public void onGeofenceValidationSucceeded(@NotNull String locationId, @NotNull String orderVnId) {
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(orderVnId, "orderVnId");
        this.wasabiFoodPodEventRecorder.geofenceValidation(new WasabiFoodPodEventRecorder.GeofenceValidation.Success((c) null, (e) null, this.entryPoint, locationId, orderVnId, this.orderState, this.pickupType, 3, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodRecordEventUseCase
    public void onPickupBarcodeExpired(@NotNull String orderVnId, @NotNull String locationId) {
        Intrinsics.checkNotNullParameter(orderVnId, "orderVnId");
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        this.wasabiFoodPodEventRecorder.pickupBarcodeExpire(new WasabiFoodPodEventRecorder.PickupBarcodeExpire.Begin((c) null, (e) null, this.entryPoint, locationId, orderVnId, this.orderState, this.pickupType, this.currentPickupMaterialRequestId, 3, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodRecordEventUseCase
    public void onPickupMaterialFailed(@NotNull PickupMaterialError error, @NotNull String locationId) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        this.wasabiFoodPodEventRecorder.pickupMaterial(new WasabiFoodPodEventRecorder.PickupMaterial.Failure((c) null, (e) null, this.entryPoint, locationId, this.currentOrderVnId, this.orderState, this.pickupType, this.currentPickupMaterialRequestId, this.currentMaterialRequestSnapshot, mapPickupMaterialError(error), error.name(), (String) null, 2051, (DefaultConstructorMarker) null));
        this.isFirstFetch = false;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodRecordEventUseCase
    public void onPickupMaterialStarted(@NotNull String locationId, @NotNull String orderVnId) {
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(orderVnId, "orderVnId");
        this.currentPickupMaterialRequestId = generatePickupMaterialRequestId();
        this.currentOrderVnId = orderVnId;
        this.currentMaterialRequestSnapshot = currentMaterialRequest();
        this.wasabiFoodPodEventRecorder.pickupMaterial(new WasabiFoodPodEventRecorder.PickupMaterial.Begin((c) null, (e) null, this.entryPoint, locationId, orderVnId, this.orderState, this.pickupType, this.currentPickupMaterialRequestId, this.currentMaterialRequestSnapshot, 3, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodRecordEventUseCase
    public void onPickupMaterialSucceeded(@Nullable String expirationDate, @Nullable Integer ttlSeconds, @NotNull String locationId) {
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        this.wasabiFoodPodEventRecorder.pickupMaterial(new WasabiFoodPodEventRecorder.PickupMaterial.Success((c) null, (e) null, this.entryPoint, locationId, this.currentOrderVnId, this.orderState, this.pickupType, this.currentPickupMaterialRequestId, this.currentMaterialRequestSnapshot, expirationDate == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : expirationDate, ttlSeconds, 3, (DefaultConstructorMarker) null));
        this.isFirstFetch = false;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodRecordEventUseCase
    public void onPickupMaterialFailed(@NotNull Throwable throwable, @NotNull String locationId) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        this.wasabiFoodPodEventRecorder.pickupMaterial(new WasabiFoodPodEventRecorder.PickupMaterial.Failure((c) null, (e) null, this.entryPoint, locationId, this.currentOrderVnId, this.orderState, this.pickupType, this.currentPickupMaterialRequestId, this.currentMaterialRequestSnapshot, mapToErrorType(throwable), throwable.getMessage(), z.a(throwable), 3, (DefaultConstructorMarker) null));
        this.isFirstFetch = false;
    }
}
