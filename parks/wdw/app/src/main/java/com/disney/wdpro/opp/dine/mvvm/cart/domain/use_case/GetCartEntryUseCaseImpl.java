package com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartEntryUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/GetCartEntryUseCase;", "repository", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;)V", "getRepository", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;", "getCartItemFromRepository", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "uuid", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetCartEntryUseCaseImpl implements GetCartEntryUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderCartRepository repository;

    @Inject
    public GetCartEntryUseCaseImpl(@NotNull MobileOrderCartRepository mobileOrderCartRepository) {
        Intrinsics.checkNotNullParameter(mobileOrderCartRepository, "repository");
        this.repository = mobileOrderCartRepository;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.GetCartEntryUseCase
    @Nullable
    public CartEntry getCartItemFromRepository(@NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return this.repository.getCartEntry(uuid);
    }

    @NotNull
    public final MobileOrderCartRepository getRepository() {
        return this.repository;
    }
}
