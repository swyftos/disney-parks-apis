package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.ui.booked_experiences.di.OrionBookedExperienceModalActivitySubcomponent;
import com.disney.wdpro.ma.orion.ui.experiences.di.OrionExperienceTimeFragmentSubComponent;
import com.disney.wdpro.ma.orion.ui.experiences.parkselector.di.OrionParkSelectorActivitySubcomponent;
import com.disney.wdpro.ma.orion.ui.hub.OrionHubActivity;
import com.disney.wdpro.ma.orion.ui.pam_party_model.di.PamPurchasedPartyModalActivitySubcomponent;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.di.PamPurchasedEntitlementModalActivitySubcomponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H&J\b\u0010\u0016\u001a\u00020\u0017H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/di/OrionHubActivitySubComponent;", "", "orionParkSelectorModalActivitySubcomponent", "Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/di/OrionParkSelectorActivitySubcomponent;", "getOrionParkSelectorModalActivitySubcomponent", "()Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/di/OrionParkSelectorActivitySubcomponent;", "orionBookedExperienceModalActivitySubcomponent", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/di/OrionBookedExperienceModalActivitySubcomponent;", "getOrionBookedExperienceModalActivitySubcomponent", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/di/OrionBookedExperienceModalActivitySubcomponent;", "pamPurchasedEntitlementModalActivitySubcomponent", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/di/PamPurchasedEntitlementModalActivitySubcomponent;", "getPamPurchasedEntitlementModalActivitySubcomponent", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/di/PamPurchasedEntitlementModalActivitySubcomponent;", "pamPurchasedPartyModalActivitySubcomponent", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/di/PamPurchasedPartyModalActivitySubcomponent;", "getPamPurchasedPartyModalActivitySubcomponent", "()Lcom/disney/wdpro/ma/orion/ui/pam_party_model/di/PamPurchasedPartyModalActivitySubcomponent;", "inject", "", "orionHubActivity", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionHubActivity;", "getExperienceTimeFragmentSubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/experiences/di/OrionExperienceTimeFragmentSubComponent$Builder;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionHubActivitySubComponent {
    @NotNull
    OrionExperienceTimeFragmentSubComponent.Builder getExperienceTimeFragmentSubComponentBuilder();

    @NotNull
    OrionBookedExperienceModalActivitySubcomponent getOrionBookedExperienceModalActivitySubcomponent();

    @NotNull
    OrionParkSelectorActivitySubcomponent getOrionParkSelectorModalActivitySubcomponent();

    @NotNull
    PamPurchasedEntitlementModalActivitySubcomponent getPamPurchasedEntitlementModalActivitySubcomponent();

    @NotNull
    PamPurchasedPartyModalActivitySubcomponent getPamPurchasedPartyModalActivitySubcomponent();

    void inject(@NotNull OrionHubActivity orionHubActivity);
}
