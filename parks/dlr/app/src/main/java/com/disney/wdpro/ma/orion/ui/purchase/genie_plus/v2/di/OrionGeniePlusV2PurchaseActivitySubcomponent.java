package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.orion.ui.confirmation.v2.di.OrionGeniePlusV2PaymentConfirmedSubcomponent;
import com.disney.wdpro.ma.orion.ui.dead_end.v2.di.OrionDeadEndSubcomponentV2;
import com.disney.wdpro.ma.orion.ui.genie_intro.v2.di.OrionGeniePlusV2IntroSubcomponent;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.di.fragment.OrionConfirmPartyGO2FragmentSubComponent;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseFlowActivity;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.di.OrionEligibleExperiencesModalActivitySubcomponentV2;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.di.OrionGeniePlusParkSelectFragmentSubcomponent;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.di.OrionGeniePlusV2ReviewDetailSubcomponent;
import com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseRoutingSubcomponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0015H&J\b\u0010\u0016\u001a\u00020\u0017H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/di/OrionGeniePlusV2PurchaseActivitySubcomponent;", "", "eligibleExperiencesActivitySubcomponent", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/di/OrionEligibleExperiencesModalActivitySubcomponentV2;", "getEligibleExperiencesActivitySubcomponent", "()Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/di/OrionEligibleExperiencesModalActivitySubcomponentV2;", "inject", "", "activity", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseFlowActivity;", "getGeniePlusV2IntroSubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/di/OrionGeniePlusV2IntroSubcomponent$Builder;", "getGeniePlusV2PurchaseRoutingSubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/di/OrionGeniePlusV2PurchaseRoutingSubcomponent$Builder;", "getDeadEndSubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/dead_end/v2/di/OrionDeadEndSubcomponentV2$Builder;", "getGenieParkSelectFragmentSubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/di/OrionGeniePlusParkSelectFragmentSubcomponent$Builder;", "getV2FlexReviewPurchaseSubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/di/OrionGeniePlusV2ReviewDetailSubcomponent$Builder;", "getGeniePlusV2PaymentConfirmedSubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/di/OrionGeniePlusV2PaymentConfirmedSubcomponent$Builder;", "getChangePartyGO2SubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/di/fragment/OrionConfirmPartyGO2FragmentSubComponent$Builder;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionGeniePlusV2PurchaseActivitySubcomponent {
    @NotNull
    OrionConfirmPartyGO2FragmentSubComponent.Builder getChangePartyGO2SubComponentBuilder();

    @NotNull
    OrionDeadEndSubcomponentV2.Builder getDeadEndSubcomponentBuilder();

    @NotNull
    OrionEligibleExperiencesModalActivitySubcomponentV2 getEligibleExperiencesActivitySubcomponent();

    @NotNull
    OrionGeniePlusParkSelectFragmentSubcomponent.Builder getGenieParkSelectFragmentSubcomponentBuilder();

    @NotNull
    OrionGeniePlusV2IntroSubcomponent.Builder getGeniePlusV2IntroSubcomponentBuilder();

    @NotNull
    OrionGeniePlusV2PaymentConfirmedSubcomponent.Builder getGeniePlusV2PaymentConfirmedSubComponentBuilder();

    @NotNull
    OrionGeniePlusV2PurchaseRoutingSubcomponent.Builder getGeniePlusV2PurchaseRoutingSubcomponentBuilder();

    @NotNull
    OrionGeniePlusV2ReviewDetailSubcomponent.Builder getV2FlexReviewPurchaseSubComponentBuilder();

    void inject(@NotNull OrionGeniePlusV2PurchaseFlowActivity activity);
}
