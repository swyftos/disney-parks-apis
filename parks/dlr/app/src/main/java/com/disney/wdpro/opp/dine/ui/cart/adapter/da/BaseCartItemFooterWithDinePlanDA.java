package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OppDineUtils;
import com.disney.wdpro.opp.dine.ui.model.CartItemFooterRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.CartItemFooterWithDinePlanRecyclerModel;
import com.disney.wdpro.opp.dine.ui.util.DinePlanCouponStringUtils;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public abstract class BaseCartItemFooterWithDinePlanDA extends DinePlanCartItemFooterBaseDA implements com.disney.wdpro.commons.adapter.c<CartItemFooterWithDinePlanViewHolder, CartItemFooterWithDinePlanRecyclerModel> {
    public static final int VIEW_TYPE = 2022;

    class CartItemFooterWithDinePlanViewHolder extends DinePlanCartItemFooterBaseDA.CartItemFooterViewHolder {
        private final int marginText;
        private final TextView modifierPriceTextView;
        private final String negativeModifierExtraPriceFormat;
        private final String negativePrimaryTextFormat;
        private final TextView perEntreeTextView;
        private final String positiveModifierExtraPriceFormat;

        CartItemFooterWithDinePlanViewHolder(ViewGroup viewGroup) {
            super(viewGroup);
            this.perEntreeTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_cart_item_total_per_entree);
            this.modifierPriceTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_cart_item_footer_modifier_price);
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            this.positiveModifierExtraPriceFormat = context.getString(R.string.opp_dine_cart_item_footer_positive_modifier_extra_price);
            this.negativeModifierExtraPriceFormat = context.getString(R.string.opp_dine_cart_item_footer_negative_modifier_extra_price);
            this.negativePrimaryTextFormat = context.getString(R.string.opp_dine_cart_item_footer_negative_primary_text);
            this.marginText = ((RecyclerView.g0) this).itemView.getResources().getDimensionPixelSize(R.dimen.margin_medium);
        }

        protected void bind(CartItemFooterWithDinePlanRecyclerModel cartItemFooterWithDinePlanRecyclerModel) {
            super.bind((CartItemFooterRecyclerModel) cartItemFooterWithDinePlanRecyclerModel);
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            int i = 0;
            if (cartItemFooterWithDinePlanRecyclerModel.shouldDisplayEntitlementCount()) {
                String itemString = DinePlanCouponStringUtils.getItemString(context.getResources(), cartItemFooterWithDinePlanRecyclerModel.getCartItemType(), cartItemFooterWithDinePlanRecyclerModel.getEntitlementCount());
                if (cartItemFooterWithDinePlanRecyclerModel.isRefunded()) {
                    itemString = String.format(this.negativePrimaryTextFormat, itemString);
                }
                this.primaryText.setText(itemString);
                this.primaryText.setVisibility(0);
                if (cartItemFooterWithDinePlanRecyclerModel.hasToShowPerEntree()) {
                    this.perEntreeTextView.setVisibility(0);
                }
            } else {
                this.primaryText.setVisibility(8);
                this.perEntreeTextView.setVisibility(8);
            }
            String str = cartItemFooterWithDinePlanRecyclerModel.isModifiersPriceNegative() ? this.negativeModifierExtraPriceFormat : this.positiveModifierExtraPriceFormat;
            if (cartItemFooterWithDinePlanRecyclerModel.showModifiersExtraPrice()) {
                this.modifierPriceTextView.setText(String.format(str, OppDineUtils.getFormattedPrice(Math.abs(cartItemFooterWithDinePlanRecyclerModel.getModifiersExtraPrice()))));
                this.modifierPriceTextView.setVisibility(0);
                if (cartItemFooterWithDinePlanRecyclerModel.hasToShowPerEntree()) {
                    i = this.marginText;
                }
            } else {
                this.modifierPriceTextView.setVisibility(8);
            }
            ((ViewGroup.MarginLayoutParams) this.modifierPriceTextView.getLayoutParams()).bottomMargin = i;
        }
    }

    public BaseCartItemFooterWithDinePlanDA() {
        super(null);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public BaseCartItemFooterWithDinePlanDA(DinePlanCartItemFooterBaseDA.CartItemFooterViewActions cartItemFooterViewActions) {
        super(cartItemFooterViewActions);
    }

    public CartItemFooterWithDinePlanViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new CartItemFooterWithDinePlanViewHolder(viewGroup);
    }

    public void onBindViewHolder(CartItemFooterWithDinePlanViewHolder cartItemFooterWithDinePlanViewHolder, CartItemFooterWithDinePlanRecyclerModel cartItemFooterWithDinePlanRecyclerModel) {
        cartItemFooterWithDinePlanViewHolder.bind(cartItemFooterWithDinePlanRecyclerModel);
    }
}
