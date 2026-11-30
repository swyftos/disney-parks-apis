package com.disney.wdpro.ma.orion.services.ea.client.geniev2;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.orion.services.ea.models.response.GeniePlusBookingResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderWithItemsResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00042\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/geniev2/GenieV2Resource;", "", "Lcom/disney/wdpro/ma/orion/services/ea/client/geniev2/CreateGeniePlusBookingPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/GeniePlusBookingResponse;", "createGeniePlusBooking", "(Lcom/disney/wdpro/ma/orion/services/ea/client/geniev2/CreateGeniePlusBookingPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/geniev2/UpsertOrderPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderWithItemsResponse;", "upsertOrder", "(Lcom/disney/wdpro/ma/orion/services/ea/client/geniev2/UpsertOrderPayload;)Lcom/disney/wdpro/httpclient/f0;", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface GenieV2Resource {
    @NotNull
    f0<GeniePlusBookingResponse> createGeniePlusBooking(@NotNull CreateGeniePlusBookingPayload request);

    @NotNull
    f0<OrderWithItemsResponse> upsertOrder(@NotNull UpsertOrderPayload request);
}
