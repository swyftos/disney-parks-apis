package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.monitoring.utils.NrMonitoringExtKt;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 L2\u00020\u0001:\u0001LB)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ;\u0010\"\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\"\u0010#J9\u0010'\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0006\u0010$\u001a\u00020\f2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(JC\u0010-\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u001f2\b\u0010,\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b-\u0010.J1\u00100\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0006\u0010/\u001a\u00020\u0010H\u0016¢\u0006\u0004\b0\u00101J9\u00105\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0006\u0010*\u001a\u0002022\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J)\u00107\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b7\u00108J1\u0010:\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0006\u00109\u001a\u00020\u0010H\u0016¢\u0006\u0004\b:\u00101J1\u0010<\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0006\u0010*\u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=J)\u0010>\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b>\u00108J9\u0010?\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0006\u0010+\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020\u0010H\u0016¢\u0006\u0004\b?\u0010@JA\u0010C\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0006\u0010B\u001a\u00020A2\u0006\u00104\u001a\u0002032\u0006\u0010+\u001a\u00020\u001fH\u0016¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010ER\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010FR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010GR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010HR\u0016\u0010I\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010K\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010J¨\u0006M"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase;", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "oppAnalyticsHelper", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/analytics/WasabiAnalyticsHelper;", "wasabiAnalyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/analytics/WasabiAnalyticsHelper;Lcom/disney/wdpro/commons/x;Landroid/content/Context;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, WasabiAnalyticsHelper.KEY_ORDER_ID, "beingPreparedKey", "(Ljava/lang/String;)Ljava/lang/String;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getBeingPreparedTimestampMs", "(Ljava/lang/String;)Ljava/lang/Long;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "removeBeingPreparedTimestamp", "(Ljava/lang/String;)V", "computeTimeFromBeingPreparedSeconds", "(Ljava/lang/String;)J", "initialize", "()V", "facilityName", "facilityOneSourceId", "trackStateRedeem", "(Ljava/lang/String;Ljava/lang/String;)V", "locationId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, WasabiAnalyticsHelper.KEY_ITEM_COUNT, WasabiAnalyticsHelper.KEY_ARRIVAL_WINDOW_START, "trackActionAvOrderPlaced", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", WasabiAnalyticsHelper.KEY_ENTRY_POINT, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, WasabiAnalyticsHelper.KEY_GEOFENCE_ENABLED, "trackActionAvImHereTapped", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvGeofenceResult;", WasabiAnalyticsHelper.KEY_RESULT, WasabiAnalyticsHelper.KEY_ORDER_STATE, WasabiAnalyticsHelper.KEY_ERROR_TIER, "trackActionAvGeofenceEvaluated", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvGeofenceResult;ILjava/lang/String;)V", "timeFromPlacementSeconds", "trackActionAvBeingPreparedEntered", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvPodReadinessResult;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvTrigger;", WasabiAnalyticsHelper.KEY_TRIGGER, "trackActionAvPodReadinessResult", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvPodReadinessResult;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvTrigger;)V", "trackActionAvBarcodeRendered", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "ttlDurationSeconds", "trackActionAvBarcodeTtlExpired", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvBarcodeRefreshResult;", "trackActionAvBarcodeRefreshResult", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvBarcodeRefreshResult;)V", "trackActionAvPickupCompleted", "trackActionAvCancelInitiated", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJ)V", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvErrorScreenType;", WasabiAnalyticsHelper.KEY_SCREEN_TYPE, "trackActionAvErrorScreenShown", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvErrorScreenType;Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCase$AvTrigger;I)V", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "Lcom/disney/wdpro/opp/dine/mvvm/wasabi/analytics/WasabiAnalyticsHelper;", "Lcom/disney/wdpro/commons/x;", "Landroid/content/Context;", WasabiAnalyticsHelper.KEY_RENDER_SEQUENCE, "I", "readinessRetryCount", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class WasabiFoodPodAnalyticsUseCaseImpl implements WasabiFoodPodAnalyticsUseCase {

    @Deprecated
    @NotNull
    public static final String BEING_PREPARED_KEY_PREFIX = "wasabi_being_prepared_ts_";

    @Deprecated
    public static final long NO_TIMESTAMP = -1;

    @NotNull
    private static final String TAG = "WasabiFoodPodAnalyticsUseCase";

    @Deprecated
    @NotNull
    public static final String WASABI_ANALYTICS_PREFS = "wasabi_analytics";

    @NotNull
    private final Context context;

    @NotNull
    private final OppAnalyticsHelper oppAnalyticsHelper;
    private int readinessRetryCount;
    private int renderSequence;

    @NotNull
    private final x time;

    @NotNull
    private final WasabiAnalyticsHelper wasabiAnalyticsHelper;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/domain/use_case/WasabiFoodPodAnalyticsUseCaseImpl$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "TAG", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "WASABI_ANALYTICS_PREFS", "BEING_PREPARED_KEY_PREFIX", "NO_TIMESTAMP", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Inject
    public WasabiFoodPodAnalyticsUseCaseImpl(@NotNull OppAnalyticsHelper oppAnalyticsHelper, @NotNull WasabiAnalyticsHelper wasabiAnalyticsHelper, @NotNull x xVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(oppAnalyticsHelper, "oppAnalyticsHelper");
        Intrinsics.checkNotNullParameter(wasabiAnalyticsHelper, "wasabiAnalyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(context, "context");
        this.oppAnalyticsHelper = oppAnalyticsHelper;
        this.wasabiAnalyticsHelper = wasabiAnalyticsHelper;
        this.time = xVar;
        this.context = context;
    }

    private final String beingPreparedKey(String orderId) {
        return BEING_PREPARED_KEY_PREFIX + orderId;
    }

    private final long computeTimeFromBeingPreparedSeconds(String orderId) {
        Long beingPreparedTimestampMs = getBeingPreparedTimestampMs(orderId);
        if (beingPreparedTimestampMs != null) {
            long timeInMillis = this.time.i().getTimeInMillis() - beingPreparedTimestampMs.longValue();
            if (timeInMillis >= 0) {
                return timeInMillis / 1000;
            }
            return 0L;
        }
        LogInstrumentation.w(TAG, "No Being Prepared timestamp found for order " + orderId);
        return 0L;
    }

    private final Long getBeingPreparedTimestampMs(String orderId) {
        long jB = com.disney.wdpro.fnb.commons.util.x.INSTANCE.b(this.context, WASABI_ANALYTICS_PREFS, beingPreparedKey(orderId), -1L);
        if (jB != -1) {
            return Long.valueOf(jB);
        }
        return null;
    }

    private final void removeBeingPreparedTimestamp(String orderId) {
        com.disney.wdpro.fnb.commons.util.x.INSTANCE.g(this.context, WASABI_ANALYTICS_PREFS, beingPreparedKey(orderId));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase
    public void initialize() {
        this.renderSequence = 0;
        this.readinessRetryCount = 0;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase
    public void trackActionAvBarcodeRefreshResult(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, @NotNull WasabiFoodPodAnalyticsUseCase.AvBarcodeRefreshResult result) {
        Intrinsics.checkNotNullParameter(orderId, WasabiAnalyticsHelper.KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(result, WasabiAnalyticsHelper.KEY_RESULT);
        this.wasabiAnalyticsHelper.trackActionAvBarcodeRefreshResult(orderId, locationId, facilityName, this.renderSequence, result);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase
    public void trackActionAvBarcodeRendered(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName) {
        Intrinsics.checkNotNullParameter(orderId, WasabiAnalyticsHelper.KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        int i = this.renderSequence + 1;
        this.renderSequence = i;
        this.wasabiAnalyticsHelper.trackActionAvBarcodeRendered(orderId, locationId, facilityName, i, computeTimeFromBeingPreparedSeconds(orderId));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase
    public void trackActionAvBarcodeTtlExpired(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, long ttlDurationSeconds) {
        Intrinsics.checkNotNullParameter(orderId, WasabiAnalyticsHelper.KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        this.wasabiAnalyticsHelper.trackActionAvBarcodeTtlExpired(orderId, locationId, facilityName, this.renderSequence, ttlDurationSeconds);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase
    public void trackActionAvBeingPreparedEntered(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, long timeFromPlacementSeconds) {
        Intrinsics.checkNotNullParameter(orderId, WasabiAnalyticsHelper.KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        this.wasabiAnalyticsHelper.trackActionAvBeingPreparedEntered(orderId, locationId, facilityName, timeFromPlacementSeconds);
        com.disney.wdpro.fnb.commons.util.x.INSTANCE.e(this.context, WASABI_ANALYTICS_PREFS, beingPreparedKey(orderId), this.time.i().getTimeInMillis());
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase
    public void trackActionAvCancelInitiated(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, int orderState, long timeFromPlacementSeconds) {
        Intrinsics.checkNotNullParameter(orderId, WasabiAnalyticsHelper.KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        this.wasabiAnalyticsHelper.trackActionAvCancelInitiated(orderId, locationId, facilityName, NrMonitoringExtKt.toOrderStateLabel(Integer.valueOf(orderState)), timeFromPlacementSeconds);
        removeBeingPreparedTimestamp(orderId);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase
    public void trackActionAvErrorScreenShown(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, @NotNull WasabiFoodPodAnalyticsUseCase.AvErrorScreenType screenType, @NotNull WasabiFoodPodAnalyticsUseCase.AvTrigger trigger, int orderState) {
        Intrinsics.checkNotNullParameter(orderId, WasabiAnalyticsHelper.KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(screenType, WasabiAnalyticsHelper.KEY_SCREEN_TYPE);
        Intrinsics.checkNotNullParameter(trigger, WasabiAnalyticsHelper.KEY_TRIGGER);
        this.wasabiAnalyticsHelper.trackActionAvErrorScreenShown(orderId, locationId, facilityName, screenType, trigger.getValue(), NrMonitoringExtKt.toOrderStateLabel(Integer.valueOf(orderState)));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase
    public void trackActionAvGeofenceEvaluated(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, @NotNull WasabiFoodPodAnalyticsUseCase.AvGeofenceResult result, int orderState, @Nullable String errorTier) {
        Intrinsics.checkNotNullParameter(orderId, WasabiAnalyticsHelper.KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(result, WasabiAnalyticsHelper.KEY_RESULT);
        this.wasabiAnalyticsHelper.trackActionAvGeofenceEvaluated(orderId, locationId, facilityName, result.getValue(), NrMonitoringExtKt.toOrderStateLabel(Integer.valueOf(orderState)), errorTier);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase
    public void trackActionAvImHereTapped(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, @NotNull String entryPoint, boolean geofenceEnabled) {
        Intrinsics.checkNotNullParameter(orderId, WasabiAnalyticsHelper.KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(entryPoint, WasabiAnalyticsHelper.KEY_ENTRY_POINT);
        this.wasabiAnalyticsHelper.trackActionAvImHereTapped(orderId, locationId, facilityName, entryPoint, geofenceEnabled);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase
    public void trackActionAvOrderPlaced(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, int itemCount, @Nullable String arrivalWindowStart) {
        Intrinsics.checkNotNullParameter(orderId, WasabiAnalyticsHelper.KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        this.wasabiAnalyticsHelper.trackActionAvOrderPlaced(orderId, locationId, facilityName, itemCount, arrivalWindowStart);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase
    public void trackActionAvPickupCompleted(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName) {
        Intrinsics.checkNotNullParameter(orderId, WasabiAnalyticsHelper.KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        this.wasabiAnalyticsHelper.trackActionAvPickupCompleted(orderId, locationId, facilityName, computeTimeFromBeingPreparedSeconds(orderId), this.renderSequence, this.readinessRetryCount);
        removeBeingPreparedTimestamp(orderId);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase
    public void trackActionAvPodReadinessResult(@NotNull String orderId, @NotNull String locationId, @Nullable String facilityName, @NotNull WasabiFoodPodAnalyticsUseCase.AvPodReadinessResult result, @NotNull WasabiFoodPodAnalyticsUseCase.AvTrigger trigger) {
        Intrinsics.checkNotNullParameter(orderId, WasabiAnalyticsHelper.KEY_ORDER_ID);
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(result, WasabiAnalyticsHelper.KEY_RESULT);
        Intrinsics.checkNotNullParameter(trigger, WasabiAnalyticsHelper.KEY_TRIGGER);
        if (result != WasabiFoodPodAnalyticsUseCase.AvPodReadinessResult.ALLOW) {
            this.readinessRetryCount++;
        }
        this.wasabiAnalyticsHelper.trackActionAvPodReadinessResult(orderId, locationId, facilityName, result, trigger.getValue());
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.WasabiFoodPodAnalyticsUseCase
    public void trackStateRedeem(@NotNull String facilityName, @NotNull String facilityOneSourceId) {
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(facilityOneSourceId, "facilityOneSourceId");
        this.oppAnalyticsHelper.trackStateRedeem(facilityName, facilityOneSourceId);
    }
}
