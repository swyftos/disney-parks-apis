package com.disney.cruise.disneycruise.feature.dmuster.map;

import android.app.Application;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Html;
import android.transition.TransitionManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.Target;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.cache.AppFlowControlPreferences;
import com.disney.cruise.disneycruise.db.entities.CheckInFlow;
import com.disney.cruise.disneycruise.feature.dmuster.MusterDrillStatus;
import com.disney.cruise.disneycruise.feature.dmuster.di.MusterDrillModule;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent;
import com.disney.wdpro.support.widget.ProgressWheel;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.common.ext.ViewModelExtensionsKt;
import com.go.disney.disneycruise.data.model.ReportPrefs;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.content.widget.photoview.PhotoViewAttacher;
import com.go.disney.disneycruise.onboard.data.muster.MusterDrillManager;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.IconUtils;
import com.go.disney.disneycruise.util.ResourceProvider;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MusterMapFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 b2\u00020\u0001:\u0001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J-\u00100\u001a\u0004\u0018\u00010\u00042\u0006\u0010-\u001a\u00020,2\b\u0010/\u001a\u0004\u0018\u00010.2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b0\u00101J!\u00102\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b4\u0010+J\u000f\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010\u0003J\u000f\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u0010\u0003J\u000f\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u0010\u0003J\u000f\u00108\u001a\u00020\u0006H\u0016¢\u0006\u0004\b8\u0010\u0003R(\u0010;\u001a\b\u0012\u0004\u0012\u00020:098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001b\u0010E\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010H\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010GR\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010S\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010V\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010X\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010WR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010]\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010^R\u0018\u0010`\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010^R\u0018\u0010a\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010^¨\u0006c"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "<init>", "()V", "Landroid/view/View;", "view", "", "setUpViews", "(Landroid/view/View;)V", "addObservers", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewState;", "musterMapViewState", "loadViewState", "(Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewState;)V", "showMapLoadedScreen", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Error;", "error", "showMapErrorScreen", "(Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen$Error;)V", "showLoadingState", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen;", "mapScreen", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillStatus;", "status", "loadSuccessScreen", "(Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$MapScreen;Lcom/disney/cruise/disneycruise/feature/dmuster/MusterDrillStatus;)V", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewState$MapLoading;", "mapLoading", "showMapImage", "(Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewState$MapLoading;)V", "", "mapContentDescription", "configImageView", "(Ljava/lang/String;)V", "toggleFullScreen", "", "enterToFullScreen", "Landroidx/constraintlayout/widget/ConstraintSet;", "getConstrainSetForAnimate", "(Z)Landroidx/constraintlayout/widget/ConstraintSet;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "onResume", "onStop", "onBackPressed", "onErrorBannerRetry", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewModel;", "viewModelFactory", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "getViewModelFactory", "()Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "setViewModelFactory", "(Lcom/go/disney/disneycruise/common/DclViewModelFactory;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapViewModel;", "viewModel", "isInFullScreen", "Z", "isLoadingMap", "Lcom/go/disney/disneycruise/onboard/content/widget/photoview/PhotoViewAttacher;", "photoViewAttacher", "Lcom/go/disney/disneycruise/onboard/content/widget/photoview/PhotoViewAttacher;", "Landroid/widget/Button;", "btnMusterMapClose", "Landroid/widget/Button;", "Landroid/widget/ImageView;", "imgMusterMap", "Landroid/widget/ImageView;", "Landroid/widget/LinearLayout;", "layoutErrorMsg", "Landroid/widget/LinearLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "layoutMusterMapHeader", "Landroidx/constraintlayout/widget/ConstraintLayout;", "layoutMusterMapParent", "Lcom/disney/wdpro/support/widget/ProgressWheel;", "mapLoader", "Lcom/disney/wdpro/support/widget/ProgressWheel;", "Landroid/widget/TextView;", "mapLoaderMessage", "Landroid/widget/TextView;", "tvErrorMsg", "tvIconErrorMsg", "tvMusterMapTitle", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMusterMapFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MusterMapFragment.kt\ncom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,276:1\n39#2,2:277\n27#2:279\n41#2:280\n11#2,3:282\n14#2:286\n1#3:281\n11#4:285\n*S KotlinDebug\n*F\n+ 1 MusterMapFragment.kt\ncom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapFragment\n*L\n132#1:277,2\n132#1:279\n132#1:280\n52#1:282,3\n52#1:286\n52#1:285\n*E\n"})
public final class MusterMapFragment extends DclFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Button btnMusterMapClose;
    private ImageView imgMusterMap;
    private boolean isInFullScreen;
    private boolean isLoadingMap;
    private LinearLayout layoutErrorMsg;
    private ConstraintLayout layoutMusterMapHeader;
    private ConstraintLayout layoutMusterMapParent;
    private ProgressWheel mapLoader;
    private TextView mapLoaderMessage;
    private PhotoViewAttacher photoViewAttacher;
    private TextView tvErrorMsg;
    private TextView tvIconErrorMsg;
    private TextView tvMusterMapTitle;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.disney.cruise.disneycruise.feature.dmuster.map.MusterMapFragment$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MusterMapFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });

    @Inject
    public DclViewModelFactory<MusterMapViewModel> viewModelFactory;

    public final DclViewModelFactory<MusterMapViewModel> getViewModelFactory() {
        DclViewModelFactory<MusterMapViewModel> dclViewModelFactory = this.viewModelFactory;
        if (dclViewModelFactory != null) {
            return dclViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MusterMapViewModel getViewModel() {
        return (MusterMapViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MusterMapViewModel viewModel_delegate$lambda$0(MusterMapFragment musterMapFragment) {
        return (MusterMapViewModel) ViewModelProviders.of(musterMapFragment, musterMapFragment.getViewModelFactory()).get(MusterMapViewModel.class);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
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
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_muster_map, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setUpViews(view);
        Button button = this.btnMusterMapClose;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.dmuster.map.MusterMapFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MusterMapFragment.onViewCreated$lambda$1(this.f$0, view2);
                }
            });
        }
        focusOnViewForAccessibility(this.btnMusterMapClose, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(MusterMapFragment musterMapFragment, View view) {
        musterMapFragment.getViewModel().onBackPressed();
        musterMapFragment.requireActivity().finish();
    }

    private final void setUpViews(View view) {
        this.btnMusterMapClose = (Button) view.findViewById(R$id.btnMusterMapClose);
        this.imgMusterMap = (ImageView) view.findViewById(R$id.imgMusterMap);
        this.layoutErrorMsg = (LinearLayout) view.findViewById(R$id.layoutErrorMsg);
        this.layoutMusterMapHeader = (ConstraintLayout) view.findViewById(R$id.layoutMusterMapHeader);
        this.layoutMusterMapParent = (ConstraintLayout) view.findViewById(R$id.layoutMusterMapParent);
        this.mapLoader = (ProgressWheel) view.findViewById(R$id.mapLoader);
        this.mapLoaderMessage = (TextView) view.findViewById(R$id.mapLoaderMessage);
        this.tvErrorMsg = (TextView) view.findViewById(R$id.tvErrorMsg);
        this.tvIconErrorMsg = (TextView) view.findViewById(R$id.tvIconErrorMsg);
        this.tvMusterMapTitle = (TextView) view.findViewById(R$id.tvMusterMapTitle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        addObservers();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getViewModel().init();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        getViewModel().onStop();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.app.navigation.BackPressHandler
    public void onBackPressed() {
        super.onBackPressed();
        getViewModel().onBackPressed();
    }

    private final void addObservers() {
        LiveData<MusterMapViewState> musterMapViewStateLiveData = getViewModel().getMusterMapViewStateLiveData();
        ViewModelExtensionsKt.unObserve(this, musterMapViewStateLiveData);
        musterMapViewStateLiveData.observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.feature.dmuster.map.MusterMapFragment$addObservers$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                this.$receiver$inlined.loadViewState((MusterMapViewState) t);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadViewState(MusterMapViewState musterMapViewState) {
        CheckInFlow.MapScreen.Error error;
        if (musterMapViewState != null) {
            if (musterMapViewState instanceof MusterMapViewState.Success) {
                MusterMapViewState.Success success = (MusterMapViewState.Success) musterMapViewState;
                loadSuccessScreen(success.getMapScreen(), success.getStatus());
                return;
            }
            if (musterMapViewState instanceof MusterMapViewState.MapLoading) {
                this.isLoadingMap = true;
                showLoadingState();
                showMapImage((MusterMapViewState.MapLoading) musterMapViewState);
            } else {
                if (musterMapViewState instanceof MusterMapViewState.MapError) {
                    CheckInFlow.MapScreen mapScreen = ((MusterMapViewState.MapError) musterMapViewState).getCheckInFlow().getMapScreen();
                    if (mapScreen == null || (error = mapScreen.getError()) == null) {
                        return;
                    }
                    showMapErrorScreen(error);
                    return;
                }
                if (musterMapViewState instanceof MusterMapViewState.MapLoaded) {
                    showMapLoadedScreen();
                } else {
                    if (!(musterMapViewState instanceof MusterMapViewState.MapPageHide)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.isLoadingMap = false;
                }
            }
        }
    }

    private final void showMapLoadedScreen() {
        LinearLayout linearLayout = this.layoutErrorMsg;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        ProgressWheel progressWheel = this.mapLoader;
        if (progressWheel != null) {
            progressWheel.setVisibility(8);
        }
        TextView textView = this.mapLoaderMessage;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ImageView imageView = this.imgMusterMap;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    private final void showMapErrorScreen(CheckInFlow.MapScreen.Error error) {
        ProgressWheel progressWheel = this.mapLoader;
        if (progressWheel != null) {
            progressWheel.setVisibility(8);
        }
        TextView textView = this.mapLoaderMessage;
        if (textView != null) {
            textView.setVisibility(8);
        }
        LinearLayout linearLayout = this.layoutErrorMsg;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        ImageView imageView = this.imgMusterMap;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        TextView textView2 = this.tvIconErrorMsg;
        if (textView2 != null) {
            textView2.setText(Html.fromHtml(IconUtils.INSTANCE.hexToLong("0x" + error.getIcon())));
        }
        TextView textView3 = this.tvErrorMsg;
        if (textView3 != null) {
            textView3.setText(error.getTitle());
        }
        TextView textView4 = this.tvErrorMsg;
        if (textView4 != null) {
            textView4.setContentDescription(error.getAlt());
        }
        showGeneralServiceErrorBanner(true, new ReportPrefs(true, null));
    }

    private final void showLoadingState() {
        hideCurrentErrorBanner();
        LinearLayout linearLayout = this.layoutErrorMsg;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        ProgressWheel progressWheel = this.mapLoader;
        if (progressWheel != null) {
            progressWheel.setVisibility(0);
        }
        TextView textView = this.mapLoaderMessage;
        if (textView != null) {
            textView.setVisibility(0);
        }
        ImageView imageView = this.imgMusterMap;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    private final void loadSuccessScreen(CheckInFlow.MapScreen mapScreen, MusterDrillStatus status) {
        String header;
        TextView textView;
        CheckInFlow.MapScreen.Content content = mapScreen.getContent();
        if (content != null && (header = content.getHeader()) != null && (textView = this.tvMusterMapTitle) != null) {
            textView.setText(header);
        }
        TextView textView2 = this.tvMusterMapTitle;
        if (textView2 != null) {
            CheckInFlow.MapScreen.ContentAccessibility contentAccessibility = mapScreen.getContentAccessibility();
            textView2.setContentDescription(contentAccessibility != null ? contentAccessibility.getHeader() : null);
        }
    }

    private final void showMapImage(MusterMapViewState.MapLoading mapLoading) {
        configImageView(mapLoading.getMapContentDescription());
        RequestOptions requestOptionsSizeMultiplier = new RequestOptions().timeout((int) RemoteConfig.getInstance().getHttpRequestConnectionTimeout()).sizeMultiplier(1.0f);
        Intrinsics.checkNotNullExpressionValue(requestOptionsSizeMultiplier, "sizeMultiplier(...)");
        ImageView imageView = this.imgMusterMap;
        Intrinsics.checkNotNull(imageView);
        RequestBuilder<Drawable> requestBuilderListener = Glide.with(imageView).setDefaultRequestOptions(requestOptionsSizeMultiplier).load(mapLoading.getMapUrl()).transition(DrawableTransitionOptions.withCrossFade(500)).listener(new RequestListener<Drawable>() { // from class: com.disney.cruise.disneycruise.feature.dmuster.map.MusterMapFragment.showMapImage.1
            @Override // com.bumptech.glide.request.RequestListener
            public boolean onLoadFailed(GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(target, "target");
                if (MusterMapFragment.this.isLoadingMap) {
                    MusterMapFragment.this.getViewModel().mapError();
                }
                MusterMapFragment.this.isLoadingMap = false;
                return false;
            }

            @Override // com.bumptech.glide.request.RequestListener
            public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                MusterMapFragment.this.isLoadingMap = false;
                MusterMapFragment.this.getViewModel().mapLoaded();
                return false;
            }
        });
        ImageView imageView2 = this.imgMusterMap;
        Intrinsics.checkNotNull(imageView2);
        requestBuilderListener.into(imageView2);
    }

    private final void configImageView(String mapContentDescription) {
        ImageView imageView = this.imgMusterMap;
        if (imageView != null) {
            imageView.setContentDescription(mapContentDescription);
        }
        PhotoViewAttacher photoViewAttacher = new PhotoViewAttacher(this.imgMusterMap);
        this.photoViewAttacher = photoViewAttacher;
        photoViewAttacher.setMaximumScale(4.0f);
        PhotoViewAttacher photoViewAttacher2 = this.photoViewAttacher;
        PhotoViewAttacher photoViewAttacher3 = null;
        if (photoViewAttacher2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoViewAttacher");
            photoViewAttacher2 = null;
        }
        photoViewAttacher2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        PhotoViewAttacher photoViewAttacher4 = this.photoViewAttacher;
        if (photoViewAttacher4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoViewAttacher");
        } else {
            photoViewAttacher3 = photoViewAttacher4;
        }
        photoViewAttacher3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.dmuster.map.MusterMapFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.toggleFullScreen();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toggleFullScreen() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        PhotoViewAttacher photoViewAttacher = this.photoViewAttacher;
        if (photoViewAttacher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoViewAttacher");
            photoViewAttacher = null;
        }
        boolean z = false;
        photoViewAttacher.setUpdateWhenLayoutChanged(false);
        ImageView imageView = this.imgMusterMap;
        ViewGroup.LayoutParams layoutParams = imageView != null ? imageView.getLayoutParams() : null;
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        if (this.isInFullScreen) {
            ConstraintLayout constraintLayout = this.layoutMusterMapHeader;
            if (constraintLayout != null && (viewPropertyAnimatorAnimate2 = constraintLayout.animate()) != null) {
                viewPropertyAnimatorAnimate2.translationY(0.0f);
            }
            getConstrainSetForAnimate(this.isInFullScreen).applyTo(this.layoutMusterMapParent);
        } else {
            ConstraintLayout constraintLayout2 = this.layoutMusterMapParent;
            Intrinsics.checkNotNull(constraintLayout2);
            layoutParams2.bottomToBottom = constraintLayout2.getId();
            ConstraintLayout constraintLayout3 = this.layoutMusterMapHeader;
            if (constraintLayout3 != null && (viewPropertyAnimatorAnimate = constraintLayout3.animate()) != null) {
                ConstraintLayout constraintLayout4 = this.layoutMusterMapHeader;
                Intrinsics.checkNotNull(constraintLayout4);
                viewPropertyAnimatorAnimate.translationY(-constraintLayout4.getHeight());
            }
            getConstrainSetForAnimate(this.isInFullScreen).applyTo(this.layoutMusterMapParent);
            z = true;
        }
        this.isInFullScreen = z;
        ImageView imageView2 = this.imgMusterMap;
        if (imageView2 != null) {
            imageView2.requestLayout();
        }
        getViewModel().onMapClicked(this.isInFullScreen);
    }

    private final ConstraintSet getConstrainSetForAnimate(boolean enterToFullScreen) {
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this.layoutMusterMapParent);
        if (enterToFullScreen) {
            constraintSet.connect(R$id.imgMusterMap, 3, R$id.layoutMusterMapHeader, 4);
        } else {
            constraintSet.connect(R$id.imgMusterMap, 3, 0, 3);
        }
        TransitionManager.beginDelayedTransition(this.layoutMusterMapParent);
        return constraintSet;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
        getViewModel().onErrorBannerRetry();
    }

    /* JADX INFO: compiled from: MusterMapFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000b\u001a\u00020\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapFragment$Companion;", "", "<init>", "()V", "MAX_DECK_ZOOM_SCALE", "", "SIZE_MULTIPLIER", "MAP_TRANSITION_DURATION", "", "VALUE_0_FLOAT", "SCROLL_VALUE", "newInstance", "Lcom/disney/cruise/disneycruise/feature/dmuster/map/MusterMapFragment;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final MusterMapFragment newInstance() {
            return new MusterMapFragment();
        }
    }
}
