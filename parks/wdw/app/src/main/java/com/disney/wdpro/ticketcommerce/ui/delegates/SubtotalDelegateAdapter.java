package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.SubtotalItem;
import com.disney.wdpro.ticketcommerce.util.prices.PriceUtils;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class SubtotalDelegateAdapter implements com.disney.wdpro.commons.adapter.c<SubtotalViewHolder, SubtotalItem>, com.disney.wdpro.commons.adapter.a<SubtotalViewHolder, SubtotalItem> {
    private int smallFontSize = 0;

    public class SubtotalViewHolder extends RecyclerView.g0 {
        private RelativeLayout relativeLayoutSubtotal;
        private TextView textViewPolicies;
        private TextView textViewSubtotal;

        public SubtotalViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_subtotal_section, viewGroup, false));
            this.relativeLayoutSubtotal = (RelativeLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.rl_subtotal);
            this.textViewSubtotal = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_subtotal_value);
            this.textViewPolicies = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_subtotal_description);
            SubtotalDelegateAdapter.this.smallFontSize = viewGroup.getResources().getDimensionPixelSize(R.dimen.font_size_16);
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(SubtotalViewHolder subtotalViewHolder, SubtotalItem subtotalItem) {
        subtotalViewHolder.relativeLayoutSubtotal.setContentDescription(((RecyclerView.g0) subtotalViewHolder).itemView.getContext().getString(R.string.accessibility_subtotal, subtotalItem.getFormattedSubtotal()));
        subtotalViewHolder.textViewPolicies.setContentDescription(subtotalItem.getContentDescription());
    }

    public SubtotalViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new SubtotalViewHolder(viewGroup);
    }

    public void onBindViewHolder(SubtotalViewHolder subtotalViewHolder, SubtotalItem subtotalItem) {
        subtotalViewHolder.textViewSubtotal.setText(PriceUtils.createSalesPriceValueSpannable(subtotalItem.getFormattedSubtotal(), this.smallFontSize));
        subtotalViewHolder.textViewPolicies.setText(subtotalItem.getDisclaimerPolicies());
    }
}
