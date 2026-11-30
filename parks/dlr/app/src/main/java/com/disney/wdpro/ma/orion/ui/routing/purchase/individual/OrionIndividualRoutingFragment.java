package com.disney.wdpro.ma.orion.ui.routing.purchase.individual;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFullScreenLoaderConfig;
import com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment;
import com.disney.wdpro.ma.orion.ui.common.ui.loader.OrionVistaLoaderOverlay;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.purchase.individual.di.OrionSelectionActivitySubComponentProvider;
import com.disney.wdpro.ma.orion.ui.routing.purchase.individual.di.OrionIndividualRoutingModule;
import com.disney.wdpro.ma.orion.ui.routing.purchase.individual.navigation.OrionIndividualRoutingFragmentNavData;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u0010,\u001a\u00020-H\u0016J\u0012\u0010.\u001a\u00020-2\b\u0010*\u001a\u0004\u0018\u00010+H\u0017J\u0010\u0010/\u001a\u00020-2\u0006\u00100\u001a\u000201H\u0002R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001d\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingFragment;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/OrionFragment;", "<init>", "()V", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingViewModel;", "getViewModelFactory", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "imageLoader", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "getImageLoader", "()Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "setImageLoader", "(Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;)V", "peptasiaIconMapper", "Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "getPeptasiaIconMapper", "()Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "setPeptasiaIconMapper", "(Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;)V", "snowballHeader", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getSnowballHeader", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setSnowballHeader", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "viewModel", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "loaderOverlay", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "", "onActivityCreated", "showLoadingScreen", "loaderConfig", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionIndividualRoutingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionIndividualRoutingFragment.kt\ncom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,105:1\n9#2,4:106\n1#3:110\n10#4,3:111\n13#4:115\n10#5:114\n*S KotlinDebug\n*F\n+ 1 OrionIndividualRoutingFragment.kt\ncom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingFragment\n*L\n86#1:106,4\n40#1:111,3\n40#1:115\n40#1:114\n*E\n"})
public final class OrionIndividualRoutingFragment extends OrionFragment {

    @NotNull
    private static final String ARG_ELIGIBILITY_CONFIG = "ARG_ELIGIBILITY_CONFIG";

    @NotNull
    private static final String LOADER_TAG = "OrionIndividualRoutingLoader";

    @Inject
    public MADefaultImageLoader imageLoader;

    @Nullable
    private OrionVistaLoaderOverlay loaderOverlay;

    @Inject
    public MAPeptasiaHexToPeptasiaIconMapper peptasiaIconMapper;

    @Inject
    public MAHeaderHelper snowballHeader;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.routing.purchase.individual.c
        public final Object invoke() {
            return OrionIndividualRoutingFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionIndividualRoutingViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingFragment$Companion;", "", "<init>", "()V", "LOADER_TAG", "", OrionIndividualRoutingFragment.ARG_ELIGIBILITY_CONFIG, "createNewInstance", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/OrionIndividualRoutingFragment;", "config", "Lcom/disney/wdpro/ma/orion/ui/routing/purchase/individual/navigation/OrionIndividualRoutingFragmentNavData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OrionIndividualRoutingFragment createNewInstance(@NotNull OrionIndividualRoutingFragmentNavData config) {
            Intrinsics.checkNotNullParameter(config, "config");
            OrionIndividualRoutingFragment orionIndividualRoutingFragment = new OrionIndividualRoutingFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionIndividualRoutingFragment.ARG_ELIGIBILITY_CONFIG, config);
            orionIndividualRoutingFragment.setArguments(bundle);
            return orionIndividualRoutingFragment;
        }

        private Companion() {
        }
    }

    private final OrionIndividualRoutingViewModel getViewModel() {
        return (OrionIndividualRoutingViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onActivityCreated$lambda$0(final OrionIndividualRoutingFragment orionIndividualRoutingFragment, OrionIndividualRoutingViewModel.UIState uIState) throws NoWhenBranchMatchedException {
        if (uIState instanceof OrionIndividualRoutingViewModel.UIState.Loading) {
            orionIndividualRoutingFragment.showLoadingScreen(((OrionIndividualRoutingViewModel.UIState.Loading) uIState).getLoaderConfig());
            return;
        }
        if (uIState instanceof OrionIndividualRoutingViewModel.UIState.EligibilityReceived) {
            OrionVistaLoaderOverlay orionVistaLoaderOverlay = orionIndividualRoutingFragment.loaderOverlay;
            if (orionVistaLoaderOverlay != null) {
                OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
            }
            orionIndividualRoutingFragment.getViewModel().handleEligibilityData((OrionIndividualRoutingViewModel.UIState.EligibilityReceived) uIState);
            return;
        }
        if (!(uIState instanceof OrionIndividualRoutingViewModel.UIState.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        OrionVistaLoaderOverlay orionVistaLoaderOverlay2 = orionIndividualRoutingFragment.loaderOverlay;
        if (orionVistaLoaderOverlay2 != null) {
            OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay2, false, 1, null);
        }
        orionIndividualRoutingFragment.getBannerFactory$orion_ui_release().showBannerForMessageType(new OrionErrors.General(false), ((OrionIndividualRoutingViewModel.UIState.Failure) uIState).getThrowable(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.routing.purchase.individual.a
            public final Object invoke(Object obj) {
                return OrionIndividualRoutingFragment.onActivityCreated$lambda$0$0(this.a, (BannerAction) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$0$0(OrionIndividualRoutingFragment orionIndividualRoutingFragment, BannerAction bannerAction) {
        Intrinsics.checkNotNullParameter(bannerAction, "it");
        r activity = orionIndividualRoutingFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    private final void showLoadingScreen(OrionFullScreenLoaderConfig loaderConfig) {
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = this.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            orionVistaLoaderOverlay.show(loaderConfig);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionIndividualRoutingViewModel viewModel_delegate$lambda$0(OrionIndividualRoutingFragment orionIndividualRoutingFragment) {
        return (OrionIndividualRoutingViewModel) v1.d(orionIndividualRoutingFragment, orionIndividualRoutingFragment.getViewModelFactory()).a(OrionIndividualRoutingViewModel.class);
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
    public final MAHeaderHelper getSnowballHeader() {
        MAHeaderHelper mAHeaderHelper = this.snowballHeader;
        if (mAHeaderHelper != null) {
            return mAHeaderHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("snowballHeader");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionIndividualRoutingViewModel> getViewModelFactory() {
        MAViewModelFactory<OrionIndividualRoutingViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        super.onActivityCreated(savedInstanceState);
        OrionSelectionActivitySubComponentProvider orionSelectionActivitySubComponentProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionSelectionActivitySubComponentProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.purchase.individual.di.OrionSelectionActivitySubComponentProvider");
        orionSelectionActivitySubComponentProviderRequireActivity.getSelectionActivitySubComponent().getIndividualRoutingSubComponentBuilder().individualRoutingModule(new OrionIndividualRoutingModule(this)).build().inject(this);
        getViewModel().getState().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.ma.orion.ui.routing.purchase.individual.b
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                OrionIndividualRoutingFragment.onActivityCreated$lambda$0(this.a, (OrionIndividualRoutingViewModel.UIState) obj);
            }
        });
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(ARG_ELIGIBILITY_CONFIG, OrionIndividualRoutingFragmentNavData.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(ARG_ELIGIBILITY_CONFIG);
                if (!(parcelable2 instanceof OrionIndividualRoutingFragmentNavData)) {
                    parcelable2 = null;
                }
                parcelable = (OrionIndividualRoutingFragmentNavData) parcelable2;
            }
            OrionIndividualRoutingFragmentNavData orionIndividualRoutingFragmentNavData = (OrionIndividualRoutingFragmentNavData) parcelable;
            if (orionIndividualRoutingFragmentNavData != null) {
                getViewModel().initFlow(orionIndividualRoutingFragmentNavData);
            }
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_orion_routing_loader, container, false);
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = (OrionVistaLoaderOverlay) viewInflate.findViewById(R.id.loaderOverlay);
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.configure$default(orionVistaLoaderOverlay, LOADER_TAG, Reflection.getOrCreateKotlinClass(OrionIndividualRoutingFragment.class).getSimpleName(), null, null, 12, null);
        } else {
            orionVistaLoaderOverlay = null;
        }
        this.loaderOverlay = orionVistaLoaderOverlay;
        return viewInflate;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment
    public void onDestroyView() {
        this.loaderOverlay = null;
        super.onDestroyView();
    }

    public final void setImageLoader(@NotNull MADefaultImageLoader mADefaultImageLoader) {
        Intrinsics.checkNotNullParameter(mADefaultImageLoader, "<set-?>");
        this.imageLoader = mADefaultImageLoader;
    }

    public final void setPeptasiaIconMapper(@NotNull MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper) {
        Intrinsics.checkNotNullParameter(mAPeptasiaHexToPeptasiaIconMapper, "<set-?>");
        this.peptasiaIconMapper = mAPeptasiaHexToPeptasiaIconMapper;
    }

    public final void setSnowballHeader(@NotNull MAHeaderHelper mAHeaderHelper) {
        Intrinsics.checkNotNullParameter(mAHeaderHelper, "<set-?>");
        this.snowballHeader = mAHeaderHelper;
    }

    public final void setViewModelFactory(@NotNull MAViewModelFactory<OrionIndividualRoutingViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
