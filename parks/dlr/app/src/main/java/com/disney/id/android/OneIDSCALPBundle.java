package com.disney.id.android;

import android.content.Context;
import android.os.Looper;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bundler.Bundler;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.lightbox.LightboxWebView;
import com.disney.id.android.lightbox.OneIDWebViewFactory;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.EventAction;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.tracker.Tracker;
import com.disney.id.android.tracker.TrackerEventKey;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 Q2\u00020\u0001:\u0001QB\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0096@¢\u0006\u0002\u0010KJ \u0010L\u001a\u00020F2\u0006\u0010G\u001a\u00020H2\u0006\u0010M\u001a\u00020F2\u0006\u0010N\u001a\u00020FH\u0016J\u0016\u0010O\u001a\u00020J2\u0006\u0010G\u001a\u00020HH\u0096@¢\u0006\u0002\u0010PR\u001e\u0010\u0003\u001a\u00020\u00048\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00168\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\u00020\u001c8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010'\u001a\u00020(8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001e\u0010-\u001a\u00020.8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001e\u00103\u001a\u0002048\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u00109\u001a\u00020:X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001e\u0010?\u001a\u00020@8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D¨\u0006R"}, d2 = {"Lcom/disney/id/android/OneIDSCALPBundle;", "Lcom/disney/id/android/SCALPBundle;", "()V", "bundler", "Lcom/disney/id/android/bundler/Bundler;", "getBundler$OneID_release", "()Lcom/disney/id/android/bundler/Bundler;", "setBundler$OneID_release", "(Lcom/disney/id/android/bundler/Bundler;)V", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "getContext$OneID_release", "()Landroid/content/Context;", "setContext$OneID_release", "(Landroid/content/Context;)V", "guestHandler", "Lcom/disney/id/android/GuestHandler;", "getGuestHandler$OneID_release", "()Lcom/disney/id/android/GuestHandler;", "setGuestHandler$OneID_release", "(Lcom/disney/id/android/GuestHandler;)V", "initializationCallbackHolder", "Lcom/disney/id/android/InitializationCallbackHolder;", "getInitializationCallbackHolder$OneID_release", "()Lcom/disney/id/android/InitializationCallbackHolder;", "setInitializationCallbackHolder$OneID_release", "(Lcom/disney/id/android/InitializationCallbackHolder;)V", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "oneIDWebView", "Lcom/disney/id/android/lightbox/LightboxWebView;", "getOneIDWebView$OneID_release", "()Lcom/disney/id/android/lightbox/LightboxWebView;", "setOneIDWebView$OneID_release", "(Lcom/disney/id/android/lightbox/LightboxWebView;)V", "scalpController", "Lcom/disney/id/android/SCALPController;", "getScalpController$OneID_release", "()Lcom/disney/id/android/SCALPController;", "setScalpController$OneID_release", "(Lcom/disney/id/android/SCALPController;)V", "swid", "Lcom/disney/id/android/SWID;", "getSwid$OneID_release", "()Lcom/disney/id/android/SWID;", "setSwid$OneID_release", "(Lcom/disney/id/android/SWID;)V", "tracker", "Lcom/disney/id/android/tracker/Tracker;", "getTracker$OneID_release", "()Lcom/disney/id/android/tracker/Tracker;", "setTracker$OneID_release", "(Lcom/disney/id/android/tracker/Tracker;)V", "version", "", "getVersion$OneID_release", "()Ljava/lang/String;", "setVersion$OneID_release", "(Ljava/lang/String;)V", "webViewFactory", "Lcom/disney/id/android/lightbox/OneIDWebViewFactory;", "getWebViewFactory$OneID_release", "()Lcom/disney/id/android/lightbox/OneIDWebViewFactory;", "setWebViewFactory$OneID_release", "(Lcom/disney/id/android/lightbox/OneIDWebViewFactory;)V", "initializeBundle", "", "conversationEventKey", "Lcom/disney/id/android/tracker/TrackerEventKey;", "configData", "Lcom/disney/id/android/ConfigData;", "(Lcom/disney/id/android/tracker/TrackerEventKey;Lcom/disney/id/android/ConfigData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadBundleIntoWebview", "new", "previousLightboxReadyState", "loadSCALP", "(Lcom/disney/id/android/tracker/TrackerEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class OneIDSCALPBundle implements SCALPBundle {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = OneIDSCALPBundle.class.getSimpleName();

    @Inject
    public Bundler bundler;

    @Inject
    public Context context;

    @Inject
    public GuestHandler guestHandler;

    @Inject
    public InitializationCallbackHolder initializationCallbackHolder;

    @Inject
    public Logger logger;

    @Nullable
    private LightboxWebView oneIDWebView;

    @Inject
    public SCALPController scalpController;

    @Inject
    public SWID swid;

    @Inject
    public Tracker tracker;
    public String version;

    @Inject
    public OneIDWebViewFactory webViewFactory;

    /* JADX INFO: renamed from: com.disney.id.android.OneIDSCALPBundle$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.disney.id.android.OneIDSCALPBundle$2", f = "OneIDSCALPBundle.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = OneIDSCALPBundle.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OneIDSCALPBundle oneIDSCALPBundle = OneIDSCALPBundle.this;
            LightboxWebView lightboxWebView = null;
            LightboxWebView oneIDWebView$default = OneIDWebViewFactory.getOneIDWebView$default(oneIDSCALPBundle.getWebViewFactory$OneID_release(), null, 1, null);
            if (oneIDWebView$default == null) {
                Logger logger$OneID_release = OneIDSCALPBundle.this.getLogger$OneID_release();
                String tAG$OneID_release = OneIDSCALPBundle.INSTANCE.getTAG$OneID_release();
                Intrinsics.checkNotNullExpressionValue(tAG$OneID_release, "<get-TAG>(...)");
                Logger.DefaultImpls.e$default(logger$OneID_release, tAG$OneID_release, "Unable to get webView", null, 4, null);
            } else {
                lightboxWebView = oneIDWebView$default;
            }
            oneIDSCALPBundle.setOneIDWebView$OneID_release(lightboxWebView);
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/id/android/OneIDSCALPBundle$Companion;", "", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG$OneID_release", "()Ljava/lang/String;", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG$OneID_release() {
            return OneIDSCALPBundle.TAG;
        }

        private Companion() {
        }
    }

    public OneIDSCALPBundle() {
        OneIDDagger.getComponent().inject(this);
        LightboxWebView lightboxWebView = null;
        if (!Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            i.d(q0.a(i2.b((f2) null, 1, (Object) null).plus(g1.c().getImmediate())), (CoroutineContext) null, (r0) null, new AnonymousClass2(null), 3, (Object) null);
            return;
        }
        LightboxWebView oneIDWebView$default = OneIDWebViewFactory.getOneIDWebView$default(getWebViewFactory$OneID_release(), null, 1, null);
        if (oneIDWebView$default == null) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            Logger.DefaultImpls.e$default(logger$OneID_release, str, "Unable to get webView", null, 4, null);
        } else {
            lightboxWebView = oneIDWebView$default;
        }
        this.oneIDWebView = lightboxWebView;
    }

    @NotNull
    public final Bundler getBundler$OneID_release() {
        Bundler bundler = this.bundler;
        if (bundler != null) {
            return bundler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bundler");
        return null;
    }

    @NotNull
    public final Context getContext$OneID_release() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        return null;
    }

    @NotNull
    public final GuestHandler getGuestHandler$OneID_release() {
        GuestHandler guestHandler = this.guestHandler;
        if (guestHandler != null) {
            return guestHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestHandler");
        return null;
    }

    @NotNull
    public final InitializationCallbackHolder getInitializationCallbackHolder$OneID_release() {
        InitializationCallbackHolder initializationCallbackHolder = this.initializationCallbackHolder;
        if (initializationCallbackHolder != null) {
            return initializationCallbackHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("initializationCallbackHolder");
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

    @Nullable
    /* JADX INFO: renamed from: getOneIDWebView$OneID_release, reason: from getter */
    public final LightboxWebView getOneIDWebView() {
        return this.oneIDWebView;
    }

    @NotNull
    public final SCALPController getScalpController$OneID_release() {
        SCALPController sCALPController = this.scalpController;
        if (sCALPController != null) {
            return sCALPController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scalpController");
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
    public final String getVersion$OneID_release() {
        String str = this.version;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("version");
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

    @Override // com.disney.id.android.SCALPBundle
    @Nullable
    public Object initializeBundle(@NotNull final TrackerEventKey trackerEventKey, @NotNull final ConfigData configData, @NotNull Continuation<? super Boolean> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        Bundler.Listener listener = new Bundler.Listener() { // from class: com.disney.id.android.OneIDSCALPBundle$initializeBundle$2$listener$1
            @Override // com.disney.id.android.bundler.Bundler.Listener
            public void onComplete(boolean z) {
                Logger logger$OneID_release = this.this$0.getLogger$OneID_release();
                String tAG$OneID_release = OneIDSCALPBundle.INSTANCE.getTAG$OneID_release();
                Intrinsics.checkNotNullExpressionValue(tAG$OneID_release, "<get-TAG>(...)");
                Logger.DefaultImpls.d$default(logger$OneID_release, tAG$OneID_release, "Bundler worker download complete // new = " + z, null, 4, null);
                this.this$0.loadBundleIntoWebview(trackerEventKey, z, configData.getPreviousState());
                Continuation<Boolean> continuation2 = safeContinuation;
                Result.Companion companion = Result.Companion;
                continuation2.resumeWith(Result.constructor-impl(Boolean.TRUE));
            }

            @Override // com.disney.id.android.bundler.Bundler.Listener
            public void onFailure(@NotNull TrackerEventKey transactionEventKey) {
                Intrinsics.checkNotNullParameter(transactionEventKey, "transactionEventKey");
                Logger logger$OneID_release = this.this$0.getLogger$OneID_release();
                String tAG$OneID_release = OneIDSCALPBundle.INSTANCE.getTAG$OneID_release();
                Intrinsics.checkNotNullExpressionValue(tAG$OneID_release, "<get-TAG>(...)");
                Logger.DefaultImpls.d$default(logger$OneID_release, tAG$OneID_release, "Bundler worker download failed", null, 4, null);
                Tracker.DefaultImpls.finishEvent$default(this.this$0.getTracker$OneID_release(), transactionEventKey, false, OneIDTrackerEvent.ERROR_CODE_INVALID_RESPONSE, OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, null, false, 48, null);
                Tracker.DefaultImpls.finishEvent$default(this.this$0.getTracker$OneID_release(), trackerEventKey, false, null, OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, "bundle(error)", false, 32, null);
                Continuation<Boolean> continuation2 = safeContinuation;
                Result.Companion companion = Result.Companion;
                continuation2.resumeWith(Result.constructor-impl(Boolean.FALSE));
            }
        };
        Logger logger$OneID_release = getLogger$OneID_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Logger.DefaultImpls.d$default(logger$OneID_release, str, "Attempting to initialize bundler // bundleVersion =" + configData.getBundleVersion() + ", URL = " + configData.getBundlerURL(), null, 4, null);
        getBundler$OneID_release().initialize(trackerEventKey.getId(), configData.getBundleVersion(), configData.getBundlerURL(), listener);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008b  */
    /* JADX WARN: Code duplicated, block: B:28:0x009f  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b7  */
    @Override // com.disney.id.android.SCALPBundle
    public boolean loadBundleIntoWebview(@NotNull TrackerEventKey conversationEventKey, boolean z, boolean previousLightboxReadyState) {
        Context context$OneID_release;
        LightboxWebView lightboxWebView;
        boolean zLoadBundle$default;
        boolean z2;
        LightboxWebView lightboxWebView2;
        LightboxWebView lightboxWebView3;
        Intrinsics.checkNotNullParameter(conversationEventKey, "conversationEventKey");
        OneIDTrackerEvent event = getTracker$OneID_release().getEvent(conversationEventKey);
        setVersion$OneID_release(getBundler$OneID_release().getBundleVersion());
        LightboxWebView lightboxWebView4 = this.oneIDWebView;
        if (lightboxWebView4 != null) {
            lightboxWebView4.bundleVersion(getVersion$OneID_release());
        }
        if (z || (lightboxWebView2 = this.oneIDWebView) == null) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            Logger.DefaultImpls.d$default(logger$OneID_release, str, "Bundler telling webview to load bundle", null, 4, null);
            if (event != null) {
                event.appendCodes$OneID_release(null, null, "bundle(loading)");
            }
            context$OneID_release = getContext$OneID_release();
            lightboxWebView = this.oneIDWebView;
            if (lightboxWebView != null) {
                zLoadBundle$default = LightboxWebView.DefaultImpls.loadBundle$default(lightboxWebView, context$OneID_release, conversationEventKey, false, 4, null);
            } else {
                zLoadBundle$default = false;
            }
            z2 = zLoadBundle$default;
        } else {
            z2 = true;
            if (lightboxWebView2.getBundleLoaded()) {
                Logger logger$OneID_release2 = getLogger$OneID_release();
                String str2 = TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                Logger.DefaultImpls.d$default(logger$OneID_release2, str2, "Bundler resetting lightboxReady to " + previousLightboxReadyState, null, 4, null);
                if (event != null) {
                    event.appendCodes$OneID_release(null, null, "bundle(loaded)");
                }
                LightboxWebView lightboxWebView5 = this.oneIDWebView;
                if (lightboxWebView5 != null) {
                    lightboxWebView5.setLightboxReady(previousLightboxReadyState);
                }
                LightboxWebView lightboxWebView6 = this.oneIDWebView;
                if (lightboxWebView6 != null && lightboxWebView6.getLightboxReady() && (lightboxWebView3 = this.oneIDWebView) != null) {
                    lightboxWebView3.setStarterPage();
                }
                Tracker.DefaultImpls.finishEvent$default(getTracker$OneID_release(), conversationEventKey, false, null, null, null, false, 62, null);
            } else {
                Logger logger$OneID_release3 = getLogger$OneID_release();
                String str3 = TAG;
                Intrinsics.checkNotNullExpressionValue(str3, "TAG");
                Logger.DefaultImpls.d$default(logger$OneID_release3, str3, "Bundler telling webview to load bundle", null, 4, null);
                if (event != null) {
                    event.appendCodes$OneID_release(null, null, "bundle(loading)");
                }
                context$OneID_release = getContext$OneID_release();
                lightboxWebView = this.oneIDWebView;
                if (lightboxWebView != null) {
                    zLoadBundle$default = LightboxWebView.DefaultImpls.loadBundle$default(lightboxWebView, context$OneID_release, conversationEventKey, false, 4, null);
                } else {
                    zLoadBundle$default = false;
                }
                z2 = zLoadBundle$default;
            }
        }
        if (z2 && getInitializationCallbackHolder$OneID_release().getCurrentState() != OneIDState.Renewing) {
            InitializationCallbackHolder initializationCallbackHolder$OneID_release = getInitializationCallbackHolder$OneID_release();
            OneIDState oneIDState = OneIDState.Ready;
            initializationCallbackHolder$OneID_release.reportState(oneIDState);
            TrackerEventKey trackerEventKey = getInitializationCallbackHolder$OneID_release().getTrackerEventKey();
            if ((trackerEventKey != null ? trackerEventKey.getId() : null) != null) {
                Tracker tracker$OneID_release = getTracker$OneID_release();
                TrackerEventKey trackerEventKey2 = getInitializationCallbackHolder$OneID_release().getTrackerEventKey();
                Intrinsics.checkNotNull(trackerEventKey2);
                Tracker.DefaultImpls.finishEvent$default(tracker$OneID_release, trackerEventKey2, false, null, null, "oneidstate(" + oneIDState + ")", false, 44, null);
                getInitializationCallbackHolder$OneID_release().setTrackerEventKey(null);
            }
        }
        return z2;
    }

    @Override // com.disney.id.android.SCALPBundle
    @Nullable
    public Object loadSCALP(@NotNull TrackerEventKey trackerEventKey, @NotNull Continuation<? super ConfigData> continuation) {
        Profile profile;
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        final TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(getTracker$OneID_release(), trackerEventKey.getId(), EventAction.LOG_GET_CONFIG_DATA, getSwid$OneID_release().get(), "from(sdkinit)", null, 16, null);
        Guest guest = getGuestHandler$OneID_release().get();
        String ageBand = (guest == null || (profile = guest.getProfile()) == null) ? null : profile.getAgeBand();
        LightboxWebView lightboxWebView = this.oneIDWebView;
        final boolean lightboxReady = lightboxWebView != null ? lightboxWebView.getLightboxReady() : false;
        getScalpController$OneID_release().load(trackerEventKeyStartTransactionEvent$default.getId(), getContext$OneID_release(), ageBand, new SCALPController.LoadListener() { // from class: com.disney.id.android.OneIDSCALPBundle$loadSCALP$2$loadListener$1
            @Override // com.disney.id.android.SCALPController.LoadListener
            public void configLoadComplete(@NotNull String bundleVersion, @NotNull String bundlerURL) {
                Intrinsics.checkNotNullParameter(bundleVersion, "bundleVersion");
                Intrinsics.checkNotNullParameter(bundlerURL, "bundlerURL");
                Logger logger$OneID_release = this.this$0.getLogger$OneID_release();
                String tAG$OneID_release = OneIDSCALPBundle.INSTANCE.getTAG$OneID_release();
                Intrinsics.checkNotNullExpressionValue(tAG$OneID_release, "<get-TAG>(...)");
                Logger.DefaultImpls.d$default(logger$OneID_release, tAG$OneID_release, "SCALP load complete // bundleVersion = " + bundleVersion + " // url = " + bundlerURL, null, 4, null);
                this.this$0.setVersion$OneID_release(bundleVersion);
                OneIDTrackerEvent event = this.this$0.getTracker$OneID_release().getEvent(trackerEventKeyStartTransactionEvent$default);
                if (event != null) {
                    event.appendCodes$OneID_release(null, null, "scalp(success)");
                }
                try {
                    Continuation<ConfigData> continuation2 = safeContinuation;
                    Result.Companion companion = Result.Companion;
                    continuation2.resumeWith(Result.constructor-impl(new ConfigData(bundleVersion, bundlerURL, lightboxReady)));
                } catch (IllegalStateException unused) {
                    Tracker.DefaultImpls.trackInstantEvent$default(this.this$0.getTracker$OneID_release(), trackerEventKeyStartTransactionEvent$default.getId(), false, EventAction.LOG_ERROR_RESUME_COROUTINE, this.this$0.getSwid$OneID_release().get(), OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE, OneIDTrackerEvent.ERROR_CODE_EXTRA_RESUME, "scalp(successblock)", null, false, RecyclerViewConstants.TEXT_AND_DESCRIPTION_ITEM, null);
                    Logger logger$OneID_release2 = this.this$0.getLogger$OneID_release();
                    String tAG$OneID_release2 = OneIDSCALPBundle.INSTANCE.getTAG$OneID_release();
                    Intrinsics.checkNotNullExpressionValue(tAG$OneID_release2, "<get-TAG>(...)");
                    Logger.DefaultImpls.d$default(logger$OneID_release2, tAG$OneID_release2, "SCALP coroutine double resume trapped // success block", null, 4, null);
                }
            }

            @Override // com.disney.id.android.SCALPController.LoadListener
            public void configLoadError(@NotNull TrackerEventKey transactionEventKey, @NotNull String error) {
                Intrinsics.checkNotNullParameter(transactionEventKey, "transactionEventKey");
                Intrinsics.checkNotNullParameter(error, "error");
                Logger logger$OneID_release = this.this$0.getLogger$OneID_release();
                String tAG$OneID_release = OneIDSCALPBundle.INSTANCE.getTAG$OneID_release();
                Intrinsics.checkNotNullExpressionValue(tAG$OneID_release, "<get-TAG>(...)");
                Logger.DefaultImpls.d$default(logger$OneID_release, tAG$OneID_release, "SCALP load failed // resetting lightboxReady to " + lightboxReady, null, 4, null);
                LightboxWebView oneIDWebView = this.this$0.getOneIDWebView();
                if (oneIDWebView != null) {
                    oneIDWebView.setLightboxReady(lightboxReady);
                }
                Tracker.DefaultImpls.finishEvent$default(this.this$0.getTracker$OneID_release(), transactionEventKey, false, null, null, null, false, 62, null);
                InitializationCallbackHolder initializationCallbackHolder$OneID_release = this.this$0.getInitializationCallbackHolder$OneID_release();
                OneIDState oneIDState = OneIDState.PermanentFailure;
                initializationCallbackHolder$OneID_release.reportState(oneIDState);
                TrackerEventKey trackerEventKey2 = this.this$0.getInitializationCallbackHolder$OneID_release().getTrackerEventKey();
                if ((trackerEventKey2 != null ? trackerEventKey2.getId() : null) != null) {
                    Tracker tracker$OneID_release = this.this$0.getTracker$OneID_release();
                    TrackerEventKey trackerEventKey3 = this.this$0.getInitializationCallbackHolder$OneID_release().getTrackerEventKey();
                    Intrinsics.checkNotNull(trackerEventKey3);
                    Tracker.DefaultImpls.finishEvent$default(tracker$OneID_release, trackerEventKey3, false, null, OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, "oneidstate(" + oneIDState + ")", false, 36, null);
                    this.this$0.getInitializationCallbackHolder$OneID_release().setTrackerEventKey(null);
                }
                Tracker.DefaultImpls.finishEvent$default(this.this$0.getTracker$OneID_release(), transactionEventKey, false, null, OneIDTrackerEvent.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, "scalp(" + error + ")", false, 32, null);
                try {
                    Continuation<ConfigData> continuation2 = safeContinuation;
                    Result.Companion companion = Result.Companion;
                    continuation2.resumeWith(Result.constructor-impl(ResultKt.createFailure(new Throwable("SCALP load failed // " + error))));
                } catch (IllegalStateException unused) {
                    Tracker.DefaultImpls.trackInstantEvent$default(this.this$0.getTracker$OneID_release(), transactionEventKey.getId(), false, EventAction.LOG_ERROR_RESUME_COROUTINE, this.this$0.getSwid$OneID_release().get(), OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE, OneIDTrackerEvent.ERROR_CODE_EXTRA_RESUME, "scalp(errorblock)", null, false, RecyclerViewConstants.TEXT_AND_DESCRIPTION_ITEM, null);
                    Logger logger$OneID_release2 = this.this$0.getLogger$OneID_release();
                    String tAG$OneID_release2 = OneIDSCALPBundle.INSTANCE.getTAG$OneID_release();
                    Intrinsics.checkNotNullExpressionValue(tAG$OneID_release2, "<get-TAG>(...)");
                    Logger.DefaultImpls.d$default(logger$OneID_release2, tAG$OneID_release2, "SCALP coroutine double resume trapped // error block", null, 4, null);
                }
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final void setBundler$OneID_release(@NotNull Bundler bundler) {
        Intrinsics.checkNotNullParameter(bundler, "<set-?>");
        this.bundler = bundler;
    }

    public final void setContext$OneID_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    public final void setGuestHandler$OneID_release(@NotNull GuestHandler guestHandler) {
        Intrinsics.checkNotNullParameter(guestHandler, "<set-?>");
        this.guestHandler = guestHandler;
    }

    public final void setInitializationCallbackHolder$OneID_release(@NotNull InitializationCallbackHolder initializationCallbackHolder) {
        Intrinsics.checkNotNullParameter(initializationCallbackHolder, "<set-?>");
        this.initializationCallbackHolder = initializationCallbackHolder;
    }

    public final void setLogger$OneID_release(@NotNull Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "<set-?>");
        this.logger = logger;
    }

    public final void setOneIDWebView$OneID_release(@Nullable LightboxWebView lightboxWebView) {
        this.oneIDWebView = lightboxWebView;
    }

    public final void setScalpController$OneID_release(@NotNull SCALPController sCALPController) {
        Intrinsics.checkNotNullParameter(sCALPController, "<set-?>");
        this.scalpController = sCALPController;
    }

    public final void setSwid$OneID_release(@NotNull SWID swid) {
        Intrinsics.checkNotNullParameter(swid, "<set-?>");
        this.swid = swid;
    }

    public final void setTracker$OneID_release(@NotNull Tracker tracker) {
        Intrinsics.checkNotNullParameter(tracker, "<set-?>");
        this.tracker = tracker;
    }

    public final void setVersion$OneID_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.version = str;
    }

    public final void setWebViewFactory$OneID_release(@NotNull OneIDWebViewFactory oneIDWebViewFactory) {
        Intrinsics.checkNotNullParameter(oneIDWebViewFactory, "<set-?>");
        this.webViewFactory = oneIDWebViewFactory;
    }
}
