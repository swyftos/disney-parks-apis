package com.disney.wdpro.ma.orion.ui.pam.payments_modal.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataScope;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamAddPaymentContentRepository;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickCheckoutContentRepository;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickTermsAndConditionsRepository;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.add_payment.OrionPamAddPaymentRepositoryImpl;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout.OrionPamOneClickCheckoutContentRepositoryImpl;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout.helper.OrionPamOneClickPurchaseCmsProvider;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout.helper.OrionPamOneClickPurchaseCmsProviderImpl;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.legal.OrionPamOneClickTermsAndConditionsRepositoryImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H!¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH!¢\u0006\u0002\b\rJ\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H!¢\u0006\u0002\b\u0012J\u0015\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H!¢\u0006\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/di/OrionPamOneClickContentRepositoryModule;", "", "<init>", "()V", "provideOneClickPurchaseCmsProvider", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/checkout/helper/OrionPamOneClickPurchaseCmsProvider;", "repo", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/checkout/helper/OrionPamOneClickPurchaseCmsProviderImpl;", "provideOneClickPurchaseCmsProvider$orion_ui_release", "bindCheckoutContentRepository", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickCheckoutContentRepository;", "checkoutContentRepo", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/checkout/OrionPamOneClickCheckoutContentRepositoryImpl;", "bindCheckoutContentRepository$orion_ui_release", "bindLegalContentRepository", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickTermsAndConditionsRepository;", "legalContentRepo", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/legal/OrionPamOneClickTermsAndConditionsRepositoryImpl;", "bindLegalContentRepository$orion_ui_release", "bindAddPaymentContentRepository", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamAddPaymentContentRepository;", "addPaymentRepo", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/add_payment/OrionPamAddPaymentRepositoryImpl;", "bindAddPaymentContentRepository$orion_ui_release", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionPamOneClickContentRepositoryModule {
    public static final int $stable = 0;

    @OrionDynamicDataScope
    @NotNull
    public abstract OrionPamAddPaymentContentRepository bindAddPaymentContentRepository$orion_ui_release(@NotNull OrionPamAddPaymentRepositoryImpl addPaymentRepo);

    @OrionDynamicDataScope
    @NotNull
    public abstract OrionPamOneClickCheckoutContentRepository bindCheckoutContentRepository$orion_ui_release(@NotNull OrionPamOneClickCheckoutContentRepositoryImpl checkoutContentRepo);

    @OrionDynamicDataScope
    @NotNull
    public abstract OrionPamOneClickTermsAndConditionsRepository bindLegalContentRepository$orion_ui_release(@NotNull OrionPamOneClickTermsAndConditionsRepositoryImpl legalContentRepo);

    @OrionDynamicDataScope
    @NotNull
    public abstract OrionPamOneClickPurchaseCmsProvider provideOneClickPurchaseCmsProvider$orion_ui_release(@NotNull OrionPamOneClickPurchaseCmsProviderImpl repo);
}
