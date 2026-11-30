package com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case;

import com.disney.wdpro.opp.dine.data.services.order.model.MenuCategory;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.SubMenuProductModelWrapper;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH¦\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/GetSubMenuProductModelWrapperUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "invoke", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/SubMenuProductModelWrapper;", "categoryId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "parentCategoryName", "menuCategory", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuCategory;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface GetSubMenuProductModelWrapperUseCase {
    @NotNull
    SubMenuProductModelWrapper invoke(@NotNull String categoryId, @NotNull String parentCategoryName, @NotNull MenuCategory menuCategory);
}
