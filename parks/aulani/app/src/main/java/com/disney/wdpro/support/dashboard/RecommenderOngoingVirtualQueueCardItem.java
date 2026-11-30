package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.ftue.FtueActivity;
import com.disney.wdpro.support.views.SecondaryButtonStyle;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bû\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u001fJ\t\u0010A\u001a\u00020\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010K\u001a\u00020\u0019HÆ\u0003J\t\u0010L\u001a\u00020\u0005HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\t\u0010N\u001a\u00020\u001dHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010T\u001a\u00020\u0005HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0087\u0002\u0010W\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010X\u001a\u00020Y2\b\u0010Z\u001a\u0004\u0018\u00010[HÖ\u0003J\t\u0010\\\u001a\u00020]HÖ\u0001J\t\u0010^\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010!R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010!R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b6\u00100R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010!R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010!R\u0014\u00109\u001a\u00020:X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b=\u0010!R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b>\u0010!R\u0014\u0010\u001c\u001a\u00020\u001dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@¨\u0006_"}, d2 = {"Lcom/disney/wdpro/support/dashboard/RecommenderOngoingVirtualQueueCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "imageBannerUrl", "headerIconId", "header", "title", "subtitle", "firstLineDescription", "firstLineBoldDescription", "secondLineDescription", "secondLineBoldDescription", "secondaryButtonStyle", "Lcom/disney/wdpro/support/views/SecondaryButtonStyle;", "titleImageUrl", "disclaimer", "primaryCTA", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCTA", "progressBarLottieURL", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "updatedAt", "", "analyticsListValue", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/views/SecondaryButtonStyle;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;Lcom/disney/wdpro/support/dashboard/Text;JLjava/lang/String;)V", "getAnalyticsListValue", "()Ljava/lang/String;", "getDisclaimer", "getDynamicModuleId", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getFirstLineBoldDescription", "getFirstLineDescription", "getHeader", "getHeaderIconId", "getImageBannerUrl", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getPrimaryCTA", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getProgressBarLottieURL", "getSecondLineBoldDescription", "getSecondLineDescription", "getSecondaryButtonStyle", "()Lcom/disney/wdpro/support/views/SecondaryButtonStyle;", "getSecondaryCTA", "getSourceGroupId", "getSubtitle", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTitle", "getTitleImageUrl", "getUpdatedAt", "()J", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RecommenderOngoingVirtualQueueCardItem extends CardItem {
    private final String analyticsListValue;
    private final String disclaimer;
    private final String dynamicModuleId;
    private final CardItem.Feature feature;
    private final String firstLineBoldDescription;
    private final String firstLineDescription;
    private final String header;
    private final String headerIconId;
    private final String imageBannerUrl;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final CTA primaryCTA;
    private final String progressBarLottieURL;
    private final String secondLineBoldDescription;
    private final String secondLineDescription;
    private final SecondaryButtonStyle secondaryButtonStyle;
    private final CTA secondaryCTA;
    private final String sourceGroupId;
    private final String subtitle;
    private final CardItem.Template templateType;
    private final String title;
    private final String titleImageUrl;
    private final long updatedAt;

    public static /* synthetic */ RecommenderOngoingVirtualQueueCardItem copy$default(RecommenderOngoingVirtualQueueCardItem recommenderOngoingVirtualQueueCardItem, CardItem.Module module, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, SecondaryButtonStyle secondaryButtonStyle, String str12, String str13, CTA cta, CTA cta2, String str14, CardItem.Feature feature, Text text, long j, String str15, int i, Object obj) {
        CardItem.Module moduleId = (i & 1) != 0 ? recommenderOngoingVirtualQueueCardItem.getModuleId() : module;
        return recommenderOngoingVirtualQueueCardItem.copy(moduleId, (i & 2) != 0 ? recommenderOngoingVirtualQueueCardItem.getDynamicModuleId() : str, (i & 4) != 0 ? recommenderOngoingVirtualQueueCardItem.getSourceGroupId() : str2, (i & 8) != 0 ? recommenderOngoingVirtualQueueCardItem.imageBannerUrl : str3, (i & 16) != 0 ? recommenderOngoingVirtualQueueCardItem.headerIconId : str4, (i & 32) != 0 ? recommenderOngoingVirtualQueueCardItem.header : str5, (i & 64) != 0 ? recommenderOngoingVirtualQueueCardItem.title : str6, (i & 128) != 0 ? recommenderOngoingVirtualQueueCardItem.subtitle : str7, (i & 256) != 0 ? recommenderOngoingVirtualQueueCardItem.firstLineDescription : str8, (i & 512) != 0 ? recommenderOngoingVirtualQueueCardItem.firstLineBoldDescription : str9, (i & 1024) != 0 ? recommenderOngoingVirtualQueueCardItem.secondLineDescription : str10, (i & 2048) != 0 ? recommenderOngoingVirtualQueueCardItem.secondLineBoldDescription : str11, (i & 4096) != 0 ? recommenderOngoingVirtualQueueCardItem.secondaryButtonStyle : secondaryButtonStyle, (i & 8192) != 0 ? recommenderOngoingVirtualQueueCardItem.titleImageUrl : str12, (i & 16384) != 0 ? recommenderOngoingVirtualQueueCardItem.disclaimer : str13, (i & DecoderReuseEvaluation.DISCARD_REASON_AUDIO_BYPASS_POSSIBLE) != 0 ? recommenderOngoingVirtualQueueCardItem.primaryCTA : cta, (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? recommenderOngoingVirtualQueueCardItem.secondaryCTA : cta2, (i & 131072) != 0 ? recommenderOngoingVirtualQueueCardItem.progressBarLottieURL : str14, (i & 262144) != 0 ? recommenderOngoingVirtualQueueCardItem.getFeature() : feature, (i & 524288) != 0 ? recommenderOngoingVirtualQueueCardItem.getModuleName() : text, (i & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? recommenderOngoingVirtualQueueCardItem.getUpdatedAt() : j, (i & 2097152) != 0 ? recommenderOngoingVirtualQueueCardItem.getAnalyticsListValue() : str15);
    }

    public final CardItem.Module component1() {
        return getModuleId();
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getFirstLineBoldDescription() {
        return this.firstLineBoldDescription;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSecondLineDescription() {
        return this.secondLineDescription;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSecondLineBoldDescription() {
        return this.secondLineBoldDescription;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final SecondaryButtonStyle getSecondaryButtonStyle() {
        return this.secondaryButtonStyle;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getTitleImageUrl() {
        return this.titleImageUrl;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final CTA getPrimaryCTA() {
        return this.primaryCTA;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final CTA getSecondaryCTA() {
        return this.secondaryCTA;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getProgressBarLottieURL() {
        return this.progressBarLottieURL;
    }

    public final CardItem.Feature component19() {
        return getFeature();
    }

    public final String component2() {
        return getDynamicModuleId();
    }

    public final Text component20() {
        return getModuleName();
    }

    public final long component21() {
        return getUpdatedAt();
    }

    public final String component22() {
        return getAnalyticsListValue();
    }

    public final String component3() {
        return getSourceGroupId();
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageBannerUrl() {
        return this.imageBannerUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHeaderIconId() {
        return this.headerIconId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFirstLineDescription() {
        return this.firstLineDescription;
    }

    public final RecommenderOngoingVirtualQueueCardItem copy(CardItem.Module moduleId, String dynamicModuleId, String sourceGroupId, String imageBannerUrl, String headerIconId, String header, String title, String subtitle, String firstLineDescription, String firstLineBoldDescription, String secondLineDescription, String secondLineBoldDescription, SecondaryButtonStyle secondaryButtonStyle, String titleImageUrl, String disclaimer, CTA primaryCTA, CTA secondaryCTA, String progressBarLottieURL, CardItem.Feature feature, Text moduleName, long updatedAt, String analyticsListValue) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        return new RecommenderOngoingVirtualQueueCardItem(moduleId, dynamicModuleId, sourceGroupId, imageBannerUrl, headerIconId, header, title, subtitle, firstLineDescription, firstLineBoldDescription, secondLineDescription, secondLineBoldDescription, secondaryButtonStyle, titleImageUrl, disclaimer, primaryCTA, secondaryCTA, progressBarLottieURL, feature, moduleName, updatedAt, analyticsListValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderOngoingVirtualQueueCardItem)) {
            return false;
        }
        RecommenderOngoingVirtualQueueCardItem recommenderOngoingVirtualQueueCardItem = (RecommenderOngoingVirtualQueueCardItem) other;
        return getModuleId() == recommenderOngoingVirtualQueueCardItem.getModuleId() && Intrinsics.areEqual(getDynamicModuleId(), recommenderOngoingVirtualQueueCardItem.getDynamicModuleId()) && Intrinsics.areEqual(getSourceGroupId(), recommenderOngoingVirtualQueueCardItem.getSourceGroupId()) && Intrinsics.areEqual(this.imageBannerUrl, recommenderOngoingVirtualQueueCardItem.imageBannerUrl) && Intrinsics.areEqual(this.headerIconId, recommenderOngoingVirtualQueueCardItem.headerIconId) && Intrinsics.areEqual(this.header, recommenderOngoingVirtualQueueCardItem.header) && Intrinsics.areEqual(this.title, recommenderOngoingVirtualQueueCardItem.title) && Intrinsics.areEqual(this.subtitle, recommenderOngoingVirtualQueueCardItem.subtitle) && Intrinsics.areEqual(this.firstLineDescription, recommenderOngoingVirtualQueueCardItem.firstLineDescription) && Intrinsics.areEqual(this.firstLineBoldDescription, recommenderOngoingVirtualQueueCardItem.firstLineBoldDescription) && Intrinsics.areEqual(this.secondLineDescription, recommenderOngoingVirtualQueueCardItem.secondLineDescription) && Intrinsics.areEqual(this.secondLineBoldDescription, recommenderOngoingVirtualQueueCardItem.secondLineBoldDescription) && this.secondaryButtonStyle == recommenderOngoingVirtualQueueCardItem.secondaryButtonStyle && Intrinsics.areEqual(this.titleImageUrl, recommenderOngoingVirtualQueueCardItem.titleImageUrl) && Intrinsics.areEqual(this.disclaimer, recommenderOngoingVirtualQueueCardItem.disclaimer) && Intrinsics.areEqual(this.primaryCTA, recommenderOngoingVirtualQueueCardItem.primaryCTA) && Intrinsics.areEqual(this.secondaryCTA, recommenderOngoingVirtualQueueCardItem.secondaryCTA) && Intrinsics.areEqual(this.progressBarLottieURL, recommenderOngoingVirtualQueueCardItem.progressBarLottieURL) && getFeature() == recommenderOngoingVirtualQueueCardItem.getFeature() && Intrinsics.areEqual(getModuleName(), recommenderOngoingVirtualQueueCardItem.getModuleName()) && getUpdatedAt() == recommenderOngoingVirtualQueueCardItem.getUpdatedAt() && Intrinsics.areEqual(getAnalyticsListValue(), recommenderOngoingVirtualQueueCardItem.getAnalyticsListValue());
    }

    public int hashCode() {
        int iHashCode = ((((getModuleId().hashCode() * 31) + getDynamicModuleId().hashCode()) * 31) + (getSourceGroupId() == null ? 0 : getSourceGroupId().hashCode())) * 31;
        String str = this.imageBannerUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.headerIconId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.header;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.title.hashCode()) * 31;
        String str4 = this.subtitle;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.firstLineDescription;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.firstLineBoldDescription;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.secondLineDescription;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.secondLineBoldDescription;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        SecondaryButtonStyle secondaryButtonStyle = this.secondaryButtonStyle;
        int iHashCode10 = (iHashCode9 + (secondaryButtonStyle == null ? 0 : secondaryButtonStyle.hashCode())) * 31;
        String str9 = this.titleImageUrl;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.disclaimer;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        CTA cta = this.primaryCTA;
        int iHashCode13 = (iHashCode12 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCTA;
        int iHashCode14 = (iHashCode13 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        String str11 = this.progressBarLottieURL;
        return ((((((((iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31) + getFeature().hashCode()) * 31) + (getModuleName() == null ? 0 : getModuleName().hashCode())) * 31) + Long.hashCode(getUpdatedAt())) * 31) + (getAnalyticsListValue() != null ? getAnalyticsListValue().hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RecommenderOngoingVirtualQueueCardItem(moduleId=");
        sb.append(getModuleId()).append(", dynamicModuleId=").append(getDynamicModuleId()).append(", sourceGroupId=").append(getSourceGroupId()).append(", imageBannerUrl=").append(this.imageBannerUrl).append(", headerIconId=").append(this.headerIconId).append(", header=").append(this.header).append(", title=").append(this.title).append(", subtitle=").append(this.subtitle).append(", firstLineDescription=").append(this.firstLineDescription).append(", firstLineBoldDescription=").append(this.firstLineBoldDescription).append(", secondLineDescription=").append(this.secondLineDescription).append(", secondLineBoldDescription=");
        sb.append(this.secondLineBoldDescription).append(", secondaryButtonStyle=").append(this.secondaryButtonStyle).append(", titleImageUrl=").append(this.titleImageUrl).append(", disclaimer=").append(this.disclaimer).append(", primaryCTA=").append(this.primaryCTA).append(", secondaryCTA=").append(this.secondaryCTA).append(", progressBarLottieURL=").append(this.progressBarLottieURL).append(", feature=").append(getFeature()).append(", moduleName=").append(getModuleName()).append(", updatedAt=").append(getUpdatedAt()).append(", analyticsListValue=").append(getAnalyticsListValue()).append(')');
        return sb.toString();
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    public /* synthetic */ RecommenderOngoingVirtualQueueCardItem(CardItem.Module module, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, SecondaryButtonStyle secondaryButtonStyle, String str12, String str13, CTA cta, CTA cta2, String str14, CardItem.Feature feature, Text text, long j, String str15, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, str6, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? null : str8, (i & 512) != 0 ? null : str9, (i & 1024) != 0 ? null : str10, (i & 2048) != 0 ? null : str11, (i & 4096) != 0 ? SecondaryButtonStyle.regular : secondaryButtonStyle, (i & 8192) != 0 ? null : str12, (i & 16384) != 0 ? null : str13, (32768 & i) != 0 ? null : cta, (65536 & i) != 0 ? null : cta2, (131072 & i) != 0 ? null : str14, (262144 & i) != 0 ? CardItem.Feature.DASHBOARD : feature, text, j, (i & 2097152) != 0 ? null : str15);
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    public final String getImageBannerUrl() {
        return this.imageBannerUrl;
    }

    public final String getHeaderIconId() {
        return this.headerIconId;
    }

    public final String getHeader() {
        return this.header;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getFirstLineDescription() {
        return this.firstLineDescription;
    }

    public final String getFirstLineBoldDescription() {
        return this.firstLineBoldDescription;
    }

    public final String getSecondLineDescription() {
        return this.secondLineDescription;
    }

    public final String getSecondLineBoldDescription() {
        return this.secondLineBoldDescription;
    }

    public final SecondaryButtonStyle getSecondaryButtonStyle() {
        return this.secondaryButtonStyle;
    }

    public final String getTitleImageUrl() {
        return this.titleImageUrl;
    }

    public final String getDisclaimer() {
        return this.disclaimer;
    }

    public final CTA getPrimaryCTA() {
        return this.primaryCTA;
    }

    public final CTA getSecondaryCTA() {
        return this.secondaryCTA;
    }

    public final String getProgressBarLottieURL() {
        return this.progressBarLottieURL;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public Text getModuleName() {
        return this.moduleName;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public long getUpdatedAt() {
        return this.updatedAt;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommenderOngoingVirtualQueueCardItem(CardItem.Module module, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, SecondaryButtonStyle secondaryButtonStyle, String str12, String str13, CTA cta, CTA cta2, String str14, CardItem.Feature feature, Text text, long j, String str15) {
        super(null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(str6, "title");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.imageBannerUrl = str3;
        this.headerIconId = str4;
        this.header = str5;
        this.title = str6;
        this.subtitle = str7;
        this.firstLineDescription = str8;
        this.firstLineBoldDescription = str9;
        this.secondLineDescription = str10;
        this.secondLineBoldDescription = str11;
        this.secondaryButtonStyle = secondaryButtonStyle;
        this.titleImageUrl = str12;
        this.disclaimer = str13;
        this.primaryCTA = cta;
        this.secondaryCTA = cta2;
        this.progressBarLottieURL = str14;
        this.feature = feature;
        this.moduleName = text;
        this.updatedAt = j;
        this.analyticsListValue = str15;
        this.templateType = CardItem.Template.ONGOING_VIRTUAL_QUEUE;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }
}
