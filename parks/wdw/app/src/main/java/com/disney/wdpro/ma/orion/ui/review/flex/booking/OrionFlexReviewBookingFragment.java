package com.disney.wdpro.ma.orion.ui.review.flex.booking;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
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
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.booking.flex.di.OrionFlexBookingActivitySubcomponentProvider;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.common.ui.ChangePartyActivityResultListener;
import com.disney.wdpro.ma.orion.ui.common.ui.OnCloseButtonClickListenerSetter;
import com.disney.wdpro.ma.orion.ui.common.ui.loader.OrionVistaLoaderOverlay;
import com.disney.wdpro.ma.orion.ui.databinding.FragmentOrionReviewSelectionBinding;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyActivityResult;
import com.disney.wdpro.ma.orion.ui.review.flex.booking.adapter.delegates.OrionFlexExperienceDetailsDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.review.flex.booking.config.OrionFlexReviewBookingNavData;
import com.disney.wdpro.ma.orion.ui.review.flex.booking.di.OrionFlexReviewBookingModule;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionErrorDialog;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAPartyMemberDelegateAdapter;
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
import com.disney.wdpro.ma.support.review_selection.config.MAReviewSelectionScreenConfig;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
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

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 n2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001nB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0006J\u0019\u0010\u0018\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u0018\u0010\fJ!\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R(\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R2\u0010C\u001a\u0012\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020A0?j\u0002`B8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u0018\u0010X\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u001b\u0010a\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u0016\u0010c\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010f\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010i\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010m\u001a\u00020W8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bk\u0010l¨\u0006o"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/ChangePartyActivityResultListener;", "Lbn/a;", "<init>", "()V", "", "initializeRecyclerView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onActivityCreated", "", "resultCode", "Landroid/content/Intent;", "data", "onChangePartyActivityResult", "(ILandroid/content/Intent;)V", "", "onBackPressed", "()Z", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime$orion_ui_release", "()Lcom/disney/wdpro/commons/x;", "setTime$orion_ui_release", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "assetRendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getAssetRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setAssetRendererFactory", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "screenNavigationHelper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "getScreenNavigationHelper", "()Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "setScreenNavigationHelper", "(Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)V", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "getBannerFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "Lcom/disney/wdpro/ma/support/review_selection/config/MAReviewSelectionScreenConfig;", "screenConfig", "Lcom/disney/wdpro/ma/support/review_selection/config/MAReviewSelectionScreenConfig;", "getScreenConfig", "()Lcom/disney/wdpro/ma/support/review_selection/config/MAReviewSelectionScreenConfig;", "setScreenConfig", "(Lcom/disney/wdpro/ma/support/review_selection/config/MAReviewSelectionScreenConfig;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper$orion_ui_release", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper$orion_ui_release", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionReviewSelectionBinding;", "_binding", "Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionReviewSelectionBinding;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "loaderOverlay", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingViewModel;", "viewModel", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/config/OrionFlexReviewBookingNavData;", "config", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/config/OrionFlexReviewBookingNavData;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerContainer", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/MAReviewSelectionAdapter;", "adapter", "Lcom/disney/wdpro/ma/support/review_selection/adapter/MAReviewSelectionAdapter;", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionReviewSelectionBinding;", "binding", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionFlexReviewBookingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexReviewBookingFragment.kt\ncom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingFragment\n+ 2 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,295:1\n9#2,4:296\n10#3,3:300\n13#3:304\n10#4:303\n*S KotlinDebug\n*F\n+ 1 OrionFlexReviewBookingFragment.kt\ncom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingFragment\n*L\n261#1:296,4\n96#1:300,3\n96#1:304\n96#1:303\n*E\n"})
public final class OrionFlexReviewBookingFragment extends Fragment implements MACoreCollectionExtensions, ChangePartyActivityResultListener, bn.a, TraceFieldInterface {

    @NotNull
    private static final String LOADER_TAG = "OrionFlexReviewBookingLoader";

    @NotNull
    private static final String REVIEW_BOOKING_CONFIG_KEY = "reviewBookingConfigKey";

    @Nullable
    private FragmentOrionReviewSelectionBinding _binding;
    public Trace _nr_trace;
    private MAReviewSelectionAdapter adapter;

    @Inject
    public MAAssetTypeRendererFactory assetRendererFactory;

    @Inject
    public BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory;
    private OrionFlexReviewBookingNavData config;

    @Inject
    public com.disney.wdpro.analytics.o crashHelper;

    @Nullable
    private OrionVistaLoaderOverlay loaderOverlay;
    private RecyclerView recyclerContainer;

    @Inject
    public MAReviewSelectionScreenConfig screenConfig;

    @Inject
    public ScreenNavigationHelper screenNavigationHelper;

    @Inject
    public x time;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.flex.booking.a
        public final Object invoke() {
            return OrionFlexReviewBookingFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionFlexReviewBookingViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingFragment$Companion;", "", "<init>", "()V", "LOADER_TAG", "", "newInstance", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/OrionFlexReviewBookingFragment;", "config", "Lcom/disney/wdpro/ma/orion/ui/review/flex/booking/config/OrionFlexReviewBookingNavData;", "REVIEW_BOOKING_CONFIG_KEY", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final OrionFlexReviewBookingFragment newInstance(@NotNull OrionFlexReviewBookingNavData config) {
            Intrinsics.checkNotNullParameter(config, "config");
            OrionFlexReviewBookingFragment orionFlexReviewBookingFragment = new OrionFlexReviewBookingFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionFlexReviewBookingFragment.REVIEW_BOOKING_CONFIG_KEY, config);
            orionFlexReviewBookingFragment.setArguments(bundle);
            return orionFlexReviewBookingFragment;
        }

        private Companion() {
        }
    }

    private final FragmentOrionReviewSelectionBinding getBinding() {
        FragmentOrionReviewSelectionBinding fragmentOrionReviewSelectionBinding = this._binding;
        Intrinsics.checkNotNull(fragmentOrionReviewSelectionBinding);
        return fragmentOrionReviewSelectionBinding;
    }

    private final OrionFlexReviewBookingViewModel getViewModel() {
        return (OrionFlexReviewBookingViewModel) this.viewModel.getValue();
    }

    private final void initializeRecyclerView() {
        RecyclerView recyclerView = null;
        this.adapter = new MAReviewSelectionAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(OrionFlexExperienceDetailsDelegateAdapter.INSTANCE.getVIEW_TYPE()), new OrionFlexExperienceDetailsDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAReviewDateDelegateAdapter.Companion.getVIEW_TYPE()), new MAReviewDateDelegateAdapter()), TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null)), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAYourPartyDelegateAdapter.Companion.getVIEW_TYPE()), new MAYourPartyDelegateAdapter(getAssetRendererFactory(), getScreenConfig().getUsesAdmissionTypeIcons())), TuplesKt.to(Integer.valueOf(MAPartyMemberDelegateAdapter.Companion.getVIEW_TYPE()), new MAPartyMemberDelegateAdapter((MAPartyMemberDelegateAdapter.Listener) null, getAssetRendererFactory())), TuplesKt.to(Integer.valueOf(MAReviewSelectionPlansListDelegateAdapter.Companion.getVIEW_TYPE()), new MAReviewSelectionPlansListDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAUnableToDisplayDelegateAdapter.Companion.getVIEW_TYPE()), new MAUnableToDisplayDelegateAdapter(getAssetRendererFactory())), TuplesKt.to(Integer.valueOf(MAWarningDelegateAdapter.Companion.getVIEW_TYPE()), new MAWarningDelegateAdapter(getAssetRendererFactory()))}));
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
    public static final OrionFlexReviewBookingFragment newInstance(@NotNull OrionFlexReviewBookingNavData orionFlexReviewBookingNavData) {
        return INSTANCE.newInstance(orionFlexReviewBookingNavData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$0(OrionFlexReviewBookingFragment orionFlexReviewBookingFragment) {
        orionFlexReviewBookingFragment.getViewModel().onContinueCtaClicked();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onActivityCreated$lambda$1(final SnowballHeader snowballHeader, final OrionFlexReviewBookingFragment orionFlexReviewBookingFragment, final OrionFlexReviewBookingViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        if (uiState instanceof OrionFlexReviewBookingViewModel.UiState.ScreenContentRetrieved) {
            if (snowballHeader != null) {
                snowballHeader.setHeaderTitle(((OrionFlexReviewBookingViewModel.UiState.ScreenContentRetrieved) uiState).getTitle().getText());
            }
            orionFlexReviewBookingFragment.getBinding().btnContinue.setVisibility(8);
            OrionFlexReviewBookingViewModel.UiState.ScreenContentRetrieved screenContentRetrieved = (OrionFlexReviewBookingViewModel.UiState.ScreenContentRetrieved) uiState;
            orionFlexReviewBookingFragment.getBinding().btnContinue.setText(screenContentRetrieved.getCta().getText());
            orionFlexReviewBookingFragment.getBinding().btnContinue.setContentDescription(screenContentRetrieved.getCta().getAccessibilityText());
            return;
        }
        r rVar = null;
        if (uiState instanceof OrionFlexReviewBookingViewModel.UiState.UnableToDisplay) {
            r rVar2 = orionFlexReviewBookingFragment.adapter;
            if (rVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                rVar = rVar2;
            }
            OrionFlexReviewBookingViewModel.UiState.UnableToDisplay unableToDisplay = (OrionFlexReviewBookingViewModel.UiState.UnableToDisplay) uiState;
            rVar.submitList(unableToDisplay.getItems(), new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.review.flex.booking.e
                @Override // java.lang.Runnable
                public final void run() {
                    OrionFlexReviewBookingFragment.onActivityCreated$lambda$1$0(this.a);
                }
            });
            orionFlexReviewBookingFragment.getBannerFactory$orion_ui_release().showBannerForMessageType(unableToDisplay.getErrorType(), unableToDisplay.getThrowable(), unableToDisplay.getBannerActionListener());
            return;
        }
        if (uiState instanceof OrionFlexReviewBookingViewModel.UiState.OfferFound) {
            r rVar3 = orionFlexReviewBookingFragment.adapter;
            if (rVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                rVar = rVar3;
            }
            rVar.submitList(((OrionFlexReviewBookingViewModel.UiState.OfferFound) uiState).getItems(), new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.review.flex.booking.f
                @Override // java.lang.Runnable
                public final void run() {
                    OrionFlexReviewBookingFragment.onActivityCreated$lambda$1$1(this.a);
                }
            });
            return;
        }
        if (uiState instanceof OrionFlexReviewBookingViewModel.UiState.AllGuestsIneligible) {
            r rVar4 = orionFlexReviewBookingFragment.adapter;
            if (rVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                rVar = rVar4;
            }
            rVar.submitList(((OrionFlexReviewBookingViewModel.UiState.AllGuestsIneligible) uiState).getItems(), new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.review.flex.booking.g
                @Override // java.lang.Runnable
                public final void run() {
                    OrionFlexReviewBookingFragment.onActivityCreated$lambda$1$2(this.a);
                }
            });
            return;
        }
        if (uiState instanceof OrionFlexReviewBookingViewModel.UiState.PlanStateUpdated) {
            r rVar5 = orionFlexReviewBookingFragment.adapter;
            if (rVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                rVar = rVar5;
            }
            rVar.submitList(((OrionFlexReviewBookingViewModel.UiState.PlanStateUpdated) uiState).getItems());
            return;
        }
        if (uiState instanceof OrionFlexReviewBookingViewModel.UiState.OfferNotAvailable) {
            r rVar6 = orionFlexReviewBookingFragment.adapter;
            if (rVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                rVar = rVar6;
            }
            rVar.submitList(((OrionFlexReviewBookingViewModel.UiState.OfferNotAvailable) uiState).getItems(), new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.review.flex.booking.h
                @Override // java.lang.Runnable
                public final void run() {
                    OrionFlexReviewBookingFragment.onActivityCreated$lambda$1$3(snowballHeader, uiState, orionFlexReviewBookingFragment);
                }
            });
            return;
        }
        if (uiState instanceof OrionFlexReviewBookingViewModel.UiState.NavigateToConfirmation) {
            OrionVistaLoaderOverlay orionVistaLoaderOverlay = orionFlexReviewBookingFragment.loaderOverlay;
            if (orionVistaLoaderOverlay != null) {
                OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
                return;
            }
            return;
        }
        if (uiState instanceof OrionFlexReviewBookingViewModel.UiState.Loading) {
            OrionVistaLoaderOverlay orionVistaLoaderOverlay2 = orionFlexReviewBookingFragment.loaderOverlay;
            if (orionVistaLoaderOverlay2 != null) {
                OrionVistaLoaderOverlay.show$default(orionVistaLoaderOverlay2, null, null, null, true, 7, null);
                return;
            }
            return;
        }
        if (uiState instanceof OrionFlexReviewBookingViewModel.UiState.Error) {
            OrionVistaLoaderOverlay orionVistaLoaderOverlay3 = orionFlexReviewBookingFragment.loaderOverlay;
            if (orionVistaLoaderOverlay3 != null) {
                OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay3, false, 1, null);
            }
            OrionFlexReviewBookingViewModel.UiState.Error error = (OrionFlexReviewBookingViewModel.UiState.Error) uiState;
            orionFlexReviewBookingFragment.getBannerFactory$orion_ui_release().showBannerForMessageType(error.getErrorType(), error.getThrowable(), error.getBannerActionListener());
            return;
        }
        if (!(uiState instanceof OrionFlexReviewBookingViewModel.UiState.ShowErrorDialog)) {
            if (!Intrinsics.areEqual(uiState, OrionFlexReviewBookingViewModel.UiState.BannerDismissal.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            Banner.dismissCurrentBanner();
        } else {
            OrionVistaLoaderOverlay orionVistaLoaderOverlay4 = orionFlexReviewBookingFragment.loaderOverlay;
            if (orionVistaLoaderOverlay4 != null) {
                OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay4, false, 1, null);
            }
            OrionReviewSelectionErrorDialog orionReviewSelectionErrorDialog = new OrionReviewSelectionErrorDialog(((OrionFlexReviewBookingViewModel.UiState.ShowErrorDialog) uiState).getDialogContent(), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.flex.booking.i
                public final Object invoke() {
                    return OrionFlexReviewBookingFragment.onActivityCreated$lambda$1$4(uiState, orionFlexReviewBookingFragment);
                }
            });
            orionReviewSelectionErrorDialog.setCancelable(false);
            orionReviewSelectionErrorDialog.show(orionFlexReviewBookingFragment.requireActivity().getSupportFragmentManager(), "tag");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1$0(OrionFlexReviewBookingFragment orionFlexReviewBookingFragment) {
        orionFlexReviewBookingFragment.getBinding().btnContinue.setVisibility(8);
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = orionFlexReviewBookingFragment.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1$1(OrionFlexReviewBookingFragment orionFlexReviewBookingFragment) {
        orionFlexReviewBookingFragment.getBinding().btnContinue.setVisibility(0);
        orionFlexReviewBookingFragment.getBinding().btnContinue.setEnabled(true);
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = orionFlexReviewBookingFragment.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1$2(OrionFlexReviewBookingFragment orionFlexReviewBookingFragment) {
        orionFlexReviewBookingFragment.getBinding().btnContinue.setVisibility(0);
        orionFlexReviewBookingFragment.getBinding().btnContinue.setEnabled(false);
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = orionFlexReviewBookingFragment.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1$3(SnowballHeader snowballHeader, OrionFlexReviewBookingViewModel.UiState uiState, OrionFlexReviewBookingFragment orionFlexReviewBookingFragment) {
        if (snowballHeader != null) {
            snowballHeader.setHeaderTitle(((OrionFlexReviewBookingViewModel.UiState.OfferNotAvailable) uiState).getTitle().getText());
        }
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = orionFlexReviewBookingFragment.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
        }
        orionFlexReviewBookingFragment.getBinding().btnContinue.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$1$4(OrionFlexReviewBookingViewModel.UiState uiState, OrionFlexReviewBookingFragment orionFlexReviewBookingFragment) {
        ((OrionFlexReviewBookingViewModel.UiState.ShowErrorDialog) uiState).getButtonAction().invoke();
        orionFlexReviewBookingFragment.requireActivity().finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$2(OrionFlexReviewBookingFragment orionFlexReviewBookingFragment) {
        orionFlexReviewBookingFragment.getViewModel().deleteOffer();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionFlexReviewBookingViewModel viewModel_delegate$lambda$0(OrionFlexReviewBookingFragment orionFlexReviewBookingFragment) {
        return (OrionFlexReviewBookingViewModel) v1.d(orionFlexReviewBookingFragment, orionFlexReviewBookingFragment.getViewModelFactory$orion_ui_release()).a(OrionFlexReviewBookingViewModel.class);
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
    public final com.disney.wdpro.analytics.o getCrashHelper$orion_ui_release() {
        com.disney.wdpro.analytics.o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @NotNull
    public final MAReviewSelectionScreenConfig getScreenConfig() {
        MAReviewSelectionScreenConfig mAReviewSelectionScreenConfig = this.screenConfig;
        if (mAReviewSelectionScreenConfig != null) {
            return mAReviewSelectionScreenConfig;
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
    public final MAViewModelFactory<OrionFlexReviewBookingViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionFlexReviewBookingViewModel> mAViewModelFactory = this.viewModelFactory;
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
        orionFlexBookingActivitySubcomponentProviderRequireActivity.getFlexBookingActivitySubcomponent().getFlexReviewBookingSubComponentBuilder().reviewBookingModule(new OrionFlexReviewBookingModule(this)).build().inject(this);
        final SnowballHeader snowballHeaderFindViewById = requireActivity().findViewById(R.id.toolbar);
        HyperionButton hyperionButton = getBinding().btnContinue;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "btnContinue");
        OrionFlexReviewBookingNavData orionFlexReviewBookingNavData = null;
        ViewExtensionsKt.setOnDebouncedClickListener$default(hyperionButton, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.flex.booking.b
            public final Object invoke() {
                return OrionFlexReviewBookingFragment.onActivityCreated$lambda$0(this.a);
            }
        }, 1, (Object) null);
        initializeRecyclerView();
        getViewModel().getState().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.ma.orion.ui.review.flex.booking.c
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                OrionFlexReviewBookingFragment.onActivityCreated$lambda$1(snowballHeaderFindViewById, this, (OrionFlexReviewBookingViewModel.UiState) obj);
            }
        });
        OrionFlexReviewBookingViewModel viewModel = getViewModel();
        OrionFlexReviewBookingNavData orionFlexReviewBookingNavData2 = this.config;
        if (orionFlexReviewBookingNavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionFlexReviewBookingNavData2 = null;
        }
        Set<OrionGuestModel> eligibleParty = orionFlexReviewBookingNavData2.getEligibleParty();
        OrionFlexReviewBookingNavData orionFlexReviewBookingNavData3 = this.config;
        if (orionFlexReviewBookingNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionFlexReviewBookingNavData3 = null;
        }
        Set<OrionGuestModel> ineligibleParty = orionFlexReviewBookingNavData3.getIneligibleParty();
        OrionFlexReviewBookingNavData orionFlexReviewBookingNavData4 = this.config;
        if (orionFlexReviewBookingNavData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionFlexReviewBookingNavData4 = null;
        }
        String activeGuestId = orionFlexReviewBookingNavData4.getActiveGuestId();
        OrionFlexReviewBookingNavData orionFlexReviewBookingNavData5 = this.config;
        if (orionFlexReviewBookingNavData5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionFlexReviewBookingNavData5 = null;
        }
        OrionFacilityInfo facilityInfo = orionFlexReviewBookingNavData5.getFacilityInfo();
        OrionFlexReviewBookingNavData orionFlexReviewBookingNavData6 = this.config;
        if (orionFlexReviewBookingNavData6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionFlexReviewBookingNavData6 = null;
        }
        LocalTime availTime = orionFlexReviewBookingNavData6.getAvailTime();
        OrionFlexReviewBookingNavData orionFlexReviewBookingNavData7 = this.config;
        if (orionFlexReviewBookingNavData7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionFlexReviewBookingNavData7 = null;
        }
        OrionProductType productType = orionFlexReviewBookingNavData7.getProductType();
        OrionFlexReviewBookingNavData orionFlexReviewBookingNavData8 = this.config;
        if (orionFlexReviewBookingNavData8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionFlexReviewBookingNavData8 = null;
        }
        String parkId = orionFlexReviewBookingNavData8.getParkId();
        OrionFlexReviewBookingNavData orionFlexReviewBookingNavData9 = this.config;
        if (orionFlexReviewBookingNavData9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionFlexReviewBookingNavData9 = null;
        }
        String parkName = orionFlexReviewBookingNavData9.getParkName();
        OrionFlexReviewBookingNavData orionFlexReviewBookingNavData10 = this.config;
        if (orionFlexReviewBookingNavData10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionFlexReviewBookingNavData10 = null;
        }
        String originalAttractionName = orionFlexReviewBookingNavData10.getOriginalAttractionName();
        OrionFlexReviewBookingNavData orionFlexReviewBookingNavData11 = this.config;
        if (orionFlexReviewBookingNavData11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionFlexReviewBookingNavData11 = null;
        }
        String completionDeeplink = orionFlexReviewBookingNavData11.getCompletionDeeplink();
        OrionFlexReviewBookingNavData orionFlexReviewBookingNavData12 = this.config;
        if (orionFlexReviewBookingNavData12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionFlexReviewBookingNavData12 = null;
        }
        String geniePlusCompletionDeepLink = orionFlexReviewBookingNavData12.getGeniePlusCompletionDeepLink();
        boolean usesAdmissionTypeIcons = getScreenConfig().getUsesAdmissionTypeIcons();
        OrionFlexReviewBookingNavData orionFlexReviewBookingNavData13 = this.config;
        if (orionFlexReviewBookingNavData13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        } else {
            orionFlexReviewBookingNavData = orionFlexReviewBookingNavData13;
        }
        viewModel.initFlow(eligibleParty, ineligibleParty, activeGuestId, facilityInfo, availTime, productType, parkId, parkName, originalAttractionName, completionDeeplink, geniePlusCompletionDeepLink, usesAdmissionTypeIcons, orionFlexReviewBookingNavData.isOnboarded());
        OnCloseButtonClickListenerSetter onCloseButtonClickListenerSetterRequireActivity = requireActivity();
        Intrinsics.checkNotNull(onCloseButtonClickListenerSetterRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.common.ui.OnCloseButtonClickListenerSetter");
        onCloseButtonClickListenerSetterRequireActivity.setOnCloseButtonClickListener(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.flex.booking.d
            public final Object invoke() {
                return OrionFlexReviewBookingFragment.onActivityCreated$lambda$2(this.a);
            }
        });
    }

    public boolean onBackPressed() {
        getViewModel().deleteOffer();
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.common.ui.ChangePartyActivityResultListener
    public void onChangePartyActivityResult(int resultCode, @Nullable Intent data) throws NoWhenBranchMatchedException {
        Parcelable parcelable;
        if (resultCode == -1) {
            getViewModel().deleteOffer();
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
                if (parcelable2 != null) {
                    throw new NoWhenBranchMatchedException();
                }
                getCrashHelper$orion_ui_release().recordHandledException(new IllegalStateException("onChangePartyActivityResult processed null resultData"));
            }
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("OrionFlexReviewBookingFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionFlexReviewBookingFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionFlexReviewBookingFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        OrionFlexReviewBookingNavData orionFlexReviewBookingNavData = arguments != null ? (OrionFlexReviewBookingNavData) arguments.getParcelable(REVIEW_BOOKING_CONFIG_KEY) : null;
        if (orionFlexReviewBookingNavData != null) {
            this.config = orionFlexReviewBookingNavData;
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
            TraceMachine.enterMethod(this._nr_trace, "OrionFlexReviewBookingFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionFlexReviewBookingFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentOrionReviewSelectionBinding.inflate(inflater, container, false);
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = getBinding().loaderOverlay;
        Intrinsics.checkNotNull(orionVistaLoaderOverlay);
        OrionVistaLoaderOverlay.configure$default(orionVistaLoaderOverlay, LOADER_TAG, Reflection.getOrCreateKotlinClass(OrionFlexReviewBookingFragment.class).getSimpleName(), null, null, 12, null);
        this.loaderOverlay = orionVistaLoaderOverlay;
        ConstraintLayout constraintLayoutM127getRoot = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutM127getRoot, "getRoot(...)");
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
        RecyclerView recyclerView = getBinding().reviewDetailsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "reviewDetailsRecyclerView");
        this.recyclerContainer = recyclerView;
    }

    public final void setAssetRendererFactory(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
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

    public final void setScreenConfig(@NotNull MAReviewSelectionScreenConfig mAReviewSelectionScreenConfig) {
        Intrinsics.checkNotNullParameter(mAReviewSelectionScreenConfig, "<set-?>");
        this.screenConfig = mAReviewSelectionScreenConfig;
    }

    public final void setScreenNavigationHelper(@NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "<set-?>");
        this.screenNavigationHelper = screenNavigationHelper;
    }

    public final void setTime$orion_ui_release(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionFlexReviewBookingViewModel> mAViewModelFactory) {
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
