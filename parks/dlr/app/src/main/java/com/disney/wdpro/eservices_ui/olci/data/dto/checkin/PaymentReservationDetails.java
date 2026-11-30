package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JY\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0014\u0010\t\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006%"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentReservationDetails;", "", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "", "arrivalDate", "departureDate", "resortCode", "location", "requestedDate", "requestedTime", "requestedTimezone", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getReservationNumber", "()Ljava/lang/String;", "getArrivalDate", "getDepartureDate", "getResortCode", "getLocation", "getRequestedDate", "getRequestedTime", "getRequestedTimezone", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class PaymentReservationDetails {
    public static final int $stable = 0;

    @NotNull
    private final String arrivalDate;

    @NotNull
    private final String departureDate;

    @NotNull
    private final String location;

    @NotNull
    private final String requestedDate;

    @NotNull
    private final String requestedTime;

    @NotNull
    private final String requestedTimezone;

    @NotNull
    private final String reservationNumber;

    @NotNull
    private final String resortCode;

    public PaymentReservationDetails(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8) {
        Intrinsics.checkNotNullParameter(str, RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER);
        Intrinsics.checkNotNullParameter(str2, "arrivalDate");
        Intrinsics.checkNotNullParameter(str3, "departureDate");
        Intrinsics.checkNotNullParameter(str4, "resortCode");
        Intrinsics.checkNotNullParameter(str5, "location");
        Intrinsics.checkNotNullParameter(str6, "requestedDate");
        Intrinsics.checkNotNullParameter(str7, "requestedTime");
        Intrinsics.checkNotNullParameter(str8, "requestedTimezone");
        this.reservationNumber = str;
        this.arrivalDate = str2;
        this.departureDate = str3;
        this.resortCode = str4;
        this.location = str5;
        this.requestedDate = str6;
        this.requestedTime = str7;
        this.requestedTimezone = str8;
    }

    public static /* synthetic */ PaymentReservationDetails copy$default(PaymentReservationDetails paymentReservationDetails, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = paymentReservationDetails.getReservationNumber();
        }
        if ((i & 2) != 0) {
            str2 = paymentReservationDetails.getArrivalDate();
        }
        if ((i & 4) != 0) {
            str3 = paymentReservationDetails.getDepartureDate();
        }
        if ((i & 8) != 0) {
            str4 = paymentReservationDetails.getResortCode();
        }
        if ((i & 16) != 0) {
            str5 = paymentReservationDetails.getLocation();
        }
        if ((i & 32) != 0) {
            str6 = paymentReservationDetails.getRequestedDate();
        }
        if ((i & 64) != 0) {
            str7 = paymentReservationDetails.getRequestedTime();
        }
        if ((i & 128) != 0) {
            str8 = paymentReservationDetails.getRequestedTimezone();
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return paymentReservationDetails.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    @NotNull
    public final String component1() {
        return getReservationNumber();
    }

    @NotNull
    public final String component2() {
        return getArrivalDate();
    }

    @NotNull
    public final String component3() {
        return getDepartureDate();
    }

    @NotNull
    public final String component4() {
        return getResortCode();
    }

    @NotNull
    public final String component5() {
        return getLocation();
    }

    @NotNull
    public final String component6() {
        return getRequestedDate();
    }

    @NotNull
    public final String component7() {
        return getRequestedTime();
    }

    @NotNull
    public final String component8() {
        return getRequestedTimezone();
    }

    @NotNull
    public final PaymentReservationDetails copy(@NotNull String reservationNumber, @NotNull String arrivalDate, @NotNull String departureDate, @NotNull String resortCode, @NotNull String location, @NotNull String requestedDate, @NotNull String requestedTime, @NotNull String requestedTimezone) {
        Intrinsics.checkNotNullParameter(reservationNumber, RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER);
        Intrinsics.checkNotNullParameter(arrivalDate, "arrivalDate");
        Intrinsics.checkNotNullParameter(departureDate, "departureDate");
        Intrinsics.checkNotNullParameter(resortCode, "resortCode");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(requestedDate, "requestedDate");
        Intrinsics.checkNotNullParameter(requestedTime, "requestedTime");
        Intrinsics.checkNotNullParameter(requestedTimezone, "requestedTimezone");
        return new PaymentReservationDetails(reservationNumber, arrivalDate, departureDate, resortCode, location, requestedDate, requestedTime, requestedTimezone);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentReservationDetails)) {
            return false;
        }
        PaymentReservationDetails paymentReservationDetails = (PaymentReservationDetails) other;
        return Intrinsics.areEqual(getReservationNumber(), paymentReservationDetails.getReservationNumber()) && Intrinsics.areEqual(getArrivalDate(), paymentReservationDetails.getArrivalDate()) && Intrinsics.areEqual(getDepartureDate(), paymentReservationDetails.getDepartureDate()) && Intrinsics.areEqual(getResortCode(), paymentReservationDetails.getResortCode()) && Intrinsics.areEqual(getLocation(), paymentReservationDetails.getLocation()) && Intrinsics.areEqual(getRequestedDate(), paymentReservationDetails.getRequestedDate()) && Intrinsics.areEqual(getRequestedTime(), paymentReservationDetails.getRequestedTime()) && Intrinsics.areEqual(getRequestedTimezone(), paymentReservationDetails.getRequestedTimezone());
    }

    @NotNull
    public String getArrivalDate() {
        return this.arrivalDate;
    }

    @NotNull
    public String getDepartureDate() {
        return this.departureDate;
    }

    @NotNull
    public String getLocation() {
        return this.location;
    }

    @NotNull
    public String getRequestedDate() {
        return this.requestedDate;
    }

    @NotNull
    public String getRequestedTime() {
        return this.requestedTime;
    }

    @NotNull
    public String getRequestedTimezone() {
        return this.requestedTimezone;
    }

    @NotNull
    public String getReservationNumber() {
        return this.reservationNumber;
    }

    @NotNull
    public String getResortCode() {
        return this.resortCode;
    }

    public int hashCode() {
        return (((((((((((((getReservationNumber().hashCode() * 31) + getArrivalDate().hashCode()) * 31) + getDepartureDate().hashCode()) * 31) + getResortCode().hashCode()) * 31) + getLocation().hashCode()) * 31) + getRequestedDate().hashCode()) * 31) + getRequestedTime().hashCode()) * 31) + getRequestedTimezone().hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentReservationDetails(reservationNumber=" + getReservationNumber() + ", arrivalDate=" + getArrivalDate() + ", departureDate=" + getDepartureDate() + ", resortCode=" + getResortCode() + ", location=" + getLocation() + ", requestedDate=" + getRequestedDate() + ", requestedTime=" + getRequestedTime() + ", requestedTimezone=" + getRequestedTimezone() + ")";
    }
}
