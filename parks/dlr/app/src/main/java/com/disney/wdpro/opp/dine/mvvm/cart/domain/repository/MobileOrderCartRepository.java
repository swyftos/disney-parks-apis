package com.disney.wdpro.opp.dine.mvvm.cart.domain.repository;

import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OrderTotal;
import com.disney.wdpro.opp.dine.data.services.order.wrapper.VNErrorWrapper;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.entity.CartUpsellWrapper;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.entity.Product;
import com.disney.wdpro.opp.dine.mvvm.commons.entity.FacilityData;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.service.model.Profile;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H¦@¢\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\u0007J\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH&J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\rH&J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\rH&J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\rH&J\b\u0010\u0014\u001a\u00020\u0015H&J$\u0010\u0016\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\f\u0012\n\u0018\u00010\u0019j\u0004\u0018\u0001`\u001a0\u0017H¦@¢\u0006\u0002\u0010\u0007J\u001e\u0010\u001b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0017H¦@¢\u0006\u0002\u0010\u0007J\b\u0010\u001e\u001a\u00020\u001fH&J\b\u0010 \u001a\u00020\u001fH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006!À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getFacilityData", "Lcom/disney/wdpro/opp/dine/mvvm/commons/entity/FacilityData;", "getCartItems", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/entity/Product;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCartUpsell", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/entity/CartUpsellWrapper;", "getExistingUpsellProduct", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "productId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "removeCartItem", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "uuid", "getCartEntry", "cloneAndAddCartItem", "Lcom/disney/wdpro/opp/dine/data/services/order/wrapper/VNErrorWrapper;", "getSession", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "calculateOrderTotal", "Lkotlin/Pair;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderTotal;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "fetchProfile", "Lcom/disney/wdpro/service/model/Profile;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getFacilityMaxTotalPrice", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getGifLoopCount", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderCartRepository {
    @Nullable
    Object calculateOrderTotal(@NotNull Continuation<? super Pair<OrderTotal, ? extends Exception>> continuation);

    @Nullable
    VNErrorWrapper cloneAndAddCartItem(@NotNull String uuid);

    @Nullable
    Object fetchProfile(@NotNull Continuation<? super Pair<Profile, ? extends Throwable>> continuation);

    @Nullable
    CartEntry getCartEntry(@NotNull String uuid);

    @Nullable
    Object getCartItems(@NotNull Continuation<? super List<Product>> continuation);

    @Nullable
    Object getCartUpsell(@NotNull Continuation<? super CartUpsellWrapper> continuation);

    @Nullable
    MenuProduct getExistingUpsellProduct(@Nullable String productId);

    @NotNull
    FacilityData getFacilityData();

    int getFacilityMaxTotalPrice();

    int getGifLoopCount();

    @NotNull
    OppSession getSession();

    @Nullable
    CartEntry removeCartItem(@NotNull String uuid);
}
