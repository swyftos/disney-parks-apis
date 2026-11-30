package com.disney.wdpro.ma.orion.ui.navigation.flex.mods.di;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyWait;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModificationType;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.mini_tipboard.navigation.OrionFlexModsModifyExperienceNavOutputs;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.OrionFlexModsReviewAndConfirmActivity;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.OrionFlexModsReviewAndConfirmConfig;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.config.OrionFlexModsReviewDetailsNavData;
import com.disney.wdpro.ma.orion.ui.navigation.flex.mods.OrionFlexModsNavigationScreenAction;
import com.disney.wdpro.support.anim.f;
import java.time.LocalTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/di/OrionFlexModsNavigationModule;", "", "<init>", "()V", "providesOrionNavigationMachineProvider", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/di/OrionFlexModsNavigationMachineProvider;", "providesOrionModifyExperienceNavOutputs", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/mini_tipboard/navigation/OrionFlexModsModifyExperienceNavOutputs;", "context", "Landroid/content/Context;", "screenNavigationHelper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "internalDeepLinks", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionInternalDeepLinks;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexModsNavigationModule {
    public static final int $stable = 0;

    @NotNull
    public final OrionFlexModsModifyExperienceNavOutputs providesOrionModifyExperienceNavOutputs(@NotNull final Context context, @NotNull final ScreenNavigationHelper screenNavigationHelper, @NotNull final OrionInternalDeepLinks internalDeepLinks) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        Intrinsics.checkNotNullParameter(internalDeepLinks, "internalDeepLinks");
        return new OrionFlexModsModifyExperienceNavOutputs() { // from class: com.disney.wdpro.ma.orion.ui.navigation.flex.mods.di.OrionFlexModsNavigationModule.providesOrionModifyExperienceNavOutputs.1
            @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.mini_tipboard.navigation.OrionFlexModsModifyExperienceNavOutputs
            public void navigateToDetails(OrionExternalDeepLinkFactory deepLinkFactory, OrionFacilityInfo facilityInfo) {
                Intrinsics.checkNotNullParameter(deepLinkFactory, "deepLinkFactory");
                Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
                c navigator = screenNavigationHelper.getNavigator();
                if (navigator != null) {
                    navigator.o(deepLinkFactory.getNavigationEntry(new OrionExternalDeepLinkFactory.OrionDeepLinkConfig.FinderDetails(facilityInfo)));
                }
            }

            @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.mini_tipboard.navigation.OrionFlexModsModifyExperienceNavOutputs
            public void navigateToStandByDetails(OrionExternalDeepLinkFactory deepLinkFactory, OrionStandbyWait standByWait, OrionFacilityInfo facilityInfo) {
                Intrinsics.checkNotNullParameter(deepLinkFactory, "deepLinkFactory");
                Intrinsics.checkNotNullParameter(standByWait, "standByWait");
                Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
                c navigator = screenNavigationHelper.getNavigator();
                if (navigator != null) {
                    navigator.o(deepLinkFactory.getNavigationEntry(new OrionExternalDeepLinkFactory.OrionDeepLinkConfig.FinderDetails(facilityInfo)));
                }
            }

            @Override // com.disney.wdpro.ma.orion.ui.experiences.mods.flex.mini_tipboard.navigation.OrionFlexModsModifyExperienceNavOutputs
            public void newExperienceSelected(String experienceId, List<String> guestIds, LocalTime selectedTime, OrionFlexModificationType modificationType, OrionFacilityInfo facilityInfo, OrionFlexModsReviewDetailsNavData.OrionFlexOriginalPlanData originalPlan, OrionFlex orionFlex, boolean showCloseIcon) {
                IntentNavigationEntry.b bVarW;
                IntentNavigationEntry.b bVarW2;
                IntentNavigationEntry.b bVarWithAnimations;
                IntentNavigationEntry.b bVarV;
                Intrinsics.checkNotNullParameter(experienceId, OrionDeepLinkConstants.EXPERIENCE_ID_KEY);
                Intrinsics.checkNotNullParameter(guestIds, OrionDeepLinkConstants.GUEST_IDS_KEY);
                Intrinsics.checkNotNullParameter(selectedTime, "selectedTime");
                Intrinsics.checkNotNullParameter(modificationType, "modificationType");
                Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
                Intrinsics.checkNotNullParameter(originalPlan, "originalPlan");
                Intrinsics.checkNotNullParameter(orionFlex, "orionFlex");
                Intent intentCreateIntent = OrionFlexModsReviewAndConfirmActivity.INSTANCE.createIntent(context, new OrionFlexModsReviewAndConfirmConfig(showCloseIcon, new OrionFlexModsNavigationScreenAction.GuestReadyToReview(experienceId, guestIds, selectedTime, modificationType, facilityInfo, internalDeepLinks.getString(new OrionInternalDeepLinks.Links.MyGenieDay(OrionInternalDeepLinks.Links.MyGenieDay.TAB_DAY, false, 2, null)), internalDeepLinks.getString(new OrionInternalDeepLinks.Links.MyGenieDay(OrionInternalDeepLinks.Links.MyGenieDay.TAB_TIP, false, 2, null)), false, originalPlan, orionFlex)));
                c navigator = screenNavigationHelper.getNavigator();
                if (navigator != null && (bVarW = navigator.w(intentCreateIntent)) != null && (bVarW2 = bVarW.w(d.STACK)) != null && (bVarWithAnimations = bVarW2.withAnimations(new f())) != null && (bVarV = bVarWithAnimations.v(OrionFlexModsReviewAndConfirmActivity.MODS_FLOW_REVIEW_CONFIRM_ACTIVITY_REQUEST_CODE)) != null) {
                    bVarV.navigate();
                }
                screenNavigationHelper.getNavigator();
            }
        };
    }

    @NotNull
    public final OrionFlexModsNavigationMachineProvider providesOrionNavigationMachineProvider() {
        return new OrionFlexModsNavigationMachineProvider();
    }
}
