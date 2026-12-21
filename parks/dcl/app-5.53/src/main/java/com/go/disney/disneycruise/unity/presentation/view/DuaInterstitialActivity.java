package com.go.disney.disneycruise.unity.presentation.view;

import android.R;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.ViewModelProviders;
import com.disney.ix.asset.domain.model.Progress;
import com.disney.ix.container.unity.NativeUnityContainerConfig;
import com.disney.ix.container.unity.UnityContainer;
import com.disney.ix.container.unity.core.config.UnityContainerData;
import com.disney.ix.container.unity.core.service.NotificationServiceInfo;
import com.disney.ix.sdk.api.core.ContainerApiManager;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.disneyunchartedadventure.data.DuaAssetManager;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.unity.R$id;
import com.go.disney.disneycruise.unity.R$layout;
import com.go.disney.disneycruise.unity.R$string;
import com.go.disney.disneycruise.unity.api.core.DclHandlerContext;
import com.go.disney.disneycruise.unity.di.UnityComponent;
import com.go.disney.disneycruise.unity.di.UnityComponentProvider;
import com.go.disney.disneycruise.unity.presentation.container.DclUnityContainer;
import com.go.disney.disneycruise.unity.presentation.viewmodel.DuaInterstitialActivityViewModel;
import com.go.disney.disneycruise.unity.presentation.viewmodel.DuaInterstitialActivityViewModelFactory;
import com.go.disney.disneycruise.util.AccessibilityUtils;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.widget.ErrorBanner;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: DuaInterstitialActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000w\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0018\u0018\u0000 G2\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0012\u0010\u0003R\u001b\u0010\u0016\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R!\u00109\u001a\b\u0012\u0004\u0012\u000205048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\u0015\u001a\u0004\b7\u00108R\u0016\u0010;\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010=\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u001b\u0010F\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010\u0015\u001a\u0004\bD\u0010E¨\u0006H"}, d2 = {"Lcom/go/disney/disneycruise/unity/presentation/view/DuaInterstitialActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "", "setupView", "setupDependencies", "requestGame", "initShipConnectivityLiveData", "onDownloadFailed", "onAssetsDownloaded", "trackAnalyticState", "trackAnalyticAction", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "onResume", "", "isSkipFeatureCheck$delegate", "Lkotlin/Lazy;", "isSkipFeatureCheck", "()Z", "com/go/disney/disneycruise/unity/presentation/view/DuaInterstitialActivity$errorBannerListener$2$1", "errorBannerListener$delegate", "getErrorBannerListener", "()Lcom/go/disney/disneycruise/unity/presentation/view/DuaInterstitialActivity$errorBannerListener$2$1;", "errorBannerListener", "Lcom/go/disney/disneycruise/util/BannerHelper;", "bannerHelper", "Lcom/go/disney/disneycruise/util/BannerHelper;", "Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "shipConnectivityLiveData", "Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "onboardAnalyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "getOnboardAnalyticsHelper", "()Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "setOnboardAnalyticsHelper", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "Lcom/disney/ix/sdk/api/core/ContainerApiManager;", "apiManager", "Lcom/disney/ix/sdk/api/core/ContainerApiManager;", "getApiManager", "()Lcom/disney/ix/sdk/api/core/ContainerApiManager;", "setApiManager", "(Lcom/disney/ix/sdk/api/core/ContainerApiManager;)V", "Lcom/disney/ix/container/unity/UnityContainer;", "Lcom/go/disney/disneycruise/unity/api/core/DclHandlerContext;", "unityContainer$delegate", "getUnityContainer", "()Lcom/disney/ix/container/unity/UnityContainer;", "unityContainer", "Lkotlinx/coroutines/CoroutineScope;", "assetScope", "Lkotlinx/coroutines/CoroutineScope;", "wasRunningContainer", "Z", "Lcom/go/disney/disneycruise/unity/presentation/viewmodel/DuaInterstitialActivityViewModelFactory;", "viewModelFactory", "Lcom/go/disney/disneycruise/unity/presentation/viewmodel/DuaInterstitialActivityViewModelFactory;", "Lcom/go/disney/disneycruise/unity/presentation/viewmodel/DuaInterstitialActivityViewModel;", "viewModel$delegate", "getViewModel", "()Lcom/go/disney/disneycruise/unity/presentation/viewmodel/DuaInterstitialActivityViewModel;", "viewModel", "Companion", "unity_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nDuaInterstitialActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DuaInterstitialActivity.kt\ncom/go/disney/disneycruise/unity/presentation/view/DuaInterstitialActivity\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$2\n*L\n1#1,300:1\n17#2,3:301\n20#2:305\n17#3:304\n*S KotlinDebug\n*F\n+ 1 DuaInterstitialActivity.kt\ncom/go/disney/disneycruise/unity/presentation/view/DuaInterstitialActivity\n*L\n94#1:301,3\n94#1:305\n94#1:304\n*E\n"})
public final class DuaInterstitialActivity extends AppCompatActivity implements TraceFieldInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Trace _nr_trace;

    @Inject
    public ContainerApiManager apiManager;
    private BannerHelper bannerHelper;
    private NetworkConnectionHelper networkConnectionHelper;

    @Inject
    public DclOnBoardAnalyticsHelper onboardAnalyticsHelper;
    private ShipConnectivityLiveData shipConnectivityLiveData;
    private DuaInterstitialActivityViewModelFactory viewModelFactory;
    private boolean wasRunningContainer;

    /* JADX INFO: renamed from: isSkipFeatureCheck$delegate, reason: from kotlin metadata */
    private final Lazy isSkipFeatureCheck = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.unity.presentation.view.DuaInterstitialActivity$$ExternalSyntheticLambda0
        public final Object invoke() {
            return Boolean.valueOf(DuaInterstitialActivity.isSkipFeatureCheck_delegate$lambda$0(this.f$0));
        }
    });

    /* JADX INFO: renamed from: errorBannerListener$delegate, reason: from kotlin metadata */
    private final Lazy errorBannerListener = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.unity.presentation.view.DuaInterstitialActivity$$ExternalSyntheticLambda1
        public final Object invoke() {
            return DuaInterstitialActivity.errorBannerListener_delegate$lambda$1(this.f$0);
        }
    });

    /* JADX INFO: renamed from: unityContainer$delegate, reason: from kotlin metadata */
    private final Lazy unityContainer = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.unity.presentation.view.DuaInterstitialActivity$$ExternalSyntheticLambda2
        public final Object invoke() {
            return DuaInterstitialActivity.unityContainer_delegate$lambda$2(this.f$0);
        }
    });
    private CoroutineScope assetScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(JobKt.Job$default((Job) null, 1, (Object) null)));

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.go.disney.disneycruise.unity.presentation.view.DuaInterstitialActivity$$ExternalSyntheticLambda3
        public final Object invoke() {
            return DuaInterstitialActivity.viewModel_delegate$lambda$3(this.f$0);
        }
    });

    @JvmStatic
    public static final IntentNavigationEntry getNavigationEntry(Context context, Uri uri) {
        return INSTANCE.getNavigationEntry(context, uri);
    }

    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSkipFeatureCheck() {
        return ((Boolean) this.isSkipFeatureCheck.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean isSkipFeatureCheck_delegate$lambda$0(DuaInterstitialActivity duaInterstitialActivity) {
        return duaInterstitialActivity.getIntent().getBooleanExtra("SKIP_FEATURE_CHECK", false);
    }

    private final DuaInterstitialActivity$errorBannerListener$2$1 getErrorBannerListener() {
        return (DuaInterstitialActivity$errorBannerListener$2$1) this.errorBannerListener.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.go.disney.disneycruise.unity.presentation.view.DuaInterstitialActivity$errorBannerListener$2$1] */
    public static final DuaInterstitialActivity$errorBannerListener$2$1 errorBannerListener_delegate$lambda$1(final DuaInterstitialActivity duaInterstitialActivity) {
        return new ErrorBanner.OnInteractionListener() { // from class: com.go.disney.disneycruise.unity.presentation.view.DuaInterstitialActivity$errorBannerListener$2$1
            @Override // com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
            public void onErrorBannerDismiss() {
            }

            @Override // com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
            public void onErrorBannerRetry() {
                this.this$0.requestGame();
            }
        };
    }

    public final DclOnBoardAnalyticsHelper getOnboardAnalyticsHelper() {
        DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper = this.onboardAnalyticsHelper;
        if (dclOnBoardAnalyticsHelper != null) {
            return dclOnBoardAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("onboardAnalyticsHelper");
        return null;
    }

    public final ContainerApiManager getApiManager() {
        ContainerApiManager containerApiManager = this.apiManager;
        if (containerApiManager != null) {
            return containerApiManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("apiManager");
        return null;
    }

    private final UnityContainer<DclHandlerContext> getUnityContainer() {
        return (UnityContainer) this.unityContainer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final DclUnityContainer unityContainer_delegate$lambda$2(DuaInterstitialActivity duaInterstitialActivity) {
        return new DclUnityContainer(duaInterstitialActivity, duaInterstitialActivity.getApiManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DuaInterstitialActivityViewModel getViewModel() {
        return (DuaInterstitialActivityViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DuaInterstitialActivityViewModel viewModel_delegate$lambda$3(DuaInterstitialActivity duaInterstitialActivity) {
        DuaInterstitialActivityViewModelFactory duaInterstitialActivityViewModelFactory = duaInterstitialActivity.viewModelFactory;
        if (duaInterstitialActivityViewModelFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
            duaInterstitialActivityViewModelFactory = null;
        }
        return (DuaInterstitialActivityViewModel) ViewModelProviders.of(duaInterstitialActivity, duaInterstitialActivityViewModelFactory).get(DuaInterstitialActivityViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("DuaInterstitialActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "DuaInterstitialActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "DuaInterstitialActivity#onCreate", (ArrayList) null);
        }
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.unity.di.UnityComponentProvider");
        UnityComponent unityComponent = ((UnityComponentProvider) application).getUnityComponent();
        if (unityComponent != null) {
            unityComponent.inject(this);
        }
        getWindow().addFlags(128);
        View decorView = getWindow().getDecorView();
        decorView.setContentDescription(decorView.getResources().getString(R$string.dua_accessibility_message));
        AccessibilityUtils accessibilityUtils = AccessibilityUtils.INSTANCE;
        Intrinsics.checkNotNull(decorView);
        accessibilityUtils.setAccessibilityFocus(decorView, 500L, true);
        setupView();
        setupDependencies();
        requestGame();
        initShipConnectivityLiveData();
        trackAnalyticState();
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());
        windowInsetsControllerCompat.hide(WindowInsetsCompat.Type.systemBars());
        windowInsetsControllerCompat.setSystemBarsBehavior(2);
        TraceMachine.exitMethod();
    }

    private final void setupView() {
        setContentView(R$layout.activity_dua_interstitial);
        ((Button) findViewById(R$id.back_button)).setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.unity.presentation.view.DuaInterstitialActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DuaInterstitialActivity.setupView$lambda$6(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void setupView$lambda$6(DuaInterstitialActivity duaInterstitialActivity, View view) {
        duaInterstitialActivity.trackAnalyticAction();
        duaInterstitialActivity.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setupDependencies() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider");
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = ((DclOnBoardCommonsComponentProvider) application).getDclOnBoardCommonsComponent();
        ComponentCallbacks2 application2 = getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        DclCommonsComponent dclCommonsComponent = ((DclCommonsComponentProvider) application2).getDclCommonsComponent();
        DuaAssetManager duaAssetManagerProvideDuaAssetManager = dclOnBoardCommonsComponent.provideDuaAssetManager();
        this.bannerHelper = dclCommonsComponent.provideBannerHelper();
        this.networkConnectionHelper = dclCommonsComponent.provideNetworkConnectionHelper();
        this.shipConnectivityLiveData = dclCommonsComponent.provideShipConnectivityLiveData();
        Intrinsics.checkNotNull(duaAssetManagerProvideDuaAssetManager);
        NetworkConnectionHelper networkConnectionHelperProvideNetworkConnectionHelper = dclCommonsComponent.provideNetworkConnectionHelper();
        Intrinsics.checkNotNullExpressionValue(networkConnectionHelperProvideNetworkConnectionHelper, "provideNetworkConnectionHelper(...)");
        ResourceProvider resourceProviderProvideResourcesProvider = dclCommonsComponent.provideResourcesProvider();
        Intrinsics.checkNotNullExpressionValue(resourceProviderProvideResourcesProvider, "provideResourcesProvider(...)");
        this.viewModelFactory = new DuaInterstitialActivityViewModelFactory(duaAssetManagerProvideDuaAssetManager, networkConnectionHelperProvideNetworkConnectionHelper, resourceProviderProvideResourcesProvider);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.unity.presentation.view.DuaInterstitialActivity$requestGame$1, reason: invalid class name */
    /* JADX INFO: compiled from: DuaInterstitialActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.unity.presentation.view.DuaInterstitialActivity$requestGame$1", f = "DuaInterstitialActivity.kt", i = {}, l = {152, 154}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DuaInterstitialActivity.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
        
            if (r6.collect(r1, r5) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DuaInterstitialActivityViewModel viewModel = DuaInterstitialActivity.this.getViewModel();
                boolean zIsSkipFeatureCheck = DuaInterstitialActivity.this.isSkipFeatureCheck();
                this.label = 1;
                obj = viewModel.requestAssetsWithProgress(zIsSkipFeatureCheck, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            Flow flowCatch = FlowKt.catch((Flow) obj, new C00511(DuaInterstitialActivity.this, null));
            final DuaInterstitialActivity duaInterstitialActivity = DuaInterstitialActivity.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.go.disney.disneycruise.unity.presentation.view.DuaInterstitialActivity.requestGame.1.2
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Progress) obj2, (Continuation<? super Unit>) continuation);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final Object emit(Progress progress, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                    if (progress instanceof Progress.InProgress) {
                        ((ProgressBar) duaInterstitialActivity.findViewById(R$id.progressBar)).setProgress(((Progress.InProgress) progress).getPercent());
                    } else if (progress instanceof Progress.Completed) {
                        duaInterstitialActivity.onAssetsDownloaded();
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 2;
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.unity.presentation.view.DuaInterstitialActivity$requestGame$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: DuaInterstitialActivity.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/disney/ix/asset/domain/model/Progress;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.unity.presentation.view.DuaInterstitialActivity$requestGame$1$1", f = "DuaInterstitialActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00511 extends SuspendLambda implements Function3<FlowCollector<? super Progress>, Throwable, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ DuaInterstitialActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00511(DuaInterstitialActivity duaInterstitialActivity, Continuation<? super C00511> continuation) {
                super(3, continuation);
                this.this$0 = duaInterstitialActivity;
            }

            public final Object invoke(FlowCollector<? super Progress> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return new C00511(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.onDownloadFailed();
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestGame() {
        BuildersKt.launch$default(this.assetScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    protected void onDestroy() {
        super.onDestroy();
        CoroutineScopeKt.cancel$default(this.assetScope, (CancellationException) null, 1, (Object) null);
    }

    private final void initShipConnectivityLiveData() {
        ShipConnectivityLiveData shipConnectivityLiveData = this.shipConnectivityLiveData;
        if (shipConnectivityLiveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shipConnectivityLiveData");
            shipConnectivityLiveData = null;
        }
        shipConnectivityLiveData.observe(this, new DuaInterstitialActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.unity.presentation.view.DuaInterstitialActivity$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return DuaInterstitialActivity.initShipConnectivityLiveData$lambda$7(this.f$0, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initShipConnectivityLiveData$lambda$7(DuaInterstitialActivity duaInterstitialActivity, Boolean bool) {
        BannerHelper bannerHelper;
        BannerHelper bannerHelper2 = null;
        if (bool.booleanValue()) {
            BannerHelper bannerHelper3 = duaInterstitialActivity.bannerHelper;
            if (bannerHelper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerHelper");
            } else {
                bannerHelper2 = bannerHelper3;
            }
            bannerHelper2.hideNetworkErrorBanner();
        } else {
            BannerHelper bannerHelper4 = duaInterstitialActivity.bannerHelper;
            if (bannerHelper4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerHelper");
                bannerHelper = null;
            } else {
                bannerHelper = bannerHelper4;
            }
            int i = com.go.disney.disneycruise.R$string.banner_ship_network_error_title;
            BannerHelper.showNetworkErrorBanner$default(bannerHelper, duaInterstitialActivity, i, i, null, null, null, null, null, 240, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onDownloadFailed() {
        BannerHelper bannerHelper;
        CoroutineScopeKt.cancel$default(this.assetScope, (CancellationException) null, 1, (Object) null);
        if (isFinishing()) {
            return;
        }
        BannerHelper bannerHelper2 = this.bannerHelper;
        if (bannerHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bannerHelper");
            bannerHelper = null;
        } else {
            bannerHelper = bannerHelper2;
        }
        String string = getString(R$string.dua_interstitial_error_banner_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        BannerHelper.showServiceErrorBannerModal$default(bannerHelper, this, string, getString(R$string.dua_interstitial_error_banner_title), getErrorBannerListener(), null, null, null, null, null, 496, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onAssetsDownloaded() {
        CoroutineScopeKt.cancel$default(this.assetScope, (CancellationException) null, 1, (Object) null);
        UnityContainer<DclHandlerContext> unityContainer = getUnityContainer();
        DclHandlerContext dclHandlerContext = new DclHandlerContext("com.disney.ix.experience.dua");
        String string = getString(R$string.dua_notification_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R$string.dua_notification_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        unityContainer.start("com.disney.ix.experience.dua", new NativeUnityContainerConfig(dclHandlerContext, new UnityContainerData(new NotificationServiceInfo(string, string2, R$drawable.ic_dcl_notification_white))));
        this.wasRunningContainer = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        if (this.wasRunningContainer) {
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void trackAnalyticState() {
        String str;
        Map<String, String> globalContextData = getOnboardAnalyticsHelper().getGlobalContextData();
        Intrinsics.checkNotNullExpressionValue(globalContextData, "getGlobalContextData(...)");
        Map<String, String> mutableMap = MapsKt.toMutableMap(globalContextData);
        if (ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") == -1) {
            str = "0";
        } else {
            str = "1";
        }
        mutableMap.put("camera", str);
        mutableMap.put("game.name", "DUA");
        mutableMap.put("game.id", "stormRider");
        getOnboardAnalyticsHelper().newAnalytics().addContextData(mutableMap).trackState(AnalyticsConstants.DUA_LOADING_STATE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void trackAnalyticAction() {
        String str;
        Map<String, String> globalContextData = getOnboardAnalyticsHelper().getGlobalContextData();
        Intrinsics.checkNotNullExpressionValue(globalContextData, "getGlobalContextData(...)");
        Map mutableMap = MapsKt.toMutableMap(globalContextData);
        if (ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") == -1) {
            str = "0";
        } else {
            str = "1";
        }
        mutableMap.put("camera", str);
        mutableMap.put(AnalyticsConstants.LINK_CATEGORY_KEY, "DUAQuest_GameLoad");
        mutableMap.put("search.window", getViewModel().getTimeRemaining().getValue());
        mutableMap.put("game.name", "DUA");
        mutableMap.put("game.id", "stormRider");
        getOnboardAnalyticsHelper().newAnalytics().addContextData((Map<String, String>) mutableMap).trackAction(AnalyticsConstants.DISNEY_UNCHARTED_ADVENTURE_BACKTONAV);
    }

    /* JADX INFO: compiled from: DuaInterstitialActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/unity/presentation/view/DuaInterstitialActivity$Companion;", "", "<init>", "()V", "SKIP_FEATURE_CHECK", "", "GAME_ID", "STORMRIDER_GAME_ID", "CAMERA_PERMISSION_FALSE", "CAMERA_PERMISSION_TRUE", "getNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "unity_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final IntentNavigationEntry getNavigationEntry(Context context, Uri uri) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intent intent = new Intent(context, (Class<?>) DuaInterstitialActivity.class);
            intent.putExtra("gameId", uri.getQueryParameter("gameId"));
            IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.Builder(intent).withAnimations(new NavigationEntry.CustomAnimations(R.anim.fade_in, R.anim.fade_out)).build();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
            return intentNavigationEntryBuild;
        }
    }
}
