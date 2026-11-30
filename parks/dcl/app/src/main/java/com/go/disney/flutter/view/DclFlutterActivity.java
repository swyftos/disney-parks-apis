package com.go.disney.flutter.view;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.AuthenticationRequired;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.anim.SlidingUpAnimation;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.flutter.EngineType;
import com.go.disney.disneycruise.flutter.FlutterEngineFactory;
import com.go.disney.disneycruise.network.ProxyConfigurations;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionToggleViewModel;
import com.go.disney.flutter.di.DclFlutterComponentProvider;
import com.go.disney.flutter.engines.FlutterEngineBase;
import io.flutter.embedding.android.FlutterFragmentActivity;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterEngineCache;
import io.flutter.embedding.engine.systemchannels.LifecycleChannel;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DclFlutterActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@AuthenticationRequired
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 T2\u00020\u0001:\u0001TB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003R(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00108R\u0018\u00109\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001b\u0010S\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R¨\u0006U"}, d2 = {"Lcom/go/disney/flutter/view/DclFlutterActivity;", "Lio/flutter/embedding/android/FlutterFragmentActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onStop", "Landroid/content/Context;", "context", "Lio/flutter/embedding/engine/FlutterEngine;", "provideFlutterEngine", "(Landroid/content/Context;)Lio/flutter/embedding/engine/FlutterEngine;", "flutterEngine", "configureFlutterEngine", "(Lio/flutter/embedding/engine/FlutterEngine;)V", "finish", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "Lcom/go/disney/flutter/view/DclFlutterViewModel;", "controlPanelViewModelFactory", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "getControlPanelViewModelFactory", "()Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "setControlPanelViewModelFactory", "(Lcom/go/disney/disneycruise/common/DclViewModelFactory;)V", "Lcom/go/disney/disneycruise/flutter/FlutterEngineFactory;", "flutterEngineFactory", "Lcom/go/disney/disneycruise/flutter/FlutterEngineFactory;", "getFlutterEngineFactory", "()Lcom/go/disney/disneycruise/flutter/FlutterEngineFactory;", "setFlutterEngineFactory", "(Lcom/go/disney/disneycruise/flutter/FlutterEngineFactory;)V", "Lcom/go/disney/disneycruise/network/ProxyConfigurations;", "flutterProxyConfigurations", "Lcom/go/disney/disneycruise/network/ProxyConfigurations;", "getFlutterProxyConfigurations", "()Lcom/go/disney/disneycruise/network/ProxyConfigurations;", "setFlutterProxyConfigurations", "(Lcom/go/disney/disneycruise/network/ProxyConfigurations;)V", "Lcom/go/disney/flutter/engines/FlutterEngineBase;", "flutterManager", "Lcom/go/disney/flutter/engines/FlutterEngineBase;", "getFlutterManager", "()Lcom/go/disney/flutter/engines/FlutterEngineBase;", "setFlutterManager", "(Lcom/go/disney/flutter/engines/FlutterEngineBase;)V", "Lcom/go/disney/disneycruise/flutter/EngineType;", "flutterEngineEnum", "Lcom/go/disney/disneycruise/flutter/EngineType;", "", "flutterStaticRoute", "Ljava/lang/String;", "Lio/flutter/embedding/engine/FlutterEngine;", "engineId", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Lcom/disney/wdpro/aligator/Navigator$NavigationListener;", "navigationListener", "Lcom/disney/wdpro/aligator/Navigator$NavigationListener;", "getNavigationListener", "()Lcom/disney/wdpro/aligator/Navigator$NavigationListener;", "setNavigationListener", "(Lcom/disney/wdpro/aligator/Navigator$NavigationListener;)V", "Lcom/disney/wdpro/aligator/Navigator;", ChildPermissionToggleViewModel.KEY_APP_NAME, "Lcom/disney/wdpro/aligator/Navigator;", "getNavigator", "()Lcom/disney/wdpro/aligator/Navigator;", "setNavigator", "(Lcom/disney/wdpro/aligator/Navigator;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/go/disney/flutter/view/DclFlutterViewModel;", "viewModel", "Companion", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDclFlutterActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DclFlutterActivity.kt\ncom/go/disney/flutter/view/DclFlutterActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 4 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$2\n*L\n1#1,155:1\n1#2:156\n17#3,3:157\n20#3:161\n17#4:160\n*S KotlinDebug\n*F\n+ 1 DclFlutterActivity.kt\ncom/go/disney/flutter/view/DclFlutterActivity\n*L\n82#1:157,3\n82#1:161\n82#1:160\n*E\n"})
public final class DclFlutterActivity extends FlutterFragmentActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public AuthenticationManager authenticationManager;

    @Inject
    public DclViewModelFactory<DclFlutterViewModel> controlPanelViewModelFactory;
    private String engineId;
    private FlutterEngine flutterEngine;
    private EngineType flutterEngineEnum;

    @Inject
    public FlutterEngineFactory flutterEngineFactory;
    public FlutterEngineBase flutterManager;
    public ProxyConfigurations flutterProxyConfigurations;
    private String flutterStaticRoute;
    public Navigator.NavigationListener navigationListener;
    public Navigator navigator;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.go.disney.flutter.view.DclFlutterActivity$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DclFlutterActivity.viewModel_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: compiled from: DclFlutterActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/flutter/view/DclFlutterActivity$Companion;", "", "<init>", "()V", "EXTRA_CACHED_ENGINE_ID", "", "SHIP_NAME", "EXTRA_ENGINE_TYPE", "EXTRA_ROUTE_FLUTTER", "EXTRA_STATIC_ROUTE", "getNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "cacheId", "staticRoute", "engineType", "Lcom/go/disney/disneycruise/flutter/EngineType;", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Type inference failed for: r2v9, types: [com.disney.wdpro.aligator.IntentNavigationEntry, java.lang.Object] */
        @JvmStatic
        public final IntentNavigationEntry getNavigationEntry(Context context, String cacheId, String staticRoute, EngineType engineType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(cacheId, "cacheId");
            Intrinsics.checkNotNullParameter(staticRoute, "staticRoute");
            Intrinsics.checkNotNullParameter(engineType, "engineType");
            Intent intent = new Intent(context, (Class<?>) DclFlutterActivity.class);
            intent.putExtra("cached_engine_id", cacheId);
            intent.putExtra("engineType", engineType);
            intent.putExtra("staticFlutter", staticRoute);
            ?? Build2 = new IntentNavigationEntry.Builder(intent).withAnimations(new SlidingUpAnimation()).build2();
            Intrinsics.checkNotNullExpressionValue(Build2, "build(...)");
            return Build2;
        }
    }

    public final DclViewModelFactory<DclFlutterViewModel> getControlPanelViewModelFactory() {
        DclViewModelFactory<DclFlutterViewModel> dclViewModelFactory = this.controlPanelViewModelFactory;
        if (dclViewModelFactory != null) {
            return dclViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("controlPanelViewModelFactory");
        return null;
    }

    public final FlutterEngineFactory getFlutterEngineFactory() {
        FlutterEngineFactory flutterEngineFactory = this.flutterEngineFactory;
        if (flutterEngineFactory != null) {
            return flutterEngineFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flutterEngineFactory");
        return null;
    }

    public final ProxyConfigurations getFlutterProxyConfigurations() {
        ProxyConfigurations proxyConfigurations = this.flutterProxyConfigurations;
        if (proxyConfigurations != null) {
            return proxyConfigurations;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flutterProxyConfigurations");
        return null;
    }

    public final void setFlutterProxyConfigurations(ProxyConfigurations proxyConfigurations) {
        Intrinsics.checkNotNullParameter(proxyConfigurations, "<set-?>");
        this.flutterProxyConfigurations = proxyConfigurations;
    }

    public final FlutterEngineBase getFlutterManager() {
        FlutterEngineBase flutterEngineBase = this.flutterManager;
        if (flutterEngineBase != null) {
            return flutterEngineBase;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flutterManager");
        return null;
    }

    public final void setFlutterManager(FlutterEngineBase flutterEngineBase) {
        Intrinsics.checkNotNullParameter(flutterEngineBase, "<set-?>");
        this.flutterManager = flutterEngineBase;
    }

    public final AuthenticationManager getAuthenticationManager() {
        AuthenticationManager authenticationManager = this.authenticationManager;
        if (authenticationManager != null) {
            return authenticationManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationManager");
        return null;
    }

    public final void setAuthenticationManager(AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "<set-?>");
        this.authenticationManager = authenticationManager;
    }

    public final Navigator.NavigationListener getNavigationListener() {
        Navigator.NavigationListener navigationListener = this.navigationListener;
        if (navigationListener != null) {
            return navigationListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationListener");
        return null;
    }

    public final void setNavigationListener(Navigator.NavigationListener navigationListener) {
        Intrinsics.checkNotNullParameter(navigationListener, "<set-?>");
        this.navigationListener = navigationListener;
    }

    public final void setNavigator(Navigator navigator) {
        Intrinsics.checkNotNullParameter(navigator, "<set-?>");
        this.navigator = navigator;
    }

    private final DclFlutterViewModel getViewModel() {
        return (DclFlutterViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DclFlutterViewModel viewModel_delegate$lambda$0(DclFlutterActivity dclFlutterActivity) {
        return (DclFlutterViewModel) ViewModelProviders.of(dclFlutterActivity, dclFlutterActivity.getControlPanelViewModelFactory()).get(DclFlutterViewModel.class);
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        FlutterEngineBase flutterEngineBaseCreateEngine;
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        DclCommonsComponent dclCommonsComponent = ((DclCommonsComponentProvider) application).getDclCommonsComponent();
        ComponentCallbacks2 application2 = getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.go.disney.flutter.di.DclFlutterComponentProvider");
        ((DclFlutterComponentProvider) application2).provideFlutterComponent().inject(this);
        ComponentCallbacks2 application3 = getApplication();
        Intrinsics.checkNotNull(application3, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
        setAuthenticationManager(((CommonsComponentProvider) application3).getCommonsComponent().getAuthenticationManager());
        setNavigationListener(dclCommonsComponent.provideNavigationListener());
        setNavigator(new Navigator(this, savedInstanceState, R$id.container, getNavigationListener()));
        setFlutterProxyConfigurations(dclCommonsComponent.provideProxyConfigurations());
        Serializable serializableExtra = getIntent().getSerializableExtra("engineType");
        this.flutterEngineEnum = serializableExtra instanceof EngineType ? (EngineType) serializableExtra : null;
        this.engineId = getIntent().getStringExtra("cached_engine_id");
        String stringExtra = getIntent().getStringExtra("staticFlutter");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.flutterStaticRoute = stringExtra;
        EngineType engineType = this.flutterEngineEnum;
        if (engineType == null || (flutterEngineBaseCreateEngine = getFlutterEngineFactory().createEngine(engineType)) == null) {
            flutterEngineBaseCreateEngine = getFlutterEngineFactory().createEngine(EngineType.JOURNEYDASHBOARD);
        }
        setFlutterManager(flutterEngineBaseCreateEngine);
        getFlutterManager().setProxyConfigurations(getFlutterProxyConfigurations());
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        LifecycleChannel lifecycleChannel;
        super.onResume();
        FlutterEngine flutterEngine = this.flutterEngine;
        if (flutterEngine == null || (lifecycleChannel = flutterEngine.getLifecycleChannel()) == null) {
            return;
        }
        lifecycleChannel.appIsResumed();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        LifecycleChannel lifecycleChannel;
        super.onPause();
        FlutterEngine flutterEngine = this.flutterEngine;
        if (flutterEngine == null || (lifecycleChannel = flutterEngine.getLifecycleChannel()) == null) {
            return;
        }
        lifecycleChannel.appIsInactive();
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        LifecycleChannel lifecycleChannel;
        super.onStop();
        FlutterEngine flutterEngine = this.flutterEngine;
        if (flutterEngine == null || (lifecycleChannel = flutterEngine.getLifecycleChannel()) == null) {
            return;
        }
        lifecycleChannel.appIsPaused();
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity, io.flutter.embedding.android.FlutterEngineProvider
    public FlutterEngine provideFlutterEngine(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = this.engineId;
        if (str != null) {
            return FlutterEngineCache.getInstance().get(str);
        }
        return null;
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity, io.flutter.embedding.android.FlutterEngineConfigurator
    public void configureFlutterEngine(FlutterEngine flutterEngine) {
        Intrinsics.checkNotNullParameter(flutterEngine, "flutterEngine");
        super.configureFlutterEngine(flutterEngine);
        getFlutterManager().setupMethodChannels(flutterEngine);
        getFlutterManager().setupMethodChannelsHandlers(getViewModel(), null, getAuthenticationManager(), this);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R$anim.do_nothing, R$anim.pull_down_to_bottom);
    }
}
