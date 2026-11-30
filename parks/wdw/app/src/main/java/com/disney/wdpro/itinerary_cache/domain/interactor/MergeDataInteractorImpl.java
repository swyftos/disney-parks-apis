package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.domain.interactor.transaction.MergeDataTransaction;
import com.disney.wdpro.itinerary_cache.domain.interactor.transaction.MergeItineraryItemsSyncTransaction;
import com.disney.wdpro.itinerary_cache.domain.model.MergeDataEvent;
import com.disney.wdpro.itinerary_cache.domain.notification.ItineraryCacheChangesNotifier;
import com.disney.wdpro.itinerary_cache.model.entity.EntityStatus;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryItemEntity;
import com.disney.wdpro.itinerary_cache.model.transfomer.DiningItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.FDSItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.FastPassItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.LineEntitlementItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.NDREItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.NonBookableItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.PersonalScheduleItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.transfomer.ResortItemWrapperTransformer;
import com.disney.wdpro.itinerary_cache.model.util.ItineraryCacheUtils;
import com.disney.wdpro.itinerary_cache.model.util.SecurityUtils;
import com.disney.wdpro.itinerary_cache.model.wrapper.ItineraryItemWrapper;
import com.disney.wdpro.itinerary_cache.security.EncryptionHelper;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes5.dex */
@Singleton
public class MergeDataInteractorImpl implements MergeDataInteractor {
    private static final long SERVER_DELAY_MILLISECONDS = 60000;
    private final AuthenticationManager authenticationManager;
    private final ItineraryDatabase database;
    private final DiningItemDao diningItemDao;
    private final DiningItemWrapperTransformer diningItemWrapperTransformer;
    private final EncryptionHelper encryptionHelper = EncryptionHelper.getInstance();
    private final FastPassItemDao fastPassItemDao;
    private final FastPassItemWrapperTransformer fastPassItemWrapperTransformer;
    private final FDSItemDao fdsItemDao;
    private final FDSItemWrapperTransformer fdsItemWrapperTransformer;
    private final GuestDao guestDao;
    private final ItineraryCacheChangesNotifier itineraryCacheChangesNotifier;
    private final ItineraryCacheDao itineraryCacheDao;
    private final ItineraryItemEntityInserter itineraryItemEntityInserter;
    private final LineEntitlementItemDao lineEntitlementItemDao;
    private final LineEntitlementItemWrapperTransformer lineEntitlementItemWrapperTransformer;
    private final NDREItemDao ndreItemDao;
    private final NDREItemWrapperTransformer ndreItemWrapperTransformer;
    private final NonBookableItemDao nonBookableItemDao;
    private final NonBookableItemWrapperTransformer nonBookableItemWrapperTransformer;
    private final PersonalScheduleItemDao personalScheduleItemDao;
    private final PersonalScheduleItemWrapperTransformer personalScheduleItemWrapperTransformer;
    private final ResortItemDao resortItemDao;
    private final ResortItemWrapperTransformer resortItemWrapperTransformer;

    @Inject
    public MergeDataInteractorImpl(AuthenticationManager authenticationManager, ItineraryDatabase itineraryDatabase, ItineraryItemEntityInserter itineraryItemEntityInserter, ResortItemWrapperTransformer resortItemWrapperTransformer, FastPassItemWrapperTransformer fastPassItemWrapperTransformer, FDSItemWrapperTransformer fDSItemWrapperTransformer, LineEntitlementItemWrapperTransformer lineEntitlementItemWrapperTransformer, DiningItemWrapperTransformer diningItemWrapperTransformer, NonBookableItemWrapperTransformer nonBookableItemWrapperTransformer, PersonalScheduleItemWrapperTransformer personalScheduleItemWrapperTransformer, NDREItemWrapperTransformer nDREItemWrapperTransformer, ItineraryCacheDao itineraryCacheDao, GuestDao guestDao, ResortItemDao resortItemDao, FastPassItemDao fastPassItemDao, FDSItemDao fDSItemDao, LineEntitlementItemDao lineEntitlementItemDao, DiningItemDao diningItemDao, NonBookableItemDao nonBookableItemDao, PersonalScheduleItemDao personalScheduleItemDao, NDREItemDao nDREItemDao, ItineraryCacheChangesNotifier itineraryCacheChangesNotifier) {
        this.authenticationManager = authenticationManager;
        this.database = itineraryDatabase;
        this.itineraryItemEntityInserter = itineraryItemEntityInserter;
        this.resortItemWrapperTransformer = resortItemWrapperTransformer;
        this.fastPassItemWrapperTransformer = fastPassItemWrapperTransformer;
        this.fdsItemWrapperTransformer = fDSItemWrapperTransformer;
        this.lineEntitlementItemWrapperTransformer = lineEntitlementItemWrapperTransformer;
        this.diningItemWrapperTransformer = diningItemWrapperTransformer;
        this.nonBookableItemWrapperTransformer = nonBookableItemWrapperTransformer;
        this.personalScheduleItemWrapperTransformer = personalScheduleItemWrapperTransformer;
        this.ndreItemWrapperTransformer = nDREItemWrapperTransformer;
        this.itineraryCacheDao = itineraryCacheDao;
        this.guestDao = guestDao;
        this.resortItemDao = resortItemDao;
        this.fastPassItemDao = fastPassItemDao;
        this.fdsItemDao = fDSItemDao;
        this.lineEntitlementItemDao = lineEntitlementItemDao;
        this.diningItemDao = diningItemDao;
        this.nonBookableItemDao = nonBookableItemDao;
        this.personalScheduleItemDao = personalScheduleItemDao;
        this.ndreItemDao = nDREItemDao;
        this.itineraryCacheChangesNotifier = itineraryCacheChangesNotifier;
    }

    private List<ItineraryItem> getPlansFromCache(boolean z) {
        SecurityStringWrapper securityStringWrapper = new SecurityStringWrapper(this.encryptionHelper, this.authenticationManager.getUserSwid());
        ArrayList arrayListI = com.google.common.collect.q1.i();
        ResortItemWrapperTransformer resortItemWrapperTransformer = this.resortItemWrapperTransformer;
        ResortItemDao resortItemDao = this.resortItemDao;
        EntityStatus entityStatus = EntityStatus.LOCALLY_DELETED;
        arrayListI.addAll(resortItemWrapperTransformer.mapWrappersToItems(resortItemDao.getAllResortItems(securityStringWrapper, entityStatus)));
        arrayListI.addAll(this.fastPassItemWrapperTransformer.mapWrappersToItems(this.fastPassItemDao.getAllFastPassItems(securityStringWrapper, entityStatus)));
        arrayListI.addAll(this.fdsItemWrapperTransformer.mapWrappersToItems(this.fdsItemDao.getAllFDSItems(securityStringWrapper, entityStatus)));
        arrayListI.addAll(this.lineEntitlementItemWrapperTransformer.mapWrappersToItems(this.lineEntitlementItemDao.getAllLineEntitlementItems(securityStringWrapper, entityStatus)));
        arrayListI.addAll(this.diningItemWrapperTransformer.mapWrappersToItems(this.diningItemDao.getAllDiningItems(securityStringWrapper, entityStatus)));
        arrayListI.addAll(this.nonBookableItemWrapperTransformer.mapWrappersToItems(this.nonBookableItemDao.getAllNonBookableItems(securityStringWrapper, entityStatus)));
        arrayListI.addAll(this.personalScheduleItemWrapperTransformer.mapWrappersToItems(this.personalScheduleItemDao.getAllPersonalSchedules(securityStringWrapper, entityStatus)));
        arrayListI.addAll(this.ndreItemWrapperTransformer.mapWrappersToItems(this.ndreItemDao.getAllNDREItems(securityStringWrapper, entityStatus)));
        return z ? ItineraryCacheUtils.filterPlansWithoutFamilyMembers(arrayListI, ItineraryCacheUtils.getUserXid(this.authenticationManager)) : arrayListI;
    }

    private void mergeItemsOnCache(List<ItineraryItem> list, boolean z, MergeDataEvent mergeDataEvent) throws Throwable {
        MergeDataInteractorImpl mergeDataInteractorImpl;
        Throwable th;
        ItineraryItemEntity itineraryItem;
        ArrayList arrayListI = com.google.common.collect.q1.i();
        ArrayList arrayListI2 = com.google.common.collect.q1.i();
        ArrayList arrayListI3 = com.google.common.collect.q1.i();
        long time = new Date().getTime();
        String userSwid = this.authenticationManager.getUserSwid();
        SecurityStringWrapper securityStringWrapper = new SecurityStringWrapper(this.encryptionHelper, userSwid);
        try {
            this.database.beginTransaction();
            List<ItineraryItemWrapper> allItineraryItems = this.itineraryCacheDao.getAllItineraryItems(securityStringWrapper);
            if (z) {
                try {
                    allItineraryItems = ItineraryCacheUtils.getItemsForDashboard(allItineraryItems, ItineraryCacheUtils.getUserXid(this.authenticationManager));
                } catch (Throwable th2) {
                    th = th2;
                    mergeDataInteractorImpl = this;
                    mergeDataInteractorImpl.database.endTransaction();
                    throw th;
                }
            }
            ArrayList arrayListJ = com.google.common.collect.q1.j(list);
            Collections.sort(arrayListJ, new Comparator() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.b3
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ((ItineraryItem) obj).getId().compareTo(((ItineraryItem) obj2).getId());
                }
            });
            Collections.sort(allItineraryItems, new Comparator() { // from class: com.disney.wdpro.itinerary_cache.domain.interactor.c3
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ItineraryCacheUtils.compareStrings(((ItineraryItemWrapper) obj).getItineraryItem().getId().getValue(), ((ItineraryItemWrapper) obj2).getItineraryItem().getId().getValue());
                }
            });
            Iterator<ItineraryItemWrapper> it = allItineraryItems.iterator();
            Iterator it2 = arrayListJ.iterator();
            ItineraryItemEntity itineraryItem2 = it.hasNext() ? it.next().getItineraryItem() : null;
            ItineraryItem itineraryItem3 = it2.hasNext() ? (ItineraryItem) it2.next() : null;
            ItineraryItemEntity itineraryItem4 = itineraryItem2;
            while (itineraryItem4 != null && itineraryItem3 != null) {
                int iCompareStrings = ItineraryCacheUtils.compareStrings(itineraryItem4.getId().getValue(), itineraryItem3.getId());
                if (iCompareStrings == 0) {
                    mergeDataInteractorImpl = this;
                    try {
                        mergeDataInteractorImpl.presentOnItemsToMergePresentOnCache(arrayListI3, time, itineraryItem4, itineraryItem3);
                        itineraryItem = it.hasNext() ? it.next().getItineraryItem() : null;
                        itineraryItem3 = it2.hasNext() ? (ItineraryItem) it2.next() : null;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        mergeDataInteractorImpl.database.endTransaction();
                        throw th;
                    }
                } else {
                    mergeDataInteractorImpl = this;
                    if (iCompareStrings < 0) {
                        mergeDataInteractorImpl.notPresentOnItemsToMergePresentOnCache(arrayListI2, time, itineraryItem4);
                        itineraryItem = it.hasNext() ? it.next().getItineraryItem() : null;
                    } else {
                        mergeDataInteractorImpl.presentOnItemsToMergeNotPresentOnCache(arrayListI, itineraryItem3);
                        itineraryItem3 = it2.hasNext() ? (ItineraryItem) it2.next() : null;
                    }
                    this = mergeDataInteractorImpl;
                }
                itineraryItem4 = itineraryItem;
                this = mergeDataInteractorImpl;
            }
            mergeDataInteractorImpl = this;
            while (itineraryItem4 != null) {
                mergeDataInteractorImpl.notPresentOnItemsToMergePresentOnCache(arrayListI2, time, itineraryItem4);
                itineraryItem4 = it.hasNext() ? it.next().getItineraryItem() : null;
            }
            while (itineraryItem3 != null) {
                arrayListI.add(itineraryItem3);
                itineraryItem3 = it2.hasNext() ? (ItineraryItem) it2.next() : null;
            }
            ArrayList arrayListJ2 = com.google.common.collect.q1.j(arrayListI3);
            arrayListJ2.addAll(arrayListI);
            mergeDataInteractorImpl.itineraryItemEntityInserter.insertItineraryItems(userSwid, arrayListJ2, EntityStatus.SYNCED);
            mergeDataInteractorImpl.itineraryCacheDao.deleteItineraryItems(SecurityUtils.getSecureIds(arrayListI2, mergeDataInteractorImpl.encryptionHelper));
            mergeDataInteractorImpl.guestDao.cleanAllNotUsed(securityStringWrapper);
            mergeDataInteractorImpl.database.setTransactionSuccessful();
            mergeDataInteractorImpl.database.endTransaction();
            mergeDataInteractorImpl.itineraryCacheChangesNotifier.checkForChangeListenerSubscribers(arrayListI, arrayListI3);
            if (mergeDataEvent != null) {
                mergeDataEvent.setAddedItems(arrayListI);
                mergeDataEvent.setRemovedItems(arrayListI2);
                mergeDataEvent.setUpdatedItems(arrayListI3);
            }
        } catch (Throwable th4) {
            th = th4;
            mergeDataInteractorImpl = this;
        }
    }

    private void notPresentOnItemsToMergePresentOnCache(List<String> list, long j, ItineraryItemEntity itineraryItemEntity) {
        EntityStatus entityStatus = itineraryItemEntity.getEntityStatus();
        long time = j - itineraryItemEntity.getLastUpdate().getTime();
        if (entityStatus == EntityStatus.SYNCED || entityStatus == EntityStatus.LOCALLY_DELETED || (entityStatus == EntityStatus.LOCALLY_MODIFIED && time > SERVER_DELAY_MILLISECONDS)) {
            list.add(itineraryItemEntity.getId().getValue());
        }
    }

    private void presentOnItemsToMergeNotPresentOnCache(List<ItineraryItem> list, ItineraryItem itineraryItem) {
        list.add(itineraryItem);
    }

    private void presentOnItemsToMergePresentOnCache(List<ItineraryItem> list, long j, ItineraryItemEntity itineraryItemEntity, ItineraryItem itineraryItem) {
        EntityStatus entityStatus = itineraryItemEntity.getEntityStatus();
        if (EntityStatus.SYNCED.equals(entityStatus)) {
            list.add(itineraryItem);
            return;
        }
        if (entityStatus == EntityStatus.LOCALLY_MODIFIED || entityStatus == EntityStatus.LOCALLY_DELETED) {
            ItineraryType itineraryTypeFindType = ItineraryType.findType(itineraryItemEntity.getType());
            long time = j - itineraryItemEntity.getLastUpdate().getTime();
            if (itineraryTypeFindType == ItineraryType.FASTPASS_ITINERARY_TYPE || time > SERVER_DELAY_MILLISECONDS) {
                list.add(itineraryItem);
            }
        }
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.MergeDataInteractor
    public MergeDataEvent execute(MergeDataTransaction mergeDataTransaction) throws Throwable {
        MergeDataEvent mergeDataEvent = new MergeDataEvent();
        mergeItemsOnCache(mergeDataTransaction.getItineraryItems(), mergeDataTransaction.isDashboard().booleanValue(), mergeDataEvent);
        mergeDataEvent.setResult(getPlansFromCache(mergeDataTransaction.isDashboard().booleanValue()));
        if (mergeDataTransaction.getStartTime() != null) {
            mergeDataEvent.setStartTime(mergeDataTransaction.getStartTime());
        }
        return mergeDataEvent;
    }

    @Override // com.disney.wdpro.itinerary_cache.domain.interactor.MergeDataInteractor
    public List<ItineraryItem> executeSync(MergeItineraryItemsSyncTransaction mergeItineraryItemsSyncTransaction) throws Throwable {
        mergeItemsOnCache(mergeItineraryItemsSyncTransaction.getItineraryItems(), mergeItineraryItemsSyncTransaction.isLoggedGuestAndFamilyPlansOnly(), null);
        return getPlansFromCache(mergeItineraryItemsSyncTransaction.isLoggedGuestAndFamilyPlansOnly());
    }
}
