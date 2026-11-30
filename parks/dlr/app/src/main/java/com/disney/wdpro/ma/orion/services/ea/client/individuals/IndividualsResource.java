package com.disney.wdpro.ma.orion.services.ea.client.individuals;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.orion.services.ea.models.response.AvailableTimesResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.BookingResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.GuestEligibilityResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.ModificationAvailableTimesResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.ModificationOfferResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderResponse;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00042\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00042\u0006\u0010\u0003\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00042\u0006\u0010\u0003\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00042\u0006\u0010\u0003\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00042\u0006\u0010\u0003\u001a\u00020\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00042\u0006\u0010\u0003\u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u00042\u0006\u0010\u0003\u001a\u00020\"H&¢\u0006\u0004\b$\u0010%¨\u0006&À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/IndividualsResource;", "", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateIndividualBookingPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/BookingResponse;", "createIndividualBooking", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateIndividualBookingPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateIndividualOrderPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderResponse;", "createIndividualOrder", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateIndividualOrderPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateModificationIndividualBookingPayload;", "createModificationIndividualBooking", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateModificationIndividualBookingPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateModificationIndividualOfferPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModificationOfferResponse;", "createModificationIndividualOffer", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateModificationIndividualOfferPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/DeleteIndividualOfferPayload;", "", "deleteIndividualOffer", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/DeleteIndividualOfferPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualAvailableTimesPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/AvailableTimesResponse;", "getIndividualAvailableTimes", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualAvailableTimesPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualModificationTimeSelectionEligibilityPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestEligibilityResponse;", "getIndividualModificationTimeSelectionEligibility", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualModificationTimeSelectionEligibilityPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualTimeSelectionEligibilityPayload;", "getIndividualTimeSelectionEligibility", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualTimeSelectionEligibilityPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetModificationIndividualAvailableTimesPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModificationAvailableTimesResponse;", "getModificationIndividualAvailableTimes", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetModificationIndividualAvailableTimesPayload;)Lcom/disney/wdpro/httpclient/f0;", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface IndividualsResource {
    @NotNull
    f0<BookingResponse> createIndividualBooking(@NotNull CreateIndividualBookingPayload request);

    @NotNull
    f0<OrderResponse> createIndividualOrder(@NotNull CreateIndividualOrderPayload request);

    @NotNull
    f0<BookingResponse> createModificationIndividualBooking(@NotNull CreateModificationIndividualBookingPayload request);

    @NotNull
    f0<ModificationOfferResponse> createModificationIndividualOffer(@NotNull CreateModificationIndividualOfferPayload request);

    @NotNull
    f0<Unit> deleteIndividualOffer(@NotNull DeleteIndividualOfferPayload request);

    @NotNull
    f0<AvailableTimesResponse> getIndividualAvailableTimes(@NotNull GetIndividualAvailableTimesPayload request);

    @NotNull
    f0<GuestEligibilityResponse> getIndividualModificationTimeSelectionEligibility(@NotNull GetIndividualModificationTimeSelectionEligibilityPayload request);

    @NotNull
    f0<GuestEligibilityResponse> getIndividualTimeSelectionEligibility(@NotNull GetIndividualTimeSelectionEligibilityPayload request);

    @NotNull
    f0<ModificationAvailableTimesResponse> getModificationIndividualAvailableTimes(@NotNull GetModificationIndividualAvailableTimesPayload request);
}
