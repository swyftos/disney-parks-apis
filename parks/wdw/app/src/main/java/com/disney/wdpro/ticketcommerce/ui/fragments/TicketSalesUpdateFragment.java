package com.disney.wdpro.ticketcommerce.ui.fragments;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.analytics.TrackActions;
import com.disney.wdpro.ticketcommerce.analytics.TrackStates;
import com.disney.wdpro.ticketcommerce.ui.util.TextUtils;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;

/* JADX INFO: loaded from: classes28.dex */
public class TicketSalesUpdateFragment extends TicketCommerceUpdateFragment {
    private static final String TAG = "TicketSalesUpdateFragment";

    private void displayUpdateUI() {
        this.goToUrlButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$displayUpdateUI$0(view);
            }
        });
        this.screenTitle.setText(getString(R.string.ticket_commerce_sales_update_app_title));
        this.updateMessageText.setText(getString(R.string.ticket_commerce_sales_update_text));
        this.changeTicketsButton.setText(getString(R.string.ticket_commerce_sales_update_buy_ticket_button, new Object[]{this.ticketCommerceConfiguration.getButtonTextForMobileWebUrl()}));
        this.changeTicketsButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$displayUpdateUI$1(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$displayUpdateUI$0(View view) {
        com.disney.wdpro.analytics.i iVar = new com.disney.wdpro.analytics.i(false);
        iVar.c("link.category", getAnalyticsLinkCategory());
        ((com.disney.wdpro.commons.f) this).analyticsHelper.b(TrackActions.UPDATE_APP_ACTION, iVar.f());
        this.actionListener.goToBrowser(Uri.parse(TextUtils.addBaseUrlToLink(this.ticketCommerceResourceProvider.provideUpdateButtonUrl(), this.commonsEnvironment.getWebBaseUrl())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$displayUpdateUI$1(View view) {
        com.disney.wdpro.analytics.i iVar = new com.disney.wdpro.analytics.i(false);
        iVar.c("link.category", getAnalyticsLinkCategory());
        ((com.disney.wdpro.commons.f) this).analyticsHelper.b(TrackActions.UPDATE_APP_BUY_TICKETS_ACTION, iVar.f());
        this.actionListener.goToBrowser(Uri.parse(TextUtils.addBaseUrlToLink(this.ticketCommerceResourceProvider.provideBuyTicketUrl() + "/?" + TicketCommerceConstants.UPDATE_APP_CAMPAIGN_TRACKING, this.commonsEnvironment.getWebBaseUrl())));
    }

    public static TicketSalesUpdateFragment newInstance(String str) {
        TicketSalesUpdateFragment ticketSalesUpdateFragment = new TicketSalesUpdateFragment();
        ticketSalesUpdateFragment.linkCategory = str;
        return ticketSalesUpdateFragment;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceUpdateFragment
    public String getAnalyticsLinkCategory() {
        return AnalyticsContextData.TKT_SALES;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceUpdateFragment
    public String getAnalyticsPageName() {
        return TrackStates.UPDATE_APP_TKT_SALES_LANDING_STEM;
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        displayUpdateUI();
    }
}
