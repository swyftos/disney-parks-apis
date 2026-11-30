package com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.repository;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0001\u0016J\b\u0010\u0002\u001a\u00020\u0003H'J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\tH&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\fH&J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\tH&J\b\u0010\u0013\u001a\u00020\tH&J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0015\u001a\u00020\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0017À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/repository/InventoryCheckRepository;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getCartItemsInventoryState", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/repository/InventoryCheckRepository$CartItemsInventoryStateEvent;", "needToDisplayAllUnavailableDialog", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isInventoryCheckEnabled", "getCartEntryIdsFromItemVnId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "itemVnId", "getNumberOfProducts", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setRefreshInventory", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getCartSize", "getCartEntry", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "uuid", "getFacilityId", "getCartEntryIdsForModifier", "modifierId", "CartItemsInventoryStateEvent", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface InventoryCheckRepository {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/repository/InventoryCheckRepository$CartItemsInventoryStateEvent;", "Lcom/disney/wdpro/commons/t;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CartItemsInventoryStateEvent extends t<Map<String, ? extends Boolean>> {
        public static final int $stable = 8;
    }

    @Nullable
    CartEntry getCartEntry(@NotNull String uuid);

    @NotNull
    List<String> getCartEntryIdsForModifier(@NotNull String modifierId);

    @NotNull
    List<String> getCartEntryIdsFromItemVnId(@NotNull String itemVnId);

    @UIEvent
    @NotNull
    CartItemsInventoryStateEvent getCartItemsInventoryState();

    int getCartSize();

    @NotNull
    String getFacilityId();

    int getNumberOfProducts();

    boolean isInventoryCheckEnabled();

    boolean needToDisplayAllUnavailableDialog();

    void setRefreshInventory();
}
