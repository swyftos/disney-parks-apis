package com.disney.wdpro.ma.support.choose_party.sorting;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016J\u0016\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000eH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/sorting/MADefaultGuestPriorityMapSortingProvider;", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;", "<init>", "()V", "guestPriorityMap", OppStringUtils.EMPTY_STRING, OppStringUtils.EMPTY_STRING, OppStringUtils.EMPTY_STRING, "getSortingComparator", "Ljava/util/Comparator;", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MASortableGuest;", "setGuestPriorityMap", OppStringUtils.EMPTY_STRING, "allGuests", OppStringUtils.EMPTY_STRING, "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMADefaultGuestPriorityMapSortingProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MADefaultGuestPriorityMapSortingProvider.kt\ncom/disney/wdpro/ma/support/choose_party/sorting/MADefaultGuestPriorityMapSortingProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,19:1\n1563#2:20\n1634#2,3:21\n*S KotlinDebug\n*F\n+ 1 MADefaultGuestPriorityMapSortingProvider.kt\ncom/disney/wdpro/ma/support/choose_party/sorting/MADefaultGuestPriorityMapSortingProvider\n*L\n15#1:20\n15#1:21,3\n*E\n"})
public final class MADefaultGuestPriorityMapSortingProvider implements MAGuestPriorityMapSortingProvider {

    @NotNull
    private Map<String, Integer> guestPriorityMap = MapsKt.emptyMap();

    @NotNull
    public Comparator<MASortableGuest> getSortingComparator() {
        return new Comparator() { // from class: com.disney.wdpro.ma.support.choose_party.sorting.MADefaultGuestPriorityMapSortingProvider$getSortingComparator$$inlined$compareBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Comparable) this.this$0.guestPriorityMap.get(((MASortableGuest) t).getUniqueId()), (Comparable) this.this$0.guestPriorityMap.get(((MASortableGuest) t2).getUniqueId()));
            }
        };
    }

    @Override // com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider
    public void setGuestPriorityMap(@NotNull List<? extends MASortableGuest> allGuests) {
        Intrinsics.checkNotNullParameter(allGuests, "allGuests");
        List<? extends MASortableGuest> list = allGuests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (MASortableGuest mASortableGuest : list) {
            arrayList.add(TuplesKt.to(mASortableGuest.getUniqueId(), Integer.valueOf(allGuests.indexOf(mASortableGuest))));
        }
        this.guestPriorityMap = MapsKt.toMap(arrayList);
    }
}
