package com.disney.wdpro.ma.orion.services.ea.client.genie;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.orion.services.ea.models.response.EligibleDatesResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.GuestResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.ProductResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.ProductsResponse;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\b2\u0006\u0010\u0007\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\b2\u0006\u0010\u0007\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieResource;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/CreateGeniePlusOrderPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderResponse;", "createGeniePlusOrder", "(Lcom/disney/wdpro/ma/orion/services/ea/client/genie/CreateGeniePlusOrderPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieGetGuestsPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestResponse;", "getGuestsV1", "(Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieGetGuestsPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductDetailsPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductResponse;", "getProductDetails", "(Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductDetailsPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductsAvailabilityPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductsResponse;", "getProductsAvailability", "(Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductsAvailabilityPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductsEligibleDatesPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/EligibleDatesResponse;", "getProductsEligibleDates", "(Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductsEligibleDatesPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/CreateGeniePlusOrderController;", "createGeniePlusOrderController", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/CreateGeniePlusOrderController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieGetGuestsController;", "genieGetGuestsController", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieGetGuestsController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductDetailsController;", "getProductDetailsController", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductDetailsController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductsAvailabilityController;", "getProductsAvailabilityController", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductsAvailabilityController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductsEligibleDatesController;", "getProductsEligibleDatesController", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductsEligibleDatesController;", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GenieResourceImpl implements GenieResource {

    @NotNull
    private final CreateGeniePlusOrderController createGeniePlusOrderController;

    @NotNull
    private final GenieGetGuestsController genieGetGuestsController;

    @NotNull
    private final GetProductDetailsController getProductDetailsController;

    @NotNull
    private final GetProductsAvailabilityController getProductsAvailabilityController;

    @NotNull
    private final GetProductsEligibleDatesController getProductsEligibleDatesController;

    public GenieResourceImpl(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.createGeniePlusOrderController = new CreateGeniePlusOrderController(controllerConfiguration.withAkamaiHeaders());
        this.genieGetGuestsController = new GenieGetGuestsController(controllerConfiguration.withAkamaiHeaders());
        this.getProductDetailsController = new GetProductDetailsController(controllerConfiguration.withAkamaiHeaders());
        this.getProductsAvailabilityController = new GetProductsAvailabilityController(controllerConfiguration.withAkamaiHeaders());
        this.getProductsEligibleDatesController = new GetProductsEligibleDatesController(controllerConfiguration.withAkamaiHeaders());
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.genie.GenieResource
    @NotNull
    public f0<OrderResponse> createGeniePlusOrder(@NotNull CreateGeniePlusOrderPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.createGeniePlusOrderController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.genie.GenieResource
    @NotNull
    public f0<GuestResponse> getGuestsV1(@NotNull GenieGetGuestsPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.genieGetGuestsController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.genie.GenieResource
    @NotNull
    public f0<ProductResponse> getProductDetails(@NotNull GetProductDetailsPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getProductDetailsController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.genie.GenieResource
    @NotNull
    public f0<ProductsResponse> getProductsAvailability(@NotNull GetProductsAvailabilityPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getProductsAvailabilityController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.genie.GenieResource
    @NotNull
    public f0<EligibleDatesResponse> getProductsEligibleDates(@NotNull GetProductsEligibleDatesPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getProductsEligibleDatesController.execute(request);
    }
}
