package pt;

import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.google.common.collect.u0;
import cu.e;
import cu.i;
import iu.p2;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import ls.n2;
import os.h;
import os.l;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class a extends com.disney.wdpro.commons.adapter.b {
    private final List<g> parkHoursList;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Inject
    public a(@Named("parkHoursAdapter") Map<Integer, com.disney.wdpro.commons.adapter.c> map) {
        this.delegateAdapters = new m1<>();
        for (Map.Entry<Integer, com.disney.wdpro.commons.adapter.c> entry : map.entrySet()) {
            this.delegateAdapters.m(entry.getKey().intValue(), entry.getValue());
        }
        this.parkHoursList = u0.h();
        this.items.add(new l.a());
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    void I(List<g> list) {
        this.items.addAll(list);
    }

    public void J(List<e> list) {
        if (list.isEmpty()) {
            this.parkHoursList.add(new i());
        } else {
            this.parkHoursList.addAll(list);
        }
    }

    public void K(List<cu.a> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.parkHoursList.add(new os.i.a(15507, n2.cb_closed_for_private_event));
        this.parkHoursList.addAll(list);
    }

    public void L(List<cu.a> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.parkHoursList.add(new os.i.a(15506, n2.cb_closed_for_refurbishment));
        this.parkHoursList.addAll(list);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void M() {
        if (this.parkHoursList.isEmpty()) {
            return;
        }
        this.items.removeAll(this.parkHoursList);
        notifyItemRangeRemoved(getItemCount(), this.parkHoursList.size());
        this.parkHoursList.clear();
    }

    public void N() {
        if (this.parkHoursList.isEmpty()) {
            this.parkHoursList.add(new i());
        }
        this.parkHoursList.add(new os.b.a());
        int itemCount = getItemCount();
        I(this.parkHoursList);
        notifyItemRangeInserted(itemCount, this.parkHoursList.size());
    }

    public void O(p2 p2Var) {
        for (int i = 0; i < this.delegateAdapters.p(); i++) {
            com.disney.wdpro.commons.adapter.c cVar = (com.disney.wdpro.commons.adapter.c) this.delegateAdapters.r(i);
            if (cVar instanceof l) {
                ((l) cVar).l(p2Var);
            } else if (cVar instanceof os.e) {
                ((os.e) cVar).k(p2Var);
            } else if (cVar instanceof h) {
                ((h) cVar).h(p2Var);
            }
        }
    }

    @Override // com.disney.wdpro.commons.adapter.e
    public int getItemCount() {
        return this.items.size();
    }

    public void onViewDetachedFromWindow(RecyclerView.f0 f0Var) {
        f0Var.itemView.clearAnimation();
        super.onViewDetachedFromWindow(f0Var);
    }
}
