package com.disney.wdpro.ma.orion.ui.legal;

import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.accessibility.delegates.MARecyclerViewAccessibilityDelegate;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.databinding.FragmentOrionLegalDetailsBinding;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.legal.adapter.OrionLegalDetailsAdapter;
import com.disney.wdpro.ma.orion.ui.legal.di.OrionLegalDetailsActivitySubcomponentProvider;
import com.disney.wdpro.ma.orion.ui.legal.di.OrionLegalDetailsModule;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickySectionTitleDelegateAdapter;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 52\u00020\u00012\u00020\u0002:\u00015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J&\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0012\u0010,\u001a\u00020-2\b\u0010*\u001a\u0004\u0018\u00010+H\u0017J\b\u0010.\u001a\u00020-H\u0016J\b\u0010/\u001a\u00020-H\u0002J\b\u00100\u001a\u00020-H\u0002J\b\u00101\u001a\u00020-H\u0002J\u0010\u00102\u001a\u00020-2\u0006\u00103\u001a\u000204H\u0002R.\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\t8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010 \u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b!\u0010\"¨\u00066"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "<init>", "()V", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerFactory;", "getBannerFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsViewModel;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "_binding", "Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionLegalDetailsBinding;", "binding", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionLegalDetailsBinding;", "legalDetailsAdapter", "Lcom/disney/wdpro/ma/orion/ui/legal/adapter/OrionLegalDetailsAdapter;", "getLegalDetailsAdapter", "()Lcom/disney/wdpro/ma/orion/ui/legal/adapter/OrionLegalDetailsAdapter;", "legalDetailsAdapter$delegate", "Lkotlin/Lazy;", "viewModel", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsViewModel;", "viewModel$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityCreated", "", "onDestroyView", "initRecyclerView", "injectFragment", "initViewModel", "handleStateChanges", "state", "Lcom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsViewModel$LegalDetailsState;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionLegalDetailsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionLegalDetailsFragment.kt\ncom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,135:1\n19#2,4:136\n10#3,3:140\n13#3:144\n10#4:143\n*S KotlinDebug\n*F\n+ 1 OrionLegalDetailsFragment.kt\ncom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsFragment\n*L\n101#1:136,4\n53#1:140,3\n53#1:144\n53#1:143\n*E\n"})
public final class OrionLegalDetailsFragment extends Fragment implements MAViewAccessibilityExtensions, TraceFieldInterface {

    @NotNull
    private static final String ARG_ANALYTICS_PRODUCT_TYPE = "ARG_ANALYTICS_PRODUCT_TYPE";

    @NotNull
    private static final String ARG_PARK_ID = "ARG_PARK_ID";

    @NotNull
    private static final String ARG_POLICY_TYPE = "ARG_POLICY_TYPE";

    @Nullable
    private FragmentOrionLegalDetailsBinding _binding;
    public Trace _nr_trace;

    @Inject
    public BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory;

    /* JADX INFO: renamed from: legalDetailsAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy legalDetailsAdapter = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.legal.c
        public final Object invoke() {
            return OrionLegalDetailsFragment.legalDetailsAdapter_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.legal.d
        public final Object invoke() {
            return OrionLegalDetailsFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionLegalDetailsViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsFragment$Companion;", "", "<init>", "()V", OrionLegalDetailsFragment.ARG_POLICY_TYPE, "", OrionLegalDetailsFragment.ARG_PARK_ID, OrionLegalDetailsFragment.ARG_ANALYTICS_PRODUCT_TYPE, "createInstance", "Lcom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsFragment;", OrionDeepLinkConstants.POLICY_TYPE_KEY, ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;", "parkId", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ OrionLegalDetailsFragment createInstance$default(Companion companion, String str, OrionAnalyticsProductType orionAnalyticsProductType, String str2, int i, Object obj) {
            if ((i & 4) != 0) {
                str2 = null;
            }
            return companion.createInstance(str, orionAnalyticsProductType, str2);
        }

        @NotNull
        public final OrionLegalDetailsFragment createInstance(@NotNull String policyType, @NotNull OrionAnalyticsProductType productType, @Nullable String parkId) {
            Intrinsics.checkNotNullParameter(policyType, OrionDeepLinkConstants.POLICY_TYPE_KEY);
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            OrionLegalDetailsFragment orionLegalDetailsFragment = new OrionLegalDetailsFragment();
            Bundle bundle = new Bundle();
            bundle.putString(OrionLegalDetailsFragment.ARG_POLICY_TYPE, policyType);
            bundle.putString(OrionLegalDetailsFragment.ARG_PARK_ID, parkId);
            bundle.putSerializable(OrionLegalDetailsFragment.ARG_ANALYTICS_PRODUCT_TYPE, productType);
            orionLegalDetailsFragment.setArguments(bundle);
            return orionLegalDetailsFragment;
        }

        private Companion() {
        }
    }

    private final FragmentOrionLegalDetailsBinding getBinding() {
        FragmentOrionLegalDetailsBinding fragmentOrionLegalDetailsBinding = this._binding;
        Intrinsics.checkNotNull(fragmentOrionLegalDetailsBinding);
        return fragmentOrionLegalDetailsBinding;
    }

    private final OrionLegalDetailsAdapter getLegalDetailsAdapter() {
        return (OrionLegalDetailsAdapter) this.legalDetailsAdapter.getValue();
    }

    private final OrionLegalDetailsViewModel getViewModel() {
        return (OrionLegalDetailsViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleStateChanges(OrionLegalDetailsViewModel.LegalDetailsState state) throws NoWhenBranchMatchedException {
        if (state instanceof OrionLegalDetailsViewModel.LegalDetailsState.ContentRetrieved) {
            getLegalDetailsAdapter().submitList(((OrionLegalDetailsViewModel.LegalDetailsState.ContentRetrieved) state).getModelsList());
        } else {
            if (!(state instanceof OrionLegalDetailsViewModel.LegalDetailsState.LegalError)) {
                throw new NoWhenBranchMatchedException();
            }
            OrionLegalDetailsViewModel.LegalDetailsState.LegalError legalError = (OrionLegalDetailsViewModel.LegalDetailsState.LegalError) state;
            getBannerFactory$orion_ui_release().showBannerForMessageType(legalError.getError(), legalError.getThrowable(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.legal.b
                public final Object invoke(Object obj) {
                    return OrionLegalDetailsFragment.handleStateChanges$lambda$0(this.a, (BannerAction) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleStateChanges$lambda$0(OrionLegalDetailsFragment orionLegalDetailsFragment, BannerAction bannerAction) {
        Intrinsics.checkNotNullParameter(bannerAction, "it");
        r activity = orionLegalDetailsFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    private final void initRecyclerView() {
        getBinding().legalItemsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        getBinding().legalItemsRecyclerView.setAdapter(getLegalDetailsAdapter());
        RecyclerView recyclerView = getBinding().legalItemsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "legalItemsRecyclerView");
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(getAccessibilityManager(recyclerView))) {
            getBinding().legalItemsRecyclerView.setFocusable(false);
            getBinding().legalItemsRecyclerView.setItemAnimator((RecyclerView.n) null);
            RecyclerView recyclerView2 = getBinding().legalItemsRecyclerView;
            MARecyclerViewAccessibilityDelegate.Config config = new MARecyclerViewAccessibilityDelegate.Config(true, true);
            RecyclerView recyclerView3 = getBinding().legalItemsRecyclerView;
            Intrinsics.checkNotNullExpressionValue(recyclerView3, "legalItemsRecyclerView");
            recyclerView2.setAccessibilityDelegateCompat(new MARecyclerViewAccessibilityDelegate(config, recyclerView3));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void initViewModel() throws NoWhenBranchMatchedException {
        OrionAnalyticsProductType orionAnalyticsProductType;
        OrionAnalyticsProductType orionAnalyticsProductTypeValueOf;
        Object serializable;
        getViewModel().getScreenState().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.ma.orion.ui.legal.a
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                OrionLegalDetailsFragment.initViewModel$lambda$0(this.a, (OrionLegalDetailsViewModel.LegalDetailsState) obj);
            }
        });
        OrionLegalDetailsViewModel viewModel = getViewModel();
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(ARG_POLICY_TYPE) : null;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                serializable = arguments2.getSerializable(ARG_ANALYTICS_PRODUCT_TYPE, OrionAnalyticsProductType.class);
            } else {
                Object serializable2 = arguments2.getSerializable(ARG_ANALYTICS_PRODUCT_TYPE);
                if (!(serializable2 instanceof OrionAnalyticsProductType)) {
                    serializable2 = null;
                }
                serializable = (OrionAnalyticsProductType) serializable2;
            }
            orionAnalyticsProductType = (OrionAnalyticsProductType) serializable;
        } else {
            orionAnalyticsProductType = null;
        }
        if (orionAnalyticsProductType == null) {
            orionAnalyticsProductType = null;
        }
        if (orionAnalyticsProductType == null || (orionAnalyticsProductTypeValueOf = OrionAnalyticsProductType.valueOf(orionAnalyticsProductType.name())) == null) {
            orionAnalyticsProductTypeValueOf = OrionAnalyticsProductType.NONE;
        }
        Bundle arguments3 = getArguments();
        viewModel.initialize(string, orionAnalyticsProductTypeValueOf, arguments3 != null ? arguments3.getString(ARG_PARK_ID) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void initViewModel$lambda$0(OrionLegalDetailsFragment orionLegalDetailsFragment, OrionLegalDetailsViewModel.LegalDetailsState legalDetailsState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(legalDetailsState);
        orionLegalDetailsFragment.handleStateChanges(legalDetailsState);
    }

    private final void injectFragment() {
        OrionLegalDetailsActivitySubcomponentProvider activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.legal.di.OrionLegalDetailsActivitySubcomponentProvider");
        activity.getLegalDetailsActivitySubcomponent().getLegalDetailsFragmentSubcomponentBuilder().legalDetailsModule(new OrionLegalDetailsModule(this)).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionLegalDetailsAdapter legalDetailsAdapter_delegate$lambda$0() {
        return new OrionLegalDetailsAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(MAStickySectionTitleDelegateAdapter.Companion.getVIEW_TYPE()), new MAStickySectionTitleDelegateAdapter()), TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null)), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter())}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionLegalDetailsViewModel viewModel_delegate$lambda$0(OrionLegalDetailsFragment orionLegalDetailsFragment) {
        return (OrionLegalDetailsViewModel) v1.d(orionLegalDetailsFragment, orionLegalDetailsFragment.getViewModelFactory$orion_ui_release()).a(OrionLegalDetailsViewModel.class);
    }

    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    @NotNull
    public /* bridge */ AccessibilityManager getAccessibilityManager(@NotNull View view) {
        return super.getAccessibilityManager(view);
    }

    @NotNull
    public final BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> getBannerFactory$orion_ui_release() {
        BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory = this.bannerFactory;
        if (bannerFactory != null) {
            return bannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionLegalDetailsViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionLegalDetailsViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        super.onActivityCreated(savedInstanceState);
        injectFragment();
        initViewModel();
        initRecyclerView();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionLegalDetailsFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionLegalDetailsFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentOrionLegalDetailsBinding.inflate(inflater, container, false);
        ConstraintLayout root = getBinding().getRoot();
        TraceMachine.exitMethod();
        return root;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public /* bridge */ void requestFocusOnLayout(@NotNull View view) {
        super.requestFocusOnLayout(view);
    }

    public /* bridge */ void setAccessibilityClassName(@NotNull View view, @NotNull Class<? extends View> cls) {
        super.setAccessibilityClassName(view, cls);
    }

    public final void setBannerFactory$orion_ui_release(@NotNull BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public /* bridge */ void setMAAccessibilityHeading(@NotNull View view, boolean z) {
        super.setMAAccessibilityHeading(view, z);
    }

    public /* bridge */ void setRoleDescription(@NotNull View view, @NotNull String str) {
        super.setRoleDescription(view, str);
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionLegalDetailsViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
