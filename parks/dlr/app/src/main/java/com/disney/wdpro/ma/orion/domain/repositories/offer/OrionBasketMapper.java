package com.disney.wdpro.ma.orion.domain.repositories.offer;

import com.disney.wdpro.ma.orion.services.ea.models.response.BasketResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasketMapper;", "", "commerceInputMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionCommerceInputMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionCommerceInputMapper;)V", "invoke", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasket;", "basketResponse", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/BasketResponse;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionBasketMapper {

    @NotNull
    private final OrionCommerceInputMapper commerceInputMapper;

    @Inject
    public OrionBasketMapper(@NotNull OrionCommerceInputMapper orionCommerceInputMapper) {
        Intrinsics.checkNotNullParameter(orionCommerceInputMapper, "commerceInputMapper");
        this.commerceInputMapper = orionCommerceInputMapper;
    }

    @NotNull
    public final OrionBasket invoke(@NotNull BasketResponse basketResponse) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(basketResponse, "basketResponse");
        com.disney.wdpro.ma.orion.services.ea.models.response.CommerceInput commerceInput = basketResponse.getCommerceInput();
        if (commerceInput != null) {
            return this.commerceInputMapper.invoke(commerceInput);
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
