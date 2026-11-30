package com.disney.wdpro.secommerce.ui.adapters;

import androidx.collection.m1;
import com.disney.wdpro.commons.adapter.d;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.f;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.ui.delegates.ImportantDetailsDelegateAdapter;
import com.disney.wdpro.secommerce.ui.model.GeneralLoaderItem;
import com.disney.wdpro.secommerce.ui.model.ImportantDetailsItem;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class ImportantDetailsAdapter extends BaseSpecialEventCommerceRecyclerViewAdapter {
    public ImportantDetailsAdapter() {
        initDelegates();
    }

    private void initDelegates() {
        m1 m1Var = new m1();
        ((e) this).delegateAdapters = m1Var;
        m1Var.k(3, new GeneralLoaderItemAdapter(R.layout.se_item_general_loader, R.id.general_loader_message));
        ((e) this).delegateAdapters.k(6, new ImportantDetailsDelegateAdapter());
        ((e) this).delegateAdapters.k(5, new f(R.layout.dividing_line_no_margin));
    }

    public void addDividingLine() {
        addViewTypeOnceAndNotify(new d(5));
    }

    public void addErrorLoader(String str) {
        addViewTypeOnceAndNotify(new GeneralLoaderItem(str));
    }

    public void clearItemsAndNotify() {
        super.clearItemsAndNotify();
    }

    public void displayImportantDetails(ImportantDetailsItem importantDetailsItem) {
        addViewTypeOnceAndNotify(importantDetailsItem);
    }

    public void removeErrorLoader() {
        removeItemViewPosition(indexOf(3));
    }
}
