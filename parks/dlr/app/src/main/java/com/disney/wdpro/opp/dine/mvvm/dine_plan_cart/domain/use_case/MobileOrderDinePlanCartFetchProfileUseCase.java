package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.repository.MobileOrderBaseCartRepository;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.use_case.BaseFetchProfileUseCase;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.use_case.entity.FetchProfileResponse;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.di.MobileOrderDinePlanCartFragmentModule;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\u000e\u0010\f\u001a\u00020\rH\u0086B¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/MobileOrderDinePlanCartFetchProfileUseCase;", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/use_case/BaseFetchProfileUseCase;", "repository", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/repository/MobileOrderBaseCartRepository;", "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/repository/MobileOrderBaseCartRepository;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "getRepository", "getErrorMessage", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getErrorTitle", "invoke", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/use_case/entity/FetchProfileResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderDinePlanCartFetchProfileUseCase extends BaseFetchProfileUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final MobileOrderBaseCartRepository repository;

    @Inject
    public MobileOrderDinePlanCartFetchProfileUseCase(@Named(MobileOrderDinePlanCartFragmentModule.DINE_PLAN_CART_BASE_REPOSITORY) @NotNull MobileOrderBaseCartRepository mobileOrderBaseCartRepository, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(mobileOrderBaseCartRepository, "repository");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.repository = mobileOrderBaseCartRepository;
        this.copyProvider = mobileOrderCopyProvider;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.use_case.BaseFetchProfileUseCase
    @NotNull
    public String getErrorMessage() {
        return this.copyProvider.getCartDDPBannerErrorMessage();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.use_case.BaseFetchProfileUseCase
    @NotNull
    public String getErrorTitle() {
        return this.copyProvider.getCartDDPBannerErrorTitle();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.use_case.BaseFetchProfileUseCase
    @NotNull
    public MobileOrderBaseCartRepository getRepository() {
        return this.repository;
    }

    @Nullable
    public final Object invoke(@NotNull Continuation<? super FetchProfileResponse> continuation) {
        return fetchProfile(continuation);
    }
}
