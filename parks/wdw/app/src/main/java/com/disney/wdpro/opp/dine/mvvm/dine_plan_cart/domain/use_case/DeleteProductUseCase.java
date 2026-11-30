package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepository;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.entity.DeleteProductErrorModel;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.entity.DeleteProductResponseWrapper;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0086\u0002J\u0017\u0010\b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DeleteProductUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "repository", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;", "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/repository/MobileOrderDinePlanCartRepository;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "invoke", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/entity/DeleteProductResponseWrapper;", "cartEntryId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cartEntries", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeleteProductUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeleteProductUseCase.kt\ncom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DeleteProductUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,45:1\n1869#2,2:46\n*S KotlinDebug\n*F\n+ 1 DeleteProductUseCase.kt\ncom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/domain/use_case/DeleteProductUseCase\n*L\n39#1:46,2\n*E\n"})
public final class DeleteProductUseCase {
    public static final int $stable = 0;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final MobileOrderDinePlanCartRepository repository;

    @Inject
    public DeleteProductUseCase(@NotNull MobileOrderDinePlanCartRepository mobileOrderDinePlanCartRepository, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(mobileOrderDinePlanCartRepository, "repository");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.repository = mobileOrderDinePlanCartRepository;
        this.copyProvider = mobileOrderCopyProvider;
    }

    @NotNull
    public final DeleteProductResponseWrapper invoke(@Nullable String cartEntryId) {
        CartEntry cartEntryRemoveCartEntry = this.repository.removeCartEntry(cartEntryId);
        return cartEntryRemoveCartEntry == null ? new DeleteProductResponseWrapper(this.repository.isCartEmpty(), null, new DeleteProductErrorModel(this.copyProvider.getCartDDPBannerErrorTitle(), this.copyProvider.getCartDDPBannerErrorMessage()), 2, null) : new DeleteProductResponseWrapper(this.repository.isCartEmpty(), cartEntryRemoveCartEntry, null, 4, null);
    }

    public final boolean invoke(@NotNull List<String> cartEntries) {
        Intrinsics.checkNotNullParameter(cartEntries, "cartEntries");
        Iterator<T> it = cartEntries.iterator();
        while (it.hasNext()) {
            this.repository.removeCartEntry((String) it.next());
        }
        return this.repository.isCartEmpty();
    }
}
