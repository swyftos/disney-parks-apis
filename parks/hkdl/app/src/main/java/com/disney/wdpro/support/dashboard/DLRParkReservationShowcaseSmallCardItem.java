package com.disney.wdpro.support.dashboard;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BÍ\u0001\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0003\u0010\t\u001a\u00020\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0001\u0010\u0011\u001a\u00020\b\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\u0016\b\u0003\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010<H\u0096\u0002J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010A\u001a\u00020\nHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010F\u001a\u00020\bHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010K\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u00101J\u0017\u0010L\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0019HÆ\u0003JÒ\u0001\u0010M\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0003\u0010\t\u001a\u00020\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0003\u0010\u0011\u001a\u00020\b2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0016\b\u0003\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0019HÆ\u0001¢\u0006\u0002\u0010NJ\t\u0010O\u001a\u00020\u0017HÖ\u0001J\t\u0010P\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\r\u001a\u0004\u0018\u00010\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0014\u0010\u0011\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\"R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\"R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\"R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001fR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\"R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\"\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0014\u00105\u001a\u000206X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u00108¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/support/dashboard/DLRParkReservationShowcaseSmallCardItem;", "Lcom/disney/wdpro/support/dashboard/ShowcaseCardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "updatedAt", "", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "moduleCta", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "title", "subtitle", "minitext", "analyticsListValue", "minitext2", "selectedIndexForProgressIndicator", "", "impressionTrackingAnalytics", "", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/Integer;Ljava/util/Map;)V", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getDynamicModuleId", "()Ljava/lang/String;", "getSourceGroupId", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getUpdatedAt", "()J", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getSecondaryCta", "getModuleCta", "getImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getTitle", "getSubtitle", "getMinitext", "getAnalyticsListValue", "getMinitext2", "getSelectedIndexForProgressIndicator", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getImpressionTrackingAnalytics", "()Ljava/util/Map;", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "equals", "", "other", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;JLcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/Integer;Ljava/util/Map;)Lcom/disney/wdpro/support/dashboard/DLRParkReservationShowcaseSmallCardItem;", "hashCode", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DLRParkReservationShowcaseSmallCardItem extends ShowcaseCardItem {
    public static final int $stable = 8;
    private final String analyticsListValue;
    private final String dynamicModuleId;
    private final ImageDefinition imageDefinition;
    private final Map<String, String> impressionTrackingAnalytics;
    private final Text minitext;
    private final Text minitext2;
    private final CTA moduleCta;
    private final CardItem.Module moduleId;
    private final Text moduleName;
    private final CTA primaryCta;
    private final CTA secondaryCta;
    private final Integer selectedIndexForProgressIndicator;
    private final String sourceGroupId;
    private final Text subtitle;
    private final CardItem.Template templateType;
    private final Text title;
    private final long updatedAt;

    public /* synthetic */ DLRParkReservationShowcaseSmallCardItem(CardItem.Module module, String str, String str2, Text text, long j, CTA cta, CTA cta2, CTA cta3, ImageDefinition imageDefinition, Text text2, Text text3, Text text4, String str3, Text text5, Integer num, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? System.currentTimeMillis() : j, (i & 32) != 0 ? null : cta, (i & 64) != 0 ? null : cta2, (i & 128) != 0 ? null : cta3, (i & 256) != 0 ? null : imageDefinition, text2, (i & 1024) != 0 ? null : text3, (i & 2048) != 0 ? null : text4, (i & 4096) != 0 ? null : str3, (i & 8192) != 0 ? null : text5, (i & 16384) != 0 ? null : num, (i & 32768) != 0 ? null : map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CardItem.Module getModuleId() {
        return this.moduleId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Text getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Text getMinitext() {
        return this.minitext;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Text getMinitext2() {
        return this.minitext2;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Integer getSelectedIndexForProgressIndicator() {
        return this.selectedIndexForProgressIndicator;
    }

    public final Map<String, String> component16() {
        return this.impressionTrackingAnalytics;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSourceGroupId() {
        return this.sourceGroupId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Text getModuleName() {
        return this.moduleName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    public final DLRParkReservationShowcaseSmallCardItem copy(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) CardItem.Module moduleId, @JsonProperty("dynamicModuleId") String dynamicModuleId, @JsonProperty("sourceGroupId") String sourceGroupId, @JsonProperty("moduleName") Text moduleName, @JsonProperty("updatedAt") long updatedAt, @JsonProperty("primaryCta") CTA primaryCta, @JsonProperty("secondaryCta") CTA secondaryCta, @JsonProperty("moduleCta") CTA moduleCta, @JsonProperty("imageDefinition") ImageDefinition imageDefinition, @JsonProperty("title") Text title, @JsonProperty("subtitle") Text subtitle, @JsonProperty("minitext") Text minitext, @JsonProperty("analyticsListValue") String analyticsListValue, @JsonProperty("minitext2") Text minitext2, @JsonProperty("selectedIndexForProgressIndicator") Integer selectedIndexForProgressIndicator, @JsonProperty("impressionTrackingAnalytics") Map<String, String> impressionTrackingAnalytics) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(title, "title");
        return new DLRParkReservationShowcaseSmallCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, updatedAt, primaryCta, secondaryCta, moduleCta, imageDefinition, title, subtitle, minitext, analyticsListValue, minitext2, selectedIndexForProgressIndicator, impressionTrackingAnalytics);
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public boolean equals(Object other) {
        CTA primaryCta;
        CTA secondaryCta;
        CTA moduleCta;
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, DLRParkReservationShowcaseSmallCardItem.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.support.dashboard.DLRParkReservationShowcaseSmallCardItem");
        DLRParkReservationShowcaseSmallCardItem dLRParkReservationShowcaseSmallCardItem = (DLRParkReservationShowcaseSmallCardItem) other;
        return getModuleId() == dLRParkReservationShowcaseSmallCardItem.getModuleId() && Intrinsics.areEqual(getDynamicModuleId(), dLRParkReservationShowcaseSmallCardItem.getDynamicModuleId()) && Intrinsics.areEqual(getSourceGroupId(), dLRParkReservationShowcaseSmallCardItem.getSourceGroupId()) && Intrinsics.areEqual(getModuleName(), dLRParkReservationShowcaseSmallCardItem.getModuleName()) && ((primaryCta = getPrimaryCta()) == null || primaryCta.equals(dLRParkReservationShowcaseSmallCardItem.getPrimaryCta())) && (((secondaryCta = getSecondaryCta()) == null || secondaryCta.equals(dLRParkReservationShowcaseSmallCardItem.getSecondaryCta())) && (((moduleCta = getModuleCta()) == null || moduleCta.equals(dLRParkReservationShowcaseSmallCardItem.getModuleCta())) && Intrinsics.areEqual(getTitle(), dLRParkReservationShowcaseSmallCardItem.getTitle()) && Intrinsics.areEqual(getSubtitle(), dLRParkReservationShowcaseSmallCardItem.getSubtitle()) && Intrinsics.areEqual(getMinitext(), dLRParkReservationShowcaseSmallCardItem.getMinitext()) && Intrinsics.areEqual(this.minitext2, dLRParkReservationShowcaseSmallCardItem.minitext2) && Intrinsics.areEqual(this.selectedIndexForProgressIndicator, dLRParkReservationShowcaseSmallCardItem.selectedIndexForProgressIndicator) && Intrinsics.areEqual(getImpressionTrackingAnalytics(), dLRParkReservationShowcaseSmallCardItem.getImpressionTrackingAnalytics()) && getFeature() == dLRParkReservationShowcaseSmallCardItem.getFeature() && Intrinsics.areEqual(getAnalyticsListValue(), dLRParkReservationShowcaseSmallCardItem.getAnalyticsListValue()) && Intrinsics.areEqual(getImageDefinition(), dLRParkReservationShowcaseSmallCardItem.getImageDefinition())));
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public Map<String, String> getImpressionTrackingAnalytics() {
        return this.impressionTrackingAnalytics;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public Text getMinitext() {
        return this.minitext;
    }

    public final Text getMinitext2() {
        return this.minitext2;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public CTA getModuleCta() {
        return this.moduleCta;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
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

    public final Integer getSelectedIndexForProgressIndicator() {
        return this.selectedIndexForProgressIndicator;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public Text getSubtitle() {
        return this.subtitle;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public Text getTitle() {
        return this.title;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    public long getUpdatedAt() {
        return this.updatedAt;
    }

    public int hashCode() {
        int iHashCode = ((this.moduleId.hashCode() * 31) + this.dynamicModuleId.hashCode()) * 31;
        String str = this.sourceGroupId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Text text = this.moduleName;
        int iHashCode3 = (((iHashCode2 + (text == null ? 0 : text.hashCode())) * 31) + Long.hashCode(this.updatedAt)) * 31;
        CTA cta = this.primaryCta;
        int iHashCode4 = (iHashCode3 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        int iHashCode5 = (iHashCode4 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        CTA cta3 = this.moduleCta;
        int iHashCode6 = (iHashCode5 + (cta3 == null ? 0 : cta3.hashCode())) * 31;
        ImageDefinition imageDefinition = this.imageDefinition;
        int iHashCode7 = (((iHashCode6 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31) + this.title.hashCode()) * 31;
        Text text2 = this.subtitle;
        int iHashCode8 = (iHashCode7 + (text2 == null ? 0 : text2.hashCode())) * 31;
        Text text3 = this.minitext;
        int iHashCode9 = (iHashCode8 + (text3 == null ? 0 : text3.hashCode())) * 31;
        String str2 = this.analyticsListValue;
        int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Text text4 = this.minitext2;
        int iHashCode11 = (iHashCode10 + (text4 == null ? 0 : text4.hashCode())) * 31;
        Integer num = this.selectedIndexForProgressIndicator;
        int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
        Map<String, String> map = this.impressionTrackingAnalytics;
        return iHashCode12 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "DLRParkReservationShowcaseSmallCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", updatedAt=" + this.updatedAt + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", moduleCta=" + this.moduleCta + ", imageDefinition=" + this.imageDefinition + ", title=" + this.title + ", subtitle=" + this.subtitle + ", minitext=" + this.minitext + ", analyticsListValue=" + this.analyticsListValue + ", minitext2=" + this.minitext2 + ", selectedIndexForProgressIndicator=" + this.selectedIndexForProgressIndicator + ", impressionTrackingAnalytics=" + this.impressionTrackingAnalytics + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public DLRParkReservationShowcaseSmallCardItem(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) CardItem.Module module, @JsonProperty("dynamicModuleId") String str, @JsonProperty("sourceGroupId") String str2, @JsonProperty("moduleName") Text text, @JsonProperty("updatedAt") long j, @JsonProperty("primaryCta") CTA cta, @JsonProperty("secondaryCta") CTA cta2, @JsonProperty("moduleCta") CTA cta3, @JsonProperty("imageDefinition") ImageDefinition imageDefinition, @JsonProperty("title") Text text2, @JsonProperty("subtitle") Text text3, @JsonProperty("minitext") Text text4, @JsonProperty("analyticsListValue") String str3, @JsonProperty("minitext2") Text text5, @JsonProperty("selectedIndexForProgressIndicator") Integer num, @JsonProperty("impressionTrackingAnalytics") Map<String, String> map) {
        super(module, null, 0L, null, null, null, null, imageDefinition, text2, null, null, ImageOrientation.RIGHT, map, null, 9854, null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(text2, "title");
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.moduleName = text;
        this.updatedAt = j;
        this.primaryCta = cta;
        this.secondaryCta = cta2;
        this.moduleCta = cta3;
        this.imageDefinition = imageDefinition;
        this.title = text2;
        this.subtitle = text3;
        this.minitext = text4;
        this.analyticsListValue = str3;
        this.minitext2 = text5;
        this.selectedIndexForProgressIndicator = num;
        this.impressionTrackingAnalytics = map;
        this.templateType = CardItem.Template.DLR_PARK_RESERVATION_SHOWCASE_SMALL;
    }
}
