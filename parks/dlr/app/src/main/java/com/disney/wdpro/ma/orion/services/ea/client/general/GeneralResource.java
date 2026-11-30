package com.disney.wdpro.ma.orion.services.ea.client.general;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.orion.services.ea.models.response.BasketResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.GuestResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.UserEligibilityResponse;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00042\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00042\u0006\u0010\u0003\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00042\u0006\u0010\u0003\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00042\u0006\u0010\u0003\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00042\u0006\u0010\u0003\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/general/GeneralResource;", "", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/CreateBasketPayload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/BasketResponse;", "createBasket", "(Lcom/disney/wdpro/ma/orion/services/ea/client/general/CreateBasketPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/DeleteBasketPayload;", "", "deleteBasket", "(Lcom/disney/wdpro/ma/orion/services/ea/client/general/DeleteBasketPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/DeleteEntitlementsPayload;", "deleteEntitlements", "(Lcom/disney/wdpro/ma/orion/services/ea/client/general/DeleteEntitlementsPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetGuestsPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestResponse;", "getGuests", "(Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetGuestsPayload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetPlansV2Payload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanResponse;", "getPlansV2", "(Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetPlansV2Payload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetUserEligibilityPayload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/UserEligibilityResponse;", "getUserEligibility", "(Lcom/disney/wdpro/ma/orion/services/ea/client/general/GetUserEligibilityPayload;)Lcom/disney/wdpro/httpclient/f0;", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface GeneralResource {
    @NotNull
    f0<BasketResponse> createBasket(@NotNull CreateBasketPayload request);

    @NotNull
    f0<Unit> deleteBasket(@NotNull DeleteBasketPayload request);

    @NotNull
    f0<Unit> deleteEntitlements(@NotNull DeleteEntitlementsPayload request);

    @NotNull
    f0<GuestResponse> getGuests(@NotNull GetGuestsPayload request);

    @NotNull
    f0<PlanResponse> getPlansV2(@NotNull GetPlansV2Payload request);

    @NotNull
    f0<UserEligibilityResponse> getUserEligibility(@NotNull GetUserEligibilityPayload request);
}
