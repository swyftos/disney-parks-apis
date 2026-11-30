package com.disney.wdpro.opp.dine.mvvm.menu.adapter;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.MenuProductBaseRecyclerModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0007J&\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;", "T", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductBaseRecyclerModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onClickMenuItem", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "menuItem", "(Lcom/disney/wdpro/opp/dine/ui/model/MenuProductBaseRecyclerModel;)V", "menuItemImageLoadFailure", "url", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "name", "id", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MenuItemActions<T extends MenuProductBaseRecyclerModel> {
    void menuItemImageLoadFailure(@Nullable String url, @Nullable String name, @Nullable String id);

    void onClickMenuItem(@NotNull T menuItem);
}
