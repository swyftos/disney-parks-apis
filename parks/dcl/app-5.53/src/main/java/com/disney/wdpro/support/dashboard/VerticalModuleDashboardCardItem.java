package com.disney.wdpro.support.dashboard;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002J\u0010\u0010\u0004\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0005R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u0011\u0010\u0005R\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000e\u001a\u0004\b\u0018\u0010\u0005R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u001a\u0010\u0005R$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R$\u0010%\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R\u0019\u0010)\u001a\u0004\u0018\u00010(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010-\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b-\u0010\u000e\u001a\u0004\b.\u0010\u0005R\u0017\u0010/\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001a\u00104\u001a\u0002038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001a\u00108\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u0010\u000e\u001a\u0004\b9\u0010\u0005R\u001c\u0010:\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010\u000e\u001a\u0004\b;\u0010\u0005R\u001c\u0010=\u001a\u0004\u0018\u00010<8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010B\u001a\u00020A8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u001a\u0010G\u001a\u00020F8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u001c\u0010K\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010\u000e\u001a\u0004\bL\u0010\u0005R\u0019\u0010M\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\bM\u0010\u000e\u001a\u0004\bN\u0010\u0005R\u0019\u0010O\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\bO\u0010\u000e\u001a\u0004\bP\u0010\u0005R(\u0010R\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010Q8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U¨\u0006V"}, d2 = {"Lcom/disney/wdpro/support/dashboard/VerticalModuleDashboardCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "getTitle", "subTitle", "getSubTitle", "", "cards", "Ljava/util/List;", "getCards", "()Ljava/util/List;", "backgroundGradientStart", "getBackgroundGradientStart", "backgroundGradientEnd", "getBackgroundGradientEnd", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "topBackgroundImage", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getTopBackgroundImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "setTopBackgroundImage", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "middleBackgroundImage", "getMiddleBackgroundImage", "setMiddleBackgroundImage", "bottomBackgroundImage", "getBottomBackgroundImage", "setBottomBackgroundImage", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "getSecondaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "minAppVersion", "getMinAppVersion", "darkMode", "Z", "getDarkMode", "()Z", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "moduleId", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "getDynamicModuleId", "sourceGroupId", "getSourceGroupId", "Lcom/disney/wdpro/support/dashboard/Text;", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "", "updatedAt", "J", "getUpdatedAt", "()J", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "feature", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "analyticsListValue", "getAnalyticsListValue", "titleAccessibility", "getTitleAccessibility", "subTitleAccessibility", "getSubTitleAccessibility", "", "analyticsData", "Ljava/util/Map;", "getAnalyticsData", "()Ljava/util/Map;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class VerticalModuleDashboardCardItem extends CardItem {
    private final Map<String, String> analyticsData;
    private final String analyticsListValue;
    private final String backgroundGradientEnd;
    private final String backgroundGradientStart;
    private ImageDefinition bottomBackgroundImage;
    private final List<Object> cards;
    private final boolean darkMode;
    private final String dynamicModuleId;
    private final CardItem.Feature feature;
    private ImageDefinition middleBackgroundImage;
    private final String minAppVersion;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final CTA secondaryCta;
    private final String sourceGroupId;
    private final String subTitle;
    private final String subTitleAccessibility;
    private final String title;
    private final String titleAccessibility;
    private ImageDefinition topBackgroundImage;
    private final long updatedAt;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerticalModuleDashboardCardItem)) {
            return false;
        }
        VerticalModuleDashboardCardItem verticalModuleDashboardCardItem = (VerticalModuleDashboardCardItem) other;
        return Intrinsics.areEqual(this.title, verticalModuleDashboardCardItem.title) && Intrinsics.areEqual(this.subTitle, verticalModuleDashboardCardItem.subTitle) && Intrinsics.areEqual(this.cards, verticalModuleDashboardCardItem.cards) && Intrinsics.areEqual(this.backgroundGradientStart, verticalModuleDashboardCardItem.backgroundGradientStart) && Intrinsics.areEqual(this.backgroundGradientEnd, verticalModuleDashboardCardItem.backgroundGradientEnd) && Intrinsics.areEqual(this.topBackgroundImage, verticalModuleDashboardCardItem.topBackgroundImage) && Intrinsics.areEqual(this.middleBackgroundImage, verticalModuleDashboardCardItem.middleBackgroundImage) && Intrinsics.areEqual(this.bottomBackgroundImage, verticalModuleDashboardCardItem.bottomBackgroundImage) && Intrinsics.areEqual(this.secondaryCta, verticalModuleDashboardCardItem.secondaryCta) && Intrinsics.areEqual(this.minAppVersion, verticalModuleDashboardCardItem.minAppVersion) && this.darkMode == verticalModuleDashboardCardItem.darkMode && this.moduleId == verticalModuleDashboardCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, verticalModuleDashboardCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, verticalModuleDashboardCardItem.sourceGroupId) && Intrinsics.areEqual(this.moduleName, verticalModuleDashboardCardItem.moduleName) && this.updatedAt == verticalModuleDashboardCardItem.updatedAt && this.feature == verticalModuleDashboardCardItem.feature && Intrinsics.areEqual(this.analyticsListValue, verticalModuleDashboardCardItem.analyticsListValue) && Intrinsics.areEqual(this.titleAccessibility, verticalModuleDashboardCardItem.titleAccessibility) && Intrinsics.areEqual(this.subTitleAccessibility, verticalModuleDashboardCardItem.subTitleAccessibility) && Intrinsics.areEqual(this.analyticsData, verticalModuleDashboardCardItem.analyticsData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [int] */
    /* JADX WARN: Type inference failed for: r2v27, types: [int] */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v65 */
    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Object> list = this.cards;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.backgroundGradientStart;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.backgroundGradientEnd;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ImageDefinition imageDefinition = this.topBackgroundImage;
        int iHashCode6 = (iHashCode5 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        ImageDefinition imageDefinition2 = this.middleBackgroundImage;
        int iHashCode7 = (iHashCode6 + (imageDefinition2 == null ? 0 : imageDefinition2.hashCode())) * 31;
        ImageDefinition imageDefinition3 = this.bottomBackgroundImage;
        int iHashCode8 = (iHashCode7 + (imageDefinition3 == null ? 0 : imageDefinition3.hashCode())) * 31;
        CTA cta = this.secondaryCta;
        int iHashCode9 = (((iHashCode8 + (cta == null ? 0 : cta.hashCode())) * 31) + this.minAppVersion.hashCode()) * 31;
        boolean z = this.darkMode;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int iHashCode10 = (((((iHashCode9 + r2) * 31) + this.moduleId.hashCode()) * 31) + this.dynamicModuleId.hashCode()) * 31;
        String str5 = this.sourceGroupId;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Text text = this.moduleName;
        int iHashCode12 = (((((iHashCode11 + (text == null ? 0 : text.hashCode())) * 31) + Long.hashCode(this.updatedAt)) * 31) + this.feature.hashCode()) * 31;
        String str6 = this.analyticsListValue;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.titleAccessibility;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.subTitleAccessibility;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Map<String, String> map = this.analyticsData;
        return iHashCode15 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "VerticalModuleDashboardCardItem(title=" + this.title + ", subTitle=" + this.subTitle + ", cards=" + this.cards + ", backgroundGradientStart=" + this.backgroundGradientStart + ", backgroundGradientEnd=" + this.backgroundGradientEnd + ", topBackgroundImage=" + this.topBackgroundImage + ", middleBackgroundImage=" + this.middleBackgroundImage + ", bottomBackgroundImage=" + this.bottomBackgroundImage + ", secondaryCta=" + this.secondaryCta + ", minAppVersion=" + this.minAppVersion + ", darkMode=" + this.darkMode + ", moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", updatedAt=" + this.updatedAt + ", feature=" + this.feature + ", analyticsListValue=" + this.analyticsListValue + ", titleAccessibility=" + this.titleAccessibility + ", subTitleAccessibility=" + this.subTitleAccessibility + ", analyticsData=" + this.analyticsData + ")";
    }
}
