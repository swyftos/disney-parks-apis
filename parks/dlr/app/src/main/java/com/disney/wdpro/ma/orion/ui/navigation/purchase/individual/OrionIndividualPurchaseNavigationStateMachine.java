package com.disney.wdpro.ma.orion.ui.navigation.purchase.individual;

import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.dead_end.OrionDeadEndFragment;
import com.disney.wdpro.ma.orion.ui.dead_end.OrionDeadEndNavData;
import com.disney.wdpro.ma.orion.ui.intro.OrionSelectionIntroFragment;
import com.disney.wdpro.ma.orion.ui.intro.config.OrionSelectionIntroNavData;
import com.disney.wdpro.ma.orion.ui.jam.OrionJAMFragment;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.states.OrionDeadEndFragmentState;
import com.disney.wdpro.ma.orion.ui.navigation.states.OrionIndividualRoutingFragmentState;
import com.disney.wdpro.ma.orion.ui.navigation.states.OrionIntroFragmentState;
import com.disney.wdpro.ma.orion.ui.navigation.states.OrionJamFragmentNavigationState;
import com.disney.wdpro.ma.orion.ui.navigation.states.OrionPartySelectionFragmentState;
import com.disney.wdpro.ma.orion.ui.navigation.states.OrionReviewSelectionFragmentState;
import com.disney.wdpro.ma.orion.ui.navigation.states.OrionSelectATimeFragmentState;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.OrionPamPaymentConfirmedFragment;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.navigation.OrionPartySelectionNavData;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.OrionPartySelectionFragment;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionFragment;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.config.OrionReviewSelectionNavData;
import com.disney.wdpro.ma.orion.ui.routing.purchase.individual.OrionIndividualRoutingFragment;
import com.disney.wdpro.ma.orion.ui.routing.purchase.individual.navigation.OrionIndividualRoutingFragmentNavData;
import com.disney.wdpro.ma.orion.ui.select_time.OrionSelectATimeFragment;
import com.disney.wdpro.ma.orion.ui.select_time.config.OrionSelectATimeNavData;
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
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001j\u0002`\u0005:\u0001!B5\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\tj\u0002`\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00032\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001eH\u0016J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020 2\u0006\u0010\u001c\u001a\u00020\u0003H\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R$\u0010\u0011\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013\u0012\u0004\u0012\u00020\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R&\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00180\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualPurchaseNavigationStateMachine;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionScreenActionModifier;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionMAIndividualNavigationStateMachine;", "listener", "Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine$MANavigationListener;", "path", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationFlow;", "config", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualPurchaseNavigationStateMachine$Config;", "<init>", "(Lcom/disney/wdpro/ma/support/navigation/MANavigationStateMachine$MANavigationListener;Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualPurchaseNavigationStateMachine$Config;)V", "getConfig", "()Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualPurchaseNavigationStateMachine$Config;", "classToScreenTypeMap", "", "Ljava/lang/Class;", "getClassToScreenTypeMap", "()Ljava/util/Map;", "navigationPath", "", "Lcom/disney/wdpro/ma/support/navigation/MANavigationDirection;", "getNavigationPath", "()Ljava/util/Set;", "reduceAction", "action", "actionModifiers", "", "transformActionToState", "Lcom/disney/wdpro/ma/support/navigation/MANavigationState;", "Config", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionIndividualPurchaseNavigationStateMachine extends MANavigationStateMachine<OrionNavigationScreenType, OrionIndividualNavigationScreenAction, OrionScreenActionModifier> {
    public static final int $stable = 8;

    @NotNull
    private final Map<Class<?>, OrionNavigationScreenType> classToScreenTypeMap;

    @NotNull
    private final Config config;

    @NotNull
    private final Set<MANavigationDirection<OrionNavigationScreenType, OrionNavigationScreenType>> navigationPath;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualPurchaseNavigationStateMachine$Config;", "", "skipSelectTime", "", "displayChangePartyOnReview", "<init>", "(ZZ)V", "getSkipSelectTime", "()Z", "getDisplayChangePartyOnReview", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Config {
        public static final int $stable = 0;
        private final boolean displayChangePartyOnReview;
        private final boolean skipSelectTime;

        public Config(boolean z, boolean z2) {
            this.skipSelectTime = z;
            this.displayChangePartyOnReview = z2;
        }

        public static /* synthetic */ Config copy$default(Config config, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = config.skipSelectTime;
            }
            if ((i & 2) != 0) {
                z2 = config.displayChangePartyOnReview;
            }
            return config.copy(z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getSkipSelectTime() {
            return this.skipSelectTime;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getDisplayChangePartyOnReview() {
            return this.displayChangePartyOnReview;
        }

        @NotNull
        public final Config copy(boolean skipSelectTime, boolean displayChangePartyOnReview) {
            return new Config(skipSelectTime, displayChangePartyOnReview);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return this.skipSelectTime == config.skipSelectTime && this.displayChangePartyOnReview == config.displayChangePartyOnReview;
        }

        public final boolean getDisplayChangePartyOnReview() {
            return this.displayChangePartyOnReview;
        }

        public final boolean getSkipSelectTime() {
            return this.skipSelectTime;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.skipSelectTime) * 31) + Boolean.hashCode(this.displayChangePartyOnReview);
        }

        @NotNull
        public String toString() {
            return "Config(skipSelectTime=" + this.skipSelectTime + ", displayChangePartyOnReview=" + this.displayChangePartyOnReview + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrionIndividualPurchaseNavigationStateMachine(@NotNull MANavigationStateMachine.MANavigationListener<OrionNavigationScreenType> mANavigationListener, @NotNull MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction> mANavigationFlow, @NotNull Config config) {
        super(mANavigationListener);
        Intrinsics.checkNotNullParameter(mANavigationListener, "listener");
        Intrinsics.checkNotNullParameter(mANavigationFlow, "path");
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.classToScreenTypeMap = MapsKt.mapOf(new Pair[]{TuplesKt.to(OrionIndividualRoutingFragment.class, OrionNavigationScreenType.INDIVIDUAL_ROUTING), TuplesKt.to(OrionSelectionIntroFragment.class, OrionNavigationScreenType.INTRO), TuplesKt.to(OrionPartySelectionFragment.class, OrionNavigationScreenType.CHOOSE_PARTY), TuplesKt.to(OrionSelectATimeFragment.class, OrionNavigationScreenType.SELECT_TIME), TuplesKt.to(OrionReviewSelectionFragment.class, OrionNavigationScreenType.REVIEW_SELECTION), TuplesKt.to(OrionJAMFragment.class, OrionNavigationScreenType.JAM), TuplesKt.to(OrionDeadEndFragment.class, OrionNavigationScreenType.DEAD_END), TuplesKt.to(OrionPamPaymentConfirmedFragment.class, OrionNavigationScreenType.PAM_ONE_CLICK_PURCHASE_ORDER_CONFIRMED)});
        this.navigationPath = mANavigationFlow.getPath();
    }

    @NotNull
    public Map<Class<?>, OrionNavigationScreenType> getClassToScreenTypeMap() {
        return this.classToScreenTypeMap;
    }

    @NotNull
    public final Config getConfig() {
        return this.config;
    }

    @NotNull
    public Set<MANavigationDirection<OrionNavigationScreenType, OrionNavigationScreenType>> getNavigationPath() {
        return this.navigationPath;
    }

    @NotNull
    public OrionIndividualNavigationScreenAction reduceAction(@NotNull OrionIndividualNavigationScreenAction action, @NotNull List<? extends OrionScreenActionModifier> actionModifiers) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(actionModifiers, "actionModifiers");
        return action;
    }

    public /* bridge */ /* synthetic */ Object reduceAction(Object obj, List list) {
        return reduceAction((OrionIndividualNavigationScreenAction) obj, (List<? extends OrionScreenActionModifier>) list);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public MANavigationState<OrionNavigationScreenType> transformActionToState(@NotNull OrionIndividualNavigationScreenAction action) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof OrionIndividualNavigationScreenAction.IntroAction) {
            OrionIndividualNavigationScreenAction.IntroAction introAction = (OrionIndividualNavigationScreenAction.IntroAction) action;
            return new OrionIntroFragmentState(new OrionSelectionIntroNavData(introAction.getFacilityInfo(), introAction.getAttractionName(), introAction.getInitialTimeToSelect(), introAction.getParkName(), introAction.getParkId(), introAction.getProductType(), introAction.getOnboardedIds(), introAction.getProductId(), introAction.getAvailTime(), introAction.getCompletionDeepLink(), introAction.getShowCloseIcon(), introAction.getBookingWindow()));
        }
        if (action instanceof OrionIndividualNavigationScreenAction.SkipIntroAction) {
            OrionIndividualNavigationScreenAction.SkipIntroAction skipIntroAction = (OrionIndividualNavigationScreenAction.SkipIntroAction) action;
            return new OrionPartySelectionFragmentState(new OrionPartySelectionNavData(skipIntroAction.getFacilityInfo(), OrionProductType.INDIVIDUAL, skipIntroAction.getProductId(), skipIntroAction.getAvailTime(), skipIntroAction.getCompletionDeepLink(), null, true, false, skipIntroAction.isOnboarded(), skipIntroAction.getSegments()), false);
        }
        if (action instanceof OrionIndividualNavigationScreenAction.IntroSeenAction) {
            OrionIndividualNavigationScreenAction.IntroSeenAction introSeenAction = (OrionIndividualNavigationScreenAction.IntroSeenAction) action;
            return new OrionIndividualRoutingFragmentState(new OrionIndividualRoutingFragmentNavData(introSeenAction.getProductId(), introSeenAction.getAttractionName(), introSeenAction.getInitialTimeToSelect(), introSeenAction.getParkName(), introSeenAction.getParkId(), introSeenAction.getCompletionDeepLink(), introSeenAction.getFacilityInfo(), introSeenAction.getOnboardedIds(), introSeenAction.getProductType(), introSeenAction.getAvailTime(), introSeenAction.getBookingWindow()), true);
        }
        if (action instanceof OrionIndividualNavigationScreenAction.IsEligibleButNotOnboardedAction) {
            OrionIndividualNavigationScreenAction.IsEligibleButNotOnboardedAction isEligibleButNotOnboardedAction = (OrionIndividualNavigationScreenAction.IsEligibleButNotOnboardedAction) action;
            return new OrionPartySelectionFragmentState(new OrionPartySelectionNavData(isEligibleButNotOnboardedAction.getFacilityInfo(), OrionProductType.INDIVIDUAL, isEligibleButNotOnboardedAction.getProductId(), isEligibleButNotOnboardedAction.getAvailTime(), isEligibleButNotOnboardedAction.getCompletionDeepLink(), null, true, false, false, isEligibleButNotOnboardedAction.getSegments()), false, 2, null);
        }
        if (action instanceof OrionIndividualNavigationScreenAction.IsEligibleAndOnboardedAction) {
            if (this.config.getSkipSelectTime()) {
                OrionIndividualNavigationScreenAction.IsEligibleAndOnboardedAction isEligibleAndOnboardedAction = (OrionIndividualNavigationScreenAction.IsEligibleAndOnboardedAction) action;
                return new OrionReviewSelectionFragmentState(new OrionReviewSelectionNavData(isEligibleAndOnboardedAction.getActiveGuestId(), isEligibleAndOnboardedAction.getProductId(), isEligibleAndOnboardedAction.getFacilityInfo(), isEligibleAndOnboardedAction.getAvailTime(), isEligibleAndOnboardedAction.getCompletionDeepLink(), isEligibleAndOnboardedAction.getAttractionName(), isEligibleAndOnboardedAction.getParkName(), isEligibleAndOnboardedAction.getParkId(), isEligibleAndOnboardedAction.getEligibleGuests(), isEligibleAndOnboardedAction.getIneligibleGuests(), this.config.getDisplayChangePartyOnReview()));
            }
            OrionIndividualNavigationScreenAction.IsEligibleAndOnboardedAction isEligibleAndOnboardedAction2 = (OrionIndividualNavigationScreenAction.IsEligibleAndOnboardedAction) action;
            String activeGuestId = isEligibleAndOnboardedAction2.getActiveGuestId();
            String productId = isEligibleAndOnboardedAction2.getProductId();
            if (productId != null) {
                return new OrionSelectATimeFragmentState(new OrionSelectATimeNavData(activeGuestId, productId, OrionProductType.INDIVIDUAL, isEligibleAndOnboardedAction2.getAttractionName(), isEligibleAndOnboardedAction2.getEligibleGuests(), isEligibleAndOnboardedAction2.getIneligibleGuests(), isEligibleAndOnboardedAction2.getInitialTimeToSelect(), isEligibleAndOnboardedAction2.getParkName(), isEligibleAndOnboardedAction2.getParkId(), isEligibleAndOnboardedAction2.getCompletionDeepLink(), isEligibleAndOnboardedAction2.getFacilityInfo(), true, isEligibleAndOnboardedAction2.getBookingWindow()));
            }
            throw new IllegalArgumentException("Required value was null.");
        }
        if (action instanceof OrionIndividualNavigationScreenAction.TimerExpiredAction) {
            OrionIndividualNavigationScreenAction.TimerExpiredAction timerExpiredAction = (OrionIndividualNavigationScreenAction.TimerExpiredAction) action;
            return new OrionSelectATimeFragmentState(new OrionSelectATimeNavData(timerExpiredAction.getActiveGuestId(), timerExpiredAction.getProductId(), timerExpiredAction.getProductType(), timerExpiredAction.getAttractionName(), timerExpiredAction.getEligibleGuests(), timerExpiredAction.getIneligibleGuests(), timerExpiredAction.getInitialTimeToSelect(), timerExpiredAction.getParkName(), timerExpiredAction.getParkId(), timerExpiredAction.getCompletionDeepLink(), timerExpiredAction.getFacilityInfo(), timerExpiredAction.isOnboarded(), null, 4096, null));
        }
        if (!(action instanceof OrionIndividualNavigationScreenAction.PartySelectedAction)) {
            if (action instanceof OrionIndividualNavigationScreenAction.EligibleTimeSelectedAction) {
                OrionIndividualNavigationScreenAction.EligibleTimeSelectedAction eligibleTimeSelectedAction = (OrionIndividualNavigationScreenAction.EligibleTimeSelectedAction) action;
                return new OrionReviewSelectionFragmentState(new OrionReviewSelectionNavData(eligibleTimeSelectedAction.getActiveGuestId(), eligibleTimeSelectedAction.getProductId(), eligibleTimeSelectedAction.getFacilityInfo(), eligibleTimeSelectedAction.getAvailTime(), eligibleTimeSelectedAction.getCompletionDeepLink(), eligibleTimeSelectedAction.getAttractionName(), eligibleTimeSelectedAction.getParkName(), eligibleTimeSelectedAction.getParkId(), eligibleTimeSelectedAction.getEligibleGuests(), eligibleTimeSelectedAction.getIneligibleGuests(), this.config.getDisplayChangePartyOnReview()));
            }
            if (action instanceof OrionIndividualNavigationScreenAction.ConflictsEncounteredAction) {
                OrionIndividualNavigationScreenAction.ConflictsEncounteredAction conflictsEncounteredAction = (OrionIndividualNavigationScreenAction.ConflictsEncounteredAction) action;
                return new OrionJamFragmentNavigationState(new OrionJAMFragment.OrionJamConfig(conflictsEncounteredAction.getNextAction(), conflictsEncounteredAction.getNavData(), conflictsEncounteredAction.getCompletionDeepLink()));
            }
            if (action instanceof OrionIndividualNavigationScreenAction.EligibilityAction) {
                OrionIndividualNavigationScreenAction.EligibilityAction eligibilityAction = (OrionIndividualNavigationScreenAction.EligibilityAction) action;
                return new OrionIndividualRoutingFragmentState(new OrionIndividualRoutingFragmentNavData(eligibilityAction.getProductId(), eligibilityAction.getAttractionName(), eligibilityAction.getInitialTimeToSelect(), eligibilityAction.getParkName(), eligibilityAction.getParkId(), eligibilityAction.getCompletionDeepLink(), eligibilityAction.getFacilityInfo(), eligibilityAction.getOnboardedIds(), eligibilityAction.getProductType(), eligibilityAction.getAvailTime(), null, 1024, null), false, 2, null);
            }
            if (!(action instanceof OrionIndividualNavigationScreenAction.UserIsIneligibleAction)) {
                throw new NoWhenBranchMatchedException();
            }
            OrionIndividualNavigationScreenAction.UserIsIneligibleAction userIsIneligibleAction = (OrionIndividualNavigationScreenAction.UserIsIneligibleAction) action;
            return new OrionDeadEndFragmentState(new OrionDeadEndNavData(OrionNavigationScreenType.INDIVIDUAL_ROUTING, userIsIneligibleAction.getType(), userIsIneligibleAction.getParkName(), userIsIneligibleAction.getAttractionName(), userIsIneligibleAction.getFacilityInfo(), userIsIneligibleAction.getEligibleGuests(), userIsIneligibleAction.getIneligibleGuests(), userIsIneligibleAction.getAvailTime()));
        }
        if (!this.config.getSkipSelectTime()) {
            OrionIndividualNavigationScreenAction.PartySelectedAction partySelectedAction = (OrionIndividualNavigationScreenAction.PartySelectedAction) action;
            String activeGuestId2 = partySelectedAction.getActiveGuestId();
            String productId2 = partySelectedAction.getProductId();
            if (productId2 != null) {
                return new OrionSelectATimeFragmentState(new OrionSelectATimeNavData(activeGuestId2, productId2, OrionProductType.INDIVIDUAL, partySelectedAction.getAttractionName(), partySelectedAction.getEligibleGuests(), partySelectedAction.getIneligibleGuests(), partySelectedAction.getInitialTimeToSelect(), partySelectedAction.getParkName(), partySelectedAction.getParkId(), partySelectedAction.getCompletionDeepLink(), partySelectedAction.getFacilityInfo(), partySelectedAction.isOnboarded(), null, 4096, null));
            }
            throw new IllegalArgumentException("Required value was null.");
        }
        OrionIndividualNavigationScreenAction.PartySelectedAction partySelectedAction2 = (OrionIndividualNavigationScreenAction.PartySelectedAction) action;
        String activeGuestId3 = partySelectedAction2.getActiveGuestId();
        String productId3 = partySelectedAction2.getProductId();
        if (productId3 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        OrionFacilityInfo facilityInfo = partySelectedAction2.getFacilityInfo();
        LocalTime availTime = partySelectedAction2.getAvailTime();
        if (availTime != null) {
            return new OrionReviewSelectionFragmentState(new OrionReviewSelectionNavData(activeGuestId3, productId3, facilityInfo, availTime, partySelectedAction2.getCompletionDeepLink(), partySelectedAction2.getAttractionName(), partySelectedAction2.getParkName(), partySelectedAction2.getParkId(), partySelectedAction2.getEligibleGuests(), partySelectedAction2.getIneligibleGuests(), this.config.getDisplayChangePartyOnReview()));
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
