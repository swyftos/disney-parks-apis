package com.disney.cruise.disneycruise.fragments;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.analytics.MenuLearnMoreAnalytics;
import com.disney.cruise.disneycruise.menu.di.MenuComponent;
import com.disney.cruise.disneycruise.menu.di.MenuComponentProvider;
import com.disney.cruise.disneycruise.viewmodels.MenuLearnMoreScreenState;
import com.disney.cruise.disneycruise.viewmodels.MenuLearnMoreViewModel;
import com.disney.cruise.disneycruise.viewmodels.MenuLearnMoreViewModelFactory;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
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
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MenuLearnMoreFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 B2\u00020\u0001:\u0001BB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b!\u0010\u0016J\u000f\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u0004H\u0014¢\u0006\u0004\b$\u0010\u0003R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010-\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u001b\u0010;\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006C"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/MenuLearnMoreFragment;", "Lcom/go/disney/disneycruise/onboard/app/BaseFragment;", "<init>", "()V", "", "initWhiteCloseButtonListener", "observeScreenState", "Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreScreenState;", "state", "handleScreenState", "(Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreScreenState;)V", "observeLearnMoreRMs", "initAdapter", "initRecyclerView", "Lcom/go/disney/disneycruise/onboard/model/LearnMore;", "learnMore", "onLearnMoreDataLoaded", "(Lcom/go/disney/disneycruise/onboard/model/LearnMore;)V", "setStatusBarColor", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "onErrorBannerRetry", "onResume", "trackState", "Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreViewModelFactory;", "menuLearnMoreViewModelFactory", "Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreViewModelFactory;", "getMenuLearnMoreViewModelFactory", "()Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreViewModelFactory;", "setMenuLearnMoreViewModelFactory", "(Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreViewModelFactory;)V", "Lcom/disney/cruise/disneycruise/analytics/MenuLearnMoreAnalytics;", "MenuLearnMoreAnalytics", "Lcom/disney/cruise/disneycruise/analytics/MenuLearnMoreAnalytics;", "getMenuLearnMoreAnalytics", "()Lcom/disney/cruise/disneycruise/analytics/MenuLearnMoreAnalytics;", "setMenuLearnMoreAnalytics", "(Lcom/disney/cruise/disneycruise/analytics/MenuLearnMoreAnalytics;)V", "Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "learnMoreAdapter", "Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreViewModel;", "viewModel", "Landroid/widget/TextView;", "whiteCloseButton", "Landroid/widget/TextView;", "Landroidx/recyclerview/widget/RecyclerView;", "learnMoreRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMenuLearnMoreFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuLearnMoreFragment.kt\ncom/disney/cruise/disneycruise/fragments/MenuLearnMoreFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,175:1\n11#2,3:176\n14#2:180\n11#3:179\n*S KotlinDebug\n*F\n+ 1 MenuLearnMoreFragment.kt\ncom/disney/cruise/disneycruise/fragments/MenuLearnMoreFragment\n*L\n50#1:176,3\n50#1:180\n50#1:179\n*E\n"})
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
        public final Object invoke() {
            return MenuLearnMoreFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });
    private TextView whiteCloseButton;

    /* JADX INFO: compiled from: MenuLearnMoreFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/MenuLearnMoreFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/cruise/disneycruise/fragments/MenuLearnMoreFragment;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.menu_learn_more_fragment, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*com.go.disney.disneycruise.app.DclFragment*/.onViewCreated(view, savedInstanceState);
        this.whiteCloseButton = (TextView) view.findViewById(R$id.whiteCloseButton);
        this.learnMoreRecycleView = view.findViewById(R$id.learnMoreRecycleView);
        initAdapter();
        initRecyclerView();
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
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

    public void onErrorBannerRetry() {
        getViewModel().retrieveLearnMoreData();
    }

    private final void observeLearnMoreRMs() {
        getViewModel().getLearnMoreRMs().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.cruise.disneycruise.fragments.MenuLearnMoreFragment$$ExternalSyntheticLambda1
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
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to(125, new CommonImageViewDA()), TuplesKt.to(126, new MoreInfoViewDA()), TuplesKt.to(131, new MessageWithIconViewDA()), TuplesKt.to(154, new LoaderBorderRoundedDA())});
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.learnMoreAdapter = new DclBaseAdapter(mapHashMapOf, contextRequireContext);
    }

    private final void initRecyclerView() {
        RecyclerView recyclerView = this.learnMoreRecycleView;
        if (recyclerView != null) {
            RecyclerView.Adapter adapter = this.learnMoreAdapter;
            if (adapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("learnMoreAdapter");
                adapter = null;
            }
            recyclerView.setAdapter(adapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        }
    }

    private final void onLearnMoreDataLoaded(LearnMore learnMore) {
        getViewModel().updateLearnMoreData(learnMore);
    }

    private final void setStatusBarColor() {
        DclBaseActivity activity = getActivity();
        DclBaseActivity dclBaseActivity = activity instanceof DclBaseActivity ? activity : null;
        if (dclBaseActivity != null) {
            dclBaseActivity.applyDiningLearnMoreSystemBars();
        }
    }

    public void onResume() {
        super.onResume();
        setStatusBarColor();
    }

    protected void trackState() {
        getMenuLearnMoreAnalytics().trackState();
    }
}
