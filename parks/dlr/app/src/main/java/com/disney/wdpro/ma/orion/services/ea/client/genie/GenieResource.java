package com.disney.wdpro.ma.orion.services.ea.client.genie;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.orion.services.ea.models.response.EligibleDatesResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.GuestResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.ProductResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.ProductsResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00042\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00042\u0006\u0010\u0003\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00042\u0006\u0010\u0003\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00042\u0006\u0010\u0003\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieResource;", "", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/CreateGeniePlusOrderPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderResponse;", "createGeniePlusOrder", "(Lcom/disney/wdpro/ma/orion/services/ea/client/genie/CreateGeniePlusOrderPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieGetGuestsPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestResponse;", "getGuestsV1", "(Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GenieGetGuestsPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductDetailsPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductResponse;", "getProductDetails", "(Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductDetailsPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductsAvailabilityPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/ProductsResponse;", "getProductsAvailability", "(Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductsAvailabilityPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductsEligibleDatesPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/EligibleDatesResponse;", "getProductsEligibleDates", "(Lcom/disney/wdpro/ma/orion/services/ea/client/genie/GetProductsEligibleDatesPayload;)Lcom/disney/wdpro/httpclient/f0;", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface GenieResource {
    @NotNull
    f0<OrderResponse> createGeniePlusOrder(@NotNull CreateGeniePlusOrderPayload request);

    @NotNull
    f0<GuestResponse> getGuestsV1(@NotNull GenieGetGuestsPayload request);

    @NotNull
    f0<ProductResponse> getProductDetails(@NotNull GetProductDetailsPayload request);

    @NotNull
    f0<ProductsResponse> getProductsAvailability(@NotNull GetProductsAvailabilityPayload request);

    @NotNull
    f0<EligibleDatesResponse> getProductsEligibleDates(@NotNull GetProductsEligibleDatesPayload request);
}
