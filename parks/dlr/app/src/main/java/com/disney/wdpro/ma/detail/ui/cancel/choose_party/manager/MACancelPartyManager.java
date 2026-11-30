package com.disney.wdpro.ma.detail.ui.cancel.choose_party.manager;

import com.disney.wdpro.ma.detail.ui.cancel.choose_party.model.MAEntitlementPartyGuestUiModel;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bJ\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0015J\u000e\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\bJ\u0006\u0010\u001b\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/manager/MACancelPartyManager;", "", "sortingProvider", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;", "<init>", "(Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;)V", "selectableGuests", "Ljava/util/SortedSet;", "Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/model/MAEntitlementPartyGuestUiModel;", "initPartyManager", "", "allGuests", "", "setAllPartyMembers", "isSelected", "", "selectGuest", "guestId", "", "guest", "getSelectedParty", "", "getSelectedPartyCount", "", "getAllSelectableGuestsCount", "getUnselectedParty", "isGuestSelected", "hasSelectedGuests", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMACancelPartyManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MACancelPartyManager.kt\ncom/disney/wdpro/ma/detail/ui/cancel/choose_party/manager/MACancelPartyManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,62:1\n1586#2:63\n1661#2,3:64\n1586#2:67\n1661#2,3:68\n777#2:72\n873#2,2:73\n1834#2,4:75\n777#2:79\n873#2,2:80\n1#3:71\n*S KotlinDebug\n*F\n+ 1 MACancelPartyManager.kt\ncom/disney/wdpro/ma/detail/ui/cancel/choose_party/manager/MACancelPartyManager\n*L\n17#1:63\n17#1:64,3\n23#1:67\n23#1:68,3\n44#1:72\n44#1:73,2\n48#1:75,4\n54#1:79\n54#1:80,2\n*E\n"})
public final class MACancelPartyManager {
    private SortedSet<MAEntitlementPartyGuestUiModel> selectableGuests;

    @NotNull
    private final MAGuestPriorityMapSortingProvider sortingProvider;

    @Inject
    public MACancelPartyManager(@NotNull MAGuestPriorityMapSortingProvider mAGuestPriorityMapSortingProvider) {
        Intrinsics.checkNotNullParameter(mAGuestPriorityMapSortingProvider, "sortingProvider");
        this.sortingProvider = mAGuestPriorityMapSortingProvider;
    }

    public final int getAllSelectableGuestsCount() {
        SortedSet<MAEntitlementPartyGuestUiModel> sortedSet = this.selectableGuests;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        return sortedSet.size();
    }

    @NotNull
    public final Set<MAEntitlementPartyGuestUiModel> getSelectedParty() {
        SortedSet<MAEntitlementPartyGuestUiModel> sortedSet = this.selectableGuests;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : sortedSet) {
            if (((MAEntitlementPartyGuestUiModel) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toSortedSet(arrayList, this.sortingProvider.getSortingComparator());
    }

    public final int getSelectedPartyCount() {
        SortedSet<MAEntitlementPartyGuestUiModel> sortedSet = this.selectableGuests;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        int i = 0;
        if (sortedSet != null && sortedSet.isEmpty()) {
            return 0;
        }
        Iterator<T> it = sortedSet.iterator();
        while (it.hasNext()) {
            if (((MAEntitlementPartyGuestUiModel) it.next()).isSelected() && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    @NotNull
    public final Set<MAEntitlementPartyGuestUiModel> getUnselectedParty() {
        SortedSet<MAEntitlementPartyGuestUiModel> sortedSet = this.selectableGuests;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : sortedSet) {
            if (!((MAEntitlementPartyGuestUiModel) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toSortedSet(arrayList, this.sortingProvider.getSortingComparator());
    }

    public final boolean hasSelectedGuests() {
        return getSelectedPartyCount() > 0;
    }

    public final void initPartyManager(@NotNull List<MAEntitlementPartyGuestUiModel> allGuests) {
        Intrinsics.checkNotNullParameter(allGuests, "allGuests");
        this.sortingProvider.setGuestPriorityMap(allGuests);
        List<MAEntitlementPartyGuestUiModel> list = allGuests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(MAEntitlementPartyGuestUiModel.copy$default((MAEntitlementPartyGuestUiModel) it.next(), null, null, null, null, false, false, null, 111, null));
        }
        this.selectableGuests = CollectionsKt.toSortedSet(arrayList, this.sortingProvider.getSortingComparator());
    }

    public final boolean isGuestSelected(@NotNull MAEntitlementPartyGuestUiModel guest) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        SortedSet<MAEntitlementPartyGuestUiModel> sortedSet = this.selectableGuests;
        Object obj = null;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        for (Object obj2 : sortedSet) {
            if (Intrinsics.areEqual(((MAEntitlementPartyGuestUiModel) obj2).getGuestId(), guest.getGuestId())) {
                obj = obj2;
                break;
            }
        }
        MAEntitlementPartyGuestUiModel mAEntitlementPartyGuestUiModel = (MAEntitlementPartyGuestUiModel) obj;
        if (mAEntitlementPartyGuestUiModel != null) {
            return mAEntitlementPartyGuestUiModel.isSelected();
        }
        return false;
    }

    @NotNull
    public final MAEntitlementPartyGuestUiModel selectGuest(@NotNull String guestId, boolean isSelected) {
        Object next;
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        SortedSet<MAEntitlementPartyGuestUiModel> sortedSet = this.selectableGuests;
        SortedSet<MAEntitlementPartyGuestUiModel> sortedSet2 = null;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        Iterator<T> it = sortedSet.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((MAEntitlementPartyGuestUiModel) next).getGuestId(), guestId));
        MAEntitlementPartyGuestUiModel mAEntitlementPartyGuestUiModel = (MAEntitlementPartyGuestUiModel) next;
        if (mAEntitlementPartyGuestUiModel == null) {
            throw new IllegalStateException("Guest with guestId " + guestId + " NOT FOUND!");
        }
        MAEntitlementPartyGuestUiModel mAEntitlementPartyGuestUiModelCopy$default = MAEntitlementPartyGuestUiModel.copy$default(mAEntitlementPartyGuestUiModel, null, null, null, null, isSelected, false, null, 111, null);
        SortedSet<MAEntitlementPartyGuestUiModel> sortedSet3 = this.selectableGuests;
        if (sortedSet3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet3 = null;
        }
        sortedSet3.remove(mAEntitlementPartyGuestUiModel);
        SortedSet<MAEntitlementPartyGuestUiModel> sortedSet4 = this.selectableGuests;
        if (sortedSet4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
        } else {
            sortedSet2 = sortedSet4;
        }
        sortedSet2.add(mAEntitlementPartyGuestUiModelCopy$default);
        return mAEntitlementPartyGuestUiModelCopy$default;
    }

    public final void setAllPartyMembers(boolean isSelected) {
        SortedSet<MAEntitlementPartyGuestUiModel> sortedSet = this.selectableGuests;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sortedSet, 10));
        for (MAEntitlementPartyGuestUiModel mAEntitlementPartyGuestUiModel : sortedSet) {
            Intrinsics.checkNotNull(mAEntitlementPartyGuestUiModel);
            boolean z = isSelected;
            arrayList.add(MAEntitlementPartyGuestUiModel.copy$default(mAEntitlementPartyGuestUiModel, null, null, null, null, z, false, null, 111, null));
            isSelected = z;
        }
        this.selectableGuests = CollectionsKt.toSortedSet(arrayList, this.sortingProvider.getSortingComparator());
    }

    @NotNull
    public final MAEntitlementPartyGuestUiModel selectGuest(@NotNull MAEntitlementPartyGuestUiModel guest) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        SortedSet<MAEntitlementPartyGuestUiModel> sortedSet = null;
        MAEntitlementPartyGuestUiModel mAEntitlementPartyGuestUiModelCopy$default = MAEntitlementPartyGuestUiModel.copy$default(guest, null, null, null, null, !guest.isSelected(), false, null, 111, null);
        SortedSet<MAEntitlementPartyGuestUiModel> sortedSet2 = this.selectableGuests;
        if (sortedSet2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet2 = null;
        }
        sortedSet2.remove(guest);
        SortedSet<MAEntitlementPartyGuestUiModel> sortedSet3 = this.selectableGuests;
        if (sortedSet3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
        } else {
            sortedSet = sortedSet3;
        }
        sortedSet.add(mAEntitlementPartyGuestUiModelCopy$default);
        return mAEntitlementPartyGuestUiModelCopy$default;
    }
}
