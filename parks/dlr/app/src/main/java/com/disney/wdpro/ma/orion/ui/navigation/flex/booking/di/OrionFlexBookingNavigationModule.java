package com.disney.wdpro.ma.orion.ui.navigation.flex.booking.di;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.ma.orion.cms.dynamicdata.jam.OrionJamContent;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionSegment;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.jam.OrionJAMFragment;
import com.disney.wdpro.ma.orion.ui.jam.navigation.OrionJamNavOutputs;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.flex.booking.OrionFlexBookingNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.navigation.OrionPartySelectionNavOutputs;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseFlowActivity;
import com.disney.wdpro.ma.orion.ui.routing.flex.booking.navigation.OrionFlexBookingRoutingNavOutputs;
import com.disney.wdpro.ma.support.jam.models.MAJamConflictResolution;
import com.disney.wdpro.ma.support.jam.models.MAJamSection;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import com.disney.wdpro.ma.support.navigation.ScreenAction;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.support.anim.e;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007JF\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2,\u0010\n\u001a(\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000ej\u0002`\u00110\u000bj\u0002`\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0007JF\u0010\u0015\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\t2,\u0010\n\u001a(\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000ej\u0002`\u00110\u000bj\u0002`\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0007JF\u0010\u0017\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2,\u0010\u0019\u001a(\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000ej\u0002`\u00110\u000bj\u0002`\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0007¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/di/OrionFlexBookingNavigationModule;", "", "<init>", "()V", "providesOrionNavigationMachineProvider", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/di/OrionFlexBookingNavigationMachineProvider;", "providesOrionFlexBookingRoutingNavOutputs", "Lcom/disney/wdpro/ma/orion/ui/routing/flex/booking/navigation/OrionFlexBookingRoutingNavOutputs;", "context", "Landroid/content/Context;", "orionGraphActionController", "Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionScreenActionModifier;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingGraphActionController;", "screenNavigationHelper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "providesOrionPartySelectionNavOutputs", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/navigation/OrionPartySelectionNavOutputs;", "providesOrionJamNavOutputs", "Lcom/disney/wdpro/ma/orion/ui/jam/navigation/OrionJamNavOutputs;", "graphActionController", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexBookingNavigationModule {
    public static final int $stable = 0;

    @NotNull
    public final OrionFlexBookingRoutingNavOutputs providesOrionFlexBookingRoutingNavOutputs(@NotNull Context context, @NotNull final MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>> orionGraphActionController, @NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orionGraphActionController, "orionGraphActionController");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        return new OrionFlexBookingRoutingNavOutputs() { // from class: com.disney.wdpro.ma.orion.ui.navigation.flex.booking.di.OrionFlexBookingNavigationModule.providesOrionFlexBookingRoutingNavOutputs.1
            @Override // com.disney.wdpro.ma.orion.ui.routing.flex.booking.navigation.OrionFlexBookingRoutingNavOutputs
            public void navigateNotOnboarded(OrionFacilityInfo facilityInfo, OrionProductType productType, String productId, LocalTime availTime, String completionDeepLink, String geniePlusCompletionDeepLink, boolean showCloseOnGeniePurchaseFlow, boolean hasSeenIntro) {
                Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
                MAGraphActionController.handleAction$default(orionGraphActionController, AnonymousClass1.class, new OrionFlexBookingNavigationScreenAction.NotOnboardedAction(facilityInfo, productType, productId, availTime, completionDeepLink, geniePlusCompletionDeepLink, showCloseOnGeniePurchaseFlow, hasSeenIntro), (List) null, 4, (Object) null);
            }

            @Override // com.disney.wdpro.ma.orion.ui.routing.flex.booking.navigation.OrionFlexBookingRoutingNavOutputs
            public void navigateToFlexReviewBooking(String activeGuestId, Set<OrionGuestModel> eligibleParty, Set<OrionGuestModel> ineligibleParty, OrionFacilityInfo facilityInfo, LocalTime availTime, String parkId, String parkName, String attractionName, OrionProductType productType, String completionDeepLink, String geniePlusCompletionDeepLink, boolean isOnboarded) {
                Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
                MAGraphActionController.handleAction$default(orionGraphActionController, AnonymousClass1.class, new OrionFlexBookingNavigationScreenAction.GuestReadyToReview(activeGuestId, eligibleParty, ineligibleParty, facilityInfo, availTime, parkId, parkName, attractionName, productType, completionDeepLink, geniePlusCompletionDeepLink, isOnboarded), (List) null, 4, (Object) null);
            }

            @Override // com.disney.wdpro.ma.orion.ui.routing.flex.booking.navigation.OrionFlexBookingRoutingNavOutputs
            public void navigateToJam(OrionFlexBookingNavigationScreenAction nextAction, String pageDetailName, OrionFacilityInfo orionFacilityInfo, String productId, Set<OrionGuestModel> originalPartyMembers, String parkName, String bookingWindow, String completionDeepLink, OrionProductType orionProductType) {
                Intrinsics.checkNotNullParameter(nextAction, "nextAction");
                Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
                Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(originalPartyMembers, "originalPartyMembers");
                Intrinsics.checkNotNullParameter(bookingWindow, "bookingWindow");
                Intrinsics.checkNotNullParameter(orionProductType, "orionProductType");
                MAGraphActionController.handleAction$default(orionGraphActionController, AnonymousClass1.class, new OrionFlexBookingNavigationScreenAction.ConflictsEncounteredAction(nextAction, pageDetailName, orionFacilityInfo, productId, originalPartyMembers, parkName, bookingWindow, completionDeepLink, orionProductType), (List) null, 4, (Object) null);
            }
        };
    }

    @NotNull
    public final OrionJamNavOutputs providesOrionJamNavOutputs(@NotNull final Context context, @NotNull final MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>> graphActionController, @NotNull final ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(graphActionController, "graphActionController");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        return new OrionJamNavOutputs() { // from class: com.disney.wdpro.ma.orion.ui.navigation.flex.booking.di.OrionFlexBookingNavigationModule.providesOrionJamNavOutputs.1
            @Override // com.disney.wdpro.ma.orion.ui.jam.navigation.OrionJamNavOutputs
            public void onConflictsResolved(OrionJAMFragment.OrionJamConfig jamConfig) {
                Intrinsics.checkNotNullParameter(jamConfig, "jamConfig");
                MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>> mAGraphActionController = graphActionController;
                ScreenAction nextAction = jamConfig.getNextAction();
                Intrinsics.checkNotNull(nextAction, "null cannot be cast to non-null type com.disney.wdpro.ma.support.navigation.ScreenAction");
                MAGraphActionController.handleAction$default(mAGraphActionController, C01191.class, nextAction, (List) null, 4, (Object) null);
            }

            @Override // com.disney.wdpro.ma.orion.ui.jam.navigation.OrionJamNavOutputs
            public void onResolutionClicked(OrionJAMFragment.OrionJamConfig jamConfig, MAJamSection<OrionGuestModel> section, MAJamConflictResolution resolution) {
                IntentNavigationEntry.b bVarW;
                IntentNavigationEntry.b bVarW2;
                IntentNavigationEntry.b bVarWithAnimations;
                Intrinsics.checkNotNullParameter(jamConfig, "jamConfig");
                Intrinsics.checkNotNullParameter(section, "section");
                Intrinsics.checkNotNullParameter(resolution, "resolution");
                if (Intrinsics.areEqual(resolution.getType().getName(), OrionJamContent.OrionJamConflictResolutionTypeContent.PURCHASE_GENIE_PLUS.getKey())) {
                    Intent intentCreateIntent = OrionGeniePlusV2PurchaseFlowActivity.INSTANCE.createIntent(context, new OrionGeniePlusV2PurchaseFlowActivity.OrionGeniePlusV2PurchaseFlowConfig(CollectionsKt.emptyList(), false, false, null, jamConfig.getCompletionDeepLink(), false, null, false, 232, null));
                    screenNavigationHelper.finishContainingActivity();
                    c navigator = screenNavigationHelper.getNavigator();
                    if (navigator == null || (bVarW = navigator.w(intentCreateIntent)) == null || (bVarW2 = bVarW.w(d.STACK)) == null || (bVarWithAnimations = bVarW2.withAnimations(new e())) == null) {
                        return;
                    }
                    bVarWithAnimations.navigate();
                }
            }
        };
    }

    @NotNull
    public final OrionFlexBookingNavigationMachineProvider providesOrionNavigationMachineProvider() {
        return new OrionFlexBookingNavigationMachineProvider();
    }

    @NotNull
    public final OrionPartySelectionNavOutputs providesOrionPartySelectionNavOutputs(@NotNull Context context, @NotNull final MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>> orionGraphActionController, @NotNull final ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orionGraphActionController, "orionGraphActionController");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        return new OrionPartySelectionNavOutputs() { // from class: com.disney.wdpro.ma.orion.ui.navigation.flex.booking.di.OrionFlexBookingNavigationModule.providesOrionPartySelectionNavOutputs.1
            @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.navigation.OrionPartySelectionNavOutputs
            public void launchAddAGuest(OrionExternalDeepLinkFactory deepLinkFactory) {
                Intrinsics.checkNotNullParameter(deepLinkFactory, "deepLinkFactory");
                c navigator = screenNavigationHelper.getNavigator();
                if (navigator != null) {
                    navigator.o(deepLinkFactory.getNavigationEntry(OrionExternalDeepLinkFactory.OrionDeepLinkConfig.AddGuest.INSTANCE));
                }
            }

            @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.navigation.OrionPartySelectionNavOutputs
            public void partySelectedAllEligible(String activeGuestId, OrionProductType productType, String productId, Set<OrionGuestModel> guests, String attractionName, String parkName, String parkId, OrionFacilityInfo facilityInfo, LocalTime availTime, String completionDeepLink, String geniePlusCompletionDeepLink, boolean isOnboarded, List<OrionSegment> segments, Set<OrionGuestModel> ineligibleGuests) {
                Intrinsics.checkNotNullParameter(activeGuestId, "activeGuestId");
                Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
                Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
                Intrinsics.checkNotNullParameter(attractionName, "attractionName");
                Intrinsics.checkNotNullParameter(parkName, "parkName");
                Intrinsics.checkNotNullParameter(parkId, "parkId");
                Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
                if (facilityInfo == null || availTime == null) {
                    return;
                }
                MAGraphActionController.handleAction$default(orionGraphActionController, C01201.class, new OrionFlexBookingNavigationScreenAction.PartySelectedAction(activeGuestId, productType, attractionName, guests, ineligibleGuests, parkName, parkId, facilityInfo, availTime, completionDeepLink, geniePlusCompletionDeepLink, isOnboarded), (List) null, 4, (Object) null);
            }

            @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.navigation.OrionPartySelectionNavOutputs
            public void partySelectedIneligibleFound(String activeGuestId, OrionProductType productType, String productId, Set<OrionGuestModel> guests, String attractionName, String parkName, String parkId, OrionFacilityInfo facilityInfo, LocalTime availTime, String completionDeepLink, String geniePlusCompletionDeepLink, boolean isOnboarded, List<OrionSegment> segments, Set<OrionGuestModel> ineligibleGuests) {
                Intrinsics.checkNotNullParameter(activeGuestId, "activeGuestId");
                Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
                Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
                Intrinsics.checkNotNullParameter(attractionName, "attractionName");
                Intrinsics.checkNotNullParameter(parkName, "parkName");
                Intrinsics.checkNotNullParameter(parkId, "parkId");
                Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
                if (facilityInfo == null || availTime == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : guests) {
                    OrionGuestModel orionGuestModel = (OrionGuestModel) obj;
                    if (orionGuestModel.getConflictType() == null || Intrinsics.areEqual(orionGuestModel.getConflictType().getType(), "ELIGIBLE")) {
                        arrayList.add(obj);
                    }
                }
                MAGraphActionController.handleAction$default(orionGraphActionController, C01201.class, new OrionFlexBookingNavigationScreenAction.ConflictsEncounteredAction(new OrionFlexBookingNavigationScreenAction.PartySelectedAction(activeGuestId, productType, attractionName, CollectionsKt.toSet(arrayList), ineligibleGuests, parkName, parkId, facilityInfo, availTime, completionDeepLink, geniePlusCompletionDeepLink, isOnboarded), "", facilityInfo, "", guests, parkName, "0", completionDeepLink, productType), (List) null, 4, (Object) null);
            }
        };
    }
}
