package com.disney.wdpro.ma.orion.ui.party.confirm.v2.manager;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionPartySelectUIModel;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\r\u001a\u00020\f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016¢\u0006\u0004\b!\u0010 J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016¢\u0006\u0004\b\"\u0010 J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020\t0(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010*¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/manager/OrionPartyManagerForComposeImpl;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/manager/OrionPartyManagerForCompose;", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;", "sortingProvider", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;Lcom/disney/wdpro/analytics/o;)V", "", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionPartySelectUIModel;", "eligibleGuests", "ineligibleGuests", "", "init", "(Ljava/util/List;Ljava/util/List;)V", "", "isSelected", "setAllPartyMembers", "(Z)V", "", "guestId", "selectGuest", "(Ljava/lang/String;Z)V", "", "getSelectedCount", "()I", "hasGuestSelected", "()Z", "isAllSelected", "", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "getSelectedGuests", "()Ljava/util/Set;", "getNotSelectedGuests", "getNotEligibleGuests", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/manager/OrionPartyDemographics$OrionPartyDemographic;", "getPartyDemographic", "()Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/manager/OrionPartyDemographics$OrionPartyDemographic;", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;", "Lcom/disney/wdpro/analytics/o;", "Ljava/util/SortedSet;", "eligibleGuestsSorted", "Ljava/util/SortedSet;", "notEligibleGuestsSorted", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionConfirmPartyManagerForCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionConfirmPartyManagerForCompose.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v2/manager/OrionPartyManagerForComposeImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n1563#2:100\n1634#2,3:101\n1788#2,4:105\n1740#2,3:109\n774#2:112\n865#2,2:113\n774#2:115\n865#2,2:116\n1#3:104\n*S KotlinDebug\n*F\n+ 1 OrionConfirmPartyManagerForCompose.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v2/manager/OrionPartyManagerForComposeImpl\n*L\n57#1:100\n57#1:101,3\n74#1:105,4\n78#1:109,3\n81#1:112\n81#1:113,2\n87#1:115\n87#1:116,2\n*E\n"})
public final class OrionPartyManagerForComposeImpl implements OrionPartyManagerForCompose {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private SortedSet<OrionPartySelectUIModel> eligibleGuestsSorted;

    @NotNull
    private SortedSet<OrionPartySelectUIModel> notEligibleGuestsSorted;

    @NotNull
    private final MAGuestPriorityMapSortingProvider sortingProvider;

    public OrionPartyManagerForComposeImpl(@NotNull MAGuestPriorityMapSortingProvider mAGuestPriorityMapSortingProvider, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(mAGuestPriorityMapSortingProvider, "sortingProvider");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.sortingProvider = mAGuestPriorityMapSortingProvider;
        this.crashHelper = oVar;
        this.eligibleGuestsSorted = SetsKt.sortedSetOf(new OrionPartySelectUIModel[0]);
        this.notEligibleGuestsSorted = SetsKt.sortedSetOf(new OrionPartySelectUIModel[0]);
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v2.manager.OrionPartyManagerForCompose
    @NotNull
    public Set<OrionPartyUIModel> getNotEligibleGuests() {
        return this.notEligibleGuestsSorted;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v2.manager.OrionPartyManagerForCompose
    @NotNull
    public Set<OrionPartyUIModel> getNotSelectedGuests() {
        SortedSet<OrionPartySelectUIModel> sortedSet = this.eligibleGuestsSorted;
        ArrayList arrayList = new ArrayList();
        for (Object obj : sortedSet) {
            if (!((OrionPartySelectUIModel) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toSortedSet(arrayList, this.sortingProvider.getSortingComparator());
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v2.manager.OrionPartyDemographics
    @NotNull
    public OrionPartyDemographics.OrionPartyDemographic getPartyDemographic() {
        if (this.eligibleGuestsSorted.isEmpty()) {
            return (!this.eligibleGuestsSorted.isEmpty() || this.notEligibleGuestsSorted.isEmpty()) ? OrionPartyDemographics.OrionPartyDemographic.NO_PARTY_MEMBERS : OrionPartyDemographics.OrionPartyDemographic.ALL_NOT_ELIGIBLE;
        }
        return OrionPartyDemographics.OrionPartyDemographic.SELECTABLE_PARTY;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v2.manager.OrionPartyManagerForCompose
    public int getSelectedCount() {
        SortedSet<OrionPartySelectUIModel> sortedSet = this.eligibleGuestsSorted;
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

    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v2.manager.OrionPartyManagerForCompose
    @NotNull
    public Set<OrionPartyUIModel> getSelectedGuests() {
        SortedSet<OrionPartySelectUIModel> sortedSet = this.eligibleGuestsSorted;
        ArrayList arrayList = new ArrayList();
        for (Object obj : sortedSet) {
            if (((OrionPartySelectUIModel) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toSortedSet(arrayList, this.sortingProvider.getSortingComparator());
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v2.manager.OrionPartyManagerForCompose
    public boolean hasGuestSelected() {
        return getSelectedCount() > 0;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v2.manager.OrionPartyManagerForCompose
    public void init(@NotNull List<OrionPartySelectUIModel> eligibleGuests, @NotNull List<OrionPartySelectUIModel> ineligibleGuests) {
        Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
        Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
        List<OrionPartySelectUIModel> list = ineligibleGuests;
        this.sortingProvider.setGuestPriorityMap(CollectionsKt.plus(eligibleGuests, list));
        this.eligibleGuestsSorted = CollectionsKt.toSortedSet(eligibleGuests, this.sortingProvider.getSortingComparator());
        this.notEligibleGuestsSorted = CollectionsKt.toSortedSet(list, this.sortingProvider.getSortingComparator());
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v2.manager.OrionPartyManagerForCompose
    public boolean isAllSelected() {
        SortedSet<OrionPartySelectUIModel> sortedSet = this.eligibleGuestsSorted;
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

    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v2.manager.OrionPartyManagerForCompose
    public void selectGuest(@NotNull String guestId, boolean isSelected) {
        Object next;
        OrionPartySelectUIModel orionPartySelectUIModel;
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Iterator<T> it = this.eligibleGuestsSorted.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((OrionPartySelectUIModel) next).getGuestId(), guestId));
        OrionPartySelectUIModel orionPartySelectUIModel2 = (OrionPartySelectUIModel) next;
        if (orionPartySelectUIModel2 == null) {
            this.crashHelper.recordHandledException(new IllegalStateException("Guest with guestId " + guestId + " NOT FOUND!"));
            orionPartySelectUIModel = null;
        } else {
            orionPartySelectUIModel = orionPartySelectUIModel2;
        }
        if (orionPartySelectUIModel != null) {
            OrionPartySelectUIModel orionPartySelectUIModelCopy$default = OrionPartySelectUIModel.copy$default(orionPartySelectUIModel, isSelected, false, null, null, null, false, null, null, null, 510, null);
            this.eligibleGuestsSorted.remove(orionPartySelectUIModel);
            this.eligibleGuestsSorted.add(orionPartySelectUIModelCopy$default);
        }
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v2.manager.OrionPartyManagerForCompose
    public void setAllPartyMembers(boolean isSelected) {
        SortedSet<OrionPartySelectUIModel> sortedSet = this.eligibleGuestsSorted;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sortedSet, 10));
        for (OrionPartySelectUIModel orionPartySelectUIModel : sortedSet) {
            Intrinsics.checkNotNull(orionPartySelectUIModel);
            arrayList.add(OrionPartySelectUIModel.copy$default(orionPartySelectUIModel, isSelected, false, null, null, null, false, null, null, null, 510, null));
        }
        this.eligibleGuestsSorted = CollectionsKt.toSortedSet(arrayList, this.sortingProvider.getSortingComparator());
    }
}
