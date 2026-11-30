package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.DisclaimerItem;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class DisclaimerDelegateAdapter implements com.disney.wdpro.commons.adapter.c<DisclaimerViewHolder, DisclaimerItem>, com.disney.wdpro.commons.adapter.a<DisclaimerViewHolder, DisclaimerItem> {

    public class DisclaimerViewHolder extends RecyclerView.g0 {
        private TextView disclaimerMessage;

        public DisclaimerViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_disclaimer_message, viewGroup, false));
            this.disclaimerMessage = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_disclaimer_message);
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(DisclaimerViewHolder disclaimerViewHolder, DisclaimerItem disclaimerItem) {
    }

    public DisclaimerViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new DisclaimerViewHolder(viewGroup);
    }

    public void onBindViewHolder(DisclaimerViewHolder disclaimerViewHolder, DisclaimerItem disclaimerItem) {
        disclaimerViewHolder.disclaimerMessage.setText(disclaimerItem.getDisclaimerText());
    }
}
