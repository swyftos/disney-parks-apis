package com.disney.wdpro.ma.orion.ui.payments_modal.di;

import com.disney.wdpro.ma.orion.payments.domain.uc.OrionPaymentsUniversalCheckoutPayloadMapper;
import com.disney.wdpro.ma.orion.ui.review.common.commerce.OrionBasketCommerceMapper;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/payments_modal/di/OrionOneClickDomainBindingsModule;", "", "<init>", "()V", "bindOrionPaymentsUniversalCheckoutPayloadMapper", "Lcom/disney/wdpro/ma/orion/payments/domain/uc/OrionPaymentsUniversalCheckoutPayloadMapper;", "commerceBasketMapper", "Lcom/disney/wdpro/ma/orion/ui/review/common/commerce/OrionBasketCommerceMapper;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionOneClickDomainBindingsModule {
    public static final int $stable = 0;

    @NotNull
    public abstract OrionPaymentsUniversalCheckoutPayloadMapper bindOrionPaymentsUniversalCheckoutPayloadMapper(@NotNull OrionBasketCommerceMapper commerceBasketMapper);
}
