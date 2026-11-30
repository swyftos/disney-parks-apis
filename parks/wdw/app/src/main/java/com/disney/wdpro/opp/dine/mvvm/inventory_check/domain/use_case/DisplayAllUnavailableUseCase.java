package com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository.InventoryCheckRepository;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.presentation.components.AllUnavailableCtaCopy;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.presentation.components.MobileOrderInventoryCheckDialogModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\b\u001a\u0004\u0018\u00010\tH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/DisplayAllUnavailableUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "repository", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/repository/InventoryCheckRepository;", "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/repository/InventoryCheckRepository;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "invoke", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/presentation/components/MobileOrderInventoryCheckDialogModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DisplayAllUnavailableUseCase {
    public static final int $stable = 0;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final InventoryCheckRepository repository;

    @Inject
    public DisplayAllUnavailableUseCase(@NotNull InventoryCheckRepository inventoryCheckRepository, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(inventoryCheckRepository, "repository");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.repository = inventoryCheckRepository;
        this.copyProvider = mobileOrderCopyProvider;
    }

    @Nullable
    public final MobileOrderInventoryCheckDialogModel invoke() {
        if (this.repository.needToDisplayAllUnavailableDialog()) {
            return new MobileOrderInventoryCheckDialogModel(true, this.copyProvider.getInventoryCheckAllUnavailableBody(), this.copyProvider.getInventoryCheckAllUnavailableHeader(), new AllUnavailableCtaCopy(this.copyProvider.getInventoryCheckAllUnavailableCta(), null, 2, null), null, null, null, null, this.repository.getNumberOfProducts(), InventoryCheckUseCase.Screen.OrderSummary, 240, null);
        }
        return null;
    }
}
