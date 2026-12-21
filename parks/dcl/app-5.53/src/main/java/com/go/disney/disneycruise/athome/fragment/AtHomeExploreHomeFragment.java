package com.go.disney.disneycruise.athome.fragment;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeExploreHomeViewModel;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeExploreHomeViewModelFactory;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.common.model.sdui.templates.Template45;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.sdui.view.Template44PageFragment;
import com.go.disney.disneycruise.sdui.view.Template44PageScreenState;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AtHomeExploreHomeFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0002J\b\u0010\u0018\u001a\u00020\u0011H\u0016J\u001c\u0010\u0019\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u001a\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0010\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020%H\u0002J\u001a\u0010&\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020 2\b\u0010'\u001a\u0004\u0018\u00010\"H\u0016J\u0012\u0010(\u001a\u00020\u00112\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\b\u0010+\u001a\u00020\u0011H\u0016J\u0006\u0010,\u001a\u00020\u0011R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006."}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/AtHomeExploreHomeFragment;", "Lcom/go/disney/disneycruise/sdui/view/Template44PageFragment;", "<init>", "()V", "viewModelFactory", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeExploreHomeViewModelFactory;", "getViewModelFactory", "()Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeExploreHomeViewModelFactory;", "setViewModelFactory", "(Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeExploreHomeViewModelFactory;)V", "viewModel", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeExploreHomeViewModel;", "getViewModel", "()Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeExploreHomeViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "Landroid/view/View;", "observeViewModels", "onBackPressed", "onNavigationButtonClick", "actionEvent", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "navItems", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template45;", "onClickEvent", "actionEventId", "", OnBoardMetricsAnalyticsConstants.ACTION, "", "navigateWithDeepLink", "deepLink", "", "onItemVisibleEvent", "analytics", "trackState", "stateAnalytics", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "onErrorBannerRetry", "refreshContent", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nAtHomeExploreHomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtHomeExploreHomeFragment.kt\ncom/go/disney/disneycruise/athome/fragment/AtHomeExploreHomeFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,147:1\n11#2,3:148\n14#2:152\n11#3:151\n*S KotlinDebug\n*F\n+ 1 AtHomeExploreHomeFragment.kt\ncom/go/disney/disneycruise/athome/fragment/AtHomeExploreHomeFragment\n*L\n33#1:148,3\n33#1:152\n33#1:151\n*E\n"})
public final class AtHomeExploreHomeFragment extends Template44PageFragment {
    public static final String ARG_PRESENTATION = "presentation";
    public static final String TAG = "ExploreHomeFragment";

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeExploreHomeFragment$$ExternalSyntheticLambda2
        public final Object invoke() {
            return AtHomeExploreHomeFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });

    @Inject
    public AtHomeExploreHomeViewModelFactory viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @JvmStatic
    public static final NavigationEntry<?> getNavigationEntry(String str) {
        return INSTANCE.getNavigationEntry(str);
    }

    @JvmStatic
    public static final AtHomeExploreHomeFragment newInstance(String str) {
        return INSTANCE.newInstance(str);
    }

    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public final AtHomeExploreHomeViewModelFactory getViewModelFactory() {
        AtHomeExploreHomeViewModelFactory atHomeExploreHomeViewModelFactory = this.viewModelFactory;
        if (atHomeExploreHomeViewModelFactory != null) {
            return atHomeExploreHomeViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void setViewModelFactory(AtHomeExploreHomeViewModelFactory atHomeExploreHomeViewModelFactory) {
        Intrinsics.checkNotNullParameter(atHomeExploreHomeViewModelFactory, "<set-?>");
        this.viewModelFactory = atHomeExploreHomeViewModelFactory;
    }

    private final AtHomeExploreHomeViewModel getViewModel() {
        return (AtHomeExploreHomeViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AtHomeExploreHomeViewModel viewModel_delegate$lambda$0(AtHomeExploreHomeFragment atHomeExploreHomeFragment) {
        return (AtHomeExploreHomeViewModel) ViewModelProviders.of(atHomeExploreHomeFragment, atHomeExploreHomeFragment.getViewModelFactory()).get(AtHomeExploreHomeViewModel.class);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
        ((AtHomeComponentProvider) application).getAtHomeComponent().inject(this);
        setupContentAdapter();
        Bundle arguments = getArguments();
        setStackPresentation(Intrinsics.areEqual("stack", arguments != null ? arguments.getString("presentation") : null));
    }

    @Override // com.go.disney.disneycruise.sdui.view.Template44PageFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        observeViewModels();
        getViewModel().init();
    }

    private final void observeViewModels() {
        getViewModel().getScreenStateLiveData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeExploreHomeFragment$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                this.f$0.handleScreenState((Template44PageScreenState) obj);
            }
        });
        getViewModel().getDeepLink().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeExploreHomeFragment$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                AtHomeExploreHomeFragment.observeViewModels$lambda$3(this.f$0, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModels$lambda$3(AtHomeExploreHomeFragment atHomeExploreHomeFragment, String str) {
        if (str != null) {
            atHomeExploreHomeFragment.navigateWithDeepLink(str);
            atHomeExploreHomeFragment.getViewModel().resetDeeplink();
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.app.navigation.BackPressHandler
    public void onBackPressed() {
        super.onBackPressed();
        getViewModel().onBackPressed();
    }

    @Override // com.go.disney.disneycruise.sdui.view.Template44PageFragment
    public void onNavigationButtonClick(ActionEvent actionEvent, Template45 navItems) {
        AtHomeExploreHomeViewModel viewModel = getViewModel();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        viewModel.saveNavigationItems(contextRequireContext, navItems);
        onClickEvent(1111, actionEvent);
    }

    @Override // com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener, com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener
    public void onClickEvent(int actionEventId, Object action) {
        AtHomeExploreHomeViewModel viewModel = getViewModel();
        Intrinsics.checkNotNull(action, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.ActionEvent");
        viewModel.onActionEvent((ActionEvent) action);
    }

    private final void navigateWithDeepLink(String deepLink) {
        hideCurrentErrorBanner();
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
        DclRouter dclRouterProvideDclRouter = ((AtHomeComponentProvider) application).getAtHomeComponent().provideDclRouter();
        if (getActivity() instanceof NavigationExecutor) {
            NavigationExecutor activity = getActivity();
            Intrinsics.checkNotNull(activity);
            Uri uri = Uri.parse(deepLink);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            activity.navigate((String) null, dclRouterProvideDclRouter.getNavigationEntry(uri));
        }
    }

    @Override // com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener
    public void onItemVisibleEvent(int actionEventId, Object analytics) {
        AtHomeExploreHomeViewModel viewModel = getViewModel();
        Intrinsics.checkNotNull(analytics, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.sdui.templates.Template415");
        viewModel.onVisibleItemEvent((Template415) analytics);
    }

    @Override // com.go.disney.disneycruise.sdui.view.Template44PageFragment
    public void trackState(Template415 stateAnalytics) {
        getViewModel().trackState(stateAnalytics);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
        refreshContent();
    }

    public final void refreshContent() {
        hideCurrentErrorBanner();
        getViewModel().init();
    }

    /* JADX INFO: compiled from: AtHomeExploreHomeFragment.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0002J\u0014\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0002J\u0014\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007J\u0018\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/AtHomeExploreHomeFragment$Companion;", "", "<init>", "()V", "TAG", "", "ARG_PRESENTATION", "buildCustomAnimation", "Lcom/disney/wdpro/aligator/NavigationEntry$CustomAnimations;", "presentation", "buildArguments", "Landroid/os/Bundle;", "newInstance", "Lcom/go/disney/disneycruise/athome/fragment/AtHomeExploreHomeFragment;", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        static /* synthetic */ NavigationEntry.CustomAnimations buildCustomAnimation$default(Companion companion, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return companion.buildCustomAnimation(str);
        }

        private final NavigationEntry.CustomAnimations buildCustomAnimation(String presentation) {
            if (Intrinsics.areEqual(presentation, "stack")) {
                NavigationEntry.CustomAnimations stackCustomAnimations = DclFragment.getStackCustomAnimations();
                Intrinsics.checkNotNullExpressionValue(stackCustomAnimations, "getStackCustomAnimations(...)");
                return stackCustomAnimations;
            }
            if (Intrinsics.areEqual(presentation, "stepToRight")) {
                NavigationEntry.CustomAnimations stepToRightCustomAnimations = DclFragment.getStepToRightCustomAnimations();
                Intrinsics.checkNotNullExpressionValue(stepToRightCustomAnimations, "getStepToRightCustomAnimations(...)");
                return stepToRightCustomAnimations;
            }
            NavigationEntry.CustomAnimations stepToRightCustomAnimations2 = DclFragment.getStepToRightCustomAnimations();
            Intrinsics.checkNotNullExpressionValue(stepToRightCustomAnimations2, "getStepToRightCustomAnimations(...)");
            return stepToRightCustomAnimations2;
        }

        private final Bundle buildArguments(String presentation) {
            Bundle bundle = new Bundle();
            bundle.putString("presentation", presentation);
            return bundle;
        }

        static /* synthetic */ Bundle buildArguments$default(Companion companion, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return companion.buildArguments(str);
        }

        public static /* synthetic */ AtHomeExploreHomeFragment newInstance$default(Companion companion, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return companion.newInstance(str);
        }

        @JvmStatic
        public final AtHomeExploreHomeFragment newInstance(String presentation) {
            AtHomeExploreHomeFragment atHomeExploreHomeFragment = new AtHomeExploreHomeFragment();
            atHomeExploreHomeFragment.setArguments(buildArguments(presentation));
            return atHomeExploreHomeFragment;
        }

        public static /* synthetic */ NavigationEntry getNavigationEntry$default(Companion companion, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return companion.getNavigationEntry(str);
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry(String presentation) {
            FragmentNavigationEntry fragmentNavigationEntryBuild = new FragmentNavigationEntry.Builder(newInstance(presentation)).withContainerId(R.id.fragment_container).withAnimations(buildCustomAnimation(presentation)).build();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryBuild, "build(...)");
            return fragmentNavigationEntryBuild;
        }
    }
}
