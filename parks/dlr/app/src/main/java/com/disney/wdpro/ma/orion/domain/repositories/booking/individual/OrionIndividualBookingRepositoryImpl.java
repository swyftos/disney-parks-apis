package com.disney.wdpro.ma.orion.domain.repositories.booking.individual;

import com.disney.wdpro.ma.orion.domain.repositories.booking.OrionSimplifiedPaymentSession;
import com.disney.wdpro.ma.orion.services.ea.client.individuals.CreateIndividualBookingPayload;
import com.disney.wdpro.ma.orion.services.ea.client.individuals.IndividualsResource;
import com.disney.wdpro.ma.orion.services.ea.models.CreateIndividualBookingRequestBody;
import com.disney.wdpro.ma.orion.services.ea.models.response.BookingResponse;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J6\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingRepository;", "individualsResource", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/IndividualsResource;", "mapBookingInformation", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionBookingInformationFromResponseMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/IndividualsResource;Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionBookingInformationFromResponseMapper;)V", "createIndividualBooking", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/individual/OrionIndividualBookingInformation;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "basketId", "", EADetailsManagerImpl.ORDER_ID, "paymentSession", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/OrionSimplifiedPaymentSession;", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/booking/OrionSimplifiedPaymentSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionIndividualBookingRepositoryImpl implements OrionIndividualBookingRepository {

    @NotNull
    private final IndividualsResource individualsResource;

    @NotNull
    private final OrionBookingInformationFromResponseMapper mapBookingInformation;

    @Inject
    public OrionIndividualBookingRepositoryImpl(@NotNull IndividualsResource individualsResource, @NotNull OrionBookingInformationFromResponseMapper orionBookingInformationFromResponseMapper) {
        Intrinsics.checkNotNullParameter(individualsResource, "individualsResource");
        Intrinsics.checkNotNullParameter(orionBookingInformationFromResponseMapper, "mapBookingInformation");
        this.individualsResource = individualsResource;
        this.mapBookingInformation = orionBookingInformationFromResponseMapper;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.domain.repositories.booking.individual.OrionIndividualBookingRepository
    @Nullable
    public Object createIndividualBooking(@NotNull String str, @NotNull String str2, @NotNull OrionSimplifiedPaymentSession orionSimplifiedPaymentSession, @NotNull Continuation<? super Result<OrionIndividualBookingInformation>> continuation) throws NoWhenBranchMatchedException {
        try {
            Result.Success result = ResultKt.toResult(this.individualsResource.createIndividualBooking(new CreateIndividualBookingPayload(new CreateIndividualBookingRequestBody(str, str2, orionSimplifiedPaymentSession.getClientId(), orionSimplifiedPaymentSession.getSessionToken()))));
            if (result instanceof Result.Success) {
                OrionIndividualBookingInformation orionIndividualBookingInformationInvoke = this.mapBookingInformation.invoke((BookingResponse) result.getData());
                return orionIndividualBookingInformationInvoke != null ? new Result.Success(orionIndividualBookingInformationInvoke) : new Result.Failure(new IllegalArgumentException("Missing fields in the response"));
            }
            if (result instanceof Result.Failure) {
                return result;
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
