package com.disney.wdpro.ma.support.choose_party.sorting;

import com.disney.wdpro.ma.view_commons.providers.MASortingProvider;
import java.util.List;
import kotlin.Metadata;
import zb0.o0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;", "Lcom/disney/wdpro/ma/view_commons/providers/MASortingProvider;", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MASortableGuest;", "setGuestPriorityMap", "", "allGuests", "", "ma-choose-party_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public interface MAGuestPriorityMapSortingProvider extends MASortingProvider<MASortableGuest> {
    void setGuestPriorityMap(List<? extends MASortableGuest> allGuests);
}
