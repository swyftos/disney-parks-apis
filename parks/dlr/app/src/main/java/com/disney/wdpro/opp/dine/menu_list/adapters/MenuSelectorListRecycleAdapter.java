package com.disney.wdpro.opp.dine.menu_list.adapters;

import androidx.collection.m1;
import com.disney.wdpro.commons.adapter.b;
import com.disney.wdpro.opp.dine.menu_list.model.MenuItemModel;
import com.disney.wdpro.support.sticky_header.e;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class MenuSelectorListRecycleAdapter extends b implements e.a {
    public MenuSelectorListRecycleAdapter(List<MenuItemModel> list, String str) {
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(list);
        if (!((com.disney.wdpro.commons.adapter.e) this).items.isEmpty()) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(new MenuItemModel(null, str, null, null));
        }
        m1 m1Var = new m1();
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = m1Var;
        m1Var.k(0, new MenuHeaderDelegateAdpater());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(1, new DiningMenuDelegateAdapter());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(2, new FooterDelegateAdapter());
    }

    public boolean isPinnedViewType(int i) {
        return i == 0;
    }
}
