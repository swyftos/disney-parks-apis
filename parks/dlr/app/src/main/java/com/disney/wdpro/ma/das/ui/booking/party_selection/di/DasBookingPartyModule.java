package com.disney.wdpro.ma.das.ui.booking.party_selection.di;

import android.content.ActivityNotFoundException;
import android.content.Context;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.ma.das.domain.common.DasBookingPartyUINameFormatter;
import com.disney.wdpro.ma.das.domain.common.DasGuestDisplayedTextFormatter;
import com.disney.wdpro.ma.das.domain.common.DasGuestNameFormatter;
import com.disney.wdpro.ma.das.domain.common.DefaultDasGuestNameFormatter;
import com.disney.wdpro.ma.das.ui.booking.jam.model.transformers.DasConflictTypeToDasJamConflictTypeTransformer;
import com.disney.wdpro.ma.das.ui.booking.party_selection.accessibility.DasBookingPartyAccessibilityMessageHelper;
import com.disney.wdpro.ma.das.ui.booking.party_selection.factory.DasBookingPartyViewTypeFactory;
import com.disney.wdpro.ma.das.ui.booking.party_selection.manager.DasBookingPartyManager;
import com.disney.wdpro.ma.das.ui.booking.party_selection.ui.DasBookingPartyFragment;
import com.disney.wdpro.ma.das.ui.common.config.DasFlowConfiguration;
import com.disney.wdpro.ma.das.ui.common.config.DasUIComponentConfigProvider;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import com.disney.wdpro.ma.das.ui.common.navigation.DasGraphActionControllerWithBackNavigation;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import com.disney.wdpro.ma.support.choose_party.sorting.MADefaultGuestPriorityMapSortingProvider;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MADisplayMessageViewTypeFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickySectionTitleViewTypeFactory;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfigFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.google.common.base.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010%\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0001¢\u0006\u0004\b#\u0010$J\u0017\u0010)\u001a\u00020&2\u0006\u0010!\u001a\u00020 H\u0001¢\u0006\u0004\b'\u0010(J\u0017\u0010-\u001a\u00020*2\u0006\u0010!\u001a\u00020 H\u0001¢\u0006\u0004\b+\u0010,J\u001b\u00101\u001a\u0006\u0012\u0002\b\u00030.2\u0006\u0010!\u001a\u00020 H\u0001¢\u0006\u0004\b/\u00100J\u000f\u00105\u001a\u000202H\u0001¢\u0006\u0004\b3\u00104J\u0017\u00109\u001a\u0002062\u0006\u0010!\u001a\u00020 H\u0001¢\u0006\u0004\b7\u00108J\u0015\u0010>\u001a\b\u0012\u0004\u0012\u00020;0:H\u0001¢\u0006\u0004\b<\u0010=J\u0017\u0010B\u001a\u00020A2\u0006\u0010@\u001a\u00020?H\u0007¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020DH\u0007¢\u0006\u0004\bF\u0010G¨\u0006H"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/di/DasBookingPartyModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickySectionTitleViewTypeFactory;", "stickyTitleFactory", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;", "displayMessageFactory", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfigFactory;", "containerConfigFactory", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/accessibility/DasBookingPartyAccessibilityMessageHelper;", "accessibilityMessageHelper", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestDisplayedTextFormatter;", "guestNameFormatter", "Lcom/disney/wdpro/ma/das/ui/common/config/DasFlowConfiguration;", "dasFlowConfiguration", "Lcom/disney/wdpro/ma/das/ui/common/config/DasUIComponentConfigProvider;", "uiComponentConfigProvider", "Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;", "dasDestination", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/factory/DasBookingPartyViewTypeFactory;", "provideBookingPartyViewTypeFactory", "(Landroid/content/Context;Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickySectionTitleViewTypeFactory;Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfigFactory;Lcom/disney/wdpro/ma/das/ui/booking/party_selection/accessibility/DasBookingPartyAccessibilityMessageHelper;Lcom/disney/wdpro/ma/das/domain/common/DasGuestDisplayedTextFormatter;Lcom/disney/wdpro/ma/das/ui/common/config/DasFlowConfiguration;Lcom/disney/wdpro/ma/das/ui/common/config/DasUIComponentConfigProvider;Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;)Lcom/disney/wdpro/ma/das/ui/booking/party_selection/factory/DasBookingPartyViewTypeFactory;", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;", "provideSortingProvider", "()Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;", "sortingProvider", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/manager/DasBookingPartyManager;", "provideDasBookingPartyManager", "(Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;)Lcom/disney/wdpro/ma/das/ui/booking/party_selection/manager/DasBookingPartyManager;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyFragment;", "fragment", "Landroidx/fragment/app/r;", "provideBannerParentActivity$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyFragment;)Landroidx/fragment/app/r;", "provideBannerParentActivity", "Landroidx/lifecycle/u;", "provideBannerLifecycleOwner$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyFragment;)Landroidx/lifecycle/u;", "provideBannerLifecycleOwner", "Lcom/disney/wdpro/ma/das/ui/common/navigation/DasGraphActionControllerWithBackNavigation;", "provideScreenActionController$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyFragment;)Lcom/disney/wdpro/ma/das/ui/common/navigation/DasGraphActionControllerWithBackNavigation;", "provideScreenActionController", "Ljava/lang/Class;", "provideNavigationClass$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyFragment;)Ljava/lang/Class;", "provideNavigationClass", "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/transformers/DasConflictTypeToDasJamConflictTypeTransformer;", "provideDasConflictTypeTransformer$ma_das_ui_release", "()Lcom/disney/wdpro/ma/das/ui/booking/jam/model/transformers/DasConflictTypeToDasJamConflictTypeTransformer;", "provideDasConflictTypeTransformer", "", "provideCallingClass$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/booking/party_selection/ui/DasBookingPartyFragment;)Ljava/lang/String;", "provideCallingClass", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "providePixelDimensionTransformer$ma_das_ui_release", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "providePixelDimensionTransformer", "Lcom/disney/wdpro/ma/das/domain/common/DefaultDasGuestNameFormatter;", "formatter", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestNameFormatter;", "provideDasGuestNameFormatter", "(Lcom/disney/wdpro/ma/das/domain/common/DefaultDasGuestNameFormatter;)Lcom/disney/wdpro/ma/das/domain/common/DasGuestNameFormatter;", "Lcom/disney/wdpro/ma/das/domain/common/DasBookingPartyUINameFormatter;", "uiFormatter", "provideDasBookingPartyUINameFormatter", "(Lcom/disney/wdpro/ma/das/domain/common/DasBookingPartyUINameFormatter;)Lcom/disney/wdpro/ma/das/domain/common/DasGuestDisplayedTextFormatter;", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasBookingPartyModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasBookingPartyModule.kt\ncom/disney/wdpro/ma/das/ui/booking/party_selection/di/DasBookingPartyModule\n+ 2 MAFragmentExtensions.kt\ncom/disney/wdpro/ma/view_commons/extensions/MAFragmentExtensionsKt\n*L\n1#1,113:1\n12#2,3:114\n*S KotlinDebug\n*F\n+ 1 DasBookingPartyModule.kt\ncom/disney/wdpro/ma/das/ui/booking/party_selection/di/DasBookingPartyModule\n*L\n89#1:114,3\n*E\n"})
public final class DasBookingPartyModule {
    public static final int $stable = 0;

    @BannerOwnerLifecycle
    @NotNull
    public final u provideBannerLifecycleOwner$ma_das_ui_release(@NotNull DasBookingPartyFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        u lifecycle = fragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    @BannerParentActivity
    @NotNull
    public final r provideBannerParentActivity$ma_das_ui_release(@NotNull DasBookingPartyFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        r activity = fragment.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new ActivityNotFoundException();
    }

    @NotNull
    public final DasBookingPartyViewTypeFactory provideBookingPartyViewTypeFactory(@NotNull Context context, @NotNull MAStickySectionTitleViewTypeFactory stickyTitleFactory, @NotNull MADisplayMessageViewTypeFactory displayMessageFactory, @NotNull MAContainerConfigFactory containerConfigFactory, @NotNull DasBookingPartyAccessibilityMessageHelper accessibilityMessageHelper, @NotNull DasGuestDisplayedTextFormatter guestNameFormatter, @NotNull DasFlowConfiguration dasFlowConfiguration, @NotNull DasUIComponentConfigProvider uiComponentConfigProvider, @NotNull DasDestination dasDestination) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickyTitleFactory, "stickyTitleFactory");
        Intrinsics.checkNotNullParameter(displayMessageFactory, "displayMessageFactory");
        Intrinsics.checkNotNullParameter(containerConfigFactory, "containerConfigFactory");
        Intrinsics.checkNotNullParameter(accessibilityMessageHelper, "accessibilityMessageHelper");
        Intrinsics.checkNotNullParameter(guestNameFormatter, "guestNameFormatter");
        Intrinsics.checkNotNullParameter(dasFlowConfiguration, "dasFlowConfiguration");
        Intrinsics.checkNotNullParameter(uiComponentConfigProvider, "uiComponentConfigProvider");
        Intrinsics.checkNotNullParameter(dasDestination, "dasDestination");
        return new DasBookingPartyViewTypeFactory(context, stickyTitleFactory, displayMessageFactory, containerConfigFactory, dasFlowConfiguration.getBookingPartyScreenConfig(), accessibilityMessageHelper, guestNameFormatter, uiComponentConfigProvider, dasDestination);
    }

    @MACallingClass
    @NotNull
    public final String provideCallingClass$ma_das_ui_release(@NotNull DasBookingPartyFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        String simpleName = fragment.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final DasBookingPartyManager provideDasBookingPartyManager(@NotNull MAGuestPriorityMapSortingProvider sortingProvider) {
        Intrinsics.checkNotNullParameter(sortingProvider, "sortingProvider");
        return new DasBookingPartyManager(sortingProvider);
    }

    @NotNull
    public final DasGuestDisplayedTextFormatter provideDasBookingPartyUINameFormatter(@NotNull DasBookingPartyUINameFormatter uiFormatter) {
        Intrinsics.checkNotNullParameter(uiFormatter, "uiFormatter");
        return uiFormatter;
    }

    @NotNull
    public final DasConflictTypeToDasJamConflictTypeTransformer provideDasConflictTypeTransformer$ma_das_ui_release() {
        return new DasConflictTypeToDasJamConflictTypeTransformer();
    }

    @NotNull
    public final DasGuestNameFormatter provideDasGuestNameFormatter(@NotNull DefaultDasGuestNameFormatter formatter) {
        Intrinsics.checkNotNullParameter(formatter, "formatter");
        return formatter;
    }

    @MANavigationClass
    @NotNull
    public final Class<?> provideNavigationClass$ma_das_ui_release(@NotNull DasBookingPartyFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return fragment.getClass();
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> providePixelDimensionTransformer$ma_das_ui_release() {
        return new MADimensionToPixelTransformer();
    }

    @NotNull
    public final DasGraphActionControllerWithBackNavigation provideScreenActionController$ma_das_ui_release(@NotNull DasBookingPartyFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        DasGraphActionControllerWithBackNavigation dasGraphActionControllerWithBackNavigationRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(dasGraphActionControllerWithBackNavigationRequireActivity, "requireActivity(...)");
        s.F(dasGraphActionControllerWithBackNavigationRequireActivity instanceof DasGraphActionControllerWithBackNavigation, dasGraphActionControllerWithBackNavigationRequireActivity + " must implement " + DasGraphActionControllerWithBackNavigation.class.getName(), new Object[0]);
        if (dasGraphActionControllerWithBackNavigationRequireActivity != null) {
            return dasGraphActionControllerWithBackNavigationRequireActivity;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.ma.das.ui.common.navigation.DasGraphActionControllerWithBackNavigation");
    }

    @NotNull
    public final MAGuestPriorityMapSortingProvider provideSortingProvider() {
        return new MADefaultGuestPriorityMapSortingProvider();
    }
}
