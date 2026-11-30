package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OppDineUtils;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductPriceModel;
import com.disney.wdpro.opp.dine.ui.model.PromoLineItemRecyclerModel;
import com.google.common.base.y;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public abstract class BasePromoLineItemDA implements com.disney.wdpro.commons.adapter.c<PromoLineItemViewHolder, PromoLineItemRecyclerModel> {
    public static final int VIEW_TYPE = 2103;
    private ActionListener actions;

    public interface ActionListener {
        void onSeeOfferDetails(String str);
    }

    class PromoLineItemViewHolder extends RecyclerView.g0 implements View.OnClickListener {
        private final String priceFormat;
        private final String priceFormatNegative;
        private final TextView promoName;
        private final TextView promoValue;

        PromoLineItemViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(BasePromoLineItemDA.this.getLayoutId().intValue(), viewGroup, false));
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            this.priceFormatNegative = context.getString(R.string.opp_dine_common_price_format_negative);
            this.priceFormat = context.getString(R.string.opp_dine_common_price_format);
            TextView textView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_review_cart_item_promo_title);
            this.promoName = textView;
            textView.setOnClickListener(this);
            this.promoValue = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_review_cart_item_promo_value);
        }

        private String getDollarsAndCentsWithFormat(ProductPriceModel productPriceModel) {
            return String.format(Locale.getDefault(), productPriceModel.isNegativePrice() ? this.priceFormatNegative : this.priceFormat, Integer.valueOf(productPriceModel.getDollarsAbs()), Integer.valueOf(productPriceModel.getCentsAbs()));
        }

        protected void bind(PromoLineItemRecyclerModel promoLineItemRecyclerModel) {
            ((RecyclerView.g0) this).itemView.setTag(promoLineItemRecyclerModel.getId());
            String description = promoLineItemRecyclerModel.getDescription();
            TextView textView = this.promoName;
            if (y.b(description)) {
                description = OppStringUtils.EMPTY_STRING;
            }
            textView.setText(description);
            if (!promoLineItemRecyclerModel.isShowDiscountAmount()) {
                this.promoValue.setVisibility(8);
            } else {
                this.promoValue.setVisibility(0);
                this.promoValue.setText(getDollarsAndCentsWithFormat(OppDineUtils.getPriceInDollarsAndCentsFormat(promoLineItemRecyclerModel.isRefunded() ? Math.abs(promoLineItemRecyclerModel.getDiscountAmount()) : promoLineItemRecyclerModel.getDiscountAmount())));
            }
        }

        public TextView getPromoValueTextView() {
            return this.promoValue;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BasePromoLineItemDA.this.actions != null) {
                BasePromoLineItemDA.this.actions.onSeeOfferDetails((String) ((RecyclerView.g0) this).itemView.getTag());
            }
        }

        public void setViewAccessibility(CharSequence charSequence) {
            ((RecyclerView.g0) this).itemView.setContentDescription(charSequence);
        }
    }

    public BasePromoLineItemDA(ActionListener actionListener) {
        this.actions = actionListener;
    }

    abstract Integer getLayoutId();

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public PromoLineItemViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new PromoLineItemViewHolder(viewGroup);
    }

    public void onBindViewHolder(PromoLineItemViewHolder promoLineItemViewHolder, PromoLineItemRecyclerModel promoLineItemRecyclerModel) {
        promoLineItemViewHolder.bind(promoLineItemRecyclerModel);
    }
}
