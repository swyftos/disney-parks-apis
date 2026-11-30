package com.disney.wdpro.ma.orion.services.ea.client.individuals;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.orion.services.ea.models.response.AvailableTimesResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.BookingResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.GuestEligibilityResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.ModificationAvailableTimesResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.ModificationOfferResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderResponse;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\b2\u0006\u0010\u0007\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\b2\u0006\u0010\u0007\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\b2\u0006\u0010\u0007\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\b2\u0006\u0010\u0007\u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\b2\u0006\u0010\u0007\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\b2\u0006\u0010\u0007\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006E"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/IndividualsResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/IndividualsResource;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateIndividualBookingPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/BookingResponse;", "createIndividualBooking", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateIndividualBookingPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateIndividualOrderPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderResponse;", "createIndividualOrder", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateIndividualOrderPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateModificationIndividualBookingPayload;", "createModificationIndividualBooking", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateModificationIndividualBookingPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateModificationIndividualOfferPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModificationOfferResponse;", "createModificationIndividualOffer", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateModificationIndividualOfferPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/DeleteIndividualOfferPayload;", "", "deleteIndividualOffer", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/DeleteIndividualOfferPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualAvailableTimesPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/AvailableTimesResponse;", "getIndividualAvailableTimes", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualAvailableTimesPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualModificationTimeSelectionEligibilityPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestEligibilityResponse;", "getIndividualModificationTimeSelectionEligibility", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualModificationTimeSelectionEligibilityPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualTimeSelectionEligibilityPayload;", "getIndividualTimeSelectionEligibility", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualTimeSelectionEligibilityPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetModificationIndividualAvailableTimesPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ModificationAvailableTimesResponse;", "getModificationIndividualAvailableTimes", "(Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetModificationIndividualAvailableTimesPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateIndividualBookingController;", "createIndividualBookingController", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateIndividualBookingController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateIndividualOrderController;", "createIndividualOrderController", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateIndividualOrderController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateModificationIndividualBookingController;", "createModificationIndividualBookingController", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateModificationIndividualBookingController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateModificationIndividualOfferController;", "createModificationIndividualOfferController", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/CreateModificationIndividualOfferController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/DeleteIndividualOfferController;", "deleteIndividualOfferController", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/DeleteIndividualOfferController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualAvailableTimesController;", "getIndividualAvailableTimesController", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualAvailableTimesController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualModificationTimeSelectionEligibilityController;", "getIndividualModificationTimeSelectionEligibilityController", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualModificationTimeSelectionEligibilityController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualTimeSelectionEligibilityController;", "getIndividualTimeSelectionEligibilityController", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetIndividualTimeSelectionEligibilityController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetModificationIndividualAvailableTimesController;", "getModificationIndividualAvailableTimesController", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/GetModificationIndividualAvailableTimesController;", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IndividualsResourceImpl implements IndividualsResource {

    @NotNull
    private final CreateIndividualBookingController createIndividualBookingController;

    @NotNull
    private final CreateIndividualOrderController createIndividualOrderController;

    @NotNull
    private final CreateModificationIndividualBookingController createModificationIndividualBookingController;

    @NotNull
    private final CreateModificationIndividualOfferController createModificationIndividualOfferController;

    @NotNull
    private final DeleteIndividualOfferController deleteIndividualOfferController;

    @NotNull
    private final GetIndividualAvailableTimesController getIndividualAvailableTimesController;

    @NotNull
    private final GetIndividualModificationTimeSelectionEligibilityController getIndividualModificationTimeSelectionEligibilityController;

    @NotNull
    private final GetIndividualTimeSelectionEligibilityController getIndividualTimeSelectionEligibilityController;

    @NotNull
    private final GetModificationIndividualAvailableTimesController getModificationIndividualAvailableTimesController;

    public IndividualsResourceImpl(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.createIndividualBookingController = new CreateIndividualBookingController(controllerConfiguration.withAkamaiHeaders());
        this.createIndividualOrderController = new CreateIndividualOrderController(controllerConfiguration.withAkamaiHeaders());
        this.createModificationIndividualBookingController = new CreateModificationIndividualBookingController(controllerConfiguration.withAkamaiHeaders());
        this.createModificationIndividualOfferController = new CreateModificationIndividualOfferController(controllerConfiguration.withAkamaiHeaders());
        this.deleteIndividualOfferController = new DeleteIndividualOfferController(controllerConfiguration.withAkamaiHeaders());
        this.getIndividualAvailableTimesController = new GetIndividualAvailableTimesController(controllerConfiguration.withAkamaiHeaders());
        this.getIndividualModificationTimeSelectionEligibilityController = new GetIndividualModificationTimeSelectionEligibilityController(controllerConfiguration);
        this.getIndividualTimeSelectionEligibilityController = new GetIndividualTimeSelectionEligibilityController(controllerConfiguration.withAkamaiHeaders());
        this.getModificationIndividualAvailableTimesController = new GetModificationIndividualAvailableTimesController(controllerConfiguration.withAkamaiHeaders());
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.individuals.IndividualsResource
    @NotNull
    public f0<BookingResponse> createIndividualBooking(@NotNull CreateIndividualBookingPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.createIndividualBookingController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.individuals.IndividualsResource
    @NotNull
    public f0<OrderResponse> createIndividualOrder(@NotNull CreateIndividualOrderPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.createIndividualOrderController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.individuals.IndividualsResource
    @NotNull
    public f0<BookingResponse> createModificationIndividualBooking(@NotNull CreateModificationIndividualBookingPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.createModificationIndividualBookingController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.individuals.IndividualsResource
    @NotNull
    public f0<ModificationOfferResponse> createModificationIndividualOffer(@NotNull CreateModificationIndividualOfferPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.createModificationIndividualOfferController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.individuals.IndividualsResource
    @NotNull
    public f0<Unit> deleteIndividualOffer(@NotNull DeleteIndividualOfferPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.deleteIndividualOfferController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.individuals.IndividualsResource
    @NotNull
    public f0<AvailableTimesResponse> getIndividualAvailableTimes(@NotNull GetIndividualAvailableTimesPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getIndividualAvailableTimesController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.individuals.IndividualsResource
    @NotNull
    public f0<GuestEligibilityResponse> getIndividualModificationTimeSelectionEligibility(@NotNull GetIndividualModificationTimeSelectionEligibilityPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getIndividualModificationTimeSelectionEligibilityController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.individuals.IndividualsResource
    @NotNull
    public f0<GuestEligibilityResponse> getIndividualTimeSelectionEligibility(@NotNull GetIndividualTimeSelectionEligibilityPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getIndividualTimeSelectionEligibilityController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.individuals.IndividualsResource
    @NotNull
    public f0<ModificationAvailableTimesResponse> getModificationIndividualAvailableTimes(@NotNull GetModificationIndividualAvailableTimesPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getModificationIndividualAvailableTimesController.execute(request);
    }
}
