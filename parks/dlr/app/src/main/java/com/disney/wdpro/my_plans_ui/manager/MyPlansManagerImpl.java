package com.disney.wdpro.my_plans_ui.manager;

import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.itinerary_cache.domain.interactor.params.ItineraryCacheParams;
import com.disney.wdpro.itinerary_cache.domain.interactor.params.ItineraryCachePlanParams;
import com.disney.wdpro.itinerary_cache.predicates.MyPlansPlansPredicate;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManagerImpl;
import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.business.itinerary.ItineraryApiClient;
import com.disney.wdpro.service.model.commons.ItineraryResponse;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.resort_dlr.DlrResortItem;
import com.google.common.base.t;
import com.google.common.base.y;
import com.google.common.collect.e0;
import java.io.IOException;
import javax.inject.Inject;
import sk0.a;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class MyPlansManagerImpl implements MyPlansManager {
    private final ItineraryCacheApiClient cacheApiClient;
    private final ItineraryApiClient itineraryApiClient;
    private final a<MyPlansConfiguration> myPlansConfiguration;

    @Inject
    public MyPlansManagerImpl(ItineraryApiClient itineraryApiClient, a<MyPlansConfiguration> aVar, ItineraryCacheApiClient itineraryCacheApiClient) {
        this.itineraryApiClient = itineraryApiClient;
        this.myPlansConfiguration = aVar;
        this.cacheApiClient = itineraryCacheApiClient;
    }

    public static /* synthetic */ boolean a(String str, ItineraryItem itineraryItem) {
        if (itineraryItem != null) {
            return y.b(str) || !itineraryItem.getId().equals(str);
        }
        return false;
    }

    public static t<ItineraryItem> cancelledItem(final String str) {
        return new t() { // from class: p20.a
            public final boolean apply(Object obj) {
                return MyPlansManagerImpl.a(str, (ItineraryItem) obj);
            }
        };
    }

    @Override // com.disney.wdpro.my_plans_ui.manager.MyPlansManager
    public MyPlansManager.EnchantingExtrasEvent cancelReservation(String str) {
        MyPlansManager.EnchantingExtrasEvent enchantingExtrasEvent = new MyPlansManager.EnchantingExtrasEvent();
        try {
            this.itineraryApiClient.cancelActivityReservation(str);
            enchantingExtrasEvent.setResult(true);
            return enchantingExtrasEvent;
        } catch (Exception e) {
            enchantingExtrasEvent.setException(e);
            return enchantingExtrasEvent;
        }
    }

    @Override // com.disney.wdpro.my_plans_ui.manager.MyPlansManager
    public MyPlansManager.PlanFromCacheEvent getEECPlanFromCache(String str) {
        MyPlansManager.PlanFromCacheEvent planFromCacheEvent = new MyPlansManager.PlanFromCacheEvent(str);
        try {
            planFromCacheEvent.setResult(this.cacheApiClient.retrieveItineraryItemById(new ItineraryCachePlanParams.Builder(str, ItineraryType.NON_DINE_RESERVABLE_EXPERIENCE).withServiceCallSource(ItineraryServiceCallSource.MY_PLANS).build()));
            return planFromCacheEvent;
        } catch (Exception e) {
            planFromCacheEvent.setException(e);
            return planFromCacheEvent;
        }
    }

    @Override // com.disney.wdpro.my_plans_ui.manager.MyPlansManager
    public MyPlansManager.NonStdRedeemCTAEvent nonStdRedeemCtaClicked(String str) {
        MyPlansManager.NonStdRedeemCTAEvent nonStdRedeemCTAEvent = new MyPlansManager.NonStdRedeemCTAEvent();
        nonStdRedeemCTAEvent.setResult(str);
        return nonStdRedeemCTAEvent;
    }

    @Override // com.disney.wdpro.my_plans_ui.manager.MyPlansManager
    public MyPlansManager.OrderFoodCTAEvent orderFoodCtaClicked() {
        return new MyPlansManager.OrderFoodCTAEvent();
    }

    @Override // com.disney.wdpro.my_plans_ui.manager.MyPlansManager
    public MyPlansManager.StdRedeemCTAEvent redeemCtaClicked(String str) {
        MyPlansManager.StdRedeemCTAEvent stdRedeemCTAEvent = new MyPlansManager.StdRedeemCTAEvent();
        stdRedeemCTAEvent.setResult(str);
        return stdRedeemCTAEvent;
    }

    @Override // com.disney.wdpro.my_plans_ui.manager.MyPlansManager
    public MyPlansManager.MyPlansEvent retrieveMyPlans(boolean z, Long l) {
        return retrieveMyPlans(z, null, l);
    }

    @Override // com.disney.wdpro.my_plans_ui.manager.MyPlansManager
    public MyPlansManager.StartCheckInCTAEvent startCheckInCTAEventClicked(DlrResortItem dlrResortItem) {
        MyPlansManager.StartCheckInCTAEvent startCheckInCTAEvent = new MyPlansManager.StartCheckInCTAEvent();
        startCheckInCTAEvent.setResult(dlrResortItem);
        return startCheckInCTAEvent;
    }

    @Override // com.disney.wdpro.my_plans_ui.manager.MyPlansManager
    public MyPlansManager.OlciCTAEvent unlockDoorCTAEventClicked(String str) {
        MyPlansManager.OlciCTAEvent olciCTAEvent = new MyPlansManager.OlciCTAEvent();
        olciCTAEvent.setResult(str);
        return olciCTAEvent;
    }

    @Override // com.disney.wdpro.my_plans_ui.manager.MyPlansManager
    public MyPlansManager.MyPlansEvent retrieveMyPlans(boolean z, String str, Long l) {
        MyPlansManager.MyPlansEvent myPlansEvent = new MyPlansManager.MyPlansEvent();
        try {
            ItineraryResponse itineraryResponseRetrieveMyPlans = this.cacheApiClient.retrieveMyPlans(new ItineraryCacheParams.Builder().destinationCode(((MyPlansConfiguration) this.myPlansConfiguration.get()).getDestinationCode()).invalidateCache(z).withServiceCallSource(ItineraryServiceCallSource.MY_PLANS).withParticipantValidation(false).withPlansRequestType(MyPlansPlansPredicate.Type.TOMORROW_ONWARDS_PLANS).build());
            e0.p(itineraryResponseRetrieveMyPlans.getItineraryItems()).k(cancelledItem(str));
            myPlansEvent.setResult(itineraryResponseRetrieveMyPlans);
            myPlansEvent.setStartTime(l);
            return myPlansEvent;
        } catch (IOException e) {
            myPlansEvent.setException(e);
            return myPlansEvent;
        }
    }
}
