package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OppDineUtils;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductPriceModel;
import com.disney.wdpro.opp.dine.ui.model.CartItemFooterCashRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.CartItemFooterRecyclerModel;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public abstract class BaseCartItemFooterCashDA extends DinePlanCartItemFooterBaseDA implements com.disney.wdpro.commons.adapter.c<CartItemFooterCashViewHolder, CartItemFooterCashRecyclerModel> {
    public static final int VIEW_TYPE = 2021;

    class CartItemFooterCashViewHolder extends DinePlanCartItemFooterBaseDA.CartItemFooterViewHolder {
        private String fractionFormat;
        private String integralFormat;
        private String integralFormatNegative;

        CartItemFooterCashViewHolder(ViewGroup viewGroup) {
            super(viewGroup);
            Context context = viewGroup.getContext();
            this.integralFormat = context.getString(R.string.opp_dine_menu_price_integral_format);
            this.integralFormatNegative = context.getString(R.string.opp_dine_menu_price_integral_format_negative);
            this.fractionFormat = context.getString(R.string.opp_dine_menu_price_fraction_format);
            this.secondaryText.setVisibility(0);
        }

        protected void bind(CartItemFooterCashRecyclerModel cartItemFooterCashRecyclerModel) {
            super.bind((CartItemFooterRecyclerModel) cartItemFooterCashRecyclerModel);
            ProductPriceModel priceInDollarsAndCentsFormat = OppDineUtils.getPriceInDollarsAndCentsFormat(cartItemFooterCashRecyclerModel.hasDiscount() ? cartItemFooterCashRecyclerModel.getDiscountedPrice() : cartItemFooterCashRecyclerModel.getTotalPrice());
            if (priceInDollarsAndCentsFormat.isNegativePrice()) {
                TextView textView = this.primaryText;
                Locale locale = Locale.US;
                textView.setText(String.format(locale, this.integralFormatNegative, Integer.valueOf(priceInDollarsAndCentsFormat.getDollarsAbs())));
                this.secondaryText.setText(String.format(locale, this.fractionFormat, Integer.valueOf(priceInDollarsAndCentsFormat.getCentsAbs())));
                return;
            }
            TextView textView2 = this.primaryText;
            Locale locale2 = Locale.US;
            textView2.setText(String.format(locale2, this.integralFormat, Integer.valueOf(priceInDollarsAndCentsFormat.getDollars())));
            this.secondaryText.setText(String.format(locale2, this.fractionFormat, Integer.valueOf(priceInDollarsAndCentsFormat.getCents())));
        }
    }

    public BaseCartItemFooterCashDA() {
        super(null);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public BaseCartItemFooterCashDA(DinePlanCartItemFooterBaseDA.CartItemFooterViewActions cartItemFooterViewActions) {
        super(cartItemFooterViewActions);
    }

    public CartItemFooterCashViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new CartItemFooterCashViewHolder(viewGroup);
    }

    public void onBindViewHolder(CartItemFooterCashViewHolder cartItemFooterCashViewHolder, CartItemFooterCashRecyclerModel cartItemFooterCashRecyclerModel) {
        cartItemFooterCashViewHolder.bind(cartItemFooterCashRecyclerModel);
    }
}
