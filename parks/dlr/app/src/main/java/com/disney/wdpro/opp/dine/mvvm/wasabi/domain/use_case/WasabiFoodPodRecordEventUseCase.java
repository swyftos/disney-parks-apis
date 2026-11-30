package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case;

import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.wasabi.WasabiFoodPodEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.model.PickupMaterialError;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J)\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH&¢\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H&J)\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u0007H&¢\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u0007H&J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u0007H&J\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H&J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H&J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H&JG\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fH&¢\u0006\u0002\u0010!ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\"À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodRecordEventUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "initialize", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, WasabiAnalyticsHelper.KEY_ORDER_STATE, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, WasabiAnalyticsHelper.KEY_PICKUP_TYPE, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, WasabiAnalyticsHelper.KEY_ENTRY_POINT, "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;)V", "onPickupMaterialStarted", "locationId", "orderVnId", "onPickupMaterialSucceeded", "expirationDate", "ttlSeconds", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "onPickupMaterialFailed", "error", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/model/PickupMaterialError;", "throwable", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onPickupBarcodeExpired", "onGeofenceValidationStarted", "onGeofenceValidationSucceeded", "onGeofenceValidationFailed", "errorType", "Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidationErrorType;", "errorDescription", "configuredRadiusMeters", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "distanceFromCenterMeters", "(Lcom/disney/wdpro/opp/dine/monitoring/wasabi/WasabiFoodPodEventRecorder$GeofenceValidationErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface WasabiFoodPodRecordEventUseCase {
    static /* synthetic */ void onGeofenceValidationFailed$default(WasabiFoodPodRecordEventUseCase wasabiFoodPodRecordEventUseCase, WasabiFoodPodEventRecorder.GeofenceValidationErrorType geofenceValidationErrorType, String str, String str2, String str3, Double d, Double d2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onGeofenceValidationFailed");
        }
        if ((i & 16) != 0) {
            d = null;
        }
        if ((i & 32) != 0) {
            d2 = null;
        }
        wasabiFoodPodRecordEventUseCase.onGeofenceValidationFailed(geofenceValidationErrorType, str, str2, str3, d, d2);
    }

    void initialize(@Nullable Integer orderState, @Nullable String pickupType, @NotNull MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint);

    void onGeofenceValidationFailed(@NotNull WasabiFoodPodEventRecorder.GeofenceValidationErrorType errorType, @Nullable String errorDescription, @NotNull String locationId, @NotNull String orderVnId, @Nullable Double configuredRadiusMeters, @Nullable Double distanceFromCenterMeters);

    void onGeofenceValidationStarted(@NotNull String locationId, @NotNull String orderVnId);

    void onGeofenceValidationSucceeded(@NotNull String locationId, @NotNull String orderVnId);

    void onPickupBarcodeExpired(@NotNull String orderVnId, @NotNull String locationId);

    void onPickupMaterialFailed(@NotNull PickupMaterialError error, @NotNull String locationId);

    void onPickupMaterialFailed(@NotNull Throwable throwable, @NotNull String locationId);

    void onPickupMaterialStarted(@NotNull String locationId, @NotNull String orderVnId);

    void onPickupMaterialSucceeded(@Nullable String expirationDate, @Nullable Integer ttlSeconds, @NotNull String locationId);
}
