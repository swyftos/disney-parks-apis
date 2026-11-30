package com.disney.wdpro.ma.orion.services.ea.client;

import com.disney.wdpro.ma.orion.services.ea.client.flex.FlexResource;
import com.disney.wdpro.ma.orion.services.ea.client.flexv2.FlexV2Resource;
import com.disney.wdpro.ma.orion.services.ea.client.general.GeneralResource;
import com.disney.wdpro.ma.orion.services.ea.client.genie.GenieResource;
import com.disney.wdpro.ma.orion.services.ea.client.geniev2.GenieV2Resource;
import com.disney.wdpro.ma.orion.services.ea.client.individuals.IndividualsResource;
import com.disney.wdpro.ma.orion.services.ea.client.individualsv2.IndividualsV2Resource;
import com.disney.wdpro.ma.orion.services.ea.client.ordersv2.OrdersV2Resource;
import com.disney.wdpro.ma.orion.services.ea.client.planningpurchasemodificationgll.PlanningPurchaseModificationGLLResource;
import com.disney.wdpro.ma.orion.services.ea.client.planningpurchasemodificationill.PlanningPurchaseModificationILLResource;
import com.disney.wdpro.ma.orion.services.ea.client.planningpurchasemodificationultimateorder.PlanningPurchaseModificationPremierOrderResource;
import com.disney.wdpro.ma.orion.services.ea.client.planningpurchaseorder.PlanningPurchaseOrderResource;
import com.disney.wdpro.ma.orion.services.ea.client.planningpurchaseultimateorder.PlanningPurchaseUltimateOrderResource;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0015H&J\b\u0010\u0016\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\u0019H&J\b\u0010\u001a\u001a\u00020\u001bH&¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "", "flexResource", "Lcom/disney/wdpro/ma/orion/services/ea/client/flex/FlexResource;", "flexV2Resource", "Lcom/disney/wdpro/ma/orion/services/ea/client/flexv2/FlexV2Resource;", "generalResource", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/GeneralResource;", "genieResource", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieResource;", "genieV2Resource", "Lcom/disney/wdpro/ma/orion/services/ea/client/geniev2/GenieV2Resource;", "individualsResource", "Lcom/disney/wdpro/ma/orion/services/ea/client/individuals/IndividualsResource;", "individualsV2Resource", "Lcom/disney/wdpro/ma/orion/services/ea/client/individualsv2/IndividualsV2Resource;", "ordersV2Resource", "Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/OrdersV2Resource;", "planningPurchaseModificationGLLResource", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationgll/PlanningPurchaseModificationGLLResource;", "planningPurchaseModificationILLResource", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationill/PlanningPurchaseModificationILLResource;", "planningPurchaseModificationPremierOrderResource", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchasemodificationultimateorder/PlanningPurchaseModificationPremierOrderResource;", "planningPurchaseOrderResource", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchaseorder/PlanningPurchaseOrderResource;", "planningPurchaseUltimateOrderResource", "Lcom/disney/wdpro/ma/orion/services/ea/client/planningpurchaseultimateorder/PlanningPurchaseUltimateOrderResource;", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionVASEaApiClient {
    @NotNull
    /* JADX INFO: renamed from: flexResource */
    FlexResource getFlexResource();

    @NotNull
    /* JADX INFO: renamed from: flexV2Resource */
    FlexV2Resource getFlexV2Resource();

    @NotNull
    /* JADX INFO: renamed from: generalResource */
    GeneralResource getGeneralResource();

    @NotNull
    /* JADX INFO: renamed from: genieResource */
    GenieResource getGenieResource();

    @NotNull
    /* JADX INFO: renamed from: genieV2Resource */
    GenieV2Resource getGenieV2Resource();

    @NotNull
    /* JADX INFO: renamed from: individualsResource */
    IndividualsResource getIndividualsResource();

    @NotNull
    /* JADX INFO: renamed from: individualsV2Resource */
    IndividualsV2Resource getIndividualsV2Resource();

    @NotNull
    /* JADX INFO: renamed from: ordersV2Resource */
    OrdersV2Resource getOrdersV2Resource();

    @NotNull
    /* JADX INFO: renamed from: planningPurchaseModificationGLLResource */
    PlanningPurchaseModificationGLLResource getPlanningPurchaseModificationGLLResource();

    @NotNull
    /* JADX INFO: renamed from: planningPurchaseModificationILLResource */
    PlanningPurchaseModificationILLResource getPlanningPurchaseModificationILLResource();

    @NotNull
    /* JADX INFO: renamed from: planningPurchaseModificationPremierOrderResource */
    PlanningPurchaseModificationPremierOrderResource getPlanningPurchaseModificationUltimateOrderResource();

    @NotNull
    /* JADX INFO: renamed from: planningPurchaseOrderResource */
    PlanningPurchaseOrderResource getPlanningPurchaseOrderResource();

    @NotNull
    /* JADX INFO: renamed from: planningPurchaseUltimateOrderResource */
    PlanningPurchaseUltimateOrderResource getPlanningPurchaseUltimateOrderResource();
}
