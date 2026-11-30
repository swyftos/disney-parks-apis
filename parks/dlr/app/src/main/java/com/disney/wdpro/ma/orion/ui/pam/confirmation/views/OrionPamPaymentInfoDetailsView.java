package com.disney.wdpro.ma.orion.ui.pam.confirmation.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.orion.ui.common.models.OrionLabelWithValue;
import com.disney.wdpro.ma.orion.ui.databinding.OrionPaymentInfoSectionDetailsBinding;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamPaymentInfoDetailsView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionPaymentInfoSectionDetailsBinding;", "setUpView", "", "priceDetails", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamPaymentInfoDetailsView$PricePaidDetails;", "transactionDetails", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamPaymentInfoDetailsView$PaymentTransactionDetails;", "PricePaidDetails", "PaymentTransactionDetails", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamPaymentInfoDetailsView extends ConstraintLayout {
    public static final int $stable = 8;

    @NotNull
    private final OrionPaymentInfoSectionDetailsBinding binding;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamPaymentInfoDetailsView$PaymentTransactionDetails;", "", "assetViewConfiguration", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "paidWith", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "cardAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "cardEndDescription", "", "authorizationNumber", "referenceRetrievalNumber", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getAssetViewConfiguration", "()Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "getPaidWith", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCardAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getCardEndDescription", "()Ljava/lang/String;", "getAuthorizationNumber", "getReferenceRetrievalNumber", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PaymentTransactionDetails {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetView.MAAssetViewConfig assetViewConfiguration;

        @NotNull
        private final TextWithAccessibility authorizationNumber;

        @NotNull
        private final MAAssetType cardAsset;

        @NotNull
        private final String cardEndDescription;

        @NotNull
        private final TextWithAccessibility paidWith;

        @NotNull
        private final TextWithAccessibility referenceRetrievalNumber;

        public PaymentTransactionDetails(@NotNull MAAssetView.MAAssetViewConfig mAAssetViewConfig, @NotNull TextWithAccessibility textWithAccessibility, @NotNull MAAssetType mAAssetType, @NotNull String str, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3) {
            Intrinsics.checkNotNullParameter(mAAssetViewConfig, "assetViewConfiguration");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "paidWith");
            Intrinsics.checkNotNullParameter(mAAssetType, "cardAsset");
            Intrinsics.checkNotNullParameter(str, "cardEndDescription");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "authorizationNumber");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "referenceRetrievalNumber");
            this.assetViewConfiguration = mAAssetViewConfig;
            this.paidWith = textWithAccessibility;
            this.cardAsset = mAAssetType;
            this.cardEndDescription = str;
            this.authorizationNumber = textWithAccessibility2;
            this.referenceRetrievalNumber = textWithAccessibility3;
        }

        public static /* synthetic */ PaymentTransactionDetails copy$default(PaymentTransactionDetails paymentTransactionDetails, MAAssetView.MAAssetViewConfig mAAssetViewConfig, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, String str, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetViewConfig = paymentTransactionDetails.assetViewConfiguration;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = paymentTransactionDetails.paidWith;
            }
            if ((i & 4) != 0) {
                mAAssetType = paymentTransactionDetails.cardAsset;
            }
            if ((i & 8) != 0) {
                str = paymentTransactionDetails.cardEndDescription;
            }
            if ((i & 16) != 0) {
                textWithAccessibility2 = paymentTransactionDetails.authorizationNumber;
            }
            if ((i & 32) != 0) {
                textWithAccessibility3 = paymentTransactionDetails.referenceRetrievalNumber;
            }
            TextWithAccessibility textWithAccessibility4 = textWithAccessibility2;
            TextWithAccessibility textWithAccessibility5 = textWithAccessibility3;
            return paymentTransactionDetails.copy(mAAssetViewConfig, textWithAccessibility, mAAssetType, str, textWithAccessibility4, textWithAccessibility5);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetView.MAAssetViewConfig getAssetViewConfiguration() {
            return this.assetViewConfiguration;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getPaidWith() {
            return this.paidWith;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MAAssetType getCardAsset() {
            return this.cardAsset;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCardEndDescription() {
            return this.cardEndDescription;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final TextWithAccessibility getAuthorizationNumber() {
            return this.authorizationNumber;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final TextWithAccessibility getReferenceRetrievalNumber() {
            return this.referenceRetrievalNumber;
        }

        @NotNull
        public final PaymentTransactionDetails copy(@NotNull MAAssetView.MAAssetViewConfig assetViewConfiguration, @NotNull TextWithAccessibility paidWith, @NotNull MAAssetType cardAsset, @NotNull String cardEndDescription, @NotNull TextWithAccessibility authorizationNumber, @NotNull TextWithAccessibility referenceRetrievalNumber) {
            Intrinsics.checkNotNullParameter(assetViewConfiguration, "assetViewConfiguration");
            Intrinsics.checkNotNullParameter(paidWith, "paidWith");
            Intrinsics.checkNotNullParameter(cardAsset, "cardAsset");
            Intrinsics.checkNotNullParameter(cardEndDescription, "cardEndDescription");
            Intrinsics.checkNotNullParameter(authorizationNumber, "authorizationNumber");
            Intrinsics.checkNotNullParameter(referenceRetrievalNumber, "referenceRetrievalNumber");
            return new PaymentTransactionDetails(assetViewConfiguration, paidWith, cardAsset, cardEndDescription, authorizationNumber, referenceRetrievalNumber);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentTransactionDetails)) {
                return false;
            }
            PaymentTransactionDetails paymentTransactionDetails = (PaymentTransactionDetails) other;
            return Intrinsics.areEqual(this.assetViewConfiguration, paymentTransactionDetails.assetViewConfiguration) && Intrinsics.areEqual(this.paidWith, paymentTransactionDetails.paidWith) && Intrinsics.areEqual(this.cardAsset, paymentTransactionDetails.cardAsset) && Intrinsics.areEqual(this.cardEndDescription, paymentTransactionDetails.cardEndDescription) && Intrinsics.areEqual(this.authorizationNumber, paymentTransactionDetails.authorizationNumber) && Intrinsics.areEqual(this.referenceRetrievalNumber, paymentTransactionDetails.referenceRetrievalNumber);
        }

        @NotNull
        public final MAAssetView.MAAssetViewConfig getAssetViewConfiguration() {
            return this.assetViewConfiguration;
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
        public final String getCardEndDescription() {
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
            return (((((((((this.assetViewConfiguration.hashCode() * 31) + this.paidWith.hashCode()) * 31) + this.cardAsset.hashCode()) * 31) + this.cardEndDescription.hashCode()) * 31) + this.authorizationNumber.hashCode()) * 31) + this.referenceRetrievalNumber.hashCode();
        }

        @NotNull
        public String toString() {
            return "PaymentTransactionDetails(assetViewConfiguration=" + this.assetViewConfiguration + ", paidWith=" + this.paidWith + ", cardAsset=" + this.cardAsset + ", cardEndDescription=" + this.cardEndDescription + ", authorizationNumber=" + this.authorizationNumber + ", referenceRetrievalNumber=" + this.referenceRetrievalNumber + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamPaymentInfoDetailsView$PricePaidDetails;", "", "totalOrder", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionLabelWithValue;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionLabelWithValue;)V", "getTotalOrder", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionLabelWithValue;", "PricePaidDetailsTotalOrderOnly", "PricePaidDetailsWithAdditionalPricing", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamPaymentInfoDetailsView$PricePaidDetails$PricePaidDetailsTotalOrderOnly;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamPaymentInfoDetailsView$PricePaidDetails$PricePaidDetailsWithAdditionalPricing;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PricePaidDetails {
        public static final int $stable = 8;

        @NotNull
        private final OrionLabelWithValue totalOrder;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamPaymentInfoDetailsView$PricePaidDetails$PricePaidDetailsTotalOrderOnly;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamPaymentInfoDetailsView$PricePaidDetails;", "totalOrder", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionLabelWithValue;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionLabelWithValue;)V", "getTotalOrder", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionLabelWithValue;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PricePaidDetailsTotalOrderOnly extends PricePaidDetails {
            public static final int $stable = 8;

            @NotNull
            private final OrionLabelWithValue totalOrder;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PricePaidDetailsTotalOrderOnly(@NotNull OrionLabelWithValue orionLabelWithValue) {
                super(orionLabelWithValue, null);
                Intrinsics.checkNotNullParameter(orionLabelWithValue, "totalOrder");
                this.totalOrder = orionLabelWithValue;
            }

            public static /* synthetic */ PricePaidDetailsTotalOrderOnly copy$default(PricePaidDetailsTotalOrderOnly pricePaidDetailsTotalOrderOnly, OrionLabelWithValue orionLabelWithValue, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionLabelWithValue = pricePaidDetailsTotalOrderOnly.totalOrder;
                }
                return pricePaidDetailsTotalOrderOnly.copy(orionLabelWithValue);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionLabelWithValue getTotalOrder() {
                return this.totalOrder;
            }

            @NotNull
            public final PricePaidDetailsTotalOrderOnly copy(@NotNull OrionLabelWithValue totalOrder) {
                Intrinsics.checkNotNullParameter(totalOrder, "totalOrder");
                return new PricePaidDetailsTotalOrderOnly(totalOrder);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PricePaidDetailsTotalOrderOnly) && Intrinsics.areEqual(this.totalOrder, ((PricePaidDetailsTotalOrderOnly) other).totalOrder);
            }

            @Override // com.disney.wdpro.ma.orion.ui.pam.confirmation.views.OrionPamPaymentInfoDetailsView.PricePaidDetails
            @NotNull
            public OrionLabelWithValue getTotalOrder() {
                return this.totalOrder;
            }

            public int hashCode() {
                return this.totalOrder.hashCode();
            }

            @NotNull
            public String toString() {
                return "PricePaidDetailsTotalOrderOnly(totalOrder=" + this.totalOrder + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamPaymentInfoDetailsView$PricePaidDetails$PricePaidDetailsWithAdditionalPricing;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamPaymentInfoDetailsView$PricePaidDetails;", "totalOrder", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionLabelWithValue;", "subTotal", "tax", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionLabelWithValue;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionLabelWithValue;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionLabelWithValue;)V", "getTotalOrder", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionLabelWithValue;", "getSubTotal", "getTax", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PricePaidDetailsWithAdditionalPricing extends PricePaidDetails {
            public static final int $stable = 8;

            @NotNull
            private final OrionLabelWithValue subTotal;

            @NotNull
            private final OrionLabelWithValue tax;

            @NotNull
            private final OrionLabelWithValue totalOrder;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PricePaidDetailsWithAdditionalPricing(@NotNull OrionLabelWithValue orionLabelWithValue, @NotNull OrionLabelWithValue orionLabelWithValue2, @NotNull OrionLabelWithValue orionLabelWithValue3) {
                super(orionLabelWithValue, null);
                Intrinsics.checkNotNullParameter(orionLabelWithValue, "totalOrder");
                Intrinsics.checkNotNullParameter(orionLabelWithValue2, "subTotal");
                Intrinsics.checkNotNullParameter(orionLabelWithValue3, "tax");
                this.totalOrder = orionLabelWithValue;
                this.subTotal = orionLabelWithValue2;
                this.tax = orionLabelWithValue3;
            }

            public static /* synthetic */ PricePaidDetailsWithAdditionalPricing copy$default(PricePaidDetailsWithAdditionalPricing pricePaidDetailsWithAdditionalPricing, OrionLabelWithValue orionLabelWithValue, OrionLabelWithValue orionLabelWithValue2, OrionLabelWithValue orionLabelWithValue3, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionLabelWithValue = pricePaidDetailsWithAdditionalPricing.totalOrder;
                }
                if ((i & 2) != 0) {
                    orionLabelWithValue2 = pricePaidDetailsWithAdditionalPricing.subTotal;
                }
                if ((i & 4) != 0) {
                    orionLabelWithValue3 = pricePaidDetailsWithAdditionalPricing.tax;
                }
                return pricePaidDetailsWithAdditionalPricing.copy(orionLabelWithValue, orionLabelWithValue2, orionLabelWithValue3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionLabelWithValue getTotalOrder() {
                return this.totalOrder;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionLabelWithValue getSubTotal() {
                return this.subTotal;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final OrionLabelWithValue getTax() {
                return this.tax;
            }

            @NotNull
            public final PricePaidDetailsWithAdditionalPricing copy(@NotNull OrionLabelWithValue totalOrder, @NotNull OrionLabelWithValue subTotal, @NotNull OrionLabelWithValue tax) {
                Intrinsics.checkNotNullParameter(totalOrder, "totalOrder");
                Intrinsics.checkNotNullParameter(subTotal, "subTotal");
                Intrinsics.checkNotNullParameter(tax, "tax");
                return new PricePaidDetailsWithAdditionalPricing(totalOrder, subTotal, tax);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PricePaidDetailsWithAdditionalPricing)) {
                    return false;
                }
                PricePaidDetailsWithAdditionalPricing pricePaidDetailsWithAdditionalPricing = (PricePaidDetailsWithAdditionalPricing) other;
                return Intrinsics.areEqual(this.totalOrder, pricePaidDetailsWithAdditionalPricing.totalOrder) && Intrinsics.areEqual(this.subTotal, pricePaidDetailsWithAdditionalPricing.subTotal) && Intrinsics.areEqual(this.tax, pricePaidDetailsWithAdditionalPricing.tax);
            }

            @NotNull
            public final OrionLabelWithValue getSubTotal() {
                return this.subTotal;
            }

            @NotNull
            public final OrionLabelWithValue getTax() {
                return this.tax;
            }

            @Override // com.disney.wdpro.ma.orion.ui.pam.confirmation.views.OrionPamPaymentInfoDetailsView.PricePaidDetails
            @NotNull
            public OrionLabelWithValue getTotalOrder() {
                return this.totalOrder;
            }

            public int hashCode() {
                return (((this.totalOrder.hashCode() * 31) + this.subTotal.hashCode()) * 31) + this.tax.hashCode();
            }

            @NotNull
            public String toString() {
                return "PricePaidDetailsWithAdditionalPricing(totalOrder=" + this.totalOrder + ", subTotal=" + this.subTotal + ", tax=" + this.tax + ")";
            }
        }

        public /* synthetic */ PricePaidDetails(OrionLabelWithValue orionLabelWithValue, DefaultConstructorMarker defaultConstructorMarker) {
            this(orionLabelWithValue);
        }

        @NotNull
        public OrionLabelWithValue getTotalOrder() {
            return this.totalOrder;
        }

        private PricePaidDetails(OrionLabelWithValue orionLabelWithValue) {
            this.totalOrder = orionLabelWithValue;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionPamPaymentInfoDetailsView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setUpView(@NotNull PricePaidDetails priceDetails, @NotNull PaymentTransactionDetails transactionDetails) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(priceDetails, "priceDetails");
        Intrinsics.checkNotNullParameter(transactionDetails, "transactionDetails");
        if (priceDetails instanceof PricePaidDetails.PricePaidDetailsTotalOrderOnly) {
            this.binding.subTotalTitleTextView.setVisibility(8);
            this.binding.subTotalTextView.setVisibility(8);
            this.binding.taxTitleTextView.setVisibility(8);
            this.binding.taxTextView.setVisibility(8);
        } else {
            if (!(priceDetails instanceof PricePaidDetails.PricePaidDetailsWithAdditionalPricing)) {
                throw new NoWhenBranchMatchedException();
            }
            this.binding.subTotalTitleTextView.setVisibility(0);
            this.binding.subTotalTextView.setVisibility(0);
            PricePaidDetails.PricePaidDetailsWithAdditionalPricing pricePaidDetailsWithAdditionalPricing = (PricePaidDetails.PricePaidDetailsWithAdditionalPricing) priceDetails;
            OrionLabelWithValue subTotal = pricePaidDetailsWithAdditionalPricing.getSubTotal();
            this.binding.subTotalTitleTextView.setText(subTotal.getLabel().getText());
            this.binding.subTotalTextView.setText(subTotal.getValue());
            this.binding.subTotalGroupAccessibilityView.setContentDescription(subTotal.getLabel().getAccessibilityText());
            this.binding.taxTitleTextView.setVisibility(0);
            this.binding.taxTextView.setVisibility(0);
            OrionLabelWithValue tax = pricePaidDetailsWithAdditionalPricing.getTax();
            this.binding.taxTitleTextView.setText(tax.getLabel().getText());
            this.binding.taxTextView.setText(tax.getValue());
            this.binding.taxGroupAccessibilityView.setContentDescription(tax.getLabel().getAccessibilityText());
        }
        OrionLabelWithValue totalOrder = priceDetails.getTotalOrder();
        this.binding.totalOrderTitleTextView.setText(totalOrder.getLabel().getText());
        this.binding.totalOrderTextView.setText(totalOrder.getValue());
        this.binding.totalOrderGroupAccessibilityView.setContentDescription(totalOrder.getLabel().getAccessibilityText());
        this.binding.paidWithTextView.setText(transactionDetails.getPaidWith().getText());
        this.binding.paidWithGroupAccessibilityView.setContentDescription(transactionDetails.getPaidWith().getAccessibilityText());
        this.binding.paymentCardImage.configure(transactionDetails.getAssetViewConfiguration());
        this.binding.paymentCardImage.drawAsset(transactionDetails.getCardAsset());
        this.binding.paymentCardNumberEndTextView.setText(transactionDetails.getCardEndDescription());
        this.binding.authNumberTextView.setText(transactionDetails.getAuthorizationNumber().getText());
        this.binding.authNumberTextView.setContentDescription(transactionDetails.getAuthorizationNumber().getAccessibilityText());
        this.binding.rrnTextView.setText(transactionDetails.getReferenceRetrievalNumber().getText());
        this.binding.rrnTextView.setContentDescription(transactionDetails.getReferenceRetrievalNumber().getAccessibilityText());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionPamPaymentInfoDetailsView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public OrionPamPaymentInfoDetailsView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        OrionPaymentInfoSectionDetailsBinding orionPaymentInfoSectionDetailsBindingInflate = OrionPaymentInfoSectionDetailsBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(orionPaymentInfoSectionDetailsBindingInflate, "inflate(...)");
        this.binding = orionPaymentInfoSectionDetailsBindingInflate;
    }

    public /* synthetic */ OrionPamPaymentInfoDetailsView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
