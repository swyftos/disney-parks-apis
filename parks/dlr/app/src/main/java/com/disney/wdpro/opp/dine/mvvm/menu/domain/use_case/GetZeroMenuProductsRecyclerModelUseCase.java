package com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case;

import com.disney.wdpro.opp.dine.data.services.order.model.MenuCategory;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.ZeroMenuProductsRecyclerModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0011\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/GetZeroMenuProductsRecyclerModelUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "invoke", "Lcom/disney/wdpro/opp/dine/ui/model/ZeroMenuProductsRecyclerModel;", "menuCategory", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuCategory;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface GetZeroMenuProductsRecyclerModelUseCase {
    @NotNull
    ZeroMenuProductsRecyclerModel invoke(@NotNull MenuCategory menuCategory);
}
