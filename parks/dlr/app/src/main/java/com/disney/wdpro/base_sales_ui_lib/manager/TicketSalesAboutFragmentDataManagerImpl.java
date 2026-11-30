package com.disney.wdpro.base_sales_ui_lib.manager;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.ProductAssemblerApiClient;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class TicketSalesAboutFragmentDataManagerImpl implements TicketSalesAboutFragmentDataManager {
    private final o crashHelper;
    private final ProductAssemblerApiClient productAssemblerApiClient;

    @Inject
    public TicketSalesAboutFragmentDataManagerImpl(ProductAssemblerApiClient productAssemblerApiClient, o oVar) {
        this.productAssemblerApiClient = productAssemblerApiClient;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.manager.TicketSalesAboutFragmentDataManager
    public TicketSalesAboutFragmentDataManager.ImportantOneDayTicketDetailsEvent fetchImportantOneDayTicketDetails() {
        TicketSalesAboutFragmentDataManager.ImportantOneDayTicketDetailsEvent importantOneDayTicketDetailsEvent = new TicketSalesAboutFragmentDataManager.ImportantOneDayTicketDetailsEvent();
        try {
            importantOneDayTicketDetailsEvent.setResult(this.productAssemblerApiClient.getImportantOneDayTicketDetails());
            return importantOneDayTicketDetailsEvent;
        } catch (Exception e) {
            this.crashHelper.logHandledException(e);
            importantOneDayTicketDetailsEvent.setException(e);
            return importantOneDayTicketDetailsEvent;
        }
    }

    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public TicketSalesAboutFragmentDataManager m247noCache() {
        throw new UnsupportedOperationException("Should be handled by proxy");
    }

    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public TicketSalesAboutFragmentDataManager m248preload() {
        throw new UnsupportedOperationException("Should be handled by proxy");
    }
}
