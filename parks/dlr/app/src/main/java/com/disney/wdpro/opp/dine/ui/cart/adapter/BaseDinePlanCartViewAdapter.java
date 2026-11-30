package com.disney.wdpro.opp.dine.ui.cart.adapter;

import androidx.collection.m1;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.fnb.commons.adapter.b;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartFacilityDetailsAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartDividerDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartIncludedWithMealsHeaderDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartItemModifyDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartItemModifyEmptyDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.LoaderDA;
import com.disney.wdpro.opp.dine.ui.model.CartCardRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.CartItemTitleRecyclerModel;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public abstract class BaseDinePlanCartViewAdapter extends e<b> {
    protected BaseDinePlanCartViewAdapter() {
        this(null);
    }

    private void appendItemsAndSetAccessibility(List<CartCardRecyclerModelWrapper> list, boolean z) {
        int size = list.size();
        int i = size - 1;
        for (int i2 = 0; i2 < size; i2++) {
            CartCardRecyclerModelWrapper cartCardRecyclerModelWrapper = list.get(i2);
            CartItemTitleRecyclerModel titleRecyclerModel = cartCardRecyclerModelWrapper.getTitleRecyclerModel();
            if (titleRecyclerModel != null) {
                titleRecyclerModel.setIncludedWithMealsAccessibility(z);
                titleRecyclerModel.setPositionAccessibility(i2 + 1);
                titleRecyclerModel.setTotalItemsAccessibility(size);
            }
            ((e) this).items.addAll(cartCardRecyclerModelWrapper.getCardDetails());
            if (i2 != i) {
                addDivider();
            }
        }
    }

    protected void addDivider() {
        ((e) this).items.add(DinePlanCartDividerDA.ITEM);
    }

    protected void addIncludedWithMealHeader(int i) {
        ((e) this).items.add(new DinePlanCartIncludedWithMealsHeaderDA.Model(i));
    }

    protected void appendProductsAndIncludedWithMealsWithAccessibility(List<CartCardRecyclerModelWrapper> list, List<CartCardRecyclerModelWrapper> list2) {
        if (CollectionUtils.isNullOrEmpty(list)) {
            return;
        }
        appendItemsAndSetAccessibility(list, false);
        if (CollectionUtils.isNullOrEmpty(list2)) {
            return;
        }
        addIncludedWithMealHeader(list2.size());
        appendItemsAndSetAccessibility(list2, true);
    }

    public void showLoader() {
        ((e) this).items.clear();
        ((e) this).items.add(LoaderDA.ITEM);
        notifyDataSetChanged();
    }

    public BaseDinePlanCartViewAdapter(DinePlanCartItemModifyDA.Listener listener) {
        m1 m1Var = new m1();
        ((e) this).delegateAdapters = m1Var;
        m1Var.k(2008, CartFacilityDetailsAccessibilityDA.createDecorator());
        ((e) this).delegateAdapters.k(2030, new DinePlanCartItemModifyDA(listener));
        ((e) this).delegateAdapters.k(2031, new DinePlanCartItemModifyEmptyDA());
        ((e) this).delegateAdapters.k(2040, new LoaderDA());
    }
}
