package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class PricePerCountDelegateAdapter implements com.disney.wdpro.commons.adapter.c<PricePerCountViewHolder, PricePerCountItem>, com.disney.wdpro.commons.adapter.a<PricePerCountViewHolder, PricePerCountItem> {

    public static class PricePerCountViewHolder extends RecyclerView.g0 {
        private FrameLayout frameLayoutCurrentSelections;
        private TextView pricePerCountText;

        PricePerCountViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_selectect_ticket_price_per_count, viewGroup, false));
            this.frameLayoutCurrentSelections = (FrameLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.frame_layout_current_selections);
            this.pricePerCountText = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.ticket_price_per_count);
        }
    }

    private String buildPricePerCountText(Context context, PricePerCountItem pricePerCountItem) {
        return pricePerCountItem.isDisplayPrice() ? context.getString(R.string.ticket_configure_selected_ticket_age_group, Integer.valueOf(pricePerCountItem.getCount()), pricePerCountItem.getAgeGroupText(), pricePerCountItem.getFormattedPrice()) : context.getString(R.string.modifications_change_number_of_days_selected_ticket_age_group, Integer.valueOf(pricePerCountItem.getCount()), pricePerCountItem.getAgeGroupText());
    }

    private SpannableString getSpannableString(Context context, PricePerCountItem pricePerCountItem) {
        SpannableString spannableString = new SpannableString(!y.b(pricePerCountItem.getPricePerCount()) ? pricePerCountItem.getPricePerCount() : buildPricePerCountText(context, pricePerCountItem));
        spannableString.setSpan(new StyleSpan(1), 0, String.valueOf(pricePerCountItem.getCount()).length(), 0);
        return spannableString;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(PricePerCountViewHolder pricePerCountViewHolder, PricePerCountItem pricePerCountItem) {
        pricePerCountViewHolder.frameLayoutCurrentSelections.setContentDescription(pricePerCountItem.getContentDescription());
    }

    public PricePerCountViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new PricePerCountViewHolder(viewGroup);
    }

    public void onBindViewHolder(PricePerCountViewHolder pricePerCountViewHolder, PricePerCountItem pricePerCountItem) {
        pricePerCountViewHolder.pricePerCountText.setVisibility(pricePerCountItem.getCount() > 0 ? 0 : 8);
        pricePerCountViewHolder.pricePerCountText.setText(getSpannableString(((RecyclerView.g0) pricePerCountViewHolder).itemView.getContext(), pricePerCountItem));
    }
}
