package com.disney.wdpro.ma.orion.services.ea.client.planningpurchasemodificationultimateorder;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningModifyOrderCheckoutResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningModifyOrderFulfillmentResponse;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationultimateorder/PlanningPurchaseModificationPremierOrderResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationultimateorder/PlanningPurchaseModificationPremierOrderResource;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationultimateorder/ModifyPurchaseFulfillCheckoutPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyOrderFulfillmentResponse;", "modifyPurchaseFulfillCheckout", "(Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationultimateorder/ModifyPurchaseFulfillCheckoutPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationultimateorder/ModifyPurchaseInitializeCheckoutPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyOrderCheckoutResponse;", "modifyPurchaseInitializeCheckout", "(Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationultimateorder/ModifyPurchaseInitializeCheckoutPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationultimateorder/ModifyPurchaseFulfillCheckoutController;", "modifyPurchaseFulfillCheckoutController", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationultimateorder/ModifyPurchaseFulfillCheckoutController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationultimateorder/ModifyPurchaseInitializeCheckoutController;", "modifyPurchaseInitializeCheckoutController", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationultimateorder/ModifyPurchaseInitializeCheckoutController;", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PlanningPurchaseModificationPremierOrderResourceImpl implements PlanningPurchaseModificationPremierOrderResource {

    @NotNull
    private final ModifyPurchaseFulfillCheckoutController modifyPurchaseFulfillCheckoutController;

    @NotNull
    private final ModifyPurchaseInitializeCheckoutController modifyPurchaseInitializeCheckoutController;

    public PlanningPurchaseModificationPremierOrderResourceImpl(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.modifyPurchaseFulfillCheckoutController = new ModifyPurchaseFulfillCheckoutController(controllerConfiguration.withAkamaiHeaders());
        this.modifyPurchaseInitializeCheckoutController = new ModifyPurchaseInitializeCheckoutController(controllerConfiguration.withAkamaiHeaders());
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.planningpurchasemodificationultimateorder.PlanningPurchaseModificationPremierOrderResource
    @NotNull
    public f0<PlanningModifyOrderFulfillmentResponse> modifyPurchaseFulfillCheckout(@NotNull ModifyPurchaseFulfillCheckoutPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.modifyPurchaseFulfillCheckoutController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.planningpurchasemodificationultimateorder.PlanningPurchaseModificationPremierOrderResource
    @NotNull
    public f0<PlanningModifyOrderCheckoutResponse> modifyPurchaseInitializeCheckout(@NotNull ModifyPurchaseInitializeCheckoutPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.modifyPurchaseInitializeCheckoutController.execute(request);
    }
}
