package com.disney.wdpro.ticketcommerce.ui.adapters;

import androidx.collection.m1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.ui.model.ParkAdapterOptions;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ParkItem;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ParkAdapter extends BaseCommerceRecyclerViewAdapter implements ParkViewDelegateAdapter.ParkDelegateListener {
    private ParkAdapterListener listener;
    private ParkAdapterOptions parkAdapterOptions;
    private ParkViewDelegateAdapter parkViewDelegateAdapter;
    private TicketCommerceResourceProvider ticketCommerceResourceProvider;
    private x time;

    public interface ParkAdapterListener {
        void onParkSelected(ParkItem parkItem);
    }

    public ParkAdapter(ParkAdapterListener parkAdapterListener, TicketCommerceResourceProvider ticketCommerceResourceProvider, ParkAdapterOptions parkAdapterOptions, x xVar) {
        this.listener = parkAdapterListener;
        this.ticketCommerceResourceProvider = ticketCommerceResourceProvider;
        this.parkAdapterOptions = parkAdapterOptions;
        this.time = xVar;
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = new m1();
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters = new m1();
        initDelegateAdapters();
    }

    private void initDelegateAdapters() {
        ParkViewDelegateAdapter parkViewDelegateAdapter = new ParkViewDelegateAdapter(this, this.ticketCommerceResourceProvider, this.parkAdapterOptions, this.time);
        this.parkViewDelegateAdapter = parkViewDelegateAdapter;
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.PARK_ITEM, parkViewDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.PARK_ITEM, this.parkViewDelegateAdapter);
    }

    public void addParks(List<ParkItem> list) {
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(list);
        notifyDataSetChanged();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ParkViewDelegateAdapter.ParkDelegateListener
    public void onParkSelected(int i, boolean z) {
        ParkItem parkItem = (ParkItem) ((com.disney.wdpro.commons.adapter.e) this).items.get(i);
        if (parkItem.isSelected() || !parkItem.isEligible()) {
            return;
        }
        ParkAdapterListener parkAdapterListener = this.listener;
        if (parkAdapterListener != null) {
            parkAdapterListener.onParkSelected(parkItem);
        }
        for (com.disney.wdpro.commons.adapter.g gVar : ((com.disney.wdpro.commons.adapter.e) this).items) {
            if (gVar instanceof ParkItem) {
                ParkItem parkItem2 = (ParkItem) gVar;
                if (parkItem2.isSelected()) {
                    parkItem2.setSelected(false);
                    notifyItemChanged(((com.disney.wdpro.commons.adapter.e) this).items.indexOf(parkItem2));
                    break;
                }
            }
        }
        parkItem.setSelected(true);
        notifyItemChanged(i);
    }

    public void removeAll() {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
    }
}
