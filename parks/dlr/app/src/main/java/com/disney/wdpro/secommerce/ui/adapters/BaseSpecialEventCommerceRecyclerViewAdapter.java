package com.disney.wdpro.secommerce.ui.adapters;

import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.google.common.collect.n1;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class BaseSpecialEventCommerceRecyclerViewAdapter extends e<g> {
    protected m1<com.disney.wdpro.commons.adapter.a> accessibilityDelegateAdapters;

    protected <T extends g> T getViewTypeByPosition(int i) {
        if (i == -1) {
            return null;
        }
        return (T) ((e) this).items.get(i);
    }

    public int indexOf(int i) {
        for (int i2 = 0; i2 < ((e) this).items.size(); i2++) {
            if (((g) ((e) this).items.get(i2)).getViewType() == i) {
                return i2;
            }
        }
        return -1;
    }

    public void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        com.disney.wdpro.commons.adapter.a aVar;
        super.onBindViewHolder(g0Var, i);
        m1<com.disney.wdpro.commons.adapter.a> m1Var = this.accessibilityDelegateAdapters;
        if (m1Var == null || (aVar = (com.disney.wdpro.commons.adapter.a) m1Var.e(getItemViewType(i))) == null) {
            return;
        }
        aVar.onBindViewHolderAccessibility(g0Var, (g) ((e) this).items.get(i));
    }

    public void removeItemViewPosition(int i) {
        if (i != -1) {
            ((e) this).items.remove(i);
            notifyItemRemoved(i);
        }
    }

    protected void removeListView(int i) {
        Iterator it = n1.j(((e) this).items).iterator();
        while (it.hasNext()) {
            if (((g) it.next()).getViewType() == i) {
                removeItemViewPosition(indexOf(i));
            }
        }
    }
}
