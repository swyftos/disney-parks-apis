package com.disney.wdpro.ma.orion.pam.payments.ui.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.booking.individual.OrionIndividualBookingInformation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/Booking;", "Landroid/os/Parcelable;", "<init>", "()V", "GenieBooking", "IndividualBooking", "PamBooking", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/Booking$GenieBooking;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/Booking$IndividualBooking;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/Booking$PamBooking;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class Booking implements Parcelable {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/Booking$GenieBooking;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/Booking;", "parkId", "", "<init>", "(Ljava/lang/String;)V", "getParkId", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GenieBooking extends Booking {
        public static final int $stable = 0;

        @NotNull
        public static final Parcelable.Creator<GenieBooking> CREATOR = new Creator();

        @Nullable
        private final String parkId;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<GenieBooking> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GenieBooking createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new GenieBooking(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GenieBooking[] newArray(int i) {
                return new GenieBooking[i];
            }
        }

        public GenieBooking(@Nullable String str) {
            super(null);
            this.parkId = str;
        }

        public static /* synthetic */ GenieBooking copy$default(GenieBooking genieBooking, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = genieBooking.parkId;
            }
            return genieBooking.copy(str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final GenieBooking copy(@Nullable String parkId) {
            return new GenieBooking(parkId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GenieBooking) && Intrinsics.areEqual(this.parkId, ((GenieBooking) other).parkId);
        }

        @Nullable
        public final String getParkId() {
            return this.parkId;
        }

        public int hashCode() {
            String str = this.parkId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "GenieBooking(parkId=" + this.parkId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.parkId);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/Booking$IndividualBooking;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/Booking;", "bookingInformation", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation;)V", "getBookingInformation", "()Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class IndividualBooking extends Booking {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<IndividualBooking> CREATOR = new Creator();

        @NotNull
        private final OrionIndividualBookingInformation bookingInformation;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<IndividualBooking> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final IndividualBooking createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new IndividualBooking((OrionIndividualBookingInformation) parcel.readParcelable(IndividualBooking.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final IndividualBooking[] newArray(int i) {
                return new IndividualBooking[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IndividualBooking(@NotNull OrionIndividualBookingInformation orionIndividualBookingInformation) {
            super(null);
            Intrinsics.checkNotNullParameter(orionIndividualBookingInformation, "bookingInformation");
            this.bookingInformation = orionIndividualBookingInformation;
        }

        public static /* synthetic */ IndividualBooking copy$default(IndividualBooking individualBooking, OrionIndividualBookingInformation orionIndividualBookingInformation, int i, Object obj) {
            if ((i & 1) != 0) {
                orionIndividualBookingInformation = individualBooking.bookingInformation;
            }
            return individualBooking.copy(orionIndividualBookingInformation);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionIndividualBookingInformation getBookingInformation() {
            return this.bookingInformation;
        }

        @NotNull
        public final IndividualBooking copy(@NotNull OrionIndividualBookingInformation bookingInformation) {
            Intrinsics.checkNotNullParameter(bookingInformation, "bookingInformation");
            return new IndividualBooking(bookingInformation);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IndividualBooking) && Intrinsics.areEqual(this.bookingInformation, ((IndividualBooking) other).bookingInformation);
        }

        @NotNull
        public final OrionIndividualBookingInformation getBookingInformation() {
            return this.bookingInformation;
        }

        public int hashCode() {
            return this.bookingInformation.hashCode();
        }

        @NotNull
        public String toString() {
            return "IndividualBooking(bookingInformation=" + this.bookingInformation + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.bookingInformation, flags);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/Booking$PamBooking;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/Booking;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PamBooking extends Booking {
        public static final int $stable = 0;

        @NotNull
        public static final PamBooking INSTANCE = new PamBooking();

        @NotNull
        public static final Parcelable.Creator<PamBooking> CREATOR = new Creator();

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PamBooking> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PamBooking createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PamBooking.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PamBooking[] newArray(int i) {
                return new PamBooking[i];
            }
        }

        private PamBooking() {
            super(null);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    public /* synthetic */ Booking(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private Booking() {
    }
}
