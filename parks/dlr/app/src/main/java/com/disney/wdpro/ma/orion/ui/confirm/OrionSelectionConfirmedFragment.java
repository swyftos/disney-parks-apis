package com.disney.wdpro.ma.orion.ui.confirm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.booking.flex.OrionFlexBookingFlowActivity;
import com.disney.wdpro.ma.orion.ui.booking.flex.di.OrionFlexBookingActivitySubcomponentProvider;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.ui.OnCloseButtonClickListenerSetter;
import com.disney.wdpro.ma.orion.ui.confirm.adapter.OrionSelectionConfirmedAdapter;
import com.disney.wdpro.ma.orion.ui.confirm.config.OrionSelectionConfirmedNavData;
import com.disney.wdpro.ma.orion.ui.confirm.config.OrionSelectionConfirmedScreenConfig;
import com.disney.wdpro.ma.orion.ui.confirm.di.OrionSelectionConfirmedModule;
import com.disney.wdpro.ma.orion.ui.databinding.FragmentOrionSelectionConfirmedBinding;
import com.disney.wdpro.ma.orion.ui.intro.adapters.OrionIntroLandingImageDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.review.flex.booking.adapter.delegates.OrionFlexExperienceDetailsDelegateAdapter;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapperKt;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.recyclerview.MAViewHolderReUserItemAnimator;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_party.MAReviewSelectionPartyListDelegateAdapter;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.support.views.HyperionButton;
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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 R2\u00020\u00012\u00020\u0002:\u0001RB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J&\u0010G\u001a\u0004\u0018\u00010H2\u0006\u0010I\u001a\u00020J2\b\u0010K\u001a\u0004\u0018\u00010L2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\u001a\u0010M\u001a\u00020D2\u0006\u0010N\u001a\u00020H2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\b\u0010O\u001a\u00020DH\u0016J\u0012\u0010P\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010FH\u0017J\b\u0010Q\u001a\u00020DH\u0002R$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR\u001e\u0010!\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010'\u001a\u00020(8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001e\u0010-\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00105\u001a\u0002048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u001b\u00108\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b9\u0010:R\u000e\u0010=\u001a\u00020>X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020@X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020BX\u0082.¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "<init>", "()V", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewModel;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "imageLoader", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "getImageLoader", "()Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "setImageLoader", "(Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;)V", "peptasiaIconMapper", "Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "getPeptasiaIconMapper", "()Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "setPeptasiaIconMapper", "(Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;)V", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "assetRendererFactory", "getAssetRendererFactory", "setAssetRendererFactory", "screenConfig", "Lcom/disney/wdpro/ma/orion/ui/confirm/config/OrionSelectionConfirmedScreenConfig;", "getScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/confirm/config/OrionSelectionConfirmedScreenConfig;", "setScreenConfig", "(Lcom/disney/wdpro/ma/orion/ui/confirm/config/OrionSelectionConfirmedScreenConfig;)V", "snowballHeaderHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getSnowballHeaderHelper$orion_ui_release", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setSnowballHeaderHelper$orion_ui_release", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "screenNavigationHelper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "getScreenNavigationHelper", "()Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "setScreenNavigationHelper", "(Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)V", "_binding", "Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionSelectionConfirmedBinding;", "binding", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionSelectionConfirmedBinding;", "viewModel", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "config", "Lcom/disney/wdpro/ma/orion/ui/confirm/config/OrionSelectionConfirmedNavData;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "adapter", "Lcom/disney/wdpro/ma/orion/ui/confirm/adapter/OrionSelectionConfirmedAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onDestroyView", "onActivityCreated", "initializeRecyclerView", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionSelectionConfirmedFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSelectionConfirmedFragment.kt\ncom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedFragment\n+ 2 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,189:1\n10#2,3:190\n13#2:194\n10#3:193\n*S KotlinDebug\n*F\n+ 1 OrionSelectionConfirmedFragment.kt\ncom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedFragment\n*L\n77#1:190,3\n77#1:194\n77#1:193\n*E\n"})
public final class OrionSelectionConfirmedFragment extends Fragment implements MAViewAccessibilityExtensions, TraceFieldInterface {

    @NotNull
    private static final String SELECTION_CONFIRMED_CONFIG_KEY = "selectionConfirmedConfigKey";

    @Nullable
    private FragmentOrionSelectionConfirmedBinding _binding;
    public Trace _nr_trace;
    private OrionSelectionConfirmedAdapter adapter;

    @Inject
    public MAAssetTypeRendererFactory assetRendererFactory;
    private OrionSelectionConfirmedNavData config;

    @Inject
    public MADefaultImageLoader imageLoader;

    @Inject
    public MAPeptasiaHexToPeptasiaIconMapper peptasiaIconMapper;
    private RecyclerView recyclerView;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    @Inject
    public OrionSelectionConfirmedScreenConfig screenConfig;

    @Inject
    public ScreenNavigationHelper screenNavigationHelper;

    @Inject
    public MAHeaderHelper snowballHeaderHelper;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.confirm.a
        public final Object invoke() {
            return OrionSelectionConfirmedFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionSelectionConfirmedViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedFragment$Companion;", "", "<init>", "()V", "createNewInstance", "Lcom/disney/wdpro/ma/orion/ui/confirm/OrionSelectionConfirmedFragment;", "config", "Lcom/disney/wdpro/ma/orion/ui/confirm/config/OrionSelectionConfirmedNavData;", "SELECTION_CONFIRMED_CONFIG_KEY", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final OrionSelectionConfirmedFragment createNewInstance(@NotNull OrionSelectionConfirmedNavData config) {
            Intrinsics.checkNotNullParameter(config, "config");
            OrionSelectionConfirmedFragment orionSelectionConfirmedFragment = new OrionSelectionConfirmedFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionSelectionConfirmedFragment.SELECTION_CONFIRMED_CONFIG_KEY, config);
            orionSelectionConfirmedFragment.setArguments(bundle);
            return orionSelectionConfirmedFragment;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final OrionSelectionConfirmedFragment createNewInstance(@NotNull OrionSelectionConfirmedNavData orionSelectionConfirmedNavData) {
        return INSTANCE.createNewInstance(orionSelectionConfirmedNavData);
    }

    private final FragmentOrionSelectionConfirmedBinding getBinding() {
        FragmentOrionSelectionConfirmedBinding fragmentOrionSelectionConfirmedBinding = this._binding;
        Intrinsics.checkNotNull(fragmentOrionSelectionConfirmedBinding);
        return fragmentOrionSelectionConfirmedBinding;
    }

    private final OrionSelectionConfirmedViewModel getViewModel() {
        return (OrionSelectionConfirmedViewModel) this.viewModel.getValue();
    }

    private final void initializeRecyclerView() {
        MADefaultImageLoader imageLoader = getImageLoader();
        MAPeptasiaHexToPeptasiaIconMapper peptasiaIconMapper = getPeptasiaIconMapper();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.adapter = new OrionSelectionConfirmedAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(811, new OrionIntroLandingImageDelegateAdapter(imageLoader, MAImageAssetType.MAPeptasiaIcon.copy$default(MAPeptasiaHexToPeptasiaIconMapperKt.transform(peptasiaIconMapper, contextRequireContext, R.string.orion_peptasia_placeholder), (String) null, 0.0f, new MAColorType.MAResourceColor(R.color.hyperion_color_cool_grey_700), 3, (Object) null), getRendererFactory())), TuplesKt.to(Integer.valueOf(OrionFlexExperienceDetailsDelegateAdapter.INSTANCE.getVIEW_TYPE()), new OrionFlexExperienceDetailsDelegateAdapter()), TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null)), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAReviewSelectionPartyListDelegateAdapter.Companion.getVIEW_TYPE()), new MAReviewSelectionPartyListDelegateAdapter(getAssetRendererFactory(), getScreenConfig().getUsesAdmissionTypeIcons()))}));
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setItemAnimator(new MAViewHolderReUserItemAnimator());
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
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        View view = this.recyclerView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view = null;
        }
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(getAccessibilityManager(view))) {
            View view2 = this.recyclerView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                view2 = null;
            }
            view2.setImportantForAccessibility(2);
            View view3 = this.recyclerView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                view3 = null;
            }
            view3.setFocusable(false);
            RecyclerView recyclerView4 = this.recyclerView;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView4 = null;
            }
            recyclerView4.setItemAnimator((RecyclerView.n) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$0(OrionSelectionConfirmedFragment orionSelectionConfirmedFragment) {
        orionSelectionConfirmedFragment.getViewModel().onViewMyDayClicked();
        OrionSelectionConfirmedNavData orionSelectionConfirmedNavData = orionSelectionConfirmedFragment.config;
        if (orionSelectionConfirmedNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionSelectionConfirmedNavData = null;
        }
        String viewMyDayDeeplink = orionSelectionConfirmedNavData.getViewMyDayDeeplink();
        if (viewMyDayDeeplink == null || viewMyDayDeeplink.length() <= 0) {
            orionSelectionConfirmedFragment.requireActivity().finish();
        } else {
            DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(viewMyDayDeeplink).l().k();
            com.disney.wdpro.aligator.c navigator = orionSelectionConfirmedFragment.getScreenNavigationHelper().getNavigator();
            if (navigator != null) {
                navigator.o(deepLinkNavigationEntryK);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onActivityCreated$lambda$1(final OrionSelectionConfirmedFragment orionSelectionConfirmedFragment, final OrionSelectionConfirmedViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        if (!(uiState instanceof OrionSelectionConfirmedViewModel.UiState.SelectionConfirmed)) {
            if (!Intrinsics.areEqual(uiState, OrionSelectionConfirmedViewModel.UiState.Error.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        r rVar = orionSelectionConfirmedFragment.adapter;
        if (rVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            rVar = null;
        }
        rVar.submitList(((OrionSelectionConfirmedViewModel.UiState.SelectionConfirmed) uiState).getItems(), new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.confirm.e
            @Override // java.lang.Runnable
            public final void run() {
                OrionSelectionConfirmedFragment.onActivityCreated$lambda$1$0(this.a, uiState);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1$0(OrionSelectionConfirmedFragment orionSelectionConfirmedFragment, OrionSelectionConfirmedViewModel.UiState uiState) {
        OrionSelectionConfirmedViewModel.UiState.SelectionConfirmed selectionConfirmed = (OrionSelectionConfirmedViewModel.UiState.SelectionConfirmed) uiState;
        orionSelectionConfirmedFragment.getSnowballHeaderHelper$orion_ui_release().setTitle(selectionConfirmed.getTitle());
        orionSelectionConfirmedFragment.getBinding().btnViewMyDay.setText(selectionConfirmed.getCta().getText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$2(OrionSelectionConfirmedFragment orionSelectionConfirmedFragment) {
        Intent intentPutExtra = new Intent().putExtra(OrionFlexBookingFlowActivity.BOOKING_EXPERIENCE_ACTIVITY_RESULT_KEY, true);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        androidx.fragment.app.r activity = orionSelectionConfirmedFragment.getActivity();
        if (activity != null) {
            activity.setResult(100, intentPutExtra);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionSelectionConfirmedViewModel viewModel_delegate$lambda$0(OrionSelectionConfirmedFragment orionSelectionConfirmedFragment) {
        return (OrionSelectionConfirmedViewModel) v1.d(orionSelectionConfirmedFragment, orionSelectionConfirmedFragment.getViewModelFactory$orion_ui_release()).a(OrionSelectionConfirmedViewModel.class);
    }

    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    @NotNull
    public /* bridge */ AccessibilityManager getAccessibilityManager(@NotNull View view) {
        return super.getAccessibilityManager(view);
    }

    @NotNull
    public final MAAssetTypeRendererFactory getAssetRendererFactory() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.assetRendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("assetRendererFactory");
        return null;
    }

    @NotNull
    public final MADefaultImageLoader getImageLoader() {
        MADefaultImageLoader mADefaultImageLoader = this.imageLoader;
        if (mADefaultImageLoader != null) {
            return mADefaultImageLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageLoader");
        return null;
    }

    @NotNull
    public final MAPeptasiaHexToPeptasiaIconMapper getPeptasiaIconMapper() {
        MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper = this.peptasiaIconMapper;
        if (mAPeptasiaHexToPeptasiaIconMapper != null) {
            return mAPeptasiaHexToPeptasiaIconMapper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("peptasiaIconMapper");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory getRendererFactory() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    @NotNull
    public final OrionSelectionConfirmedScreenConfig getScreenConfig() {
        OrionSelectionConfirmedScreenConfig orionSelectionConfirmedScreenConfig = this.screenConfig;
        if (orionSelectionConfirmedScreenConfig != null) {
            return orionSelectionConfirmedScreenConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenConfig");
        return null;
    }

    @NotNull
    public final ScreenNavigationHelper getScreenNavigationHelper() {
        ScreenNavigationHelper screenNavigationHelper = this.screenNavigationHelper;
        if (screenNavigationHelper != null) {
            return screenNavigationHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenNavigationHelper");
        return null;
    }

    @NotNull
    public final MAHeaderHelper getSnowballHeaderHelper$orion_ui_release() {
        MAHeaderHelper mAHeaderHelper = this.snowballHeaderHelper;
        if (mAHeaderHelper != null) {
            return mAHeaderHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("snowballHeaderHelper");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionSelectionConfirmedViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionSelectionConfirmedViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        OrionFlexBookingActivitySubcomponentProvider orionFlexBookingActivitySubcomponentProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionFlexBookingActivitySubcomponentProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.booking.flex.di.OrionFlexBookingActivitySubcomponentProvider");
        orionFlexBookingActivitySubcomponentProviderRequireActivity.getFlexBookingActivitySubcomponent().getSelectionConfirmedSubComponentBuilder().selectionConfirmedModule(new OrionSelectionConfirmedModule(this)).build().inject(this);
        HyperionButton hyperionButton = getBinding().btnViewMyDay;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "btnViewMyDay");
        ViewExtensionsKt.setOnDebouncedClickListener$default(hyperionButton, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.confirm.b
            public final Object invoke() {
                return OrionSelectionConfirmedFragment.onActivityCreated$lambda$0(this.a);
            }
        }, 1, (Object) null);
        initializeRecyclerView();
        getViewModel().getState().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.ma.orion.ui.confirm.c
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                OrionSelectionConfirmedFragment.onActivityCreated$lambda$1(this.a, (OrionSelectionConfirmedViewModel.UiState) obj);
            }
        });
        OrionSelectionConfirmedViewModel viewModel = getViewModel();
        OrionSelectionConfirmedNavData orionSelectionConfirmedNavData = this.config;
        if (orionSelectionConfirmedNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionSelectionConfirmedNavData = null;
        }
        viewModel.initFlow(orionSelectionConfirmedNavData);
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        OnCloseButtonClickListenerSetter onCloseButtonClickListenerSetter = rVarRequireActivity instanceof OnCloseButtonClickListenerSetter ? (OnCloseButtonClickListenerSetter) rVarRequireActivity : null;
        if (onCloseButtonClickListenerSetter != null) {
            onCloseButtonClickListenerSetter.setOnCloseButtonClickListener(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.confirm.d
                public final Object invoke() {
                    return OrionSelectionConfirmedFragment.onActivityCreated$lambda$2(this.a);
                }
            });
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("OrionSelectionConfirmedFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionSelectionConfirmedFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionSelectionConfirmedFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        OrionSelectionConfirmedNavData orionSelectionConfirmedNavData = arguments != null ? (OrionSelectionConfirmedNavData) arguments.getParcelable(SELECTION_CONFIRMED_CONFIG_KEY) : null;
        if (orionSelectionConfirmedNavData != null) {
            this.config = orionSelectionConfirmedNavData;
            TraceMachine.exitMethod();
        } else {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Required value was null.");
            TraceMachine.exitMethod();
            throw illegalArgumentException;
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionSelectionConfirmedFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionSelectionConfirmedFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentOrionSelectionConfirmedBinding.inflate(inflater, container, false);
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

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerView = getBinding().selectionConfirmedRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "selectionConfirmedRecyclerView");
        this.recyclerView = recyclerView;
    }

    public /* bridge */ void requestFocusOnLayout(@NotNull View view) {
        super.requestFocusOnLayout(view);
    }

    public /* bridge */ void setAccessibilityClassName(@NotNull View view, @NotNull Class<? extends View> cls) {
        super.setAccessibilityClassName(view, cls);
    }

    public final void setAssetRendererFactory(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "<set-?>");
        this.assetRendererFactory = mAAssetTypeRendererFactory;
    }

    public final void setImageLoader(@NotNull MADefaultImageLoader mADefaultImageLoader) {
        Intrinsics.checkNotNullParameter(mADefaultImageLoader, "<set-?>");
        this.imageLoader = mADefaultImageLoader;
    }

    public /* bridge */ void setMAAccessibilityHeading(@NotNull View view, boolean z) {
        super.setMAAccessibilityHeading(view, z);
    }

    public final void setPeptasiaIconMapper(@NotNull MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper) {
        Intrinsics.checkNotNullParameter(mAPeptasiaHexToPeptasiaIconMapper, "<set-?>");
        this.peptasiaIconMapper = mAPeptasiaHexToPeptasiaIconMapper;
    }

    public final void setRendererFactory(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "<set-?>");
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    public /* bridge */ void setRoleDescription(@NotNull View view, @NotNull String str) {
        super.setRoleDescription(view, str);
    }

    public final void setScreenConfig(@NotNull OrionSelectionConfirmedScreenConfig orionSelectionConfirmedScreenConfig) {
        Intrinsics.checkNotNullParameter(orionSelectionConfirmedScreenConfig, "<set-?>");
        this.screenConfig = orionSelectionConfirmedScreenConfig;
    }

    public final void setScreenNavigationHelper(@NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "<set-?>");
        this.screenNavigationHelper = screenNavigationHelper;
    }

    public final void setSnowballHeaderHelper$orion_ui_release(@NotNull MAHeaderHelper mAHeaderHelper) {
        Intrinsics.checkNotNullParameter(mAHeaderHelper, "<set-?>");
        this.snowballHeaderHelper = mAHeaderHelper;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionSelectionConfirmedViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
