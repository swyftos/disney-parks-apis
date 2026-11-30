package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.mvp.models.AffiliationProductRelationship;
import com.disney.wdpro.ticketcommerce.mvp.models.CMSContent;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductListingResponse;
import com.disney.wdpro.ticketcommerce.mvp.models.SellableProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.TicketSalesContentData;
import com.disney.wdpro.ticketcommerce.mvp.utils.ModelFactory;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketSalesDataManagerImpl;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.service.api.lexvas.LexvasApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.SellableTicketsRequestData;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketSalesScriptletApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.script.HeroImageResponse;
import com.google.common.base.y;
import com.google.common.collect.q1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class TicketSalesInteractorImpl extends TicketSalesDataManagerImpl implements TicketSalesInteractor {
    private static final String ALL_GUEST_AFFILIATION = "STD_GST";
    private static final String COMMA_SEPARATOR = ",";
    private static final int MAX_LENGTH_AFFILIATIONS = 256;
    private final com.disney.wdpro.commons.utils.a appVersionUtils;
    private DescriptionInteractor descriptionInteractor;
    private DisneyThemePark disneyThemePark;
    private HeroImageResponse heroImageResponse;
    private ProductListingResponse productListingResponse;
    private ProfileManager profileManager;
    private final RemoteConfiguration remoteConfiguration;
    private UserApiClient userApiClient;

    @Inject
    public TicketSalesInteractorImpl(LexvasApiClient lexvasApiClient, TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, x xVar, TicketSalesScriptletApiClient ticketSalesScriptletApiClient, DescriptionInteractor descriptionInteractor, ProfileManager profileManager, o oVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, UserApiClient userApiClient) {
        super(ticketCommerceConfiguration, authenticationManager, profileManager, xVar, lexvasApiClient, ticketSalesScriptletApiClient, oVar);
        this.disneyThemePark = ticketCommerceConfiguration.getThemePark();
        this.crashHelper = oVar;
        this.profileManager = profileManager;
        this.descriptionInteractor = descriptionInteractor;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.userApiClient = userApiClient;
    }

    private String getHeroImage(HeroImageResponse heroImageResponse) {
        if (heroImageResponse.getMdpi().d()) {
            return (String) heroImageResponse.getMdpi().c();
        }
        if (heroImageResponse.getHdpi().d()) {
            return (String) heroImageResponse.getHdpi().c();
        }
        if (heroImageResponse.getXhdpi().d()) {
            return (String) heroImageResponse.getXhdpi().c();
        }
        if (heroImageResponse.getXxhdpi().d()) {
            return (String) heroImageResponse.getXxhdpi().c();
        }
        return heroImageResponse.getXxxhdpi().d() ? (String) heroImageResponse.getXxxhdpi().c() : "";
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.TicketSalesInteractor
    public void clearProducts() {
        this.productListingResponse = null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.TicketSalesInteractor
    public TicketSalesInteractor.TicketSalesResponseEvent fetchData(String str, String str2) {
        TicketSalesInteractor.TicketSalesResponseEvent ticketSalesResponseEvent = new TicketSalesInteractor.TicketSalesResponseEvent();
        ticketSalesResponseEvent.setProductId(str);
        try {
            this.profile = this.profileManager.getAggregatedProfile();
        } catch (Exception e) {
            e.getMessage();
        }
        ProductListingResponse productListingResponse = this.productListingResponse;
        if (productListingResponse == null) {
            try {
                DisneyThemePark themePark = this.ticketCommerceConfiguration.getThemePark();
                ProductListingResponse productListingResponseBuildProductListingResponse = ModelFactory.buildProductListingResponse(this.ticketSalesScriptletApiClient.getListOfSellableTicketsResponse(SellableTicketsRequestData.builder().affiliations(getGuestAffiliations(str2)).storeId(themePark.getDisneyMobileStoreId()).themePark(themePark.getDisneyStoreId()).sellableDate(this.ticketCommerceConfiguration.getTicketSalesSellableDate()).build(), this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForOrionAndroid", String.class), false)), this.descriptionInteractor);
                this.productListingResponse = productListingResponseBuildProductListingResponse;
                ticketSalesResponseEvent.setResult(productListingResponseBuildProductListingResponse);
                if (this.productListingResponse.isContentMissing()) {
                    this.crashHelper.logHandledException(new Exception("Error, Product Listing service content missing"));
                }
            } catch (Exception e2) {
                this.crashHelper.logHandledException(e2);
                ticketSalesResponseEvent.setException(e2);
            }
        } else {
            ticketSalesResponseEvent.setResult(productListingResponse);
        }
        return ticketSalesResponseEvent;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.TicketSalesInteractor
    public TicketSalesInteractor.TicketSalesHeroImageEvent fetchHeroImage(String str) {
        TicketSalesInteractor.TicketSalesHeroImageEvent ticketSalesHeroImageEvent = new TicketSalesInteractor.TicketSalesHeroImageEvent();
        HeroImageResponse heroImageResponse = this.heroImageResponse;
        if (heroImageResponse != null) {
            ticketSalesHeroImageEvent.setResult(getHeroImage(heroImageResponse));
            return ticketSalesHeroImageEvent;
        }
        try {
            HeroImageResponse ticketSalesHeroImage = this.ticketSalesScriptletApiClient.getTicketSalesHeroImage(str, this.disneyThemePark.getDisneyStoreId());
            this.heroImageResponse = ticketSalesHeroImage;
            ticketSalesHeroImageEvent.setResult(getHeroImage(ticketSalesHeroImage));
            return ticketSalesHeroImageEvent;
        } catch (IOException e) {
            ticketSalesHeroImageEvent.setException(e);
            this.crashHelper.logHandledException(e);
            return ticketSalesHeroImageEvent;
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.TicketSalesInteractor
    public List<String> getAffiliationList() {
        ArrayList arrayListI = q1.i();
        ProductListingResponse productListingResponse = this.productListingResponse;
        if (productListingResponse != null) {
            Iterator<AffiliationProductRelationship> it = productListingResponse.getAffiliationProductRelationshipList().iterator();
            while (it.hasNext()) {
                arrayListI.add(it.next().getAffiliation());
            }
        }
        return arrayListI;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.TicketSalesInteractor
    public CMSContent getCmsContent() {
        return this.productListingResponse.getCms();
    }

    public String getGuestAffiliations(String str) {
        String userSwid = this.authenticationManager.getUserSwid();
        StringBuilder sb = new StringBuilder("STD_GST");
        try {
            if (!y.b(userSwid)) {
                for (Affiliations.Affiliation.AffiliationType affiliationType : this.userApiClient.getAffiliationsSummaryCompact(userSwid)) {
                    if (!affiliationType.getSubtypes().contains(Affiliations.Affiliation.AffiliationSubtype.Limited)) {
                        sb.append(",");
                        if (affiliationType.getValue().equals(Affiliations.Affiliation.AffiliationType.ANNUALPASS)) {
                            affiliationType = Affiliations.Affiliation.AffiliationType.PASSHOLDER;
                        }
                        sb.append(affiliationType.getValue());
                    }
                }
            }
            if (!y.b(str)) {
                if (str.length() > MAX_LENGTH_AFFILIATIONS) {
                    str = str.substring(0, MAX_LENGTH_AFFILIATIONS);
                }
                for (String str2 : str.split(",")) {
                    if (!str2.contains(Affiliations.Affiliation.AffiliationSubtype.Limited.name()) && !sb.toString().contains(str2)) {
                        sb.append(",");
                        sb.append(str2.trim());
                    }
                }
            }
        } catch (Exception unused) {
        }
        return sb.toString();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.TicketSalesInteractor
    public String getListingDescriptionCmsContent() {
        ProductListingResponse productListingResponse = this.productListingResponse;
        return (productListingResponse == null || productListingResponse.getCms() == null || this.productListingResponse.getCms().getTicketListing() == null) ? "" : this.descriptionInteractor.getListingDescriptionCmsContent(this.productListingResponse.getCms().getTicketListing().getDescriptionList());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.TicketSalesInteractor
    public SellableProduct getSellableProductById(String str) {
        Iterator<AffiliationProductRelationship> it = this.productListingResponse.getAffiliationProductRelationshipList().iterator();
        while (it.hasNext()) {
            for (SellableProduct sellableProduct : it.next().getSellableProducts()) {
                if (sellableProduct.getProductTypeId().equals(str)) {
                    return sellableProduct;
                }
            }
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.TicketSalesInteractor
    public TicketSalesContentData getTicketSalesContentData() {
        TicketSalesContentData ticketSalesContentData = new TicketSalesContentData();
        ticketSalesContentData.setCmsContent(this.productListingResponse.getCms());
        ticketSalesContentData.setMobilePolicyMap(this.productListingResponse.getMobilePolicyMap());
        ticketSalesContentData.setMobileDescriptions(this.productListingResponse.getMobileDescriptions());
        ticketSalesContentData.setThemeParkDataList(this.productListingResponse.getThemeParkData());
        return ticketSalesContentData;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.TicketSalesInteractor
    public boolean isResidentOffersEnabled() {
        return this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForAllGuestResidentOffersAndroid", String.class), false);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.TicketSalesInteractor
    public boolean isUserAuthenticated() {
        return this.authenticationManager.isUserAuthenticated();
    }
}
