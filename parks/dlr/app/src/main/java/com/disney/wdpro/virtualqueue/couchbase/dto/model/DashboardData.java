package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b!\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\u000fR\u001c\u0010\"\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\u000fR\u001c\u0010%\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010\u000fR\u001c\u0010(\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010\u000f¨\u0006,"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/DashboardData;", "", "<init>", "()V", "bannerImageUrlData", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;", "getBannerImageUrlData", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;", "setBannerImageUrlData", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;)V", "ctaAnalyticsActionName", "", "getCtaAnalyticsActionName", "()Ljava/lang/String;", "setCtaAnalyticsActionName", "(Ljava/lang/String;)V", "ctaDeeplinkURL", "getCtaDeeplinkURL", "setCtaDeeplinkURL", "details", "getDetails", "setDetails", "primaryCtaAnalyticsActionName", "getPrimaryCtaAnalyticsActionName", "setPrimaryCtaAnalyticsActionName", "primaryCtaDeeplinkURL", "getPrimaryCtaDeeplinkURL", "setPrimaryCtaDeeplinkURL", "primaryCtaTitle", "getPrimaryCtaTitle", "setPrimaryCtaTitle", "secondaryCtaAnalyticsActionName", "getSecondaryCtaAnalyticsActionName", "setSecondaryCtaAnalyticsActionName", "secondaryCtaDeeplinkURL", "getSecondaryCtaDeeplinkURL", "setSecondaryCtaDeeplinkURL", "secondaryCtaTitle", "getSecondaryCtaTitle", "setSecondaryCtaTitle", "title", "getTitle", "setTitle", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class DashboardData {

    @NotNull
    public static final String BANNER_IMAGE_KEY = "imageUrl";

    @NotNull
    public static final String KEY = "dashboard";

    @Nullable
    private ImageUrlData bannerImageUrlData;

    @Nullable
    private String ctaAnalyticsActionName;

    @Nullable
    private String ctaDeeplinkURL;

    @Nullable
    private String details;

    @Nullable
    private String primaryCtaAnalyticsActionName;

    @Nullable
    private String primaryCtaDeeplinkURL;

    @Nullable
    private String primaryCtaTitle;

    @Nullable
    private String secondaryCtaAnalyticsActionName;

    @Nullable
    private String secondaryCtaDeeplinkURL;

    @Nullable
    private String secondaryCtaTitle;

    @Nullable
    private String title;
    public static final int $stable = 8;

    @Nullable
    public final ImageUrlData getBannerImageUrlData() {
        return this.bannerImageUrlData;
    }

    @Nullable
    public final String getCtaAnalyticsActionName() {
        return this.ctaAnalyticsActionName;
    }

    @Nullable
    public final String getCtaDeeplinkURL() {
        return this.ctaDeeplinkURL;
    }

    @Nullable
    public final String getDetails() {
        return this.details;
    }

    @Nullable
    public final String getPrimaryCtaAnalyticsActionName() {
        return this.primaryCtaAnalyticsActionName;
    }

    @Nullable
    public final String getPrimaryCtaDeeplinkURL() {
        return this.primaryCtaDeeplinkURL;
    }

    @Nullable
    public final String getPrimaryCtaTitle() {
        return this.primaryCtaTitle;
    }

    @Nullable
    public final String getSecondaryCtaAnalyticsActionName() {
        return this.secondaryCtaAnalyticsActionName;
    }

    @Nullable
    public final String getSecondaryCtaDeeplinkURL() {
        return this.secondaryCtaDeeplinkURL;
    }

    @Nullable
    public final String getSecondaryCtaTitle() {
        return this.secondaryCtaTitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final void setBannerImageUrlData(@Nullable ImageUrlData imageUrlData) {
        this.bannerImageUrlData = imageUrlData;
    }

    public final void setCtaAnalyticsActionName(@Nullable String str) {
        this.ctaAnalyticsActionName = str;
    }

    public final void setCtaDeeplinkURL(@Nullable String str) {
        this.ctaDeeplinkURL = str;
    }

    public final void setDetails(@Nullable String str) {
        this.details = str;
    }

    public final void setPrimaryCtaAnalyticsActionName(@Nullable String str) {
        this.primaryCtaAnalyticsActionName = str;
    }

    public final void setPrimaryCtaDeeplinkURL(@Nullable String str) {
        this.primaryCtaDeeplinkURL = str;
    }

    public final void setPrimaryCtaTitle(@Nullable String str) {
        this.primaryCtaTitle = str;
    }

    public final void setSecondaryCtaAnalyticsActionName(@Nullable String str) {
        this.secondaryCtaAnalyticsActionName = str;
    }

    public final void setSecondaryCtaDeeplinkURL(@Nullable String str) {
        this.secondaryCtaDeeplinkURL = str;
    }

    public final void setSecondaryCtaTitle(@Nullable String str) {
        this.secondaryCtaTitle = str;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }
}
