package com.disney.wdpro.ma.orion.ui.common.config;

import com.disney.wdpro.ma.orion.ui.confirm.config.OrionSelectionConfirmedScreenConfig;
import com.disney.wdpro.ma.orion.ui.confirmation.config.OrionOrderConfirmationScreenConfig;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.config.OrionFlexModsModifyExperienceScreenConfig;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.config.OrionFlexModsReviewDetailsScreenConfig;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.config.OrionFlexModsSelectionConfirmedScreenConfig;
import com.disney.wdpro.ma.orion.ui.jam.config.OrionJamScreenConfig;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.config.PlanningOrderConfirmationScreenConfig;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import com.disney.wdpro.ma.orion.ui.review.purchase.OrionPurchaseReviewScreenConfig;
import com.disney.wdpro.ma.orion.ui.select_time.config.OrionSelectTimeScreenConfig;
import com.disney.wdpro.ma.support.review_selection.config.MAReviewSelectionScreenConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010\u001a\u001a\u00020\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0012\u0010\u001e\u001a\u00020\u001fX¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0012\u0010\"\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0012\u0010&\u001a\u00020'X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0012\u0010*\u001a\u00020+X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006.À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/config/OrionFlowConfiguration;", "", "jamScreenConfig", "Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;", "getJamScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;", "choosePartyConfig", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "getChoosePartyConfig", "()Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "reviewSelectionScreenConfig", "Lcom/disney/wdpro/ma/support/review_selection/config/MAReviewSelectionScreenConfig;", "getReviewSelectionScreenConfig", "()Lcom/disney/wdpro/ma/support/review_selection/config/MAReviewSelectionScreenConfig;", "oneClickEnabledReviewScreenConfig", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/OrionPurchaseReviewScreenConfig;", "getOneClickEnabledReviewScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/review/purchase/OrionPurchaseReviewScreenConfig;", "selectTimeScreenConfig", "Lcom/disney/wdpro/ma/orion/ui/select_time/config/OrionSelectTimeScreenConfig;", "getSelectTimeScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/select_time/config/OrionSelectTimeScreenConfig;", "selectionConfirmedScreenConfig", "Lcom/disney/wdpro/ma/orion/ui/confirm/config/OrionSelectionConfirmedScreenConfig;", "getSelectionConfirmedScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/confirm/config/OrionSelectionConfirmedScreenConfig;", "orderConfirmedScreenConfig", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionOrderConfirmationScreenConfig;", "getOrderConfirmedScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionOrderConfirmationScreenConfig;", "pamOrderConfirmedScreenConfig", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/PlanningOrderConfirmationScreenConfig;", "getPamOrderConfirmedScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/config/PlanningOrderConfirmationScreenConfig;", "flexModsModifyExperienceScreenConfig", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceScreenConfig;", "getFlexModsModifyExperienceScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceScreenConfig;", "flexModsReviewDetailsScreenConfig", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsScreenConfig;", "getFlexModsReviewDetailsScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsScreenConfig;", "flexModsSelectionConfirmedScreenConfig", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/config/OrionFlexModsSelectionConfirmedScreenConfig;", "getFlexModsSelectionConfirmedScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/config/OrionFlexModsSelectionConfirmedScreenConfig;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionFlowConfiguration {
    @NotNull
    OrionPartyScreenConfig getChoosePartyConfig();

    @NotNull
    OrionFlexModsModifyExperienceScreenConfig getFlexModsModifyExperienceScreenConfig();

    @NotNull
    OrionFlexModsReviewDetailsScreenConfig getFlexModsReviewDetailsScreenConfig();

    @NotNull
    OrionFlexModsSelectionConfirmedScreenConfig getFlexModsSelectionConfirmedScreenConfig();

    @NotNull
    OrionJamScreenConfig getJamScreenConfig();

    @NotNull
    OrionPurchaseReviewScreenConfig getOneClickEnabledReviewScreenConfig();

    @NotNull
    OrionOrderConfirmationScreenConfig getOrderConfirmedScreenConfig();

    @NotNull
    PlanningOrderConfirmationScreenConfig getPamOrderConfirmedScreenConfig();

    @NotNull
    MAReviewSelectionScreenConfig getReviewSelectionScreenConfig();

    @NotNull
    OrionSelectTimeScreenConfig getSelectTimeScreenConfig();

    @NotNull
    OrionSelectionConfirmedScreenConfig getSelectionConfirmedScreenConfig();
}
