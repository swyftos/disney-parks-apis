package com.disney.wdpro.ma.orion.ui.booked_experiences;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperiences;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.OrderDetails;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityResultCallback;", "", "orionExperiencesNavOutputs", "Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/OrionExperiencesNavOutputs;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/OrionExperiencesNavOutputs;)V", "invoke", "", "action", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalActivityCTAAction;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionBookedExperienceModalActivityResultCallback {
    public static final int $stable = 8;

    @NotNull
    private final OrionExperiencesNavOutputs orionExperiencesNavOutputs;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionExperiences.FlexSelectionNavigationState.values().length];
            try {
                iArr[OrionExperiences.FlexSelectionNavigationState.LEGACY_FLEX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionExperiences.FlexSelectionNavigationState.PAM_BOOKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public OrionBookedExperienceModalActivityResultCallback(@NotNull OrionExperiencesNavOutputs orionExperiencesNavOutputs) {
        Intrinsics.checkNotNullParameter(orionExperiencesNavOutputs, "orionExperiencesNavOutputs");
        this.orionExperiencesNavOutputs = orionExperiencesNavOutputs;
    }

    public final void invoke(@NotNull OrionBookedExperienceModalActivityCTAAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.areEqual(action, OrionBookedExperienceModalActivityCTAAction.SwitchToMyDayTab.INSTANCE)) {
            this.orionExperiencesNavOutputs.navigateToMyPlans();
            return;
        }
        if (action instanceof OrionBookedExperienceModalActivityCTAAction.NavigateToFlexBookingFlow) {
            OrionBookedExperienceModalActivityCTAAction.NavigateToFlexBookingFlow navigateToFlexBookingFlow = (OrionBookedExperienceModalActivityCTAAction.NavigateToFlexBookingFlow) action;
            if (!navigateToFlexBookingFlow.getData().isWDW() || navigateToFlexBookingFlow.getData().getFlexSelectionNavigation() == null) {
                this.orionExperiencesNavOutputs.navigateToFlexBookingFlow(navigateToFlexBookingFlow.getData());
                return;
            }
            int i = WhenMappings.$EnumSwitchMapping$0[navigateToFlexBookingFlow.getData().getFlexSelectionNavigation().ordinal()];
            if (i == 1) {
                this.orionExperiencesNavOutputs.navigateToFlexBookingFlow(navigateToFlexBookingFlow.getData());
                return;
            } else if (i != 2) {
                Objects.toString(navigateToFlexBookingFlow.getData().getFlexSelectionNavigation());
                return;
            } else {
                this.orionExperiencesNavOutputs.navigateToPamExperiencesSelection(navigateToFlexBookingFlow.getData().getPamRollingData());
                return;
            }
        }
        if (action instanceof OrionBookedExperienceModalActivityCTAAction.NavigateToFlexModFlow) {
            OrionBookedExperienceModalActivityCTAAction.NavigateToFlexModFlow navigateToFlexModFlow = (OrionBookedExperienceModalActivityCTAAction.NavigateToFlexModFlow) action;
            if (!navigateToFlexModFlow.getData().isWDW() || navigateToFlexModFlow.getData().getFlexSelectionNavigation() == null) {
                this.orionExperiencesNavOutputs.navigateToFlexModFlow(navigateToFlexModFlow.getData());
                return;
            }
            int i2 = WhenMappings.$EnumSwitchMapping$0[navigateToFlexModFlow.getData().getFlexSelectionNavigation().ordinal()];
            if (i2 == 1) {
                this.orionExperiencesNavOutputs.navigateToFlexModFlow(navigateToFlexModFlow.getData());
                return;
            } else if (i2 != 2) {
                Objects.toString(navigateToFlexModFlow.getData().getFlexSelectionNavigation());
                return;
            } else {
                this.orionExperiencesNavOutputs.navigateToModifyBundleExperience(navigateToFlexModFlow.getData().getPamModifyExperienceData());
                return;
            }
        }
        if (action instanceof OrionBookedExperienceModalActivityCTAAction.NavigateToILLModFlow) {
            OrionBookedExperienceModalActivityCTAAction.NavigateToILLModFlow navigateToILLModFlow = (OrionBookedExperienceModalActivityCTAAction.NavigateToILLModFlow) action;
            List<OrderDetails> modifiableOrders = navigateToILLModFlow.getData().getModifiableOrders();
            if (modifiableOrders.size() > 1) {
                this.orionExperiencesNavOutputs.navigateToJamPurchase(modifiableOrders, ModifyState.SINGLE_PASS);
                return;
            }
            OrderDetails orderDetails = (OrderDetails) CollectionsKt.firstOrNull(modifiableOrders);
            if (orderDetails != null) {
                OrionExperiencesNavOutputs orionExperiencesNavOutputs = this.orionExperiencesNavOutputs;
                String orderId = orderDetails.getOrderId();
                if (orderId == null) {
                    orderId = "";
                }
                String orderItemId = orderDetails.getOrderItemId();
                orionExperiencesNavOutputs.navigateToModifySinglePass(new OrionInternalDeepLinks.Links.Pam.ModifySinglePass(orderId, orderItemId != null ? orderItemId : "", navigateToILLModFlow.getData().getFacilityInfo().getId(), navigateToILLModFlow.getData().getSelectedDate(), null, 16, null));
                return;
            }
            return;
        }
        if (action instanceof OrionBookedExperienceModalActivityCTAAction.NavigateToILLPurchaseFlow) {
            OrionBookedExperienceModalActivityCTAAction.NavigateToILLPurchaseFlow navigateToILLPurchaseFlow = (OrionBookedExperienceModalActivityCTAAction.NavigateToILLPurchaseFlow) action;
            if (!navigateToILLPurchaseFlow.getData().isWDW() || navigateToILLPurchaseFlow.getData().getFlexSelectionNavigation() == null) {
                this.orionExperiencesNavOutputs.navigateToILLPurchaseFlow(navigateToILLPurchaseFlow.getData());
                return;
            }
            if (WhenMappings.$EnumSwitchMapping$0[navigateToILLPurchaseFlow.getData().getFlexSelectionNavigation().ordinal()] == 1) {
                this.orionExperiencesNavOutputs.navigateToILLPurchaseFlow(navigateToILLPurchaseFlow.getData());
                return;
            } else {
                this.orionExperiencesNavOutputs.navigateToPamPurchaseSinglePassFlow(navigateToILLPurchaseFlow.getData().getPamLLData(), navigateToILLPurchaseFlow.getData());
                return;
            }
        }
        if (action instanceof OrionBookedExperienceModalActivityCTAAction.NavigateToFlexDetail) {
            this.orionExperiencesNavOutputs.navigateToFlexExperienceDetails(((OrionBookedExperienceModalActivityCTAAction.NavigateToFlexDetail) action).getData());
            return;
        }
        if (action instanceof OrionBookedExperienceModalActivityCTAAction.NavigateToILLDetail) {
            this.orionExperiencesNavOutputs.navigateToILLExperienceDetails(((OrionBookedExperienceModalActivityCTAAction.NavigateToILLDetail) action).getData());
            return;
        }
        if (action instanceof OrionBookedExperienceModalActivityCTAAction.NavigateToFlexCancel) {
            this.orionExperiencesNavOutputs.navigateToFlexCancelFlow(((OrionBookedExperienceModalActivityCTAAction.NavigateToFlexCancel) action).getData());
            return;
        }
        if (action instanceof OrionBookedExperienceModalActivityCTAAction.NavigateToVQDetail) {
            this.orionExperiencesNavOutputs.navigateToVQDetailFlow(((OrionBookedExperienceModalActivityCTAAction.NavigateToVQDetail) action).getData());
            return;
        }
        if (action instanceof OrionBookedExperienceModalActivityCTAAction.NavigateToVQLeave) {
            this.orionExperiencesNavOutputs.navigateToVQLeaveFlow(((OrionBookedExperienceModalActivityCTAAction.NavigateToVQLeave) action).getData());
            return;
        }
        if (action instanceof OrionBookedExperienceModalActivityCTAAction.NavigateToVQJoinAnother) {
            this.orionExperiencesNavOutputs.navigateToVQJoinAnotherFlow(((OrionBookedExperienceModalActivityCTAAction.NavigateToVQJoinAnother) action).getData());
            return;
        }
        if (action instanceof OrionBookedExperienceModalActivityCTAAction.NavigateToVQRedeem) {
            this.orionExperiencesNavOutputs.navigateToVQRedeemFlow(((OrionBookedExperienceModalActivityCTAAction.NavigateToVQRedeem) action).getData());
        } else if (action instanceof OrionBookedExperienceModalActivityCTAAction.NavigateToFlexRedeem) {
            this.orionExperiencesNavOutputs.navigateToFlexRedeemFlow(((OrionBookedExperienceModalActivityCTAAction.NavigateToFlexRedeem) action).getData());
        } else {
            if (!(action instanceof OrionBookedExperienceModalActivityCTAAction.NavigateToILLRedeem)) {
                throw new NoWhenBranchMatchedException();
            }
            this.orionExperiencesNavOutputs.navigateToIllRedeemFlow(((OrionBookedExperienceModalActivityCTAAction.NavigateToILLRedeem) action).getData());
        }
    }
}
