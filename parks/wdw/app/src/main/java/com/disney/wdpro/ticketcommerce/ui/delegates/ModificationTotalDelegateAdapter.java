package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.bookingservices.model.Currency;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.model.TotalModuleItem;
import com.disney.wdpro.ticketcommerce.util.prices.PriceUtils;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ModificationTotalDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ModificationTotalViewHolder, TotalModuleItem>, com.disney.wdpro.commons.adapter.a<ModificationTotalViewHolder, TotalModuleItem> {

    public class ModificationTotalViewHolder extends RecyclerView.g0 {
        private TextView fromPriceTextView;
        private int smallFontSize;
        private TextView subTotalTitle;
        private TextView subTotalValue;
        private TextView taxTitle;
        private TextView taxValue;
        private TextView totalCurrencyDescription;
        private TextView totalValue;
        private TextView totalValueTitle;

        public ModificationTotalViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_hub_total_module, viewGroup, false));
            this.subTotalTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_subtotal_title);
            this.subTotalValue = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_subtotal_value);
            this.subTotalValue = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_subtotal_value);
            this.taxTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_tax_title);
            this.taxValue = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_tax_value);
            this.fromPriceTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.from_price_textView);
            this.totalValue = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_total_value);
            this.totalCurrencyDescription = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_total_description);
            this.totalValueTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_total_title);
            this.smallFontSize = viewGroup.getResources().getDimensionPixelSize(R.dimen.font_size_16);
        }

        public void bind(TotalModuleItem totalModuleItem) {
            String totalTitle = totalModuleItem.getTotalTitle();
            String totalCurrencyDescription = totalModuleItem.getTotalCurrencyDescription();
            String subtotalTitle = totalModuleItem.getSubtotalTitle();
            String taxTitle = totalModuleItem.getTaxTitle();
            if (totalModuleItem.getFormattedTax() != null) {
                this.taxValue.setText(totalModuleItem.getFormattedTax());
            }
            if (subtotalTitle != null && !"".equals(subtotalTitle)) {
                this.subTotalTitle.setText(subtotalTitle);
            }
            if (taxTitle != null && !"".equals(taxTitle)) {
                this.taxTitle.setText(taxTitle);
            }
            if (totalTitle != null && !"".equals(totalTitle)) {
                this.totalValueTitle.setText(totalTitle);
            }
            if (totalCurrencyDescription == null || "".equals(totalCurrencyDescription)) {
                this.totalCurrencyDescription.setText(((RecyclerView.g0) this).itemView.getContext().getString(R.string.modifications_hub_module_total_disclaimer_format, totalModuleItem.getCurrency()));
            } else {
                this.totalCurrencyDescription.setText(totalCurrencyDescription);
            }
            this.subTotalValue.setText(totalModuleItem.getFormattedSubtotal());
            this.taxTitle.setVisibility(totalModuleItem.getFormattedTax() != null ? 0 : 8);
            this.taxValue.setVisibility(totalModuleItem.getFormattedTax() != null ? 0 : 8);
            this.totalValue.setText(PriceUtils.createPriceValueSpannable(totalModuleItem.getFormattedTotal(), this.smallFontSize));
            this.fromPriceTextView.setVisibility(totalModuleItem.getEnableFromPricing() ? 0 : 8);
            this.fromPriceTextView.setText(totalModuleItem.getFromPricingText());
        }
    }

    private void setAccessibilityDescriptionForCostToChange(ModificationTotalViewHolder modificationTotalViewHolder, TotalModuleItem totalModuleItem) {
        String currency = totalModuleItem.getCurrency();
        String totalTitle = totalModuleItem.getTotalTitle();
        if (totalModuleItem.getCurrency().equalsIgnoreCase(String.valueOf(Currency.USD))) {
            currency = modificationTotalViewHolder.totalCurrencyDescription.getContext().getString(R.string.accessibility_currency_usd);
        }
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) modificationTotalViewHolder).itemView.getContext());
        Resources resources = ((RecyclerView.g0) modificationTotalViewHolder).itemView.getResources();
        if (y.b(totalTitle)) {
            modificationTotalViewHolder.totalValueTitle.setContentDescription(resources.getString(R.string.accessibility_total_cost_title));
            dVar.f(String.format(resources.getString(R.string.accessibility_cost_read_format), totalModuleItem.getFormattedTotal())).f(currency).m(((RecyclerView.g0) modificationTotalViewHolder).itemView.getResources().getString(R.string.accessibility_total_currency_description)).f(currency);
        } else {
            modificationTotalViewHolder.totalValueTitle.setContentDescription(totalTitle);
            dVar.f(String.format(resources.getString(R.string.accessibility_cost_read_format), totalModuleItem.getFormattedTotal()));
        }
        modificationTotalViewHolder.totalValue.setContentDescription(dVar.toString());
    }

    private void setCostToReadForAccessibility(ModificationTotalViewHolder modificationTotalViewHolder, TextView textView) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) modificationTotalViewHolder).itemView.getContext());
        dVar.f(String.format(((RecyclerView.g0) modificationTotalViewHolder).itemView.getResources().getString(R.string.accessibility_cost_read_format), textView.getText().toString()));
        textView.setContentDescription(dVar.toString());
    }

    private void setTotalCurrencyDescriptionForAccessibility(ModificationTotalViewHolder modificationTotalViewHolder, String str) {
        if (str.equalsIgnoreCase(String.valueOf(Currency.USD))) {
            str = modificationTotalViewHolder.totalCurrencyDescription.getContext().getString(R.string.accessibility_currency_usd);
        }
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) modificationTotalViewHolder).itemView.getContext());
        dVar.f(((RecyclerView.g0) modificationTotalViewHolder).itemView.getResources().getString(R.string.accessibility_total_currency_description)).f(str);
        modificationTotalViewHolder.totalCurrencyDescription.setContentDescription(dVar.toString());
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(ModificationTotalViewHolder modificationTotalViewHolder, TotalModuleItem totalModuleItem) {
        setCostToReadForAccessibility(modificationTotalViewHolder, modificationTotalViewHolder.subTotalValue);
        setCostToReadForAccessibility(modificationTotalViewHolder, modificationTotalViewHolder.taxValue);
        setAccessibilityDescriptionForCostToChange(modificationTotalViewHolder, totalModuleItem);
        setTotalCurrencyDescriptionForAccessibility(modificationTotalViewHolder, totalModuleItem.getCurrency());
    }

    public ModificationTotalViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ModificationTotalViewHolder(viewGroup);
    }

    public void onBindViewHolder(ModificationTotalViewHolder modificationTotalViewHolder, TotalModuleItem totalModuleItem) {
        modificationTotalViewHolder.bind(totalModuleItem);
    }
}
