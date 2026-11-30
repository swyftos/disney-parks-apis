package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.TaxItem;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class TaxDelegateAdapter implements com.disney.wdpro.commons.adapter.c<TaxViewHolder, TaxItem>, com.disney.wdpro.commons.adapter.a<TaxViewHolder, TaxItem> {

    public class TaxViewHolder extends RecyclerView.g0 {
        private String formatString;
        private TextView textViewTax;
        private TextView textViewTaxTitle;

        public TaxViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_tax, viewGroup, false));
            this.textViewTaxTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_tax_title);
            this.textViewTax = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_tax_value);
            this.formatString = viewGroup.getResources().getString(R.string.ticket_sales_price_prefix);
        }

        public String getFormatString() {
            return this.formatString;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(TaxViewHolder taxViewHolder, TaxItem taxItem) {
        ((RecyclerView.g0) taxViewHolder).itemView.setContentDescription(!y.b(taxItem.getContentDescription()) ? taxItem.getContentDescription() : ((RecyclerView.g0) taxViewHolder).itemView.getContext().getString(R.string.accessibility_tax, taxItem.getAccessibilityFormattedString(), ""));
    }

    public TaxViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new TaxViewHolder(viewGroup);
    }

    public void onBindViewHolder(TaxViewHolder taxViewHolder, TaxItem taxItem) {
        taxViewHolder.textViewTax.setText(String.format(taxViewHolder.getFormatString(), taxItem.getFormattedPriceString()));
        if (y.b(taxItem.getTitle())) {
            return;
        }
        taxViewHolder.textViewTaxTitle.setText(taxItem.getTitle());
    }
}
