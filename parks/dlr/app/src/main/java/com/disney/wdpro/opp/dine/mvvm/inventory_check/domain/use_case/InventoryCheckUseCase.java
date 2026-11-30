package com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.entity.InventoryCheckWrapper;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001:\u0002\u0006\u0007J\u0011\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "invoke", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase$InventoryCheckEvent;", "screen", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase$Screen;", "InventoryCheckEvent", "Screen", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface InventoryCheckUseCase {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase$InventoryCheckEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/entity/InventoryCheckWrapper;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InventoryCheckEvent extends t<InventoryCheckWrapper> {
        public static final int $stable = 8;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/domain/use_case/InventoryCheckUseCase$Screen;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "Cart", "OrderSummary", "PostSubmitRecovery", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Screen {
        Cart,
        OrderSummary,
        PostSubmitRecovery;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Screen> getEntries() {
            return $ENTRIES;
        }
    }

    @UIEvent
    @NotNull
    InventoryCheckEvent invoke(@NotNull Screen screen);
}
