package com.disney.wdpro.media_player_lib.banner.fragment;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.media_player_lib.R$style;
import com.disney.wdpro.media_player_lib.banner.BannerController;
import com.disney.wdpro.media_player_lib.banner.BannerViewModel;
import com.disney.wdpro.media_player_lib.banner.BaseBanner;
import com.disney.wdpro.media_player_lib.banner.SimpleBanner;
import com.disney.wdpro.media_player_lib.banner.adapter.imp.ModelFullAdapter;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.controller.albumIndicator.AlbumIndicatorController;
import com.disney.wdpro.media_player_lib.banner.controller.video.VideoController;
import com.disney.wdpro.media_player_lib.banner.listener.BannerClickListener;
import com.disney.wdpro.media_player_lib.banner.util.FullScreenUtils;
import com.disney.wdpro.media_player_lib.banner.videoPlayer.BannerPreloadManager;
import com.disney.wdpro.media_player_lib.controller.StandardVideoController;
import com.disney.wdpro.media_player_lib.databinding.FragmentBannerDialogBinding;
import com.disney.wdpro.media_player_lib.player.VideoViewManager;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ,2\u00020\u00012\u00020\u0002:\u0001,B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J$\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u001e\u001a\u00020\u0015H\u0016J\u001a\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u0015H\u0002J\n\u0010%\u001a\u0004\u0018\u00010&H\u0002J\b\u0010'\u001a\u00020\u0002H\u0002J\u0010\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020\u0015H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/disney/wdpro/media_player_lib/banner/fragment/BannerDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "Lcom/disney/wdpro/media_player_lib/controller/StandardVideoController$OnBackPressedListener;", "<init>", "()V", "viewBinding", "Lcom/disney/wdpro/media_player_lib/databinding/FragmentBannerDialogBinding;", "bannerViewModel", "Lcom/disney/wdpro/media_player_lib/banner/BannerViewModel;", "preloadManager", "Lcom/disney/wdpro/media_player_lib/banner/videoPlayer/BannerPreloadManager;", "initControllerList", "", "Lcom/disney/wdpro/media_player_lib/banner/BannerController;", "pageTransformer", "Landroidx/viewpager2/widget/ViewPager2$PageTransformer;", "isHorizontalScreen", "", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onBack", "onViewCreated", "view", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "initAlbumIndicatorController", "getAlbumIndicatorController", "Lcom/disney/wdpro/media_player_lib/banner/controller/albumIndicator/AlbumIndicatorController;", "getOnBackPressedListener", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onDestroy", "Companion", "shdr-media-player-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BannerDialogFragment extends DialogFragment implements StandardVideoController.OnBackPressedListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private AnalyticsHelper analyticsHelper;
    private BannerViewModel bannerViewModel;
    private final List<BannerController> initControllerList = new ArrayList();
    private boolean isHorizontalScreen;
    private ViewPager2.PageTransformer pageTransformer;
    private BannerPreloadManager preloadManager;
    private FragmentBannerDialogBinding viewBinding;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ BannerDialogFragment getInstance$default(Companion companion, BannerPreloadManager bannerPreloadManager, List list, ViewPager2.PageTransformer pageTransformer, BannerViewModel bannerViewModel, AnalyticsHelper analyticsHelper, int i, Object obj) {
            if ((i & 1) != 0) {
                bannerPreloadManager = null;
            }
            if ((i & 2) != 0) {
                list = CollectionsKt.mutableListOf(new VideoController(), new AlbumIndicatorController());
            }
            if ((i & 4) != 0) {
                pageTransformer = null;
            }
            if ((i & 8) != 0) {
                bannerViewModel = null;
            }
            return companion.getInstance(bannerPreloadManager, list, pageTransformer, bannerViewModel, analyticsHelper);
        }

        public final BannerDialogFragment getInstance(BannerPreloadManager bannerPreloadManager, AnalyticsHelper analyticsHelper) {
            Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
            return getInstance$default(this, bannerPreloadManager, null, null, null, analyticsHelper, 14, null);
        }

        public final BannerDialogFragment getInstance(BannerPreloadManager bannerPreloadManager, List initBannerControllers, ViewPager2.PageTransformer pageTransformer, BannerViewModel bannerViewModel, AnalyticsHelper analyticsHelper) {
            Intrinsics.checkNotNullParameter(initBannerControllers, "initBannerControllers");
            Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
            BannerDialogFragment bannerDialogFragment = new BannerDialogFragment();
            bannerDialogFragment.analyticsHelper = analyticsHelper;
            bannerDialogFragment.preloadManager = bannerPreloadManager;
            bannerDialogFragment.initControllerList.addAll(initBannerControllers);
            if (bannerViewModel != null) {
                bannerDialogFragment.bannerViewModel = bannerViewModel;
            }
            return bannerDialogFragment;
        }
    }

    private final AlbumIndicatorController getAlbumIndicatorController() {
        for (BannerController bannerController : this.initControllerList) {
            if (bannerController instanceof AlbumIndicatorController) {
                return (AlbumIndicatorController) bannerController;
            }
        }
        return null;
    }

    public static final BannerDialogFragment getInstance(BannerPreloadManager bannerPreloadManager, AnalyticsHelper analyticsHelper) {
        return INSTANCE.getInstance(bannerPreloadManager, analyticsHelper);
    }

    private final StandardVideoController.OnBackPressedListener getOnBackPressedListener() {
        return this;
    }

    private final void initAlbumIndicatorController() {
        AlbumIndicatorController albumIndicatorController = getAlbumIndicatorController();
        if (albumIndicatorController != null) {
            BannerViewModel bannerViewModel = this.bannerViewModel;
            if (bannerViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerViewModel");
                bannerViewModel = null;
            }
            albumIndicatorController.setBannerViewModel(bannerViewModel);
        }
        AlbumIndicatorController albumIndicatorController2 = getAlbumIndicatorController();
        if (albumIndicatorController2 != null) {
            albumIndicatorController2.setAnalyticsHelper(this.analyticsHelper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void onCreateView$lambda$2(BannerDialogFragment bannerDialogFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (bannerDialogFragment.isHorizontalScreen) {
            FullScreenUtils fullScreenUtils = FullScreenUtils.INSTANCE;
            ComponentActivity componentActivityRequireActivity = bannerDialogFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(componentActivityRequireActivity, "requireActivity(...)");
            fullScreenUtils.setScreenOrientation(componentActivityRequireActivity, 1);
        } else {
            bannerDialogFragment.requireActivity().onBackPressed();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.disney.wdpro.media_player_lib.controller.StandardVideoController.OnBackPressedListener
    public void onBack() {
        FullScreenUtils fullScreenUtils = FullScreenUtils.INSTANCE;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        if (fullScreenUtils.isVerticalScree(resources)) {
            requireActivity().onBackPressed();
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        boolean z = newConfig.orientation == 2;
        this.isHorizontalScreen = z;
        if (z) {
            FullScreenUtils fullScreenUtils = FullScreenUtils.INSTANCE;
            Window window = requireActivity().getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            fullScreenUtils.hideSystemBar(window);
        } else {
            FullScreenUtils fullScreenUtils2 = FullScreenUtils.INSTANCE;
            Window window2 = requireActivity().getWindow();
            Intrinsics.checkNotNullExpressionValue(window2, "getWindow(...)");
            fullScreenUtils2.showSystemBar(window2);
        }
        AlbumIndicatorController albumIndicatorController = getAlbumIndicatorController();
        if (albumIndicatorController != null) {
            albumIndicatorController.setViewFullScreenShow(this.isHorizontalScreen);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, R$style.Dialog_FullScreen);
        if (this.bannerViewModel == null) {
            BannerViewModel bannerViewModel = getParentFragment() != null ? (BannerViewModel) ViewModelProviders.of(requireParentFragment()).get(BannerViewModel.class) : (BannerViewModel) ViewModelProviders.of(requireActivity()).get(BannerViewModel.class);
            Intrinsics.checkNotNull(bannerViewModel);
            bannerViewModel.setIsFullModel(true);
            Integer backUpOrientation = bannerViewModel.getBackUpOrientation();
            if (backUpOrientation == null) {
                backUpOrientation = Integer.valueOf(requireActivity().getRequestedOrientation());
            }
            bannerViewModel.setBackUpOrientation(backUpOrientation);
            this.bannerViewModel = bannerViewModel;
        }
        VideoViewManager.instance().setPlayOnMobileNetwork(true);
        initAlbumIndicatorController();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentBannerDialogBinding fragmentBannerDialogBindingInflate = FragmentBannerDialogBinding.inflate(inflater, container, false);
        this.viewBinding = fragmentBannerDialogBindingInflate;
        FragmentBannerDialogBinding fragmentBannerDialogBinding = null;
        if (fragmentBannerDialogBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentBannerDialogBindingInflate = null;
        }
        SimpleBanner simpleBanner = fragmentBannerDialogBindingInflate.dialogBanner;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BaseBanner.bindLifecycleOwner$default(simpleBanner, viewLifecycleOwner, false, 2, null);
        BannerViewModel bannerViewModel = this.bannerViewModel;
        if (bannerViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerViewModel");
            bannerViewModel = null;
        }
        List bannerData = bannerViewModel.getBannerData();
        BannerViewModel bannerViewModel2 = this.bannerViewModel;
        if (bannerViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerViewModel");
            bannerViewModel2 = null;
        }
        simpleBanner.setAdapter(new ModelFullAdapter(bannerData, bannerViewModel2, getOnBackPressedListener()), simpleBanner.getPreloadManager());
        BannerViewModel bannerViewModel3 = this.bannerViewModel;
        if (bannerViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerViewModel");
            bannerViewModel3 = null;
        }
        BaseBanner.setCurrentItem$default(simpleBanner, bannerViewModel3.getCurrentPosition(), false, 2, null);
        BannerViewModel bannerViewModel4 = this.bannerViewModel;
        if (bannerViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerViewModel");
            bannerViewModel4 = null;
        }
        simpleBanner.setLoop(bannerViewModel4.isLoop());
        BannerController[] bannerControllerArr = (BannerController[]) this.initControllerList.toArray(new BannerController[0]);
        simpleBanner.attachController(true, (BannerController[]) Arrays.copyOf(bannerControllerArr, bannerControllerArr.length));
        simpleBanner.setBackgroundColor(-16777216);
        simpleBanner.getCurrentPageView2().setPageTransformer(this.pageTransformer);
        FragmentBannerDialogBinding fragmentBannerDialogBinding2 = this.viewBinding;
        if (fragmentBannerDialogBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentBannerDialogBinding2 = null;
        }
        fragmentBannerDialogBinding2.btnClose.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.media_player_lib.banner.fragment.BannerDialogFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BannerDialogFragment.onCreateView$lambda$2(this.f$0, view);
            }
        });
        FragmentBannerDialogBinding fragmentBannerDialogBinding3 = this.viewBinding;
        if (fragmentBannerDialogBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentBannerDialogBinding3 = null;
        }
        fragmentBannerDialogBinding3.dialogBanner.setOnClickListener(new BannerClickListener() { // from class: com.disney.wdpro.media_player_lib.banner.fragment.BannerDialogFragment.onCreateView.3
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.disney.wdpro.media_player_lib.banner.listener.BannerClickListener
            public void onClick(View target, BannerDataBean data, int i) {
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(data, "data");
                if (BannerDialogFragment.this.isHorizontalScreen) {
                    FullScreenUtils fullScreenUtils = FullScreenUtils.INSTANCE;
                    ComponentActivity componentActivityRequireActivity = BannerDialogFragment.this.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(componentActivityRequireActivity, "requireActivity(...)");
                    fullScreenUtils.setScreenOrientation(componentActivityRequireActivity, 1);
                }
                BannerDialogFragment.this.requireActivity().onBackPressed();
            }
        });
        FragmentBannerDialogBinding fragmentBannerDialogBinding4 = this.viewBinding;
        if (fragmentBannerDialogBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentBannerDialogBinding = fragmentBannerDialogBinding4;
        }
        FrameLayout root = fragmentBannerDialogBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        BannerViewModel bannerViewModel = this.bannerViewModel;
        if (bannerViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerViewModel");
            bannerViewModel = null;
        }
        bannerViewModel.postIsFullModel(false);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        BannerViewModel bannerViewModel = this.bannerViewModel;
        BannerViewModel bannerViewModel2 = null;
        if (bannerViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerViewModel");
            bannerViewModel = null;
        }
        FragmentBannerDialogBinding fragmentBannerDialogBinding = this.viewBinding;
        if (fragmentBannerDialogBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentBannerDialogBinding = null;
        }
        bannerViewModel.setCurrentPosition(fragmentBannerDialogBinding.dialogBanner.getCurrentPosition());
        BannerViewModel bannerViewModel3 = this.bannerViewModel;
        if (bannerViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerViewModel");
        } else {
            bannerViewModel2 = bannerViewModel3;
        }
        Integer backUpOrientation = bannerViewModel2.getBackUpOrientation();
        if (backUpOrientation != null) {
            requireActivity().setRequestedOrientation(backUpOrientation.intValue());
        }
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        FragmentTrackHelper.trackOnHiddenChanged(this, z);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @SensorsDataInstrumented
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.addFlags(8);
        }
        com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z);
    }
}
