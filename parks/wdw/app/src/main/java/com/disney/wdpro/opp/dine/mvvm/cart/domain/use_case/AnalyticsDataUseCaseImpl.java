package com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/AnalyticsDataUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/AnalyticsDataUseCase;", "repository", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;)V", "getRepository", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;", "getFacilityId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getFacilityName", "getAppSessionId", "isDinePlanOnly", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getCart", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AnalyticsDataUseCaseImpl implements AnalyticsDataUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderCartRepository repository;

    @Inject
    public AnalyticsDataUseCaseImpl(@NotNull MobileOrderCartRepository mobileOrderCartRepository) {
        Intrinsics.checkNotNullParameter(mobileOrderCartRepository, "repository");
        this.repository = mobileOrderCartRepository;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.AnalyticsDataUseCase
    @NotNull
    public String getAppSessionId() {
        String appSessionId = this.repository.getSession().getAppSessionId();
        return appSessionId == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : appSessionId;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.AnalyticsDataUseCase
    @NotNull
    public Cart getCart() {
        Cart cart = this.repository.getSession().getCart();
        Intrinsics.checkNotNullExpressionValue(cart, "getCart(...)");
        return cart;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.AnalyticsDataUseCase
    @NotNull
    public String getFacilityId() {
        Facility facility = this.repository.getSession().getFacility();
        String id = facility != null ? facility.getId() : null;
        return id == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : id;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.AnalyticsDataUseCase
    @NotNull
    public String getFacilityName() {
        Facility facility = this.repository.getSession().getFacility();
        String name = facility != null ? facility.getName() : null;
        return name == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : name;
    }

    @NotNull
    public final MobileOrderCartRepository getRepository() {
        return this.repository;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.AnalyticsDataUseCase
    public boolean isDinePlanOnly() {
        return this.repository.getSession().isDinePlanOnly();
    }
}
