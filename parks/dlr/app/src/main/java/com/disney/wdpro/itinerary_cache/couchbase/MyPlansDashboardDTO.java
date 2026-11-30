package com.disney.wdpro.itinerary_cache.couchbase;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardDTO;", "Ljava/io/Serializable;", "<init>", "()V", "id", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getId", "()Ljava/lang/String;", "name", "getName", "version", "getVersion", "dashboardCardCTAs", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardDTO$DashboardCardCtaDTO;", "getDashboardCardCTAs", "()Ljava/util/List;", "dashboardCards", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardDTO$DashboardCardDTO;", "getDashboardCards", "DashboardCardDTO", "DashboardCardCtaDTO", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyPlansDashboardDTO implements Serializable {

    @Nullable
    private final List<DashboardCardCtaDTO> dashboardCardCTAs;

    @Nullable
    private final List<DashboardCardDTO> dashboardCards;

    @Nullable
    private final String id;

    @Nullable
    private final String name;

    @Nullable
    private final String version;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardDTO$DashboardCardCtaDTO;", "Ljava/io/Serializable;", "<init>", "()V", "displayMessageCheckmark", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getDisplayMessageCheckmark", "()Z", "message", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getMessage", "()Ljava/lang/String;", "primaryCTAAction", "getPrimaryCTAAction", "primaryCTATitle", "getPrimaryCTATitle", "secondaryCTATitle", "getSecondaryCTATitle", "value", "getValue", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DashboardCardCtaDTO implements Serializable {
        private final boolean displayMessageCheckmark;

        @Nullable
        private final String message;

        @Nullable
        private final String primaryCTAAction;

        @Nullable
        private final String primaryCTATitle;

        @Nullable
        private final String secondaryCTATitle;

        @Nullable
        private final String value;

        public final boolean getDisplayMessageCheckmark() {
            return this.displayMessageCheckmark;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getPrimaryCTAAction() {
            return this.primaryCTAAction;
        }

        @Nullable
        public final String getPrimaryCTATitle() {
            return this.primaryCTATitle;
        }

        @Nullable
        public final String getSecondaryCTATitle() {
            return this.secondaryCTATitle;
        }

        @Nullable
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardDTO$DashboardCardDTO;", "Ljava/io/Serializable;", "<init>", "()V", "imageTitle", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getImageTitle", "()Ljava/lang/String;", "setImageTitle", "(Ljava/lang/String;)V", "imageTitleType", "getImageTitleType", "setImageTitleType", "primaryCTAAnalytics", "getPrimaryCTAAnalytics", "setPrimaryCTAAnalytics", "secondaryCTAAnalytics", "getSecondaryCTAAnalytics", "setSecondaryCTAAnalytics", "moduleCTAAnalytics", "getModuleCTAAnalytics", "setModuleCTAAnalytics", "minAppVersion", "getMinAppVersion", "setMinAppVersion", "type", "getType", "setType", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DashboardCardDTO implements Serializable {

        @Nullable
        private String imageTitle;

        @Nullable
        private String imageTitleType;

        @Nullable
        private String minAppVersion;

        @Nullable
        private String moduleCTAAnalytics;

        @Nullable
        private String primaryCTAAnalytics;

        @Nullable
        private String secondaryCTAAnalytics;

        @Nullable
        private String type;

        @Nullable
        public final String getImageTitle() {
            return this.imageTitle;
        }

        @Nullable
        public final String getImageTitleType() {
            return this.imageTitleType;
        }

        @Nullable
        public final String getMinAppVersion() {
            return this.minAppVersion;
        }

        @Nullable
        public final String getModuleCTAAnalytics() {
            return this.moduleCTAAnalytics;
        }

        @Nullable
        public final String getPrimaryCTAAnalytics() {
            return this.primaryCTAAnalytics;
        }

        @Nullable
        public final String getSecondaryCTAAnalytics() {
            return this.secondaryCTAAnalytics;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        public final void setImageTitle(@Nullable String str) {
            this.imageTitle = str;
        }

        public final void setImageTitleType(@Nullable String str) {
            this.imageTitleType = str;
        }

        public final void setMinAppVersion(@Nullable String str) {
            this.minAppVersion = str;
        }

        public final void setModuleCTAAnalytics(@Nullable String str) {
            this.moduleCTAAnalytics = str;
        }

        public final void setPrimaryCTAAnalytics(@Nullable String str) {
            this.primaryCTAAnalytics = str;
        }

        public final void setSecondaryCTAAnalytics(@Nullable String str) {
            this.secondaryCTAAnalytics = str;
        }

        public final void setType(@Nullable String str) {
            this.type = str;
        }
    }

    @Nullable
    public final List<DashboardCardCtaDTO> getDashboardCardCTAs() {
        return this.dashboardCardCTAs;
    }

    @Nullable
    public final List<DashboardCardDTO> getDashboardCards() {
        return this.dashboardCards;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getVersion() {
        return this.version;
    }
}
