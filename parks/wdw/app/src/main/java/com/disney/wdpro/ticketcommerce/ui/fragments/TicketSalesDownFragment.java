package com.disney.wdpro.ticketcommerce.ui.fragments;

import android.os.Bundle;
import android.view.View;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.analytics.TrackStates;

/* JADX INFO: loaded from: classes28.dex */
public class TicketSalesDownFragment extends TicketCommerceDownFragment {
    private static final String TAG = "TicketSalesDownFragment";

    private void displayDownUI() {
        setDownDetails(this.globalResourceManager.getDfmSection("ticketSales"));
        setScreenTitle();
    }

    public static TicketCommerceDownFragment newInstance() {
        TicketSalesDownFragment ticketSalesDownFragment = new TicketSalesDownFragment();
        ticketSalesDownFragment.linkCategory = AnalyticsContextData.TKT_SALES;
        return ticketSalesDownFragment;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceDownFragment
    public String getAnalyticsLinkCategory() {
        return AnalyticsContextData.TKT_SALES;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceDownFragment
    public String getAnalyticsPageName() {
        return TrackStates.DFM_TKT_SALES_LANDING_STEM;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceDownFragment, com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment, com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    public String getScreenTitle() {
        return this.globalResourceManager.getDfmSection("ticketSales").getTitle();
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        showHeader();
        displayDownUI();
    }
}
