package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.di;

import android.content.Context;
import androidx.appcompat.app.d;
import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionDefaultImageAssetHelper;
import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionImageAssetHelper;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGetUserEligibilityUseCase;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.navigation.OrionFlexModsChangePartyActivityNavigator;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.navigation.OrionFlexModsChangePartyScreenNavigator;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboardingImpl;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.flex.mods.review_and_confirm.OrionFlexModsReviewAndConfirmNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionGuestEligibilityChecker;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionGuestEligibilityCheckerImpl;
import com.disney.wdpro.ma.support.core.common.DefaultMANavigationIconFactory;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.di.DefaultPeptasiaIconColor;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.ma.view_commons.helpers.MASnowballHeaderHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u001c\u001a(\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017j\u0002`\u001a0\u0014j\u0002`\u001bH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010#\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0001¢\u0006\u0004\b!\u0010\"J\u000f\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b%\u0010&J\u0017\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b-\u0010.J\u0017\u00103\u001a\u0002002\u0006\u0010/\u001a\u00020\u0010H\u0001¢\u0006\u0004\b1\u00102J\u0017\u00107\u001a\u0002062\u0006\u00105\u001a\u000204H\u0007¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00109¨\u0006:"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/di/OrionFlexModsReviewAndConfirmActivityModule;", "", "Landroidx/appcompat/app/d;", "activity", "<init>", "(Landroidx/appcompat/app/d;)V", "Landroid/content/Context;", "context", "", "provideDefaultPeptasiaIconColor", "(Landroid/content/Context;)I", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "defaultImageLoader", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "provideImageLoader", "(Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;)Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "providesNavigationProvider$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "providesNavigationProvider", "Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionScreenActionModifier;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmNavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/review_and_confirm/OrionFlexModsReviewAndConfirmGraphActionController;", "provideOrionFlexModGraphActionController", "()Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetUserEligibilityUseCase;", "getUserEligibilityUseCase", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionGuestEligibilityChecker;", "provideGuestEligibilityChecker$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetUserEligibilityUseCase;)Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionGuestEligibilityChecker;", "provideGuestEligibilityChecker", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "provideMAHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboardingImpl;", "genieOnboardingImpl", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "provideOrionGenieOnboarding", "(Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboardingImpl;)Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "provideMANavigationIconFactory", "()Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "helper", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/navigation/OrionFlexModsChangePartyScreenNavigator;", "provideOrionChangePartyScreenNavigator$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/navigation/OrionFlexModsChangePartyScreenNavigator;", "provideOrionChangePartyScreenNavigator", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionDefaultImageAssetHelper;", "defaultImageAssetHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionImageAssetHelper;", "provideOrionImageAssetHelper", "(Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionDefaultImageAssetHelper;)Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionImageAssetHelper;", "Landroidx/appcompat/app/d;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexModsReviewAndConfirmActivityModule {
    public static final int $stable = 8;

    @NotNull
    private final d activity;

    public OrionFlexModsReviewAndConfirmActivityModule(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        this.activity = dVar;
    }

    @DefaultPeptasiaIconColor
    public final int provideDefaultPeptasiaIconColor(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getColor(R.color.hyperion_color_cool_grey_600);
    }

    @NotNull
    public final OrionGuestEligibilityChecker provideGuestEligibilityChecker$orion_ui_release(@NotNull OrionGetUserEligibilityUseCase getUserEligibilityUseCase) {
        Intrinsics.checkNotNullParameter(getUserEligibilityUseCase, "getUserEligibilityUseCase");
        return new OrionGuestEligibilityCheckerImpl(getUserEligibilityUseCase);
    }

    @NotNull
    public final MAImageLoader provideImageLoader(@NotNull MADefaultImageLoader defaultImageLoader) {
        Intrinsics.checkNotNullParameter(defaultImageLoader, "defaultImageLoader");
        return defaultImageLoader;
    }

    @NotNull
    public final MAHeaderHelper provideMAHeaderHelper() {
        return new MASnowballHeaderHelper(this.activity);
    }

    @NotNull
    public final MANavigationIconFactory provideMANavigationIconFactory() {
        return new DefaultMANavigationIconFactory();
    }

    @NotNull
    public final OrionFlexModsChangePartyScreenNavigator provideOrionChangePartyScreenNavigator$orion_ui_release(@NotNull ScreenNavigationHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        return new OrionFlexModsChangePartyActivityNavigator(this.activity, helper);
    }

    @NotNull
    public final MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexModsReviewAndConfirmNavigationScreenAction>> provideOrionFlexModGraphActionController() {
        MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexModsReviewAndConfirmNavigationScreenAction>> mAGraphActionController = this.activity;
        Intrinsics.checkNotNull(mAGraphActionController, "null cannot be cast to non-null type com.disney.wdpro.ma.support.navigation.MAGraphActionController<com.disney.wdpro.ma.support.navigation.MAGraphAction, com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier, com.disney.wdpro.ma.support.navigation.MANavigationFlow<com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType, com.disney.wdpro.ma.orion.ui.navigation.flex.mods.review_and_confirm.OrionFlexModsReviewAndConfirmNavigationScreenAction>>");
        return mAGraphActionController;
    }

    @NotNull
    public final OrionGenieOnboarding provideOrionGenieOnboarding(@NotNull OrionGenieOnboardingImpl genieOnboardingImpl) {
        Intrinsics.checkNotNullParameter(genieOnboardingImpl, "genieOnboardingImpl");
        return genieOnboardingImpl;
    }

    @NotNull
    public final OrionImageAssetHelper provideOrionImageAssetHelper(@NotNull OrionDefaultImageAssetHelper defaultImageAssetHelper) {
        Intrinsics.checkNotNullParameter(defaultImageAssetHelper, "defaultImageAssetHelper");
        return defaultImageAssetHelper;
    }

    @NotNull
    public final ScreenNavigationHelper providesNavigationProvider$orion_ui_release() {
        ScreenNavigationHelper screenNavigationHelper = this.activity;
        Intrinsics.checkNotNull(screenNavigationHelper, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper");
        return screenNavigationHelper;
    }
}
