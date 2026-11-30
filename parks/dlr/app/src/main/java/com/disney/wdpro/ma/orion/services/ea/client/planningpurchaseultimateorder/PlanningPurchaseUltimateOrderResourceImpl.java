package com.disney.wdpro.ma.orion.services.ea.client.planningpurchaseultimateorder;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningCheckoutResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningOrderFulfillmentResponse;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchaseultimateorder/PlanningPurchaseUltimateOrderResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchaseultimateorder/PlanningPurchaseUltimateOrderResource;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchaseultimateorder/FulfillCheckoutPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderFulfillmentResponse;", "fulfillCheckout", "(Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchaseultimateorder/FulfillCheckoutPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchaseultimateorder/InitializeCheckoutPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningCheckoutResponse;", "initializeCheckout", "(Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchaseultimateorder/InitializeCheckoutPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchaseultimateorder/PlanningFulfillCheckoutController;", "planningFulfillCheckoutController", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchaseultimateorder/PlanningFulfillCheckoutController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchaseultimateorder/PlanningInitializeCheckoutController;", "planningInitializeCheckoutController", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchaseultimateorder/PlanningInitializeCheckoutController;", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PlanningPurchaseUltimateOrderResourceImpl implements PlanningPurchaseUltimateOrderResource {

    @NotNull
    private final PlanningFulfillCheckoutController planningFulfillCheckoutController;

    @NotNull
    private final PlanningInitializeCheckoutController planningInitializeCheckoutController;

    public PlanningPurchaseUltimateOrderResourceImpl(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.planningFulfillCheckoutController = new PlanningFulfillCheckoutController(controllerConfiguration.withAkamaiHeaders());
        this.planningInitializeCheckoutController = new PlanningInitializeCheckoutController(controllerConfiguration.withAkamaiHeaders());
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.planningpurchaseultimateorder.PlanningPurchaseUltimateOrderResource
    @NotNull
    public f0<PlanningOrderFulfillmentResponse> fulfillCheckout(@NotNull FulfillCheckoutPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.planningFulfillCheckoutController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.planningpurchaseultimateorder.PlanningPurchaseUltimateOrderResource
    @NotNull
    public f0<PlanningCheckoutResponse> initializeCheckout(@NotNull InitializeCheckoutPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.planningInitializeCheckoutController.execute(request);
    }
}
