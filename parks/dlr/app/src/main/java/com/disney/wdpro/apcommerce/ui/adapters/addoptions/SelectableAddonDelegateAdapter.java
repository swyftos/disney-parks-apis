package com.disney.wdpro.apcommerce.ui.adapters.addoptions;

import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.listeners.APCommerceAddOnDetailsListener;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.SelectableAddonItem;
import com.disney.wdpro.apcommerce.util.PriceUtils;
import com.disney.wdpro.apcommerce.util.string.provider.APCommerceResourceProvider;
import com.disney.wdpro.apcommerce.util.string.provider.StringUtils;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class SelectableAddonDelegateAdapter implements com.disney.wdpro.commons.adapter.c<SelectableAddonViewHolder, SelectableAddonItem> {
    private final com.disney.wdpro.support.accessibility.e<SelectableAddonItem> accessibilityProvider;
    private final APCommerceResourceProvider apCommerceResourceProvider;
    private final OnCheckSelectableAddonItemListener onCheckSelectableAddonItemListener;
    private final APCommerceAddOnDetailsListener onClickAddOnLearnMoreListener;
    private final PassesResourceManager passesResourceManager;

    public interface OnCheckSelectableAddonItemListener {
        void onAddonUpdated(Set<String> set);
    }

    public static class SelectableAddonViewHolder extends RecyclerView.g0 {
        public final TextView addonPrice;
        public final CheckBox checkBox;
        private final View headerGroup;
        public final TextView mobileDescription;
        private final PassesResourceManager passesResourceManager;

        public void setItemHeaderContentDescription(SelectableAddonItem selectableAddonItem) {
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) this).itemView.getContext());
            String common = this.passesResourceManager.getCommon(PassesResourceConstants.CommonConstants.CHECKBOX_CHECKED_ACCESSIBILITY);
            String common2 = this.passesResourceManager.getCommon(PassesResourceConstants.CommonConstants.CHECKBOX_UNCHECKED_ACCESSIBILITY);
            com.disney.wdpro.support.accessibility.d dVarF = dVar.m(this.checkBox.getText().toString()).f(this.addonPrice.getText().toString());
            if (!selectableAddonItem.isSelected()) {
                common = common2;
            }
            dVarF.m(common);
            this.headerGroup.setImportantForAccessibility(1);
            this.headerGroup.setContentDescription(dVar.toString());
        }

        private SelectableAddonViewHolder(ViewGroup viewGroup, PassesResourceManager passesResourceManager) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_ap_sale_addon, viewGroup, false));
            this.passesResourceManager = passesResourceManager;
            this.headerGroup = ((RecyclerView.g0) this).itemView.findViewById(R.id.addon_item_header_group);
            this.checkBox = (CheckBox) ((RecyclerView.g0) this).itemView.findViewById(R.id.checkbox_select_addon_item);
            TextView textView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_addon_price_value);
            this.addonPrice = textView;
            textView.setTextColor(viewGroup.getContext().getResources().getColor(R.color.text_dark_blue));
            this.mobileDescription = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.text_view_mobile_description);
        }
    }

    public SelectableAddonDelegateAdapter(OnCheckSelectableAddonItemListener onCheckSelectableAddonItemListener, APCommerceAddOnDetailsListener aPCommerceAddOnDetailsListener, com.disney.wdpro.support.accessibility.e<SelectableAddonItem> eVar, APCommerceResourceProvider aPCommerceResourceProvider, PassesResourceManager passesResourceManager) {
        this.onCheckSelectableAddonItemListener = onCheckSelectableAddonItemListener;
        this.onClickAddOnLearnMoreListener = aPCommerceAddOnDetailsListener;
        this.accessibilityProvider = eVar;
        this.apCommerceResourceProvider = aPCommerceResourceProvider;
        this.passesResourceManager = passesResourceManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(SelectableAddonItem selectableAddonItem, SelectableAddonViewHolder selectableAddonViewHolder, View view) {
        selectableAddonItem.updateSelectionStatus(selectableAddonViewHolder.checkBox.isChecked());
        if (this.onCheckSelectableAddonItemListener != null) {
            this.onCheckSelectableAddonItemListener.onAddonUpdated(Collections.singleton(selectableAddonItem.getAddonId()));
            selectableAddonViewHolder.setItemHeaderContentDescription(selectableAddonItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$1(SelectableAddonViewHolder selectableAddonViewHolder, SelectableAddonItem selectableAddonItem, View view) {
        CheckBox checkBox = selectableAddonViewHolder.checkBox;
        checkBox.setChecked(!checkBox.isChecked());
        selectableAddonItem.updateSelectionStatus(selectableAddonViewHolder.checkBox.isChecked());
        if (this.onCheckSelectableAddonItemListener != null) {
            this.onCheckSelectableAddonItemListener.onAddonUpdated(Collections.singleton(selectableAddonItem.getAddonId()));
            selectableAddonViewHolder.setItemHeaderContentDescription(selectableAddonItem);
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public SelectableAddonViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new SelectableAddonViewHolder(viewGroup, this.passesResourceManager);
    }

    public void onBindViewHolder(final SelectableAddonViewHolder selectableAddonViewHolder, final SelectableAddonItem selectableAddonItem) {
        selectableAddonViewHolder.checkBox.setText(String.format("%s %s", this.passesResourceManager.getSalesAddOptions("addLabel"), selectableAddonItem.getDisplayName()));
        selectableAddonViewHolder.checkBox.setChecked(selectableAddonItem.isSelected());
        selectableAddonViewHolder.checkBox.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.addoptions.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onBindViewHolder$0(selectableAddonItem, selectableAddonViewHolder, view);
            }
        });
        ((RecyclerView.g0) selectableAddonViewHolder).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.addoptions.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onBindViewHolder$1(selectableAddonViewHolder, selectableAddonItem, view);
            }
        });
        selectableAddonViewHolder.mobileDescription.setText(Html.fromHtml(StringUtils.addBaseUrlToLinksRegex(selectableAddonItem.getMobileDescription(), selectableAddonItem.getWebBaseUrl()), 63));
        selectableAddonViewHolder.mobileDescription.setMovementMethod(LinkMovementMethod.getInstance());
        String salesAddOptions = this.passesResourceManager.getSalesAddOptions("pricePerPass");
        PriceUtils.setPriceWithTemplateAndStyledSuffix(salesAddOptions, selectableAddonItem.getFullPrice(), selectableAddonViewHolder.addonPrice, salesAddOptions.substring(salesAddOptions.indexOf("[price]") + 7), R.style.TWDCFont_Light_B2_D, "[price]");
        selectableAddonViewHolder.setItemHeaderContentDescription(selectableAddonItem);
    }
}
