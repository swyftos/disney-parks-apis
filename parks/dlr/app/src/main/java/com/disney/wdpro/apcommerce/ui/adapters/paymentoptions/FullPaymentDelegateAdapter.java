package com.disney.wdpro.apcommerce.ui.adapters.paymentoptions;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.analytics.AnalyticsCommerceFlow;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.FullPaymentOptionItem;
import com.disney.wdpro.apcommerce.util.PriceUtils;
import com.disney.wdpro.commons.adapter.g;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class FullPaymentDelegateAdapter implements com.disney.wdpro.commons.adapter.c<FullPaymentViewHolder, FullPaymentOptionItem> {
    private final AnalyticsCommerceFlow analyticsCommerceFlow;
    private final PassesResourceManager passesResourceManager;

    public class FullPaymentViewHolder extends RecyclerView.g0 {
        TextView disclaimer;
        TextView textViewPrice;
        TextView totalBeforeTaxLabel;

        public FullPaymentViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_full_payment_text, viewGroup, false));
            this.textViewPrice = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_total_price);
            this.totalBeforeTaxLabel = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textView_total_payment);
            this.disclaimer = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_full_long_description);
        }
    }

    public FullPaymentDelegateAdapter(PassesResourceManager passesResourceManager, AnalyticsCommerceFlow analyticsCommerceFlow) {
        this.passesResourceManager = passesResourceManager;
        this.analyticsCommerceFlow = analyticsCommerceFlow;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public FullPaymentViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new FullPaymentViewHolder(viewGroup);
    }

    public void onBindViewHolder(FullPaymentViewHolder fullPaymentViewHolder, FullPaymentOptionItem fullPaymentOptionItem) {
        String str = this.passesResourceManager.getBrick(PassesResourceConstants.BrickConstants.CURRENCY) + fullPaymentOptionItem.getPrice();
        PriceUtils.setPriceSpannable(str, fullPaymentViewHolder.textViewPrice);
        fullPaymentViewHolder.textViewPrice.setContentDescription(str);
        fullPaymentViewHolder.totalBeforeTaxLabel.setText(this.passesResourceManager.getRenewalsPassDetails("total"));
        fullPaymentViewHolder.disclaimer.setText(this.passesResourceManager.getRenewalsPassDetails("disclaimerFull"));
    }
}
