package com.disney.wdpro.ma.orion.compose.models.confirm;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAPaymentTransactionDetailModel;", "", "paidWith", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "cardAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "cardEndDescription", "authorizationNumber", "referenceRetrievalNumber", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getPaidWith", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCardAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getCardEndDescription", "getAuthorizationNumber", "getReferenceRetrievalNumber", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAPaymentTransactionDetailModel {
    public static final int $stable = 8;

    @NotNull
    private final TextWithAccessibility authorizationNumber;

    @NotNull
    private final MAAssetType cardAsset;

    @NotNull
    private final TextWithAccessibility cardEndDescription;

    @NotNull
    private final TextWithAccessibility paidWith;

    @NotNull
    private final TextWithAccessibility referenceRetrievalNumber;

    public MAPaymentTransactionDetailModel(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "paidWith");
        Intrinsics.checkNotNullParameter(mAAssetType, "cardAsset");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "cardEndDescription");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "authorizationNumber");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "referenceRetrievalNumber");
        this.paidWith = textWithAccessibility;
        this.cardAsset = mAAssetType;
        this.cardEndDescription = textWithAccessibility2;
        this.authorizationNumber = textWithAccessibility3;
        this.referenceRetrievalNumber = textWithAccessibility4;
    }

    public static /* synthetic */ MAPaymentTransactionDetailModel copy$default(MAPaymentTransactionDetailModel mAPaymentTransactionDetailModel, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = mAPaymentTransactionDetailModel.paidWith;
        }
        if ((i & 2) != 0) {
            mAAssetType = mAPaymentTransactionDetailModel.cardAsset;
        }
        if ((i & 4) != 0) {
            textWithAccessibility2 = mAPaymentTransactionDetailModel.cardEndDescription;
        }
        if ((i & 8) != 0) {
            textWithAccessibility3 = mAPaymentTransactionDetailModel.authorizationNumber;
        }
        if ((i & 16) != 0) {
            textWithAccessibility4 = mAPaymentTransactionDetailModel.referenceRetrievalNumber;
        }
        TextWithAccessibility textWithAccessibility5 = textWithAccessibility4;
        TextWithAccessibility textWithAccessibility6 = textWithAccessibility2;
        return mAPaymentTransactionDetailModel.copy(textWithAccessibility, mAAssetType, textWithAccessibility6, textWithAccessibility3, textWithAccessibility5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getPaidWith() {
        return this.paidWith;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAAssetType getCardAsset() {
        return this.cardAsset;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getCardEndDescription() {
        return this.cardEndDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getAuthorizationNumber() {
        return this.authorizationNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getReferenceRetrievalNumber() {
        return this.referenceRetrievalNumber;
    }

    @NotNull
    public final MAPaymentTransactionDetailModel copy(@NotNull TextWithAccessibility paidWith, @NotNull MAAssetType cardAsset, @NotNull TextWithAccessibility cardEndDescription, @NotNull TextWithAccessibility authorizationNumber, @NotNull TextWithAccessibility referenceRetrievalNumber) {
        Intrinsics.checkNotNullParameter(paidWith, "paidWith");
        Intrinsics.checkNotNullParameter(cardAsset, "cardAsset");
        Intrinsics.checkNotNullParameter(cardEndDescription, "cardEndDescription");
        Intrinsics.checkNotNullParameter(authorizationNumber, "authorizationNumber");
        Intrinsics.checkNotNullParameter(referenceRetrievalNumber, "referenceRetrievalNumber");
        return new MAPaymentTransactionDetailModel(paidWith, cardAsset, cardEndDescription, authorizationNumber, referenceRetrievalNumber);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAPaymentTransactionDetailModel)) {
            return false;
        }
        MAPaymentTransactionDetailModel mAPaymentTransactionDetailModel = (MAPaymentTransactionDetailModel) other;
        return Intrinsics.areEqual(this.paidWith, mAPaymentTransactionDetailModel.paidWith) && Intrinsics.areEqual(this.cardAsset, mAPaymentTransactionDetailModel.cardAsset) && Intrinsics.areEqual(this.cardEndDescription, mAPaymentTransactionDetailModel.cardEndDescription) && Intrinsics.areEqual(this.authorizationNumber, mAPaymentTransactionDetailModel.authorizationNumber) && Intrinsics.areEqual(this.referenceRetrievalNumber, mAPaymentTransactionDetailModel.referenceRetrievalNumber);
    }

    @NotNull
    public final TextWithAccessibility getAuthorizationNumber() {
        return this.authorizationNumber;
    }

    @NotNull
    public final MAAssetType getCardAsset() {
        return this.cardAsset;
    }

    @NotNull
    public final TextWithAccessibility getCardEndDescription() {
        return this.cardEndDescription;
    }

    @NotNull
    public final TextWithAccessibility getPaidWith() {
        return this.paidWith;
    }

    @NotNull
    public final TextWithAccessibility getReferenceRetrievalNumber() {
        return this.referenceRetrievalNumber;
    }

    public int hashCode() {
        return (((((((this.paidWith.hashCode() * 31) + this.cardAsset.hashCode()) * 31) + this.cardEndDescription.hashCode()) * 31) + this.authorizationNumber.hashCode()) * 31) + this.referenceRetrievalNumber.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAPaymentTransactionDetailModel(paidWith=" + this.paidWith + ", cardAsset=" + this.cardAsset + ", cardEndDescription=" + this.cardEndDescription + ", authorizationNumber=" + this.authorizationNumber + ", referenceRetrievalNumber=" + this.referenceRetrievalNumber + ")";
    }
}
