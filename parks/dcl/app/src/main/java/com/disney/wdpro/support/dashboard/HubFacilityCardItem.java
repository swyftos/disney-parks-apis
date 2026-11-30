package com.disney.wdpro.support.dashboard;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2Connection;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b0\b\u0086\b\u0018\u00002\u00020\u0001Bç\u0002\b\u0007\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0003\u0010\n\u001a\u00020\t\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010%\u001a\u00020$\u0012\b\b\u0003\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010-\u001a\u00020,HÖ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00102\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010/HÖ\u0003¢\u0006\u0004\b2\u00103R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u00106R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u00107\u001a\u0004\b8\u0010+R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u00107\u001a\u0004\b9\u0010+R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010=\u001a\u0004\b>\u0010?R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u00107\u001a\u0004\b@\u0010+R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010:\u001a\u0004\bA\u0010<R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u00107\u001a\u0004\bB\u0010+R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u00107\u001a\u0004\bC\u0010+R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010:\u001a\u0004\bD\u0010<R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010:\u001a\u0004\bE\u0010<R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010F\u001a\u0004\bG\u0010HR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010F\u001a\u0004\bI\u0010HR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0014\u0010F\u001a\u0004\bJ\u0010HR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u00107\u001a\u0004\bK\u0010+R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u00107\u001a\u0004\bL\u0010+R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010:\u001a\u0004\bM\u0010<R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u00107\u001a\u0004\bN\u0010+R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010O\u001a\u0004\bP\u0010QR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001b\u0010O\u001a\u0004\bR\u0010QR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001c\u0010O\u001a\u0004\bS\u0010QR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010:\u001a\u0004\bT\u0010<R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010:\u001a\u0004\bU\u0010<R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010:\u001a\u0004\bV\u0010<R\u0019\u0010 \u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u00107\u001a\u0004\bW\u0010+R\u0019\u0010!\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u00107\u001a\u0004\bX\u0010+R\u0019\u0010\"\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u00107\u001a\u0004\bY\u0010+R\u0019\u0010#\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u00107\u001a\u0004\bZ\u0010+R\u001a\u0010%\u001a\u00020$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010[\u001a\u0004\b\\\u0010]R\u001a\u0010'\u001a\u00020&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010^\u001a\u0004\b_\u0010`¨\u0006a"}, d2 = {"Lcom/disney/wdpro/support/dashboard/HubFacilityCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "moduleId", "", "dynamicModuleId", "sourceGroupId", "Lcom/disney/wdpro/support/dashboard/Text;", "moduleName", "", "updatedAt", "analyticsListValue", "entityType", "entityTypeIcon", "entityTypeIconColorHex", "title", "subtitle", "Lcom/disney/wdpro/support/dashboard/CTA;", "primaryCta", "secondaryCta", "moduleCta", "designElement", "designElementColorHex", "statusBarText", "statusBarColorHex", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "topImage", "bottomImage", "fullImage", "defaultMinWait", "waitTime", "waitTimeDescription", "waitTimeBackgroundColorHex", "facetId", "facilityId", "backgroundColorHex", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "feature", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "templateType", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLjava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;Lcom/disney/wdpro/support/dashboard/CardItem$Template;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "Ljava/lang/String;", "getDynamicModuleId", "getSourceGroupId", "Lcom/disney/wdpro/support/dashboard/Text;", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "J", "getUpdatedAt", "()J", "getAnalyticsListValue", "getEntityType", "getEntityTypeIcon", "getEntityTypeIconColorHex", "getTitle", "getSubtitle", "Lcom/disney/wdpro/support/dashboard/CTA;", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getSecondaryCta", "getModuleCta", "getDesignElement", "getDesignElementColorHex", "getStatusBarText", "getStatusBarColorHex", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getTopImage", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getBottomImage", "getFullImage", "getDefaultMinWait", "getWaitTime", "getWaitTimeDescription", "getWaitTimeBackgroundColorHex", "getFacetId", "getFacilityId", "getBackgroundColorHex", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class HubFacilityCardItem extends CardItem {
    private final String analyticsListValue;
    private final String backgroundColorHex;
    private final ImageDefinition bottomImage;
    private final Text defaultMinWait;
    private final String designElement;
    private final String designElementColorHex;
    private final String dynamicModuleId;
    private final Text entityType;
    private final String entityTypeIcon;
    private final String entityTypeIconColorHex;
    private final String facetId;
    private final String facilityId;
    private final CardItem.Feature feature;
    private final ImageDefinition fullImage;
    private final CTA moduleCta;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final CTA primaryCta;
    private final CTA secondaryCta;
    private final String sourceGroupId;
    private final String statusBarColorHex;
    private final Text statusBarText;
    private final Text subtitle;
    private final CardItem.Template templateType;
    private final Text title;
    private final ImageDefinition topImage;
    private final long updatedAt;
    private final Text waitTime;
    private final String waitTimeBackgroundColorHex;
    private final Text waitTimeDescription;

    @JsonCreator
    public HubFacilityCardItem() {
        this(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1073741823, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubFacilityCardItem)) {
            return false;
        }
        HubFacilityCardItem hubFacilityCardItem = (HubFacilityCardItem) other;
        return this.moduleId == hubFacilityCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, hubFacilityCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, hubFacilityCardItem.sourceGroupId) && Intrinsics.areEqual(this.moduleName, hubFacilityCardItem.moduleName) && this.updatedAt == hubFacilityCardItem.updatedAt && Intrinsics.areEqual(this.analyticsListValue, hubFacilityCardItem.analyticsListValue) && Intrinsics.areEqual(this.entityType, hubFacilityCardItem.entityType) && Intrinsics.areEqual(this.entityTypeIcon, hubFacilityCardItem.entityTypeIcon) && Intrinsics.areEqual(this.entityTypeIconColorHex, hubFacilityCardItem.entityTypeIconColorHex) && Intrinsics.areEqual(this.title, hubFacilityCardItem.title) && Intrinsics.areEqual(this.subtitle, hubFacilityCardItem.subtitle) && Intrinsics.areEqual(this.primaryCta, hubFacilityCardItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, hubFacilityCardItem.secondaryCta) && Intrinsics.areEqual(this.moduleCta, hubFacilityCardItem.moduleCta) && Intrinsics.areEqual(this.designElement, hubFacilityCardItem.designElement) && Intrinsics.areEqual(this.designElementColorHex, hubFacilityCardItem.designElementColorHex) && Intrinsics.areEqual(this.statusBarText, hubFacilityCardItem.statusBarText) && Intrinsics.areEqual(this.statusBarColorHex, hubFacilityCardItem.statusBarColorHex) && Intrinsics.areEqual(this.topImage, hubFacilityCardItem.topImage) && Intrinsics.areEqual(this.bottomImage, hubFacilityCardItem.bottomImage) && Intrinsics.areEqual(this.fullImage, hubFacilityCardItem.fullImage) && Intrinsics.areEqual(this.defaultMinWait, hubFacilityCardItem.defaultMinWait) && Intrinsics.areEqual(this.waitTime, hubFacilityCardItem.waitTime) && Intrinsics.areEqual(this.waitTimeDescription, hubFacilityCardItem.waitTimeDescription) && Intrinsics.areEqual(this.waitTimeBackgroundColorHex, hubFacilityCardItem.waitTimeBackgroundColorHex) && Intrinsics.areEqual(this.facetId, hubFacilityCardItem.facetId) && Intrinsics.areEqual(this.facilityId, hubFacilityCardItem.facilityId) && Intrinsics.areEqual(this.backgroundColorHex, hubFacilityCardItem.backgroundColorHex) && this.feature == hubFacilityCardItem.feature && this.templateType == hubFacilityCardItem.templateType;
    }

    public int hashCode() {
        int iHashCode = ((this.moduleId.hashCode() * 31) + this.dynamicModuleId.hashCode()) * 31;
        String str = this.sourceGroupId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Text text = this.moduleName;
        int iHashCode3 = (((iHashCode2 + (text == null ? 0 : text.hashCode())) * 31) + Long.hashCode(this.updatedAt)) * 31;
        String str2 = this.analyticsListValue;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Text text2 = this.entityType;
        int iHashCode5 = (iHashCode4 + (text2 == null ? 0 : text2.hashCode())) * 31;
        String str3 = this.entityTypeIcon;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.entityTypeIconColorHex;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Text text3 = this.title;
        int iHashCode8 = (iHashCode7 + (text3 == null ? 0 : text3.hashCode())) * 31;
        Text text4 = this.subtitle;
        int iHashCode9 = (iHashCode8 + (text4 == null ? 0 : text4.hashCode())) * 31;
        CTA cta = this.primaryCta;
        int iHashCode10 = (iHashCode9 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode11 = (iHashCode10 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        CTA cta3 = this.moduleCta;
        int iHashCode12 = (iHashCode11 + (cta3 == null ? 0 : cta3.hashCode())) * 31;
        String str5 = this.designElement;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.designElementColorHex;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Text text5 = this.statusBarText;
        int iHashCode15 = (iHashCode14 + (text5 == null ? 0 : text5.hashCode())) * 31;
        String str7 = this.statusBarColorHex;
        int iHashCode16 = (iHashCode15 + (str7 == null ? 0 : str7.hashCode())) * 31;
        ImageDefinition imageDefinition = this.topImage;
        int iHashCode17 = (iHashCode16 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31;
        ImageDefinition imageDefinition2 = this.bottomImage;
        int iHashCode18 = (iHashCode17 + (imageDefinition2 == null ? 0 : imageDefinition2.hashCode())) * 31;
        ImageDefinition imageDefinition3 = this.fullImage;
        int iHashCode19 = (iHashCode18 + (imageDefinition3 == null ? 0 : imageDefinition3.hashCode())) * 31;
        Text text6 = this.defaultMinWait;
        int iHashCode20 = (iHashCode19 + (text6 == null ? 0 : text6.hashCode())) * 31;
        Text text7 = this.waitTime;
        int iHashCode21 = (iHashCode20 + (text7 == null ? 0 : text7.hashCode())) * 31;
        Text text8 = this.waitTimeDescription;
        int iHashCode22 = (iHashCode21 + (text8 == null ? 0 : text8.hashCode())) * 31;
        String str8 = this.waitTimeBackgroundColorHex;
        int iHashCode23 = (iHashCode22 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.facetId;
        int iHashCode24 = (iHashCode23 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.facilityId;
        int iHashCode25 = (iHashCode24 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.backgroundColorHex;
        return ((((iHashCode25 + (str11 != null ? str11.hashCode() : 0)) * 31) + this.feature.hashCode()) * 31) + this.templateType.hashCode();
    }

    public String toString() {
        return "HubFacilityCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", updatedAt=" + this.updatedAt + ", analyticsListValue=" + this.analyticsListValue + ", entityType=" + this.entityType + ", entityTypeIcon=" + this.entityTypeIcon + ", entityTypeIconColorHex=" + this.entityTypeIconColorHex + ", title=" + this.title + ", subtitle=" + this.subtitle + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", moduleCta=" + this.moduleCta + ", designElement=" + this.designElement + ", designElementColorHex=" + this.designElementColorHex + ", statusBarText=" + this.statusBarText + ", statusBarColorHex=" + this.statusBarColorHex + ", topImage=" + this.topImage + ", bottomImage=" + this.bottomImage + ", fullImage=" + this.fullImage + ", defaultMinWait=" + this.defaultMinWait + ", waitTime=" + this.waitTime + ", waitTimeDescription=" + this.waitTimeDescription + ", waitTimeBackgroundColorHex=" + this.waitTimeBackgroundColorHex + ", facetId=" + this.facetId + ", facilityId=" + this.facilityId + ", backgroundColorHex=" + this.backgroundColorHex + ", feature=" + this.feature + ", templateType=" + this.templateType + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HubFacilityCardItem(CardItem.Module module, String str, String str2, Text text, long j, String str3, Text text2, String str4, String str5, Text text3, Text text4, CTA cta, CTA cta2, CTA cta3, String str6, String str7, Text text5, String str8, ImageDefinition imageDefinition, ImageDefinition imageDefinition2, ImageDefinition imageDefinition3, Text text6, Text text7, Text text8, String str9, String str10, String str11, String str12, CardItem.Feature feature, CardItem.Template template, int i, DefaultConstructorMarker defaultConstructorMarker) {
        CardItem.Module module2 = (i & 1) != 0 ? CardItem.Module.HUB_FACILITY : module;
        this(module2, (i & 2) != 0 ? module2.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? System.currentTimeMillis() : j, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : text2, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? null : text3, (i & 1024) != 0 ? null : text4, (i & 2048) != 0 ? null : cta, (i & 4096) != 0 ? null : cta2, (i & 8192) != 0 ? null : cta3, (i & 16384) != 0 ? null : str6, (i & 32768) != 0 ? null : str7, (i & 65536) != 0 ? null : text5, (i & PKIFailureInfo.unsupportedVersion) != 0 ? null : str8, (i & PKIFailureInfo.transactionIdInUse) != 0 ? null : imageDefinition, (i & 524288) != 0 ? null : imageDefinition2, (i & 1048576) != 0 ? null : imageDefinition3, (i & PKIFailureInfo.badSenderNonce) != 0 ? null : text6, (i & 4194304) != 0 ? null : text7, (i & 8388608) != 0 ? null : text8, (i & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? null : str9, (i & 33554432) != 0 ? null : str10, (i & 67108864) != 0 ? null : str11, (i & 134217728) != 0 ? null : str12, (i & 268435456) != 0 ? CardItem.Feature.HUB : feature, (i & PKIFailureInfo.duplicateCertReq) != 0 ? CardItem.Template.HUB_FACILITY : template);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public HubFacilityCardItem(@JsonProperty("moduleId") CardItem.Module moduleId, @JsonProperty("dynamicModuleId") String dynamicModuleId, @JsonProperty("sourceGroupId") String str, @JsonProperty("moduleName") Text text, @JsonProperty("updatedAt") long j, @JsonProperty("analyticsListValue") String str2, @JsonProperty("entityType") Text text2, @JsonProperty("entityTypeIcon") String str3, @JsonProperty("entityTypeIconColorHex") String str4, @JsonProperty("title") Text text3, @JsonProperty("subtitle") Text text4, @JsonProperty("primaryCta") CTA cta, @JsonProperty("secondaryCta") CTA cta2, @JsonProperty("moduleCta") CTA cta3, @JsonProperty("designElement") String str5, @JsonProperty("designElementColorHex") String str6, @JsonProperty("statusBarText") Text text5, @JsonProperty("statusBarColorHex") String str7, @JsonProperty("topImage") ImageDefinition imageDefinition, @JsonProperty("bottomImage") ImageDefinition imageDefinition2, @JsonProperty("fullImage") ImageDefinition imageDefinition3, @JsonProperty("defaultMinWait") Text text6, @JsonProperty("waitTime") Text text7, @JsonProperty("waitTimeDescription") Text text8, @JsonProperty("waitTimeBackgroundColorHex") String str8, @JsonProperty("facetId") String str9, @JsonProperty("facilityId") String str10, @JsonProperty("backgroundColorHex") String str11, @JsonProperty("feature") CardItem.Feature feature, @JsonProperty("templateType") CardItem.Template templateType) {
        super(null);
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(templateType, "templateType");
        this.moduleId = moduleId;
        this.dynamicModuleId = dynamicModuleId;
        this.sourceGroupId = str;
        this.moduleName = text;
        this.updatedAt = j;
        this.analyticsListValue = str2;
        this.entityType = text2;
        this.entityTypeIcon = str3;
        this.entityTypeIconColorHex = str4;
        this.title = text3;
        this.subtitle = text4;
        this.primaryCta = cta;
        this.secondaryCta = cta2;
        this.moduleCta = cta3;
        this.designElement = str5;
        this.designElementColorHex = str6;
        this.statusBarText = text5;
        this.statusBarColorHex = str7;
        this.topImage = imageDefinition;
        this.bottomImage = imageDefinition2;
        this.fullImage = imageDefinition3;
        this.defaultMinWait = text6;
        this.waitTime = text7;
        this.waitTimeDescription = text8;
        this.waitTimeBackgroundColorHex = str8;
        this.facetId = str9;
        this.facilityId = str10;
        this.backgroundColorHex = str11;
        this.feature = feature;
        this.templateType = templateType;
    }
}
