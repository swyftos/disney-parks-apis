package com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.v2;

import com.disney.wdpro.ma.orion.domain.repositories.booking.OrionSimplifiedPaymentSession;
import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.OrionGenieBookingInformation;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.geniev2.CreateGeniePlusBookingPayload;
import com.disney.wdpro.ma.orion.services.ea.models.CreateGeniePlusBookingRequestBody;
import com.disney.wdpro.ma.orion.services.ea.models.response.GeniePlusBooking;
import com.disney.wdpro.ma.orion.services.ea.models.response.GeniePlusBookingResponse;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/v2/OrionGeniePlusV2BookingRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/v2/OrionGeniePlusV2BookingRepository;", "clientVASEaApiClient", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;)V", "createGeniePlusBooking", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/OrionGenieBookingInformation;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", EADetailsManagerImpl.ORDER_ID, "", "paymentSession", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/OrionSimplifiedPaymentSession;", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/booking/OrionSimplifiedPaymentSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusV2BookingRepositoryImpl implements OrionGeniePlusV2BookingRepository {

    @NotNull
    private final OrionVASEaApiClient clientVASEaApiClient;

    @Inject
    public OrionGeniePlusV2BookingRepositoryImpl(@NotNull OrionVASEaApiClient orionVASEaApiClient) {
        Intrinsics.checkNotNullParameter(orionVASEaApiClient, "clientVASEaApiClient");
        this.clientVASEaApiClient = orionVASEaApiClient;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.v2.OrionGeniePlusV2BookingRepository
    @Nullable
    public Object createGeniePlusBooking(@NotNull String str, @NotNull OrionSimplifiedPaymentSession orionSimplifiedPaymentSession, @NotNull Continuation<? super Result<OrionGenieBookingInformation>> continuation) throws NoWhenBranchMatchedException {
        try {
            Result.Success result = ResultKt.toResult(this.clientVASEaApiClient.genieV2Resource().createGeniePlusBooking(new CreateGeniePlusBookingPayload(new CreateGeniePlusBookingRequestBody(str, orionSimplifiedPaymentSession.getClientId(), orionSimplifiedPaymentSession.getSessionToken()))));
            if (!(result instanceof Result.Success)) {
                if (result instanceof Result.Failure) {
                    return result;
                }
                throw new NoWhenBranchMatchedException();
            }
            GeniePlusBooking booking = ((GeniePlusBookingResponse) result.getData()).getBooking();
            if (booking == null) {
                throw new IllegalArgumentException("Missing fields in the response");
            }
            String orderId = booking.getOrderId();
            if (orderId != null) {
                return new Result.Success(new OrionGenieBookingInformation(orderId, booking.getNavigationParkId()));
            }
            throw new IllegalArgumentException("Missing fields in the response");
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
