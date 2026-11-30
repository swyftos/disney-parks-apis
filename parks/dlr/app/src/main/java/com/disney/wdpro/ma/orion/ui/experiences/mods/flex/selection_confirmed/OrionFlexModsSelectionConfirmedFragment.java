package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.accessibility.delegates.MARecyclerViewAccessibilityDelegate;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.confirm.adapter.OrionSelectionConfirmedAdapter;
import com.disney.wdpro.ma.orion.ui.databinding.FragmentOrionSelectionConfirmedBinding;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.OrionFlexModsReviewAndConfirmActivity;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.adapter.delegates.MARedeemComposableDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.config.OrionFlexModsSelectionConfirmedNavData;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.config.OrionFlexModsSelectionConfirmedScreenConfig;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.di.OrionFlexModsSelectionConfirmedModule;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.di.OrionFlexModsSelectionConfirmedSubcomponentProvider;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 P2\u00020\u00012\u00020\u0002:\u0001PB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J&\u0010G\u001a\u0004\u0018\u00010H2\u0006\u0010I\u001a\u00020J2\b\u0010K\u001a\u0004\u0018\u00010L2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\u001a\u0010M\u001a\u00020D2\u0006\u0010N\u001a\u00020H2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\b\u0010O\u001a\u00020DH\u0002R$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR\u001e\u0010!\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010'\u001a\u00020(8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001e\u0010-\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001b\u00103\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b4\u00105R\u000e\u00108\u001a\u000209X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010@\u001a\u00020?8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "<init>", "()V", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewModel;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "imageLoader", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "getImageLoader", "()Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "setImageLoader", "(Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;)V", "peptasiaIconMapper", "Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "getPeptasiaIconMapper", "()Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "setPeptasiaIconMapper", "(Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;)V", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "assetRendererFactory", "getAssetRendererFactory", "setAssetRendererFactory", "screenConfig", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/config/OrionFlexModsSelectionConfirmedScreenConfig;", "getScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/config/OrionFlexModsSelectionConfirmedScreenConfig;", "setScreenConfig", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/config/OrionFlexModsSelectionConfirmedScreenConfig;)V", "snowballHeaderHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getSnowballHeaderHelper$orion_ui_release", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setSnowballHeaderHelper$orion_ui_release", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "screenNavigationHelper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "getScreenNavigationHelper", "()Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "setScreenNavigationHelper", "(Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)V", "viewModel", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "config", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/config/OrionFlexModsSelectionConfirmedNavData;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "adapter", "Lcom/disney/wdpro/ma/orion/ui/confirm/adapter/OrionSelectionConfirmedAdapter;", "_binding", "Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionSelectionConfirmedBinding;", "binding", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionSelectionConfirmedBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "initializeRecyclerView", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionFlexModsSelectionConfirmedFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsSelectionConfirmedFragment.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,184:1\n9#2,4:185\n10#3,3:189\n13#3:193\n10#4:192\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsSelectionConfirmedFragment.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedFragment\n*L\n86#1:185,4\n74#1:189,3\n74#1:193\n74#1:192\n*E\n"})
public final class OrionFlexModsSelectionConfirmedFragment extends Fragment implements MAViewAccessibilityExtensions, TraceFieldInterface {

    @NotNull
    private static final String SELECTION_CONFIRMED_CONFIG_KEY = "selectionConfirmedConfigKey";

    @Nullable
    private FragmentOrionSelectionConfirmedBinding _binding;
    public Trace _nr_trace;
    private OrionSelectionConfirmedAdapter adapter;

    @Inject
    public MAAssetTypeRendererFactory assetRendererFactory;
    private OrionFlexModsSelectionConfirmedNavData config;

    @Inject
    public MADefaultImageLoader imageLoader;

    @Inject
    public MAPeptasiaHexToPeptasiaIconMapper peptasiaIconMapper;
    private RecyclerView recyclerView;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    @Inject
    public OrionFlexModsSelectionConfirmedScreenConfig screenConfig;

    @Inject
    public ScreenNavigationHelper screenNavigationHelper;

    @Inject
    public MAHeaderHelper snowballHeaderHelper;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.f
        public final Object invoke() {
            return OrionFlexModsSelectionConfirmedFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionFlexModsSelectionConfirmedViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedFragment$Companion;", "", "<init>", "()V", "createNewInstance", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/OrionFlexModsSelectionConfirmedFragment;", "config", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/config/OrionFlexModsSelectionConfirmedNavData;", "SELECTION_CONFIRMED_CONFIG_KEY", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final OrionFlexModsSelectionConfirmedFragment createNewInstance(@NotNull OrionFlexModsSelectionConfirmedNavData config) {
            Intrinsics.checkNotNullParameter(config, "config");
            OrionFlexModsSelectionConfirmedFragment orionFlexModsSelectionConfirmedFragment = new OrionFlexModsSelectionConfirmedFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionFlexModsSelectionConfirmedFragment.SELECTION_CONFIRMED_CONFIG_KEY, config);
            orionFlexModsSelectionConfirmedFragment.setArguments(bundle);
            return orionFlexModsSelectionConfirmedFragment;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final OrionFlexModsSelectionConfirmedFragment createNewInstance(@NotNull OrionFlexModsSelectionConfirmedNavData orionFlexModsSelectionConfirmedNavData) {
        return INSTANCE.createNewInstance(orionFlexModsSelectionConfirmedNavData);
    }

    private final FragmentOrionSelectionConfirmedBinding getBinding() {
        FragmentOrionSelectionConfirmedBinding fragmentOrionSelectionConfirmedBinding = this._binding;
        Intrinsics.checkNotNull(fragmentOrionSelectionConfirmedBinding);
        return fragmentOrionSelectionConfirmedBinding;
    }

    private final OrionFlexModsSelectionConfirmedViewModel getViewModel() {
        return (OrionFlexModsSelectionConfirmedViewModel) this.viewModel.getValue();
    }

    private final void initializeRecyclerView() {
        MADefaultImageLoader imageLoader = getImageLoader();
        MAPeptasiaHexToPeptasiaIconMapper peptasiaIconMapper = getPeptasiaIconMapper();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        RecyclerView recyclerView = null;
        this.adapter = new OrionSelectionConfirmedAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(811, new OrionIntroLandingImageDelegateAdapter(imageLoader, MAImageAssetType.MAPeptasiaIcon.copy$default(MAPeptasiaHexToPeptasiaIconMapperKt.transform(peptasiaIconMapper, contextRequireContext, R.string.orion_peptasia_placeholder), (String) null, 0.0f, new MAColorType.MAResourceColor(R.color.hyperion_color_cool_grey_700), 3, (Object) null), getRendererFactory())), TuplesKt.to(Integer.valueOf(OrionFlexExperienceDetailsDelegateAdapter.INSTANCE.getVIEW_TYPE()), new OrionFlexExperienceDetailsDelegateAdapter()), TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null)), TuplesKt.to(Integer.valueOf(MARedeemComposableDelegateAdapter.INSTANCE.getVIEW_TYPE()), new MARedeemComposableDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAReviewSelectionPartyListDelegateAdapter.Companion.getVIEW_TYPE()), new MAReviewSelectionPartyListDelegateAdapter(getAssetRendererFactory(), getScreenConfig().getUsesAdmissionTypeIcons()))}));
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setItemAnimator(new MAViewHolderReUserItemAnimator());
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        RecyclerView.h hVar = this.adapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            hVar = null;
        }
        recyclerView3.setAdapter(hVar);
        RecyclerView recyclerView4 = this.recyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView4 = null;
        }
        recyclerView4.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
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
            view2.setFocusable(false);
            RecyclerView recyclerView5 = this.recyclerView;
            if (recyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView5 = null;
            }
            recyclerView5.setItemAnimator((RecyclerView.n) null);
            RecyclerView recyclerView6 = this.recyclerView;
            if (recyclerView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView6 = null;
            }
            MARecyclerViewAccessibilityDelegate.Config config = new MARecyclerViewAccessibilityDelegate.Config(true, true);
            RecyclerView recyclerView7 = this.recyclerView;
            if (recyclerView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                recyclerView = recyclerView7;
            }
            recyclerView6.setAccessibilityDelegateCompat(new MARecyclerViewAccessibilityDelegate(config, recyclerView));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0(OrionFlexModsSelectionConfirmedFragment orionFlexModsSelectionConfirmedFragment) {
        orionFlexModsSelectionConfirmedFragment.getViewModel().onViewMyDayClicked();
        OrionFlexModsSelectionConfirmedNavData orionFlexModsSelectionConfirmedNavData = orionFlexModsSelectionConfirmedFragment.config;
        if (orionFlexModsSelectionConfirmedNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionFlexModsSelectionConfirmedNavData = null;
        }
        String viewMyDayDeeplink = orionFlexModsSelectionConfirmedNavData.getViewMyDayDeeplink();
        if (viewMyDayDeeplink == null || viewMyDayDeeplink.length() <= 0) {
            orionFlexModsSelectionConfirmedFragment.requireActivity().finish();
        } else {
            DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(viewMyDayDeeplink).l().k();
            com.disney.wdpro.aligator.c navigator = orionFlexModsSelectionConfirmedFragment.getScreenNavigationHelper().getNavigator();
            if (navigator != null) {
                navigator.o(deepLinkNavigationEntryK);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onViewCreated$lambda$1(final OrionFlexModsSelectionConfirmedFragment orionFlexModsSelectionConfirmedFragment, final OrionFlexModsSelectionConfirmedViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        if (uiState instanceof OrionFlexModsSelectionConfirmedViewModel.UiState.SelectionConfirmed) {
            r rVar = orionFlexModsSelectionConfirmedFragment.adapter;
            if (rVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                rVar = null;
            }
            rVar.submitList(((OrionFlexModsSelectionConfirmedViewModel.UiState.SelectionConfirmed) uiState).getItems(), new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.c
                @Override // java.lang.Runnable
                public final void run() {
                    OrionFlexModsSelectionConfirmedFragment.onViewCreated$lambda$1$0(this.a, uiState);
                }
            });
        } else if (!Intrinsics.areEqual(uiState, OrionFlexModsSelectionConfirmedViewModel.UiState.Error.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1$0(OrionFlexModsSelectionConfirmedFragment orionFlexModsSelectionConfirmedFragment, OrionFlexModsSelectionConfirmedViewModel.UiState uiState) {
        OrionFlexModsSelectionConfirmedViewModel.UiState.SelectionConfirmed selectionConfirmed = (OrionFlexModsSelectionConfirmedViewModel.UiState.SelectionConfirmed) uiState;
        orionFlexModsSelectionConfirmedFragment.getSnowballHeaderHelper$orion_ui_release().setTitle(selectionConfirmed.getTitle());
        orionFlexModsSelectionConfirmedFragment.getBinding().btnViewMyDay.setText(selectionConfirmed.getCta().getText());
        orionFlexModsSelectionConfirmedFragment.requireActivity().setResult(OrionFlexModsReviewAndConfirmActivity.MODS_FLOW_MODIFICATION_CONFIRMED_RESULT_CODE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionFlexModsSelectionConfirmedViewModel viewModel_delegate$lambda$0(OrionFlexModsSelectionConfirmedFragment orionFlexModsSelectionConfirmedFragment) {
        return (OrionFlexModsSelectionConfirmedViewModel) v1.d(orionFlexModsSelectionConfirmedFragment, orionFlexModsSelectionConfirmedFragment.getViewModelFactory$orion_ui_release()).a(OrionFlexModsSelectionConfirmedViewModel.class);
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
    public final OrionFlexModsSelectionConfirmedScreenConfig getScreenConfig() {
        OrionFlexModsSelectionConfirmedScreenConfig orionFlexModsSelectionConfirmedScreenConfig = this.screenConfig;
        if (orionFlexModsSelectionConfirmedScreenConfig != null) {
            return orionFlexModsSelectionConfirmedScreenConfig;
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
    public final MAViewModelFactory<OrionFlexModsSelectionConfirmedViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionFlexModsSelectionConfirmedViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        TraceMachine.startTracing("OrionFlexModsSelectionConfirmedFragment");
        OrionFlexModsSelectionConfirmedNavData orionFlexModsSelectionConfirmedNavData = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionFlexModsSelectionConfirmedFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionFlexModsSelectionConfirmedFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(SELECTION_CONFIRMED_CONFIG_KEY, OrionFlexModsSelectionConfirmedNavData.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(SELECTION_CONFIRMED_CONFIG_KEY);
                parcelable = (OrionFlexModsSelectionConfirmedNavData) (parcelable2 instanceof OrionFlexModsSelectionConfirmedNavData ? parcelable2 : null);
            }
            orionFlexModsSelectionConfirmedNavData = (OrionFlexModsSelectionConfirmedNavData) parcelable;
        }
        if (orionFlexModsSelectionConfirmedNavData == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Required value was null.");
            TraceMachine.exitMethod();
            throw illegalArgumentException;
        }
        this.config = orionFlexModsSelectionConfirmedNavData;
        OrionFlexModsSelectionConfirmedSubcomponentProvider orionFlexModsSelectionConfirmedSubcomponentProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionFlexModsSelectionConfirmedSubcomponentProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.di.OrionFlexModsSelectionConfirmedSubcomponentProvider");
        orionFlexModsSelectionConfirmedSubcomponentProviderRequireActivity.getFlexModsSelectionConfirmedSubcomponentBuilder().add(new OrionFlexModsSelectionConfirmedModule(this)).build().inject(this);
        TraceMachine.exitMethod();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionFlexModsSelectionConfirmedFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionFlexModsSelectionConfirmedFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentOrionSelectionConfirmedBinding.inflate(inflater, container, false);
        ConstraintLayout root = getBinding().getRoot();
        TraceMachine.exitMethod();
        return root;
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
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.selectionConfirmedRecyclerView);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.recyclerView = recyclerViewFindViewById;
        HyperionButton hyperionButton = getBinding().btnViewMyDay;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "btnViewMyDay");
        OrionFlexModsSelectionConfirmedNavData orionFlexModsSelectionConfirmedNavData = null;
        ViewExtensionsKt.setOnDebouncedClickListener$default(hyperionButton, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.d
            public final Object invoke() {
                return OrionFlexModsSelectionConfirmedFragment.onViewCreated$lambda$0(this.a);
            }
        }, 1, (Object) null);
        initializeRecyclerView();
        getViewModel().getState().observe(getViewLifecycleOwner(), new OrionFlexModsSelectionConfirmedFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.e
            public final Object invoke(Object obj) {
                return OrionFlexModsSelectionConfirmedFragment.onViewCreated$lambda$1(this.a, (OrionFlexModsSelectionConfirmedViewModel.UiState) obj);
            }
        }));
        OrionFlexModsSelectionConfirmedViewModel viewModel = getViewModel();
        OrionFlexModsSelectionConfirmedNavData orionFlexModsSelectionConfirmedNavData2 = this.config;
        if (orionFlexModsSelectionConfirmedNavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        } else {
            orionFlexModsSelectionConfirmedNavData = orionFlexModsSelectionConfirmedNavData2;
        }
        viewModel.initFlow(orionFlexModsSelectionConfirmedNavData);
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

    public final void setScreenConfig(@NotNull OrionFlexModsSelectionConfirmedScreenConfig orionFlexModsSelectionConfirmedScreenConfig) {
        Intrinsics.checkNotNullParameter(orionFlexModsSelectionConfirmedScreenConfig, "<set-?>");
        this.screenConfig = orionFlexModsSelectionConfirmedScreenConfig;
    }

    public final void setScreenNavigationHelper(@NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "<set-?>");
        this.screenNavigationHelper = screenNavigationHelper;
    }

    public final void setSnowballHeaderHelper$orion_ui_release(@NotNull MAHeaderHelper mAHeaderHelper) {
        Intrinsics.checkNotNullParameter(mAHeaderHelper, "<set-?>");
        this.snowballHeaderHelper = mAHeaderHelper;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionFlexModsSelectionConfirmedViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
