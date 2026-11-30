package com.disney.wdpro.base_sales_ui_lib.fragments;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.TicketSalesConstants;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryDetails;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class TicketSalesDownFragment extends BaseSalesDownFragment {
    public static final TicketSalesDownFragment newInstance(SalesBaseFragment.DownScreenReasons downScreenReasons, WebStoreId webStoreId, ProductCategoryDetails productCategoryDetails) {
        TicketSalesDownFragment ticketSalesDownFragment = new TicketSalesDownFragment();
        Bundle bundle = new Bundle();
        bundle.putString("DOWN_SCREEN_REASONS_KEY", downScreenReasons.name());
        bundle.putSerializable(TicketSalesConstants.KEY_ARG_PRODUCT_CATEGORY_DETAILS, productCategoryDetails);
        bundle.putSerializable(TicketSalesConstants.KEY_ARG_WEB_STORE_ID, webStoreId);
        ticketSalesDownFragment.setArguments(bundle);
        return ticketSalesDownFragment;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseSalesDownFragment
    protected void displayDownUI() {
        this.goToUrlButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesDownFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((BaseSalesDownFragment) TicketSalesDownFragment.this).actionListener.goToBrowser(Uri.parse(((BaseSalesDownFragment) TicketSalesDownFragment.this).actionListener.getMobileWebTicketsUrl()));
                TicketSalesDownFragment.this.sendButtonAnalyticsAction(TicketSalesAnalyticsConstants.TICKET_SALES_ACTION_BUY_WEB);
            }
        });
        this.downMessage.setText(getString(R.string.ticket_sales_down_message));
        this.buttonText.setText(getString(R.string.ticket_sales_down_buy_tickets, new Object[]{getString(((BaseSalesDownFragment) this).actionListener.getButtonTextResourceIdForMobileWebUrl())}));
        this.analyticsPageName = TicketSalesAnalyticsConstants.TICKET_SALES_STATE_NONPURCHASE_APP;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.BaseSalesDownFragment
    protected void displayUpgradeUI() {
        this.goToUrlButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesDownFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((BaseSalesDownFragment) TicketSalesDownFragment.this).actionListener.goToMarket();
                TicketSalesDownFragment.this.sendButtonAnalyticsAction(TicketSalesAnalyticsConstants.TICKET_SALES_ACTION_UPDATE_APP);
            }
        });
        this.downMessage.setText(getString(R.string.ticket_sales_down_upgrade_message));
        this.buttonText.setText(getString(R.string.ticket_sales_down_update_my_app));
        this.buyTicketsMessage.setText(getString(R.string.ticket_sales_down_buy_tickets, new Object[]{getString(((BaseSalesDownFragment) this).actionListener.getButtonTextResourceIdForMobileWebUrl())}));
        this.buyTicketsMessage.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesDownFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((BaseSalesDownFragment) TicketSalesDownFragment.this).actionListener.goToBrowser(Uri.parse(((BaseSalesDownFragment) TicketSalesDownFragment.this).actionListener.getMobileWebTicketsUrl()));
                TicketSalesDownFragment.this.sendButtonAnalyticsAction(TicketSalesAnalyticsConstants.TICKET_SALES_ACTION_BUY_WEB);
            }
        });
        this.buyTicketsMessage.setVisibility(0);
        this.analyticsPageName = TicketSalesAnalyticsConstants.TICKET_SALES_STATE_UPGRADE_APP;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public String getAnalyticsPageName() {
        return this.analyticsPageName;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    protected CharSequence getTitle() {
        return getText(R.string.ticket_sales_down_title);
    }
}
