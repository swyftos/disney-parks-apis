package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.ticketcommerce.mvp.models.DayInformation;
import com.disney.wdpro.ticketcommerce.mvp.models.ImportantDetailsData;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductInformation;
import com.disney.wdpro.ticketcommerce.mvp.models.SellableProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.TicketSalesContentData;
import com.disney.wdpro.ticketcommerce.ui.model.ConfigureTicketSelection;
import java.math.BigDecimal;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public interface ConfigureTicketsInteractor {
    GeneralDynamicDescription buildNumberOfDaysDescription(TicketSalesContentData ticketSalesContentData);

    TicketOrder createTicketOrderForUnifiedCheckout();

    ConfigureTicketSelection getConfigureTicketSelection();

    List<DayInformation> getDayInformationList();

    List<ImportantDetails> getImportantDetails(ImportantDetailsData importantDetailsData);

    BigDecimal getItemsPrice(BigDecimal bigDecimal, BigDecimal bigDecimal2);

    List<String> getLowestPriceMonths(int i);

    int getPartyMixerMaxValue();

    SellableProduct getSellableProduct();

    List<ProductInformation> getSellableProductInformationList();

    String getSellableProductTypeBackDescription();

    String getSellableProductTypeId();

    String getSellableProductTypeName();

    void setConfigureTicketSelection(ConfigureTicketSelection configureTicketSelection);

    void setSellableProduct(SellableProduct sellableProduct);
}
