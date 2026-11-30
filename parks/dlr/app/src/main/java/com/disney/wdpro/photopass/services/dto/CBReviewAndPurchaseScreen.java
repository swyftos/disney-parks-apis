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
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÉ\u0001\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0019\u0010\u001aJ\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\nHÆ\u0003JÉ\u0001\u0010B\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010FHÖ\u0003J\t\u0010G\u001a\u00020HHÖ\u0001J\t\u0010I\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0013\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010!R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001eR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001cR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001eR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b1\u0010#¨\u0006J"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBReviewAndPurchaseScreen;", "Ljava/io/Serializable;", "additionalTermsAndConditions", "", "cardOnFileLabel", "Lcom/disney/wdpro/photopass/services/dto/CBTitleMessage;", "contactInfoLabel", "importantDetailsScreenTitle", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "importantNoticeMoMLinkRange", "Lcom/disney/wdpro/photopass/services/dto/CBEnableCTA;", "otherPaymentMethodCTA", "productTermsCTA", "salesTaxLabel", "screenAnalytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "screenTitle", "sponsoredCard", "Lcom/disney/wdpro/photopass/services/dto/CBPaymentError;", "subTotalLabel", "supportedPaymentMethods", "Lcom/disney/wdpro/photopass/services/dto/CBSupportedPaymentsMethods;", "termsAndConditionsLinkRange", "totalLabel", "usTermsCheckCTA", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBTitleMessage;Lcom/disney/wdpro/photopass/services/dto/CBTitleMessage;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBEnableCTA;Lcom/disney/wdpro/photopass/services/dto/CBEnableCTA;Lcom/disney/wdpro/photopass/services/dto/CBEnableCTA;Lcom/disney/wdpro/photopass/services/dto/CBTitleMessage;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBPaymentError;Lcom/disney/wdpro/photopass/services/dto/CBTitleMessage;Lcom/disney/wdpro/photopass/services/dto/CBSupportedPaymentsMethods;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBTitleMessage;Lcom/disney/wdpro/photopass/services/dto/CBEnableCTA;)V", "getAdditionalTermsAndConditions", "()Ljava/lang/String;", "getCardOnFileLabel", "()Lcom/disney/wdpro/photopass/services/dto/CBTitleMessage;", "getContactInfoLabel", "getImportantDetailsScreenTitle", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getImportantNoticeMoMLinkRange", "()Lcom/disney/wdpro/photopass/services/dto/CBEnableCTA;", "getOtherPaymentMethodCTA", "getProductTermsCTA", "getSalesTaxLabel", "getScreenAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getScreenTitle", "getSponsoredCard", "()Lcom/disney/wdpro/photopass/services/dto/CBPaymentError;", "getSubTotalLabel", "getSupportedPaymentMethods", "()Lcom/disney/wdpro/photopass/services/dto/CBSupportedPaymentsMethods;", "getTermsAndConditionsLinkRange", "getTotalLabel", "getUsTermsCheckCTA", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBReviewAndPurchaseScreen implements Serializable {

    @Nullable
    private final String additionalTermsAndConditions;

    @Nullable
    private final CBTitleMessage cardOnFileLabel;

    @Nullable
    private final CBTitleMessage contactInfoLabel;

    @Nullable
    private final CBText importantDetailsScreenTitle;

    @Nullable
    private final CBEnableCTA importantNoticeMoMLinkRange;

    @Nullable
    private final CBEnableCTA otherPaymentMethodCTA;

    @Nullable
    private final CBEnableCTA productTermsCTA;

    @Nullable
    private final CBTitleMessage salesTaxLabel;

    @Nullable
    private final CBAnalytics screenAnalytics;

    @Nullable
    private final CBText screenTitle;

    @Nullable
    private final CBPaymentError sponsoredCard;

    @Nullable
    private final CBTitleMessage subTotalLabel;

    @Nullable
    private final CBSupportedPaymentsMethods supportedPaymentMethods;

    @Nullable
    private final String termsAndConditionsLinkRange;

    @Nullable
    private final CBTitleMessage totalLabel;

    @Nullable
    private final CBEnableCTA usTermsCheckCTA;

    @JsonCreator
    public CBReviewAndPurchaseScreen() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAdditionalTermsAndConditions() {
        return this.additionalTermsAndConditions;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final CBText getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final CBPaymentError getSponsoredCard() {
        return this.sponsoredCard;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final CBTitleMessage getSubTotalLabel() {
        return this.subTotalLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final CBSupportedPaymentsMethods getSupportedPaymentMethods() {
        return this.supportedPaymentMethods;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getTermsAndConditionsLinkRange() {
        return this.termsAndConditionsLinkRange;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final CBTitleMessage getTotalLabel() {
        return this.totalLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final CBEnableCTA getUsTermsCheckCTA() {
        return this.usTermsCheckCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBTitleMessage getCardOnFileLabel() {
        return this.cardOnFileLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBTitleMessage getContactInfoLabel() {
        return this.contactInfoLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBText getImportantDetailsScreenTitle() {
        return this.importantDetailsScreenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBEnableCTA getImportantNoticeMoMLinkRange() {
        return this.importantNoticeMoMLinkRange;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CBEnableCTA getOtherPaymentMethodCTA() {
        return this.otherPaymentMethodCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CBEnableCTA getProductTermsCTA() {
        return this.productTermsCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CBTitleMessage getSalesTaxLabel() {
        return this.salesTaxLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @NotNull
    public final CBReviewAndPurchaseScreen copy(@JsonProperty("additionalTermsAndConditions") @Nullable String additionalTermsAndConditions, @JsonProperty("cardOnFileLabel") @Nullable CBTitleMessage cardOnFileLabel, @JsonProperty("contactInfoLabel") @Nullable CBTitleMessage contactInfoLabel, @JsonProperty("importantDetailsScreenTitle") @Nullable CBText importantDetailsScreenTitle, @JsonProperty("importantNoticeMoMLinkRange") @Nullable CBEnableCTA importantNoticeMoMLinkRange, @JsonProperty("otherPaymentMethodCTA") @Nullable CBEnableCTA otherPaymentMethodCTA, @JsonProperty("productTermsCTA") @Nullable CBEnableCTA productTermsCTA, @JsonProperty("salesTaxLabel") @Nullable CBTitleMessage salesTaxLabel, @JsonProperty("screenAnalytics") @Nullable CBAnalytics screenAnalytics, @JsonProperty("screenTitle") @Nullable CBText screenTitle, @JsonProperty("sponsoredCard") @Nullable CBPaymentError sponsoredCard, @JsonProperty("subTotalLabel") @Nullable CBTitleMessage subTotalLabel, @JsonProperty("supportedPaymentMethods") @Nullable CBSupportedPaymentsMethods supportedPaymentMethods, @JsonProperty("termsAndConditionsLinkRange") @Nullable String termsAndConditionsLinkRange, @JsonProperty("totalLabel") @Nullable CBTitleMessage totalLabel, @JsonProperty("usTermsCheckCTA") @Nullable CBEnableCTA usTermsCheckCTA) {
        return new CBReviewAndPurchaseScreen(additionalTermsAndConditions, cardOnFileLabel, contactInfoLabel, importantDetailsScreenTitle, importantNoticeMoMLinkRange, otherPaymentMethodCTA, productTermsCTA, salesTaxLabel, screenAnalytics, screenTitle, sponsoredCard, subTotalLabel, supportedPaymentMethods, termsAndConditionsLinkRange, totalLabel, usTermsCheckCTA);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBReviewAndPurchaseScreen)) {
            return false;
        }
        CBReviewAndPurchaseScreen cBReviewAndPurchaseScreen = (CBReviewAndPurchaseScreen) other;
        return Intrinsics.areEqual(this.additionalTermsAndConditions, cBReviewAndPurchaseScreen.additionalTermsAndConditions) && Intrinsics.areEqual(this.cardOnFileLabel, cBReviewAndPurchaseScreen.cardOnFileLabel) && Intrinsics.areEqual(this.contactInfoLabel, cBReviewAndPurchaseScreen.contactInfoLabel) && Intrinsics.areEqual(this.importantDetailsScreenTitle, cBReviewAndPurchaseScreen.importantDetailsScreenTitle) && Intrinsics.areEqual(this.importantNoticeMoMLinkRange, cBReviewAndPurchaseScreen.importantNoticeMoMLinkRange) && Intrinsics.areEqual(this.otherPaymentMethodCTA, cBReviewAndPurchaseScreen.otherPaymentMethodCTA) && Intrinsics.areEqual(this.productTermsCTA, cBReviewAndPurchaseScreen.productTermsCTA) && Intrinsics.areEqual(this.salesTaxLabel, cBReviewAndPurchaseScreen.salesTaxLabel) && Intrinsics.areEqual(this.screenAnalytics, cBReviewAndPurchaseScreen.screenAnalytics) && Intrinsics.areEqual(this.screenTitle, cBReviewAndPurchaseScreen.screenTitle) && Intrinsics.areEqual(this.sponsoredCard, cBReviewAndPurchaseScreen.sponsoredCard) && Intrinsics.areEqual(this.subTotalLabel, cBReviewAndPurchaseScreen.subTotalLabel) && Intrinsics.areEqual(this.supportedPaymentMethods, cBReviewAndPurchaseScreen.supportedPaymentMethods) && Intrinsics.areEqual(this.termsAndConditionsLinkRange, cBReviewAndPurchaseScreen.termsAndConditionsLinkRange) && Intrinsics.areEqual(this.totalLabel, cBReviewAndPurchaseScreen.totalLabel) && Intrinsics.areEqual(this.usTermsCheckCTA, cBReviewAndPurchaseScreen.usTermsCheckCTA);
    }

    @Nullable
    public final String getAdditionalTermsAndConditions() {
        return this.additionalTermsAndConditions;
    }

    @Nullable
    public final CBTitleMessage getCardOnFileLabel() {
        return this.cardOnFileLabel;
    }

    @Nullable
    public final CBTitleMessage getContactInfoLabel() {
        return this.contactInfoLabel;
    }

    @Nullable
    public final CBText getImportantDetailsScreenTitle() {
        return this.importantDetailsScreenTitle;
    }

    @Nullable
    public final CBEnableCTA getImportantNoticeMoMLinkRange() {
        return this.importantNoticeMoMLinkRange;
    }

    @Nullable
    public final CBEnableCTA getOtherPaymentMethodCTA() {
        return this.otherPaymentMethodCTA;
    }

    @Nullable
    public final CBEnableCTA getProductTermsCTA() {
        return this.productTermsCTA;
    }

    @Nullable
    public final CBTitleMessage getSalesTaxLabel() {
        return this.salesTaxLabel;
    }

    @Nullable
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    public final CBText getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    public final CBPaymentError getSponsoredCard() {
        return this.sponsoredCard;
    }

    @Nullable
    public final CBTitleMessage getSubTotalLabel() {
        return this.subTotalLabel;
    }

    @Nullable
    public final CBSupportedPaymentsMethods getSupportedPaymentMethods() {
        return this.supportedPaymentMethods;
    }

    @Nullable
    public final String getTermsAndConditionsLinkRange() {
        return this.termsAndConditionsLinkRange;
    }

    @Nullable
    public final CBTitleMessage getTotalLabel() {
        return this.totalLabel;
    }

    @Nullable
    public final CBEnableCTA getUsTermsCheckCTA() {
        return this.usTermsCheckCTA;
    }

    public int hashCode() {
        String str = this.additionalTermsAndConditions;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CBTitleMessage cBTitleMessage = this.cardOnFileLabel;
        int iHashCode2 = (iHashCode + (cBTitleMessage == null ? 0 : cBTitleMessage.hashCode())) * 31;
        CBTitleMessage cBTitleMessage2 = this.contactInfoLabel;
        int iHashCode3 = (iHashCode2 + (cBTitleMessage2 == null ? 0 : cBTitleMessage2.hashCode())) * 31;
        CBText cBText = this.importantDetailsScreenTitle;
        int iHashCode4 = (iHashCode3 + (cBText == null ? 0 : cBText.hashCode())) * 31;
        CBEnableCTA cBEnableCTA = this.importantNoticeMoMLinkRange;
        int iHashCode5 = (iHashCode4 + (cBEnableCTA == null ? 0 : cBEnableCTA.hashCode())) * 31;
        CBEnableCTA cBEnableCTA2 = this.otherPaymentMethodCTA;
        int iHashCode6 = (iHashCode5 + (cBEnableCTA2 == null ? 0 : cBEnableCTA2.hashCode())) * 31;
        CBEnableCTA cBEnableCTA3 = this.productTermsCTA;
        int iHashCode7 = (iHashCode6 + (cBEnableCTA3 == null ? 0 : cBEnableCTA3.hashCode())) * 31;
        CBTitleMessage cBTitleMessage3 = this.salesTaxLabel;
        int iHashCode8 = (iHashCode7 + (cBTitleMessage3 == null ? 0 : cBTitleMessage3.hashCode())) * 31;
        CBAnalytics cBAnalytics = this.screenAnalytics;
        int iHashCode9 = (iHashCode8 + (cBAnalytics == null ? 0 : cBAnalytics.hashCode())) * 31;
        CBText cBText2 = this.screenTitle;
        int iHashCode10 = (iHashCode9 + (cBText2 == null ? 0 : cBText2.hashCode())) * 31;
        CBPaymentError cBPaymentError = this.sponsoredCard;
        int iHashCode11 = (iHashCode10 + (cBPaymentError == null ? 0 : cBPaymentError.hashCode())) * 31;
        CBTitleMessage cBTitleMessage4 = this.subTotalLabel;
        int iHashCode12 = (iHashCode11 + (cBTitleMessage4 == null ? 0 : cBTitleMessage4.hashCode())) * 31;
        CBSupportedPaymentsMethods cBSupportedPaymentsMethods = this.supportedPaymentMethods;
        int iHashCode13 = (iHashCode12 + (cBSupportedPaymentsMethods == null ? 0 : cBSupportedPaymentsMethods.hashCode())) * 31;
        String str2 = this.termsAndConditionsLinkRange;
        int iHashCode14 = (iHashCode13 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CBTitleMessage cBTitleMessage5 = this.totalLabel;
        int iHashCode15 = (iHashCode14 + (cBTitleMessage5 == null ? 0 : cBTitleMessage5.hashCode())) * 31;
        CBEnableCTA cBEnableCTA4 = this.usTermsCheckCTA;
        return iHashCode15 + (cBEnableCTA4 != null ? cBEnableCTA4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBReviewAndPurchaseScreen(additionalTermsAndConditions=" + this.additionalTermsAndConditions + ", cardOnFileLabel=" + this.cardOnFileLabel + ", contactInfoLabel=" + this.contactInfoLabel + ", importantDetailsScreenTitle=" + this.importantDetailsScreenTitle + ", importantNoticeMoMLinkRange=" + this.importantNoticeMoMLinkRange + ", otherPaymentMethodCTA=" + this.otherPaymentMethodCTA + ", productTermsCTA=" + this.productTermsCTA + ", salesTaxLabel=" + this.salesTaxLabel + ", screenAnalytics=" + this.screenAnalytics + ", screenTitle=" + this.screenTitle + ", sponsoredCard=" + this.sponsoredCard + ", subTotalLabel=" + this.subTotalLabel + ", supportedPaymentMethods=" + this.supportedPaymentMethods + ", termsAndConditionsLinkRange=" + this.termsAndConditionsLinkRange + ", totalLabel=" + this.totalLabel + ", usTermsCheckCTA=" + this.usTermsCheckCTA + ")";
    }

    @JsonCreator
    public CBReviewAndPurchaseScreen(@JsonProperty("additionalTermsAndConditions") @Nullable String str, @JsonProperty("cardOnFileLabel") @Nullable CBTitleMessage cBTitleMessage, @JsonProperty("contactInfoLabel") @Nullable CBTitleMessage cBTitleMessage2, @JsonProperty("importantDetailsScreenTitle") @Nullable CBText cBText, @JsonProperty("importantNoticeMoMLinkRange") @Nullable CBEnableCTA cBEnableCTA, @JsonProperty("otherPaymentMethodCTA") @Nullable CBEnableCTA cBEnableCTA2, @JsonProperty("productTermsCTA") @Nullable CBEnableCTA cBEnableCTA3, @JsonProperty("salesTaxLabel") @Nullable CBTitleMessage cBTitleMessage3, @JsonProperty("screenAnalytics") @Nullable CBAnalytics cBAnalytics, @JsonProperty("screenTitle") @Nullable CBText cBText2, @JsonProperty("sponsoredCard") @Nullable CBPaymentError cBPaymentError, @JsonProperty("subTotalLabel") @Nullable CBTitleMessage cBTitleMessage4, @JsonProperty("supportedPaymentMethods") @Nullable CBSupportedPaymentsMethods cBSupportedPaymentsMethods, @JsonProperty("termsAndConditionsLinkRange") @Nullable String str2, @JsonProperty("totalLabel") @Nullable CBTitleMessage cBTitleMessage5, @JsonProperty("usTermsCheckCTA") @Nullable CBEnableCTA cBEnableCTA4) {
        this.additionalTermsAndConditions = str;
        this.cardOnFileLabel = cBTitleMessage;
        this.contactInfoLabel = cBTitleMessage2;
        this.importantDetailsScreenTitle = cBText;
        this.importantNoticeMoMLinkRange = cBEnableCTA;
        this.otherPaymentMethodCTA = cBEnableCTA2;
        this.productTermsCTA = cBEnableCTA3;
        this.salesTaxLabel = cBTitleMessage3;
        this.screenAnalytics = cBAnalytics;
        this.screenTitle = cBText2;
        this.sponsoredCard = cBPaymentError;
        this.subTotalLabel = cBTitleMessage4;
        this.supportedPaymentMethods = cBSupportedPaymentsMethods;
        this.termsAndConditionsLinkRange = str2;
        this.totalLabel = cBTitleMessage5;
        this.usTermsCheckCTA = cBEnableCTA4;
    }

    public /* synthetic */ CBReviewAndPurchaseScreen(String str, CBTitleMessage cBTitleMessage, CBTitleMessage cBTitleMessage2, CBText cBText, CBEnableCTA cBEnableCTA, CBEnableCTA cBEnableCTA2, CBEnableCTA cBEnableCTA3, CBTitleMessage cBTitleMessage3, CBAnalytics cBAnalytics, CBText cBText2, CBPaymentError cBPaymentError, CBTitleMessage cBTitleMessage4, CBSupportedPaymentsMethods cBSupportedPaymentsMethods, String str2, CBTitleMessage cBTitleMessage5, CBEnableCTA cBEnableCTA4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : cBTitleMessage, (i & 4) != 0 ? null : cBTitleMessage2, (i & 8) != 0 ? null : cBText, (i & 16) != 0 ? null : cBEnableCTA, (i & 32) != 0 ? null : cBEnableCTA2, (i & 64) != 0 ? null : cBEnableCTA3, (i & 128) != 0 ? null : cBTitleMessage3, (i & 256) != 0 ? null : cBAnalytics, (i & 512) != 0 ? null : cBText2, (i & 1024) != 0 ? null : cBPaymentError, (i & 2048) != 0 ? null : cBTitleMessage4, (i & 4096) != 0 ? null : cBSupportedPaymentsMethods, (i & 8192) != 0 ? null : str2, (i & 16384) != 0 ? null : cBTitleMessage5, (i & 32768) != 0 ? null : cBEnableCTA4);
    }
}
