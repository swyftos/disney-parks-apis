package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OppDineUtils;
import com.disney.wdpro.opp.dine.ui.model.CartItemFooterIncludedWithMealsRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.CartItemFooterRecyclerModel;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public abstract class BaseCartItemFooterIncludedDA extends DinePlanCartItemFooterBaseDA implements com.disney.wdpro.commons.adapter.c<CartItemFooterIncludedViewHolder, CartItemFooterIncludedWithMealsRecyclerModel> {
    public static final int VIEW_TYPE = 2023;

    class CartItemFooterIncludedViewHolder extends DinePlanCartItemFooterBaseDA.CartItemFooterViewHolder {
        private final TextView modifierPriceTextView;
        private final String negativeModifierExtraPriceFormat;
        private final String positiveModifierExtraPriceFormat;

        CartItemFooterIncludedViewHolder(ViewGroup viewGroup) {
            super(viewGroup);
            this.modifierPriceTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_cart_item_footer_modifier_price);
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            this.positiveModifierExtraPriceFormat = context.getString(R.string.opp_dine_cart_item_footer_positive_modifier_extra_price);
            this.negativeModifierExtraPriceFormat = context.getString(R.string.opp_dine_cart_item_footer_negative_modifier_extra_price);
        }

        protected void bind(CartItemFooterIncludedWithMealsRecyclerModel cartItemFooterIncludedWithMealsRecyclerModel) {
            super.bind((CartItemFooterRecyclerModel) cartItemFooterIncludedWithMealsRecyclerModel);
            this.primaryText.setText(cartItemFooterIncludedWithMealsRecyclerModel.getLabel(((RecyclerView.g0) this).itemView.getContext()));
            if (!cartItemFooterIncludedWithMealsRecyclerModel.showModifiersExtraPrice()) {
                this.modifierPriceTextView.setVisibility(8);
                return;
            }
            int modifiersExtraPrice = cartItemFooterIncludedWithMealsRecyclerModel.getModifiersExtraPrice();
            this.modifierPriceTextView.setText(String.format(modifiersExtraPrice < 0 ? this.negativeModifierExtraPriceFormat : this.positiveModifierExtraPriceFormat, OppDineUtils.getFormattedPrice(Math.abs(modifiersExtraPrice))));
            this.modifierPriceTextView.setVisibility(0);
        }
    }

    public BaseCartItemFooterIncludedDA() {
        super(null);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public BaseCartItemFooterIncludedDA(DinePlanCartItemFooterBaseDA.CartItemFooterViewActions cartItemFooterViewActions) {
        super(cartItemFooterViewActions);
    }

    public CartItemFooterIncludedViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new CartItemFooterIncludedViewHolder(viewGroup);
    }

    public void onBindViewHolder(CartItemFooterIncludedViewHolder cartItemFooterIncludedViewHolder, CartItemFooterIncludedWithMealsRecyclerModel cartItemFooterIncludedWithMealsRecyclerModel) {
        cartItemFooterIncludedViewHolder.bind(cartItemFooterIncludedWithMealsRecyclerModel);
    }
}
