package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.ParkAdapterOptions;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ChangeParkItem;
import com.disney.wdpro.ticketcommerce.ui.viewitems.ParkItem;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ParkDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ParkSelectionViewHolder, ChangeParkItem> {
    private ParkDelegateListener listener;
    private ParkAdapterOptions parkAdapterOptions;
    private TicketCommerceResourceProvider ticketCommerceResourceProvider;
    private x time;

    public interface ParkDelegateListener {
        void onParkSelected(ParkItem parkItem, int i);
    }

    public class ParkSelectionViewHolder extends RecyclerView.g0 implements ParkAdapter.ParkAdapterListener {
        private ParkAdapter adapter;
        private LinearLayoutManager linearLayoutManager;
        private RecyclerView.v onScrollListener;
        private RecyclerView recyclerView;

        public ParkSelectionViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_park_selection_one_day_ticket, viewGroup, false));
            this.adapter = new ParkAdapter(this, ParkDelegateAdapter.this.ticketCommerceResourceProvider, ParkDelegateAdapter.this.parkAdapterOptions, ParkDelegateAdapter.this.time);
            this.recyclerView = ((RecyclerView.g0) this).itemView.findViewById(R.id.recyclerView);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(((RecyclerView.g0) this).itemView.getContext(), 1, false);
            this.linearLayoutManager = linearLayoutManager;
            this.recyclerView.setLayoutManager(linearLayoutManager);
            this.recyclerView.setAdapter(this.adapter);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void restoreState(ChangeParkItem changeParkItem) {
            if (changeParkItem.getRecyclerViewState() != null) {
                this.linearLayoutManager.onRestoreInstanceState(changeParkItem.getRecyclerViewState());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setupOnScrollListener(final ChangeParkItem changeParkItem) {
            if (this.onScrollListener == null) {
                RecyclerView.v vVar = new RecyclerView.v() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.ParkDelegateAdapter.ParkSelectionViewHolder.1
                    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                        super.onScrollStateChanged(recyclerView, i);
                        if (i == 0) {
                            changeParkItem.setRecyclerViewState(ParkSelectionViewHolder.this.linearLayoutManager.onSaveInstanceState());
                        }
                    }
                };
                this.onScrollListener = vVar;
                this.recyclerView.addOnScrollListener(vVar);
            }
        }

        @Override // com.disney.wdpro.ticketcommerce.ui.adapters.ParkAdapter.ParkAdapterListener
        public void onParkSelected(ParkItem parkItem) {
            int adapterPosition = getAdapterPosition();
            if (ParkDelegateAdapter.this.listener == null || adapterPosition == -1) {
                return;
            }
            ParkDelegateAdapter.this.listener.onParkSelected(parkItem, adapterPosition);
        }
    }

    public ParkDelegateAdapter(ParkDelegateListener parkDelegateListener, TicketCommerceResourceProvider ticketCommerceResourceProvider, ParkAdapterOptions parkAdapterOptions, x xVar) {
        this.listener = parkDelegateListener;
        this.ticketCommerceResourceProvider = ticketCommerceResourceProvider;
        this.parkAdapterOptions = parkAdapterOptions;
        this.time = xVar;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public ParkSelectionViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ParkSelectionViewHolder(viewGroup);
    }

    public void onBindViewHolder(ParkSelectionViewHolder parkSelectionViewHolder, ChangeParkItem changeParkItem) {
        parkSelectionViewHolder.adapter.removeAll();
        parkSelectionViewHolder.adapter.addParks(changeParkItem.getParkItemList());
        parkSelectionViewHolder.setupOnScrollListener(changeParkItem);
        parkSelectionViewHolder.restoreState(changeParkItem);
    }
}
