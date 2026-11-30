package com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItemModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\"\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0002\u0010\n\u001a\u00020\tH&J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/CartItemsSorterUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "sortItems", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModel;", "items", "removeItems", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "uuids", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "uuid", "uuidToModify", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CartItemsSorterUseCase {
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void removeItems$default(CartItemsSorterUseCase cartItemsSorterUseCase, List list, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeItems");
        }
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 2) != 0) {
            str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        cartItemsSorterUseCase.removeItems(list, str);
    }

    void removeItems(@NotNull List<String> uuids, @NotNull String uuid);

    @NotNull
    List<MobileOrderCartItemModel> sortItems(@NotNull List<MobileOrderCartItemModel> items);

    void uuidToModify(@NotNull String uuid);
}
