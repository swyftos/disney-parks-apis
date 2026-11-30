package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.ticketcommerce.mvp.models.SellableProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.TicketListingCMSContent;
import com.disney.wdpro.ticketcommerce.mvp.models.TicketSalesContentData;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.LinkContent;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.MobileDescription;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.relatedproducts.ProductInstance;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.GroupingResponse;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public interface DescriptionInteractor {
    GeneralDynamicDescription buildDynamicDescriptionFromDescriptionList(List<MobileDescription> list);

    GeneralDynamicDescription buildGeneralDynamicDescription(String str, Map<String, ProductInstance> map, TicketSalesContentData ticketSalesContentData, String str2);

    GeneralDynamicDescription buildLearnMoreDescription(List<MobileDescription> list, String str, String str2, String str3);

    List<TicketListingCMSContent.Description> buildListingDescription(List<LinkContent.Description> list);

    GeneralDynamicDescription buildNumberOfDaysDescription(TicketSalesContentData ticketSalesContentData, SellableProduct sellableProduct);

    GeneralDynamicDescription buildViewDetailsDescription(GroupingResponse.ViewDetailsModel viewDetailsModel, String str, String str2);

    GeneralDynamicDescription buildViewDetailsDescription(String str, String str2, String str3, String str4);

    String getListingDescriptionCmsContent(List<TicketListingCMSContent.Description> list);
}
