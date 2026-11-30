package com.disney.wdpro.opp.dine.review.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.ItemCountRecyclerModel;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public abstract class BaseItemCountDA implements com.disney.wdpro.commons.adapter.c<ItemCountViewHolder, ItemCountRecyclerModel> {
    public static final int VIEW_TYPE = 2025;

    public class ItemCountViewHolder extends RecyclerView.g0 {
        private TextView itemCountTextView;

        public ItemCountViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(BaseItemCountDA.this.getLayoutId().intValue(), viewGroup, false));
            this.itemCountTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_review_payment_summary_item_count_text);
        }

        protected void bind(ItemCountRecyclerModel itemCountRecyclerModel) {
            this.itemCountTextView.setText(itemCountRecyclerModel.getTotalNumberOfItems());
        }
    }

    abstract Integer getLayoutId();

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public ItemCountViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ItemCountViewHolder(viewGroup);
    }

    public void onBindViewHolder(ItemCountViewHolder itemCountViewHolder, ItemCountRecyclerModel itemCountRecyclerModel) {
        itemCountViewHolder.bind(itemCountRecyclerModel);
    }
}
