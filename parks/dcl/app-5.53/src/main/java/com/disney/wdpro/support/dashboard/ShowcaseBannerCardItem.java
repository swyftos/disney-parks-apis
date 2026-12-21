package com.disney.wdpro.support.dashboard;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0004R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u0004R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0019\u0010 \u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u001bR\u0019\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0013\u001a\u0004\b#\u0010\u0004R\u0019\u0010$\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0013\u001a\u0004\b%\u0010\u0004R\u0017\u0010&\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010*\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u0013\u001a\u0004\b+\u0010\u0004R\u0019\u0010-\u001a\u0004\u0018\u00010,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u00102\u001a\u0004\u0018\u0001018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0019\u00106\u001a\u0004\u0018\u0001018\u0006¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b7\u00105R\u0019\u00108\u001a\u0004\u0018\u0001018\u0006¢\u0006\f\n\u0004\b8\u00103\u001a\u0004\b9\u00105R\u0019\u0010:\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R%\u0010?\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010D\u001a\u00020C8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G¨\u0006H"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ShowcaseBannerCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "moduleId", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "Ljava/lang/String;", "getDynamicModuleId", "sourceGroupId", "getSourceGroupId", "Lcom/disney/wdpro/support/dashboard/Text;", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "analyticsListValue", "getAnalyticsListValue", "title", "getTitle", "subtitle", "getSubtitle", "backgroundGradientStart", "getBackgroundGradientStart", "backgroundGradientEnd", "getBackgroundGradientEnd", "backgroundImageFillsSpace", "Z", "getBackgroundImageFillsSpace", "()Z", "backgroundColor", "getBackgroundColor", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "backgroundImageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getBackgroundImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "Lcom/disney/wdpro/support/dashboard/CTA;", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "getSecondaryCta", "moduleCta", "getModuleCta", "darkMode", "Ljava/lang/Boolean;", "getDarkMode", "()Ljava/lang/Boolean;", "", "impressionTrackingAnalytics", "Ljava/util/Map;", "getImpressionTrackingAnalytics", "()Ljava/util/Map;", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "feature", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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
    private final Text title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowcaseBannerCardItem)) {
            return false;
        }
        ShowcaseBannerCardItem showcaseBannerCardItem = (ShowcaseBannerCardItem) other;
        return this.moduleId == showcaseBannerCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, showcaseBannerCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, showcaseBannerCardItem.sourceGroupId) && Intrinsics.areEqual(this.moduleName, showcaseBannerCardItem.moduleName) && Intrinsics.areEqual(this.analyticsListValue, showcaseBannerCardItem.analyticsListValue) && Intrinsics.areEqual(this.title, showcaseBannerCardItem.title) && Intrinsics.areEqual(this.subtitle, showcaseBannerCardItem.subtitle) && Intrinsics.areEqual(this.backgroundGradientStart, showcaseBannerCardItem.backgroundGradientStart) && Intrinsics.areEqual(this.backgroundGradientEnd, showcaseBannerCardItem.backgroundGradientEnd) && this.backgroundImageFillsSpace == showcaseBannerCardItem.backgroundImageFillsSpace && Intrinsics.areEqual(this.backgroundColor, showcaseBannerCardItem.backgroundColor) && Intrinsics.areEqual(this.backgroundImageDefinition, showcaseBannerCardItem.backgroundImageDefinition) && Intrinsics.areEqual(this.primaryCta, showcaseBannerCardItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, showcaseBannerCardItem.secondaryCta) && Intrinsics.areEqual(this.moduleCta, showcaseBannerCardItem.moduleCta) && Intrinsics.areEqual(this.darkMode, showcaseBannerCardItem.darkMode) && Intrinsics.areEqual(this.impressionTrackingAnalytics, showcaseBannerCardItem.impressionTrackingAnalytics) && this.feature == showcaseBannerCardItem.feature;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [int] */
    /* JADX WARN: Type inference failed for: r1v24, types: [int] */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r1v58 */
    public int hashCode() {
        int iHashCode = ((this.moduleId.hashCode() * 31) + this.dynamicModuleId.hashCode()) * 31;
        String str = this.sourceGroupId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Text text = this.moduleName;
        int iHashCode3 = (iHashCode2 + (text == null ? 0 : text.hashCode())) * 31;
        String str2 = this.analyticsListValue;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Text text2 = this.title;
        int iHashCode5 = (iHashCode4 + (text2 == null ? 0 : text2.hashCode())) * 31;
        Text text3 = this.subtitle;
        int iHashCode6 = (iHashCode5 + (text3 == null ? 0 : text3.hashCode())) * 31;
        String str3 = this.backgroundGradientStart;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.backgroundGradientEnd;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        boolean z = this.backgroundImageFillsSpace;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode8 + r1) * 31;
        String str5 = this.backgroundColor;
        int iHashCode9 = (i + (str5 == null ? 0 : str5.hashCode())) * 31;
        ImageDefinition imageDefinition = this.backgroundImageDefinition;
        int iHashCode10 = (iHashCode9 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        CTA cta = this.primaryCta;
        int iHashCode11 = (iHashCode10 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode12 = (iHashCode11 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        CTA cta3 = this.moduleCta;
        int iHashCode13 = (iHashCode12 + (cta3 == null ? 0 : cta3.hashCode())) * 31;
        Boolean bool = this.darkMode;
        int iHashCode14 = (iHashCode13 + (bool == null ? 0 : bool.hashCode())) * 31;
        Map<String, String> map = this.impressionTrackingAnalytics;
        return ((iHashCode14 + (map != null ? map.hashCode() : 0)) * 31) + this.feature.hashCode();
    }

    public String toString() {
        return "ShowcaseBannerCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", analyticsListValue=" + this.analyticsListValue + ", title=" + this.title + ", subtitle=" + this.subtitle + ", backgroundGradientStart=" + this.backgroundGradientStart + ", backgroundGradientEnd=" + this.backgroundGradientEnd + ", backgroundImageFillsSpace=" + this.backgroundImageFillsSpace + ", backgroundColor=" + this.backgroundColor + ", backgroundImageDefinition=" + this.backgroundImageDefinition + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", moduleCta=" + this.moduleCta + ", darkMode=" + this.darkMode + ", impressionTrackingAnalytics=" + this.impressionTrackingAnalytics + ", feature=" + this.feature + ")";
    }
}
