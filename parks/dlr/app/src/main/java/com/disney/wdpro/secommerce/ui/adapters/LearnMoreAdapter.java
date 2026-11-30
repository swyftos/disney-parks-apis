package com.disney.wdpro.secommerce.ui.adapters;

import androidx.collection.m1;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.ui.delegates.LearnMoreDelegateAdapter;
import com.disney.wdpro.secommerce.ui.model.DscribeListItem;
import com.disney.wdpro.secommerce.ui.model.GeneralLoaderItem;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class LearnMoreAdapter extends BaseSpecialEventCommerceRecyclerViewAdapter {
    public LearnMoreAdapter() {
        ((e) this).delegateAdapters = new m1();
        initDelegates();
    }

    private void initDelegates() {
        ((e) this).delegateAdapters.k(3, new GeneralLoaderItemAdapter(R.layout.se_item_general_loader, R.id.general_loader_message));
        ((e) this).delegateAdapters.k(19, new LearnMoreDelegateAdapter());
    }

    public void addErrorLoader(String str) {
        addViewTypeOnceAndNotify(new GeneralLoaderItem(str));
    }

    public void clearItemsAndNotify() {
        super.clearItemsAndNotify();
    }

    public void displayLearnMoreDetails(DscribeListItem dscribeListItem) {
        addViewTypeOnceAndNotify(dscribeListItem);
    }

    public void removeErrorLoader() {
        removeItemViewPosition(indexOf(3));
    }
}
