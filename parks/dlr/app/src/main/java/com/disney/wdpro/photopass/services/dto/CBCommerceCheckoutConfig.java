package com.disney.wdpro.photopass.services.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B¥\u0001\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0012HÆ\u0003Jª\u0001\u00104\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u00105J\u0013\u00106\u001a\u00020\u00032\b\u00107\u001a\u0004\u0018\u000108HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b \u0010\u0016R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b!\u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006<"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBCommerceCheckoutConfig;", "Ljava/io/Serializable;", "confirmationFinePrintDeltaDefault", "", "congratulationsSubheader", "", "congratulationsText", "importantDetailsHeader", "loadingMessageTextPurchasing", "loadingMessageVerifyingOrder", "putchaseButtonText", "reviewAndPurchaseTitle", "showDeliveryMethodDescription", "showRefundableDisclaimer", "termsAndConditionsCheck", "reviewPurchaseConfig", "Lcom/disney/wdpro/photopass/services/dto/CBReviewPurchaseSections;", "confirmationPurchaseConfig", "Lcom/disney/wdpro/photopass/services/dto/CBConfirmationPurchaseConfig;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBReviewPurchaseSections;Lcom/disney/wdpro/photopass/services/dto/CBConfirmationPurchaseConfig;)V", "getConfirmationFinePrintDeltaDefault", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCongratulationsSubheader", "()Ljava/lang/String;", "getCongratulationsText", "getImportantDetailsHeader", "getLoadingMessageTextPurchasing", "getLoadingMessageVerifyingOrder", "getPutchaseButtonText", "getReviewAndPurchaseTitle", "getShowDeliveryMethodDescription", "getShowRefundableDisclaimer", "getTermsAndConditionsCheck", "getReviewPurchaseConfig", "()Lcom/disney/wdpro/photopass/services/dto/CBReviewPurchaseSections;", "getConfirmationPurchaseConfig", "()Lcom/disney/wdpro/photopass/services/dto/CBConfirmationPurchaseConfig;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBReviewPurchaseSections;Lcom/disney/wdpro/photopass/services/dto/CBConfirmationPurchaseConfig;)Lcom/disney/wdpro/photopass/services/dto/CBCommerceCheckoutConfig;", "equals", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBCommerceCheckoutConfig implements Serializable {

    @Nullable
    private final Boolean confirmationFinePrintDeltaDefault;

    @Nullable
    private final CBConfirmationPurchaseConfig confirmationPurchaseConfig;

    @Nullable
    private final String congratulationsSubheader;

    @Nullable
    private final String congratulationsText;

    @Nullable
    private final String importantDetailsHeader;

    @Nullable
    private final String loadingMessageTextPurchasing;

    @Nullable
    private final String loadingMessageVerifyingOrder;

    @Nullable
    private final String putchaseButtonText;

    @Nullable
    private final String reviewAndPurchaseTitle;

    @Nullable
    private final CBReviewPurchaseSections reviewPurchaseConfig;

    @Nullable
    private final Boolean showDeliveryMethodDescription;

    @Nullable
    private final Boolean showRefundableDisclaimer;

    @Nullable
    private final String termsAndConditionsCheck;

    @JsonCreator
    public CBCommerceCheckoutConfig() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    public static /* synthetic */ CBCommerceCheckoutConfig copy$default(CBCommerceCheckoutConfig cBCommerceCheckoutConfig, Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool2, Boolean bool3, String str8, CBReviewPurchaseSections cBReviewPurchaseSections, CBConfirmationPurchaseConfig cBConfirmationPurchaseConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = cBCommerceCheckoutConfig.confirmationFinePrintDeltaDefault;
        }
        return cBCommerceCheckoutConfig.copy(bool, (i & 2) != 0 ? cBCommerceCheckoutConfig.congratulationsSubheader : str, (i & 4) != 0 ? cBCommerceCheckoutConfig.congratulationsText : str2, (i & 8) != 0 ? cBCommerceCheckoutConfig.importantDetailsHeader : str3, (i & 16) != 0 ? cBCommerceCheckoutConfig.loadingMessageTextPurchasing : str4, (i & 32) != 0 ? cBCommerceCheckoutConfig.loadingMessageVerifyingOrder : str5, (i & 64) != 0 ? cBCommerceCheckoutConfig.putchaseButtonText : str6, (i & 128) != 0 ? cBCommerceCheckoutConfig.reviewAndPurchaseTitle : str7, (i & 256) != 0 ? cBCommerceCheckoutConfig.showDeliveryMethodDescription : bool2, (i & 512) != 0 ? cBCommerceCheckoutConfig.showRefundableDisclaimer : bool3, (i & 1024) != 0 ? cBCommerceCheckoutConfig.termsAndConditionsCheck : str8, (i & 2048) != 0 ? cBCommerceCheckoutConfig.reviewPurchaseConfig : cBReviewPurchaseSections, (i & 4096) != 0 ? cBCommerceCheckoutConfig.confirmationPurchaseConfig : cBConfirmationPurchaseConfig);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getConfirmationFinePrintDeltaDefault() {
        return this.confirmationFinePrintDeltaDefault;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getShowRefundableDisclaimer() {
        return this.showRefundableDisclaimer;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTermsAndConditionsCheck() {
        return this.termsAndConditionsCheck;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final CBReviewPurchaseSections getReviewPurchaseConfig() {
        return this.reviewPurchaseConfig;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final CBConfirmationPurchaseConfig getConfirmationPurchaseConfig() {
        return this.confirmationPurchaseConfig;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCongratulationsSubheader() {
        return this.congratulationsSubheader;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCongratulationsText() {
        return this.congratulationsText;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImportantDetailsHeader() {
        return this.importantDetailsHeader;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLoadingMessageTextPurchasing() {
        return this.loadingMessageTextPurchasing;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLoadingMessageVerifyingOrder() {
        return this.loadingMessageVerifyingOrder;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPutchaseButtonText() {
        return this.putchaseButtonText;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getReviewAndPurchaseTitle() {
        return this.reviewAndPurchaseTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getShowDeliveryMethodDescription() {
        return this.showDeliveryMethodDescription;
    }

    @NotNull
    public final CBCommerceCheckoutConfig copy(@JsonProperty("confirmationFinePrintDeltaDefault") @Nullable Boolean confirmationFinePrintDeltaDefault, @JsonProperty("congratulationsSubheader") @Nullable String congratulationsSubheader, @JsonProperty("congratulationsText") @Nullable String congratulationsText, @JsonProperty("importantDetailsHeader") @Nullable String importantDetailsHeader, @JsonProperty("loadingMessageTextPurchasing") @Nullable String loadingMessageTextPurchasing, @JsonProperty("loadingMessageVerifyingOrder") @Nullable String loadingMessageVerifyingOrder, @JsonProperty("putchaseButtonText") @Nullable String putchaseButtonText, @JsonProperty("reviewAndPurchaseTitle") @Nullable String reviewAndPurchaseTitle, @JsonProperty("showDeliveryMethodDescription") @Nullable Boolean showDeliveryMethodDescription, @JsonProperty("showRefundableDisclaimer") @Nullable Boolean showRefundableDisclaimer, @JsonProperty("termsAndConditionsCheck") @Nullable String termsAndConditionsCheck, @JsonProperty("reviewPurchaseConfig") @Nullable CBReviewPurchaseSections reviewPurchaseConfig, @JsonProperty("confirmationPurchaseConfig") @Nullable CBConfirmationPurchaseConfig confirmationPurchaseConfig) {
        return new CBCommerceCheckoutConfig(confirmationFinePrintDeltaDefault, congratulationsSubheader, congratulationsText, importantDetailsHeader, loadingMessageTextPurchasing, loadingMessageVerifyingOrder, putchaseButtonText, reviewAndPurchaseTitle, showDeliveryMethodDescription, showRefundableDisclaimer, termsAndConditionsCheck, reviewPurchaseConfig, confirmationPurchaseConfig);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBCommerceCheckoutConfig)) {
            return false;
        }
        CBCommerceCheckoutConfig cBCommerceCheckoutConfig = (CBCommerceCheckoutConfig) other;
        return Intrinsics.areEqual(this.confirmationFinePrintDeltaDefault, cBCommerceCheckoutConfig.confirmationFinePrintDeltaDefault) && Intrinsics.areEqual(this.congratulationsSubheader, cBCommerceCheckoutConfig.congratulationsSubheader) && Intrinsics.areEqual(this.congratulationsText, cBCommerceCheckoutConfig.congratulationsText) && Intrinsics.areEqual(this.importantDetailsHeader, cBCommerceCheckoutConfig.importantDetailsHeader) && Intrinsics.areEqual(this.loadingMessageTextPurchasing, cBCommerceCheckoutConfig.loadingMessageTextPurchasing) && Intrinsics.areEqual(this.loadingMessageVerifyingOrder, cBCommerceCheckoutConfig.loadingMessageVerifyingOrder) && Intrinsics.areEqual(this.putchaseButtonText, cBCommerceCheckoutConfig.putchaseButtonText) && Intrinsics.areEqual(this.reviewAndPurchaseTitle, cBCommerceCheckoutConfig.reviewAndPurchaseTitle) && Intrinsics.areEqual(this.showDeliveryMethodDescription, cBCommerceCheckoutConfig.showDeliveryMethodDescription) && Intrinsics.areEqual(this.showRefundableDisclaimer, cBCommerceCheckoutConfig.showRefundableDisclaimer) && Intrinsics.areEqual(this.termsAndConditionsCheck, cBCommerceCheckoutConfig.termsAndConditionsCheck) && Intrinsics.areEqual(this.reviewPurchaseConfig, cBCommerceCheckoutConfig.reviewPurchaseConfig) && Intrinsics.areEqual(this.confirmationPurchaseConfig, cBCommerceCheckoutConfig.confirmationPurchaseConfig);
    }

    @Nullable
    public final Boolean getConfirmationFinePrintDeltaDefault() {
        return this.confirmationFinePrintDeltaDefault;
    }

    @Nullable
    public final CBConfirmationPurchaseConfig getConfirmationPurchaseConfig() {
        return this.confirmationPurchaseConfig;
    }

    @Nullable
    public final String getCongratulationsSubheader() {
        return this.congratulationsSubheader;
    }

    @Nullable
    public final String getCongratulationsText() {
        return this.congratulationsText;
    }

    @Nullable
    public final String getImportantDetailsHeader() {
        return this.importantDetailsHeader;
    }

    @Nullable
    public final String getLoadingMessageTextPurchasing() {
        return this.loadingMessageTextPurchasing;
    }

    @Nullable
    public final String getLoadingMessageVerifyingOrder() {
        return this.loadingMessageVerifyingOrder;
    }

    @Nullable
    public final String getPutchaseButtonText() {
        return this.putchaseButtonText;
    }

    @Nullable
    public final String getReviewAndPurchaseTitle() {
        return this.reviewAndPurchaseTitle;
    }

    @Nullable
    public final CBReviewPurchaseSections getReviewPurchaseConfig() {
        return this.reviewPurchaseConfig;
    }

    @Nullable
    public final Boolean getShowDeliveryMethodDescription() {
        return this.showDeliveryMethodDescription;
    }

    @Nullable
    public final Boolean getShowRefundableDisclaimer() {
        return this.showRefundableDisclaimer;
    }

    @Nullable
    public final String getTermsAndConditionsCheck() {
        return this.termsAndConditionsCheck;
    }

    public int hashCode() {
        Boolean bool = this.confirmationFinePrintDeltaDefault;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.congratulationsSubheader;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.congratulationsText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.importantDetailsHeader;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.loadingMessageTextPurchasing;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.loadingMessageVerifyingOrder;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.putchaseButtonText;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.reviewAndPurchaseTitle;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool2 = this.showDeliveryMethodDescription;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.showRefundableDisclaimer;
        int iHashCode10 = (iHashCode9 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str8 = this.termsAndConditionsCheck;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        CBReviewPurchaseSections cBReviewPurchaseSections = this.reviewPurchaseConfig;
        int iHashCode12 = (iHashCode11 + (cBReviewPurchaseSections == null ? 0 : cBReviewPurchaseSections.hashCode())) * 31;
        CBConfirmationPurchaseConfig cBConfirmationPurchaseConfig = this.confirmationPurchaseConfig;
        return iHashCode12 + (cBConfirmationPurchaseConfig != null ? cBConfirmationPurchaseConfig.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBCommerceCheckoutConfig(confirmationFinePrintDeltaDefault=" + this.confirmationFinePrintDeltaDefault + ", congratulationsSubheader=" + this.congratulationsSubheader + ", congratulationsText=" + this.congratulationsText + ", importantDetailsHeader=" + this.importantDetailsHeader + ", loadingMessageTextPurchasing=" + this.loadingMessageTextPurchasing + ", loadingMessageVerifyingOrder=" + this.loadingMessageVerifyingOrder + ", putchaseButtonText=" + this.putchaseButtonText + ", reviewAndPurchaseTitle=" + this.reviewAndPurchaseTitle + ", showDeliveryMethodDescription=" + this.showDeliveryMethodDescription + ", showRefundableDisclaimer=" + this.showRefundableDisclaimer + ", termsAndConditionsCheck=" + this.termsAndConditionsCheck + ", reviewPurchaseConfig=" + this.reviewPurchaseConfig + ", confirmationPurchaseConfig=" + this.confirmationPurchaseConfig + ")";
    }

    @JsonCreator
    public CBCommerceCheckoutConfig(@JsonProperty("confirmationFinePrintDeltaDefault") @Nullable Boolean bool, @JsonProperty("congratulationsSubheader") @Nullable String str, @JsonProperty("congratulationsText") @Nullable String str2, @JsonProperty("importantDetailsHeader") @Nullable String str3, @JsonProperty("loadingMessageTextPurchasing") @Nullable String str4, @JsonProperty("loadingMessageVerifyingOrder") @Nullable String str5, @JsonProperty("putchaseButtonText") @Nullable String str6, @JsonProperty("reviewAndPurchaseTitle") @Nullable String str7, @JsonProperty("showDeliveryMethodDescription") @Nullable Boolean bool2, @JsonProperty("showRefundableDisclaimer") @Nullable Boolean bool3, @JsonProperty("termsAndConditionsCheck") @Nullable String str8, @JsonProperty("reviewPurchaseConfig") @Nullable CBReviewPurchaseSections cBReviewPurchaseSections, @JsonProperty("confirmationPurchaseConfig") @Nullable CBConfirmationPurchaseConfig cBConfirmationPurchaseConfig) {
        this.confirmationFinePrintDeltaDefault = bool;
        this.congratulationsSubheader = str;
        this.congratulationsText = str2;
        this.importantDetailsHeader = str3;
        this.loadingMessageTextPurchasing = str4;
        this.loadingMessageVerifyingOrder = str5;
        this.putchaseButtonText = str6;
        this.reviewAndPurchaseTitle = str7;
        this.showDeliveryMethodDescription = bool2;
        this.showRefundableDisclaimer = bool3;
        this.termsAndConditionsCheck = str8;
        this.reviewPurchaseConfig = cBReviewPurchaseSections;
        this.confirmationPurchaseConfig = cBConfirmationPurchaseConfig;
    }

    public /* synthetic */ CBCommerceCheckoutConfig(Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool2, Boolean bool3, String str8, CBReviewPurchaseSections cBReviewPurchaseSections, CBConfirmationPurchaseConfig cBConfirmationPurchaseConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? null : bool2, (i & 512) != 0 ? null : bool3, (i & 1024) != 0 ? null : str8, (i & 2048) != 0 ? null : cBReviewPurchaseSections, (i & 4096) != 0 ? null : cBConfirmationPurchaseConfig);
    }
}
