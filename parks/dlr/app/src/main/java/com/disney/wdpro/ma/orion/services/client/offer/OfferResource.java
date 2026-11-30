package com.disney.wdpro.ma.orion.services.client.offer;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.orion.services.models.response.BasketResponse;
import com.disney.wdpro.ma.orion.services.models.response.SingleOfferResponse;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00042\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00042\u0006\u0010\u0003\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/client/offer/OfferResource;", "", "Lcom/disney/wdpro/ma/orion/services/client/offer/CreateBasketPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/models/response/BasketResponse;", "createBasket", "(Lcom/disney/wdpro/ma/orion/services/client/offer/CreateBasketPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/client/offer/CreateSingleOfferPayload;", "Lcom/disney/wdpro/ma/orion/services/models/response/SingleOfferResponse;", "createSingleOffer", "(Lcom/disney/wdpro/ma/orion/services/client/offer/CreateSingleOfferPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/client/offer/DeleteOffersetPayload;", "", "deleteOfferset", "(Lcom/disney/wdpro/ma/orion/services/client/offer/DeleteOffersetPayload;)Lcom/disney/wdpro/httpclient/f0;", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OfferResource {
    @NotNull
    f0<BasketResponse> createBasket(@NotNull CreateBasketPayload request);

    @NotNull
    f0<SingleOfferResponse> createSingleOffer(@NotNull CreateSingleOfferPayload request);

    @NotNull
    f0<Unit> deleteOfferset(@NotNull DeleteOffersetPayload request);
}
