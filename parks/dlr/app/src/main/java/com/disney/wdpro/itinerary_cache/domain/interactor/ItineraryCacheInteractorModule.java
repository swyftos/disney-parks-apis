package com.disney.wdpro.itinerary_cache.domain.interactor;

import android.app.Application;
import com.disney.wdpro.itinerary_cache.domain.interactor.dao.ItineraryResponseDao;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.fastpass.FastPassItem;
import com.disney.wdpro.service.model.genie_plus.GeniePlusItem;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.line_entitlement.FDSItem;
import com.disney.wdpro.service.model.line_entitlement.FlexEntitlementItem;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementItem;
import com.disney.wdpro.service.model.line_entitlement.PremiumEntitlementItem;
import com.disney.wdpro.service.model.line_entitlement.ResortHotelBenefitItem;
import com.disney.wdpro.service.model.non_bookable.NonBookableItem;
import com.disney.wdpro.service.model.non_bookable.PersonalScheduleItem;
import com.disney.wdpro.service.model.non_dine_reservable_experience.NDREItem;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.service.model.resort_dlr.DlrResortItem;
import com.disney.wdpro.service.model.virtual_queue.VirtualQueueItem;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class ItineraryCacheInteractorModule {
    private Application application;

    @interface ItineraryItemKey {
        Class<? extends ItineraryItem> value();
    }

    public ItineraryCacheInteractorModule(Application application) {
        this.application = application;
    }

    public CleanCacheInteractor provideCleanCacheInteractor(ProxyFactory proxyFactory, CleanCacheInteractorImpl cleanCacheInteractorImpl) {
        return (CleanCacheInteractor) proxyFactory.createProxy(cleanCacheInteractorImpl);
    }

    public DeleteItineraryItemsInteractor provideDeleteItineraryItemsInteractor(ProxyFactory proxyFactory, DeleteItineraryItemsInteractorImpl deleteItineraryItemsInteractorImpl) {
        return (DeleteItineraryItemsInteractor) proxyFactory.createProxy(deleteItineraryItemsInteractorImpl);
    }

    @Singleton
    public DiningItemDao provideDiningItemDao(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.diningItemDao();
    }

    @ItineraryItemKey(DiningItem.class)
    public BaseItineraryEntityInserter provideDiningItemEntityInserter(DiningItemEntityInserter diningItemEntityInserter) {
        return diningItemEntityInserter;
    }

    @Singleton
    public DlrResortItemDao provideDlrResortIemDao(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.dlrResortItemDao();
    }

    @ItineraryItemKey(DlrResortItem.class)
    public BaseItineraryEntityInserter provideDlrResortItemEntityInserter(DlrResortItemEntityInserter dlrResortItemEntityInserter) {
        return dlrResortItemEntityInserter;
    }

    @Singleton
    public FastPassItemDao provideFastPassItemDao(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.fastPassItemDao();
    }

    @ItineraryItemKey(FastPassItem.class)
    public BaseItineraryEntityInserter provideFastPassItemEntityInserter(FastPassItemEntityInserter fastPassItemEntityInserter) {
        return fastPassItemEntityInserter;
    }

    @Singleton
    public FlexEntitlementItemDao provideFlexEntitlementItemDao(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.flexEntitlementItemDao();
    }

    @ItineraryItemKey(FlexEntitlementItem.class)
    public BaseItineraryEntityInserter provideFlexEntitlementItemEntityInserter(FlexEntitlementItemEntityInserter flexEntitlementItemEntityInserter) {
        return flexEntitlementItemEntityInserter;
    }

    @Singleton
    public GeniePlusItemDao provideGeniePlusItemDao(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.geniePlusItemDao();
    }

    @ItineraryItemKey(GeniePlusItem.class)
    public BaseItineraryEntityInserter provideGeniePlusItemEntityInserter(GeniePlusItemEntityInserter geniePlusItemEntityInserter) {
        return geniePlusItemEntityInserter;
    }

    @Singleton
    public GuestDao provideGuestDao(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.guestDao();
    }

    public InsertItineraryItemsInteractor provideInsertItineraryItemsInteractor(ProxyFactory proxyFactory, InsertItineraryItemsInteractorImpl insertItineraryItemsInteractorImpl) {
        return (InsertItineraryItemsInteractor) proxyFactory.createProxy(insertItineraryItemsInteractorImpl);
    }

    @Singleton
    public ItineraryCacheDao provideItineraryCacheDao(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.itineraryCacheDao();
    }

    @Singleton
    public ItineraryDatabase provideItineraryDatabase() {
        return (ItineraryDatabase) androidx.room.x.a(this.application, ItineraryDatabase.class, "itinerary_cache").f().e();
    }

    @Singleton
    public FDSItemDao provideItineraryFDSItemDao(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.fdsItemDao();
    }

    @ItineraryItemKey(FDSItem.class)
    public BaseItineraryEntityInserter provideItineraryFDSItemEntityInserter(FDSItemEntityInserter fDSItemEntityInserter) {
        return fDSItemEntityInserter;
    }

    @Singleton
    public ItineraryFacilityItemDao provideItineraryFacilityItemDao(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.itineraryFacilityItemDao();
    }

    @Singleton
    public ItineraryResponseDao provideItineraryResponseDao(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.itineraryResponseDao();
    }

    @Singleton
    public LineEntitlementItemDao provideLineEntitlementItemDao(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.lineEntitlementItemDao();
    }

    @ItineraryItemKey(LineEntitlementItem.class)
    public BaseItineraryEntityInserter provideLineEntitlementItemEntityInserter(LineEntitlementItemEntityInserter lineEntitlementItemEntityInserter) {
        return lineEntitlementItemEntityInserter;
    }

    public LoadItineraryItemsInteractor provideLoadItineraryItemsInteractor(ProxyFactory proxyFactory, LoadItineraryItemsInteractorImpl loadItineraryItemsInteractorImpl) {
        return (LoadItineraryItemsInteractor) proxyFactory.createProxy(loadItineraryItemsInteractorImpl);
    }

    public MergeDataInteractor provideMergeDataInteractor(ProxyFactory proxyFactory, MergeDataInteractorImpl mergeDataInteractorImpl) {
        return (MergeDataInteractor) proxyFactory.createProxy(mergeDataInteractorImpl);
    }

    @Singleton
    public NDREItemDao provideNDREItemDao(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.ndreItemDao();
    }

    @ItineraryItemKey(NDREItem.class)
    public BaseItineraryEntityInserter provideNDREItemEntityInserter(NDREItemEntityInserter nDREItemEntityInserter) {
        return nDREItemEntityInserter;
    }

    @Singleton
    public NonBookableItemDao provideNonBookableItemDao(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.nonBookableItemDao();
    }

    @ItineraryItemKey(NonBookableItem.class)
    public BaseItineraryEntityInserter provideNonBookableItemEntityInserter(NonBookableItemEntityInserter nonBookableItemEntityInserter) {
        return nonBookableItemEntityInserter;
    }

    @Singleton
    public PersonalScheduleItemDao providePersonalScheduleItemDao(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.personalScheduleItemDao();
    }

    @ItineraryItemKey(PersonalScheduleItem.class)
    public BaseItineraryEntityInserter providePersonalScheduleItemEntityInserter(PersonalScheduleItemEntityInserter personalScheduleItemEntityInserter) {
        return personalScheduleItemEntityInserter;
    }

    @Singleton
    public PremiumEntitlementItemDao providePremiumEntitlementItemDao(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.premiumEntitlementItemDao();
    }

    @ItineraryItemKey(PremiumEntitlementItem.class)
    public BaseItineraryEntityInserter providePremiumEntitlementItemEntityInserter(PremiumEntitlementItemEntityInserter premiumEntitlementItemEntityInserter) {
        return premiumEntitlementItemEntityInserter;
    }

    @ItineraryItemKey(ResortHotelBenefitItem.class)
    public BaseItineraryEntityInserter provideResortHotelBenefitEntityInserter(ResortHotelBenefitEntityInserter resortHotelBenefitEntityInserter) {
        return resortHotelBenefitEntityInserter;
    }

    @Singleton
    public ResortHotelBenefitItemDao provideResortHotelBenefitItemDao(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.resortHotelBenefitItemDao();
    }

    @Singleton
    public ResortItemDao provideResortIemDao(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.resortItemDao();
    }

    @ItineraryItemKey(ResortItem.class)
    public BaseItineraryEntityInserter provideResortItemEntityInserter(ResortItemEntityInserter resortItemEntityInserter) {
        return resortItemEntityInserter;
    }

    public SoftDeleteItineraryItemInteractor provideSoftDeleteItineraryItemInteractor(ProxyFactory proxyFactory, SoftDeleteItineraryItemInteractorImpl softDeleteItineraryItemInteractorImpl) {
        return (SoftDeleteItineraryItemInteractor) proxyFactory.createProxy(softDeleteItineraryItemInteractorImpl);
    }

    public UpdateItineraryItemInteractor provideUpdateItineraryItemInteractor(ProxyFactory proxyFactory, UpdateItineraryItemInteractorImpl updateItineraryItemInteractorImpl) {
        return (UpdateItineraryItemInteractor) proxyFactory.createProxy(updateItineraryItemInteractorImpl);
    }

    @ItineraryItemKey(VirtualQueueItem.class)
    public BaseItineraryEntityInserter provideVQItemEntityInserter(VirtualQueueItemEntityInserter virtualQueueItemEntityInserter) {
        return virtualQueueItemEntityInserter;
    }

    @Singleton
    public VirtualQueueItemDao provideVirtualQueueItemDao(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.virtualQueueItemDao();
    }
}
