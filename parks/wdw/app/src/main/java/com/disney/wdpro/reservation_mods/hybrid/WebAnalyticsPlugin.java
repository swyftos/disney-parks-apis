package com.disney.wdpro.reservation_mods.hybrid;

import com.disney.wdpro.reservation_mods.utils.CancelReservationAnalyticsUtils;
import com.google.gson.Gson;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0016J0\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/reservation_mods/hybrid/WebAnalyticsPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "analyticsUtils", "Lcom/disney/wdpro/reservation_mods/utils/CancelReservationAnalyticsUtils;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Lcom/disney/wdpro/reservation_mods/utils/CancelReservationAnalyticsUtils;Lcom/google/gson/Gson;)V", "onReceivedTrackStateData", "", "webAnalyticsPlugin", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "stateTitle", "", "contextDataMap", "", "", "onReceivedTrackActionData", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WebAnalyticsPlugin implements WebAnalyticsPluginListener {

    @NotNull
    private CancelReservationAnalyticsUtils analyticsUtils;

    @NotNull
    private Gson gson;

    @Inject
    public WebAnalyticsPlugin(@NotNull CancelReservationAnalyticsUtils cancelReservationAnalyticsUtils, @NotNull Gson gson) {
        Intrinsics.checkNotNullParameter(cancelReservationAnalyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.analyticsUtils = cancelReservationAnalyticsUtils;
        this.gson = gson;
    }

    public void onReceivedTrackActionData(@NotNull com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String stateTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        CancelReservationAnalyticsUtils cancelReservationAnalyticsUtils = this.analyticsUtils;
        Intrinsics.checkNotNull(stateTitle);
        Intrinsics.checkNotNull(contextDataMap, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
        cancelReservationAnalyticsUtils.trackActionForWeb(stateTitle, contextDataMap);
    }

    public void onReceivedTrackStateData(@NotNull com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String stateTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        CancelReservationAnalyticsUtils cancelReservationAnalyticsUtils = this.analyticsUtils;
        Intrinsics.checkNotNull(contextDataMap, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
        cancelReservationAnalyticsUtils.trackStateForWeb(stateTitle, contextDataMap);
    }
}
