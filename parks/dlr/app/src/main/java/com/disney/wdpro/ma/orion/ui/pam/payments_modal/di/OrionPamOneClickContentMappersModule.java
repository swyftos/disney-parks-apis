package com.disney.wdpro.ma.orion.ui.pam.payments_modal.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.PamAddPaymentRaw;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataScope;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamAddPaymentContent;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickTermsAndConditions;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.content.OrionPamPaymentConfirmedCmsInfo;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.content.OrionPamPaymentConfirmedScreenContent;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.content.OrionPamPaymentConfirmedToContentMapper;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.add_payment.OrionPamAddPaymentMapper;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout.OneClickPurchaseCmsInfo;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout.OrionPamOneClickCheckoutContentMapper;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.legal.OrionPamOneClickTermsAndConditionsMapper;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.legal.OrionPamOneClickTermsAndConditionsRepositoryImpl;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.legal.helper.PamHalfStackRawDataDocumentProvider;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.legal.helper.PamHalfStackRawDataDocumentProviderImpl;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H!¢\u0006\u0002\b\bJ#\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n2\u0006\u0010\r\u001a\u00020\u000eH!¢\u0006\u0002\b\u000fJ#\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\n2\u0006\u0010\u0013\u001a\u00020\u0014H!¢\u0006\u0002\b\u0015J#\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00180\n2\u0006\u0010\u0019\u001a\u00020\u001aH!¢\u0006\u0002\b\u001bJ!\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\n2\u0006\u0010\u001f\u001a\u00020 H!¢\u0006\u0002\b!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/di/OrionPamOneClickContentMappersModule;", "", "<init>", "()V", "providePamHalfStackRawDataDocumentProvider", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/legal/helper/PamHalfStackRawDataDocumentProvider;", "repo", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/legal/helper/PamHalfStackRawDataDocumentProviderImpl;", "providePamHalfStackRawDataDocumentProvider$orion_ui_release", "bindLegalContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/legal/OrionPamOneClickTermsAndConditionsRepositoryImpl$PamOneClickHalfStackRawData;", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickTermsAndConditions;", "legalMapper", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/legal/OrionPamOneClickTermsAndConditionsMapper;", "bindLegalContentMapper$orion_ui_release", "bindCheckoutContentMapper", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/checkout/OneClickPurchaseCmsInfo;", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent;", "checkoutContentMapper", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/checkout/OrionPamOneClickCheckoutContentMapper;", "bindCheckoutContentMapper$orion_ui_release", "bindAddPaymentContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PamAddPaymentRaw;", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamAddPaymentContent;", "addPaymentContentMapper", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/add_payment/OrionPamAddPaymentMapper;", "bindAddPaymentContentMapper$orion_ui_release", "providePamPaymentConfirmedContentMapper", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedCmsInfo;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContent;", "mapper", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedToContentMapper;", "providePamPaymentConfirmedContentMapper$orion_ui_release", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionPamOneClickContentMappersModule {
    public static final int $stable = 0;

    @OrionDynamicDataScope
    @NotNull
    public abstract ModelMapper<PamAddPaymentRaw, OrionPamAddPaymentContent> bindAddPaymentContentMapper$orion_ui_release(@NotNull OrionPamAddPaymentMapper addPaymentContentMapper);

    @OrionDynamicDataScope
    @NotNull
    public abstract ModelMapper<OneClickPurchaseCmsInfo, OrionPamOneClickPaymentScreenContent> bindCheckoutContentMapper$orion_ui_release(@NotNull OrionPamOneClickCheckoutContentMapper checkoutContentMapper);

    @OrionDynamicDataScope
    @NotNull
    public abstract ModelMapper<OrionPamOneClickTermsAndConditionsRepositoryImpl.PamOneClickHalfStackRawData, OrionPamOneClickTermsAndConditions> bindLegalContentMapper$orion_ui_release(@NotNull OrionPamOneClickTermsAndConditionsMapper legalMapper);

    @OrionDynamicDataScope
    @NotNull
    public abstract PamHalfStackRawDataDocumentProvider providePamHalfStackRawDataDocumentProvider$orion_ui_release(@NotNull PamHalfStackRawDataDocumentProviderImpl repo);

    @OrionDynamicDataScope
    @NotNull
    public abstract ModelMapper<OrionPamPaymentConfirmedCmsInfo, OrionPamPaymentConfirmedScreenContent> providePamPaymentConfirmedContentMapper$orion_ui_release(@NotNull OrionPamPaymentConfirmedToContentMapper mapper);
}
