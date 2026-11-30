package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.eservices_ui.commons.checkout.CheckOutView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\nHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u000b\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006#"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionRequest;", "", CheckOutView.SCREEN_TITLE_RESERVATION_DETAILS, "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentReservationDetails;", "userProfile", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentUserProfile;", "guestDetails", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentGuestDetails;", "domain", "", "localTime", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentReservationDetails;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentUserProfile;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getReservationDetails", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentReservationDetails;", "getUserProfile", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentUserProfile;", "getGuestDetails", "()Ljava/util/List;", "getDomain", "()Ljava/lang/String;", "getLocalTime", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class PaymentSessionRequest {
    public static final int $stable = 8;

    @NotNull
    private final String domain;

    @NotNull
    private final List<PaymentGuestDetails> guestDetails;

    @NotNull
    private final String localTime;

    @NotNull
    private final PaymentReservationDetails reservationDetails;

    @NotNull
    private final PaymentUserProfile userProfile;

    /* JADX WARN: Multi-variable type inference failed */
    public PaymentSessionRequest(@NotNull PaymentReservationDetails paymentReservationDetails, @NotNull PaymentUserProfile paymentUserProfile, @NotNull List<? extends PaymentGuestDetails> list, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(paymentReservationDetails, CheckOutView.SCREEN_TITLE_RESERVATION_DETAILS);
        Intrinsics.checkNotNullParameter(paymentUserProfile, "userProfile");
        Intrinsics.checkNotNullParameter(list, "guestDetails");
        Intrinsics.checkNotNullParameter(str, "domain");
        Intrinsics.checkNotNullParameter(str2, "localTime");
        this.reservationDetails = paymentReservationDetails;
        this.userProfile = paymentUserProfile;
        this.guestDetails = list;
        this.domain = str;
        this.localTime = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentSessionRequest copy$default(PaymentSessionRequest paymentSessionRequest, PaymentReservationDetails paymentReservationDetails, PaymentUserProfile paymentUserProfile, List list, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            paymentReservationDetails = paymentSessionRequest.getReservationDetails();
        }
        if ((i & 2) != 0) {
            paymentUserProfile = paymentSessionRequest.getUserProfile();
        }
        if ((i & 4) != 0) {
            list = paymentSessionRequest.getGuestDetails();
        }
        if ((i & 8) != 0) {
            str = paymentSessionRequest.getDomain();
        }
        if ((i & 16) != 0) {
            str2 = paymentSessionRequest.getLocalTime();
        }
        String str3 = str2;
        List list2 = list;
        return paymentSessionRequest.copy(paymentReservationDetails, paymentUserProfile, list2, str, str3);
    }

    @NotNull
    public final PaymentReservationDetails component1() {
        return getReservationDetails();
    }

    @NotNull
    public final PaymentUserProfile component2() {
        return getUserProfile();
    }

    @NotNull
    public final List<PaymentGuestDetails> component3() {
        return getGuestDetails();
    }

    @NotNull
    public final String component4() {
        return getDomain();
    }

    @NotNull
    public final String component5() {
        return getLocalTime();
    }

    @NotNull
    public final PaymentSessionRequest copy(@NotNull PaymentReservationDetails reservationDetails, @NotNull PaymentUserProfile userProfile, @NotNull List<? extends PaymentGuestDetails> guestDetails, @NotNull String domain, @NotNull String localTime) {
        Intrinsics.checkNotNullParameter(reservationDetails, CheckOutView.SCREEN_TITLE_RESERVATION_DETAILS);
        Intrinsics.checkNotNullParameter(userProfile, "userProfile");
        Intrinsics.checkNotNullParameter(guestDetails, "guestDetails");
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(localTime, "localTime");
        return new PaymentSessionRequest(reservationDetails, userProfile, guestDetails, domain, localTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentSessionRequest)) {
            return false;
        }
        PaymentSessionRequest paymentSessionRequest = (PaymentSessionRequest) other;
        return Intrinsics.areEqual(getReservationDetails(), paymentSessionRequest.getReservationDetails()) && Intrinsics.areEqual(getUserProfile(), paymentSessionRequest.getUserProfile()) && Intrinsics.areEqual(getGuestDetails(), paymentSessionRequest.getGuestDetails()) && Intrinsics.areEqual(getDomain(), paymentSessionRequest.getDomain()) && Intrinsics.areEqual(getLocalTime(), paymentSessionRequest.getLocalTime());
    }

    @NotNull
    public String getDomain() {
        return this.domain;
    }

    @NotNull
    public List<PaymentGuestDetails> getGuestDetails() {
        return this.guestDetails;
    }

    @NotNull
    public String getLocalTime() {
        return this.localTime;
    }

    @NotNull
    public PaymentReservationDetails getReservationDetails() {
        return this.reservationDetails;
    }

    @NotNull
    public PaymentUserProfile getUserProfile() {
        return this.userProfile;
    }

    public int hashCode() {
        return (((((((getReservationDetails().hashCode() * 31) + getUserProfile().hashCode()) * 31) + getGuestDetails().hashCode()) * 31) + getDomain().hashCode()) * 31) + getLocalTime().hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentSessionRequest(reservationDetails=" + getReservationDetails() + ", userProfile=" + getUserProfile() + ", guestDetails=" + getGuestDetails() + ", domain=" + getDomain() + ", localTime=" + getLocalTime() + ")";
    }
}
