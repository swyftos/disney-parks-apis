package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b'\b\u0007\u0018\u0000 I2\u00020\u0001:\u0001IB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\u001c\u0010+\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001c\u0010.\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001c\u00101\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001c\u00104\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001c\u00107\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u001c\u0010:\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR\u001c\u0010=\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\u001c\u0010@\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0007\"\u0004\bB\u0010\tR\u001c\u0010C\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0007\"\u0004\bE\u0010\tR\u001c\u0010F\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0007\"\u0004\bH\u0010\t¨\u0006J"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/RedeemData;", "", "<init>", "()V", "anonymousPartyName", "", "getAnonymousPartyName", "()Ljava/lang/String;", "setAnonymousPartyName", "(Ljava/lang/String;)V", "anonymousPartySize", "getAnonymousPartySize", "setAnonymousPartySize", "bgEndColor", "getBgEndColor", "setBgEndColor", "bgStartColor", "getBgStartColor", "setBgStartColor", "bgTextColor", "getBgTextColor", "setBgTextColor", "fullName", "getFullName", "setFullName", "group", "getGroup", "setGroup", "groupAllDay", "getGroupAllDay", "setGroupAllDay", "headerAccessibility", "getHeaderAccessibility", "setHeaderAccessibility", "headerImageUrlData", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;", "getHeaderImageUrlData", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;", "setHeaderImageUrlData", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ImageUrlData;)V", "imageUrlData", "getImageUrlData", "setImageUrlData", "loading", "getLoading", "setLoading", "loadingErrorDetail", "getLoadingErrorDetail", "setLoadingErrorDetail", "loadingErrorTitle", "getLoadingErrorTitle", "setLoadingErrorTitle", "mainCta", "getMainCta", "setMainCta", "overviewAccessibility", "getOverviewAccessibility", "setOverviewAccessibility", "placeholderBgColor", "getPlaceholderBgColor", "setPlaceholderBgColor", "placeholderIconColor", "getPlaceholderIconColor", "setPlaceholderIconColor", "returnAnytime", "getReturnAnytime", "setReturnAnytime", "returnBy", "getReturnBy", "setReturnBy", "ticketIndicator", "getTicketIndicator", "setTicketIndicator", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class RedeemData {

    @NotNull
    public static final String HEADER_IMAGE_KEY = "headerImageUrl";

    @NotNull
    public static final String IMAGE_KEY = "imageUrl";

    @NotNull
    public static final String KEY = "redeemV2";

    @Nullable
    private String anonymousPartyName;

    @Nullable
    private String anonymousPartySize;

    @Nullable
    private String bgEndColor;

    @Nullable
    private String bgStartColor;

    @Nullable
    private String bgTextColor;

    @Nullable
    private String fullName;

    @Nullable
    private String group;

    @Nullable
    private String groupAllDay;

    @Nullable
    private String headerAccessibility;

    @Nullable
    private ImageUrlData headerImageUrlData;

    @Nullable
    private ImageUrlData imageUrlData;

    @Nullable
    private String loading;

    @Nullable
    private String loadingErrorDetail;

    @Nullable
    private String loadingErrorTitle;

    @Nullable
    private String mainCta;

    @Nullable
    private String overviewAccessibility;

    @Nullable
    private String placeholderBgColor;

    @Nullable
    private String placeholderIconColor;

    @Nullable
    private String returnAnytime;

    @Nullable
    private String returnBy;

    @Nullable
    private String ticketIndicator;
    public static final int $stable = 8;

    @Nullable
    public final String getAnonymousPartyName() {
        return this.anonymousPartyName;
    }

    @Nullable
    public final String getAnonymousPartySize() {
        return this.anonymousPartySize;
    }

    @Nullable
    public final String getBgEndColor() {
        return this.bgEndColor;
    }

    @Nullable
    public final String getBgStartColor() {
        return this.bgStartColor;
    }

    @Nullable
    public final String getBgTextColor() {
        return this.bgTextColor;
    }

    @Nullable
    public final String getFullName() {
        return this.fullName;
    }

    @Nullable
    public final String getGroup() {
        return this.group;
    }

    @Nullable
    public final String getGroupAllDay() {
        return this.groupAllDay;
    }

    @Nullable
    public final String getHeaderAccessibility() {
        return this.headerAccessibility;
    }

    @Nullable
    public final ImageUrlData getHeaderImageUrlData() {
        return this.headerImageUrlData;
    }

    @Nullable
    public final ImageUrlData getImageUrlData() {
        return this.imageUrlData;
    }

    @Nullable
    public final String getLoading() {
        return this.loading;
    }

    @Nullable
    public final String getLoadingErrorDetail() {
        return this.loadingErrorDetail;
    }

    @Nullable
    public final String getLoadingErrorTitle() {
        return this.loadingErrorTitle;
    }

    @Nullable
    public final String getMainCta() {
        return this.mainCta;
    }

    @Nullable
    public final String getOverviewAccessibility() {
        return this.overviewAccessibility;
    }

    @Nullable
    public final String getPlaceholderBgColor() {
        return this.placeholderBgColor;
    }

    @Nullable
    public final String getPlaceholderIconColor() {
        return this.placeholderIconColor;
    }

    @Nullable
    public final String getReturnAnytime() {
        return this.returnAnytime;
    }

    @Nullable
    public final String getReturnBy() {
        return this.returnBy;
    }

    @Nullable
    public final String getTicketIndicator() {
        return this.ticketIndicator;
    }

    public final void setAnonymousPartyName(@Nullable String str) {
        this.anonymousPartyName = str;
    }

    public final void setAnonymousPartySize(@Nullable String str) {
        this.anonymousPartySize = str;
    }

    public final void setBgEndColor(@Nullable String str) {
        this.bgEndColor = str;
    }

    public final void setBgStartColor(@Nullable String str) {
        this.bgStartColor = str;
    }

    public final void setBgTextColor(@Nullable String str) {
        this.bgTextColor = str;
    }

    public final void setFullName(@Nullable String str) {
        this.fullName = str;
    }

    public final void setGroup(@Nullable String str) {
        this.group = str;
    }

    public final void setGroupAllDay(@Nullable String str) {
        this.groupAllDay = str;
    }

    public final void setHeaderAccessibility(@Nullable String str) {
        this.headerAccessibility = str;
    }

    public final void setHeaderImageUrlData(@Nullable ImageUrlData imageUrlData) {
        this.headerImageUrlData = imageUrlData;
    }

    public final void setImageUrlData(@Nullable ImageUrlData imageUrlData) {
        this.imageUrlData = imageUrlData;
    }

    public final void setLoading(@Nullable String str) {
        this.loading = str;
    }

    public final void setLoadingErrorDetail(@Nullable String str) {
        this.loadingErrorDetail = str;
    }

    public final void setLoadingErrorTitle(@Nullable String str) {
        this.loadingErrorTitle = str;
    }

    public final void setMainCta(@Nullable String str) {
        this.mainCta = str;
    }

    public final void setOverviewAccessibility(@Nullable String str) {
        this.overviewAccessibility = str;
    }

    public final void setPlaceholderBgColor(@Nullable String str) {
        this.placeholderBgColor = str;
    }

    public final void setPlaceholderIconColor(@Nullable String str) {
        this.placeholderIconColor = str;
    }

    public final void setReturnAnytime(@Nullable String str) {
        this.returnAnytime = str;
    }

    public final void setReturnBy(@Nullable String str) {
        this.returnBy = str;
    }

    public final void setTicketIndicator(@Nullable String str) {
        this.ticketIndicator = str;
    }
}
