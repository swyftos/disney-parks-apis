package com.disney.wdpro.support.dashboard;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0004R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\u001c\u0010#\u001a\u0004\u0018\u00010\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 R\u001c\u0010&\u001a\u0004\u0018\u00010%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010*\u001a\u0004\u0018\u00010\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010\u0019\u001a\u0004\b+\u0010\u001bR\u001c\u0010,\u001a\u0004\u0018\u00010\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010\u0019\u001a\u0004\b-\u0010\u001bR\u001c\u0010.\u001a\u0004\u0018\u00010\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010\u0019\u001a\u0004\b/\u0010\u001bR\u001a\u00101\u001a\u0002008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R(\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u0001058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001a\u0010;\u001a\u00020:8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001c\u0010?\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010\u0013\u001a\u0004\b@\u0010\u0004R\u0019\u0010B\u001a\u0004\u0018\u00010A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0019\u0010F\u001a\u0004\u0018\u00010%8\u0006¢\u0006\f\n\u0004\bF\u0010'\u001a\u0004\bG\u0010)R\u0019\u0010H\u001a\u0004\u0018\u00010%8\u0006¢\u0006\f\n\u0004\bH\u0010'\u001a\u0004\bI\u0010)R\u0019\u0010J\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\bJ\u0010\u001e\u001a\u0004\bK\u0010 R\u0019\u0010L\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\bL\u0010\u001e\u001a\u0004\bM\u0010 R\u0019\u0010N\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\bN\u0010\u001e\u001a\u0004\bO\u0010 R\u0019\u0010P\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bP\u0010\u0019\u001a\u0004\bQ\u0010\u001bR\u0019\u0010R\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bR\u0010\u0019\u001a\u0004\bS\u0010\u001bR\u0019\u0010T\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bT\u0010\u0019\u001a\u0004\bU\u0010\u001bR\u0019\u0010V\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bV\u0010\u0019\u001a\u0004\bW\u0010\u001bR\u0019\u0010X\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bX\u0010\u0019\u001a\u0004\bY\u0010\u001bR\u0019\u0010Z\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bZ\u0010\u0019\u001a\u0004\b[\u0010\u001bR\u0019\u0010\\\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\\\u0010\u0019\u001a\u0004\b]\u0010\u001bR\u0019\u0010^\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b^\u0010\u0013\u001a\u0004\b_\u0010\u0004¨\u0006`"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ShowcaseBaseCountdownCardItem;", "Lcom/disney/wdpro/support/dashboard/ShowcaseCardItem;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "moduleId", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "Ljava/lang/String;", "getDynamicModuleId", "sourceGroupId", "getSourceGroupId", "Lcom/disney/wdpro/support/dashboard/Text;", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "Lcom/disney/wdpro/support/dashboard/CTA;", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "getSecondaryCta", "moduleCta", "getModuleCta", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "title", "getTitle", "subtitle", "getSubtitle", "minitext", "getMinitext", "Lcom/disney/wdpro/support/dashboard/ImageOrientation;", "imageOrientation", "Lcom/disney/wdpro/support/dashboard/ImageOrientation;", "getImageOrientation", "()Lcom/disney/wdpro/support/dashboard/ImageOrientation;", "", "impressionTrackingAnalytics", "Ljava/util/Map;", "getImpressionTrackingAnalytics", "()Ljava/util/Map;", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "feature", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "analyticsListValue", "getAnalyticsListValue", "", "eventStartDate", "Ljava/lang/Long;", "getEventStartDate", "()Ljava/lang/Long;", "beforeImage", "getBeforeImage", "afterImage", "getAfterImage", "afterPrimaryCta", "getAfterPrimaryCta", "afterSecondaryCta", "getAfterSecondaryCta", "afterModuleCta", "getAfterModuleCta", "afterTitle", "getAfterTitle", "days", "getDays", "hours", "getHours", "minutes", "getMinutes", "seconds", "getSeconds", "beforeImageAccessibility", "getBeforeImageAccessibility", "afterImageAccessibility", "getAfterImageAccessibility", "labelTextColorHex", "getLabelTextColorHex", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ShowcaseBaseCountdownCardItem extends ShowcaseCardItem {
    private final ImageDefinition afterImage;
    private final Text afterImageAccessibility;
    private final CTA afterModuleCta;
    private final CTA afterPrimaryCta;
    private final CTA afterSecondaryCta;
    private final Text afterTitle;
    private final String analyticsListValue;
    private final ImageDefinition beforeImage;
    private final Text beforeImageAccessibility;
    private final Text days;
    private final String dynamicModuleId;
    private final Long eventStartDate;
    private final CardItem.Feature feature;
    private final Text hours;
    private final ImageDefinition imageDefinition;
    private final ImageOrientation imageOrientation;
    private final Map<String, String> impressionTrackingAnalytics;
    private final String labelTextColorHex;
    private final Text minitext;
    private final Text minutes;
    private final CTA moduleCta;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final CTA primaryCta;
    private final CTA secondaryCta;
    private final Text seconds;
    private final String sourceGroupId;
    private final Text subtitle;
    private final Text title;

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowcaseBaseCountdownCardItem)) {
            return false;
        }
        ShowcaseBaseCountdownCardItem showcaseBaseCountdownCardItem = (ShowcaseBaseCountdownCardItem) other;
        return this.moduleId == showcaseBaseCountdownCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, showcaseBaseCountdownCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, showcaseBaseCountdownCardItem.sourceGroupId) && Intrinsics.areEqual(this.moduleName, showcaseBaseCountdownCardItem.moduleName) && Intrinsics.areEqual(this.primaryCta, showcaseBaseCountdownCardItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, showcaseBaseCountdownCardItem.secondaryCta) && Intrinsics.areEqual(this.moduleCta, showcaseBaseCountdownCardItem.moduleCta) && Intrinsics.areEqual(this.imageDefinition, showcaseBaseCountdownCardItem.imageDefinition) && Intrinsics.areEqual(this.title, showcaseBaseCountdownCardItem.title) && Intrinsics.areEqual(this.subtitle, showcaseBaseCountdownCardItem.subtitle) && Intrinsics.areEqual(this.minitext, showcaseBaseCountdownCardItem.minitext) && this.imageOrientation == showcaseBaseCountdownCardItem.imageOrientation && Intrinsics.areEqual(this.impressionTrackingAnalytics, showcaseBaseCountdownCardItem.impressionTrackingAnalytics) && this.feature == showcaseBaseCountdownCardItem.feature && Intrinsics.areEqual(this.analyticsListValue, showcaseBaseCountdownCardItem.analyticsListValue) && Intrinsics.areEqual(this.eventStartDate, showcaseBaseCountdownCardItem.eventStartDate) && Intrinsics.areEqual(this.beforeImage, showcaseBaseCountdownCardItem.beforeImage) && Intrinsics.areEqual(this.afterImage, showcaseBaseCountdownCardItem.afterImage) && Intrinsics.areEqual(this.afterPrimaryCta, showcaseBaseCountdownCardItem.afterPrimaryCta) && Intrinsics.areEqual(this.afterSecondaryCta, showcaseBaseCountdownCardItem.afterSecondaryCta) && Intrinsics.areEqual(this.afterModuleCta, showcaseBaseCountdownCardItem.afterModuleCta) && Intrinsics.areEqual(this.afterTitle, showcaseBaseCountdownCardItem.afterTitle) && Intrinsics.areEqual(this.days, showcaseBaseCountdownCardItem.days) && Intrinsics.areEqual(this.hours, showcaseBaseCountdownCardItem.hours) && Intrinsics.areEqual(this.minutes, showcaseBaseCountdownCardItem.minutes) && Intrinsics.areEqual(this.seconds, showcaseBaseCountdownCardItem.seconds) && Intrinsics.areEqual(this.beforeImageAccessibility, showcaseBaseCountdownCardItem.beforeImageAccessibility) && Intrinsics.areEqual(this.afterImageAccessibility, showcaseBaseCountdownCardItem.afterImageAccessibility) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.labelTextColorHex, showcaseBaseCountdownCardItem.labelTextColorHex);
    }

    public int hashCode() {
        int iHashCode = ((this.moduleId.hashCode() * 31) + this.dynamicModuleId.hashCode()) * 31;
        String str = this.sourceGroupId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Text text = this.moduleName;
        int iHashCode3 = (iHashCode2 + (text == null ? 0 : text.hashCode())) * 31;
        CTA cta = this.primaryCta;
        int iHashCode4 = (iHashCode3 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode5 = (iHashCode4 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        CTA cta3 = this.moduleCta;
        int iHashCode6 = (iHashCode5 + (cta3 == null ? 0 : cta3.hashCode())) * 31;
        ImageDefinition imageDefinition = this.imageDefinition;
        int iHashCode7 = (iHashCode6 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        Text text2 = this.title;
        int iHashCode8 = (iHashCode7 + (text2 == null ? 0 : text2.hashCode())) * 31;
        Text text3 = this.subtitle;
        int iHashCode9 = (iHashCode8 + (text3 == null ? 0 : text3.hashCode())) * 31;
        Text text4 = this.minitext;
        int iHashCode10 = (((iHashCode9 + (text4 == null ? 0 : text4.hashCode())) * 31) + this.imageOrientation.hashCode()) * 31;
        Map<String, String> map = this.impressionTrackingAnalytics;
        int iHashCode11 = (((iHashCode10 + (map == null ? 0 : map.hashCode())) * 31) + this.feature.hashCode()) * 31;
        String str2 = this.analyticsListValue;
        int iHashCode12 = (iHashCode11 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.eventStartDate;
        int iHashCode13 = (iHashCode12 + (l == null ? 0 : l.hashCode())) * 31;
        ImageDefinition imageDefinition2 = this.beforeImage;
        int iHashCode14 = (iHashCode13 + (imageDefinition2 == null ? 0 : imageDefinition2.hashCode())) * 31;
        ImageDefinition imageDefinition3 = this.afterImage;
        int iHashCode15 = (iHashCode14 + (imageDefinition3 == null ? 0 : imageDefinition3.hashCode())) * 31;
        CTA cta4 = this.afterPrimaryCta;
        int iHashCode16 = (iHashCode15 + (cta4 == null ? 0 : cta4.hashCode())) * 31;
        CTA cta5 = this.afterSecondaryCta;
        int iHashCode17 = (iHashCode16 + (cta5 == null ? 0 : cta5.hashCode())) * 31;
        CTA cta6 = this.afterModuleCta;
        int iHashCode18 = (iHashCode17 + (cta6 == null ? 0 : cta6.hashCode())) * 31;
        Text text5 = this.afterTitle;
        int iHashCode19 = (iHashCode18 + (text5 == null ? 0 : text5.hashCode())) * 31;
        Text text6 = this.days;
        int iHashCode20 = (iHashCode19 + (text6 == null ? 0 : text6.hashCode())) * 31;
        Text text7 = this.hours;
        int iHashCode21 = (iHashCode20 + (text7 == null ? 0 : text7.hashCode())) * 31;
        Text text8 = this.minutes;
        int iHashCode22 = (iHashCode21 + (text8 == null ? 0 : text8.hashCode())) * 31;
        Text text9 = this.seconds;
        int iHashCode23 = (iHashCode22 + (text9 == null ? 0 : text9.hashCode())) * 31;
        Text text10 = this.beforeImageAccessibility;
        int iHashCode24 = (iHashCode23 + (text10 == null ? 0 : text10.hashCode())) * 31;
        Text text11 = this.afterImageAccessibility;
        int iHashCode25 = (iHashCode24 + (text11 == null ? 0 : text11.hashCode())) * 961;
        String str3 = this.labelTextColorHex;
        return iHashCode25 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "ShowcaseBaseCountdownCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", moduleCta=" + this.moduleCta + ", imageDefinition=" + this.imageDefinition + ", title=" + this.title + ", subtitle=" + this.subtitle + ", minitext=" + this.minitext + ", imageOrientation=" + this.imageOrientation + ", impressionTrackingAnalytics=" + this.impressionTrackingAnalytics + ", feature=" + this.feature + ", analyticsListValue=" + this.analyticsListValue + ", eventStartDate=" + this.eventStartDate + ", beforeImage=" + this.beforeImage + ", afterImage=" + this.afterImage + ", afterPrimaryCta=" + this.afterPrimaryCta + ", afterSecondaryCta=" + this.afterSecondaryCta + ", afterModuleCta=" + this.afterModuleCta + ", afterTitle=" + this.afterTitle + ", days=" + this.days + ", hours=" + this.hours + ", minutes=" + this.minutes + ", seconds=" + this.seconds + ", beforeImageAccessibility=" + this.beforeImageAccessibility + ", afterImageAccessibility=" + this.afterImageAccessibility + ", digits=" + ((Object) null) + ", labelTextColorHex=" + this.labelTextColorHex + ")";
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

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }
}
