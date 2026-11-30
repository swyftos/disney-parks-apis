package com.disney.wdpro.ma.orion.ui.pam.confirmation.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderProductDomainModel;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b7\b\u0087\b\u0018\u00002\u00020\u0001:\u0007OPQRSTUB\u007f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0013\u0012\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0019¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b0\u00101J\u001e\u00102\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b2\u00103J\u001e\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b4\u00103J\u0098\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00132\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0013HÆ\u0001¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b7\u0010/J\u0010\u00108\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b8\u0010\u001bJ\u001a\u0010:\u001a\u00020\u00112\b\u00109\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b:\u0010;R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010<\u001a\u0004\b=\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010>\u001a\u0004\b?\u0010%R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010@\u001a\u0004\bA\u0010'R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010B\u001a\u0004\bC\u0010)R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010D\u001a\u0004\bE\u0010+R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010F\u001a\u0004\bG\u0010-R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010H\u001a\u0004\bI\u0010/R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010J\u001a\u0004\bK\u00101R%\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010L\u001a\u0004\bM\u00103R%\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0016\u0010L\u001a\u0004\bN\u00103¨\u0006V"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData;", "Landroid/os/Parcelable;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$OrderDetails;", "orderDetails", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "purchasedProductDetails", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$ContactDetails;", "contactDetails", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PriceDetails;", "priceDetails", "", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PaymentDetails;", "paymentDetails", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PurchaseType;", "purchaseType", "", "completionDeeplink", "", "hasPaymentsUsed", "", "flutterAnalyticsData", "", "flutterAnalyticsValues", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$OrderDetails;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$ContactDetails;Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PriceDetails;Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PurchaseType;Ljava/lang/String;ZLjava/util/Map;Ljava/util/Map;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$OrderDetails;", "component2", "()Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "component3", "()Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$ContactDetails;", "component4", "()Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PriceDetails;", "component5", "()Ljava/util/List;", "component6", "()Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PurchaseType;", "component7", "()Ljava/lang/String;", "component8", "()Z", "component9", "()Ljava/util/Map;", "component10", "copy", "(Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$OrderDetails;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$ContactDetails;Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PriceDetails;Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PurchaseType;Ljava/lang/String;ZLjava/util/Map;Ljava/util/Map;)Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$OrderDetails;", "getOrderDetails", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "getPurchasedProductDetails", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$ContactDetails;", "getContactDetails", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PriceDetails;", "getPriceDetails", "Ljava/util/List;", "getPaymentDetails", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PurchaseType;", "getPurchaseType", "Ljava/lang/String;", "getCompletionDeeplink", "Z", "getHasPaymentsUsed", "Ljava/util/Map;", "getFlutterAnalyticsData", "getFlutterAnalyticsValues", "PurchaseType", "OrderDetails", "ContactDetails", "PriceDetails", "CardDetails", "PaymentDetails", "OrderItemDetails", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPamPaymentConfirmedNavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionPamPaymentConfirmedNavData> CREATOR = new Creator();

    @Nullable
    private final String completionDeeplink;

    @NotNull
    private final ContactDetails contactDetails;

    @Nullable
    private final Map<String, String> flutterAnalyticsData;

    @Nullable
    private final Map<String, Object> flutterAnalyticsValues;
    private final boolean hasPaymentsUsed;

    @NotNull
    private final OrderDetails orderDetails;

    @NotNull
    private final List<PaymentDetails> paymentDetails;

    @NotNull
    private final PriceDetails priceDetails;

    @NotNull
    private final PurchaseType purchaseType;

    @NotNull
    private final PlanningOrderDomainModel purchasedProductDetails;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$CardDetails;", "Landroid/os/Parcelable;", "icon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "text", "", "cardIssuer", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getText", "()Ljava/lang/String;", "getCardIssuer", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CardDetails implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<CardDetails> CREATOR = new Creator();

        @Nullable
        private final String cardIssuer;

        @NotNull
        private final MAAssetType icon;

        @NotNull
        private final String text;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<CardDetails> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CardDetails createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new CardDetails(parcel.readParcelable(CardDetails.class.getClassLoader()), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CardDetails[] newArray(int i) {
                return new CardDetails[i];
            }
        }

        public CardDetails(@NotNull MAAssetType mAAssetType, @NotNull String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(mAAssetType, "icon");
            Intrinsics.checkNotNullParameter(str, "text");
            this.icon = mAAssetType;
            this.text = str;
            this.cardIssuer = str2;
        }

        public static /* synthetic */ CardDetails copy$default(CardDetails cardDetails, MAAssetType mAAssetType, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = cardDetails.icon;
            }
            if ((i & 2) != 0) {
                str = cardDetails.text;
            }
            if ((i & 4) != 0) {
                str2 = cardDetails.cardIssuer;
            }
            return cardDetails.copy(mAAssetType, str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getIcon() {
            return this.icon;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCardIssuer() {
            return this.cardIssuer;
        }

        @NotNull
        public final CardDetails copy(@NotNull MAAssetType icon, @NotNull String text, @Nullable String cardIssuer) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(text, "text");
            return new CardDetails(icon, text, cardIssuer);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CardDetails)) {
                return false;
            }
            CardDetails cardDetails = (CardDetails) other;
            return Intrinsics.areEqual(this.icon, cardDetails.icon) && Intrinsics.areEqual(this.text, cardDetails.text) && Intrinsics.areEqual(this.cardIssuer, cardDetails.cardIssuer);
        }

        @Nullable
        public final String getCardIssuer() {
            return this.cardIssuer;
        }

        @NotNull
        public final MAAssetType getIcon() {
            return this.icon;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            int iHashCode = ((this.icon.hashCode() * 31) + this.text.hashCode()) * 31;
            String str = this.cardIssuer;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "CardDetails(icon=" + this.icon + ", text=" + this.text + ", cardIssuer=" + this.cardIssuer + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.icon, flags);
            dest.writeString(this.text);
            dest.writeString(this.cardIssuer);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$ContactDetails;", "Landroid/os/Parcelable;", "contactEmail", "", "contactPhone", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getContactEmail", "()Ljava/lang/String;", "getContactPhone", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ContactDetails implements Parcelable {
        public static final int $stable = 0;

        @NotNull
        public static final Parcelable.Creator<ContactDetails> CREATOR = new Creator();

        @NotNull
        private final String contactEmail;

        @NotNull
        private final String contactPhone;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ContactDetails> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ContactDetails createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ContactDetails(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ContactDetails[] newArray(int i) {
                return new ContactDetails[i];
            }
        }

        public ContactDetails(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "contactEmail");
            Intrinsics.checkNotNullParameter(str2, "contactPhone");
            this.contactEmail = str;
            this.contactPhone = str2;
        }

        public static /* synthetic */ ContactDetails copy$default(ContactDetails contactDetails, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = contactDetails.contactEmail;
            }
            if ((i & 2) != 0) {
                str2 = contactDetails.contactPhone;
            }
            return contactDetails.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getContactEmail() {
            return this.contactEmail;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getContactPhone() {
            return this.contactPhone;
        }

        @NotNull
        public final ContactDetails copy(@NotNull String contactEmail, @NotNull String contactPhone) {
            Intrinsics.checkNotNullParameter(contactEmail, "contactEmail");
            Intrinsics.checkNotNullParameter(contactPhone, "contactPhone");
            return new ContactDetails(contactEmail, contactPhone);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContactDetails)) {
                return false;
            }
            ContactDetails contactDetails = (ContactDetails) other;
            return Intrinsics.areEqual(this.contactEmail, contactDetails.contactEmail) && Intrinsics.areEqual(this.contactPhone, contactDetails.contactPhone);
        }

        @NotNull
        public final String getContactEmail() {
            return this.contactEmail;
        }

        @NotNull
        public final String getContactPhone() {
            return this.contactPhone;
        }

        public int hashCode() {
            return (this.contactEmail.hashCode() * 31) + this.contactPhone.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContactDetails(contactEmail=" + this.contactEmail + ", contactPhone=" + this.contactPhone + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.contactEmail);
            dest.writeString(this.contactPhone);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionPamPaymentConfirmedNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionPamPaymentConfirmedNavData createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            OrderDetails orderDetailsCreateFromParcel = OrderDetails.CREATOR.createFromParcel(parcel);
            PlanningOrderDomainModel parcelable = parcel.readParcelable(OrionPamPaymentConfirmedNavData.class.getClassLoader());
            ContactDetails contactDetailsCreateFromParcel = ContactDetails.CREATOR.createFromParcel(parcel);
            PriceDetails priceDetails = (PriceDetails) parcel.readParcelable(OrionPamPaymentConfirmedNavData.class.getClassLoader());
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(PaymentDetails.CREATOR.createFromParcel(parcel));
            }
            PurchaseType purchaseTypeValueOf = PurchaseType.valueOf(parcel.readString());
            String string = parcel.readString();
            boolean z = parcel.readInt() != 0;
            LinkedHashMap linkedHashMap2 = null;
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i3 = parcel.readInt();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    linkedHashMap3.put(parcel.readString(), parcel.readString());
                }
                linkedHashMap = linkedHashMap3;
            }
            if (parcel.readInt() != 0) {
                int i5 = parcel.readInt();
                linkedHashMap2 = new LinkedHashMap(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    linkedHashMap2.put(parcel.readString(), parcel.readValue(OrionPamPaymentConfirmedNavData.class.getClassLoader()));
                }
            }
            return new OrionPamPaymentConfirmedNavData(orderDetailsCreateFromParcel, parcelable, contactDetailsCreateFromParcel, priceDetails, arrayList, purchaseTypeValueOf, string, z, linkedHashMap, linkedHashMap2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionPamPaymentConfirmedNavData[] newArray(int i) {
            return new OrionPamPaymentConfirmedNavData[i];
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$OrderDetails;", "Landroid/os/Parcelable;", "email", "", "confirmationNumber", "orderDate", "Ljava/time/LocalDateTime;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;)V", "getEmail", "()Ljava/lang/String;", "getConfirmationNumber", "getOrderDate", "()Ljava/time/LocalDateTime;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrderDetails implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<OrderDetails> CREATOR = new Creator();

        @NotNull
        private final String confirmationNumber;

        @NotNull
        private final String email;

        @NotNull
        private final LocalDateTime orderDate;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OrderDetails> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrderDetails createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new OrderDetails(parcel.readString(), parcel.readString(), (LocalDateTime) parcel.readSerializable());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrderDetails[] newArray(int i) {
                return new OrderDetails[i];
            }
        }

        public OrderDetails(@NotNull String str, @NotNull String str2, @NotNull LocalDateTime localDateTime) {
            Intrinsics.checkNotNullParameter(str, "email");
            Intrinsics.checkNotNullParameter(str2, "confirmationNumber");
            Intrinsics.checkNotNullParameter(localDateTime, "orderDate");
            this.email = str;
            this.confirmationNumber = str2;
            this.orderDate = localDateTime;
        }

        public static /* synthetic */ OrderDetails copy$default(OrderDetails orderDetails, String str, String str2, LocalDateTime localDateTime, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orderDetails.email;
            }
            if ((i & 2) != 0) {
                str2 = orderDetails.confirmationNumber;
            }
            if ((i & 4) != 0) {
                localDateTime = orderDetails.orderDate;
            }
            return orderDetails.copy(str, str2, localDateTime);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getConfirmationNumber() {
            return this.confirmationNumber;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalDateTime getOrderDate() {
            return this.orderDate;
        }

        @NotNull
        public final OrderDetails copy(@NotNull String email, @NotNull String confirmationNumber, @NotNull LocalDateTime orderDate) {
            Intrinsics.checkNotNullParameter(email, "email");
            Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
            Intrinsics.checkNotNullParameter(orderDate, "orderDate");
            return new OrderDetails(email, confirmationNumber, orderDate);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderDetails)) {
                return false;
            }
            OrderDetails orderDetails = (OrderDetails) other;
            return Intrinsics.areEqual(this.email, orderDetails.email) && Intrinsics.areEqual(this.confirmationNumber, orderDetails.confirmationNumber) && Intrinsics.areEqual(this.orderDate, orderDetails.orderDate);
        }

        @NotNull
        public final String getConfirmationNumber() {
            return this.confirmationNumber;
        }

        @NotNull
        public final String getEmail() {
            return this.email;
        }

        @NotNull
        public final LocalDateTime getOrderDate() {
            return this.orderDate;
        }

        public int hashCode() {
            return (((this.email.hashCode() * 31) + this.confirmationNumber.hashCode()) * 31) + this.orderDate.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrderDetails(email=" + this.email + ", confirmationNumber=" + this.confirmationNumber + ", orderDate=" + this.orderDate + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.email);
            dest.writeString(this.confirmationNumber);
            dest.writeSerializable(this.orderDate);
        }
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u001f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J}\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001J\u0006\u0010.\u001a\u00020/J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u00020/HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001J\u0016\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020/R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u0006;"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$OrderItemDetails;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.ID_KEY, "", "productContentId", "productId", OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME, ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel$ProductType;", "facilityId", "date", "Ljava/time/LocalDate;", "totalPrice", "subTotalPrice", MooPath.PATH_GUESTS, "", "productPricePer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel$ProductType;Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getProductContentId", "getProductId", "getProductName", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel$ProductType;", "getFacilityId", "getDate", "()Ljava/time/LocalDate;", "getTotalPrice", "getSubTotalPrice", "getGuests", "()Ljava/util/List;", "getProductPricePer", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrderItemDetails implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<OrderItemDetails> CREATOR = new Creator();

        @NotNull
        private final LocalDate date;

        @NotNull
        private final String facilityId;

        @NotNull
        private final List<String> guests;

        @NotNull
        private final String id;

        @NotNull
        private final String productContentId;

        @NotNull
        private final String productId;

        @NotNull
        private final String productName;

        @NotNull
        private final String productPricePer;

        @NotNull
        private final PlanningOrderProductDomainModel.ProductType productType;

        @NotNull
        private final String subTotalPrice;

        @NotNull
        private final String totalPrice;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OrderItemDetails> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrderItemDetails createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new OrderItemDetails(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), PlanningOrderProductDomainModel.ProductType.valueOf(parcel.readString()), parcel.readString(), (LocalDate) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrderItemDetails[] newArray(int i) {
                return new OrderItemDetails[i];
            }
        }

        public OrderItemDetails(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull PlanningOrderProductDomainModel.ProductType productType, @NotNull String str5, @NotNull LocalDate localDate, @NotNull String str6, @NotNull String str7, @NotNull List<String> list, @NotNull String str8) {
            Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.ID_KEY);
            Intrinsics.checkNotNullParameter(str2, "productContentId");
            Intrinsics.checkNotNullParameter(str3, "productId");
            Intrinsics.checkNotNullParameter(str4, OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME);
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(str5, "facilityId");
            Intrinsics.checkNotNullParameter(localDate, "date");
            Intrinsics.checkNotNullParameter(str6, "totalPrice");
            Intrinsics.checkNotNullParameter(str7, "subTotalPrice");
            Intrinsics.checkNotNullParameter(list, MooPath.PATH_GUESTS);
            Intrinsics.checkNotNullParameter(str8, "productPricePer");
            this.id = str;
            this.productContentId = str2;
            this.productId = str3;
            this.productName = str4;
            this.productType = productType;
            this.facilityId = str5;
            this.date = localDate;
            this.totalPrice = str6;
            this.subTotalPrice = str7;
            this.guests = list;
            this.productPricePer = str8;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrderItemDetails copy$default(OrderItemDetails orderItemDetails, String str, String str2, String str3, String str4, PlanningOrderProductDomainModel.ProductType productType, String str5, LocalDate localDate, String str6, String str7, List list, String str8, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orderItemDetails.id;
            }
            if ((i & 2) != 0) {
                str2 = orderItemDetails.productContentId;
            }
            if ((i & 4) != 0) {
                str3 = orderItemDetails.productId;
            }
            if ((i & 8) != 0) {
                str4 = orderItemDetails.productName;
            }
            if ((i & 16) != 0) {
                productType = orderItemDetails.productType;
            }
            if ((i & 32) != 0) {
                str5 = orderItemDetails.facilityId;
            }
            if ((i & 64) != 0) {
                localDate = orderItemDetails.date;
            }
            if ((i & 128) != 0) {
                str6 = orderItemDetails.totalPrice;
            }
            if ((i & 256) != 0) {
                str7 = orderItemDetails.subTotalPrice;
            }
            if ((i & 512) != 0) {
                list = orderItemDetails.guests;
            }
            if ((i & 1024) != 0) {
                str8 = orderItemDetails.productPricePer;
            }
            List list2 = list;
            String str9 = str8;
            String str10 = str6;
            String str11 = str7;
            String str12 = str5;
            LocalDate localDate2 = localDate;
            PlanningOrderProductDomainModel.ProductType productType2 = productType;
            String str13 = str3;
            return orderItemDetails.copy(str, str2, str13, str4, productType2, str12, localDate2, str10, str11, list2, str9);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final List<String> component10() {
            return this.guests;
        }

        @NotNull
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getProductPricePer() {
            return this.productPricePer;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProductContentId() {
            return this.productContentId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getProductName() {
            return this.productName;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final PlanningOrderProductDomainModel.ProductType getProductType() {
            return this.productType;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getTotalPrice() {
            return this.totalPrice;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getSubTotalPrice() {
            return this.subTotalPrice;
        }

        @NotNull
        public final OrderItemDetails copy(@NotNull String id, @NotNull String productContentId, @NotNull String productId, @NotNull String productName, @NotNull PlanningOrderProductDomainModel.ProductType productType, @NotNull String facilityId, @NotNull LocalDate date, @NotNull String totalPrice, @NotNull String subTotalPrice, @NotNull List<String> guests, @NotNull String productPricePer) {
            Intrinsics.checkNotNullParameter(id, OrionDeepLinkConstants.ID_KEY);
            Intrinsics.checkNotNullParameter(productContentId, "productContentId");
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(productName, OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME);
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
            Intrinsics.checkNotNullParameter(subTotalPrice, "subTotalPrice");
            Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
            Intrinsics.checkNotNullParameter(productPricePer, "productPricePer");
            return new OrderItemDetails(id, productContentId, productId, productName, productType, facilityId, date, totalPrice, subTotalPrice, guests, productPricePer);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderItemDetails)) {
                return false;
            }
            OrderItemDetails orderItemDetails = (OrderItemDetails) other;
            return Intrinsics.areEqual(this.id, orderItemDetails.id) && Intrinsics.areEqual(this.productContentId, orderItemDetails.productContentId) && Intrinsics.areEqual(this.productId, orderItemDetails.productId) && Intrinsics.areEqual(this.productName, orderItemDetails.productName) && this.productType == orderItemDetails.productType && Intrinsics.areEqual(this.facilityId, orderItemDetails.facilityId) && Intrinsics.areEqual(this.date, orderItemDetails.date) && Intrinsics.areEqual(this.totalPrice, orderItemDetails.totalPrice) && Intrinsics.areEqual(this.subTotalPrice, orderItemDetails.subTotalPrice) && Intrinsics.areEqual(this.guests, orderItemDetails.guests) && Intrinsics.areEqual(this.productPricePer, orderItemDetails.productPricePer);
        }

        @NotNull
        public final LocalDate getDate() {
            return this.date;
        }

        @NotNull
        public final String getFacilityId() {
            return this.facilityId;
        }

        @NotNull
        public final List<String> getGuests() {
            return this.guests;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getProductContentId() {
            return this.productContentId;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        public final String getProductName() {
            return this.productName;
        }

        @NotNull
        public final String getProductPricePer() {
            return this.productPricePer;
        }

        @NotNull
        public final PlanningOrderProductDomainModel.ProductType getProductType() {
            return this.productType;
        }

        @NotNull
        public final String getSubTotalPrice() {
            return this.subTotalPrice;
        }

        @NotNull
        public final String getTotalPrice() {
            return this.totalPrice;
        }

        public int hashCode() {
            return (((((((((((((((((((this.id.hashCode() * 31) + this.productContentId.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.productName.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.facilityId.hashCode()) * 31) + this.date.hashCode()) * 31) + this.totalPrice.hashCode()) * 31) + this.subTotalPrice.hashCode()) * 31) + this.guests.hashCode()) * 31) + this.productPricePer.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrderItemDetails(id=" + this.id + ", productContentId=" + this.productContentId + ", productId=" + this.productId + ", productName=" + this.productName + ", productType=" + this.productType + ", facilityId=" + this.facilityId + ", date=" + this.date + ", totalPrice=" + this.totalPrice + ", subTotalPrice=" + this.subTotalPrice + ", guests=" + this.guests + ", productPricePer=" + this.productPricePer + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.id);
            dest.writeString(this.productContentId);
            dest.writeString(this.productId);
            dest.writeString(this.productName);
            dest.writeString(this.productType.name());
            dest.writeString(this.facilityId);
            dest.writeSerializable(this.date);
            dest.writeString(this.totalPrice);
            dest.writeString(this.subTotalPrice);
            dest.writeStringList(this.guests);
            dest.writeString(this.productPricePer);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PaymentDetails;", "Landroid/os/Parcelable;", "totalAmountPaid", "", "cardType", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$CardDetails;", "authNumber", "rrnNumber", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$CardDetails;Ljava/lang/String;Ljava/lang/String;)V", "getTotalAmountPaid", "()Ljava/lang/String;", "getCardType", "()Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$CardDetails;", "getAuthNumber", "getRrnNumber", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PaymentDetails implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<PaymentDetails> CREATOR = new Creator();

        @NotNull
        private final String authNumber;

        @NotNull
        private final CardDetails cardType;

        @NotNull
        private final String rrnNumber;

        @NotNull
        private final String totalAmountPaid;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PaymentDetails> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PaymentDetails createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new PaymentDetails(parcel.readString(), CardDetails.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PaymentDetails[] newArray(int i) {
                return new PaymentDetails[i];
            }
        }

        public PaymentDetails(@NotNull String str, @NotNull CardDetails cardDetails, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "totalAmountPaid");
            Intrinsics.checkNotNullParameter(cardDetails, "cardType");
            Intrinsics.checkNotNullParameter(str2, "authNumber");
            Intrinsics.checkNotNullParameter(str3, "rrnNumber");
            this.totalAmountPaid = str;
            this.cardType = cardDetails;
            this.authNumber = str2;
            this.rrnNumber = str3;
        }

        public static /* synthetic */ PaymentDetails copy$default(PaymentDetails paymentDetails, String str, CardDetails cardDetails, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = paymentDetails.totalAmountPaid;
            }
            if ((i & 2) != 0) {
                cardDetails = paymentDetails.cardType;
            }
            if ((i & 4) != 0) {
                str2 = paymentDetails.authNumber;
            }
            if ((i & 8) != 0) {
                str3 = paymentDetails.rrnNumber;
            }
            return paymentDetails.copy(str, cardDetails, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTotalAmountPaid() {
            return this.totalAmountPaid;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CardDetails getCardType() {
            return this.cardType;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAuthNumber() {
            return this.authNumber;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getRrnNumber() {
            return this.rrnNumber;
        }

        @NotNull
        public final PaymentDetails copy(@NotNull String totalAmountPaid, @NotNull CardDetails cardType, @NotNull String authNumber, @NotNull String rrnNumber) {
            Intrinsics.checkNotNullParameter(totalAmountPaid, "totalAmountPaid");
            Intrinsics.checkNotNullParameter(cardType, "cardType");
            Intrinsics.checkNotNullParameter(authNumber, "authNumber");
            Intrinsics.checkNotNullParameter(rrnNumber, "rrnNumber");
            return new PaymentDetails(totalAmountPaid, cardType, authNumber, rrnNumber);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentDetails)) {
                return false;
            }
            PaymentDetails paymentDetails = (PaymentDetails) other;
            return Intrinsics.areEqual(this.totalAmountPaid, paymentDetails.totalAmountPaid) && Intrinsics.areEqual(this.cardType, paymentDetails.cardType) && Intrinsics.areEqual(this.authNumber, paymentDetails.authNumber) && Intrinsics.areEqual(this.rrnNumber, paymentDetails.rrnNumber);
        }

        @NotNull
        public final String getAuthNumber() {
            return this.authNumber;
        }

        @NotNull
        public final CardDetails getCardType() {
            return this.cardType;
        }

        @NotNull
        public final String getRrnNumber() {
            return this.rrnNumber;
        }

        @NotNull
        public final String getTotalAmountPaid() {
            return this.totalAmountPaid;
        }

        public int hashCode() {
            return (((((this.totalAmountPaid.hashCode() * 31) + this.cardType.hashCode()) * 31) + this.authNumber.hashCode()) * 31) + this.rrnNumber.hashCode();
        }

        @NotNull
        public String toString() {
            return "PaymentDetails(totalAmountPaid=" + this.totalAmountPaid + ", cardType=" + this.cardType + ", authNumber=" + this.authNumber + ", rrnNumber=" + this.rrnNumber + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.totalAmountPaid);
            this.cardType.writeToParcel(dest, flags);
            dest.writeString(this.authNumber);
            dest.writeString(this.rrnNumber);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\n\u000bB\u0019\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u0082\u0001\u0002\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PriceDetails;", "Landroid/os/Parcelable;", "displayTotalOrder", "", "displaySubTotal", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDisplayTotalOrder", "()Ljava/lang/String;", "getDisplaySubTotal", "WDWPriceDetails", "DLRPriceDetails", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PriceDetails$DLRPriceDetails;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PriceDetails$WDWPriceDetails;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PriceDetails implements Parcelable {
        public static final int $stable = 0;

        @NotNull
        private final String displaySubTotal;

        @NotNull
        private final String displayTotalOrder;

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PriceDetails$DLRPriceDetails;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PriceDetails;", "displayTotalOrder", "", "displaySubTotal", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDisplayTotalOrder", "()Ljava/lang/String;", "getDisplaySubTotal", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DLRPriceDetails extends PriceDetails {
            public static final int $stable = 0;

            @NotNull
            public static final Parcelable.Creator<DLRPriceDetails> CREATOR = new Creator();

            @NotNull
            private final String displaySubTotal;

            @NotNull
            private final String displayTotalOrder;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<DLRPriceDetails> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final DLRPriceDetails createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new DLRPriceDetails(parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final DLRPriceDetails[] newArray(int i) {
                    return new DLRPriceDetails[i];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DLRPriceDetails(@NotNull String str, @NotNull String str2) {
                super(str, str2, null);
                Intrinsics.checkNotNullParameter(str, "displayTotalOrder");
                Intrinsics.checkNotNullParameter(str2, "displaySubTotal");
                this.displayTotalOrder = str;
                this.displaySubTotal = str2;
            }

            public static /* synthetic */ DLRPriceDetails copy$default(DLRPriceDetails dLRPriceDetails, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = dLRPriceDetails.displayTotalOrder;
                }
                if ((i & 2) != 0) {
                    str2 = dLRPriceDetails.displaySubTotal;
                }
                return dLRPriceDetails.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getDisplayTotalOrder() {
                return this.displayTotalOrder;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getDisplaySubTotal() {
                return this.displaySubTotal;
            }

            @NotNull
            public final DLRPriceDetails copy(@NotNull String displayTotalOrder, @NotNull String displaySubTotal) {
                Intrinsics.checkNotNullParameter(displayTotalOrder, "displayTotalOrder");
                Intrinsics.checkNotNullParameter(displaySubTotal, "displaySubTotal");
                return new DLRPriceDetails(displayTotalOrder, displaySubTotal);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DLRPriceDetails)) {
                    return false;
                }
                DLRPriceDetails dLRPriceDetails = (DLRPriceDetails) other;
                return Intrinsics.areEqual(this.displayTotalOrder, dLRPriceDetails.displayTotalOrder) && Intrinsics.areEqual(this.displaySubTotal, dLRPriceDetails.displaySubTotal);
            }

            @Override // com.disney.wdpro.ma.orion.ui.pam.confirmation.config.OrionPamPaymentConfirmedNavData.PriceDetails
            @NotNull
            public String getDisplaySubTotal() {
                return this.displaySubTotal;
            }

            @Override // com.disney.wdpro.ma.orion.ui.pam.confirmation.config.OrionPamPaymentConfirmedNavData.PriceDetails
            @NotNull
            public String getDisplayTotalOrder() {
                return this.displayTotalOrder;
            }

            public int hashCode() {
                return (this.displayTotalOrder.hashCode() * 31) + this.displaySubTotal.hashCode();
            }

            @NotNull
            public String toString() {
                return "DLRPriceDetails(displayTotalOrder=" + this.displayTotalOrder + ", displaySubTotal=" + this.displaySubTotal + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.displayTotalOrder);
                dest.writeString(this.displaySubTotal);
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PriceDetails$WDWPriceDetails;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PriceDetails;", "displayTotalOrder", "", "displaySubTotal", "displayTax", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDisplayTotalOrder", "()Ljava/lang/String;", "getDisplaySubTotal", "getDisplayTax", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class WDWPriceDetails extends PriceDetails {
            public static final int $stable = 0;

            @NotNull
            public static final Parcelable.Creator<WDWPriceDetails> CREATOR = new Creator();

            @NotNull
            private final String displaySubTotal;

            @NotNull
            private final String displayTax;

            @NotNull
            private final String displayTotalOrder;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<WDWPriceDetails> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final WDWPriceDetails createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new WDWPriceDetails(parcel.readString(), parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final WDWPriceDetails[] newArray(int i) {
                    return new WDWPriceDetails[i];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WDWPriceDetails(@NotNull String str, @NotNull String str2, @NotNull String str3) {
                super(str, str2, null);
                Intrinsics.checkNotNullParameter(str, "displayTotalOrder");
                Intrinsics.checkNotNullParameter(str2, "displaySubTotal");
                Intrinsics.checkNotNullParameter(str3, "displayTax");
                this.displayTotalOrder = str;
                this.displaySubTotal = str2;
                this.displayTax = str3;
            }

            public static /* synthetic */ WDWPriceDetails copy$default(WDWPriceDetails wDWPriceDetails, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = wDWPriceDetails.displayTotalOrder;
                }
                if ((i & 2) != 0) {
                    str2 = wDWPriceDetails.displaySubTotal;
                }
                if ((i & 4) != 0) {
                    str3 = wDWPriceDetails.displayTax;
                }
                return wDWPriceDetails.copy(str, str2, str3);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getDisplayTotalOrder() {
                return this.displayTotalOrder;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getDisplaySubTotal() {
                return this.displaySubTotal;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getDisplayTax() {
                return this.displayTax;
            }

            @NotNull
            public final WDWPriceDetails copy(@NotNull String displayTotalOrder, @NotNull String displaySubTotal, @NotNull String displayTax) {
                Intrinsics.checkNotNullParameter(displayTotalOrder, "displayTotalOrder");
                Intrinsics.checkNotNullParameter(displaySubTotal, "displaySubTotal");
                Intrinsics.checkNotNullParameter(displayTax, "displayTax");
                return new WDWPriceDetails(displayTotalOrder, displaySubTotal, displayTax);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof WDWPriceDetails)) {
                    return false;
                }
                WDWPriceDetails wDWPriceDetails = (WDWPriceDetails) other;
                return Intrinsics.areEqual(this.displayTotalOrder, wDWPriceDetails.displayTotalOrder) && Intrinsics.areEqual(this.displaySubTotal, wDWPriceDetails.displaySubTotal) && Intrinsics.areEqual(this.displayTax, wDWPriceDetails.displayTax);
            }

            @Override // com.disney.wdpro.ma.orion.ui.pam.confirmation.config.OrionPamPaymentConfirmedNavData.PriceDetails
            @NotNull
            public String getDisplaySubTotal() {
                return this.displaySubTotal;
            }

            @NotNull
            public final String getDisplayTax() {
                return this.displayTax;
            }

            @Override // com.disney.wdpro.ma.orion.ui.pam.confirmation.config.OrionPamPaymentConfirmedNavData.PriceDetails
            @NotNull
            public String getDisplayTotalOrder() {
                return this.displayTotalOrder;
            }

            public int hashCode() {
                return (((this.displayTotalOrder.hashCode() * 31) + this.displaySubTotal.hashCode()) * 31) + this.displayTax.hashCode();
            }

            @NotNull
            public String toString() {
                return "WDWPriceDetails(displayTotalOrder=" + this.displayTotalOrder + ", displaySubTotal=" + this.displaySubTotal + ", displayTax=" + this.displayTax + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.displayTotalOrder);
                dest.writeString(this.displaySubTotal);
                dest.writeString(this.displayTax);
            }
        }

        public /* synthetic */ PriceDetails(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2);
        }

        @NotNull
        public String getDisplaySubTotal() {
            return this.displaySubTotal;
        }

        @NotNull
        public String getDisplayTotalOrder() {
            return this.displayTotalOrder;
        }

        private PriceDetails(String str, String str2) {
            this.displayTotalOrder = str;
            this.displaySubTotal = str2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/OrionPamPaymentConfirmedNavData$PurchaseType;", "", "<init>", "(Ljava/lang/String;I)V", "PAM", "PAM_PREMIER_PASS", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum PurchaseType {
        PAM,
        PAM_PREMIER_PASS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<PurchaseType> getEntries() {
            return $ENTRIES;
        }
    }

    public OrionPamPaymentConfirmedNavData(@NotNull OrderDetails orderDetails, @NotNull PlanningOrderDomainModel planningOrderDomainModel, @NotNull ContactDetails contactDetails, @NotNull PriceDetails priceDetails, @NotNull List<PaymentDetails> list, @NotNull PurchaseType purchaseType, @Nullable String str, boolean z, @Nullable Map<String, String> map, @Nullable Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(orderDetails, "orderDetails");
        Intrinsics.checkNotNullParameter(planningOrderDomainModel, "purchasedProductDetails");
        Intrinsics.checkNotNullParameter(contactDetails, "contactDetails");
        Intrinsics.checkNotNullParameter(priceDetails, "priceDetails");
        Intrinsics.checkNotNullParameter(list, "paymentDetails");
        Intrinsics.checkNotNullParameter(purchaseType, "purchaseType");
        this.orderDetails = orderDetails;
        this.purchasedProductDetails = planningOrderDomainModel;
        this.contactDetails = contactDetails;
        this.priceDetails = priceDetails;
        this.paymentDetails = list;
        this.purchaseType = purchaseType;
        this.completionDeeplink = str;
        this.hasPaymentsUsed = z;
        this.flutterAnalyticsData = map;
        this.flutterAnalyticsValues = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionPamPaymentConfirmedNavData copy$default(OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData, OrderDetails orderDetails, PlanningOrderDomainModel planningOrderDomainModel, ContactDetails contactDetails, PriceDetails priceDetails, List list, PurchaseType purchaseType, String str, boolean z, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            orderDetails = orionPamPaymentConfirmedNavData.orderDetails;
        }
        if ((i & 2) != 0) {
            planningOrderDomainModel = orionPamPaymentConfirmedNavData.purchasedProductDetails;
        }
        if ((i & 4) != 0) {
            contactDetails = orionPamPaymentConfirmedNavData.contactDetails;
        }
        if ((i & 8) != 0) {
            priceDetails = orionPamPaymentConfirmedNavData.priceDetails;
        }
        if ((i & 16) != 0) {
            list = orionPamPaymentConfirmedNavData.paymentDetails;
        }
        if ((i & 32) != 0) {
            purchaseType = orionPamPaymentConfirmedNavData.purchaseType;
        }
        if ((i & 64) != 0) {
            str = orionPamPaymentConfirmedNavData.completionDeeplink;
        }
        if ((i & 128) != 0) {
            z = orionPamPaymentConfirmedNavData.hasPaymentsUsed;
        }
        if ((i & 256) != 0) {
            map = orionPamPaymentConfirmedNavData.flutterAnalyticsData;
        }
        if ((i & 512) != 0) {
            map2 = orionPamPaymentConfirmedNavData.flutterAnalyticsValues;
        }
        Map map3 = map;
        Map map4 = map2;
        String str2 = str;
        boolean z2 = z;
        List list2 = list;
        PurchaseType purchaseType2 = purchaseType;
        return orionPamPaymentConfirmedNavData.copy(orderDetails, planningOrderDomainModel, contactDetails, priceDetails, list2, purchaseType2, str2, z2, map3, map4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrderDetails getOrderDetails() {
        return this.orderDetails;
    }

    @Nullable
    public final Map<String, Object> component10() {
        return this.flutterAnalyticsValues;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlanningOrderDomainModel getPurchasedProductDetails() {
        return this.purchasedProductDetails;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ContactDetails getContactDetails() {
        return this.contactDetails;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PriceDetails getPriceDetails() {
        return this.priceDetails;
    }

    @NotNull
    public final List<PaymentDetails> component5() {
        return this.paymentDetails;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PurchaseType getPurchaseType() {
        return this.purchaseType;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCompletionDeeplink() {
        return this.completionDeeplink;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getHasPaymentsUsed() {
        return this.hasPaymentsUsed;
    }

    @Nullable
    public final Map<String, String> component9() {
        return this.flutterAnalyticsData;
    }

    @NotNull
    public final OrionPamPaymentConfirmedNavData copy(@NotNull OrderDetails orderDetails, @NotNull PlanningOrderDomainModel purchasedProductDetails, @NotNull ContactDetails contactDetails, @NotNull PriceDetails priceDetails, @NotNull List<PaymentDetails> paymentDetails, @NotNull PurchaseType purchaseType, @Nullable String completionDeeplink, boolean hasPaymentsUsed, @Nullable Map<String, String> flutterAnalyticsData, @Nullable Map<String, ? extends Object> flutterAnalyticsValues) {
        Intrinsics.checkNotNullParameter(orderDetails, "orderDetails");
        Intrinsics.checkNotNullParameter(purchasedProductDetails, "purchasedProductDetails");
        Intrinsics.checkNotNullParameter(contactDetails, "contactDetails");
        Intrinsics.checkNotNullParameter(priceDetails, "priceDetails");
        Intrinsics.checkNotNullParameter(paymentDetails, "paymentDetails");
        Intrinsics.checkNotNullParameter(purchaseType, "purchaseType");
        return new OrionPamPaymentConfirmedNavData(orderDetails, purchasedProductDetails, contactDetails, priceDetails, paymentDetails, purchaseType, completionDeeplink, hasPaymentsUsed, flutterAnalyticsData, flutterAnalyticsValues);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPamPaymentConfirmedNavData)) {
            return false;
        }
        OrionPamPaymentConfirmedNavData orionPamPaymentConfirmedNavData = (OrionPamPaymentConfirmedNavData) other;
        return Intrinsics.areEqual(this.orderDetails, orionPamPaymentConfirmedNavData.orderDetails) && Intrinsics.areEqual(this.purchasedProductDetails, orionPamPaymentConfirmedNavData.purchasedProductDetails) && Intrinsics.areEqual(this.contactDetails, orionPamPaymentConfirmedNavData.contactDetails) && Intrinsics.areEqual(this.priceDetails, orionPamPaymentConfirmedNavData.priceDetails) && Intrinsics.areEqual(this.paymentDetails, orionPamPaymentConfirmedNavData.paymentDetails) && this.purchaseType == orionPamPaymentConfirmedNavData.purchaseType && Intrinsics.areEqual(this.completionDeeplink, orionPamPaymentConfirmedNavData.completionDeeplink) && this.hasPaymentsUsed == orionPamPaymentConfirmedNavData.hasPaymentsUsed && Intrinsics.areEqual(this.flutterAnalyticsData, orionPamPaymentConfirmedNavData.flutterAnalyticsData) && Intrinsics.areEqual(this.flutterAnalyticsValues, orionPamPaymentConfirmedNavData.flutterAnalyticsValues);
    }

    @Nullable
    public final String getCompletionDeeplink() {
        return this.completionDeeplink;
    }

    @NotNull
    public final ContactDetails getContactDetails() {
        return this.contactDetails;
    }

    @Nullable
    public final Map<String, String> getFlutterAnalyticsData() {
        return this.flutterAnalyticsData;
    }

    @Nullable
    public final Map<String, Object> getFlutterAnalyticsValues() {
        return this.flutterAnalyticsValues;
    }

    public final boolean getHasPaymentsUsed() {
        return this.hasPaymentsUsed;
    }

    @NotNull
    public final OrderDetails getOrderDetails() {
        return this.orderDetails;
    }

    @NotNull
    public final List<PaymentDetails> getPaymentDetails() {
        return this.paymentDetails;
    }

    @NotNull
    public final PriceDetails getPriceDetails() {
        return this.priceDetails;
    }

    @NotNull
    public final PurchaseType getPurchaseType() {
        return this.purchaseType;
    }

    @NotNull
    public final PlanningOrderDomainModel getPurchasedProductDetails() {
        return this.purchasedProductDetails;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.orderDetails.hashCode() * 31) + this.purchasedProductDetails.hashCode()) * 31) + this.contactDetails.hashCode()) * 31) + this.priceDetails.hashCode()) * 31) + this.paymentDetails.hashCode()) * 31) + this.purchaseType.hashCode()) * 31;
        String str = this.completionDeeplink;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.hasPaymentsUsed)) * 31;
        Map<String, String> map = this.flutterAnalyticsData;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.flutterAnalyticsValues;
        return iHashCode3 + (map2 != null ? map2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionPamPaymentConfirmedNavData(orderDetails=" + this.orderDetails + ", purchasedProductDetails=" + this.purchasedProductDetails + ", contactDetails=" + this.contactDetails + ", priceDetails=" + this.priceDetails + ", paymentDetails=" + this.paymentDetails + ", purchaseType=" + this.purchaseType + ", completionDeeplink=" + this.completionDeeplink + ", hasPaymentsUsed=" + this.hasPaymentsUsed + ", flutterAnalyticsData=" + this.flutterAnalyticsData + ", flutterAnalyticsValues=" + this.flutterAnalyticsValues + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.orderDetails.writeToParcel(dest, flags);
        dest.writeParcelable(this.purchasedProductDetails, flags);
        this.contactDetails.writeToParcel(dest, flags);
        dest.writeParcelable(this.priceDetails, flags);
        List<PaymentDetails> list = this.paymentDetails;
        dest.writeInt(list.size());
        Iterator<PaymentDetails> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeString(this.purchaseType.name());
        dest.writeString(this.completionDeeplink);
        dest.writeInt(this.hasPaymentsUsed ? 1 : 0);
        Map<String, String> map = this.flutterAnalyticsData;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                dest.writeString(entry.getValue());
            }
        }
        Map<String, Object> map2 = this.flutterAnalyticsValues;
        if (map2 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(map2.size());
        for (Map.Entry<String, Object> entry2 : map2.entrySet()) {
            dest.writeString(entry2.getKey());
            dest.writeValue(entry2.getValue());
        }
    }

    public /* synthetic */ OrionPamPaymentConfirmedNavData(OrderDetails orderDetails, PlanningOrderDomainModel planningOrderDomainModel, ContactDetails contactDetails, PriceDetails priceDetails, List list, PurchaseType purchaseType, String str, boolean z, Map map, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(orderDetails, planningOrderDomainModel, contactDetails, priceDetails, list, purchaseType, str, z, (i & 256) != 0 ? null : map, (i & 512) != 0 ? null : map2);
    }
}
