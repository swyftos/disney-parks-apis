package com.disney.wdpro.ma.orion.ui.purchase.individual.di;

import com.disney.wdpro.ma.orion.ui.confirmation.di.OrionPaymentConfirmedSubcomponent;
import com.disney.wdpro.ma.orion.ui.dead_end.di.OrionDeadEndSubcomponent;
import com.disney.wdpro.ma.orion.ui.intro.di.OrionLandingSubComponent;
import com.disney.wdpro.ma.orion.ui.jam.di.OrionJamSubcomponent;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.di.OrionPartySelectionSubcomponent;
import com.disney.wdpro.ma.orion.ui.purchase.individual.OrionIndividualPurchaseFlowActivity;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.di.OrionReviewSelectionSubcomponent;
import com.disney.wdpro.ma.orion.ui.routing.purchase.individual.di.OrionIndividualRoutingSubcomponent;
import com.disney.wdpro.ma.orion.ui.select_time.di.OrionSelectATimeSubcomponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0015H&¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/individual/di/OrionSelectionActivitySubComponent;", "", "inject", "", "activity", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionIndividualPurchaseFlowActivity;", "getLandingSubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/intro/di/OrionLandingSubComponent$Builder;", "getPartySubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/di/OrionPartySelectionSubcomponent$Builder;", "getJamSubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/jam/di/OrionJamSubcomponent$Builder;", "getReviewSelectionSubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/di/OrionReviewSelectionSubcomponent$Builder;", "getSelectATimeSubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/select_time/di/OrionSelectATimeSubcomponent$Builder;", "getIndividualRoutingSubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/di/OrionIndividualRoutingSubcomponent$Builder;", "getDeadEndSubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/dead_end/di/OrionDeadEndSubcomponent$Builder;", "getPaymentConfirmedSubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/confirmation/di/OrionPaymentConfirmedSubcomponent$Builder;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionSelectionActivitySubComponent {
    @NotNull
    OrionDeadEndSubcomponent.Builder getDeadEndSubComponentBuilder();

    @NotNull
    OrionIndividualRoutingSubcomponent.Builder getIndividualRoutingSubComponentBuilder();

    @NotNull
    OrionJamSubcomponent.Builder getJamSubComponentBuilder();

    @NotNull
    OrionLandingSubComponent.Builder getLandingSubComponentBuilder();

    @NotNull
    OrionPartySelectionSubcomponent.Builder getPartySubComponentBuilder();

    @NotNull
    OrionPaymentConfirmedSubcomponent.Builder getPaymentConfirmedSubComponentBuilder();

    @NotNull
    OrionReviewSelectionSubcomponent.Builder getReviewSelectionSubComponentBuilder();

    @NotNull
    OrionSelectATimeSubcomponent.Builder getSelectATimeSubComponentBuilder();

    void inject(@NotNull OrionIndividualPurchaseFlowActivity activity);
}
