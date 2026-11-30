package com.disney.id.android.lightbox;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Config;
import com.disney.id.android.ConfigHandler;
import com.disney.id.android.OneID;
import com.disney.id.android.OptionalConfigs;
import com.disney.id.android.SWID;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.databinding.ActivityLightboxBinding;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.EventAction;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.tracker.Tracker;
import com.disney.id.android.tracker.TrackerEventKey;
import com.disney.id.android.ui.IdentityActivity;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.x1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0010\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0001JB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0004R\"\u0010\u001e\u001a\u00020\u001d8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010:\u001a\u0002098\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010D\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010FR\u0016\u0010G\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010I\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010H¨\u0006K"}, d2 = {"Lcom/disney/id/android/lightbox/LightboxActivity;", "Landroidx/appcompat/app/d;", "Lcom/disney/id/android/lightbox/LightboxWebView$WebViewHolder;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "margin", C4Constants.LogDomain.DEFAULT, "setLayoutTopMargin", "(I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onDestroy", "showLoader", "hideLoader", C4Constants.LogDomain.DEFAULT, "showBack", "preventBack", "setCloseBehavior", "(ZZ)V", C4Constants.LogDomain.DEFAULT, "url", "openUrl", "(Ljava/lang/String;)V", "complete", "finish", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "Lcom/disney/id/android/SWID;", "swid", "Lcom/disney/id/android/SWID;", "getSwid$OneID_release", "()Lcom/disney/id/android/SWID;", "setSwid$OneID_release", "(Lcom/disney/id/android/SWID;)V", "Lcom/disney/id/android/tracker/Tracker;", "tracker", "Lcom/disney/id/android/tracker/Tracker;", "getTracker$OneID_release", "()Lcom/disney/id/android/tracker/Tracker;", "setTracker$OneID_release", "(Lcom/disney/id/android/tracker/Tracker;)V", "Lcom/disney/id/android/lightbox/OneIDWebViewFactory;", "webViewFactory", "Lcom/disney/id/android/lightbox/OneIDWebViewFactory;", "getWebViewFactory$OneID_release", "()Lcom/disney/id/android/lightbox/OneIDWebViewFactory;", "setWebViewFactory$OneID_release", "(Lcom/disney/id/android/lightbox/OneIDWebViewFactory;)V", "Lcom/disney/id/android/ConfigHandler;", "configHandler", "Lcom/disney/id/android/ConfigHandler;", "getConfigHandler$OneID_release", "()Lcom/disney/id/android/ConfigHandler;", "setConfigHandler$OneID_release", "(Lcom/disney/id/android/ConfigHandler;)V", "Lcom/disney/id/android/databinding/ActivityLightboxBinding;", "binding", "Lcom/disney/id/android/databinding/ActivityLightboxBinding;", "Lcom/disney/id/android/lightbox/LightboxWebView;", "webView", "Lcom/disney/id/android/lightbox/LightboxWebView;", "Z", "baseUiState", "I", "statusBarHeight", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nLightboxActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LightboxActivity.kt\ncom/disney/id/android/lightbox/LightboxActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,353:1\n1#2:354\n*E\n"})
public class LightboxActivity extends androidx.appcompat.app.d implements LightboxWebView.WebViewHolder, TraceFieldInterface {

    @NotNull
    public static final String ACTION_NAME_EXTRA = "actionName";

    @NotNull
    public static final String CONFIGS_EXTRA = "optionalConfigs";

    @NotNull
    public static final String EVENT_ID_EXTRA = "eventId";

    @NotNull
    public static final String PAGE_EXTRA = "page";
    public static final float STANDARD_BACKGROUND_DIM_AMOUNT = 0.45f;

    @NotNull
    public static final String UI_VERSION_EXTRA = "uiVersion";
    public Trace _nr_trace;
    private int baseUiState;
    private ActivityLightboxBinding binding;

    @Inject
    public ConfigHandler configHandler;

    @Inject
    public Logger logger;
    private boolean preventBack;
    private int statusBarHeight;

    @Inject
    public SWID swid;

    @Inject
    public Tracker tracker;

    @Nullable
    private LightboxWebView webView;

    @Inject
    public OneIDWebViewFactory webViewFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = LightboxActivity.class.getSimpleName();

    @NotNull
    private static final AtomicBoolean isPresenting = new AtomicBoolean(false);

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u000b*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/lightbox/LightboxActivity$Companion;", C4Constants.LogDomain.DEFAULT, "()V", "ACTION_NAME_EXTRA", C4Constants.LogDomain.DEFAULT, "CONFIGS_EXTRA", "EVENT_ID_EXTRA", "PAGE_EXTRA", "STANDARD_BACKGROUND_DIM_AMOUNT", C4Constants.LogDomain.DEFAULT, "TAG", "kotlin.jvm.PlatformType", "UI_VERSION_EXTRA", "isPresenting", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isPresenting$OneID_release", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AtomicBoolean isPresenting$OneID_release() {
            return LightboxActivity.isPresenting;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.lightbox.LightboxActivity$finish$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.disney.id.android.lightbox.LightboxActivity$finish$1", f = "LightboxActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LightboxActivity.this.new AnonymousClass1(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            super/*android.app.Activity*/.finish();
            if (Build.VERSION.SDK_INT >= 34) {
                LightboxActivity.this.overrideActivityTransition(1, 0, 0);
            } else {
                LightboxActivity.this.overridePendingTransition(0, 0);
            }
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.lightbox.LightboxActivity$onDestroy$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.disney.id.android.lightbox.LightboxActivity$onDestroy$1", f = "LightboxActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C01211 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C01211(Continuation<? super C01211> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0() {
            LightboxActivity.INSTANCE.isPresenting$OneID_release().set(false);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return LightboxActivity.this.new C01211(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LightboxActivity.this.runOnUiThread(new Runnable() { // from class: com.disney.id.android.lightbox.d
                @Override // java.lang.Runnable
                public final void run() {
                    LightboxActivity.C01211.invokeSuspend$lambda$0();
                }
            });
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public LightboxActivity() {
        OneIDDagger.getComponent().inject(this);
        LightboxWebView lightboxWebView = null;
        LightboxWebView oneIDWebView$default = OneIDWebViewFactory.getOneIDWebView$default(getWebViewFactory$OneID_release(), null, 1, null);
        if (oneIDWebView$default == null) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            Logger.DefaultImpls.e$default(logger$OneID_release, str, "Unable to get webView", null, 4, null);
        } else {
            lightboxWebView = oneIDWebView$default;
        }
        this.webView = lightboxWebView;
        this.statusBarHeight = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsets onCreate$lambda$1(LightboxActivity lightboxActivity, View view, WindowInsets windowInsets) {
        Intrinsics.checkNotNullParameter(lightboxActivity, "this$0");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(windowInsets, "insets");
        if (lightboxActivity.statusBarHeight == -1) {
            lightboxActivity.setLayoutTopMargin(windowInsets.getSystemWindowInsetTop());
        }
        lightboxActivity.statusBarHeight = windowInsets.getSystemWindowInsetTop();
        return windowInsets;
    }

    private final void setLayoutTopMargin(int margin) {
        ActivityLightboxBinding activityLightboxBinding = this.binding;
        ActivityLightboxBinding activityLightboxBinding2 = null;
        if (activityLightboxBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLightboxBinding = null;
        }
        ViewGroup.LayoutParams layoutParams = activityLightboxBinding.oneidLightbox.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = margin;
        ActivityLightboxBinding activityLightboxBinding3 = this.binding;
        if (activityLightboxBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLightboxBinding2 = activityLightboxBinding3;
        }
        activityLightboxBinding2.oneidLightbox.setLayoutParams(layoutParams2);
    }

    @Override // com.disney.id.android.lightbox.LightboxWebView.WebViewHolder
    public void complete() {
        finish();
    }

    public void finish() {
        kotlinx.coroutines.i.d(q0.a(g1.c().getImmediate().plus(i2.b((f2) null, 1, (Object) null))), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @NotNull
    public final ConfigHandler getConfigHandler$OneID_release() {
        ConfigHandler configHandler = this.configHandler;
        if (configHandler != null) {
            return configHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configHandler");
        return null;
    }

    @NotNull
    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    @NotNull
    public final SWID getSwid$OneID_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    @NotNull
    public final Tracker getTracker$OneID_release() {
        Tracker tracker = this.tracker;
        if (tracker != null) {
            return tracker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tracker");
        return null;
    }

    @NotNull
    public final OneIDWebViewFactory getWebViewFactory$OneID_release() {
        OneIDWebViewFactory oneIDWebViewFactory = this.webViewFactory;
        if (oneIDWebViewFactory != null) {
            return oneIDWebViewFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("webViewFactory");
        return null;
    }

    @Override // com.disney.id.android.lightbox.LightboxWebView.WebViewHolder
    public void hideLoader() {
        ActivityLightboxBinding activityLightboxBinding = this.binding;
        if (activityLightboxBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLightboxBinding = null;
        }
        activityLightboxBinding.oneidLoaderView.setVisibility(4);
    }

    public void onBackPressed() {
        ActivityLightboxBinding activityLightboxBinding = this.binding;
        ActivityLightboxBinding activityLightboxBinding2 = null;
        if (activityLightboxBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLightboxBinding = null;
        }
        WebView webView = (WebView) activityLightboxBinding.oneidLightbox.findViewWithTag(OneIDWebView.EXTRA_WEB_VIEW_TAG);
        if (webView == null) {
            if (this.preventBack) {
                return;
            }
            LightboxWebView lightboxWebView = this.webView;
            if (lightboxWebView != null) {
                lightboxWebView.complete();
            }
            super/*androidx.activity.s*/.onBackPressed();
            return;
        }
        ActivityLightboxBinding activityLightboxBinding3 = this.binding;
        if (activityLightboxBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLightboxBinding2 = activityLightboxBinding3;
        }
        activityLightboxBinding2.oneidLightbox.removeView(webView);
        WebViewInstrumentationCallbacks.loadUrlCalled(webView);
        webView.loadUrl(IdentityActivity.BLANK_URL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        OneIDTrackerEvent oneIDTrackerEvent;
        String str;
        String string;
        String string2;
        String string3;
        String string4;
        OneIDTrackerEvent event;
        String string5;
        TraceMachine.startTracing("LightboxActivity");
        OptionalConfigs optionalConfigs = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "LightboxActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "LightboxActivity#onCreate", (ArrayList) null);
        }
        super/*androidx.fragment.app.r*/.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(0, 0, 0);
        } else {
            overridePendingTransition(0, 0);
        }
        Config config = getConfigHandler$OneID_release().get();
        if (config.getLogLevel().compareTo(OneID.LogLevel.DEBUG) < 0 && OneID.Environment.PROD == config.getEnvironment()) {
            getWindow().setFlags(8192, 8192);
        }
        ActivityLightboxBinding activityLightboxBindingInflate = ActivityLightboxBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityLightboxBindingInflate, "inflate(...)");
        this.binding = activityLightboxBindingInflate;
        if (activityLightboxBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLightboxBindingInflate = null;
        }
        setContentView(activityLightboxBindingInflate.getRoot());
        Logger logger$OneID_release = getLogger$OneID_release();
        String str2 = TAG;
        Intrinsics.checkNotNullExpressionValue(str2, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str2, "adding webview", null, 4, null);
        LightboxWebView lightboxWebView = this.webView;
        if (lightboxWebView != null) {
            lightboxWebView.setHolder(this);
        }
        ActivityLightboxBinding activityLightboxBinding = this.binding;
        if (activityLightboxBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLightboxBinding = null;
        }
        this.baseUiState = activityLightboxBinding.oneidLightbox.getSystemUiVisibility();
        ActivityLightboxBinding activityLightboxBinding2 = this.binding;
        if (activityLightboxBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLightboxBinding2 = null;
        }
        activityLightboxBinding2.oneidLightbox.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.disney.id.android.lightbox.c
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return LightboxActivity.onCreate$lambda$1(this.a, view, windowInsets);
            }
        });
        Bundle extras = getIntent().getExtras();
        if (extras == null || (string4 = extras.getString(EVENT_ID_EXTRA)) == null) {
            oneIDTrackerEvent = null;
        } else {
            Bundle extras2 = getIntent().getExtras();
            if (extras2 == null || (string5 = extras2.getString(ACTION_NAME_EXTRA)) == null) {
                event = null;
            } else {
                Tracker tracker$OneID_release = getTracker$OneID_release();
                Intrinsics.checkNotNull(string5);
                event = tracker$OneID_release.getEvent(new TrackerEventKey(string4, string5));
            }
            oneIDTrackerEvent = event;
        }
        if (oneIDTrackerEvent == null) {
            Logger logger$OneID_release2 = getLogger$OneID_release();
            Intrinsics.checkNotNullExpressionValue(str2, "TAG");
            Logger.DefaultImpls.w$default(logger$OneID_release2, str2, "Lightbox launched without a tracking event active", null, 4, null);
        }
        Object obj = this.webView;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.webkit.WebView");
        ViewParent parent = ((WebView) obj).getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            Logger logger$OneID_release3 = getLogger$OneID_release();
            Intrinsics.checkNotNullExpressionValue(str2, "TAG");
            Logger.DefaultImpls.w$default(logger$OneID_release3, str2, "Webview not detached from previous parent.  Detaching on this activity start.", null, 4, null);
            if (oneIDTrackerEvent != null) {
                str = "null cannot be cast to non-null type android.webkit.WebView";
                OneIDTrackerEvent.appendCodes$OneID_release$default(oneIDTrackerEvent, null, null, "webviewStillAttached(true)", 3, null);
                androidx.appcompat.app.d context = viewGroup.getContext();
                androidx.appcompat.app.d dVar = context instanceof LightboxActivity ? (LightboxActivity) context : null;
                if (dVar != null) {
                    Bundle extras3 = dVar.getIntent().getExtras();
                    if (extras3 != null && (string3 = extras3.getString(EVENT_ID_EXTRA)) != null) {
                        OneIDTrackerEvent.appendCodes$OneID_release$default(oneIDTrackerEvent, null, null, "previousEvent(" + string3 + ")", 3, null);
                    }
                    Bundle extras4 = dVar.getIntent().getExtras();
                    if (extras4 != null && (string2 = extras4.getString(ACTION_NAME_EXTRA)) != null) {
                        OneIDTrackerEvent.appendCodes$OneID_release$default(oneIDTrackerEvent, null, null, "previousAction(" + string2 + ")", 3, null);
                    }
                }
            } else {
                str = "null cannot be cast to non-null type android.webkit.WebView";
            }
            Object obj2 = this.webView;
            Intrinsics.checkNotNull(obj2, str);
            viewGroup.removeView((WebView) obj2);
        } else {
            str = "null cannot be cast to non-null type android.webkit.WebView";
        }
        ActivityLightboxBinding activityLightboxBinding3 = this.binding;
        if (activityLightboxBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLightboxBinding3 = null;
        }
        FrameLayout frameLayout = activityLightboxBinding3.oneidLightbox;
        Object obj3 = this.webView;
        Intrinsics.checkNotNull(obj3, str);
        frameLayout.addView((WebView) obj3);
        ActivityLightboxBinding activityLightboxBinding4 = this.binding;
        if (activityLightboxBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLightboxBinding4 = null;
        }
        activityLightboxBinding4.oneidLoaderView.bringToFront();
        Bundle extras5 = getIntent().getExtras();
        if (((String) (extras5 != null ? extras5.get(UI_VERSION_EXTRA) : null)) != null) {
            ActivityLightboxBinding activityLightboxBinding5 = this.binding;
            if (activityLightboxBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLightboxBinding5 = null;
            }
            activityLightboxBinding5.forceVersionMessage.bringToFront();
            ActivityLightboxBinding activityLightboxBinding6 = this.binding;
            if (activityLightboxBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLightboxBinding6 = null;
            }
            activityLightboxBinding6.forceVersionMessage.setVisibility(0);
            Logger logger$OneID_release4 = getLogger$OneID_release();
            Intrinsics.checkNotNullExpressionValue(str2, "TAG");
            Logger.DefaultImpls.e$default(logger$OneID_release4, str2, "UI version has been overridden. \nPlease remove forceUIVersion metadata before shipping your app. \nforceUIVersion metadata can be found in app manifest xml.", null, 4, null);
        }
        Bundle extras6 = getIntent().getExtras();
        LightboxWebView.LightboxPage lightboxPage = (LightboxWebView.LightboxPage) (extras6 != null ? extras6.get(PAGE_EXTRA) : null);
        if (lightboxPage == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Page must be provided");
            TraceMachine.exitMethod();
            throw illegalArgumentException;
        }
        Bundle extras7 = getIntent().getExtras();
        if (extras7 != null && (string = extras7.getString(CONFIGS_EXTRA, null)) != null) {
            optionalConfigs = new OptionalConfigs(new JSONObject(string));
        }
        lightboxPage.setOptionalConfigs(optionalConfigs);
        LightboxWebView lightboxWebView2 = this.webView;
        if (lightboxWebView2 != null) {
            lightboxWebView2.showPage(lightboxPage, oneIDTrackerEvent);
        }
        TraceMachine.exitMethod();
    }

    protected void onDestroy() {
        LightboxWebView lightboxWebView = this.webView;
        if (lightboxWebView != null) {
            LightboxWebView.DefaultImpls.showPage$default(lightboxWebView, LightboxWebView.LightboxPage.READY, null, 2, null);
        }
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "removing webview", null, 4, null);
        ActivityLightboxBinding activityLightboxBinding = this.binding;
        if (activityLightboxBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLightboxBinding = null;
        }
        FrameLayout frameLayout = activityLightboxBinding.oneidLightbox;
        Object obj = this.webView;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.webkit.WebView");
        frameLayout.removeView((WebView) obj);
        LightboxWebView lightboxWebView2 = this.webView;
        if (lightboxWebView2 != null) {
            lightboxWebView2.setHolder(null);
        }
        super.onDestroy();
        kotlinx.coroutines.i.d(x1.a, (CoroutineContext) null, (r0) null, new C01211(null), 3, (Object) null);
    }

    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    @Override // com.disney.id.android.lightbox.LightboxWebView.WebViewHolder
    public void openUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        final TrackerEventKey trackerEventKeyStartConversationEvent$default = Tracker.DefaultImpls.startConversationEvent$default(getTracker$OneID_release(), null, EventAction.EVENT_EXTERNAL_LINK, getSwid$OneID_release().get(), "url(" + url + ")", null, 17, null);
        final Uri uri = Uri.parse(url);
        BrowserPromptDialog.Companion companion = BrowserPromptDialog.INSTANCE;
        Intrinsics.checkNotNull(uri);
        companion.getDialog(uri, new BrowserPromptDialog.BrowserPromptListener() { // from class: com.disney.id.android.lightbox.LightboxActivity$openUrl$promptDialog$1
            @Override // com.disney.id.android.lightbox.BrowserPromptDialog.BrowserPromptListener
            public void onApprove() {
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", uri);
                    intent.setFlags(268435456);
                    this.startActivity(intent);
                    Tracker.DefaultImpls.finishEvent$default(this.getTracker$OneID_release(), trackerEventKeyStartConversationEvent$default, false, null, null, null, false, 62, null);
                } catch (ActivityNotFoundException e) {
                    Logger logger$OneID_release = this.getLogger$OneID_release();
                    String str = LightboxActivity.TAG;
                    Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                    logger$OneID_release.wtf(str, "Failed to open URL.", e);
                    OneIDTrackerEvent event = this.getTracker$OneID_release().getEvent(trackerEventKeyStartConversationEvent$default);
                    if (event != null) {
                        event.appendCodes$OneID_release(OneIDTrackerEvent.ERROR_CODE_BROWSER_LAUNCH_FAILURE, OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE, e.getMessage());
                    }
                    Tracker.DefaultImpls.finishEvent$default(this.getTracker$OneID_release(), trackerEventKeyStartConversationEvent$default, false, null, null, null, false, 62, null);
                }
            }

            @Override // com.disney.id.android.lightbox.BrowserPromptDialog.BrowserPromptListener
            public void onDeny() {
                OneIDTrackerEvent event = this.getTracker$OneID_release().getEvent(trackerEventKeyStartConversationEvent$default);
                if (event != null) {
                    event.appendCodes$OneID_release("USER_CANCELLED", OneIDTrackerEvent.ERROR_CATEGORY_FAILURE_BY_DESIGN, null);
                }
                Tracker.DefaultImpls.finishEvent$default(this.getTracker$OneID_release(), trackerEventKeyStartConversationEvent$default, false, null, null, null, false, 62, null);
            }
        }).show(getSupportFragmentManager(), "BPD");
    }

    @Override // com.disney.id.android.lightbox.LightboxWebView.WebViewHolder
    public void setCloseBehavior(boolean showBack, boolean preventBack) {
        this.preventBack = preventBack;
        ActivityLightboxBinding activityLightboxBinding = null;
        if (showBack) {
            ActivityLightboxBinding activityLightboxBinding2 = this.binding;
            if (activityLightboxBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityLightboxBinding = activityLightboxBinding2;
            }
            activityLightboxBinding.oneidLightbox.setSystemUiVisibility(this.baseUiState);
            setLayoutTopMargin(0);
            return;
        }
        ActivityLightboxBinding activityLightboxBinding3 = this.binding;
        if (activityLightboxBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLightboxBinding = activityLightboxBinding3;
        }
        activityLightboxBinding.oneidLightbox.setSystemUiVisibility(2818);
        setLayoutTopMargin(this.statusBarHeight);
    }

    public final void setConfigHandler$OneID_release(@NotNull ConfigHandler configHandler) {
        Intrinsics.checkNotNullParameter(configHandler, "<set-?>");
        this.configHandler = configHandler;
    }

    public final void setLogger$OneID_release(@NotNull Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "<set-?>");
        this.logger = logger;
    }

    public final void setSwid$OneID_release(@NotNull SWID swid) {
        Intrinsics.checkNotNullParameter(swid, "<set-?>");
        this.swid = swid;
    }

    public final void setTracker$OneID_release(@NotNull Tracker tracker) {
        Intrinsics.checkNotNullParameter(tracker, "<set-?>");
        this.tracker = tracker;
    }

    public final void setWebViewFactory$OneID_release(@NotNull OneIDWebViewFactory oneIDWebViewFactory) {
        Intrinsics.checkNotNullParameter(oneIDWebViewFactory, "<set-?>");
        this.webViewFactory = oneIDWebViewFactory;
    }

    @Override // com.disney.id.android.lightbox.LightboxWebView.WebViewHolder
    public void showLoader() {
        ActivityLightboxBinding activityLightboxBinding = this.binding;
        if (activityLightboxBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLightboxBinding = null;
        }
        activityLightboxBinding.oneidLoaderView.setVisibility(0);
    }
}
