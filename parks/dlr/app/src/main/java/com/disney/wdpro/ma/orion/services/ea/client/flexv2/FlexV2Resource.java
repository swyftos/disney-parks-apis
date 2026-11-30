package com.disney.wdpro.ma.orion.services.ea.client.flexv2;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.orion.services.ea.models.response.BookingResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.IndividualOfferResponseV2;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00042\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/FlexV2Resource;", "", "Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/CreateFlexBookingV2Payload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/BookingResponse;", "createFlexBooking", "(Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/CreateFlexBookingV2Payload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/CreateFlexOfferPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/IndividualOfferResponseV2;", "createFlexOffer", "(Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/CreateFlexOfferPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/CreateModificationFlexBookingPayload;", "createModificationFlexBooking", "(Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/CreateModificationFlexBookingPayload;)Lcom/disney/wdpro/httpclient/f0;", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface FlexV2Resource {
    @NotNull
    f0<BookingResponse> createFlexBooking(@NotNull CreateFlexBookingV2Payload request);

    @NotNull
    f0<IndividualOfferResponseV2> createFlexOffer(@NotNull CreateFlexOfferPayload request);

    @NotNull
    f0<BookingResponse> createModificationFlexBooking(@NotNull CreateModificationFlexBookingPayload request);
}
