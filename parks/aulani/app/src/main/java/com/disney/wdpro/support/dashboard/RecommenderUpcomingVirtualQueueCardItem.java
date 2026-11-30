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
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÛ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u001eJ\t\u0010?\u001a\u00020\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\t\u0010H\u001a\u00020\u0018HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\t\u0010J\u001a\u00020\u0005HÆ\u0003J\t\u0010K\u001a\u00020\u001cHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010N\u001a\u00020\u0005HÆ\u0003J\t\u0010O\u001a\u00020\u0005HÆ\u0003J\t\u0010P\u001a\u00020\u0005HÆ\u0003J\t\u0010Q\u001a\u00020\u0005HÆ\u0003J\t\u0010R\u001a\u00020\u0005HÆ\u0003J\t\u0010S\u001a\u00020\u0005HÆ\u0003Jñ\u0001\u0010T\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010U\u001a\u00020V2\b\u0010W\u001a\u0004\u0018\u00010XHÖ\u0003J\t\u0010Y\u001a\u00020ZHÖ\u0001J\t\u0010[\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010 R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010 R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010 R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010 R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b6\u00101R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010 R\u0014\u00108\u001a\u000209X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u0010 R\u0014\u0010\u001b\u001a\u00020\u001cX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>¨\u0006\\"}, d2 = {"Lcom/disney/wdpro/support/dashboard/RecommenderUpcomingVirtualQueueCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "headerIconId", "backgroundGradientStart", "backgroundGradientEnd", "backgroundImageUrl", "header", "title", "descriptionIconId", "firstLineDescription", "firstLineBoldDescription", "secondLineDescription", "secondLineDescriptionBold", "secondaryButtonStyle", "Lcom/disney/wdpro/support/views/SecondaryButtonStyle;", "primaryCTA", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCTA", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "updatedAt", "", "analyticsListValue", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/views/SecondaryButtonStyle;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;Lcom/disney/wdpro/support/dashboard/Text;JLjava/lang/String;)V", "getAnalyticsListValue", "()Ljava/lang/String;", "getBackgroundGradientEnd", "getBackgroundGradientStart", "getBackgroundImageUrl", "getDescriptionIconId", "getDynamicModuleId", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getFirstLineBoldDescription", "getFirstLineDescription", "getHeader", "getHeaderIconId", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getPrimaryCTA", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getSecondLineDescription", "getSecondLineDescriptionBold", "getSecondaryButtonStyle", "()Lcom/disney/wdpro/support/views/SecondaryButtonStyle;", "getSecondaryCTA", "getSourceGroupId", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTitle", "getUpdatedAt", "()J", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RecommenderUpcomingVirtualQueueCardItem extends CardItem {
    private final String analyticsListValue;
    private final String backgroundGradientEnd;
    private final String backgroundGradientStart;
    private final String backgroundImageUrl;
    private final String descriptionIconId;
    private final String dynamicModuleId;
    private final CardItem.Feature feature;
    private final String firstLineBoldDescription;
    private final String firstLineDescription;
    private final String header;
    private final String headerIconId;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final CTA primaryCTA;
    private final String secondLineDescription;
    private final String secondLineDescriptionBold;
    private final SecondaryButtonStyle secondaryButtonStyle;
    private final CTA secondaryCTA;
    private final String sourceGroupId;
    private final CardItem.Template templateType;
    private final String title;
    private final long updatedAt;

    public static /* synthetic */ RecommenderUpcomingVirtualQueueCardItem copy$default(RecommenderUpcomingVirtualQueueCardItem recommenderUpcomingVirtualQueueCardItem, CardItem.Module module, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, SecondaryButtonStyle secondaryButtonStyle, CTA cta, CTA cta2, CardItem.Feature feature, Text text, long j, String str14, int i, Object obj) {
        CardItem.Module moduleId = (i & 1) != 0 ? recommenderUpcomingVirtualQueueCardItem.getModuleId() : module;
        return recommenderUpcomingVirtualQueueCardItem.copy(moduleId, (i & 2) != 0 ? recommenderUpcomingVirtualQueueCardItem.getDynamicModuleId() : str, (i & 4) != 0 ? recommenderUpcomingVirtualQueueCardItem.getSourceGroupId() : str2, (i & 8) != 0 ? recommenderUpcomingVirtualQueueCardItem.headerIconId : str3, (i & 16) != 0 ? recommenderUpcomingVirtualQueueCardItem.backgroundGradientStart : str4, (i & 32) != 0 ? recommenderUpcomingVirtualQueueCardItem.backgroundGradientEnd : str5, (i & 64) != 0 ? recommenderUpcomingVirtualQueueCardItem.backgroundImageUrl : str6, (i & 128) != 0 ? recommenderUpcomingVirtualQueueCardItem.header : str7, (i & 256) != 0 ? recommenderUpcomingVirtualQueueCardItem.title : str8, (i & 512) != 0 ? recommenderUpcomingVirtualQueueCardItem.descriptionIconId : str9, (i & 1024) != 0 ? recommenderUpcomingVirtualQueueCardItem.firstLineDescription : str10, (i & 2048) != 0 ? recommenderUpcomingVirtualQueueCardItem.firstLineBoldDescription : str11, (i & 4096) != 0 ? recommenderUpcomingVirtualQueueCardItem.secondLineDescription : str12, (i & 8192) != 0 ? recommenderUpcomingVirtualQueueCardItem.secondLineDescriptionBold : str13, (i & 16384) != 0 ? recommenderUpcomingVirtualQueueCardItem.secondaryButtonStyle : secondaryButtonStyle, (i & DecoderReuseEvaluation.DISCARD_REASON_AUDIO_BYPASS_POSSIBLE) != 0 ? recommenderUpcomingVirtualQueueCardItem.primaryCTA : cta, (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? recommenderUpcomingVirtualQueueCardItem.secondaryCTA : cta2, (i & 131072) != 0 ? recommenderUpcomingVirtualQueueCardItem.getFeature() : feature, (i & 262144) != 0 ? recommenderUpcomingVirtualQueueCardItem.getModuleName() : text, (i & 524288) != 0 ? recommenderUpcomingVirtualQueueCardItem.getUpdatedAt() : j, (i & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? recommenderUpcomingVirtualQueueCardItem.getAnalyticsListValue() : str14);
    }

    public final CardItem.Module component1() {
        return getModuleId();
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDescriptionIconId() {
        return this.descriptionIconId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFirstLineDescription() {
        return this.firstLineDescription;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getFirstLineBoldDescription() {
        return this.firstLineBoldDescription;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSecondLineDescription() {
        return this.secondLineDescription;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSecondLineDescriptionBold() {
        return this.secondLineDescriptionBold;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final SecondaryButtonStyle getSecondaryButtonStyle() {
        return this.secondaryButtonStyle;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final CTA getPrimaryCTA() {
        return this.primaryCTA;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final CTA getSecondaryCTA() {
        return this.secondaryCTA;
    }

    public final CardItem.Feature component18() {
        return getFeature();
    }

    public final Text component19() {
        return getModuleName();
    }

    public final String component2() {
        return getDynamicModuleId();
    }

    public final long component20() {
        return getUpdatedAt();
    }

    public final String component21() {
        return getAnalyticsListValue();
    }

    public final String component3() {
        return getSourceGroupId();
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHeaderIconId() {
        return this.headerIconId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBackgroundGradientStart() {
        return this.backgroundGradientStart;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBackgroundGradientEnd() {
        return this.backgroundGradientEnd;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final RecommenderUpcomingVirtualQueueCardItem copy(CardItem.Module moduleId, String dynamicModuleId, String sourceGroupId, String headerIconId, String backgroundGradientStart, String backgroundGradientEnd, String backgroundImageUrl, String header, String title, String descriptionIconId, String firstLineDescription, String firstLineBoldDescription, String secondLineDescription, String secondLineDescriptionBold, SecondaryButtonStyle secondaryButtonStyle, CTA primaryCTA, CTA secondaryCTA, CardItem.Feature feature, Text moduleName, long updatedAt, String analyticsListValue) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(headerIconId, "headerIconId");
        Intrinsics.checkNotNullParameter(backgroundGradientStart, "backgroundGradientStart");
        Intrinsics.checkNotNullParameter(backgroundGradientEnd, "backgroundGradientEnd");
        Intrinsics.checkNotNullParameter(backgroundImageUrl, "backgroundImageUrl");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        return new RecommenderUpcomingVirtualQueueCardItem(moduleId, dynamicModuleId, sourceGroupId, headerIconId, backgroundGradientStart, backgroundGradientEnd, backgroundImageUrl, header, title, descriptionIconId, firstLineDescription, firstLineBoldDescription, secondLineDescription, secondLineDescriptionBold, secondaryButtonStyle, primaryCTA, secondaryCTA, feature, moduleName, updatedAt, analyticsListValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderUpcomingVirtualQueueCardItem)) {
            return false;
        }
        RecommenderUpcomingVirtualQueueCardItem recommenderUpcomingVirtualQueueCardItem = (RecommenderUpcomingVirtualQueueCardItem) other;
        return getModuleId() == recommenderUpcomingVirtualQueueCardItem.getModuleId() && Intrinsics.areEqual(getDynamicModuleId(), recommenderUpcomingVirtualQueueCardItem.getDynamicModuleId()) && Intrinsics.areEqual(getSourceGroupId(), recommenderUpcomingVirtualQueueCardItem.getSourceGroupId()) && Intrinsics.areEqual(this.headerIconId, recommenderUpcomingVirtualQueueCardItem.headerIconId) && Intrinsics.areEqual(this.backgroundGradientStart, recommenderUpcomingVirtualQueueCardItem.backgroundGradientStart) && Intrinsics.areEqual(this.backgroundGradientEnd, recommenderUpcomingVirtualQueueCardItem.backgroundGradientEnd) && Intrinsics.areEqual(this.backgroundImageUrl, recommenderUpcomingVirtualQueueCardItem.backgroundImageUrl) && Intrinsics.areEqual(this.header, recommenderUpcomingVirtualQueueCardItem.header) && Intrinsics.areEqual(this.title, recommenderUpcomingVirtualQueueCardItem.title) && Intrinsics.areEqual(this.descriptionIconId, recommenderUpcomingVirtualQueueCardItem.descriptionIconId) && Intrinsics.areEqual(this.firstLineDescription, recommenderUpcomingVirtualQueueCardItem.firstLineDescription) && Intrinsics.areEqual(this.firstLineBoldDescription, recommenderUpcomingVirtualQueueCardItem.firstLineBoldDescription) && Intrinsics.areEqual(this.secondLineDescription, recommenderUpcomingVirtualQueueCardItem.secondLineDescription) && Intrinsics.areEqual(this.secondLineDescriptionBold, recommenderUpcomingVirtualQueueCardItem.secondLineDescriptionBold) && this.secondaryButtonStyle == recommenderUpcomingVirtualQueueCardItem.secondaryButtonStyle && Intrinsics.areEqual(this.primaryCTA, recommenderUpcomingVirtualQueueCardItem.primaryCTA) && Intrinsics.areEqual(this.secondaryCTA, recommenderUpcomingVirtualQueueCardItem.secondaryCTA) && getFeature() == recommenderUpcomingVirtualQueueCardItem.getFeature() && Intrinsics.areEqual(getModuleName(), recommenderUpcomingVirtualQueueCardItem.getModuleName()) && getUpdatedAt() == recommenderUpcomingVirtualQueueCardItem.getUpdatedAt() && Intrinsics.areEqual(getAnalyticsListValue(), recommenderUpcomingVirtualQueueCardItem.getAnalyticsListValue());
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((getModuleId().hashCode() * 31) + getDynamicModuleId().hashCode()) * 31) + (getSourceGroupId() == null ? 0 : getSourceGroupId().hashCode())) * 31) + this.headerIconId.hashCode()) * 31) + this.backgroundGradientStart.hashCode()) * 31) + this.backgroundGradientEnd.hashCode()) * 31) + this.backgroundImageUrl.hashCode()) * 31) + this.header.hashCode()) * 31) + this.title.hashCode()) * 31;
        String str = this.descriptionIconId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.firstLineDescription;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.firstLineBoldDescription;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.secondLineDescription;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.secondLineDescriptionBold;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        SecondaryButtonStyle secondaryButtonStyle = this.secondaryButtonStyle;
        int iHashCode7 = (iHashCode6 + (secondaryButtonStyle == null ? 0 : secondaryButtonStyle.hashCode())) * 31;
        CTA cta = this.primaryCTA;
        int iHashCode8 = (iHashCode7 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCTA;
        return ((((((((iHashCode8 + (cta2 == null ? 0 : cta2.hashCode())) * 31) + getFeature().hashCode()) * 31) + (getModuleName() == null ? 0 : getModuleName().hashCode())) * 31) + Long.hashCode(getUpdatedAt())) * 31) + (getAnalyticsListValue() != null ? getAnalyticsListValue().hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RecommenderUpcomingVirtualQueueCardItem(moduleId=");
        sb.append(getModuleId()).append(", dynamicModuleId=").append(getDynamicModuleId()).append(", sourceGroupId=").append(getSourceGroupId()).append(", headerIconId=").append(this.headerIconId).append(", backgroundGradientStart=").append(this.backgroundGradientStart).append(", backgroundGradientEnd=").append(this.backgroundGradientEnd).append(", backgroundImageUrl=").append(this.backgroundImageUrl).append(", header=").append(this.header).append(", title=").append(this.title).append(", descriptionIconId=").append(this.descriptionIconId).append(", firstLineDescription=").append(this.firstLineDescription).append(", firstLineBoldDescription=");
        sb.append(this.firstLineBoldDescription).append(", secondLineDescription=").append(this.secondLineDescription).append(", secondLineDescriptionBold=").append(this.secondLineDescriptionBold).append(", secondaryButtonStyle=").append(this.secondaryButtonStyle).append(", primaryCTA=").append(this.primaryCTA).append(", secondaryCTA=").append(this.secondaryCTA).append(", feature=").append(getFeature()).append(", moduleName=").append(getModuleName()).append(", updatedAt=").append(getUpdatedAt()).append(", analyticsListValue=").append(getAnalyticsListValue()).append(')');
        return sb.toString();
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    public /* synthetic */ RecommenderUpcomingVirtualQueueCardItem(CardItem.Module module, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, SecondaryButtonStyle secondaryButtonStyle, CTA cta, CTA cta2, CardItem.Feature feature, Text text, long j, String str14, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, str3, str4, str5, str6, str7, str8, (i & 512) != 0 ? null : str9, (i & 1024) != 0 ? null : str10, (i & 2048) != 0 ? null : str11, (i & 4096) != 0 ? null : str12, (i & 8192) != 0 ? null : str13, (i & 16384) != 0 ? SecondaryButtonStyle.regular : secondaryButtonStyle, (32768 & i) != 0 ? null : cta, (65536 & i) != 0 ? null : cta2, (131072 & i) != 0 ? CardItem.Feature.DASHBOARD : feature, text, j, (i & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? null : str14);
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    public final String getHeaderIconId() {
        return this.headerIconId;
    }

    public final String getBackgroundGradientStart() {
        return this.backgroundGradientStart;
    }

    public final String getBackgroundGradientEnd() {
        return this.backgroundGradientEnd;
    }

    public final String getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    public final String getHeader() {
        return this.header;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getDescriptionIconId() {
        return this.descriptionIconId;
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

    public final String getSecondLineDescriptionBold() {
        return this.secondLineDescriptionBold;
    }

    public final SecondaryButtonStyle getSecondaryButtonStyle() {
        return this.secondaryButtonStyle;
    }

    public final CTA getPrimaryCTA() {
        return this.primaryCTA;
    }

    public final CTA getSecondaryCTA() {
        return this.secondaryCTA;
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
    public RecommenderUpcomingVirtualQueueCardItem(CardItem.Module module, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, SecondaryButtonStyle secondaryButtonStyle, CTA cta, CTA cta2, CardItem.Feature feature, Text text, long j, String str14) {
        super(null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(str3, "headerIconId");
        Intrinsics.checkNotNullParameter(str4, "backgroundGradientStart");
        Intrinsics.checkNotNullParameter(str5, "backgroundGradientEnd");
        Intrinsics.checkNotNullParameter(str6, "backgroundImageUrl");
        Intrinsics.checkNotNullParameter(str7, "header");
        Intrinsics.checkNotNullParameter(str8, "title");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.headerIconId = str3;
        this.backgroundGradientStart = str4;
        this.backgroundGradientEnd = str5;
        this.backgroundImageUrl = str6;
        this.header = str7;
        this.title = str8;
        this.descriptionIconId = str9;
        this.firstLineDescription = str10;
        this.firstLineBoldDescription = str11;
        this.secondLineDescription = str12;
        this.secondLineDescriptionBold = str13;
        this.secondaryButtonStyle = secondaryButtonStyle;
        this.primaryCTA = cta;
        this.secondaryCTA = cta2;
        this.feature = feature;
        this.moduleName = text;
        this.updatedAt = j;
        this.analyticsListValue = str14;
        this.templateType = CardItem.Template.UPCOMING_VIRTUAL_QUEUE;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }
}
