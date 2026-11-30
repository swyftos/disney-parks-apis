package com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.di;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailability;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionDiffPricingSegmentExtensions;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionSegment;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionUserEligibility;
import com.disney.wdpro.ma.orion.ui.booking.flex.OrionFlexBookingFlowActivity;
import com.disney.wdpro.ma.orion.ui.booking.flex.OrionFlexBookingFlowConfig;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.genie_intro.v2.OrionGeniePlusV2IntroFragment;
import com.disney.wdpro.ma.orion.ui.genie_intro.v2.navigation.OrionGeniePlusV2IntroNavOutputs;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.navigation.OrionConfirmPartyGO2NavOutputs;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.navigation.ProductHeaderDataRaw;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseFlowActivity;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.navigation.OrionGeniePlusParkSelectNavOutputs;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.config.OrionGeniePlusReviewPurchaseV2NavData;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.navigation.OrionGenieV2ReviewNavOutputs;
import com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.navigation.OrionGeniePlusPurchaseRoutingNavOutputsV2;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.data.MAParkAppDestination;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.support.anim.f;
import com.disney.wdpro.support.anim.g;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007JF\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2,\u0010\f\u001a(\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010j\u0002`\u00130\rj\u0002`\u0014H\u0007J6\u0010\u0015\u001a\u00020\u00162,\u0010\u0017\u001a(\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010j\u0002`\u00130\rj\u0002`\u0014H\u0007JF\u0010\u0018\u001a\u00020\u00192,\u0010\u0017\u001a(\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010j\u0002`\u00130\rj\u0002`\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\n\u001a\u00020\u000bH\u0007J6\u0010\u001c\u001a\u00020\u001d2,\u0010\u0017\u001a(\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010j\u0002`\u00130\rj\u0002`\u0014H\u0007JN\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020\t2,\u0010\f\u001a(\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010j\u0002`\u00130\rj\u0002`\u00142\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J0\u0010 \u001a\u00020!2\u0006\u0010\b\u001a\u00020\t2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/di/OrionGeniePlusV2PurchaseNavigationModule;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionDiffPricingSegmentExtensions;", "<init>", "()V", "providesOrionV2NavigationMachineProvider", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/di/OrionGeniePlusV2PurchaseNavigationMachineProvider;", "providesGeniePlusV2IntroNavOutputs", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/navigation/OrionGeniePlusV2IntroNavOutputs;", "context", "Landroid/content/Context;", "screenNavigationHelper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "graphActionController", "Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionScreenActionModifier;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseNavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseGraphActionController;", "providesOrionGeniePlusPurchaseRoutingNavOutputs", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/genie_plus/v2/navigation/OrionGeniePlusPurchaseRoutingNavOutputsV2;", "orionGraphActionController", "providesOrionGeniePlusV2PurchaseConfirmPartyNavOutputs", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/OrionConfirmPartyGO2NavOutputs;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "providesOrionGeniePlusParkSelectNavOutputs", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/navigation/OrionGeniePlusParkSelectNavOutputs;", "providesGenieV2ReviewNavOutputs", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/navigation/OrionGenieV2ReviewNavOutputs;", "navigateToIntroScreen", "", "onboardedIds", "", "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusV2PurchaseNavigationModule implements OrionDiffPricingSegmentExtensions {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToIntroScreen(Context context, Set<String> onboardedIds, String completionDeepLink, ScreenNavigationHelper screenNavigationHelper) {
        IntentNavigationEntry.b bVarW;
        IntentNavigationEntry.b bVarW2;
        IntentNavigationEntry.b bVarO;
        IntentNavigationEntry.b bVarWithAnimations;
        Intent intentCreateIntent = OrionGeniePlusV2PurchaseFlowActivity.INSTANCE.createIntent(context, new OrionGeniePlusV2PurchaseFlowActivity.OrionGeniePlusV2PurchaseFlowConfig(CollectionsKt.toList(onboardedIds), false, true, null, completionDeepLink, false, null, false, 168, null));
        c navigator = screenNavigationHelper.getNavigator();
        if (navigator == null || (bVarW = navigator.w(intentCreateIntent)) == null || (bVarW2 = bVarW.w(d.STACK)) == null || (bVarO = bVarW2.o()) == null || (bVarWithAnimations = bVarO.withAnimations(new f())) == null) {
            return;
        }
        bVarWithAnimations.navigate();
    }

    @NotNull
    public /* bridge */ List<OrionSegment> filterBy(@NotNull List<OrionSegment> list, @NotNull Set<String> set) {
        return super.filterBy(list, set);
    }

    @NotNull
    public final OrionGeniePlusV2IntroNavOutputs providesGeniePlusV2IntroNavOutputs(@NotNull final Context context, @NotNull final ScreenNavigationHelper screenNavigationHelper, @NotNull final MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>> graphActionController) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        Intrinsics.checkNotNullParameter(graphActionController, "graphActionController");
        return new OrionGeniePlusV2IntroNavOutputs() { // from class: com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseNavigationModule.providesGeniePlusV2IntroNavOutputs.1
            @Override // com.disney.wdpro.ma.orion.ui.genie_intro.v2.navigation.OrionGeniePlusV2IntroNavOutputs
            public void navigateBackToFlex(OrionFlexBookingFlowConfig flexBookingFlowConfig) {
                IntentNavigationEntry.b bVarW;
                IntentNavigationEntry.b bVarW2;
                IntentNavigationEntry.b bVarWithAnimations;
                Intrinsics.checkNotNullParameter(flexBookingFlowConfig, "flexBookingFlowConfig");
                screenNavigationHelper.finishContainingActivity();
                Intent intentCreateIntent = OrionFlexBookingFlowActivity.INSTANCE.createIntent(context, flexBookingFlowConfig);
                c navigator = screenNavigationHelper.getNavigator();
                if (navigator == null || (bVarW = navigator.w(intentCreateIntent)) == null || (bVarW2 = bVarW.w(d.STACK)) == null || (bVarWithAnimations = bVarW2.withAnimations(new g())) == null) {
                    return;
                }
                bVarWithAnimations.navigate();
            }

            @Override // com.disney.wdpro.ma.orion.ui.genie_intro.v2.navigation.OrionGeniePlusV2IntroNavOutputs
            public void navigateToRouting(OrionGeniePlusV2IntroFragment.GenieIntroV2WithDateSelectionConfig config, LocalDate selectedDate) {
                Intrinsics.checkNotNullParameter(config, "config");
                MAGraphActionController.handleAction$default(graphActionController, AnonymousClass1.class, new OrionGeniePlusV2PurchaseNavigationScreenAction.ViewedIntroAction(config.getOrderId(), selectedDate, config.getOnboardedIds(), config.getCompletionDeepLink(), true), (List) null, 4, (Object) null);
            }
        };
    }

    @NotNull
    public final OrionGenieV2ReviewNavOutputs providesGenieV2ReviewNavOutputs(@NotNull final Context context, @NotNull final MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>> graphActionController, @NotNull final ScreenNavigationHelper screenNavigationHelper, @NotNull final MAParkAppConfiguration parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(graphActionController, "graphActionController");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        return new OrionGenieV2ReviewNavOutputs() { // from class: com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseNavigationModule.providesGenieV2ReviewNavOutputs.1

            /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseNavigationModule$providesGenieV2ReviewNavOutputs$1$WhenMappings */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[MAParkAppDestination.values().length];
                    try {
                        iArr[MAParkAppDestination.DLR.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.navigation.OrionGenieV2ReviewNavOutputs
            public void navigateToIntroWithDateSelection(String orderId, LocalDate date, Set<String> onboardedIds, String completionDeepLink, boolean collapseInfoSection) {
                Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
                MAGraphActionController.handleAction$default(graphActionController, C00531.class, new OrionGeniePlusV2PurchaseNavigationScreenAction.GeniePlusV2Intro(orderId, date, CollectionsKt.toList(onboardedIds), completionDeepLink, true, collapseInfoSection, null), (List) null, 4, (Object) null);
            }

            @Override // com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.navigation.OrionGenieV2ReviewNavOutputs
            public void navigateToPurchaseFlow(String completionDeepLink, Set<String> onboardedIds, LocalDate dateToSelect, boolean cameFromIntroScreen) {
                Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
                Intrinsics.checkNotNullParameter(dateToSelect, OrionDeepLinkConstants.DATE_TO_SELECT_KEY);
                MAParkAppDestination destinationCode = parkAppConfiguration.getDestinationCode();
                if ((destinationCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[destinationCode.ordinal()]) != 1) {
                    this.navigateToIntroScreen(context, onboardedIds, completionDeepLink, screenNavigationHelper);
                } else if (cameFromIntroScreen) {
                    this.navigateToIntroScreen(context, onboardedIds, completionDeepLink, screenNavigationHelper);
                } else {
                    screenNavigationHelper.finishContainingActivity();
                }
            }

            @Override // com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.navigation.OrionGenieV2ReviewNavOutputs
            public void navigateToRouting(OrionGeniePlusReviewPurchaseV2NavData config) {
                Intrinsics.checkNotNullParameter(config, "config");
                MAGraphActionController.handleAction$default(graphActionController, C00531.class, new OrionGeniePlusV2PurchaseNavigationScreenAction.AddAnotherNonDayPriorAction(config.getOrderId(), config.getAvailDate(), CollectionsKt.toList(config.getOnboardedIds()), config.getCompletionDeepLink(), config.getCameFromIntroScreen()), (List) null, 4, (Object) null);
            }
        };
    }

    @NotNull
    public final OrionGeniePlusParkSelectNavOutputs providesOrionGeniePlusParkSelectNavOutputs(@NotNull final MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>> orionGraphActionController) {
        Intrinsics.checkNotNullParameter(orionGraphActionController, "orionGraphActionController");
        return new OrionGeniePlusParkSelectNavOutputs() { // from class: com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseNavigationModule.providesOrionGeniePlusParkSelectNavOutputs.1
            @Override // com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.navigation.OrionGeniePlusParkSelectNavOutputs
            public void navigateToConfirmParty(String productId, String orderId, Set<String> onboardedIds, String confirmationDeepLink, ProductHeaderDataRaw productHeaderDataRaw, boolean cameFromIntroScreen, String parkGuestPerPrice) {
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
                Intrinsics.checkNotNullParameter(productHeaderDataRaw, "productHeaderDataRaw");
                Intrinsics.checkNotNullParameter(parkGuestPerPrice, "parkGuestPerPrice");
                MAGraphActionController.handleAction$default(orionGraphActionController, C00541.class, new OrionGeniePlusV2PurchaseNavigationScreenAction.GeniePlusProductSelectedAction(productId, orderId, onboardedIds, confirmationDeepLink, productHeaderDataRaw, cameFromIntroScreen, parkGuestPerPrice), (List) null, 4, (Object) null);
            }
        };
    }

    @NotNull
    public final OrionGeniePlusPurchaseRoutingNavOutputsV2 providesOrionGeniePlusPurchaseRoutingNavOutputs(@NotNull final MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>> orionGraphActionController) {
        Intrinsics.checkNotNullParameter(orionGraphActionController, "orionGraphActionController");
        return new OrionGeniePlusPurchaseRoutingNavOutputsV2() { // from class: com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseNavigationModule.providesOrionGeniePlusPurchaseRoutingNavOutputs.1
            @Override // com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.navigation.OrionGeniePlusPurchaseRoutingNavOutputsV2
            public void navigateUserEligibleToPartyScreen(String productId, String orderId, Set<String> onboardedIds, String completionDeepLink, ProductHeaderDataRaw productHeaderDataRaw, boolean cameFromIntroScreen, boolean cameFromMultiProductScreen) {
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
                Intrinsics.checkNotNullParameter(productHeaderDataRaw, "productHeaderDataRaw");
                MAGraphActionController.handleAction$default(orionGraphActionController, C00551.class, new OrionGeniePlusV2PurchaseNavigationScreenAction.ContinueWithMultiProductNotEnabledAction(productId, orderId, onboardedIds, completionDeepLink, productHeaderDataRaw, cameFromIntroScreen, cameFromMultiProductScreen), (List) null, 4, (Object) null);
            }

            @Override // com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.navigation.OrionGeniePlusPurchaseRoutingNavOutputsV2
            public void navigateUserEligibleToProductSelection(OrionGeniePlusAvailability geniePlusAvailability, String orderId, Set<String> onboardedIds, String completionDeepLink, boolean cameFromIntroScreen) {
                Intrinsics.checkNotNullParameter(geniePlusAvailability, "geniePlusAvailability");
                Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
                MAGraphActionController.handleAction$default(orionGraphActionController, C00551.class, new OrionGeniePlusV2PurchaseNavigationScreenAction.ContinueWithMultiProductEnabledAction(geniePlusAvailability, orderId, onboardedIds, completionDeepLink, cameFromIntroScreen), (List) null, 4, (Object) null);
            }

            @Override // com.disney.wdpro.ma.orion.ui.routing.purchase.genie_plus.v2.navigation.OrionGeniePlusPurchaseRoutingNavOutputsV2
            public void navigateUserNotEligible(OrionUserEligibility.Type type, Set<OrionGuestModel> eligibleGuests, Set<OrionGuestModel> ineligibleGuests) {
                Intrinsics.checkNotNullParameter(type, ServicesConstants.TYPE);
                Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
                Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
                MAGraphActionController.handleAction$default(orionGraphActionController, C00551.class, new OrionGeniePlusV2PurchaseNavigationScreenAction.UserIsIneligibleAction(type, eligibleGuests, ineligibleGuests), (List) null, 4, (Object) null);
            }
        };
    }

    @NotNull
    public final OrionConfirmPartyGO2NavOutputs providesOrionGeniePlusV2PurchaseConfirmPartyNavOutputs(@NotNull final MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionGeniePlusV2PurchaseNavigationScreenAction>> orionGraphActionController, @NotNull MAParkAppConfiguration parkAppConfiguration, @NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(orionGraphActionController, "orionGraphActionController");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        return new OrionConfirmPartyGO2NavOutputs() { // from class: com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseNavigationModule.providesOrionGeniePlusV2PurchaseConfirmPartyNavOutputs.1
            @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v2.navigation.OrionConfirmPartyGO2NavOutputs
            public void navigateToPurchaseFlow(String completionDeepLink, Set<String> onboardedIds, LocalDate dateToSelect) {
                Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
                Intrinsics.checkNotNullParameter(dateToSelect, OrionDeepLinkConstants.DATE_TO_SELECT_KEY);
                MAGraphActionController.handleAction$default(orionGraphActionController, C00561.class, new OrionGeniePlusV2PurchaseNavigationScreenAction.StartOverAction(completionDeepLink, onboardedIds, dateToSelect), (List) null, 4, (Object) null);
            }

            @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v2.navigation.OrionConfirmPartyGO2NavOutputs
            public void navigateToReviewDetails(String orderId, String completionDeepLink, Set<String> selectedGuests, LocalDate productDate, Set<String> onboardedIds, boolean cameFromIntroScreen) {
                Intrinsics.checkNotNullParameter(orderId, OrionDeepLinkConstants.ORDER_ID_KEY);
                Intrinsics.checkNotNullParameter(selectedGuests, "selectedGuests");
                Intrinsics.checkNotNullParameter(productDate, "productDate");
                Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
                MAGraphActionController.handleAction$default(orionGraphActionController, C00561.class, new OrionGeniePlusV2PurchaseNavigationScreenAction.PartyConfirmedAction(orderId, completionDeepLink, selectedGuests, productDate, onboardedIds, cameFromIntroScreen, false, 64, null), (List) null, 4, (Object) null);
            }
        };
    }

    @NotNull
    public final OrionGeniePlusV2PurchaseNavigationMachineProvider providesOrionV2NavigationMachineProvider() {
        return new OrionGeniePlusV2PurchaseNavigationMachineProvider();
    }
}
