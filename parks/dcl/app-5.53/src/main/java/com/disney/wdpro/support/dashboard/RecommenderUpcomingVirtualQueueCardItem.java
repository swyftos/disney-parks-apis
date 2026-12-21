package com.disney.wdpro.support.dashboard;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.views.SecondaryButtonStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0004R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0004R\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0004R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0004R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u0004R\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0013\u001a\u0004\b \u0010\u0004R\u0017\u0010!\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0013\u001a\u0004\b\"\u0010\u0004R\u0019\u0010#\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0013\u001a\u0004\b$\u0010\u0004R\u0019\u0010%\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0013\u001a\u0004\b&\u0010\u0004R\u0019\u0010'\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u0013\u001a\u0004\b(\u0010\u0004R\u0019\u0010)\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u0013\u001a\u0004\b*\u0010\u0004R\u0019\u0010+\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u0013\u001a\u0004\b,\u0010\u0004R\u0019\u0010.\u001a\u0004\u0018\u00010-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u00103\u001a\u0004\u0018\u0001028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0019\u00107\u001a\u0004\u0018\u0001028\u0006¢\u0006\f\n\u0004\b7\u00104\u001a\u0004\b8\u00106R\u001a\u0010:\u001a\u0002098\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001c\u0010?\u001a\u0004\u0018\u00010>8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010D\u001a\u00020C8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001c\u0010H\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010\u0013\u001a\u0004\bI\u0010\u0004¨\u0006J"}, d2 = {"Lcom/disney/wdpro/support/dashboard/RecommenderUpcomingVirtualQueueCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "moduleId", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "Ljava/lang/String;", "getDynamicModuleId", "sourceGroupId", "getSourceGroupId", "headerIconId", "getHeaderIconId", "backgroundGradientStart", "getBackgroundGradientStart", "backgroundGradientEnd", "getBackgroundGradientEnd", "backgroundImageUrl", "getBackgroundImageUrl", "header", "getHeader", "title", "getTitle", "descriptionIconId", "getDescriptionIconId", "firstLineDescription", "getFirstLineDescription", "firstLineBoldDescription", "getFirstLineBoldDescription", "secondLineDescription", "getSecondLineDescription", "secondLineDescriptionBold", "getSecondLineDescriptionBold", "Lcom/disney/wdpro/support/views/SecondaryButtonStyle;", "secondaryButtonStyle", "Lcom/disney/wdpro/support/views/SecondaryButtonStyle;", "getSecondaryButtonStyle", "()Lcom/disney/wdpro/support/views/SecondaryButtonStyle;", "Lcom/disney/wdpro/support/dashboard/CTA;", "primaryCTA", "Lcom/disney/wdpro/support/dashboard/CTA;", "getPrimaryCTA", "()Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCTA", "getSecondaryCTA", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "feature", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "Lcom/disney/wdpro/support/dashboard/Text;", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "", "updatedAt", "J", "getUpdatedAt", "()J", "analyticsListValue", "getAnalyticsListValue", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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
    private final String title;
    private final long updatedAt;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderUpcomingVirtualQueueCardItem)) {
            return false;
        }
        RecommenderUpcomingVirtualQueueCardItem recommenderUpcomingVirtualQueueCardItem = (RecommenderUpcomingVirtualQueueCardItem) other;
        return this.moduleId == recommenderUpcomingVirtualQueueCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, recommenderUpcomingVirtualQueueCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, recommenderUpcomingVirtualQueueCardItem.sourceGroupId) && Intrinsics.areEqual(this.headerIconId, recommenderUpcomingVirtualQueueCardItem.headerIconId) && Intrinsics.areEqual(this.backgroundGradientStart, recommenderUpcomingVirtualQueueCardItem.backgroundGradientStart) && Intrinsics.areEqual(this.backgroundGradientEnd, recommenderUpcomingVirtualQueueCardItem.backgroundGradientEnd) && Intrinsics.areEqual(this.backgroundImageUrl, recommenderUpcomingVirtualQueueCardItem.backgroundImageUrl) && Intrinsics.areEqual(this.header, recommenderUpcomingVirtualQueueCardItem.header) && Intrinsics.areEqual(this.title, recommenderUpcomingVirtualQueueCardItem.title) && Intrinsics.areEqual(this.descriptionIconId, recommenderUpcomingVirtualQueueCardItem.descriptionIconId) && Intrinsics.areEqual(this.firstLineDescription, recommenderUpcomingVirtualQueueCardItem.firstLineDescription) && Intrinsics.areEqual(this.firstLineBoldDescription, recommenderUpcomingVirtualQueueCardItem.firstLineBoldDescription) && Intrinsics.areEqual(this.secondLineDescription, recommenderUpcomingVirtualQueueCardItem.secondLineDescription) && Intrinsics.areEqual(this.secondLineDescriptionBold, recommenderUpcomingVirtualQueueCardItem.secondLineDescriptionBold) && this.secondaryButtonStyle == recommenderUpcomingVirtualQueueCardItem.secondaryButtonStyle && Intrinsics.areEqual(this.primaryCTA, recommenderUpcomingVirtualQueueCardItem.primaryCTA) && Intrinsics.areEqual(this.secondaryCTA, recommenderUpcomingVirtualQueueCardItem.secondaryCTA) && this.feature == recommenderUpcomingVirtualQueueCardItem.feature && Intrinsics.areEqual(this.moduleName, recommenderUpcomingVirtualQueueCardItem.moduleName) && this.updatedAt == recommenderUpcomingVirtualQueueCardItem.updatedAt && Intrinsics.areEqual(this.analyticsListValue, recommenderUpcomingVirtualQueueCardItem.analyticsListValue);
    }

    public int hashCode() {
        int iHashCode = ((this.moduleId.hashCode() * 31) + this.dynamicModuleId.hashCode()) * 31;
        String str = this.sourceGroupId;
        int iHashCode2 = (((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.headerIconId.hashCode()) * 31) + this.backgroundGradientStart.hashCode()) * 31) + this.backgroundGradientEnd.hashCode()) * 31) + this.backgroundImageUrl.hashCode()) * 31) + this.header.hashCode()) * 31) + this.title.hashCode()) * 31;
        String str2 = this.descriptionIconId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.firstLineDescription;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.firstLineBoldDescription;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.secondLineDescription;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.secondLineDescriptionBold;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        SecondaryButtonStyle secondaryButtonStyle = this.secondaryButtonStyle;
        int iHashCode8 = (iHashCode7 + (secondaryButtonStyle == null ? 0 : secondaryButtonStyle.hashCode())) * 31;
        CTA cta = this.primaryCTA;
        int iHashCode9 = (iHashCode8 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCTA;
        int iHashCode10 = (((iHashCode9 + (cta2 == null ? 0 : cta2.hashCode())) * 31) + this.feature.hashCode()) * 31;
        Text text = this.moduleName;
        int iHashCode11 = (((iHashCode10 + (text == null ? 0 : text.hashCode())) * 31) + Long.hashCode(this.updatedAt)) * 31;
        String str7 = this.analyticsListValue;
        return iHashCode11 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "RecommenderUpcomingVirtualQueueCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", headerIconId=" + this.headerIconId + ", backgroundGradientStart=" + this.backgroundGradientStart + ", backgroundGradientEnd=" + this.backgroundGradientEnd + ", backgroundImageUrl=" + this.backgroundImageUrl + ", header=" + this.header + ", title=" + this.title + ", descriptionIconId=" + this.descriptionIconId + ", firstLineDescription=" + this.firstLineDescription + ", firstLineBoldDescription=" + this.firstLineBoldDescription + ", secondLineDescription=" + this.secondLineDescription + ", secondLineDescriptionBold=" + this.secondLineDescriptionBold + ", secondaryButtonStyle=" + this.secondaryButtonStyle + ", primaryCTA=" + this.primaryCTA + ", secondaryCTA=" + this.secondaryCTA + ", feature=" + this.feature + ", moduleName=" + this.moduleName + ", updatedAt=" + this.updatedAt + ", analyticsListValue=" + this.analyticsListValue + ")";
    }
}
