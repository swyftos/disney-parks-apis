package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.orion.ui.review.purchase.di.OrionOneClickDomainModule;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/di/OrionGeniePlusV2ReviewDetailSubcomponent;", "", "inject", "", "fragment", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailFragment;", "Builder", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionGeniePlusV2ReviewDetailSubcomponent {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&J\u0010\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/di/OrionGeniePlusV2ReviewDetailSubcomponent$Builder;", "", "reviewPurchaseModule", "module", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/di/OrionGeniePlusV2ReviewDetailModule;", "oneClickDomainModule", "domainModule", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/di/OrionOneClickDomainModule;", "build", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/di/OrionGeniePlusV2ReviewDetailSubcomponent;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Builder {
        @NotNull
        OrionGeniePlusV2ReviewDetailSubcomponent build();

        @NotNull
        Builder oneClickDomainModule(@NotNull OrionOneClickDomainModule domainModule);

        @NotNull
        Builder reviewPurchaseModule(@NotNull OrionGeniePlusV2ReviewDetailModule module);
    }

    void inject(@NotNull GeniePlusV2ReviewDetailFragment fragment);
}
