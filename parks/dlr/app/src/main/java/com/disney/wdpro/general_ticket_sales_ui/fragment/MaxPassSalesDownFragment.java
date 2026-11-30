package com.disney.wdpro.general_ticket_sales_ui.fragment;

import android.os.Bundle;
import android.view.View;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseSalesDownFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.general_ticket_sales_ui.R;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryDetails;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public class MaxPassSalesDownFragment extends BaseSalesDownFragment {
    public static final MaxPassSalesDownFragment newInstance(SalesBaseFragment.DownScreenReasons downScreenReasons, WebStoreId webStoreId, ProductCategoryDetails productCategoryDetails) {
        MaxPassSalesDownFragment maxPassSalesDownFragment = new MaxPassSalesDownFragment();
        Bundle bundle = new Bundle();
        bundle.putString("DOWN_SCREEN_REASONS_KEY", downScreenReasons.name());
        bundle.putSerializable("key_product_category_details", productCategoryDetails);
        bundle.putSerializable("key_web_store_id", webStoreId);
        maxPassSalesDownFragment.setArguments(bundle);
        return maxPassSalesDownFragment;
    }

    protected void displayDownUI() {
        ((BaseSalesDownFragment) this).goToUrlButton.setVisibility(8);
        ((BaseSalesDownFragment) this).downMessage.setText(getString(R.string.ticket_sales_max_pass_down_message));
        ((BaseSalesDownFragment) this).buttonText.setVisibility(8);
        ((BaseSalesDownFragment) this).analyticsPageName = "commerce/digitalbundle/nopurchase";
    }

    protected void displayUpgradeUI() {
        ((BaseSalesDownFragment) this).goToUrlButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.general_ticket_sales_ui.fragment.MaxPassSalesDownFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((BaseSalesDownFragment) MaxPassSalesDownFragment.this).actionListener.goToMarket();
                MaxPassSalesDownFragment.this.sendButtonAnalyticsAction("UpdateMyApp");
            }
        });
        ((BaseSalesDownFragment) this).downMessage.setText(getString(R.string.ticket_sales_max_pass_down_upgrade_message));
        ((BaseSalesDownFragment) this).buttonText.setText(getString(R.string.ticket_sales_max_pass_down_update_now));
        ((BaseSalesDownFragment) this).analyticsPageName = "commerce/digitalbundle/purchasebundle";
    }

    public String getAnalyticsPageName() {
        return ((BaseSalesDownFragment) this).analyticsPageName;
    }

    protected CharSequence getTitle() {
        return getString(R.string.ticket_sales_max_pass_down_screen_title);
    }
}
