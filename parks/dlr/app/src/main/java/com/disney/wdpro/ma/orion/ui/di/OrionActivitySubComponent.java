package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.ui.before_we_get_started.di.OrionPamBWGSRouterActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.booking.flex.di.OrionFlexBookingActivityModule;
import com.disney.wdpro.ma.orion.ui.booking.flex.di.OrionFlexBookingActivitySubcomponent;
import com.disney.wdpro.ma.orion.ui.confirmation.di.OrionPaymenConfirmationActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.di.OrionGeniePlusV2PaymentConfirmationActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.di.OrionFlexModsActivityModule;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.di.OrionFlexModsActivitySubcomponent;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.activity.OrionFlexModsChangePartyActivityModule;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.activity.OrionFlexModsChangePartyActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.di.OrionFlexModsReviewAndConfirmActivityModule;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.di.OrionFlexModsReviewAndConfirmActivitySubcomponent;
import com.disney.wdpro.ma.orion.ui.hub.di.OrionHubModule;
import com.disney.wdpro.ma.orion.ui.legal.di.OrionLegalDetailsActivitySubcomponent;
import com.disney.wdpro.ma.orion.ui.legal.v2.di.OrionLegalDetailsModalV2ActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.legal.v2.di.OrionLegalDetailsModalV2Module;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.di.OrionPamPaymentConfirmationActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.pam.jam.di.OrionPamJamPurchaseActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.di.OrionPamPaymentsActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.party.cancel.di.activity.OrionCancelPartyActivityModule;
import com.disney.wdpro.ma.orion.ui.party.cancel.di.activity.OrionCancelPartyActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.party.change.di.activity.OrionChangePartyActivityModule;
import com.disney.wdpro.ma.orion.ui.party.change.di.activity.OrionChangePartyActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.payments_modal.di.OrionPaymentsActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.payments_modal.v2.OrionV2PaymentsActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseActivityModule;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseActivitySubcomponent;
import com.disney.wdpro.ma.orion.ui.purchase.individual.di.OrionSelectionActivityModule;
import com.disney.wdpro.ma.orion.ui.purchase.individual.di.OrionSelectionActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.di.OrionTermsAndConditionsActivitySubComponent;
import com.disney.wdpro.ma.orion.ui.tipboard.di.OrionTipBoardActivityModule;
import com.disney.wdpro.ma.orion.ui.tipboard.di.OrionTipBoardActivitySubcomponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0015H&J\b\u0010\u0016\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\u0019H&J\b\u0010\u001a\u001a\u00020\u001bH&J\b\u0010\u001c\u001a\u00020\u001dH&J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H&J\u0018\u0010\u001e\u001a\u00020\"2\u0006\u0010 \u001a\u00020#2\u0006\u0010$\u001a\u00020!H&J\u0010\u0010\u001e\u001a\u00020%2\u0006\u0010 \u001a\u00020&H&J\u0010\u0010\u001e\u001a\u00020'2\u0006\u0010 \u001a\u00020(H&J\u0010\u0010\u001e\u001a\u00020)2\u0006\u0010 \u001a\u00020*H&J\u0010\u0010\u001e\u001a\u00020+2\u0006\u0010 \u001a\u00020,H&J\u0010\u0010\u001e\u001a\u00020-2\u0006\u0010 \u001a\u00020.H&J\u0010\u0010\u001e\u001a\u00020/2\u0006\u0010 \u001a\u000200H&J\u0010\u0010\u001e\u001a\u0002012\u0006\u0010 \u001a\u000202H&J\u0010\u0010\u001e\u001a\u0002032\u0006\u0010 \u001a\u000204H&J\u0010\u0010\u001e\u001a\u0002052\u0006\u0010 \u001a\u000206H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u00067À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/di/OrionActivitySubComponent;", "", "legalDetailsActivitySubcomponent", "Lcom/disney/wdpro/ma/orion/ui/legal/di/OrionLegalDetailsActivitySubcomponent;", "getLegalDetailsActivitySubcomponent", "()Lcom/disney/wdpro/ma/orion/ui/legal/di/OrionLegalDetailsActivitySubcomponent;", "orionPaymentsActivitySubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/di/OrionPaymentsActivitySubComponent$Builder;", "getOrionPaymentsActivitySubComponentBuilder", "()Lcom/disney/wdpro/ma/orion/ui/payments_modal/di/OrionPaymentsActivitySubComponent$Builder;", "orionPamPaymentsActivitySubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/di/OrionPamPaymentsActivitySubComponent$Builder;", "getOrionPamPaymentsActivitySubComponentBuilder", "()Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/di/OrionPamPaymentsActivitySubComponent$Builder;", "orionV2PaymentsActivitySubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2PaymentsActivitySubComponent$Builder;", "getOrionV2PaymentsActivitySubComponentBuilder", "()Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2PaymentsActivitySubComponent$Builder;", "getConfirmationActivitySubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/confirmation/di/OrionPaymenConfirmationActivitySubComponent$Builder;", "getGeniePlusV2ConfirmationActivitySubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/confirmation/v2/di/OrionGeniePlusV2PaymentConfirmationActivitySubComponent$Builder;", "getTermsAndConditionsActivitySubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/terms_and_condition/di/OrionTermsAndConditionsActivitySubComponent$Builder;", "getPamConfirmationActivitySubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/di/OrionPamPaymentConfirmationActivitySubComponent$Builder;", "getPamJamPurchaseActivitySubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/di/OrionPamJamPurchaseActivitySubComponent$Builder;", "getPamBWGSRouterActivitySubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/before_we_get_started/di/OrionPamBWGSRouterActivitySubComponent$Builder;", "plus", "Lcom/disney/wdpro/ma/orion/ui/di/OrionHubActivitySubComponent;", "module", "Lcom/disney/wdpro/ma/orion/ui/hub/di/OrionHubModule;", "Lcom/disney/wdpro/ma/orion/ui/tipboard/di/OrionTipBoardActivitySubcomponent;", "Lcom/disney/wdpro/ma/orion/ui/tipboard/di/OrionTipBoardActivityModule;", "hubModule", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/di/OrionSelectionActivitySubComponent;", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/di/OrionSelectionActivityModule;", "Lcom/disney/wdpro/ma/orion/ui/booking/flex/di/OrionFlexBookingActivitySubcomponent;", "Lcom/disney/wdpro/ma/orion/ui/booking/flex/di/OrionFlexBookingActivityModule;", "Lcom/disney/wdpro/ma/orion/ui/party/change/di/activity/OrionChangePartyActivitySubComponent;", "Lcom/disney/wdpro/ma/orion/ui/party/change/di/activity/OrionChangePartyActivityModule;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/di/activity/OrionCancelPartyActivitySubComponent;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/di/activity/OrionCancelPartyActivityModule;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/di/OrionFlexModsActivitySubcomponent;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/di/OrionFlexModsActivityModule;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/di/OrionFlexModsReviewAndConfirmActivitySubcomponent;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/di/OrionFlexModsReviewAndConfirmActivityModule;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/di/activity/OrionFlexModsChangePartyActivitySubComponent;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/di/activity/OrionFlexModsChangePartyActivityModule;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/di/OrionGeniePlusV2PurchaseActivitySubcomponent;", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/di/OrionGeniePlusV2PurchaseActivityModule;", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/di/OrionLegalDetailsModalV2ActivitySubComponent;", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/di/OrionLegalDetailsModalV2Module;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionActivitySubComponent {
    @NotNull
    OrionPaymenConfirmationActivitySubComponent.Builder getConfirmationActivitySubcomponentBuilder();

    @NotNull
    OrionGeniePlusV2PaymentConfirmationActivitySubComponent.Builder getGeniePlusV2ConfirmationActivitySubcomponentBuilder();

    @NotNull
    OrionLegalDetailsActivitySubcomponent getLegalDetailsActivitySubcomponent();

    @NotNull
    OrionPamPaymentsActivitySubComponent.Builder getOrionPamPaymentsActivitySubComponentBuilder();

    @NotNull
    OrionPaymentsActivitySubComponent.Builder getOrionPaymentsActivitySubComponentBuilder();

    @NotNull
    OrionV2PaymentsActivitySubComponent.Builder getOrionV2PaymentsActivitySubComponentBuilder();

    @NotNull
    OrionPamBWGSRouterActivitySubComponent.Builder getPamBWGSRouterActivitySubComponentBuilder();

    @NotNull
    OrionPamPaymentConfirmationActivitySubComponent.Builder getPamConfirmationActivitySubcomponentBuilder();

    @NotNull
    OrionPamJamPurchaseActivitySubComponent.Builder getPamJamPurchaseActivitySubcomponentBuilder();

    @NotNull
    OrionTermsAndConditionsActivitySubComponent.Builder getTermsAndConditionsActivitySubcomponentBuilder();

    @NotNull
    OrionFlexBookingActivitySubcomponent plus(@NotNull OrionFlexBookingActivityModule module);

    @NotNull
    OrionHubActivitySubComponent plus(@NotNull OrionHubModule module);

    @NotNull
    OrionFlexModsActivitySubcomponent plus(@NotNull OrionFlexModsActivityModule module);

    @NotNull
    OrionFlexModsChangePartyActivitySubComponent plus(@NotNull OrionFlexModsChangePartyActivityModule module);

    @NotNull
    OrionFlexModsReviewAndConfirmActivitySubcomponent plus(@NotNull OrionFlexModsReviewAndConfirmActivityModule module);

    @NotNull
    OrionLegalDetailsModalV2ActivitySubComponent plus(@NotNull OrionLegalDetailsModalV2Module module);

    @NotNull
    OrionCancelPartyActivitySubComponent plus(@NotNull OrionCancelPartyActivityModule module);

    @NotNull
    OrionChangePartyActivitySubComponent plus(@NotNull OrionChangePartyActivityModule module);

    @NotNull
    OrionGeniePlusV2PurchaseActivitySubcomponent plus(@NotNull OrionGeniePlusV2PurchaseActivityModule module);

    @NotNull
    OrionSelectionActivitySubComponent plus(@NotNull OrionSelectionActivityModule module);

    @NotNull
    OrionTipBoardActivitySubcomponent plus(@NotNull OrionTipBoardActivityModule module, @NotNull OrionHubModule hubModule);
}
