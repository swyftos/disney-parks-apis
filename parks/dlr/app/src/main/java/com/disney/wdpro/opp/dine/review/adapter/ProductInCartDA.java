package com.disney.wdpro.opp.dine.review.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.CartEntryRecyclerModel;
import com.disney.wdpro.opp.dine.util.OppDineUtils;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class ProductInCartDA implements com.disney.wdpro.commons.adapter.c<ProductInCartViewHolder, CartEntryRecyclerModel> {
    public static final int VIEW_TYPE = 2000;

    public class ProductInCartViewHolder extends RecyclerView.g0 {
        private TextView productPrice;
        private TextView productQuantity;
        private View productQuantityContainer;
        private String productQuantityFormatText;
        private TextView productTitle;
        private View productTitleContainer;

        public ProductInCartViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.opp_review_cart_product_item, viewGroup, false));
            this.productTitleContainer = ((RecyclerView.g0) this).itemView.findViewById(R.id.container_cart_item_title);
            this.productQuantityContainer = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_review_cart_summary_container);
            this.productTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_review_cart_item_title);
            this.productPrice = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_review_cart_item_total_price);
            this.productQuantity = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_review_cart_item_quantity);
            this.productQuantityFormatText = viewGroup.getContext().getResources().getString(R.string.opp_dine_review_cart_product_item_quantity_text);
        }

        protected void bind(CartEntryRecyclerModel cartEntryRecyclerModel) {
            this.productTitle.setText(cartEntryRecyclerModel.getTitle());
            this.productQuantity.setText(String.format(Locale.getDefault(), this.productQuantityFormatText, Integer.valueOf(cartEntryRecyclerModel.getQuantity())));
            this.productPrice.setText(OppDineUtils.getPriceInDecimalFormat(cartEntryRecyclerModel.getTotalPrice()));
        }

        public View getProductQuantityContainer() {
            return this.productQuantityContainer;
        }

        public View getProductTitleContainer() {
            return this.productTitleContainer;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public ProductInCartViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ProductInCartViewHolder(viewGroup);
    }

    public void onBindViewHolder(ProductInCartViewHolder productInCartViewHolder, CartEntryRecyclerModel cartEntryRecyclerModel) {
        productInCartViewHolder.bind(cartEntryRecyclerModel);
    }
}
