package com.disney.wdpro.facilityui.fragments.parkhours.adapters;

import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facilityui.adapters.parkhours.h;
import com.disney.wdpro.facilityui.adapters.parkhours.l;
import com.disney.wdpro.facilityui.model.parkhours.i;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.facilityui.viewmodels.p2;
import com.google.common.collect.q1;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: classes3.dex */
public class a extends com.disney.wdpro.commons.adapter.b {
    private final List<g> parkHoursList;

    @Inject
    public a(@Named(com.disney.wdpro.facilityui.d.PARK_HOURS_ADAPTER) Map<Integer, com.disney.wdpro.commons.adapter.c> map) {
        ((e) this).delegateAdapters = new m1();
        for (Map.Entry<Integer, com.disney.wdpro.commons.adapter.c> entry : map.entrySet()) {
            ((e) this).delegateAdapters.k(entry.getKey().intValue(), entry.getValue());
        }
        this.parkHoursList = q1.i();
        ((e) this).items.add(new l.a());
    }

    void addItems(List<g> list) {
        ((e) this).items.addAll(list);
    }

    public void b0(List<com.disney.wdpro.facilityui.model.parkhours.e> list) {
        if (list.isEmpty()) {
            this.parkHoursList.add(new i());
        } else {
            this.parkHoursList.addAll(list);
        }
    }

    public void c0(List<com.disney.wdpro.facilityui.model.parkhours.a> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.parkHoursList.add(new com.disney.wdpro.facilityui.adapters.parkhours.i.a(15507, o2.cb_closed_for_private_event));
        this.parkHoursList.addAll(list);
    }

    public void d0(List<com.disney.wdpro.facilityui.model.parkhours.a> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.parkHoursList.add(new com.disney.wdpro.facilityui.adapters.parkhours.i.a(15506, o2.cb_closed_for_refurbishment));
        this.parkHoursList.addAll(list);
    }

    public void e0() {
        if (this.parkHoursList.isEmpty()) {
            return;
        }
        ((e) this).items.removeAll(this.parkHoursList);
        notifyItemRangeRemoved(getItemCount(), this.parkHoursList.size());
        this.parkHoursList.clear();
    }

    public void f0() {
        if (this.parkHoursList.isEmpty()) {
            this.parkHoursList.add(new i());
        }
        this.parkHoursList.add(new com.disney.wdpro.facilityui.adapters.parkhours.b.a());
        int itemCount = getItemCount();
        addItems(this.parkHoursList);
        notifyItemRangeInserted(itemCount, this.parkHoursList.size());
    }

    public void g0(p2 p2Var) {
        for (int i = 0; i < ((e) this).delegateAdapters.p(); i++) {
            com.disney.wdpro.commons.adapter.c cVar = (com.disney.wdpro.commons.adapter.c) ((e) this).delegateAdapters.r(i);
            if (cVar instanceof l) {
                ((l) cVar).k(p2Var);
            } else if (cVar instanceof com.disney.wdpro.facilityui.adapters.parkhours.e) {
                ((com.disney.wdpro.facilityui.adapters.parkhours.e) cVar).j(p2Var);
            } else if (cVar instanceof h) {
                ((h) cVar).f(p2Var);
            }
        }
    }

    public int getItemCount() {
        return ((e) this).items.size();
    }

    public void onViewDetachedFromWindow(RecyclerView.g0 g0Var) {
        g0Var.itemView.clearAnimation();
        super/*androidx.recyclerview.widget.RecyclerView.h*/.onViewDetachedFromWindow(g0Var);
    }
}
