package com.disney.wdpro.ma.orion.services.ea.client.flexv2;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.orion.services.ea.models.response.BookingResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.IndividualOfferResponseV2;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/FlexV2ResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/FlexV2Resource;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/CreateFlexBookingV2Payload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/BookingResponse;", "createFlexBooking", "(Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/CreateFlexBookingV2Payload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/CreateFlexOfferPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/IndividualOfferResponseV2;", "createFlexOffer", "(Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/CreateFlexOfferPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/CreateModificationFlexBookingPayload;", "createModificationFlexBooking", "(Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/CreateModificationFlexBookingPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/CreateFlexBookingV2Controller;", "createFlexBookingV2Controller", "Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/CreateFlexBookingV2Controller;", "Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/CreateFlexOfferV2Controller;", "createFlexOfferV2Controller", "Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/CreateFlexOfferV2Controller;", "Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/CreateModificationFlexBookingV2Controller;", "createModificationFlexBookingV2Controller", "Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/CreateModificationFlexBookingV2Controller;", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FlexV2ResourceImpl implements FlexV2Resource {

    @NotNull
    private final CreateFlexBookingV2Controller createFlexBookingV2Controller;

    @NotNull
    private final CreateFlexOfferV2Controller createFlexOfferV2Controller;

    @NotNull
    private final CreateModificationFlexBookingV2Controller createModificationFlexBookingV2Controller;

    public FlexV2ResourceImpl(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.createFlexBookingV2Controller = new CreateFlexBookingV2Controller(controllerConfiguration.withAkamaiHeaders());
        this.createFlexOfferV2Controller = new CreateFlexOfferV2Controller(controllerConfiguration.withAkamaiHeaders());
        this.createModificationFlexBookingV2Controller = new CreateModificationFlexBookingV2Controller(controllerConfiguration.withAkamaiHeaders());
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.flexv2.FlexV2Resource
    @NotNull
    public f0<BookingResponse> createFlexBooking(@NotNull CreateFlexBookingV2Payload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.createFlexBookingV2Controller.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.flexv2.FlexV2Resource
    @NotNull
    public f0<IndividualOfferResponseV2> createFlexOffer(@NotNull CreateFlexOfferPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.createFlexOfferV2Controller.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.flexv2.FlexV2Resource
    @NotNull
    public f0<BookingResponse> createModificationFlexBooking(@NotNull CreateModificationFlexBookingPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.createModificationFlexBookingV2Controller.execute(request);
    }
}
