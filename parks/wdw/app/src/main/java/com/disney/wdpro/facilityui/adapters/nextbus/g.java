package com.disney.wdpro.facilityui.adapters.nextbus;

import androidx.collection.m1;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facility.model.NextBusDestination;
import com.disney.wdpro.facilityui.m2;
import gp.b0;
import gp.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
public class g extends com.disney.wdpro.commons.adapter.b {
    public static final int DESTINATION_ERROR_VIEW_TYPE = 2203;
    public static final int DESTINATION_FOOTER_VIEW_TYPE = 2202;
    public static final int DESTINATION_TITLE_VIEW_TYPE = 2201;
    public static final int DESTINATION_VIEW_TYPE = 2200;
    private final List<b0> destinations;
    private final b titleItem = new b(DESTINATION_TITLE_VIEW_TYPE);
    private final b footerItem = new b(DESTINATION_FOOTER_VIEW_TYPE);
    private final b errorItem = new b(DESTINATION_ERROR_VIEW_TYPE);

    class a implements Function<NextBusDestination, i> {
        private int rowIndex = 1;
        final /* synthetic */ List val$items;

        a(List list) {
            this.val$items = list;
        }

        @Override // java.util.function.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i apply(NextBusDestination nextBusDestination) {
            int i = this.rowIndex;
            this.rowIndex = i + 1;
            return new i(nextBusDestination, i, this.val$items.size());
        }
    }

    public static class b implements com.disney.wdpro.commons.adapter.g {
        private boolean connectionAvailable;
        private final int viewType;

        public b(int i) {
            this.viewType = i;
        }

        public boolean a() {
            return this.connectionAvailable;
        }

        public void b(boolean z) {
            this.connectionAvailable = z;
        }

        public int getViewType() {
            return this.viewType;
        }
    }

    @Inject
    public g(d dVar, z zVar, l lVar) {
        m1 m1Var = new m1();
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = m1Var;
        m1Var.k(DESTINATION_VIEW_TYPE, dVar);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(DESTINATION_TITLE_VIEW_TYPE, new com.disney.wdpro.facilityui.adapters.nextbus.b(m2.view_bus_stop_title));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(DESTINATION_FOOTER_VIEW_TYPE, new com.disney.wdpro.facilityui.adapters.nextbus.b(m2.view_bus_stop_footer));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(DESTINATION_ERROR_VIEW_TYPE, new com.disney.wdpro.facilityui.adapters.nextbus.a(m2.view_bus_stop_error, lVar));
        this.destinations = (List) jm0.i.b(zVar.b());
    }

    private List<i> b0(List<NextBusDestination> list) {
        return (List) list.stream().map(new a(list)).collect(Collectors.toList());
    }

    private List<NextBusDestination> c0(List<NextBusDestination> list) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (NextBusDestination nextBusDestination : list) {
            map.put(nextBusDestination.getId(), nextBusDestination);
        }
        for (b0 b0Var : this.destinations) {
            if (map.containsKey(b0Var.getFacilityId())) {
                arrayList.add((NextBusDestination) map.get(b0Var.getFacilityId()));
            }
        }
        return arrayList;
    }

    public void clearItems() {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        notifyDataSetChanged();
    }

    public void d0(boolean z) {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        this.errorItem.b(z);
        ((com.disney.wdpro.commons.adapter.e) this).items.add(this.errorItem);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return ((com.disney.wdpro.commons.adapter.e) this).items.size();
    }

    public List<com.disney.wdpro.commons.adapter.g> getItems() {
        return ((com.disney.wdpro.commons.adapter.e) this).items;
    }

    public void setItems(List<NextBusDestination> list) {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        ((com.disney.wdpro.commons.adapter.e) this).items.add(this.titleItem);
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(b0(c0(list)));
        ((com.disney.wdpro.commons.adapter.e) this).items.add(this.footerItem);
        notifyDataSetChanged();
    }
}
