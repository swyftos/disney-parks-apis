package com.disney.wdpro.ma.orion.ui.party.cancel.manager;

import com.disney.wdpro.ma.orion.ui.party.cancel.model.OrionCancelPartyUIModel;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel;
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
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010\u0019\u001a\u00020\u000fH\u0016J\u0010\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u0017H\u0016J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\fH\u0016J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0014H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/manager/OrionCancelPartyManagerImpl;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/manager/OrionCancelPartyManager;", "sortingProvider", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;", "<init>", "(Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;)V", "selectableGuests", "Ljava/util/SortedSet;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/model/OrionCancelPartyUIModel;", "initPartyManager", "", "guestList", "", "setAllPartyMembers", "isSelected", "", "selectGuest", "guestId", "", "getSelectedParty", "", "getUnselectedParty", "getSelectedPartyCount", "", "getTotalGuestCount", "hasSelectedGuests", "isAllGuestsSelected", "selectedCount", "getGuest", "getSelectedGuestsPlanIds", "getEntireParty", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionCancelPartyManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionCancelPartyManager.kt\ncom/disney/wdpro/ma/orion/ui/party/cancel/manager/OrionCancelPartyManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,78:1\n1563#2:79\n1634#2,3:80\n774#2:84\n865#2,2:85\n774#2:87\n865#2,2:88\n1788#2,4:90\n295#2,2:94\n1563#2:96\n1634#2,3:97\n1#3:83\n*S KotlinDebug\n*F\n+ 1 OrionCancelPartyManager.kt\ncom/disney/wdpro/ma/orion/ui/party/cancel/manager/OrionCancelPartyManagerImpl\n*L\n37#1:79\n37#1:80,3\n51#1:84\n51#1:85,2\n57#1:87\n57#1:88,2\n61#1:90,4\n72#1:94,2\n74#1:96\n74#1:97,3\n*E\n"})
public final class OrionCancelPartyManagerImpl implements OrionCancelPartyManager {
    public static final int $stable = 8;
    private SortedSet<OrionCancelPartyUIModel> selectableGuests;

    @NotNull
    private final MAGuestPriorityMapSortingProvider sortingProvider;

    @Inject
    public OrionCancelPartyManagerImpl(@NotNull MAGuestPriorityMapSortingProvider mAGuestPriorityMapSortingProvider) {
        Intrinsics.checkNotNullParameter(mAGuestPriorityMapSortingProvider, "sortingProvider");
        this.sortingProvider = mAGuestPriorityMapSortingProvider;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.cancel.manager.OrionCancelPartyManager, com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility
    @NotNull
    public Set<OrionPartyUIModel> getEntireParty() {
        SortedSet<OrionCancelPartyUIModel> sortedSet = this.selectableGuests;
        if (sortedSet != null) {
            return sortedSet;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
        return null;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.cancel.manager.OrionCancelPartyManager
    @Nullable
    public OrionCancelPartyUIModel getGuest(@NotNull String guestId) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        SortedSet<OrionCancelPartyUIModel> sortedSet = this.selectableGuests;
        Object obj = null;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        for (Object obj2 : sortedSet) {
            if (Intrinsics.areEqual(((OrionCancelPartyUIModel) obj2).getGuestId(), guestId)) {
                obj = obj2;
                break;
            }
        }
        return (OrionCancelPartyUIModel) obj;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.cancel.manager.OrionCancelPartyManager
    @NotNull
    public List<String> getSelectedGuestsPlanIds() {
        Set<OrionCancelPartyUIModel> selectedParty = getSelectedParty();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(selectedParty, 10));
        Iterator<T> it = selectedParty.iterator();
        while (it.hasNext()) {
            arrayList.add(((OrionCancelPartyUIModel) it.next()).getPlanId());
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.cancel.manager.OrionCancelPartyManager, com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility
    @NotNull
    public Set<OrionCancelPartyUIModel> getSelectedParty() {
        SortedSet<OrionCancelPartyUIModel> sortedSet = this.selectableGuests;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : sortedSet) {
            if (((OrionCancelPartyUIModel) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toSortedSet(arrayList, this.sortingProvider.getSortingComparator());
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.cancel.manager.OrionCancelPartyManager, com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility
    public int getSelectedPartyCount() {
        SortedSet<OrionCancelPartyUIModel> sortedSet = this.selectableGuests;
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
            if (((OrionCancelPartyUIModel) it.next()).isSelected() && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.cancel.manager.OrionCancelPartyManager
    public int getTotalGuestCount() {
        SortedSet<OrionCancelPartyUIModel> sortedSet = this.selectableGuests;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        return sortedSet.size();
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.cancel.manager.OrionCancelPartyManager, com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility
    @NotNull
    public Set<OrionCancelPartyUIModel> getUnselectedParty() {
        SortedSet<OrionCancelPartyUIModel> sortedSet = this.selectableGuests;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : sortedSet) {
            if (!((OrionCancelPartyUIModel) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toSortedSet(arrayList, this.sortingProvider.getSortingComparator());
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.cancel.manager.OrionCancelPartyManager
    public boolean hasSelectedGuests() {
        return getSelectedPartyCount() > 0;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.cancel.manager.OrionCancelPartyManager
    public void initPartyManager(@NotNull List<OrionCancelPartyUIModel> guestList) {
        Intrinsics.checkNotNullParameter(guestList, "guestList");
        this.sortingProvider.setGuestPriorityMap(guestList);
        this.selectableGuests = CollectionsKt.toSortedSet(guestList, this.sortingProvider.getSortingComparator());
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.cancel.manager.OrionCancelPartyManager
    public boolean isAllGuestsSelected(int selectedCount) {
        int totalGuestCount = getTotalGuestCount();
        return selectedCount == totalGuestCount && totalGuestCount > 0;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.cancel.manager.OrionCancelPartyManager
    @NotNull
    public OrionCancelPartyUIModel selectGuest(@NotNull String guestId, boolean isSelected) {
        Object next;
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        SortedSet<OrionCancelPartyUIModel> sortedSet = this.selectableGuests;
        SortedSet<OrionCancelPartyUIModel> sortedSet2 = null;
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
        } while (!Intrinsics.areEqual(((OrionCancelPartyUIModel) next).getGuestId(), guestId));
        OrionCancelPartyUIModel orionCancelPartyUIModel = (OrionCancelPartyUIModel) next;
        if (orionCancelPartyUIModel == null) {
            throw new IllegalStateException("Guest with guestId " + guestId + " NOT FOUND!");
        }
        OrionCancelPartyUIModel orionCancelPartyUIModelCopy$default = OrionCancelPartyUIModel.copy$default(orionCancelPartyUIModel, null, null, isSelected, false, null, null, false, null, null, null, 1019, null);
        SortedSet<OrionCancelPartyUIModel> sortedSet3 = this.selectableGuests;
        if (sortedSet3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet3 = null;
        }
        sortedSet3.remove(orionCancelPartyUIModel);
        SortedSet<OrionCancelPartyUIModel> sortedSet4 = this.selectableGuests;
        if (sortedSet4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
        } else {
            sortedSet2 = sortedSet4;
        }
        sortedSet2.add(orionCancelPartyUIModelCopy$default);
        return orionCancelPartyUIModelCopy$default;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.cancel.manager.OrionCancelPartyManager
    public void setAllPartyMembers(boolean isSelected) {
        SortedSet<OrionCancelPartyUIModel> sortedSet = this.selectableGuests;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sortedSet, 10));
        for (OrionCancelPartyUIModel orionCancelPartyUIModel : sortedSet) {
            Intrinsics.checkNotNull(orionCancelPartyUIModel);
            arrayList.add(OrionCancelPartyUIModel.copy$default(orionCancelPartyUIModel, null, null, isSelected, false, null, null, false, null, null, null, 1019, null));
        }
        this.selectableGuests = CollectionsKt.toSortedSet(arrayList, this.sortingProvider.getSortingComparator());
    }
}
