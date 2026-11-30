package com.disney.wdpro.ma.orion.ui.party.cancel.di.activity;

import android.content.Context;
import androidx.appcompat.app.d;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboardingImpl;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import com.disney.wdpro.ma.support.core.common.DefaultMANavigationIconFactory;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.ma.support.images.peptasia.di.DefaultPeptasiaIconColor;
import com.disney.wdpro.ma.support.itinerary.cache.MADetailsEntitlementItineraryRepositoryImpl;
import com.disney.wdpro.ma.support.itinerary.cache.MADetailsEntitlementRepository;
import com.disney.wdpro.ma.support.itinerary.cache.mapper.DlrGuestToEntitlementGuestDetailsMapper;
import com.disney.wdpro.ma.support.itinerary.cache.mapper.MALineEntitlementToEntitlementDetailsMapper;
import com.disney.wdpro.ma.support.itinerary.cache.mapper.WdwGuestToEntitlementGuestDetailsMapper;
import com.disney.wdpro.ma.support.itinerary.cache.provider.MADefaultEntitlementGuestDetailsProvider;
import com.disney.wdpro.ma.support.itinerary.cache.provider.MAEntitlementGuestDetailsProvider;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.ma.view_commons.helpers.MASnowballHeaderHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010$\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0001¢\u0006\u0004\b\"\u0010#J'\u0010,\u001a\u00020)2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0001¢\u0006\u0004\b*\u0010+J\u0017\u00100\u001a\u00020/2\u0006\u0010.\u001a\u00020-H\u0007¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/di/activity/OrionCancelPartyActivityModule;", "", "Landroidx/appcompat/app/d;", "activity", "<init>", "(Landroidx/appcompat/app/d;)V", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "provideMAHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "provideMANavigationIconFactory", "()Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "Landroid/content/Context;", "context", "", "provideDefaultPeptasiaIconColor", "(Landroid/content/Context;)I", "Landroidx/fragment/app/r;", "provideBannerParentActivity$orion_ui_release", "()Landroidx/fragment/app/r;", "provideBannerParentActivity", "Landroidx/lifecycle/u;", "provideBannerLifecycleOwner$orion_ui_release", "()Landroidx/lifecycle/u;", "provideBannerLifecycleOwner", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "itineraryCacheApiClient", "Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/MALineEntitlementToEntitlementDetailsMapper;", "responseMapper", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/itinerary/cache/MADetailsEntitlementRepository;", "provideMADetailsEntitlementRepository$orion_ui_release", "(Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/MALineEntitlementToEntitlementDetailsMapper;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/analytics/o;)Lcom/disney/wdpro/ma/support/itinerary/cache/MADetailsEntitlementRepository;", "provideMADetailsEntitlementRepository", "Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/WdwGuestToEntitlementGuestDetailsMapper;", "wdwGuestMapper", "Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/DlrGuestToEntitlementGuestDetailsMapper;", "dlrGuestMapper", "Lcom/disney/wdpro/ma/support/itinerary/cache/provider/MAEntitlementGuestDetailsProvider;", "provideMAEntitlementGuestDetailsProvider$orion_ui_release", "(Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/WdwGuestToEntitlementGuestDetailsMapper;Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/DlrGuestToEntitlementGuestDetailsMapper;)Lcom/disney/wdpro/ma/support/itinerary/cache/provider/MAEntitlementGuestDetailsProvider;", "provideMAEntitlementGuestDetailsProvider", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboardingImpl;", "genieOnboardingImpl", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "provideOrionGenieOnboarding", "(Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboardingImpl;)Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "Landroidx/appcompat/app/d;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionCancelPartyActivityModule {
    public static final int $stable = 8;

    @NotNull
    private final d activity;

    public OrionCancelPartyActivityModule(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        this.activity = dVar;
    }

    @BannerOwnerLifecycle
    @NotNull
    public final u provideBannerLifecycleOwner$orion_ui_release() {
        return this.activity.getLifecycle();
    }

    @BannerParentActivity
    @NotNull
    public final r provideBannerParentActivity$orion_ui_release() {
        return this.activity;
    }

    @DefaultPeptasiaIconColor
    public final int provideDefaultPeptasiaIconColor(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getColor(R.color.hyperion_color_cool_grey_600);
    }

    @NotNull
    public final MADetailsEntitlementRepository provideMADetailsEntitlementRepository$orion_ui_release(@NotNull ItineraryCacheApiClient itineraryCacheApiClient, @NotNull MALineEntitlementToEntitlementDetailsMapper responseMapper, @NotNull n parkAppConfiguration, @NotNull o crashHelper) {
        Intrinsics.checkNotNullParameter(itineraryCacheApiClient, "itineraryCacheApiClient");
        Intrinsics.checkNotNullParameter(responseMapper, "responseMapper");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        return new MADetailsEntitlementItineraryRepositoryImpl(itineraryCacheApiClient, responseMapper, parkAppConfiguration, crashHelper);
    }

    @NotNull
    public final MAEntitlementGuestDetailsProvider provideMAEntitlementGuestDetailsProvider$orion_ui_release(@NotNull n parkAppConfiguration, @NotNull WdwGuestToEntitlementGuestDetailsMapper wdwGuestMapper, @NotNull DlrGuestToEntitlementGuestDetailsMapper dlrGuestMapper) {
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(wdwGuestMapper, "wdwGuestMapper");
        Intrinsics.checkNotNullParameter(dlrGuestMapper, "dlrGuestMapper");
        return new MADefaultEntitlementGuestDetailsProvider(parkAppConfiguration, wdwGuestMapper, dlrGuestMapper);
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
    public final OrionGenieOnboarding provideOrionGenieOnboarding(@NotNull OrionGenieOnboardingImpl genieOnboardingImpl) {
        Intrinsics.checkNotNullParameter(genieOnboardingImpl, "genieOnboardingImpl");
        return genieOnboardingImpl;
    }
}
