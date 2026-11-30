package com.disney.wdpro.ma.detail.domain.repositories.details.domain;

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
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0010\u0010\u0006\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002\u001a\u0010\u0010\u0007\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002\u001a\u0012\u0010\b\u001a\u00020\u0001*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u001a\u0012\u0010\n\u001a\u00020\u0001*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u001a\u0012\u0010\u000b\u001a\u00020\u0001*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u001a\u0014\u0010\f\u001a\u0004\u0018\u00010\u0005*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u001a\u0014\u0010\r\u001a\u0004\u0018\u00010\u0005*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002¨\u0006\u000e"}, d2 = {"hasEntitlement", "", "", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails;", "id", "", "hasAtleastOneUseRemaining", "canCancel", "hasMultipleParks", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementParkModel;", "hasMultipleExperiences", "hasAtleastOneExperience", "getUniqueFacilityOrNull", "getParkIdIfUniqueOrNull", "ma-detail-domain_release"}, k = 2, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nEntitlementDetailModels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntitlementDetailModels.kt\ncom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementDetailModelsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,167:1\n1761#2,3:168\n1761#2,3:171\n1761#2,3:174\n1669#2,8:177\n1374#2:186\n1460#2,5:187\n1374#2:192\n1460#2,5:193\n1669#2,8:198\n1374#2:206\n1460#2,5:207\n1669#2,8:212\n1617#2,9:220\n1869#2:229\n1870#2:231\n1626#2:232\n1669#2,8:233\n1#3:185\n1#3:230\n*S KotlinDebug\n*F\n+ 1 EntitlementDetailModels.kt\ncom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementDetailModelsKt\n*L\n96#1:168,3\n98#1:171,3\n100#1:174,3\n138#1:177,8\n143#1:186\n143#1:187,5\n147#1:192\n147#1:193,5\n147#1:198,8\n153#1:206\n153#1:207,5\n153#1:212,8\n153#1:220,9\n153#1:229\n153#1:231\n153#1:232\n163#1:233,8\n153#1:230\n*E\n"})
public final class EntitlementDetailModelsKt {
    public static final boolean canCancel(@NotNull List<EntitlementGuestDetails> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<EntitlementGuestDetails> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (((EntitlementGuestDetails) it.next()).getCanCancel()) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public static final String getParkIdIfUniqueOrNull(@Nullable List<EntitlementParkModel> list) {
        if (list != null) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (hashSet.add(((EntitlementParkModel) obj).getId())) {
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
    public static final String getUniqueFacilityOrNull(@Nullable List<EntitlementParkModel> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<String> includedExperienceIds = ((EntitlementParkModel) it.next()).getIncludedExperienceIds();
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

    public static final boolean hasAtleastOneExperience(@Nullable List<EntitlementParkModel> list) {
        if (list == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<String> includedExperienceIds = ((EntitlementParkModel) it.next()).getIncludedExperienceIds();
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

    public static final boolean hasAtleastOneUseRemaining(@NotNull List<EntitlementGuestDetails> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<EntitlementGuestDetails> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (EntitlementGuestDetails entitlementGuestDetails : list2) {
            if (entitlementGuestDetails.getUsesRemaining() != null && entitlementGuestDetails.getUsesRemaining().intValue() > 0) {
                return true;
            }
        }
        return false;
    }

    public static final boolean hasEntitlement(@NotNull List<EntitlementGuestDetails> list, @NotNull String str) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(str, "id");
        List<EntitlementGuestDetails> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((EntitlementGuestDetails) it.next()).getEntitlementId(), str)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean hasMultipleExperiences(@Nullable List<EntitlementParkModel> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<String> includedExperienceIds = ((EntitlementParkModel) it.next()).getIncludedExperienceIds();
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

    public static final boolean hasMultipleParks(@Nullable List<EntitlementParkModel> list) {
        if (list != null) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (hashSet.add(((EntitlementParkModel) obj).getId())) {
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
