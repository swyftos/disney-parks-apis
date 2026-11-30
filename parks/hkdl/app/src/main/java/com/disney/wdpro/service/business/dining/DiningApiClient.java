package com.disney.wdpro.service.business.dining;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.midichlorian.annotations.CacheEvict;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import com.disney.wdpro.service.business.CacheRegions;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.business.GuestRole;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.dining.AddOnProduct;
import com.disney.wdpro.service.model.dining.DineOffer;
import com.disney.wdpro.service.model.dining.DineOrder;
import com.disney.wdpro.service.model.dining.DiningAvailabilities;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.dining.DiningItemsOrder;
import com.disney.wdpro.service.model.dining.DiningOrder;
import com.disney.wdpro.service.model.dining.DiningOrderAddOns;
import com.disney.wdpro.service.model.dining.DiningPaymentReference;
import com.disney.wdpro.service.model.dining.DiningReservationDetails;
import com.disney.wdpro.service.model.dining.OrderConfirmation;
import com.disney.wdpro.service.model.dining.ResortReservation;
import com.disney.wdpro.service.model.dining.SubmitOrderModel;
import com.disney.wdpro.service.model.dining.dinnershows.DinnerShow;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningAvailabilities;
import com.disney.wdpro.service.model.itinerary.Guest;
import java.io.IOException;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public interface DiningApiClient {
    @CacheEvict
    @Deprecated
    DineOrderConfirmation bookDiningOrder(DineOrder dineOrder, Guest guest) throws IOException;

    @CacheEvict(regions = {CacheRegions.DINING_API_CLIENT, CacheRegions.MY_PLANS, CacheRegions.TICKETS_AND_PASSES, CacheRegions.DINE_ITINERARY})
    DineOrderConfirmation bookDiningOrder(DiningOrder diningOrder, Guest guest) throws IOException;

    @CacheEvict(regions = {CacheRegions.DINING_API_CLIENT, CacheRegions.MY_PLANS, CacheRegions.TICKETS_AND_PASSES, CacheRegions.DINE_ITINERARY})
    DineOrderConfirmation bookDiningOrderAPP(DiningOrder diningOrder, Guest guest) throws IOException;

    @CacheEvict(regions = {CacheRegions.DINING_API_CLIENT, CacheRegions.MY_PLANS, CacheRegions.TICKETS_AND_PASSES, CacheRegions.DINE_ITINERARY})
    boolean cancelDiningReservation(DiningItem diningItem, boolean z) throws IOException;

    @CacheEvict(regions = {CacheRegions.DINING_API_CLIENT, CacheRegions.MY_PLANS, CacheRegions.TICKETS_AND_PASSES, CacheRegions.DINE_ITINERARY})
    boolean cancelDiningReservation(String str, DestinationCode destinationCode, String str2) throws IOException;

    DiningOrder createDineOrder(String str, String str2, String str3, String str4, DestinationCode destinationCode, String str5) throws IOException;

    @Cacheable
    @Deprecated
    DineOrder createDiningOrder(String str, String str2, String str3, String str4, DestinationCode destinationCode) throws IOException;

    DineOffer fetchDineOffer(String str) throws IOException;

    @Deprecated
    DiningAvailabilities fetchDiningAvailabilities(String str, Date date, DiningApiClientImpl.TimeType timeType, String str2, String str3, String str4, String str5) throws IOException;

    @Deprecated
    DiningAvailabilities fetchDiningAvailabilities(String str, Date date, DiningApiClientImpl.TimeType timeType, String str2, String str3, String str4, String str5, List<ResortReservation> list) throws IOException;

    @CacheEvict(regions = {CacheRegions.MY_PLANS, CacheRegions.DINE_ITINERARY})
    DiningItemsOrder fetchDiningItemsOrder(DiningOrder diningOrder) throws IOException;

    @CacheEvict(regions = {CacheRegions.MY_PLANS, CacheRegions.DINE_ITINERARY})
    List<DiningItem> fetchDiningReservationItems(String str, Date date, Date date2, List<ItineraryType> list, GuestRole guestRole, DestinationCode destinationCode) throws IOException;

    DinnerShow fetchDinnerShow(String str) throws IOException;

    ExplorerDiningAvailabilities fetchExplorerDiningAvailabilities(String str, Date date, String str2, DiningApiClientImpl.TimeType timeType, String str3, String str4, String str5, boolean z, boolean z2, List<ResortReservation> list) throws IOException;

    @Deprecated
    DineOfferConflicts getConflictReservations(String str, String str2, String str3, String str4) throws IOException;

    DineOfferConflicts getConflictReservations(String str, String str2, String str3, String str4, DestinationCode destinationCode) throws IOException;

    DineAvailabilityOffer getDineAvailabilityOffer(String str, String str2, String str3, Date date, int i, DestinationCode destinationCode, List<ResortReservation> list, String str4) throws IOException;

    @Cacheable
    DiningReservationDetails getDiningReservationDetails(String str, DestinationCode destinationCode, String str2) throws IOException;

    f0<DiningOrderAddOns> setAddOns(DiningOrder diningOrder, List<AddOnProduct> list) throws IOException;

    @CacheEvict(regions = {CacheRegions.DINING_API_CLIENT, CacheRegions.MY_PLANS, CacheRegions.TICKETS_AND_PASSES, CacheRegions.DINE_ITINERARY})
    DineOrderConfirmation submitDiningOrder(y yVar, DiningOrder diningOrder, DiningPaymentReference diningPaymentReference, Guest guest, List<Guest> list) throws IOException;

    @CacheEvict(regions = {CacheRegions.DINING_API_CLIENT, CacheRegions.MY_PLANS, CacheRegions.TICKETS_AND_PASSES, CacheRegions.DINE_ITINERARY})
    DineOrderConfirmation submitDiningOrder(SubmitOrderModel submitOrderModel) throws IOException;

    OrderConfirmation submitDiningOrder(DiningOrder diningOrder, DiningPaymentReference diningPaymentReference, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) throws IOException;

    @CacheEvict(regions = {CacheRegions.DINING_API_CLIENT, CacheRegions.MY_PLANS, CacheRegions.TICKETS_AND_PASSES, CacheRegions.DINE_ITINERARY})
    DineOrderConfirmation submitDiningOrderAPP(y yVar, DiningOrder diningOrder, Guest guest, List<Guest> list, boolean z) throws IOException;

    @CacheEvict(regions = {CacheRegions.DINING_API_CLIENT, CacheRegions.MY_PLANS, CacheRegions.TICKETS_AND_PASSES, CacheRegions.DINE_ITINERARY})
    DineOrderConfirmation submitDiningOrderAPP(SubmitOrderModel submitOrderModel) throws IOException;

    @CacheEvict(regions = {CacheRegions.DINING_API_CLIENT, CacheRegions.MY_PLANS, CacheRegions.TICKETS_AND_PASSES, CacheRegions.DINE_ITINERARY})
    DiningItemsOrder submitParticipants(SubmitOrderModel submitOrderModel) throws IOException;

    void thawTableServiceOffer(String str) throws IOException;

    @CacheEvict(regions = {CacheRegions.MY_PLANS, CacheRegions.DINE_ITINERARY})
    boolean updateDiningOrder(Guest guest, List<Guest> list, String str) throws IOException;

    @CacheEvict(regions = {CacheRegions.MY_PLANS, CacheRegions.DINE_ITINERARY})
    boolean updatePartyGuests(String str, List<Guest> list, DestinationCode destinationCode, String str2) throws IOException;
}
