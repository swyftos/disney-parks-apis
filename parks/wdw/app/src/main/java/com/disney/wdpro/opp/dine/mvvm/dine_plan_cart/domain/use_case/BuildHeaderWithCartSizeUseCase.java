package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.entity.BuildHeaderWithCartSizeWrapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\b\u001a\u00020\tH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/BuildHeaderWithCartSizeUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "repository", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;", "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "invoke", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/entity/BuildHeaderWithCartSizeWrapper;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BuildHeaderWithCartSizeUseCase {
    public static final int $stable = 0;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final MobileOrderDinePlanCartRepository repository;

    @Inject
    public BuildHeaderWithCartSizeUseCase(@NotNull MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(mobileOrderDinePlanCartRepository, "repository");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.repository = mobileOrderDinePlanCartRepository;
        this.copyProvider = mobileOrderCopyProvider;
    }

    @NotNull
    public final BuildHeaderWithCartSizeWrapper invoke() {
        int size = this.repository.getCart().getCartEntryList().size();
        return new BuildHeaderWithCartSizeWrapper(this.copyProvider.getCartDDPHeader(size), size, this.repository.isInEditMode());
    }
}
