package com.disney.wdpro.ma.das.ui.booking.party_selection.manager;

import com.disney.wdpro.ma.das.ui.booking.party_selection.model.DasPartySelectUiModel;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\n\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\fJ\u000e\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bJ\u0006\u0010\u0014\u001a\u00020\bJ\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u001bJ\u000e\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\bJ\u0006\u0010\u001d\u001a\u00020\u000fJ\u0010\u0010\u001e\u001a\u00020\u000f2\b\b\u0002\u0010\u001f\u001a\u00020\u0018J\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0010\u0010!\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\u0012J\u0018\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\b\u0012\u0004\u0012\u00020\b0\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/manager/DasBookingPartyManager;", _UrlKt.FRAGMENT_ENCODE_SET, "sortingProvider", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;", "<init>", "(Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;)V", "selectableGuests", "Ljava/util/SortedSet;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/model/DasPartySelectUiModel;", "primaryGuest", "initPartyManager", _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, "setAllPartyMembers", "isSelected", _UrlKt.FRAGMENT_ENCODE_SET, "selectGuest", "guestId", _UrlKt.FRAGMENT_ENCODE_SET, "guest", "getPrimaryGuest", "getSelectedParty", "getPrimaryAndSelectedParty", "getSelectedPartyCount", _UrlKt.FRAGMENT_ENCODE_SET, "getAllSelectableGuestsCount", "getUnselectedParty", _UrlKt.FRAGMENT_ENCODE_SET, "isGuestSelected", "hasSelectedGuests", "isAllGuestsSelected", "selectedCount", "getAllSelectableGuests", "getGuest", "sort", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasBookingPartyManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasBookingPartyManager.kt\ncom/disney/wdpro/ma/das/ui/booking/party_selection/manager/DasBookingPartyManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,84:1\n1563#2:85\n1634#2,3:86\n774#2:90\n865#2,2:91\n1788#2,4:93\n774#2:97\n865#2,2:98\n295#2,2:100\n1#3:89\n*S KotlinDebug\n*F\n+ 1 DasBookingPartyManager.kt\ncom/disney/wdpro/ma/das/ui/booking/party_selection/manager/DasBookingPartyManager\n*L\n23#1:85\n23#1:86,3\n46#1:90\n46#1:91,2\n57#1:93,4\n64#1:97\n64#1:98,2\n80#1:100,2\n*E\n"})
public final class DasBookingPartyManager {
    public static final int $stable = 8;
    private DasPartySelectUiModel primaryGuest;
    private SortedSet<DasPartySelectUiModel> selectableGuests;

    @NotNull
    private final MAGuestPriorityMapSortingProvider sortingProvider;

    @Inject
    public DasBookingPartyManager(@NotNull MAGuestPriorityMapSortingProvider mAGuestPriorityMapSortingProvider) {
        Intrinsics.checkNotNullParameter(mAGuestPriorityMapSortingProvider, "sortingProvider");
        this.sortingProvider = mAGuestPriorityMapSortingProvider;
    }

    private final int getAllSelectableGuestsCount() {
        SortedSet<DasPartySelectUiModel> sortedSet = this.selectableGuests;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        return sortedSet.size();
    }

    public static /* synthetic */ boolean isAllGuestsSelected$default(DasBookingPartyManager dasBookingPartyManager, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = dasBookingPartyManager.getSelectedPartyCount();
        }
        return dasBookingPartyManager.isAllGuestsSelected(i);
    }

    private final SortedSet<DasPartySelectUiModel> sort(List<DasPartySelectUiModel> list) {
        return CollectionsKt.toSortedSet(list, this.sortingProvider.getSortingComparator());
    }

    @NotNull
    public final SortedSet<DasPartySelectUiModel> getAllSelectableGuests() {
        SortedSet<DasPartySelectUiModel> sortedSet = this.selectableGuests;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        return sort(CollectionsKt.toList(sortedSet));
    }

    @Nullable
    public final DasPartySelectUiModel getGuest(@NotNull String guestId) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        SortedSet<DasPartySelectUiModel> sortedSet = this.selectableGuests;
        Object obj = null;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        for (Object obj2 : sortedSet) {
            if (Intrinsics.areEqual(((DasPartySelectUiModel) obj2).getId(), guestId)) {
                obj = obj2;
                break;
            }
        }
        return (DasPartySelectUiModel) obj;
    }

    @NotNull
    public final SortedSet<DasPartySelectUiModel> getPrimaryAndSelectedParty() {
        return sort(CollectionsKt.plus(CollectionsKt.listOf(getPrimaryGuest()), getSelectedParty()));
    }

    @NotNull
    public final DasPartySelectUiModel getPrimaryGuest() {
        DasPartySelectUiModel dasPartySelectUiModel = this.primaryGuest;
        if (dasPartySelectUiModel != null) {
            return dasPartySelectUiModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("primaryGuest");
        return null;
    }

    @NotNull
    public final SortedSet<DasPartySelectUiModel> getSelectedParty() {
        SortedSet<DasPartySelectUiModel> sortedSet = this.selectableGuests;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : sortedSet) {
            if (((DasPartySelectUiModel) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        return sort(arrayList);
    }

    public final int getSelectedPartyCount() {
        SortedSet<DasPartySelectUiModel> sortedSet = this.selectableGuests;
        DasPartySelectUiModel dasPartySelectUiModel = null;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        DasPartySelectUiModel dasPartySelectUiModel2 = this.primaryGuest;
        if (dasPartySelectUiModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("primaryGuest");
        } else {
            dasPartySelectUiModel = dasPartySelectUiModel2;
        }
        Set setPlus = SetsKt.plus(sortedSet, dasPartySelectUiModel);
        int i = 0;
        if ((setPlus instanceof Collection) && setPlus.isEmpty()) {
            return 0;
        }
        Iterator it = setPlus.iterator();
        while (it.hasNext()) {
            if (((DasPartySelectUiModel) it.next()).isSelected() && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    @NotNull
    public final Set<DasPartySelectUiModel> getUnselectedParty() {
        SortedSet<DasPartySelectUiModel> sortedSet = this.selectableGuests;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : sortedSet) {
            if (!((DasPartySelectUiModel) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        return sort(arrayList);
    }

    public final boolean hasSelectedGuests() {
        return getSelectedPartyCount() > 0;
    }

    public final void initPartyManager(@NotNull DasPartySelectUiModel primaryGuest, @NotNull List<DasPartySelectUiModel> selectableGuests) {
        Intrinsics.checkNotNullParameter(primaryGuest, "primaryGuest");
        Intrinsics.checkNotNullParameter(selectableGuests, "selectableGuests");
        this.sortingProvider.setGuestPriorityMap(selectableGuests);
        this.primaryGuest = primaryGuest;
        this.selectableGuests = sort(selectableGuests);
    }

    public final boolean isAllGuestsSelected(int selectedCount) {
        int allSelectableGuestsCount = getAllSelectableGuestsCount();
        return selectedCount == allSelectableGuestsCount && allSelectableGuestsCount > 0;
    }

    public final boolean isGuestSelected(@NotNull DasPartySelectUiModel guest) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        SortedSet<DasPartySelectUiModel> sortedSet = this.selectableGuests;
        Object obj = null;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        for (Object obj2 : sortedSet) {
            if (Intrinsics.areEqual(((DasPartySelectUiModel) obj2).getId(), guest.getId())) {
                obj = obj2;
                break;
            }
        }
        DasPartySelectUiModel dasPartySelectUiModel = (DasPartySelectUiModel) obj;
        if (dasPartySelectUiModel != null) {
            return dasPartySelectUiModel.isSelected();
        }
        return false;
    }

    @NotNull
    public final DasPartySelectUiModel selectGuest(@NotNull String guestId, boolean isSelected) {
        Object next;
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        SortedSet<DasPartySelectUiModel> sortedSet = this.selectableGuests;
        SortedSet<DasPartySelectUiModel> sortedSet2 = null;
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
        } while (!Intrinsics.areEqual(((DasPartySelectUiModel) next).getId(), guestId));
        DasPartySelectUiModel dasPartySelectUiModel = (DasPartySelectUiModel) next;
        if (dasPartySelectUiModel == null) {
            throw new IllegalStateException("Guest with guestId " + guestId + " NOT FOUND!");
        }
        DasPartySelectUiModel dasPartySelectUiModelCopy$default = DasPartySelectUiModel.copy$default(dasPartySelectUiModel, null, null, null, isSelected, false, false, null, 119, null);
        SortedSet<DasPartySelectUiModel> sortedSet3 = this.selectableGuests;
        if (sortedSet3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet3 = null;
        }
        sortedSet3.remove(dasPartySelectUiModel);
        SortedSet<DasPartySelectUiModel> sortedSet4 = this.selectableGuests;
        if (sortedSet4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
        } else {
            sortedSet2 = sortedSet4;
        }
        sortedSet2.add(dasPartySelectUiModelCopy$default);
        return dasPartySelectUiModelCopy$default;
    }

    public final void setAllPartyMembers(boolean isSelected) {
        SortedSet<DasPartySelectUiModel> sortedSet = this.selectableGuests;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sortedSet, 10));
        for (DasPartySelectUiModel dasPartySelectUiModel : sortedSet) {
            Intrinsics.checkNotNull(dasPartySelectUiModel);
            boolean z = isSelected;
            arrayList.add(DasPartySelectUiModel.copy$default(dasPartySelectUiModel, null, null, null, z, false, false, null, 119, null));
            isSelected = z;
        }
        this.selectableGuests = sort(arrayList);
    }

    @NotNull
    public final DasPartySelectUiModel selectGuest(@NotNull DasPartySelectUiModel guest) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        SortedSet<DasPartySelectUiModel> sortedSet = null;
        DasPartySelectUiModel dasPartySelectUiModelCopy$default = DasPartySelectUiModel.copy$default(guest, null, null, null, !guest.isSelected(), false, false, null, 119, null);
        SortedSet<DasPartySelectUiModel> sortedSet2 = this.selectableGuests;
        if (sortedSet2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet2 = null;
        }
        sortedSet2.remove(guest);
        SortedSet<DasPartySelectUiModel> sortedSet3 = this.selectableGuests;
        if (sortedSet3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
        } else {
            sortedSet = sortedSet3;
        }
        sortedSet.add(dasPartySelectUiModelCopy$default);
        return dasPartySelectUiModelCopy$default;
    }
}
