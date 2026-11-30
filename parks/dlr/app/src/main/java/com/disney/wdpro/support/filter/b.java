package com.disney.wdpro.support.filter;

import android.os.Bundle;
import com.google.common.collect.b1;
import com.google.common.collect.n1;
import com.google.common.collect.r1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class b extends t<a> {
    protected static final String SELECTED_FILTER_ITEMS = "SELECTED_FILTER_ITEMS";
    private r1<u, w> selectedFilterItems;

    public static b newInstance(List<u> list) {
        b bVar = new b();
        Bundle bundle = new Bundle();
        bundle.putSerializable("FILTER_ITEMS", (ArrayList) list);
        bVar.setArguments(bundle);
        return bVar;
    }

    @Override // com.disney.wdpro.support.filter.t
    protected void clearSelectedFilters() {
        this.selectedFilterItems.clear();
    }

    @Override // com.disney.wdpro.support.filter.t
    protected Collection<w> getAllSelectedItems() {
        return this.selectedFilterItems.values();
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public r1<u, w> getSelectedFilterItems() {
        return this.selectedFilterItems;
    }

    @Override // com.disney.wdpro.support.filter.t
    protected Collection<w> getSelectedItemForGroup(u uVar) {
        Collection<w> collection = this.selectedFilterItems.get(uVar);
        return collection != null ? collection : n1.i();
    }

    @Override // com.disney.wdpro.support.filter.t
    protected boolean isSelectedFilterEmpty() {
        return this.selectedFilterItems.isEmpty();
    }

    @Override // com.disney.wdpro.support.filter.t
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            if (getArguments().containsKey(SELECTED_FILTER_ITEMS)) {
                this.selectedFilterItems = getArguments().getSerializable(SELECTED_FILTER_ITEMS);
                return;
            }
            if (bundle != null && bundle.getSerializable(SELECTED_FILTER_ITEMS) != null) {
                this.selectedFilterItems = bundle.getSerializable(SELECTED_FILTER_ITEMS);
            } else if (this.selectedFilterItems == null) {
                this.selectedFilterItems = com.google.common.collect.m.M();
            }
        }
    }

    @Override // com.disney.wdpro.support.filter.t
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable(SELECTED_FILTER_ITEMS, (Serializable) this.selectedFilterItems);
    }

    @Override // com.disney.wdpro.support.filter.t
    protected void setItemsToGroupView(u uVar, FilterCategoryView filterCategoryView) {
        filterCategoryView.setItems(uVar.Q1());
    }

    protected void setSelectedFilterItems(r1<u, w> r1Var) {
        if (r1Var != null) {
            this.selectedFilterItems = r1Var;
        } else {
            this.selectedFilterItems = com.google.common.collect.m.M();
        }
    }

    @Override // com.disney.wdpro.support.filter.t
    protected void updateFilterItemSelection(u uVar, w wVar, boolean z) {
        if (z) {
            this.selectedFilterItems.put(uVar, wVar);
        } else {
            this.selectedFilterItems.remove(uVar, wVar);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.support.filter.t
    public a getFilter() {
        return new a(b1.q(this.selectedFilterItems));
    }

    public static b newInstance(List<u> list, com.google.common.collect.m<u, w> mVar) {
        b bVarNewInstance = newInstance(list);
        if (bVarNewInstance.getArguments() != null) {
            bVarNewInstance.getArguments().putSerializable(SELECTED_FILTER_ITEMS, mVar);
        }
        return bVarNewInstance;
    }

    public static b newInstance(List<u> list, String str) {
        b bVar = new b();
        Bundle bundle = new Bundle();
        bundle.putSerializable("FILTER_ITEMS", (ArrayList) list);
        bundle.putSerializable("FILTER_TITLE", str);
        bVar.setArguments(bundle);
        return bVar;
    }

    public static b newInstance(List<u> list, com.google.common.collect.m<u, w> mVar, String str) {
        b bVarNewInstance = newInstance(list, str);
        if (bVarNewInstance.getArguments() != null) {
            bVarNewInstance.getArguments().putSerializable(SELECTED_FILTER_ITEMS, mVar);
        }
        return bVarNewInstance;
    }
}
