package com.disney.wdpro.ma.orion.ui.hub.di;

import android.content.Context;
import androidx.appcompat.app.d;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.ma.orion.hub.OrionHubActions;
import com.disney.wdpro.ma.orion.hub.OrionHubFactory;
import com.disney.wdpro.ma.orion.hub.OrionHubTabSource;
import com.disney.wdpro.ma.orion.hub.OrionHubTabType;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionExperienceTimeFragment;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboardingImpl;
import com.disney.wdpro.ma.orion.ui.hub.OrionDefaultHubFactory;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.di.DefaultPeptasiaIconColor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/hub/di/OrionHubModule;", "", "Landroidx/appcompat/app/d;", "activity", "<init>", "(Landroidx/appcompat/app/d;)V", "Landroid/content/Context;", "context", "", "provideDefaultPeptasiaIconColor", "(Landroid/content/Context;)I", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "defaultImageLoader", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "provideImageLoader", "(Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;)Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "providesNavigationProvider$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "providesNavigationProvider", "Lcom/disney/wdpro/ma/orion/ui/hub/OrionDefaultHubFactory;", "defaultHubFactory", "Lcom/disney/wdpro/ma/orion/hub/OrionHubFactory;", "provideOrionHubFactory", "(Lcom/disney/wdpro/ma/orion/ui/hub/OrionDefaultHubFactory;)Lcom/disney/wdpro/ma/orion/hub/OrionHubFactory;", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboardingImpl;", "genieOnboardingImpl", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "provideOrionGenieOnboarding", "(Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboardingImpl;)Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "Lcom/disney/wdpro/ma/orion/hub/OrionHubActions;", "provideOrionHubActions", "()Lcom/disney/wdpro/ma/orion/hub/OrionHubActions;", "Lcom/disney/wdpro/ma/orion/hub/OrionHubTabSource;", "provideExperienceTabSource", "()Lcom/disney/wdpro/ma/orion/hub/OrionHubTabSource;", "Landroidx/appcompat/app/d;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionHubModule {
    public static final int $stable = 8;

    @NotNull
    private final d activity;

    public OrionHubModule(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        this.activity = dVar;
    }

    @DefaultPeptasiaIconColor
    public final int provideDefaultPeptasiaIconColor(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getColor(R.color.hyperion_color_cool_grey_600);
    }

    @NotNull
    public final OrionHubTabSource provideExperienceTabSource() {
        return new OrionHubTabSource() { // from class: com.disney.wdpro.ma.orion.ui.hub.di.OrionHubModule.provideExperienceTabSource.1
            public Fragment createFragment() {
                return new OrionExperienceTimeFragment();
            }

            public OrionHubTabType getType() {
                return OrionHubTabType.TIP_BOARD;
            }
        };
    }

    @NotNull
    public final MAImageLoader provideImageLoader(@NotNull MADefaultImageLoader defaultImageLoader) {
        Intrinsics.checkNotNullParameter(defaultImageLoader, "defaultImageLoader");
        return defaultImageLoader;
    }

    @NotNull
    public final OrionGenieOnboarding provideOrionGenieOnboarding(@NotNull OrionGenieOnboardingImpl genieOnboardingImpl) {
        Intrinsics.checkNotNullParameter(genieOnboardingImpl, "genieOnboardingImpl");
        return genieOnboardingImpl;
    }

    @NotNull
    public final OrionHubActions provideOrionHubActions() {
        OrionHubActions orionHubActions = this.activity;
        Intrinsics.checkNotNull(orionHubActions, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.hub.OrionHubActions");
        return orionHubActions;
    }

    @NotNull
    public final OrionHubFactory provideOrionHubFactory(@NotNull OrionDefaultHubFactory defaultHubFactory) {
        Intrinsics.checkNotNullParameter(defaultHubFactory, "defaultHubFactory");
        return defaultHubFactory;
    }

    @NotNull
    public final ScreenNavigationHelper providesNavigationProvider$orion_ui_release() {
        ScreenNavigationHelper screenNavigationHelper = this.activity;
        Intrinsics.checkNotNull(screenNavigationHelper, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper");
        return screenNavigationHelper;
    }
}
