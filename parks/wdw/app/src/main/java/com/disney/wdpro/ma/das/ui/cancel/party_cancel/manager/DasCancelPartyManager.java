package com.disney.wdpro.ma.das.ui.cancel.party_cancel.manager;

import com.disney.wdpro.ma.das.domain.common.DasPartyGuestSort;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.manager.DasCancelPartyManager;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.model.DasCancelPartyUIModel;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000eJ\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0014\u001a\u0004\u0018\u00010\bJ\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0016J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0018J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0016J\u000e\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\nJ\u0006\u0010\u001c\u001a\u00020\u0011J\u000e\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\bJ\u0006\u0010\u001f\u001a\u00020\u0011J\u0010\u0010 \u001a\u00020\u00112\b\b\u0002\u0010!\u001a\u00020\u0018J\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0010\u0010#\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\nJ\u0018\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\u000e*\b\u0012\u0004\u0012\u00020\b0\u000eH\u0002J\u0018\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\b0&j\b\u0012\u0004\u0012\u00020\b`'H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/manager/DasCancelPartyManager;", _UrlKt.FRAGMENT_ENCODE_SET, "sortingProvider", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;", "<init>", "(Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;)V", "selectableGuests", "Ljava/util/SortedSet;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/model/DasCancelPartyUIModel;", "primaryGuestId", _UrlKt.FRAGMENT_ENCODE_SET, "initPartyManager", _UrlKt.FRAGMENT_ENCODE_SET, "guestList", _UrlKt.FRAGMENT_ENCODE_SET, "setAllPartyMembers", "isSelected", _UrlKt.FRAGMENT_ENCODE_SET, "selectGuest", "guestId", "getPrimaryGuest", "getSelectedParty", _UrlKt.FRAGMENT_ENCODE_SET, "getSelectedPartyCount", _UrlKt.FRAGMENT_ENCODE_SET, "getTotalGuestCount", "getUnSelectedParty", "isPrimaryGuest", "isPrimaryGuestSelected", "isGuestSelected", "guest", "hasSelectedGuests", "isAllGuestsSelected", "selectedCount", "getAllSelectableGuests", "getGuest", "toSortedList", "getDasComparator", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasCancelPartyManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasCancelPartyManager.kt\ncom/disney/wdpro/ma/das/ui/cancel/party_cancel/manager/DasCancelPartyManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n295#2,2:93\n1563#2:95\n1634#2,3:96\n295#2,2:100\n774#2:102\n865#2,2:103\n1788#2,4:105\n774#2:109\n865#2,2:110\n295#2,2:112\n295#2,2:114\n1#3:99\n*S KotlinDebug\n*F\n+ 1 DasCancelPartyManager.kt\ncom/disney/wdpro/ma/das/ui/cancel/party_cancel/manager/DasCancelPartyManager\n*L\n20#1:93,2\n25#1:95\n25#1:96,3\n37#1:100,2\n41#1:102\n41#1:103,2\n45#1:105,4\n51#1:109\n51#1:110,2\n57#1:112,2\n71#1:114,2\n*E\n"})
public final class DasCancelPartyManager {
    public static final int $stable = 8;

    @Nullable
    private String primaryGuestId;
    private SortedSet<DasCancelPartyUIModel> selectableGuests;

    @NotNull
    private final MAGuestPriorityMapSortingProvider sortingProvider;

    @Inject
    public DasCancelPartyManager(@NotNull MAGuestPriorityMapSortingProvider mAGuestPriorityMapSortingProvider) {
        Intrinsics.checkNotNullParameter(mAGuestPriorityMapSortingProvider, "sortingProvider");
        this.sortingProvider = mAGuestPriorityMapSortingProvider;
    }

    private final Comparator<DasCancelPartyUIModel> getDasComparator() {
        return new Comparator() { // from class: mz.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DasCancelPartyManager.getDasComparator$lambda$0((DasCancelPartyUIModel) obj, (DasCancelPartyUIModel) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getDasComparator$lambda$0(DasCancelPartyUIModel dasCancelPartyUIModel, DasCancelPartyUIModel dasCancelPartyUIModel2) {
        DasPartyGuestSort dasPartyGuestSort = DasPartyGuestSort.INSTANCE;
        return dasPartyGuestSort.getComparator().compare(dasPartyGuestSort.keyForItineraryGuest(dasCancelPartyUIModel.getId(), dasCancelPartyUIModel.getFirstName(), dasCancelPartyUIModel.getLastName(), dasCancelPartyUIModel.isDasPrimary()), dasPartyGuestSort.keyForItineraryGuest(dasCancelPartyUIModel2.getId(), dasCancelPartyUIModel2.getFirstName(), dasCancelPartyUIModel2.getLastName(), dasCancelPartyUIModel2.isDasPrimary()));
    }

    public static /* synthetic */ boolean isAllGuestsSelected$default(DasCancelPartyManager dasCancelPartyManager, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = dasCancelPartyManager.getSelectedPartyCount();
        }
        return dasCancelPartyManager.isAllGuestsSelected(i);
    }

    private final List<DasCancelPartyUIModel> toSortedList(List<DasCancelPartyUIModel> list) {
        return CollectionsKt.sortedWith(list, getDasComparator());
    }

    @NotNull
    public final SortedSet<DasCancelPartyUIModel> getAllSelectableGuests() {
        SortedSet<DasCancelPartyUIModel> sortedSet = this.selectableGuests;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        return CollectionsKt.toSortedSet(CollectionsKt.toList(sortedSet), this.sortingProvider.getSortingComparator());
    }

    @Nullable
    public final DasCancelPartyUIModel getGuest(@NotNull String guestId) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        SortedSet<DasCancelPartyUIModel> sortedSet = this.selectableGuests;
        Object obj = null;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        for (Object obj2 : sortedSet) {
            if (Intrinsics.areEqual(((DasCancelPartyUIModel) obj2).getId(), guestId)) {
                obj = obj2;
                break;
            }
        }
        return (DasCancelPartyUIModel) obj;
    }

    @Nullable
    public final DasCancelPartyUIModel getPrimaryGuest() {
        SortedSet<DasCancelPartyUIModel> sortedSet = this.selectableGuests;
        Object obj = null;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        for (Object obj2 : sortedSet) {
            if (((DasCancelPartyUIModel) obj2).isDasPrimary()) {
                obj = obj2;
                break;
            }
        }
        return (DasCancelPartyUIModel) obj;
    }

    @NotNull
    public final Set<DasCancelPartyUIModel> getSelectedParty() {
        SortedSet<DasCancelPartyUIModel> sortedSet = this.selectableGuests;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : sortedSet) {
            if (((DasCancelPartyUIModel) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toSortedSet(arrayList, this.sortingProvider.getSortingComparator());
    }

    public final int getSelectedPartyCount() {
        SortedSet<DasCancelPartyUIModel> sortedSet = this.selectableGuests;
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
            if (((DasCancelPartyUIModel) it.next()).isSelected() && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    public final int getTotalGuestCount() {
        SortedSet<DasCancelPartyUIModel> sortedSet = this.selectableGuests;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        return sortedSet.size();
    }

    @NotNull
    public final Set<DasCancelPartyUIModel> getUnSelectedParty() {
        SortedSet<DasCancelPartyUIModel> sortedSet = this.selectableGuests;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : sortedSet) {
            if (!((DasCancelPartyUIModel) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toSortedSet(arrayList, this.sortingProvider.getSortingComparator());
    }

    public final boolean hasSelectedGuests() {
        return getSelectedPartyCount() > 0;
    }

    public final void initPartyManager(@NotNull List<DasCancelPartyUIModel> guestList) {
        Object next;
        Intrinsics.checkNotNullParameter(guestList, "guestList");
        List<DasCancelPartyUIModel> sortedList = toSortedList(guestList);
        this.sortingProvider.setGuestPriorityMap(sortedList);
        List<DasCancelPartyUIModel> list = sortedList;
        this.selectableGuests = CollectionsKt.toSortedSet(list, this.sortingProvider.getSortingComparator());
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((DasCancelPartyUIModel) next).isDasPrimary());
        DasCancelPartyUIModel dasCancelPartyUIModel = (DasCancelPartyUIModel) next;
        this.primaryGuestId = dasCancelPartyUIModel != null ? dasCancelPartyUIModel.getId() : null;
    }

    public final boolean isAllGuestsSelected(int selectedCount) {
        int totalGuestCount = getTotalGuestCount();
        return selectedCount == totalGuestCount && totalGuestCount > 0;
    }

    public final boolean isGuestSelected(@NotNull DasCancelPartyUIModel guest) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        SortedSet<DasCancelPartyUIModel> sortedSet = this.selectableGuests;
        Object obj = null;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        for (Object obj2 : sortedSet) {
            if (Intrinsics.areEqual(((DasCancelPartyUIModel) obj2).getId(), guest.getId())) {
                obj = obj2;
                break;
            }
        }
        DasCancelPartyUIModel dasCancelPartyUIModel = (DasCancelPartyUIModel) obj;
        if (dasCancelPartyUIModel != null) {
            return dasCancelPartyUIModel.isSelected();
        }
        return false;
    }

    public final boolean isPrimaryGuest(@NotNull String guestId) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        return Intrinsics.areEqual(guestId, this.primaryGuestId);
    }

    public final boolean isPrimaryGuestSelected() {
        SortedSet<DasCancelPartyUIModel> sortedSet = this.selectableGuests;
        Object obj = null;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        for (Object obj2 : sortedSet) {
            if (Intrinsics.areEqual(((DasCancelPartyUIModel) obj2).getId(), this.primaryGuestId)) {
                obj = obj2;
                break;
            }
        }
        DasCancelPartyUIModel dasCancelPartyUIModel = (DasCancelPartyUIModel) obj;
        if (dasCancelPartyUIModel != null) {
            return dasCancelPartyUIModel.isSelected();
        }
        return false;
    }

    @NotNull
    public final DasCancelPartyUIModel selectGuest(@NotNull String guestId, boolean isSelected) {
        Object next;
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        SortedSet<DasCancelPartyUIModel> sortedSet = this.selectableGuests;
        SortedSet<DasCancelPartyUIModel> sortedSet2 = null;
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
        } while (!Intrinsics.areEqual(((DasCancelPartyUIModel) next).getId(), guestId));
        DasCancelPartyUIModel dasCancelPartyUIModel = (DasCancelPartyUIModel) next;
        if (dasCancelPartyUIModel == null) {
            throw new IllegalStateException("Guest with guestId " + guestId + " NOT FOUND!");
        }
        DasCancelPartyUIModel dasCancelPartyUIModelCopy$default = DasCancelPartyUIModel.copy$default(dasCancelPartyUIModel, null, isSelected, null, null, null, null, null, null, false, null, 1021, null);
        SortedSet<DasCancelPartyUIModel> sortedSet3 = this.selectableGuests;
        if (sortedSet3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet3 = null;
        }
        sortedSet3.remove(dasCancelPartyUIModel);
        SortedSet<DasCancelPartyUIModel> sortedSet4 = this.selectableGuests;
        if (sortedSet4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
        } else {
            sortedSet2 = sortedSet4;
        }
        sortedSet2.add(dasCancelPartyUIModelCopy$default);
        return dasCancelPartyUIModelCopy$default;
    }

    public final void setAllPartyMembers(boolean isSelected) {
        SortedSet<DasCancelPartyUIModel> sortedSet = this.selectableGuests;
        if (sortedSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectableGuests");
            sortedSet = null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sortedSet, 10));
        for (DasCancelPartyUIModel dasCancelPartyUIModel : sortedSet) {
            Intrinsics.checkNotNull(dasCancelPartyUIModel);
            arrayList.add(DasCancelPartyUIModel.copy$default(dasCancelPartyUIModel, null, isSelected, null, null, null, null, null, null, false, null, 1021, null));
        }
        this.selectableGuests = CollectionsKt.toSortedSet(arrayList, this.sortingProvider.getSortingComparator());
    }
}
