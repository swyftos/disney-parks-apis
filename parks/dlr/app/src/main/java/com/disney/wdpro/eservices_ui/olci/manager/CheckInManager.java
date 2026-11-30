package com.disney.wdpro.eservices_ui.olci.manager;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionDetailsResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionRequest;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.post.GuestCheckInDetails;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0004\u0014\u0015\u0016\u0017J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H'J$\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH'J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H'J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005H'¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager;", "", "getCheckInData", "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager$CheckInEvent;", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "", "checkInSourceProcess", "postCheckInData", "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager$PostCheckInEvent;", "guestCheckInDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails;", "byPassCardAuth", "", "establishPaymentSession", "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager$PaymentSessionEvent;", "request", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionRequest;", "retrievePaymentSessionDetails", "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager$PaymentSessionDetailsEvent;", "sessionToken", "CheckInEvent", "PostCheckInEvent", "PaymentSessionEvent", "PaymentSessionDetailsEvent", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CheckInManager {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager$CheckInEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/RoomCheckInDetails;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class CheckInEvent extends t<RoomCheckInDetails> {
        public static final int $stable = 8;
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager$PaymentSessionDetailsEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionDetailsResponse;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class PaymentSessionDetailsEvent extends t<PaymentSessionDetailsResponse> {
        public static final int $stable = 8;
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager$PaymentSessionEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionResponse;", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class PaymentSessionEvent extends t<PaymentSessionResponse> {
        public static final int $stable = 8;
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager$PostCheckInEvent;", "Lcom/disney/wdpro/commons/t;", "", "<init>", "()V", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class PostCheckInEvent extends t {
        public static final int $stable = 8;
    }

    @UIEvent
    @NotNull
    PaymentSessionEvent establishPaymentSession(@Nullable PaymentSessionRequest request);

    @UIEvent
    @NotNull
    CheckInEvent getCheckInData(@NotNull String reservationNumber, @NotNull String checkInSourceProcess);

    @UIEvent
    @Nullable
    PostCheckInEvent postCheckInData(@Nullable GuestCheckInDetails guestCheckInDetails, @NotNull String checkInSourceProcess, boolean byPassCardAuth);

    @UIEvent
    @NotNull
    PaymentSessionDetailsEvent retrievePaymentSessionDetails(@NotNull String sessionToken);
}
