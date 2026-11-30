package com.disney.id.android.ui;

import android.accounts.Account;
import android.accounts.AccountManagerFuture;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.SystemBarStyle;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.Identity;
import com.disney.id.android.core.configuration.Environment;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.core.logging.LogLevel;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.utilities.GsonUtils;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.extensions.ContextExtensionsKt;
import com.disney.id.android.storage.account.AccountAccess;
import com.disney.id.android.telemetry.EventAction;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.ui.theme.ThemeKt;
import com.disney.id.android.ui.view.ConfirmDialog;
import com.disney.id.android.ui.view.WebViewScreenKt;
import com.disney.id.android.ui.viewmodel.IdentityViewModel;
import com.disney.id.android.ui.viewmodel.IdentityViewModelFactory;
import com.disney.id.android.ui.viewmodel.WebViewEvent;
import com.disney.id.identitysdk.R;
import com.google.gson.Gson;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: IdentityActivity.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 F2\u00020\u0001:\u0001FB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010<H\u0014J\b\u0010=\u001a\u00020:H\u0002J\b\u0010>\u001a\u00020:H\u0016J\u0010\u0010?\u001a\u00020:2\u0006\u0010@\u001a\u00020\u001dH\u0002J\u0018\u0010A\u001a\u00020:2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EH\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b#\u0010\u001fR\u001b\u0010%\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b&\u0010\u001fR\u001b\u0010(\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010!\u001a\u0004\b)\u0010\u001fR#\u0010+\u001a\n -*\u0004\u0018\u00010,0,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010!\u001a\u0004\b.\u0010/R\u001b\u00101\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010!\u001a\u0004\b3\u00104R\u000e\u00106\u001a\u000207X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000207X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G²\u0006\n\u0010H\u001a\u000207X\u008a\u0084\u0002"}, d2 = {"Lcom/disney/id/android/ui/IdentityActivity;", "Landroidx/fragment/app/FragmentActivity;", "<init>", "()V", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "getIdentityConfig$IdentitySDK_release", "()Lcom/disney/id/android/core/configuration/IdentityConfig;", "setIdentityConfig$IdentitySDK_release", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)V", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "getTelemetry$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/Telemetry;", "setTelemetry$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/Telemetry;)V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "accountAccess", "Lcom/disney/id/android/storage/account/AccountAccess;", "getAccountAccess$IdentitySDK_release", "()Lcom/disney/id/android/storage/account/AccountAccess;", "setAccountAccess$IdentitySDK_release", "(Lcom/disney/id/android/storage/account/AccountAccess;)V", "pageUrl", "", "getPageUrl", "()Ljava/lang/String;", "pageUrl$delegate", "Lkotlin/Lazy;", "flow", "getFlow", "flow$delegate", "deviceId", "getDeviceId", "deviceId$delegate", "deviceGrantAssertion", "getDeviceGrantAssertion", "deviceGrantAssertion$delegate", "identityOptions", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "kotlin.jvm.PlatformType", "getIdentityOptions", "()Lcom/disney/id/android/core/configuration/IdentityOptions;", "identityOptions$delegate", "viewModel", "Lcom/disney/id/android/ui/viewmodel/IdentityViewModel;", "getViewModel", "()Lcom/disney/id/android/ui/viewmodel/IdentityViewModel;", "viewModel$delegate", "shouldShowClose", "", "shouldPreventBack", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "setScreen", "finish", "openExternalUrl", "url", "tryStartWebActivity", "uri", "Landroid/net/Uri;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "Companion", "IdentitySDK_release", "isLoading"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class IdentityActivity extends FragmentActivity implements TraceFieldInterface {
    public static final String API_EVENT_KEY_EXTRA = "API_EVENT_KEY";
    public static final String BLANK_URL = "about:blank";
    public static final String DEVICE_GRANT_KEY = "DEVICE_GRANT_KEY";
    public static final String DEVICE_ID_HEADER = "Device-ID";
    public static final String DEVICE_ID_KEY = "DEVICE_ID_KEY";
    public static final String DEVICE_TOKEN_HEADER = "X-Disney-Identity-Device-Token";
    public static final String FLOW_KEY = "FLOW_KEY";
    public static final String LAUNCH_EVENT_KEY_EXTRA = "LAUNCH_EVENT_KEY";
    public static final String OPTIONAL_CONFIGS = "OPTIONAL_CONFIGS";
    public static final String PAGE_URL = "PAGE_URL";
    public static final String ROOT_VIEW_DESCRIPTION = "identity";
    private static final String TAG = "IdentityActivity";
    public static final String WEB_VIEW_TAG = "WEB_VIEW";
    public Trace _nr_trace;

    @Inject
    public AccountAccess accountAccess;

    @Inject
    public IdentityConfig identityConfig;
    private boolean shouldPreventBack;

    @Inject
    public Stumper stumper;

    @Inject
    public Telemetry telemetry;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: pageUrl$delegate, reason: from kotlin metadata */
    private final Lazy pageUrl = LazyKt.lazy(new Function0() { // from class: com.disney.id.android.ui.IdentityActivity$$ExternalSyntheticLambda6
        public final Object invoke() {
            return IdentityActivity.pageUrl_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: flow$delegate, reason: from kotlin metadata */
    private final Lazy flow = LazyKt.lazy(new Function0() { // from class: com.disney.id.android.ui.IdentityActivity$$ExternalSyntheticLambda7
        public final Object invoke() {
            return IdentityActivity.flow_delegate$lambda$1(this.f$0);
        }
    });

    /* JADX INFO: renamed from: deviceId$delegate, reason: from kotlin metadata */
    private final Lazy deviceId = LazyKt.lazy(new Function0() { // from class: com.disney.id.android.ui.IdentityActivity$$ExternalSyntheticLambda8
        public final Object invoke() {
            return IdentityActivity.deviceId_delegate$lambda$2(this.f$0);
        }
    });

    /* JADX INFO: renamed from: deviceGrantAssertion$delegate, reason: from kotlin metadata */
    private final Lazy deviceGrantAssertion = LazyKt.lazy(new Function0() { // from class: com.disney.id.android.ui.IdentityActivity$$ExternalSyntheticLambda9
        public final Object invoke() {
            return IdentityActivity.deviceGrantAssertion_delegate$lambda$3(this.f$0);
        }
    });

    /* JADX INFO: renamed from: identityOptions$delegate, reason: from kotlin metadata */
    private final Lazy identityOptions = LazyKt.lazy(new Function0() { // from class: com.disney.id.android.ui.IdentityActivity$$ExternalSyntheticLambda10
        public final Object invoke() {
            return IdentityActivity.identityOptions_delegate$lambda$4(this.f$0);
        }
    });
    private boolean shouldShowClose = true;

    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    public IdentityActivity() {
        final ComponentActivity componentActivity = (ComponentActivity) this;
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(IdentityViewModel.class), new Function0<ViewModelStore>() { // from class: com.disney.id.android.ui.IdentityActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelStore m403invoke() {
                return componentActivity.getViewModelStore();
            }
        }, new Function0() { // from class: com.disney.id.android.ui.IdentityActivity$$ExternalSyntheticLambda11
            public final Object invoke() {
                return IdentityActivity.viewModel_delegate$lambda$7(this.f$0);
            }
        }, new Function0<CreationExtras>() { // from class: com.disney.id.android.ui.IdentityActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final CreationExtras m404invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                return (function1 == null || (creationExtras = (CreationExtras) function1.invoke()) == null) ? componentActivity.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
    }

    public final IdentityConfig getIdentityConfig$IdentitySDK_release() {
        IdentityConfig identityConfig = this.identityConfig;
        if (identityConfig != null) {
            return identityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityConfig");
        return null;
    }

    public final void setIdentityConfig$IdentitySDK_release(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<set-?>");
        this.identityConfig = identityConfig;
    }

    public final Telemetry getTelemetry$IdentitySDK_release() {
        Telemetry telemetry = this.telemetry;
        if (telemetry != null) {
            return telemetry;
        }
        Intrinsics.throwUninitializedPropertyAccessException("telemetry");
        return null;
    }

    public final void setTelemetry$IdentitySDK_release(Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(telemetry, "<set-?>");
        this.telemetry = telemetry;
    }

    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    public final void setStumper$IdentitySDK_release(Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    public final AccountAccess getAccountAccess$IdentitySDK_release() {
        AccountAccess accountAccess = this.accountAccess;
        if (accountAccess != null) {
            return accountAccess;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accountAccess");
        return null;
    }

    public final void setAccountAccess$IdentitySDK_release(AccountAccess accountAccess) {
        Intrinsics.checkNotNullParameter(accountAccess, "<set-?>");
        this.accountAccess = accountAccess;
    }

    private final String getPageUrl() {
        return (String) this.pageUrl.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String pageUrl_delegate$lambda$0(IdentityActivity identityActivity) {
        String string;
        Bundle extras = identityActivity.getIntent().getExtras();
        return (extras == null || (string = extras.getString(PAGE_URL)) == null) ? BLANK_URL : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getFlow() {
        return (String) this.flow.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String flow_delegate$lambda$1(IdentityActivity identityActivity) {
        String string;
        Bundle extras = identityActivity.getIntent().getExtras();
        return (extras == null || (string = extras.getString(FLOW_KEY)) == null) ? "" : string;
    }

    private final String getDeviceId() {
        return (String) this.deviceId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String deviceId_delegate$lambda$2(IdentityActivity identityActivity) {
        String string;
        Bundle extras = identityActivity.getIntent().getExtras();
        return (extras == null || (string = extras.getString(DEVICE_ID_KEY)) == null) ? "" : string;
    }

    private final String getDeviceGrantAssertion() {
        return (String) this.deviceGrantAssertion.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String deviceGrantAssertion_delegate$lambda$3(IdentityActivity identityActivity) {
        String string;
        Bundle extras = identityActivity.getIntent().getExtras();
        return (extras == null || (string = extras.getString(DEVICE_GRANT_KEY)) == null) ? "" : string;
    }

    private final IdentityOptions getIdentityOptions() {
        return (IdentityOptions) this.identityOptions.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IdentityOptions identityOptions_delegate$lambda$4(IdentityActivity identityActivity) {
        String string;
        Bundle extras = identityActivity.getIntent().getExtras();
        if (extras == null || (string = extras.getString(OPTIONAL_CONFIGS)) == null) {
            string = "";
        }
        Gson gson = new Gson();
        return (IdentityOptions) (!(gson instanceof Gson) ? gson.fromJson(string, IdentityOptions.class) : GsonInstrumentation.fromJson(gson, string, IdentityOptions.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IdentityViewModel getViewModel() {
        return (IdentityViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewModelProvider.Factory viewModel_delegate$lambda$7(IdentityActivity identityActivity) {
        TelemetryEventKey telemetryEventKey;
        String string;
        Object objFromJson;
        String string2;
        Object objFromJson2;
        Bundle extras = identityActivity.getIntent().getExtras();
        TelemetryEventKey telemetryEventKey2 = null;
        if (extras == null || (string2 = extras.getString(API_EVENT_KEY_EXTRA)) == null) {
            telemetryEventKey = null;
        } else {
            Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            try {
                if (!(gsonCreateStandardGson$default instanceof Gson)) {
                    objFromJson2 = gsonCreateStandardGson$default.fromJson(string2, TelemetryEventKey.class);
                } else {
                    Gson gson = gsonCreateStandardGson$default;
                    objFromJson2 = GsonInstrumentation.fromJson(gsonCreateStandardGson$default, string2, TelemetryEventKey.class);
                }
                telemetryEventKey = (TelemetryEventKey) objFromJson2;
            } catch (Exception unused) {
                Stumper.e$default(identityActivity.getStumper$IdentitySDK_release(), TAG, "Failed to parse API event key", null, null, 12, null);
                telemetryEventKey = null;
            }
        }
        Bundle extras2 = identityActivity.getIntent().getExtras();
        if (extras2 != null && (string = extras2.getString(LAUNCH_EVENT_KEY_EXTRA)) != null) {
            Gson gsonCreateStandardGson$default2 = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            try {
                if (!(gsonCreateStandardGson$default2 instanceof Gson)) {
                    objFromJson = gsonCreateStandardGson$default2.fromJson(string, TelemetryEventKey.class);
                } else {
                    Gson gson2 = gsonCreateStandardGson$default2;
                    objFromJson = GsonInstrumentation.fromJson(gsonCreateStandardGson$default2, string, TelemetryEventKey.class);
                }
                telemetryEventKey2 = (TelemetryEventKey) objFromJson;
            } catch (Exception unused2) {
                Stumper.e$default(identityActivity.getStumper$IdentitySDK_release(), TAG, "Failed to parse launch event key", null, null, 12, null);
            }
        }
        return new IdentityViewModelFactory(telemetryEventKey, telemetryEventKey2, identityActivity.getIdentityOptions(), identityActivity.getPageUrl());
    }

    protected void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing(TAG);
        try {
            TraceMachine.enterMethod(this._nr_trace, "IdentityActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "IdentityActivity#onCreate", (ArrayList) null);
        }
        EdgeToEdge.enable$default((ComponentActivity) this, (SystemBarStyle) null, SystemBarStyle.Companion.auto$default(SystemBarStyle.Companion, 0, 0, (Function1) null, 4, (Object) null), 1, (Object) null);
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(0, 0, 0);
        } else {
            overridePendingTransition(0, 0);
        }
        if (Identity.INSTANCE.getLogLevel().compareTo(LogLevel.DEBUG) < 0 && Intrinsics.areEqual(Environment.PROD.INSTANCE, getIdentityConfig$IdentitySDK_release().getEnvironment())) {
            getWindow().setFlags(8192, 8192);
        }
        final WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        insetsController.setSystemBarsBehavior(2);
        Intrinsics.checkNotNullExpressionValue(insetsController, "apply(...)");
        ViewCompat.setOnApplyWindowInsetsListener(getWindow().getDecorView(), new OnApplyWindowInsetsListener() { // from class: com.disney.id.android.ui.IdentityActivity$$ExternalSyntheticLambda3
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return IdentityActivity.onCreate$lambda$9(insetsController, view, windowInsetsCompat);
            }
        });
        getOnBackPressedDispatcher().addCallback(new OnBackPressedCallback() { // from class: com.disney.id.android.ui.IdentityActivity.onCreate.2
            {
                super(true);
            }

            public void handleOnBackPressed() {
                BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(IdentityActivity.this), Dispatchers.getMain().getImmediate(), (CoroutineStart) null, new IdentityActivity$onCreate$2$handleOnBackPressed$1(IdentityActivity.this, null), 2, (Object) null);
            }
        });
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(null), 3, (Object) null);
        Account account = getAccountAccess$IdentitySDK_release().getAccount();
        if (account != null) {
            Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Account Found " + account, null, null, 12, null);
            setScreen();
        } else {
            getAccountAccess$IdentitySDK_release().addAccount(new Function1() { // from class: com.disney.id.android.ui.IdentityActivity$$ExternalSyntheticLambda4
                public final Object invoke(Object obj) {
                    return IdentityActivity.onCreate$lambda$10(this.f$0, (AccountManagerFuture) obj);
                }
            });
        }
        TraceMachine.exitMethod();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat onCreate$lambda$9(WindowInsetsControllerCompat windowInsetsControllerCompat, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        if (windowInsetsCompat.isVisible(WindowInsetsCompat.Type.navigationBars()) || windowInsetsCompat.isVisible(WindowInsetsCompat.Type.statusBars())) {
            windowInsetsControllerCompat.hide(WindowInsetsCompat.Type.systemBars());
        }
        return ViewCompat.onApplyWindowInsets(view, windowInsetsCompat);
    }

    /* JADX INFO: renamed from: com.disney.id.android.ui.IdentityActivity$onCreate$3, reason: invalid class name */
    /* JADX INFO: compiled from: IdentityActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.ui.IdentityActivity$onCreate$3", f = "IdentityActivity.kt", i = {}, l = {193}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdentityActivity.this.new AnonymousClass3(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(IdentityActivity.this.getLifecycle(), Lifecycle.State.CREATED, new AnonymousClass1(IdentityActivity.this, null), (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.disney.id.android.ui.IdentityActivity$onCreate$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: IdentityActivity.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        @DebugMetadata(c = "com.disney.id.android.ui.IdentityActivity$onCreate$3$1", f = "IdentityActivity.kt", i = {0}, l = {194}, m = "invokeSuspend", n = {"$this$repeatOnLifecycle"}, s = {"L$0"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ IdentityActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(IdentityActivity identityActivity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = identityActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
            public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SharedFlow<WebViewEvent> webViewEventFlow = this.this$0.getViewModel().getWebViewEventFlow();
                    final IdentityActivity identityActivity = this.this$0;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.label = 1;
                    if (webViewEventFlow.collect(new FlowCollector() { // from class: com.disney.id.android.ui.IdentityActivity.onCreate.3.1.1
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((WebViewEvent) obj2, (Continuation<? super Unit>) continuation);
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final Object emit(WebViewEvent webViewEvent, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                            Stumper.i$default(identityActivity.getStumper$IdentitySDK_release(), IdentityActivity.TAG, "WebView Event Received " + webViewEvent, null, null, 12, null);
                            WebView webView = (WebView) identityActivity.getWindow().getDecorView().findViewWithTag(IdentityActivity.WEB_VIEW_TAG);
                            if (webViewEvent != null) {
                                IdentityActivity identityActivity2 = identityActivity;
                                if (webViewEvent instanceof WebViewEvent.PageReady) {
                                    if (webView != null) {
                                        webView.setVisibility(0);
                                    }
                                } else if (webViewEvent instanceof WebViewEvent.Complete) {
                                    Object objWithContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new IdentityActivity$onCreate$3$1$1$1$1(identityActivity2, null), continuation);
                                    if (objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                        return objWithContext;
                                    }
                                } else if (webViewEvent instanceof WebViewEvent.OpenUrl) {
                                    identityActivity2.openExternalUrl(((WebViewEvent.OpenUrl) webViewEvent).getUrl());
                                } else {
                                    if (!(webViewEvent instanceof WebViewEvent.SetCloseBehavior)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    WebViewEvent.SetCloseBehavior setCloseBehavior = (WebViewEvent.SetCloseBehavior) webViewEvent;
                                    identityActivity2.shouldShowClose = setCloseBehavior.getShowClose();
                                    identityActivity2.shouldPreventBack = setCloseBehavior.getPreventBack();
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$10(IdentityActivity identityActivity, AccountManagerFuture accountManagerFuture) throws OperationCanceledException, IOException, AuthenticatorException {
        Intrinsics.checkNotNullParameter(accountManagerFuture, "future");
        Stumper.i$default(identityActivity.getStumper$IdentitySDK_release(), TAG, "add account result " + accountManagerFuture.getResult(), null, null, 12, null);
        identityActivity.setScreen();
        return Unit.INSTANCE;
    }

    private final void setScreen() {
        ComponentActivityKt.setContent$default((ComponentActivity) this, (CompositionContext) null, ComposableLambdaKt.composableLambdaInstance(-1386185658, true, new Function2() { // from class: com.disney.id.android.ui.IdentityActivity$$ExternalSyntheticLambda0
            public final Object invoke(Object obj, Object obj2) {
                return IdentityActivity.setScreen$lambda$16(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setScreen$lambda$16(final IdentityActivity identityActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C228@9385L475,228@9371L489:IdentityActivity.kt#g7hspz");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1386185658, i, -1, "com.disney.id.android.ui.IdentityActivity.setScreen.<anonymous> (IdentityActivity.kt:228)");
            }
            ThemeKt.IdentityTheme(false, false, ComposableLambdaKt.rememberComposableLambda(-1361623352, true, new Function2() { // from class: com.disney.id.android.ui.IdentityActivity$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return IdentityActivity.setScreen$lambda$16$lambda$15(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setScreen$lambda$16$lambda$15(final IdentityActivity identityActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C231@9559L46,232@9624L222,230@9486L360:IdentityActivity.kt#g7hspz");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1361623352, i, -1, "com.disney.id.android.ui.IdentityActivity.setScreen.<anonymous>.<anonymous> (IdentityActivity.kt:230)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart(composer, 1444989622, "CC(remember):IdentityActivity.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.disney.id.android.ui.IdentityActivity$$ExternalSyntheticLambda12
                    public final Object invoke(Object obj) {
                        return IdentityActivity.setScreen$lambda$16$lambda$15$lambda$12$lambda$11((SemanticsPropertyReceiver) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SurfaceKt.Surface-T9BRK9s(SemanticsModifierKt.semantics$default(modifierFillMaxSize$default, false, (Function1) objRememberedValue, 1, (Object) null), (Shape) null, 0L, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(530100515, true, new Function2() { // from class: com.disney.id.android.ui.IdentityActivity$$ExternalSyntheticLambda13
                public final Object invoke(Object obj, Object obj2) {
                    return IdentityActivity.setScreen$lambda$16$lambda$15$lambda$14(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12582912, 126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setScreen$lambda$16$lambda$15$lambda$12$lambda$11(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        Intrinsics.checkNotNullParameter(semanticsPropertyReceiver, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, ROOT_VIEW_DESCRIPTION);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setScreen$lambda$16$lambda$15$lambda$14(IdentityActivity identityActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C233@9683L48,234@9752L76:IdentityActivity.kt#g7hspz");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(530100515, i, -1, "com.disney.id.android.ui.IdentityActivity.setScreen.<anonymous>.<anonymous>.<anonymous> (IdentityActivity.kt:233)");
            }
            WebViewScreenKt.WebViewScreen(identityActivity.getPageUrl(), identityActivity.getViewModel(), setScreen$lambda$16$lambda$15$lambda$14$lambda$13(FlowExtKt.collectAsStateWithLifecycle(identityActivity.getViewModel().isLoading(), true, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 48, 14)), identityActivity.getDeviceId(), identityActivity.getDeviceGrantAssertion(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public void finish() {
        super.finish();
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(1, 0, 0);
        } else {
            overridePendingTransition(0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void openExternalUrl(String url) {
        final TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.EVENT_EXTERNAL_LINK, "url(" + url + ")", null, null, false, null, 121, null);
        String language = getIdentityConfig$IdentitySDK_release().getLanguage();
        final Uri uri = Uri.parse(url);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%s://%s", Arrays.copyOf(new Object[]{uri.getScheme(), uri.getHost()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        List<String> listFromResources = ContextExtensionsKt.fromResources((Context) this, CollectionsKt.listOf(new Integer[]{Integer.valueOf(R.string.dialog_open_in_web_browser), Integer.valueOf(R.string.dialog_ok), Integer.valueOf(R.string.dialog_cancel)}), language);
        new ConfirmDialog(listFromResources.get(0), str, listFromResources.get(1), listFromResources.get(2), new Function0() { // from class: com.disney.id.android.ui.IdentityActivity$$ExternalSyntheticLambda1
            public final Object invoke() {
                return IdentityActivity.openExternalUrl$lambda$17(this.f$0, uri, telemetryEventKeyStartEvent$default);
            }
        }, new Function0() { // from class: com.disney.id.android.ui.IdentityActivity$$ExternalSyntheticLambda2
            public final Object invoke() {
                return IdentityActivity.openExternalUrl$lambda$18(this.f$0, telemetryEventKeyStartEvent$default);
            }
        }).show(getSupportFragmentManager(), ConfirmDialog.TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openExternalUrl$lambda$17(IdentityActivity identityActivity, Uri uri, TelemetryEventKey telemetryEventKey) {
        identityActivity.tryStartWebActivity(uri, telemetryEventKey);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openExternalUrl$lambda$18(IdentityActivity identityActivity, TelemetryEventKey telemetryEventKey) {
        Telemetry.appendCodes$default(identityActivity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, null, 8, null);
        Telemetry.finishEvent$default(identityActivity.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, 30, null);
        return Unit.INSTANCE;
    }

    private final void tryStartWebActivity(Uri uri, TelemetryEventKey telemetryEventKey) {
        IdentityActivity identityActivity;
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.setFlags(268435456);
        if (intent.resolveActivity(getPackageManager()) != null) {
            identityActivity = this;
            identityActivity.startActivity(intent);
        } else {
            identityActivity = this;
            Stumper.e$default(identityActivity.getStumper$IdentitySDK_release(), TAG, "Unable to Start Activity for OpenURL: " + uri.getPath(), null, null, 12, null);
            Telemetry.appendCodes$default(identityActivity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, 8, null);
        }
        Telemetry.finishEvent$default(identityActivity.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, 30, null);
    }

    private static final boolean setScreen$lambda$16$lambda$15$lambda$14$lambda$13(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }
}
