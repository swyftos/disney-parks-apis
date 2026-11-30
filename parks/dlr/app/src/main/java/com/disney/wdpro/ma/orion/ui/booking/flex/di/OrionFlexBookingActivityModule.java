package com.disney.wdpro.ma.orion.ui.booking.flex.di;

import android.content.Context;
import androidx.appcompat.app.d;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGetUserEligibilityUseCase;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboardingImpl;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.flex.booking.OrionFlexBookingNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyActivityNavigator;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyScreenNavigator;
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
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b#\u0010$J5\u0010-\u001a(\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020*0(j\u0002`+0%j\u0002`,H\u0007¢\u0006\u0004\b-\u0010.J\u0017\u00103\u001a\u0002002\u0006\u0010/\u001a\u00020\u0010H\u0001¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00104¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booking/flex/di/OrionFlexBookingActivityModule;", "", "Landroidx/appcompat/app/d;", "activity", "<init>", "(Landroidx/appcompat/app/d;)V", "Landroid/content/Context;", "context", "", "provideDefaultPeptasiaIconColor", "(Landroid/content/Context;)I", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "defaultImageLoader", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "provideImageLoader", "(Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;)Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "providesNavigationProvider$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "providesNavigationProvider", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetUserEligibilityUseCase;", "getUserEligibilityUseCase", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionGuestEligibilityChecker;", "provideGuestEligibilityChecker$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetUserEligibilityUseCase;)Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionGuestEligibilityChecker;", "provideGuestEligibilityChecker", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "provideMAHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboardingImpl;", "genieOnboardingImpl", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "provideOrionGenieOnboarding", "(Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboardingImpl;)Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "provideMANavigationIconFactory", "()Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionScreenActionModifier;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingNavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/booking/OrionFlexBookingGraphActionController;", "provideOrionGraphActionController", "()Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "helper", "Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionChangePartyScreenNavigator;", "provideOrionChangePartyScreenNavigator$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionChangePartyScreenNavigator;", "provideOrionChangePartyScreenNavigator", "Landroidx/appcompat/app/d;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexBookingActivityModule {
    public static final int $stable = 8;

    @NotNull
    private final d activity;

    public OrionFlexBookingActivityModule(@NotNull d dVar) {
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
    public final OrionChangePartyScreenNavigator provideOrionChangePartyScreenNavigator$orion_ui_release(@NotNull ScreenNavigationHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        return new OrionChangePartyActivityNavigator(this.activity, helper);
    }

    @NotNull
    public final OrionGenieOnboarding provideOrionGenieOnboarding(@NotNull OrionGenieOnboardingImpl genieOnboardingImpl) {
        Intrinsics.checkNotNullParameter(genieOnboardingImpl, "genieOnboardingImpl");
        return genieOnboardingImpl;
    }

    @NotNull
    public final MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>> provideOrionGraphActionController() {
        MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexBookingNavigationScreenAction>> mAGraphActionController = this.activity;
        Intrinsics.checkNotNull(mAGraphActionController, "null cannot be cast to non-null type com.disney.wdpro.ma.support.navigation.MAGraphActionController<com.disney.wdpro.ma.support.navigation.MAGraphAction, com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier, com.disney.wdpro.ma.support.navigation.MANavigationFlow<com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType, com.disney.wdpro.ma.orion.ui.navigation.flex.booking.OrionFlexBookingNavigationScreenAction>>");
        return mAGraphActionController;
    }

    @NotNull
    public final ScreenNavigationHelper providesNavigationProvider$orion_ui_release() {
        ScreenNavigationHelper screenNavigationHelper = this.activity;
        Intrinsics.checkNotNull(screenNavigationHelper, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper");
        return screenNavigationHelper;
    }
}
