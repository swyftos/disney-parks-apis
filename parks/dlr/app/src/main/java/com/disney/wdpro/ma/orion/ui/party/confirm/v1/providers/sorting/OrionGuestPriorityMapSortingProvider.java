package com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.sorting;

import com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionPartySelectUIModel;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/sorting/OrionGuestPriorityMapSortingProvider;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/sorting/OrionSortingProvider;", "setGuestPriorityMap", "", "allGuests", "", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionPartySelectUIModel;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionGuestPriorityMapSortingProvider extends OrionSortingProvider {
    void setGuestPriorityMap(@NotNull List<OrionPartySelectUIModel> allGuests);
}
