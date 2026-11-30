package com.disney.wdpro.opp.dine.mvvm.wasabi.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0001;B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J5\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ9\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0017\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018JA\u0010\u001c\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010 \u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J7\u0010$\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0019\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0004¢\u0006\u0004\b$\u0010%J7\u0010(\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u001e¢\u0006\u0004\b(\u0010)J7\u0010+\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u001e¢\u0006\u0004\b+\u0010)J7\u0010-\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020,¢\u0006\u0004\b-\u0010.J?\u00101\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u000e¢\u0006\u0004\b1\u00102J7\u00103\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b3\u00104J?\u00107\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u00106\u001a\u0002052\u0006\u0010#\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010:¨\u0006<"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/analytics/WasabiAnalyticsHelper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "appVersionName", "<init>", "(Lcom/disney/wdpro/analytics/k;Ljava/lang/String;)V", WasabiAnalyticsHelper.KEY_ORDER_ID, "locationId", "facilityName", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "createWasabiContextMap", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, WasabiAnalyticsHelper.KEY_ITEM_COUNT, WasabiAnalyticsHelper.KEY_ARRIVAL_WINDOW_START, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "trackActionAvOrderPlaced", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", WasabiAnalyticsHelper.KEY_ENTRY_POINT, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, WasabiAnalyticsHelper.KEY_GEOFENCE_ENABLED, "trackActionAvImHereTapped", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", WasabiAnalyticsHelper.KEY_RESULT, WasabiAnalyticsHelper.KEY_ORDER_STATE, WasabiAnalyticsHelper.KEY_ERROR_TIER, "trackActionAvGeofenceEvaluated", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "timeFromPlacementSeconds", "trackActionAvBeingPreparedEntered", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvPodReadinessResult;", WasabiAnalyticsHelper.KEY_TRIGGER, "trackActionAvPodReadinessResult", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvPodReadinessResult;Ljava/lang/String;)V", WasabiAnalyticsHelper.KEY_RENDER_SEQUENCE, "timeFromBeingPreparedSeconds", "trackActionAvBarcodeRendered", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJ)V", "ttlDurationSeconds", "trackActionAvBarcodeTtlExpired", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvBarcodeRefreshResult;", "trackActionAvBarcodeRefreshResult", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvBarcodeRefreshResult;)V", WasabiAnalyticsHelper.KEY_TOTAL_RENDERS, WasabiAnalyticsHelper.KEY_TOTAL_READINESS_RETRIES, "trackActionAvPickupCompleted", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JII)V", "trackActionAvCancelInitiated", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvErrorScreenType;", WasabiAnalyticsHelper.KEY_SCREEN_TYPE, "trackActionAvErrorScreenShown", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvErrorScreenType;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/analytics/k;", "Ljava/lang/String;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWasabiAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WasabiAnalyticsHelper.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/analytics/WasabiAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,336:1\n1#2:337\n*E\n"})
public final class WasabiAnalyticsHelper {

    @NotNull
    public static final String ACTION_AV_BARCODE_REFRESH_RESULT = "av_barcode_refresh_result";

    @NotNull
    public static final String ACTION_AV_BARCODE_RENDERED = "av_barcode_rendered";

    @NotNull
    public static final String ACTION_AV_BARCODE_TTL_EXPIRED = "av_barcode_ttl_expired";

    @NotNull
    public static final String ACTION_AV_BEING_PREPARED_ENTERED = "av_being_prepared_entered";

    @NotNull
    public static final String ACTION_AV_CANCEL_INITIATED = "av_cancel_initiated";

    @NotNull
    public static final String ACTION_AV_ERROR_SCREEN_SHOWN = "av_error_screen_shown";

    @NotNull
    public static final String ACTION_AV_GEOFENCE_EVALUATED = "av_geofence_evaluated";

    @NotNull
    public static final String ACTION_AV_IM_HERE_TAPPED = "av_im_here_tapped";

    @NotNull
    public static final String ACTION_AV_ORDER_PLACED = "av_order_placed";

    @NotNull
    public static final String ACTION_AV_PICKUP_COMPLETED = "av_pickup_completed";

    @NotNull
    public static final String ACTION_AV_POD_READINESS_RESULT = "av_pod_readiness_result";

    @NotNull
    public static final String KEY_APP_VERSION = "appVersion";

    @NotNull
    public static final String KEY_ARRIVAL_WINDOW_START = "arrivalWindowStart";

    @NotNull
    public static final String KEY_ENTRY_POINT = "entryPoint";

    @NotNull
    public static final String KEY_ERROR_TIER = "errorTier";

    @NotNull
    public static final String KEY_GEOFENCE_ENABLED = "geofenceEnabled";

    @NotNull
    public static final String KEY_ITEM_COUNT = "itemCount";

    @NotNull
    public static final String KEY_ONE_SOURCE_ID = "onesourceid";

    @NotNull
    public static final String KEY_ORDER_ID = "orderId";

    @NotNull
    public static final String KEY_ORDER_STATE = "orderState";

    @NotNull
    public static final String KEY_PICKUP_TYPE = "pickupType";

    @NotNull
    public static final String KEY_PLATFORM = "platform";

    @NotNull
    public static final String KEY_RENDER_SEQUENCE = "renderSequence";

    @NotNull
    public static final String KEY_RESULT = "result";

    @NotNull
    public static final String KEY_SCREEN_TYPE = "screenType";

    @NotNull
    public static final String KEY_TIME_FROM_BEING_PREPARED_SECONDS = "timeFromBeingPrepared";

    @NotNull
    public static final String KEY_TIME_FROM_PLACEMENT_SECONDS = "timeFromPlacement";

    @NotNull
    public static final String KEY_TOTAL_READINESS_RETRIES = "totalReadinessRetries";

    @NotNull
    public static final String KEY_TOTAL_RENDERS = "totalRenders";

    @NotNull
    public static final String KEY_TRIGGER = "trigger";

    @NotNull
    public static final String KEY_TTL_DURATION_SECONDS = "ttlDuration";

    @NotNull
    public static final String PAGE_DETAIL_NAME_KEY = "page.detailname";

    @NotNull
    public static final String PICKUP_TYPE_VENDING = "vending";

    @NotNull
    public static final String PLATFORM_ANDROID = "Android";

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final String appVersionName;
    public static final int $stable = 8;

    @Inject
    public WasabiAnalyticsHelper(@NotNull k kVar, @Named("MobileOrderCurrentAppVersionName") @NotNull String str) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(str, "appVersionName");
        this.analyticsHelper = kVar;
        this.appVersionName = str;
    }

    private final Map<String, String> createWasabiContextMap(String orderId, String locationId, String facilityName) {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNullExpressionValue(mapR, "getDefaultContext(...)");
        Map<String, String> mutableMap = MapsKt.toMutableMap(mapR);
        mutableMap.put(KEY_ORDER_ID, orderId);
        mutableMap.put(KEY_ONE_SOURCE_ID, y.e(locationId));
        mutableMap.put(KEY_PLATFORM, PLATFORM_ANDROID);
        mutableMap.put(KEY_APP_VERSION, this.appVersionName);
        mutableMap.put(KEY_PICKUP_TYPE, PICKUP_TYPE_VENDING);
        if (facilityName != null) {
            mutableMap.put(PAGE_DETAIL_NAME_KEY, facilityName);
        }
        return mutableMap;
    }

    public final void trackActionAvBarcodeRefreshResult(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, int renderSequence, @NotNull WasabiFoodPodAnalyticsUseCase.AvBarcodeRefreshResult result) {
        Intrinsics.checkNotNullParameter(orderId, KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(result, KEY_RESULT);
        Map<String, String> mapCreateWasabiContextMap = createWasabiContextMap(orderId, locationId, facilityName);
        mapCreateWasabiContextMap.put(KEY_RENDER_SEQUENCE, String.valueOf(renderSequence));
        mapCreateWasabiContextMap.put(KEY_RESULT, result.getValue());
        this.analyticsHelper.b(ACTION_AV_BARCODE_REFRESH_RESULT, mapCreateWasabiContextMap);
    }

    public final void trackActionAvBarcodeRendered(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, int renderSequence, long timeFromBeingPreparedSeconds) {
        Intrinsics.checkNotNullParameter(orderId, KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Map<String, String> mapCreateWasabiContextMap = createWasabiContextMap(orderId, locationId, facilityName);
        mapCreateWasabiContextMap.put(KEY_RENDER_SEQUENCE, String.valueOf(renderSequence));
        mapCreateWasabiContextMap.put(KEY_TIME_FROM_BEING_PREPARED_SECONDS, String.valueOf(timeFromBeingPreparedSeconds));
        this.analyticsHelper.b(ACTION_AV_BARCODE_RENDERED, mapCreateWasabiContextMap);
    }

    public final void trackActionAvBarcodeTtlExpired(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, int renderSequence, long ttlDurationSeconds) {
        Intrinsics.checkNotNullParameter(orderId, KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Map<String, String> mapCreateWasabiContextMap = createWasabiContextMap(orderId, locationId, facilityName);
        mapCreateWasabiContextMap.put(KEY_RENDER_SEQUENCE, String.valueOf(renderSequence));
        mapCreateWasabiContextMap.put(KEY_TTL_DURATION_SECONDS, String.valueOf(ttlDurationSeconds));
        this.analyticsHelper.b(ACTION_AV_BARCODE_TTL_EXPIRED, mapCreateWasabiContextMap);
    }

    public final void trackActionAvBeingPreparedEntered(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, long timeFromPlacementSeconds) {
        Intrinsics.checkNotNullParameter(orderId, KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Map<String, String> mapCreateWasabiContextMap = createWasabiContextMap(orderId, locationId, facilityName);
        mapCreateWasabiContextMap.put(KEY_TIME_FROM_PLACEMENT_SECONDS, String.valueOf(timeFromPlacementSeconds));
        this.analyticsHelper.b(ACTION_AV_BEING_PREPARED_ENTERED, mapCreateWasabiContextMap);
    }

    public final void trackActionAvCancelInitiated(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, @NotNull String orderState, long timeFromPlacementSeconds) {
        Intrinsics.checkNotNullParameter(orderId, KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(orderState, KEY_ORDER_STATE);
        Map<String, String> mapCreateWasabiContextMap = createWasabiContextMap(orderId, locationId, facilityName);
        mapCreateWasabiContextMap.put(KEY_ORDER_STATE, orderState);
        mapCreateWasabiContextMap.put(KEY_TIME_FROM_PLACEMENT_SECONDS, String.valueOf(timeFromPlacementSeconds));
        this.analyticsHelper.b(ACTION_AV_CANCEL_INITIATED, mapCreateWasabiContextMap);
    }

    public final void trackActionAvErrorScreenShown(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, @NotNull WasabiFoodPodAnalyticsUseCase.AvErrorScreenType screenType, @NotNull String trigger, @NotNull String orderState) {
        Intrinsics.checkNotNullParameter(orderId, KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(screenType, KEY_SCREEN_TYPE);
        Intrinsics.checkNotNullParameter(trigger, KEY_TRIGGER);
        Intrinsics.checkNotNullParameter(orderState, KEY_ORDER_STATE);
        Map<String, String> mapCreateWasabiContextMap = createWasabiContextMap(orderId, locationId, facilityName);
        mapCreateWasabiContextMap.put(KEY_SCREEN_TYPE, screenType.getValue());
        mapCreateWasabiContextMap.put(KEY_TRIGGER, trigger);
        mapCreateWasabiContextMap.put(KEY_ORDER_STATE, orderState);
        this.analyticsHelper.b(ACTION_AV_ERROR_SCREEN_SHOWN, mapCreateWasabiContextMap);
    }

    public final void trackActionAvGeofenceEvaluated(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, @NotNull String result, @NotNull String orderState, @Nullable String errorTier) {
        Intrinsics.checkNotNullParameter(orderId, KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(result, KEY_RESULT);
        Intrinsics.checkNotNullParameter(orderState, KEY_ORDER_STATE);
        Map<String, String> mapCreateWasabiContextMap = createWasabiContextMap(orderId, locationId, facilityName);
        mapCreateWasabiContextMap.put(KEY_RESULT, result);
        mapCreateWasabiContextMap.put(KEY_ORDER_STATE, orderState);
        if (errorTier != null) {
            mapCreateWasabiContextMap.put(KEY_ERROR_TIER, errorTier);
        }
        this.analyticsHelper.b(ACTION_AV_GEOFENCE_EVALUATED, mapCreateWasabiContextMap);
    }

    public final void trackActionAvImHereTapped(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, @NotNull String entryPoint, boolean geofenceEnabled) {
        Intrinsics.checkNotNullParameter(orderId, KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(entryPoint, KEY_ENTRY_POINT);
        Map<String, String> mapCreateWasabiContextMap = createWasabiContextMap(orderId, locationId, facilityName);
        mapCreateWasabiContextMap.put(KEY_ENTRY_POINT, entryPoint);
        mapCreateWasabiContextMap.put(KEY_GEOFENCE_ENABLED, String.valueOf(geofenceEnabled ? 1 : 0));
        this.analyticsHelper.b(ACTION_AV_IM_HERE_TAPPED, mapCreateWasabiContextMap);
    }

    public final void trackActionAvOrderPlaced(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, int itemCount, @Nullable String arrivalWindowStart) {
        Intrinsics.checkNotNullParameter(orderId, KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Map<String, String> mapCreateWasabiContextMap = createWasabiContextMap(orderId, locationId, facilityName);
        mapCreateWasabiContextMap.put(KEY_ITEM_COUNT, String.valueOf(itemCount));
        if (arrivalWindowStart != null) {
            mapCreateWasabiContextMap.put(KEY_ARRIVAL_WINDOW_START, arrivalWindowStart);
        }
        this.analyticsHelper.b(ACTION_AV_ORDER_PLACED, mapCreateWasabiContextMap);
    }

    public final void trackActionAvPickupCompleted(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, long timeFromBeingPreparedSeconds, int totalRenders, int totalReadinessRetries) {
        Intrinsics.checkNotNullParameter(orderId, KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Map<String, String> mapCreateWasabiContextMap = createWasabiContextMap(orderId, locationId, facilityName);
        mapCreateWasabiContextMap.put(KEY_TIME_FROM_BEING_PREPARED_SECONDS, String.valueOf(timeFromBeingPreparedSeconds));
        mapCreateWasabiContextMap.put(KEY_TOTAL_RENDERS, String.valueOf(totalRenders));
        mapCreateWasabiContextMap.put(KEY_TOTAL_READINESS_RETRIES, String.valueOf(totalReadinessRetries));
        this.analyticsHelper.b(ACTION_AV_PICKUP_COMPLETED, mapCreateWasabiContextMap);
    }

    public final void trackActionAvPodReadinessResult(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, @NotNull WasabiFoodPodAnalyticsUseCase.AvPodReadinessResult result, @NotNull String trigger) {
        Intrinsics.checkNotNullParameter(orderId, KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(result, KEY_RESULT);
        Intrinsics.checkNotNullParameter(trigger, KEY_TRIGGER);
        Map<String, String> mapCreateWasabiContextMap = createWasabiContextMap(orderId, locationId, facilityName);
        mapCreateWasabiContextMap.put(KEY_RESULT, result.getValue());
        mapCreateWasabiContextMap.put(KEY_TRIGGER, trigger);
        this.analyticsHelper.b(ACTION_AV_POD_READINESS_RESULT, mapCreateWasabiContextMap);
    }
}
