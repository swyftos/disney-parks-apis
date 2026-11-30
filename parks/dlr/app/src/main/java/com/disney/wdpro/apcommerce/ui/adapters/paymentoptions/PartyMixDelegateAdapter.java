package com.disney.wdpro.apcommerce.ui.adapters.paymentoptions;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.model.QuantitySelectorItem;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.support.widget.CustomItemPicker;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class PartyMixDelegateAdapter implements com.disney.wdpro.commons.adapter.c<PartyMixViewHolder, QuantitySelectorItem> {
    private PartyMixDelegateListener listener;

    public interface PartyMixDelegateListener {
        void onPartyMixQuantityChange(int i, int i2);
    }

    public class PartyMixViewHolder extends RecyclerView.g0 implements View.OnClickListener {
        CustomItemPicker customNumberTicketsPicker;

        public PartyMixViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_ticket_quantity_selector, viewGroup, false));
            CustomItemPicker customItemPickerFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.customNumberTicketsPicker);
            this.customNumberTicketsPicker = customItemPickerFindViewById;
            customItemPickerFindViewById.setPluralsRes(R.plurals.tickets);
            this.customNumberTicketsPicker.j(this);
            this.customNumberTicketsPicker.u();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int adapterPosition = getAdapterPosition();
            if (PartyMixDelegateAdapter.this.listener == null || adapterPosition == -1) {
                return;
            }
            PartyMixDelegateAdapter.this.listener.onPartyMixQuantityChange(adapterPosition, this.customNumberTicketsPicker.getValue());
        }

        public void updatePlusButtonEnabled(boolean z) {
            this.customNumberTicketsPicker.setPlusButtonEnabled(z);
        }
    }

    public PartyMixDelegateAdapter(PartyMixDelegateListener partyMixDelegateListener) {
        this.listener = partyMixDelegateListener;
    }

    private String generateContentDescription(String str, Context context) {
        return str.replace(context.getString(R.string.ticket_sales_cd_hyphen), context.getString(R.string.ticket_sales_cd_through));
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public PartyMixViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new PartyMixViewHolder(viewGroup);
    }

    public void onBindViewHolder(PartyMixViewHolder partyMixViewHolder, QuantitySelectorItem quantitySelectorItem) {
        partyMixViewHolder.customNumberTicketsPicker.m(quantitySelectorItem.getValue());
        String selectorLabelString = quantitySelectorItem.getSelectorLabelString();
        partyMixViewHolder.customNumberTicketsPicker.setItemContentDescription(generateContentDescription(selectorLabelString, ((RecyclerView.g0) partyMixViewHolder).itemView.getContext()));
        partyMixViewHolder.customNumberTicketsPicker.setItemName(selectorLabelString);
        partyMixViewHolder.customNumberTicketsPicker.setMaxItemNumber(quantitySelectorItem.getMaxValue());
        partyMixViewHolder.customNumberTicketsPicker.setMinItemNumber(quantitySelectorItem.getMinValue());
        partyMixViewHolder.customNumberTicketsPicker.setPlusButtonEnabled(quantitySelectorItem.isPlusButtonEnabled());
    }
}
