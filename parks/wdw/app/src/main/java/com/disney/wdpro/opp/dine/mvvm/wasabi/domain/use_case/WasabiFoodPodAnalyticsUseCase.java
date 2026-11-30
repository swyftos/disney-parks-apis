package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0005()*+,J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&J4\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H&J2\u0010\u000e\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011H&J<\u0010\u0012\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006H&J*\u0010\u0017\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0018\u001a\u00020\u0019H&J2\u0010\u001a\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH&J\"\u0010\u001e\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J*\u0010\u001f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010 \u001a\u00020\u0019H&J*\u0010!\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\"H&J\"\u0010#\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J2\u0010$\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0019H&J:\u0010%\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010&\u001a\u00020'2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\fH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006-À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "initialize", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "trackStateRedeem", "facilityName", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "facilityOneSourceId", "trackActionAvOrderPlaced", WasabiAnalyticsHelper.KEY_ORDER_ID, "locationId", WasabiAnalyticsHelper.KEY_ITEM_COUNT, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, WasabiAnalyticsHelper.KEY_ARRIVAL_WINDOW_START, "trackActionAvImHereTapped", WasabiAnalyticsHelper.KEY_ENTRY_POINT, WasabiAnalyticsHelper.KEY_GEOFENCE_ENABLED, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "trackActionAvGeofenceEvaluated", WasabiAnalyticsHelper.KEY_RESULT, "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvGeofenceResult;", WasabiAnalyticsHelper.KEY_ORDER_STATE, WasabiAnalyticsHelper.KEY_ERROR_TIER, "trackActionAvBeingPreparedEntered", "timeFromPlacementSeconds", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "trackActionAvPodReadinessResult", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvPodReadinessResult;", WasabiAnalyticsHelper.KEY_TRIGGER, "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvTrigger;", "trackActionAvBarcodeRendered", "trackActionAvBarcodeTtlExpired", "ttlDurationSeconds", "trackActionAvBarcodeRefreshResult", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvBarcodeRefreshResult;", "trackActionAvPickupCompleted", "trackActionAvCancelInitiated", "trackActionAvErrorScreenShown", WasabiAnalyticsHelper.KEY_SCREEN_TYPE, "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvErrorScreenType;", "AvTrigger", "AvGeofenceResult", "AvPodReadinessResult", "AvBarcodeRefreshResult", "AvErrorScreenType", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface WasabiFoodPodAnalyticsUseCase {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvBarcodeRefreshResult;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "value", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "SUCCESS", "DENIED_INVENTORY", "DENIED_MAINTENANCE", "DENIED_OFFLINE", "NETWORK_ERROR", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum AvBarcodeRefreshResult {
        SUCCESS("success"),
        DENIED_INVENTORY("denied_inventory"),
        DENIED_MAINTENANCE("denied_maintenance"),
        DENIED_OFFLINE("denied_offline"),
        NETWORK_ERROR("network_error");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        AvBarcodeRefreshResult(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<AvBarcodeRefreshResult> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvErrorScreenType;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "value", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "LOW_INVENTORY", "POD_MAINTENANCE", "POD_OFFLINE", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum AvErrorScreenType {
        LOW_INVENTORY("low_inventory"),
        POD_MAINTENANCE("pod_maintenance"),
        POD_OFFLINE("pod_offline");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        AvErrorScreenType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<AvErrorScreenType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvGeofenceResult;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "value", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PASS", "DENIED_OUTSIDE", "DENIED_LOCATION_OFF", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum AvGeofenceResult {
        PASS("pass"),
        DENIED_OUTSIDE("denied_outside"),
        DENIED_LOCATION_OFF("denied_location_off");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        AvGeofenceResult(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<AvGeofenceResult> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvPodReadinessResult;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "value", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ALLOW", "LOW_INVENTORY", "POD_MAINTENANCE", "POD_OFFLINE", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum AvPodReadinessResult {
        ALLOW("allow"),
        LOW_INVENTORY("low_inventory"),
        POD_MAINTENANCE("pod_maintenance"),
        POD_OFFLINE("pod_offline");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        AvPodReadinessResult(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<AvPodReadinessResult> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvTrigger;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "value", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "INITIAL", "TTL_REFRESH", "RETRY", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum AvTrigger {
        INITIAL("initial"),
        TTL_REFRESH("ttl_refresh"),
        RETRY("retry");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        AvTrigger(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<AvTrigger> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    void initialize();

    void trackActionAvBarcodeRefreshResult(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, @NotNull AvBarcodeRefreshResult result);

    void trackActionAvBarcodeRendered(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName);

    void trackActionAvBarcodeTtlExpired(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, long ttlDurationSeconds);

    void trackActionAvBeingPreparedEntered(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, long timeFromPlacementSeconds);

    void trackActionAvCancelInitiated(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, int orderState, long timeFromPlacementSeconds);

    void trackActionAvErrorScreenShown(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, @NotNull AvErrorScreenType screenType, @NotNull AvTrigger trigger, int orderState);

    void trackActionAvGeofenceEvaluated(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, @NotNull AvGeofenceResult result, int orderState, @Nullable String errorTier);

    void trackActionAvImHereTapped(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, @NotNull String entryPoint, boolean geofenceEnabled);

    void trackActionAvOrderPlaced(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, int itemCount, @Nullable String arrivalWindowStart);

    void trackActionAvPickupCompleted(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName);

    void trackActionAvPodReadinessResult(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, @NotNull AvPodReadinessResult result, @NotNull AvTrigger trigger);

    void trackStateRedeem(@NotNull String facilityName, @NotNull String facilityOneSourceId);
}
