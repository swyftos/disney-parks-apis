package com.disney.wdpro.ma.orion.pam.payments.ui.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderDomainModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b)\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010\u0012\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\u0002HÆ\u0003¢\u0006\u0004\b&\u0010 J\u0010\u0010'\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b)\u0010*J\u001e\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b+\u0010,J\u001e\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b-\u0010,J\u0098\u0001\u0010.\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00022\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00102\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b2\u0010\u0018J\u001a\u00104\u001a\u00020\u000e2\b\u00103\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b4\u00105R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00106\u001a\u0004\b7\u0010 R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b8\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00109\u001a\u0004\b:\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010;\u001a\u0004\b<\u0010%R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u00106\u001a\u0004\b=\u0010 R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010>\u001a\u0004\b?\u0010(R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010@\u001a\u0004\bA\u0010*R%\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010B\u001a\u0004\bC\u0010,R%\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0013\u0010B\u001a\u0004\bD\u0010,¨\u0006E"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/PaymentSheetOutput;", "Landroid/os/Parcelable;", "", "", "confirmationCode", "authorizationCode", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "orderInformation", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/Booking;", "bookingInformation", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/PaymentCardInformation;", "cardInformation", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/GuestContactInformation;", "guestInformation", "", "hasPaymentsUsed", "", "flutterAnalyticsData", "", "flutterAnalyticsValues", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/Booking;Ljava/util/List;Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/GuestContactInformation;ZLjava/util/Map;Ljava/util/Map;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/util/List;", "component2", "component3", "()Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "component4", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/Booking;", "component5", "component6", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/GuestContactInformation;", "component7", "()Z", "component8", "()Ljava/util/Map;", "component9", "copy", "(Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/Booking;Ljava/util/List;Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/GuestContactInformation;ZLjava/util/Map;Ljava/util/Map;)Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/PaymentSheetOutput;", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getConfirmationCode", "getAuthorizationCode", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "getOrderInformation", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/Booking;", "getBookingInformation", "getCardInformation", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/GuestContactInformation;", "getGuestInformation", "Z", "getHasPaymentsUsed", "Ljava/util/Map;", "getFlutterAnalyticsData", "getFlutterAnalyticsValues", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PaymentSheetOutput implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<PaymentSheetOutput> CREATOR = new Creator();

    @NotNull
    private final List<String> authorizationCode;

    @NotNull
    private final Booking bookingInformation;

    @NotNull
    private final List<PaymentCardInformation> cardInformation;

    @NotNull
    private final List<String> confirmationCode;

    @Nullable
    private final Map<String, String> flutterAnalyticsData;

    @Nullable
    private final Map<String, Object> flutterAnalyticsValues;

    @NotNull
    private final GuestContactInformation guestInformation;
    private final boolean hasPaymentsUsed;

    @NotNull
    private final PlanningOrderDomainModel orderInformation;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PaymentSheetOutput> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentSheetOutput createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            PlanningOrderDomainModel planningOrderDomainModel = (PlanningOrderDomainModel) parcel.readParcelable(PaymentSheetOutput.class.getClassLoader());
            Booking booking = (Booking) parcel.readParcelable(PaymentSheetOutput.class.getClassLoader());
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(PaymentCardInformation.CREATOR.createFromParcel(parcel));
            }
            GuestContactInformation guestContactInformationCreateFromParcel = GuestContactInformation.CREATOR.createFromParcel(parcel);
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
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    linkedHashMap4.put(parcel.readString(), parcel.readValue(PaymentSheetOutput.class.getClassLoader()));
                }
                linkedHashMap2 = linkedHashMap4;
            }
            return new PaymentSheetOutput(arrayListCreateStringArrayList, arrayListCreateStringArrayList2, planningOrderDomainModel, booking, arrayList, guestContactInformationCreateFromParcel, z, linkedHashMap, linkedHashMap2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PaymentSheetOutput[] newArray(int i) {
            return new PaymentSheetOutput[i];
        }
    }

    public PaymentSheetOutput(@NotNull List<String> list, @NotNull List<String> list2, @NotNull PlanningOrderDomainModel planningOrderDomainModel, @NotNull Booking booking, @NotNull List<PaymentCardInformation> list3, @NotNull GuestContactInformation guestContactInformation, boolean z, @Nullable Map<String, String> map, @Nullable Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(list, "confirmationCode");
        Intrinsics.checkNotNullParameter(list2, "authorizationCode");
        Intrinsics.checkNotNullParameter(planningOrderDomainModel, "orderInformation");
        Intrinsics.checkNotNullParameter(booking, "bookingInformation");
        Intrinsics.checkNotNullParameter(list3, "cardInformation");
        Intrinsics.checkNotNullParameter(guestContactInformation, "guestInformation");
        this.confirmationCode = list;
        this.authorizationCode = list2;
        this.orderInformation = planningOrderDomainModel;
        this.bookingInformation = booking;
        this.cardInformation = list3;
        this.guestInformation = guestContactInformation;
        this.hasPaymentsUsed = z;
        this.flutterAnalyticsData = map;
        this.flutterAnalyticsValues = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentSheetOutput copy$default(PaymentSheetOutput paymentSheetOutput, List list, List list2, PlanningOrderDomainModel planningOrderDomainModel, Booking booking, List list3, GuestContactInformation guestContactInformation, boolean z, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = paymentSheetOutput.confirmationCode;
        }
        if ((i & 2) != 0) {
            list2 = paymentSheetOutput.authorizationCode;
        }
        if ((i & 4) != 0) {
            planningOrderDomainModel = paymentSheetOutput.orderInformation;
        }
        if ((i & 8) != 0) {
            booking = paymentSheetOutput.bookingInformation;
        }
        if ((i & 16) != 0) {
            list3 = paymentSheetOutput.cardInformation;
        }
        if ((i & 32) != 0) {
            guestContactInformation = paymentSheetOutput.guestInformation;
        }
        if ((i & 64) != 0) {
            z = paymentSheetOutput.hasPaymentsUsed;
        }
        if ((i & 128) != 0) {
            map = paymentSheetOutput.flutterAnalyticsData;
        }
        if ((i & 256) != 0) {
            map2 = paymentSheetOutput.flutterAnalyticsValues;
        }
        Map map3 = map;
        Map map4 = map2;
        GuestContactInformation guestContactInformation2 = guestContactInformation;
        boolean z2 = z;
        List list4 = list3;
        PlanningOrderDomainModel planningOrderDomainModel2 = planningOrderDomainModel;
        return paymentSheetOutput.copy(list, list2, planningOrderDomainModel2, booking, list4, guestContactInformation2, z2, map3, map4);
    }

    @NotNull
    public final List<String> component1() {
        return this.confirmationCode;
    }

    @NotNull
    public final List<String> component2() {
        return this.authorizationCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlanningOrderDomainModel getOrderInformation() {
        return this.orderInformation;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Booking getBookingInformation() {
        return this.bookingInformation;
    }

    @NotNull
    public final List<PaymentCardInformation> component5() {
        return this.cardInformation;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final GuestContactInformation getGuestInformation() {
        return this.guestInformation;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getHasPaymentsUsed() {
        return this.hasPaymentsUsed;
    }

    @Nullable
    public final Map<String, String> component8() {
        return this.flutterAnalyticsData;
    }

    @Nullable
    public final Map<String, Object> component9() {
        return this.flutterAnalyticsValues;
    }

    @NotNull
    public final PaymentSheetOutput copy(@NotNull List<String> confirmationCode, @NotNull List<String> authorizationCode, @NotNull PlanningOrderDomainModel orderInformation, @NotNull Booking bookingInformation, @NotNull List<PaymentCardInformation> cardInformation, @NotNull GuestContactInformation guestInformation, boolean hasPaymentsUsed, @Nullable Map<String, String> flutterAnalyticsData, @Nullable Map<String, ? extends Object> flutterAnalyticsValues) {
        Intrinsics.checkNotNullParameter(confirmationCode, "confirmationCode");
        Intrinsics.checkNotNullParameter(authorizationCode, "authorizationCode");
        Intrinsics.checkNotNullParameter(orderInformation, "orderInformation");
        Intrinsics.checkNotNullParameter(bookingInformation, "bookingInformation");
        Intrinsics.checkNotNullParameter(cardInformation, "cardInformation");
        Intrinsics.checkNotNullParameter(guestInformation, "guestInformation");
        return new PaymentSheetOutput(confirmationCode, authorizationCode, orderInformation, bookingInformation, cardInformation, guestInformation, hasPaymentsUsed, flutterAnalyticsData, flutterAnalyticsValues);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentSheetOutput)) {
            return false;
        }
        PaymentSheetOutput paymentSheetOutput = (PaymentSheetOutput) other;
        return Intrinsics.areEqual(this.confirmationCode, paymentSheetOutput.confirmationCode) && Intrinsics.areEqual(this.authorizationCode, paymentSheetOutput.authorizationCode) && Intrinsics.areEqual(this.orderInformation, paymentSheetOutput.orderInformation) && Intrinsics.areEqual(this.bookingInformation, paymentSheetOutput.bookingInformation) && Intrinsics.areEqual(this.cardInformation, paymentSheetOutput.cardInformation) && Intrinsics.areEqual(this.guestInformation, paymentSheetOutput.guestInformation) && this.hasPaymentsUsed == paymentSheetOutput.hasPaymentsUsed && Intrinsics.areEqual(this.flutterAnalyticsData, paymentSheetOutput.flutterAnalyticsData) && Intrinsics.areEqual(this.flutterAnalyticsValues, paymentSheetOutput.flutterAnalyticsValues);
    }

    @NotNull
    public final List<String> getAuthorizationCode() {
        return this.authorizationCode;
    }

    @NotNull
    public final Booking getBookingInformation() {
        return this.bookingInformation;
    }

    @NotNull
    public final List<PaymentCardInformation> getCardInformation() {
        return this.cardInformation;
    }

    @NotNull
    public final List<String> getConfirmationCode() {
        return this.confirmationCode;
    }

    @Nullable
    public final Map<String, String> getFlutterAnalyticsData() {
        return this.flutterAnalyticsData;
    }

    @Nullable
    public final Map<String, Object> getFlutterAnalyticsValues() {
        return this.flutterAnalyticsValues;
    }

    @NotNull
    public final GuestContactInformation getGuestInformation() {
        return this.guestInformation;
    }

    public final boolean getHasPaymentsUsed() {
        return this.hasPaymentsUsed;
    }

    @NotNull
    public final PlanningOrderDomainModel getOrderInformation() {
        return this.orderInformation;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.confirmationCode.hashCode() * 31) + this.authorizationCode.hashCode()) * 31) + this.orderInformation.hashCode()) * 31) + this.bookingInformation.hashCode()) * 31) + this.cardInformation.hashCode()) * 31) + this.guestInformation.hashCode()) * 31) + Boolean.hashCode(this.hasPaymentsUsed)) * 31;
        Map<String, String> map = this.flutterAnalyticsData;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.flutterAnalyticsValues;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PaymentSheetOutput(confirmationCode=" + this.confirmationCode + ", authorizationCode=" + this.authorizationCode + ", orderInformation=" + this.orderInformation + ", bookingInformation=" + this.bookingInformation + ", cardInformation=" + this.cardInformation + ", guestInformation=" + this.guestInformation + ", hasPaymentsUsed=" + this.hasPaymentsUsed + ", flutterAnalyticsData=" + this.flutterAnalyticsData + ", flutterAnalyticsValues=" + this.flutterAnalyticsValues + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.confirmationCode);
        dest.writeStringList(this.authorizationCode);
        dest.writeParcelable(this.orderInformation, flags);
        dest.writeParcelable(this.bookingInformation, flags);
        List<PaymentCardInformation> list = this.cardInformation;
        dest.writeInt(list.size());
        Iterator<PaymentCardInformation> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        this.guestInformation.writeToParcel(dest, flags);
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

    public /* synthetic */ PaymentSheetOutput(List list, List list2, PlanningOrderDomainModel planningOrderDomainModel, Booking booking, List list3, GuestContactInformation guestContactInformation, boolean z, Map map, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, planningOrderDomainModel, booking, list3, guestContactInformation, z, (i & 128) != 0 ? null : map, (i & 256) != 0 ? null : map2);
    }
}
