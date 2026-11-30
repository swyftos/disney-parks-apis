package com.disney.wdpro.itinerary_cache.analytics;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0002J<\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0007J<\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0007J<\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0007J,\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/analytics/ItineraryCacheAnalyticsUtils;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "EMPTY_FIELD", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "dashboardLinkCategory", "dashboardContentId", "getDashboardCommonAnalytics", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "pageDetailName", "assetId", "bookingDate", "bookingWindow", "getPrimaryCTAAnalytics", "value", "getSecondaryCTAAnalytics", "getDashBoardModuleAnalytics", "getModuleImpressionAnalytics", "resortConfirmationNumber", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ItineraryCacheAnalyticsUtils {

    @NotNull
    public static final String EMPTY_FIELD = "";

    @NotNull
    public static final ItineraryCacheAnalyticsUtils INSTANCE = new ItineraryCacheAnalyticsUtils();

    @NotNull
    private static final String dashboardContentId = "com.disney.dashboard.module.resort_reservation";

    @NotNull
    private static final String dashboardLinkCategory = "Dashboard";

    private ItineraryCacheAnalyticsUtils() {
    }

    @JvmStatic
    @NotNull
    public static final Map<String, String> getDashBoardModuleAnalytics(@NotNull String pageDetailName, @NotNull String assetId, @NotNull String bookingDate, @NotNull String bookingWindow, @NotNull String value) {
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Intrinsics.checkNotNullParameter(bookingDate, "bookingDate");
        Intrinsics.checkNotNullParameter(bookingWindow, "bookingWindow");
        Intrinsics.checkNotNullParameter(value, "value");
        return MapsKt.plus(INSTANCE.getDashboardCommonAnalytics(pageDetailName, assetId, bookingDate, bookingWindow), TuplesKt.to("link.type", "Content:" + value));
    }

    private final Map<String, String> getDashboardCommonAnalytics(String pageDetailName, String assetId, String bookingDate, String bookingWindow) {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", dashboardLinkCategory), TuplesKt.to("contentid", dashboardContentId), TuplesKt.to("page.detailname", pageDetailName), TuplesKt.to("assetid", assetId), TuplesKt.to("booking.date", bookingDate), TuplesKt.to("booking.window", bookingWindow)});
    }

    @JvmStatic
    @NotNull
    public static final Map<String, String> getModuleImpressionAnalytics(@NotNull String pageDetailName, @NotNull String bookingDate, @NotNull String resortConfirmationNumber) {
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(bookingDate, "bookingDate");
        Intrinsics.checkNotNullParameter(resortConfirmationNumber, "resortConfirmationNumber");
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", dashboardLinkCategory), TuplesKt.to("page.detailname", pageDetailName), TuplesKt.to("booking.date", bookingDate), TuplesKt.to("confirmation", resortConfirmationNumber)});
    }

    @JvmStatic
    @NotNull
    public static final Map<String, String> getPrimaryCTAAnalytics(@NotNull String pageDetailName, @NotNull String assetId, @NotNull String bookingDate, @NotNull String bookingWindow, @NotNull String value) {
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Intrinsics.checkNotNullParameter(bookingDate, "bookingDate");
        Intrinsics.checkNotNullParameter(bookingWindow, "bookingWindow");
        Intrinsics.checkNotNullParameter(value, "value");
        return MapsKt.plus(INSTANCE.getDashboardCommonAnalytics(pageDetailName, assetId, bookingDate, bookingWindow), TuplesKt.to("link.type", "PrimaryButton:" + value));
    }

    @JvmStatic
    @NotNull
    public static final Map<String, String> getSecondaryCTAAnalytics(@NotNull String pageDetailName, @NotNull String assetId, @NotNull String bookingDate, @NotNull String bookingWindow, @NotNull String value) {
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Intrinsics.checkNotNullParameter(bookingDate, "bookingDate");
        Intrinsics.checkNotNullParameter(bookingWindow, "bookingWindow");
        Intrinsics.checkNotNullParameter(value, "value");
        return MapsKt.plus(INSTANCE.getDashboardCommonAnalytics(pageDetailName, assetId, bookingDate, bookingWindow), TuplesKt.to("link.type", "SecondaryButton:" + value));
    }
}
