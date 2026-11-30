package com.disney.wdpro.facilityui.fragments.parkhours.adapters;

import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facilityui.adapters.parkhours.h;
import com.disney.wdpro.facilityui.adapters.parkhours.l;
import com.disney.wdpro.facilityui.model.parkhours.i;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.facilityui.viewmodels.p2;
import com.google.common.collect.n1;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class a extends com.disney.wdpro.commons.adapter.b {
    private final List<g> parkHoursList;

    @Inject
    public a(@Named(com.disney.wdpro.facilityui.d.PARK_HOURS_ADAPTER) Map<Integer, com.disney.wdpro.commons.adapter.c> map) {
        ((e) this).delegateAdapters = new m1();
        for (Map.Entry<Integer, com.disney.wdpro.commons.adapter.c> entry : map.entrySet()) {
            ((e) this).delegateAdapters.k(entry.getKey().intValue(), entry.getValue());
        }
        this.parkHoursList = n1.i();
        ((e) this).items.add(new l.a());
    }

    public void I(List<com.disney.wdpro.facilityui.model.parkhours.e> list) {
        if (list.isEmpty()) {
            this.parkHoursList.add(new i());
        } else {
            this.parkHoursList.addAll(list);
        }
    }

    public void J(List<com.disney.wdpro.facilityui.model.parkhours.a> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.parkHoursList.add(new com.disney.wdpro.facilityui.adapters.parkhours.i.a(15507, n2.cb_closed_for_private_event));
        this.parkHoursList.addAll(list);
    }

    public void K(List<com.disney.wdpro.facilityui.model.parkhours.a> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.parkHoursList.add(new com.disney.wdpro.facilityui.adapters.parkhours.i.a(15506, n2.cb_closed_for_refurbishment));
        this.parkHoursList.addAll(list);
    }

    public void L() {
        if (this.parkHoursList.isEmpty()) {
            return;
        }
        ((e) this).items.removeAll(this.parkHoursList);
        notifyItemRangeRemoved(getItemCount(), this.parkHoursList.size());
        this.parkHoursList.clear();
    }

    public void M() {
        if (this.parkHoursList.isEmpty()) {
            this.parkHoursList.add(new i());
        }
        this.parkHoursList.add(new com.disney.wdpro.facilityui.adapters.parkhours.b.a());
        int itemCount = getItemCount();
        addItems(this.parkHoursList);
        notifyItemRangeInserted(itemCount, this.parkHoursList.size());
    }

    public void N(p2 p2Var) {
        for (int i = 0; i < ((e) this).delegateAdapters.o(); i++) {
            com.disney.wdpro.commons.adapter.c cVar = (com.disney.wdpro.commons.adapter.c) ((e) this).delegateAdapters.p(i);
            if (cVar instanceof l) {
                ((l) cVar).k(p2Var);
            } else if (cVar instanceof com.disney.wdpro.facilityui.adapters.parkhours.e) {
                ((com.disney.wdpro.facilityui.adapters.parkhours.e) cVar).j(p2Var);
            } else if (cVar instanceof h) {
                ((h) cVar).g(p2Var);
            }
        }
    }

    void addItems(List<g> list) {
        ((e) this).items.addAll(list);
    }

    public int getItemCount() {
        return ((e) this).items.size();
    }

    public void onViewDetachedFromWindow(RecyclerView.g0 g0Var) {
        g0Var.itemView.clearAnimation();
        super/*androidx.recyclerview.widget.RecyclerView.h*/.onViewDetachedFromWindow(g0Var);
    }
}
