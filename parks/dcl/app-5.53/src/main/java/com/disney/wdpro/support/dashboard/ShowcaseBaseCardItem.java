package com.disney.wdpro.support.dashboard;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0004R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u0004R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u001c\u0010%\u001a\u0004\u0018\u00010\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"R\u001c\u0010(\u001a\u0004\u0018\u00010'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010,\u001a\u0004\u0018\u00010\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010\u0019\u001a\u0004\b-\u0010\u001bR\u001c\u0010.\u001a\u0004\u0018\u00010\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010\u0019\u001a\u0004\b/\u0010\u001bR\u001c\u00100\u001a\u0004\u0018\u00010\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010\u0019\u001a\u0004\b1\u0010\u001bR\u001a\u00103\u001a\u0002028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R(\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001a\u0010=\u001a\u00020<8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@¨\u0006A"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ShowcaseBaseCardItem;", "Lcom/disney/wdpro/support/dashboard/ShowcaseCardItem;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "moduleId", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "Ljava/lang/String;", "getDynamicModuleId", "sourceGroupId", "getSourceGroupId", "Lcom/disney/wdpro/support/dashboard/Text;", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "analyticsListValue", "getAnalyticsListValue", "Lcom/disney/wdpro/support/dashboard/CTA;", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "getSecondaryCta", "moduleCta", "getModuleCta", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "title", "getTitle", "subtitle", "getSubtitle", "minitext", "getMinitext", "Lcom/disney/wdpro/support/dashboard/ImageOrientation;", "imageOrientation", "Lcom/disney/wdpro/support/dashboard/ImageOrientation;", "getImageOrientation", "()Lcom/disney/wdpro/support/dashboard/ImageOrientation;", "", "impressionTrackingAnalytics", "Ljava/util/Map;", "getImpressionTrackingAnalytics", "()Ljava/util/Map;", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "feature", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ShowcaseBaseCardItem extends ShowcaseCardItem {
    private final String analyticsListValue;
    private final String dynamicModuleId;
    private final CardItem.Feature feature;
    private final ImageDefinition imageDefinition;
    private final ImageOrientation imageOrientation;
    private final Map<String, String> impressionTrackingAnalytics;
    private final Text minitext;
    private final CTA moduleCta;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final CTA primaryCta;
    private final CTA secondaryCta;
    private final String sourceGroupId;
    private final Text subtitle;
    private final Text title;

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowcaseBaseCardItem)) {
            return false;
        }
        ShowcaseBaseCardItem showcaseBaseCardItem = (ShowcaseBaseCardItem) other;
        return this.moduleId == showcaseBaseCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, showcaseBaseCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, showcaseBaseCardItem.sourceGroupId) && Intrinsics.areEqual(this.moduleName, showcaseBaseCardItem.moduleName) && Intrinsics.areEqual(this.analyticsListValue, showcaseBaseCardItem.analyticsListValue) && Intrinsics.areEqual(this.primaryCta, showcaseBaseCardItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, showcaseBaseCardItem.secondaryCta) && Intrinsics.areEqual(this.moduleCta, showcaseBaseCardItem.moduleCta) && Intrinsics.areEqual(this.imageDefinition, showcaseBaseCardItem.imageDefinition) && Intrinsics.areEqual(this.title, showcaseBaseCardItem.title) && Intrinsics.areEqual(this.subtitle, showcaseBaseCardItem.subtitle) && Intrinsics.areEqual(this.minitext, showcaseBaseCardItem.minitext) && this.imageOrientation == showcaseBaseCardItem.imageOrientation && Intrinsics.areEqual(this.impressionTrackingAnalytics, showcaseBaseCardItem.impressionTrackingAnalytics) && this.feature == showcaseBaseCardItem.feature;
    }

    public int hashCode() {
        int iHashCode = ((this.moduleId.hashCode() * 31) + this.dynamicModuleId.hashCode()) * 31;
        String str = this.sourceGroupId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Text text = this.moduleName;
        int iHashCode3 = (iHashCode2 + (text == null ? 0 : text.hashCode())) * 31;
        String str2 = this.analyticsListValue;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CTA cta = this.primaryCta;
        int iHashCode5 = (iHashCode4 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode6 = (iHashCode5 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        CTA cta3 = this.moduleCta;
        int iHashCode7 = (iHashCode6 + (cta3 == null ? 0 : cta3.hashCode())) * 31;
        ImageDefinition imageDefinition = this.imageDefinition;
        int iHashCode8 = (iHashCode7 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        Text text2 = this.title;
        int iHashCode9 = (iHashCode8 + (text2 == null ? 0 : text2.hashCode())) * 31;
        Text text3 = this.subtitle;
        int iHashCode10 = (iHashCode9 + (text3 == null ? 0 : text3.hashCode())) * 31;
        Text text4 = this.minitext;
        int iHashCode11 = (((iHashCode10 + (text4 == null ? 0 : text4.hashCode())) * 31) + this.imageOrientation.hashCode()) * 31;
        Map<String, String> map = this.impressionTrackingAnalytics;
        return ((iHashCode11 + (map != null ? map.hashCode() : 0)) * 31) + this.feature.hashCode();
    }

    public String toString() {
        return "ShowcaseBaseCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", analyticsListValue=" + this.analyticsListValue + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", moduleCta=" + this.moduleCta + ", imageDefinition=" + this.imageDefinition + ", title=" + this.title + ", subtitle=" + this.subtitle + ", minitext=" + this.minitext + ", imageOrientation=" + this.imageOrientation + ", impressionTrackingAnalytics=" + this.impressionTrackingAnalytics + ", feature=" + this.feature + ")";
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public Text getModuleName() {
        return this.moduleName;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public CTA getModuleCta() {
        return this.moduleCta;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public Text getTitle() {
        return this.title;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public Text getSubtitle() {
        return this.subtitle;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public Text getMinitext() {
        return this.minitext;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public ImageOrientation getImageOrientation() {
        return this.imageOrientation;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public Map<String, String> getImpressionTrackingAnalytics() {
        return this.impressionTrackingAnalytics;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public CardItem.Feature getFeature() {
        return this.feature;
    }
}
