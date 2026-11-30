package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÁ\u0001\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\b\b\u0003\u0010\u0013\u001a\u00020\u0014\u0012\u0016\b\u0003\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0016\u0012\b\b\u0003\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010B\u001a\u00020\u0014HÆ\u0003J\u0017\u0010C\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0016HÆ\u0003J\t\u0010D\u001a\u00020\u0018HÆ\u0003JÁ\u0001\u0010E\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\b\u0003\u0010\u0013\u001a\u00020\u00142\u0016\b\u0003\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00162\b\b\u0003\u0010\u0017\u001a\u00020\u0018HÆ\u0001J\u0013\u0010F\u001a\u00020G2\b\u0010H\u001a\u0004\u0018\u00010IHÖ\u0003J\t\u0010J\u001a\u00020KHÖ\u0001J\t\u0010L\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0016\u0010\r\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010!R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010!R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\"\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0014\u00102\u001a\u000203X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105¨\u0006M"}, d2 = {"Lcom/disney/wdpro/support/dashboard/ShowcaseBaseCardItem;", "Lcom/disney/wdpro/support/dashboard/ShowcaseCardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "analyticsListValue", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "moduleCta", "imageDefinition", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", CBSpecialEventsConstants.TITLE, "subtitle", "minitext", "imageOrientation", "Lcom/disney/wdpro/support/dashboard/ImageOrientation;", "impressionTrackingAnalytics", "", "feature", "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/ImageOrientation;Ljava/util/Map;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;)V", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getDynamicModuleId", "()Ljava/lang/String;", "getSourceGroupId", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getAnalyticsListValue", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getSecondaryCta", "getModuleCta", "getImageDefinition", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getTitle", "getSubtitle", "getMinitext", "getImageOrientation", "()Lcom/disney/wdpro/support/dashboard/ImageOrientation;", "getImpressionTrackingAnalytics", "()Ljava/util/Map;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ShowcaseBaseCardItem extends ShowcaseCardItem {
    public static final int $stable = 8;

    @Nullable
    private final String analyticsListValue;

    @NotNull
    private final String dynamicModuleId;

    @NotNull
    private final CardItem.Feature feature;

    @Nullable
    private final ImageDefinition imageDefinition;

    @NotNull
    private final ImageOrientation imageOrientation;

    @Nullable
    private final Map<String, String> impressionTrackingAnalytics;

    @Nullable
    private final Text minitext;

    @Nullable
    private final CTA moduleCta;

    @NotNull
    private final CardItem.Module moduleId;

    @Nullable
    private final Text moduleName;

    @Nullable
    private final CTA primaryCta;

    @Nullable
    private final CTA secondaryCta;

    @Nullable
    private final String sourceGroupId;

    @Nullable
    private final Text subtitle;

    @NotNull
    private final CardItem.Template templateType;

    @Nullable
    private final Text title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public ShowcaseBaseCardItem(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module module, @JsonProperty("dynamicModuleId") @NotNull String str, @JsonProperty("sourceGroupId") @Nullable String str2, @JsonProperty("moduleName") @Nullable Text text, @JsonProperty("analyticsListValue") @Nullable String str3, @JsonProperty("primaryCta") @Nullable CTA cta, @JsonProperty("secondaryCta") @Nullable CTA cta2, @JsonProperty("moduleCta") @Nullable CTA cta3, @JsonProperty("imageDefinition") @Nullable ImageDefinition imageDefinition, @JsonProperty(CBSpecialEventsConstants.TITLE) @Nullable Text text2, @JsonProperty("subtitle") @Nullable Text text3, @JsonProperty("minitext") @Nullable Text text4, @JsonProperty("imageOrientation") @NotNull ImageOrientation imageOrientation, @JsonProperty("impressionTrackingAnalytics") @Nullable Map<String, String> map, @JsonProperty("feature") @NotNull CardItem.Feature feature) {
        super(module, text, 0L, null, null, null, null, imageDefinition, text2, null, null, imageOrientation, null, null, 13948, null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(imageOrientation, "imageOrientation");
        Intrinsics.checkNotNullParameter(feature, "feature");
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.moduleName = text;
        this.analyticsListValue = str3;
        this.primaryCta = cta;
        this.secondaryCta = cta2;
        this.moduleCta = cta3;
        this.imageDefinition = imageDefinition;
        this.title = text2;
        this.subtitle = text3;
        this.minitext = text4;
        this.imageOrientation = imageOrientation;
        this.impressionTrackingAnalytics = map;
        this.feature = feature;
        this.templateType = CardItem.Template.SHOWCASE;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Text getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Text getMinitext() {
        return this.minitext;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final ImageOrientation getImageOrientation() {
        return this.imageOrientation;
    }

    @Nullable
    public final Map<String, String> component14() {
        return this.impressionTrackingAnalytics;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final CardItem.Feature getFeature() {
        return this.feature;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Text getModuleName() {
        return this.moduleName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    @NotNull
    public final ShowcaseBaseCardItem copy(@JsonProperty(ModelsKt.CANCEL_MODULE_ID) @NotNull CardItem.Module moduleId, @JsonProperty("dynamicModuleId") @NotNull String dynamicModuleId, @JsonProperty("sourceGroupId") @Nullable String sourceGroupId, @JsonProperty("moduleName") @Nullable Text moduleName, @JsonProperty("analyticsListValue") @Nullable String analyticsListValue, @JsonProperty("primaryCta") @Nullable CTA primaryCta, @JsonProperty("secondaryCta") @Nullable CTA secondaryCta, @JsonProperty("moduleCta") @Nullable CTA moduleCta, @JsonProperty("imageDefinition") @Nullable ImageDefinition imageDefinition, @JsonProperty(CBSpecialEventsConstants.TITLE) @Nullable Text title, @JsonProperty("subtitle") @Nullable Text subtitle, @JsonProperty("minitext") @Nullable Text minitext, @JsonProperty("imageOrientation") @NotNull ImageOrientation imageOrientation, @JsonProperty("impressionTrackingAnalytics") @Nullable Map<String, String> impressionTrackingAnalytics, @JsonProperty("feature") @NotNull CardItem.Feature feature) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(imageOrientation, "imageOrientation");
        Intrinsics.checkNotNullParameter(feature, "feature");
        return new ShowcaseBaseCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, analyticsListValue, primaryCta, secondaryCta, moduleCta, imageDefinition, title, subtitle, minitext, imageOrientation, impressionTrackingAnalytics, feature);
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowcaseBaseCardItem)) {
            return false;
        }
        ShowcaseBaseCardItem showcaseBaseCardItem = (ShowcaseBaseCardItem) other;
        return this.moduleId == showcaseBaseCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, showcaseBaseCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, showcaseBaseCardItem.sourceGroupId) && Intrinsics.areEqual(this.moduleName, showcaseBaseCardItem.moduleName) && Intrinsics.areEqual(this.analyticsListValue, showcaseBaseCardItem.analyticsListValue) && Intrinsics.areEqual(this.primaryCta, showcaseBaseCardItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, showcaseBaseCardItem.secondaryCta) && Intrinsics.areEqual(this.moduleCta, showcaseBaseCardItem.moduleCta) && Intrinsics.areEqual(this.imageDefinition, showcaseBaseCardItem.imageDefinition) && Intrinsics.areEqual(this.title, showcaseBaseCardItem.title) && Intrinsics.areEqual(this.subtitle, showcaseBaseCardItem.subtitle) && Intrinsics.areEqual(this.minitext, showcaseBaseCardItem.minitext) && this.imageOrientation == showcaseBaseCardItem.imageOrientation && Intrinsics.areEqual(this.impressionTrackingAnalytics, showcaseBaseCardItem.impressionTrackingAnalytics) && this.feature == showcaseBaseCardItem.feature;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public ImageDefinition getImageDefinition() {
        return this.imageDefinition;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @NotNull
    public ImageOrientation getImageOrientation() {
        return this.imageOrientation;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public Map<String, String> getImpressionTrackingAnalytics() {
        return this.impressionTrackingAnalytics;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public Text getMinitext() {
        return this.minitext;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public CTA getModuleCta() {
        return this.moduleCta;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem, com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public Text getModuleName() {
        return this.moduleName;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public Text getSubtitle() {
        return this.subtitle;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }

    @Override // com.disney.wdpro.support.dashboard.ShowcaseCardItem
    @Nullable
    public Text getTitle() {
        return this.title;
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

    @NotNull
    public String toString() {
        return "ShowcaseBaseCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", analyticsListValue=" + this.analyticsListValue + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", moduleCta=" + this.moduleCta + ", imageDefinition=" + this.imageDefinition + ", title=" + this.title + ", subtitle=" + this.subtitle + ", minitext=" + this.minitext + ", imageOrientation=" + this.imageOrientation + ", impressionTrackingAnalytics=" + this.impressionTrackingAnalytics + ", feature=" + this.feature + ")";
    }

    public /* synthetic */ ShowcaseBaseCardItem(CardItem.Module module, String str, String str2, Text text, String str3, CTA cta, CTA cta2, CTA cta3, ImageDefinition imageDefinition, Text text2, Text text3, Text text4, ImageOrientation imageOrientation, Map map, CardItem.Feature feature, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : cta, (i & 64) != 0 ? null : cta2, (i & 128) != 0 ? null : cta3, imageDefinition, (i & 512) != 0 ? null : text2, (i & 1024) != 0 ? null : text3, (i & 2048) != 0 ? null : text4, (i & 4096) != 0 ? ImageOrientation.TOP : imageOrientation, (i & 8192) != 0 ? null : map, (i & 16384) != 0 ? CardItem.Feature.DASHBOARD : feature);
    }
}
