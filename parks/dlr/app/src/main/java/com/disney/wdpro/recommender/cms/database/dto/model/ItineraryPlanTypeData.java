package com.disney.wdpro.recommender.cms.database.dto.model;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b!\b\u0017\u0018\u0000 62\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR*\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00150\u0014j\u0002`\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0007\"\u0004\b\u001d\u0010\tR\u001a\u0010\u001e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0007\"\u0004\b \u0010\tR\u001a\u0010!\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0007\"\u0004\b#\u0010\tR\u001a\u0010$\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0007\"\u0004\b&\u0010\tR\u001a\u0010'\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0007\"\u0004\b)\u0010\tR\u001a\u0010*\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0007\"\u0004\b,\u0010\tR\u001a\u0010-\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0007\"\u0004\b/\u0010\tR\u001a\u00100\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0007\"\u0004\b2\u0010\tR\u001a\u00103\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0007\"\u0004\b5\u0010\t¨\u00067"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryPlanTypeData;", "", "<init>", "()V", "dashboardAnalyticsContentId", "", "getDashboardAnalyticsContentId", "()Ljava/lang/String;", "setDashboardAnalyticsContentId", "(Ljava/lang/String;)V", "dashboardAnalyticsModuleTitle", "getDashboardAnalyticsModuleTitle", "setDashboardAnalyticsModuleTitle", "dashboardImageType", "getDashboardImageType", "setDashboardImageType", "dashboardImageUrl", "getDashboardImageUrl", "setDashboardImageUrl", "defaultImage", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ImageData;", "getDefaultImage", "()Ljava/util/Map;", "setDefaultImage", "(Ljava/util/Map;)V", "detailDeepLinkURL", "getDetailDeepLinkURL", "setDetailDeepLinkURL", "itineraryAnalyticsContentId", "getItineraryAnalyticsContentId", "setItineraryAnalyticsContentId", "minAppVersion", "getMinAppVersion", "setMinAppVersion", "planIcon", "getPlanIcon", "setPlanIcon", "redeemDeeplink", "getRedeemDeeplink", "setRedeemDeeplink", "title", "getTitle", "setTitle", "titleAlt", "getTitleAlt", "setTitleAlt", RecommenderThemerConstants.DESCRIPTION, "getDescription", "setDescription", RecommenderThemerConstants.TYPE, "getType", "setType", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class ItineraryPlanTypeData {

    @NotNull
    public static final String KEY = "planType";

    @NotNull
    private String dashboardAnalyticsContentId = "";

    @NotNull
    private String dashboardAnalyticsModuleTitle = "";

    @NotNull
    private String dashboardImageType = "";

    @NotNull
    private String dashboardImageUrl = "";

    @NotNull
    private Map<String, MediaFileData> defaultImage = MapsKt.emptyMap();

    @NotNull
    private String detailDeepLinkURL = "";

    @NotNull
    private String itineraryAnalyticsContentId = "";

    @NotNull
    private String minAppVersion = "";

    @NotNull
    private String planIcon = "";

    @NotNull
    private String redeemDeeplink = "";

    @NotNull
    private String title = "";

    @NotNull
    private String titleAlt = "";

    @NotNull
    private String description = "";

    @NotNull
    private String type = "";

    @NotNull
    public final String getDashboardAnalyticsContentId() {
        return this.dashboardAnalyticsContentId;
    }

    @NotNull
    public final String getDashboardAnalyticsModuleTitle() {
        return this.dashboardAnalyticsModuleTitle;
    }

    @NotNull
    public final String getDashboardImageType() {
        return this.dashboardImageType;
    }

    @NotNull
    public final String getDashboardImageUrl() {
        return this.dashboardImageUrl;
    }

    @NotNull
    public final Map<String, MediaFileData> getDefaultImage() {
        return this.defaultImage;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getDetailDeepLinkURL() {
        return this.detailDeepLinkURL;
    }

    @NotNull
    public final String getItineraryAnalyticsContentId() {
        return this.itineraryAnalyticsContentId;
    }

    @NotNull
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @NotNull
    public final String getPlanIcon() {
        return this.planIcon;
    }

    @NotNull
    public final String getRedeemDeeplink() {
        return this.redeemDeeplink;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTitleAlt() {
        return this.titleAlt;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final void setDashboardAnalyticsContentId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dashboardAnalyticsContentId = str;
    }

    public final void setDashboardAnalyticsModuleTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dashboardAnalyticsModuleTitle = str;
    }

    public final void setDashboardImageType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dashboardImageType = str;
    }

    public final void setDashboardImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dashboardImageUrl = str;
    }

    public final void setDefaultImage(@NotNull Map<String, MediaFileData> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.defaultImage = map;
    }

    public final void setDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.description = str;
    }

    public final void setDetailDeepLinkURL(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.detailDeepLinkURL = str;
    }

    public final void setItineraryAnalyticsContentId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.itineraryAnalyticsContentId = str;
    }

    public final void setMinAppVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.minAppVersion = str;
    }

    public final void setPlanIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.planIcon = str;
    }

    public final void setRedeemDeeplink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.redeemDeeplink = str;
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setTitleAlt(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.titleAlt = str;
    }

    public final void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }
}
