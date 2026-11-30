package com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.entity.InventoryResponse;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001:\u0001\u0007J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryCheckApi;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "inventoryCheck", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryCheckApi$InventoryCheckResponseEvent;", "uuids", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "InventoryCheckResponseEvent", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface InventoryCheckApi {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryCheckApi$InventoryCheckResponseEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/entity/InventoryResponse;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InventoryCheckResponseEvent extends t<InventoryResponse> {
        public static final int $stable = 8;
    }

    @UIEvent
    @NotNull
    InventoryCheckResponseEvent inventoryCheck(@NotNull List<String> uuids);
}
