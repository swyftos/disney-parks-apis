package com.disney.cruise.disneycruise.feature.dmuster;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.collection.SparseArrayCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.cache.AppFlowControlPreferences;
import com.disney.cruise.disneycruise.feature.dmuster.di.MusterDrillModule;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.adapter.BlankSpaceDelegate;
import com.go.disney.disneycruise.common.adapter.ButtonsLayoutViewDA;
import com.go.disney.disneycruise.common.adapter.CommonGridDA;
import com.go.disney.disneycruise.common.adapter.CommonHorizontalSeparatorDA;
import com.go.disney.disneycruise.common.adapter.CommonHorizontalSeparatorFixedSpacingDA;
import com.go.disney.disneycruise.common.adapter.InlineVideoPlayerDA;
import com.go.disney.disneycruise.common.adapter.LoaderBorderRoundedDA;
import com.go.disney.disneycruise.common.adapter.MessageWithIconViewDA;
import com.go.disney.disneycruise.common.adapter.MusterDrillTitleStatusDescriptionDA;
import com.go.disney.disneycruise.common.adapter.MusterMoreInfoDA;
import com.go.disney.disneycruise.common.adapter.MusterStationDescriptionCardDA;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.common.ext.ViewUtils;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.templates.Template210;
import com.go.disney.disneycruise.common.view.CommonLottieView;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.app.BaseFragment;
import com.go.disney.disneycruise.onboard.data.muster.MusterDrillManager;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapperUtilsKt;
import com.go.disney.disneycruise.sdui.view.GenericServiceDrivenScreenState;
import com.go.disney.disneycruise.sdui.view.Template42PageFragment;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.google.android.material.appbar.AppBarLayout;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MusterLandingFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \\2\u00020\u00012\u00020\u0002:\u0001\\B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0019\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00052\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J-\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u00020\u00052\u0006\u0010(\u001a\u00020%2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b+\u0010 J\u0017\u0010-\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u001dH\u0016¢\u0006\u0004\b-\u0010 J\r\u0010.\u001a\u00020\u0005¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u00020\u0005H\u0016¢\u0006\u0004\b/\u0010\u0004J\u000f\u00100\u001a\u00020\u0005H\u0016¢\u0006\u0004\b0\u0010\u0004J\u000f\u00101\u001a\u00020\u0005H\u0016¢\u0006\u0004\b1\u0010\u0004J\u000f\u00102\u001a\u00020\u0005H\u0014¢\u0006\u0004\b2\u0010\u0004J\u000f\u00103\u001a\u00020\u0005H\u0016¢\u0006\u0004\b3\u0010\u0004J\u0019\u00106\u001a\u00020\u00052\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b6\u00107J\u0019\u00108\u001a\u00020\u00052\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b8\u00107J\u0019\u00109\u001a\u00020\u00052\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b9\u00107J\u000f\u0010:\u001a\u00020\u0005H\u0016¢\u0006\u0004\b:\u0010\u0004R(\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0016\u0010D\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u001b\u0010J\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0016\u0010L\u001a\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010N\u001a\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010MR\u0016\u0010O\u001a\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010MR\u0018\u0010Q\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010W\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[¨\u0006]"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingFragment;", "Lcom/go/disney/disneycruise/onboard/app/BaseFragment;", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingAdapter$DelegateListener;", "<init>", "()V", "", "initCloseButton", "disableScrollingTemporarily", "clearView", "observeViewModels", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenScreenState;", "screenState", "handleScreenState", "(Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenScreenState;)V", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;", "header", "buildHeader", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;)V", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", OnBoardMetricsAnalyticsConstants.SECTIONS, "buildSections", "(Ljava/util/List;)V", "handleRecyclerViewEvents", "setupRecyclerView", "", "deepLink", "navigateWithDeepLink", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "outState", "onSaveInstanceState", "onNewIntent", "onStop", "onResume", "onStart", "trackState", "onBackPressed", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "action", "onMusterStationCardEvent", "(Lcom/go/disney/disneycruise/common/model/ActionEvent;)V", "onPreviewVideoEvent", "onButtonEvent", "onErrorBannerRetry", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingViewModel;", "musterLandingViewModelFactory", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "getMusterLandingViewModelFactory", "()Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "setMusterLandingViewModelFactory", "(Lcom/go/disney/disneycruise/common/DclViewModelFactory;)V", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingAdapter;", "contentAdapter", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingAdapter;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingViewModel;", "viewModel", "", "canScrollVertically", "Z", "isLoading", "hasSavedState", "Lcom/go/disney/disneycruise/common/view/CommonLottieView;", "cardMusterHeader", "Lcom/go/disney/disneycruise/common/view/CommonLottieView;", "Landroidx/recyclerview/widget/RecyclerView;", "landingMustercontent", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/widget/TextView;", "whiteCloseButton", "Landroid/widget/TextView;", "Lcom/google/android/material/appbar/AppBarLayout;", "musterLandingAppBarLayout", "Lcom/google/android/material/appbar/AppBarLayout;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMusterLandingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MusterLandingFragment.kt\ncom/disney/cruise/disneycruise/feature/dmuster/MusterLandingFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,335:1\n11#2,3:336\n14#2:340\n11#3:339\n1#4:341\n*S KotlinDebug\n*F\n+ 1 MusterLandingFragment.kt\ncom/disney/cruise/disneycruise/feature/dmuster/MusterLandingFragment\n*L\n66#1:336,3\n66#1:340\n66#1:339\n*E\n"})
public final class MusterLandingFragment extends BaseFragment implements MusterLandingAdapter.DelegateListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private CommonLottieView cardMusterHeader;
    private MusterLandingAdapter contentAdapter;
    private boolean hasSavedState;
    private boolean isLoading;
    private RecyclerView landingMustercontent;
    private AppBarLayout musterLandingAppBarLayout;

    @Inject
    public DclViewModelFactory<MusterLandingViewModel> musterLandingViewModelFactory;
    private TextView whiteCloseButton;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.disney.cruise.disneycruise.feature.dmuster.MusterLandingFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MusterLandingFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });
    private boolean canScrollVertically = true;

    @JvmStatic
    public static final NavigationEntry<?> getNavigationEntry() {
        return INSTANCE.getNavigationEntry();
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment
    protected void trackState() {
    }

    public final DclViewModelFactory<MusterLandingViewModel> getMusterLandingViewModelFactory() {
        DclViewModelFactory<MusterLandingViewModel> dclViewModelFactory = this.musterLandingViewModelFactory;
        if (dclViewModelFactory != null) {
            return dclViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("musterLandingViewModelFactory");
        return null;
    }

    private final MusterLandingViewModel getViewModel() {
        return (MusterLandingViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MusterLandingViewModel viewModel_delegate$lambda$0(MusterLandingFragment musterLandingFragment) {
        return (MusterLandingViewModel) ViewModelProviders.of(musterLandingFragment, musterLandingFragment.getMusterLandingViewModelFactory()).get(MusterLandingViewModel.class);
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        DclApplication dclApplication = (DclApplication) application;
        DclOnBoardAuthenticationComponent dclOnBoardAuthenticationComponent = dclApplication.getDclOnBoardAuthenticationComponent();
        MusterDrillManager musterDrillManagerProvideMusterDrillManager = dclApplication.getDclOnBoardCommonsComponent().provideMusterDrillManager();
        Intrinsics.checkNotNullExpressionValue(musterDrillManagerProvideMusterDrillManager, "provideMusterDrillManager(...)");
        OnBoardDclRouter onBoardDclRouterProvideOnBoardDclRouter = dclApplication.getDclOnBoardCommonsComponent().provideOnBoardDclRouter();
        Intrinsics.checkNotNullExpressionValue(onBoardDclRouterProvideOnBoardDclRouter, "provideOnBoardDclRouter(...)");
        ResourceProvider resourceProviderProvideResourcesProvider = dclApplication.getDclCommonsComponent().provideResourcesProvider();
        Intrinsics.checkNotNullExpressionValue(resourceProviderProvideResourcesProvider, "provideResourcesProvider(...)");
        AppFlowControlPreferences appFlowControlPreferences = AppFlowControlPreferences.getInstance();
        Intrinsics.checkNotNullExpressionValue(appFlowControlPreferences, "getInstance(...)");
        dclOnBoardAuthenticationComponent.plus(new MusterDrillModule(musterDrillManagerProvideMusterDrillManager, onBoardDclRouterProvideOnBoardDclRouter, resourceProviderProvideResourcesProvider, appFlowControlPreferences)).inject(this);
        this.contentAdapter = new MusterLandingAdapter(this);
        MusterLandingAdapter musterLandingAdapter = null;
        SparseArrayCompat<DelegateAdapter<?, ?>> sparseArrayCompat = new SparseArrayCompat<>(0, 1, null);
        sparseArrayCompat.put(118, new BlankSpaceDelegate());
        sparseArrayCompat.put(136, new MusterDrillTitleStatusDescriptionDA());
        sparseArrayCompat.put(156, new CommonHorizontalSeparatorDA());
        sparseArrayCompat.put(157, new CommonHorizontalSeparatorFixedSpacingDA());
        MusterLandingAdapter musterLandingAdapter2 = this.contentAdapter;
        if (musterLandingAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            musterLandingAdapter2 = null;
        }
        sparseArrayCompat.put(135, new MusterStationDescriptionCardDA(musterLandingAdapter2));
        MusterLandingAdapter musterLandingAdapter3 = this.contentAdapter;
        if (musterLandingAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            musterLandingAdapter3 = null;
        }
        sparseArrayCompat.put(142, new InlineVideoPlayerDA(musterLandingAdapter3));
        MusterLandingAdapter musterLandingAdapter4 = this.contentAdapter;
        if (musterLandingAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            musterLandingAdapter4 = null;
        }
        sparseArrayCompat.put(127, new ButtonsLayoutViewDA(musterLandingAdapter4));
        sparseArrayCompat.put(141, new MusterMoreInfoDA());
        sparseArrayCompat.put(155, new CommonGridDA(sparseArrayCompat));
        sparseArrayCompat.put(131, new MessageWithIconViewDA());
        sparseArrayCompat.put(154, new LoaderBorderRoundedDA());
        MusterLandingAdapter musterLandingAdapter5 = this.contentAdapter;
        if (musterLandingAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
        } else {
            musterLandingAdapter = musterLandingAdapter5;
        }
        musterLandingAdapter.registerDelegates(sparseArrayCompat);
        if (savedInstanceState != null) {
            this.hasSavedState = savedInstanceState.getBoolean("SAVED_STATE", false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_dmuster_landing, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.cardMusterHeader = (CommonLottieView) view.findViewById(R$id.cardMusterHeader);
        this.landingMustercontent = (RecyclerView) view.findViewById(R$id.landingMustercontent);
        this.whiteCloseButton = (TextView) view.findViewById(R$id.whiteCloseButton);
        this.musterLandingAppBarLayout = (AppBarLayout) view.findViewById(R$id.musterLandingAppBarLayout);
        CommonLottieView commonLottieView = this.cardMusterHeader;
        if (commonLottieView != null) {
            commonLottieView.setPlaceholderImage(R$drawable.ship_placeholder_4_by_3);
        }
        setupRecyclerView();
        initCloseButton();
        handleRecyclerViewEvents();
    }

    private final void initCloseButton() {
        String string;
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString(Template42PageFragment.ARG_PRESENTATION, "")) != null) {
            str = string;
        }
        TextView textView = this.whiteCloseButton;
        if (textView != null) {
            textView.setVisibility(Intrinsics.areEqual("stack", str) ? 0 : 8);
        }
        TextView textView2 = this.whiteCloseButton;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.dmuster.MusterLandingFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MusterLandingFragment.initCloseButton$lambda$2(this.f$0, view);
                }
            });
        }
        TextView textView3 = this.whiteCloseButton;
        if (textView3 != null) {
            ViewUtils.sendPostDelayAccessibilityForFocus(textView3, 250);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initCloseButton$lambda$2(MusterLandingFragment musterLandingFragment, View view) {
        FragmentActivity activity = musterLandingFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        observeViewModels();
        getViewModel().retrieveData(false, this.hasSavedState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("SAVED_STATE", this.hasSavedState);
    }

    public final void onNewIntent() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("REFRESH")) {
            return;
        }
        clearView();
        MusterLandingViewModel.retrieveData$default(getViewModel(), false, false, 3, null);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        CommonLottieView commonLottieView = this.cardMusterHeader;
        if (commonLottieView != null) {
            commonLottieView.cancelAnimation();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getViewModel().checkMustReloadData();
        disableScrollingTemporarily();
    }

    private final void disableScrollingTemporarily() {
        this.canScrollVertically = false;
        new CountDownTimer() { // from class: com.disney.cruise.disneycruise.feature.dmuster.MusterLandingFragment$disableScrollingTemporarily$timer$1
            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
            }

            {
                super(500L, 500L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (this.this$0.isLoading) {
                    return;
                }
                this.this$0.canScrollVertically = true;
            }
        }.start();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        CommonLottieView commonLottieView = this.cardMusterHeader;
        if (commonLottieView != null) {
            commonLottieView.playAnimation();
        }
    }

    private final void clearView() {
        hideServiceErrorBanner();
        CommonLottieView commonLottieView = this.cardMusterHeader;
        if (commonLottieView != null) {
            commonLottieView.setPlaceholderImage(R$drawable.ship_placeholder_4_by_3);
        }
        AppBarLayout appBarLayout = this.musterLandingAppBarLayout;
        if (appBarLayout != null) {
            appBarLayout.setExpanded(true, false);
        }
        MusterLandingAdapter musterLandingAdapter = this.contentAdapter;
        if (musterLandingAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
            musterLandingAdapter = null;
        }
        musterLandingAdapter.clearItemsAndNotify();
    }

    private final void observeViewModels() {
        getViewModel().getScreenStateLiveData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.cruise.disneycruise.feature.dmuster.MusterLandingFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.handleScreenState((GenericServiceDrivenScreenState) obj);
            }
        });
        getViewModel().getDeepLink().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.cruise.disneycruise.feature.dmuster.MusterLandingFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MusterLandingFragment.observeViewModels$lambda$5(this.f$0, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeViewModels$lambda$5(MusterLandingFragment musterLandingFragment, String str) {
        if (str != null) {
            musterLandingFragment.navigateWithDeepLink(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenState(GenericServiceDrivenScreenState screenState) {
        this.canScrollVertically = false;
        this.isLoading = false;
        if (screenState != null) {
            if (screenState instanceof GenericServiceDrivenScreenState.Success) {
                this.canScrollVertically = true;
                this.hasSavedState = true;
                GenericServiceDrivenScreenState.Success success = (GenericServiceDrivenScreenState.Success) screenState;
                buildHeader(success.getHeader());
                buildSections(success.getSections());
                return;
            }
            MusterLandingAdapter musterLandingAdapter = null;
            if (screenState instanceof GenericServiceDrivenScreenState.Loading) {
                this.isLoading = true;
                AppBarLayout appBarLayout = this.musterLandingAppBarLayout;
                if (appBarLayout != null) {
                    appBarLayout.setContentDescription(getString(R$string.landing_page_placeholder_accessibility));
                }
                MusterLandingAdapter musterLandingAdapter2 = this.contentAdapter;
                if (musterLandingAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
                } else {
                    musterLandingAdapter = musterLandingAdapter2;
                }
                musterLandingAdapter.setData(((GenericServiceDrivenScreenState.Loading) screenState).getSections());
                return;
            }
            if (screenState instanceof GenericServiceDrivenScreenState.Error) {
                MusterLandingAdapter musterLandingAdapter3 = this.contentAdapter;
                if (musterLandingAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
                } else {
                    musterLandingAdapter = musterLandingAdapter3;
                }
                musterLandingAdapter.setData(((GenericServiceDrivenScreenState.Error) screenState).getSections());
                showGeneralServiceErrorBanner(true);
                return;
            }
            if (!(screenState instanceof GenericServiceDrivenScreenState.ClearView)) {
                throw new NoWhenBranchMatchedException();
            }
            clearView();
        }
    }

    private final void buildHeader(Template210 header) {
        Media media;
        if (header == null || (media = header.getMedia()) == null || media.getMediaPath() == null) {
            return;
        }
        CommonLottieView commonLottieView = this.cardMusterHeader;
        if (commonLottieView != null) {
            RecyclerViewType rm = GenericSectionsMapperUtilsKt.toRM(header);
            Intrinsics.checkNotNull(rm);
            commonLottieView.render(rm);
        }
        TextView textView = this.whiteCloseButton;
        if (textView == null || textView.getVisibility() != 0) {
            focusOnViewForAccessibility(this.musterLandingAppBarLayout, 250L);
        }
    }

    private final void buildSections(List<? extends RecyclerViewType> sections) {
        if (sections != null) {
            MusterLandingAdapter musterLandingAdapter = this.contentAdapter;
            if (musterLandingAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
                musterLandingAdapter = null;
            }
            musterLandingAdapter.setData(sections);
        }
    }

    private final void handleRecyclerViewEvents() {
        RecyclerView recyclerView = this.landingMustercontent;
        if (recyclerView != null) {
            recyclerView.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: com.disney.cruise.disneycruise.feature.dmuster.MusterLandingFragment.handleRecyclerViewEvents.1
                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public void onRequestDisallowInterceptTouchEvent(boolean disallowIntercept) {
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public void onTouchEvent(RecyclerView rv, MotionEvent e) {
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    Intrinsics.checkNotNullParameter(e, "e");
                    return !MusterLandingFragment.this.canScrollVertically;
                }
            });
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.app.navigation.BackPressHandler
    public void onBackPressed() {
        super.onBackPressed();
        getViewModel().onBackPressed();
    }

    private final void setupRecyclerView() {
        RecyclerView recyclerView = this.landingMustercontent;
        if (recyclerView != null) {
            final Context contextRequireContext = requireContext();
            recyclerView.setLayoutManager(new LinearLayoutManager(contextRequireContext) { // from class: com.disney.cruise.disneycruise.feature.dmuster.MusterLandingFragment$setupRecyclerView$1$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public boolean canScrollVertically() {
                    return this.this$0.canScrollVertically;
                }
            });
            MusterLandingAdapter musterLandingAdapter = this.contentAdapter;
            if (musterLandingAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentAdapter");
                musterLandingAdapter = null;
            }
            recyclerView.setAdapter(musterLandingAdapter);
        }
    }

    @Override // com.disney.cruise.disneycruise.feature.dmuster.MusterLandingAdapter.DelegateListener
    public void onMusterStationCardEvent(ActionEvent action) {
        getViewModel().onActionEvent(action);
    }

    @Override // com.disney.cruise.disneycruise.feature.dmuster.MusterLandingAdapter.DelegateListener
    public void onPreviewVideoEvent(ActionEvent action) {
        getViewModel().onActionEvent(action);
    }

    @Override // com.disney.cruise.disneycruise.feature.dmuster.MusterLandingAdapter.DelegateListener
    public void onButtonEvent(ActionEvent action) {
        getViewModel().onActionEvent(action);
    }

    private final void navigateWithDeepLink(String deepLink) {
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider");
        OnBoardDclRouter onBoardDclRouterProvideOnBoardDclRouter = ((DclOnBoardCommonsComponentProvider) application).getDclOnBoardCommonsComponent().provideOnBoardDclRouter();
        if (getActivity() instanceof NavigationExecutor) {
            NavigationExecutor navigationExecutor = (NavigationExecutor) getActivity();
            Intrinsics.checkNotNull(navigationExecutor);
            Uri uri = Uri.parse(deepLink);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            navigationExecutor.navigate(null, onBoardDclRouterProvideOnBoardDclRouter.getNavigationEntry(uri));
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
        MusterLandingViewModel.retrieveData$default(getViewModel(), false, false, 3, null);
    }

    /* JADX INFO: compiled from: MusterLandingFragment.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0007J\f\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingFragment$Companion;", "", "<init>", "()V", "SAVED_STATE", "", "REFRESH", Template42PageFragment.ARG_PRESENTATION, "TIME_TO_ALLOW_VERTICAL_SCROLL_IN_MILLIS", "", "newInstance", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingFragment;", "refresh", "", "presentation", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final MusterLandingFragment newInstance(boolean refresh, String presentation) {
            Intrinsics.checkNotNullParameter(presentation, "presentation");
            MusterLandingFragment musterLandingFragment = new MusterLandingFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("REFRESH", refresh);
            bundle.putString(Template42PageFragment.ARG_PRESENTATION, presentation);
            musterLandingFragment.setArguments(bundle);
            return musterLandingFragment;
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry() {
            NavigationEntry<Fragment> navigationEntryBuild2 = new FragmentNavigationEntry.Builder(newInstance(false, "")).withContainerId(com.go.disney.disneycruise.R$id.fragment_container).withAnimations(new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left, R$anim.slide_in_from_left, R$anim.slide_out_to_right)).build2();
            Intrinsics.checkNotNullExpressionValue(navigationEntryBuild2, "build(...)");
            return navigationEntryBuild2;
        }
    }
}
