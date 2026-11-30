package com.disney.wdpro.mmdp.learnmore;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.MmdpBaseFragment;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.custom_views.lottie_video.MmdpLottieVideoView;
import com.disney.wdpro.mmdp.common.ext.KotlinExtKt;
import com.disney.wdpro.mmdp.common.navigation.MmdpNavigationEventListener;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelExtensionsKt;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelFactory;
import com.disney.wdpro.mmdp.data.model.common.MmdpAnimationContent;
import com.disney.wdpro.mmdp.databinding.MmdpLearnMoreFragmentBinding;
import com.disney.wdpro.mmdp.di.header.MmdpActivityComponentProvider;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import com.disney.wdpro.mmdp.learnmore.adapter.LearnMoreAdapter;
import com.disney.wdpro.mmdp.learnmore.di.MmdpLearnMoreModule;
import com.disney.wdpro.support.anim.g;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 C2\u00020\u00012\u00020\u0002:\u0001CB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u001f\u0010\u000b\u001a\u00020\u00052\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000e\u0010\u0004J-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004R(\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R2\u00105\u001a\u0012\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020301j\u0002`48\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001b\u0010B\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A¨\u0006D"}, d2 = {"Lcom/disney/wdpro/mmdp/learnmore/MmdpLearnMoreFragment;", "Lcom/disney/wdpro/mmdp/common/MmdpBaseFragment;", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener;", "<init>", "()V", "", "initRecycler", "subscribeToLiveData", "", "Lcom/disney/wdpro/commons/adapter/g;", "viewTypes", "addModelsToTheAdapter", "(Ljava/util/List;)V", "initHeader", "initDependencyInjection", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onStart", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener$NavigationEvent;", "event", "", "onNavigationEvent", "(Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener$NavigationEvent;)Z", "", "layoutId", "()I", "onDestroyView", "Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "Lcom/disney/wdpro/mmdp/learnmore/MmdpLearnMoreViewModel;", "viewModelFactory", "Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "getViewModelFactory$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "setViewModelFactory$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;)V", "Lcom/disney/wdpro/mmdp/learnmore/adapter/LearnMoreAdapter;", "adapter", "Lcom/disney/wdpro/mmdp/learnmore/adapter/LearnMoreAdapter;", "getAdapter$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/learnmore/adapter/LearnMoreAdapter;", "setAdapter$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/learnmore/adapter/LearnMoreAdapter;)V", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpErrorBannerMessagesDataSource;", "Lcom/disney/wdpro/mmdp/common/typealisases/MmdpErrorBannerFactory;", "errorBannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "getErrorBannerFactory$mmdp_lib_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setErrorBannerFactory$mmdp_lib_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "Lcom/disney/wdpro/mmdp/databinding/MmdpLearnMoreFragmentBinding;", "binding", "Lcom/disney/wdpro/mmdp/databinding/MmdpLearnMoreFragmentBinding;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/mmdp/learnmore/MmdpLearnMoreViewModel;", "viewModel", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpLearnMoreFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpLearnMoreFragment.kt\ncom/disney/wdpro/mmdp/learnmore/MmdpLearnMoreFragment\n+ 2 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,140:1\n41#2,2:141\n29#2:143\n43#2:144\n13#2,3:145\n16#2:149\n13#3:148\n*S KotlinDebug\n*F\n+ 1 MmdpLearnMoreFragment.kt\ncom/disney/wdpro/mmdp/learnmore/MmdpLearnMoreFragment\n*L\n83#1:141,2\n83#1:143\n83#1:144\n44#1:145,3\n44#1:149\n44#1:148\n*E\n"})
public final class MmdpLearnMoreFragment extends MmdpBaseFragment implements MmdpNavigationEventListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String TAG = "LEARN_MORE_FRAGMENT";

    @Inject
    public LearnMoreAdapter adapter;

    @Nullable
    private MmdpLearnMoreFragmentBinding binding;

    @Inject
    public BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> errorBannerFactory;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.mmdp.learnmore.a
        public final Object invoke() {
            return MmdpLearnMoreFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public ViewModelFactory<MmdpLearnMoreViewModel> viewModelFactory;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/mmdp/learnmore/MmdpLearnMoreFragment$Companion;", "", "<init>", "()V", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "noPush", "", "TAG", "", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ FragmentNavigationEntry createNavigationEntry$default(Companion companion, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.createNavigationEntry(z);
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(boolean noPush) {
            FragmentNavigationEntry.b bVarWithAnimations = new FragmentNavigationEntry.b(new MmdpLearnMoreFragment()).p(MmdpLearnMoreFragment.TAG).withAnimations(new g());
            if (noPush) {
                bVarWithAnimations.m().l();
            }
            FragmentNavigationEntry fragmentNavigationEntryK = bVarWithAnimations.k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addModelsToTheAdapter(List<? extends com.disney.wdpro.commons.adapter.g> viewTypes) {
        List<? extends com.disney.wdpro.commons.adapter.g> list = viewTypes;
        if (list == null || list.isEmpty()) {
            return;
        }
        getAdapter$mmdp_lib_release().setItemsAndNotify(viewTypes);
    }

    private final MmdpLearnMoreViewModel getViewModel() {
        return (MmdpLearnMoreViewModel) this.viewModel.getValue();
    }

    private final void initHeader() {
        getBaseHeaderActions$mmdp_lib_release().showTitle(true);
        getBaseHeaderActions$mmdp_lib_release().removeRightView();
    }

    private final void initRecycler() {
        MmdpLearnMoreFragmentBinding mmdpLearnMoreFragmentBinding = this.binding;
        if (mmdpLearnMoreFragmentBinding != null) {
            mmdpLearnMoreFragmentBinding.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            mmdpLearnMoreFragmentBinding.recyclerView.setAdapter(getAdapter$mmdp_lib_release());
            mmdpLearnMoreFragmentBinding.recyclerView.setHasFixedSize(true);
        }
    }

    private final void subscribeToLiveData() {
        m0<MmdpLearnMoreViewModel.UiState> uiState = getViewModel().getUiState();
        ViewModelExtensionsKt.unObserve(this, uiState);
        uiState.observe(this, new s0() { // from class: com.disney.wdpro.mmdp.learnmore.MmdpLearnMoreFragment$subscribeToLiveData$$inlined$reObserve$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) throws NoWhenBranchMatchedException {
                MmdpLearnMoreFragmentBinding mmdpLearnMoreFragmentBinding;
                MmdpLottieVideoView mmdpLottieVideoView;
                MmdpLearnMoreViewModel.UiState uiState2 = (MmdpLearnMoreViewModel.UiState) t;
                if (uiState2 != null) {
                    if (!(uiState2 instanceof MmdpLearnMoreViewModel.UiState.ScreenInfoRetrieved)) {
                        if (!(uiState2 instanceof MmdpLearnMoreViewModel.UiState.ErrorRetrievingCMS)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        MmdpLearnMoreViewModel.UiState.ErrorRetrievingCMS errorRetrievingCMS = (MmdpLearnMoreViewModel.UiState.ErrorRetrievingCMS) uiState2;
                        this.this$0.getErrorBannerFactory$mmdp_lib_release().showBannerForMessageType(errorRetrievingCMS.getErrorType(), errorRetrievingCMS.getDismissListener());
                        return;
                    }
                    MmdpLearnMoreViewModel.UiState.ScreenInfoRetrieved screenInfoRetrieved = (MmdpLearnMoreViewModel.UiState.ScreenInfoRetrieved) uiState2;
                    this.this$0.getBaseHeaderActions$mmdp_lib_release().updateTitle(screenInfoRetrieved.getTitle().getText());
                    this.this$0.getBaseHeaderActions$mmdp_lib_release().updateTitleContentDescription(screenInfoRetrieved.getTitle().getAccessibilityText());
                    this.this$0.addModelsToTheAdapter(screenInfoRetrieved.getViewTypes());
                    MmdpAnimationContent animationContent = screenInfoRetrieved.getAnimationContent();
                    if (animationContent == null || (mmdpLearnMoreFragmentBinding = this.this$0.binding) == null || (mmdpLottieVideoView = mmdpLearnMoreFragmentBinding.lottieVideoView) == null) {
                        return;
                    }
                    u lifecycle = this.this$0.getLifecycle();
                    Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                    MmdpLottieVideoView.init$default(mmdpLottieVideoView, lifecycle, animationContent.getUrl(), animationContent.getType(), animationContent.getRepeatMode(), animationContent.getContentDescription(), 0, 32, null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MmdpLearnMoreViewModel viewModel_delegate$lambda$0(MmdpLearnMoreFragment mmdpLearnMoreFragment) {
        return (MmdpLearnMoreViewModel) v1.d(mmdpLearnMoreFragment, mmdpLearnMoreFragment.getViewModelFactory$mmdp_lib_release()).a(MmdpLearnMoreViewModel.class);
    }

    @NotNull
    public final LearnMoreAdapter getAdapter$mmdp_lib_release() {
        LearnMoreAdapter learnMoreAdapter = this.adapter;
        if (learnMoreAdapter != null) {
            return learnMoreAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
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
    public final ViewModelFactory<MmdpLearnMoreViewModel> getViewModelFactory$mmdp_lib_release() {
        ViewModelFactory<MmdpLearnMoreViewModel> viewModelFactory = this.viewModelFactory;
        if (viewModelFactory != null) {
            return viewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    protected void initDependencyInjection() {
        if (getContext() != null) {
            MmdpActivityComponentProvider activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.mmdp.di.header.MmdpActivityComponentProvider");
            activity.getActivitySubComponent().learnMoreFragmentComponent().learnMoreModule(new MmdpLearnMoreModule(this)).build().inject(this);
        }
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    protected int layoutId() {
        return R.layout.mmdp_learn_more_fragment;
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        MmdpLearnMoreFragmentBinding mmdpLearnMoreFragmentBindingInflate = MmdpLearnMoreFragmentBinding.inflate(inflater, container, false);
        this.binding = mmdpLearnMoreFragmentBindingInflate;
        if (mmdpLearnMoreFragmentBindingInflate != null) {
            return mmdpLearnMoreFragmentBindingInflate.getRoot();
        }
        return null;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    @Override // com.disney.wdpro.mmdp.common.navigation.MmdpNavigationEventListener
    public boolean onNavigationEvent(@NotNull MmdpNavigationEventListener.NavigationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getViewModel().onBackPressed(event);
        return false;
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    public void onStart() {
        super.onStart();
        initHeader();
        initRecycler();
        subscribeToLiveData();
        getViewModel().initScreen();
    }

    public final void setAdapter$mmdp_lib_release(@NotNull LearnMoreAdapter learnMoreAdapter) {
        Intrinsics.checkNotNullParameter(learnMoreAdapter, "<set-?>");
        this.adapter = learnMoreAdapter;
    }

    public final void setErrorBannerFactory$mmdp_lib_release(@NotNull BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.errorBannerFactory = bannerFactory;
    }

    public final void setViewModelFactory$mmdp_lib_release(@NotNull ViewModelFactory<MmdpLearnMoreViewModel> viewModelFactory) {
        Intrinsics.checkNotNullParameter(viewModelFactory, "<set-?>");
        this.viewModelFactory = viewModelFactory;
    }
}
