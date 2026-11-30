package com.disney.wdpro.opp.dine.mvvm.menu.adapter;

import androidx.collection.m1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.MenuProductBaseRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuProductRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ZeroMenuProductsRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/SubMenuViewAdapter;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductBaseRecyclerModel;", "menuItemActions", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/ZeroMenuProductsMessageDA$ZeroMenuProductsMessageActions;", "zeroMenuProductsMessageActions", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/ZeroMenuProductsMessageDA$ZeroMenuProductsMessageActions;)V", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/SubMenuProductModelWrapper;", "subMenuModelWrapper", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "displayProducts", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/SubMenuProductModelWrapper;)V", "Lcom/disney/wdpro/opp/dine/ui/model/ZeroMenuProductsRecyclerModel;", "zeroMenuProductsRecyclerModel", "setEmptyView", "(Lcom/disney/wdpro/opp/dine/ui/model/ZeroMenuProductsRecyclerModel;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SubMenuViewAdapter extends com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> {
    public static final int $stable = 8;

    public SubMenuViewAdapter(@NotNull MenuItemActions<MenuProductBaseRecyclerModel> menuItemActions, @NotNull ZeroMenuProductsMessageDA.ZeroMenuProductsMessageActions zeroMenuProductsMessageActions) {
        Intrinsics.checkNotNullParameter(menuItemActions, "menuItemActions");
        Intrinsics.checkNotNullParameter(zeroMenuProductsMessageActions, "zeroMenuProductsMessageActions");
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(100, new com.disney.wdpro.support.recyclerview.a(new MenuProductDA(menuItemActions), new MenuProductAccessibilityDA()));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MenuCategoryHeaderDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new MenuCategoryHeaderDA(), new MenuCategoryHeaderAccessibilityDA()));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(ZeroMenuProductsMessageDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new ZeroMenuProductsMessageDA(zeroMenuProductsMessageActions), new ZeroMenuProductsMessageAccessibilityDA()));
        m1 m1Var = ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters;
        MenuViewAdapter.Companion companion = MenuViewAdapter.INSTANCE;
        m1Var.k(companion.getMENU_FOOTER_ALLERGIES_VIEW_TYPE().getViewType(), new com.disney.wdpro.commons.adapter.f(R.layout.opp_dine_menu_footer_allergy_section));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(companion.getMERCHANDISE_MENU_FOOTER_ALLERGIES_VIEW_TYPE().getViewType(), new com.disney.wdpro.commons.adapter.f(R.layout.opp_dine_merch_menu_footer_allergy_section));
    }

    public final void displayProducts(@NotNull SubMenuProductModelWrapper subMenuModelWrapper) {
        Intrinsics.checkNotNullParameter(subMenuModelWrapper, "subMenuModelWrapper");
        List<MenuProductRecyclerModel> recyclerModelList = subMenuModelWrapper.getRecyclerModelList();
        if (recyclerModelList.isEmpty()) {
            return;
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(recyclerModelList);
        MenuFooterDisclaimer menuDisclaimer = subMenuModelWrapper.getMenuDisclaimer();
        if (menuDisclaimer.getWithMOAllergies()) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(MenuViewAdapter.INSTANCE.getMENU_FOOTER_ALLERGIES_VIEW_TYPE());
        }
        if (menuDisclaimer.getWithMerchandiseAllergies()) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(MenuViewAdapter.INSTANCE.getMERCHANDISE_MENU_FOOTER_ALLERGIES_VIEW_TYPE());
        }
        notifyDataSetChanged();
    }

    public final void setEmptyView(@NotNull ZeroMenuProductsRecyclerModel zeroMenuProductsRecyclerModel) {
        Intrinsics.checkNotNullParameter(zeroMenuProductsRecyclerModel, "zeroMenuProductsRecyclerModel");
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        ((com.disney.wdpro.commons.adapter.e) this).items.add(zeroMenuProductsRecyclerModel);
        notifyDataSetChanged();
    }
}
