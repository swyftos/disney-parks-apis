package com.disney.cruise.disneycruise.feature.disneyunchartedadventure.view;

import android.app.Application;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.DclBaseApplication;
import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.di.DisneyUnchartedAdventureLearnMoreComponent;
import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.viewmodel.DisneyUnchartedLearnMoreViewModel;
import com.disney.wdpro.R$color;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.common.ext.ViewModelExtensionsKt;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment;
import com.go.disney.disneycruise.sdui.view.GenericServiceDrivenScreenState;
import com.go.disney.disneycruise.util.AccessibilityUtils;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DisneyUnchartedAdventureLearnMoreFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J!\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR(\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001b\u0010,\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001e\u00105\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u000304038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u00067"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/disneyunchartedadventure/view/DisneyUnchartedAdventureLearnMoreFragment;", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenFragment;", "<init>", "()V", "", "initNavigationLiveData", "initWhiteCloseButtonListener", "setupRecyclerView", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenScreenState;", "screenState", "handleScreenState", "(Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenScreenState;)V", "", "color", "", "shadow", "setCloseButtonColor", "(IF)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "actionEventId", "", "action", "onClickEvent", "(ILjava/lang/Object;)V", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "Lcom/disney/cruise/disneycruise/feature/disneyunchartedadventure/viewmodel/DisneyUnchartedLearnMoreViewModel;", "moreViewModelFactory", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "getMoreViewModelFactory", "()Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "setMoreViewModelFactory", "(Lcom/go/disney/disneycruise/common/DclViewModelFactory;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/cruise/disneycruise/feature/disneyunchartedadventure/viewmodel/DisneyUnchartedLearnMoreViewModel;", "viewModel", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/widget/TextView;", "btnClose", "Landroid/widget/TextView;", "Landroidx/lifecycle/Observer;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationStateObserver", "Landroidx/lifecycle/Observer;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisneyUnchartedAdventureLearnMoreFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyUnchartedAdventureLearnMoreFragment.kt\ncom/disney/cruise/disneycruise/feature/disneyunchartedadventure/view/DisneyUnchartedAdventureLearnMoreFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,155:1\n39#2,2:156\n27#2:158\n41#2:159\n11#2,3:160\n14#2:164\n11#3:163\n*S KotlinDebug\n*F\n+ 1 DisneyUnchartedAdventureLearnMoreFragment.kt\ncom/disney/cruise/disneycruise/feature/disneyunchartedadventure/view/DisneyUnchartedAdventureLearnMoreFragment\n*L\n64#1:156,2\n64#1:158\n64#1:159\n37#1:160,3\n37#1:164\n37#1:163\n*E\n"})
public final class DisneyUnchartedAdventureLearnMoreFragment extends GenericServiceDrivenFragment {
    private TextView btnClose;

    @Inject
    public DclViewModelFactory<DisneyUnchartedLearnMoreViewModel> moreViewModelFactory;
    private RecyclerView recyclerView;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.disney.cruise.disneycruise.feature.disneyunchartedadventure.view.DisneyUnchartedAdventureLearnMoreFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DisneyUnchartedAdventureLearnMoreFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });
    private final Observer<NavigationEntry<?>> navigationStateObserver = new Observer() { // from class: com.disney.cruise.disneycruise.feature.disneyunchartedadventure.view.DisneyUnchartedAdventureLearnMoreFragment$$ExternalSyntheticLambda2
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            DisneyUnchartedAdventureLearnMoreFragment.navigationStateObserver$lambda$1(this.f$0, (NavigationEntry) obj);
        }
    };

    public final DclViewModelFactory<DisneyUnchartedLearnMoreViewModel> getMoreViewModelFactory() {
        DclViewModelFactory<DisneyUnchartedLearnMoreViewModel> dclViewModelFactory = this.moreViewModelFactory;
        if (dclViewModelFactory != null) {
            return dclViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("moreViewModelFactory");
        return null;
    }

    private final DisneyUnchartedLearnMoreViewModel getViewModel() {
        return (DisneyUnchartedLearnMoreViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisneyUnchartedLearnMoreViewModel viewModel_delegate$lambda$0(DisneyUnchartedAdventureLearnMoreFragment disneyUnchartedAdventureLearnMoreFragment) {
        return (DisneyUnchartedLearnMoreViewModel) ViewModelProviders.of(disneyUnchartedAdventureLearnMoreFragment, disneyUnchartedAdventureLearnMoreFragment.getMoreViewModelFactory()).get(DisneyUnchartedLearnMoreViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void navigationStateObserver$lambda$1(DisneyUnchartedAdventureLearnMoreFragment disneyUnchartedAdventureLearnMoreFragment, NavigationEntry navigationEntry) {
        NavigationExecutor navigationExecutor;
        if (!(disneyUnchartedAdventureLearnMoreFragment.getActivity() instanceof NavigationExecutor) || (navigationExecutor = (NavigationExecutor) disneyUnchartedAdventureLearnMoreFragment.getActivity()) == null) {
            return;
        }
        navigationExecutor.navigate(null, navigationEntry);
    }

    @Override // com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        DisneyUnchartedAdventureLearnMoreComponent disneyUnchartedAdventureLearnMoreComponent;
        super.onCreate(savedInstanceState);
        Application application = requireActivity().getApplication();
        DclBaseApplication dclBaseApplication = application instanceof DclBaseApplication ? (DclBaseApplication) application : null;
        if (dclBaseApplication == null || (disneyUnchartedAdventureLearnMoreComponent = dclBaseApplication.getDisneyUnchartedAdventureLearnMoreComponent()) == null) {
            return;
        }
        disneyUnchartedAdventureLearnMoreComponent.inject(this);
    }

    @Override // com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.stackListener.showHeader(8);
        this.recyclerView = (RecyclerView) view.findViewById(R$id.listContent);
        this.btnClose = (TextView) view.findViewById(R$id.btnClose);
        initWhiteCloseButtonListener();
        setupRecyclerView();
        LiveData<GenericServiceDrivenScreenState> screenStateLiveData = getViewModel().getScreenStateLiveData();
        ViewModelExtensionsKt.unObserve(this, screenStateLiveData);
        screenStateLiveData.observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.feature.disneyunchartedadventure.view.DisneyUnchartedAdventureLearnMoreFragment$onViewCreated$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                this.$receiver$inlined.handleScreenState((GenericServiceDrivenScreenState) t);
            }
        });
        initNavigationLiveData();
    }

    private final void initNavigationLiveData() {
        getViewModel().getNavigationStateLiveData().observe(getViewLifecycleOwner(), this.navigationStateObserver);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getViewModel().fetchDisneyUnchartedAdventureLearnMoreContent();
    }

    private final void initWhiteCloseButtonListener() {
        TextView textView = this.btnClose;
        if (textView != null) {
            AccessibilityUtils.INSTANCE.setAccessibilityFocus(textView, 500L, true);
        }
        TextView textView2 = this.btnClose;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = this.btnClose;
        if (textView3 != null) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.disneyunchartedadventure.view.DisneyUnchartedAdventureLearnMoreFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DisneyUnchartedAdventureLearnMoreFragment.initWhiteCloseButtonListener$lambda$3(this.f$0, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initWhiteCloseButtonListener$lambda$3(DisneyUnchartedAdventureLearnMoreFragment disneyUnchartedAdventureLearnMoreFragment, View view) {
        disneyUnchartedAdventureLearnMoreFragment.getViewModel().trackDismissAnalytics();
        FragmentActivity activity = disneyUnchartedAdventureLearnMoreFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void setupRecyclerView() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.disney.cruise.disneycruise.feature.disneyunchartedadventure.view.DisneyUnchartedAdventureLearnMoreFragment.setupRecyclerView.1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    super.onScrolled(recyclerView2, dx, dy);
                    RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    if (DisneyUnchartedAdventureLearnMoreFragment.this.getContentAdapter().getItemCount() > 0) {
                        if (linearLayoutManager.findFirstCompletelyVisibleItemPosition() != 0) {
                            TextView textView = DisneyUnchartedAdventureLearnMoreFragment.this.btnClose;
                            if (textView != null) {
                                textView.setVisibility(8);
                                return;
                            }
                            return;
                        }
                        TextView textView2 = DisneyUnchartedAdventureLearnMoreFragment.this.btnClose;
                        if (textView2 != null) {
                            textView2.setVisibility(0);
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenState(GenericServiceDrivenScreenState screenState) {
        if (screenState != null) {
            if (screenState instanceof GenericServiceDrivenScreenState.Success) {
                setCloseButtonColor(R$color.white, 8.0f);
                getContentAdapter().setData(((GenericServiceDrivenScreenState.Success) screenState).getSections());
                hideContentLoadingDialog();
                return;
            }
            if (screenState instanceof GenericServiceDrivenScreenState.Loading) {
                setCloseButtonColor(com.go.disney.disneycruise.R$color.polaris_active_teal, 0.0f);
                getContentAdapter().clearItemsAndNotify();
                showContentLoadingDialog(R$string.loading_ellipsis);
                hideCurrentErrorBanner();
                return;
            }
            if (screenState instanceof GenericServiceDrivenScreenState.Error) {
                setCloseButtonColor(com.go.disney.disneycruise.R$color.polaris_active_teal, 0.0f);
                if (isConnectedToShipNetwork()) {
                    showGeneralServiceErrorBanner();
                } else {
                    onNetworkConnectivityLost();
                }
                hideContentLoadingDialog();
                getContentAdapter().setData(((GenericServiceDrivenScreenState.Error) screenState).getSections());
                return;
            }
            if (!(screenState instanceof GenericServiceDrivenScreenState.ClearView)) {
                throw new NoWhenBranchMatchedException();
            }
            hideContentLoadingDialog();
        }
    }

    private final void setCloseButtonColor(int color, float shadow) {
        TextView textView = this.btnClose;
        if (textView != null) {
            textView.setTextColor(getResources().getColor(color, null));
        }
        TextView textView2 = this.btnClose;
        if (textView2 != null) {
            textView2.setShadowLayer(shadow, 0.0f, 0.0f, com.go.disney.disneycruise.R$color.template_44_close_button_shadow_color);
        }
    }

    @Override // com.go.disney.disneycruise.sdui.view.GenericServiceDrivenFragment, com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener, com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener
    public void onClickEvent(int actionEventId, Object action) {
        if (action instanceof ActionEvent) {
            getViewModel().onItemClicked((ActionEvent) action);
        }
    }
}
