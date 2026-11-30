package com.disney.wdpro.ma.orion.ui.confirmation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.ui.loader.OrionVistaLoaderOverlay;
import com.disney.wdpro.ma.orion.ui.confirmation.adapter.OrionPaymentConfirmedAdapter;
import com.disney.wdpro.ma.orion.ui.confirmation.adapter.delegates.OrionContactInfoSectionDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.confirmation.adapter.delegates.OrionContactUsSectionDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.confirmation.adapter.delegates.OrionOrderSummarySectionDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.confirmation.adapter.delegates.OrionPaymentInfoSectionDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.confirmation.config.OrionOrderConfirmationScreenConfig;
import com.disney.wdpro.ma.orion.ui.confirmation.config.OrionPaymentConfirmedNavData;
import com.disney.wdpro.ma.orion.ui.confirmation.di.OrionPaymentConfirmedFragmentModule;
import com.disney.wdpro.ma.orion.ui.confirmation.di.OrionPaymentConfirmedSubcomponentBuilderProvider;
import com.disney.wdpro.ma.orion.ui.databinding.FragmentPaymentConfirmedBinding;
import com.disney.wdpro.ma.orion.ui.intro.adapters.OrionIntroLandingImageDelegateAdapter;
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
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 m2\u00020\u0001:\u0001mB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\u0015\u0010\tR(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010&\u001a\u00020%8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010-\u001a\u00020,8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010P\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Z\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010]\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010`\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010c\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u001b\u0010i\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u0014\u0010l\u001a\u00020_8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bj\u0010k¨\u0006n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "initializeRecyclerView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onActivityCreated", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "imageLoader", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "getImageLoader$orion_ui_release", "()Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "setImageLoader$orion_ui_release", "(Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;)V", "Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "peptasiaIconMapper", "Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "getPeptasiaIconMapper$orion_ui_release", "()Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "setPeptasiaIconMapper$orion_ui_release", "(Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionOrderConfirmationScreenConfig;", "screenConfig", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionOrderConfirmationScreenConfig;", "getScreenConfig$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionOrderConfirmationScreenConfig;", "setScreenConfig$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionOrderConfirmationScreenConfig;)V", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "snowballHeaderHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getSnowballHeaderHelper$orion_ui_release", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setSnowballHeaderHelper$orion_ui_release", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "screenNavigationHelper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "getScreenNavigationHelper", "()Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "setScreenNavigationHelper", "(Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)V", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "getAccessibilityManager", "()Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "setAccessibilityManager", "(Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData;", "navData", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerContainer", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/adapter/OrionPaymentConfirmedAdapter;", "adapter", "Lcom/disney/wdpro/ma/orion/ui/confirmation/adapter/OrionPaymentConfirmedAdapter;", "Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentPaymentConfirmedBinding;", "_binding", "Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentPaymentConfirmedBinding;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "loaderOverlay", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewModel;", "viewModel", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentPaymentConfirmedBinding;", "binding", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionPaymentConfirmedFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPaymentConfirmedFragment.kt\ncom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedFragment\n+ 2 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,194:1\n10#2,3:195\n13#2:199\n10#3:198\n*S KotlinDebug\n*F\n+ 1 OrionPaymentConfirmedFragment.kt\ncom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedFragment\n*L\n87#1:195,3\n87#1:199\n87#1:198\n*E\n"})
public final class OrionPaymentConfirmedFragment extends Fragment implements TraceFieldInterface {

    @NotNull
    private static final String LOADER_TAG = "OrionPaymentConfirmedLoader";

    @NotNull
    private static final String PAYMENT_CONFIRMED_CONFIG_KEY = "paymentConfirmedConfigKey";

    @Nullable
    private FragmentPaymentConfirmedBinding _binding;
    public Trace _nr_trace;

    @Inject
    public MAAccessibilityManager accessibilityManager;
    private OrionPaymentConfirmedAdapter adapter;

    @Inject
    public o crashHelper;

    @Inject
    public MADefaultImageLoader imageLoader;

    @Nullable
    private OrionVistaLoaderOverlay loaderOverlay;
    private OrionPaymentConfirmedNavData navData;

    @Inject
    public MAPeptasiaHexToPeptasiaIconMapper peptasiaIconMapper;
    private RecyclerView recyclerContainer;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    @Inject
    public OrionOrderConfirmationScreenConfig screenConfig;

    @Inject
    public ScreenNavigationHelper screenNavigationHelper;

    @Inject
    public MAHeaderHelper snowballHeaderHelper;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.confirmation.c
        public final Object invoke() {
            return OrionPaymentConfirmedFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionPaymentConfirmedViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedFragment$Companion;", "", "<init>", "()V", "LOADER_TAG", "", "PAYMENT_CONFIRMED_CONFIG_KEY", "navigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "navData", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FragmentNavigationEntry navigationEntry(@NotNull OrionPaymentConfirmedNavData navData) {
            Intrinsics.checkNotNullParameter(navData, "navData");
            OrionPaymentConfirmedFragment orionPaymentConfirmedFragment = new OrionPaymentConfirmedFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionPaymentConfirmedFragment.PAYMENT_CONFIRMED_CONFIG_KEY, navData);
            orionPaymentConfirmedFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(orionPaymentConfirmedFragment).m().withAnimations(new NavigationEntry.b(0, 0)).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "let(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    private final FragmentPaymentConfirmedBinding getBinding() {
        FragmentPaymentConfirmedBinding fragmentPaymentConfirmedBinding = this._binding;
        Intrinsics.checkNotNull(fragmentPaymentConfirmedBinding);
        return fragmentPaymentConfirmedBinding;
    }

    private final OrionPaymentConfirmedViewModel getViewModel() {
        return (OrionPaymentConfirmedViewModel) this.viewModel.getValue();
    }

    private final void initializeRecyclerView() {
        RecyclerView recyclerView = null;
        Pair pair = TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null));
        Pair pair2 = TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter());
        MADefaultImageLoader imageLoader$orion_ui_release = getImageLoader$orion_ui_release();
        MAPeptasiaHexToPeptasiaIconMapper peptasiaIconMapper$orion_ui_release = getPeptasiaIconMapper$orion_ui_release();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.adapter = new OrionPaymentConfirmedAdapter(MapsKt.mutableMapOf(new Pair[]{pair, pair2, TuplesKt.to(811, new OrionIntroLandingImageDelegateAdapter(imageLoader$orion_ui_release, MAImageAssetType.MAPeptasiaIcon.copy$default(MAPeptasiaHexToPeptasiaIconMapperKt.transform(peptasiaIconMapper$orion_ui_release, contextRequireContext, R.string.orion_peptasia_placeholder), (String) null, 0.0f, new MAColorType.MAResourceColor(R.color.hyperion_color_cool_grey_700), 3, (Object) null), getRendererFactory$orion_ui_release())), TuplesKt.to(Integer.valueOf(OrionContactInfoSectionDelegateAdapter.INSTANCE.getVIEW_TYPE()), new OrionContactInfoSectionDelegateAdapter()), TuplesKt.to(Integer.valueOf(OrionPaymentInfoSectionDelegateAdapter.INSTANCE.getVIEW_TYPE()), new OrionPaymentInfoSectionDelegateAdapter()), TuplesKt.to(Integer.valueOf(OrionOrderSummarySectionDelegateAdapter.INSTANCE.getVIEW_TYPE()), new OrionOrderSummarySectionDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAReviewSelectionPartyListDelegateAdapter.Companion.getVIEW_TYPE()), new MAReviewSelectionPartyListDelegateAdapter(getRendererFactory$orion_ui_release(), getScreenConfig$orion_ui_release().getUsesAdmissionTypeIcons())), TuplesKt.to(Integer.valueOf(OrionContactUsSectionDelegateAdapter.INSTANCE.getVIEW_TYPE()), new OrionContactUsSectionDelegateAdapter(getAccessibilityManager(), getCrashHelper()))}));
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
    public static final FragmentNavigationEntry navigationEntry(@NotNull OrionPaymentConfirmedNavData orionPaymentConfirmedNavData) {
        return INSTANCE.navigationEntry(orionPaymentConfirmedNavData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$0(OrionPaymentConfirmedFragment orionPaymentConfirmedFragment) {
        orionPaymentConfirmedFragment.getViewModel().onViewMyVisitClicked();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onActivityCreated$lambda$1(OrionPaymentConfirmedFragment orionPaymentConfirmedFragment, OrionPaymentConfirmedViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        r rVar = null;
        if (!(uiState instanceof OrionPaymentConfirmedViewModel.UiState.Confirmed)) {
            if (uiState instanceof OrionPaymentConfirmedViewModel.UiState.Error) {
                OrionVistaLoaderOverlay orionVistaLoaderOverlay = orionPaymentConfirmedFragment.loaderOverlay;
                if (orionVistaLoaderOverlay != null) {
                    OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(uiState, OrionPaymentConfirmedViewModel.UiState.Loading.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            OrionVistaLoaderOverlay orionVistaLoaderOverlay2 = orionPaymentConfirmedFragment.loaderOverlay;
            if (orionVistaLoaderOverlay2 != null) {
                OrionVistaLoaderOverlay.show$default(orionVistaLoaderOverlay2, null, null, null, true, 7, null);
                return;
            }
            return;
        }
        OrionVistaLoaderOverlay orionVistaLoaderOverlay3 = orionPaymentConfirmedFragment.loaderOverlay;
        if (orionVistaLoaderOverlay3 != null) {
            OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay3, false, 1, null);
        }
        OrionPaymentConfirmedViewModel.UiState.Confirmed confirmed = (OrionPaymentConfirmedViewModel.UiState.Confirmed) uiState;
        orionPaymentConfirmedFragment.getSnowballHeaderHelper$orion_ui_release().setTitle(confirmed.getTitle());
        orionPaymentConfirmedFragment.getSnowballHeaderHelper$orion_ui_release().setVisibility(0);
        orionPaymentConfirmedFragment.getBinding().btnViewMyVisit.setText(confirmed.getCta().getText());
        orionPaymentConfirmedFragment.getBinding().btnViewMyVisit.setContentDescription(confirmed.getCta().getAccessibilityText());
        r rVar2 = orionPaymentConfirmedFragment.adapter;
        if (rVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            rVar = rVar2;
        }
        rVar.submitList(confirmed.getItems());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionPaymentConfirmedViewModel viewModel_delegate$lambda$0(OrionPaymentConfirmedFragment orionPaymentConfirmedFragment) {
        return (OrionPaymentConfirmedViewModel) v1.d(orionPaymentConfirmedFragment, orionPaymentConfirmedFragment.getViewModelFactory$orion_ui_release()).a(OrionPaymentConfirmedViewModel.class);
    }

    @NotNull
    public final MAAccessibilityManager getAccessibilityManager() {
        MAAccessibilityManager mAAccessibilityManager = this.accessibilityManager;
        if (mAAccessibilityManager != null) {
            return mAAccessibilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
        return null;
    }

    @NotNull
    public final o getCrashHelper() {
        o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @NotNull
    public final MADefaultImageLoader getImageLoader$orion_ui_release() {
        MADefaultImageLoader mADefaultImageLoader = this.imageLoader;
        if (mADefaultImageLoader != null) {
            return mADefaultImageLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageLoader");
        return null;
    }

    @NotNull
    public final MAPeptasiaHexToPeptasiaIconMapper getPeptasiaIconMapper$orion_ui_release() {
        MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper = this.peptasiaIconMapper;
        if (mAPeptasiaHexToPeptasiaIconMapper != null) {
            return mAPeptasiaHexToPeptasiaIconMapper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("peptasiaIconMapper");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory getRendererFactory$orion_ui_release() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    @NotNull
    public final OrionOrderConfirmationScreenConfig getScreenConfig$orion_ui_release() {
        OrionOrderConfirmationScreenConfig orionOrderConfirmationScreenConfig = this.screenConfig;
        if (orionOrderConfirmationScreenConfig != null) {
            return orionOrderConfirmationScreenConfig;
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
    public final MAViewModelFactory<OrionPaymentConfirmedViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionPaymentConfirmedViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        OrionPaymentConfirmedSubcomponentBuilderProvider orionPaymentConfirmedSubcomponentBuilderProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionPaymentConfirmedSubcomponentBuilderProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.confirmation.di.OrionPaymentConfirmedSubcomponentBuilderProvider");
        orionPaymentConfirmedSubcomponentBuilderProviderRequireActivity.getPaymentConfirmedSubcomponentBuilder().paymentConfirmedModule(new OrionPaymentConfirmedFragmentModule(this)).build().inject(this);
        HyperionButton hyperionButton = getBinding().btnViewMyVisit;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "btnViewMyVisit");
        OrionPaymentConfirmedNavData orionPaymentConfirmedNavData = null;
        ViewExtensionsKt.setOnDebouncedClickListener$default(hyperionButton, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.confirmation.a
            public final Object invoke() {
                return OrionPaymentConfirmedFragment.onActivityCreated$lambda$0(this.a);
            }
        }, 1, (Object) null);
        initializeRecyclerView();
        getViewModel().getState().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.ma.orion.ui.confirmation.b
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                OrionPaymentConfirmedFragment.onActivityCreated$lambda$1(this.a, (OrionPaymentConfirmedViewModel.UiState) obj);
            }
        });
        OrionPaymentConfirmedViewModel viewModel = getViewModel();
        OrionPaymentConfirmedNavData orionPaymentConfirmedNavData2 = this.navData;
        if (orionPaymentConfirmedNavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            orionPaymentConfirmedNavData = orionPaymentConfirmedNavData2;
        }
        viewModel.initFlow(orionPaymentConfirmedNavData);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("OrionPaymentConfirmedFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionPaymentConfirmedFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionPaymentConfirmedFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        OrionPaymentConfirmedNavData orionPaymentConfirmedNavData = arguments != null ? (OrionPaymentConfirmedNavData) arguments.getParcelable(PAYMENT_CONFIRMED_CONFIG_KEY) : null;
        if (orionPaymentConfirmedNavData != null) {
            this.navData = orionPaymentConfirmedNavData;
            TraceMachine.exitMethod();
        } else {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Required value was null.");
            TraceMachine.exitMethod();
            throw illegalArgumentException;
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionPaymentConfirmedFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionPaymentConfirmedFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentPaymentConfirmedBinding.inflate(inflater, container, false);
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = getBinding().loaderOverlay;
        Intrinsics.checkNotNull(orionVistaLoaderOverlay);
        OrionVistaLoaderOverlay.configure$default(orionVistaLoaderOverlay, LOADER_TAG, Reflection.getOrCreateKotlinClass(OrionPaymentConfirmedFragment.class).getSimpleName(), null, null, 12, null);
        this.loaderOverlay = orionVistaLoaderOverlay;
        ConstraintLayout constraintLayoutM136getRoot = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutM136getRoot, "getRoot(...)");
        TraceMachine.exitMethod();
        return constraintLayoutM136getRoot;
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
        RecyclerView recyclerView = getBinding().paymentConfirmedRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "paymentConfirmedRecyclerView");
        this.recyclerContainer = recyclerView;
    }

    public final void setAccessibilityManager(@NotNull MAAccessibilityManager mAAccessibilityManager) {
        Intrinsics.checkNotNullParameter(mAAccessibilityManager, "<set-?>");
        this.accessibilityManager = mAAccessibilityManager;
    }

    public final void setCrashHelper(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.crashHelper = oVar;
    }

    public final void setImageLoader$orion_ui_release(@NotNull MADefaultImageLoader mADefaultImageLoader) {
        Intrinsics.checkNotNullParameter(mADefaultImageLoader, "<set-?>");
        this.imageLoader = mADefaultImageLoader;
    }

    public final void setPeptasiaIconMapper$orion_ui_release(@NotNull MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper) {
        Intrinsics.checkNotNullParameter(mAPeptasiaHexToPeptasiaIconMapper, "<set-?>");
        this.peptasiaIconMapper = mAPeptasiaHexToPeptasiaIconMapper;
    }

    public final void setRendererFactory$orion_ui_release(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "<set-?>");
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    public final void setScreenConfig$orion_ui_release(@NotNull OrionOrderConfirmationScreenConfig orionOrderConfirmationScreenConfig) {
        Intrinsics.checkNotNullParameter(orionOrderConfirmationScreenConfig, "<set-?>");
        this.screenConfig = orionOrderConfirmationScreenConfig;
    }

    public final void setScreenNavigationHelper(@NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "<set-?>");
        this.screenNavigationHelper = screenNavigationHelper;
    }

    public final void setSnowballHeaderHelper$orion_ui_release(@NotNull MAHeaderHelper mAHeaderHelper) {
        Intrinsics.checkNotNullParameter(mAHeaderHelper, "<set-?>");
        this.snowballHeaderHelper = mAHeaderHelper;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionPaymentConfirmedViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
