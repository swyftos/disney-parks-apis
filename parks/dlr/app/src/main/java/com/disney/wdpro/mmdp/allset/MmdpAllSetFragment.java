package com.disney.wdpro.mmdp.allset;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.allset.adapter.AllSetAdapter;
import com.disney.wdpro.mmdp.allset.di.MmdpAllSetFragmentModule;
import com.disney.wdpro.mmdp.common.MmdpBaseFragment;
import com.disney.wdpro.mmdp.common.adapter.decorator.StickyFooterItemDecoration;
import com.disney.wdpro.mmdp.common.analytics.model.MmdpAnalyticsPass;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.custom_views.lottie_video.MmdpLottieVideoView;
import com.disney.wdpro.mmdp.common.ext.KotlinExtKt;
import com.disney.wdpro.mmdp.common.viewmodel.HeaderActions;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelExtensionsKt;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelFactory;
import com.disney.wdpro.mmdp.data.model.common.MmdpAnimationContent;
import com.disney.wdpro.mmdp.databinding.MmdpAllSetFragmentBinding;
import com.disney.wdpro.mmdp.di.header.MmdpActivityComponentProvider;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 :2\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\b\u0010/\u001a\u000200H\u0014J\u0012\u00101\u001a\u0002022\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\b\u00103\u001a\u000202H\u0014J\b\u00104\u001a\u000202H\u0002J\b\u00105\u001a\u000202H\u0002J\u0012\u00106\u001a\u0002022\b\u00107\u001a\u0004\u0018\u000108H\u0002J\b\u00109\u001a\u000202H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R.\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018j\u0002`\u001b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\"\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b#\u0010$¨\u0006;"}, d2 = {"Lcom/disney/wdpro/mmdp/allset/MmdpAllSetFragment;", "Lcom/disney/wdpro/mmdp/common/MmdpBaseFragment;", "<init>", "()V", "headerActions", "Lcom/disney/wdpro/mmdp/common/viewmodel/HeaderActions;", "getHeaderActions$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/common/viewmodel/HeaderActions;", "setHeaderActions$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/viewmodel/HeaderActions;)V", "mmdpAllSetViewModelFactory", "Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "Lcom/disney/wdpro/mmdp/allset/MmdpAllSetViewModel;", "getMmdpAllSetViewModelFactory$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "setMmdpAllSetViewModelFactory$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;)V", "allSetAdapter", "Lcom/disney/wdpro/mmdp/allset/adapter/AllSetAdapter;", "getAllSetAdapter$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/allset/adapter/AllSetAdapter;", "setAllSetAdapter$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/allset/adapter/AllSetAdapter;)V", "errorBannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpErrorBannerMessagesDataSource;", "Lcom/disney/wdpro/mmdp/common/typealisases/MmdpErrorBannerFactory;", "getErrorBannerFactory$mmdp_lib_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setErrorBannerFactory$mmdp_lib_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "binding", "Lcom/disney/wdpro/mmdp/databinding/MmdpAllSetFragmentBinding;", "mmdpAllSetFragmentViewModel", "getMmdpAllSetFragmentViewModel", "()Lcom/disney/wdpro/mmdp/allset/MmdpAllSetViewModel;", "mmdpAllSetFragmentViewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "layoutId", "", "onActivityCreated", "", "initDependencyInjection", "initViews", "initViewModel", "handleUiState", "state", "Lcom/disney/wdpro/mmdp/allset/MmdpAllSetViewModel$UiState;", "onDestroyView", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpAllSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpAllSetFragment.kt\ncom/disney/wdpro/mmdp/allset/MmdpAllSetFragment\n+ 2 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,136:1\n41#2,2:137\n29#2:139\n43#2:140\n13#2,3:141\n16#2:145\n13#3:144\n*S KotlinDebug\n*F\n+ 1 MmdpAllSetFragment.kt\ncom/disney/wdpro/mmdp/allset/MmdpAllSetFragment\n*L\n93#1:137,2\n93#1:139\n93#1:140\n51#1:141,3\n51#1:145\n51#1:144\n*E\n"})
public final class MmdpAllSetFragment extends MmdpBaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String PASS_INFORMATION_KEY = "PASS_INFORMATION_KEY";

    @NotNull
    private static final String TAG = "TAG_ALL_SET_FRAGMENT";

    @Inject
    public AllSetAdapter allSetAdapter;

    @Nullable
    private MmdpAllSetFragmentBinding binding;

    @Inject
    public BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> errorBannerFactory;

    @Inject
    public HeaderActions headerActions;

    /* JADX INFO: renamed from: mmdpAllSetFragmentViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mmdpAllSetFragmentViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.mmdp.allset.a
        public final Object invoke() {
            return MmdpAllSetFragment.mmdpAllSetFragmentViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public ViewModelFactory<MmdpAllSetViewModel> mmdpAllSetViewModelFactory;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/mmdp/allset/MmdpAllSetFragment$Companion;", "", "<init>", "()V", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "passInformationList", "", "Lcom/disney/wdpro/mmdp/common/analytics/model/MmdpAnalyticsPass;", "TAG", "", MmdpAllSetFragment.PASS_INFORMATION_KEY, "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(@NotNull List<MmdpAnalyticsPass> passInformationList) {
            Intrinsics.checkNotNullParameter(passInformationList, "passInformationList");
            MmdpAllSetFragment mmdpAllSetFragment = new MmdpAllSetFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList(MmdpAllSetFragment.PASS_INFORMATION_KEY, new ArrayList<>(passInformationList));
            mmdpAllSetFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(mmdpAllSetFragment).p(MmdpAllSetFragment.TAG).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    private final MmdpAllSetViewModel getMmdpAllSetFragmentViewModel() {
        return (MmdpAllSetViewModel) this.mmdpAllSetFragmentViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleUiState(MmdpAllSetViewModel.UiState state) throws NoWhenBranchMatchedException {
        MmdpAllSetFragmentBinding mmdpAllSetFragmentBinding;
        MmdpLottieVideoView mmdpLottieVideoView;
        if (state != null) {
            if (!(state instanceof MmdpAllSetViewModel.UiState.ScreenInfoRetrieved)) {
                if (!Intrinsics.areEqual(state, MmdpAllSetViewModel.UiState.ErrorRetrievingCMS.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                BannerFactory.showBannerForMessageType$default(getErrorBannerFactory$mmdp_lib_release(), new MmdpUiErrors.General(false, 1, null), (Function1) null, 2, (Object) null);
                return;
            }
            MmdpAllSetViewModel.UiState.ScreenInfoRetrieved screenInfoRetrieved = (MmdpAllSetViewModel.UiState.ScreenInfoRetrieved) state;
            getHeaderActions$mmdp_lib_release().updateTitle(screenInfoRetrieved.getTitle().getText());
            getHeaderActions$mmdp_lib_release().updateTitleContentDescription(screenInfoRetrieved.getTitle().getAccessibilityText());
            getAllSetAdapter$mmdp_lib_release().setItemsAndNotify(screenInfoRetrieved.getViewTypes());
            MmdpAnimationContent animationAsset = screenInfoRetrieved.getAnimationAsset();
            if (animationAsset == null || (mmdpAllSetFragmentBinding = this.binding) == null || (mmdpLottieVideoView = mmdpAllSetFragmentBinding.lottieVideoView) == null) {
                return;
            }
            u lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            MmdpLottieVideoView.init$default(mmdpLottieVideoView, lifecycle, animationAsset.getUrl(), animationAsset.getType(), animationAsset.getRepeatMode(), animationAsset.getContentDescription(), 0, 32, null);
        }
    }

    private final void initViewModel() {
        List<MmdpAnalyticsPass> listEmptyList;
        ArrayList parcelableArrayList;
        m0<MmdpAllSetViewModel.UiState> uiState = getMmdpAllSetFragmentViewModel().getUiState();
        ViewModelExtensionsKt.unObserve(this, uiState);
        uiState.observe(this, new s0() { // from class: com.disney.wdpro.mmdp.allset.MmdpAllSetFragment$initViewModel$$inlined$reObserve$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) throws NoWhenBranchMatchedException {
                this.this$0.handleUiState((MmdpAllSetViewModel.UiState) t);
            }
        });
        MmdpAllSetViewModel mmdpAllSetFragmentViewModel = getMmdpAllSetFragmentViewModel();
        Bundle arguments = getArguments();
        if (arguments == null || (parcelableArrayList = arguments.getParcelableArrayList(PASS_INFORMATION_KEY)) == null || (listEmptyList = CollectionsKt.toList(parcelableArrayList)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        mmdpAllSetFragmentViewModel.startFlow(listEmptyList);
    }

    private final void initViews() {
        RecyclerView recyclerView;
        getHeaderActions$mmdp_lib_release().showTitle(true);
        MmdpAllSetFragmentBinding mmdpAllSetFragmentBinding = this.binding;
        if (mmdpAllSetFragmentBinding == null || (recyclerView = mmdpAllSetFragmentBinding.recyclerView) == null) {
            return;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setHasFixedSize(true);
        recyclerView.setFocusable(false);
        recyclerView.addItemDecoration(new StickyFooterItemDecoration());
        recyclerView.setAdapter(getAllSetAdapter$mmdp_lib_release());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MmdpAllSetViewModel mmdpAllSetFragmentViewModel_delegate$lambda$0(MmdpAllSetFragment mmdpAllSetFragment) {
        return (MmdpAllSetViewModel) v1.d(mmdpAllSetFragment, mmdpAllSetFragment.getMmdpAllSetViewModelFactory$mmdp_lib_release()).a(MmdpAllSetViewModel.class);
    }

    @NotNull
    public final AllSetAdapter getAllSetAdapter$mmdp_lib_release() {
        AllSetAdapter allSetAdapter = this.allSetAdapter;
        if (allSetAdapter != null) {
            return allSetAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("allSetAdapter");
        return null;
    }

    @NotNull
    public final BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> getErrorBannerFactory$mmdp_lib_release() {
        BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> bannerFactory = this.errorBannerFactory;
        if (bannerFactory != null) {
            return bannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("errorBannerFactory");
        return null;
    }

    @NotNull
    public final HeaderActions getHeaderActions$mmdp_lib_release() {
        HeaderActions headerActions = this.headerActions;
        if (headerActions != null) {
            return headerActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerActions");
        return null;
    }

    @NotNull
    public final ViewModelFactory<MmdpAllSetViewModel> getMmdpAllSetViewModelFactory$mmdp_lib_release() {
        ViewModelFactory<MmdpAllSetViewModel> viewModelFactory = this.mmdpAllSetViewModelFactory;
        if (viewModelFactory != null) {
            return viewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mmdpAllSetViewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    protected void initDependencyInjection() {
        MmdpActivityComponentProvider activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.mmdp.di.header.MmdpActivityComponentProvider");
        activity.getActivitySubComponent().allSetFragmentComponent().allSetModule(new MmdpAllSetFragmentModule(this)).build().inject(this);
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    protected int layoutId() {
        return R.layout.mmdp_all_set_fragment;
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        initViews();
        initViewModel();
        getHeaderActions$mmdp_lib_release().showCloseNavigationIcon(false);
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        MmdpAllSetFragmentBinding mmdpAllSetFragmentBindingInflate = MmdpAllSetFragmentBinding.inflate(inflater, container, false);
        this.binding = mmdpAllSetFragmentBindingInflate;
        if (mmdpAllSetFragmentBindingInflate != null) {
            return mmdpAllSetFragmentBindingInflate.getRoot();
        }
        return null;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    public final void setAllSetAdapter$mmdp_lib_release(@NotNull AllSetAdapter allSetAdapter) {
        Intrinsics.checkNotNullParameter(allSetAdapter, "<set-?>");
        this.allSetAdapter = allSetAdapter;
    }

    public final void setErrorBannerFactory$mmdp_lib_release(@NotNull BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.errorBannerFactory = bannerFactory;
    }

    public final void setHeaderActions$mmdp_lib_release(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }

    public final void setMmdpAllSetViewModelFactory$mmdp_lib_release(@NotNull ViewModelFactory<MmdpAllSetViewModel> viewModelFactory) {
        Intrinsics.checkNotNullParameter(viewModelFactory, "<set-?>");
        this.mmdpAllSetViewModelFactory = viewModelFactory;
    }
}
