package com.disney.wdpro.ma.orion.ui.confirmation.v2.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001:\b;<=>?@ABBO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\fHÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003J\t\u0010+\u001a\u00020\u0010HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0012HÆ\u0003Ja\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0006\u0010.\u001a\u00020/J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u00020/HÖ\u0001J\t\u00105\u001a\u00020\u0012HÖ\u0001J\u0016\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020/R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006C"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData;", "Landroid/os/Parcelable;", "orderDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrderDetails;", "purchasedProductDetails", "", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchasedProductDetails;", OrionDeepLinkConstants.TRIPS_DETAILS, "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrionGeniePlusOrderDetails;", "contactDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$ContactDetails;", "priceDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PriceDetails;", "paymentDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PaymentDetails;", "purchaseType", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchaseType;", "completionDeeplink", "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrderDetails;Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrionGeniePlusOrderDetails;Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$ContactDetails;Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PriceDetails;Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PaymentDetails;Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchaseType;Ljava/lang/String;)V", "getOrderDetails", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrderDetails;", "getPurchasedProductDetails", "()Ljava/util/List;", "getDetails", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrionGeniePlusOrderDetails;", "getContactDetails", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$ContactDetails;", "getPriceDetails", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PriceDetails;", "getPaymentDetails", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PaymentDetails;", "getPurchaseType", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchaseType;", "getCompletionDeeplink", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "PurchaseType", "PurchasedProductDetails", "OrderDetails", "ContactDetails", "PriceDetails", "CardDetails", "PaymentDetails", "OrionGeniePlusOrderDetails", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGeniePlusPaymentConfirmedV2NavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionGeniePlusPaymentConfirmedV2NavData> CREATOR = new Creator();

    @Nullable
    private final String completionDeeplink;

    @NotNull
    private final ContactDetails contactDetails;

    @NotNull
    private final OrionGeniePlusOrderDetails details;

    @NotNull
    private final OrderDetails orderDetails;

    @NotNull
    private final PaymentDetails paymentDetails;

    @NotNull
    private final PriceDetails priceDetails;

    @NotNull
    private final PurchaseType purchaseType;

    @NotNull
    private final List<PurchasedProductDetails> purchasedProductDetails;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$CardDetails;", "Landroid/os/Parcelable;", "icon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "text", "", "cardIssuer", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getText", "()Ljava/lang/String;", "getCardIssuer", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$ContactDetails;", "Landroid/os/Parcelable;", "contactEmail", "", "contactPhone", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getContactEmail", "()Ljava/lang/String;", "getContactPhone", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
    public static final class Creator implements Parcelable.Creator<OrionGeniePlusPaymentConfirmedV2NavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionGeniePlusPaymentConfirmedV2NavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            OrderDetails orderDetailsCreateFromParcel = OrderDetails.CREATOR.createFromParcel(parcel);
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(OrionGeniePlusPaymentConfirmedV2NavData.class.getClassLoader()));
            }
            return new OrionGeniePlusPaymentConfirmedV2NavData(orderDetailsCreateFromParcel, arrayList, OrionGeniePlusOrderDetails.CREATOR.createFromParcel(parcel), ContactDetails.CREATOR.createFromParcel(parcel), (PriceDetails) parcel.readParcelable(OrionGeniePlusPaymentConfirmedV2NavData.class.getClassLoader()), PaymentDetails.CREATOR.createFromParcel(parcel), PurchaseType.valueOf(parcel.readString()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionGeniePlusPaymentConfirmedV2NavData[] newArray(int i) {
            return new OrionGeniePlusPaymentConfirmedV2NavData[i];
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrderDetails;", "Landroid/os/Parcelable;", "email", "", "confirmationNumber", "orderDate", "Ljava/time/LocalDateTime;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;)V", "getEmail", "()Ljava/lang/String;", "getConfirmationNumber", "getOrderDate", "()Ljava/time/LocalDateTime;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001$B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0006\u0010\u0018\u001a\u00020\tJ\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\tHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrionGeniePlusOrderDetails;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.ID_KEY, "", "totalPrice", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrionGeniePlusOrderDetails$OrionGeniePlusOrderItemDetails;", "totalPartySize", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;I)V", "getId", "()Ljava/lang/String;", "getTotalPrice", "getItems", "()Ljava/util/List;", "getTotalPartySize", "()I", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "OrionGeniePlusOrderItemDetails", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGeniePlusOrderDetails implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<OrionGeniePlusOrderDetails> CREATOR = new Creator();

        @NotNull
        private final String id;

        @NotNull
        private final List<OrionGeniePlusOrderItemDetails> items;
        private final int totalPartySize;

        @NotNull
        private final String totalPrice;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OrionGeniePlusOrderDetails> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionGeniePlusOrderDetails createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(OrionGeniePlusOrderItemDetails.CREATOR.createFromParcel(parcel));
                }
                return new OrionGeniePlusOrderDetails(string, string2, arrayList, parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionGeniePlusOrderDetails[] newArray(int i) {
                return new OrionGeniePlusOrderDetails[i];
            }
        }

        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003Ji\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0006\u0010&\u001a\u00020'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020'HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001J\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$OrionGeniePlusOrderDetails$OrionGeniePlusOrderItemDetails;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.ID_KEY, "", "productContentId", "productId", OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME, "date", "Ljava/time/LocalDate;", "totalPrice", "subTotalPrice", MooPath.PATH_GUESTS, "", "productPricePer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getProductContentId", "getProductId", "getProductName", "getDate", "()Ljava/time/LocalDate;", "getTotalPrice", "getSubTotalPrice", "getGuests", "()Ljava/util/List;", "getProductPricePer", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrionGeniePlusOrderItemDetails implements Parcelable {
            public static final int $stable = 8;

            @NotNull
            public static final Parcelable.Creator<OrionGeniePlusOrderItemDetails> CREATOR = new Creator();

            @NotNull
            private final LocalDate date;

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
            private final String subTotalPrice;

            @NotNull
            private final String totalPrice;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<OrionGeniePlusOrderItemDetails> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final OrionGeniePlusOrderItemDetails createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new OrionGeniePlusOrderItemDetails(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (LocalDate) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final OrionGeniePlusOrderItemDetails[] newArray(int i) {
                    return new OrionGeniePlusOrderItemDetails[i];
                }
            }

            public OrionGeniePlusOrderItemDetails(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull LocalDate localDate, @NotNull String str5, @NotNull String str6, @NotNull List<String> list, @NotNull String str7) {
                Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.ID_KEY);
                Intrinsics.checkNotNullParameter(str2, "productContentId");
                Intrinsics.checkNotNullParameter(str3, "productId");
                Intrinsics.checkNotNullParameter(str4, OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME);
                Intrinsics.checkNotNullParameter(localDate, "date");
                Intrinsics.checkNotNullParameter(str5, "totalPrice");
                Intrinsics.checkNotNullParameter(str6, "subTotalPrice");
                Intrinsics.checkNotNullParameter(list, MooPath.PATH_GUESTS);
                Intrinsics.checkNotNullParameter(str7, "productPricePer");
                this.id = str;
                this.productContentId = str2;
                this.productId = str3;
                this.productName = str4;
                this.date = localDate;
                this.totalPrice = str5;
                this.subTotalPrice = str6;
                this.guests = list;
                this.productPricePer = str7;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OrionGeniePlusOrderItemDetails copy$default(OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetails, String str, String str2, String str3, String str4, LocalDate localDate, String str5, String str6, List list, String str7, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = orionGeniePlusOrderItemDetails.id;
                }
                if ((i & 2) != 0) {
                    str2 = orionGeniePlusOrderItemDetails.productContentId;
                }
                if ((i & 4) != 0) {
                    str3 = orionGeniePlusOrderItemDetails.productId;
                }
                if ((i & 8) != 0) {
                    str4 = orionGeniePlusOrderItemDetails.productName;
                }
                if ((i & 16) != 0) {
                    localDate = orionGeniePlusOrderItemDetails.date;
                }
                if ((i & 32) != 0) {
                    str5 = orionGeniePlusOrderItemDetails.totalPrice;
                }
                if ((i & 64) != 0) {
                    str6 = orionGeniePlusOrderItemDetails.subTotalPrice;
                }
                if ((i & 128) != 0) {
                    list = orionGeniePlusOrderItemDetails.guests;
                }
                if ((i & 256) != 0) {
                    str7 = orionGeniePlusOrderItemDetails.productPricePer;
                }
                List list2 = list;
                String str8 = str7;
                String str9 = str5;
                String str10 = str6;
                LocalDate localDate2 = localDate;
                String str11 = str3;
                return orionGeniePlusOrderItemDetails.copy(str, str2, str11, str4, localDate2, str9, str10, list2, str8);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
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
            public final LocalDate getDate() {
                return this.date;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getTotalPrice() {
                return this.totalPrice;
            }

            @NotNull
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final String getSubTotalPrice() {
                return this.subTotalPrice;
            }

            @NotNull
            public final List<String> component8() {
                return this.guests;
            }

            @NotNull
            /* JADX INFO: renamed from: component9, reason: from getter */
            public final String getProductPricePer() {
                return this.productPricePer;
            }

            @NotNull
            public final OrionGeniePlusOrderItemDetails copy(@NotNull String id, @NotNull String productContentId, @NotNull String productId, @NotNull String productName, @NotNull LocalDate date, @NotNull String totalPrice, @NotNull String subTotalPrice, @NotNull List<String> guests, @NotNull String productPricePer) {
                Intrinsics.checkNotNullParameter(id, OrionDeepLinkConstants.ID_KEY);
                Intrinsics.checkNotNullParameter(productContentId, "productContentId");
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(productName, OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME);
                Intrinsics.checkNotNullParameter(date, "date");
                Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
                Intrinsics.checkNotNullParameter(subTotalPrice, "subTotalPrice");
                Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
                Intrinsics.checkNotNullParameter(productPricePer, "productPricePer");
                return new OrionGeniePlusOrderItemDetails(id, productContentId, productId, productName, date, totalPrice, subTotalPrice, guests, productPricePer);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OrionGeniePlusOrderItemDetails)) {
                    return false;
                }
                OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetails = (OrionGeniePlusOrderItemDetails) other;
                return Intrinsics.areEqual(this.id, orionGeniePlusOrderItemDetails.id) && Intrinsics.areEqual(this.productContentId, orionGeniePlusOrderItemDetails.productContentId) && Intrinsics.areEqual(this.productId, orionGeniePlusOrderItemDetails.productId) && Intrinsics.areEqual(this.productName, orionGeniePlusOrderItemDetails.productName) && Intrinsics.areEqual(this.date, orionGeniePlusOrderItemDetails.date) && Intrinsics.areEqual(this.totalPrice, orionGeniePlusOrderItemDetails.totalPrice) && Intrinsics.areEqual(this.subTotalPrice, orionGeniePlusOrderItemDetails.subTotalPrice) && Intrinsics.areEqual(this.guests, orionGeniePlusOrderItemDetails.guests) && Intrinsics.areEqual(this.productPricePer, orionGeniePlusOrderItemDetails.productPricePer);
            }

            @NotNull
            public final LocalDate getDate() {
                return this.date;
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
            public final String getSubTotalPrice() {
                return this.subTotalPrice;
            }

            @NotNull
            public final String getTotalPrice() {
                return this.totalPrice;
            }

            public int hashCode() {
                return (((((((((((((((this.id.hashCode() * 31) + this.productContentId.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.productName.hashCode()) * 31) + this.date.hashCode()) * 31) + this.totalPrice.hashCode()) * 31) + this.subTotalPrice.hashCode()) * 31) + this.guests.hashCode()) * 31) + this.productPricePer.hashCode();
            }

            @NotNull
            public String toString() {
                return "OrionGeniePlusOrderItemDetails(id=" + this.id + ", productContentId=" + this.productContentId + ", productId=" + this.productId + ", productName=" + this.productName + ", date=" + this.date + ", totalPrice=" + this.totalPrice + ", subTotalPrice=" + this.subTotalPrice + ", guests=" + this.guests + ", productPricePer=" + this.productPricePer + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.id);
                dest.writeString(this.productContentId);
                dest.writeString(this.productId);
                dest.writeString(this.productName);
                dest.writeSerializable(this.date);
                dest.writeString(this.totalPrice);
                dest.writeString(this.subTotalPrice);
                dest.writeStringList(this.guests);
                dest.writeString(this.productPricePer);
            }
        }

        public OrionGeniePlusOrderDetails(@NotNull String str, @NotNull String str2, @NotNull List<OrionGeniePlusOrderItemDetails> list, int i) {
            Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.ID_KEY);
            Intrinsics.checkNotNullParameter(str2, "totalPrice");
            Intrinsics.checkNotNullParameter(list, ServicesConstants.PRODUCTS);
            this.id = str;
            this.totalPrice = str2;
            this.items = list;
            this.totalPartySize = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionGeniePlusOrderDetails copy$default(OrionGeniePlusOrderDetails orionGeniePlusOrderDetails, String str, String str2, List list, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = orionGeniePlusOrderDetails.id;
            }
            if ((i2 & 2) != 0) {
                str2 = orionGeniePlusOrderDetails.totalPrice;
            }
            if ((i2 & 4) != 0) {
                list = orionGeniePlusOrderDetails.items;
            }
            if ((i2 & 8) != 0) {
                i = orionGeniePlusOrderDetails.totalPartySize;
            }
            return orionGeniePlusOrderDetails.copy(str, str2, list, i);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTotalPrice() {
            return this.totalPrice;
        }

        @NotNull
        public final List<OrionGeniePlusOrderItemDetails> component3() {
            return this.items;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getTotalPartySize() {
            return this.totalPartySize;
        }

        @NotNull
        public final OrionGeniePlusOrderDetails copy(@NotNull String id, @NotNull String totalPrice, @NotNull List<OrionGeniePlusOrderItemDetails> items, int totalPartySize) {
            Intrinsics.checkNotNullParameter(id, OrionDeepLinkConstants.ID_KEY);
            Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
            Intrinsics.checkNotNullParameter(items, ServicesConstants.PRODUCTS);
            return new OrionGeniePlusOrderDetails(id, totalPrice, items, totalPartySize);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGeniePlusOrderDetails)) {
                return false;
            }
            OrionGeniePlusOrderDetails orionGeniePlusOrderDetails = (OrionGeniePlusOrderDetails) other;
            return Intrinsics.areEqual(this.id, orionGeniePlusOrderDetails.id) && Intrinsics.areEqual(this.totalPrice, orionGeniePlusOrderDetails.totalPrice) && Intrinsics.areEqual(this.items, orionGeniePlusOrderDetails.items) && this.totalPartySize == orionGeniePlusOrderDetails.totalPartySize;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final List<OrionGeniePlusOrderItemDetails> getItems() {
            return this.items;
        }

        public final int getTotalPartySize() {
            return this.totalPartySize;
        }

        @NotNull
        public final String getTotalPrice() {
            return this.totalPrice;
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + this.totalPrice.hashCode()) * 31) + this.items.hashCode()) * 31) + Integer.hashCode(this.totalPartySize);
        }

        @NotNull
        public String toString() {
            return "OrionGeniePlusOrderDetails(id=" + this.id + ", totalPrice=" + this.totalPrice + ", items=" + this.items + ", totalPartySize=" + this.totalPartySize + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.id);
            dest.writeString(this.totalPrice);
            List<OrionGeniePlusOrderItemDetails> list = this.items;
            dest.writeInt(list.size());
            Iterator<OrionGeniePlusOrderItemDetails> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
            dest.writeInt(this.totalPartySize);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PaymentDetails;", "Landroid/os/Parcelable;", "totalAmountPaid", "", "cardType", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$CardDetails;", "authNumber", "rrnNumber", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$CardDetails;Ljava/lang/String;Ljava/lang/String;)V", "getTotalAmountPaid", "()Ljava/lang/String;", "getCardType", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$CardDetails;", "getAuthNumber", "getRrnNumber", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\n\u000bB\u0019\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u0082\u0001\u0002\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PriceDetails;", "Landroid/os/Parcelable;", "displayTotalOrder", "", "displaySubTotal", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDisplayTotalOrder", "()Ljava/lang/String;", "getDisplaySubTotal", "WDWPriceDetails", "DLRPriceDetails", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PriceDetails$DLRPriceDetails;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PriceDetails$WDWPriceDetails;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PriceDetails implements Parcelable {
        public static final int $stable = 0;

        @NotNull
        private final String displaySubTotal;

        @NotNull
        private final String displayTotalOrder;

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PriceDetails$DLRPriceDetails;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PriceDetails;", "displayTotalOrder", "", "displaySubTotal", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDisplayTotalOrder", "()Ljava/lang/String;", "getDisplaySubTotal", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails
            @NotNull
            public String getDisplaySubTotal() {
                return this.displaySubTotal;
            }

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails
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

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PriceDetails$WDWPriceDetails;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PriceDetails;", "displayTotalOrder", "", "displaySubTotal", "displayTax", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDisplayTotalOrder", "()Ljava/lang/String;", "getDisplaySubTotal", "getDisplayTax", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails
            @NotNull
            public String getDisplaySubTotal() {
                return this.displaySubTotal;
            }

            @NotNull
            public final String getDisplayTax() {
                return this.displayTax;
            }

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData.PriceDetails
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchaseType;", "", "<init>", "(Ljava/lang/String;I)V", "GENIE_PLUS", "LIGHTNING_LANE", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum PurchaseType {
        GENIE_PLUS,
        LIGHTNING_LANE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<PurchaseType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B/\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0002\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchasedProductDetails;", "Landroid/os/Parcelable;", "validOnDate", "Ljava/time/LocalDate;", "productId", "", "perGuestPrice", MooPath.PATH_GUESTS, "", "<init>", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getValidOnDate", "()Ljava/time/LocalDate;", "getProductId", "()Ljava/lang/String;", "getPerGuestPrice", "getGuests", "()Ljava/util/List;", "GeniePlusProduct", "LightningLaneProduct", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchasedProductDetails$GeniePlusProduct;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchasedProductDetails$LightningLaneProduct;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PurchasedProductDetails implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        private final List<String> guests;

        @NotNull
        private final String perGuestPrice;

        @NotNull
        private final String productId;

        @NotNull
        private final LocalDate validOnDate;

        public /* synthetic */ PurchasedProductDetails(LocalDate localDate, String str, String str2, List list, DefaultConstructorMarker defaultConstructorMarker) {
            this(localDate, str, str2, list);
        }

        @NotNull
        public List<String> getGuests() {
            return this.guests;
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

        private PurchasedProductDetails(LocalDate localDate, String str, String str2, List<String> list) {
            this.validOnDate = localDate;
            this.productId = str;
            this.perGuestPrice = str2;
            this.guests = list;
        }

        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\tHÆ\u0003JC\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tHÆ\u0001J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u001bHÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchasedProductDetails$GeniePlusProduct;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchasedProductDetails;", "validOnDate", "Ljava/time/LocalDate;", "productId", "", "perGuestPrice", "parkId", MooPath.PATH_GUESTS, "", "<init>", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getValidOnDate", "()Ljava/time/LocalDate;", "getProductId", "()Ljava/lang/String;", "getPerGuestPrice", "getParkId", "getGuests", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GeniePlusProduct extends PurchasedProductDetails {
            public static final int $stable = 8;

            @NotNull
            public static final Parcelable.Creator<GeniePlusProduct> CREATOR = new Creator();

            @NotNull
            private final List<String> guests;

            @Nullable
            private final String parkId;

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
                    return new GeniePlusProduct((LocalDate) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final GeniePlusProduct[] newArray(int i) {
                    return new GeniePlusProduct[i];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GeniePlusProduct(@NotNull LocalDate localDate, @NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull List<String> list) {
                super(localDate, str, str2, list, null);
                Intrinsics.checkNotNullParameter(localDate, "validOnDate");
                Intrinsics.checkNotNullParameter(str, "productId");
                Intrinsics.checkNotNullParameter(str2, "perGuestPrice");
                Intrinsics.checkNotNullParameter(list, MooPath.PATH_GUESTS);
                this.validOnDate = localDate;
                this.productId = str;
                this.perGuestPrice = str2;
                this.parkId = str3;
                this.guests = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ GeniePlusProduct copy$default(GeniePlusProduct geniePlusProduct, LocalDate localDate, String str, String str2, String str3, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    localDate = geniePlusProduct.validOnDate;
                }
                if ((i & 2) != 0) {
                    str = geniePlusProduct.productId;
                }
                if ((i & 4) != 0) {
                    str2 = geniePlusProduct.perGuestPrice;
                }
                if ((i & 8) != 0) {
                    str3 = geniePlusProduct.parkId;
                }
                if ((i & 16) != 0) {
                    list = geniePlusProduct.guests;
                }
                List list2 = list;
                String str4 = str2;
                return geniePlusProduct.copy(localDate, str, str4, str3, list2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final LocalDate getValidOnDate() {
                return this.validOnDate;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getProductId() {
                return this.productId;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getPerGuestPrice() {
                return this.perGuestPrice;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getParkId() {
                return this.parkId;
            }

            @NotNull
            public final List<String> component5() {
                return this.guests;
            }

            @NotNull
            public final GeniePlusProduct copy(@NotNull LocalDate validOnDate, @NotNull String productId, @NotNull String perGuestPrice, @Nullable String parkId, @NotNull List<String> guests) {
                Intrinsics.checkNotNullParameter(validOnDate, "validOnDate");
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(perGuestPrice, "perGuestPrice");
                Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
                return new GeniePlusProduct(validOnDate, productId, perGuestPrice, parkId, guests);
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
                return Intrinsics.areEqual(this.validOnDate, geniePlusProduct.validOnDate) && Intrinsics.areEqual(this.productId, geniePlusProduct.productId) && Intrinsics.areEqual(this.perGuestPrice, geniePlusProduct.perGuestPrice) && Intrinsics.areEqual(this.parkId, geniePlusProduct.parkId) && Intrinsics.areEqual(this.guests, geniePlusProduct.guests);
            }

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails
            @NotNull
            public List<String> getGuests() {
                return this.guests;
            }

            @Nullable
            public final String getParkId() {
                return this.parkId;
            }

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails
            @NotNull
            public String getPerGuestPrice() {
                return this.perGuestPrice;
            }

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails
            @NotNull
            public String getProductId() {
                return this.productId;
            }

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails
            @NotNull
            public LocalDate getValidOnDate() {
                return this.validOnDate;
            }

            public int hashCode() {
                int iHashCode = ((((this.validOnDate.hashCode() * 31) + this.productId.hashCode()) * 31) + this.perGuestPrice.hashCode()) * 31;
                String str = this.parkId;
                return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.guests.hashCode();
            }

            @NotNull
            public String toString() {
                return "GeniePlusProduct(validOnDate=" + this.validOnDate + ", productId=" + this.productId + ", perGuestPrice=" + this.perGuestPrice + ", parkId=" + this.parkId + ", guests=" + this.guests + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeSerializable(this.validOnDate);
                dest.writeString(this.productId);
                dest.writeString(this.perGuestPrice);
                dest.writeString(this.parkId);
                dest.writeStringList(this.guests);
            }

            public /* synthetic */ GeniePlusProduct(LocalDate localDate, String str, String str2, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(localDate, str, str2, (i & 8) != 0 ? null : str3, list);
            }
        }

        @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u001b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fHÆ\u0003Jm\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fHÆ\u0001J\u0006\u0010*\u001a\u00020+J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020+HÖ\u0001J\t\u00101\u001a\u00020\u0005HÖ\u0001J\u0016\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020+R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00067"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchasedProductDetails$LightningLaneProduct;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/config/OrionGeniePlusPaymentConfirmedV2NavData$PurchasedProductDetails;", "validOnDate", "Ljava/time/LocalDate;", "perGuestPrice", "", "productId", "experienceName", "parkName", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "redeemStartTime", "Ljava/time/LocalTime;", "redeemEndTime", MooPath.PATH_GUESTS, "", "<init>", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/time/LocalTime;Ljava/time/LocalTime;Ljava/util/List;)V", "getValidOnDate", "()Ljava/time/LocalDate;", "getPerGuestPrice", "()Ljava/lang/String;", "getProductId", "getExperienceName", "getParkName", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getRedeemStartTime", "()Ljava/time/LocalTime;", "getRedeemEndTime", "getGuests", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class LightningLaneProduct extends PurchasedProductDetails {
            public static final int $stable = 8;

            @NotNull
            public static final Parcelable.Creator<LightningLaneProduct> CREATOR = new Creator();

            @NotNull
            private final String experienceName;

            @NotNull
            private final OrionFacilityInfo facilityInfo;

            @NotNull
            private final List<String> guests;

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
                    return new LightningLaneProduct((LocalDate) parcel.readSerializable(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), OrionFacilityInfo.CREATOR.createFromParcel(parcel), (LocalTime) parcel.readSerializable(), (LocalTime) parcel.readSerializable(), parcel.createStringArrayList());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final LightningLaneProduct[] newArray(int i) {
                    return new LightningLaneProduct[i];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LightningLaneProduct(@NotNull LocalDate localDate, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull OrionFacilityInfo orionFacilityInfo, @Nullable LocalTime localTime, @Nullable LocalTime localTime2, @NotNull List<String> list) {
                super(localDate, str2, str, list, null);
                Intrinsics.checkNotNullParameter(localDate, "validOnDate");
                Intrinsics.checkNotNullParameter(str, "perGuestPrice");
                Intrinsics.checkNotNullParameter(str2, "productId");
                Intrinsics.checkNotNullParameter(str3, "experienceName");
                Intrinsics.checkNotNullParameter(str4, "parkName");
                Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(list, MooPath.PATH_GUESTS);
                this.validOnDate = localDate;
                this.perGuestPrice = str;
                this.productId = str2;
                this.experienceName = str3;
                this.parkName = str4;
                this.facilityInfo = orionFacilityInfo;
                this.redeemStartTime = localTime;
                this.redeemEndTime = localTime2;
                this.guests = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ LightningLaneProduct copy$default(LightningLaneProduct lightningLaneProduct, LocalDate localDate, String str, String str2, String str3, String str4, OrionFacilityInfo orionFacilityInfo, LocalTime localTime, LocalTime localTime2, List list, int i, Object obj) {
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
                if ((i & 256) != 0) {
                    list = lightningLaneProduct.guests;
                }
                LocalTime localTime3 = localTime2;
                List list2 = list;
                OrionFacilityInfo orionFacilityInfo2 = orionFacilityInfo;
                LocalTime localTime4 = localTime;
                String str5 = str4;
                String str6 = str2;
                return lightningLaneProduct.copy(localDate, str, str6, str3, str5, orionFacilityInfo2, localTime4, localTime3, list2);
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
            public final List<String> component9() {
                return this.guests;
            }

            @NotNull
            public final LightningLaneProduct copy(@NotNull LocalDate validOnDate, @NotNull String perGuestPrice, @NotNull String productId, @NotNull String experienceName, @NotNull String parkName, @NotNull OrionFacilityInfo facilityInfo, @Nullable LocalTime redeemStartTime, @Nullable LocalTime redeemEndTime, @NotNull List<String> guests) {
                Intrinsics.checkNotNullParameter(validOnDate, "validOnDate");
                Intrinsics.checkNotNullParameter(perGuestPrice, "perGuestPrice");
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(experienceName, "experienceName");
                Intrinsics.checkNotNullParameter(parkName, "parkName");
                Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
                return new LightningLaneProduct(validOnDate, perGuestPrice, productId, experienceName, parkName, facilityInfo, redeemStartTime, redeemEndTime, guests);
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
                return Intrinsics.areEqual(this.validOnDate, lightningLaneProduct.validOnDate) && Intrinsics.areEqual(this.perGuestPrice, lightningLaneProduct.perGuestPrice) && Intrinsics.areEqual(this.productId, lightningLaneProduct.productId) && Intrinsics.areEqual(this.experienceName, lightningLaneProduct.experienceName) && Intrinsics.areEqual(this.parkName, lightningLaneProduct.parkName) && Intrinsics.areEqual(this.facilityInfo, lightningLaneProduct.facilityInfo) && Intrinsics.areEqual(this.redeemStartTime, lightningLaneProduct.redeemStartTime) && Intrinsics.areEqual(this.redeemEndTime, lightningLaneProduct.redeemEndTime) && Intrinsics.areEqual(this.guests, lightningLaneProduct.guests);
            }

            @NotNull
            public final String getExperienceName() {
                return this.experienceName;
            }

            @NotNull
            public final OrionFacilityInfo getFacilityInfo() {
                return this.facilityInfo;
            }

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails
            @NotNull
            public List<String> getGuests() {
                return this.guests;
            }

            @NotNull
            public final String getParkName() {
                return this.parkName;
            }

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails
            @NotNull
            public String getPerGuestPrice() {
                return this.perGuestPrice;
            }

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails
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

            @Override // com.disney.wdpro.ma.orion.ui.confirmation.v2.config.OrionGeniePlusPaymentConfirmedV2NavData.PurchasedProductDetails
            @NotNull
            public LocalDate getValidOnDate() {
                return this.validOnDate;
            }

            public int hashCode() {
                int iHashCode = ((((((((((this.validOnDate.hashCode() * 31) + this.perGuestPrice.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.experienceName.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.facilityInfo.hashCode()) * 31;
                LocalTime localTime = this.redeemStartTime;
                int iHashCode2 = (iHashCode + (localTime == null ? 0 : localTime.hashCode())) * 31;
                LocalTime localTime2 = this.redeemEndTime;
                return ((iHashCode2 + (localTime2 != null ? localTime2.hashCode() : 0)) * 31) + this.guests.hashCode();
            }

            @NotNull
            public String toString() {
                return "LightningLaneProduct(validOnDate=" + this.validOnDate + ", perGuestPrice=" + this.perGuestPrice + ", productId=" + this.productId + ", experienceName=" + this.experienceName + ", parkName=" + this.parkName + ", facilityInfo=" + this.facilityInfo + ", redeemStartTime=" + this.redeemStartTime + ", redeemEndTime=" + this.redeemEndTime + ", guests=" + this.guests + ")";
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
                dest.writeStringList(this.guests);
            }

            public /* synthetic */ LightningLaneProduct(LocalDate localDate, String str, String str2, String str3, String str4, OrionFacilityInfo orionFacilityInfo, LocalTime localTime, LocalTime localTime2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(localDate, str, str2, str3, str4, orionFacilityInfo, localTime, localTime2, (i & 256) != 0 ? CollectionsKt.emptyList() : list);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OrionGeniePlusPaymentConfirmedV2NavData(@NotNull OrderDetails orderDetails, @NotNull List<? extends PurchasedProductDetails> list, @NotNull OrionGeniePlusOrderDetails orionGeniePlusOrderDetails, @NotNull ContactDetails contactDetails, @NotNull PriceDetails priceDetails, @NotNull PaymentDetails paymentDetails, @NotNull PurchaseType purchaseType, @Nullable String str) {
        Intrinsics.checkNotNullParameter(orderDetails, "orderDetails");
        Intrinsics.checkNotNullParameter(list, "purchasedProductDetails");
        Intrinsics.checkNotNullParameter(orionGeniePlusOrderDetails, OrionDeepLinkConstants.TRIPS_DETAILS);
        Intrinsics.checkNotNullParameter(contactDetails, "contactDetails");
        Intrinsics.checkNotNullParameter(priceDetails, "priceDetails");
        Intrinsics.checkNotNullParameter(paymentDetails, "paymentDetails");
        Intrinsics.checkNotNullParameter(purchaseType, "purchaseType");
        this.orderDetails = orderDetails;
        this.purchasedProductDetails = list;
        this.details = orionGeniePlusOrderDetails;
        this.contactDetails = contactDetails;
        this.priceDetails = priceDetails;
        this.paymentDetails = paymentDetails;
        this.purchaseType = purchaseType;
        this.completionDeeplink = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGeniePlusPaymentConfirmedV2NavData copy$default(OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData, OrderDetails orderDetails, List list, OrionGeniePlusOrderDetails orionGeniePlusOrderDetails, ContactDetails contactDetails, PriceDetails priceDetails, PaymentDetails paymentDetails, PurchaseType purchaseType, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            orderDetails = orionGeniePlusPaymentConfirmedV2NavData.orderDetails;
        }
        if ((i & 2) != 0) {
            list = orionGeniePlusPaymentConfirmedV2NavData.purchasedProductDetails;
        }
        if ((i & 4) != 0) {
            orionGeniePlusOrderDetails = orionGeniePlusPaymentConfirmedV2NavData.details;
        }
        if ((i & 8) != 0) {
            contactDetails = orionGeniePlusPaymentConfirmedV2NavData.contactDetails;
        }
        if ((i & 16) != 0) {
            priceDetails = orionGeniePlusPaymentConfirmedV2NavData.priceDetails;
        }
        if ((i & 32) != 0) {
            paymentDetails = orionGeniePlusPaymentConfirmedV2NavData.paymentDetails;
        }
        if ((i & 64) != 0) {
            purchaseType = orionGeniePlusPaymentConfirmedV2NavData.purchaseType;
        }
        if ((i & 128) != 0) {
            str = orionGeniePlusPaymentConfirmedV2NavData.completionDeeplink;
        }
        PurchaseType purchaseType2 = purchaseType;
        String str2 = str;
        PriceDetails priceDetails2 = priceDetails;
        PaymentDetails paymentDetails2 = paymentDetails;
        return orionGeniePlusPaymentConfirmedV2NavData.copy(orderDetails, list, orionGeniePlusOrderDetails, contactDetails, priceDetails2, paymentDetails2, purchaseType2, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrderDetails getOrderDetails() {
        return this.orderDetails;
    }

    @NotNull
    public final List<PurchasedProductDetails> component2() {
        return this.purchasedProductDetails;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionGeniePlusOrderDetails getDetails() {
        return this.details;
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
    public final OrionGeniePlusPaymentConfirmedV2NavData copy(@NotNull OrderDetails orderDetails, @NotNull List<? extends PurchasedProductDetails> purchasedProductDetails, @NotNull OrionGeniePlusOrderDetails details, @NotNull ContactDetails contactDetails, @NotNull PriceDetails priceDetails, @NotNull PaymentDetails paymentDetails, @NotNull PurchaseType purchaseType, @Nullable String completionDeeplink) {
        Intrinsics.checkNotNullParameter(orderDetails, "orderDetails");
        Intrinsics.checkNotNullParameter(purchasedProductDetails, "purchasedProductDetails");
        Intrinsics.checkNotNullParameter(details, OrionDeepLinkConstants.TRIPS_DETAILS);
        Intrinsics.checkNotNullParameter(contactDetails, "contactDetails");
        Intrinsics.checkNotNullParameter(priceDetails, "priceDetails");
        Intrinsics.checkNotNullParameter(paymentDetails, "paymentDetails");
        Intrinsics.checkNotNullParameter(purchaseType, "purchaseType");
        return new OrionGeniePlusPaymentConfirmedV2NavData(orderDetails, purchasedProductDetails, details, contactDetails, priceDetails, paymentDetails, purchaseType, completionDeeplink);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePlusPaymentConfirmedV2NavData)) {
            return false;
        }
        OrionGeniePlusPaymentConfirmedV2NavData orionGeniePlusPaymentConfirmedV2NavData = (OrionGeniePlusPaymentConfirmedV2NavData) other;
        return Intrinsics.areEqual(this.orderDetails, orionGeniePlusPaymentConfirmedV2NavData.orderDetails) && Intrinsics.areEqual(this.purchasedProductDetails, orionGeniePlusPaymentConfirmedV2NavData.purchasedProductDetails) && Intrinsics.areEqual(this.details, orionGeniePlusPaymentConfirmedV2NavData.details) && Intrinsics.areEqual(this.contactDetails, orionGeniePlusPaymentConfirmedV2NavData.contactDetails) && Intrinsics.areEqual(this.priceDetails, orionGeniePlusPaymentConfirmedV2NavData.priceDetails) && Intrinsics.areEqual(this.paymentDetails, orionGeniePlusPaymentConfirmedV2NavData.paymentDetails) && this.purchaseType == orionGeniePlusPaymentConfirmedV2NavData.purchaseType && Intrinsics.areEqual(this.completionDeeplink, orionGeniePlusPaymentConfirmedV2NavData.completionDeeplink);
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
    public final OrionGeniePlusOrderDetails getDetails() {
        return this.details;
    }

    @NotNull
    public final OrderDetails getOrderDetails() {
        return this.orderDetails;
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
    public final List<PurchasedProductDetails> getPurchasedProductDetails() {
        return this.purchasedProductDetails;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.orderDetails.hashCode() * 31) + this.purchasedProductDetails.hashCode()) * 31) + this.details.hashCode()) * 31) + this.contactDetails.hashCode()) * 31) + this.priceDetails.hashCode()) * 31) + this.paymentDetails.hashCode()) * 31) + this.purchaseType.hashCode()) * 31;
        String str = this.completionDeeplink;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "OrionGeniePlusPaymentConfirmedV2NavData(orderDetails=" + this.orderDetails + ", purchasedProductDetails=" + this.purchasedProductDetails + ", details=" + this.details + ", contactDetails=" + this.contactDetails + ", priceDetails=" + this.priceDetails + ", paymentDetails=" + this.paymentDetails + ", purchaseType=" + this.purchaseType + ", completionDeeplink=" + this.completionDeeplink + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.orderDetails.writeToParcel(dest, flags);
        List<PurchasedProductDetails> list = this.purchasedProductDetails;
        dest.writeInt(list.size());
        Iterator<PurchasedProductDetails> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), flags);
        }
        this.details.writeToParcel(dest, flags);
        this.contactDetails.writeToParcel(dest, flags);
        dest.writeParcelable(this.priceDetails, flags);
        this.paymentDetails.writeToParcel(dest, flags);
        dest.writeString(this.purchaseType.name());
        dest.writeString(this.completionDeeplink);
    }
}
