package com.disney.wdpro.opp.dine.review.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.CartEntryTitleRecyclerModel;
import com.disney.wdpro.opp.dine.util.OppDineUtils;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class ProductInCartTitleDA implements com.disney.wdpro.commons.adapter.c<ProductInCartTitleViewHolder, CartEntryTitleRecyclerModel> {
    public static final int VIEW_TYPE = 2005;

    class ProductInCartTitleViewHolder extends RecyclerView.g0 {
        private View container;
        private TextView productPrice;
        private TextView productTitle;

        ProductInCartTitleViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.opp_review_cart_product_item_title_view, viewGroup, false));
            this.container = ((RecyclerView.g0) this).itemView.findViewById(R.id.container_cart_item_title);
            this.productTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_review_cart_item_title);
            this.productPrice = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_review_cart_item_price);
        }

        protected void bind(CartEntryTitleRecyclerModel cartEntryTitleRecyclerModel) {
            this.productTitle.setText(cartEntryTitleRecyclerModel.getTitle());
            this.productPrice.setText(OppDineUtils.getPriceInDecimalFormat(cartEntryTitleRecyclerModel.getPrice()));
        }

        View getContainer() {
            return this.container;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public ProductInCartTitleViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ProductInCartTitleViewHolder(viewGroup);
    }

    public void onBindViewHolder(ProductInCartTitleViewHolder productInCartTitleViewHolder, CartEntryTitleRecyclerModel cartEntryTitleRecyclerModel) {
        productInCartTitleViewHolder.bind(cartEntryTitleRecyclerModel);
    }
}
