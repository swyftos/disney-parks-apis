package com.disney.wdpro.ticket_sales_managers;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.ticket_sales_base_lib.business.DestinationId;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.ProductAssemblerApiClient;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.ProductInstance;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.TicketAssemblerResponse;
import com.disney.wdpro.ticket_sales_managers.models.MaxPassProduct;
import com.disney.wdpro.ticket_sales_managers.models.MaxPassProductGroup;
import com.google.common.collect.n1;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class MaxPassManagerImpl implements MaxPassManager {
    private final com.disney.wdpro.commons.utils.a appVersionUtils;
    private final ProductAssemblerApiClient productAssemblerApiClient;
    private final RemoteConfiguration remoteConfiguration;

    @Inject
    public MaxPassManagerImpl(ProductAssemblerApiClient productAssemblerApiClient, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        this.productAssemblerApiClient = productAssemblerApiClient;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
    }

    private MaxPassProductGroup processTicketProducts(TicketAssemblerResponse ticketAssemblerResponse, List<String> list) {
        ArrayList arrayListI = n1.i();
        String str = new String();
        String str2 = new String();
        String str3 = new String();
        String currencyCode = str3;
        BigDecimal bigDecimal = null;
        String str4 = str2;
        for (String str5 : list) {
            for (ProductInstance productInstance : ticketAssemblerResponse.getProductInstanceList(str5)) {
                arrayListI.add(new MaxPassProduct(productInstance.getProductInstanceId(), productInstance.getATSCode(), productInstance.getProductIdString(), str5, productInstance.getCategoryId(), productInstance.getPolicies()));
                String htmlText = productInstance.getDisplayNames().getName("wdproMobileName").getHtmlText();
                String htmlText2 = productInstance.getDisplayNames().getName("wdproMobileSubCaption").getHtmlText();
                BigDecimal value = ((Price) productInstance.getPricing().getSubtotal().c()).getValue();
                currencyCode = productInstance.getPricing().getCurrencyCode();
                str = htmlText;
                str4 = htmlText2;
                bigDecimal = value;
            }
        }
        return new MaxPassProductGroup(arrayListI, ticketAssemblerResponse.getDestinationId().getId(), ticketAssemblerResponse.getWebStoreId().getId(), str, str4, bigDecimal, currencyCode);
    }

    @Override // com.disney.wdpro.ticket_sales_managers.MaxPassManager
    public MaxPassManager.MaxPassProductEvent fetchMaxPassProducts(ProductCategoryType productCategoryType, DestinationId destinationId, WebStoreId webStoreId, List<String> list, String str, Calendar calendar) {
        MaxPassManager.MaxPassProductEvent maxPassProductEvent = new MaxPassManager.MaxPassProductEvent();
        try {
            maxPassProductEvent.setResult(processTicketProducts(this.productAssemblerApiClient.getTicketProducts(productCategoryType, destinationId, webStoreId, list, str, calendar, Boolean.TRUE.equals(this.remoteConfiguration.getAsType("useLexVASForCommerce", Boolean.class)), this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForAllGuestResidentOffersAndroid", String.class), false)), list));
            return maxPassProductEvent;
        } catch (IOException e) {
            maxPassProductEvent.setException(e);
            return maxPassProductEvent;
        }
    }

    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public MaxPassManager m5noCache() {
        return null;
    }

    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public MaxPassManager m6preload() {
        return null;
    }
}
