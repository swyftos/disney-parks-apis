package com.disney.wdpro.ma.orion.ui.payments_modal.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OneClickPurchaseTermsAndConditionsRaw;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataScope;
import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickTermsAndConditions;
import com.disney.wdpro.ma.orion.ui.payments_modal.content.checkout.OneClickPurchaseCmsInfo;
import com.disney.wdpro.ma.orion.ui.payments_modal.content.checkout.OrionOneClickCheckoutContentMapper;
import com.disney.wdpro.ma.orion.ui.payments_modal.content.legal.OrionOneClickTermsAndConditionsMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00052\u0006\u0010\b\u001a\u00020\tH!¢\u0006\u0002\b\nJ#\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00052\u0006\u0010\u000e\u001a\u00020\u000fH!¢\u0006\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/payments_modal/di/OrionOneClickContentMappersModule;", "", "<init>", "()V", "bindLegalContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchaseTermsAndConditionsRaw;", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickTermsAndConditions;", "legalMapper", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/content/legal/OrionOneClickTermsAndConditionsMapper;", "bindLegalContentMapper$orion_ui_release", "bindCheckoutContentMapper", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/content/checkout/OneClickPurchaseCmsInfo;", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickPaymentScreenContent;", "checkoutContentMapper", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/content/checkout/OrionOneClickCheckoutContentMapper;", "bindCheckoutContentMapper$orion_ui_release", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionOneClickContentMappersModule {
    public static final int $stable = 0;

    @OrionDynamicDataScope
    @NotNull
    public abstract ModelMapper<OneClickPurchaseCmsInfo, OrionOneClickPaymentScreenContent> bindCheckoutContentMapper$orion_ui_release(@NotNull OrionOneClickCheckoutContentMapper checkoutContentMapper);

    @OrionDynamicDataScope
    @NotNull
    public abstract ModelMapper<OneClickPurchaseTermsAndConditionsRaw, OrionOneClickTermsAndConditions> bindLegalContentMapper$orion_ui_release(@NotNull OrionOneClickTermsAndConditionsMapper legalMapper);
}
