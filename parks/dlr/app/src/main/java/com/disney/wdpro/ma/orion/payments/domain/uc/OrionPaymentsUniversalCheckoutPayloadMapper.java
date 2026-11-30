package com.disney.wdpro.ma.orion.payments.domain.uc;

import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionBasket;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0007H¦B¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/domain/uc/OrionPaymentsUniversalCheckoutPayloadMapper;", MAAnalyticsSList.EMPTY, "invoke", MAAnalyticsSList.EMPTY, "originUrl", "completionDeepLink", "basket", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasket;", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionBasket;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPaymentsUniversalCheckoutPayloadMapper {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object invoke$default(OrionPaymentsUniversalCheckoutPayloadMapper orionPaymentsUniversalCheckoutPayloadMapper, String str, String str2, OrionBasket orionBasket, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return orionPaymentsUniversalCheckoutPayloadMapper.invoke(str, str2, orionBasket, continuation);
    }

    @Nullable
    Object invoke(@NotNull String str, @Nullable String str2, @NotNull OrionBasket orionBasket, @NotNull Continuation<? super String> continuation);
}
