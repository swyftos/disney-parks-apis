package com.disney.wdpro.base_sales_ui_lib.activities;

import android.app.ProgressDialog;
import android.os.Bundle;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsHelper;
import com.disney.wdpro.base_sales_ui_lib.di.TicketSalesUIComponent;
import com.disney.wdpro.base_sales_ui_lib.di.TicketSalesUIComponentProvider;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.support.activities.f;

/* JADX INFO: loaded from: classes34.dex */
public abstract class SalesBaseActivity extends f {
    private static final String STICKY_LISTENER_ID = "STICKY_LISTENER_ID";
    private ProgressDialog progressBar;
    private String stickyListenerId;
    protected TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper;
    protected TicketSalesUIComponent ticketSalesUIComponent;

    public String getStickyListenerId() {
        return this.stickyListenerId;
    }

    protected void hideProgress() {
        this.progressBar.hide();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TicketSalesUIComponent ticketSalesUIComponent = ((TicketSalesUIComponentProvider) getApplication()).getTicketSalesUIComponent();
        this.ticketSalesUIComponent = ticketSalesUIComponent;
        this.ticketSalesAnalyticsHelper = ticketSalesUIComponent.getTicketSalesAnalyticsHelper();
        if (bundle != null) {
            this.stickyListenerId = bundle.getString(STICKY_LISTENER_ID);
            return;
        }
        this.stickyListenerId = getClass().getSimpleName() + DineConstants.COLON_CHAR_STRING + System.currentTimeMillis();
    }

    protected void onPause() {
        super/*com.disney.wdpro.commons.d*/.onPause();
        this.progressBar.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        this.progressBar = new ProgressDialog(this);
    }

    protected void onSaveInstanceState(Bundle bundle) {
        super/*com.disney.wdpro.commons.d*/.onSaveInstanceState(bundle);
        bundle.putString(STICKY_LISTENER_ID, this.stickyListenerId);
    }

    protected void showProgress() {
        this.progressBar.setIndeterminate(true);
        this.progressBar.show();
    }
}
