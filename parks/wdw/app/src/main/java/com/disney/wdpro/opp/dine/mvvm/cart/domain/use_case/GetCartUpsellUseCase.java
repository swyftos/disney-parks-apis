package com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartUpSellModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\rJ\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\bJ\u0014\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartUpsellUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getCartUpsell", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "listener", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartUpsellUseCase$Listener;", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartUpsellUseCase$Listener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enqueueStaticImageRequest", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getExistingUpsellProduct", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "productId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface GetCartUpsellUseCase {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartUpsellUseCase$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onUpsellSuccess", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "upsell", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartUpSellModel;", "onGifFetchedSuccess", "onUpsellError", "error", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onUpsellGifAnimationEnd", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onGifFetchedSuccess();

        void onUpsellError(@Nullable Throwable error);

        void onUpsellGifAnimationEnd(@Nullable MobileOrderCartUpSellModel upsell);

        void onUpsellSuccess(@Nullable MobileOrderCartUpSellModel upsell);
    }

    @Nullable
    Object enqueueStaticImageRequest(@NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object getCartUpsell(@NotNull Listener listener, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    MenuProduct getExistingUpsellProduct(@Nullable String productId);
}
