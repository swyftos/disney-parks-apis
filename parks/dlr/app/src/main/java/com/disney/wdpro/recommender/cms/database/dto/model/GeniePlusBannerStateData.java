package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020-0,j\u0002`.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusBannerStateData;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "templateTitle", "getTemplateTitle", "setTemplateTitle", "ctaTitle", "getCtaTitle", "setCtaTitle", "deeplink", "getDeeplink", "setDeeplink", "accessibilityTitle", "getAccessibilityTitle", "setAccessibilityTitle", "state", "getState", "setState", "hide", "", "getHide", "()Z", "setHide", "(Z)V", "backgroundGradientStartColor", "getBackgroundGradientStartColor", "setBackgroundGradientStartColor", "backgroundGradientEndColor", "getBackgroundGradientEndColor", "setBackgroundGradientEndColor", "analytics", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryAnalyticsData;", "getAnalytics", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryAnalyticsData;", "setAnalytics", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryAnalyticsData;)V", "image", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ImageData;", "getImage", "()Ljava/util/Map;", "setImage", "(Ljava/util/Map;)V", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class GeniePlusBannerStateData {
    private boolean hide;

    @NotNull
    private String title = "";

    @NotNull
    private String templateTitle = "";

    @NotNull
    private String ctaTitle = "";

    @NotNull
    private String deeplink = "";

    @NotNull
    private String accessibilityTitle = "";

    @NotNull
    private String state = "";

    @NotNull
    private String backgroundGradientStartColor = "";

    @NotNull
    private String backgroundGradientEndColor = "";

    @NotNull
    private ItineraryAnalyticsData analytics = new ItineraryAnalyticsData();

    @NotNull
    private Map<String, MediaFileData> image = MapsKt.emptyMap();

    @NotNull
    public final String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    @NotNull
    public final ItineraryAnalyticsData getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getBackgroundGradientEndColor() {
        return this.backgroundGradientEndColor;
    }

    @NotNull
    public final String getBackgroundGradientStartColor() {
        return this.backgroundGradientStartColor;
    }

    @NotNull
    public final String getCtaTitle() {
        return this.ctaTitle;
    }

    @NotNull
    public final String getDeeplink() {
        return this.deeplink;
    }

    public final boolean getHide() {
        return this.hide;
    }

    @NotNull
    public final Map<String, MediaFileData> getImage() {
        return this.image;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }

    @NotNull
    public final String getTemplateTitle() {
        return this.templateTitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final void setAccessibilityTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityTitle = str;
    }

    public final void setAnalytics(@NotNull ItineraryAnalyticsData itineraryAnalyticsData) {
        Intrinsics.checkNotNullParameter(itineraryAnalyticsData, "<set-?>");
        this.analytics = itineraryAnalyticsData;
    }

    public final void setBackgroundGradientEndColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.backgroundGradientEndColor = str;
    }

    public final void setBackgroundGradientStartColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.backgroundGradientStartColor = str;
    }

    public final void setCtaTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ctaTitle = str;
    }

    public final void setDeeplink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deeplink = str;
    }

    public final void setHide(boolean z) {
        this.hide = z;
    }

    public final void setImage(@NotNull Map<String, MediaFileData> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.image = map;
    }

    public final void setState(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.state = str;
    }

    public final void setTemplateTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.templateTitle = str;
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }
}
