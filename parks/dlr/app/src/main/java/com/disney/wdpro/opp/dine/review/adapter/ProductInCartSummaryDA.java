package com.disney.wdpro.opp.dine.review.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.CartEntrySummaryRecyclerModel;
import com.disney.wdpro.opp.dine.util.OppDineUtils;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class ProductInCartSummaryDA implements com.disney.wdpro.commons.adapter.c<ProductInCartSummaryViewHolder, CartEntrySummaryRecyclerModel> {
    public static final int VIEW_TYPE = 2006;

    public class ProductInCartSummaryViewHolder extends RecyclerView.g0 {
        private View container;
        private TextView productQuantity;
        private String productQuantityFormatText;
        private TextView totalPrice;

        public ProductInCartSummaryViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.opp_review_cart_product_item_summary_view, viewGroup, false));
            this.container = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_review_cart_summary_container);
            this.totalPrice = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_review_cart_item_total_price);
            this.productQuantity = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_review_cart_item_quantity);
            this.productQuantityFormatText = viewGroup.getContext().getResources().getString(R.string.opp_dine_review_cart_product_item_quantity_text);
        }

        protected void bind(CartEntrySummaryRecyclerModel cartEntrySummaryRecyclerModel) {
            this.productQuantity.setText(String.format(Locale.getDefault(), this.productQuantityFormatText, Integer.valueOf(cartEntrySummaryRecyclerModel.getQuantity())));
            this.totalPrice.setText(OppDineUtils.getPriceInDecimalFormat(cartEntrySummaryRecyclerModel.getTotalPrice()));
        }

        View getContainer() {
            return this.container;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public ProductInCartSummaryViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ProductInCartSummaryViewHolder(viewGroup);
    }

    public void onBindViewHolder(ProductInCartSummaryViewHolder productInCartSummaryViewHolder, CartEntrySummaryRecyclerModel cartEntrySummaryRecyclerModel) {
        productInCartSummaryViewHolder.bind(cartEntrySummaryRecyclerModel);
    }
}
