package com.disney.wdpro.ma.orion.ui.party.common;

import com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionPartySelectUIModel;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\u000b\u001a\u00020\f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\r2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0017J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0016J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0016J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u0017H\u0016J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0017H\u0017J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u0017H\u0016J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u0017H\u0016J\n\u0010 \u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010!\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\bH\u0016J\u0012\u0010\"\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010#\u001a\u00020\u0011H\u0016J\b\u0010$\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultPartyManager;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyManager;", "sortingProvider", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;", "<init>", "(Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;)V", "eligibleGuests", "Ljava/util/SortedSet;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionPartySelectUIModel;", "needsGenieGuests", "notEligibleGuests", "initPartyManager", "", "", "ineligibleGuests", "setAllPartyMembers", "isSelected", "", "selectGuest", "guestId", "", MooPath.PATH_GUEST, "getSelectedParty", "", "getSelectedPartyCount", "", "getAllSelectableGuestsCount", "getUnselectedParty", "getNeedsGeniePlusGuests", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "getNotEligibleGuests", "getEntireParty", "getActiveGuestId", "isGuestSelected", "getGuest", "hasSelectedGuests", "isAllGuestsSelected", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPartyManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPartyManager.kt\ncom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultPartyManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,106:1\n1563#2:107\n1634#2,3:108\n774#2:112\n865#2,2:113\n1788#2,4:115\n774#2:119\n865#2,2:120\n295#2,2:122\n295#2,2:124\n1761#2,3:126\n1740#2,3:129\n1#3:111\n*S KotlinDebug\n*F\n+ 1 OrionPartyManager.kt\ncom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultPartyManager\n*L\n53#1:107\n53#1:108,3\n74#1:112\n74#1:113,2\n78#1:115,4\n84#1:119\n84#1:120,2\n95#1:122,2\n100#1:124,2\n102#1:126,3\n104#1:129,3\n*E\n"})
public final class OrionDefaultPartyManager implements OrionPartyManager {
    public static final int $stable = 8;

    @NotNull
    private SortedSet<OrionPartySelectUIModel> eligibleGuests;

    @NotNull
    private SortedSet<OrionPartySelectUIModel> needsGenieGuests;

    @NotNull
    private SortedSet<OrionPartySelectUIModel> notEligibleGuests;

    @NotNull
    private final MAGuestPriorityMapSortingProvider sortingProvider;

    public OrionDefaultPartyManager(@NotNull MAGuestPriorityMapSortingProvider mAGuestPriorityMapSortingProvider) {
        Intrinsics.checkNotNullParameter(mAGuestPriorityMapSortingProvider, "sortingProvider");
        this.sortingProvider = mAGuestPriorityMapSortingProvider;
        this.eligibleGuests = SetsKt.sortedSetOf(new OrionPartySelectUIModel[0]);
        this.needsGenieGuests = SetsKt.sortedSetOf(new OrionPartySelectUIModel[0]);
        this.notEligibleGuests = SetsKt.sortedSetOf(new OrionPartySelectUIModel[0]);
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager
    @Nullable
    public String getActiveGuestId() {
        Object next;
        Iterator<T> it = this.eligibleGuests.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((OrionPartySelectUIModel) next).isAccountHolder());
        OrionPartySelectUIModel orionPartySelectUIModel = (OrionPartySelectUIModel) next;
        if (orionPartySelectUIModel != null) {
            return orionPartySelectUIModel.getGuestId();
        }
        return null;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager
    public int getAllSelectableGuestsCount() {
        return this.eligibleGuests.size();
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility
    @NotNull
    public Set<OrionPartySelectUIModel> getEntireParty() {
        return SetsKt.plus(SetsKt.plus(this.eligibleGuests, this.notEligibleGuests), this.needsGenieGuests);
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager
    @Nullable
    public OrionPartySelectUIModel getGuest(@NotNull String guestId) {
        Object next;
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Iterator<T> it = this.eligibleGuests.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((OrionPartySelectUIModel) next).getGuestId(), guestId)) {
                return (OrionPartySelectUIModel) next;
            }
        }
        next = null;
        return (OrionPartySelectUIModel) next;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager
    @Deprecated(message = "No longer need to separate needsGenieGuests from ineligibleGuests")
    @NotNull
    public Set<OrionPartyUIModel> getNeedsGeniePlusGuests() {
        return this.needsGenieGuests;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager
    @NotNull
    public Set<OrionPartySelectUIModel> getNotEligibleGuests() {
        return this.notEligibleGuests;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility
    @NotNull
    public Set<OrionPartySelectUIModel> getSelectedParty() {
        SortedSet<OrionPartySelectUIModel> sortedSet = this.eligibleGuests;
        ArrayList arrayList = new ArrayList();
        for (Object obj : sortedSet) {
            if (((OrionPartySelectUIModel) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toSortedSet(arrayList, this.sortingProvider.getSortingComparator());
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility
    public int getSelectedPartyCount() {
        SortedSet<OrionPartySelectUIModel> sortedSet = this.eligibleGuests;
        int i = 0;
        if (sortedSet != null && sortedSet.isEmpty()) {
            return 0;
        }
        Iterator<T> it = sortedSet.iterator();
        while (it.hasNext()) {
            if (((OrionPartySelectUIModel) it.next()).isSelected() && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility
    @NotNull
    public Set<OrionPartySelectUIModel> getUnselectedParty() {
        SortedSet<OrionPartySelectUIModel> sortedSet = this.eligibleGuests;
        ArrayList arrayList = new ArrayList();
        for (Object obj : sortedSet) {
            if (!((OrionPartySelectUIModel) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toSortedSet(arrayList, this.sortingProvider.getSortingComparator());
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager
    public boolean hasSelectedGuests() {
        SortedSet<OrionPartySelectUIModel> sortedSet = this.eligibleGuests;
        if (sortedSet != null && sortedSet.isEmpty()) {
            return false;
        }
        Iterator<T> it = sortedSet.iterator();
        while (it.hasNext()) {
            if (((OrionPartySelectUIModel) it.next()).isSelected()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager
    @Deprecated(message = "No longer need to separate needsGenieGuests from ineligibleGuests")
    public void initPartyManager(@NotNull List<OrionPartySelectUIModel> eligibleGuests, @NotNull List<OrionPartySelectUIModel> needsGenieGuests, @NotNull List<OrionPartySelectUIModel> ineligibleGuests) {
        Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
        Intrinsics.checkNotNullParameter(needsGenieGuests, "needsGenieGuests");
        Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
        List<OrionPartySelectUIModel> list = ineligibleGuests;
        List<OrionPartySelectUIModel> list2 = needsGenieGuests;
        this.sortingProvider.setGuestPriorityMap(CollectionsKt.plus(CollectionsKt.plus(eligibleGuests, list), list2));
        this.eligibleGuests = CollectionsKt.toSortedSet(eligibleGuests, this.sortingProvider.getSortingComparator());
        this.needsGenieGuests = CollectionsKt.toSortedSet(list2, this.sortingProvider.getSortingComparator());
        this.notEligibleGuests = CollectionsKt.toSortedSet(list, this.sortingProvider.getSortingComparator());
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager
    public boolean isAllGuestsSelected() {
        SortedSet<OrionPartySelectUIModel> sortedSet = this.eligibleGuests;
        if (sortedSet != null && sortedSet.isEmpty()) {
            return true;
        }
        Iterator<T> it = sortedSet.iterator();
        while (it.hasNext()) {
            if (!((OrionPartySelectUIModel) it.next()).isSelected()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager
    public boolean isGuestSelected(@NotNull OrionPartySelectUIModel guest) {
        Object next;
        Intrinsics.checkNotNullParameter(guest, MooPath.PATH_GUEST);
        Iterator<T> it = this.eligibleGuests.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((OrionPartySelectUIModel) next).getGuestId(), guest.getGuestId()));
        OrionPartySelectUIModel orionPartySelectUIModel = (OrionPartySelectUIModel) next;
        if (orionPartySelectUIModel != null) {
            return orionPartySelectUIModel.isSelected();
        }
        return false;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager
    @NotNull
    public OrionPartySelectUIModel selectGuest(@NotNull String guestId, boolean isSelected) {
        Object next;
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Iterator<T> it = this.eligibleGuests.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((OrionPartySelectUIModel) next).getGuestId(), guestId));
        OrionPartySelectUIModel orionPartySelectUIModel = (OrionPartySelectUIModel) next;
        if (orionPartySelectUIModel != null) {
            OrionPartySelectUIModel orionPartySelectUIModelCopy$default = OrionPartySelectUIModel.copy$default(orionPartySelectUIModel, isSelected, false, null, null, null, false, null, null, null, 510, null);
            this.eligibleGuests.remove(orionPartySelectUIModel);
            this.eligibleGuests.add(orionPartySelectUIModelCopy$default);
            return orionPartySelectUIModelCopy$default;
        }
        throw new IllegalStateException("Guest with guestId " + guestId + " NOT FOUND!");
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager
    public void setAllPartyMembers(boolean isSelected) {
        SortedSet<OrionPartySelectUIModel> sortedSet = this.eligibleGuests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sortedSet, 10));
        for (OrionPartySelectUIModel orionPartySelectUIModel : sortedSet) {
            Intrinsics.checkNotNull(orionPartySelectUIModel);
            arrayList.add(OrionPartySelectUIModel.copy$default(orionPartySelectUIModel, isSelected, false, null, null, null, false, null, null, null, 510, null));
        }
        this.eligibleGuests = CollectionsKt.toSortedSet(arrayList, this.sortingProvider.getSortingComparator());
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager
    @NotNull
    public OrionPartySelectUIModel selectGuest(@NotNull OrionPartySelectUIModel guest) {
        Intrinsics.checkNotNullParameter(guest, MooPath.PATH_GUEST);
        OrionPartySelectUIModel orionPartySelectUIModelCopy$default = OrionPartySelectUIModel.copy$default(guest, !guest.isSelected(), false, null, null, null, false, null, null, null, 510, null);
        this.eligibleGuests.remove(guest);
        this.eligibleGuests.add(orionPartySelectUIModelCopy$default);
        return orionPartySelectUIModelCopy$default;
    }
}
