package com.disney.wdpro.opp.dine.mvvm.home.presentation.list;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStoryModel;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.k0;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.ArrivalWindowFiltersKt;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListAppBarKt;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListAppBarModel;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListSectionModel;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderLocationCardModel;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderLocationsListKt;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.di.MobileOrderHomeListFragmentSubComponent;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.mapwidget.MobileOrderHomeMapWidgetFragment;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MobileOrderMediaStoryNavigationKt;
import com.disney.wdpro.opp.dine.service.manager.OrderPlatformInitializer;
import com.disney.wdpro.opp.dine.ui.widget.AnimatingLabelView;
import com.disney.wdpro.support.widget.Loader;
import gp.x;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import n1.j4;
import n1.v4;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 k2\u00020\u0001:\u0002lkB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u0019\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J-\u0010+\u001a\u0004\u0018\u00010\u001e2\u0006\u0010(\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010\u0003R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00105R(\u00109\u001a\b\u0012\u0004\u0012\u000208078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010@\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001b\u0010J\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\"\u0010L\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0018\u0010S\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010V\u001a\u00020U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010Y\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010ZR\u0018\u0010\\\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010^\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010ZR\u0018\u0010_\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010]R\u0018\u0010`\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010]R\u0018\u0010a\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010ZR\u0018\u0010c\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010f\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010i\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010j¨\u0006m"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment;", "<init>", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeListEvent;", "event", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "handleHomeListEvents", "(Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel$MobileOrderHomeListEvent;)V", "setUpAppBar", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isErrorScreen", "setUpArrivalWindowFilters", "(Z)V", "setUpMapPeek", "setLocationsList", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/tabs/j;", "model", "updateArrivalWindowType", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/tabs/j;)V", "initScrollViewListener", "firstLaunch", "animateMapIcon", "runExitAnimationAndNavigateToMap", "hideMapIcon", "navigateToMap", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResumeFromBackground", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/di/MobileOrderHomeListFragmentSubComponent;", "subComponent", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/di/MobileOrderHomeListFragmentSubComponent;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListFragment$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListFragment$Listener;", "isDeepLink", "Z", "isQrCode", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/opp/dine/service/manager/OrderPlatformInitializer;", "orderPlatformInitializer", "Lcom/disney/wdpro/opp/dine/service/manager/OrderPlatformInitializer;", "getOrderPlatformInitializer", "()Lcom/disney/wdpro/opp/dine/service/manager/OrderPlatformInitializer;", "setOrderPlatformInitializer", "(Lcom/disney/wdpro/opp/dine/service/manager/OrderPlatformInitializer;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListViewModel;", "viewModel", "Lcom/disney/wdpro/facilityui/maps/provider/j;", "mapStatus", "Lcom/disney/wdpro/facilityui/maps/provider/j;", "getMapStatus", "()Lcom/disney/wdpro/facilityui/maps/provider/j;", "setMapStatus", "(Lcom/disney/wdpro/facilityui/maps/provider/j;)V", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetFragment;", "mapScreenFragment", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/mapwidget/MobileOrderHomeMapWidgetFragment;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "enterExitMapAnimationDelay", "J", "Landroidx/compose/ui/platform/ComposeView;", "appBarContainer", "Landroidx/compose/ui/platform/ComposeView;", "arrivalWindowsFilterContainer", "mapPeakWidget", "Landroid/view/View;", "locationsListView", "mapPeakWidgetSeparator", "mapPeakClickView", "errorScreenView", "Lcom/disney/wdpro/support/widget/Loader;", "loaderView", "Lcom/disney/wdpro/support/widget/Loader;", "Lcom/disney/wdpro/opp/dine/ui/widget/AnimatingLabelView;", "floatingMapIcon", "Lcom/disney/wdpro/opp/dine/ui/widget/AnimatingLabelView;", "Landroid/widget/ScrollView;", "scrollView", "Landroid/widget/ScrollView;", "Companion", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderHomeListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeListFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt\n+ 4 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$2\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,399:1\n65#2,2:400\n50#2:402\n67#2:403\n40#2,3:418\n43#2:422\n115#3,7:404\n115#3,7:411\n40#4:421\n1282#5,6:423\n1282#5,6:429\n1282#5,6:435\n1282#5,6:441\n1282#5,6:447\n1282#5,6:453\n1282#5,6:459\n1282#5,6:465\n1282#5,6:471\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeListFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListFragment\n*L\n93#1:400,2\n93#1:402\n93#1:403\n60#1:418,3\n60#1:422\n328#1:404,7\n341#1:411,7\n60#1:421\n186#1:423,6\n187#1:429,6\n221#1:435,6\n260#1:441,6\n263#1:447,6\n280#1:453,6\n283#1:459,6\n269#1:465,6\n286#1:471,6\n*E\n"})
public final class MobileOrderHomeListFragment extends MobileOrderBaseFragment {

    @NotNull
    private static final String EXTRA_DEEP_LINK = "EXTRA_DEEP_LINK";

    @NotNull
    private static final String EXTRA_QR_CODE = "EXTRA_QR_CODE";

    @NotNull
    public static final String HOME_LIST_AFFILIATIONS_KEY = "HomeListAffiliationsKey";

    @NotNull
    public static final String HOME_LIST_PREFERENCES = "HomeListPreferences";

    @Nullable
    private ComposeView appBarContainer;

    @Nullable
    private ComposeView arrivalWindowsFilterContainer;
    private long enterExitMapAnimationDelay;

    @Nullable
    private ComposeView errorScreenView;

    @Nullable
    private AnimatingLabelView floatingMapIcon;
    private boolean isDeepLink;
    private boolean isQrCode;

    @Nullable
    private Listener listener;

    @Nullable
    private Loader loaderView;

    @Nullable
    private ComposeView locationsListView;

    @Nullable
    private View mapPeakClickView;

    @Nullable
    private View mapPeakWidget;

    @Nullable
    private View mapPeakWidgetSeparator;

    @Nullable
    private MobileOrderHomeMapWidgetFragment mapScreenFragment;

    @Inject
    public com.disney.wdpro.facilityui.maps.provider.j mapStatus;

    @Inject
    public OrderPlatformInitializer orderPlatformInitializer;

    @Nullable
    private ScrollView scrollView;

    @Nullable
    private MobileOrderHomeListFragmentSubComponent subComponent;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = com.disney.wdpro.fnb.commons.util.t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.i
        public final Object invoke() {
            return MobileOrderHomeListFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public com.disney.wdpro.fnb.commons.k<MobileOrderHomeListViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", MobileOrderHomeListFragment.EXTRA_DEEP_LINK, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, MobileOrderHomeListFragment.EXTRA_QR_CODE, "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "isDeepLink", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isQrCode", "HOME_LIST_PREFERENCES", "HOME_LIST_AFFILIATIONS_KEY", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(boolean isDeepLink, boolean isQrCode) {
            MobileOrderHomeListFragment mobileOrderHomeListFragment = new MobileOrderHomeListFragment();
            Bundle arguments = mobileOrderHomeListFragment.getArguments();
            if (arguments != null) {
                arguments.putBoolean(MobileOrderHomeListFragment.EXTRA_DEEP_LINK, isDeepLink);
                arguments.putBoolean(MobileOrderHomeListFragment.EXTRA_QR_CODE, isQrCode);
            }
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(mobileOrderHomeListFragment).m().l().k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H&¢\u0006\u0004\b\u0015\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/MobileOrderHomeListFragment$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/di/MobileOrderHomeListFragmentSubComponent;", "getHomeListFragmentSubComponent", "()Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/di/MobileOrderHomeListFragmentSubComponent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "navigateToMap", "()V", "navigateToListFilters", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;", MobileOrderMediaStoryNavigationKt.MEDIA_STORY_HOME, "navigateToMediaStory", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "facilityId", "navigateToGetDirections", "(Ljava/lang/String;)V", "Lgp/x;", "finderItem", "navigateToFinderDetails", "(Lgp/x;)V", "navigateToMyOrders", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        @Nullable
        MobileOrderHomeListFragmentSubComponent getHomeListFragmentSubComponent();

        void navigateToFinderDetails(@NotNull x finderItem);

        void navigateToGetDirections(@NotNull String facilityId);

        void navigateToListFilters();

        void navigateToMap();

        void navigateToMediaStory(@NotNull LocationMediaStoryModel mediaStory);

        void navigateToMyOrders();
    }

    private final void animateMapIcon(boolean firstLaunch) {
        final AnimatingLabelView animatingLabelView = this.floatingMapIcon;
        if (animatingLabelView == null || animatingLabelView.isShown()) {
            return;
        }
        ViewExtKt.j(animatingLabelView);
        if (!firstLaunch) {
            animatingLabelView.animateEnterMapIcon();
            animatingLabelView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.runExitAnimationAndNavigateToMap();
                }
            });
        } else {
            AnimatorSet animatorSetAnimatorExpandLabel = animatingLabelView.animatorExpandLabel();
            animatorSetAnimatorExpandLabel.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment$animateMapIcon$lambda$0$$inlined$addOnEndAnimationListener$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    AnimatingLabelView animatingLabelView2 = animatingLabelView;
                    final MobileOrderHomeListFragment mobileOrderHomeListFragment = this;
                    animatingLabelView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment$animateMapIcon$1$1$1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            mobileOrderHomeListFragment.runExitAnimationAndNavigateToMap();
                        }
                    });
                }
            });
            animatorSetAnimatorExpandLabel.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MobileOrderHomeListViewModel getViewModel() {
        return (MobileOrderHomeListViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleHomeListEvents(MobileOrderHomeListViewModel.MobileOrderHomeListEvent event) {
        Listener listener;
        if (event instanceof MobileOrderHomeListViewModel.MobileOrderHomeListEvent.LocationValidatorContent) {
            MobileOrderHomeListViewModel.MobileOrderHomeListEvent.LocationValidatorContent locationValidatorContent = (MobileOrderHomeListViewModel.MobileOrderHomeListEvent.LocationValidatorContent) event;
            final String strD = locationValidatorContent.getFilter().d();
            if (strD != null) {
                MobileOrderBaseFragment.handleNearbyFilterSelected$default(this, locationValidatorContent.getContent(), locationValidatorContent.getHeader(), new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.a
                    public final Object invoke() {
                        return MobileOrderHomeListFragment.handleHomeListEvents$lambda$0$0(this.a, strD);
                    }
                }, null, 8, null);
                return;
            }
            return;
        }
        if (event instanceof MobileOrderHomeListViewModel.MobileOrderHomeListEvent.RecenterMapWidget) {
            MobileOrderHomeMapWidgetFragment mobileOrderHomeMapWidgetFragment = this.mapScreenFragment;
            if (mobileOrderHomeMapWidgetFragment != null) {
                mobileOrderHomeMapWidgetFragment.recenterMap();
                return;
            }
            return;
        }
        if (event instanceof MobileOrderHomeListViewModel.MobileOrderHomeListEvent.DisplayMapIcon) {
            animateMapIcon(((MobileOrderHomeListViewModel.MobileOrderHomeListEvent.DisplayMapIcon) event).getFirstLaunch());
            return;
        }
        if (event instanceof MobileOrderHomeListViewModel.MobileOrderHomeListEvent.StoreAffiliations) {
            com.disney.wdpro.fnb.commons.util.x.INSTANCE.f(getContext(), HOME_LIST_PREFERENCES, HOME_LIST_AFFILIATIONS_KEY, CollectionsKt.joinToString$default(((MobileOrderHomeListViewModel.MobileOrderHomeListEvent.StoreAffiliations) event).getAffiliations(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        } else {
            if (!(event instanceof MobileOrderHomeListViewModel.MobileOrderHomeListEvent.NavigateToFinder) || (listener = this.listener) == null) {
                return;
            }
            listener.navigateToFinderDetails(((MobileOrderHomeListViewModel.MobileOrderHomeListEvent.NavigateToFinder) event).getFinderItem());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleHomeListEvents$lambda$0$0(MobileOrderHomeListFragment mobileOrderHomeListFragment, String str) {
        mobileOrderHomeListFragment.getViewModel().onToggleQuickFilter(str);
        return Unit.INSTANCE;
    }

    private final void hideMapIcon() {
        AnimatingLabelView animatingLabelView = this.floatingMapIcon;
        if (animatingLabelView == null || !animatingLabelView.isShown()) {
            return;
        }
        animatingLabelView.createExitAnimation().start();
        ViewExtKt.i(animatingLabelView);
    }

    private final void initScrollViewListener() {
        ViewTreeObserver viewTreeObserver;
        final ScrollView scrollView = this.scrollView;
        if (scrollView == null || (viewTreeObserver = scrollView.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.e
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                MobileOrderHomeListFragment.initScrollViewListener$lambda$0$0(scrollView, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initScrollViewListener$lambda$0$0(ScrollView scrollView, MobileOrderHomeListFragment mobileOrderHomeListFragment) {
        Rect rect = new Rect();
        scrollView.getHitRect(rect);
        View view = mobileOrderHomeListFragment.mapPeakWidget;
        if (view == null || !view.getLocalVisibleRect(rect)) {
            mobileOrderHomeListFragment.getViewModel().displayMapIcon();
        } else {
            mobileOrderHomeListFragment.hideMapIcon();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToMap() {
        if (!getMapStatus().a()) {
            getViewModel().trackUnavailableMapAction();
        }
        getViewModel().trackExpandMapAction();
        Listener listener = this.listener;
        if (listener != null) {
            listener.navigateToMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$1(MobileOrderHomeListFragment mobileOrderHomeListFragment, Boolean bool) {
        mobileOrderHomeListFragment.setUpAppBar();
        Intrinsics.checkNotNull(bool);
        mobileOrderHomeListFragment.setUpArrivalWindowFilters(bool.booleanValue());
        mobileOrderHomeListFragment.setUpMapPeek(bool.booleanValue());
        mobileOrderHomeListFragment.setLocationsList(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void runExitAnimationAndNavigateToMap() {
        final AnimatingLabelView animatingLabelView = this.floatingMapIcon;
        if (animatingLabelView != null) {
            animatingLabelView.setOnClickListener(null);
            AnimatorSet animatorSetCreateExitAnimation = animatingLabelView.createExitAnimation();
            animatorSetCreateExitAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment$runExitAnimationAndNavigateToMap$lambda$0$0$$inlined$addOnEndAnimationListener$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    ViewExtKt.i(animatingLabelView);
                    this.getViewModel().restoreMapIconVisibility();
                    this.navigateToMap();
                }
            });
            animatorSetCreateExitAnimation.start();
        }
    }

    private final void setLocationsList(boolean isErrorScreen) {
        if (isErrorScreen) {
            ComposeView composeView = this.locationsListView;
            if (composeView != null) {
                ViewExtKt.i(composeView);
            }
            hideMapIcon();
            return;
        }
        ComposeView composeView2 = this.locationsListView;
        if (composeView2 != null) {
            ViewExtKt.j(composeView2);
            composeView2.setContent(v.c(566223774, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.g
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderHomeListFragment.setLocationsList$lambda$0$0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setLocationsList$lambda$0$0(final MobileOrderHomeListFragment mobileOrderHomeListFragment, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(566223774, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment.setLocationsList.<anonymous>.<anonymous> (MobileOrderHomeListFragment.kt:253)");
            }
            v4 v4VarA = j4.a(mobileOrderHomeListFragment.getViewModel().getHomeScreenState(), (CoroutineContext) null, mVar, 0, 1);
            List<MobileOrderListSectionModel> sections = ((MobileOrderHomeListViewModel.MobileOrderHomeState) v4VarA.getValue()).getSections();
            String quickFiltersText = ((MobileOrderHomeListViewModel.MobileOrderHomeState) v4VarA.getValue()).getQuickFiltersText();
            List<com.disney.wdpro.fnb.commons.compose.ui.components.filters.n> quickFilterOptions = ((MobileOrderHomeListViewModel.MobileOrderHomeState) v4VarA.getValue()).getQuickFilterOptions();
            boolean zP = mVar.P(mobileOrderHomeListFragment);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.n
                    public final Object invoke() {
                        return MobileOrderHomeListFragment.setLocationsList$lambda$0$0$0$0(this.a);
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            boolean zP2 = mVar.P(mobileOrderHomeListFragment);
            Object objN2 = mVar.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.o
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderHomeListFragment.setLocationsList$lambda$0$0$1$0(this.a, (k0) obj, ((Integer) obj2).intValue());
                    }
                };
                mVar.G(objN2);
            }
            Function2 function2 = (Function2) objN2;
            boolean zP3 = mVar.P(mobileOrderHomeListFragment);
            Object objN3 = mVar.N();
            if (zP3 || objN3 == n1.m.a.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.p
                    public final Object invoke(Object obj) {
                        return MobileOrderHomeListFragment.setLocationsList$lambda$0$0$2$0(this.a, (k0) obj);
                    }
                };
                mVar.G(objN3);
            }
            Function1 function1 = (Function1) objN3;
            boolean zP4 = mVar.P(mobileOrderHomeListFragment);
            Object objN4 = mVar.N();
            if (zP4 || objN4 == n1.m.a.a()) {
                objN4 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.q
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderHomeListFragment.setLocationsList$lambda$0$0$3$0(this.a, (MobileOrderLocationCardModel) obj, ((Integer) obj2).intValue());
                    }
                };
                mVar.G(objN4);
            }
            Function2 function3 = (Function2) objN4;
            boolean zP5 = mVar.P(mobileOrderHomeListFragment);
            Object objN5 = mVar.N();
            if (zP5 || objN5 == n1.m.a.a()) {
                objN5 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.r
                    public final Object invoke(Object obj) {
                        return MobileOrderHomeListFragment.setLocationsList$lambda$0$0$4$0(this.a, (com.disney.wdpro.fnb.commons.compose.ui.components.filters.n) obj);
                    }
                };
                mVar.G(objN5);
            }
            Function1 function4 = (Function1) objN5;
            boolean zP6 = mVar.P(mobileOrderHomeListFragment);
            Object objN6 = mVar.N();
            if (zP6 || objN6 == n1.m.a.a()) {
                objN6 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.b
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderHomeListFragment.setLocationsList$lambda$0$0$5$0(this.a, (eq.n) obj, ((Boolean) obj2).booleanValue());
                    }
                };
                mVar.G(objN6);
            }
            MobileOrderLocationsListKt.MobileOrderLocationsList(quickFiltersText, function0, quickFilterOptions, sections, function2, function1, function3, function4, (Function2) objN6, mVar, 0, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setLocationsList$lambda$0$0$0$0(MobileOrderHomeListFragment mobileOrderHomeListFragment) {
        Listener listener = mobileOrderHomeListFragment.listener;
        if (listener != null) {
            listener.navigateToListFilters();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setLocationsList$lambda$0$0$1$0(MobileOrderHomeListFragment mobileOrderHomeListFragment, k0 k0Var, int i) {
        Intrinsics.checkNotNullParameter(k0Var, "cardModel");
        if (!k0Var.d().d().isEmpty()) {
            mobileOrderHomeListFragment.getViewModel().trackActionMediaGallery(k0Var, i);
            Listener listener = mobileOrderHomeListFragment.listener;
            if (listener != null) {
                listener.navigateToMediaStory(k0Var.d());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setLocationsList$lambda$0$0$2$0(MobileOrderHomeListFragment mobileOrderHomeListFragment, k0 k0Var) {
        Intrinsics.checkNotNullParameter(k0Var, "it");
        mobileOrderHomeListFragment.getViewModel().getFinderItem(k0Var.b());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setLocationsList$lambda$0$0$3$0(MobileOrderHomeListFragment mobileOrderHomeListFragment, MobileOrderLocationCardModel mobileOrderLocationCardModel, int i) {
        Intrinsics.checkNotNullParameter(mobileOrderLocationCardModel, "cardModel");
        mobileOrderHomeListFragment.getViewModel().onArrivalWindowClicked(mobileOrderLocationCardModel, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setLocationsList$lambda$0$0$4$0(MobileOrderHomeListFragment mobileOrderHomeListFragment, com.disney.wdpro.fnb.commons.compose.ui.components.filters.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "filterToggleModel");
        if (mobileOrderHomeListFragment.needToGoToLocationValidatorForNearbyFilter(nVar)) {
            mobileOrderHomeListFragment.getViewModel().buildLocationValidatorContentOverride(nVar);
        } else {
            String strD = nVar.d();
            if (strD != null) {
                mobileOrderHomeListFragment.getViewModel().onToggleQuickFilter(strD);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setLocationsList$lambda$0$0$5$0(MobileOrderHomeListFragment mobileOrderHomeListFragment, eq.n nVar, boolean z) {
        Intrinsics.checkNotNullParameter(nVar, "model");
        mobileOrderHomeListFragment.getViewModel().trackSectionExpandedOrCollapsed(z, nVar.e());
        return Unit.INSTANCE;
    }

    private final void setUpAppBar() {
        ComposeView composeView = this.appBarContainer;
        if (composeView != null) {
            composeView.setContent(v.c(-1984383301, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.f
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderHomeListFragment.setUpAppBar$lambda$0$0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpAppBar$lambda$0$0(final MobileOrderHomeListFragment mobileOrderHomeListFragment, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1984383301, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment.setUpAppBar.<anonymous>.<anonymous> (MobileOrderHomeListFragment.kt:178)");
            }
            MobileOrderHomeListViewModel.MobileOrderHomeState mobileOrderHomeState = (MobileOrderHomeListViewModel.MobileOrderHomeState) j4.a(mobileOrderHomeListFragment.getViewModel().getHomeScreenState(), (CoroutineContext) null, mVar, 0, 1).getValue();
            if (mobileOrderHomeState.getLoading()) {
                mVar.s(-840949305);
            } else {
                mVar.s(-832914725);
                String screenTitle = mobileOrderHomeState.getScreenTitle();
                String screenSubtitle = mobileOrderHomeState.getScreenSubtitle();
                int appBarIcon = mobileOrderHomeState.getAppBarIcon();
                String screenTitleContentDescription = mobileOrderHomeState.getScreenTitleContentDescription();
                String screenSubtitleContentDescription = mobileOrderHomeState.getScreenSubtitleContentDescription();
                String appBarIconContentDescription = mobileOrderHomeState.getAppBarIconContentDescription();
                boolean zP = mVar.P(mobileOrderHomeListFragment);
                Object objN = mVar.N();
                if (zP || objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.l
                        public final Object invoke() {
                            return MobileOrderHomeListFragment.setUpAppBar$lambda$0$0$0$0(this.a);
                        }
                    };
                    mVar.G(objN);
                }
                Function0 function0 = (Function0) objN;
                boolean zP2 = mVar.P(mobileOrderHomeListFragment);
                Object objN2 = mVar.N();
                if (zP2 || objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.m
                        public final Object invoke() {
                            return MobileOrderHomeListFragment.setUpAppBar$lambda$0$0$1$0(this.a);
                        }
                    };
                    mVar.G(objN2);
                }
                MobileOrderListAppBarKt.MobileOrderListAppBar(new MobileOrderListAppBarModel(appBarIcon, screenTitle, screenSubtitle, function0, (Function0) objN2, appBarIconContentDescription, screenTitleContentDescription, screenSubtitleContentDescription, null, 256, null), mVar, 0);
            }
            mVar.q();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpAppBar$lambda$0$0$0$0(MobileOrderHomeListFragment mobileOrderHomeListFragment) {
        Listener listener = mobileOrderHomeListFragment.listener;
        if (listener == null) {
            return null;
        }
        listener.navigateToMyOrders();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpAppBar$lambda$0$0$1$0(MobileOrderHomeListFragment mobileOrderHomeListFragment) {
        androidx.fragment.app.r activity = mobileOrderHomeListFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    private final void setUpArrivalWindowFilters(boolean isErrorScreen) {
        if (!isErrorScreen) {
            ComposeView composeView = this.errorScreenView;
            if (composeView != null) {
                ViewExtKt.i(composeView);
            }
            ComposeView composeView2 = this.arrivalWindowsFilterContainer;
            if (composeView2 != null) {
                ViewExtKt.j(composeView2);
                composeView2.setContent(v.c(-1784803560, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.d
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderHomeListFragment.setUpArrivalWindowFilters$lambda$1$0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }));
                return;
            }
            return;
        }
        Loader loader = this.loaderView;
        if (loader != null) {
            ViewExtKt.i(loader);
        }
        ComposeView composeView3 = this.arrivalWindowsFilterContainer;
        if (composeView3 != null) {
            ViewExtKt.i(composeView3);
        }
        ComposeView composeView4 = this.errorScreenView;
        if (composeView4 != null) {
            ViewExtKt.j(composeView4);
            composeView4.setContent(v.c(380232160, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.c
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderHomeListFragment.setUpArrivalWindowFilters$lambda$0$0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpArrivalWindowFilters$lambda$0$0(MobileOrderHomeListFragment mobileOrderHomeListFragment, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(380232160, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment.setUpArrivalWindowFilters.<anonymous>.<anonymous> (MobileOrderHomeListFragment.kt:204)");
            }
            hq.e errorScreenModel = ((MobileOrderHomeListViewModel.MobileOrderHomeState) j4.a(mobileOrderHomeListFragment.getViewModel().getHomeScreenState(), (CoroutineContext) null, mVar, 0, 1).getValue()).getErrorScreenModel();
            if (errorScreenModel == null) {
                mVar.s(1667647318);
            } else {
                mVar.s(1667647319);
                hq.d.d((androidx.compose.ui.e) null, errorScreenModel, mVar, hq.e.$stable << 3, 1);
            }
            mVar.q();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpArrivalWindowFilters$lambda$1$0(MobileOrderHomeListFragment mobileOrderHomeListFragment, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1784803560, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment.setUpArrivalWindowFilters.<anonymous>.<anonymous> (MobileOrderHomeListFragment.kt:215)");
            }
            v4 v4VarA = j4.a(mobileOrderHomeListFragment.getViewModel().getHomeScreenState(), (CoroutineContext) null, mVar, 0, 1);
            Loader loader = mobileOrderHomeListFragment.loaderView;
            if (loader != null) {
                loader.setVisibility(((MobileOrderHomeListViewModel.MobileOrderHomeState) v4VarA.getValue()).getLoading() ? 0 : 8);
            }
            List<com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j> arrivalWindowToggles = ((MobileOrderHomeListViewModel.MobileOrderHomeState) v4VarA.getValue()).getArrivalWindowToggles();
            int arrivalWindowToggleSelected = ((MobileOrderHomeListViewModel.MobileOrderHomeState) v4VarA.getValue()).getArrivalWindowToggleSelected();
            boolean zP = mVar.P(mobileOrderHomeListFragment);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new MobileOrderHomeListFragment$setUpArrivalWindowFilters$2$1$1$1(mobileOrderHomeListFragment);
                mVar.G(objN);
            }
            ArrivalWindowFiltersKt.ArrivalWindowFilters(null, arrivalWindowToggles, arrivalWindowToggleSelected, (KFunction) objN, mVar, 0, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private final void setUpMapPeek(boolean isErrorScreen) {
        if (isErrorScreen) {
            View view = this.mapPeakWidget;
            if (view != null) {
                ViewExtKt.i(view);
            }
            ViewExtKt.i(this.mapPeakWidgetSeparator);
            return;
        }
        this.mapScreenFragment = MobileOrderHomeMapWidgetFragment.INSTANCE.newInstance();
        ViewExtKt.j(this.mapPeakWidget);
        ViewExtKt.j(this.mapPeakWidgetSeparator);
        MobileOrderHomeMapWidgetFragment mobileOrderHomeMapWidgetFragment = this.mapScreenFragment;
        if (mobileOrderHomeMapWidgetFragment != null) {
            getParentFragmentManager().r().w(R.id.arrival_windows_map_peek_container, mobileOrderHomeMapWidgetFragment, MobileOrderHomeMapWidgetFragment.class.getName()).k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateArrivalWindowType(com.disney.wdpro.fnb.commons.compose.ui.components.tabs.j model) {
        getViewModel().onArrivalWindowListToggleSelected(model);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderHomeListViewModel viewModel_delegate$lambda$0(MobileOrderHomeListFragment mobileOrderHomeListFragment) {
        androidx.fragment.app.r rVarRequireActivity = mobileOrderHomeListFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (MobileOrderHomeListViewModel) v1.f(rVarRequireActivity, mobileOrderHomeListFragment.getViewModelFactory()).a(MobileOrderHomeListViewModel.class);
    }

    @NotNull
    public final com.disney.wdpro.facilityui.maps.provider.j getMapStatus() {
        com.disney.wdpro.facilityui.maps.provider.j jVar = this.mapStatus;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mapStatus");
        return null;
    }

    @NotNull
    public final OrderPlatformInitializer getOrderPlatformInitializer() {
        OrderPlatformInitializer orderPlatformInitializer = this.orderPlatformInitializer;
        if (orderPlatformInitializer != null) {
            return orderPlatformInitializer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("orderPlatformInitializer");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<MobileOrderHomeListViewModel> getViewModelFactory() {
        com.disney.wdpro.fnb.commons.k<MobileOrderHomeListViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        com.google.common.base.s.F(context instanceof Listener, "activity must implement " + Listener.class.getName(), new Object[0]);
        this.listener = (Listener) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        Listener listener = this.listener;
        MobileOrderHomeListFragmentSubComponent homeListFragmentSubComponent = listener != null ? listener.getHomeListFragmentSubComponent() : null;
        this.subComponent = homeListFragmentSubComponent;
        if (homeListFragmentSubComponent != null) {
            homeListFragmentSubComponent.inject(this);
        }
        super.onCreate(savedInstanceState);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.opp_fragment_home_list, container, false);
        this.appBarContainer = viewInflate != null ? (ComposeView) viewInflate.findViewById(R.id.store_list_app_bar) : null;
        this.arrivalWindowsFilterContainer = viewInflate != null ? (ComposeView) viewInflate.findViewById(R.id.arrival_windows_filter_container) : null;
        this.mapPeakWidget = viewInflate != null ? viewInflate.findViewById(R.id.arrival_windows_map_peek_card) : null;
        this.mapPeakWidgetSeparator = viewInflate != null ? viewInflate.findViewById(R.id.map_separator) : null;
        View viewFindViewById = viewInflate != null ? viewInflate.findViewById(R.id.arrival_windows_map_click) : null;
        this.mapPeakClickView = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.navigateToMap();
                }
            });
        }
        this.locationsListView = viewInflate != null ? (ComposeView) viewInflate.findViewById(R.id.mobile_order_list_container) : null;
        this.errorScreenView = viewInflate != null ? (ComposeView) viewInflate.findViewById(R.id.error_screen_view) : null;
        this.loaderView = viewInflate != null ? (Loader) viewInflate.findViewById(R.id.opp_home_screen_loader) : null;
        this.floatingMapIcon = viewInflate != null ? (AnimatingLabelView) viewInflate.findViewById(R.id.locations_list_map_icon) : null;
        this.enterExitMapAnimationDelay = getResources().getInteger(R.integer.opp_dine_restaurant_enter_exit_animation_delay);
        this.scrollView = viewInflate != null ? (ScrollView) viewInflate.findViewById(R.id.locations_list_scroll_view) : null;
        initScrollViewListener();
        getViewModel().isErrorScreen().observe(getViewLifecycleOwner(), new MobileOrderHomeListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.k
            public final Object invoke(Object obj) {
                return MobileOrderHomeListFragment.onCreateView$lambda$1(this.a, (Boolean) obj);
            }
        }));
        return viewInflate;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onResume() {
        super.onResume();
        getOrderPlatformInitializer().preWarm();
        MobileOrderHomeListViewModel.fetchData$default(getViewModel(), true, false, this.isDeepLink, this.isQrCode, 2, null);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onResumeFromBackground() {
        getViewModel().reloadList();
        getViewModel().displayMapIconAfterAppResume();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        hideHeaderNoAnimation();
        m0<MobileOrderHomeListViewModel.MobileOrderHomeListEvent> homeListEvents = getViewModel().getHomeListEvents();
        ViewModelExtKt.a(this, homeListEvents);
        homeListEvents.observe(this, new MobileOrderHomeListFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderHomeListViewModel.MobileOrderHomeListEvent, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment$onViewCreated$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m171invoke((MobileOrderHomeListViewModel.MobileOrderHomeListEvent) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m171invoke(MobileOrderHomeListViewModel.MobileOrderHomeListEvent mobileOrderHomeListEvent) {
                this.$receiver$inlined.handleHomeListEvents(mobileOrderHomeListEvent);
            }
        }));
        Bundle arguments = getArguments();
        this.isDeepLink = arguments != null ? arguments.getBoolean(EXTRA_DEEP_LINK, false) : false;
        Bundle arguments2 = getArguments();
        this.isQrCode = arguments2 != null ? arguments2.getBoolean(EXTRA_QR_CODE, false) : false;
    }

    public final void setMapStatus(@NotNull com.disney.wdpro.facilityui.maps.provider.j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<set-?>");
        this.mapStatus = jVar;
    }

    public final void setOrderPlatformInitializer(@NotNull OrderPlatformInitializer orderPlatformInitializer) {
        Intrinsics.checkNotNullParameter(orderPlatformInitializer, "<set-?>");
        this.orderPlatformInitializer = orderPlatformInitializer;
    }

    public final void setViewModelFactory(@NotNull com.disney.wdpro.fnb.commons.k<MobileOrderHomeListViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
