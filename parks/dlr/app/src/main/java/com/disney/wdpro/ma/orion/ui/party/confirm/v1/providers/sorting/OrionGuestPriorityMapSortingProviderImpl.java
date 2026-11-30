package com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.sorting;

import com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionPartySelectUIModel;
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

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/sorting/OrionGuestPriorityMapSortingProviderImpl;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/sorting/OrionGuestPriorityMapSortingProvider;", "<init>", "()V", "guestPriorityMap", "", "", "", "setGuestPriorityMap", "", "allGuests", "", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionPartySelectUIModel;", "getSortingComparator", "Ljava/util/Comparator;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGuestPriorityMapSortingProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGuestPriorityMapSortingProviderImpl.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/sorting/OrionGuestPriorityMapSortingProviderImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,16:1\n1563#2:17\n1634#2,3:18\n*S KotlinDebug\n*F\n+ 1 OrionGuestPriorityMapSortingProviderImpl.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/sorting/OrionGuestPriorityMapSortingProviderImpl\n*L\n10#1:17\n10#1:18,3\n*E\n"})
public final class OrionGuestPriorityMapSortingProviderImpl implements OrionGuestPriorityMapSortingProvider {
    public static final int $stable = 8;

    @NotNull
    private Map<String, Integer> guestPriorityMap = MapsKt.emptyMap();

    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.sorting.OrionSortingProvider
    @NotNull
    public Comparator<OrionPartySelectUIModel> getSortingComparator() {
        return new Comparator() { // from class: com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.sorting.OrionGuestPriorityMapSortingProviderImpl$getSortingComparator$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Comparable) this.this$0.guestPriorityMap.get(((OrionPartySelectUIModel) t).getGuestId()), (Comparable) this.this$0.guestPriorityMap.get(((OrionPartySelectUIModel) t2).getGuestId()));
            }
        };
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.sorting.OrionGuestPriorityMapSortingProvider
    public void setGuestPriorityMap(@NotNull List<OrionPartySelectUIModel> allGuests) {
        Intrinsics.checkNotNullParameter(allGuests, "allGuests");
        List<OrionPartySelectUIModel> list = allGuests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (OrionPartySelectUIModel orionPartySelectUIModel : list) {
            arrayList.add(TuplesKt.to(orionPartySelectUIModel.getGuestId(), Integer.valueOf(allGuests.indexOf(orionPartySelectUIModel))));
        }
        this.guestPriorityMap = MapsKt.toMap(arrayList);
    }
}
