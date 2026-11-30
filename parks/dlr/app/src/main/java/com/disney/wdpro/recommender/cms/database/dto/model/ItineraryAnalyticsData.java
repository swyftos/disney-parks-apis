package com.disney.wdpro.recommender.cms.database.dto.model;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bY\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001a\u0010(\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001a\u0010.\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001a\u00101\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001a\u00104\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001a\u00107\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u001a\u0010:\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR\u001a\u0010=\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\u001a\u0010@\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0007\"\u0004\bB\u0010\tR\u001a\u0010C\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0007\"\u0004\bE\u0010\tR\u001a\u0010F\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0007\"\u0004\bH\u0010\tR\u001a\u0010I\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0007\"\u0004\bK\u0010\tR\u001a\u0010L\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u0007\"\u0004\bN\u0010\tR\u001a\u0010O\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0007\"\u0004\bQ\u0010\tR\u001a\u0010R\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0007\"\u0004\bT\u0010\tR\u001a\u0010U\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0007\"\u0004\bW\u0010\tR\u001a\u0010X\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u0007\"\u0004\bZ\u0010\tR\u001e\u0010[\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u0007\"\u0004\b]\u0010\t¨\u0006^"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryAnalyticsData;", "", "<init>", "()V", "additionalCtaEllipsis", "", "getAdditionalCtaEllipsis", "()Ljava/lang/String;", "setAdditionalCtaEllipsis", "(Ljava/lang/String;)V", "analyticsBookedSection", "getAnalyticsBookedSection", "setAnalyticsBookedSection", "analyticsRecommendationSection", "getAnalyticsRecommendationSection", "setAnalyticsRecommendationSection", "analyticsCountdownSection", "getAnalyticsCountdownSection", "setAnalyticsCountdownSection", "content", "getContent", "setContent", "dashboard", "getDashboard", "setDashboard", "homescreen", "getHomescreen", "setHomescreen", RecommenderConstants.ITINERARY_DOCUMENT, "getItinerary", "setItinerary", "multiple", "getMultiple", "setMultiple", "note", "getNote", "setNote", "primaryButton", "getPrimaryButton", "setPrimaryButton", "primaryButtonEAOffer", "getPrimaryButtonEAOffer", "setPrimaryButtonEAOffer", "primaryCTA", "getPrimaryCTA", "setPrimaryCTA", "secondaryButton", "getSecondaryButton", "setSecondaryButton", "secondaryCta", "getSecondaryCta", "setSecondaryCta", RecommenderConstants.DASHBOARD_VQ_BACKUP, "getVqBackup", "setVqBackup", "vqEmpty", "getVqEmpty", "setVqEmpty", "vqInQueue", "getVqInQueue", "setVqInQueue", "vqMultiple", "getVqMultiple", "setVqMultiple", "vqReleased", "getVqReleased", "setVqReleased", RecommenderConstants.DASHBOARD_VQ_SUMMONED, "getVqSummoned", "setVqSummoned", "vqUnavail", "getVqUnavail", "setVqUnavail", "conflict", "getConflict", "setConflict", "module", "getModule", "setModule", RecommenderThemerConstants.TYPE, "getType", "setType", "productList", "getProductList", "setProductList", "partySizePlaceholder", "getPartySizePlaceholder", "setPartySizePlaceholder", "pricePlaceholder", "getPricePlaceholder", "setPricePlaceholder", "sList1", "getSList1", "setSList1", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class ItineraryAnalyticsData {

    @NotNull
    private String additionalCtaEllipsis = "";

    @NotNull
    private String analyticsBookedSection = "";

    @NotNull
    private String analyticsRecommendationSection = "";

    @NotNull
    private String analyticsCountdownSection = "";

    @NotNull
    private String content = "";

    @NotNull
    private String dashboard = "";

    @NotNull
    private String homescreen = "";

    @NotNull
    private String itinerary = "";

    @NotNull
    private String multiple = "";

    @NotNull
    private String note = "";

    @NotNull
    private String primaryButton = "";

    @NotNull
    private String primaryButtonEAOffer = "";

    @NotNull
    private String primaryCTA = "";

    @NotNull
    private String secondaryButton = "";

    @NotNull
    private String secondaryCta = "";

    @NotNull
    private String vqBackup = "";

    @NotNull
    private String vqEmpty = "";

    @NotNull
    private String vqInQueue = "";

    @NotNull
    private String vqMultiple = "";

    @NotNull
    private String vqReleased = "";

    @NotNull
    private String vqSummoned = "";

    @NotNull
    private String vqUnavail = "";

    @NotNull
    private String conflict = "";

    @NotNull
    private String module = "";

    @NotNull
    private String type = "";

    @NotNull
    private String productList = "";

    @NotNull
    private String partySizePlaceholder = "";

    @NotNull
    private String pricePlaceholder = "";

    @JsonProperty("s.list1")
    @NotNull
    private String sList1 = "";

    @NotNull
    public final String getAdditionalCtaEllipsis() {
        return this.additionalCtaEllipsis;
    }

    @NotNull
    public final String getAnalyticsBookedSection() {
        return this.analyticsBookedSection;
    }

    @NotNull
    public final String getAnalyticsCountdownSection() {
        return this.analyticsCountdownSection;
    }

    @NotNull
    public final String getAnalyticsRecommendationSection() {
        return this.analyticsRecommendationSection;
    }

    @NotNull
    public final String getConflict() {
        return this.conflict;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final String getDashboard() {
        return this.dashboard;
    }

    @NotNull
    public final String getHomescreen() {
        return this.homescreen;
    }

    @NotNull
    public final String getItinerary() {
        return this.itinerary;
    }

    @NotNull
    public final String getModule() {
        return this.module;
    }

    @NotNull
    public final String getMultiple() {
        return this.multiple;
    }

    @NotNull
    public final String getNote() {
        return this.note;
    }

    @NotNull
    public final String getPartySizePlaceholder() {
        return this.partySizePlaceholder;
    }

    @NotNull
    public final String getPricePlaceholder() {
        return this.pricePlaceholder;
    }

    @NotNull
    public final String getPrimaryButton() {
        return this.primaryButton;
    }

    @NotNull
    public final String getPrimaryButtonEAOffer() {
        return this.primaryButtonEAOffer;
    }

    @NotNull
    public final String getPrimaryCTA() {
        return this.primaryCTA;
    }

    @NotNull
    public final String getProductList() {
        return this.productList;
    }

    @NotNull
    public final String getSList1() {
        return this.sList1;
    }

    @NotNull
    public final String getSecondaryButton() {
        return this.secondaryButton;
    }

    @NotNull
    public final String getSecondaryCta() {
        return this.secondaryCta;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getVqBackup() {
        return this.vqBackup;
    }

    @NotNull
    public final String getVqEmpty() {
        return this.vqEmpty;
    }

    @NotNull
    public final String getVqInQueue() {
        return this.vqInQueue;
    }

    @NotNull
    public final String getVqMultiple() {
        return this.vqMultiple;
    }

    @NotNull
    public final String getVqReleased() {
        return this.vqReleased;
    }

    @NotNull
    public final String getVqSummoned() {
        return this.vqSummoned;
    }

    @NotNull
    public final String getVqUnavail() {
        return this.vqUnavail;
    }

    public final void setAdditionalCtaEllipsis(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.additionalCtaEllipsis = str;
    }

    public final void setAnalyticsBookedSection(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.analyticsBookedSection = str;
    }

    public final void setAnalyticsCountdownSection(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.analyticsCountdownSection = str;
    }

    public final void setAnalyticsRecommendationSection(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.analyticsRecommendationSection = str;
    }

    public final void setConflict(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conflict = str;
    }

    public final void setContent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }

    public final void setDashboard(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dashboard = str;
    }

    public final void setHomescreen(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.homescreen = str;
    }

    public final void setItinerary(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.itinerary = str;
    }

    public final void setModule(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.module = str;
    }

    public final void setMultiple(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.multiple = str;
    }

    public final void setNote(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.note = str;
    }

    public final void setPartySizePlaceholder(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.partySizePlaceholder = str;
    }

    public final void setPricePlaceholder(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pricePlaceholder = str;
    }

    public final void setPrimaryButton(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.primaryButton = str;
    }

    public final void setPrimaryButtonEAOffer(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.primaryButtonEAOffer = str;
    }

    public final void setPrimaryCTA(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.primaryCTA = str;
    }

    public final void setProductList(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.productList = str;
    }

    public final void setSList1(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sList1 = str;
    }

    public final void setSecondaryButton(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.secondaryButton = str;
    }

    public final void setSecondaryCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.secondaryCta = str;
    }

    public final void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public final void setVqBackup(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vqBackup = str;
    }

    public final void setVqEmpty(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vqEmpty = str;
    }

    public final void setVqInQueue(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vqInQueue = str;
    }

    public final void setVqMultiple(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vqMultiple = str;
    }

    public final void setVqReleased(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vqReleased = str;
    }

    public final void setVqSummoned(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vqSummoned = str;
    }

    public final void setVqUnavail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vqUnavail = str;
    }
}
