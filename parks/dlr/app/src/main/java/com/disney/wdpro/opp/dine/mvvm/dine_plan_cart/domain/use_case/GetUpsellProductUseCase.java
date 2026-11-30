package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.entity.CartUpsellWrapper;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.repository.MobileOrderBaseCartRepository;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.CartUpsellRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di.MobileOrderDinePlanCartFragmentModule;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0086B¢\u0006\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/GetUpsellProductUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "repository", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/repository/MobileOrderBaseCartRepository;", "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/repository/MobileOrderBaseCartRepository;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "invoke", "Lkotlin/Result;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/CartUpsellRecyclerModel;", "invoke-CmtIpJM", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetUpsellProductUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final MobileOrderBaseCartRepository repository;

    @Inject
    public GetUpsellProductUseCase(@Named(MobileOrderDinePlanCartFragmentModule.DINE_PLAN_CART_BASE_REPOSITORY) @NotNull MobileOrderBaseCartRepository mobileOrderBaseCartRepository, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(mobileOrderBaseCartRepository, "repository");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.repository = mobileOrderBaseCartRepository;
        this.copyProvider = mobileOrderCopyProvider;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: invoke-CmtIpJM, reason: not valid java name */
    public final Object m107invokeCmtIpJM(@NotNull Continuation<? super Result<CartUpsellRecyclerModel>> continuation) {
        GetUpsellProductUseCase$invoke$1 getUpsellProductUseCase$invoke$1;
        Object obj;
        if (continuation instanceof GetUpsellProductUseCase$invoke$1) {
            getUpsellProductUseCase$invoke$1 = (GetUpsellProductUseCase$invoke$1) continuation;
            int i = getUpsellProductUseCase$invoke$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                getUpsellProductUseCase$invoke$1.label = i - Integer.MIN_VALUE;
            } else {
                getUpsellProductUseCase$invoke$1 = new GetUpsellProductUseCase$invoke$1(this, continuation);
            }
        } else {
            getUpsellProductUseCase$invoke$1 = new GetUpsellProductUseCase$invoke$1(this, continuation);
        }
        Object upsellProduct = getUpsellProductUseCase$invoke$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = getUpsellProductUseCase$invoke$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(upsellProduct);
            if (this.repository.getSession().isCartEmpty()) {
                return null;
            }
            MobileOrderBaseCartRepository mobileOrderBaseCartRepository = this.repository;
            getUpsellProductUseCase$invoke$1.label = 1;
            upsellProduct = mobileOrderBaseCartRepository.getUpsellProduct(getUpsellProductUseCase$invoke$1);
            if (upsellProduct == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(upsellProduct);
        }
        CartUpsellWrapper cartUpsellWrapper = (CartUpsellWrapper) upsellProduct;
        if (cartUpsellWrapper.getUpsellProduct() == null) {
            Throwable upsellError = cartUpsellWrapper.getUpsellError();
            if (upsellError == null) {
                return null;
            }
            Result.Companion companion = Result.Companion;
            return Result.box-impl(Result.constructor-impl(ResultKt.createFailure(upsellError)));
        }
        if (cartUpsellWrapper.getUpsellProduct().isAvailable()) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(new CartUpsellRecyclerModel(cartUpsellWrapper.getUpsellProduct(), this.copyProvider.getCartUpsellTitle(), this.repository.getSession().getGifLoopCount()));
        } else {
            Result.Companion companion3 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(new Throwable("Upsell product " + cartUpsellWrapper.getUpsellProduct().getId() + " - " + cartUpsellWrapper.getUpsellProduct().getName() + " is currently unavailable")));
        }
        return Result.box-impl(obj);
    }
}
