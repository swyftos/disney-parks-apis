package com.disney.cruise.disneycruise.fragments;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.analytics.MenuLearnMoreAnalytics;
import com.disney.cruise.disneycruise.menu.di.MenuComponent;
import com.disney.cruise.disneycruise.menu.di.MenuComponentProvider;
import com.disney.cruise.disneycruise.viewmodels.MenuLearnMoreScreenState;
import com.disney.cruise.disneycruise.viewmodels.MenuLearnMoreViewModel;
import com.disney.cruise.disneycruise.viewmodels.MenuLearnMoreViewModelFactory;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.common.adapter.CommonImageViewDA;
import com.go.disney.disneycruise.common.adapter.LoaderBorderRoundedDA;
import com.go.disney.disneycruise.common.adapter.MessageWithIconViewDA;
import com.go.disney.disneycruise.common.adapter.MoreInfoViewDA;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import com.go.disney.disneycruise.onboard.app.BaseFragment;
import com.go.disney.disneycruise.onboard.model.LearnMore;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: MenuLearnMoreFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 A2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b!\u0010\u0016J\u000f\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u0004H\u0014¢\u0006\u0004\b#\u0010\u0003R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/MenuLearnMoreFragment;", "Lcom/go/disney/disneycruise/onboard/app/BaseFragment;", "<init>", "()V", "", "initWhiteCloseButtonListener", "observeScreenState", "Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreScreenState;", "state", "handleScreenState", "(Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreScreenState;)V", "observeLearnMoreRMs", "initAdapter", "initRecyclerView", "Lcom/go/disney/disneycruise/onboard/model/LearnMore;", "learnMore", "onLearnMoreDataLoaded", "(Lcom/go/disney/disneycruise/onboard/model/LearnMore;)V", "setStatusBarColor", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "onErrorBannerRetry", "trackState", "Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreViewModelFactory;", "menuLearnMoreViewModelFactory", "Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreViewModelFactory;", "getMenuLearnMoreViewModelFactory", "()Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreViewModelFactory;", "setMenuLearnMoreViewModelFactory", "(Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreViewModelFactory;)V", "Lcom/disney/cruise/disneycruise/analytics/MenuLearnMoreAnalytics;", "MenuLearnMoreAnalytics", "Lcom/disney/cruise/disneycruise/analytics/MenuLearnMoreAnalytics;", "getMenuLearnMoreAnalytics", "()Lcom/disney/cruise/disneycruise/analytics/MenuLearnMoreAnalytics;", "setMenuLearnMoreAnalytics", "(Lcom/disney/cruise/disneycruise/analytics/MenuLearnMoreAnalytics;)V", "Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "learnMoreAdapter", "Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreViewModel;", "viewModel", "Landroid/widget/TextView;", "whiteCloseButton", "Landroid/widget/TextView;", "Landroidx/recyclerview/widget/RecyclerView;", "learnMoreRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenuLearnMoreFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuLearnMoreFragment.kt\ncom/disney/cruise/disneycruise/fragments/MenuLearnMoreFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,174:1\n11#2,3:175\n14#2:179\n11#3:178\n*S KotlinDebug\n*F\n+ 1 MenuLearnMoreFragment.kt\ncom/disney/cruise/disneycruise/fragments/MenuLearnMoreFragment\n*L\n52#1:175,3\n52#1:179\n52#1:178\n*E\n"})
public final class MenuLearnMoreFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public MenuLearnMoreAnalytics MenuLearnMoreAnalytics;
    private DclBaseAdapter learnMoreAdapter;
    private RecyclerView learnMoreRecycleView;

    @Inject
    public MenuLearnMoreViewModelFactory menuLearnMoreViewModelFactory;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.cruise.disneycruise.fragments.MenuLearnMoreFragment$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenuLearnMoreFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });
    private TextView whiteCloseButton;

    /* JADX INFO: compiled from: MenuLearnMoreFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/MenuLearnMoreFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/cruise/disneycruise/fragments/MenuLearnMoreFragment;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MenuLearnMoreFragment newInstance() {
            return new MenuLearnMoreFragment();
        }
    }

    public final MenuLearnMoreViewModelFactory getMenuLearnMoreViewModelFactory() {
        MenuLearnMoreViewModelFactory menuLearnMoreViewModelFactory = this.menuLearnMoreViewModelFactory;
        if (menuLearnMoreViewModelFactory != null) {
            return menuLearnMoreViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("menuLearnMoreViewModelFactory");
        return null;
    }

    public final MenuLearnMoreAnalytics getMenuLearnMoreAnalytics() {
        MenuLearnMoreAnalytics menuLearnMoreAnalytics = this.MenuLearnMoreAnalytics;
        if (menuLearnMoreAnalytics != null) {
            return menuLearnMoreAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("MenuLearnMoreAnalytics");
        return null;
    }

    private final MenuLearnMoreViewModel getViewModel() {
        return (MenuLearnMoreViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MenuLearnMoreViewModel viewModel_delegate$lambda$0(MenuLearnMoreFragment menuLearnMoreFragment) {
        return (MenuLearnMoreViewModel) ViewModelProviders.of(menuLearnMoreFragment, menuLearnMoreFragment.getMenuLearnMoreViewModelFactory()).get(MenuLearnMoreViewModel.class);
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        MenuComponent menuComponent;
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        Application application = activity != null ? activity.getApplication() : null;
        MenuComponentProvider menuComponentProvider = application instanceof MenuComponentProvider ? (MenuComponentProvider) application : null;
        if (menuComponentProvider == null || (menuComponent = menuComponentProvider.getMenuComponent()) == null) {
            return;
        }
        menuComponent.inject(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.menu_learn_more_fragment, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.whiteCloseButton = (TextView) view.findViewById(R$id.whiteCloseButton);
        this.learnMoreRecycleView = (RecyclerView) view.findViewById(R$id.learnMoreRecycleView);
        initAdapter();
        initRecyclerView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        setStatusBarColor();
        initWhiteCloseButtonListener();
        observeScreenState();
        observeLearnMoreRMs();
        getViewModel().retrieveLearnMoreData();
    }

    private final void initWhiteCloseButtonListener() {
        TextView textView = this.whiteCloseButton;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.MenuLearnMoreFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MenuLearnMoreFragment.initWhiteCloseButtonListener$lambda$1(this.f$0, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initWhiteCloseButtonListener$lambda$1(MenuLearnMoreFragment menuLearnMoreFragment, View view) {
        FragmentActivity activity = menuLearnMoreFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void observeScreenState() {
        getViewModel().getScreenStateLiveData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.cruise.disneycruise.fragments.MenuLearnMoreFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.handleScreenState((MenuLearnMoreScreenState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenState(MenuLearnMoreScreenState state) {
        DclBaseAdapter dclBaseAdapter = null;
        if (state instanceof MenuLearnMoreScreenState.Loading) {
            hideServiceErrorBanner();
            DclBaseAdapter dclBaseAdapter2 = this.learnMoreAdapter;
            if (dclBaseAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("learnMoreAdapter");
            } else {
                dclBaseAdapter = dclBaseAdapter2;
            }
            dclBaseAdapter.setItems(((MenuLearnMoreScreenState.Loading) state).getSections());
            return;
        }
        if (state instanceof MenuLearnMoreScreenState.Success) {
            hideServiceErrorBanner();
            onLearnMoreDataLoaded(((MenuLearnMoreScreenState.Success) state).getLearnMore());
        } else if (state instanceof MenuLearnMoreScreenState.Error) {
            DclBaseAdapter dclBaseAdapter3 = this.learnMoreAdapter;
            if (dclBaseAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("learnMoreAdapter");
            } else {
                dclBaseAdapter = dclBaseAdapter3;
            }
            dclBaseAdapter.setItems(((MenuLearnMoreScreenState.Error) state).getSections());
            showGeneralServiceErrorBanner(true);
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
        getViewModel().retrieveLearnMoreData();
    }

    private final void observeLearnMoreRMs() {
        getViewModel().getLearnMoreRMs().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.cruise.disneycruise.fragments.MenuLearnMoreFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MenuLearnMoreFragment.observeLearnMoreRMs$lambda$4(this.f$0, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLearnMoreRMs$lambda$4(MenuLearnMoreFragment menuLearnMoreFragment, List list) {
        if (list != null) {
            DclBaseAdapter dclBaseAdapter = menuLearnMoreFragment.learnMoreAdapter;
            if (dclBaseAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("learnMoreAdapter");
                dclBaseAdapter = null;
            }
            dclBaseAdapter.setItems(list);
        }
    }

    private final void initAdapter() {
        HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to(125, new CommonImageViewDA()), TuplesKt.to(Integer.valueOf(WebSocketProtocol.PAYLOAD_SHORT), new MoreInfoViewDA()), TuplesKt.to(131, new MessageWithIconViewDA()), TuplesKt.to(154, new LoaderBorderRoundedDA()));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.learnMoreAdapter = new DclBaseAdapter(mapHashMapOf, contextRequireContext);
    }

    private final void initRecyclerView() {
        RecyclerView recyclerView = this.learnMoreRecycleView;
        if (recyclerView != null) {
            DclBaseAdapter dclBaseAdapter = this.learnMoreAdapter;
            if (dclBaseAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("learnMoreAdapter");
                dclBaseAdapter = null;
            }
            recyclerView.setAdapter(dclBaseAdapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        }
    }

    private final void onLearnMoreDataLoaded(LearnMore learnMore) {
        getViewModel().updateLearnMoreData(learnMore);
    }

    private final void setStatusBarColor() {
        FragmentActivity activity = getActivity();
        Window window = activity != null ? activity.getWindow() : null;
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
        }
        if (window != null) {
            window.setStatusBarColor(ContextCompat.getColor(requireContext(), R$color.accent));
        }
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment
    protected void trackState() {
        getMenuLearnMoreAnalytics().trackState();
    }
}
