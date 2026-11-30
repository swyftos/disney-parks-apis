package com.disney.wdpro.ma.orion.services.tipboard.client;

import com.disney.wdpro.ma.orion.services.tipboard.client.availability.AvailabilityResource;
import com.disney.wdpro.ma.orion.services.tipboard.client.availabilityv2.AvailabilityV2Resource;
import com.disney.wdpro.ma.orion.services.tipboard.client.planningavailability.PlanningAvailabilityResource;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/client/OrionVASTipBoardApiClient;", "", "availabilityResource", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availability/AvailabilityResource;", "availabilityV2Resource", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/availabilityv2/AvailabilityV2Resource;", "planningAvailabilityResource", "Lcom/disney/wdpro/ma/orion/services/tipboard/client/planningavailability/PlanningAvailabilityResource;", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionVASTipBoardApiClient {
    @NotNull
    /* JADX INFO: renamed from: availabilityResource */
    AvailabilityResource getAvailabilityResource();

    @NotNull
    /* JADX INFO: renamed from: availabilityV2Resource */
    AvailabilityV2Resource getAvailabilityV2Resource();

    @NotNull
    /* JADX INFO: renamed from: planningAvailabilityResource */
    PlanningAvailabilityResource getPlanningAvailabilityResource();
}
