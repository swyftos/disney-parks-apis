package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.CurrentSelectionSubtotalItem;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class CurrentSelectionSubtotalDelegateAdapter implements com.disney.wdpro.commons.adapter.c<CurrentSelectionSubtotalViewHolder, CurrentSelectionSubtotalItem>, com.disney.wdpro.commons.adapter.a<CurrentSelectionSubtotalViewHolder, CurrentSelectionSubtotalItem> {
    private NumberFormat formatter = NumberFormat.getCurrencyInstance();

    public class CurrentSelectionSubtotalViewHolder extends RecyclerView.g0 {
        private String formatString;
        private TextView textViewCurrentSelectionSubtotal;

        public CurrentSelectionSubtotalViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_current_selection_subtotal, viewGroup, false));
            this.textViewCurrentSelectionSubtotal = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_current_selection_subtotal);
            this.formatString = viewGroup.getResources().getString(R.string.ticket_sales_price_prefix);
        }

        public String formatPrice(BigDecimal bigDecimal) {
            NumberFormat numberInstance = NumberFormat.getNumberInstance();
            numberInstance.setMaximumFractionDigits(2);
            numberInstance.setMinimumFractionDigits(2);
            return numberInstance.format(bigDecimal);
        }

        public String getFormatString() {
            return this.formatString;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(CurrentSelectionSubtotalViewHolder currentSelectionSubtotalViewHolder, CurrentSelectionSubtotalItem currentSelectionSubtotalItem) {
        currentSelectionSubtotalViewHolder.textViewCurrentSelectionSubtotal.setContentDescription(((RecyclerView.g0) currentSelectionSubtotalViewHolder).itemView.getContext().getString(R.string.accessibility_current_selection_subtotal, this.formatter.format(currentSelectionSubtotalItem.getSubtotal()), ""));
    }

    public CurrentSelectionSubtotalViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new CurrentSelectionSubtotalViewHolder(viewGroup);
    }

    public void onBindViewHolder(CurrentSelectionSubtotalViewHolder currentSelectionSubtotalViewHolder, CurrentSelectionSubtotalItem currentSelectionSubtotalItem) {
        ((RecyclerView.g0) currentSelectionSubtotalViewHolder).itemView.setFocusable(true);
        currentSelectionSubtotalViewHolder.textViewCurrentSelectionSubtotal.setText(String.format(currentSelectionSubtotalViewHolder.getFormatString(), currentSelectionSubtotalViewHolder.formatPrice(currentSelectionSubtotalItem.getSubtotal())));
    }
}
