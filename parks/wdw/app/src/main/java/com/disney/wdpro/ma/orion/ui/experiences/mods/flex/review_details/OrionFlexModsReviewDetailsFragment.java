package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.ui.ChangePartyActivityResultListener;
import com.disney.wdpro.ma.orion.ui.common.ui.OnCloseButtonClickListenerSetter;
import com.disney.wdpro.ma.orion.ui.common.ui.loader.OrionVistaLoaderOverlay;
import com.disney.wdpro.ma.orion.ui.databinding.FragmentOrionReviewSelectionBinding;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.navigation.OrionFlexModsChangePartyActivityResult;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.adapter.delegates.MAOriginalFooterComposeDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.adapter.delegates.MARedeemComposableDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.config.OrionFlexModsReviewDetailsNavData;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.config.OrionFlexModsReviewDetailsScreenConfig;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.di.OrionFlexModsReviewDetailsModule;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.di.OrionFlexModsReviewDetailsSubcomponentBuilderProvider;
import com.disney.wdpro.ma.orion.ui.review.flex.booking.adapter.delegates.OrionFlexModsReviewDetailsDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionErrorDialog;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAPartyMemberDelegateAdapter;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.MACoreCollectionExtensions;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAUnableToDisplayDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAWarningDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAYourPartyDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.recyclerview.MAViewHolderReUserItemAnimator;
import com.disney.wdpro.ma.support.review_selection.adapter.MAReviewSelectionAdapter;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.MAReviewDateDelegateAdapter;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionPlansListDelegateAdapter;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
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
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 j2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001jB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0019\u0010\u000f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0006J!\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010 \u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R(\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR2\u0010F\u001a\u0012\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020D0Bj\u0002`E8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001b\u0010W\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010\\\u001a\u00020[8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010_\u001a\u00020^8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010b\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010e\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010i\u001a\u00020a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bg\u0010h¨\u0006k"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/ChangePartyActivityResultListener;", "Lbn/a;", "<init>", "()V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderText", "", "showLoading", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "initializeRecyclerView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "resultCode", "Landroid/content/Intent;", "data", "onChangePartyActivityResult", "(ILandroid/content/Intent;)V", "", "onBackPressed", "()Z", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime$orion_ui_release", "()Lcom/disney/wdpro/commons/x;", "setTime$orion_ui_release", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "assetRendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getAssetRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setAssetRendererFactory", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "screenNavigationHelper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "getScreenNavigationHelper", "()Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "setScreenNavigationHelper", "(Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)V", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "getBannerFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsScreenConfig;", "screenConfig", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsScreenConfig;", "getScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsScreenConfig;", "setScreenConfig", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsScreenConfig;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsViewModel;", "viewModel", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData;", "config", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerContainer", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/MAReviewSelectionAdapter;", "adapter", "Lcom/disney/wdpro/ma/support/review_selection/adapter/MAReviewSelectionAdapter;", "Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionReviewSelectionBinding;", "_binding", "Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionReviewSelectionBinding;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "loaderOverlay", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionReviewSelectionBinding;", "binding", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionFlexModsReviewDetailsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsReviewDetailsFragment.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,281:1\n9#2,4:282\n9#3,4:286\n10#4,3:290\n13#4:294\n10#5:293\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsReviewDetailsFragment.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsFragment\n*L\n103#1:282,4\n252#1:286,4\n90#1:290,3\n90#1:294\n90#1:293\n*E\n"})
public final class OrionFlexModsReviewDetailsFragment extends Fragment implements MACoreCollectionExtensions, ChangePartyActivityResultListener, bn.a, TraceFieldInterface {

    @NotNull
    private static final String FLEX_MODS_REVIEW_CONFIG_KEY = "reviewFlexModsConfigKey";

    @NotNull
    private static final String LOADER_TAG = "OrionFlexModsReviewDetailsLoader";

    @Nullable
    private FragmentOrionReviewSelectionBinding _binding;
    public Trace _nr_trace;
    private MAReviewSelectionAdapter adapter;

    @Inject
    public MAAssetTypeRendererFactory assetRendererFactory;

    @Inject
    public BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory;
    private OrionFlexModsReviewDetailsNavData config;

    @Nullable
    private OrionVistaLoaderOverlay loaderOverlay;
    private RecyclerView recyclerContainer;

    @Inject
    public OrionFlexModsReviewDetailsScreenConfig screenConfig;

    @Inject
    public ScreenNavigationHelper screenNavigationHelper;

    @Inject
    public x time;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.b
        public final Object invoke() {
            return OrionFlexModsReviewDetailsFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionFlexModsReviewDetailsViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsFragment$Companion;", "", "<init>", "()V", "LOADER_TAG", "", "newInstance", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/OrionFlexModsReviewDetailsFragment;", "config", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData;", "FLEX_MODS_REVIEW_CONFIG_KEY", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final OrionFlexModsReviewDetailsFragment newInstance(@NotNull OrionFlexModsReviewDetailsNavData config) {
            Intrinsics.checkNotNullParameter(config, "config");
            OrionFlexModsReviewDetailsFragment orionFlexModsReviewDetailsFragment = new OrionFlexModsReviewDetailsFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionFlexModsReviewDetailsFragment.FLEX_MODS_REVIEW_CONFIG_KEY, config);
            orionFlexModsReviewDetailsFragment.setArguments(bundle);
            return orionFlexModsReviewDetailsFragment;
        }

        private Companion() {
        }
    }

    private final FragmentOrionReviewSelectionBinding getBinding() {
        FragmentOrionReviewSelectionBinding fragmentOrionReviewSelectionBinding = this._binding;
        Intrinsics.checkNotNull(fragmentOrionReviewSelectionBinding);
        return fragmentOrionReviewSelectionBinding;
    }

    private final OrionFlexModsReviewDetailsViewModel getViewModel() {
        return (OrionFlexModsReviewDetailsViewModel) this.viewModel.getValue();
    }

    private final void initializeRecyclerView() {
        RecyclerView recyclerView = null;
        this.adapter = new MAReviewSelectionAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(OrionFlexModsReviewDetailsDelegateAdapter.INSTANCE.getVIEW_TYPE()), new OrionFlexModsReviewDetailsDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAOriginalFooterComposeDelegateAdapter.INSTANCE.getVIEW_TYPE()), new MAOriginalFooterComposeDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAReviewDateDelegateAdapter.Companion.getVIEW_TYPE()), new MAReviewDateDelegateAdapter()), TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null)), TuplesKt.to(Integer.valueOf(MARedeemComposableDelegateAdapter.INSTANCE.getVIEW_TYPE()), new MARedeemComposableDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAYourPartyDelegateAdapter.Companion.getVIEW_TYPE()), new MAYourPartyDelegateAdapter(getAssetRendererFactory(), getScreenConfig().getUsesAdmissionTypeIcons())), TuplesKt.to(Integer.valueOf(MAPartyMemberDelegateAdapter.Companion.getVIEW_TYPE()), new MAPartyMemberDelegateAdapter((MAPartyMemberDelegateAdapter.Listener) null, getAssetRendererFactory())), TuplesKt.to(Integer.valueOf(MAReviewSelectionPlansListDelegateAdapter.Companion.getVIEW_TYPE()), new MAReviewSelectionPlansListDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAUnableToDisplayDelegateAdapter.Companion.getVIEW_TYPE()), new MAUnableToDisplayDelegateAdapter(getAssetRendererFactory())), TuplesKt.to(Integer.valueOf(MAWarningDelegateAdapter.Companion.getVIEW_TYPE()), new MAWarningDelegateAdapter(getAssetRendererFactory()))}));
        RecyclerView recyclerView2 = this.recyclerContainer;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerContainer");
            recyclerView2 = null;
        }
        recyclerView2.setItemAnimator(new MAViewHolderReUserItemAnimator());
        RecyclerView recyclerView3 = this.recyclerContainer;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerContainer");
            recyclerView3 = null;
        }
        RecyclerView.h hVar = this.adapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            hVar = null;
        }
        recyclerView3.setAdapter(hVar);
        RecyclerView recyclerView4 = this.recyclerContainer;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerContainer");
        } else {
            recyclerView = recyclerView4;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
    }

    @JvmStatic
    @NotNull
    public static final OrionFlexModsReviewDetailsFragment newInstance(@NotNull OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData) {
        return INSTANCE.newInstance(orionFlexModsReviewDetailsNavData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onViewCreated$lambda$0(final SnowballHeader snowballHeader, final OrionFlexModsReviewDetailsFragment orionFlexModsReviewDetailsFragment, final OrionFlexModsReviewDetailsViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        androidx.recyclerview.widget.r rVar = null;
        if (uiState instanceof OrionFlexModsReviewDetailsViewModel.UiState.ScreenContentRetrieved) {
            if (snowballHeader != null) {
                snowballHeader.setHeaderTitle(((OrionFlexModsReviewDetailsViewModel.UiState.ScreenContentRetrieved) uiState).getTitle().getText());
            }
            orionFlexModsReviewDetailsFragment.getBinding().btnContinue.setVisibility(8);
            OrionFlexModsReviewDetailsViewModel.UiState.ScreenContentRetrieved screenContentRetrieved = (OrionFlexModsReviewDetailsViewModel.UiState.ScreenContentRetrieved) uiState;
            orionFlexModsReviewDetailsFragment.getBinding().btnContinue.setText(screenContentRetrieved.getCta().getText());
            orionFlexModsReviewDetailsFragment.getBinding().btnContinue.setContentDescription(screenContentRetrieved.getCta().getAccessibilityText());
            OrionVistaLoaderOverlay orionVistaLoaderOverlay = orionFlexModsReviewDetailsFragment.loaderOverlay;
            if (orionVistaLoaderOverlay != null) {
                OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
            }
            OrionFlexModsReviewDetailsViewModel.loadReviewDetails$default(orionFlexModsReviewDetailsFragment.getViewModel(), false, 1, null);
        } else if (uiState instanceof OrionFlexModsReviewDetailsViewModel.UiState.UnableToDisplay) {
            androidx.recyclerview.widget.r rVar2 = orionFlexModsReviewDetailsFragment.adapter;
            if (rVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                rVar = rVar2;
            }
            OrionFlexModsReviewDetailsViewModel.UiState.UnableToDisplay unableToDisplay = (OrionFlexModsReviewDetailsViewModel.UiState.UnableToDisplay) uiState;
            rVar.submitList(unableToDisplay.getItems(), new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.e
                @Override // java.lang.Runnable
                public final void run() {
                    OrionFlexModsReviewDetailsFragment.onViewCreated$lambda$0$0(this.a);
                }
            });
            orionFlexModsReviewDetailsFragment.getBannerFactory$orion_ui_release().showBannerForMessageType(unableToDisplay.getErrorType(), unableToDisplay.getThrowable(), unableToDisplay.getBannerActionListener());
        } else if (uiState instanceof OrionFlexModsReviewDetailsViewModel.UiState.OfferFound) {
            androidx.recyclerview.widget.r rVar3 = orionFlexModsReviewDetailsFragment.adapter;
            if (rVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                rVar = rVar3;
            }
            rVar.submitList(((OrionFlexModsReviewDetailsViewModel.UiState.OfferFound) uiState).getItems(), new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.f
                @Override // java.lang.Runnable
                public final void run() {
                    OrionFlexModsReviewDetailsFragment.onViewCreated$lambda$0$1(this.a);
                }
            });
        } else if (uiState instanceof OrionFlexModsReviewDetailsViewModel.UiState.AllGuestsIneligible) {
            androidx.recyclerview.widget.r rVar4 = orionFlexModsReviewDetailsFragment.adapter;
            if (rVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                rVar = rVar4;
            }
            rVar.submitList(((OrionFlexModsReviewDetailsViewModel.UiState.AllGuestsIneligible) uiState).getItems(), new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.g
                @Override // java.lang.Runnable
                public final void run() {
                    OrionFlexModsReviewDetailsFragment.onViewCreated$lambda$0$2(this.a);
                }
            });
        } else if (uiState instanceof OrionFlexModsReviewDetailsViewModel.UiState.PlanStateUpdated) {
            androidx.recyclerview.widget.r rVar5 = orionFlexModsReviewDetailsFragment.adapter;
            if (rVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                rVar = rVar5;
            }
            rVar.submitList(((OrionFlexModsReviewDetailsViewModel.UiState.PlanStateUpdated) uiState).getItems());
        } else if (uiState instanceof OrionFlexModsReviewDetailsViewModel.UiState.OfferNotAvailable) {
            androidx.recyclerview.widget.r rVar6 = orionFlexModsReviewDetailsFragment.adapter;
            if (rVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                rVar = rVar6;
            }
            rVar.submitList(((OrionFlexModsReviewDetailsViewModel.UiState.OfferNotAvailable) uiState).getItems(), new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.h
                @Override // java.lang.Runnable
                public final void run() {
                    OrionFlexModsReviewDetailsFragment.onViewCreated$lambda$0$3(snowballHeader, uiState, orionFlexModsReviewDetailsFragment);
                }
            });
        } else if (uiState instanceof OrionFlexModsReviewDetailsViewModel.UiState.NavigateToConfirmation) {
            OrionVistaLoaderOverlay orionVistaLoaderOverlay2 = orionFlexModsReviewDetailsFragment.loaderOverlay;
            if (orionVistaLoaderOverlay2 != null) {
                OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay2, false, 1, null);
            }
        } else if (uiState instanceof OrionFlexModsReviewDetailsViewModel.UiState.Loading) {
            orionFlexModsReviewDetailsFragment.showLoading(TextWithAccessibility.Companion.empty());
        } else if (uiState instanceof OrionFlexModsReviewDetailsViewModel.UiState.Error) {
            OrionVistaLoaderOverlay orionVistaLoaderOverlay3 = orionFlexModsReviewDetailsFragment.loaderOverlay;
            if (orionVistaLoaderOverlay3 != null) {
                OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay3, false, 1, null);
            }
            OrionFlexModsReviewDetailsViewModel.UiState.Error error = (OrionFlexModsReviewDetailsViewModel.UiState.Error) uiState;
            orionFlexModsReviewDetailsFragment.getBannerFactory$orion_ui_release().showBannerForMessageType(error.getErrorType(), error.getThrowable(), error.getBannerActionListener());
        } else if (uiState instanceof OrionFlexModsReviewDetailsViewModel.UiState.ShowErrorDialog) {
            OrionVistaLoaderOverlay orionVistaLoaderOverlay4 = orionFlexModsReviewDetailsFragment.loaderOverlay;
            if (orionVistaLoaderOverlay4 != null) {
                OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay4, false, 1, null);
            }
            OrionReviewSelectionErrorDialog orionReviewSelectionErrorDialog = new OrionReviewSelectionErrorDialog(((OrionFlexModsReviewDetailsViewModel.UiState.ShowErrorDialog) uiState).getDialogContent(), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.i
                public final Object invoke() {
                    return OrionFlexModsReviewDetailsFragment.onViewCreated$lambda$0$4(uiState, orionFlexModsReviewDetailsFragment);
                }
            });
            orionReviewSelectionErrorDialog.setCancelable(false);
            orionReviewSelectionErrorDialog.show(orionFlexModsReviewDetailsFragment.requireActivity().getSupportFragmentManager(), "tag");
        } else {
            if (!Intrinsics.areEqual(uiState, OrionFlexModsReviewDetailsViewModel.UiState.BannerDismissal.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            Banner.dismissCurrentBanner();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0$0(OrionFlexModsReviewDetailsFragment orionFlexModsReviewDetailsFragment) {
        HyperionButton hyperionButton;
        FragmentOrionReviewSelectionBinding fragmentOrionReviewSelectionBinding = orionFlexModsReviewDetailsFragment._binding;
        if (fragmentOrionReviewSelectionBinding != null && (hyperionButton = fragmentOrionReviewSelectionBinding.btnContinue) != null) {
            hyperionButton.setVisibility(8);
        }
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = orionFlexModsReviewDetailsFragment.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0$1(final OrionFlexModsReviewDetailsFragment orionFlexModsReviewDetailsFragment) {
        HyperionButton hyperionButton;
        FragmentOrionReviewSelectionBinding fragmentOrionReviewSelectionBinding = orionFlexModsReviewDetailsFragment._binding;
        if (fragmentOrionReviewSelectionBinding != null && (hyperionButton = fragmentOrionReviewSelectionBinding.btnContinue) != null) {
            hyperionButton.setVisibility(0);
            hyperionButton.setEnabled(true);
            ViewExtensionsKt.setOnDebouncedClickListener$default(hyperionButton, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.a
                public final Object invoke() {
                    return OrionFlexModsReviewDetailsFragment.onViewCreated$lambda$0$1$0$0(this.a);
                }
            }, 1, (Object) null);
        }
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = orionFlexModsReviewDetailsFragment.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$1$0$0(OrionFlexModsReviewDetailsFragment orionFlexModsReviewDetailsFragment) {
        orionFlexModsReviewDetailsFragment.getViewModel().onContinueCtaClicked();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0$2(OrionFlexModsReviewDetailsFragment orionFlexModsReviewDetailsFragment) {
        HyperionButton hyperionButton;
        FragmentOrionReviewSelectionBinding fragmentOrionReviewSelectionBinding = orionFlexModsReviewDetailsFragment._binding;
        if (fragmentOrionReviewSelectionBinding != null && (hyperionButton = fragmentOrionReviewSelectionBinding.btnContinue) != null) {
            hyperionButton.setVisibility(0);
            hyperionButton.setEnabled(false);
        }
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = orionFlexModsReviewDetailsFragment.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0$3(SnowballHeader snowballHeader, OrionFlexModsReviewDetailsViewModel.UiState uiState, OrionFlexModsReviewDetailsFragment orionFlexModsReviewDetailsFragment) {
        HyperionButton hyperionButton;
        if (snowballHeader != null) {
            snowballHeader.setHeaderTitle(((OrionFlexModsReviewDetailsViewModel.UiState.OfferNotAvailable) uiState).getTitle().getText());
        }
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = orionFlexModsReviewDetailsFragment.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
        }
        FragmentOrionReviewSelectionBinding fragmentOrionReviewSelectionBinding = orionFlexModsReviewDetailsFragment._binding;
        if (fragmentOrionReviewSelectionBinding == null || (hyperionButton = fragmentOrionReviewSelectionBinding.btnContinue) == null) {
            return;
        }
        hyperionButton.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$4(OrionFlexModsReviewDetailsViewModel.UiState uiState, OrionFlexModsReviewDetailsFragment orionFlexModsReviewDetailsFragment) {
        ((OrionFlexModsReviewDetailsViewModel.UiState.ShowErrorDialog) uiState).getButtonAction().invoke();
        orionFlexModsReviewDetailsFragment.getScreenNavigationHelper().finishContainingActivity();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1(OrionFlexModsReviewDetailsFragment orionFlexModsReviewDetailsFragment) {
        orionFlexModsReviewDetailsFragment.getViewModel().deleteOffer();
        return Unit.INSTANCE;
    }

    private final void showLoading(TextWithAccessibility loaderText) {
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = this.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.show$default(orionVistaLoaderOverlay, loaderText, null, null, true, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionFlexModsReviewDetailsViewModel viewModel_delegate$lambda$0(OrionFlexModsReviewDetailsFragment orionFlexModsReviewDetailsFragment) {
        return (OrionFlexModsReviewDetailsViewModel) v1.d(orionFlexModsReviewDetailsFragment, orionFlexModsReviewDetailsFragment.getViewModelFactory$orion_ui_release()).a(OrionFlexModsReviewDetailsViewModel.class);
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
    public final BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> getBannerFactory$orion_ui_release() {
        BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory = this.bannerFactory;
        if (bannerFactory != null) {
            return bannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public final OrionFlexModsReviewDetailsScreenConfig getScreenConfig() {
        OrionFlexModsReviewDetailsScreenConfig orionFlexModsReviewDetailsScreenConfig = this.screenConfig;
        if (orionFlexModsReviewDetailsScreenConfig != null) {
            return orionFlexModsReviewDetailsScreenConfig;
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
    public final x getTime$orion_ui_release() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionFlexModsReviewDetailsViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionFlexModsReviewDetailsViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public boolean onBackPressed() {
        getViewModel().deleteOffer();
        return false;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ui.ChangePartyActivityResultListener
    public void onChangePartyActivityResult(int resultCode, @Nullable Intent data) {
        if (resultCode != -1) {
            getViewModel().refreshDisplayOffer();
            return;
        }
        Parcelable parcelable = null;
        if (data != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) data.getParcelableExtra("changePartyActivityResultKey", Parcelable.class);
            } else {
                Parcelable parcelableExtra = data.getParcelableExtra("changePartyActivityResultKey");
                if (parcelableExtra != null) {
                    parcelable = parcelableExtra;
                }
            }
        }
        if (parcelable instanceof OrionFlexModsChangePartyActivityResult.ChangeParty) {
            getViewModel().onPartyUpdated(((OrionFlexModsChangePartyActivityResult.ChangeParty) parcelable).getUpdatedGuests());
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        TraceMachine.startTracing("OrionFlexModsReviewDetailsFragment");
        OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionFlexModsReviewDetailsFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionFlexModsReviewDetailsFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(FLEX_MODS_REVIEW_CONFIG_KEY, OrionFlexModsReviewDetailsNavData.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(FLEX_MODS_REVIEW_CONFIG_KEY);
                parcelable = (OrionFlexModsReviewDetailsNavData) (parcelable2 instanceof OrionFlexModsReviewDetailsNavData ? parcelable2 : null);
            }
            orionFlexModsReviewDetailsNavData = (OrionFlexModsReviewDetailsNavData) parcelable;
        }
        if (orionFlexModsReviewDetailsNavData == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Required value was null.");
            TraceMachine.exitMethod();
            throw illegalArgumentException;
        }
        this.config = orionFlexModsReviewDetailsNavData;
        OrionFlexModsReviewDetailsSubcomponentBuilderProvider orionFlexModsReviewDetailsSubcomponentBuilderProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionFlexModsReviewDetailsSubcomponentBuilderProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.di.OrionFlexModsReviewDetailsSubcomponentBuilderProvider");
        orionFlexModsReviewDetailsSubcomponentBuilderProviderRequireActivity.getFlexModsReviewDetailsSubcomponentBuilder().add(new OrionFlexModsReviewDetailsModule(this)).build().inject(this);
        TraceMachine.exitMethod();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionFlexModsReviewDetailsFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionFlexModsReviewDetailsFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentOrionReviewSelectionBinding.inflate(inflater, container, false);
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = getBinding().loaderOverlay;
        Intrinsics.checkNotNull(orionVistaLoaderOverlay);
        OrionVistaLoaderOverlay.configure$default(orionVistaLoaderOverlay, LOADER_TAG, Reflection.getOrCreateKotlinClass(OrionFlexModsReviewDetailsFragment.class).getSimpleName(), null, null, 12, null);
        this.loaderOverlay = orionVistaLoaderOverlay;
        ConstraintLayout constraintLayoutM127getRoot = getBinding().getRoot();
        TraceMachine.exitMethod();
        return constraintLayoutM127getRoot;
    }

    public void onDestroyView() {
        this.loaderOverlay = null;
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
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.reviewDetailsRecyclerView);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.recyclerContainer = recyclerViewFindViewById;
        final SnowballHeader snowballHeaderFindViewById = requireActivity().findViewById(R.id.toolbar);
        getBinding().btnContinue.setVisibility(8);
        initializeRecyclerView();
        getViewModel().getState().observe(getViewLifecycleOwner(), new OrionFlexModsReviewDetailsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.c
            public final Object invoke(Object obj) {
                return OrionFlexModsReviewDetailsFragment.onViewCreated$lambda$0(snowballHeaderFindViewById, this, (OrionFlexModsReviewDetailsViewModel.UiState) obj);
            }
        }));
        OrionFlexModsReviewDetailsViewModel viewModel = getViewModel();
        OrionFlexModsReviewDetailsNavData orionFlexModsReviewDetailsNavData = this.config;
        if (orionFlexModsReviewDetailsNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionFlexModsReviewDetailsNavData = null;
        }
        viewModel.initFlow(orionFlexModsReviewDetailsNavData, getScreenConfig().getUsesAdmissionTypeIcons());
        OnCloseButtonClickListenerSetter onCloseButtonClickListenerSetterRequireActivity = requireActivity();
        Intrinsics.checkNotNull(onCloseButtonClickListenerSetterRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.common.ui.OnCloseButtonClickListenerSetter");
        onCloseButtonClickListenerSetterRequireActivity.setOnCloseButtonClickListener(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.d
            public final Object invoke() {
                return OrionFlexModsReviewDetailsFragment.onViewCreated$lambda$1(this.a);
            }
        });
    }

    public final void setAssetRendererFactory(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "<set-?>");
        this.assetRendererFactory = mAAssetTypeRendererFactory;
    }

    public final void setBannerFactory$orion_ui_release(@NotNull BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public final void setScreenConfig(@NotNull OrionFlexModsReviewDetailsScreenConfig orionFlexModsReviewDetailsScreenConfig) {
        Intrinsics.checkNotNullParameter(orionFlexModsReviewDetailsScreenConfig, "<set-?>");
        this.screenConfig = orionFlexModsReviewDetailsScreenConfig;
    }

    public final void setScreenNavigationHelper(@NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "<set-?>");
        this.screenNavigationHelper = screenNavigationHelper;
    }

    public final void setTime$orion_ui_release(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionFlexModsReviewDetailsViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }

    @NotNull
    public /* bridge */ <T> ArrayList<T> toArrayList(@NotNull Collection<? extends T> collection) {
        return super.toArrayList(collection);
    }

    @NotNull
    public /* bridge */ <K, T, R> Map<K, R> transformMapValue(@NotNull Map<K, ? extends T> map, @NotNull Function1<? super T, ? extends R> function1) {
        return super.transformMapValue(map, function1);
    }

    @NotNull
    public /* bridge */ <T> List<T> update(@NotNull List<? extends T> list, @NotNull Function1<? super T, Boolean> function1, @NotNull Function1<? super T, ? extends T> function2) {
        return super.update(list, function1, function2);
    }
}
