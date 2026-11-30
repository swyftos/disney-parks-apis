package com.disney.wdpro.ma.orion.services.client.offer;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.orion.services.models.response.BasketResponse;
import com.disney.wdpro.ma.orion.services.models.response.SingleOfferResponse;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/client/offer/OfferResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/client/offer/OfferResource;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lcom/disney/wdpro/ma/orion/services/client/offer/CreateBasketPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/models/response/BasketResponse;", "createBasket", "(Lcom/disney/wdpro/ma/orion/services/client/offer/CreateBasketPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/client/offer/CreateSingleOfferPayload;", "Lcom/disney/wdpro/ma/orion/services/models/response/SingleOfferResponse;", "createSingleOffer", "(Lcom/disney/wdpro/ma/orion/services/client/offer/CreateSingleOfferPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/client/offer/DeleteOffersetPayload;", "", "deleteOfferset", "(Lcom/disney/wdpro/ma/orion/services/client/offer/DeleteOffersetPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/client/offer/CreateBasketController;", "createBasketController", "Lcom/disney/wdpro/ma/orion/services/client/offer/CreateBasketController;", "Lcom/disney/wdpro/ma/orion/services/client/offer/CreateSingleOfferController;", "createSingleOfferController", "Lcom/disney/wdpro/ma/orion/services/client/offer/CreateSingleOfferController;", "Lcom/disney/wdpro/ma/orion/services/client/offer/DeleteOffersetController;", "deleteOffersetController", "Lcom/disney/wdpro/ma/orion/services/client/offer/DeleteOffersetController;", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OfferResourceImpl implements OfferResource {

    @NotNull
    private final CreateBasketController createBasketController;

    @NotNull
    private final CreateSingleOfferController createSingleOfferController;

    @NotNull
    private final DeleteOffersetController deleteOffersetController;

    public OfferResourceImpl(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.createBasketController = new CreateBasketController(controllerConfiguration.withAkamaiHeaders());
        this.createSingleOfferController = new CreateSingleOfferController(controllerConfiguration.withAkamaiHeaders());
        this.deleteOffersetController = new DeleteOffersetController(controllerConfiguration.withAkamaiHeaders());
    }

    @Override // com.disney.wdpro.ma.orion.services.client.offer.OfferResource
    @NotNull
    public f0<BasketResponse> createBasket(@NotNull CreateBasketPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.createBasketController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.client.offer.OfferResource
    @NotNull
    public f0<SingleOfferResponse> createSingleOffer(@NotNull CreateSingleOfferPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.createSingleOfferController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.client.offer.OfferResource
    @NotNull
    public f0<Unit> deleteOfferset(@NotNull DeleteOffersetPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.deleteOffersetController.execute(request);
    }
}
