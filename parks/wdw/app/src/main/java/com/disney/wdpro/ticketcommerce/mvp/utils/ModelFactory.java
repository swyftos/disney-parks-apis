package com.disney.wdpro.ticketcommerce.mvp.utils;

import com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractor;
import com.disney.wdpro.ticketcommerce.mvp.models.AffiliationProductRelationship;
import com.disney.wdpro.ticketcommerce.mvp.models.CMSContent;
import com.disney.wdpro.ticketcommerce.mvp.models.MobilePolicy;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductListingResponse;
import com.disney.wdpro.ticketcommerce.mvp.models.ThemeParkData;
import com.disney.wdpro.ticketcommerce.mvp.models.TicketModel;
import com.disney.wdpro.ticketcommerce.util.MobilePolicyUtil;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.ListOfSellableTicketsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.MobileDescription;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public class ModelFactory {
    public static ProductListingResponse buildProductListingResponse(ListOfSellableTicketsResponse listOfSellableTicketsResponse, DescriptionInteractor descriptionInteractor) throws Exception {
        ProductListingFactory productListingFactory = new ProductListingFactory();
        CMSContent cMSContent = CMSContent.parseCMSContent(listOfSellableTicketsResponse.getCms(), descriptionInteractor);
        Map<String, Map<String, List<MobileDescription>>> mobileDescriptions = listOfSellableTicketsResponse.getMobileDescriptions();
        TicketModel ticketModelBuildTicketsModel = productListingFactory.buildTicketsModel(listOfSellableTicketsResponse);
        List<AffiliationProductRelationship> affiliationProductRelationshipList = ticketModelBuildTicketsModel.getAffiliationProductRelationshipList();
        boolean zIsContentMissing = ticketModelBuildTicketsModel.isContentMissing();
        Map<String, MobilePolicy> mapBuildMobilePolicies = MobilePolicyUtil.buildMobilePolicies(listOfSellableTicketsResponse.getMobilePolicies());
        return ProductListingResponse.newBuilder().withCms(cMSContent).withAffiliationProductRelationshipList(affiliationProductRelationshipList).withContentMissing(zIsContentMissing).withMobileDescriptions(mobileDescriptions).withMobilePolicyMap(mapBuildMobilePolicies).withThemeParkData(ThemeParkData.buildThemeParkData(listOfSellableTicketsResponse.getThemeParks())).build();
    }
}
