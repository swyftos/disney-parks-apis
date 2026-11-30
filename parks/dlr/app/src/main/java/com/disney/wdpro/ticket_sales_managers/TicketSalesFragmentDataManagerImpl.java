package com.disney.wdpro.ticket_sales_managers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.base_sales_ui_lib.manager.TicketSalesFragmentDataEvent;
import com.disney.wdpro.base_sales_ui_lib.manager.TicketSalesHeroImageEvent;
import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSelectionCalendarLegend;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesFragmentDataRequestParameters;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.calendar.TieredTicketCalendarMap;
import com.disney.wdpro.ticket_sales_base_lib.business.calendar.TieredTicketsCalendar;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DiscountGroupType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.HeroImageResponse;
import com.disney.wdpro.ticket_sales_base_lib.business.product.PricePerDay;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryDetails;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_base_lib.business.product.TicketProductParameters;
import com.disney.wdpro.ticket_sales_base_lib.business.tiers.TicketTierName;
import com.disney.wdpro.ticket_sales_base_lib.business.tiers.TicketTierNameDescription;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.ProductAssemblerApiClient;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.TicketDay;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.TicketProductServiceResponse;
import com.disney.wdpro.ticketsandpasses.service.TicketAndPassesServiceConstants;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.collect.e1;
import com.google.common.collect.q1;
import com.google.common.collect.v0;
import com.google.common.collect.x0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class TicketSalesFragmentDataManagerImpl implements TicketSalesFragmentDataManager {
    private static final Set<Integer> DAYS_WITH_TIERED_TICKETS = e1.A(1);
    private final com.disney.wdpro.commons.utils.a appVersionUtils;
    private final o crashHelper;
    private HeroImageResponse heroImageResponse;
    private final ProductAssemblerApiClient productAssemblerApiClient;
    private final RemoteConfiguration remoteConfiguration;
    private final ResidentOffersDataFactory residentOffersDataFactory;

    @Inject
    public TicketSalesFragmentDataManagerImpl(ProductAssemblerApiClient productAssemblerApiClient, o oVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, ResidentOffersDataFactory residentOffersDataFactory) {
        this.productAssemblerApiClient = productAssemblerApiClient;
        this.crashHelper = oVar;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.residentOffersDataFactory = residentOffersDataFactory;
    }

    public static /* synthetic */ int a(Map.Entry entry, Map.Entry entry2) {
        return ((TicketTierNameDescription) entry.getValue()).getPriority() - ((TicketTierNameDescription) entry2.getValue()).getPriority();
    }

    private String getHeroImageUrl(HeroImageResponse heroImageResponse) {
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

    private TicketProductServiceResponse getTicketProducts(TicketSalesFragmentDataRequestParameters ticketSalesFragmentDataRequestParameters) throws IOException {
        ProductCategoryDetails productCategory = ticketSalesFragmentDataRequestParameters.getProductCategory();
        WebStoreId webStoreId = ticketSalesFragmentDataRequestParameters.getWebStoreId();
        return new TicketProductServiceResponseImpl(this.productAssemblerApiClient.getTicketProducts(productCategory.getProductCategoryType(), ticketSalesFragmentDataRequestParameters.getDestinationId(), webStoreId, ticketSalesFragmentDataRequestParameters.getAffiliationType(), ticketSalesFragmentDataRequestParameters.getSessionId(), ticketSalesFragmentDataRequestParameters.getSellableOnDate(), Boolean.TRUE.equals(this.remoteConfiguration.getAsType("useLexVASForCommerce", Boolean.class)), this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForAllGuestResidentOffersAndroid", String.class), false)));
    }

    private p<SelectedTicketProducts> validateSelectedProducts(SelectedTicketProducts selectedTicketProducts, TicketProductParameters ticketProductParameters) {
        boolean z = true;
        boolean z2 = ticketProductParameters.getNumAdultTickets() <= 0 || selectedTicketProducts.getAdultProductInstanceId().d();
        boolean z3 = ticketProductParameters.getNumChildTickets() <= 0 || selectedTicketProducts.getChildProductInstanceId().d();
        if (ticketProductParameters.getNumAllAgesTickets() > 0 && !selectedTicketProducts.getAllAgesProductInstanceId().d()) {
            z = false;
        }
        return (z2 && z3 && z && selectedTicketProducts.getCombinedTotal().d()) ? p.e(selectedTicketProducts) : p.a();
    }

    @Override // com.disney.wdpro.ticket_sales_managers.TicketSalesFragmentDataManager
    public List<p<SelectedTicketProducts>> getAllSelectedTicketProducts(TicketProductParameters ticketProductParameters, TicketProductServiceResponse ticketProductServiceResponse) {
        ArrayList arrayList = new ArrayList();
        s.t(ticketProductServiceResponse, "response must not be null");
        s.t(ticketProductParameters, "parameters must not be null");
        Iterator<SelectedTicketProducts> it = ((TicketProductServiceResponseImpl) ticketProductServiceResponse).getAllSelectedTicketProducts(ticketProductParameters).iterator();
        while (it.hasNext()) {
            arrayList.add(validateSelectedProducts(it.next(), ticketProductParameters));
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.ticket_sales_managers.TicketSalesFragmentDataManager
    public x0<String, TicketTierCalendarResourceBundle> getAvailableTicketTierCalendarResources(TicketProductServiceResponse ticketProductServiceResponse, TicketDay ticketDay) {
        x0.b bVarB = x0.b();
        p<TieredTicketsCalendar> calendarForDay = getCalendarForDay(ticketProductServiceResponse, ticketDay);
        if (calendarForDay.d()) {
            for (String str : ((TieredTicketsCalendar) calendarForDay.c()).getTierNameToTierDescriptionMap().keySet()) {
                bVarB.g(str, new TicketTierCalendarResourceBundle(str));
            }
        }
        return bVarB.a();
    }

    @Override // com.disney.wdpro.ticket_sales_managers.TicketSalesFragmentDataManager
    public x0<String, TicketTierNameDescription> getAvailableTicketTierDeltaData(TicketProductServiceResponse ticketProductServiceResponse, TicketDay ticketDay) {
        s.t(ticketProductServiceResponse, "response must not be null");
        LinkedHashMap linkedHashMapX = q1.x();
        p<TieredTicketsCalendar> calendarForDay = getCalendarForDay((TicketProductServiceResponseImpl) ticketProductServiceResponse, ticketDay);
        if (calendarForDay.d()) {
            LinkedList<Map.Entry> linkedList = new LinkedList(((TieredTicketsCalendar) calendarForDay.c()).getTierNameToTierDescriptionMap().entrySet());
            Collections.sort(linkedList, new Comparator() { // from class: com.disney.wdpro.ticket_sales_managers.a
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return TicketSalesFragmentDataManagerImpl.a((Map.Entry) obj, (Map.Entry) obj2);
                }
            });
            for (Map.Entry entry : linkedList) {
                linkedHashMapX.put((String) entry.getKey(), (TicketTierNameDescription) entry.getValue());
            }
        }
        return x0.e(linkedHashMapX);
    }

    @Override // com.disney.wdpro.ticket_sales_managers.TicketSalesFragmentDataManager
    public x0<TicketTierName, TicketSelectionCalendarLegend> getAvailableTicketTierLegendData(TicketProductServiceResponse ticketProductServiceResponse, TicketDay ticketDay) {
        s.t(ticketProductServiceResponse, "response must not be null");
        LinkedHashMap linkedHashMapX = q1.x();
        p<TieredTicketsCalendar> calendarForDay = getCalendarForDay((TicketProductServiceResponseImpl) ticketProductServiceResponse, ticketDay);
        if (calendarForDay.d()) {
            Map tierNameToTierDescriptionMap = ((TieredTicketsCalendar) calendarForDay.c()).getTierNameToTierDescriptionMap();
            TicketTierName ticketTierName = TicketTierName.VALUE;
            if (tierNameToTierDescriptionMap.containsKey(ticketTierName.name())) {
                TicketTierNameDescription ticketTierNameDescription = (TicketTierNameDescription) tierNameToTierDescriptionMap.get(ticketTierName.name());
                linkedHashMapX.put(ticketTierName, new TicketSelectionCalendarLegend(ticketTierName, (String) ticketTierNameDescription.getTextName().f(ticketTierNameDescription.getHtmlName()).h(), (Price) ticketTierNameDescription.getStartingFromPrice().h(), (String) ticketTierNameDescription.getTierId().h(), ticketTierNameDescription.getPriority()));
            }
            TicketTierName ticketTierName2 = TicketTierName.REGULAR;
            if (tierNameToTierDescriptionMap.containsKey(ticketTierName2.name())) {
                TicketTierNameDescription ticketTierNameDescription2 = (TicketTierNameDescription) tierNameToTierDescriptionMap.get(ticketTierName2.name());
                linkedHashMapX.put(ticketTierName2, new TicketSelectionCalendarLegend(ticketTierName2, (String) ticketTierNameDescription2.getTextName().f(ticketTierNameDescription2.getHtmlName()).h(), (Price) ticketTierNameDescription2.getStartingFromPrice().h(), (String) ticketTierNameDescription2.getTierId().h(), ticketTierNameDescription2.getPriority()));
            }
            TicketTierName ticketTierName3 = TicketTierName.PEAK;
            if (tierNameToTierDescriptionMap.containsKey(ticketTierName3.name())) {
                TicketTierNameDescription ticketTierNameDescription3 = (TicketTierNameDescription) tierNameToTierDescriptionMap.get(ticketTierName3.name());
                linkedHashMapX.put(ticketTierName3, new TicketSelectionCalendarLegend(ticketTierName3, (String) ticketTierNameDescription3.getTextName().f(ticketTierNameDescription3.getHtmlName()).h(), (Price) ticketTierNameDescription3.getStartingFromPrice().h(), (String) ticketTierNameDescription3.getTierId().h(), ticketTierNameDescription3.getPriority()));
            }
        }
        return x0.e(linkedHashMapX);
    }

    @Override // com.disney.wdpro.ticket_sales_managers.TicketSalesFragmentDataManager
    public p<TieredTicketsCalendar> getCalendarForDay(TicketProductServiceResponse ticketProductServiceResponse, TicketDay ticketDay) {
        s.t(ticketProductServiceResponse, "response must not be null");
        s.t(ticketDay, "day must not be null");
        p<TieredTicketCalendarMap> tieredTicketProductsCalendars = ((TicketProductServiceResponseImpl) ticketProductServiceResponse).getTieredTicketProductsCalendars();
        return (tieredTicketProductsCalendars.d() && ticketDay.getCalendarId().d()) ? p.b((TieredTicketsCalendar) ((TieredTicketCalendarMap) tieredTicketProductsCalendars.c()).get(ticketDay.getCalendarId().c())) : p.a();
    }

    @Override // com.disney.wdpro.ticket_sales_managers.TicketSalesFragmentDataManager
    public v0<TicketDay> getNumberOfSupportedDays(TicketProductServiceResponse ticketProductServiceResponse) {
        s.t(ticketProductServiceResponse, "response must not be null");
        return ((TicketProductServiceResponseImpl) ticketProductServiceResponse).getNumberOfSupportedDays();
    }

    @Override // com.disney.wdpro.ticket_sales_managers.TicketSalesFragmentDataManager
    public PricePerDay getPricePerDay(TicketProductParameters ticketProductParameters, TicketProductServiceResponse ticketProductServiceResponse) {
        s.t(ticketProductServiceResponse, "response must not be null");
        return ((TicketProductServiceResponseImpl) ticketProductServiceResponse).getPricePerDay(ticketProductParameters);
    }

    @Override // com.disney.wdpro.ticket_sales_managers.TicketSalesFragmentDataManager
    public String getProductIdByTier(TicketProductServiceResponse ticketProductServiceResponse, String str) {
        return (String) ticketProductServiceResponse.getProductIdByTier(DiscountGroupType.STD_GST.getDiscountGroupId()).get(str);
    }

    @Override // com.disney.wdpro.ticket_sales_managers.TicketSalesFragmentDataManager
    public p<SelectedTicketProducts> getSelectedTicketProducts(TicketProductParameters ticketProductParameters, TicketProductServiceResponse ticketProductServiceResponse) {
        s.t(ticketProductServiceResponse, "response must not be null");
        s.t(ticketProductParameters, "parameters must not be null");
        return validateSelectedProducts(((TicketProductServiceResponseImpl) ticketProductServiceResponse).getSelectedTicketProducts(ticketProductParameters), ticketProductParameters);
    }

    @Override // com.disney.wdpro.ticket_sales_managers.TicketSalesFragmentDataManager
    public x0<Integer, String> getTierNameByPriority(TicketProductServiceResponse ticketProductServiceResponse, TicketDay ticketDay) {
        x0<String, TicketTierNameDescription> availableTicketTierDeltaData = getAvailableTicketTierDeltaData(ticketProductServiceResponse, ticketDay);
        LinkedHashMap linkedHashMapX = q1.x();
        for (Map.Entry entry : availableTicketTierDeltaData.entrySet()) {
            int priority = ((TicketTierNameDescription) entry.getValue()).getPriority();
            linkedHashMapX.put(Integer.valueOf(priority), (String) ((TicketTierNameDescription) entry.getValue()).getTextName().c());
        }
        return x0.e(linkedHashMapX);
    }

    @Override // com.disney.wdpro.ticket_sales_managers.TicketSalesFragmentDataManager
    public boolean isTieredDay(int i, TicketProductServiceResponse ticketProductServiceResponse) {
        return DAYS_WITH_TIERED_TICKETS.contains(Integer.valueOf(i));
    }

    @Override // com.disney.wdpro.ticket_sales_managers.TicketSalesFragmentDataManager
    public boolean isTieredTicketsEnabled(TicketProductServiceResponse ticketProductServiceResponse) {
        s.t(ticketProductServiceResponse, "response must not be null");
        return ((TicketProductServiceResponseImpl) ticketProductServiceResponse).isTieredTicketsEnabled();
    }

    @Override // com.disney.wdpro.ticket_sales_managers.TicketSalesFragmentDataManager
    public TicketSalesFragmentDataEvent loadTicketSalesFragmentData(TicketSalesFragmentDataRequestParameters ticketSalesFragmentDataRequestParameters) {
        TicketSalesFragmentDataEvent ticketSalesFragmentDataEvent = new TicketSalesFragmentDataEvent(ticketSalesFragmentDataRequestParameters.getRequestId());
        try {
            TicketProductServiceResponse ticketProducts = getTicketProducts(ticketSalesFragmentDataRequestParameters);
            ticketSalesFragmentDataEvent.setResult(ticketProducts);
            p offers = ticketProducts.getOffers();
            p affiliations = ticketProducts.getAffiliations();
            if (offers.d() && affiliations.d()) {
                ticketSalesFragmentDataEvent.setOfferList(this.residentOffersDataFactory.buildOfferList((Map) offers.c(), ticketProducts.getFeatureDtoMap(), (Map) affiliations.c()));
            }
            this.crashHelper.trackTimedActionEnd(TicketAndPassesServiceConstants.ANALYTICS_LOAD_TIME_COMMERCE_EVENT, TicketAndPassesServiceConstants.ANALYTICS_PRODUCT_TYPES);
            return ticketSalesFragmentDataEvent;
        } catch (Exception e) {
            this.crashHelper.logHandledException(e);
            ticketSalesFragmentDataEvent.setException(e);
            return ticketSalesFragmentDataEvent;
        }
    }

    @Override // com.disney.wdpro.ticket_sales_managers.TicketSalesFragmentDataManager
    public TicketSalesHeroImageEvent loadTicketSalesHeroImageUrlEvent() {
        TicketSalesHeroImageEvent ticketSalesHeroImageEvent = new TicketSalesHeroImageEvent();
        HeroImageResponse heroImageResponse = this.heroImageResponse;
        if (heroImageResponse != null) {
            ticketSalesHeroImageEvent.setResult(getHeroImageUrl(heroImageResponse));
            return ticketSalesHeroImageEvent;
        }
        try {
            HeroImageResponse ticketSalesHeroImage = this.productAssemblerApiClient.getTicketSalesHeroImage();
            this.heroImageResponse = ticketSalesHeroImage;
            ticketSalesHeroImageEvent.setResult(getHeroImageUrl(ticketSalesHeroImage));
            return ticketSalesHeroImageEvent;
        } catch (Exception e) {
            this.crashHelper.logHandledException(e);
            ticketSalesHeroImageEvent.setException(e);
            return ticketSalesHeroImageEvent;
        }
    }

    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public TicketSalesFragmentDataManager m10noCache() {
        throw new UnsupportedOperationException("Should be handled by proxy");
    }

    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public TicketSalesFragmentDataManager m11preload() {
        throw new UnsupportedOperationException("Should be handled by proxy");
    }
}
