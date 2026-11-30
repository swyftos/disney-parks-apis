package com.disney.wdpro.ma.orion.services.ea.client.general;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.orion.services.ea.models.response.BasketResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.GuestResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.UserEligibilityResponse;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\b2\u0006\u0010\u0007\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\b2\u0006\u0010\u0007\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\b2\u0006\u0010\u0007\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/general/GeneralResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/GeneralResource;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/CreateBasketPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/BasketResponse;", "createBasket", "(Lcom/disney/wdpro/ma/orion/services/ea/client/general/CreateBasketPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/DeleteBasketPayload;", "", "deleteBasket", "(Lcom/disney/wdpro/ma/orion/services/ea/client/general/DeleteBasketPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/DeleteEntitlementsPayload;", "deleteEntitlements", "(Lcom/disney/wdpro/ma/orion/services/ea/client/general/DeleteEntitlementsPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetGuestsPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestResponse;", "getGuests", "(Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetGuestsPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetPlansV2Payload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanResponse;", "getPlansV2", "(Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetPlansV2Payload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetUserEligibilityPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/UserEligibilityResponse;", "getUserEligibility", "(Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetUserEligibilityPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/CreateBasketController;", "createBasketController", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/CreateBasketController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/DeleteBasketController;", "deleteBasketController", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/DeleteBasketController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/DeleteEntitlementsController;", "deleteEntitlementsController", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/DeleteEntitlementsController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetGuestsController;", "getGuestsController", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetGuestsController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetPlansV2Controller;", "getPlansV2Controller", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetPlansV2Controller;", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetUserEligibilityController;", "getUserEligibilityController", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetUserEligibilityController;", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GeneralResourceImpl implements GeneralResource {

    @NotNull
    private final CreateBasketController createBasketController;

    @NotNull
    private final DeleteBasketController deleteBasketController;

    @NotNull
    private final DeleteEntitlementsController deleteEntitlementsController;

    @NotNull
    private final GetGuestsController getGuestsController;

    @NotNull
    private final GetPlansV2Controller getPlansV2Controller;

    @NotNull
    private final GetUserEligibilityController getUserEligibilityController;

    public GeneralResourceImpl(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.createBasketController = new CreateBasketController(controllerConfiguration.withAkamaiHeaders());
        this.deleteBasketController = new DeleteBasketController(controllerConfiguration.withAkamaiHeaders());
        this.deleteEntitlementsController = new DeleteEntitlementsController(controllerConfiguration.withAkamaiHeaders());
        this.getGuestsController = new GetGuestsController(controllerConfiguration.withAkamaiHeaders());
        this.getPlansV2Controller = new GetPlansV2Controller(controllerConfiguration.withAkamaiHeaders());
        this.getUserEligibilityController = new GetUserEligibilityController(controllerConfiguration.withAkamaiHeaders());
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.general.GeneralResource
    @NotNull
    public f0<BasketResponse> createBasket(@NotNull CreateBasketPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.createBasketController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.general.GeneralResource
    @NotNull
    public f0<Unit> deleteBasket(@NotNull DeleteBasketPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.deleteBasketController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.general.GeneralResource
    @NotNull
    public f0<Unit> deleteEntitlements(@NotNull DeleteEntitlementsPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.deleteEntitlementsController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.general.GeneralResource
    @NotNull
    public f0<GuestResponse> getGuests(@NotNull GetGuestsPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getGuestsController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.general.GeneralResource
    @NotNull
    public f0<PlanResponse> getPlansV2(@NotNull GetPlansV2Payload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getPlansV2Controller.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.general.GeneralResource
    @NotNull
    public f0<UserEligibilityResponse> getUserEligibility(@NotNull GetUserEligibilityPayload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getUserEligibilityController.execute(request);
    }
}
