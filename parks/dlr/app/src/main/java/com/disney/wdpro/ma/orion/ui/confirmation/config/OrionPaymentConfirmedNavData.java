package com.disney.wdpro.ma.orion.ui.confirmation.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001:\u0007;<=>?@ABO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\fHÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003J\t\u0010+\u001a\u00020\u0010HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0012HÆ\u0003Ja\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0006\u0010.\u001a\u00020/J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u00020/HÖ\u0001J\t\u00105\u001a\u00020\u0012HÖ\u0001J\u0016\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020/R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006B"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData;", "Landroid/os/Parcelable;", "orderDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$OrderDetails;", "purchasedProductDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchasedProductDetails;", "party", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "contactDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$ContactDetails;", "priceDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PriceDetails;", "paymentDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PaymentDetails;", "purchaseType", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchaseType;", "completionDeeplink", "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$OrderDetails;Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchasedProductDetails;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$ContactDetails;Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PriceDetails;Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PaymentDetails;Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchaseType;Ljava/lang/String;)V", "getOrderDetails", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$OrderDetails;", "getPurchasedProductDetails", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchasedProductDetails;", "getParty", "()Ljava/util/Set;", "getContactDetails", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$ContactDetails;", "getPriceDetails", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PriceDetails;", "getPaymentDetails", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PaymentDetails;", "getPurchaseType", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchaseType;", "getCompletionDeeplink", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "PurchaseType", "PurchasedProductDetails", "OrderDetails", "ContactDetails", "PriceDetails", "CardDetails", "PaymentDetails", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPaymentConfirmedNavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionPaymentConfirmedNavData> CREATOR = new Creator();

    @Nullable
    private final String completionDeeplink;

    @NotNull
    private final ContactDetails contactDetails;

    @NotNull
    private final OrderDetails orderDetails;

    @NotNull
    private final Set<OrionGuestModel> party;

    @NotNull
    private final PaymentDetails paymentDetails;

    @NotNull
    private final PriceDetails priceDetails;

    @NotNull
    private final PurchaseType purchaseType;

    @NotNull
    private final PurchasedProductDetails purchasedProductDetails;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$CardDetails;", "Landroid/os/Parcelable;", "icon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "text", "", "cardIssuer", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getText", "()Ljava/lang/String;", "getCardIssuer", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$ContactDetails;", "Landroid/os/Parcelable;", "contactEmail", "", "contactPhone", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getContactEmail", "()Ljava/lang/String;", "getContactPhone", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
    public static final class Creator implements Parcelable.Creator<OrionPaymentConfirmedNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionPaymentConfirmedNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            OrderDetails orderDetailsCreateFromParcel = OrderDetails.CREATOR.createFromParcel(parcel);
            PurchasedProductDetails purchasedProductDetails = (PurchasedProductDetails) parcel.readParcelable(OrionPaymentConfirmedNavData.class.getClassLoader());
            int i = parcel.readInt();
            LinkedHashSet linkedHashSet = new LinkedHashSet(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashSet.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
            }
            return new OrionPaymentConfirmedNavData(orderDetailsCreateFromParcel, purchasedProductDetails, linkedHashSet, ContactDetails.CREATOR.createFromParcel(parcel), (PriceDetails) parcel.readParcelable(OrionPaymentConfirmedNavData.class.getClassLoader()), PaymentDetails.CREATOR.createFromParcel(parcel), PurchaseType.valueOf(parcel.readString()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionPaymentConfirmedNavData[] newArray(int i) {
            return new OrionPaymentConfirmedNavData[i];
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$OrderDetails;", "Landroid/os/Parcelable;", "email", "", "confirmationNumber", "orderDate", "Ljava/time/LocalDateTime;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;)V", "getEmail", "()Ljava/lang/String;", "getConfirmationNumber", "getOrderDate", "()Ljava/time/LocalDateTime;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PaymentDetails;", "Landroid/os/Parcelable;", "totalAmountPaid", "", "cardType", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$CardDetails;", "authNumber", "rrnNumber", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$CardDetails;Ljava/lang/String;Ljava/lang/String;)V", "getTotalAmountPaid", "()Ljava/lang/String;", "getCardType", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$CardDetails;", "getAuthNumber", "getRrnNumber", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PriceDetails;", "Landroid/os/Parcelable;", "displayTotalOrder", "", "<init>", "(Ljava/lang/String;)V", "getDisplayTotalOrder", "()Ljava/lang/String;", "WDWPriceDetails", "DLRPriceDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PriceDetails$DLRPriceDetails;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PriceDetails$WDWPriceDetails;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PriceDetails implements Parcelable {
        public static final int $stable = 0;

        @NotNull
        private final String displayTotalOrder;

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PriceDetails$DLRPriceDetails;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PriceDetails;", "displayTotalOrder", "", "<init>", "(Ljava/lang/String;)V", "getDisplayTotalOrder", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DLRPriceDetails extends PriceDetails {
            public static final int $stable = 0;

            @NotNull
            public static final Parcelable.Creator<DLRPriceDetails> CREATOR = new Creator();

            @NotNull
            private final String displayTotalOrder;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<DLRPriceDetails> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final DLRPriceDetails createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new DLRPriceDetails(parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final DLRPriceDetails[] newArray(int i) {
                    return new DLRPriceDetails[i];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DLRPriceDetails(@NotNull String str) {
                super(str, null);
                Intrinsics.checkNotNullParameter(str, "displayTotalOrder");
                this.displayTotalOrder = str;
            }

            public static /* synthetic */ DLRPriceDetails copy$default(DLRPriceDetails dLRPriceDetails, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = dLRPriceDetails.displayTotalOrder;
                }
                return dLRPriceDetails.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getDisplayTotalOrder() {
                return this.displayTotalOrder;
            }

            @NotNull
            public final DLRPriceDetails copy(@NotNull String displayTotalOrder) {
                Intrinsics.checkNotNullParameter(displayTotalOrder, "displayTotalOrder");
                return new DLRPriceDetails(displayTotalOrder);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DLRPriceDetails) && Intrinsics.areEqual(this.displayTotalOrder, ((DLRPriceDetails) other).displayTotalOrder);
            }

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.config.OrionPaymentConfirmedNavData.PriceDetails
            @NotNull
            public String getDisplayTotalOrder() {
                return this.displayTotalOrder;
            }

            public int hashCode() {
                return this.displayTotalOrder.hashCode();
            }

            @NotNull
            public String toString() {
                return "DLRPriceDetails(displayTotalOrder=" + this.displayTotalOrder + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.displayTotalOrder);
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PriceDetails$WDWPriceDetails;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PriceDetails;", "displayTotalOrder", "", "displaySubTotal", "displayTax", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDisplayTotalOrder", "()Ljava/lang/String;", "getDisplaySubTotal", "getDisplayTax", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
                super(str, null);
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

            @NotNull
            public final String getDisplaySubTotal() {
                return this.displaySubTotal;
            }

            @NotNull
            public final String getDisplayTax() {
                return this.displayTax;
            }

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.config.OrionPaymentConfirmedNavData.PriceDetails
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

        public /* synthetic */ PriceDetails(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public String getDisplayTotalOrder() {
            return this.displayTotalOrder;
        }

        private PriceDetails(String str) {
            this.displayTotalOrder = str;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchaseType;", "", "<init>", "(Ljava/lang/String;I)V", "GENIE_PLUS", "LIGHTNING_LANE", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum PurchaseType {
        GENIE_PLUS,
        LIGHTNING_LANE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<PurchaseType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB!\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchasedProductDetails;", "Landroid/os/Parcelable;", "validOnDate", "Ljava/time/LocalDate;", "perGuestPrice", "", "productId", "<init>", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;)V", "getValidOnDate", "()Ljava/time/LocalDate;", "getPerGuestPrice", "()Ljava/lang/String;", "getProductId", "GeniePlusProduct", "LightningLaneProduct", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchasedProductDetails$GeniePlusProduct;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchasedProductDetails$LightningLaneProduct;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PurchasedProductDetails implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        private final String perGuestPrice;

        @NotNull
        private final String productId;

        @NotNull
        private final LocalDate validOnDate;

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchasedProductDetails$GeniePlusProduct;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchasedProductDetails;", "validOnDate", "Ljava/time/LocalDate;", "perGuestPrice", "", "productId", "<init>", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;)V", "getValidOnDate", "()Ljava/time/LocalDate;", "getPerGuestPrice", "()Ljava/lang/String;", "getProductId", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GeniePlusProduct extends PurchasedProductDetails {
            public static final int $stable = 8;

            @NotNull
            public static final Parcelable.Creator<GeniePlusProduct> CREATOR = new Creator();

            @NotNull
            private final String perGuestPrice;

            @NotNull
            private final String productId;

            @NotNull
            private final LocalDate validOnDate;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<GeniePlusProduct> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final GeniePlusProduct createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new GeniePlusProduct((LocalDate) parcel.readSerializable(), parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final GeniePlusProduct[] newArray(int i) {
                    return new GeniePlusProduct[i];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GeniePlusProduct(@NotNull LocalDate localDate, @NotNull String str, @NotNull String str2) {
                super(localDate, str, str2, null);
                Intrinsics.checkNotNullParameter(localDate, "validOnDate");
                Intrinsics.checkNotNullParameter(str, "perGuestPrice");
                Intrinsics.checkNotNullParameter(str2, "productId");
                this.validOnDate = localDate;
                this.perGuestPrice = str;
                this.productId = str2;
            }

            public static /* synthetic */ GeniePlusProduct copy$default(GeniePlusProduct geniePlusProduct, LocalDate localDate, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    localDate = geniePlusProduct.validOnDate;
                }
                if ((i & 2) != 0) {
                    str = geniePlusProduct.perGuestPrice;
                }
                if ((i & 4) != 0) {
                    str2 = geniePlusProduct.productId;
                }
                return geniePlusProduct.copy(localDate, str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final LocalDate getValidOnDate() {
                return this.validOnDate;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getPerGuestPrice() {
                return this.perGuestPrice;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getProductId() {
                return this.productId;
            }

            @NotNull
            public final GeniePlusProduct copy(@NotNull LocalDate validOnDate, @NotNull String perGuestPrice, @NotNull String productId) {
                Intrinsics.checkNotNullParameter(validOnDate, "validOnDate");
                Intrinsics.checkNotNullParameter(perGuestPrice, "perGuestPrice");
                Intrinsics.checkNotNullParameter(productId, "productId");
                return new GeniePlusProduct(validOnDate, perGuestPrice, productId);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GeniePlusProduct)) {
                    return false;
                }
                GeniePlusProduct geniePlusProduct = (GeniePlusProduct) other;
                return Intrinsics.areEqual(this.validOnDate, geniePlusProduct.validOnDate) && Intrinsics.areEqual(this.perGuestPrice, geniePlusProduct.perGuestPrice) && Intrinsics.areEqual(this.productId, geniePlusProduct.productId);
            }

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.config.OrionPaymentConfirmedNavData.PurchasedProductDetails
            @NotNull
            public String getPerGuestPrice() {
                return this.perGuestPrice;
            }

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.config.OrionPaymentConfirmedNavData.PurchasedProductDetails
            @NotNull
            public String getProductId() {
                return this.productId;
            }

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.config.OrionPaymentConfirmedNavData.PurchasedProductDetails
            @NotNull
            public LocalDate getValidOnDate() {
                return this.validOnDate;
            }

            public int hashCode() {
                return (((this.validOnDate.hashCode() * 31) + this.perGuestPrice.hashCode()) * 31) + this.productId.hashCode();
            }

            @NotNull
            public String toString() {
                return "GeniePlusProduct(validOnDate=" + this.validOnDate + ", perGuestPrice=" + this.perGuestPrice + ", productId=" + this.productId + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeSerializable(this.validOnDate);
                dest.writeString(this.perGuestPrice);
                dest.writeString(this.productId);
            }
        }

        @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\fHÆ\u0003J]\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0006\u0010%\u001a\u00020&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020&HÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020&R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u00062"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchasedProductDetails$LightningLaneProduct;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData$PurchasedProductDetails;", "validOnDate", "Ljava/time/LocalDate;", "perGuestPrice", "", "productId", "experienceName", "parkName", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "redeemStartTime", "Ljava/time/LocalTime;", "redeemEndTime", "<init>", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/time/LocalTime;Ljava/time/LocalTime;)V", "getValidOnDate", "()Ljava/time/LocalDate;", "getPerGuestPrice", "()Ljava/lang/String;", "getProductId", "getExperienceName", "getParkName", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getRedeemStartTime", "()Ljava/time/LocalTime;", "getRedeemEndTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class LightningLaneProduct extends PurchasedProductDetails {
            public static final int $stable = 8;

            @NotNull
            public static final Parcelable.Creator<LightningLaneProduct> CREATOR = new Creator();

            @NotNull
            private final String experienceName;

            @NotNull
            private final OrionFacilityInfo facilityInfo;

            @NotNull
            private final String parkName;

            @NotNull
            private final String perGuestPrice;

            @NotNull
            private final String productId;

            @Nullable
            private final LocalTime redeemEndTime;

            @Nullable
            private final LocalTime redeemStartTime;

            @NotNull
            private final LocalDate validOnDate;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<LightningLaneProduct> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final LightningLaneProduct createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new LightningLaneProduct((LocalDate) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), OrionFacilityInfo.CREATOR.createFromParcel(parcel), (LocalTime) parcel.readSerializable(), (LocalTime) parcel.readSerializable());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final LightningLaneProduct[] newArray(int i) {
                    return new LightningLaneProduct[i];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LightningLaneProduct(@NotNull LocalDate localDate, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull OrionFacilityInfo orionFacilityInfo, @Nullable LocalTime localTime, @Nullable LocalTime localTime2) {
                super(localDate, str, str2, null);
                Intrinsics.checkNotNullParameter(localDate, "validOnDate");
                Intrinsics.checkNotNullParameter(str, "perGuestPrice");
                Intrinsics.checkNotNullParameter(str2, "productId");
                Intrinsics.checkNotNullParameter(str3, "experienceName");
                Intrinsics.checkNotNullParameter(str4, "parkName");
                Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
                this.validOnDate = localDate;
                this.perGuestPrice = str;
                this.productId = str2;
                this.experienceName = str3;
                this.parkName = str4;
                this.facilityInfo = orionFacilityInfo;
                this.redeemStartTime = localTime;
                this.redeemEndTime = localTime2;
            }

            public static /* synthetic */ LightningLaneProduct copy$default(LightningLaneProduct lightningLaneProduct, LocalDate localDate, String str, String str2, String str3, String str4, OrionFacilityInfo orionFacilityInfo, LocalTime localTime, LocalTime localTime2, int i, Object obj) {
                if ((i & 1) != 0) {
                    localDate = lightningLaneProduct.validOnDate;
                }
                if ((i & 2) != 0) {
                    str = lightningLaneProduct.perGuestPrice;
                }
                if ((i & 4) != 0) {
                    str2 = lightningLaneProduct.productId;
                }
                if ((i & 8) != 0) {
                    str3 = lightningLaneProduct.experienceName;
                }
                if ((i & 16) != 0) {
                    str4 = lightningLaneProduct.parkName;
                }
                if ((i & 32) != 0) {
                    orionFacilityInfo = lightningLaneProduct.facilityInfo;
                }
                if ((i & 64) != 0) {
                    localTime = lightningLaneProduct.redeemStartTime;
                }
                if ((i & 128) != 0) {
                    localTime2 = lightningLaneProduct.redeemEndTime;
                }
                LocalTime localTime3 = localTime;
                LocalTime localTime4 = localTime2;
                String str5 = str4;
                OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
                return lightningLaneProduct.copy(localDate, str, str2, str3, str5, orionFacilityInfo2, localTime3, localTime4);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final LocalDate getValidOnDate() {
                return this.validOnDate;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getPerGuestPrice() {
                return this.perGuestPrice;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getProductId() {
                return this.productId;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getExperienceName() {
                return this.experienceName;
            }

            @NotNull
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getParkName() {
                return this.parkName;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @Nullable
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final LocalTime getRedeemStartTime() {
                return this.redeemStartTime;
            }

            @Nullable
            /* JADX INFO: renamed from: component8, reason: from getter */
            public final LocalTime getRedeemEndTime() {
                return this.redeemEndTime;
            }

            @NotNull
            public final LightningLaneProduct copy(@NotNull LocalDate validOnDate, @NotNull String perGuestPrice, @NotNull String productId, @NotNull String experienceName, @NotNull String parkName, @NotNull OrionFacilityInfo facilityInfo, @Nullable LocalTime redeemStartTime, @Nullable LocalTime redeemEndTime) {
                Intrinsics.checkNotNullParameter(validOnDate, "validOnDate");
                Intrinsics.checkNotNullParameter(perGuestPrice, "perGuestPrice");
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(experienceName, "experienceName");
                Intrinsics.checkNotNullParameter(parkName, "parkName");
                Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
                return new LightningLaneProduct(validOnDate, perGuestPrice, productId, experienceName, parkName, facilityInfo, redeemStartTime, redeemEndTime);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LightningLaneProduct)) {
                    return false;
                }
                LightningLaneProduct lightningLaneProduct = (LightningLaneProduct) other;
                return Intrinsics.areEqual(this.validOnDate, lightningLaneProduct.validOnDate) && Intrinsics.areEqual(this.perGuestPrice, lightningLaneProduct.perGuestPrice) && Intrinsics.areEqual(this.productId, lightningLaneProduct.productId) && Intrinsics.areEqual(this.experienceName, lightningLaneProduct.experienceName) && Intrinsics.areEqual(this.parkName, lightningLaneProduct.parkName) && Intrinsics.areEqual(this.facilityInfo, lightningLaneProduct.facilityInfo) && Intrinsics.areEqual(this.redeemStartTime, lightningLaneProduct.redeemStartTime) && Intrinsics.areEqual(this.redeemEndTime, lightningLaneProduct.redeemEndTime);
            }

            @NotNull
            public final String getExperienceName() {
                return this.experienceName;
            }

            @NotNull
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @NotNull
            public final String getParkName() {
                return this.parkName;
            }

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.config.OrionPaymentConfirmedNavData.PurchasedProductDetails
            @NotNull
            public String getPerGuestPrice() {
                return this.perGuestPrice;
            }

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.config.OrionPaymentConfirmedNavData.PurchasedProductDetails
            @NotNull
            public String getProductId() {
                return this.productId;
            }

            @Nullable
            public final LocalTime getRedeemEndTime() {
                return this.redeemEndTime;
            }

            @Nullable
            public final LocalTime getRedeemStartTime() {
                return this.redeemStartTime;
            }

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.config.OrionPaymentConfirmedNavData.PurchasedProductDetails
            @NotNull
            public LocalDate getValidOnDate() {
                return this.validOnDate;
            }

            public int hashCode() {
                int iHashCode = ((((((((((this.validOnDate.hashCode() * 31) + this.perGuestPrice.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.experienceName.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.facilityInfo.hashCode()) * 31;
                LocalTime localTime = this.redeemStartTime;
                int iHashCode2 = (iHashCode + (localTime == null ? 0 : localTime.hashCode())) * 31;
                LocalTime localTime2 = this.redeemEndTime;
                return iHashCode2 + (localTime2 != null ? localTime2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "LightningLaneProduct(validOnDate=" + this.validOnDate + ", perGuestPrice=" + this.perGuestPrice + ", productId=" + this.productId + ", experienceName=" + this.experienceName + ", parkName=" + this.parkName + ", facilityInfo=" + this.facilityInfo + ", redeemStartTime=" + this.redeemStartTime + ", redeemEndTime=" + this.redeemEndTime + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeSerializable(this.validOnDate);
                dest.writeString(this.perGuestPrice);
                dest.writeString(this.productId);
                dest.writeString(this.experienceName);
                dest.writeString(this.parkName);
                this.facilityInfo.writeToParcel(dest, flags);
                dest.writeSerializable(this.redeemStartTime);
                dest.writeSerializable(this.redeemEndTime);
            }
        }

        public /* synthetic */ PurchasedProductDetails(LocalDate localDate, String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
            this(localDate, str, str2);
        }

        @NotNull
        public String getPerGuestPrice() {
            return this.perGuestPrice;
        }

        @NotNull
        public String getProductId() {
            return this.productId;
        }

        @NotNull
        public LocalDate getValidOnDate() {
            return this.validOnDate;
        }

        private PurchasedProductDetails(LocalDate localDate, String str, String str2) {
            this.validOnDate = localDate;
            this.perGuestPrice = str;
            this.productId = str2;
        }
    }

    public OrionPaymentConfirmedNavData(@NotNull OrderDetails orderDetails, @NotNull PurchasedProductDetails purchasedProductDetails, @NotNull Set<OrionGuestModel> set, @NotNull ContactDetails contactDetails, @NotNull PriceDetails priceDetails, @NotNull PaymentDetails paymentDetails, @NotNull PurchaseType purchaseType, @Nullable String str) {
        Intrinsics.checkNotNullParameter(orderDetails, "orderDetails");
        Intrinsics.checkNotNullParameter(purchasedProductDetails, "purchasedProductDetails");
        Intrinsics.checkNotNullParameter(set, "party");
        Intrinsics.checkNotNullParameter(contactDetails, "contactDetails");
        Intrinsics.checkNotNullParameter(priceDetails, "priceDetails");
        Intrinsics.checkNotNullParameter(paymentDetails, "paymentDetails");
        Intrinsics.checkNotNullParameter(purchaseType, "purchaseType");
        this.orderDetails = orderDetails;
        this.purchasedProductDetails = purchasedProductDetails;
        this.party = set;
        this.contactDetails = contactDetails;
        this.priceDetails = priceDetails;
        this.paymentDetails = paymentDetails;
        this.purchaseType = purchaseType;
        this.completionDeeplink = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionPaymentConfirmedNavData copy$default(OrionPaymentConfirmedNavData orionPaymentConfirmedNavData, OrderDetails orderDetails, PurchasedProductDetails purchasedProductDetails, Set set, ContactDetails contactDetails, PriceDetails priceDetails, PaymentDetails paymentDetails, PurchaseType purchaseType, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            orderDetails = orionPaymentConfirmedNavData.orderDetails;
        }
        if ((i & 2) != 0) {
            purchasedProductDetails = orionPaymentConfirmedNavData.purchasedProductDetails;
        }
        if ((i & 4) != 0) {
            set = orionPaymentConfirmedNavData.party;
        }
        if ((i & 8) != 0) {
            contactDetails = orionPaymentConfirmedNavData.contactDetails;
        }
        if ((i & 16) != 0) {
            priceDetails = orionPaymentConfirmedNavData.priceDetails;
        }
        if ((i & 32) != 0) {
            paymentDetails = orionPaymentConfirmedNavData.paymentDetails;
        }
        if ((i & 64) != 0) {
            purchaseType = orionPaymentConfirmedNavData.purchaseType;
        }
        if ((i & 128) != 0) {
            str = orionPaymentConfirmedNavData.completionDeeplink;
        }
        PurchaseType purchaseType2 = purchaseType;
        String str2 = str;
        PriceDetails priceDetails2 = priceDetails;
        PaymentDetails paymentDetails2 = paymentDetails;
        return orionPaymentConfirmedNavData.copy(orderDetails, purchasedProductDetails, set, contactDetails, priceDetails2, paymentDetails2, purchaseType2, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrderDetails getOrderDetails() {
        return this.orderDetails;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PurchasedProductDetails getPurchasedProductDetails() {
        return this.purchasedProductDetails;
    }

    @NotNull
    public final Set<OrionGuestModel> component3() {
        return this.party;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ContactDetails getContactDetails() {
        return this.contactDetails;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PriceDetails getPriceDetails() {
        return this.priceDetails;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PaymentDetails getPaymentDetails() {
        return this.paymentDetails;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PurchaseType getPurchaseType() {
        return this.purchaseType;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCompletionDeeplink() {
        return this.completionDeeplink;
    }

    @NotNull
    public final OrionPaymentConfirmedNavData copy(@NotNull OrderDetails orderDetails, @NotNull PurchasedProductDetails purchasedProductDetails, @NotNull Set<OrionGuestModel> party, @NotNull ContactDetails contactDetails, @NotNull PriceDetails priceDetails, @NotNull PaymentDetails paymentDetails, @NotNull PurchaseType purchaseType, @Nullable String completionDeeplink) {
        Intrinsics.checkNotNullParameter(orderDetails, "orderDetails");
        Intrinsics.checkNotNullParameter(purchasedProductDetails, "purchasedProductDetails");
        Intrinsics.checkNotNullParameter(party, "party");
        Intrinsics.checkNotNullParameter(contactDetails, "contactDetails");
        Intrinsics.checkNotNullParameter(priceDetails, "priceDetails");
        Intrinsics.checkNotNullParameter(paymentDetails, "paymentDetails");
        Intrinsics.checkNotNullParameter(purchaseType, "purchaseType");
        return new OrionPaymentConfirmedNavData(orderDetails, purchasedProductDetails, party, contactDetails, priceDetails, paymentDetails, purchaseType, completionDeeplink);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPaymentConfirmedNavData)) {
            return false;
        }
        OrionPaymentConfirmedNavData orionPaymentConfirmedNavData = (OrionPaymentConfirmedNavData) other;
        return Intrinsics.areEqual(this.orderDetails, orionPaymentConfirmedNavData.orderDetails) && Intrinsics.areEqual(this.purchasedProductDetails, orionPaymentConfirmedNavData.purchasedProductDetails) && Intrinsics.areEqual(this.party, orionPaymentConfirmedNavData.party) && Intrinsics.areEqual(this.contactDetails, orionPaymentConfirmedNavData.contactDetails) && Intrinsics.areEqual(this.priceDetails, orionPaymentConfirmedNavData.priceDetails) && Intrinsics.areEqual(this.paymentDetails, orionPaymentConfirmedNavData.paymentDetails) && this.purchaseType == orionPaymentConfirmedNavData.purchaseType && Intrinsics.areEqual(this.completionDeeplink, orionPaymentConfirmedNavData.completionDeeplink);
    }

    @Nullable
    public final String getCompletionDeeplink() {
        return this.completionDeeplink;
    }

    @NotNull
    public final ContactDetails getContactDetails() {
        return this.contactDetails;
    }

    @NotNull
    public final OrderDetails getOrderDetails() {
        return this.orderDetails;
    }

    @NotNull
    public final Set<OrionGuestModel> getParty() {
        return this.party;
    }

    @NotNull
    public final PaymentDetails getPaymentDetails() {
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
    public final PurchasedProductDetails getPurchasedProductDetails() {
        return this.purchasedProductDetails;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.orderDetails.hashCode() * 31) + this.purchasedProductDetails.hashCode()) * 31) + this.party.hashCode()) * 31) + this.contactDetails.hashCode()) * 31) + this.priceDetails.hashCode()) * 31) + this.paymentDetails.hashCode()) * 31) + this.purchaseType.hashCode()) * 31;
        String str = this.completionDeeplink;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "OrionPaymentConfirmedNavData(orderDetails=" + this.orderDetails + ", purchasedProductDetails=" + this.purchasedProductDetails + ", party=" + this.party + ", contactDetails=" + this.contactDetails + ", priceDetails=" + this.priceDetails + ", paymentDetails=" + this.paymentDetails + ", purchaseType=" + this.purchaseType + ", completionDeeplink=" + this.completionDeeplink + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.orderDetails.writeToParcel(dest, flags);
        dest.writeParcelable(this.purchasedProductDetails, flags);
        Set<OrionGuestModel> set = this.party;
        dest.writeInt(set.size());
        Iterator<OrionGuestModel> it = set.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        this.contactDetails.writeToParcel(dest, flags);
        dest.writeParcelable(this.priceDetails, flags);
        this.paymentDetails.writeToParcel(dest, flags);
        dest.writeString(this.purchaseType.name());
        dest.writeString(this.completionDeeplink);
    }
}
