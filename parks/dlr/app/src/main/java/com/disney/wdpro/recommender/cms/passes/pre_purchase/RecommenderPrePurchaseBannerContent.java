package com.disney.wdpro.recommender.cms.passes.pre_purchase;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.recommender.core.fragments.LottieLoaderFragment;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001;B\u0093\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J±\u0001\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016¨\u0006<"}, d2 = {"Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/RecommenderPrePurchaseBannerContent;", "", "image", "", "imageAccessibility", "backgroundImage", "backgroundGradient", RecommenderThemerConstants.DESCRIPTION, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "moduleAccessibility", "title", LottieLoaderFragment.ARG_TEXT_COLOR, "moduleOrderingId", "primaryCTA", "Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/RecommenderPrePurchaseBannerContent$PrePurchaseBannerCTA;", "secondaryCTA", "moduleCTA", "maxAppVersion", "minAppVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/RecommenderPrePurchaseBannerContent$PrePurchaseBannerCTA;Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/RecommenderPrePurchaseBannerContent$PrePurchaseBannerCTA;Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/RecommenderPrePurchaseBannerContent$PrePurchaseBannerCTA;Ljava/lang/String;Ljava/lang/String;)V", "getImage", "()Ljava/lang/String;", "getImageAccessibility", "getBackgroundImage", "getBackgroundGradient", "getDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getModuleAccessibility", "getTitle", "getTextColor", "getModuleOrderingId", "getPrimaryCTA", "()Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/RecommenderPrePurchaseBannerContent$PrePurchaseBannerCTA;", "getSecondaryCTA", "getModuleCTA", "getMaxAppVersion", "getMinAppVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "", "toString", "PrePurchaseBannerCTA", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderPrePurchaseBannerContent {

    @Nullable
    private final String backgroundGradient;

    @Nullable
    private final String backgroundImage;

    @Nullable
    private final TextWithAccessibility description;

    @Nullable
    private final String image;

    @Nullable
    private final String imageAccessibility;

    @Nullable
    private final String maxAppVersion;

    @Nullable
    private final String minAppVersion;

    @Nullable
    private final String moduleAccessibility;

    @Nullable
    private final PrePurchaseBannerCTA moduleCTA;

    @Nullable
    private final String moduleOrderingId;

    @Nullable
    private final PrePurchaseBannerCTA primaryCTA;

    @Nullable
    private final PrePurchaseBannerCTA secondaryCTA;

    @Nullable
    private final String textColor;

    @Nullable
    private final TextWithAccessibility title;

    public RecommenderPrePurchaseBannerContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable TextWithAccessibility textWithAccessibility, @Nullable String str5, @Nullable TextWithAccessibility textWithAccessibility2, @Nullable String str6, @Nullable String str7, @Nullable PrePurchaseBannerCTA prePurchaseBannerCTA, @Nullable PrePurchaseBannerCTA prePurchaseBannerCTA2, @Nullable PrePurchaseBannerCTA prePurchaseBannerCTA3, @Nullable String str8, @Nullable String str9) {
        this.image = str;
        this.imageAccessibility = str2;
        this.backgroundImage = str3;
        this.backgroundGradient = str4;
        this.description = textWithAccessibility;
        this.moduleAccessibility = str5;
        this.title = textWithAccessibility2;
        this.textColor = str6;
        this.moduleOrderingId = str7;
        this.primaryCTA = prePurchaseBannerCTA;
        this.secondaryCTA = prePurchaseBannerCTA2;
        this.moduleCTA = prePurchaseBannerCTA3;
        this.maxAppVersion = str8;
        this.minAppVersion = str9;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final PrePurchaseBannerCTA getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final PrePurchaseBannerCTA getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final PrePurchaseBannerCTA getModuleCTA() {
        return this.moduleCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getMaxAppVersion() {
        return this.maxAppVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImageAccessibility() {
        return this.imageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBackgroundGradient() {
        return this.backgroundGradient;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getModuleAccessibility() {
        return this.moduleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getModuleOrderingId() {
        return this.moduleOrderingId;
    }

    @NotNull
    public final RecommenderPrePurchaseBannerContent copy(@Nullable String image, @Nullable String imageAccessibility, @Nullable String backgroundImage, @Nullable String backgroundGradient, @Nullable TextWithAccessibility description, @Nullable String moduleAccessibility, @Nullable TextWithAccessibility title, @Nullable String textColor, @Nullable String moduleOrderingId, @Nullable PrePurchaseBannerCTA primaryCTA, @Nullable PrePurchaseBannerCTA secondaryCTA, @Nullable PrePurchaseBannerCTA moduleCTA, @Nullable String maxAppVersion, @Nullable String minAppVersion) {
        return new RecommenderPrePurchaseBannerContent(image, imageAccessibility, backgroundImage, backgroundGradient, description, moduleAccessibility, title, textColor, moduleOrderingId, primaryCTA, secondaryCTA, moduleCTA, maxAppVersion, minAppVersion);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderPrePurchaseBannerContent)) {
            return false;
        }
        RecommenderPrePurchaseBannerContent recommenderPrePurchaseBannerContent = (RecommenderPrePurchaseBannerContent) other;
        return Intrinsics.areEqual(this.image, recommenderPrePurchaseBannerContent.image) && Intrinsics.areEqual(this.imageAccessibility, recommenderPrePurchaseBannerContent.imageAccessibility) && Intrinsics.areEqual(this.backgroundImage, recommenderPrePurchaseBannerContent.backgroundImage) && Intrinsics.areEqual(this.backgroundGradient, recommenderPrePurchaseBannerContent.backgroundGradient) && Intrinsics.areEqual(this.description, recommenderPrePurchaseBannerContent.description) && Intrinsics.areEqual(this.moduleAccessibility, recommenderPrePurchaseBannerContent.moduleAccessibility) && Intrinsics.areEqual(this.title, recommenderPrePurchaseBannerContent.title) && Intrinsics.areEqual(this.textColor, recommenderPrePurchaseBannerContent.textColor) && Intrinsics.areEqual(this.moduleOrderingId, recommenderPrePurchaseBannerContent.moduleOrderingId) && Intrinsics.areEqual(this.primaryCTA, recommenderPrePurchaseBannerContent.primaryCTA) && Intrinsics.areEqual(this.secondaryCTA, recommenderPrePurchaseBannerContent.secondaryCTA) && Intrinsics.areEqual(this.moduleCTA, recommenderPrePurchaseBannerContent.moduleCTA) && Intrinsics.areEqual(this.maxAppVersion, recommenderPrePurchaseBannerContent.maxAppVersion) && Intrinsics.areEqual(this.minAppVersion, recommenderPrePurchaseBannerContent.minAppVersion);
    }

    @Nullable
    public final String getBackgroundGradient() {
        return this.backgroundGradient;
    }

    @Nullable
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    @Nullable
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @Nullable
    public final String getImage() {
        return this.image;
    }

    @Nullable
    public final String getImageAccessibility() {
        return this.imageAccessibility;
    }

    @Nullable
    public final String getMaxAppVersion() {
        return this.maxAppVersion;
    }

    @Nullable
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @Nullable
    public final String getModuleAccessibility() {
        return this.moduleAccessibility;
    }

    @Nullable
    public final PrePurchaseBannerCTA getModuleCTA() {
        return this.moduleCTA;
    }

    @Nullable
    public final String getModuleOrderingId() {
        return this.moduleOrderingId;
    }

    @Nullable
    public final PrePurchaseBannerCTA getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    public final PrePurchaseBannerCTA getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @Nullable
    public final String getTextColor() {
        return this.textColor;
    }

    @Nullable
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.image;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imageAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backgroundImage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.backgroundGradient;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        TextWithAccessibility textWithAccessibility = this.description;
        int iHashCode5 = (iHashCode4 + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31;
        String str5 = this.moduleAccessibility;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        TextWithAccessibility textWithAccessibility2 = this.title;
        int iHashCode7 = (iHashCode6 + (textWithAccessibility2 == null ? 0 : textWithAccessibility2.hashCode())) * 31;
        String str6 = this.textColor;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.moduleOrderingId;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        PrePurchaseBannerCTA prePurchaseBannerCTA = this.primaryCTA;
        int iHashCode10 = (iHashCode9 + (prePurchaseBannerCTA == null ? 0 : prePurchaseBannerCTA.hashCode())) * 31;
        PrePurchaseBannerCTA prePurchaseBannerCTA2 = this.secondaryCTA;
        int iHashCode11 = (iHashCode10 + (prePurchaseBannerCTA2 == null ? 0 : prePurchaseBannerCTA2.hashCode())) * 31;
        PrePurchaseBannerCTA prePurchaseBannerCTA3 = this.moduleCTA;
        int iHashCode12 = (iHashCode11 + (prePurchaseBannerCTA3 == null ? 0 : prePurchaseBannerCTA3.hashCode())) * 31;
        String str8 = this.maxAppVersion;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.minAppVersion;
        return iHashCode13 + (str9 != null ? str9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecommenderPrePurchaseBannerContent(image=" + this.image + ", imageAccessibility=" + this.imageAccessibility + ", backgroundImage=" + this.backgroundImage + ", backgroundGradient=" + this.backgroundGradient + ", description=" + this.description + ", moduleAccessibility=" + this.moduleAccessibility + ", title=" + this.title + ", textColor=" + this.textColor + ", moduleOrderingId=" + this.moduleOrderingId + ", primaryCTA=" + this.primaryCTA + ", secondaryCTA=" + this.secondaryCTA + ", moduleCTA=" + this.moduleCTA + ", maxAppVersion=" + this.maxAppVersion + ", minAppVersion=" + this.minAppVersion + ")";
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JW\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/RecommenderPrePurchaseBannerContent$PrePurchaseBannerCTA;", "", RecommenderThemerConstants.TEXT, "", "deeplink", "analytics", "", "backgroundColor", "borderColor", LottieLoaderFragment.ARG_TEXT_COLOR, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getDeeplink", "getAnalytics", "()Ljava/util/Map;", "getBackgroundColor", "getBorderColor", "getTextColor", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PrePurchaseBannerCTA {

        @NotNull
        private final Map<String, String> analytics;

        @Nullable
        private final String backgroundColor;

        @Nullable
        private final String borderColor;

        @NotNull
        private final String deeplink;

        @NotNull
        private final String text;

        @Nullable
        private final String textColor;

        public PrePurchaseBannerCTA(@NotNull String str, @NotNull String str2, @NotNull Map<String, String> map, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            Intrinsics.checkNotNullParameter(str, RecommenderThemerConstants.TEXT);
            Intrinsics.checkNotNullParameter(str2, "deeplink");
            Intrinsics.checkNotNullParameter(map, "analytics");
            this.text = str;
            this.deeplink = str2;
            this.analytics = map;
            this.backgroundColor = str3;
            this.borderColor = str4;
            this.textColor = str5;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PrePurchaseBannerCTA copy$default(PrePurchaseBannerCTA prePurchaseBannerCTA, String str, String str2, Map map, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = prePurchaseBannerCTA.text;
            }
            if ((i & 2) != 0) {
                str2 = prePurchaseBannerCTA.deeplink;
            }
            if ((i & 4) != 0) {
                map = prePurchaseBannerCTA.analytics;
            }
            if ((i & 8) != 0) {
                str3 = prePurchaseBannerCTA.backgroundColor;
            }
            if ((i & 16) != 0) {
                str4 = prePurchaseBannerCTA.borderColor;
            }
            if ((i & 32) != 0) {
                str5 = prePurchaseBannerCTA.textColor;
            }
            String str6 = str4;
            String str7 = str5;
            return prePurchaseBannerCTA.copy(str, str2, map, str3, str6, str7);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDeeplink() {
            return this.deeplink;
        }

        @NotNull
        public final Map<String, String> component3() {
            return this.analytics;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getBackgroundColor() {
            return this.backgroundColor;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getBorderColor() {
            return this.borderColor;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getTextColor() {
            return this.textColor;
        }

        @NotNull
        public final PrePurchaseBannerCTA copy(@NotNull String text, @NotNull String deeplink, @NotNull Map<String, String> analytics, @Nullable String backgroundColor, @Nullable String borderColor, @Nullable String textColor) {
            Intrinsics.checkNotNullParameter(text, RecommenderThemerConstants.TEXT);
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            return new PrePurchaseBannerCTA(text, deeplink, analytics, backgroundColor, borderColor, textColor);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrePurchaseBannerCTA)) {
                return false;
            }
            PrePurchaseBannerCTA prePurchaseBannerCTA = (PrePurchaseBannerCTA) other;
            return Intrinsics.areEqual(this.text, prePurchaseBannerCTA.text) && Intrinsics.areEqual(this.deeplink, prePurchaseBannerCTA.deeplink) && Intrinsics.areEqual(this.analytics, prePurchaseBannerCTA.analytics) && Intrinsics.areEqual(this.backgroundColor, prePurchaseBannerCTA.backgroundColor) && Intrinsics.areEqual(this.borderColor, prePurchaseBannerCTA.borderColor) && Intrinsics.areEqual(this.textColor, prePurchaseBannerCTA.textColor);
        }

        @NotNull
        public final Map<String, String> getAnalytics() {
            return this.analytics;
        }

        @Nullable
        public final String getBackgroundColor() {
            return this.backgroundColor;
        }

        @Nullable
        public final String getBorderColor() {
            return this.borderColor;
        }

        @NotNull
        public final String getDeeplink() {
            return this.deeplink;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        @Nullable
        public final String getTextColor() {
            return this.textColor;
        }

        public int hashCode() {
            int iHashCode = ((((this.text.hashCode() * 31) + this.deeplink.hashCode()) * 31) + this.analytics.hashCode()) * 31;
            String str = this.backgroundColor;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.borderColor;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.textColor;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PrePurchaseBannerCTA(text=" + this.text + ", deeplink=" + this.deeplink + ", analytics=" + this.analytics + ", backgroundColor=" + this.backgroundColor + ", borderColor=" + this.borderColor + ", textColor=" + this.textColor + ")";
        }

        public /* synthetic */ PrePurchaseBannerCTA(String str, String str2, Map map, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? MapsKt.emptyMap() : map, str3, str4, str5);
        }
    }
}
