package com.disney.wdpro.ma.detail.ui.detail.standard;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.common.MADetailConstants;
import com.disney.wdpro.ma.detail.ui.common.ParkDestinationSpecificHandler;
import com.disney.wdpro.ma.detail.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.detail.ui.databinding.FragmentPassDetailsBinding;
import com.disney.wdpro.ma.detail.ui.detail.adapter.MADetailsAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsAttractionInfoDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsExtendedShowScheduleDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsFacilityDescriptionDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsIconCtaWithDescriptionDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsShowtimesDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsSubtitleWithDescriptionDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsWhatsThisDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.accessibility_info.MADetailsAccessibilityOtherInfoDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.party.MADetailsPartyListDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.di.MADetailsActivitySubComponentProvider;
import com.disney.wdpro.ma.detail.ui.detail.di.MAParkPassDetailsFragmentModule;
import com.disney.wdpro.ma.detail.ui.detail.nav_outputs.MADetailNavigationOutputs;
import com.disney.wdpro.ma.detail.ui.errors.MADetailsErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.detail.ui.errors.MADetailsErrors;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.support.widget.SnowballHeader;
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
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 f2\u00020\u0001:\u0001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001b\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u001b\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006H\u0002¢\u0006\u0004\b\f\u0010\tJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u0016\u0010\u0017R(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R2\u0010@\u001a\u0012\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020>0<j\u0002`?8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010G\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010U\u001a\u00020T8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001b\u0010_\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0018\u0010a\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010e\u001a\u00020`8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bc\u0010d¨\u0006g"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "injectDependencies", "Lkotlin/Function1;", "", "onCancelClicked", "()Lkotlin/jvm/functions/Function1;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "onErrorBannerRetry", "onDeeplinkClicked", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$ma_detail_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$ma_detail_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "imageLoader", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "getImageLoader", "()Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "setImageLoader", "(Lcom/disney/wdpro/ma/support/images/MAImageLoader;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "peptasiaIconMapper", "Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "getPeptasiaIconMapper", "()Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "setPeptasiaIconMapper", "(Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;)V", "Lcom/disney/wdpro/ma/detail/ui/detail/nav_outputs/MADetailNavigationOutputs;", "navigationOutputs", "Lcom/disney/wdpro/ma/detail/ui/detail/nav_outputs/MADetailNavigationOutputs;", "getNavigationOutputs", "()Lcom/disney/wdpro/ma/detail/ui/detail/nav_outputs/MADetailNavigationOutputs;", "setNavigationOutputs", "(Lcom/disney/wdpro/ma/detail/ui/detail/nav_outputs/MADetailNavigationOutputs;)V", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrors;", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrorBannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "getBannerFactory$ma_detail_ui_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$ma_detail_ui_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/detail/ui/common/ParkDestinationSpecificHandler;", "parkDestinationSpecificHandler", "Lcom/disney/wdpro/ma/detail/ui/common/ParkDestinationSpecificHandler;", "getParkDestinationSpecificHandler", "()Lcom/disney/wdpro/ma/detail/ui/common/ParkDestinationSpecificHandler;", "setParkDestinationSpecificHandler", "(Lcom/disney/wdpro/ma/detail/ui/common/ParkDestinationSpecificHandler;)V", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getSnowballHeader", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "setSnowballHeader", "(Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsViewModel;", "viewModel", "Lcom/disney/wdpro/ma/detail/ui/databinding/FragmentPassDetailsBinding;", "_binding", "Lcom/disney/wdpro/ma/detail/ui/databinding/FragmentPassDetailsBinding;", "getBinding", "()Lcom/disney/wdpro/ma/detail/ui/databinding/FragmentPassDetailsBinding;", "binding", "Companion", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nMAStandardParkPassDetailsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAStandardParkPassDetailsFragment.kt\ncom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsFragment\n+ 2 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,191:1\n10#2,3:192\n13#2:196\n10#3:195\n*S KotlinDebug\n*F\n+ 1 MAStandardParkPassDetailsFragment.kt\ncom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsFragment\n*L\n76#1:192,3\n76#1:196\n76#1:195\n*E\n"})
public final class MAStandardParkPassDetailsFragment extends Fragment implements TraceFieldInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String KEY_ENTITLEMENT_ID = "KEY_ENTITLEMENT_ID";

    @Nullable
    private FragmentPassDetailsBinding _binding;
    public Trace _nr_trace;

    @Inject
    public BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource> bannerFactory;

    @Inject
    public o crashHelper;

    @Inject
    public MAImageLoader imageLoader;

    @Inject
    public MADetailNavigationOutputs navigationOutputs;

    @Inject
    public ParkDestinationSpecificHandler parkDestinationSpecificHandler;

    @Inject
    public MAPeptasiaHexToPeptasiaIconMapper peptasiaIconMapper;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;
    public SnowballHeader snowballHeader;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.detail.ui.detail.standard.b
        public final Object invoke() {
            return MAStandardParkPassDetailsFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<MAStandardParkPassDetailsViewModel> viewModelFactory;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsFragment$Companion;", "", "<init>", "()V", MAStandardParkPassDetailsFragment.KEY_ENTITLEMENT_ID, "", "newInstance", "Lcom/disney/wdpro/ma/detail/ui/detail/standard/MAStandardParkPassDetailsFragment;", "entitlementId", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MAStandardParkPassDetailsFragment newInstance(@NotNull String entitlementId) {
            Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
            MAStandardParkPassDetailsFragment mAStandardParkPassDetailsFragment = new MAStandardParkPassDetailsFragment();
            Bundle bundle = new Bundle();
            bundle.putString(MAStandardParkPassDetailsFragment.KEY_ENTITLEMENT_ID, entitlementId);
            mAStandardParkPassDetailsFragment.setArguments(bundle);
            return mAStandardParkPassDetailsFragment;
        }

        private Companion() {
        }
    }

    private final FragmentPassDetailsBinding getBinding() {
        FragmentPassDetailsBinding fragmentPassDetailsBinding = this._binding;
        Intrinsics.checkNotNull(fragmentPassDetailsBinding);
        return fragmentPassDetailsBinding;
    }

    private final MAStandardParkPassDetailsViewModel getViewModel() {
        return (MAStandardParkPassDetailsViewModel) this.viewModel.getValue();
    }

    private final void injectDependencies() {
        MADetailsActivitySubComponentProvider mADetailsActivitySubComponentProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(mADetailsActivitySubComponentProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.detail.ui.detail.di.MADetailsActivitySubComponentProvider");
        mADetailsActivitySubComponentProviderRequireActivity.getDetailsActivitySubComponent().getStandardDetailsFragmentSubComponentBuilder().detailFragmentModule(new MAParkPassDetailsFragmentModule(this)).build().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onActivityCreated$lambda$0(MAStandardParkPassDetailsFragment mAStandardParkPassDetailsFragment, MADetailsAdapter mADetailsAdapter, MAStandardParkPassDetailsViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        if (uiState instanceof MAStandardParkPassDetailsViewModel.UiState.Loading) {
            mAStandardParkPassDetailsFragment.getBinding().fullscreenLoader.setVisibility(0);
        } else if (uiState instanceof MAStandardParkPassDetailsViewModel.UiState.DetailsRetrieved) {
            mAStandardParkPassDetailsFragment.getBinding().fullscreenLoader.setVisibility(8);
            MAStandardParkPassDetailsViewModel.UiState.DetailsRetrieved detailsRetrieved = (MAStandardParkPassDetailsViewModel.UiState.DetailsRetrieved) uiState;
            mAStandardParkPassDetailsFragment.getSnowballHeader().setHeaderTitle(detailsRetrieved.getTitle());
            mAStandardParkPassDetailsFragment.getSnowballHeader().getHeaderViewTitle().setContentDescription(detailsRetrieved.getTitle());
            mADetailsAdapter.submitList(detailsRetrieved.getItems());
        } else if (uiState instanceof MAStandardParkPassDetailsViewModel.UiState.Error) {
            mAStandardParkPassDetailsFragment.getBinding().fullscreenLoader.setVisibility(8);
            BannerFactory.showBannerForMessageType$default(mAStandardParkPassDetailsFragment.getBannerFactory$ma_detail_ui_release(), MADetailsErrors.EntitlementsRetrievalFailure.INSTANCE, (Function1) null, 2, (Object) null);
        } else {
            if (!(uiState instanceof MAStandardParkPassDetailsViewModel.UiState.EntitlementInformationOutdated)) {
                throw new NoWhenBranchMatchedException();
            }
            mAStandardParkPassDetailsFragment.getBinding().fullscreenLoader.setVisibility(8);
            mAStandardParkPassDetailsFragment.getBannerFactory$ma_detail_ui_release().showBannerForMessageType(MADetailsErrors.EntitlementDataOutOfDateFailure.INSTANCE, mAStandardParkPassDetailsFragment.onErrorBannerRetry());
        }
        return Unit.INSTANCE;
    }

    private final Function1<String, Unit> onCancelClicked() {
        return new Function1() { // from class: com.disney.wdpro.ma.detail.ui.detail.standard.d
            public final Object invoke(Object obj) {
                return MAStandardParkPassDetailsFragment.onCancelClicked$lambda$0(this.a, (String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCancelClicked$lambda$0(MAStandardParkPassDetailsFragment mAStandardParkPassDetailsFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        mAStandardParkPassDetailsFragment.getViewModel().onCancelParkPass();
        mAStandardParkPassDetailsFragment.getNavigationOutputs().onCancel(mAStandardParkPassDetailsFragment.getViewModel().getEntitlementGuestDetailsList());
        return Unit.INSTANCE;
    }

    private final Function1<String, Unit> onDeeplinkClicked() {
        return new Function1() { // from class: com.disney.wdpro.ma.detail.ui.detail.standard.a
            public final Object invoke(Object obj) {
                return MAStandardParkPassDetailsFragment.onDeeplinkClicked$lambda$0(this.a, (String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDeeplinkClicked$lambda$0(MAStandardParkPassDetailsFragment mAStandardParkPassDetailsFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "deeplink");
        mAStandardParkPassDetailsFragment.getNavigationOutputs().onNavigateToDeeplink(str);
        return Unit.INSTANCE;
    }

    private final Function1<BannerAction, Unit> onErrorBannerRetry() {
        return new Function1() { // from class: com.disney.wdpro.ma.detail.ui.detail.standard.e
            public final Object invoke(Object obj) {
                return MAStandardParkPassDetailsFragment.onErrorBannerRetry$lambda$0(this.a, (BannerAction) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onErrorBannerRetry$lambda$0(MAStandardParkPassDetailsFragment mAStandardParkPassDetailsFragment, BannerAction bannerAction) {
        Intrinsics.checkNotNullParameter(bannerAction, "it");
        if (bannerAction instanceof BannerAction.Retry) {
            ScreenNavigationHelper screenNavigationHelperRequireActivity = mAStandardParkPassDetailsFragment.requireActivity();
            Intrinsics.checkNotNull(screenNavigationHelperRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.detail.ui.common.ScreenNavigationHelper");
            screenNavigationHelperRequireActivity.setResultAndFinishContainingActivity(MADetailConstants.MA_DETAIL_REFRESH_RESULT_CODE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MAStandardParkPassDetailsViewModel viewModel_delegate$lambda$0(MAStandardParkPassDetailsFragment mAStandardParkPassDetailsFragment) {
        return (MAStandardParkPassDetailsViewModel) v1.d(mAStandardParkPassDetailsFragment, mAStandardParkPassDetailsFragment.getViewModelFactory$ma_detail_ui_release()).a(MAStandardParkPassDetailsViewModel.class);
    }

    @NotNull
    public final BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource> getBannerFactory$ma_detail_ui_release() {
        BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource> bannerFactory = this.bannerFactory;
        if (bannerFactory != null) {
            return bannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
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
    public final MAImageLoader getImageLoader() {
        MAImageLoader mAImageLoader = this.imageLoader;
        if (mAImageLoader != null) {
            return mAImageLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageLoader");
        return null;
    }

    @NotNull
    public final MADetailNavigationOutputs getNavigationOutputs() {
        MADetailNavigationOutputs mADetailNavigationOutputs = this.navigationOutputs;
        if (mADetailNavigationOutputs != null) {
            return mADetailNavigationOutputs;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationOutputs");
        return null;
    }

    @NotNull
    public final ParkDestinationSpecificHandler getParkDestinationSpecificHandler() {
        ParkDestinationSpecificHandler parkDestinationSpecificHandler = this.parkDestinationSpecificHandler;
        if (parkDestinationSpecificHandler != null) {
            return parkDestinationSpecificHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkDestinationSpecificHandler");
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
    public final SnowballHeader getSnowballHeader() {
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            return snowballHeader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("snowballHeader");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<MAStandardParkPassDetailsViewModel> getViewModelFactory$ma_detail_ui_release() {
        MAViewModelFactory<MAStandardParkPassDetailsViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        injectDependencies();
        View viewFindViewById = requireActivity().findViewById(R.id.toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setSnowballHeader((SnowballHeader) viewFindViewById);
        getSnowballHeader().show();
        getSnowballHeader().setHeaderTitle("");
        getSnowballHeader().getHeaderViewTitle().setImportantForAccessibility(1);
        getSnowballHeader().focusTitleInAccessibilityMode();
        final MADetailsAdapter mADetailsAdapter = new MADetailsAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(700, new MADetailsPartyListDelegateAdapter(getRendererFactory(), getParkDestinationSpecificHandler().getDetailPartyAvatarConfig())), TuplesKt.to(701, new MADetailsAttractionInfoDelegateAdapter()), TuplesKt.to(702, new MADetailsIconCtaWithDescriptionDelegateAdapter(onCancelClicked())), TuplesKt.to(703, new MADetailsSubtitleWithDescriptionDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter()), TuplesKt.to(704, new MADetailsWhatsThisDelegateAdapter(getRendererFactory(), null, onDeeplinkClicked())), TuplesKt.to(705, new MADetailsAccessibilityOtherInfoDelegateAdapter(getImageLoader(), getPeptasiaIconMapper(), null, 4, null)), TuplesKt.to(706, new MADetailsFacilityDescriptionDelegateAdapter()), TuplesKt.to(709, new MADetailsShowtimesDelegateAdapter()), TuplesKt.to(710, new MADetailsExtendedShowScheduleDelegateAdapter())}));
        getBinding().rvDetails.setAdapter(mADetailsAdapter);
        getBinding().rvDetails.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        getViewModel().getState().observe(getViewLifecycleOwner(), new MAStandardParkPassDetailsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.detail.ui.detail.standard.c
            public final Object invoke(Object obj) {
                return MAStandardParkPassDetailsFragment.onActivityCreated$lambda$0(this.a, mADetailsAdapter, (MAStandardParkPassDetailsViewModel.UiState) obj);
            }
        }));
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(KEY_ENTITLEMENT_ID) : null;
        if (string != null) {
            getViewModel().getDetails(string);
        } else {
            getBannerFactory$ma_detail_ui_release().showBannerForMessageType(MADetailsErrors.EntitlementDataOutOfDateFailure.INSTANCE, onErrorBannerRetry());
            getCrashHelper().recordHandledException(new Exception("Entitlement id is null"));
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "MAStandardParkPassDetailsFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "MAStandardParkPassDetailsFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentPassDetailsBinding.inflate(inflater, container, false);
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

    public final void setBannerFactory$ma_detail_ui_release(@NotNull BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public final void setCrashHelper(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.crashHelper = oVar;
    }

    public final void setImageLoader(@NotNull MAImageLoader mAImageLoader) {
        Intrinsics.checkNotNullParameter(mAImageLoader, "<set-?>");
        this.imageLoader = mAImageLoader;
    }

    public final void setNavigationOutputs(@NotNull MADetailNavigationOutputs mADetailNavigationOutputs) {
        Intrinsics.checkNotNullParameter(mADetailNavigationOutputs, "<set-?>");
        this.navigationOutputs = mADetailNavigationOutputs;
    }

    public final void setParkDestinationSpecificHandler(@NotNull ParkDestinationSpecificHandler parkDestinationSpecificHandler) {
        Intrinsics.checkNotNullParameter(parkDestinationSpecificHandler, "<set-?>");
        this.parkDestinationSpecificHandler = parkDestinationSpecificHandler;
    }

    public final void setPeptasiaIconMapper(@NotNull MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper) {
        Intrinsics.checkNotNullParameter(mAPeptasiaHexToPeptasiaIconMapper, "<set-?>");
        this.peptasiaIconMapper = mAPeptasiaHexToPeptasiaIconMapper;
    }

    public final void setRendererFactory(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "<set-?>");
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    public final void setSnowballHeader(@NotNull SnowballHeader snowballHeader) {
        Intrinsics.checkNotNullParameter(snowballHeader, "<set-?>");
        this.snowballHeader = snowballHeader;
    }

    public final void setViewModelFactory$ma_detail_ui_release(@NotNull MAViewModelFactory<MAStandardParkPassDetailsViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
