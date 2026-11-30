package com.disney.wdpro.ma.orion.ui.navigation.flex.booking;

import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.confirm.OrionSelectionConfirmedFragment;
import com.disney.wdpro.ma.orion.ui.confirm.config.OrionSelectionConfirmedNavData;
import com.disney.wdpro.ma.orion.ui.jam.OrionJAMFragment;
import com.disney.wdpro.ma.orion.ui.jam.config.OrionJamNavData;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.flex.booking.states.OrionFlexReviewSelectionBookingFragmentState;
import com.disney.wdpro.ma.orion.ui.navigation.flex.booking.states.OrionFlexRoutingFragmentState;
import com.disney.wdpro.ma.orion.ui.navigation.flex.booking.states.OrionFlexSelectionConfirmedFragmentState;
import com.disney.wdpro.ma.orion.ui.navigation.states.OrionJamFragmentNavigationState;
import com.disney.wdpro.ma.orion.ui.navigation.states.OrionPartySelectionFragmentState;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.navigation.OrionPartySelectionNavData;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.OrionPartySelectionFragment;
import com.disney.wdpro.ma.orion.ui.review.flex.booking.OrionFlexReviewBookingFragment;
import com.disney.wdpro.ma.orion.ui.review.flex.booking.config.OrionFlexReviewBookingNavData;
import com.disney.wdpro.ma.orion.ui.routing.flex.booking.OrionFlexBookingRoutingFragment;
import com.disney.wdpro.ma.support.navigation.MANavigationDirection;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import com.disney.wdpro.ma.support.navigation.MANavigationState;
import com.disney.wdpro.ma.support.navigation.MANavigationStateMachine;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001j\u0002`\u0005B-\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\tj\u0002`\n¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u001aH\u0016J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0003H\u0016R$\u0010\r\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\u0004\u0012\u00020\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R&\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00140\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationStateMachineImpl;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionScreenActionModifier;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationStateMachine;", "listener", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine$MANavigationListener;", "path", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationFlow;", "<init>", "(Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine$MANavigationListener;Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;)V", "classToScreenTypeMap", "", "Ljava/lang/Class;", "getClassToScreenTypeMap", "()Ljava/util/Map;", "navigationPath", "", "Lcom/disney/wdpro/ma/support/navigation/MANavigationDirection;", "getNavigationPath", "()Ljava/util/Set;", "reduceAction", "action", "actionModifiers", "", "transformActionToState", "Lcom/disney/wdpro/ma/support/navigation/MANavigationState;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexBookingNavigationStateMachineImpl extends MANavigationStateMachine<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction, OrionScreenActionModifier> {
    public static final int $stable = 8;

    @NotNull
    private final Map<Class<?>, OrionNavigationScreenType> classToScreenTypeMap;

    @NotNull
    private final Set<MANavigationDirection<OrionNavigationScreenType, OrionNavigationScreenType>> navigationPath;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrionFlexBookingNavigationStateMachineImpl(@NotNull MANavigationStateMachine.MANavigationListener<OrionNavigationScreenType> mANavigationListener, @NotNull MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction> mANavigationFlow) {
        super(mANavigationListener);
        Intrinsics.checkNotNullParameter(mANavigationListener, "listener");
        Intrinsics.checkNotNullParameter(mANavigationFlow, "path");
        this.classToScreenTypeMap = MapsKt.mapOf(new Pair[]{TuplesKt.to(OrionPartySelectionFragment.class, OrionNavigationScreenType.CHOOSE_PARTY), TuplesKt.to(OrionFlexReviewBookingFragment.class, OrionNavigationScreenType.REVIEW_SELECTION), TuplesKt.to(OrionSelectionConfirmedFragment.class, OrionNavigationScreenType.SELECTION_CONFIRMED), TuplesKt.to(OrionJAMFragment.class, OrionNavigationScreenType.JAM), TuplesKt.to(OrionFlexBookingRoutingFragment.class, OrionNavigationScreenType.FLEX_ROUTING)});
        this.navigationPath = mANavigationFlow.getPath();
    }

    @NotNull
    public Map<Class<?>, OrionNavigationScreenType> getClassToScreenTypeMap() {
        return this.classToScreenTypeMap;
    }

    @NotNull
    public Set<MANavigationDirection<OrionNavigationScreenType, OrionNavigationScreenType>> getNavigationPath() {
        return this.navigationPath;
    }

    @NotNull
    public OrionFlexBookingNavigationScreenAction reduceAction(@NotNull OrionFlexBookingNavigationScreenAction action, @NotNull List<? extends OrionScreenActionModifier> actionModifiers) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(actionModifiers, "actionModifiers");
        return action;
    }

    public /* bridge */ /* synthetic */ Object reduceAction(Object obj, List list) {
        return reduceAction((OrionFlexBookingNavigationScreenAction) obj, (List<? extends OrionScreenActionModifier>) list);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public MANavigationState<OrionNavigationScreenType> transformActionToState(@NotNull OrionFlexBookingNavigationScreenAction action) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof OrionFlexBookingNavigationScreenAction.RoutingAction) {
            OrionFlexBookingNavigationScreenAction.RoutingAction routingAction = (OrionFlexBookingNavigationScreenAction.RoutingAction) action;
            return new OrionFlexRoutingFragmentState(new OrionFlexBookingRoutingFragment.Companion.OrionFlexBookingRoutingFragmentNavData(routingAction.getCompletionDeepLink(), routingAction.getGeniePlusCompletionDeepLink(), routingAction.getFacilityInfo(), routingAction.getOnboardedIds(), OrionProductType.FLEX, routingAction.getAvailTime(), routingAction.getHasSeenIntro(), routingAction.getShowCloseOnGeniePurchaseFlow()));
        }
        if (action instanceof OrionFlexBookingNavigationScreenAction.ConflictsEncounteredAction) {
            OrionFlexBookingNavigationScreenAction.ConflictsEncounteredAction conflictsEncounteredAction = (OrionFlexBookingNavigationScreenAction.ConflictsEncounteredAction) action;
            return new OrionJamFragmentNavigationState(new OrionJAMFragment.OrionJamConfig(conflictsEncounteredAction.getNextAction(), new OrionJamNavData(conflictsEncounteredAction.getPageDetailName(), conflictsEncounteredAction.getOrionFacilityInfo(), conflictsEncounteredAction.getProductId(), conflictsEncounteredAction.getOriginalPartyMembers(), conflictsEncounteredAction.getParkName(), conflictsEncounteredAction.getBookingWindow(), false, conflictsEncounteredAction.getProductType()), conflictsEncounteredAction.getCompletionDeepLink()));
        }
        if (action instanceof OrionFlexBookingNavigationScreenAction.PartySelectedAction) {
            OrionFlexBookingNavigationScreenAction.PartySelectedAction partySelectedAction = (OrionFlexBookingNavigationScreenAction.PartySelectedAction) action;
            return new OrionFlexReviewSelectionBookingFragmentState(new OrionFlexReviewBookingNavData(partySelectedAction.getActiveGuestId(), partySelectedAction.getEligibleGuests(), partySelectedAction.getIneligibleGuests(), partySelectedAction.getFacilityInfo(), partySelectedAction.getAvailTime(), partySelectedAction.getParkId(), partySelectedAction.getParkName(), partySelectedAction.getAttractionName(), partySelectedAction.getProductType(), partySelectedAction.getCompletionDeepLink(), partySelectedAction.getGeniePlusCompletionDeepLink(), partySelectedAction.isOnboarded()));
        }
        if (action instanceof OrionFlexBookingNavigationScreenAction.OfferBookedAction) {
            getNavigationHistory().clear();
            OrionFlexBookingNavigationScreenAction.OfferBookedAction offerBookedAction = (OrionFlexBookingNavigationScreenAction.OfferBookedAction) action;
            return new OrionFlexSelectionConfirmedFragmentState(new OrionSelectionConfirmedNavData(offerBookedAction.getFacilityInfo(), offerBookedAction.getAttractionName(), offerBookedAction.getParkName(), offerBookedAction.getValidOn(), offerBookedAction.getStartTime(), offerBookedAction.getEndTime(), offerBookedAction.getEligibleGuests(), offerBookedAction.getConfirmationNumber(), offerBookedAction.getParkId(), offerBookedAction.isOnboarded(), offerBookedAction.getCompletionDeepLink()));
        }
        if (action instanceof OrionFlexBookingNavigationScreenAction.NotOnboardedAction) {
            OrionFlexBookingNavigationScreenAction.NotOnboardedAction notOnboardedAction = (OrionFlexBookingNavigationScreenAction.NotOnboardedAction) action;
            return new OrionPartySelectionFragmentState(new OrionPartySelectionNavData(notOnboardedAction.getFacilityInfo(), notOnboardedAction.getProductType(), notOnboardedAction.getProductId(), notOnboardedAction.getAvailTime(), notOnboardedAction.getCompletionDeepLink(), notOnboardedAction.getGeniePlusCompletionDeepLink(), notOnboardedAction.getShowCloseOnGeniePurchaseFlow(), notOnboardedAction.getHasSeenIntro(), false, null), false, 2, null);
        }
        if (!(action instanceof OrionFlexBookingNavigationScreenAction.GuestReadyToReview)) {
            throw new NoWhenBranchMatchedException();
        }
        OrionFlexBookingNavigationScreenAction.GuestReadyToReview guestReadyToReview = (OrionFlexBookingNavigationScreenAction.GuestReadyToReview) action;
        String activeGuestId = guestReadyToReview.getActiveGuestId();
        if (activeGuestId == null) {
            activeGuestId = "";
        }
        Set<OrionGuestModel> eligibleParty = guestReadyToReview.getEligibleParty();
        if (eligibleParty == null) {
            eligibleParty = SetsKt.emptySet();
        }
        Set<OrionGuestModel> ineligibleParty = guestReadyToReview.getIneligibleParty();
        if (ineligibleParty == null) {
            ineligibleParty = SetsKt.emptySet();
        }
        OrionFacilityInfo facilityInfo = guestReadyToReview.getFacilityInfo();
        if (facilityInfo == null) {
            facilityInfo = new OrionFacilityInfo("", "", null, 4, null);
        }
        LocalTime availTime = guestReadyToReview.getAvailTime();
        if (availTime == null) {
            availTime = LocalTime.now();
        }
        Intrinsics.checkNotNull(availTime);
        String parkId = guestReadyToReview.getParkId();
        if (parkId == null) {
            parkId = "";
        }
        String parkName = guestReadyToReview.getParkName();
        if (parkName == null) {
            parkName = "";
        }
        String attractionName = guestReadyToReview.getAttractionName();
        return new OrionFlexReviewSelectionBookingFragmentState(new OrionFlexReviewBookingNavData(activeGuestId, eligibleParty, ineligibleParty, facilityInfo, availTime, parkId, parkName, attractionName != null ? attractionName : "", guestReadyToReview.getProductType(), guestReadyToReview.getCompletionDeeplink(), guestReadyToReview.getGeniePlusCompletionDeepLink(), guestReadyToReview.isOnboarded()));
    }
}
