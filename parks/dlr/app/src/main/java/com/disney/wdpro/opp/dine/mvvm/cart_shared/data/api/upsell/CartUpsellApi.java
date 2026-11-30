package com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.upsell;

import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.entity.CartUpsellWrapper;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/upsell/CartUpsellApi;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getCartUpsell", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/entity/CartUpsellWrapper;", "facility", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;", "cart", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;", "useDinePlanUpsell", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "(Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CartUpsellApi {
    @Nullable
    Object getCartUpsell(@NotNull Facility facility, @NotNull Cart cart, boolean z, @NotNull Continuation<? super CartUpsellWrapper> continuation);
}
