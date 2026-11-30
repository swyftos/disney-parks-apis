package com.disney.wdpro.virtualqueue.service.model;

import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J \u0010\u0011\u001a\u00020\u0012*\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/TripLinkedGuestsResponseMapper;", "", "<init>", "()V", "map", "Lcom/disney/wdpro/virtualqueue/service/model/GetTripLinkedGuestsResponse;", "response", "Lcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsResponse;", VirtualQueueConstants.QUEUE_ID_PARAM, "", "enforceSelectionLimit", "", "allEligible", "", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "selectionLimit", "", "toTripGuest", "Lcom/disney/wdpro/virtualqueue/service/model/TripGuest;", "isSelected", "", "ineligibleReason", "Lcom/disney/wdpro/virtualqueue/service/model/TripGuestIneligibleReason;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTripLinkedGuestsResponseMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TripLinkedGuestsResponseMapper.kt\ncom/disney/wdpro/virtualqueue/service/model/TripLinkedGuestsResponseMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n1374#2:127\n1460#2,5:128\n774#2:133\n865#2,2:134\n774#2:136\n865#2,2:137\n774#2:140\n865#2,2:141\n774#2:143\n865#2,2:144\n1563#2:146\n1634#2,3:147\n774#2:150\n865#2,2:151\n1563#2:153\n1634#2,3:154\n1563#2:157\n1634#2,3:158\n774#2:161\n865#2,2:162\n1563#2:164\n1634#2,3:165\n774#2:168\n865#2,2:169\n1563#2:171\n1634#2,3:172\n1#3:139\n*S KotlinDebug\n*F\n+ 1 TripLinkedGuestsResponseMapper.kt\ncom/disney/wdpro/virtualqueue/service/model/TripLinkedGuestsResponseMapper\n*L\n7#1:127\n7#1:128,5\n17#1:133\n17#1:134,2\n18#1:136\n18#1:137,2\n25#1:140\n25#1:141,2\n28#1:143\n28#1:144,2\n37#1:146\n37#1:147,3\n40#1:150\n40#1:151,2\n41#1:153\n41#1:154,3\n44#1:157\n44#1:158,3\n47#1:161\n47#1:162,2\n48#1:164\n48#1:165,3\n79#1:168\n79#1:169,2\n79#1:171\n79#1:172,3\n*E\n"})
public final class TripLinkedGuestsResponseMapper {
    public static final int $stable = 0;

    @NotNull
    public static final TripLinkedGuestsResponseMapper INSTANCE = new TripLinkedGuestsResponseMapper();

    private TripLinkedGuestsResponseMapper() {
    }

    private final Set<String> enforceSelectionLimit(List<LinkedGuest> allEligible, int selectionLimit) {
        Object next;
        Object obj = null;
        if (selectionLimit > 0) {
            Iterator<T> it = allEligible.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((LinkedGuest) next).getIsPrimaryGuest());
            LinkedGuest linkedGuest = (LinkedGuest) next;
            ArrayList arrayList = new ArrayList();
            if (linkedGuest != null) {
                arrayList.add(linkedGuest.getGuestId());
            }
            for (LinkedGuest linkedGuest2 : allEligible) {
                if (arrayList.size() >= selectionLimit) {
                    break;
                }
                if (!Intrinsics.areEqual(linkedGuest2.getGuestId(), linkedGuest != null ? linkedGuest.getGuestId() : null) && linkedGuest2.getIsPreselected()) {
                    arrayList.add(linkedGuest2.getGuestId());
                }
            }
            return CollectionsKt.toSet(arrayList);
        }
        List<LinkedGuest> list = allEligible;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((LinkedGuest) obj2).getIsPreselected()) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((LinkedGuest) it2.next()).getGuestId());
        }
        Set<String> mutableSet = CollectionsKt.toMutableSet(arrayList3);
        for (Object obj3 : list) {
            if (((LinkedGuest) obj3).getIsPrimaryGuest()) {
                obj = obj3;
                break;
            }
        }
        LinkedGuest linkedGuest3 = (LinkedGuest) obj;
        if (linkedGuest3 != null) {
            mutableSet.add(linkedGuest3.getGuestId());
        }
        return mutableSet;
    }

    private final TripGuest toTripGuest(LinkedGuest linkedGuest, boolean z, TripGuestIneligibleReason tripGuestIneligibleReason) {
        return new TripGuest(linkedGuest.getGuestId(), z, linkedGuest.getFirstName() + VirtualQueueConstants.SPACE + linkedGuest.getLastName(), linkedGuest.getFirstName(), linkedGuest.getLastName(), linkedGuest.getAvatarImageUrl(), linkedGuest.getIsPrimaryGuest(), linkedGuest.getSku(), linkedGuest.getType().name(), null, tripGuestIneligibleReason, null, false, 2560, null);
    }

    static /* synthetic */ TripGuest toTripGuest$default(TripLinkedGuestsResponseMapper tripLinkedGuestsResponseMapper, LinkedGuest linkedGuest, boolean z, TripGuestIneligibleReason tripGuestIneligibleReason, int i, Object obj) {
        if ((i & 2) != 0) {
            tripGuestIneligibleReason = null;
        }
        return tripLinkedGuestsResponseMapper.toTripGuest(linkedGuest, z, tripGuestIneligibleReason);
    }

    @NotNull
    public final GetTripLinkedGuestsResponse map(@NotNull GetLinkedGuestsResponse response, @NotNull String queueId) {
        Object next;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(queueId, VirtualQueueConstants.QUEUE_ID_PARAM);
        Set set = CollectionsKt.toSet(response.getTripGuestIds());
        List<Conflict> conflicts = response.getConflicts();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = conflicts.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((Conflict) it.next()).getGuestIds());
        }
        Set set2 = CollectionsKt.toSet(arrayList);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Conflict conflict : response.getConflicts()) {
            Iterator<String> it2 = conflict.getGuestIds().iterator();
            while (it2.hasNext()) {
                linkedHashMap.putIfAbsent(it2.next(), conflict.getConflictType());
            }
        }
        List<LinkedGuest> guests = response.getGuests();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : guests) {
            if (set.contains(((LinkedGuest) obj).getGuestId())) {
                arrayList2.add(obj);
            }
        }
        List<LinkedGuest> guests2 = response.getGuests();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : guests2) {
            if (!set.contains(((LinkedGuest) obj2).getGuestId())) {
                arrayList3.add(obj2);
            }
        }
        Iterator<T> it3 = response.getQueues().iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
        } while (!Intrinsics.areEqual(((Queue) next).getQueueId(), queueId));
        Queue queue = (Queue) next;
        int maxPartySize = queue != null ? queue.getMaxPartySize() : 0;
        ArrayList<LinkedGuest> arrayList4 = new ArrayList();
        for (Object obj3 : arrayList2) {
            if (!set2.contains(((LinkedGuest) obj3).getGuestId())) {
                arrayList4.add(obj3);
            }
        }
        ArrayList<LinkedGuest> arrayList5 = new ArrayList();
        for (Object obj4 : arrayList3) {
            if (!set2.contains(((LinkedGuest) obj4).getGuestId())) {
                arrayList5.add(obj4);
            }
        }
        Set<String> setEnforceSelectionLimit = enforceSelectionLimit(CollectionsKt.plus(arrayList4, arrayList5), maxPartySize);
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        for (LinkedGuest linkedGuest : arrayList4) {
            arrayList6.add(toTripGuest$default(INSTANCE, linkedGuest, setEnforceSelectionLimit.contains(linkedGuest.getGuestId()), null, 2, null));
        }
        ArrayList<LinkedGuest> arrayList7 = new ArrayList();
        for (Object obj5 : arrayList2) {
            if (set2.contains(((LinkedGuest) obj5).getGuestId())) {
                arrayList7.add(obj5);
            }
        }
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
        for (LinkedGuest linkedGuest2 : arrayList7) {
            TripLinkedGuestsResponseMapper tripLinkedGuestsResponseMapper = INSTANCE;
            String str = (String) linkedHashMap.get(linkedGuest2.getGuestId());
            arrayList8.add(tripLinkedGuestsResponseMapper.toTripGuest(linkedGuest2, false, str != null ? new TripGuestIneligibleReason(str, false, null, 6, null) : null));
        }
        ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
        for (LinkedGuest linkedGuest3 : arrayList5) {
            arrayList9.add(toTripGuest$default(INSTANCE, linkedGuest3, setEnforceSelectionLimit.contains(linkedGuest3.getGuestId()), null, 2, null));
        }
        ArrayList<LinkedGuest> arrayList10 = new ArrayList();
        for (Object obj6 : arrayList3) {
            if (set2.contains(((LinkedGuest) obj6).getGuestId())) {
                arrayList10.add(obj6);
            }
        }
        ArrayList arrayList11 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList10, 10));
        for (LinkedGuest linkedGuest4 : arrayList10) {
            TripLinkedGuestsResponseMapper tripLinkedGuestsResponseMapper2 = INSTANCE;
            String str2 = (String) linkedHashMap.get(linkedGuest4.getGuestId());
            arrayList11.add(tripLinkedGuestsResponseMapper2.toTripGuest(linkedGuest4, false, str2 != null ? new TripGuestIneligibleReason(str2, false, null, 6, null) : null));
        }
        return new GetTripLinkedGuestsResponse(response.getResponseStatus(), response.getQueues(), new TripGuestGroup(arrayList6, arrayList8), new TripGuestGroup(arrayList9, arrayList11), maxPartySize, response.getConflicts());
    }
}
