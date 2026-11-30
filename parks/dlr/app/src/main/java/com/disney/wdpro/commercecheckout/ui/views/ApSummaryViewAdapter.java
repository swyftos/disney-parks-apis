package com.disney.wdpro.commercecheckout.ui.views;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ApSummaryItem;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ApSummaryViewAdapter extends RecyclerView.h<ApSummaryViewHolder> {
    private List<ApSummaryItem> apSummaryItemList;

    public class ApSummaryViewHolder extends RecyclerView.g0 {
        TextView passportName;
        TextView priceInfo;

        public ApSummaryViewHolder(View view) {
            super(view);
            this.passportName = (TextView) view.findViewById(R.id.ap_pass_name);
            this.priceInfo = (TextView) view.findViewById(R.id.ap_pass_price_info);
        }
    }

    public ApSummaryViewAdapter(List<ApSummaryItem> list) {
        this.apSummaryItemList = list;
    }

    private void onBindAccessibilityViewHolder(ApSummaryViewHolder apSummaryViewHolder, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.apSummaryItemList.get(i).getPassportName());
        sb.append(" ");
        String priceInfo = this.apSummaryItemList.get(i).getPriceInfo();
        String string = ((RecyclerView.g0) apSummaryViewHolder).itemView.getContext().getString(R.string.ap_commerce_accessibility_letter_x);
        int quantity = this.apSummaryItemList.get(i).getQuantity();
        ApSummaryItem apSummaryItem = this.apSummaryItemList.get(i);
        sb.append(priceInfo.replace(string, quantity == 1 ? apSummaryItem.getPassLabel() : apSummaryItem.getPassesLabel()));
        ((RecyclerView.g0) apSummaryViewHolder).itemView.setContentDescription(sb.toString());
    }

    public int getItemCount() {
        return this.apSummaryItemList.size();
    }

    public void onBindViewHolder(ApSummaryViewHolder apSummaryViewHolder, int i) {
        apSummaryViewHolder.passportName.setText(this.apSummaryItemList.get(i).getPassportName());
        apSummaryViewHolder.priceInfo.setText(this.apSummaryItemList.get(i).getPriceInfo());
        onBindAccessibilityViewHolder(apSummaryViewHolder, i);
    }

    public ApSummaryViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ApSummaryViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ap_summary_item_layout, viewGroup, false));
    }
}
