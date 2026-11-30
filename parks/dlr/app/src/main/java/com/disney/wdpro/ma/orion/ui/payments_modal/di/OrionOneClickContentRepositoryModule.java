package com.disney.wdpro.ma.orion.ui.payments_modal.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataScope;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.helper.PamDocumentLegalDetailsProvider;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.helper.PamDocumentLegalDetailsProviderImpl;
import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickCheckoutContentRepository;
import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickTermsAndConditionsRepository;
import com.disney.wdpro.ma.orion.ui.payments_modal.content.checkout.OrionOneClickCheckoutContentRepositoryImpl;
import com.disney.wdpro.ma.orion.ui.payments_modal.content.legal.OrionOneClickTermsAndConditionsRepositoryImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H!¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH!¢\u0006\u0002\b\rJ\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H!¢\u0006\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/payments_modal/di/OrionOneClickContentRepositoryModule;", "", "<init>", "()V", "bindCheckoutContentRepository", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickCheckoutContentRepository;", "checkoutContentRepo", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/content/checkout/OrionOneClickCheckoutContentRepositoryImpl;", "bindCheckoutContentRepository$orion_ui_release", "bindLegalContentRepository", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickTermsAndConditionsRepository;", "legalContentRepo", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/content/legal/OrionOneClickTermsAndConditionsRepositoryImpl;", "bindLegalContentRepository$orion_ui_release", "providePamDocumentLegalDetailsProvider", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/helper/PamDocumentLegalDetailsProvider;", "repo", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/helper/PamDocumentLegalDetailsProviderImpl;", "providePamDocumentLegalDetailsProvider$orion_ui_release", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionOneClickContentRepositoryModule {
    public static final int $stable = 0;

    @OrionDynamicDataScope
    @NotNull
    public abstract OrionOneClickCheckoutContentRepository bindCheckoutContentRepository$orion_ui_release(@NotNull OrionOneClickCheckoutContentRepositoryImpl checkoutContentRepo);

    @OrionDynamicDataScope
    @NotNull
    public abstract OrionOneClickTermsAndConditionsRepository bindLegalContentRepository$orion_ui_release(@NotNull OrionOneClickTermsAndConditionsRepositoryImpl legalContentRepo);

    @OrionDynamicDataScope
    @NotNull
    public abstract PamDocumentLegalDetailsProvider providePamDocumentLegalDetailsProvider$orion_ui_release(@NotNull PamDocumentLegalDetailsProviderImpl repo);
}
