package com.disney.wdpro.ma.das.ui.booking.review_confirm;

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
import androidx.recyclerview.widget.r;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.config.DasReviewAndConfirmNavData;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import com.disney.wdpro.ma.das.ui.common.navigation.DasScreenNavigationHelper;
import com.disney.wdpro.ma.das.ui.common.ui.DasFragment;
import com.disney.wdpro.ma.das.ui.common.ui.DasHeaderIconDisplayHandler;
import com.disney.wdpro.ma.das.ui.databinding.FragmentDasReviewConfirmBinding;
import com.disney.wdpro.ma.das.ui.errors.BannerActionAdapterKt;
import com.disney.wdpro.ma.das.ui.errors.DasErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHyperionButtonDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAUnableToDisplayDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAWarningDelegateAdapter;
import com.disney.wdpro.ma.support.ma_loader.FullScreenLoaderDialogFragment;
import com.disney.wdpro.ma.support.ma_loader.MAFullScreenLoaderConfig;
import com.disney.wdpro.ma.support.ma_loader.MALoaderExtensions;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.support.ma_loader.R;
import com.disney.wdpro.ma.support.review_selection.adapter.MAReviewSelectionAdapter;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.MAReviewDateDelegateAdapter;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.MAReviewExperienceDetailsPriceDelegateAdapter;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_party.MAReviewSelectionPartyListDelegateAdapter;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.disney.wdpro.ma.view_commons.opacity.MAOpacitySpec;
import java.time.LocalDate;
import java.time.LocalTime;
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
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 o2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001oB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0005J\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u001c\u0010\u0014J\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010!\u001a\u00020 8\u0014X\u0094D¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R(\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R2\u00108\u001a\u0012\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020604j\u0002`78\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R(\u0010@\u001a\b\u0012\u0004\u0012\u00020?0>8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010G\u001a\u00020F8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010N\u001a\u00020M8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010U\u001a\u00020T8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0018\u0010\\\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010_\u001a\u00020^8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010b\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010cR\u001b\u0010h\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u0016\u0010i\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010k\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010jR\u0014\u0010n\u001a\u00020[8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bl\u0010m¨\u0006p"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmFragment;", "Lcom/disney/wdpro/ma/das/ui/common/ui/DasFragment;", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderExtensions;", "Lbn/a;", "<init>", "()V", _UrlKt.FRAGMENT_ENCODE_SET, "initViewModel", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState;", "state", "handleScreenState", "(Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel$UiState;)V", "initializeRecyclerView", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderText", "showScreenLoader", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", _UrlKt.FRAGMENT_ENCODE_SET, "onBackPressed", "()Z", _UrlKt.FRAGMENT_ENCODE_SET, "screenLoaderTag", "Ljava/lang/String;", "getScreenLoaderTag", "()Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$ma_das_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$ma_das_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "assetRendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getAssetRendererFactory$ma_das_ui_release", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setAssetRendererFactory$ma_das_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorBannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "getBannerFactory$ma_das_ui_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$ma_das_ui_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionSpecToPixelTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "getDimensionSpecToPixelTransformer$ma_das_ui_release", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "setDimensionSpecToPixelTransformer$ma_das_ui_release", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "Lcom/disney/wdpro/ma/das/ui/common/navigation/DasScreenNavigationHelper;", "screenNavigationHelper", "Lcom/disney/wdpro/ma/das/ui/common/navigation/DasScreenNavigationHelper;", "getScreenNavigationHelper$ma_das_ui_release", "()Lcom/disney/wdpro/ma/das/ui/common/navigation/DasScreenNavigationHelper;", "setScreenNavigationHelper$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/common/navigation/DasScreenNavigationHelper;)V", "Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;", "dasDestination", "Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;", "getDasDestination$ma_das_ui_release", "()Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;", "setDasDestination$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;)V", "Lcom/disney/wdpro/ma/das/ui/common/ui/DasHeaderIconDisplayHandler;", "headerIconDisplayHandler", "Lcom/disney/wdpro/ma/das/ui/common/ui/DasHeaderIconDisplayHandler;", "getHeaderIconDisplayHandler$ma_das_ui_release", "()Lcom/disney/wdpro/ma/das/ui/common/ui/DasHeaderIconDisplayHandler;", "setHeaderIconDisplayHandler$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/common/ui/DasHeaderIconDisplayHandler;)V", "Lcom/disney/wdpro/ma/das/ui/databinding/FragmentDasReviewConfirmBinding;", "_binding", "Lcom/disney/wdpro/ma/das/ui/databinding/FragmentDasReviewConfirmBinding;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/MAReviewSelectionAdapter;", "adapter", "Lcom/disney/wdpro/ma/support/review_selection/adapter/MAReviewSelectionAdapter;", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/config/DasReviewAndConfirmNavData;", "navData", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/config/DasReviewAndConfirmNavData;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmViewModel;", "viewModel", "isInitialLoad", "Z", "isBookingConfirmed", "getBinding", "()Lcom/disney/wdpro/ma/das/ui/databinding/FragmentDasReviewConfirmBinding;", "binding", "Companion", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasReviewConfirmFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasReviewConfirmFragment.kt\ncom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,258:1\n9#2,4:259\n10#3,3:263\n13#3:267\n10#4:266\n*S KotlinDebug\n*F\n+ 1 DasReviewConfirmFragment.kt\ncom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmFragment\n*L\n101#1:259,4\n93#1:263,3\n93#1:267\n93#1:266\n*E\n"})
public final class DasReviewConfirmFragment extends DasFragment implements MALoaderExtensions, bn.a {

    @NotNull
    private static final String DAS_REVIEW_SELECTION_NAV_DATA = "DAS_REVIEW_SELECTION_NAV_DATA";

    @NotNull
    private static final String HKDL_HOME_DEEPLINK = "hkdl://homescreen";

    @Nullable
    private FragmentDasReviewConfirmBinding _binding;
    private MAReviewSelectionAdapter adapter;

    @Inject
    public MAAssetTypeRendererFactory assetRendererFactory;

    @Inject
    public BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory;

    @Inject
    public DasDestination dasDestination;

    @Inject
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionSpecToPixelTransformer;

    @Inject
    public DasHeaderIconDisplayHandler headerIconDisplayHandler;
    private boolean isBookingConfirmed;
    private DasReviewAndConfirmNavData navData;

    @Inject
    public DasScreenNavigationHelper screenNavigationHelper;

    @Inject
    public MAViewModelFactory<DasReviewConfirmViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private final String screenLoaderTag = "DasReviewConfirmLoader";

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.das.ui.booking.review_confirm.a
        public final Object invoke() {
            return DasReviewConfirmFragment.viewModel_delegate$lambda$0(this.a);
        }
    });
    private boolean isInitialLoad = true;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmFragment$Companion;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "HKDL_HOME_DEEPLINK", _UrlKt.FRAGMENT_ENCODE_SET, DasReviewConfirmFragment.DAS_REVIEW_SELECTION_NAV_DATA, "newInstance", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmFragment;", "navData", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/config/DasReviewAndConfirmNavData;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final DasReviewConfirmFragment newInstance(@NotNull DasReviewAndConfirmNavData navData) {
            Intrinsics.checkNotNullParameter(navData, "navData");
            DasReviewConfirmFragment dasReviewConfirmFragment = new DasReviewConfirmFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(DasReviewConfirmFragment.DAS_REVIEW_SELECTION_NAV_DATA, navData);
            dasReviewConfirmFragment.setArguments(bundle);
            return dasReviewConfirmFragment;
        }

        private Companion() {
        }
    }

    private final FragmentDasReviewConfirmBinding getBinding() {
        FragmentDasReviewConfirmBinding fragmentDasReviewConfirmBinding = this._binding;
        Intrinsics.checkNotNull(fragmentDasReviewConfirmBinding);
        return fragmentDasReviewConfirmBinding;
    }

    private final DasReviewConfirmViewModel getViewModel() {
        return (DasReviewConfirmViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleScreenState(DasReviewConfirmViewModel.UiState state) throws NoWhenBranchMatchedException {
        if (state instanceof DasReviewConfirmViewModel.UiState.Loading) {
            showScreenLoader(((DasReviewConfirmViewModel.UiState.Loading) state).getLoaderText());
            return;
        }
        if (state instanceof DasReviewConfirmViewModel.UiState.ScreenContentRetrieved) {
            DasReviewConfirmViewModel.UiState.ScreenContentRetrieved screenContentRetrieved = (DasReviewConfirmViewModel.UiState.ScreenContentRetrieved) state;
            getSnowballHeaderHelper().setTitle(screenContentRetrieved.getTitle());
            showScreenLoader(screenContentRetrieved.getLoaderText());
            return;
        }
        r rVar = null;
        if (state instanceof DasReviewConfirmViewModel.UiState.DisplayReviewStateContent) {
            dismissMAFullScreenLoader((Fragment) this);
            r rVar2 = this.adapter;
            if (rVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                rVar = rVar2;
            }
            rVar.submitList(((DasReviewConfirmViewModel.UiState.DisplayReviewStateContent) state).getItems());
            return;
        }
        if (state instanceof DasReviewConfirmViewModel.UiState.DisplayConfirmStateContent) {
            this.isBookingConfirmed = true;
            DasReviewConfirmViewModel.UiState.DisplayConfirmStateContent displayConfirmStateContent = (DasReviewConfirmViewModel.UiState.DisplayConfirmStateContent) state;
            getSnowballHeaderHelper().setTitle(displayConfirmStateContent.getTitle());
            getHeaderIconDisplayHandler$ma_das_ui_release().displayCloseIcon();
            r rVar3 = this.adapter;
            if (rVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                rVar = rVar3;
            }
            rVar.submitList(displayConfirmStateContent.getItems());
            dismissMAFullScreenLoader((Fragment) this);
            return;
        }
        if (state instanceof DasReviewConfirmViewModel.UiState.Error) {
            dismissMAFullScreenLoader((Fragment) this);
            DasReviewConfirmViewModel.UiState.Error error = (DasReviewConfirmViewModel.UiState.Error) state;
            getBannerFactory$ma_das_ui_release().showBannerForMessageType(error.getErrorType(), BannerActionAdapterKt.toBannerActionListener(error.getBannerActionListener()));
            return;
        }
        if (state instanceof DasReviewConfirmViewModel.UiState.UnableToDisplay) {
            dismissMAFullScreenLoader((Fragment) this);
            DasReviewConfirmViewModel.UiState.UnableToDisplay unableToDisplay = (DasReviewConfirmViewModel.UiState.UnableToDisplay) state;
            getSnowballHeaderHelper().setTitle(TextWithAccessibility.Companion.toAccessibilityText(unableToDisplay.getScreenTitle(), unableToDisplay.getScreenTitle()));
            r rVar4 = this.adapter;
            if (rVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                rVar4 = null;
            }
            rVar4.submitList(unableToDisplay.getItems());
            BannerFactory.showBannerForMessageType$default(getBannerFactory$ma_das_ui_release(), unableToDisplay.getErrorType(), (Function1) null, 2, (Object) null);
            return;
        }
        if (state instanceof DasReviewConfirmViewModel.UiState.ResumeScreenState) {
            DasReviewConfirmViewModel.UiState.ResumeScreenState resumeScreenState = (DasReviewConfirmViewModel.UiState.ResumeScreenState) state;
            getSnowballHeaderHelper().setTitle(resumeScreenState.getTitle());
            r rVar5 = this.adapter;
            if (rVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                rVar = rVar5;
            }
            rVar.submitList(resumeScreenState.getItems());
            dismissMAFullScreenLoader((Fragment) this);
            return;
        }
        if (!Intrinsics.areEqual(state, DasReviewConfirmViewModel.UiState.OnViewMyPlansCTAClicked.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        if (getDasDestination$ma_das_ui_release() == DasDestination.HKDL) {
            DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(HKDL_HOME_DEEPLINK).l().k();
            com.disney.wdpro.aligator.c navigator = getScreenNavigationHelper$ma_das_ui_release().getNavigator();
            if (navigator != null) {
                navigator.o(deepLinkNavigationEntryK);
                return;
            }
            return;
        }
        r rVar6 = this.navData;
        if (rVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            rVar = rVar6;
        }
        String completionDeeplink = rVar.getCompletionDeeplink();
        if (completionDeeplink == null || completionDeeplink.length() <= 0) {
            requireActivity().finish();
            return;
        }
        DeepLinkNavigationEntry deepLinkNavigationEntryK2 = new DeepLinkNavigationEntry.b(completionDeeplink).l().k();
        com.disney.wdpro.aligator.c navigator2 = getScreenNavigationHelper$ma_das_ui_release().getNavigator();
        if (navigator2 != null) {
            navigator2.o(deepLinkNavigationEntryK2);
        }
    }

    private final void initViewModel() {
        DasReviewConfirmViewModel viewModel = getViewModel();
        DasReviewAndConfirmNavData dasReviewAndConfirmNavData = this.navData;
        DasReviewAndConfirmNavData dasReviewAndConfirmNavData2 = null;
        if (dasReviewAndConfirmNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasReviewAndConfirmNavData = null;
        }
        String bookingGuestId = dasReviewAndConfirmNavData.getBookingGuestId();
        DasReviewAndConfirmNavData dasReviewAndConfirmNavData3 = this.navData;
        if (dasReviewAndConfirmNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasReviewAndConfirmNavData3 = null;
        }
        MAFacility facilityInfo = dasReviewAndConfirmNavData3.getFacilityInfo();
        DasReviewAndConfirmNavData dasReviewAndConfirmNavData4 = this.navData;
        if (dasReviewAndConfirmNavData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasReviewAndConfirmNavData4 = null;
        }
        LocalDate validOnDate = dasReviewAndConfirmNavData4.getValidOnDate();
        DasReviewAndConfirmNavData dasReviewAndConfirmNavData5 = this.navData;
        if (dasReviewAndConfirmNavData5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasReviewAndConfirmNavData5 = null;
        }
        LocalTime returnTime = dasReviewAndConfirmNavData5.getReturnTime();
        DasReviewAndConfirmNavData dasReviewAndConfirmNavData6 = this.navData;
        if (dasReviewAndConfirmNavData6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            dasReviewAndConfirmNavData6 = null;
        }
        String primaryGuestId = dasReviewAndConfirmNavData6.getPrimaryGuestId();
        DasReviewAndConfirmNavData dasReviewAndConfirmNavData7 = this.navData;
        if (dasReviewAndConfirmNavData7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            dasReviewAndConfirmNavData2 = dasReviewAndConfirmNavData7;
        }
        viewModel.initFlow(bookingGuestId, facilityInfo, validOnDate, returnTime, primaryGuestId, dasReviewAndConfirmNavData2.getGuests());
    }

    private final void initializeRecyclerView() {
        RecyclerView.h hVar = null;
        this.adapter = new MAReviewSelectionAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(MAReviewDateDelegateAdapter.Companion.getVIEW_TYPE()), new MAReviewDateDelegateAdapter()), TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null)), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAReviewExperienceDetailsPriceDelegateAdapter.Companion.getVIEW_TYPE()), new MAReviewExperienceDetailsPriceDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAReviewSelectionPartyListDelegateAdapter.Companion.getVIEW_TYPE()), new MAReviewSelectionPartyListDelegateAdapter(getAssetRendererFactory$ma_das_ui_release(), false)), TuplesKt.to(Integer.valueOf(MAUnableToDisplayDelegateAdapter.Companion.getVIEW_TYPE()), new MAUnableToDisplayDelegateAdapter(getAssetRendererFactory$ma_das_ui_release())), TuplesKt.to(Integer.valueOf(MAWarningDelegateAdapter.Companion.getVIEW_TYPE()), new MAWarningDelegateAdapter(getAssetRendererFactory$ma_das_ui_release())), TuplesKt.to(Integer.valueOf(MAHyperionButtonDelegateAdapter.Companion.getVIEW_TYPE()), new MAHyperionButtonDelegateAdapter())}));
        RecyclerView recyclerView = getBinding().dasReviewConfirmRecyclerContainer;
        RecyclerView.h hVar2 = this.adapter;
        if (hVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            hVar = hVar2;
        }
        recyclerView.setAdapter(hVar);
        getBinding().dasReviewConfirmRecyclerContainer.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
    }

    @JvmStatic
    @NotNull
    public static final DasReviewConfirmFragment newInstance(@NotNull DasReviewAndConfirmNavData dasReviewAndConfirmNavData) {
        return INSTANCE.newInstance(dasReviewAndConfirmNavData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onActivityCreated$lambda$0(DasReviewConfirmFragment dasReviewConfirmFragment, DasReviewConfirmViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(uiState);
        dasReviewConfirmFragment.handleScreenState(uiState);
        return Unit.INSTANCE;
    }

    private final void showScreenLoader(TextWithAccessibility loaderText) {
        showMAFullScreenLoader((Fragment) this, new MAFullScreenLoaderConfig(new MALoaderLayout.Config(getDimensionSpecToPixelTransformer$ma_das_ui_release(), new MALoaderLayout.LoaderType.Lottie(new MAAssetType.MALottieAsset.MALocalLottieAsset(R.raw.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP), getAssetRendererFactory$ma_das_ui_release(), new MASize(new MADimensionSpec.MADimensionInDp(52.0f), new MADimensionSpec.MADimensionInDp(52.0f)), (MALoaderLayout.LoaderGravity) null, (MAPadding) null, (String) null, 56, (DefaultConstructorMarker) null), new MALoaderLayout.Config.DescriptionConfig(new MATextStyleConfig(loaderText, (Integer) null, (MATextStyleConfig.PaddingConfig) null, 6, (DefaultConstructorMarker) null), (MADimensionSpec) null, (MALoaderLayout.DescriptionPosition) null, (MALoaderLayout.ElapsedTimeMessage) null, 12, (DefaultConstructorMarker) null)), (MAColorType) null, new MAOpacitySpec.MAOpacityAlphaPercentage(0.8f), 0, getCrashHelper(), 10, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DasReviewConfirmViewModel viewModel_delegate$lambda$0(DasReviewConfirmFragment dasReviewConfirmFragment) {
        return (DasReviewConfirmViewModel) v1.d(dasReviewConfirmFragment, dasReviewConfirmFragment.getViewModelFactory$ma_das_ui_release()).a(DasReviewConfirmViewModel.class);
    }

    @Deprecated(message = "Legacy MA loader. Hide the screen's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
    public /* bridge */ void dismissFullScreenLoader(@NotNull Fragment fragment) {
        super.dismissFullScreenLoader(fragment);
    }

    @Deprecated(message = "Legacy MA loader. Hide the screen's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
    public /* bridge */ void dismissMAFullScreenLoader(@NotNull Fragment fragment) {
        super.dismissMAFullScreenLoader(fragment);
    }

    @NotNull
    public final MAAssetTypeRendererFactory getAssetRendererFactory$ma_das_ui_release() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.assetRendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("assetRendererFactory");
        return null;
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

    @NotNull
    public final DasDestination getDasDestination$ma_das_ui_release() {
        DasDestination dasDestination = this.dasDestination;
        if (dasDestination != null) {
            return dasDestination;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dasDestination");
        return null;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> getDimensionSpecToPixelTransformer$ma_das_ui_release() {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer = this.dimensionSpecToPixelTransformer;
        if (mADimensionSpecTransformer != null) {
            return mADimensionSpecTransformer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dimensionSpecToPixelTransformer");
        return null;
    }

    @NotNull
    public final DasHeaderIconDisplayHandler getHeaderIconDisplayHandler$ma_das_ui_release() {
        DasHeaderIconDisplayHandler dasHeaderIconDisplayHandler = this.headerIconDisplayHandler;
        if (dasHeaderIconDisplayHandler != null) {
            return dasHeaderIconDisplayHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerIconDisplayHandler");
        return null;
    }

    @Override // com.disney.wdpro.ma.das.ui.common.ui.DasFragment
    @NotNull
    protected String getScreenLoaderTag() {
        return this.screenLoaderTag;
    }

    @NotNull
    public final DasScreenNavigationHelper getScreenNavigationHelper$ma_das_ui_release() {
        DasScreenNavigationHelper dasScreenNavigationHelper = this.screenNavigationHelper;
        if (dasScreenNavigationHelper != null) {
            return dasScreenNavigationHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenNavigationHelper");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<DasReviewConfirmViewModel> getViewModelFactory$ma_das_ui_release() {
        MAViewModelFactory<DasReviewConfirmViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        initializeRecyclerView();
        getViewModel().getState().observe(getViewLifecycleOwner(), new DasReviewConfirmFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.das.ui.booking.review_confirm.b
            public final Object invoke(Object obj) {
                return DasReviewConfirmFragment.onActivityCreated$lambda$0(this.a, (DasReviewConfirmViewModel.UiState) obj);
            }
        }));
        if (this.isInitialLoad) {
            initViewModel();
            this.isInitialLoad = false;
        } else {
            getViewModel().resumeFlow();
            if (this.isBookingConfirmed) {
                getHeaderIconDisplayHandler$ma_das_ui_release().displayCloseIcon();
            }
        }
    }

    public boolean onBackPressed() {
        if (this.isBookingConfirmed) {
            requireActivity().finish();
        }
        return this.isBookingConfirmed;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        super/*androidx.fragment.app.Fragment*/.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        DasReviewAndConfirmNavData dasReviewAndConfirmNavData = null;
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(DAS_REVIEW_SELECTION_NAV_DATA, DasReviewAndConfirmNavData.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(DAS_REVIEW_SELECTION_NAV_DATA);
                parcelable = (DasReviewAndConfirmNavData) (parcelable2 instanceof DasReviewAndConfirmNavData ? parcelable2 : null);
            }
            dasReviewAndConfirmNavData = (DasReviewAndConfirmNavData) parcelable;
        }
        if (dasReviewAndConfirmNavData == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.navData = dasReviewAndConfirmNavData;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentDasReviewConfirmBinding.inflate(inflater, container, false);
        ConstraintLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public final void setAssetRendererFactory$ma_das_ui_release(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "<set-?>");
        this.assetRendererFactory = mAAssetTypeRendererFactory;
    }

    public final void setBannerFactory$ma_das_ui_release(@NotNull BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public final void setDasDestination$ma_das_ui_release(@NotNull DasDestination dasDestination) {
        Intrinsics.checkNotNullParameter(dasDestination, "<set-?>");
        this.dasDestination = dasDestination;
    }

    public final void setDimensionSpecToPixelTransformer$ma_das_ui_release(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "<set-?>");
        this.dimensionSpecToPixelTransformer = mADimensionSpecTransformer;
    }

    public final void setHeaderIconDisplayHandler$ma_das_ui_release(@NotNull DasHeaderIconDisplayHandler dasHeaderIconDisplayHandler) {
        Intrinsics.checkNotNullParameter(dasHeaderIconDisplayHandler, "<set-?>");
        this.headerIconDisplayHandler = dasHeaderIconDisplayHandler;
    }

    public final void setScreenNavigationHelper$ma_das_ui_release(@NotNull DasScreenNavigationHelper dasScreenNavigationHelper) {
        Intrinsics.checkNotNullParameter(dasScreenNavigationHelper, "<set-?>");
        this.screenNavigationHelper = dasScreenNavigationHelper;
    }

    public final void setViewModelFactory$ma_das_ui_release(@NotNull MAViewModelFactory<DasReviewConfirmViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }

    @Deprecated(message = "Legacy MA loader. Configure the screen's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
    public /* bridge */ void showFullScreenLoader(@NotNull Fragment fragment, @NotNull FullScreenLoaderDialogFragment.Config config) {
        super.showFullScreenLoader(fragment, config);
    }

    @Deprecated(message = "Legacy MA loader. Configure the screen's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
    public /* bridge */ void showMAFullScreenLoader(@NotNull Fragment fragment, @NotNull MAFullScreenLoaderConfig mAFullScreenLoaderConfig) {
        super.showMAFullScreenLoader(fragment, mAFullScreenLoaderConfig);
    }

    @Deprecated(message = "Legacy MA loader. Hide the activity's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
    public /* bridge */ void dismissFullScreenLoader(@NotNull androidx.fragment.app.r rVar) {
        super.dismissFullScreenLoader(rVar);
    }

    @Deprecated(message = "Legacy MA loader. Hide the activity's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
    public /* bridge */ void dismissMAFullScreenLoader(@NotNull androidx.fragment.app.r rVar) {
        super.dismissMAFullScreenLoader(rVar);
    }

    @Deprecated(message = "Legacy MA loader. Configure the activity's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
    public /* bridge */ void showFullScreenLoader(@NotNull androidx.fragment.app.r rVar, @NotNull FullScreenLoaderDialogFragment.Config config) {
        super.showFullScreenLoader(rVar, config);
    }

    @Deprecated(message = "Legacy MA loader. Configure the activity's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
    public /* bridge */ void showMAFullScreenLoader(@NotNull androidx.fragment.app.r rVar, @NotNull MAFullScreenLoaderConfig mAFullScreenLoaderConfig) {
        super.showMAFullScreenLoader(rVar, mAFullScreenLoaderConfig);
    }
}
