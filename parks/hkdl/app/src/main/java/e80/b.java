package e80;

import android.os.Bundle;
import com.disney.wdpro.support.filter.FilterCategoryView;
import com.google.common.collect.m0;
import com.google.common.collect.u0;
import com.google.common.collect.w0;
import java.io.Serializable;
import java.util.Collection;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class b extends com.disney.wdpro.support.filter.b<a> {
    private w0<r, s> selectedFilterItems;

    @Override // com.disney.wdpro.support.filter.b
    protected void A2() {
        this.selectedFilterItems.clear();
    }

    @Override // com.disney.wdpro.support.filter.b
    protected Collection<s> D2() {
        return this.selectedFilterItems.values();
    }

    @Override // com.disney.wdpro.support.filter.b
    protected Collection<s> L2(r rVar) {
        Collection<s> collection = this.selectedFilterItems.get(rVar);
        return collection != null ? collection : u0.h();
    }

    @Override // com.disney.wdpro.support.filter.b
    protected boolean O2() {
        return this.selectedFilterItems.isEmpty();
    }

    @Override // com.disney.wdpro.support.filter.b
    protected void Y2(r rVar, FilterCategoryView filterCategoryView) {
        filterCategoryView.setItems(rVar.W1());
    }

    @Override // com.disney.wdpro.support.filter.b
    protected void a3(r rVar, s sVar, boolean z) {
        if (z) {
            this.selectedFilterItems.put(rVar, sVar);
        } else {
            this.selectedFilterItems.remove(rVar, sVar);
        }
    }

    @Override // com.disney.wdpro.support.filter.b
    /* JADX INFO: renamed from: c3, reason: merged with bridge method [inline-methods] */
    public a G2() {
        return new a(m0.q(this.selectedFilterItems));
    }

    public w0<r, s> d3() {
        return this.selectedFilterItems;
    }

    protected void e3(w0<r, s> w0Var) {
        if (w0Var != null) {
            this.selectedFilterItems = w0Var;
        } else {
            this.selectedFilterItems = com.google.common.collect.k.L();
        }
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.support.filter.b
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            if (getArguments().containsKey("SELECTED_FILTER_ITEMS")) {
                this.selectedFilterItems = getArguments().getSerializable("SELECTED_FILTER_ITEMS");
                return;
            }
            if (bundle != null && bundle.getSerializable("SELECTED_FILTER_ITEMS") != null) {
                this.selectedFilterItems = bundle.getSerializable("SELECTED_FILTER_ITEMS");
            } else if (this.selectedFilterItems == null) {
                this.selectedFilterItems = com.google.common.collect.k.L();
            }
        }
    }

    @Override // com.disney.wdpro.support.filter.b
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable("SELECTED_FILTER_ITEMS", (Serializable) this.selectedFilterItems);
    }
}
