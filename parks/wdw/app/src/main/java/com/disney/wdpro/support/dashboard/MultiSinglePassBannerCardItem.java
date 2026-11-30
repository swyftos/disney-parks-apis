package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.ftue.FtueActivity;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÁ\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0017\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0016HÆ\u0003J\t\u0010H\u001a\u00020\u0018HÆ\u0003JÃ\u0001\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018HÆ\u0001J\u0013\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010MHÖ\u0003J\t\u0010N\u001a\u00020OHÖ\u0001J\t\u0010P\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010$R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b-\u0010+R\u001f\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0014\u00102\u001a\u000203X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0014\u00106\u001a\u000207X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00109¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/support/dashboard/MultiSinglePassBannerCardItem;", "Lcom/disney/wdpro/support/dashboard/CardItem;", ModelsKt.CANCEL_MODULE_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "dynamicModuleId", "", "sourceGroupId", "moduleName", "Lcom/disney/wdpro/support/dashboard/Text;", "analyticsListValue", "imageTitleUrl", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "description", "accessibilityModule", "backgroundGradient", "Lcom/disney/wdpro/support/flex/ColorUI;", "backgroundImageURL", "primaryCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCta", "moduleCta", "impressionTrackingAnalytics", "", FtueActivity.EXTRA_LOB_ID, "Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "<init>", "(Lcom/disney/wdpro/support/dashboard/CardItem$Module;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Lcom/disney/wdpro/support/flex/ColorUI;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/util/Map;Lcom/disney/wdpro/support/dashboard/CardItem$Feature;)V", "getModuleId", "()Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "getDynamicModuleId", "()Ljava/lang/String;", "getSourceGroupId", "getModuleName", "()Lcom/disney/wdpro/support/dashboard/Text;", "getAnalyticsListValue", "getImageTitleUrl", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getDescription", "getAccessibilityModule", "getBackgroundGradient", "()Lcom/disney/wdpro/support/flex/ColorUI;", "getBackgroundImageURL", "getPrimaryCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getSecondaryCta", "getModuleCta", "getImpressionTrackingAnalytics", "()Ljava/util/Map;", "getFeature", "()Lcom/disney/wdpro/support/dashboard/CardItem$Feature;", "templateType", "Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "getTemplateType", "()Lcom/disney/wdpro/support/dashboard/CardItem$Template;", "updatedAt", "", "getUpdatedAt", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "", "other", "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MultiSinglePassBannerCardItem extends CardItem {
    public static final int $stable = 8;

    @Nullable
    private final String accessibilityModule;

    @Nullable
    private final String analyticsListValue;

    @Nullable
    private final ColorUI backgroundGradient;

    @Nullable
    private final ImageDefinition backgroundImageURL;

    @Nullable
    private final Text description;

    @NotNull
    private final String dynamicModuleId;

    @NotNull
    private final CardItem.Feature feature;

    @Nullable
    private final ImageDefinition imageTitleUrl;

    @Nullable
    private final Map<String, String> impressionTrackingAnalytics;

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

    @NotNull
    private final CardItem.Template templateType;
    private final long updatedAt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public MultiSinglePassBannerCardItem(@NotNull CardItem.Module module, @NotNull String str, @Nullable String str2, @Nullable Text text, @Nullable String str3, @JsonProperty("image") @Nullable ImageDefinition imageDefinition, @Nullable Text text2, @Nullable String str4, @Nullable ColorUI colorUI, @Nullable ImageDefinition imageDefinition2, @Nullable CTA cta, @Nullable CTA cta2, @Nullable CTA cta3, @Nullable Map<String, String> map, @NotNull CardItem.Feature feature) {
        super(null);
        Intrinsics.checkNotNullParameter(module, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(str, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        this.moduleId = module;
        this.dynamicModuleId = str;
        this.sourceGroupId = str2;
        this.moduleName = text;
        this.analyticsListValue = str3;
        this.imageTitleUrl = imageDefinition;
        this.description = text2;
        this.accessibilityModule = str4;
        this.backgroundGradient = colorUI;
        this.backgroundImageURL = imageDefinition2;
        this.primaryCta = cta;
        this.secondaryCta = cta2;
        this.moduleCta = cta3;
        this.impressionTrackingAnalytics = map;
        this.feature = feature;
        this.templateType = CardItem.Template.SHOWCASE_LARGE_VARIANT1;
        this.updatedAt = System.currentTimeMillis();
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ImageDefinition getBackgroundImageURL() {
        return this.backgroundImageURL;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final CTA getModuleCta() {
        return this.moduleCta;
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
    public final ImageDefinition getImageTitleUrl() {
        return this.imageTitleUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Text getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAccessibilityModule() {
        return this.accessibilityModule;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ColorUI getBackgroundGradient() {
        return this.backgroundGradient;
    }

    @NotNull
    public final MultiSinglePassBannerCardItem copy(@NotNull CardItem.Module moduleId, @NotNull String dynamicModuleId, @Nullable String sourceGroupId, @Nullable Text moduleName, @Nullable String analyticsListValue, @JsonProperty("image") @Nullable ImageDefinition imageTitleUrl, @Nullable Text description, @Nullable String accessibilityModule, @Nullable ColorUI backgroundGradient, @Nullable ImageDefinition backgroundImageURL, @Nullable CTA primaryCta, @Nullable CTA secondaryCta, @Nullable CTA moduleCta, @Nullable Map<String, String> impressionTrackingAnalytics, @NotNull CardItem.Feature feature) {
        Intrinsics.checkNotNullParameter(moduleId, ModelsKt.CANCEL_MODULE_ID);
        Intrinsics.checkNotNullParameter(dynamicModuleId, "dynamicModuleId");
        Intrinsics.checkNotNullParameter(feature, FtueActivity.EXTRA_LOB_ID);
        return new MultiSinglePassBannerCardItem(moduleId, dynamicModuleId, sourceGroupId, moduleName, analyticsListValue, imageTitleUrl, description, accessibilityModule, backgroundGradient, backgroundImageURL, primaryCta, secondaryCta, moduleCta, impressionTrackingAnalytics, feature);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiSinglePassBannerCardItem)) {
            return false;
        }
        MultiSinglePassBannerCardItem multiSinglePassBannerCardItem = (MultiSinglePassBannerCardItem) other;
        return this.moduleId == multiSinglePassBannerCardItem.moduleId && Intrinsics.areEqual(this.dynamicModuleId, multiSinglePassBannerCardItem.dynamicModuleId) && Intrinsics.areEqual(this.sourceGroupId, multiSinglePassBannerCardItem.sourceGroupId) && Intrinsics.areEqual(this.moduleName, multiSinglePassBannerCardItem.moduleName) && Intrinsics.areEqual(this.analyticsListValue, multiSinglePassBannerCardItem.analyticsListValue) && Intrinsics.areEqual(this.imageTitleUrl, multiSinglePassBannerCardItem.imageTitleUrl) && Intrinsics.areEqual(this.description, multiSinglePassBannerCardItem.description) && Intrinsics.areEqual(this.accessibilityModule, multiSinglePassBannerCardItem.accessibilityModule) && Intrinsics.areEqual(this.backgroundGradient, multiSinglePassBannerCardItem.backgroundGradient) && Intrinsics.areEqual(this.backgroundImageURL, multiSinglePassBannerCardItem.backgroundImageURL) && Intrinsics.areEqual(this.primaryCta, multiSinglePassBannerCardItem.primaryCta) && Intrinsics.areEqual(this.secondaryCta, multiSinglePassBannerCardItem.secondaryCta) && Intrinsics.areEqual(this.moduleCta, multiSinglePassBannerCardItem.moduleCta) && Intrinsics.areEqual(this.impressionTrackingAnalytics, multiSinglePassBannerCardItem.impressionTrackingAnalytics) && this.feature == multiSinglePassBannerCardItem.feature;
    }

    @Nullable
    public final String getAccessibilityModule() {
        return this.accessibilityModule;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    public final ColorUI getBackgroundGradient() {
        return this.backgroundGradient;
    }

    @Nullable
    public final ImageDefinition getBackgroundImageURL() {
        return this.backgroundImageURL;
    }

    @Nullable
    public final Text getDescription() {
        return this.description;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public String getDynamicModuleId() {
        return this.dynamicModuleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Feature getFeature() {
        return this.feature;
    }

    @Nullable
    public final ImageDefinition getImageTitleUrl() {
        return this.imageTitleUrl;
    }

    @Nullable
    public final Map<String, String> getImpressionTrackingAnalytics() {
        return this.impressionTrackingAnalytics;
    }

    @Nullable
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Module getModuleId() {
        return this.moduleId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public Text getModuleName() {
        return this.moduleName;
    }

    @Nullable
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @Nullable
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    @NotNull
    public CardItem.Template getTemplateType() {
        return this.templateType;
    }

    @Override // com.disney.wdpro.support.dashboard.CardItem
    public long getUpdatedAt() {
        return this.updatedAt;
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

    @NotNull
    public String toString() {
        return "MultiSinglePassBannerCardItem(moduleId=" + this.moduleId + ", dynamicModuleId=" + this.dynamicModuleId + ", sourceGroupId=" + this.sourceGroupId + ", moduleName=" + this.moduleName + ", analyticsListValue=" + this.analyticsListValue + ", imageTitleUrl=" + this.imageTitleUrl + ", description=" + this.description + ", accessibilityModule=" + this.accessibilityModule + ", backgroundGradient=" + this.backgroundGradient + ", backgroundImageURL=" + this.backgroundImageURL + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", moduleCta=" + this.moduleCta + ", impressionTrackingAnalytics=" + this.impressionTrackingAnalytics + ", feature=" + this.feature + ")";
    }

    public /* synthetic */ MultiSinglePassBannerCardItem(CardItem.Module module, String str, String str2, Text text, String str3, ImageDefinition imageDefinition, Text text2, String str4, ColorUI colorUI, ImageDefinition imageDefinition2, CTA cta, CTA cta2, CTA cta3, Map map, CardItem.Feature feature, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(module, (i & 2) != 0 ? module.getId() : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : text, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : imageDefinition, (i & 64) != 0 ? null : text2, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : colorUI, (i & 512) != 0 ? null : imageDefinition2, (i & 1024) != 0 ? null : cta, (i & 2048) != 0 ? null : cta2, (i & 4096) != 0 ? null : cta3, (i & 8192) == 0 ? map : null, (i & 16384) != 0 ? CardItem.Feature.DASHBOARD : feature);
    }
}
