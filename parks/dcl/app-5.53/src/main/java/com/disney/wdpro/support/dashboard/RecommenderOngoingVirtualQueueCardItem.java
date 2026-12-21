package com.disney.wdpro.support.dashboard;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.views.SecondaryButtonStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0004R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0004R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u0004R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0013\u001a\u0004\b \u0010\u0004R\u0019\u0010!\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0013\u001a\u0004\b\"\u0010\u0004R\u0019\u0010#\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0013\u001a\u0004\b$\u0010\u0004R\u0019\u0010%\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0013\u001a\u0004\b&\u0010\u0004R\u0019\u0010'\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u0013\u001a\u0004\b(\u0010\u0004R\u0019\u0010*\u001a\u0004\u0018\u00010)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010.\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010\u0013\u001a\u0004\b/\u0010\u0004R\u0019\u00100\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010\u0013\u001a\u0004\b1\u0010\u0004R\u0019\u00103\u001a\u0004\u0018\u0001028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0019\u00107\u001a\u0004\u0018\u0001028\u0006¢\u0006\f\n\u0004\b7\u00104\u001a\u0004\b8\u00106R\u0019\u00109\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b9\u0010\u0013\u001a\u0004\b:\u0010\u0004R\u001a\u0010<\u001a\u00020;8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001c\u0010A\u001a\u0004\u0018\u00010@8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010F\u001a\u00020E8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u001c\u0010J\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bJ\u0010\u0013\u001a\u0004\bK\u0010\u0004¨\u0006L"}, d2 = {"Lcom/disney/wdpro/support/dashboard/RecommenderOngoingVirtualQueueCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "moduleId", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "Ljava/lang/String;", "getDynamicModuleId", "sourceGroupId", "getSourceGroupId", "imageBannerUrl", "getImageBannerUrl", "headerIconId", "getHeaderIconId", "header", "getHeader", "title", "getTitle", "subtitle", "getSubtitle", "firstLineDescription", "getFirstLineDescription", "firstLineBoldDescription", "getFirstLineBoldDescription", "secondLineDescription", "getSecondLineDescription", "secondLineBoldDescription", "getSecondLineBoldDescription", "Lcom/disney/wdpro/support/views/SecondaryButtonStyle;", "secondaryButtonStyle", "Lcom/disney/wdpro/support/views/SecondaryButtonStyle;", "getSecondaryButtonStyle", "()Lcom/disney/wdpro/support/views/SecondaryButtonStyle;", "titleImageUrl", "getTitleImageUrl", "disclaimer", "getDisclaimer", "Lcom/disney/wdpro/support/dashboard/CTA;", "primaryCTA", "Lcom/disney/wdpro/support/dashboard/CTA;", "getPrimaryCTA", "()Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCTA", "getSecondaryCTA", "progressBarLottieURL", "getProgressBarLottieURL", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "feature", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "Lcom/disney/wdpro/support/dashboard/Text;", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "", "updatedAt", "J", "getUpdatedAt", "()J", "analyticsListValue", "getAnalyticsListValue", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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
    private final String title;
    private final String titleImageUrl;
    private final long updatedAt;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderOngoingVirtualQueueCardItem)) {
            return false;
        }
        RecommenderOngoingVirtualQueueCardItem recommenderOngoingVirtualQueueCardItem = (RecommenderOngoingVirtualQueueCardItem) other;
        return this.moduleId == recommenderOngoingVirtualQueueCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, recommenderOngoingVirtualQueueCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, recommenderOngoingVirtualQueueCardItem.sourceGroupId) && Intrinsics.areEqual(this.imageBannerUrl, recommenderOngoingVirtualQueueCardItem.imageBannerUrl) && Intrinsics.areEqual(this.headerIconId, recommenderOngoingVirtualQueueCardItem.headerIconId) && Intrinsics.areEqual(this.header, recommenderOngoingVirtualQueueCardItem.header) && Intrinsics.areEqual(this.title, recommenderOngoingVirtualQueueCardItem.title) && Intrinsics.areEqual(this.subtitle, recommenderOngoingVirtualQueueCardItem.subtitle) && Intrinsics.areEqual(this.firstLineDescription, recommenderOngoingVirtualQueueCardItem.firstLineDescription) && Intrinsics.areEqual(this.firstLineBoldDescription, recommenderOngoingVirtualQueueCardItem.firstLineBoldDescription) && Intrinsics.areEqual(this.secondLineDescription, recommenderOngoingVirtualQueueCardItem.secondLineDescription) && Intrinsics.areEqual(this.secondLineBoldDescription, recommenderOngoingVirtualQueueCardItem.secondLineBoldDescription) && this.secondaryButtonStyle == recommenderOngoingVirtualQueueCardItem.secondaryButtonStyle && Intrinsics.areEqual(this.titleImageUrl, recommenderOngoingVirtualQueueCardItem.titleImageUrl) && Intrinsics.areEqual(this.disclaimer, recommenderOngoingVirtualQueueCardItem.disclaimer) && Intrinsics.areEqual(this.primaryCTA, recommenderOngoingVirtualQueueCardItem.primaryCTA) && Intrinsics.areEqual(this.secondaryCTA, recommenderOngoingVirtualQueueCardItem.secondaryCTA) && Intrinsics.areEqual(this.progressBarLottieURL, recommenderOngoingVirtualQueueCardItem.progressBarLottieURL) && this.feature == recommenderOngoingVirtualQueueCardItem.feature && Intrinsics.areEqual(this.moduleName, recommenderOngoingVirtualQueueCardItem.moduleName) && this.updatedAt == recommenderOngoingVirtualQueueCardItem.updatedAt && Intrinsics.areEqual(this.analyticsListValue, recommenderOngoingVirtualQueueCardItem.analyticsListValue);
    }

    public int hashCode() {
        int iHashCode = ((this.moduleId.hashCode() * 31) + this.dynamicModuleId.hashCode()) * 31;
        String str = this.sourceGroupId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imageBannerUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.headerIconId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.header;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.title.hashCode()) * 31;
        String str5 = this.subtitle;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.firstLineDescription;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.firstLineBoldDescription;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.secondLineDescription;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.secondLineBoldDescription;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        SecondaryButtonStyle secondaryButtonStyle = this.secondaryButtonStyle;
        int iHashCode11 = (iHashCode10 + (secondaryButtonStyle == null ? 0 : secondaryButtonStyle.hashCode())) * 31;
        String str10 = this.titleImageUrl;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.disclaimer;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        CTA cta = this.primaryCTA;
        int iHashCode14 = (iHashCode13 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCTA;
        int iHashCode15 = (iHashCode14 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        String str12 = this.progressBarLottieURL;
        int iHashCode16 = (((iHashCode15 + (str12 == null ? 0 : str12.hashCode())) * 31) + this.feature.hashCode()) * 31;
        Text text = this.moduleName;
        int iHashCode17 = (((iHashCode16 + (text == null ? 0 : text.hashCode())) * 31) + Long.hashCode(this.updatedAt)) * 31;
        String str13 = this.analyticsListValue;
        return iHashCode17 + (str13 != null ? str13.hashCode() : 0);
    }

    public String toString() {
        return "RecommenderOngoingVirtualQueueCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", imageBannerUrl=" + this.imageBannerUrl + ", headerIconId=" + this.headerIconId + ", header=" + this.header + ", title=" + this.title + ", subtitle=" + this.subtitle + ", firstLineDescription=" + this.firstLineDescription + ", firstLineBoldDescription=" + this.firstLineBoldDescription + ", secondLineDescription=" + this.secondLineDescription + ", secondLineBoldDescription=" + this.secondLineBoldDescription + ", secondaryButtonStyle=" + this.secondaryButtonStyle + ", titleImageUrl=" + this.titleImageUrl + ", disclaimer=" + this.disclaimer + ", primaryCTA=" + this.primaryCTA + ", secondaryCTA=" + this.secondaryCTA + ", progressBarLottieURL=" + this.progressBarLottieURL + ", feature=" + this.feature + ", moduleName=" + this.moduleName + ", updatedAt=" + this.updatedAt + ", analyticsListValue=" + this.analyticsListValue + ")";
    }
}
