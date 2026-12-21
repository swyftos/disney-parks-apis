package com.disney.wdpro.support.dashboard;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0004R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u0004R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010#\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010\u001bR\u0019\u0010%\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0013\u001a\u0004\b&\u0010\u0004R\u0019\u0010(\u001a\u0004\u0018\u00010'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010,\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b,\u0010 \u001a\u0004\b-\u0010\"R\u0019\u0010/\u001a\u0004\u0018\u00010.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0019\u00103\u001a\u0004\u0018\u00010.8\u0006¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b4\u00102R\u0019\u00105\u001a\u0004\u0018\u00010.8\u0006¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00102R%\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001a\u0010=\u001a\u00020<8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@¨\u0006A"}, d2 = {"Lcom/disney/wdpro/support/dashboard/MultiSinglePassBannerCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "moduleId", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "Ljava/lang/String;", "getDynamicModuleId", "sourceGroupId", "getSourceGroupId", "Lcom/disney/wdpro/support/dashboard/Text;", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "analyticsListValue", "getAnalyticsListValue", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "imageTitleUrl", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getImageTitleUrl", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "description", "getDescription", "accessibilityModule", "getAccessibilityModule", "Lcom/disney/wdpro/support/flex/ColorUI;", "backgroundGradient", "Lcom/disney/wdpro/support/flex/ColorUI;", "getBackgroundGradient", "()Lcom/disney/wdpro/support/flex/ColorUI;", "backgroundImageURL", "getBackgroundImageURL", "Lcom/disney/wdpro/support/dashboard/CTA;", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "getSecondaryCta", "moduleCta", "getModuleCta", "", "impressionTrackingAnalytics", "Ljava/util/Map;", "getImpressionTrackingAnalytics", "()Ljava/util/Map;", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "feature", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MultiSinglePassBannerCardItem extends CardItem {
    private final String accessibilityModule;
    private final String analyticsListValue;
    private final ColorUI backgroundGradient;
    private final ImageDefinition backgroundImageURL;
    private final Text description;
    private final String dynamicModuleId;
    private final CardItem.Feature feature;
    private final ImageDefinition imageTitleUrl;
    private final Map<String, String> impressionTrackingAnalytics;
    private final CTA moduleCta;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final CTA primaryCta;
    private final CTA secondaryCta;
    private final String sourceGroupId;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiSinglePassBannerCardItem)) {
            return false;
        }
        MultiSinglePassBannerCardItem multiSinglePassBannerCardItem = (MultiSinglePassBannerCardItem) other;
        return this.moduleId == multiSinglePassBannerCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, multiSinglePassBannerCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, multiSinglePassBannerCardItem.sourceGroupId) && Intrinsics.areEqual(this.moduleName, multiSinglePassBannerCardItem.moduleName) && Intrinsics.areEqual(this.analyticsListValue, multiSinglePassBannerCardItem.analyticsListValue) && Intrinsics.areEqual(this.imageTitleUrl, multiSinglePassBannerCardItem.imageTitleUrl) && Intrinsics.areEqual(this.description, multiSinglePassBannerCardItem.description) && Intrinsics.areEqual(this.accessibilityModule, multiSinglePassBannerCardItem.accessibilityModule) && Intrinsics.areEqual(this.backgroundGradient, multiSinglePassBannerCardItem.backgroundGradient) && Intrinsics.areEqual(this.backgroundImageURL, multiSinglePassBannerCardItem.backgroundImageURL) && Intrinsics.areEqual(this.primaryCta, multiSinglePassBannerCardItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, multiSinglePassBannerCardItem.secondaryCta) && Intrinsics.areEqual(this.moduleCta, multiSinglePassBannerCardItem.moduleCta) && Intrinsics.areEqual(this.impressionTrackingAnalytics, multiSinglePassBannerCardItem.impressionTrackingAnalytics) && this.feature == multiSinglePassBannerCardItem.feature;
    }

    public int hashCode() {
        int iHashCode = ((this.moduleId.hashCode() * 31) + this.dynamicModuleId.hashCode()) * 31;
        String str = this.sourceGroupId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Text text = this.moduleName;
        int iHashCode3 = (iHashCode2 + (text == null ? 0 : text.hashCode())) * 31;
        String str2 = this.analyticsListValue;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ImageDefinition imageDefinition = this.imageTitleUrl;
        int iHashCode5 = (iHashCode4 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        Text text2 = this.description;
        int iHashCode6 = (iHashCode5 + (text2 == null ? 0 : text2.hashCode())) * 31;
        String str3 = this.accessibilityModule;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ColorUI colorUI = this.backgroundGradient;
        int iHashCode8 = (iHashCode7 + (colorUI == null ? 0 : colorUI.hashCode())) * 31;
        ImageDefinition imageDefinition2 = this.backgroundImageURL;
        int iHashCode9 = (iHashCode8 + (imageDefinition2 == null ? 0 : imageDefinition2.hashCode())) * 31;
        CTA cta = this.primaryCta;
        int iHashCode10 = (iHashCode9 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode11 = (iHashCode10 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        CTA cta3 = this.moduleCta;
        int iHashCode12 = (iHashCode11 + (cta3 == null ? 0 : cta3.hashCode())) * 31;
        Map<String, String> map = this.impressionTrackingAnalytics;
        return ((iHashCode12 + (map != null ? map.hashCode() : 0)) * 31) + this.feature.hashCode();
    }

    public String toString() {
        return "MultiSinglePassBannerCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", analyticsListValue=" + this.analyticsListValue + ", imageTitleUrl=" + this.imageTitleUrl + ", description=" + this.description + ", accessibilityModule=" + this.accessibilityModule + ", backgroundGradient=" + this.backgroundGradient + ", backgroundImageURL=" + this.backgroundImageURL + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", moduleCta=" + this.moduleCta + ", impressionTrackingAnalytics=" + this.impressionTrackingAnalytics + ", feature=" + this.feature + ")";
    }
}
