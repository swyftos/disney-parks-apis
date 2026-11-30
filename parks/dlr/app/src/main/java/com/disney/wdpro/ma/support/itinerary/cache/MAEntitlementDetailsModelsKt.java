package com.disney.wdpro.ma.support.itinerary.cache;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0010\u0010\u0006\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002\u001a\u0010\u0010\u0007\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002\u001a\u0012\u0010\b\u001a\u00020\u0001*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u001a\u0012\u0010\n\u001a\u00020\u0001*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u001a\u0012\u0010\u000b\u001a\u00020\u0001*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u001a\u0014\u0010\f\u001a\u0004\u0018\u00010\u0005*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u001a\u0014\u0010\r\u001a\u0004\u0018\u00010\u0005*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002¨\u0006\u000e"}, d2 = {"hasEntitlement", "", "", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;", "id", "", "hasAtleastOneUseRemaining", "canCancel", "hasMultipleParks", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementParkModel;", "hasMultipleExperiences", "hasAtleastOneExperience", "getUniqueFacilityOrNull", "getParkIdIfUniqueOrNull", "ma-itinerary_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAEntitlementDetailsModels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAEntitlementDetailsModels.kt\ncom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementDetailsModelsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1761#2,3:169\n1761#2,3:172\n1761#2,3:175\n1669#2,8:178\n1374#2:187\n1460#2,5:188\n1374#2:193\n1460#2,5:194\n1669#2,8:199\n1374#2:207\n1460#2,5:208\n1669#2,8:213\n1617#2,9:221\n1869#2:230\n1870#2:232\n1626#2:233\n1669#2,8:234\n1#3:186\n1#3:231\n*S KotlinDebug\n*F\n+ 1 MAEntitlementDetailsModels.kt\ncom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementDetailsModelsKt\n*L\n103#1:169,3\n105#1:172,3\n107#1:175,3\n138#1:178,8\n143#1:187\n143#1:188,5\n147#1:193\n147#1:194,5\n147#1:199,8\n153#1:207\n153#1:208,5\n153#1:213,8\n153#1:221,9\n153#1:230\n153#1:232\n153#1:233\n163#1:234,8\n153#1:231\n*E\n"})
public final class MAEntitlementDetailsModelsKt {
    public static final boolean canCancel(@NotNull List<MAEntitlementGuestDetails> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<MAEntitlementGuestDetails> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (((MAEntitlementGuestDetails) it.next()).getCanCancel()) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public static final String getParkIdIfUniqueOrNull(@Nullable List<MAEntitlementParkModel> list) {
        if (list != null) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (hashSet.add(((MAEntitlementParkModel) obj).getId())) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() == 1) {
                return list.get(0).getId();
            }
        }
        return null;
    }

    @Nullable
    public static final String getUniqueFacilityOrNull(@Nullable List<MAEntitlementParkModel> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<String> includedExperienceIds = ((MAEntitlementParkModel) it.next()).getIncludedExperienceIds();
                if (includedExperienceIds == null) {
                    includedExperienceIds = CollectionsKt.emptyList();
                }
                CollectionsKt.addAll(arrayList, includedExperienceIds);
            }
            HashSet hashSet = new HashSet();
            ArrayList<String> arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (hashSet.add((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (String str : arrayList2) {
                if (str != null) {
                    arrayList3.add(str);
                }
            }
            if (arrayList3.size() == 1) {
                return (String) arrayList3.get(0);
            }
        }
        return null;
    }

    public static final boolean hasAtleastOneExperience(@Nullable List<MAEntitlementParkModel> list) {
        if (list == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<String> includedExperienceIds = ((MAEntitlementParkModel) it.next()).getIncludedExperienceIds();
            if (includedExperienceIds == null) {
                includedExperienceIds = CollectionsKt.emptyList();
            }
            CollectionsKt.addAll(arrayList, includedExperienceIds);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (hashSet.add((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return !arrayList2.isEmpty();
    }

    public static final boolean hasAtleastOneUseRemaining(@NotNull List<MAEntitlementGuestDetails> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<MAEntitlementGuestDetails> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (MAEntitlementGuestDetails mAEntitlementGuestDetails : list2) {
            if (mAEntitlementGuestDetails.getUsesRemaining() != null && mAEntitlementGuestDetails.getUsesRemaining().intValue() > 0) {
                return true;
            }
        }
        return false;
    }

    public static final boolean hasEntitlement(@NotNull List<MAEntitlementGuestDetails> list, @NotNull String str) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(str, "id");
        List<MAEntitlementGuestDetails> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((MAEntitlementGuestDetails) it.next()).getPlanId(), str)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean hasMultipleExperiences(@Nullable List<MAEntitlementParkModel> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<String> includedExperienceIds = ((MAEntitlementParkModel) it.next()).getIncludedExperienceIds();
                if (includedExperienceIds == null) {
                    includedExperienceIds = CollectionsKt.emptyList();
                }
                CollectionsKt.addAll(arrayList, includedExperienceIds);
            }
            if (arrayList.size() > 1) {
                return true;
            }
        }
        return false;
    }

    public static final boolean hasMultipleParks(@Nullable List<MAEntitlementParkModel> list) {
        if (list != null) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (hashSet.add(((MAEntitlementParkModel) obj).getId())) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() > 1) {
                return true;
            }
        }
        return false;
    }
}
