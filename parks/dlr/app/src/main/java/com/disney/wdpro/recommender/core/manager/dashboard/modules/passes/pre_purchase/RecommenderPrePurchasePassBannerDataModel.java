package com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.flex.ColorUI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0099\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\nHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001d¨\u00069"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerDataModel;", "", "imageTitleURL", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "backgroundImageURL", "backgroundGradient", "Lcom/disney/wdpro/support/flex/ColorUI;", RecommenderThemerConstants.DESCRIPTION, "Lcom/disney/wdpro/support/dashboard/Text;", "moduleAccessibility", "", "moduleOrderingId", "analyticsListValue", "primaryCTA", "Lcom/disney/wdpro/support/dashboard/CTA;", "secondaryCTA", "moduleCTA", "pageDetailName", "moduleDetailName", "<init>", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/flex/ColorUI;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Ljava/lang/String;)V", "getImageTitleURL", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "getBackgroundImageURL", "getBackgroundGradient", "()Lcom/disney/wdpro/support/flex/ColorUI;", "getDescription", "()Lcom/disney/wdpro/support/dashboard/Text;", "getModuleAccessibility", "()Ljava/lang/String;", "getModuleOrderingId", "getAnalyticsListValue", "getPrimaryCTA", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getSecondaryCTA", "getModuleCTA", "getPageDetailName", "getModuleDetailName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderPrePurchasePassBannerDataModel {
    public static final int $stable;

    @Nullable
    private final String analyticsListValue;

    @Nullable
    private final ColorUI backgroundGradient;

    @Nullable
    private final ImageDefinition backgroundImageURL;

    @Nullable
    private final Text description;

    @Nullable
    private final ImageDefinition imageTitleURL;

    @Nullable
    private final String moduleAccessibility;

    @Nullable
    private final CTA moduleCTA;

    @Nullable
    private final String moduleDetailName;

    @Nullable
    private final String moduleOrderingId;

    @Nullable
    private final String pageDetailName;

    @Nullable
    private final CTA primaryCTA;

    @Nullable
    private final CTA secondaryCTA;

    static {
        int i = CTA.$stable | Text.$stable | ColorUI.$stable;
        int i2 = ImageDefinition.$stable;
        $stable = i | i2 | i2;
    }

    public RecommenderPrePurchasePassBannerDataModel(@Nullable ImageDefinition imageDefinition, @Nullable ImageDefinition imageDefinition2, @Nullable ColorUI colorUI, @Nullable Text text, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable CTA cta, @Nullable CTA cta2, @Nullable CTA cta3, @Nullable String str4, @Nullable String str5) {
        this.imageTitleURL = imageDefinition;
        this.backgroundImageURL = imageDefinition2;
        this.backgroundGradient = colorUI;
        this.description = text;
        this.moduleAccessibility = str;
        this.moduleOrderingId = str2;
        this.analyticsListValue = str3;
        this.primaryCTA = cta;
        this.secondaryCTA = cta2;
        this.moduleCTA = cta3;
        this.pageDetailName = str4;
        this.moduleDetailName = str5;
    }

    public static /* synthetic */ RecommenderPrePurchasePassBannerDataModel copy$default(RecommenderPrePurchasePassBannerDataModel recommenderPrePurchasePassBannerDataModel, ImageDefinition imageDefinition, ImageDefinition imageDefinition2, ColorUI colorUI, Text text, String str, String str2, String str3, CTA cta, CTA cta2, CTA cta3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            imageDefinition = recommenderPrePurchasePassBannerDataModel.imageTitleURL;
        }
        if ((i & 2) != 0) {
            imageDefinition2 = recommenderPrePurchasePassBannerDataModel.backgroundImageURL;
        }
        if ((i & 4) != 0) {
            colorUI = recommenderPrePurchasePassBannerDataModel.backgroundGradient;
        }
        if ((i & 8) != 0) {
            text = recommenderPrePurchasePassBannerDataModel.description;
        }
        if ((i & 16) != 0) {
            str = recommenderPrePurchasePassBannerDataModel.moduleAccessibility;
        }
        if ((i & 32) != 0) {
            str2 = recommenderPrePurchasePassBannerDataModel.moduleOrderingId;
        }
        if ((i & 64) != 0) {
            str3 = recommenderPrePurchasePassBannerDataModel.analyticsListValue;
        }
        if ((i & 128) != 0) {
            cta = recommenderPrePurchasePassBannerDataModel.primaryCTA;
        }
        if ((i & 256) != 0) {
            cta2 = recommenderPrePurchasePassBannerDataModel.secondaryCTA;
        }
        if ((i & 512) != 0) {
            cta3 = recommenderPrePurchasePassBannerDataModel.moduleCTA;
        }
        if ((i & RecommenderConstants.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0) {
            str4 = recommenderPrePurchasePassBannerDataModel.pageDetailName;
        }
        if ((i & 2048) != 0) {
            str5 = recommenderPrePurchasePassBannerDataModel.moduleDetailName;
        }
        String str6 = str4;
        String str7 = str5;
        CTA cta4 = cta2;
        CTA cta5 = cta3;
        String str8 = str3;
        CTA cta6 = cta;
        String str9 = str;
        String str10 = str2;
        return recommenderPrePurchasePassBannerDataModel.copy(imageDefinition, imageDefinition2, colorUI, text, str9, str10, str8, cta6, cta4, cta5, str6, str7);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ImageDefinition getImageTitleURL() {
        return this.imageTitleURL;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final CTA getModuleCTA() {
        return this.moduleCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPageDetailName() {
        return this.pageDetailName;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getModuleDetailName() {
        return this.moduleDetailName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImageDefinition getBackgroundImageURL() {
        return this.backgroundImageURL;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ColorUI getBackgroundGradient() {
        return this.backgroundGradient;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Text getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getModuleAccessibility() {
        return this.moduleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getModuleOrderingId() {
        return this.moduleOrderingId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CTA getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CTA getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @NotNull
    public final RecommenderPrePurchasePassBannerDataModel copy(@Nullable ImageDefinition imageTitleURL, @Nullable ImageDefinition backgroundImageURL, @Nullable ColorUI backgroundGradient, @Nullable Text description, @Nullable String moduleAccessibility, @Nullable String moduleOrderingId, @Nullable String analyticsListValue, @Nullable CTA primaryCTA, @Nullable CTA secondaryCTA, @Nullable CTA moduleCTA, @Nullable String pageDetailName, @Nullable String moduleDetailName) {
        return new RecommenderPrePurchasePassBannerDataModel(imageTitleURL, backgroundImageURL, backgroundGradient, description, moduleAccessibility, moduleOrderingId, analyticsListValue, primaryCTA, secondaryCTA, moduleCTA, pageDetailName, moduleDetailName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderPrePurchasePassBannerDataModel)) {
            return false;
        }
        RecommenderPrePurchasePassBannerDataModel recommenderPrePurchasePassBannerDataModel = (RecommenderPrePurchasePassBannerDataModel) other;
        return Intrinsics.areEqual(this.imageTitleURL, recommenderPrePurchasePassBannerDataModel.imageTitleURL) && Intrinsics.areEqual(this.backgroundImageURL, recommenderPrePurchasePassBannerDataModel.backgroundImageURL) && Intrinsics.areEqual(this.backgroundGradient, recommenderPrePurchasePassBannerDataModel.backgroundGradient) && Intrinsics.areEqual(this.description, recommenderPrePurchasePassBannerDataModel.description) && Intrinsics.areEqual(this.moduleAccessibility, recommenderPrePurchasePassBannerDataModel.moduleAccessibility) && Intrinsics.areEqual(this.moduleOrderingId, recommenderPrePurchasePassBannerDataModel.moduleOrderingId) && Intrinsics.areEqual(this.analyticsListValue, recommenderPrePurchasePassBannerDataModel.analyticsListValue) && Intrinsics.areEqual(this.primaryCTA, recommenderPrePurchasePassBannerDataModel.primaryCTA) && Intrinsics.areEqual(this.secondaryCTA, recommenderPrePurchasePassBannerDataModel.secondaryCTA) && Intrinsics.areEqual(this.moduleCTA, recommenderPrePurchasePassBannerDataModel.moduleCTA) && Intrinsics.areEqual(this.pageDetailName, recommenderPrePurchasePassBannerDataModel.pageDetailName) && Intrinsics.areEqual(this.moduleDetailName, recommenderPrePurchasePassBannerDataModel.moduleDetailName);
    }

    @Nullable
    public final String getAnalyticsListValue() {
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

    @Nullable
    public final ImageDefinition getImageTitleURL() {
        return this.imageTitleURL;
    }

    @Nullable
    public final String getModuleAccessibility() {
        return this.moduleAccessibility;
    }

    @Nullable
    public final CTA getModuleCTA() {
        return this.moduleCTA;
    }

    @Nullable
    public final String getModuleDetailName() {
        return this.moduleDetailName;
    }

    @Nullable
    public final String getModuleOrderingId() {
        return this.moduleOrderingId;
    }

    @Nullable
    public final String getPageDetailName() {
        return this.pageDetailName;
    }

    @Nullable
    public final CTA getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    public final CTA getSecondaryCTA() {
        return this.secondaryCTA;
    }

    public int hashCode() {
        ImageDefinition imageDefinition = this.imageTitleURL;
        int iHashCode = (imageDefinition == null ? 0 : imageDefinition.hashCode()) * 31;
        ImageDefinition imageDefinition2 = this.backgroundImageURL;
        int iHashCode2 = (iHashCode + (imageDefinition2 == null ? 0 : imageDefinition2.hashCode())) * 31;
        ColorUI colorUI = this.backgroundGradient;
        int iHashCode3 = (iHashCode2 + (colorUI == null ? 0 : colorUI.hashCode())) * 31;
        Text text = this.description;
        int iHashCode4 = (iHashCode3 + (text == null ? 0 : text.hashCode())) * 31;
        String str = this.moduleAccessibility;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.moduleOrderingId;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.analyticsListValue;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        CTA cta = this.primaryCTA;
        int iHashCode8 = (iHashCode7 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCTA;
        int iHashCode9 = (iHashCode8 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        CTA cta3 = this.moduleCTA;
        int iHashCode10 = (iHashCode9 + (cta3 == null ? 0 : cta3.hashCode())) * 31;
        String str4 = this.pageDetailName;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.moduleDetailName;
        return iHashCode11 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecommenderPrePurchasePassBannerDataModel(imageTitleURL=" + this.imageTitleURL + ", backgroundImageURL=" + this.backgroundImageURL + ", backgroundGradient=" + this.backgroundGradient + ", description=" + this.description + ", moduleAccessibility=" + this.moduleAccessibility + ", moduleOrderingId=" + this.moduleOrderingId + ", analyticsListValue=" + this.analyticsListValue + ", primaryCTA=" + this.primaryCTA + ", secondaryCTA=" + this.secondaryCTA + ", moduleCTA=" + this.moduleCTA + ", pageDetailName=" + this.pageDetailName + ", moduleDetailName=" + this.moduleDetailName + ")";
    }
}
