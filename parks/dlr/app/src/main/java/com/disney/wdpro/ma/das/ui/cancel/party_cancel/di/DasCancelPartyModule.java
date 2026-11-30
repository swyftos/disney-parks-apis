package com.disney.wdpro.ma.das.ui.cancel.party_cancel.di;

import android.content.ActivityNotFoundException;
import android.content.Context;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.ma.das.domain.common.DasGuestAccountTypeHelper;
import com.disney.wdpro.ma.das.domain.common.DasGuestNameFormatter;
import com.disney.wdpro.ma.das.domain.common.DefaultDasGuestAccountTypeHelper;
import com.disney.wdpro.ma.das.domain.common.DefaultDasGuestNameFormatter;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.accessibility.DasCancelPartyAccessibilityMessageHelper;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.config.DasCancelPartyScreenConfig;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.factory.DasCancelPartyViewTypeFactory;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.manager.DasCancelPartyManager;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.DasCancelPartyFragment;
import com.disney.wdpro.ma.das.ui.common.config.DasFlowConfiguration;
import com.disney.wdpro.ma.das.ui.common.config.DasUIComponentConfigProvider;
import com.disney.wdpro.ma.das.ui.common.config.DefaultDasFlowConfiguration;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import com.disney.wdpro.ma.support.choose_party.sorting.MADefaultGuestPriorityMapSortingProvider;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import com.disney.wdpro.ma.support.itinerary.cache.MADetailsEntitlementItineraryRepositoryImpl;
import com.disney.wdpro.ma.support.itinerary.cache.MADetailsEntitlementRepository;
import com.disney.wdpro.ma.support.itinerary.cache.mapper.MALineEntitlementToEntitlementDetailsMapper;
import com.disney.wdpro.ma.support.itinerary.cache.provider.MADefaultEntitlementGuestDetailsProvider;
import com.disney.wdpro.ma.support.itinerary.cache.provider.MAEntitlementGuestDetailsProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MADisplayMessageViewTypeFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickySectionTitleViewTypeFactory;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfigFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;
import sk0.a;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J=\u0010$\u001a\u00020#2\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b$\u0010%J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b)\u0010*J\u0017\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b.\u0010/J\u0017\u00103\u001a\u0002022\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\b3\u00104J\u0017\u0010:\u001a\u0002072\u0006\u00106\u001a\u000205H\u0001¢\u0006\u0004\b8\u00109J\u0017\u0010>\u001a\u00020;2\u0006\u00106\u001a\u000205H\u0001¢\u0006\u0004\b<\u0010=J\u0017\u0010B\u001a\u00020?2\u0006\u00106\u001a\u000205H\u0001¢\u0006\u0004\b@\u0010AJ\u0017\u0010G\u001a\u00020D2\u0006\u0010C\u001a\u00020\u0015H\u0001¢\u0006\u0004\bE\u0010FJ\u0015\u0010L\u001a\b\u0012\u0004\u0012\u00020I0HH\u0001¢\u0006\u0004\bJ\u0010KJ\u0017\u0010Q\u001a\u00020N2\u0006\u0010\u0007\u001a\u00020MH\u0001¢\u0006\u0004\bO\u0010P¨\u0006R"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/di/DasCancelPartyModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ma/das/ui/common/config/DasFlowConfiguration;", "dasFlowConfiguration", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickySectionTitleViewTypeFactory;", "stickyTitleFactory", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;", "displayMessageFactory", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfigFactory;", "containerConfigFactory", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/accessibility/DasCancelPartyAccessibilityMessageHelper;", "accessibilityMessageHelper", "Lcom/disney/wdpro/ma/das/ui/common/config/DasUIComponentConfigProvider;", "uiComponentConfigProvider", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/factory/DasCancelPartyViewTypeFactory;", "provideCancelPartyViewTypeFactory", "(Landroid/content/Context;Lcom/disney/wdpro/ma/das/ui/common/config/DasFlowConfiguration;Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickySectionTitleViewTypeFactory;Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfigFactory;Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/accessibility/DasCancelPartyAccessibilityMessageHelper;Lcom/disney/wdpro/ma/das/ui/common/config/DasUIComponentConfigProvider;)Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/factory/DasCancelPartyViewTypeFactory;", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;", "provideSortingProvider", "()Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;", "Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;", "dasDestination", "Lsk0/a;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/ItineraryCacheApiClient;", "itineraryCacheApiClient", "Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/MALineEntitlementToEntitlementDetailsMapper;", "responseMapper", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/itinerary/cache/MADetailsEntitlementRepository;", "provideMADetailsEntitlementRepository", "(Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;Lsk0/a;Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/MALineEntitlementToEntitlementDetailsMapper;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/analytics/o;)Lcom/disney/wdpro/ma/support/itinerary/cache/MADetailsEntitlementRepository;", "Lcom/disney/wdpro/ma/support/itinerary/cache/provider/MADefaultEntitlementGuestDetailsProvider;", "provider", "Lcom/disney/wdpro/ma/support/itinerary/cache/provider/MAEntitlementGuestDetailsProvider;", "provideEntitlementGuestDetailsProvider", "(Lcom/disney/wdpro/ma/support/itinerary/cache/provider/MADefaultEntitlementGuestDetailsProvider;)Lcom/disney/wdpro/ma/support/itinerary/cache/provider/MAEntitlementGuestDetailsProvider;", "Lcom/disney/wdpro/ma/das/domain/common/DefaultDasGuestAccountTypeHelper;", "helper", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestAccountTypeHelper;", "provideDasGuestAccountTypeHelper", "(Lcom/disney/wdpro/ma/das/domain/common/DefaultDasGuestAccountTypeHelper;)Lcom/disney/wdpro/ma/das/domain/common/DasGuestAccountTypeHelper;", "Lcom/disney/wdpro/ma/das/domain/common/DefaultDasGuestNameFormatter;", "formatter", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestNameFormatter;", "provideDasGuestNameFormatter", "(Lcom/disney/wdpro/ma/das/domain/common/DefaultDasGuestNameFormatter;)Lcom/disney/wdpro/ma/das/domain/common/DasGuestNameFormatter;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyFragment;", "fragment", "Landroidx/fragment/app/r;", "provideBannerParentActivity$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyFragment;)Landroidx/fragment/app/r;", "provideBannerParentActivity", "Landroidx/lifecycle/u;", "provideBannerLifecycleOwner$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyFragment;)Landroidx/lifecycle/u;", "provideBannerLifecycleOwner", "", "provideCallingClass$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/ui/DasCancelPartyFragment;)Ljava/lang/String;", "provideCallingClass", "sortingProvider", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/manager/DasCancelPartyManager;", "provideDasCancelPartyManager$ma_das_ui_release", "(Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;)Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/manager/DasCancelPartyManager;", "provideDasCancelPartyManager", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "providePixelDimensionTransformer$ma_das_ui_release", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "providePixelDimensionTransformer", "Lcom/disney/wdpro/ma/das/ui/common/config/DefaultDasFlowConfiguration;", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/config/DasCancelPartyScreenConfig;", "provideCancelPartyScreenConfig$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/common/config/DefaultDasFlowConfiguration;)Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/config/DasCancelPartyScreenConfig;", "provideCancelPartyScreenConfig", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasCancelPartyModule {
    public static final int $stable = 0;

    @BannerOwnerLifecycle
    @NotNull
    public final u provideBannerLifecycleOwner$ma_das_ui_release(@NotNull DasCancelPartyFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        u lifecycle = fragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    @BannerParentActivity
    @NotNull
    public final r provideBannerParentActivity$ma_das_ui_release(@NotNull DasCancelPartyFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        r activity = fragment.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new ActivityNotFoundException();
    }

    @MACallingClass
    @NotNull
    public final String provideCallingClass$ma_das_ui_release(@NotNull DasCancelPartyFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        String simpleName = fragment.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final DasCancelPartyScreenConfig provideCancelPartyScreenConfig$ma_das_ui_release(@NotNull DefaultDasFlowConfiguration dasFlowConfiguration) {
        Intrinsics.checkNotNullParameter(dasFlowConfiguration, "dasFlowConfiguration");
        return dasFlowConfiguration.getCancelPartyScreenConfig();
    }

    @NotNull
    public final DasCancelPartyViewTypeFactory provideCancelPartyViewTypeFactory(@NotNull Context context, @NotNull DasFlowConfiguration dasFlowConfiguration, @NotNull MAStickySectionTitleViewTypeFactory stickyTitleFactory, @NotNull MADisplayMessageViewTypeFactory displayMessageFactory, @NotNull MAContainerConfigFactory containerConfigFactory, @NotNull DasCancelPartyAccessibilityMessageHelper accessibilityMessageHelper, @NotNull DasUIComponentConfigProvider uiComponentConfigProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dasFlowConfiguration, "dasFlowConfiguration");
        Intrinsics.checkNotNullParameter(stickyTitleFactory, "stickyTitleFactory");
        Intrinsics.checkNotNullParameter(displayMessageFactory, "displayMessageFactory");
        Intrinsics.checkNotNullParameter(containerConfigFactory, "containerConfigFactory");
        Intrinsics.checkNotNullParameter(accessibilityMessageHelper, "accessibilityMessageHelper");
        Intrinsics.checkNotNullParameter(uiComponentConfigProvider, "uiComponentConfigProvider");
        return new DasCancelPartyViewTypeFactory(context, dasFlowConfiguration.getCancelPartyScreenConfig(), stickyTitleFactory, displayMessageFactory, containerConfigFactory, accessibilityMessageHelper, uiComponentConfigProvider);
    }

    @NotNull
    public final DasCancelPartyManager provideDasCancelPartyManager$ma_das_ui_release(@NotNull MAGuestPriorityMapSortingProvider sortingProvider) {
        Intrinsics.checkNotNullParameter(sortingProvider, "sortingProvider");
        return new DasCancelPartyManager(sortingProvider);
    }

    @NotNull
    public final DasGuestAccountTypeHelper provideDasGuestAccountTypeHelper(@NotNull DefaultDasGuestAccountTypeHelper helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        return helper;
    }

    @NotNull
    public final DasGuestNameFormatter provideDasGuestNameFormatter(@NotNull DefaultDasGuestNameFormatter formatter) {
        Intrinsics.checkNotNullParameter(formatter, "formatter");
        return formatter;
    }

    @NotNull
    public final MAEntitlementGuestDetailsProvider provideEntitlementGuestDetailsProvider(@NotNull MADefaultEntitlementGuestDetailsProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return provider;
    }

    @NotNull
    public final MADetailsEntitlementRepository provideMADetailsEntitlementRepository(@NotNull DasDestination dasDestination, @NotNull a<ItineraryCacheApiClient> itineraryCacheApiClient, @NotNull MALineEntitlementToEntitlementDetailsMapper responseMapper, @NotNull n parkAppConfiguration, @NotNull o crashHelper) {
        Intrinsics.checkNotNullParameter(dasDestination, "dasDestination");
        Intrinsics.checkNotNullParameter(itineraryCacheApiClient, "itineraryCacheApiClient");
        Intrinsics.checkNotNullParameter(responseMapper, "responseMapper");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        if (dasDestination == DasDestination.HKDL) {
            return new NoOpMADetailsEntitlementRepository();
        }
        Object obj = itineraryCacheApiClient.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return new MADetailsEntitlementItineraryRepositoryImpl((ItineraryCacheApiClient) obj, responseMapper, parkAppConfiguration, crashHelper);
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> providePixelDimensionTransformer$ma_das_ui_release() {
        return new MADimensionToPixelTransformer();
    }

    @NotNull
    public final MAGuestPriorityMapSortingProvider provideSortingProvider() {
        return new MADefaultGuestPriorityMapSortingProvider();
    }
}
