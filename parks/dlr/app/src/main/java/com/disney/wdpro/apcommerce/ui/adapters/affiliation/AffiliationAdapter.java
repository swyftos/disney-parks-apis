package com.disney.wdpro.apcommerce.ui.adapters.affiliation;

import androidx.collection.m1;
import com.disney.wdpro.apcommerce.ui.accessibility.adapters.AffiliationItemAccessibilityAdapter;
import com.disney.wdpro.apcommerce.ui.model.AffiliationItem;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.commons.adapter.b;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.support.accessibility.e;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class AffiliationAdapter extends b implements AffiliationItemAdapter.AffiliationItemListener, e<AffiliationItem> {
    private static final int VIEW_TYPES_COUNT = 1;
    private AffiliationListener listener;

    public interface AffiliationListener {
        void onAffiliationSelected(AffiliationItem affiliationItem);
    }

    public AffiliationAdapter(AffiliationListener affiliationListener) {
        this.listener = affiliationListener;
        m1 m1Var = new m1(1);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = m1Var;
        m1Var.k(RecyclerViewConstants.AFFILIATION_ITEM, new AffiliationItemAdapter(this));
        ((b) this).accessibilityDelegateAdapters = new m1();
        initAccessibilityDelegates();
    }

    private void initAccessibilityDelegates() {
        ((b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.AFFILIATION_ITEM, new AffiliationItemAccessibilityAdapter(this));
    }

    public void addAffiliations(List<AffiliationItem> list) {
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(list);
        notifyDataSetChanged();
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.affiliation.AffiliationItemAdapter.AffiliationItemListener
    public void onAffiliationSelected(int i) {
        int i2 = 0;
        for (g gVar : ((com.disney.wdpro.commons.adapter.e) this).items) {
            if (gVar instanceof AffiliationItem) {
                AffiliationItem affiliationItem = (AffiliationItem) gVar;
                if (affiliationItem.isSelected()) {
                    affiliationItem.setSelected(false);
                    notifyItemChanged(i2);
                }
                if (i == i2) {
                    affiliationItem.setSelected(true);
                    this.listener.onAffiliationSelected(affiliationItem);
                    notifyItemChanged(i2);
                }
            }
            i2++;
        }
    }

    public int positionInGroup(AffiliationItem affiliationItem) {
        return ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(affiliationItem) + 1;
    }

    public int size(AffiliationItem affiliationItem) {
        return ((com.disney.wdpro.commons.adapter.e) this).items.size();
    }
}
