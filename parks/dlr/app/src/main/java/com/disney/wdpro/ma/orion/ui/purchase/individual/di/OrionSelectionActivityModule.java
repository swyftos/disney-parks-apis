package com.disney.wdpro.ma.orion.ui.purchase.individual.di;

import android.content.Context;
import androidx.appcompat.app.d;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.coroutines.MAKotlinCoroutinesDispatchers;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionUserEligibility;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGetUserEligibilityUseCase;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboardingImpl;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.individual.OrionIndividualNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyActivityNavigator;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyScreenNavigator;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionGuestEligibilityChecker;
import com.disney.wdpro.ma.orion.ui.purchase.individual.validation.OrionIntroScreenNavigationValidator;
import com.disney.wdpro.ma.orion.ui.purchase.individual.validation.OrionIntroScreenNavigationValidatorImpl;
import com.disney.wdpro.ma.support.core.common.DefaultMANavigationIconFactory;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.di.DefaultPeptasiaIconColor;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.ma.view_commons.helpers.MASnowballHeaderHelper;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b#\u0010$J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b+\u0010,J5\u00105\u001a(\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020200j\u0002`30-j\u0002`4H\u0007¢\u0006\u0004\b5\u00106J\u0017\u0010;\u001a\u0002082\u0006\u00107\u001a\u00020\u0012H\u0001¢\u0006\u0004\b9\u0010:J\u000f\u0010>\u001a\u00020\u0004H\u0001¢\u0006\u0004\b<\u0010=J\u000f\u0010B\u001a\u00020?H\u0001¢\u0006\u0004\b@\u0010AR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010CR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010D¨\u0006E"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/individual/di/OrionSelectionActivityModule;", "", "Landroidx/appcompat/app/d;", "activity", "Lcom/disney/wdpro/aligator/c;", "navigator", "<init>", "(Landroidx/appcompat/app/d;Lcom/disney/wdpro/aligator/c;)V", "Landroid/content/Context;", "context", "", "provideDefaultPeptasiaIconColor", "(Landroid/content/Context;)I", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "defaultImageLoader", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "provideImageLoader", "(Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;)Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "providesNavigationProvider$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "providesNavigationProvider", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/validation/OrionIntroScreenNavigationValidatorImpl;", "impl", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/validation/OrionIntroScreenNavigationValidator;", "providesIntroNavigationValidator$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/purchase/individual/validation/OrionIntroScreenNavigationValidatorImpl;)Lcom/disney/wdpro/ma/orion/ui/purchase/individual/validation/OrionIntroScreenNavigationValidator;", "providesIntroNavigationValidator", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetUserEligibilityUseCase;", "getUserEligibilityUseCase", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionGuestEligibilityChecker;", "provideGuestEligibilityChecker$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetUserEligibilityUseCase;)Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/guest/OrionGuestEligibilityChecker;", "provideGuestEligibilityChecker", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "provideMAHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboardingImpl;", "genieOnboardingImpl", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "provideOrionGenieOnboarding", "(Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboardingImpl;)Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "provideMANavigationIconFactory", "()Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionScreenActionModifier;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationScreenAction;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualNavigationFlow;", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/individual/OrionIndividualGraphActionController;", "provideOrionGraphActionController", "()Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "helper", "Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionChangePartyScreenNavigator;", "provideOrionChangePartyScreenNavigator$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)Lcom/disney/wdpro/ma/orion/ui/party/change/navigation/OrionChangePartyScreenNavigator;", "provideOrionChangePartyScreenNavigator", "provideNavigator$orion_ui_release", "()Lcom/disney/wdpro/aligator/c;", "provideNavigator", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "provideMADispatchers$orion_ui_release", "()Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "provideMADispatchers", "Landroidx/appcompat/app/d;", "Lcom/disney/wdpro/aligator/c;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionSelectionActivityModule {
    public static final int $stable = 8;

    @NotNull
    private final d activity;

    @NotNull
    private final c navigator;

    public OrionSelectionActivityModule(@NotNull d dVar, @NotNull c cVar) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        this.activity = dVar;
        this.navigator = cVar;
    }

    @DefaultPeptasiaIconColor
    public final int provideDefaultPeptasiaIconColor(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getColor(R.color.hyperion_color_cool_grey_600);
    }

    @NotNull
    public final OrionGuestEligibilityChecker provideGuestEligibilityChecker$orion_ui_release(@NotNull final OrionGetUserEligibilityUseCase getUserEligibilityUseCase) {
        Intrinsics.checkNotNullParameter(getUserEligibilityUseCase, "getUserEligibilityUseCase");
        return new OrionGuestEligibilityChecker() { // from class: com.disney.wdpro.ma.orion.ui.purchase.individual.di.OrionSelectionActivityModule$provideGuestEligibilityChecker$1
            @Override // com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionGuestEligibilityChecker
            public Object verifyGuest(Continuation<? super Result<OrionUserEligibility>> continuation) {
                return q0.g(new OrionSelectionActivityModule$provideGuestEligibilityChecker$1$verifyGuest$2(getUserEligibilityUseCase, null), continuation);
            }
        };
    }

    @NotNull
    public final MAImageLoader provideImageLoader(@NotNull MADefaultImageLoader defaultImageLoader) {
        Intrinsics.checkNotNullParameter(defaultImageLoader, "defaultImageLoader");
        return defaultImageLoader;
    }

    @NotNull
    public final MADispatchers provideMADispatchers$orion_ui_release() {
        return new MAKotlinCoroutinesDispatchers();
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
    /* JADX INFO: renamed from: provideNavigator$orion_ui_release, reason: from getter */
    public final c getNavigator() {
        return this.navigator;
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
    public final MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction>> provideOrionGraphActionController() {
        MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionIndividualNavigationScreenAction>> mAGraphActionController = this.activity;
        Intrinsics.checkNotNull(mAGraphActionController, "null cannot be cast to non-null type com.disney.wdpro.ma.support.navigation.MAGraphActionController<com.disney.wdpro.ma.support.navigation.MAGraphAction, com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier, com.disney.wdpro.ma.support.navigation.MANavigationFlow<com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType, com.disney.wdpro.ma.orion.ui.navigation.purchase.individual.OrionIndividualNavigationScreenAction>>");
        return mAGraphActionController;
    }

    @NotNull
    public final OrionIntroScreenNavigationValidator providesIntroNavigationValidator$orion_ui_release(@NotNull OrionIntroScreenNavigationValidatorImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final ScreenNavigationHelper providesNavigationProvider$orion_ui_release() {
        ScreenNavigationHelper screenNavigationHelper = this.activity;
        Intrinsics.checkNotNull(screenNavigationHelper, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper");
        return screenNavigationHelper;
    }
}
