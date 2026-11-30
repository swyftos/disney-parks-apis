package com.disney.wdpro.eservices_ui.olci.manager;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionDetailsResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionRequest;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.post.GuestCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.service.PaymentSessionApiClient;
import com.disney.wdpro.eservices_ui.olci.data.service.RoomCheckInApiClient;
import java.io.IOException;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t4.g;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\"\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManagerImpl;", "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager;", "roomCheckInApiClient", "Lcom/disney/wdpro/eservices_ui/olci/data/service/RoomCheckInApiClient;", "paymentSessionApiClient", "Lcom/disney/wdpro/eservices_ui/olci/data/service/PaymentSessionApiClient;", "profileUserInfoManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "context", "Landroid/content/Context;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/service/RoomCheckInApiClient;Lcom/disney/wdpro/eservices_ui/olci/data/service/PaymentSessionApiClient;Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Landroid/content/Context;)V", "getCheckInData", "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager$CheckInEvent;", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "", "checkInSourceProcess", "postCheckInData", "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager$PostCheckInEvent;", "guestCheckInDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/GuestCheckInDetails;", "byPassCardAuth", "", "establishPaymentSession", "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager$PaymentSessionEvent;", "request", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionRequest;", "retrievePaymentSessionDetails", "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager$PaymentSessionDetailsEvent;", "sessionToken", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInManagerImpl implements CheckInManager {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final PaymentSessionApiClient paymentSessionApiClient;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    @NotNull
    private final RoomCheckInApiClient roomCheckInApiClient;

    @Inject
    public CheckInManagerImpl(@NotNull RoomCheckInApiClient roomCheckInApiClient, @NotNull PaymentSessionApiClient paymentSessionApiClient, @NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(roomCheckInApiClient, "roomCheckInApiClient");
        Intrinsics.checkNotNullParameter(paymentSessionApiClient, "paymentSessionApiClient");
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(context, "context");
        this.roomCheckInApiClient = roomCheckInApiClient;
        this.paymentSessionApiClient = paymentSessionApiClient;
        this.profileUserInfoManager = profileUserInfoManager;
        this.context = context;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.manager.CheckInManager
    @NotNull
    public CheckInManager.PaymentSessionEvent establishPaymentSession(@Nullable PaymentSessionRequest request) {
        CheckInManager.PaymentSessionEvent paymentSessionEvent = new CheckInManager.PaymentSessionEvent();
        try {
            String authToken = this.profileUserInfoManager.getAuthToken();
            if (authToken == null || authToken.length() == 0) {
                throw new IllegalArgumentException("oAuth token cannot be null or empty");
            }
            this.paymentSessionApiClient.establishPaymentSession(this.profileUserInfoManager.getSwid(), request);
            paymentSessionEvent.setResult(new PaymentSessionResponse(null, null, null, 7, null));
            return paymentSessionEvent;
        } catch (IOException e) {
            paymentSessionEvent.setException(e);
            return paymentSessionEvent;
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.manager.CheckInManager
    @NotNull
    public CheckInManager.CheckInEvent getCheckInData(@NotNull String reservationNumber, @NotNull String checkInSourceProcess) {
        String country;
        Intrinsics.checkNotNullParameter(reservationNumber, RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER);
        Intrinsics.checkNotNullParameter(checkInSourceProcess, "checkInSourceProcess");
        CheckInManager.CheckInEvent checkInEvent = new CheckInManager.CheckInEvent();
        if (reservationNumber.length() > 0) {
            try {
                Locale localeC = g.a(this.context.getResources().getConfiguration()).c(0);
                if (localeC != null) {
                    localeC.getLanguage();
                }
                if (localeC != null && (country = localeC.getCountry()) != null) {
                    Intrinsics.checkNotNullExpressionValue(country.toLowerCase(Locale.ROOT), "toLowerCase(...)");
                }
                return checkInEvent;
            } catch (Exception e) {
                checkInEvent.setException(e);
            }
        }
        return checkInEvent;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.manager.CheckInManager
    @NotNull
    public CheckInManager.PostCheckInEvent postCheckInData(@Nullable GuestCheckInDetails guestCheckInDetails, @NotNull String checkInSourceProcess, boolean byPassCardAuth) {
        Intrinsics.checkNotNullParameter(checkInSourceProcess, "checkInSourceProcess");
        CheckInManager.PostCheckInEvent postCheckInEvent = new CheckInManager.PostCheckInEvent();
        try {
            this.roomCheckInApiClient.postRoomCheckInDetails(this.profileUserInfoManager.getSwid(), guestCheckInDetails, checkInSourceProcess, byPassCardAuth);
            postCheckInEvent.setResult(true);
            return postCheckInEvent;
        } catch (IOException e) {
            postCheckInEvent.setException(e);
            return postCheckInEvent;
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.manager.CheckInManager
    @NotNull
    public CheckInManager.PaymentSessionDetailsEvent retrievePaymentSessionDetails(@NotNull String sessionToken) {
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        CheckInManager.PaymentSessionDetailsEvent paymentSessionDetailsEvent = new CheckInManager.PaymentSessionDetailsEvent();
        try {
            paymentSessionDetailsEvent.setResult(new PaymentSessionDetailsResponse(null, null, 3, null));
            return paymentSessionDetailsEvent;
        } catch (IOException e) {
            paymentSessionDetailsEvent.setException(e);
            return paymentSessionDetailsEvent;
        }
    }
}
