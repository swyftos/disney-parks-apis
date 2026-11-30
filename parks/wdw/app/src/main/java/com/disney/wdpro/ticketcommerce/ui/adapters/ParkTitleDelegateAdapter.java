package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.HeaderTitleChangeParkItem;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ParkTitleDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ParkTitleViewHolder, HeaderTitleChangeParkItem>, com.disney.wdpro.commons.adapter.a<ParkTitleViewHolder, HeaderTitleChangeParkItem> {

    public static class ParkTitleViewHolder extends RecyclerView.g0 {
        private TextView description;
        private TextView title;

        ParkTitleViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_park_title_and_description, viewGroup, false));
            this.title = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_title);
            this.description = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_description);
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(ParkTitleViewHolder parkTitleViewHolder, HeaderTitleChangeParkItem headerTitleChangeParkItem) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) parkTitleViewHolder).itemView.getContext());
        if (!y.b(headerTitleChangeParkItem.getAnnounceAccessibilityContent())) {
            dVar.m(headerTitleChangeParkItem.getAnnounceAccessibilityContent());
        }
        parkTitleViewHolder.title.setContentDescription(dVar.toString());
    }

    public ParkTitleViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ParkTitleViewHolder(viewGroup);
    }

    public void onBindViewHolder(ParkTitleViewHolder parkTitleViewHolder, HeaderTitleChangeParkItem headerTitleChangeParkItem) {
        boolean z = (y.b(headerTitleChangeParkItem.getTitle()) && headerTitleChangeParkItem.getTitleRes() == -1) ? false : true;
        boolean z2 = (headerTitleChangeParkItem.getChangeParkDescription() == null || y.b(headerTitleChangeParkItem.getChangeParkDescription())) ? false : true;
        parkTitleViewHolder.title.setVisibility(z ? 0 : 8);
        parkTitleViewHolder.description.setVisibility((z && z2) ? 0 : 8);
        parkTitleViewHolder.title.setText(headerTitleChangeParkItem.getTitle());
        parkTitleViewHolder.description.setText(headerTitleChangeParkItem.getChangeParkDescription());
    }
}
