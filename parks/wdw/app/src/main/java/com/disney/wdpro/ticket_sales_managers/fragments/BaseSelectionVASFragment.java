package com.disney.wdpro.ticket_sales_managers.fragments;

import android.os.Bundle;
import com.disney.wdpro.base_sales_ui_lib.di.TicketSalesUIComponentProvider;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment;
import com.disney.wdpro.base_sales_ui_lib.manager.TicketSalesFragmentDataEvent;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesFragmentDataRequestParameters;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_base_lib.business.product.TicketProductParameters;
import com.disney.wdpro.ticket_sales_managers.TicketSalesFragmentDataManager;
import com.disney.wdpro.ticket_sales_managers.di.TicketSalesManagersProvider;
import com.google.common.base.p;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes13.dex */
public abstract class BaseSelectionVASFragment extends BaseSelectionFragment {
    private static final String KEY_PRODUCT_SERVICE_RESPONSE = "key_product_service_response";
    protected TicketSalesFragmentDataManager fragmentDataManager;

    @Inject
    x time;

    protected final void addTicketProductsIfPresent(TicketProductParameters ticketProductParameters) {
        if (((BaseSelectionFragment) this).residentOfferManager.isSpecialOfferSelected()) {
            for (p<SelectedTicketProducts> pVar : this.fragmentDataManager.getAllSelectedTicketProducts(ticketProductParameters, getServiceResponse())) {
                if (pVar.d()) {
                    getAdapter().add((SelectedTicketProducts) pVar.c());
                }
            }
            return;
        }
        p<SelectedTicketProducts> selectedTicketProducts = this.fragmentDataManager.getSelectedTicketProducts(ticketProductParameters, getServiceResponse());
        ((BaseSelectionFragment) this).residentOfferManager.useDefaultAgeGroups();
        if (selectedTicketProducts.d()) {
            getAdapter().add((SelectedTicketProducts) selectedTicketProducts.c());
        }
    }

    protected final TicketSalesFragmentDataManager getFragmentDataManager() {
        return this.fragmentDataManager;
    }

    protected final void loadTicketSalesFragmentData(TicketSalesFragmentDataRequestParameters ticketSalesFragmentDataRequestParameters) {
        ((TicketSalesFragmentDataManager) this.fragmentDataManager.noCache()).loadTicketSalesFragmentData(ticketSalesFragmentDataRequestParameters);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((TicketSalesUIComponentProvider) getActivity().getApplication()).getTicketSalesUIComponent().inject(this);
        this.fragmentDataManager = ((TicketSalesManagersProvider) getActivity().getApplication()).getTicketSalesManagersComponent().getTicketSalesFragmentDataManager();
    }

    @Subscribe
    public void onFragmentDataCompletedEvent(TicketSalesFragmentDataEvent ticketSalesFragmentDataEvent) {
        ((BaseSelectionFragment) this).residentOfferManager.init(ticketSalesFragmentDataEvent.getOfferList());
        super.onFragmentDataCompletedEvent(ticketSalesFragmentDataEvent);
    }
}
