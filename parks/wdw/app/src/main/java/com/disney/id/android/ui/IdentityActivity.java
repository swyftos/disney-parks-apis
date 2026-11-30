package com.disney.id.android.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import androidx.activity.o0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.t;
import androidx.compose.ui.graphics.x1;
import androidx.core.view.f1;
import androidx.core.view.l1;
import androidx.core.view.n1;
import androidx.core.view.r0;
import androidx.fragment.app.r;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.t1;
import androidx.lifecycle.u;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.lifecycle.z0;
import com.couchbase.lite.internal.core.C4Constants;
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
import com.disney.id.android.telemetry.EventAction;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.ui.theme.ThemeKt;
import com.disney.id.android.ui.view.ConfirmDialog;
import com.disney.id.android.ui.view.WebViewScreenKt;
import com.disney.id.android.ui.viewmodel.IdentityViewModel;
import com.disney.id.android.ui.viewmodel.IdentityViewModelFactory;
import com.disney.id.android.ui.viewmodel.WebViewEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.Gson;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import g3.d0;
import g3.g0;
import i1.gf;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import n1.v4;
import n1.w;
import n1.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.h0;
import v1.v;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u0000 G2\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0003R\"\u0010\u0016\u001a\u00020\u00158\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001b\u0010.\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u00101\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b0\u0010-R\u001b\u00104\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010+\u001a\u0004\b3\u0010-R\u001b\u00107\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010+\u001a\u0004\b6\u0010-R#\u0010=\u001a\n 9*\u0004\u0018\u000108088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010+\u001a\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010+\u001a\u0004\b@\u0010AR\u0016\u0010D\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010E¨\u0006I²\u0006\f\u0010H\u001a\u00020C8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/id/android/ui/IdentityActivity;", "Landroidx/fragment/app/r;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "setScreen", C4Constants.LogDomain.DEFAULT, "url", "openExternalUrl", "(Ljava/lang/String;)V", "Landroid/net/Uri;", "uri", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "telemetryEventKey", "tryStartWebActivity", "(Landroid/net/Uri;Lcom/disney/id/android/telemetry/TelemetryEventKey;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "finish", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "getIdentityConfig$IdentitySDK_release", "()Lcom/disney/id/android/core/configuration/IdentityConfig;", "setIdentityConfig$IdentitySDK_release", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)V", "Lcom/disney/id/android/telemetry/Telemetry;", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "getTelemetry$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/Telemetry;", "setTelemetry$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/Telemetry;)V", "Lcom/disney/id/android/core/logging/Stumper;", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "pageUrl$delegate", "Lkotlin/Lazy;", "getPageUrl", "()Ljava/lang/String;", "pageUrl", "flow$delegate", "getFlow", UXProxyConstants.Telemetry.FLOW_KEY, "deviceId$delegate", "getDeviceId", "deviceId", "deviceGrantAssertion$delegate", "getDeviceGrantAssertion", "deviceGrantAssertion", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "kotlin.jvm.PlatformType", "identityOptions$delegate", "getIdentityOptions", "()Lcom/disney/id/android/core/configuration/IdentityOptions;", "identityOptions", "Lcom/disney/id/android/ui/viewmodel/IdentityViewModel;", "viewModel$delegate", "getViewModel", "()Lcom/disney/id/android/ui/viewmodel/IdentityViewModel;", "viewModel", C4Constants.LogDomain.DEFAULT, "shouldShowClose", "Z", "shouldPreventBack", "Companion", "isLoading", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nIdentityActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityActivity.kt\ncom/disney/id/android/ui/IdentityActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,309:1\n70#2,11:310\n29#3:321\n85#4:322\n1247#5,6:323\n*S KotlinDebug\n*F\n+ 1 IdentityActivity.kt\ncom/disney/id/android/ui/IdentityActivity\n*L\n108#1:310,11\n257#1:321\n231#1:322\n229#1:323,6\n*E\n"})
public final class IdentityActivity extends r implements TraceFieldInterface {

    @NotNull
    public static final String API_EVENT_KEY_EXTRA = "API_EVENT_KEY";

    @NotNull
    public static final String BLANK_URL = "about:blank";

    @NotNull
    public static final String DEVICE_GRANT_KEY = "DEVICE_GRANT_KEY";

    @NotNull
    public static final String DEVICE_ID_KEY = "DEVICE_ID_KEY";

    @NotNull
    public static final String FLOW_KEY = "FLOW_KEY";

    @NotNull
    public static final String LAUNCH_EVENT_KEY_EXTRA = "LAUNCH_EVENT_KEY";

    @NotNull
    public static final String OPTIONAL_CONFIGS = "OPTIONAL_CONFIGS";

    @NotNull
    public static final String PAGE_URL = "PAGE_URL";

    @NotNull
    public static final String PPU_DATA_KEY = "PPU_DATA_KEY";

    @NotNull
    public static final String ROOT_VIEW_DESCRIPTION = "identity";

    @NotNull
    private static final String TAG = "IdentityActivity";

    @NotNull
    public static final String WEB_VIEW_TAG = "WEB_VIEW";
    public Trace _nr_trace;

    @Inject
    public IdentityConfig identityConfig;
    private boolean shouldPreventBack;

    @Inject
    public Stumper stumper;

    @Inject
    public Telemetry telemetry;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: pageUrl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy pageUrl = LazyKt.lazy(new Function0() { // from class: com.disney.id.android.ui.i
        public final Object invoke() {
            return IdentityActivity.pageUrl_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: flow$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flow = LazyKt.lazy(new Function0() { // from class: com.disney.id.android.ui.j
        public final Object invoke() {
            return IdentityActivity.flow_delegate$lambda$1(this.a);
        }
    });

    /* JADX INFO: renamed from: deviceId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy deviceId = LazyKt.lazy(new Function0() { // from class: com.disney.id.android.ui.k
        public final Object invoke() {
            return IdentityActivity.deviceId_delegate$lambda$2(this.a);
        }
    });

    /* JADX INFO: renamed from: deviceGrantAssertion$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy deviceGrantAssertion = LazyKt.lazy(new Function0() { // from class: com.disney.id.android.ui.l
        public final Object invoke() {
            return IdentityActivity.deviceGrantAssertion_delegate$lambda$3(this.a);
        }
    });

    /* JADX INFO: renamed from: identityOptions$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy identityOptions = LazyKt.lazy(new Function0() { // from class: com.disney.id.android.ui.m
        public final Object invoke() {
            return IdentityActivity.identityOptions_delegate$lambda$4(this.a);
        }
    });
    private boolean shouldShowClose = true;

    /* JADX INFO: renamed from: com.disney.id.android.ui.IdentityActivity$onCreate$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.ui.IdentityActivity$onCreate$3", f = "IdentityActivity.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.id.android.ui.IdentityActivity$onCreate$3$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.id.android.ui.IdentityActivity$onCreate$3$1", f = "IdentityActivity.kt", i = {0}, l = {197}, m = "invokeSuspend", n = {"$this$repeatOnLifecycle"}, s = {"L$0"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ IdentityActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(IdentityActivity identityActivity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = identityActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
            public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                final p0 p0Var = (p0) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    h0<WebViewEvent> webViewEventFlow = this.this$0.getViewModel().getWebViewEventFlow();
                    final IdentityActivity identityActivity = this.this$0;
                    po0.j jVar = new po0.j() { // from class: com.disney.id.android.ui.IdentityActivity.onCreate.3.1.1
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
                                    Object objG = kotlinx.coroutines.i.g(g1.c().getImmediate(), new IdentityActivity$onCreate$3$1$1$1$1(identityActivity2, null), continuation);
                                    if (objG == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                        return objG;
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
                    };
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.label = 1;
                    if (webViewEventFlow.collect(jVar, this) == coroutine_suspended) {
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

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdentityActivity.this.new AnonymousClass3(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                u lifecycle = IdentityActivity.this.getLifecycle();
                u.b bVar = u.b.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(IdentityActivity.this, null);
                this.label = 1;
                if (z0.a(lifecycle, bVar, anonymousClass1, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public IdentityActivity() {
        final Function0 function0 = null;
        this.viewModel = new t1(Reflection.getOrCreateKotlinClass(IdentityViewModel.class), new Function0<w1>() { // from class: com.disney.id.android.ui.IdentityActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m120invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.disney.id.android.ui.n
            public final Object invoke() {
                return IdentityActivity.viewModel_delegate$lambda$8(this.a);
            }
        }, new Function0<z5.a>() { // from class: com.disney.id.android.ui.IdentityActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final z5.a invoke() {
                z5.a aVar;
                Function0 function1 = function0;
                return (function1 == null || (aVar = (z5.a) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : aVar;
            }
        });
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String deviceGrantAssertion_delegate$lambda$3(IdentityActivity identityActivity) {
        String string;
        Bundle extras = identityActivity.getIntent().getExtras();
        return (extras == null || (string = extras.getString(DEVICE_GRANT_KEY)) == null) ? C4Constants.LogDomain.DEFAULT : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String deviceId_delegate$lambda$2(IdentityActivity identityActivity) {
        String string;
        Bundle extras = identityActivity.getIntent().getExtras();
        return (extras == null || (string = extras.getString(DEVICE_ID_KEY)) == null) ? C4Constants.LogDomain.DEFAULT : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String flow_delegate$lambda$1(IdentityActivity identityActivity) {
        String string;
        Bundle extras = identityActivity.getIntent().getExtras();
        return (extras == null || (string = extras.getString(FLOW_KEY)) == null) ? C4Constants.LogDomain.DEFAULT : string;
    }

    private final String getDeviceGrantAssertion() {
        return (String) this.deviceGrantAssertion.getValue();
    }

    private final String getDeviceId() {
        return (String) this.deviceId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getFlow() {
        return (String) this.flow.getValue();
    }

    private final IdentityOptions getIdentityOptions() {
        return (IdentityOptions) this.identityOptions.getValue();
    }

    private final String getPageUrl() {
        return (String) this.pageUrl.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IdentityViewModel getViewModel() {
        return (IdentityViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final IdentityOptions identityOptions_delegate$lambda$4(IdentityActivity identityActivity) {
        String string;
        Bundle extras = identityActivity.getIntent().getExtras();
        if (extras == null || (string = extras.getString(OPTIONAL_CONFIGS)) == null) {
            string = C4Constants.LogDomain.DEFAULT;
        }
        return (IdentityOptions) GsonInstrumentation.fromJson(new Gson(), string, IdentityOptions.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 onCreate$lambda$10(n1 n1Var, View view, l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(l1Var, "windowInsets");
        if (l1Var.v(l1.r.g()) || l1Var.v(l1.r.h())) {
            n1Var.a(l1.r.i());
        }
        return r0.Z(view, l1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void openExternalUrl(String url) {
        final TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.EVENT_EXTERNAL_LINK, "url(" + url + ")", null, null, false, null, null, 249, null);
        String language = getIdentityConfig$IdentitySDK_release().getLanguage();
        final Uri uri = Uri.parse(url);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%s://%s", Arrays.copyOf(new Object[]{uri.getScheme(), uri.getHost()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        List<String> listFromResources = ContextExtensionsKt.fromResources(this, CollectionsKt.listOf(new Integer[]{Integer.valueOf(uk.a.identity_dialog_open_in_web_browser), Integer.valueOf(uk.a.identity_dialog_ok), Integer.valueOf(uk.a.identity_dialog_cancel)}), language);
        new ConfirmDialog(listFromResources.get(0), str, listFromResources.get(1), listFromResources.get(2), new Function0() { // from class: com.disney.id.android.ui.e
            public final Object invoke() {
                return IdentityActivity.openExternalUrl$lambda$17(this.a, uri, telemetryEventKeyStartEvent$default);
            }
        }, new Function0() { // from class: com.disney.id.android.ui.f
            public final Object invoke() {
                return IdentityActivity.openExternalUrl$lambda$18(this.a, telemetryEventKeyStartEvent$default);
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
        Telemetry.appendCodes$default(identityActivity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, null, null, null, 56, null);
        Telemetry.finishEvent$default(identityActivity.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String pageUrl_delegate$lambda$0(IdentityActivity identityActivity) {
        String string;
        Bundle extras = identityActivity.getIntent().getExtras();
        return (extras == null || (string = extras.getString(PAGE_URL)) == null) ? BLANK_URL : string;
    }

    private final void setScreen() {
        d.n.b(this, (y) null, v.c(-1386185658, true, new Function2() { // from class: com.disney.id.android.ui.d
            public final Object invoke(Object obj, Object obj2) {
                return IdentityActivity.setScreen$lambda$16(this.a, (n1.m) obj, ((Integer) obj2).intValue());
            }
        }), 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setScreen$lambda$16(final IdentityActivity identityActivity, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1386185658, i, -1, "com.disney.id.android.ui.IdentityActivity.setScreen.<anonymous> (IdentityActivity.kt:225)");
            }
            ThemeKt.IdentityTheme(false, false, v.e(-1361623352, true, new Function2() { // from class: com.disney.id.android.ui.h
                public final Object invoke(Object obj, Object obj2) {
                    return IdentityActivity.setScreen$lambda$16$lambda$15(this.a, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 384, 3);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setScreen$lambda$16$lambda$15(final IdentityActivity identityActivity, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1361623352, i, -1, "com.disney.id.android.ui.IdentityActivity.setScreen.<anonymous>.<anonymous> (IdentityActivity.kt:227)");
            }
            androidx.compose.ui.e eVarF = i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.id.android.ui.o
                    public final Object invoke(Object obj) {
                        return IdentityActivity.setScreen$lambda$16$lambda$15$lambda$12$lambda$11((g0) obj);
                    }
                };
                mVar.G(objN);
            }
            gf.c(g3.u.f(eVarF, false, (Function1) objN, 1, (Object) null), (x1) null, 0L, 0L, 0.0f, 0.0f, (t) null, v.e(530100515, true, new Function2() { // from class: com.disney.id.android.ui.p
                public final Object invoke(Object obj, Object obj2) {
                    return IdentityActivity.setScreen$lambda$16$lambda$15$lambda$14(this.a, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 12582912, 126);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setScreen$lambda$16$lambda$15$lambda$12$lambda$11(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        d0.f0(g0Var, ROOT_VIEW_DESCRIPTION);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setScreen$lambda$16$lambda$15$lambda$14(IdentityActivity identityActivity, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(530100515, i, -1, "com.disney.id.android.ui.IdentityActivity.setScreen.<anonymous>.<anonymous>.<anonymous> (IdentityActivity.kt:230)");
            }
            WebViewScreenKt.WebViewScreen(identityActivity.getPageUrl(), identityActivity.getViewModel(), setScreen$lambda$16$lambda$15$lambda$14$lambda$13(w5.a.c(identityActivity.getViewModel().isLoading(), Boolean.TRUE, (e0) null, (u.b) null, (CoroutineContext) null, mVar, 48, 14)), identityActivity.getDeviceId(), identityActivity.getDeviceGrantAssertion(), mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final boolean setScreen$lambda$16$lambda$15$lambda$14$lambda$13(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0, types: [android.content.Context, com.disney.id.android.ui.IdentityActivity] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.disney.id.android.ui.IdentityActivity] */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.disney.id.android.ui.IdentityActivity] */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    private final void tryStartWebActivity(Uri uri, TelemetryEventKey telemetryEventKey) {
        ?? r1;
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.setFlags(268435456);
        if (intent.resolveActivity(getPackageManager()) != null) {
            ?? r2 = this;
            r2.startActivity(intent);
            r1 = r2;
        } else {
            ?? r3 = this;
            Stumper.e$default(r3.getStumper$IdentitySDK_release(), TAG, "Unable to Start Activity for OpenURL: " + uri.getPath(), null, null, 12, null);
            Telemetry.appendCodes$default(r3.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, null, null, 56, null);
            r1 = r3;
        }
        Telemetry.finishEvent$default(r1.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final u1.c viewModel_delegate$lambda$8(IdentityActivity identityActivity) {
        TelemetryEventKey telemetryEventKey;
        TelemetryEventKey telemetryEventKey2;
        String string;
        TelemetryEventKey telemetryEventKey3;
        String string2;
        TelemetryEventKey telemetryEventKey4;
        Bundle extras = identityActivity.getIntent().getExtras();
        if (extras == null || (string2 = extras.getString(API_EVENT_KEY_EXTRA)) == null) {
            telemetryEventKey = null;
        } else {
            Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            try {
                telemetryEventKey4 = (TelemetryEventKey) (gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.fromJson(string2, TelemetryEventKey.class) : GsonInstrumentation.fromJson(gsonCreateStandardGson$default, string2, TelemetryEventKey.class));
            } catch (Exception unused) {
                Stumper.e$default(identityActivity.getStumper$IdentitySDK_release(), TAG, "Failed to parse API event key", null, null, 12, null);
                telemetryEventKey4 = null;
            }
            telemetryEventKey = telemetryEventKey4;
        }
        Bundle extras2 = identityActivity.getIntent().getExtras();
        if (extras2 == null || (string = extras2.getString(LAUNCH_EVENT_KEY_EXTRA)) == null) {
            telemetryEventKey2 = null;
        } else {
            Gson gsonCreateStandardGson$default2 = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            try {
                telemetryEventKey3 = (TelemetryEventKey) (gsonCreateStandardGson$default2 == null ? gsonCreateStandardGson$default2.fromJson(string, TelemetryEventKey.class) : GsonInstrumentation.fromJson(gsonCreateStandardGson$default2, string, TelemetryEventKey.class));
            } catch (Exception unused2) {
                Stumper.e$default(identityActivity.getStumper$IdentitySDK_release(), TAG, "Failed to parse launch event key", null, null, 12, null);
                if (telemetryEventKey != null) {
                    Telemetry.appendCodes$default(identityActivity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "error(parseLaunchEventKey)", null, null, 48, null);
                }
                telemetryEventKey3 = null;
            }
            telemetryEventKey2 = telemetryEventKey3;
        }
        Bundle extras3 = identityActivity.getIntent().getExtras();
        return new IdentityViewModelFactory(telemetryEventKey, telemetryEventKey2, identityActivity.getIdentityOptions(), identityActivity.getPageUrl(), extras3 != null ? extras3.getString(PPU_DATA_KEY) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(1, 0, 0);
        } else {
            overridePendingTransition(0, 0);
        }
    }

    @NotNull
    public final IdentityConfig getIdentityConfig$IdentitySDK_release() {
        IdentityConfig identityConfig = this.identityConfig;
        if (identityConfig != null) {
            return identityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityConfig");
        return null;
    }

    @NotNull
    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    @NotNull
    public final Telemetry getTelemetry$IdentitySDK_release() {
        Telemetry telemetry = this.telemetry;
        if (telemetry != null) {
            return telemetry;
        }
        Intrinsics.throwUninitializedPropertyAccessException("telemetry");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing(TAG);
        try {
            TraceMachine.enterMethod(this._nr_trace, "IdentityActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "IdentityActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        f1.a(getWindow());
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(0, 0, 0);
        } else {
            overridePendingTransition(0, 0);
        }
        if (Identity.INSTANCE.getLogLevel().compareTo(LogLevel.DEBUG) < 0 && Intrinsics.areEqual(Environment.PROD.INSTANCE, getIdentityConfig$IdentitySDK_release().getEnvironment())) {
            getWindow().setFlags(8192, 8192);
        }
        final n1 n1VarB = f1.b(getWindow(), getWindow().getDecorView());
        n1VarB.e(2);
        Intrinsics.checkNotNullExpressionValue(n1VarB, "apply(...)");
        r0.A0(getWindow().getDecorView(), new androidx.core.view.d0() { // from class: com.disney.id.android.ui.g
            public final l1 a(View view, l1 l1Var) {
                return IdentityActivity.onCreate$lambda$10(n1VarB, view, l1Var);
            }
        });
        getOnBackPressedDispatcher().f(new o0() { // from class: com.disney.id.android.ui.IdentityActivity.onCreate.2
            {
                super(true);
            }

            public void handleOnBackPressed() {
                kotlinx.coroutines.i.d(f0.a(IdentityActivity.this), g1.c().getImmediate(), (kotlinx.coroutines.r0) null, new IdentityActivity$onCreate$2$handleOnBackPressed$1(IdentityActivity.this, null), 2, (Object) null);
            }
        });
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass3(null), 3, (Object) null);
        setScreen();
        TraceMachine.exitMethod();
    }

    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    public final void setIdentityConfig$IdentitySDK_release(@NotNull IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<set-?>");
        this.identityConfig = identityConfig;
    }

    public final void setStumper$IdentitySDK_release(@NotNull Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    public final void setTelemetry$IdentitySDK_release(@NotNull Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(telemetry, "<set-?>");
        this.telemetry = telemetry;
    }
}
