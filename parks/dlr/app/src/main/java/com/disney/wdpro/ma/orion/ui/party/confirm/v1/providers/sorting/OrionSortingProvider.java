package com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.sorting;

import com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionPartySelectUIModel;
import java.util.Comparator;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/sorting/OrionSortingProvider;", "", "getSortingComparator", "Ljava/util/Comparator;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionPartySelectUIModel;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionSortingProvider {
    @NotNull
    Comparator<OrionPartySelectUIModel> getSortingComparator();
}
