package com.disney.wdpro.opp.dine.dine_plan_options.adapter;

import androidx.collection.m1;
import com.disney.wdpro.commons.adapter.b;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemFooterCashAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemFooterCashDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemFooterDinePlanAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemFooterIncludedAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemFooterIncludedDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemFooterWithDinePlanDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartModifierComboTitleDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartModifierDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartItemModifyEmptyDA;
import com.disney.wdpro.opp.dine.ui.model.CartItemFooterRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.DinePlanOptionsViewModel;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class DinePlanOptionsAdapter extends b {
    private DinePlanOptionsViewModel dinePlanOptionsViewModel;

    public DinePlanOptionsAdapter(DinePlanOptionsViewDA.ActionsListener actionsListener) {
        m1 m1Var = new m1();
        ((e) this).delegateAdapters = m1Var;
        m1Var.k(DinePlanOptionsViewDA.VIEW_TYPE, new DinePlanOptionsViewDA(actionsListener));
        ((e) this).delegateAdapters.k(DinePlanOptionsDisclaimerDA.VIEW_TYPE, new DinePlanOptionsDisclaimerDA());
        ((e) this).delegateAdapters.k(2010, new DinePlanOptionsCartItemTitleDA());
        ((e) this).delegateAdapters.k(2012, new CartModifierDA());
        ((e) this).delegateAdapters.k(2013, new CartModifierComboTitleDA());
        ((e) this).delegateAdapters.k(2031, new DinePlanCartItemModifyEmptyDA());
        ((e) this).delegateAdapters.k(2021, new CartItemFooterCashDA());
        ((e) this).delegateAdapters.k(2022, new CartItemFooterWithDinePlanDA());
        ((e) this).delegateAdapters.k(2023, new CartItemFooterIncludedDA());
        m1 m1Var2 = new m1();
        ((b) this).accessibilityDelegateAdapters = m1Var2;
        m1Var2.k(DinePlanOptionsViewDA.VIEW_TYPE, new DinePlanOptionsViewAccessibilityDA());
        ((b) this).accessibilityDelegateAdapters.k(2021, new CartItemFooterCashAccessibilityDA());
        ((b) this).accessibilityDelegateAdapters.k(2023, new CartItemFooterIncludedAccessibilityDA());
        ((b) this).accessibilityDelegateAdapters.k(2022, new CartItemFooterDinePlanAccessibilityDA());
    }

    public void hideDisclaimerMessage() {
        int iLastIndexOf = ((e) this).items.lastIndexOf(this.dinePlanOptionsViewModel.getDisclaimerRecyclerModel());
        if (iLastIndexOf != -1) {
            ((e) this).items.remove(iLastIndexOf);
            notifyItemRemoved(iLastIndexOf);
        }
    }

    public void setDinePlanOptionsDetails(DinePlanOptionsViewModel dinePlanOptionsViewModel) {
        this.dinePlanOptionsViewModel = dinePlanOptionsViewModel;
        ((e) this).items.clear();
        ((e) this).items.add(dinePlanOptionsViewModel.getDinePlanOptionsEntitlementRecyclerModel());
        ((e) this).items.addAll(dinePlanOptionsViewModel.getProductCard().getCardDetails());
        notifyDataSetChanged();
    }

    public void showDisclaimerMessage() {
        if (((e) this).items.lastIndexOf(this.dinePlanOptionsViewModel.getDisclaimerRecyclerModel()) == -1) {
            ((e) this).items.add(this.dinePlanOptionsViewModel.getDisclaimerRecyclerModel());
            notifyItemInserted(((e) this).items.size() - 1);
        }
    }

    public void updateCartItemFooterView(CartItemFooterRecyclerModel cartItemFooterRecyclerModel) {
        int iLastIndexOf;
        DinePlanOptionsViewModel dinePlanOptionsViewModel = this.dinePlanOptionsViewModel;
        if (dinePlanOptionsViewModel == null || (iLastIndexOf = ((e) this).items.lastIndexOf(dinePlanOptionsViewModel.getCartItemFooterRecyclerModel())) == -1) {
            return;
        }
        ((e) this).items.set(iLastIndexOf, cartItemFooterRecyclerModel);
        this.dinePlanOptionsViewModel.setCartItemFooterRecyclerModel(cartItemFooterRecyclerModel);
        notifyItemChanged(iLastIndexOf);
    }
}
