package com.disney.wdpro.recommender.cms.database.dto.model;

import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderRACardAnalyticsConstants;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommendedActivitiesData;", "", "<init>", "()V", "raBullets", "", "", "getRaBullets", "()Ljava/util/Map;", "recommendedActivities", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommendedActivitiesData$RecommendedActivityData;", "getRecommendedActivities", "setRecommendedActivities", "(Ljava/util/Map;)V", "RecommendedActivityData", "RABulletId", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class RecommendedActivitiesData {

    @NotNull
    private final Map<String, String> raBullets = MapsKt.emptyMap();

    @NotNull
    private Map<String, RecommendedActivityData> recommendedActivities = MapsKt.emptyMap();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommendedActivitiesData$RABulletId;", "", "<init>", "(Ljava/lang/String;I)V", "GLL", RecommenderRACardAnalyticsConstants.INDIVIDUAL_LIGHTNING_LANE, "VQ", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum RABulletId {
        GLL,
        ILL,
        VQ;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<RABulletId> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R!\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140\u0013j\u0002`\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommendedActivitiesData$RecommendedActivityData;", "", "<init>", "()V", "ctaTitle", "", "getCtaTitle", "()Ljava/lang/String;", "deepLink", "getDeepLink", RecommenderThemerConstants.DESCRIPTION, "getDescription", "title", "getTitle", "headerText", "getHeaderText", "headerIcon", "getHeaderIcon", "image", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ImageData;", "getImage", "()Ljava/util/Map;", "dashboardImageUrl", "getDashboardImageUrl", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RecommendedActivityData {

        @Nullable
        private final String ctaTitle;

        @Nullable
        private final String dashboardImageUrl;

        @Nullable
        private final String deepLink;

        @Nullable
        private final String description;

        @Nullable
        private final String headerIcon;

        @Nullable
        private final String headerText;

        @NotNull
        private final Map<String, MediaFileData> image = MapsKt.emptyMap();

        @Nullable
        private final String title;

        @Nullable
        public final String getCtaTitle() {
            return this.ctaTitle;
        }

        @Nullable
        public final String getDashboardImageUrl() {
            return this.dashboardImageUrl;
        }

        @Nullable
        public final String getDeepLink() {
            return this.deepLink;
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        public final String getHeaderIcon() {
            return this.headerIcon;
        }

        @Nullable
        public final String getHeaderText() {
            return this.headerText;
        }

        @NotNull
        public final Map<String, MediaFileData> getImage() {
            return this.image;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @NotNull
    public final Map<String, String> getRaBullets() {
        return this.raBullets;
    }

    @NotNull
    public final Map<String, RecommendedActivityData> getRecommendedActivities() {
        return this.recommendedActivities;
    }

    public final void setRecommendedActivities(@NotNull Map<String, RecommendedActivityData> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.recommendedActivities = map;
    }
}
