package com.disney.wdpro.opp.dine.mvvm.menu.adapter;

import android.annotation.SuppressLint;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.MenuFeaturedProductRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuProductBaseRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0017\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u00020\u000b2\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/FeaturedItemViewAdapter;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductBaseRecyclerModel;", "actions", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/MenuFeaturedProductRecyclerModel;", "menuFeaturedProductRecyclerModelList", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setFeaturedMenuItems", "(Ljava/util/List;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FeaturedItemViewAdapter extends com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> {
    public static final int $stable = 8;

    public FeaturedItemViewAdapter(@Nullable MenuItemActions<MenuProductBaseRecyclerModel> menuItemActions) {
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MenuFeaturedProductDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new MenuFeaturedProductDA(menuItemActions), new MenuFeaturedProductAccessibilityDA()));
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setFeaturedMenuItems(@Nullable List<MenuFeaturedProductRecyclerModel> menuFeaturedProductRecyclerModelList) {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        List<MenuFeaturedProductRecyclerModel> list = menuFeaturedProductRecyclerModelList;
        if (list != null && !list.isEmpty()) {
            ((com.disney.wdpro.commons.adapter.e) this).items.addAll(list);
        }
        notifyDataSetChanged();
    }
}
