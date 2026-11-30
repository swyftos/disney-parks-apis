package com.disney.wdpro.ma.detail.ui.detail.nonstandard;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementParkModel;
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
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsTwoCtasWithDescriptionDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsWhatsThisDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.accessibility_info.MADetailsAccessibilityOtherInfoDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.party.MADetailsPartyListDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.di.MADetailsActivitySubComponentProvider;
import com.disney.wdpro.ma.detail.ui.detail.di.MANonStandardDetailsFragmentModule;
import com.disney.wdpro.ma.detail.ui.detail.nav_outputs.MADetailNavigationOutputs;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.navigation.MAEntitlementCancelScreenNavigator;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.navigation.MARedeemScreenNavigator;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.map.MADetailMapFragment;
import com.disney.wdpro.ma.detail.ui.errors.MADetailsErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.detail.ui.errors.MADetailsErrors;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHyperionButtonDelegateAdapter;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.List;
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
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 y2\u00020\u0001:\u0001yB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010_\u001a\u00020`H\u0002J&\u0010a\u001a\u0004\u0018\u00010b2\u0006\u0010c\u001a\u00020d2\b\u0010e\u001a\u0004\u0018\u00010f2\b\u0010g\u001a\u0004\u0018\u00010hH\u0016J\u0012\u0010i\u001a\u00020`2\b\u0010g\u001a\u0004\u0018\u00010hH\u0017J\b\u0010j\u001a\u00020`H\u0002J\u000e\u0010k\u001a\b\u0012\u0004\u0012\u00020`0lH\u0002J\b\u0010m\u001a\u00020`H\u0002J\b\u0010n\u001a\u00020`H\u0002J\u0014\u0010o\u001a\u000e\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020`0pH\u0002J\b\u0010q\u001a\u00020`H\u0002J\b\u0010r\u001a\u00020`H\u0002J\b\u0010s\u001a\u00020`H\u0002J\b\u0010t\u001a\u00020`H\u0002J\u0014\u0010u\u001a\u000e\u0012\u0004\u0012\u00020v\u0012\u0004\u0012\u00020`0pH\u0002J\u000e\u0010w\u001a\b\u0012\u0004\u0012\u00020`0lH\u0002J\u0014\u0010x\u001a\u000e\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020`0pH\u0002R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR.\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001ej\u0002`!8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010&\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010,\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001e\u00102\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001e\u00108\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001e\u0010>\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0010\u0010D\u001a\u0004\u0018\u00010EX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010F\u001a\u00020E8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u001a\u0010I\u001a\u00020JX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u000e\u0010O\u001a\u00020PX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010Q\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bR\u0010SR\u000e\u0010V\u001a\u00020WX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010X\u001a\u0004\u0018\u00010YX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010Z\u001a\n\u0012\u0004\u0012\u00020\\\u0018\u00010[X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010]\u001a\u0004\u0018\u00010YX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010^\u001a\u0004\u0018\u00010YX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006z"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel;", "getViewModelFactory$ma_detail_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$ma_detail_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "imageLoader", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "getImageLoader", "()Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "setImageLoader", "(Lcom/disney/wdpro/ma/support/images/MAImageLoader;)V", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "peptasiaIconMapper", "Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "getPeptasiaIconMapper", "()Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "setPeptasiaIconMapper", "(Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;)V", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrors;", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrorBannerFactory;", "getBannerFactory$ma_detail_ui_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$ma_detail_ui_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "navigationOutputs", "Lcom/disney/wdpro/ma/detail/ui/detail/nav_outputs/MADetailNavigationOutputs;", "getNavigationOutputs", "()Lcom/disney/wdpro/ma/detail/ui/detail/nav_outputs/MADetailNavigationOutputs;", "setNavigationOutputs", "(Lcom/disney/wdpro/ma/detail/ui/detail/nav_outputs/MADetailNavigationOutputs;)V", "screenNavigationHelper", "Lcom/disney/wdpro/ma/detail/ui/common/ScreenNavigationHelper;", "getScreenNavigationHelper", "()Lcom/disney/wdpro/ma/detail/ui/common/ScreenNavigationHelper;", "setScreenNavigationHelper", "(Lcom/disney/wdpro/ma/detail/ui/common/ScreenNavigationHelper;)V", "parkDestinationSpecificHandler", "Lcom/disney/wdpro/ma/detail/ui/common/ParkDestinationSpecificHandler;", "getParkDestinationSpecificHandler", "()Lcom/disney/wdpro/ma/detail/ui/common/ParkDestinationSpecificHandler;", "setParkDestinationSpecificHandler", "(Lcom/disney/wdpro/ma/detail/ui/common/ParkDestinationSpecificHandler;)V", "cancelScreenNavigator", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/navigation/MAEntitlementCancelScreenNavigator;", "getCancelScreenNavigator", "()Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/navigation/MAEntitlementCancelScreenNavigator;", "setCancelScreenNavigator", "(Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/navigation/MAEntitlementCancelScreenNavigator;)V", "redeemScreenNavigator", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/navigation/MARedeemScreenNavigator;", "getRedeemScreenNavigator", "()Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/navigation/MARedeemScreenNavigator;", "setRedeemScreenNavigator", "(Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/navigation/MARedeemScreenNavigator;)V", "_binding", "Lcom/disney/wdpro/ma/detail/ui/databinding/FragmentPassDetailsBinding;", "binding", "getBinding", "()Lcom/disney/wdpro/ma/detail/ui/databinding/FragmentPassDetailsBinding;", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getSnowballHeader", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "setSnowballHeader", "(Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "adapter", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/MADetailsAdapter;", "viewModel", "getViewModel", "()Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "navigatedToSecondaryScreen", "", "getDirectionsFacilityId", "", "entitlementParks", "", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementParkModel;", "entitlementId", "entitlementCancelCompletionDeeplink", "injectDependencies", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityCreated", "initFlow", "onAccessibilityCtaClicked", "Lkotlin/Function0;", "onMapCtaClicked", "onCancelCtaClicked", "onCtaClicked", "Lkotlin/Function1;", "handleNavigationalCtaClick", "onRedeemCtaClicked", "onFindOnMapClicked", "onGetDirectionsClicked", "onErrorBannerRetry", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "onWhatsThisCtaClicked", "onDeeplinkClicked", "Companion", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nMANonStandardPassDetailsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MANonStandardPassDetailsFragment.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,295:1\n1#2:296\n10#3,3:297\n13#3:301\n10#4:300\n*S KotlinDebug\n*F\n+ 1 MANonStandardPassDetailsFragment.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsFragment\n*L\n91#1:297,3\n91#1:301\n91#1:300\n*E\n"})
public final class MANonStandardPassDetailsFragment extends Fragment implements TraceFieldInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String KEY_COMPLETION_DEEPLINK = "KEY_COMPLETION_DEEPLINK";

    @NotNull
    private static final String KEY_ENTITLEMENT_ID = "KEY_ENTITLEMENT_ID";

    @Nullable
    private FragmentPassDetailsBinding _binding;
    public Trace _nr_trace;
    private MADetailsAdapter adapter;

    @Inject
    public BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource> bannerFactory;

    @Inject
    public MAEntitlementCancelScreenNavigator cancelScreenNavigator;

    @Nullable
    private String entitlementCancelCompletionDeeplink;

    @Nullable
    private String entitlementId;

    @Nullable
    private List<EntitlementParkModel> entitlementParks;

    @Nullable
    private String getDirectionsFacilityId;

    @Inject
    public MAImageLoader imageLoader;
    private boolean navigatedToSecondaryScreen;

    @Inject
    public MADetailNavigationOutputs navigationOutputs;

    @Inject
    public ParkDestinationSpecificHandler parkDestinationSpecificHandler;

    @Inject
    public MAPeptasiaHexToPeptasiaIconMapper peptasiaIconMapper;

    @Inject
    public MARedeemScreenNavigator redeemScreenNavigator;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;

    @Inject
    public ScreenNavigationHelper screenNavigationHelper;
    public SnowballHeader snowballHeader;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.i
        public final Object invoke() {
            return MANonStandardPassDetailsFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<MANonStandardPassDetailsViewModel> viewModelFactory;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsFragment$Companion;", "", "<init>", "()V", MANonStandardPassDetailsFragment.KEY_ENTITLEMENT_ID, "", MANonStandardPassDetailsFragment.KEY_COMPLETION_DEEPLINK, "newInstance", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsFragment;", "entitlementId", "completionDeeplink", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ MANonStandardPassDetailsFragment newInstance$default(Companion companion, String str, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            return companion.newInstance(str, str2);
        }

        @NotNull
        public final MANonStandardPassDetailsFragment newInstance(@NotNull String entitlementId, @Nullable String completionDeeplink) {
            Intrinsics.checkNotNullParameter(entitlementId, "entitlementId");
            MANonStandardPassDetailsFragment mANonStandardPassDetailsFragment = new MANonStandardPassDetailsFragment();
            Bundle bundle = new Bundle();
            bundle.putString(MANonStandardPassDetailsFragment.KEY_ENTITLEMENT_ID, entitlementId);
            if (completionDeeplink != null && completionDeeplink.length() != 0) {
                bundle.putString(MANonStandardPassDetailsFragment.KEY_COMPLETION_DEEPLINK, completionDeeplink);
            }
            mANonStandardPassDetailsFragment.setArguments(bundle);
            return mANonStandardPassDetailsFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.detail.ui.detail.nonstandard.MANonStandardPassDetailsFragment$initFlow$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass1(Object obj) {
            super(0, obj, MANonStandardPassDetailsFragment.class, "onMapCtaClicked", "onMapCtaClicked()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m111invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m111invoke() {
            ((MANonStandardPassDetailsFragment) ((CallableReference) this).receiver).onMapCtaClicked();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.detail.ui.detail.nonstandard.MANonStandardPassDetailsFragment$initFlow$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass2(Object obj) {
            super(0, obj, MANonStandardPassDetailsFragment.class, "onCancelCtaClicked", "onCancelCtaClicked()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m112invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m112invoke() {
            ((MANonStandardPassDetailsFragment) ((CallableReference) this).receiver).onCancelCtaClicked();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.detail.ui.detail.nonstandard.MANonStandardPassDetailsFragment$initFlow$3, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass3(Object obj) {
            super(0, obj, MANonStandardPassDetailsFragment.class, "onRedeemCtaClicked", "onRedeemCtaClicked()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m113invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m113invoke() {
            ((MANonStandardPassDetailsFragment) ((CallableReference) this).receiver).onRedeemCtaClicked();
        }
    }

    private final FragmentPassDetailsBinding getBinding() {
        FragmentPassDetailsBinding fragmentPassDetailsBinding = this._binding;
        Intrinsics.checkNotNull(fragmentPassDetailsBinding);
        return fragmentPassDetailsBinding;
    }

    private final MANonStandardPassDetailsViewModel getViewModel() {
        return (MANonStandardPassDetailsViewModel) this.viewModel.getValue();
    }

    private final void handleNavigationalCtaClick() {
        if (getParkDestinationSpecificHandler().getIsWdwDestination()) {
            onGetDirectionsClicked();
        } else {
            onFindOnMapClicked();
        }
    }

    private final void initFlow() {
        this.adapter = new MADetailsAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(700, new MADetailsPartyListDelegateAdapter(getRendererFactory(), getParkDestinationSpecificHandler().getDetailPartyAvatarConfig())), TuplesKt.to(701, new MADetailsAttractionInfoDelegateAdapter()), TuplesKt.to(702, new MADetailsIconCtaWithDescriptionDelegateAdapter(onCtaClicked())), TuplesKt.to(708, new MADetailsTwoCtasWithDescriptionDelegateAdapter(new AnonymousClass1(this), new AnonymousClass2(this))), TuplesKt.to(703, new MADetailsSubtitleWithDescriptionDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter()), TuplesKt.to(704, new MADetailsWhatsThisDelegateAdapter(getRendererFactory(), onWhatsThisCtaClicked(), onDeeplinkClicked())), TuplesKt.to(705, new MADetailsAccessibilityOtherInfoDelegateAdapter(getImageLoader(), getPeptasiaIconMapper(), onAccessibilityCtaClicked())), TuplesKt.to(706, new MADetailsFacilityDescriptionDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAHyperionButtonDelegateAdapter.Companion.getVIEW_TYPE()), new MAHyperionButtonDelegateAdapter()), TuplesKt.to(709, new MADetailsShowtimesDelegateAdapter()), TuplesKt.to(710, new MADetailsExtendedShowScheduleDelegateAdapter())}));
        RecyclerView recyclerView = getBinding().rvDetails;
        RecyclerView.h hVar = this.adapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            hVar = null;
        }
        recyclerView.setAdapter(hVar);
        getBinding().rvDetails.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        String str = this.entitlementId;
        if (str == null) {
            BannerFactory.showBannerForMessageType$default(getBannerFactory$ma_detail_ui_release(), new MADetailsErrors.General(false), (Function1) null, 2, (Object) null);
        } else {
            getViewModel().init(new AnonymousClass3(this));
            getViewModel().getDetails(str);
        }
    }

    private final void injectDependencies() {
        MADetailsActivitySubComponentProvider mADetailsActivitySubComponentProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(mADetailsActivitySubComponentProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.detail.ui.detail.di.MADetailsActivitySubComponentProvider");
        mADetailsActivitySubComponentProviderRequireActivity.getDetailsActivitySubComponent().getNonStandardFragmentSubcomponentBuilder().detailFragmentModule(new MANonStandardDetailsFragmentModule(this)).build().inject(this);
    }

    private final Function0<Unit> onAccessibilityCtaClicked() {
        return new Function0() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.h
            public final Object invoke() {
                return MANonStandardPassDetailsFragment.onAccessibilityCtaClicked$lambda$0(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onAccessibilityCtaClicked$lambda$0(MANonStandardPassDetailsFragment mANonStandardPassDetailsFragment) {
        mANonStandardPassDetailsFragment.getViewModel().onAccessibilityOtherInfoHeaderClicked();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onActivityCreated$lambda$0(MANonStandardPassDetailsFragment mANonStandardPassDetailsFragment, MANonStandardPassDetailsViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        if (uiState instanceof MANonStandardPassDetailsViewModel.UiState.Loading) {
            mANonStandardPassDetailsFragment.getBinding().fullscreenLoader.setVisibility(0);
        } else {
            r rVar = null;
            if (uiState instanceof MANonStandardPassDetailsViewModel.UiState.DetailsRetrieved) {
                mANonStandardPassDetailsFragment.getBinding().fullscreenLoader.setVisibility(8);
                MANonStandardPassDetailsViewModel.UiState.DetailsRetrieved detailsRetrieved = (MANonStandardPassDetailsViewModel.UiState.DetailsRetrieved) uiState;
                mANonStandardPassDetailsFragment.getDirectionsFacilityId = detailsRetrieved.getGetDirectionsFacilityId();
                mANonStandardPassDetailsFragment.entitlementParks = detailsRetrieved.getEntitlementParks();
                mANonStandardPassDetailsFragment.getSnowballHeader().setHeaderTitle(detailsRetrieved.getTitle());
                mANonStandardPassDetailsFragment.getSnowballHeader().getHeaderViewTitle().setContentDescription(detailsRetrieved.getTitle());
                r rVar2 = mANonStandardPassDetailsFragment.adapter;
                if (rVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    rVar = rVar2;
                }
                rVar.submitList(detailsRetrieved.getItems());
            } else if (uiState instanceof MANonStandardPassDetailsViewModel.UiState.Error) {
                mANonStandardPassDetailsFragment.getBinding().fullscreenLoader.setVisibility(8);
                BannerFactory.showBannerForMessageType$default(mANonStandardPassDetailsFragment.getBannerFactory$ma_detail_ui_release(), MADetailsErrors.EntitlementsRetrievalFailure.INSTANCE, (Function1) null, 2, (Object) null);
            } else {
                if (!(uiState instanceof MANonStandardPassDetailsViewModel.UiState.EntitlementInformationOutdated)) {
                    throw new NoWhenBranchMatchedException();
                }
                mANonStandardPassDetailsFragment.getBinding().fullscreenLoader.setVisibility(8);
                mANonStandardPassDetailsFragment.getBannerFactory$ma_detail_ui_release().showBannerForMessageType(MADetailsErrors.EntitlementDataOutOfDateFailure.INSTANCE, mANonStandardPassDetailsFragment.onErrorBannerRetry());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCancelCtaClicked() {
        String str = this.entitlementId;
        if (str != null) {
            getCancelScreenNavigator().navigateToCancelScreen(str, this.entitlementCancelCompletionDeeplink);
        }
    }

    private final Function1<String, Unit> onCtaClicked() {
        return new Function1() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.d
            public final Object invoke(Object obj) {
                return MANonStandardPassDetailsFragment.onCtaClicked$lambda$0(this.a, (String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCtaClicked$lambda$0(MANonStandardPassDetailsFragment mANonStandardPassDetailsFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        mANonStandardPassDetailsFragment.handleNavigationalCtaClick();
        return Unit.INSTANCE;
    }

    private final Function1<String, Unit> onDeeplinkClicked() {
        return new Function1() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.k
            public final Object invoke(Object obj) {
                return MANonStandardPassDetailsFragment.onDeeplinkClicked$lambda$0(this.a, (String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDeeplinkClicked$lambda$0(MANonStandardPassDetailsFragment mANonStandardPassDetailsFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "deeplink");
        mANonStandardPassDetailsFragment.getNavigationOutputs().onNavigateToDeeplink(str);
        return Unit.INSTANCE;
    }

    private final Function1<BannerAction, Unit> onErrorBannerRetry() {
        return new Function1() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.g
            public final Object invoke(Object obj) {
                return MANonStandardPassDetailsFragment.onErrorBannerRetry$lambda$0(this.a, (BannerAction) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onErrorBannerRetry$lambda$0(MANonStandardPassDetailsFragment mANonStandardPassDetailsFragment, BannerAction bannerAction) {
        Intrinsics.checkNotNullParameter(bannerAction, "it");
        if (bannerAction instanceof BannerAction.Retry) {
            ScreenNavigationHelper screenNavigationHelperRequireActivity = mANonStandardPassDetailsFragment.requireActivity();
            Intrinsics.checkNotNull(screenNavigationHelperRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.detail.ui.common.ScreenNavigationHelper");
            screenNavigationHelperRequireActivity.setResultAndFinishContainingActivity(MADetailConstants.MA_DETAIL_REFRESH_RESULT_CODE);
        }
        return Unit.INSTANCE;
    }

    private final void onFindOnMapClicked() {
        List<EntitlementParkModel> list = this.entitlementParks;
        if (list != null) {
            getViewModel().onFindOnMapCtaClicked(list, new Function1() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.e
                public final Object invoke(Object obj) {
                    return MANonStandardPassDetailsFragment.onFindOnMapClicked$lambda$0$0(this.a, (List) obj);
                }
            });
            return;
        }
        String str = this.getDirectionsFacilityId;
        if (str != null) {
            getViewModel().onFindOnMapCtaClicked(str, new Function1() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.f
                public final Object invoke(Object obj) {
                    return MANonStandardPassDetailsFragment.onFindOnMapClicked$lambda$1$0(this.a, (x) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onFindOnMapClicked$lambda$0$0(MANonStandardPassDetailsFragment mANonStandardPassDetailsFragment, List list) {
        com.disney.wdpro.aligator.c navigator;
        FragmentNavigationEntry.b bVarV;
        FragmentNavigationEntry.b bVarWithAnimations;
        Intrinsics.checkNotNullParameter(list, "finderItems");
        if (!list.isEmpty() && (navigator = mANonStandardPassDetailsFragment.getScreenNavigationHelper().getNavigator()) != null && (bVarV = navigator.v(MADetailMapFragment.INSTANCE.newInstance(list, false))) != null && (bVarWithAnimations = bVarV.withAnimations(new com.disney.wdpro.support.anim.e())) != null) {
            bVarWithAnimations.navigate();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onFindOnMapClicked$lambda$1$0(MANonStandardPassDetailsFragment mANonStandardPassDetailsFragment, x xVar) {
        com.disney.wdpro.aligator.c navigator;
        FragmentNavigationEntry.b bVarV;
        FragmentNavigationEntry.b bVarWithAnimations;
        if (xVar != null && (navigator = mANonStandardPassDetailsFragment.getScreenNavigationHelper().getNavigator()) != null && (bVarV = navigator.v(MADetailMapFragment.INSTANCE.newInstance(xVar))) != null && (bVarWithAnimations = bVarV.withAnimations(new com.disney.wdpro.support.anim.e())) != null) {
            bVarWithAnimations.navigate();
        }
        return Unit.INSTANCE;
    }

    private final void onGetDirectionsClicked() {
        String str = this.getDirectionsFacilityId;
        if (str != null) {
            getViewModel().onGetDirectionsClicked();
            getNavigationOutputs().onGetDirections(str);
            this.navigatedToSecondaryScreen = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onMapCtaClicked() {
        handleNavigationalCtaClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRedeemCtaClicked() {
        String str = this.entitlementId;
        if (str != null) {
            getRedeemScreenNavigator().navigateToRedeem(str);
        }
    }

    private final Function0<Unit> onWhatsThisCtaClicked() {
        return new Function0() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.j
            public final Object invoke() {
                return MANonStandardPassDetailsFragment.onWhatsThisCtaClicked$lambda$0(this.a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onWhatsThisCtaClicked$lambda$0(MANonStandardPassDetailsFragment mANonStandardPassDetailsFragment) {
        List<EntitlementParkModel> list = mANonStandardPassDetailsFragment.entitlementParks;
        if (list != null) {
            mANonStandardPassDetailsFragment.navigatedToSecondaryScreen = true;
            mANonStandardPassDetailsFragment.getNavigationOutputs().onFindWhereYouWantToGo(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MANonStandardPassDetailsViewModel viewModel_delegate$lambda$0(MANonStandardPassDetailsFragment mANonStandardPassDetailsFragment) {
        return (MANonStandardPassDetailsViewModel) v1.d(mANonStandardPassDetailsFragment, mANonStandardPassDetailsFragment.getViewModelFactory$ma_detail_ui_release()).a(MANonStandardPassDetailsViewModel.class);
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
    public final MAEntitlementCancelScreenNavigator getCancelScreenNavigator() {
        MAEntitlementCancelScreenNavigator mAEntitlementCancelScreenNavigator = this.cancelScreenNavigator;
        if (mAEntitlementCancelScreenNavigator != null) {
            return mAEntitlementCancelScreenNavigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cancelScreenNavigator");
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
    public final MARedeemScreenNavigator getRedeemScreenNavigator() {
        MARedeemScreenNavigator mARedeemScreenNavigator = this.redeemScreenNavigator;
        if (mARedeemScreenNavigator != null) {
            return mARedeemScreenNavigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("redeemScreenNavigator");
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
    public final ScreenNavigationHelper getScreenNavigationHelper() {
        ScreenNavigationHelper screenNavigationHelper = this.screenNavigationHelper;
        if (screenNavigationHelper != null) {
            return screenNavigationHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenNavigationHelper");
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
    public final MAViewModelFactory<MANonStandardPassDetailsViewModel> getViewModelFactory$ma_detail_ui_release() {
        MAViewModelFactory<MANonStandardPassDetailsViewModel> mAViewModelFactory = this.viewModelFactory;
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
        Bundle arguments = getArguments();
        RecyclerView.h hVar = null;
        this.entitlementId = arguments != null ? arguments.getString(KEY_ENTITLEMENT_ID) : null;
        Bundle arguments2 = getArguments();
        this.entitlementCancelCompletionDeeplink = arguments2 != null ? arguments2.getString(KEY_COMPLETION_DEEPLINK) : null;
        if (this.navigatedToSecondaryScreen) {
            this.navigatedToSecondaryScreen = false;
            RecyclerView recyclerView = getBinding().rvDetails;
            RecyclerView.h hVar2 = this.adapter;
            if (hVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                hVar = hVar2;
            }
            recyclerView.setAdapter(hVar);
            getBinding().rvDetails.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        } else {
            initFlow();
        }
        getViewModel().getState().observe(getViewLifecycleOwner(), new MANonStandardPassDetailsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.c
            public final Object invoke(Object obj) {
                return MANonStandardPassDetailsFragment.onActivityCreated$lambda$0(this.a, (MANonStandardPassDetailsViewModel.UiState) obj);
            }
        }));
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "MANonStandardPassDetailsFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "MANonStandardPassDetailsFragment#onCreateView", (ArrayList) null);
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

    public final void setCancelScreenNavigator(@NotNull MAEntitlementCancelScreenNavigator mAEntitlementCancelScreenNavigator) {
        Intrinsics.checkNotNullParameter(mAEntitlementCancelScreenNavigator, "<set-?>");
        this.cancelScreenNavigator = mAEntitlementCancelScreenNavigator;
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

    public final void setRedeemScreenNavigator(@NotNull MARedeemScreenNavigator mARedeemScreenNavigator) {
        Intrinsics.checkNotNullParameter(mARedeemScreenNavigator, "<set-?>");
        this.redeemScreenNavigator = mARedeemScreenNavigator;
    }

    public final void setRendererFactory(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "<set-?>");
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    public final void setScreenNavigationHelper(@NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "<set-?>");
        this.screenNavigationHelper = screenNavigationHelper;
    }

    public final void setSnowballHeader(@NotNull SnowballHeader snowballHeader) {
        Intrinsics.checkNotNullParameter(snowballHeader, "<set-?>");
        this.snowballHeader = snowballHeader;
    }

    public final void setViewModelFactory$ma_detail_ui_release(@NotNull MAViewModelFactory<MANonStandardPassDetailsViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
