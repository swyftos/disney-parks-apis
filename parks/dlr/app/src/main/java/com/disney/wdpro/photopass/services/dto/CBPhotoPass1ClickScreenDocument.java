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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B]\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000fHÆ\u0003J]\u0010'\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\tHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBPhotoPass1ClickScreenDocument;", "Ljava/io/Serializable;", "assets", "Lcom/disney/wdpro/photopass/services/dto/CBAssets;", "errors", "Lcom/disney/wdpro/photopass/services/dto/CBErrors;", "orderConfirmationScreen", "Lcom/disney/wdpro/photopass/services/dto/CBOrderConfirmationScreen;", "photopassAPP", "", "processPaymentScreen", "Lcom/disney/wdpro/photopass/services/dto/CBProcessPayment;", "reviewAndPurchaseScreen", "Lcom/disney/wdpro/photopass/services/dto/CBReviewAndPurchaseScreen;", "termsAndConditionsScreen", "Lcom/disney/wdpro/photopass/services/dto/CBTermsAndConditionsScreen;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBAssets;Lcom/disney/wdpro/photopass/services/dto/CBErrors;Lcom/disney/wdpro/photopass/services/dto/CBOrderConfirmationScreen;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBProcessPayment;Lcom/disney/wdpro/photopass/services/dto/CBReviewAndPurchaseScreen;Lcom/disney/wdpro/photopass/services/dto/CBTermsAndConditionsScreen;)V", "getAssets", "()Lcom/disney/wdpro/photopass/services/dto/CBAssets;", "getErrors", "()Lcom/disney/wdpro/photopass/services/dto/CBErrors;", "getOrderConfirmationScreen", "()Lcom/disney/wdpro/photopass/services/dto/CBOrderConfirmationScreen;", "getPhotopassAPP", "()Ljava/lang/String;", "getProcessPaymentScreen", "()Lcom/disney/wdpro/photopass/services/dto/CBProcessPayment;", "getReviewAndPurchaseScreen", "()Lcom/disney/wdpro/photopass/services/dto/CBReviewAndPurchaseScreen;", "getTermsAndConditionsScreen", "()Lcom/disney/wdpro/photopass/services/dto/CBTermsAndConditionsScreen;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBPhotoPass1ClickScreenDocument implements Serializable {

    @Nullable
    private final CBAssets assets;

    @Nullable
    private final CBErrors errors;

    @Nullable
    private final CBOrderConfirmationScreen orderConfirmationScreen;

    @Nullable
    private final String photopassAPP;

    @Nullable
    private final CBProcessPayment processPaymentScreen;

    @Nullable
    private final CBReviewAndPurchaseScreen reviewAndPurchaseScreen;

    @Nullable
    private final CBTermsAndConditionsScreen termsAndConditionsScreen;

    @JsonCreator
    public CBPhotoPass1ClickScreenDocument() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ CBPhotoPass1ClickScreenDocument copy$default(CBPhotoPass1ClickScreenDocument cBPhotoPass1ClickScreenDocument, CBAssets cBAssets, CBErrors cBErrors, CBOrderConfirmationScreen cBOrderConfirmationScreen, String str, CBProcessPayment cBProcessPayment, CBReviewAndPurchaseScreen cBReviewAndPurchaseScreen, CBTermsAndConditionsScreen cBTermsAndConditionsScreen, int i, Object obj) {
        if ((i & 1) != 0) {
            cBAssets = cBPhotoPass1ClickScreenDocument.assets;
        }
        if ((i & 2) != 0) {
            cBErrors = cBPhotoPass1ClickScreenDocument.errors;
        }
        if ((i & 4) != 0) {
            cBOrderConfirmationScreen = cBPhotoPass1ClickScreenDocument.orderConfirmationScreen;
        }
        if ((i & 8) != 0) {
            str = cBPhotoPass1ClickScreenDocument.photopassAPP;
        }
        if ((i & 16) != 0) {
            cBProcessPayment = cBPhotoPass1ClickScreenDocument.processPaymentScreen;
        }
        if ((i & 32) != 0) {
            cBReviewAndPurchaseScreen = cBPhotoPass1ClickScreenDocument.reviewAndPurchaseScreen;
        }
        if ((i & 64) != 0) {
            cBTermsAndConditionsScreen = cBPhotoPass1ClickScreenDocument.termsAndConditionsScreen;
        }
        CBReviewAndPurchaseScreen cBReviewAndPurchaseScreen2 = cBReviewAndPurchaseScreen;
        CBTermsAndConditionsScreen cBTermsAndConditionsScreen2 = cBTermsAndConditionsScreen;
        CBProcessPayment cBProcessPayment2 = cBProcessPayment;
        CBOrderConfirmationScreen cBOrderConfirmationScreen2 = cBOrderConfirmationScreen;
        return cBPhotoPass1ClickScreenDocument.copy(cBAssets, cBErrors, cBOrderConfirmationScreen2, str, cBProcessPayment2, cBReviewAndPurchaseScreen2, cBTermsAndConditionsScreen2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBAssets getAssets() {
        return this.assets;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBErrors getErrors() {
        return this.errors;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBOrderConfirmationScreen getOrderConfirmationScreen() {
        return this.orderConfirmationScreen;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPhotopassAPP() {
        return this.photopassAPP;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBProcessPayment getProcessPaymentScreen() {
        return this.processPaymentScreen;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CBReviewAndPurchaseScreen getReviewAndPurchaseScreen() {
        return this.reviewAndPurchaseScreen;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CBTermsAndConditionsScreen getTermsAndConditionsScreen() {
        return this.termsAndConditionsScreen;
    }

    @NotNull
    public final CBPhotoPass1ClickScreenDocument copy(@JsonProperty("assets") @Nullable CBAssets assets, @JsonProperty("errors") @Nullable CBErrors errors, @JsonProperty("orderConfirmationScreen") @Nullable CBOrderConfirmationScreen orderConfirmationScreen, @JsonProperty("photopassAPP") @Nullable String photopassAPP, @JsonProperty("processPaymentScreen") @Nullable CBProcessPayment processPaymentScreen, @JsonProperty("reviewAndPurchaseScreen") @Nullable CBReviewAndPurchaseScreen reviewAndPurchaseScreen, @JsonProperty("termsAndConditionsScreen") @Nullable CBTermsAndConditionsScreen termsAndConditionsScreen) {
        return new CBPhotoPass1ClickScreenDocument(assets, errors, orderConfirmationScreen, photopassAPP, processPaymentScreen, reviewAndPurchaseScreen, termsAndConditionsScreen);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBPhotoPass1ClickScreenDocument)) {
            return false;
        }
        CBPhotoPass1ClickScreenDocument cBPhotoPass1ClickScreenDocument = (CBPhotoPass1ClickScreenDocument) other;
        return Intrinsics.areEqual(this.assets, cBPhotoPass1ClickScreenDocument.assets) && Intrinsics.areEqual(this.errors, cBPhotoPass1ClickScreenDocument.errors) && Intrinsics.areEqual(this.orderConfirmationScreen, cBPhotoPass1ClickScreenDocument.orderConfirmationScreen) && Intrinsics.areEqual(this.photopassAPP, cBPhotoPass1ClickScreenDocument.photopassAPP) && Intrinsics.areEqual(this.processPaymentScreen, cBPhotoPass1ClickScreenDocument.processPaymentScreen) && Intrinsics.areEqual(this.reviewAndPurchaseScreen, cBPhotoPass1ClickScreenDocument.reviewAndPurchaseScreen) && Intrinsics.areEqual(this.termsAndConditionsScreen, cBPhotoPass1ClickScreenDocument.termsAndConditionsScreen);
    }

    @Nullable
    public final CBAssets getAssets() {
        return this.assets;
    }

    @Nullable
    public final CBErrors getErrors() {
        return this.errors;
    }

    @Nullable
    public final CBOrderConfirmationScreen getOrderConfirmationScreen() {
        return this.orderConfirmationScreen;
    }

    @Nullable
    public final String getPhotopassAPP() {
        return this.photopassAPP;
    }

    @Nullable
    public final CBProcessPayment getProcessPaymentScreen() {
        return this.processPaymentScreen;
    }

    @Nullable
    public final CBReviewAndPurchaseScreen getReviewAndPurchaseScreen() {
        return this.reviewAndPurchaseScreen;
    }

    @Nullable
    public final CBTermsAndConditionsScreen getTermsAndConditionsScreen() {
        return this.termsAndConditionsScreen;
    }

    public int hashCode() {
        CBAssets cBAssets = this.assets;
        int iHashCode = (cBAssets == null ? 0 : cBAssets.hashCode()) * 31;
        CBErrors cBErrors = this.errors;
        int iHashCode2 = (iHashCode + (cBErrors == null ? 0 : cBErrors.hashCode())) * 31;
        CBOrderConfirmationScreen cBOrderConfirmationScreen = this.orderConfirmationScreen;
        int iHashCode3 = (iHashCode2 + (cBOrderConfirmationScreen == null ? 0 : cBOrderConfirmationScreen.hashCode())) * 31;
        String str = this.photopassAPP;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        CBProcessPayment cBProcessPayment = this.processPaymentScreen;
        int iHashCode5 = (iHashCode4 + (cBProcessPayment == null ? 0 : cBProcessPayment.hashCode())) * 31;
        CBReviewAndPurchaseScreen cBReviewAndPurchaseScreen = this.reviewAndPurchaseScreen;
        int iHashCode6 = (iHashCode5 + (cBReviewAndPurchaseScreen == null ? 0 : cBReviewAndPurchaseScreen.hashCode())) * 31;
        CBTermsAndConditionsScreen cBTermsAndConditionsScreen = this.termsAndConditionsScreen;
        return iHashCode6 + (cBTermsAndConditionsScreen != null ? cBTermsAndConditionsScreen.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBPhotoPass1ClickScreenDocument(assets=" + this.assets + ", errors=" + this.errors + ", orderConfirmationScreen=" + this.orderConfirmationScreen + ", photopassAPP=" + this.photopassAPP + ", processPaymentScreen=" + this.processPaymentScreen + ", reviewAndPurchaseScreen=" + this.reviewAndPurchaseScreen + ", termsAndConditionsScreen=" + this.termsAndConditionsScreen + ")";
    }

    @JsonCreator
    public CBPhotoPass1ClickScreenDocument(@JsonProperty("assets") @Nullable CBAssets cBAssets, @JsonProperty("errors") @Nullable CBErrors cBErrors, @JsonProperty("orderConfirmationScreen") @Nullable CBOrderConfirmationScreen cBOrderConfirmationScreen, @JsonProperty("photopassAPP") @Nullable String str, @JsonProperty("processPaymentScreen") @Nullable CBProcessPayment cBProcessPayment, @JsonProperty("reviewAndPurchaseScreen") @Nullable CBReviewAndPurchaseScreen cBReviewAndPurchaseScreen, @JsonProperty("termsAndConditionsScreen") @Nullable CBTermsAndConditionsScreen cBTermsAndConditionsScreen) {
        this.assets = cBAssets;
        this.errors = cBErrors;
        this.orderConfirmationScreen = cBOrderConfirmationScreen;
        this.photopassAPP = str;
        this.processPaymentScreen = cBProcessPayment;
        this.reviewAndPurchaseScreen = cBReviewAndPurchaseScreen;
        this.termsAndConditionsScreen = cBTermsAndConditionsScreen;
    }

    public /* synthetic */ CBPhotoPass1ClickScreenDocument(CBAssets cBAssets, CBErrors cBErrors, CBOrderConfirmationScreen cBOrderConfirmationScreen, String str, CBProcessPayment cBProcessPayment, CBReviewAndPurchaseScreen cBReviewAndPurchaseScreen, CBTermsAndConditionsScreen cBTermsAndConditionsScreen, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBAssets, (i & 2) != 0 ? null : cBErrors, (i & 4) != 0 ? null : cBOrderConfirmationScreen, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : cBProcessPayment, (i & 32) != 0 ? null : cBReviewAndPurchaseScreen, (i & 64) != 0 ? null : cBTermsAndConditionsScreen);
    }
}
