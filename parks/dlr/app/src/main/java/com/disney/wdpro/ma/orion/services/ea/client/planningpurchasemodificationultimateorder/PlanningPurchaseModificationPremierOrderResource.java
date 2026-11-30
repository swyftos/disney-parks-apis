package com.disney.wdpro.ma.orion.services.ea.client.planningpurchasemodificationultimateorder;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningModifyOrderCheckoutResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningModifyOrderFulfillmentResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00042\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationultimateorder/PlanningPurchaseModificationPremierOrderResource;", "", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationultimateorder/ModifyPurchaseFulfillCheckoutPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyOrderFulfillmentResponse;", "modifyPurchaseFulfillCheckout", "(Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationultimateorder/ModifyPurchaseFulfillCheckoutPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationultimateorder/ModifyPurchaseInitializeCheckoutPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyOrderCheckoutResponse;", "modifyPurchaseInitializeCheckout", "(Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationultimateorder/ModifyPurchaseInitializeCheckoutPayload;)Lcom/disney/wdpro/httpclient/f0;", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PlanningPurchaseModificationPremierOrderResource {
    @NotNull
    f0<PlanningModifyOrderFulfillmentResponse> modifyPurchaseFulfillCheckout(@NotNull ModifyPurchaseFulfillCheckoutPayload request);

    @NotNull
    f0<PlanningModifyOrderCheckoutResponse> modifyPurchaseInitializeCheckout(@NotNull ModifyPurchaseInitializeCheckoutPayload request);
}
