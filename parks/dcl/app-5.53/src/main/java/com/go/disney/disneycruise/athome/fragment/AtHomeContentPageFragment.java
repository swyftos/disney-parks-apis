package com.go.disney.disneycruise.athome.fragment;

import android.content.ComponentCallbacks2;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeContentViewModel;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeContentViewModelFactory;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.sdui.view.Template42PageFragment;
import com.go.disney.disneycruise.sdui.view.Template42PageScreenState;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AtHomeContentPageFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 -2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001-B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u0013H\u0002J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u001a\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010\"\u001a\u00020\u0013H\u0016J\u0012\u0010#\u001a\u00020\u00132\b\u0010$\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010%\u001a\u00020\u0013H\u0016J\u001a\u0010&\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010'\u001a\u0004\u0018\u00010!H\u0016J\u0012\u0010(\u001a\u00020\u00132\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u0012\u0010+\u001a\u00020\u00132\b\u0010,\u001a\u0004\u0018\u00010*H\u0016R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f¨\u0006."}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/AtHomeContentPageFragment;", "Lcom/go/disney/disneycruise/sdui/view/Template42PageFragment;", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateCarouselEventListener;", "<init>", "()V", "viewModelFactory", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeContentViewModelFactory;", "getViewModelFactory", "()Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeContentViewModelFactory;", "setViewModelFactory", "(Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeContentViewModelFactory;)V", "viewModel", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeContentViewModel;", "getViewModel", "()Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeContentViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "Landroid/view/View;", "observeViewModels", "navigateWithDeepLink", "deepLink", "", "onClickEvent", "actionEventId", "", OnBoardMetricsAnalyticsConstants.ACTION, "", "onNetworkConnectivityLost", "onHyperlinkClicked", "url", "onErrorBannerRetry", "onItemVisibleEvent", "analytics", "trackState", "stateAnalytics", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "trackDismiss", "dismissAnalytics", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nAtHomeContentPageFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtHomeContentPageFragment.kt\ncom/go/disney/disneycruise/athome/fragment/AtHomeContentPageFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,170:1\n11#2,3:171\n14#2:175\n11#3:174\n*S KotlinDebug\n*F\n+ 1 AtHomeContentPageFragment.kt\ncom/go/disney/disneycruise/athome/fragment/AtHomeContentPageFragment\n*L\n39#1:171,3\n39#1:175\n39#1:174\n*E\n"})
public final class AtHomeContentPageFragment extends Template42PageFragment implements DelegateClickEventListener, DelegateCarouselEventListener {
    public static final String ARG_CONTENT_ID = "content-id";
    private static final String REFRESH = "REFRESH";
    public static final String TAG = "AtHomeContentPageFragment";

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeContentPageFragment$$ExternalSyntheticLambda0
        public final Object invoke() {
            return AtHomeContentPageFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });

    @Inject
    public AtHomeContentViewModelFactory viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @JvmStatic
    public static final NavigationEntry<?> getNavigationEntry(String str, String str2) {
        return INSTANCE.getNavigationEntry(str, str2);
    }

    @JvmStatic
    public static final AtHomeContentPageFragment newInstance(String str, boolean z, String str2) {
        return INSTANCE.newInstance(str, z, str2);
    }

    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.widget.OnHyperlinkClickListener
    public void onHyperlinkClicked(String url) {
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onNetworkConnectivityLost() {
    }

    public final AtHomeContentViewModelFactory getViewModelFactory() {
        AtHomeContentViewModelFactory atHomeContentViewModelFactory = this.viewModelFactory;
        if (atHomeContentViewModelFactory != null) {
            return atHomeContentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void setViewModelFactory(AtHomeContentViewModelFactory atHomeContentViewModelFactory) {
        Intrinsics.checkNotNullParameter(atHomeContentViewModelFactory, "<set-?>");
        this.viewModelFactory = atHomeContentViewModelFactory;
    }

    private final AtHomeContentViewModel getViewModel() {
        return (AtHomeContentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AtHomeContentViewModel viewModel_delegate$lambda$0(AtHomeContentPageFragment atHomeContentPageFragment) {
        return (AtHomeContentViewModel) ViewModelProviders.of(atHomeContentPageFragment, atHomeContentPageFragment.getViewModelFactory()).get(AtHomeContentViewModel.class);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
        ((AtHomeComponentProvider) application).getAtHomeComponent().inject(this);
    }

    @Override // com.go.disney.disneycruise.sdui.view.Template42PageFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        observeViewModels();
        AtHomeContentViewModel viewModel = getViewModel();
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString(ARG_CONTENT_ID)) == null) {
            string = "";
        }
        viewModel.init(string);
    }

    private final void observeViewModels() {
        getViewModel().getScreenStateLiveData().observe(getViewLifecycleOwner(), new AtHomeContentPageFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeContentPageFragment$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return AtHomeContentPageFragment.observeViewModels$lambda$1(this.f$0, (Template42PageScreenState) obj);
            }
        }));
        getViewModel().getDeepLink().observe(getViewLifecycleOwner(), new AtHomeContentPageFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomeContentPageFragment$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return AtHomeContentPageFragment.observeViewModels$lambda$3(this.f$0, (String) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeViewModels$lambda$1(AtHomeContentPageFragment atHomeContentPageFragment, Template42PageScreenState template42PageScreenState) {
        atHomeContentPageFragment.handleScreenState(template42PageScreenState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeViewModels$lambda$3(AtHomeContentPageFragment atHomeContentPageFragment, String str) {
        if (str != null) {
            atHomeContentPageFragment.navigateWithDeepLink(str);
            atHomeContentPageFragment.getViewModel().resetDeeplink();
        }
        return Unit.INSTANCE;
    }

    private final void navigateWithDeepLink(String deepLink) {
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

    @Override // com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener, com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener
    public void onClickEvent(int actionEventId, Object action) {
        if (actionEventId == 1112) {
            Intrinsics.checkNotNull(action, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.ActionEvent");
            SharedPreferenceUtility.putString(requireContext(), "READ_MORE_CONTENT", GsonInstrumentation.toJson(new Gson(), ((ActionEvent) action).getParams()));
        } else if (actionEventId == 1113) {
            Intrinsics.checkNotNull(action, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.ActionEvent");
            SharedPreferenceUtility.putString(requireContext(), "GALLERY_CONTENT", GsonInstrumentation.toJson(new Gson(), ((ActionEvent) action).getParams()));
        }
        AtHomeContentViewModel viewModel = getViewModel();
        Intrinsics.checkNotNull(action, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.ActionEvent");
        viewModel.onActionEvent((ActionEvent) action);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
        getViewModel().reload();
    }

    @Override // com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener
    public void onItemVisibleEvent(int actionEventId, Object analytics) {
        if (analytics != null) {
            getViewModel().onVisibleItemEvent((Template415) analytics);
        }
    }

    @Override // com.go.disney.disneycruise.sdui.view.Template42PageFragment
    public void trackState(Template415 stateAnalytics) {
        getViewModel().trackState(stateAnalytics);
    }

    @Override // com.go.disney.disneycruise.sdui.view.Template42PageFragment
    public void trackDismiss(Template415 dismissAnalytics) {
        getViewModel().trackDismissAnalytics(dismissAnalytics);
    }

    /* JADX INFO: compiled from: AtHomeContentPageFragment.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0002J*\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0007J \u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/AtHomeContentPageFragment$Companion;", "", "<init>", "()V", "TAG", "", "ARG_CONTENT_ID", AtHomeContentPageFragment.REFRESH, "buildArguments", "Landroid/os/Bundle;", AnalyticsConstants.EVENT_ID, "refresh", "", "presentation", "newInstance", "Lcom/go/disney/disneycruise/athome/fragment/AtHomeContentPageFragment;", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        static /* synthetic */ Bundle buildArguments$default(Companion companion, String str, boolean z, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            return companion.buildArguments(str, z, str2);
        }

        private final Bundle buildArguments(String id, boolean refresh, String presentation) {
            Bundle bundle = new Bundle();
            bundle.putString(AtHomeContentPageFragment.ARG_CONTENT_ID, id);
            bundle.putBoolean(AtHomeContentPageFragment.REFRESH, refresh);
            bundle.putString(Template42PageFragment.ARG_PRESENTATION, presentation);
            return bundle;
        }

        public static /* synthetic */ AtHomeContentPageFragment newInstance$default(Companion companion, String str, boolean z, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            return companion.newInstance(str, z, str2);
        }

        @JvmStatic
        public final AtHomeContentPageFragment newInstance(String id, boolean refresh, String presentation) {
            AtHomeContentPageFragment atHomeContentPageFragment = new AtHomeContentPageFragment();
            atHomeContentPageFragment.setArguments(buildArguments(id, refresh, presentation));
            return atHomeContentPageFragment;
        }

        public static /* synthetic */ NavigationEntry getNavigationEntry$default(Companion companion, String str, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            return companion.getNavigationEntry(str, str2);
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry(String id, String presentation) {
            Intrinsics.checkNotNullParameter(id, AnalyticsConstants.EVENT_ID);
            FragmentNavigationEntry fragmentNavigationEntryBuild = new FragmentNavigationEntry.Builder(newInstance(id, false, presentation)).withContainerId(R.id.fragment_container).withAnimations(DclFragment.getStepToRightCustomAnimations()).build();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryBuild, "build(...)");
            return fragmentNavigationEntryBuild;
        }
    }
}
