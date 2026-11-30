package com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.wrapper.VNErrorWrapper;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096\u0002J\u001e\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/CloneAndAddProductToCartUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/CloneAndAddProductToCartUseCase;", "repository", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;", "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "invoke", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/CloneOrAddProductResult;", "uuid", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "buildErrorMessage", "Lkotlin/Pair;", "error", "Lcom/disney/wdpro/opp/dine/data/services/order/wrapper/VNErrorWrapper;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CloneAndAddProductToCartUseCaseImpl implements CloneAndAddProductToCartUseCase {
    public static final int $stable = 0;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final MobileOrderCartRepository repository;

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    private static final List<Integer> BLOCKING_STEPPER_ERROR_CODES = CollectionsKt.listOf(new Integer[]{206, 205, 203});

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/CloneAndAddProductToCartUseCaseImpl$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "BLOCKING_STEPPER_ERROR_CODES", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Inject
    public CloneAndAddProductToCartUseCaseImpl(@NotNull MobileOrderCartRepository mobileOrderCartRepository, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(mobileOrderCartRepository, "repository");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.repository = mobileOrderCartRepository;
        this.copyProvider = mobileOrderCopyProvider;
    }

    private final Pair<String, String> buildErrorMessage(VNErrorWrapper error) {
        Integer numValueOf = error != null ? Integer.valueOf(error.getErrorCode()) : null;
        if (numValueOf != null && numValueOf.intValue() == 201) {
            return new Pair<>(this.copyProvider.getVnErrorSomethingWentWrong(), this.copyProvider.getVnErrorOrdersDisabled());
        }
        if (numValueOf != null && numValueOf.intValue() == 203) {
            return new Pair<>(this.copyProvider.getVnErrorItemNotAdded(), this.copyProvider.getVnErrorAlcoholLimit());
        }
        if ((numValueOf != null && numValueOf.intValue() == 202) || (numValueOf != null && numValueOf.intValue() == 204)) {
            return new Pair<>(this.copyProvider.getVnErrorItemNotAdded(), "Please make a valid selection");
        }
        if ((numValueOf != null && numValueOf.intValue() == 205) || (numValueOf != null && numValueOf.intValue() == 207)) {
            return new Pair<>(FetchHomeLocationsUseCaseImpl.EMPTY_STRING, error.getErrorMessage());
        }
        return (numValueOf != null && numValueOf.intValue() == 206) ? new Pair<>(this.copyProvider.getVnErrorItemNotAdded(), this.copyProvider.vnErrorMaxOrderAmount(this.repository.getFacilityMaxTotalPrice() / 100.0f)) : new Pair<>(this.copyProvider.getVnErrorItemNotAdded(), FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.CloneAndAddProductToCartUseCase
    @NotNull
    public CloneOrAddProductResult invoke(@NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        VNErrorWrapper vNErrorWrapperCloneAndAddCartItem = this.repository.cloneAndAddCartItem(uuid);
        Pair<String, String> pairBuildErrorMessage = buildErrorMessage(vNErrorWrapperCloneAndAddCartItem);
        String str = (String) pairBuildErrorMessage.component1();
        return new CloneOrAddProductResult(vNErrorWrapperCloneAndAddCartItem == null, CollectionsKt.contains(BLOCKING_STEPPER_ERROR_CODES, vNErrorWrapperCloneAndAddCartItem != null ? Integer.valueOf(vNErrorWrapperCloneAndAddCartItem.getErrorCode()) : null), (String) pairBuildErrorMessage.component2(), str, vNErrorWrapperCloneAndAddCartItem != null ? vNErrorWrapperCloneAndAddCartItem.getThrowable() : null);
    }
}
