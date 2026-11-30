package com.disney.wdpro.ma.orion.ui.select_time;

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
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ui.ChangePartyActivityResultListener;
import com.disney.wdpro.ma.orion.ui.common.ui.loader.OrionVistaLoaderOverlay;
import com.disney.wdpro.ma.orion.ui.databinding.FragmentOrionSelectATimeBinding;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyActivityResult;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyActivityResultException;
import com.disney.wdpro.ma.orion.ui.purchase.individual.OrionSelectTimePaymentFailureScreenRefreshViewModel;
import com.disney.wdpro.ma.orion.ui.purchase.individual.di.OrionSelectionActivitySubComponentProvider;
import com.disney.wdpro.ma.orion.ui.select_time.adapter.OrionSelectATimeAdapter;
import com.disney.wdpro.ma.orion.ui.select_time.adapter.delegates.OrionReserveTimeDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.select_time.adapter.delegates.OrionSearchByHourDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.select_time.config.OrionSelectATimeNavData;
import com.disney.wdpro.ma.orion.ui.select_time.config.OrionSelectTimeScreenConfig;
import com.disney.wdpro.ma.orion.ui.select_time.di.OrionSelectATimeModule;
import com.disney.wdpro.ma.orion.ui.select_time.views.OrionReserveTimeView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAPartyMemberDelegateAdapter;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAUnableToDisplayDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAWarningDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAYourPartyDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.list_ui.adapter.recyclerview.MAViewHolderReUserItemAnimator;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionExpandedPlansListView;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionPlansListDelegateAdapter;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 h2\u00020\u00012\u00020\u0002:\u0001hB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u0019\u0010\u0016\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\u0016\u0010\nJ!\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010&\u001a\u00020%8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010-\u001a\u00020,8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R2\u00107\u001a\u0012\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020503j\u0002`68\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u001b\u0010R\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Z\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010]\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010`\u001a\u00020_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010c\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010g\u001a\u00020K8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\be\u0010f¨\u0006i"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/ChangePartyActivityResultListener;", "<init>", "()V", "", "initializeRecyclerView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onActivityCreated", "", "resultCode", "Landroid/content/Intent;", "data", "onChangePartyActivityResult", "(ILandroid/content/Intent;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "assetRendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getAssetRendererFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setAssetRendererFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/orion/ui/select_time/config/OrionSelectTimeScreenConfig;", "screenConfig", "Lcom/disney/wdpro/ma/orion/ui/select_time/config/OrionSelectTimeScreenConfig;", "getScreenConfig$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/ui/select_time/config/OrionSelectTimeScreenConfig;", "setScreenConfig$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/select_time/config/OrionSelectTimeScreenConfig;)V", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "getBannerFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "getAccessibilityManager$orion_ui_release", "()Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "setAccessibilityManager$orion_ui_release", "(Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper$orion_ui_release", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper$orion_ui_release", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionSelectATimeBinding;", "_binding", "Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionSelectATimeBinding;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeViewModel;", "viewModel", "Lcom/disney/wdpro/ma/orion/ui/select_time/config/OrionSelectATimeNavData;", "config", "Lcom/disney/wdpro/ma/orion/ui/select_time/config/OrionSelectATimeNavData;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/OrionSelectATimeAdapter;", "adapter", "Lcom/disney/wdpro/ma/orion/ui/select_time/adapter/OrionSelectATimeAdapter;", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionSelectTimePaymentFailureScreenRefreshViewModel;", "paymentFailureViewModel", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionSelectTimePaymentFailureScreenRefreshViewModel;", "", "isInitialLoad", "Z", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "loaderOverlay", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionSelectATimeBinding;", "binding", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionSelectATimeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSelectATimeFragment.kt\ncom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,288:1\n9#2,4:289\n9#3,4:293\n10#4,3:297\n13#4:301\n10#5:300\n360#6,7:302\n360#6,7:309\n*S KotlinDebug\n*F\n+ 1 OrionSelectATimeFragment.kt\ncom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeFragment\n*L\n103#1:289,4\n279#1:293,4\n90#1:297,3\n90#1:301\n90#1:300\n214#1:302,7\n174#1:309,7\n*E\n"})
public final class OrionSelectATimeFragment extends Fragment implements ChangePartyActivityResultListener, TraceFieldInterface {

    @NotNull
    private static final String LOADER_TAG = "OrionSelectATimeLoader";

    @NotNull
    private static final String SELECT_TIME_CONFIG_KEY = "selectTimeConfigKey";

    @Nullable
    private FragmentOrionSelectATimeBinding _binding;
    public Trace _nr_trace;

    @Inject
    public MAAccessibilityManager accessibilityManager;
    private OrionSelectATimeAdapter adapter;

    @Inject
    public MAAssetTypeRendererFactory assetRendererFactory;

    @Inject
    public BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory;
    private OrionSelectATimeNavData config;

    @Inject
    public com.disney.wdpro.analytics.o crashHelper;

    @Nullable
    private OrionVistaLoaderOverlay loaderOverlay;
    private OrionSelectTimePaymentFailureScreenRefreshViewModel paymentFailureViewModel;
    private RecyclerView recyclerView;

    @Inject
    public OrionSelectTimeScreenConfig screenConfig;

    @Inject
    public MAViewModelFactory<OrionSelectATimeViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.select_time.a
        public final Object invoke() {
            return OrionSelectATimeFragment.viewModel_delegate$lambda$0(this.a);
        }
    });
    private boolean isInitialLoad = true;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeFragment$Companion;", "", "<init>", "()V", "LOADER_TAG", "", "SELECT_TIME_CONFIG_KEY", "createNewInstance", "Lcom/disney/wdpro/ma/orion/ui/select_time/OrionSelectATimeFragment;", "config", "Lcom/disney/wdpro/ma/orion/ui/select_time/config/OrionSelectATimeNavData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final OrionSelectATimeFragment createNewInstance(@NotNull OrionSelectATimeNavData config) {
            Intrinsics.checkNotNullParameter(config, "config");
            OrionSelectATimeFragment orionSelectATimeFragment = new OrionSelectATimeFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionSelectATimeFragment.SELECT_TIME_CONFIG_KEY, config);
            orionSelectATimeFragment.setArguments(bundle);
            return orionSelectATimeFragment;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final OrionSelectATimeFragment createNewInstance(@NotNull OrionSelectATimeNavData orionSelectATimeNavData) {
        return INSTANCE.createNewInstance(orionSelectATimeNavData);
    }

    private final FragmentOrionSelectATimeBinding getBinding() {
        FragmentOrionSelectATimeBinding fragmentOrionSelectATimeBinding = this._binding;
        Intrinsics.checkNotNull(fragmentOrionSelectATimeBinding);
        return fragmentOrionSelectATimeBinding;
    }

    private final OrionSelectATimeViewModel getViewModel() {
        return (OrionSelectATimeViewModel) this.viewModel.getValue();
    }

    private final void initializeRecyclerView() {
        RecyclerView recyclerView = null;
        this.adapter = new OrionSelectATimeAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null)), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter()), TuplesKt.to(Integer.valueOf(OrionSearchByHourDelegateAdapter.INSTANCE.getVIEW_TYPE()), new OrionSearchByHourDelegateAdapter()), TuplesKt.to(Integer.valueOf(OrionReserveTimeDelegateAdapter.INSTANCE.getVIEW_TYPE()), new OrionReserveTimeDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAReviewSelectionPlansListDelegateAdapter.Companion.getVIEW_TYPE()), new MAReviewSelectionPlansListDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAYourPartyDelegateAdapter.Companion.getVIEW_TYPE()), new MAYourPartyDelegateAdapter(getAssetRendererFactory$orion_ui_release(), getScreenConfig$orion_ui_release().getUsesAdmissionTypeIcons())), TuplesKt.to(Integer.valueOf(MAPartyMemberDelegateAdapter.Companion.getVIEW_TYPE()), new MAPartyMemberDelegateAdapter((MAPartyMemberDelegateAdapter.Listener) null, getAssetRendererFactory$orion_ui_release())), TuplesKt.to(Integer.valueOf(MAUnableToDisplayDelegateAdapter.Companion.getVIEW_TYPE()), new MAUnableToDisplayDelegateAdapter(getAssetRendererFactory$orion_ui_release())), TuplesKt.to(Integer.valueOf(MAWarningDelegateAdapter.Companion.getVIEW_TYPE()), new MAWarningDelegateAdapter(getAssetRendererFactory$orion_ui_release()))}));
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
        } else {
            recyclerView = recyclerView4;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$0(OrionSelectATimeFragment orionSelectATimeFragment) {
        orionSelectATimeFragment.getViewModel().onContinueSelected();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onActivityCreated$lambda$1(final SnowballHeader snowballHeader, final OrionSelectATimeFragment orionSelectATimeFragment, final OrionSelectATimeViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        final int i = 0;
        if (uiState instanceof OrionSelectATimeViewModel.UiState.ScreenContentRetrieved) {
            if (snowballHeader != null) {
                snowballHeader.setHeaderTitle(((OrionSelectATimeViewModel.UiState.ScreenContentRetrieved) uiState).getTitle().getText());
            }
            orionSelectATimeFragment.getBinding().btnSelectTimeContinue.setEnabled(false);
            orionSelectATimeFragment.getBinding().btnSelectTimeContinue.setVisibility(8);
            OrionSelectATimeViewModel.UiState.ScreenContentRetrieved screenContentRetrieved = (OrionSelectATimeViewModel.UiState.ScreenContentRetrieved) uiState;
            orionSelectATimeFragment.getBinding().btnSelectTimeContinue.setText(screenContentRetrieved.getCta().getText());
            orionSelectATimeFragment.getBinding().btnSelectTimeContinue.setContentDescription(screenContentRetrieved.getCta().getAccessibilityText());
        } else if (uiState instanceof OrionSelectATimeViewModel.UiState.Loading) {
            OrionVistaLoaderOverlay orionVistaLoaderOverlay = orionSelectATimeFragment.loaderOverlay;
            if (orionVistaLoaderOverlay != null) {
                OrionVistaLoaderOverlay.show$default(orionVistaLoaderOverlay, null, null, null, true, 7, null);
            }
        } else {
            androidx.recyclerview.widget.r rVar = null;
            if (uiState instanceof OrionSelectATimeViewModel.UiState.Error) {
                OrionVistaLoaderOverlay orionVistaLoaderOverlay2 = orionSelectATimeFragment.loaderOverlay;
                if (orionVistaLoaderOverlay2 != null) {
                    OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay2, false, 1, null);
                }
                OrionSelectATimeViewModel.UiState.Error error = (OrionSelectATimeViewModel.UiState.Error) uiState;
                orionSelectATimeFragment.getBannerFactory$orion_ui_release().showBannerForMessageType(error.getErrorType(), error.getThrowable(), error.getBannerActionListener());
            } else if (uiState instanceof OrionSelectATimeViewModel.UiState.TimesAndGuestsInfoAvailable) {
                androidx.recyclerview.widget.r rVar2 = orionSelectATimeFragment.adapter;
                if (rVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    rVar = rVar2;
                }
                rVar.submitList(((OrionSelectATimeViewModel.UiState.TimesAndGuestsInfoAvailable) uiState).getItems(), new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.select_time.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        OrionSelectATimeFragment.onActivityCreated$lambda$1$0(this.a, uiState);
                    }
                });
            } else if (uiState instanceof OrionSelectATimeViewModel.UiState.AvailableTimesUpdated) {
                androidx.recyclerview.widget.r rVar3 = orionSelectATimeFragment.adapter;
                if (rVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    rVar = rVar3;
                }
                rVar.submitList(((OrionSelectATimeViewModel.UiState.AvailableTimesUpdated) uiState).getItems(), new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.select_time.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        OrionSelectATimeFragment.onActivityCreated$lambda$1$1(this.a, uiState);
                    }
                });
            } else if (uiState instanceof OrionSelectATimeViewModel.UiState.PlanStateUpdated) {
                androidx.recyclerview.widget.r rVar4 = orionSelectATimeFragment.adapter;
                if (rVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    rVar = rVar4;
                }
                rVar.submitList(((OrionSelectATimeViewModel.UiState.PlanStateUpdated) uiState).getItems(), new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.select_time.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        OrionSelectATimeFragment.onActivityCreated$lambda$1$2(this.a);
                    }
                });
            } else if (uiState instanceof OrionSelectATimeViewModel.UiState.AllGuestsIneligible) {
                androidx.recyclerview.widget.r rVar5 = orionSelectATimeFragment.adapter;
                if (rVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    rVar = rVar5;
                }
                rVar.submitList(((OrionSelectATimeViewModel.UiState.AllGuestsIneligible) uiState).getItems(), new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.select_time.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        OrionSelectATimeFragment.onActivityCreated$lambda$1$3(this.a);
                    }
                });
            } else if (uiState instanceof OrionSelectATimeViewModel.UiState.SoldOut) {
                androidx.recyclerview.widget.r rVar6 = orionSelectATimeFragment.adapter;
                if (rVar6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    rVar = rVar6;
                }
                rVar.submitList(((OrionSelectATimeViewModel.UiState.SoldOut) uiState).getItems(), new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.select_time.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        OrionSelectATimeFragment.onActivityCreated$lambda$1$4(this.a);
                    }
                });
            } else if (uiState instanceof OrionSelectATimeViewModel.UiState.UnableToDisplay) {
                androidx.recyclerview.widget.r rVar7 = orionSelectATimeFragment.adapter;
                if (rVar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    rVar = rVar7;
                }
                rVar.submitList(((OrionSelectATimeViewModel.UiState.UnableToDisplay) uiState).getItems(), new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.select_time.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        OrionSelectATimeFragment.onActivityCreated$lambda$1$5(this.a, uiState);
                    }
                });
            } else if (uiState instanceof OrionSelectATimeViewModel.UiState.EnableContinue) {
                orionSelectATimeFragment.getBinding().btnSelectTimeContinue.setEnabled(true);
            } else if (uiState instanceof OrionSelectATimeViewModel.UiState.ResumeScreenState) {
                androidx.recyclerview.widget.r rVar8 = orionSelectATimeFragment.adapter;
                if (rVar8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    rVar = rVar8;
                }
                rVar.submitList(((OrionSelectATimeViewModel.UiState.ResumeScreenState) uiState).getItems(), new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.select_time.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        OrionSelectATimeFragment.onActivityCreated$lambda$1$6(snowballHeader, uiState, orionSelectATimeFragment);
                    }
                });
            } else if (uiState instanceof OrionSelectATimeViewModel.UiState.TimeSelected) {
                if (orionSelectATimeFragment.getAccessibilityManager$orion_ui_release().isScreenReaderOn()) {
                    Iterator<MADiffUtilAdapterItem> it = ((OrionSelectATimeViewModel.UiState.TimeSelected) uiState).getItems().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                            break;
                        }
                        if (it.next() instanceof MAReviewSelectionPlansListDelegateAdapter.MAReviewSelectionPlansViewType) {
                            break;
                        }
                        i++;
                    }
                    if (i != -1) {
                        androidx.recyclerview.widget.r rVar9 = orionSelectATimeFragment.recyclerView;
                        if (rVar9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                        } else {
                            rVar = rVar9;
                        }
                        rVar.postDelayed(new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.select_time.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                OrionSelectATimeFragment.onActivityCreated$lambda$1$8(this.a, i);
                            }
                        }, 1000L);
                    }
                }
            } else {
                if (!(uiState instanceof OrionSelectATimeViewModel.UiState.GuestEligibilityResultReceived)) {
                    throw new NoWhenBranchMatchedException();
                }
                OrionVistaLoaderOverlay orionVistaLoaderOverlay3 = orionSelectATimeFragment.loaderOverlay;
                if (orionVistaLoaderOverlay3 != null) {
                    OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay3, false, 1, null);
                }
                OrionSelectATimeViewModel.UiState.GuestEligibilityResultReceived guestEligibilityResultReceived = (OrionSelectATimeViewModel.UiState.GuestEligibilityResultReceived) uiState;
                orionSelectATimeFragment.getViewModel().continueWithEligibilityResult(guestEligibilityResultReceived.getTimeSelected(), guestEligibilityResultReceived.getResult());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1$0(OrionSelectATimeFragment orionSelectATimeFragment, OrionSelectATimeViewModel.UiState uiState) {
        orionSelectATimeFragment.getBinding().btnSelectTimeContinue.setVisibility(0);
        orionSelectATimeFragment.getBinding().btnSelectTimeContinue.setEnabled(((OrionSelectATimeViewModel.UiState.TimesAndGuestsInfoAvailable) uiState).getContinueButtonEnabled());
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = orionSelectATimeFragment.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1$1(final OrionSelectATimeFragment orionSelectATimeFragment, OrionSelectATimeViewModel.UiState uiState) {
        final int i = 0;
        orionSelectATimeFragment.getBinding().btnSelectTimeContinue.setEnabled(false);
        orionSelectATimeFragment.getBinding().btnSelectTimeContinue.setVisibility(0);
        if (orionSelectATimeFragment.getAccessibilityManager$orion_ui_release().isScreenReaderOn()) {
            Iterator<MADiffUtilAdapterItem> it = ((OrionSelectATimeViewModel.UiState.AvailableTimesUpdated) uiState).getItems().iterator();
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (it.next() instanceof OrionReserveTimeDelegateAdapter.OrionReserveTimeViewType) {
                    break;
                } else {
                    i++;
                }
            }
            if (i != -1) {
                View view = orionSelectATimeFragment.recyclerView;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    view = null;
                }
                view.postDelayed(new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.select_time.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        OrionSelectATimeFragment.onActivityCreated$lambda$1$1$1(this.a, i);
                    }
                }, 1000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1$1$1(OrionSelectATimeFragment orionSelectATimeFragment, int i) {
        ViewGroup viewGroup = orionSelectATimeFragment.recyclerView;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            viewGroup = null;
        }
        Object childAt = viewGroup.getChildAt(i);
        OrionReserveTimeView orionReserveTimeView = childAt instanceof OrionReserveTimeView ? (OrionReserveTimeView) childAt : null;
        if (orionReserveTimeView != null) {
            orionReserveTimeView.setAccessibilityFocusOnHeader();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1$2(OrionSelectATimeFragment orionSelectATimeFragment) {
        orionSelectATimeFragment.getBinding().btnSelectTimeContinue.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1$3(OrionSelectATimeFragment orionSelectATimeFragment) {
        orionSelectATimeFragment.getBinding().btnSelectTimeContinue.setVisibility(0);
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = orionSelectATimeFragment.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1$4(OrionSelectATimeFragment orionSelectATimeFragment) {
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = orionSelectATimeFragment.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
        }
        orionSelectATimeFragment.getBinding().btnSelectTimeContinue.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1$5(OrionSelectATimeFragment orionSelectATimeFragment, OrionSelectATimeViewModel.UiState uiState) {
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = orionSelectATimeFragment.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
        }
        OrionSelectATimeViewModel.UiState.UnableToDisplay unableToDisplay = (OrionSelectATimeViewModel.UiState.UnableToDisplay) uiState;
        orionSelectATimeFragment.getBannerFactory$orion_ui_release().showBannerForMessageType(unableToDisplay.getErrorType(), unableToDisplay.getThrowable(), unableToDisplay.getBannerActionListener());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1$6(SnowballHeader snowballHeader, OrionSelectATimeViewModel.UiState uiState, OrionSelectATimeFragment orionSelectATimeFragment) {
        if (snowballHeader != null) {
            snowballHeader.setHeaderTitle(((OrionSelectATimeViewModel.UiState.ResumeScreenState) uiState).getTitle().getText());
        }
        OrionSelectATimeViewModel.UiState.ResumeScreenState resumeScreenState = (OrionSelectATimeViewModel.UiState.ResumeScreenState) uiState;
        orionSelectATimeFragment.getBinding().btnSelectTimeContinue.setText(resumeScreenState.getCta().getText());
        orionSelectATimeFragment.getBinding().btnSelectTimeContinue.setContentDescription(resumeScreenState.getCta().getAccessibilityText());
        orionSelectATimeFragment.getBinding().btnSelectTimeContinue.setVisibility(0);
        orionSelectATimeFragment.getBinding().btnSelectTimeContinue.setEnabled(resumeScreenState.getContinueButtonEnabled());
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = orionSelectATimeFragment.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1$8(OrionSelectATimeFragment orionSelectATimeFragment, int i) {
        ViewGroup viewGroup = orionSelectATimeFragment.recyclerView;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            viewGroup = null;
        }
        View childAt = viewGroup.getChildAt(i);
        MAReviewSelectionExpandedPlansListView mAReviewSelectionExpandedPlansListView = childAt instanceof MAReviewSelectionExpandedPlansListView ? (MAReviewSelectionExpandedPlansListView) childAt : null;
        if (mAReviewSelectionExpandedPlansListView != null) {
            mAReviewSelectionExpandedPlansListView.setAccessibilityFocusToHeader();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionSelectATimeViewModel viewModel_delegate$lambda$0(OrionSelectATimeFragment orionSelectATimeFragment) {
        return (OrionSelectATimeViewModel) v1.d(orionSelectATimeFragment, orionSelectATimeFragment.getViewModelFactory$orion_ui_release()).a(OrionSelectATimeViewModel.class);
    }

    @NotNull
    public final MAAccessibilityManager getAccessibilityManager$orion_ui_release() {
        MAAccessibilityManager mAAccessibilityManager = this.accessibilityManager;
        if (mAAccessibilityManager != null) {
            return mAAccessibilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory getAssetRendererFactory$orion_ui_release() {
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
    public final com.disney.wdpro.analytics.o getCrashHelper$orion_ui_release() {
        com.disney.wdpro.analytics.o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @NotNull
    public final OrionSelectTimeScreenConfig getScreenConfig$orion_ui_release() {
        OrionSelectTimeScreenConfig orionSelectTimeScreenConfig = this.screenConfig;
        if (orionSelectTimeScreenConfig != null) {
            return orionSelectTimeScreenConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenConfig");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionSelectATimeViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionSelectATimeViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        OrionSelectionActivitySubComponentProvider orionSelectionActivitySubComponentProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionSelectionActivitySubComponentProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.purchase.individual.di.OrionSelectionActivitySubComponentProvider");
        orionSelectionActivitySubComponentProviderRequireActivity.getSelectionActivitySubComponent().getSelectATimeSubComponentBuilder().selectATimeModule(new OrionSelectATimeModule(this)).build().inject(this);
        final SnowballHeader snowballHeaderFindViewById = requireActivity().findViewById(R.id.toolbar);
        HyperionButton hyperionButton = getBinding().btnSelectTimeContinue;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "btnSelectTimeContinue");
        OrionSelectTimePaymentFailureScreenRefreshViewModel orionSelectTimePaymentFailureScreenRefreshViewModel = null;
        OrionSelectATimeNavData orionSelectATimeNavData = null;
        ViewExtensionsKt.setOnDebouncedClickListener$default(hyperionButton, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.select_time.d
            public final Object invoke() {
                return OrionSelectATimeFragment.onActivityCreated$lambda$0(this.a);
            }
        }, 1, (Object) null);
        initializeRecyclerView();
        getViewModel().getState().observe(getViewLifecycleOwner(), new OrionSelectATimeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.select_time.e
            public final Object invoke(Object obj) {
                return OrionSelectATimeFragment.onActivityCreated$lambda$1(snowballHeaderFindViewById, this, (OrionSelectATimeViewModel.UiState) obj);
            }
        }));
        if (this.isInitialLoad) {
            OrionSelectATimeViewModel viewModel = getViewModel();
            OrionSelectATimeNavData orionSelectATimeNavData2 = this.config;
            if (orionSelectATimeNavData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            } else {
                orionSelectATimeNavData = orionSelectATimeNavData2;
            }
            viewModel.initFlow(orionSelectATimeNavData);
            this.isInitialLoad = false;
            return;
        }
        OrionSelectTimePaymentFailureScreenRefreshViewModel orionSelectTimePaymentFailureScreenRefreshViewModel2 = this.paymentFailureViewModel;
        if (orionSelectTimePaymentFailureScreenRefreshViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentFailureViewModel");
            orionSelectTimePaymentFailureScreenRefreshViewModel2 = null;
        }
        if (!orionSelectTimePaymentFailureScreenRefreshViewModel2.getShouldRefresh()) {
            getViewModel().resumeFlow();
            return;
        }
        OrionSelectATimeViewModel viewModel2 = getViewModel();
        OrionSelectATimeNavData orionSelectATimeNavData3 = this.config;
        if (orionSelectATimeNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionSelectATimeNavData3 = null;
        }
        viewModel2.initFlow(orionSelectATimeNavData3);
        OrionSelectTimePaymentFailureScreenRefreshViewModel orionSelectTimePaymentFailureScreenRefreshViewModel3 = this.paymentFailureViewModel;
        if (orionSelectTimePaymentFailureScreenRefreshViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentFailureViewModel");
        } else {
            orionSelectTimePaymentFailureScreenRefreshViewModel = orionSelectTimePaymentFailureScreenRefreshViewModel3;
        }
        orionSelectTimePaymentFailureScreenRefreshViewModel.onPaymentFailureRefreshHandled();
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ui.ChangePartyActivityResultListener
    public void onChangePartyActivityResult(int resultCode, @Nullable Intent data) {
        Parcelable parcelable;
        if (resultCode == -1) {
            Parcelable parcelable2 = null;
            if (data != null) {
                if (Build.VERSION.SDK_INT >= 33) {
                    parcelable = (Parcelable) data.getParcelableExtra("changePartyActivityResultKey", OrionChangePartyActivityResult.class);
                } else {
                    Parcelable parcelableExtra = data.getParcelableExtra("changePartyActivityResultKey");
                    parcelable = (OrionChangePartyActivityResult) (parcelableExtra instanceof OrionChangePartyActivityResult ? parcelableExtra : null);
                }
                parcelable2 = (OrionChangePartyActivityResult) parcelable;
            }
            if (parcelable2 instanceof OrionChangePartyActivityResult.ChangeParty) {
                getViewModel().onPartyUpdated(((OrionChangePartyActivityResult.ChangeParty) parcelable2).getUpdatedGuests());
            } else {
                getCrashHelper$orion_ui_release().recordHandledException(new OrionChangePartyActivityResultException());
            }
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        TraceMachine.startTracing("OrionSelectATimeFragment");
        OrionSelectATimeNavData orionSelectATimeNavData = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionSelectATimeFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionSelectATimeFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(SELECT_TIME_CONFIG_KEY, OrionSelectATimeNavData.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(SELECT_TIME_CONFIG_KEY);
                parcelable = (OrionSelectATimeNavData) (parcelable2 instanceof OrionSelectATimeNavData ? parcelable2 : null);
            }
            orionSelectATimeNavData = (OrionSelectATimeNavData) parcelable;
        }
        if (orionSelectATimeNavData != null) {
            this.config = orionSelectATimeNavData;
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
            TraceMachine.enterMethod(this._nr_trace, "OrionSelectATimeFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionSelectATimeFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentOrionSelectATimeBinding.inflate(inflater, container, false);
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = getBinding().loaderOverlay;
        Intrinsics.checkNotNull(orionVistaLoaderOverlay);
        OrionVistaLoaderOverlay.configure$default(orionVistaLoaderOverlay, LOADER_TAG, Reflection.getOrCreateKotlinClass(OrionSelectATimeFragment.class).getSimpleName(), null, null, 12, null);
        this.loaderOverlay = orionVistaLoaderOverlay;
        ConstraintLayout constraintLayoutM129getRoot = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutM129getRoot, "getRoot(...)");
        TraceMachine.exitMethod();
        return constraintLayoutM129getRoot;
    }

    public void onDestroyView() {
        this.loaderOverlay = null;
        this._binding = null;
        super.onDestroyView();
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
        RecyclerView recyclerView = getBinding().selectATimeRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "selectATimeRecyclerView");
        this.recyclerView = recyclerView;
        this.paymentFailureViewModel = (OrionSelectTimePaymentFailureScreenRefreshViewModel) v1.e(requireActivity()).a(OrionSelectTimePaymentFailureScreenRefreshViewModel.class);
    }

    public final void setAccessibilityManager$orion_ui_release(@NotNull MAAccessibilityManager mAAccessibilityManager) {
        Intrinsics.checkNotNullParameter(mAAccessibilityManager, "<set-?>");
        this.accessibilityManager = mAAccessibilityManager;
    }

    public final void setAssetRendererFactory$orion_ui_release(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "<set-?>");
        this.assetRendererFactory = mAAssetTypeRendererFactory;
    }

    public final void setBannerFactory$orion_ui_release(@NotNull BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public final void setCrashHelper$orion_ui_release(@NotNull com.disney.wdpro.analytics.o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.crashHelper = oVar;
    }

    public final void setScreenConfig$orion_ui_release(@NotNull OrionSelectTimeScreenConfig orionSelectTimeScreenConfig) {
        Intrinsics.checkNotNullParameter(orionSelectTimeScreenConfig, "<set-?>");
        this.screenConfig = orionSelectTimeScreenConfig;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionSelectATimeViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
