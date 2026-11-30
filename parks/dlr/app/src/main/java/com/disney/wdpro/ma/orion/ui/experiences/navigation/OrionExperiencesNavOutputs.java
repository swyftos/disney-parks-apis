package com.disney.wdpro.ma.orion.ui.experiences.navigation;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexBookingCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexBookingDetailCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexCancelCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexModifyPlanCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.IndividualLightningLaneDetailCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.IndividualLightningLanePurchaseCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueDetailCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueJoinAnotherCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueLeaveQueueCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueRedeemCTAData;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.pam.half_stack.config.PamHalfStackData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.OrderDetails;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0012H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0014H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0016H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0018H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u001aH&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u001cH&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u001eH&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000bH&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\"H&J>\u0010#\u001a\u00020\u00032\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010&H&J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020+H&J\u0018\u0010,\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0012H&J\u0010\u0010/\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u000200H&J\u0010\u00101\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u000202H&J\u0010\u00103\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u000204H&J\u0010\u00105\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u000204H&J\u001e\u00106\u001a\u00020\u00032\f\u00107\u001a\b\u0012\u0004\u0012\u0002080%2\u0006\u00109\u001a\u00020:H&J\b\u0010;\u001a\u00020\u0003H&J\b\u0010<\u001a\u00020\u0003H&J\b\u0010=\u001a\u00020\u0003H&¨\u0006>À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/OrionExperiencesNavOutputs;", "", "navigateToGeniePurchase", "", "data", "Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/NavigateToGeniePurchaseData;", "navigateToExperienceDetails", "Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/NavigateToExperienceDetailsData;", "navigateToFlexExperienceDetails", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingDetailCTAData;", "navigateToILLExperienceDetails", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLaneDetailCTAData;", "navigateToVirtualQueue", "vq", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;", "navigateToStandByDetails", "Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/NavigateToStandByDetailsData;", "navigateToILLPurchaseFlow", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLanePurchaseCTAData;", "navigateToFlexBookingFlow", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingCTAData;", "navigateToFlexModFlow", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexModifyPlanCTAData;", "navigateToFlexCancelFlow", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexCancelCTAData;", "navigateToVQDetailFlow", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueDetailCTAData;", "navigateToVQLeaveFlow", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueLeaveQueueCTAData;", "navigateToVQRedeemFlow", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueRedeemCTAData;", "navigateToFlexRedeemFlow", "navigateToIllRedeemFlow", "navigateToVQJoinAnotherFlow", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueJoinAnotherCTAData;", "navigateToPamPurchaseAll", OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, "", "", OrionDeepLinkConstants.DATE_TO_SELECT_KEY, "parkId", OrionDeepLinkConstants.EXPERIENCE_ID_KEY, "showHalfStackPam", "Lcom/disney/wdpro/ma/orion/ui/pam/half_stack/config/PamHalfStackData;", "navigateToPamPurchaseSinglePassFlow", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$PurchasePass;", "analyticsData", "navigateToPamExperiencesSelection", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$RollingExperienceSelection;", "navigateToModifyBundleExperience", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifyBundleExperience;", "navigateToPamModifyPassFlow", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks$Links$Pam$ModifySinglePass;", "navigateToModifySinglePass", "navigateToJamPurchase", "modifiableOrders", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/OrderDetails;", "modifyState", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", "navigateToHub", "navigateToPamPurchasePricing", "navigateToMyPlans", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionExperiencesNavOutputs {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void navigateToPamPurchaseAll$default(OrionExperiencesNavOutputs orionExperiencesNavOutputs, List list, String str, String str2, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateToPamPurchaseAll");
        }
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        orionExperiencesNavOutputs.navigateToPamPurchaseAll(list, str, str2, str3);
    }

    void navigateToExperienceDetails(@NotNull NavigateToExperienceDetailsData data);

    void navigateToFlexBookingFlow(@NotNull FlexBookingCTAData data);

    void navigateToFlexCancelFlow(@NotNull FlexCancelCTAData data);

    void navigateToFlexExperienceDetails(@NotNull FlexBookingDetailCTAData data);

    void navigateToFlexModFlow(@NotNull FlexModifyPlanCTAData data);

    void navigateToFlexRedeemFlow(@NotNull FlexBookingDetailCTAData data);

    void navigateToGeniePurchase(@NotNull NavigateToGeniePurchaseData data);

    void navigateToHub();

    void navigateToILLExperienceDetails(@NotNull IndividualLightningLaneDetailCTAData data);

    void navigateToILLPurchaseFlow(@NotNull IndividualLightningLanePurchaseCTAData data);

    void navigateToIllRedeemFlow(@NotNull IndividualLightningLaneDetailCTAData data);

    void navigateToJamPurchase(@NotNull List<OrderDetails> modifiableOrders, @NotNull ModifyState modifyState);

    void navigateToModifyBundleExperience(@NotNull OrionInternalDeepLinks.Links.Pam.ModifyBundleExperience data);

    void navigateToModifySinglePass(@NotNull OrionInternalDeepLinks.Links.Pam.ModifySinglePass data);

    void navigateToMyPlans();

    void navigateToPamExperiencesSelection(@NotNull OrionInternalDeepLinks.Links.Pam.RollingExperienceSelection data);

    void navigateToPamModifyPassFlow(@NotNull OrionInternalDeepLinks.Links.Pam.ModifySinglePass data);

    void navigateToPamPurchaseAll(@Nullable List<String> onboardedGuestIds, @Nullable String dateToSelect, @Nullable String parkId, @Nullable String experienceId);

    void navigateToPamPurchasePricing();

    void navigateToPamPurchaseSinglePassFlow(@NotNull OrionInternalDeepLinks.Links.Pam.PurchasePass data, @NotNull IndividualLightningLanePurchaseCTAData analyticsData);

    void navigateToStandByDetails(@NotNull NavigateToStandByDetailsData data);

    void navigateToVQDetailFlow(@NotNull VirtualQueueDetailCTAData data);

    void navigateToVQJoinAnotherFlow(@NotNull VirtualQueueJoinAnotherCTAData data);

    void navigateToVQLeaveFlow(@NotNull VirtualQueueLeaveQueueCTAData data);

    void navigateToVQRedeemFlow(@NotNull VirtualQueueRedeemCTAData data);

    void navigateToVirtualQueue(@NotNull OrionVirtualQueue vq);

    void showHalfStackPam(@NotNull PamHalfStackData data);
}
