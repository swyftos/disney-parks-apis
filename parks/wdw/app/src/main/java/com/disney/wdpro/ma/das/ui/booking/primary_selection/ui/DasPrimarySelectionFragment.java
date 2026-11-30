package com.disney.wdpro.ma.das.ui.booking.primary_selection.ui;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.das.ui.booking.primary_selection.navigation.DasPrimarySelectionNavData;
import com.disney.wdpro.ma.das.ui.common.ui.DasFragment;
import com.disney.wdpro.ma.das.ui.errors.BannerActionAdapterKt;
import com.disney.wdpro.ma.das.ui.errors.DasErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenAction;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenType;
import com.disney.wdpro.ma.das.ui.navigation.DasScreenActionModifier;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.MASimpleAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MARadioButtonGroupDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MATitleWithMessageDelegateAdapter;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.common.base.s;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 C2\u00020\u0001:\u0001CB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105H\u0016J&\u00106\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;2\b\u00104\u001a\u0004\u0018\u000105H\u0016J\u001a\u0010<\u001a\u0002032\u0006\u0010=\u001a\u0002072\b\u00104\u001a\u0004\u0018\u000105H\u0016J\u0012\u0010>\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105H\u0017J\u0010\u0010?\u001a\u0002032\u0006\u0010@\u001a\u00020AH\u0002J\b\u0010B\u001a\u000203H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R$\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR.\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010j\u0002`\u00138\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R4\u0010\"\u001a(\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&j\u0002`)0#j\u0002`*X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010-\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b.\u0010/¨\u0006D"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionFragment;", "Lcom/disney/wdpro/ma/das/ui/common/ui/DasFragment;", "<init>", "()V", "screenLoaderTag", _UrlKt.FRAGMENT_ENCODE_SET, "getScreenLoaderTag", "()Ljava/lang/String;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel;", "getViewModelFactory$ma_das_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$ma_das_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorBannerFactory;", "getBannerFactory$ma_das_ui_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$ma_das_ui_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "navData", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/navigation/DasPrimarySelectionNavData;", "adapter", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MASimpleAdapter;", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "continueButton", "Lcom/disney/wdpro/support/views/HyperionButton;", "screenActionController", "Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasScreenActionModifier;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenType;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationFlow;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasGraphActionController;", "isInitialLoad", _UrlKt.FRAGMENT_ENCODE_SET, "viewModel", "getViewModel", "()Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreate", _UrlKt.FRAGMENT_ENCODE_SET, "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onActivityCreated", "onUIStateChange", "state", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionViewModel$UIState;", "requestFocusOnHeader", "Companion", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasPrimarySelectionFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasPrimarySelectionFragment.kt\ncom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 MAFragmentExtensions.kt\ncom/disney/wdpro/ma/view_commons/extensions/MAFragmentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,160:1\n9#2,4:161\n12#3,3:165\n10#4,3:168\n13#4:172\n10#5:171\n*S KotlinDebug\n*F\n+ 1 DasPrimarySelectionFragment.kt\ncom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionFragment\n*L\n59#1:161,4\n83#1:165,3\n54#1:168,3\n54#1:172\n54#1:171\n*E\n"})
public final class DasPrimarySelectionFragment extends DasFragment {

    @NotNull
    private static final String ARG_DAS_PRIMARY_SELECTION_NAV_DATA = "ARG_DAS_PRIMARY_SELECTION_NAV_DATA";
    private MASimpleAdapter adapter;

    @Inject
    public BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory;
    private HyperionButton continueButton;
    private LinearLayoutManager layoutManager;
    private DasPrimarySelectionNavData navData;
    private RecyclerView recyclerView;
    private MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>> screenActionController;

    @Inject
    public MAViewModelFactory<DasPrimarySelectionViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private final String screenLoaderTag = "DasPrimarySelectionLoader";
    private boolean isInitialLoad = true;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.das.ui.booking.primary_selection.ui.a
        public final Object invoke() {
            return DasPrimarySelectionFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionFragment$Companion;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", DasPrimarySelectionFragment.ARG_DAS_PRIMARY_SELECTION_NAV_DATA, _UrlKt.FRAGMENT_ENCODE_SET, "newInstance", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/ui/DasPrimarySelectionFragment;", "navData", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/navigation/DasPrimarySelectionNavData;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final DasPrimarySelectionFragment newInstance(@NotNull DasPrimarySelectionNavData navData) {
            Intrinsics.checkNotNullParameter(navData, "navData");
            DasPrimarySelectionFragment dasPrimarySelectionFragment = new DasPrimarySelectionFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(DasPrimarySelectionFragment.ARG_DAS_PRIMARY_SELECTION_NAV_DATA, navData);
            dasPrimarySelectionFragment.setArguments(bundle);
            return dasPrimarySelectionFragment;
        }

        private Companion() {
        }
    }

    private final DasPrimarySelectionViewModel getViewModel() {
        return (DasPrimarySelectionViewModel) this.viewModel.getValue();
    }

    @JvmStatic
    @NotNull
    public static final DasPrimarySelectionFragment newInstance(@NotNull DasPrimarySelectionNavData dasPrimarySelectionNavData) {
        return INSTANCE.newInstance(dasPrimarySelectionNavData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onActivityCreated$lambda$0(DasPrimarySelectionFragment dasPrimarySelectionFragment, DasPrimarySelectionViewModel.UIState uIState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(uIState);
        dasPrimarySelectionFragment.onUIStateChange(uIState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1(DasPrimarySelectionFragment dasPrimarySelectionFragment) {
        if (!dasPrimarySelectionFragment.isInitialLoad) {
            dasPrimarySelectionFragment.getViewModel().onResumeFlow();
            return;
        }
        dasPrimarySelectionFragment.isInitialLoad = false;
        DasPrimarySelectionViewModel viewModel = dasPrimarySelectionFragment.getViewModel();
        DasPrimarySelectionNavData dasPrimarySelectionNavData = dasPrimarySelectionFragment.navData;
        if (dasPrimarySelectionNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasPrimarySelectionNavData = null;
        }
        viewModel.initFlow(dasPrimarySelectionNavData);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void onUIStateChange(DasPrimarySelectionViewModel.UIState state) throws NoWhenBranchMatchedException {
        if (state instanceof DasPrimarySelectionViewModel.UIState.Loading) {
            showLoadingScreen(((DasPrimarySelectionViewModel.UIState.Loading) state).getLoaderConfig());
            return;
        }
        r rVar = null;
        if (state instanceof DasPrimarySelectionViewModel.UIState.ScreenContentObtained) {
            DasPrimarySelectionViewModel.UIState.ScreenContentObtained screenContentObtained = (DasPrimarySelectionViewModel.UIState.ScreenContentObtained) state;
            getSnowballHeaderHelper().setTitle(screenContentObtained.getScreenTitle());
            TextView textView = this.continueButton;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("continueButton");
                textView = null;
            }
            textView.setText(screenContentObtained.getContinueButtonText().getText());
            r rVar2 = this.adapter;
            if (rVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                rVar = rVar2;
            }
            rVar.submitList(screenContentObtained.getViewTypes());
            requestFocusOnHeader();
            return;
        }
        if (!(state instanceof DasPrimarySelectionViewModel.UIState.ResumeScreenState)) {
            if (!(state instanceof DasPrimarySelectionViewModel.UIState.PrimarySelection)) {
                if (!(state instanceof DasPrimarySelectionViewModel.UIState.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                DasPrimarySelectionViewModel.UIState.Error error = (DasPrimarySelectionViewModel.UIState.Error) state;
                getBannerFactory$ma_das_ui_release().showBannerForMessageType(error.getErrorType(), BannerActionAdapterKt.toBannerActionListener(error.getBannerActionListener()));
                return;
            }
            r rVar3 = this.continueButton;
            if (rVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("continueButton");
            } else {
                rVar = rVar3;
            }
            rVar.setEnabled(true);
            return;
        }
        DasPrimarySelectionViewModel.UIState.ResumeScreenState resumeScreenState = (DasPrimarySelectionViewModel.UIState.ResumeScreenState) state;
        getSnowballHeaderHelper().setTitle(resumeScreenState.getScreenTitle());
        TextView textView2 = this.continueButton;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("continueButton");
            textView2 = null;
        }
        textView2.setText(resumeScreenState.getContinueButtonText().getText());
        View view = this.continueButton;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("continueButton");
            view = null;
        }
        view.setEnabled(resumeScreenState.isContinueEnabled());
        r rVar4 = this.adapter;
        if (rVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            rVar = rVar4;
        }
        rVar.submitList(resumeScreenState.getViewTypes());
        requestFocusOnHeader();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0(DasPrimarySelectionFragment dasPrimarySelectionFragment) {
        dasPrimarySelectionFragment.getViewModel().onContinueClicked();
        return Unit.INSTANCE;
    }

    private final void requestFocusOnHeader() {
        View view = this.recyclerView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view = null;
        }
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(getAccessibilityManager(view))) {
            MAHeaderHelper.requestFocusOnHeader$default(getSnowballHeaderHelper(), (Function0) null, 1, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DasPrimarySelectionViewModel viewModel_delegate$lambda$0(DasPrimarySelectionFragment dasPrimarySelectionFragment) {
        return (DasPrimarySelectionViewModel) v1.d(dasPrimarySelectionFragment, dasPrimarySelectionFragment.getViewModelFactory$ma_das_ui_release()).a(DasPrimarySelectionViewModel.class);
    }

    @NotNull
    public final BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> getBannerFactory$ma_das_ui_release() {
        BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory = this.bannerFactory;
        if (bannerFactory != null) {
            return bannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @Override // com.disney.wdpro.ma.das.ui.common.ui.DasFragment
    @NotNull
    protected String getScreenLoaderTag() {
        return this.screenLoaderTag;
    }

    @NotNull
    public final MAViewModelFactory<DasPrimarySelectionViewModel> getViewModelFactory$ma_das_ui_release() {
        MAViewModelFactory<DasPrimarySelectionViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>> mAGraphActionControllerRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(mAGraphActionControllerRequireActivity, "requireActivity(...)");
        s.F(mAGraphActionControllerRequireActivity instanceof MAGraphActionController, mAGraphActionControllerRequireActivity + " must implement " + MAGraphActionController.class.getName(), new Object[0]);
        if (mAGraphActionControllerRequireActivity == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.ma.support.navigation.MAGraphActionController<com.disney.wdpro.ma.support.navigation.MAGraphAction, com.disney.wdpro.ma.das.ui.navigation.DasScreenActionModifier, com.disney.wdpro.ma.support.navigation.MANavigationFlow<com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenType, com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenAction>>");
        }
        this.screenActionController = mAGraphActionControllerRequireActivity;
        this.adapter = new MASimpleAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(MATitleWithMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MATitleWithMessageDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter()), TuplesKt.to(Integer.valueOf(MARadioButtonGroupDelegateAdapter.Companion.getVIEW_TYPE()), new MARadioButtonGroupDelegateAdapter())}));
        this.layoutManager = new LinearLayoutManager(requireContext(), 1, false);
        RecyclerView recyclerView = this.recyclerView;
        View view = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        RecyclerView.q qVar = this.layoutManager;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            qVar = null;
        }
        recyclerView.setLayoutManager(qVar);
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        RecyclerView.h hVar = this.adapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            hVar = null;
        }
        recyclerView2.setAdapter(hVar);
        getViewModel().getStateChanges().observe(getViewLifecycleOwner(), new DasPrimarySelectionFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.das.ui.booking.primary_selection.ui.c
            public final Object invoke(Object obj) {
                return DasPrimarySelectionFragment.onActivityCreated$lambda$0(this.a, (DasPrimarySelectionViewModel.UIState) obj);
            }
        }));
        View view2 = this.recyclerView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            view = view2;
        }
        view.post(new Runnable() { // from class: com.disney.wdpro.ma.das.ui.booking.primary_selection.ui.d
            @Override // java.lang.Runnable
            public final void run() {
                DasPrimarySelectionFragment.onActivityCreated$lambda$1(this.a);
            }
        });
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        super/*androidx.fragment.app.Fragment*/.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        DasPrimarySelectionNavData dasPrimarySelectionNavData = null;
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(ARG_DAS_PRIMARY_SELECTION_NAV_DATA, DasPrimarySelectionNavData.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(ARG_DAS_PRIMARY_SELECTION_NAV_DATA);
                parcelable = (DasPrimarySelectionNavData) (parcelable2 instanceof DasPrimarySelectionNavData ? parcelable2 : null);
            }
            dasPrimarySelectionNavData = (DasPrimarySelectionNavData) parcelable;
        }
        if (dasPrimarySelectionNavData == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.navData = dasPrimarySelectionNavData;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_das_primary_selection, container, false);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.das_recycler_container);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.recyclerView = recyclerViewFindViewById;
        View viewFindViewById = view.findViewById(R.id.das_button_continue);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View view2 = (HyperionButton) viewFindViewById;
        this.continueButton = view2;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("continueButton");
            view2 = null;
        }
        ViewExtensionsKt.setOnDebouncedClickListener$default(view2, 0, new Function0() { // from class: com.disney.wdpro.ma.das.ui.booking.primary_selection.ui.b
            public final Object invoke() {
                return DasPrimarySelectionFragment.onViewCreated$lambda$0(this.a);
            }
        }, 1, (Object) null);
    }

    public final void setBannerFactory$ma_das_ui_release(@NotNull BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public final void setViewModelFactory$ma_das_ui_release(@NotNull MAViewModelFactory<DasPrimarySelectionViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
