package com.go.disney.disneycruise.athome.fragment;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.AtHomeComponent;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.adapter.AtHomePreferenceCenterAdapter;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.di.AtHomePreferenceCenterModule;
import com.go.disney.disneycruise.athome.viewmodel.AtHomePreferenceCenterViewModel;
import com.go.disney.disneycruise.athome.viewmodel.viewstate.AtHomePreferenceCenterViewState;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.adapter.CommonLottieViewDA;
import com.go.disney.disneycruise.common.adapter.ToggleViewDA;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AtHomePreferenceCenterFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 <2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001<B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u001a\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010'\u001a\u00020%H\u0016J\b\u0010(\u001a\u00020%H\u0016J\b\u0010)\u001a\u00020%H\u0002J\u0010\u0010*\u001a\u00020%2\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u0010-\u001a\u00020%2\u0006\u0010+\u001a\u00020.H\u0002J\u0010\u0010/\u001a\u00020%2\u0006\u0010+\u001a\u000200H\u0002J\u0010\u00101\u001a\u00020%2\u0006\u0010+\u001a\u000202H\u0002J\b\u00103\u001a\u00020%H\u0016J\b\u00104\u001a\u00020%H\u0002J\b\u00105\u001a\u00020%H\u0002J\u0018\u00106\u001a\u00020%2\u0006\u00107\u001a\u00020\u00142\u0006\u00108\u001a\u000209H\u0016J\b\u0010:\u001a\u00020%H\u0016J\b\u0010;\u001a\u00020%H\u0016R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/AtHomePreferenceCenterFragment;", "Lcom/go/disney/disneycruise/athome/fragment/AtHomeBaseFragment;", "Lcom/go/disney/disneycruise/common/adapter/ToggleViewDA$ToggleListener;", "Lcom/go/disney/disneycruise/common/adapter/CommonLottieViewDA$CloseButtonListener;", "<init>", "()V", "preferenceCenterAdapter", "Lcom/go/disney/disneycruise/athome/adapter/AtHomePreferenceCenterAdapter;", "getPreferenceCenterAdapter", "()Lcom/go/disney/disneycruise/athome/adapter/AtHomePreferenceCenterAdapter;", "setPreferenceCenterAdapter", "(Lcom/go/disney/disneycruise/athome/adapter/AtHomePreferenceCenterAdapter;)V", "preferenceCenterViewModelFactory", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomePreferenceCenterViewModel;", "getPreferenceCenterViewModelFactory", "()Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "setPreferenceCenterViewModelFactory", "(Lcom/go/disney/disneycruise/common/DclViewModelFactory;)V", "isStackView", "", "viewModel", "getViewModel", "()Lcom/go/disney/disneycruise/athome/viewmodel/AtHomePreferenceCenterViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "recyclerViewPreferenceCenter", "Landroidx/recyclerview/widget/RecyclerView;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onResume", "trackState", "addObservers", "isLoading", "state", "Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/AtHomePreferenceCenterViewState$UMSubscriptionStateIsLoading;", "setToggleState", "Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/AtHomePreferenceCenterViewState$UMSubscriptionStateLoaded;", "showError", "Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/AtHomePreferenceCenterViewState$ToggleStateError;", "updateToggleState", "Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/AtHomePreferenceCenterViewState$UMSubscriptionStateChanged;", "onErrorBannerRetry", "injectComponent", "initRecyclerView", "onToggleChange", "isChecked", "toggleTitle", "", "onCloseButtonClicked", "onStop", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nAtHomePreferenceCenterFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtHomePreferenceCenterFragment.kt\ncom/go/disney/disneycruise/athome/fragment/AtHomePreferenceCenterFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,154:1\n11#2,3:155\n14#2:159\n11#3:158\n*S KotlinDebug\n*F\n+ 1 AtHomePreferenceCenterFragment.kt\ncom/go/disney/disneycruise/athome/fragment/AtHomePreferenceCenterFragment\n*L\n44#1:155,3\n44#1:159\n44#1:158\n*E\n"})
public final class AtHomePreferenceCenterFragment extends AtHomeBaseFragment implements ToggleViewDA.ToggleListener, CommonLottieViewDA.CloseButtonListener {
    public static final String ARG_IS_STACK = "ARG_IS_STACK";
    private boolean isStackView;

    @Inject
    public AtHomePreferenceCenterAdapter preferenceCenterAdapter;

    @Inject
    public DclViewModelFactory<AtHomePreferenceCenterViewModel> preferenceCenterViewModelFactory;
    private RecyclerView recyclerViewPreferenceCenter;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomePreferenceCenterFragment$$ExternalSyntheticLambda0
        public final Object invoke() {
            return AtHomePreferenceCenterFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public final AtHomePreferenceCenterAdapter getPreferenceCenterAdapter() {
        AtHomePreferenceCenterAdapter atHomePreferenceCenterAdapter = this.preferenceCenterAdapter;
        if (atHomePreferenceCenterAdapter != null) {
            return atHomePreferenceCenterAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("preferenceCenterAdapter");
        return null;
    }

    public final void setPreferenceCenterAdapter(AtHomePreferenceCenterAdapter atHomePreferenceCenterAdapter) {
        Intrinsics.checkNotNullParameter(atHomePreferenceCenterAdapter, "<set-?>");
        this.preferenceCenterAdapter = atHomePreferenceCenterAdapter;
    }

    public final DclViewModelFactory<AtHomePreferenceCenterViewModel> getPreferenceCenterViewModelFactory() {
        DclViewModelFactory<AtHomePreferenceCenterViewModel> dclViewModelFactory = this.preferenceCenterViewModelFactory;
        if (dclViewModelFactory != null) {
            return dclViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("preferenceCenterViewModelFactory");
        return null;
    }

    public final void setPreferenceCenterViewModelFactory(DclViewModelFactory<AtHomePreferenceCenterViewModel> dclViewModelFactory) {
        Intrinsics.checkNotNullParameter(dclViewModelFactory, "<set-?>");
        this.preferenceCenterViewModelFactory = dclViewModelFactory;
    }

    private final AtHomePreferenceCenterViewModel getViewModel() {
        return (AtHomePreferenceCenterViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AtHomePreferenceCenterViewModel viewModel_delegate$lambda$0(AtHomePreferenceCenterFragment atHomePreferenceCenterFragment) {
        return (AtHomePreferenceCenterViewModel) ViewModelProviders.of(atHomePreferenceCenterFragment, atHomePreferenceCenterFragment.getPreferenceCenterViewModelFactory()).get(AtHomePreferenceCenterViewModel.class);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_athome_preference_center, container, false);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.recyclerViewPreferenceCenter = view.findViewById(R.id.recyclerViewPreferenceCenter);
        injectComponent();
        initRecyclerView();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.isStackView = arguments.getBoolean(ARG_IS_STACK);
        }
        addObservers();
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        super.onResume();
        getPreferenceCenterAdapter().playAnimation();
        getViewModel().getUMSubscriptionState(this.isStackView);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void trackState() {
        getViewModel().trackState();
    }

    private final void addObservers() {
        getViewModel().getGetAtHomePreferenceCenterViewState().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.athome.fragment.AtHomePreferenceCenterFragment$$ExternalSyntheticLambda1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                AtHomePreferenceCenterFragment.addObservers$lambda$2(this.f$0, (AtHomePreferenceCenterViewState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void addObservers$lambda$2(AtHomePreferenceCenterFragment atHomePreferenceCenterFragment, AtHomePreferenceCenterViewState atHomePreferenceCenterViewState) throws NoWhenBranchMatchedException {
        if (atHomePreferenceCenterViewState instanceof AtHomePreferenceCenterViewState.UMSubscriptionStateIsLoading) {
            atHomePreferenceCenterFragment.isLoading((AtHomePreferenceCenterViewState.UMSubscriptionStateIsLoading) atHomePreferenceCenterViewState);
            return;
        }
        if (atHomePreferenceCenterViewState instanceof AtHomePreferenceCenterViewState.UMSubscriptionStateLoaded) {
            atHomePreferenceCenterFragment.setToggleState((AtHomePreferenceCenterViewState.UMSubscriptionStateLoaded) atHomePreferenceCenterViewState);
        } else if (atHomePreferenceCenterViewState instanceof AtHomePreferenceCenterViewState.ToggleStateError) {
            atHomePreferenceCenterFragment.showError((AtHomePreferenceCenterViewState.ToggleStateError) atHomePreferenceCenterViewState);
        } else {
            if (!(atHomePreferenceCenterViewState instanceof AtHomePreferenceCenterViewState.UMSubscriptionStateChanged)) {
                throw new NoWhenBranchMatchedException();
            }
            atHomePreferenceCenterFragment.updateToggleState((AtHomePreferenceCenterViewState.UMSubscriptionStateChanged) atHomePreferenceCenterViewState);
        }
    }

    private final void isLoading(AtHomePreferenceCenterViewState.UMSubscriptionStateIsLoading state) {
        AtHomePreferenceCenterAdapter.setData$default(getPreferenceCenterAdapter(), state.getViews(), false, 2, null);
    }

    private final void setToggleState(AtHomePreferenceCenterViewState.UMSubscriptionStateLoaded state) {
        AtHomePreferenceCenterAdapter.setData$default(getPreferenceCenterAdapter(), state.getViews(), false, 2, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void showError(AtHomePreferenceCenterViewState.ToggleStateError state) throws NoWhenBranchMatchedException {
        boolean withRetry = state.getWithRetry();
        if (withRetry) {
            showErrorBannerWithRetry(getView(), getString(R$string.banner_general_service_error_message), getString(R$string.banner_general_service_error_title));
        } else {
            if (withRetry) {
                throw new NoWhenBranchMatchedException();
            }
            showErrorBanner(getView(), getString(R$string.banner_general_service_error_title), getString(R$string.banner_general_service_error_message));
        }
        getPreferenceCenterAdapter().setData(state.getViews(), true);
    }

    private final void updateToggleState(AtHomePreferenceCenterViewState.UMSubscriptionStateChanged state) {
        AtHomePreferenceCenterAdapter.setData$default(getPreferenceCenterAdapter(), state.getViews(), false, 2, null);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
        super.onErrorBannerRetry();
        getViewModel().errorBannerRetry(this.isStackView);
    }

    private final void injectComponent() {
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
        AtHomeComponent atHomeComponent = ((AtHomeComponentProvider) application).getAtHomeComponent();
        Context applicationContext = requireActivity().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        atHomeComponent.plus(new AtHomePreferenceCenterModule(applicationContext, this)).inject(this);
    }

    private final void initRecyclerView() {
        RecyclerView recyclerView = this.recyclerViewPreferenceCenter;
        if (recyclerView != null) {
            recyclerView.setAdapter(getPreferenceCenterAdapter());
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        }
    }

    @Override // com.go.disney.disneycruise.common.adapter.ToggleViewDA.ToggleListener
    public void onToggleChange(boolean isChecked, String toggleTitle) {
        Intrinsics.checkNotNullParameter(toggleTitle, "toggleTitle");
        hideErrorBanner();
        getViewModel().onToggleChange(isChecked, toggleTitle);
    }

    @Override // com.go.disney.disneycruise.common.adapter.CommonLottieViewDA.CloseButtonListener
    public void onCloseButtonClicked() {
        requireActivity().finish();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onStop() {
        super.onStop();
        hideErrorBanner();
    }

    /* JADX INFO: compiled from: AtHomePreferenceCenterFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tJ\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/AtHomePreferenceCenterFragment$Companion;", "", "<init>", "()V", AtHomePreferenceCenterFragment.ARG_IS_STACK, "", "newInstance", "Lcom/go/disney/disneycruise/athome/fragment/AtHomePreferenceCenterFragment;", "bundle", "Landroid/os/Bundle;", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "Landroidx/fragment/app/Fragment;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ AtHomePreferenceCenterFragment newInstance$default(Companion companion, Bundle bundle, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = null;
            }
            return companion.newInstance(bundle);
        }

        public final AtHomePreferenceCenterFragment newInstance(Bundle bundle) {
            AtHomePreferenceCenterFragment atHomePreferenceCenterFragment = new AtHomePreferenceCenterFragment();
            atHomePreferenceCenterFragment.setArguments(bundle);
            return atHomePreferenceCenterFragment;
        }

        public final NavigationEntry<Fragment> getNavigationEntry() {
            FragmentNavigationEntry.Builder builder = new FragmentNavigationEntry.Builder(newInstance$default(this, null, 1, null));
            builder.withContainerId(R.id.fragment_container);
            builder.withAnimations(new NavigationEntry.CustomAnimations(com.disney.wdpro.R.anim.slide_in_from_right, com.disney.wdpro.R.anim.slide_out_to_left, com.disney.wdpro.R.anim.slide_in_from_left, com.disney.wdpro.R.anim.slide_out_to_right));
            FragmentNavigationEntry fragmentNavigationEntryBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryBuild, "build(...)");
            return fragmentNavigationEntryBuild;
        }
    }
}
