package com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase;

import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionBasket;
import com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase.model.OrionFlexProductDetails;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H¦@¢\u0006\u0002\u0010\tJ4\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0003j\b\u0012\u0004\u0012\u00020\u000b`\u00052\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H¦@¢\u0006\u0002\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/OrionFlexEntitlementPurchaseRepository;", "", "getProductDetails", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/model/OrionFlexProductDetails;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", EADetailsManagerImpl.GUEST_IDS, "", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOrder", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasket;", "productType", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "(Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionFlexEntitlementPurchaseRepository {
    @Nullable
    Object createOrder(@NotNull OrionProductType orionProductType, @NotNull List<String> list, @NotNull Continuation<? super Result<OrionBasket>> continuation);

    @Nullable
    Object getProductDetails(@NotNull List<String> list, @NotNull Continuation<? super Result<OrionFlexProductDetails>> continuation);
}
