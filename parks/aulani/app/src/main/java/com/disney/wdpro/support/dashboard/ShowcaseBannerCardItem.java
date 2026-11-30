package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.ftue.FtueActivity;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÑ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u000f\u0012\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u001b¢\u0006\u0002\u0010\u001cJ\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u000fHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010'J\u0017\u0010I\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0019HÆ\u0003J\t\u0010J\u001a\u00020\u001bHÆ\u0003J\t\u0010K\u001a\u00020\u0005HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jê\u0001\u0010S\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001bHÆ\u0001¢\u0006\u0002\u0010TJ\u0013\u0010U\u001a\u00020\u000f2\b\u0010V\u001a\u0004\u0018\u00010WHÖ\u0003J\t\u0010X\u001a\u00020YHÖ\u0001J\t\u0010Z\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001eR\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u001f\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b4\u0010/R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b5\u0010/R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u001eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b7\u00103R\u0014\u00108\u001a\u000209X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b<\u00103R\u0014\u0010=\u001a\u00020>X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@¨\u0006["}, d2 = {"Lcom/disney/wdpro/support/dashboard/ShowcaseBannerCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "analyticsListValue", "title", "subtitle", "backgroundGradientStart", "backgroundGradientEnd", "backgroundImageFillsSpace", "", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "backgroundImageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "moduleCta", "darkMode", "impressionTrackingAnalytics", "", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/Boolean;Ljava/util/Map;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;)V", "getAnalyticsListValue", "()Ljava/lang/String;", "getBackgroundColor", "getBackgroundGradientEnd", "getBackgroundGradientStart", "getBackgroundImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getBackgroundImageFillsSpace", "()Z", "getDarkMode", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDynamicModuleId", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getImpressionTrackingAnalytics", "()Ljava/util/Map;", "getModuleCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getPrimaryCta", "getSecondaryCta", "getSourceGroupId", "getSubtitle", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTitle", "updatedAt", "", "getUpdatedAt", "()J", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/Boolean;Ljava/util/Map;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;)Lcom/disney/wdpro/support/dashboard/ShowcaseBannerCardItem;", "equals", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ShowcaseBannerCardItem extends CardItem {
    private final String analyticsListValue;
    private final String backgroundColor;
    private final String backgroundGradientEnd;
    private final String backgroundGradientStart;
    private final ImageDefinition backgroundImageDefinition;
    private final boolean backgroundImageFillsSpace;
    private final Boolean darkMode;
    private final String dynamicModuleId;
    private final CardItem.Feature feature;
    private final Map<String, String> impressionTrackingAnalytics;
    private final CTA moduleCta;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final CTA primaryCta;
    private final CTA secondaryCta;
    private final String sourceGroupId;
    private final Text subtitle;
    private final CardItem.Template templateType;
    private final Text title;
    private final long updatedAt;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShowcaseBannerCardItem copy$default(ShowcaseBannerCardItem showcaseBannerCardItem, CardItem.Module module, String str, String str2, Text text, String str3, Text text2, Text text3, String str4, String str5, boolean z, String str6, ImageDefinition imageDefinition, CTA cta, CTA cta2, CTA cta3, Boolean bool, Map map, CardItem.Feature feature, int i, Object obj) {
        CardItem.Module moduleId = (i & 1) != 0 ? showcaseBannerCardItem.getModuleId() : module;
        return showcaseBannerCardItem.copy(moduleId, (i & 2) != 0 ? showcaseBannerCardItem.getDynamicModuleId() : str, (i & 4) != 0 ? showcaseBannerCardItem.getSourceGroupId() : str2, (i & 8) != 0 ? showcaseBannerCardItem.getModuleName() : text, (i & 16) != 0 ? showcaseBannerCardItem.getAnalyticsListValue() : str3, (i & 32) != 0 ? showcaseBannerCardItem.title : text2, (i & 64) != 0 ? showcaseBannerCardItem.subtitle : text3, (i & 128) != 0 ? showcaseBannerCardItem.backgroundGradientStart : str4, (i & 256) != 0 ? showcaseBannerCardItem.backgroundGradientEnd : str5, (i & 512) != 0 ? showcaseBannerCardItem.backgroundImageFillsSpace : z, (i & 1024) != 0 ? showcaseBannerCardItem.backgroundColor : str6, (i & 2048) != 0 ? showcaseBannerCardItem.backgroundImageDefinition : imageDefinition, (i & 4096) != 0 ? showcaseBannerCardItem.primaryCta : cta, (i & 8192) != 0 ? showcaseBannerCardItem.secondaryCta : cta2, (i & 16384) != 0 ? showcaseBannerCardItem.moduleCta : cta3, (i & DecoderReuseEvaluation.DISCARD_REASON_AUDIO_BYPASS_POSSIBLE) != 0 ? showcaseBannerCardItem.darkMode : bool, (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? showcaseBannerCardItem.impressionTrackingAnalytics : map, (i & 131072) != 0 ? showcaseBannerCardItem.getFeature() : feature);
    }

    public final CardItem.Module component1() {
        return getModuleId();
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getBackgroundImageFillsSpace() {
        return this.backgroundImageFillsSpace;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final ImageDefinition getBackgroundImageDefinition() {
        return this.backgroundImageDefinition;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Boolean getDarkMode() {
        return this.darkMode;
    }

    public final Map<String, String> component17() {
        return this.impressionTrackingAnalytics;
    }

    public final CardItem.Feature component18() {
        return getFeature();
    }

    public final String component2() {
        return getDynamicModuleId();
    }

    public final String component3() {
        return getSourceGroupId();
    }

    public final Text component4() {
        return getModuleName();
    }

    public final String component5() {
        return getAnalyticsListValue();
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Text getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBackgroundGradientStart() {
        return this.backgroundGradientStart;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBackgroundGradientEnd() {
        return this.backgroundGradientEnd;
    }

    public final ShowcaseBannerCardItem copy(CardItem.Module moduleId, String dynamicModuleId, String sourceGroupId, Text moduleName, String analyticsListValue, Text title, Text subtitle, String backgroundGradientStart, String backgroundGradientEnd, boolean backgroundImageFillsSpace, String backgroundColor, ImageDefinition backgroundImageDefinition, CTA primaryCta, CTA secondaryCta, CTA moduleCta, Boolean darkMode, Map<String, String> impressionTrackingAnalytics, CardItem.Feature feature) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        return new ShowcaseBannerCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, analyticsListValue, title, subtitle, backgroundGradientStart, backgroundGradientEnd, backgroundImageFillsSpace, backgroundColor, backgroundImageDefinition, primaryCta, secondaryCta, moduleCta, darkMode, impressionTrackingAnalytics, feature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowcaseBannerCardItem)) {
            return false;
        }
        ShowcaseBannerCardItem showcaseBannerCardItem = (ShowcaseBannerCardItem) other;
        return getModuleId() == showcaseBannerCardItem.getModuleId() && Intrinsics.areEqual(getDynamicModuleId(), showcaseBannerCardItem.getDynamicModuleId()) && Intrinsics.areEqual(getSourceGroupId(), showcaseBannerCardItem.getSourceGroupId()) && Intrinsics.areEqual(getModuleName(), showcaseBannerCardItem.getModuleName()) && Intrinsics.areEqual(getAnalyticsListValue(), showcaseBannerCardItem.getAnalyticsListValue()) && Intrinsics.areEqual(this.title, showcaseBannerCardItem.title) && Intrinsics.areEqual(this.subtitle, showcaseBannerCardItem.subtitle) && Intrinsics.areEqual(this.backgroundGradientStart, showcaseBannerCardItem.backgroundGradientStart) && Intrinsics.areEqual(this.backgroundGradientEnd, showcaseBannerCardItem.backgroundGradientEnd) && this.backgroundImageFillsSpace == showcaseBannerCardItem.backgroundImageFillsSpace && Intrinsics.areEqual(this.backgroundColor, showcaseBannerCardItem.backgroundColor) && Intrinsics.areEqual(this.backgroundImageDefinition, showcaseBannerCardItem.backgroundImageDefinition) && Intrinsics.areEqual(this.primaryCta, showcaseBannerCardItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, showcaseBannerCardItem.secondaryCta) && Intrinsics.areEqual(this.moduleCta, showcaseBannerCardItem.moduleCta) && Intrinsics.areEqual(this.darkMode, showcaseBannerCardItem.darkMode) && Intrinsics.areEqual(this.impressionTrackingAnalytics, showcaseBannerCardItem.impressionTrackingAnalytics) && getFeature() == showcaseBannerCardItem.getFeature();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [int] */
    /* JADX WARN: Type inference failed for: r1v27, types: [int] */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v61 */
    public int hashCode() {
        int iHashCode = ((((((((getModuleId().hashCode() * 31) + getDynamicModuleId().hashCode()) * 31) + (getSourceGroupId() == null ? 0 : getSourceGroupId().hashCode())) * 31) + (getModuleName() == null ? 0 : getModuleName().hashCode())) * 31) + (getAnalyticsListValue() == null ? 0 : getAnalyticsListValue().hashCode())) * 31;
        Text text = this.title;
        int iHashCode2 = (iHashCode + (text == null ? 0 : text.hashCode())) * 31;
        Text text2 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (text2 == null ? 0 : text2.hashCode())) * 31;
        String str = this.backgroundGradientStart;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.backgroundGradientEnd;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        boolean z = this.backgroundImageFillsSpace;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode5 + r1) * 31;
        String str3 = this.backgroundColor;
        int iHashCode6 = (i + (str3 == null ? 0 : str3.hashCode())) * 31;
        ImageDefinition imageDefinition = this.backgroundImageDefinition;
        int iHashCode7 = (iHashCode6 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        CTA cta = this.primaryCta;
        int iHashCode8 = (iHashCode7 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode9 = (iHashCode8 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        CTA cta3 = this.moduleCta;
        int iHashCode10 = (iHashCode9 + (cta3 == null ? 0 : cta3.hashCode())) * 31;
        Boolean bool = this.darkMode;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        Map<String, String> map = this.impressionTrackingAnalytics;
        return ((iHashCode11 + (map != null ? map.hashCode() : 0)) * 31) + getFeature().hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ShowcaseBannerCardItem(moduleId=");
        sb.append(getModuleId()).append(", dynamicModuleId=").append(getDynamicModuleId()).append(", sourceGroupId=").append(getSourceGroupId()).append(", moduleName=").append(getModuleName()).append(", analyticsListValue=").append(getAnalyticsListValue()).append(", title=").append(this.title).append(", subtitle=").append(this.subtitle).append(", backgroundGradientStart=").append(this.backgroundGradientStart).append(", backgroundGradientEnd=").append(this.backgroundGradientEnd).append(", backgroundImageFillsSpace=").append(this.backgroundImageFillsSpace).append(", backgroundColor=").append(this.backgroundColor).append(", backgroundImageDefinition=");
        sb.append(this.backgroundImageDefinition).append(", primaryCta=").append(this.primaryCta).append(", secondaryCta=").append(this.secondaryCta).append(", moduleCta=").append(this.moduleCta).append(", darkMode=").append(this.darkMode).append(", impressionTrackingAnalytics=").append(this.impressionTrackingAnalytics).append(", feature=").append(getFeature()).append(')');
        return sb.toString();
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    public /* synthetic */ ShowcaseBannerCardItem(CardItem.Module module, String str, String str2, Text text, String str3, Text text2, Text text3, String str4, String str5, boolean z, String str6, ImageDefinition imageDefinition, CTA cta, CTA cta2, CTA cta3, Boolean bool, Map map, CardItem.Feature feature, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? null : str3, text2, text3, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? false : z, (i & 1024) != 0 ? null : str6, imageDefinition, cta, cta2, cta3, bool, (65536 & i) != 0 ? null : map, (i & 131072) != 0 ? CardItem.Feature.DASHBOARD : feature);
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public Text getModuleName() {
        return this.moduleName;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public final Text getTitle() {
        return this.title;
    }

    public final Text getSubtitle() {
        return this.subtitle;
    }

    public final String getBackgroundGradientStart() {
        return this.backgroundGradientStart;
    }

    public final String getBackgroundGradientEnd() {
        return this.backgroundGradientEnd;
    }

    public final boolean getBackgroundImageFillsSpace() {
        return this.backgroundImageFillsSpace;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final ImageDefinition getBackgroundImageDefinition() {
        return this.backgroundImageDefinition;
    }

    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    public final Boolean getDarkMode() {
        return this.darkMode;
    }

    public final Map<String, String> getImpressionTrackingAnalytics() {
        return this.impressionTrackingAnalytics;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowcaseBannerCardItem(CardItem.Module module, String str, String str2, Text text, String str3, Text text2, Text text3, String str4, String str5, boolean z, String str6, ImageDefinition imageDefinition, CTA cta, CTA cta2, CTA cta3, Boolean bool, Map<String, String> map, CardItem.Feature feature) {
        super(null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.moduleName = text;
        this.analyticsListValue = str3;
        this.title = text2;
        this.subtitle = text3;
        this.backgroundGradientStart = str4;
        this.backgroundGradientEnd = str5;
        this.backgroundImageFillsSpace = z;
        this.backgroundColor = str6;
        this.backgroundImageDefinition = imageDefinition;
        this.primaryCta = cta;
        this.secondaryCta = cta2;
        this.moduleCta = cta3;
        this.darkMode = bool;
        this.impressionTrackingAnalytics = map;
        this.feature = feature;
        this.templateType = CardItem.Template.SHOWCASE_BANNER;
        this.updatedAt = System.currentTimeMillis();
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public long getUpdatedAt() {
        return this.updatedAt;
    }
}
