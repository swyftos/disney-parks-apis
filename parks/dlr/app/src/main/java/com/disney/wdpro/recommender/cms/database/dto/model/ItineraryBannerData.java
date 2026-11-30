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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001bR*\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020*0)j\u0002`+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00100\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0007\"\u0004\b2\u0010\tR\u001a\u00103\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0007\"\u0004\b5\u0010\tR\u001a\u00106\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0007\"\u0004\b8\u0010\tR\u001a\u00109\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0007\"\u0004\b;\u0010\tR\u001a\u0010<\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0007\"\u0004\b>\u0010\t¨\u0006@"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryBannerData;", "", "<init>", "()V", "accessibilityTitle", "", "getAccessibilityTitle", "()Ljava/lang/String;", "setAccessibilityTitle", "(Ljava/lang/String;)V", "analytics", "Lcom/disney/wdpro/recommender/cms/database/dto/model/AnalyticBannerData;", "getAnalytics", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/AnalyticBannerData;", "setAnalytics", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/AnalyticBannerData;)V", "backgroundGradientEndColor", "getBackgroundGradientEndColor", "setBackgroundGradientEndColor", "backgroundGradientStartColor", "getBackgroundGradientStartColor", "setBackgroundGradientStartColor", "ctaIsUnderlined", "", "getCtaIsUnderlined", "()Z", "setCtaIsUnderlined", "(Z)V", "ctaTitle", "getCtaTitle", "setCtaTitle", "deeplink", "getDeeplink", "setDeeplink", "group", "getGroup", "setGroup", "hide", "getHide", "setHide", "image", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ImageData;", "getImage", "()Ljava/util/Map;", "setImage", "(Ljava/util/Map;)V", "minAppVersion", "getMinAppVersion", "setMinAppVersion", "state", "getState", "setState", "title", "getTitle", "setTitle", "titleColor", "getTitleColor", "setTitleColor", "ctaColor", "getCtaColor", "setCtaColor", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class ItineraryBannerData {

    @NotNull
    public static final String GP = "GeniePlus";

    @NotNull
    public static final String HP = "Help";

    @NotNull
    public static final String LE = "LinkEntitlements";

    @NotNull
    public static final String PH = "ParkHopper";

    @NotNull
    public static final String PPS = "PhotoPassStories";
    private boolean ctaIsUnderlined;

    @NotNull
    private String accessibilityTitle = "";

    @NotNull
    private AnalyticBannerData analytics = new AnalyticBannerData();

    @NotNull
    private String backgroundGradientEndColor = "";

    @NotNull
    private String backgroundGradientStartColor = "";

    @NotNull
    private String ctaTitle = "";

    @NotNull
    private String deeplink = "";

    @NotNull
    private String group = "";
    private boolean hide = true;

    @NotNull
    private Map<String, MediaFileData> image = MapsKt.emptyMap();

    @NotNull
    private String minAppVersion = "";

    @NotNull
    private String state = "";

    @NotNull
    private String title = "";

    @NotNull
    private String titleColor = "";

    @NotNull
    private String ctaColor = "";

    @NotNull
    public final String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    @NotNull
    public final AnalyticBannerData getAnalytics() {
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
    public final String getCtaColor() {
        return this.ctaColor;
    }

    public final boolean getCtaIsUnderlined() {
        return this.ctaIsUnderlined;
    }

    @NotNull
    public final String getCtaTitle() {
        return this.ctaTitle;
    }

    @NotNull
    public final String getDeeplink() {
        return this.deeplink;
    }

    @NotNull
    public final String getGroup() {
        return this.group;
    }

    public final boolean getHide() {
        return this.hide;
    }

    @NotNull
    public final Map<String, MediaFileData> getImage() {
        return this.image;
    }

    @NotNull
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTitleColor() {
        return this.titleColor;
    }

    public final void setAccessibilityTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityTitle = str;
    }

    public final void setAnalytics(@NotNull AnalyticBannerData analyticBannerData) {
        Intrinsics.checkNotNullParameter(analyticBannerData, "<set-?>");
        this.analytics = analyticBannerData;
    }

    public final void setBackgroundGradientEndColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.backgroundGradientEndColor = str;
    }

    public final void setBackgroundGradientStartColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.backgroundGradientStartColor = str;
    }

    public final void setCtaColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ctaColor = str;
    }

    public final void setCtaIsUnderlined(boolean z) {
        this.ctaIsUnderlined = z;
    }

    public final void setCtaTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ctaTitle = str;
    }

    public final void setDeeplink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deeplink = str;
    }

    public final void setGroup(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.group = str;
    }

    public final void setHide(boolean z) {
        this.hide = z;
    }

    public final void setImage(@NotNull Map<String, MediaFileData> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.image = map;
    }

    public final void setMinAppVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.minAppVersion = str;
    }

    public final void setState(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.state = str;
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setTitleColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.titleColor = str;
    }
}
